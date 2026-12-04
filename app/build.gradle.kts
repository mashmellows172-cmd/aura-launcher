plugins {
    id("androidx.baselineprofile")
    id("com.google.devtools.ksp")
    id("com.android.application")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "dev.senda.launcher"
    compileSdk = 37

    defaultConfig {
        applicationId = "dev.senda.launcher"
        minSdk = 29
        targetSdk = 37
        manifestPlaceholders["auraAppLabel"] = "@string/app_name"
        manifestPlaceholders["auraMediaLabel"] = "Aura · Reproducción multimedia"
        manifestPlaceholders["auraGestureLabel"] = "@string/notification_shortcut_label"
        versionCode = 118
        versionName = "0.84.0-beta118"
    }

    buildTypes {
        debug {
            applicationIdSuffix = ".debug"
            versionNameSuffix = "-debug"
        }
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
        create("performance") {
            initWith(getByName("release"))
            applicationIdSuffix = ".benchmark"
            isDebuggable = false
            signingConfig = getByName("debug").signingConfig
            matchingFallbacks += listOf("release")
        }
        create("beta") {
            initWith(getByName("release"))
            val sideBySide = providers.gradleProperty("auraSideBySide").orNull == "true"
            val sideBySideSuffix = providers.gradleProperty("auraSideBySideSuffix").orNull
                ?.takeIf { it.matches(Regex("\\.[A-Za-z][A-Za-z0-9_]*")) } ?: ".local"
            applicationIdSuffix = if (sideBySide) sideBySideSuffix else ".debug"
            if (sideBySide) {
                val local118 = sideBySideSuffix == ".local118"
                manifestPlaceholders["auraAppLabel"] = if (local118) "@string/app_name_local_118" else "@string/app_name_local"
                manifestPlaceholders["auraMediaLabel"] = if (local118) "@string/media_service_label_local_118" else "@string/media_service_label_local"
                manifestPlaceholders["auraGestureLabel"] = if (local118) "@string/notification_shortcut_label_local_118" else "@string/notification_shortcut_label_local"
            }
            isDebuggable = false
            isMinifyEnabled = true
            signingConfig = getByName("debug").signingConfig
            matchingFallbacks += listOf("release")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    buildFeatures { compose = true }
}

// Opt in for non-debug diagnostics. Run assembleBeta/assembleRelease with this property.
composeCompiler {
    if (providers.gradleProperty("composeCompilerReports").orNull == "true") {
        reportsDestination = layout.buildDirectory.dir("compose_compiler")
        metricsDestination = layout.buildDirectory.dir("compose_compiler")
    }
}

ksp { arg("room.schemaLocation", "$projectDir/schemas") }

baselineProfile { automaticGenerationDuringBuild = false }

dependencies {
    baselineProfile(project(":baselineprofile"))
    implementation("androidx.profileinstaller:profileinstaller:1.4.1")
    implementation("androidx.room:room-runtime:2.8.4")
    implementation("androidx.room:room-ktx:2.8.4")
    ksp("androidx.room:room-compiler:2.8.4")
    val composeBom = platform("androidx.compose:compose-bom:2025.05.00")
    implementation(composeBom)
    androidTestImplementation(composeBom)

    implementation("androidx.core:core-ktx:1.19.1")
    implementation("androidx.activity:activity-compose:1.13.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.11.0")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.11.0")
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.11.0")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.11.0")
    implementation("androidx.datastore:datastore-preferences:1.2.1")

    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-core")
    debugImplementation("androidx.compose.ui:ui-tooling")
    testImplementation("junit:junit:4.13.2")
}






