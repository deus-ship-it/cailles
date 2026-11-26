# Les cailles des amoureux 🐤

Première base d'application Android native en Kotlin / Jetpack Compose, pour le suivi d'une couvée de cailles.

## Inclus
- Projet Android natif.
- Première page d'accueil au style champêtre.
- Rubriques prévues : incubation, naissances, suivi des poussins.
- Workflow GitHub Actions pour produire un APK debug.

Les rubriques sont pour l'instant une interface de départ : les formulaires, l'enregistrement des données et la synchronisation ne sont pas encore implémentés.

## APK
Après ajout des fichiers sur la branche `main`, ouvrir **Actions** puis **Construire l'APK Android**. Télécharger l'artefact `les-cailles-des-amoureux-debug` lorsque le workflow a terminé.

## Firebase (étape suivante)
Créer une application Android Firebase avec l'identifiant `fr.lesamoureuxdescailles`, puis ajouter `app/google-services.json` (exclu de Git). L'authentification et les règles Firestore restent à configurer avant toute synchronisation réelle.
