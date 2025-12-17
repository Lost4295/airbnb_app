# Airbnb App

## 📱 Description

**Airbnb App** est une application Android permettant de visualiser des appartements à louer, à l’instar de la plateforme Airbnb.  
L’application permet aux utilisateurs de consulter des logements, d’effectuer des réservations, de créer de nouvelles annonces et de discuter avec les hôtes au sujet des réservations.

Ce projet vise à mettre en pratique le développement mobile Android en Kotlin ainsi que l’intégration d’API backend et de services cloud.

---

## :rocket: Fonctionnalités

- :clipboard: Visualisation des logements disponibles
- :house: Création et gestion de logements
- :date: Réservation d’appartements
- :speech_balloon: Messagerie entre voyageurs et hôtes
- :closed_lock_with_key: Gestion des utilisateurs via Firebase

---

## :tools: Technologies utilisées

### Frontend
- Kotlin
- Android SDK
- Android Studio
- Gradle (Kotlin DSL)

### Backend & Services
- API personnelle développée avec **FastAPI (Python)**
- **Firebase** (authentification et services cloud)

---

## :gear: Installation

### Prérequis
- Android Studio
- Un émulateur Android ou un appareil physique
- Un projet Firebase configuré

### Étapes

```bash
git clone https://github.com/Lost4295/airbnb_app.git
```

1. Ouvrir le projet dans **Android Studio**
2. Attendre la synchronisation automatique de Gradle
3. Vérifier que toutes les dépendances sont correctement téléchargées
4. Configurer un émulateur Android ou connecter un appareil physique
5. Cliquer sur le bouton **Run :arrow_forward:** pour lancer l’application

---

## :arrow_forward: Exécution

L’application s’exécute actuellement uniquement via **Android Studio** :

- Lancement à l’aide du bouton **Run**
- Exécution sur un émulateur Android ou un appareil physique connecté

L’installation de l’application via un fichier APK pourra être ajoutée ultérieurement.

---

## :wrench: Configuration

- Les connexions à l’API FastAPI et aux services Firebase doivent être correctement configurées
- Les informations sensibles (clés API, URLs, tokens) doivent être stockées dans :
  - `gradle.properties`
  - les fichiers de configuration Firebase (`google-services.json`)

:warning: Les clés et informations sensibles ne doivent jamais être publiées dans le dépôt GitHub.

---

## :package: Structure du projet
```bash
airbnb_app/
├── app/ # Code source de l'application Android
├── gradle/ # Fichiers de configuration Gradle
├── build.gradle.kts # Configuration principale du projet
├── settings.gradle.kts # Configuration des modules
├── gradlew # Script de lancement Gradle (Unix)
├── gradlew.bat # Script de lancement Gradle (Windows)
└── README.md # Documentation du projet
```

---

## :test_tube: Tests

Les tests peuvent être exécutés directement depuis **Android Studio** :

- Tests unitaires
- Tests instrumentés Android

---

## :handshake: Contribution

Les contributions sont les bienvenues :

1. Forker le projet
2. Créer une branche (`feature/nom-de-la-fonctionnalite`)
3. Commit les modifications
4. Ouvrir une Pull Request

---

