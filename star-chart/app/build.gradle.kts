plugins {
    id("com.android.application")
}

android {
    namespace = "com.starchart.watchface"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.starchart.watchface"
        minSdk = 33          // Watch Face Format needs Wear OS 4+
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            // Signed with the debug key so you can sideload it without setting up a keystore
            signingConfig = signingConfigs.getByName("debug")
        }
    }
}
