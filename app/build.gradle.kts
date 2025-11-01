// app/build.gradle.kts
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("com.google.android.libraries.mapsplatform.secrets-gradle-plugin")
}

android {
    namespace = "mx.edu.utng.arg.doloreshidalgoturismo"
    compileSdk = 36

    defaultConfig {
        applicationId = "mx.edu.utng.arg.doloreshidalgoturismo"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
    }
}

dependencies {

    implementation(libs.androidx.navigation.runtime.android)
    dependencies {
        // Jetpack Compose
        implementation(platform("androidx.compose:compose-bom:2024.02.00"))
        implementation("androidx.compose.ui:ui")
        implementation("androidx.compose.material3:material3")
        implementation("androidx.compose.ui:ui-tooling-preview")
        debugImplementation("androidx.activity:activity-compose:1.8.2")

        // Google Maps para Compose
        implementation("com.google.maps.android:maps-compose:4.3.3")
        implementation("com.google.android.gms:play-services-maps:18.2.0")

        // Room Database (para guardar los marcadores)
        implementation("androidx.room:room-runtime:2.6.1")
        implementation("androidx.room:room-ktx:2.6.1")
        annotationProcessor("androidx.room:room-compiler:2.6.1")

        // ViewModel y LiveData
        implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0")
        implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.7.0")

        // Coroutines (para operaciones asincronas)
        implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
        dependencies {

            // ... otras dependencias que ya tengas

            // Google Maps Compose
            implementation("com.google.maps.android:maps-compose:3.0.0")
            // Asegúrate de usar la versión más reciente si la 3.0.0 no funciona

            // Google Services (si ya lo agregaste en la configuración inicial)
            // No es una dependencia, es un plugin

            // Si tienes errores de "implementation not found" para las Icons de Material3,
            // asegúrate de tener las dependencias de Compose Material3:
            implementation("androidx.compose.material3:material3")
            implementation("androidx.compose.ui:ui-tooling-preview")
            implementation("androidx.compose.material:material-icons-extended")

            // ...
        }
    }
}