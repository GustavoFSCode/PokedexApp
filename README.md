<h1 align="center">Pokédex</h1>

<p align="center">
Browse, search, and explore Pokémon in a native Android app with a bundled offline catalog. <br/>
</p>

<p align="center">
  <a href="https://github.com/GustavoFSCode/PokedexApp/actions/workflows/android.yml"><img alt="Android CI status" src="https://github.com/GustavoFSCode/PokedexApp/actions/workflows/android.yml/badge.svg?branch=main"></a>
  <a href="LICENSE"><img alt="MIT license" src="https://img.shields.io/badge/License-MIT-blue.svg"></a>
</p>

<br>

<p align="center">
  <img alt="Pokédex app showing the catalog, a search for char, and Charmander's details" src=".github/banner-pokedex-en-us.png" width="100%">
</p>

## 🚀 Technologies

- Kotlin and the Android SDK
- XML layouts, AppCompat, Material Components, ConstraintLayout, and RecyclerView
- Gradle, Android Gradle Plugin, JUnit 4, and GitHub Actions

## 💻 Project

Pokédex is a native Android learning project from Escola Nova Era Tech. It includes nine Pokémon in a local catalog and uses bundled artwork, so the app works offline.

### Features and applied concepts

- Browse Pokémon by name, Pokédex number, image, and color-coded type chips.
- Filter the list as you type. Search matches part of a name regardless of case. Clear the query to restore the catalog.
- Open a Pokémon's details to see its description, height, weight, and six base stats with color-coded bars.
- The catalog uses RecyclerView with ListAdapter and DiffUtil. The detail screen receives the selected Pokémon ID through an explicit intent.

Type `char` and tap Charmander. Its entry shows `#004`, height `0,6m`, weight `8.5kg`, and 39 HP. The app displays height with a decimal comma and weight with a decimal point.

## ▶️ Running the project

### Prerequisites

- Android Studio with support for Android Gradle Plugin 9.4.1.
- Android SDK Platform 37.0 and JDK 25 for the Gradle daemon. The project uses the Gradle 9.6.0 wrapper.
- An emulator or Android device with API level 24 or later.

### Clone the repository

```bash
git clone https://github.com/GustavoFSCode/PokedexApp.git
cd PokedexApp
```

Open the project in Android Studio, sync Gradle, select a device, and click **Run**. To install from the terminal, use the wrapper.

```bash
bash ./gradlew :app:installDebug
```

```powershell
.\gradlew.bat :app:installDebug
```

After installing from the terminal, open **Pokédex** from the device's app launcher.

## 🧪 Tests and continuous integration

```bash
bash ./gradlew :app:testDebugUnitTest :app:assembleDebug
```

```powershell
.\gradlew.bat :app:testDebugUnitTest :app:assembleDebug
```

JVM tests cover blank queries, case-insensitive partial matches, empty search results, and valid and invalid Pokémon IDs. UI navigation can be checked on an emulator or Android device. Gradle writes the HTML test report to `app/build/reports/tests/testDebugUnitTest/index.html`.

GitHub Actions runs the JVM tests and builds the debug APK on pushes to `main`, pull requests targeting `main`, version tags, and manual runs.

## 📦 Demo APK

The local build produces `app/build/outputs/apk/debug/app-debug.apk`. Install it on Android API 24 or later with `adb install -r app/build/outputs/apk/debug/app-debug.apk`. An existing installation signed with a different key must be removed before installing this debug-signed build. Uninstalling clears that installation's app data.

Successful [Actions runs](https://github.com/GustavoFSCode/PokedexApp/actions/workflows/android.yml) provide a `pokedex-demo` artifact containing `Pokedex-demo.apk` and its SHA-256 checksum. Sign in to GitHub and extract the downloaded archive. Versioned downloads appear on the [Releases page](https://github.com/GustavoFSCode/PokedexApp/releases) after a new version tag passes the build and publishes successfully.

## 👤 Author

Android project developed by Gustavo Ferreira as part of Escola Nova Era Tech training. [GitHub profile](https://github.com/GustavoFSCode)

## 📄 License

The project code and documentation are available under the [MIT License](LICENSE). Dependencies retain their own licenses. Pokémon artwork and branding belong to their respective rights holders and are outside the scope of the MIT license.
