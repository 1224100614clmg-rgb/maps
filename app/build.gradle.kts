plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("com.google.android.libraries.mapsplatform.secrets-gradle-plugin")
    id("org.jetbrains.kotlin.plugin.compose")
    id("com.google.devtools.ksp")
}

android {
    namespace = "com.clmg.doloreshidalgoturismo"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.clmg.doloreshidalgoturismo"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        // ✅ Solo deja esto si lo necesitas:
        buildConfigField("String", "BASE_URL", "\"https://api.example.com/\"")
    }


    // ✅ HABILITAR buildFeatures.buildConfig
    buildFeatures {
        compose = true
        buildConfig = true  // ← Agregar esta línea
    }

    composeOptions {
        kotlinCompilerExtensionVersion = "1.6.13"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlin {
        compilerOptions {
            jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
        }
    }

    java {
        toolchain {
            languageVersion.set(JavaLanguageVersion.of(17))
        }
    }

}

kotlin {
    jvmToolchain(17)
}

secrets {
    defaultPropertiesFileName = "local.properties"
    ignoreList.add("sdk.dir") // evita errores por la ruta del SDK
}

dependencies {
    // Jetpack Compose
    implementation(platform("androidx.compose:compose-bom:2024.02.00"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.activity:activity-compose:1.8.2")
    implementation("androidx.compose.material:material-icons-extended") // ✅ ← Agregado

    implementation("com.google.android.material:material:1.13.0")
    implementation("javax.inject:javax.inject:1")

    // Google Maps para Compose
    implementation("com.google.maps.android:maps-compose:6.12.1")
    implementation("com.google.android.gms:play-services-maps:19.2.0")

    // Room Database
    implementation ("androidx.room:room-runtime:2.8.3")
    ksp ("androidx.room:room-compiler:2.8.3")
    implementation ("androidx.room:room-ktx:2.8.3")
    implementation("androidx.room:room-paging:2.8.3") // Asegúrate de usar la misma versión que room-runtime


    // ViewModel y LiveData
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.9.4")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.7.0")
    testImplementation("junit:junit:4.13.2")

    implementation("androidx.paging:paging-runtime-ktx:3.3.6") // Usa la última versión estable
    // Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.10.2")
}
