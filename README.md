<div align="center">

# Bougies — Light Edition

**Shabbat times. A moment of rest. A little less screen time.**

A minimal Shabbat tool for the Light Phone III.

<img src="screenshots/home-en.png" width="260" alt="English home screen"> <img src="screenshots/shabbat.png" width="260" alt="Shabbat mode with candles and stars"> <img src="screenshots/home-he.png" width="260" alt="Hebrew right-to-left home screen">

*Actual Light Phone III screenshots · English home screen · Shabbat mode · Hebrew home screen*

</div>

## A quieter way to welcome Shabbat

Bougies brings the essentials of Shabbat to LightOS: local candle-lighting and Havdalah times, the weekly Torah portion, and a quiet, contemplative screen during Shabbat. Designed around intentional use, it provides the information you need without asking for more of your attention.

## Features

- Candle-lighting and Havdalah times for cities worldwide.
- City search and configurable Havdalah calculation.
- Weekly parasha displayed on the home screen; tap its name to open a short summary.
- Automatic Shabbat screen with candles and stars, while the tool is in use.
- Locally cached times for offline access after a successful refresh.
- Six languages: English, French, Hebrew, Spanish, Russian and Portuguese, with right-to-left layout and Hebrew parasha names in Hebrew mode.
- Minimal monochrome interface with light and dark themes.
- No advertising, analytics integration, GPS or notifications.

## Shabbat mode

From candle-lighting until Havdalah, Bougies replaces its regular home screen with a quiet greeting. After Havdalah, it returns to the regular view. The tool does not launch itself or wake the phone at these times.

### A screen designed not to be seen

In traditional Jewish observance, the use of electronic devices is avoided during Shabbat.

Bougies respects this tradition. Its Shabbat mode is not an invitation to use the phone, but a quiet, contemplative screen for those who happen to open the tool.

Perhaps the best way to experience this feature is not to see it at all.

## More screenshots

<div align="center">
<img src="screenshots/home.png" width="260" alt="French home screen"> <img src="screenshots/parasha-en.png" width="260" alt="Weekly Torah portion summary in English">

*French home screen · Weekly parasha summary*
</div>

## Privacy

Preferences and cached times are stored locally. City search text and language are sent to Open-Meteo. The selected city's GeoNames identifier, date range and calendar options are sent to Hebcal. Both services receive the connection IP address. Bougies contains no advertising or analytics integration.

## Development

Built in Kotlin and Jetpack Compose using the [Light SDK](https://github.com/lightphone/light-sdk). The application source is in `tool/`.

Build with JDK 17 and Android SDK 36:

```sh
./gradlew -DlightSdk.toolOnly=true :tool:assembleDebug :tool:lintDebug
```

Alternatively, run **Build Bougies Light** in GitHub Actions. See the [original SDK documentation](README_SDK.md) for development and testing instructions. Debug builds are not official distribution builds.

## Project status

Version 1.12.0 — compiled and tested on Light Phone III, including the Hebrew right-to-left interface and live activation of Shabbat mode. Final live Havdalah transition validation is pending. Not yet listed in the official Tool Library.

## Credits and license

- [Light SDK](https://github.com/lightphone/light-sdk) — development framework.
- [Hebcal](https://www.hebcal.com/) — Shabbat times and Jewish calendar.
- [Open-Meteo](https://open-meteo.com/) and [GeoNames](https://www.geonames.org/) — city search and geographic data.

See the repository [LICENSE](LICENSE) for licensing information. Third-party services are subject to their own terms.

## Contact

[bougies.app](https://bougies.app) · [Email](mailto:guillaume.vdl13@gmail.com)

Independent community project, not affiliated with or endorsed by Light.
