# Bougies — Light Edition 1.11.0

A simple Shabbat tool for Light Phone III. Six languages, worldwide city search, local settings and cached Shabbat times, contemplative Shabbat screen. No notifications or GPS.

## Privacy
City search text and language are sent to Open-Meteo; selected city GeoNames ID, date range and calendar options are sent to Hebcal. Both services receive the connection IP address. Settings and cached times are stored locally. The tool code contains no analytics or advertising integration.

## Credits
Light SDK (MIT; see LICENSE), Hebcal, Open-Meteo and GeoNames. Third-party service terms should be reviewed before publication.

## Build
GitHub Actions > Build Bougies Light, or JDK 17 and Android SDK 36: `./gradlew -DLightSdk.toolOnly=true :tool:assembleDebug :tool:lintDebug`. See SDK README for official submission. Debug signing is not official distribution signing.

## Contact
bougies.app — guillaume.vdl13@gmail.com

## Testing
Verify initial setup, search, offline cache, Shabbat and Havdalah transitions, all six languages and both themes. Version 1.11 adds a tappable weekly Torah portion label to the home screen. Compilation and physical rendering of this version are not yet verified.
