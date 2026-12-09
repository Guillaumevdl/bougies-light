# Bougies — Light Edition 1.6.0 (prototype)

Portage indépendant de Bougies sur Light SDK 0.4.2 (archive officielle fournie, commit f43c5f5c499aec12dde77fe9a44aeb9f5323da7e). Le README et la licence du SDK sont conservés.

## Compilation
Décompresser et déposer le contenu de ce dossier à la racine d'un nouveau dépôt GitHub. Actions > Build Bougies Light > Run workflow. Télécharger l'artifact bougies-light-debug après succès. En local : JDK 17, Android SDK 36, `./gradlew -DlightSdk.toolOnly=true :tool:assembleDebug :tool:lintDebug`. Le build n'a pas été exécuté avec succès dans l'environnement de création ; des corrections de compilation peuvent être nécessaires.

Pour une signature officielle, suivre README.md, section Submitting Your Tool : dépôt public, Dashboard Light, Developer Account, Manage Custom Tools, Submit New Tool. L'identifiant proposé est app.bougies.light ; vérifier sa disponibilité avant publication. L'APK de debug utilise la clé de développement du SDK, pas une signature officielle de distribution.

## Fonctionnalités
Interface LightText/LightTheme, choix parmi 14 villes fixes, fuseaux explicites, Hebcal HTTPS, cache de plusieurs semaines, calcul Havdala 8,5°/42/50/72 minutes, parasha et résumés originaux, six langues pour les textes repris (quelques nouveaux libellés bilingues FR/EN), mode Chabbat affiché selon l'heure, diagnostic et actualisation manuelle. Aucune ville imposée au premier lancement. La ville sélectionnée (identifiant GeoNames) et les paramètres de calendrier sont envoyés à Hebcal. Aucun GPS, tracking ou analytics.

## Limites / tests à faire
Pas de notification automatique, GPS, recherche libre, ni synchronisation en arrière-plan dans ce prototype. Le SDK expose LightWork et LightNotifications.schedule (capability alerts), mais cette dernière réveille l'écran et ramène le Tool au premier plan jusqu'à dismissal : ce n'est pas l'icône silencieuse persistante de Bougies Android. Ne pas activer ce comportement sans validation. Le calendrier se limite aux périodes vendredi-samedi avec Havdala correspondante ; vérifier les fêtes accolées au Chabbat et les réponses Hebcal réelles. Tester changement de ville, hors ligne, passage Havdala, fuseaux, rendu HE/RTL, compilation/lint et installation sur LightOS. Les horaires ne sont pas inventés en cas d'échec.

## Mode Chabbat 1.2
Entre l’allumage et la Havdala (fin exclue), l’écran affiche uniquement le titre, deux grandes bougies et les deux textes traduits. Le contrôle horaire existant est effectué toutes les 30 secondes pendant l’affichage. Aucun réveil, notification ou alarme. Une période valide en cache ou obtenue auprès de Hebcal est nécessaire. Tester les deux limites horaires, la reprise après veille et les six langues sur appareil.

## V1.6
Accueil : titre Heading (38 contre 115 unités SDK), heures Subtitle (52 contre 115), ville centrée. Configuration initiale si aucune ville enregistrée, choix langue/ville/Havdala puis validation. Mode Chabbat sans titre ni navigation, chandeliers et message centrés. Compilation et rendu physique V1.6 non vérifiés.
