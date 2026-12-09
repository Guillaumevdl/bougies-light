package com.bougies.light

import androidx.compose.foundation.background
import androidx.compose.foundation.Image
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import app.bougies.light.R
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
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
import java.time.ZoneId
import java.time.format.DateTimeFormatter

class HomeScreenViewModel(private val ctx:SealedLightContext):LightViewModel<Unit>() {
 private val repo=Repository(ctx.filesDir)
 val settings=MutableStateFlow(repo.settings())
 val data=MutableStateFlow(repo.cached(settings.value))
 val busy=MutableStateFlow(false)
 val failed=MutableStateFlow(false)
 val page=MutableStateFlow("home")
 override fun onScreenShow(screen:SimpleLightScreen<Unit>) { super.onScreenShow(screen); refresh() }
 override fun onBackPressed():Boolean { if(page.value=="home") return false; page.value="home"; return true }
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
  var now by remember { mutableStateOf(Instant.now()) }
  LaunchedEffect(Unit) { while(true) { now=Instant.now(); kotlinx.coroutines.delay(30000) } }
  fun t(key:String)=Translations.t(key,s.lang)
  LightTheme(colors=colors) {
   val period=data?.upcomingPeriods?.firstOrNull { Instant.parse(it.havdalahFull).isAfter(now) }
   val shabbatActive = period != null && !now.isBefore(Instant.parse(period.candleLightingFull))
   LaunchedEffect(shabbatActive) { if(shabbatActive) viewModel.page.value="home" }
   if(shabbatActive) {
    Column(Modifier.fillMaxSize().background(LightThemeTokens.colors.background).padding(horizontal=1.5f.gridUnitsAsDp(), vertical=0.7f.verticalGridUnitsAsDp())) {
     LightText("Bougies",variant=LightTextVariant.Title)
     Column(Modifier.fillMaxWidth().weight(1f), horizontalAlignment=Alignment.CenterHorizontally, verticalArrangement=Arrangement.Center) {
      Image(painterResource(R.drawable.bougies_candles),contentDescription=null,modifier=Modifier.fillMaxWidth(0.58f).weight(1f,fill=false).aspectRatio(1f),colorFilter=ColorFilter.tint(LightThemeTokens.colors.content))
      Spacer(Modifier.height(12.dp))
      LightText(t("shabbatShalom"),variant=LightTextVariant.Title,modifier=Modifier.fillMaxWidth(),align=TextAlign.Center)
      Spacer(Modifier.height(8.dp))
      LightText(t("shabbatInProgress"),variant=LightTextVariant.Copy,modifier=Modifier.fillMaxWidth(),align=TextAlign.Center)
     }
    }
   } else if(page=="home") {
    Column(Modifier.fillMaxSize().background(LightThemeTokens.colors.background).padding(horizontal=1.5f.gridUnitsAsDp(), vertical=0.7f.verticalGridUnitsAsDp())) {
     LightText("Bougies",variant=LightTextVariant.Title)
     LightText(s.city?.name ?: t("changeCity"),variant=LightTextVariant.Copy,modifier=Modifier.fillMaxWidth().lightClickable { viewModel.page.value="cities" }.padding(vertical=0.5f.verticalGridUnitsAsDp()),maxLines=1,overflow=TextOverflow.Ellipsis,underline=true)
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
     LightText(status,variant=LightTextVariant.Fine,maxLines=1,overflow=TextOverflow.Ellipsis)
     Rule()
     Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween) {
      NavIcon(R.drawable.bougies_book,t("parasha"),Modifier.weight(1f)) { viewModel.page.value="parasha" }
      NavIcon(R.drawable.bougies_refresh,localized(s.lang,"Actualiser","Refresh","רענון","Actualizar","Обновить","Atualizar"),Modifier.weight(1f),!busy && s.city!=null) { viewModel.refresh() }
      NavIcon(R.drawable.bougies_settings,localized(s.lang,"Réglages","Settings","הגדרות","Ajustes","Настройки","Definições"),Modifier.weight(1f)) { viewModel.page.value="settings" }
     }
    }
   } else Column(Modifier.fillMaxSize().background(LightThemeTokens.colors.background).verticalScroll(rememberScrollState()).padding(24.dp)) {
    LightText("Bougies",variant=LightTextVariant.Heading)
    Spacer(Modifier.height(20.dp))
    when(page) {
     "cities" -> { LightText(t("changeCity"),variant=LightTextVariant.Heading); cities.forEach { city -> Action(city.name) { viewModel.update(s.copy(city=city)); viewModel.page.value="home" } } }
     "settings" -> {
      Action(t("changeCity")) { viewModel.page.value="cities" }
      LightText(t("language"),variant=LightTextVariant.Detail)
      listOf("FR","EN","HE","ES","RU","PT").forEach { lang -> Action(if(lang==s.lang) "✓ $lang" else lang) { viewModel.update(s.copy(lang=lang)) } }
      LightText(t("havdalahCalcTitle"),variant=LightTextVariant.Detail)
      listOf("tzeit","42","50","72").forEach { mode -> Action((if(mode==s.mode) "✓ " else "")+if(mode=="tzeit") "8.5°" else "$mode min") { viewModel.update(s.copy(mode=mode)) } }
      Action(t("diagnosticsTitle")) { viewModel.page.value="diagnostics" }
     }
     "diagnostics" -> {
      LightText(t("timezone")+" "+(s.city?.zone ?: "—"),variant=LightTextVariant.Copy)
      LightText(t("lastSync")+(data?.let { Instant.ofEpochMilli(it.lastSyncTime).atZone(ZoneId.of(s.city!!.zone)).format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")) } ?: "—"),variant=LightTextVariant.Copy)
      LightText("Hebcal / HTTPS",variant=LightTextVariant.Detail)
      LightText("Automatic alerts: not enabled in this build",variant=LightTextVariant.Detail)
      Action("Refresh / Actualiser") { viewModel.refresh() }
     }
     "parasha" -> {
      LightText(t("parasha"),variant=LightTextVariant.Detail)
      LightText(period?.parasha?.ifBlank { "—" } ?: "—",variant=LightTextVariant.Heading)
      if(!period?.parasha.isNullOrBlank()) {
       val details=ParashotData.getParashaSummary(period!!.parasha,s.lang)
       LightText(details["summary"].orEmpty(),variant=LightTextVariant.Copy)
      }
      Spacer(Modifier.height(16.dp))
      LightText(t("timesProvidedByHebcal"),variant=LightTextVariant.Detail)
     }
     else -> Unit
    }
    if(page!="home") Action(t("back")) { viewModel.page.value="home" }
   }
  }
 }
 @Composable private fun Rule() { Box(Modifier.fillMaxWidth().height(1.dp).background(LightThemeTokens.colors.contentSecondary)) }
 @Composable private fun TimeRow(icon:Int,label:String,time:String,day:String) {
  Row(Modifier.fillMaxWidth(),verticalAlignment=Alignment.CenterVertically) {
   Image(painterResource(icon),contentDescription=null,modifier=Modifier.size(3.5f.gridUnitsAsDp()),colorFilter=ColorFilter.tint(LightThemeTokens.colors.content))
   Spacer(Modifier.width(1.2f.gridUnitsAsDp()))
   Column(Modifier.weight(1f)) {
    LightText(label,variant=LightTextVariant.Detail,maxLines=2)
    LightText(time,variant=LightTextVariant.Title,monospace=true,maxLines=1)
    LightText(day,variant=LightTextVariant.Fine,lighten=true)
   }
  }
 }
 @Composable private fun NavIcon(icon:Int,label:String,modifier:Modifier=Modifier,enabled:Boolean=true,action:()->Unit) {
  Box(modifier.height(3.8f.verticalGridUnitsAsDp()).heightIn(min=48.dp).lightClickable(enabled=enabled,onClickLabel=label,role=Role.Button,onClick=action),contentAlignment=Alignment.Center) {
   Image(painterResource(icon),contentDescription=label,modifier=Modifier.size(2.2f.gridUnitsAsDp()),colorFilter=ColorFilter.tint(LightThemeTokens.colors.content))
  }
 }
 private fun localized(lang:String,fr:String,en:String,he:String,es:String,ru:String,pt:String)=when(lang) { "FR"->fr; "HE"->he; "ES"->es; "RU"->ru; "PT"->pt; else->en }
 @Composable private fun Action(label:String, action:()->Unit) { LightText(text=label,variant=LightTextVariant.Copy,modifier=Modifier.fillMaxWidth().lightClickable { action() }.padding(vertical=12.dp)) }
}
