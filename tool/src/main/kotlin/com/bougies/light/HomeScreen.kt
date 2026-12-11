package com.bougies.light

import androidx.compose.foundation.background
import androidx.compose.foundation.Image
import androidx.compose.foundation.Canvas
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import app.bougies.light.R
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewModelScope
import com.thelightphone.sdk.*
import com.thelightphone.sdk.ui.*
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import java.time.Instant
import androidx.compose.foundation.text.input.rememberTextFieldState

class HomeScreenViewModel(private val ctx:SealedLightContext):LightViewModel<Unit>() {
 private val repo=Repository(ctx.filesDir)
 val settings=MutableStateFlow(repo.settings())
 val data=MutableStateFlow(repo.cached(settings.value))
 val busy=MutableStateFlow(false)
 val failed=MutableStateFlow(false)
 val page=MutableStateFlow(if(settings.value.city==null) "setup" else "home")
 override fun onScreenShow(screen:SimpleLightScreen<Unit>) { super.onScreenShow(screen); refresh() }
 override fun onBackPressed():Boolean { if(page.value=="home" || page.value=="setup") return false; page.value=if(settings.value.city==null) "setup" else "home"; return true }
 fun update(s:Settings) { repo.save(s); settings.value=s; data.value=repo.cached(s); refresh() }
 fun refresh() {
  val s=settings.value; if(s.city==null || busy.value) return
  busy.value=true; failed.value=false
  viewModelScope.launch {
   try { val fresh=repo.refresh(s); if(settings.value==s) data.value=fresh }
   catch(e:CancellationException) { throw e }
   catch(e:Exception) { if(settings.value==s) failed.value=true }
   finally { busy.value=false; if(settings.value!=s) refresh() }
  }
 }
}
@InitialScreen
class HomeScreen(activity:SealedLightActivity):LightScreen<Unit,HomeScreenViewModel>(activity) {
 override val viewModelClass get()=HomeScreenViewModel::class.java
 override fun createViewModel()=HomeScreenViewModel(lightContext)
 @Composable override fun Content() {
  val s by viewModel.settings.collectAsState(); val data by viewModel.data.collectAsState(); val busy by viewModel.busy.collectAsState(); val failed by viewModel.failed.collectAsState(); val page by viewModel.page.collectAsState(); val colors by LightThemeController.colors.collectAsState()
  var draft by remember { mutableStateOf(s) }
  var query by remember { mutableStateOf("") }
  var editing by remember { mutableStateOf(false) }
  var remote by remember { mutableStateOf(emptyList<City>()) }
  var searching by remember { mutableStateOf(false) }
  var searchFailed by remember { mutableStateOf(false) }
  val searchLang=if(s.city==null) draft.lang else s.lang
  val searchLabel=localized(searchLang,"Rechercher une ville","Search city","חיפוש עיר","Buscar ciudad","Поиск города","Pesquisar cidade")
  LaunchedEffect(query,searchLang) {
   remote=emptyList(); searchFailed=false; searching=false
   if(query.trim().length>=2) {
    searching=true
    try { remote=searchWorldCities(query,searchLang) }
    catch(e:CancellationException) { throw e }
    catch(e:Exception) { searchFailed=true }
    finally { searching=false }
   }
  }
  val results=if(query.isBlank()) localCities("") else (remote+localCities(query)).distinctBy { it.id }

  var now by remember { mutableStateOf(Instant.now()) }
  LaunchedEffect(Unit) { while(true) { now=Instant.now(); kotlinx.coroutines.delay(30000) } }
  fun t(key:String)=Translations.t(key,s.lang)
  val direction=if(searchLang=="HE") LayoutDirection.Rtl else LayoutDirection.Ltr
  CompositionLocalProvider(LocalLayoutDirection provides direction) {
  LightTheme(colors=colors) {
   val period=data?.upcomingPeriods?.firstOrNull { Instant.parse(it.havdalahFull).isAfter(now) }
   val shabbatActive = period != null && !now.isBefore(Instant.parse(period.candleLightingFull))
   LaunchedEffect(shabbatActive) { if(shabbatActive) viewModel.page.value="home" }
   if(editing && !shabbatActive) {
    val state=rememberTextFieldState(query)
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
    LightTextInputEditor(title=searchLabel,state=state,onSubmit={ query=it.toString().trim(); editing=false },onBack={ editing=false },keyboardOptionsFlow=rememberKeyboardOptions(),submitLabel=searchLabel,singleLine=true)
    }
   } else if(shabbatActive && s.city!=null) {
    Column(Modifier.fillMaxSize().background(LightThemeTokens.colors.background).padding(24.dp), horizontalAlignment=Alignment.CenterHorizontally, verticalArrangement=Arrangement.Center) {
     val starColor = LightThemeTokens.colors.content
     Canvas(Modifier.fillMaxWidth(0.85f).height(54.dp)) {
      val stars = listOf(Triple(.12f,.35f,3f),Triple(.39f,.08f,2f),Triple(.79f,.42f,4f),Triple(.26f,.75f,2.5f),Triple(.64f,.72f,2f),Triple(.92f,.88f,2f),Triple(.04f,.93f,2f),Triple(.54f,.31f,2.5f))
      stars.forEach { (x,y,r) ->
       val center = Offset(size.width*x,size.height*y)
       val radius = r.dp.toPx()
       drawLine(starColor,center-Offset(radius,0f),center+Offset(radius,0f),strokeWidth=.8.dp.toPx())
       drawLine(starColor,center-Offset(0f,radius),center+Offset(0f,radius),strokeWidth=.8.dp.toPx())
      }
     }
     Image(painterResource(R.drawable.bougies_candles),contentDescription=null,modifier=Modifier.fillMaxWidth(0.62f).aspectRatio(1f),colorFilter=ColorFilter.tint(LightThemeTokens.colors.content))
     Spacer(Modifier.height(20.dp))
     BougiesText(t("shabbatShalom"),variant=LightTextVariant.Subtitle,modifier=Modifier.fillMaxWidth(),align=TextAlign.Center)
     Spacer(Modifier.height(12.dp))
     BougiesText(localized(s.lang,"Repos et sérénité.","Rest and serenity.","מנוחה ושלווה.","Descanso y serenidad.","Покой и безмятежность.","Descanso e serenidade."),variant=LightTextVariant.Detail,modifier=Modifier.fillMaxWidth(),align=TextAlign.Center,lighten=true)
    }
   } else if(page=="home" && s.city!=null) {
    Column(Modifier.fillMaxSize().background(LightThemeTokens.colors.background).padding(horizontal=1.5f.gridUnitsAsDp(), vertical=0.7f.verticalGridUnitsAsDp())) {
     BougiesText("Bougies",variant=LightTextVariant.Heading,modifier=Modifier.fillMaxWidth(),align=TextAlign.Center)
     BougiesText(s.city?.let { displayCity(it,s.lang) } ?: t("changeCity"),variant=LightTextVariant.Copy,modifier=Modifier.fillMaxWidth().lightClickable { query=""; viewModel.page.value="cities" }.padding(vertical=0.5f.verticalGridUnitsAsDp()),maxLines=1,overflow=TextOverflow.Ellipsis,align=TextAlign.Center)
     Box(Modifier.fillMaxWidth().weight(1f),contentAlignment=Alignment.CenterStart) {
      TimeRow(R.drawable.bougies_candles,t("candleLighting"),period?.candleLighting ?: "—",t("friday"))
     }
     Rule()
     Box(Modifier.fillMaxWidth().weight(1f),contentAlignment=Alignment.CenterStart) {
      TimeRow(R.drawable.bougies_havdalah,t("havdalah"),period?.havdalah ?: "—",t("saturday"))
     }
     val status=when {
      busy -> t("syncing")
      failed -> localized(s.lang,"Hors connexion","Offline","ללא חיבור","Sin conexión","Нет сети","Sem conexão")
      else -> ""
     }
     if(status.isNotBlank()) {
      BougiesText(status,variant=LightTextVariant.Fine,maxLines=1,overflow=TextOverflow.Ellipsis)
     }
     period?.parasha?.takeIf { it.isNotBlank() }?.let { name ->
      BougiesText("${t("parasha")} · ${displayParasha(name,s.lang)}",variant=LightTextVariant.Superfine,modifier=Modifier.fillMaxWidth().lightClickable(onClickLabel=t("parasha"),role=Role.Button) { viewModel.page.value="parasha" }.padding(vertical=8.dp),align=TextAlign.Center,lighten=true,maxLines=1,overflow=TextOverflow.Ellipsis)
     }
     Rule()
     Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween) {
      NavIcon(R.drawable.bougies_book,t("parasha"),Modifier.weight(1f)) { viewModel.page.value="parasha" }
      NavIcon(R.drawable.bougies_refresh,localized(s.lang,"Actualiser","Refresh","רענון","Actualizar","Обновить","Atualizar"),Modifier.weight(1f),!busy && s.city!=null) { viewModel.refresh() }
      NavIcon(R.drawable.bougies_settings,localized(s.lang,"Réglages","Settings","הגדרות","Ajustes","Настройки","Definições"),Modifier.weight(1f)) { viewModel.page.value="settings" }
     }
    }
   } else if(page=="setup" || s.city==null) {
    fun dt(key:String)=Translations.t(key,draft.lang)
    Column(Modifier.fillMaxSize().background(LightThemeTokens.colors.background).verticalScroll(rememberScrollState()).padding(24.dp)) {
     BougiesText("Bougies",variant=LightTextVariant.Heading,modifier=Modifier.fillMaxWidth(),align=TextAlign.Center)
     Spacer(Modifier.height(16.dp))
     BougiesText(dt("language"),variant=LightTextVariant.Heading)
     listOf("FR","EN","HE","ES","RU","PT").chunked(3).forEach { group ->
      Row(Modifier.fillMaxWidth()) { group.forEach { lang ->
       BougiesText(if(draft.lang==lang) "✓ $lang" else lang,variant=LightTextVariant.Copy,modifier=Modifier.weight(1f).lightClickable { draft=draft.copy(lang=lang) }.padding(vertical=12.dp),align=TextAlign.Center)
      } }
     }
     Rule()
     BougiesText(dt("changeCity"),variant=LightTextVariant.Heading)
     LightTextField(label=searchLabel,value=query,placeholder=searchLabel,onClick={ editing=true })
     draft.city?.let { BougiesText("✓ "+displayCityLabel(it,draft.lang),variant=LightTextVariant.Copy) }
     Rule()
     BougiesText(dt("havdalahCalcTitle"),variant=LightTextVariant.Heading)
     listOf("tzeit","42","50","72").forEach { mode -> Action((if(mode==draft.mode) "✓ " else "")+if(mode=="tzeit") "8.5°" else "$mode min") { draft=draft.copy(mode=mode) } }
     if(draft.city!=null) Action(dt("validate")) { viewModel.update(draft); viewModel.page.value="home" }
     CityResults(results,searching,searchFailed,searchLang) { draft=draft.copy(city=it); query="" }
    }
   } else Column(Modifier.fillMaxSize().background(LightThemeTokens.colors.background).verticalScroll(rememberScrollState()).padding(24.dp)) {
    BougiesText("Bougies",variant=LightTextVariant.Heading)
    Spacer(Modifier.height(20.dp))
    when(page) {
     "cities" -> { BougiesText(t("changeCity"),variant=LightTextVariant.Heading)
      LightTextField(label=searchLabel,value=query,placeholder=searchLabel,onClick={ editing=true })
      CityResults(results,searching,searchFailed,searchLang) { viewModel.update(s.copy(city=it)); query=""; viewModel.page.value="home" }
     }
     "settings" -> {
      Action(t("changeCity")) { query=""; viewModel.page.value="cities" }
      BougiesText(t("language"),variant=LightTextVariant.Detail)
      listOf("FR","EN","HE","ES","RU","PT").forEach { lang -> Action(if(lang==s.lang) "✓ $lang" else lang) { viewModel.update(s.copy(lang=lang)) } }
      BougiesText(t("havdalahCalcTitle"),variant=LightTextVariant.Detail)
      listOf("tzeit","42","50","72").forEach { mode -> Action((if(mode==s.mode) "✓ " else "")+if(mode=="tzeit") "8.5°" else "$mode min") { viewModel.update(s.copy(mode=mode)) } }
      Spacer(Modifier.height(24.dp))
      Rule()
      Spacer(Modifier.height(16.dp))
      AboutSection(s.lang)
     }
     "parasha" -> {
      BougiesText(t("parasha"),variant=LightTextVariant.Detail)
      BougiesText(period?.parasha?.takeIf { it.isNotBlank() }?.let { displayParasha(it,s.lang) } ?: "—",variant=LightTextVariant.Heading)
      if(!period?.parasha.isNullOrBlank()) {
       val details=ParashotData.getParashaSummary(period!!.parasha,s.lang)
       BougiesText(details["summary"].orEmpty(),variant=LightTextVariant.Copy)
      }
      Spacer(Modifier.height(16.dp))
      BougiesText(t("timesProvidedByHebcal"),variant=LightTextVariant.Detail)
     }
     else -> Unit
    }
    if(page!="home") Action(t("back")) { viewModel.page.value="home" }
   }
  }
 }
 }
 @Composable private fun BougiesText(text:String,variant:LightTextVariant,modifier:Modifier=Modifier,align:TextAlign?=null,lighten:Boolean=false,monospace:Boolean=false,maxLines:Int=Int.MAX_VALUE,overflow:TextOverflow=TextOverflow.Clip) {
  val rtl=LocalLayoutDirection.current==LayoutDirection.Rtl
  LightText(text=text,variant=variant,modifier=if(rtl && align==null) modifier.fillMaxWidth() else modifier,align=align ?: if(rtl) TextAlign.Right else null,lighten=lighten,monospace=monospace,maxLines=maxLines,overflow=overflow)
 }
 private fun displayParasha(name:String,lang:String):String = if(lang=="HE") ParashotData.getParashaSummary(name,lang)["title"] ?: name else name
 private fun displayCity(city:City,lang:String):String = if(lang=="HE") when(city.id) {
  2995469 -> "מרסיי"
  2988507 -> "פריז"
  281184 -> "ירושלים"
  293397 -> "תל אביב"
  294801 -> "חיפה"
  2643743 -> "לונדון"
  5128581 -> "ניו יורק"
  else -> city.name
 } else city.name
 private fun displayCityLabel(city:City,lang:String):String = if(lang=="HE") cityLabel(city.copy(name=displayCity(city,lang))) else cityLabel(city)
 @Composable private fun AboutSection(lang:String) {
  Column(Modifier.fillMaxWidth(),horizontalAlignment=Alignment.CenterHorizontally) {
   BougiesText(Translations.t("about",lang),variant=LightTextVariant.Heading,modifier=Modifier.fillMaxWidth(),align=TextAlign.Center)
   Spacer(Modifier.height(8.dp))
   Image(painterResource(R.drawable.bougies_candles),contentDescription=null,modifier=Modifier.size(64.dp),colorFilter=ColorFilter.tint(LightThemeTokens.colors.content))
   BougiesText("Bougies",variant=LightTextVariant.Subtitle,modifier=Modifier.fillMaxWidth(),align=TextAlign.Center)
   BougiesText("1.12.0",variant=LightTextVariant.Fine,modifier=Modifier.fillMaxWidth(),align=TextAlign.Center,lighten=true)
   Spacer(Modifier.height(12.dp))
   BougiesText(localized(lang,"Une application simple pour accompagner le Chabbat.","A simple app for Shabbat.","אפליקציה פשוטה לשבת.","Una aplicación sencilla para acompañar el Shabat.","Простое приложение для Шаббата.","Uma aplicação simples para acompanhar o Shabat."),variant=LightTextVariant.Detail,modifier=Modifier.fillMaxWidth(),align=TextAlign.Center)
   Spacer(Modifier.height(12.dp))
   BougiesText(localized(lang,"Libre et open source","Free and open source","חופשי וקוד פתוח","Libre y de código abierto","Свободное ПО с открытым кодом","Livre e de código aberto"),variant=LightTextVariant.Detail,modifier=Modifier.fillMaxWidth(),align=TextAlign.Center)
   BougiesText("github.com/Guillaumevdl/bougies-light",variant=LightTextVariant.Fine,modifier=Modifier.fillMaxWidth(),align=TextAlign.Center,lighten=true)
   BougiesText(localized(lang,"Développé avec le SDK LightOS","Built with the LightOS SDK","פותח באמצעות LightOS SDK","Desarrollado con el SDK de LightOS","Создано с LightOS SDK","Desenvolvido com o SDK LightOS"),variant=LightTextVariant.Fine,modifier=Modifier.fillMaxWidth(),align=TextAlign.Center,lighten=true)
   Spacer(Modifier.height(12.dp))
   Rule()
   Spacer(Modifier.height(12.dp))
   BougiesText(localized(lang,"Confidentialité","Privacy","פרטיות","Privacidad","Конфиденциальность","Privacidade"),variant=LightTextVariant.Detail,modifier=Modifier.fillMaxWidth(),align=TextAlign.Center)
   BougiesText(localized(lang,"Sans publicité, suivi ni statistiques d’utilisation.","No ads, tracking or analytics.","ללא פרסומות, מעקב או ניתוח שימוש.","Sin publicidad, seguimiento ni analíticas.","Без рекламы, отслеживания и аналитики.","Sem publicidade, rastreamento ou análise de uso."),variant=LightTextVariant.Fine,modifier=Modifier.fillMaxWidth(),align=TextAlign.Center,lighten=true)
   BougiesText(localized(lang,"Les recherches de villes et la langue sont envoyées à Open-Meteo. L’identifiant GeoNames de la ville, les dates et les paramètres du calendrier sont envoyés à Hebcal. Ces services reçoivent aussi votre adresse IP. Les préférences et horaires sont conservés sur l’appareil.","City searches and language are sent to Open-Meteo. The city GeoNames ID, dates and calendar settings are sent to Hebcal. These services also receive your IP address. Preferences and times are stored on the device.","חיפושי ערים והשפה נשלחים ל־Open-Meteo. מזהה העיר ב־GeoNames, התאריכים והגדרות הלוח נשלחים ל־Hebcal. שירותים אלה מקבלים גם את כתובת ה־IP שלכם. ההעדפות והזמנים נשמרים במכשיר.","Las búsquedas de ciudades y el idioma se envían a Open-Meteo. El identificador GeoNames de la ciudad, las fechas y los ajustes del calendario se envían a Hebcal. Estos servicios también reciben tu dirección IP. Las preferencias y horarios se guardan en el dispositivo.","Поисковые запросы городов и язык отправляются в Open-Meteo. Идентификатор города GeoNames, даты и настройки календаря отправляются в Hebcal. Эти сервисы также получают ваш IP-адрес. Настройки и время сохраняются на устройстве.","As pesquisas de cidades e o idioma são enviados ao Open-Meteo. O identificador GeoNames da cidade, as datas e as configurações do calendário são enviados ao Hebcal. Esses serviços também recebem seu endereço IP. As preferências e horários são guardados no dispositivo."),variant=LightTextVariant.Fine,modifier=Modifier.fillMaxWidth(),align=TextAlign.Center,lighten=true)
   Spacer(Modifier.height(12.dp))
   Rule()
   Spacer(Modifier.height(12.dp))
   BougiesText(localized(lang,"Crédits","Credits","קרדיטים","Créditos","Источники","Créditos"),variant=LightTextVariant.Detail,modifier=Modifier.fillMaxWidth(),align=TextAlign.Center)
   BougiesText(Translations.t("timesProvidedByHebcal",lang),variant=LightTextVariant.Fine,modifier=Modifier.fillMaxWidth(),align=TextAlign.Center,lighten=true)
   BougiesText(localized(lang,"Recherche de villes : Open-Meteo / GeoNames","City search: Open-Meteo / GeoNames","חיפוש ערים: Open-Meteo / GeoNames","Búsqueda de ciudades: Open-Meteo / GeoNames","Поиск городов: Open-Meteo / GeoNames","Pesquisa de cidades: Open-Meteo / GeoNames"),variant=LightTextVariant.Fine,modifier=Modifier.fillMaxWidth(),align=TextAlign.Center,lighten=true)
   Spacer(Modifier.height(16.dp))
  }
 }
 @Composable private fun CityResults(results:List<City>,searching:Boolean,failed:Boolean,lang:String,select:(City)->Unit) {
  if(searching) BougiesText(Translations.t("syncing",lang),variant=LightTextVariant.Detail)
  if(failed) BougiesText(localized(lang,"Recherche en ligne indisponible","Online search unavailable","חיפוש מקוון אינו זמין","Búsqueda en línea no disponible","Поиск недоступен","Pesquisa online indisponível"),variant=LightTextVariant.Detail)
  if(results.isEmpty() && !searching && !failed) BougiesText(localized(lang,"Aucune ville trouvée","No city found","לא נמצאה עיר","No se encontró ciudad","Город не найден","Nenhuma cidade encontrada"),variant=LightTextVariant.Detail)
  results.forEach { city -> Action(displayCityLabel(city,lang)) { select(city) } }
 }
 @Composable private fun Rule() { Box(Modifier.fillMaxWidth().height(1.dp).background(LightThemeTokens.colors.contentSecondary)) }
 @Composable private fun TimeRow(icon:Int,label:String,time:String,day:String) {
  Row(Modifier.fillMaxWidth(),verticalAlignment=Alignment.CenterVertically) {
   Image(painterResource(icon),contentDescription=null,modifier=Modifier.size(3.5f.gridUnitsAsDp()),colorFilter=ColorFilter.tint(LightThemeTokens.colors.content))
   Spacer(Modifier.width(1.2f.gridUnitsAsDp()))
   Column(Modifier.weight(1f)) {
    BougiesText(label,variant=LightTextVariant.Detail,maxLines=2)
    BougiesText(if(LocalLayoutDirection.current==LayoutDirection.Rtl) "\u200E$time\u200E" else time,variant=LightTextVariant.Subtitle,monospace=true,maxLines=1)
    BougiesText(day,variant=LightTextVariant.Fine,lighten=true)
   }
  }
 }
 @Composable private fun NavIcon(icon:Int,label:String,modifier:Modifier=Modifier,enabled:Boolean=true,action:()->Unit) {
  Box(modifier.height(3.8f.verticalGridUnitsAsDp()).heightIn(min=48.dp).lightClickable(enabled=enabled,onClickLabel=label,role=Role.Button,onClick=action),contentAlignment=Alignment.Center) {
   Image(painterResource(icon),contentDescription=label,modifier=Modifier.size(2.2f.gridUnitsAsDp()),colorFilter=ColorFilter.tint(LightThemeTokens.colors.content))
  }
 }
 private fun localized(lang:String,fr:String,en:String,he:String,es:String,ru:String,pt:String)=when(lang) { "FR"->fr; "HE"->he; "ES"->es; "RU"->ru; "PT"->pt; else->en }
 @Composable private fun Action(label:String, action:()->Unit) { BougiesText(text=label,variant=LightTextVariant.Copy,modifier=Modifier.fillMaxWidth().lightClickable { action() }.padding(vertical=12.dp)) }
}
