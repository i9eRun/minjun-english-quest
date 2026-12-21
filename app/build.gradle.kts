import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.kotlin.serialization)
}

val appVersionCode = providers.gradleProperty("appVersionCode")
    .orElse(providers.environmentVariable("APP_VERSION_CODE"))
    .map { it.toInt() }
    .orElse(1)

val appVersionName = providers.gradleProperty("appVersionName")
    .orElse(providers.environmentVariable("APP_VERSION_NAME"))
    .orElse("1.0.0")

val githubOwner = providers.gradleProperty("githubOwner")
    .orElse(providers.environmentVariable("UPDATE_HUB_OWNER"))
    .orElse(providers.environmentVariable("GITHUB_REPOSITORY_OWNER"))
    .orElse("i9eRun")

val githubRepo = providers.gradleProperty("githubRepo")
    .orElse(providers.environmentVariable("UPDATE_HUB_REPO"))
    .orElse("app-releases")

val updateAppId = providers.gradleProperty("updateAppId")
    .orElse(providers.environmentVariable("UPDATE_APP_ID"))
    .orElse("minjun-english-quest")

android {
    namespace = "com.minjun.englishquest"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.minjun.englishquest"
        // 포켓몬 키즈폰 1세대(갤럭시 XCover 5, Android 11) ~ 최신 파이리 에디션(Android 15+) 전 기종 호환
        minSdk = 28
        targetSdk = 35
        versionCode = appVersionCode.get()
        versionName = appVersionName.get()

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }

        buildConfigField("String", "GITHUB_OWNER", "\"${githubOwner.get()}\"")
        buildConfigField("String", "GITHUB_REPO", "\"${githubRepo.get()}\"")
        buildConfigField("String", "UPDATE_APP_ID", "\"${updateAppId.get()}\"")
    }

    signingConfigs {
        create("release") {
            val keystoreFilePath = System.getenv("KEYSTORE_PATH")
            if (!keystoreFilePath.isNullOrBlank() && file(keystoreFilePath).exists()) {
                storeFile = file(keystoreFilePath)
                storePassword = System.getenv("KEYSTORE_PASSWORD")
                keyAlias = System.getenv("KEY_ALIAS")
                keyPassword = System.getenv("KEY_PASSWORD")
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            val releaseConfig = signingConfigs.getByName("release")
            signingConfig = if (releaseConfig.storeFile != null) {
                releaseConfig
            } else {
                signingConfigs.getByName("debug")
            }
        }
        debug {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    implementation(libs.androidx.material.icons.extended)
    implementation(libs.androidx.navigation.compose)
    implementation(libs.kotlinx.serialization.json)
    implementation(libs.kotlinx.coroutines.android)
    implementation(libs.okhttp)

    testImplementation(libs.junit)
    debugImplementation(libs.androidx.ui.tooling)
}
