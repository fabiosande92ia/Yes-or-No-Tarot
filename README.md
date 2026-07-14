# Yes or No Tarot

A minimalist, mystical Android application that randomly draws one Tarot card from a standard 78-card deck and determines a 'YES' or 'NO' answer based on the card's upright or reversed orientation.

## Features
- **Clean Architecture & Jetpack Compose**: Built using Kotlin, modern Jetpack Compose for the UI, and a clear Domain/Data/Presentation separation.
- **Card Interpretations**: Includes specific meanings for upright and reversed positions for all 78 Tarot cards.
- **3D Card Reveal**: A sleek card flip animation to reveal your outcome.
- **Compliance**: Contains an explicit disclaimer for entertainment purposes.

## Project Structure
- `app/src/main/java/com/yesornotarot`: Main source code directory.
  - `TarotCard.kt`: The Domain model representing a Tarot card.
  - `TarotRepository.kt`: The Data layer containing the 78 cards and a drawing mechanism.
  - `MainViewModel.kt`: Presentation layer state management.
  - `DeckScreen.kt`, `ResultScreen.kt`, `AboutScreen.kt`: Jetpack Compose UI screens.
  - `MainActivity.kt`: The Compose Navigation host entry point.

## How to Build the Signed App Bundle (AAB) for Play Store Release

To publish this app to the Google Play Store, you must build a signed Android App Bundle (.aab).

1. **Generate a Keystore (if you don't have one):**
   Run the following command via keytool:
   ```bash
   keytool -genkey -v -keystore release-key.keystore -alias release -keyalg RSA -keysize 2048 -validity 10000
   ```
   *Make sure to securely store the keystore file and its passwords.*

2. **Configure Signing in Gradle:**
   Update your `app/build.gradle.kts` to include the signing configuration, typically injecting secrets via a local `keystore.properties` file:

   ```kotlin
   android {
       signingConfigs {
           create("release") {
               storeFile = file("release-key.keystore")
               storePassword = "YOUR_STORE_PASSWORD"
               keyAlias = "release"
               keyPassword = "YOUR_KEY_PASSWORD"
           }
       }
       buildTypes {
           release {
               signingConfig = signingConfigs.getByName("release")
               isMinifyEnabled = true
               proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
           }
       }
   }
   ```

3. **Build the AAB:**
   From the root of the project, run:
   ```bash
   ./gradlew :app:bundleRelease
   ```
   The built AAB will be located at `app/build/outputs/bundle/release/app-release.aab`.

4. **Upload to Google Play Console:**
   Upload the `app-release.aab` file to the Google Play Console for your production or testing tracks.
