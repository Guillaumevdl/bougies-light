package com.bougies.light

import com.thelightphone.sdk.*
import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.statement.bodyAsText
import io.ktor.http.isSuccess
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import java.io.File
import java.time.*
import java.time.format.DateTimeFormatter

@Serializable data class City(val name:String, val id:Int, val zone:String, val israel:Boolean=false, val country:String="", val region:String="")
val cities = listOf(City("Marseille",2995469,"Europe/Paris"), City("Paris",2988507,"Europe/Paris"), City("Lyon",2996944,"Europe/Paris"), City("Toulouse",2972315,"Europe/Paris"), City("Strasbourg",2973783,"Europe/Paris"), City("Nice",2990440,"Europe/Paris"), City("London",2643743,"Europe/London"), City("Jerusalem",281184,"Asia/Jerusalem",true), City("Tel Aviv",293397,"Asia/Jerusalem",true), City("New York",5128581,"America/New_York"), City("Montreal",6077243,"America/Toronto"), City("Rome",3169070,"Europe/Rome"), City("Berlin",2950159,"Europe/Berlin"), City("Madrid",3117735,"Europe/Madrid")) + listOf(
 City("Amsterdam",2759794,"Europe/Amsterdam"), City("Brussels",2800866,"Europe/Brussels"), City("Geneva",2660646,"Europe/Zurich"), City("Zurich",2657896,"Europe/Zurich"), City("Vienna",2761369,"Europe/Vienna"), City("Prague",3067696,"Europe/Prague"), City("Warsaw",756135,"Europe/Warsaw"), City("Budapest",3054643,"Europe/Budapest"), City("Lisbon",2267057,"Europe/Lisbon"), City("Barcelona",3128760,"Europe/Madrid"), City("Milan",3173435,"Europe/Rome"), City("Athens",264371,"Europe/Athens"), City("Dublin",2964574,"Europe/Dublin"), City("Oslo",3143244,"Europe/Oslo"), City("Stockholm",2673730,"Europe/Stockholm"), City("Helsinki",658225,"Europe/Helsinki"), City("Copenhagen",2618425,"Europe/Copenhagen"), City("Moscow",524901,"Europe/Moscow"), City("Kyiv",703448,"Europe/Kyiv"), City("Istanbul",745044,"Europe/Istanbul"), City("Haifa",294801,"Asia/Jerusalem",true), City("Cairo",360630,"Africa/Cairo"), City("Casablanca",2553604,"Africa/Casablanca"), City("Tunis",2464470,"Africa/Tunis"), City("Algiers",2507480,"Africa/Algiers"), City("Dakar",2253354,"Africa/Dakar"), City("Nairobi",184745,"Africa/Nairobi"), City("Johannesburg",993800,"Africa/Johannesburg"), City("Cape Town",3369157,"Africa/Johannesburg"), City("Lagos",2332459,"Africa/Lagos"), City("Dubai",292223,"Asia/Dubai"), City("Mumbai",1275339,"Asia/Kolkata"), City("Delhi",1273294,"Asia/Kolkata"), City("Bangkok",1609350,"Asia/Bangkok"), City("Singapore",1880252,"Asia/Singapore"), City("Hong Kong",1819729,"Asia/Hong_Kong"), City("Tokyo",1850147,"Asia/Tokyo"), City("Seoul",1835848,"Asia/Seoul"), City("Beijing",1816670,"Asia/Shanghai"), City("Shanghai",1796236,"Asia/Shanghai"), City("Sydney",2147714,"Australia/Sydney"), City("Melbourne",2158177,"Australia/Melbourne"), City("Auckland",2193733,"Pacific/Auckland"), City("Toronto",6167865,"America/Toronto"), City("Vancouver",6173331,"America/Vancouver"), City("Boston",4930956,"America/New_York"), City("Miami",4164138,"America/New_York"), City("Chicago",4887398,"America/Chicago"), City("Los Angeles",5368361,"America/Los_Angeles"), City("San Francisco",5391959,"America/Los_Angeles"), City("Mexico City",3530597,"America/Mexico_City"), City("Buenos Aires",3435910,"America/Argentina/Buenos_Aires"), City("São Paulo",3448439,"America/Sao_Paulo"), City("Rio de Janeiro",3451190,"America/Sao_Paulo"), City("Santiago",3871336,"America/Santiago"), City("Lima",3936456,"America/Lima"), City("Bogotá",3688689,"America/Bogota")
)
@Serializable private data class GeoResult(val id:Int,val name:String,val timezone:String?=null,val country:String="",val country_code:String="",val admin1:String="")
@Serializable private data class GeoResponse(val results:List<GeoResult> = emptyList())
fun cityLabel(c:City)=listOf(c.name,c.region,c.country).filter { it.isNotBlank() }.distinct().joinToString(", ")
private fun normalized(s:String)=java.text.Normalizer.normalize(s,java.text.Normalizer.Form.NFD).replace(Regex("\\p{M}+"),"").lowercase(java.util.Locale.ROOT)
fun localCities(q:String)=cities.filter { normalized(cityLabel(it)).contains(normalized(q.trim())) }.sortedBy { it.name }
suspend fun searchWorldCities(q:String,lang:String):List<City> = withContext(Dispatchers.IO) {
 val response=client.get("https://geocoding-api.open-meteo.com/v1/search") { parameter("name",q.trim()); parameter("count",50); parameter("language",lang.lowercase(java.util.Locale.ROOT)); parameter("format","json") }
 check(response.status.isSuccess())
 json.decodeFromString<GeoResponse>(response.bodyAsText()).results.mapNotNull { g ->
  val zone=g.timezone ?: return@mapNotNull null
  if(runCatching { ZoneId.of(zone) }.isFailure) return@mapNotNull null
  City(g.name,g.id,zone,g.country_code=="IL",g.country,g.admin1)
 }
}

@Serializable data class Settings(val city:City?=null,val lang:String="FR",val mode:String="tzeit")
@Serializable data class Item(val category:String="",val date:String="",val title:String="")
@Serializable data class Response(val items:List<Item> = emptyList())
@Serializable data class Snapshot(val settings:Settings,val data:ShabbatData)
private val json=Json { ignoreUnknownKeys=true }
private val client=HttpClient(OkHttp)
private val lock=Mutex()
class Repository(private val dir:File) {
 private val settingsFile=File(dir,"bougies-settings.json")
 private val cacheFile=File(dir,"bougies-cache.json")
 fun settings():Settings=runCatching { json.decodeFromString<Settings>(settingsFile.readText()) }.getOrDefault(Settings())
 fun save(s:Settings) { settingsFile.writeText(json.encodeToString(Settings.serializer(),s)) }
 fun cached(s:Settings):ShabbatData?=runCatching { json.decodeFromString<Snapshot>(cacheFile.readText()) }.getOrNull()?.takeIf { it.settings.city==s.city && it.settings.mode==s.mode }?.data
 suspend fun refresh(s:Settings):ShabbatData=lock.withLock { withContext(Dispatchers.IO) {
  val city=requireNotNull(s.city); val zone=ZoneId.of(city.zone); val now=ZonedDateTime.now(zone)
  val response=client.get("https://www.hebcal.com/hebcal") {
   parameter("v",1); parameter("cfg","json"); parameter("geo","geoname"); parameter("geonameid",city.id); parameter("c","on"); parameter("s","on"); parameter("b",18); parameter("i",if(city.israel) "on" else "off"); parameter("start",now.toLocalDate().minusDays(7).toString()); parameter("end",now.toLocalDate().plusDays(35).toString()); if(s.mode=="tzeit") parameter("M","on") else parameter("m",s.mode)
  }
  check(response.status.isSuccess()); val items=json.decodeFromString<Response>(response.bodyAsText()).items
  val periods=parsePeriods(items,zone)
  val current=periods.firstOrNull { Instant.parse(it.havdalahFull).isAfter(Instant.now()) } ?: error("No future Shabbat")
  val data=ShabbatData(city.name,current.candleLighting,current.havdalah,current.parasha,current.candleLightingFull,current.havdalahFull,System.currentTimeMillis(),periods)
  if(settings()==s) cacheFile.writeText(json.encodeToString(Snapshot.serializer(),Snapshot(s,data)))
  data
 } }
}
fun parsePeriods(items:List<Item>,zone:ZoneId):List<ShabbatPeriod> {
 val fmt=DateTimeFormatter.ofPattern("HH:mm")
 fun time(i:Item)=runCatching { OffsetDateTime.parse(i.date).atZoneSameInstant(zone) }.getOrNull()
 return items.filter { it.category=="candles" }.mapNotNull { c ->
  val start=time(c) ?: return@mapNotNull null
  if(start.dayOfWeek!=DayOfWeek.FRIDAY) return@mapNotNull null
  val end=items.filter { it.category=="havdalah" }.mapNotNull { time(it) }.filter { it.toLocalDate()==start.toLocalDate().plusDays(1) && it.isAfter(start) }.minOrNull() ?: return@mapNotNull null
  val parasha=items.firstOrNull { it.category=="parashat" && it.date.take(10)==end.toLocalDate().toString() }?.title?.removePrefix("Parashat ").orEmpty()
  ShabbatPeriod(start.format(fmt),end.format(fmt),parasha,start.toInstant().toString(),end.toInstant().toString())
 }.distinctBy { it.candleLightingFull }.sortedBy { it.candleLightingFull }
}
