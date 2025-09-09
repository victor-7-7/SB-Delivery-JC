plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.compose.compiler)

    id("com.google.devtools.ksp")
}
android {
    namespace = "ru.skillbranch.sbdeliveryJC"
    compileSdk = 36

    defaultConfig {
        applicationId = "ru.skillbranch.sbdeliveryJC"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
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
        sourceCompatibility = JavaVersion.VERSION_24
        targetCompatibility = JavaVersion.VERSION_24
    }

    kotlin {
        jvmToolchain(24)
    }

    buildFeatures {
        compose = true
    }

    /*composeOptions {
        kotlinCompilerExtensionVersion = "1.5.15"
    }*/
}

// https://github.com/Ibotta/gradle-aspectj-pipeline-plugin
/*aopWeave {
    filter = "ru/skillbranch/sbdelivery"
}*/

dependencies {

    // CORE
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.activity.ktx)

    // LIFECYCLE, VIEWMODEL
    implementation(libs.androidx.lifecycle.viewmodel.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.savedstate)
//    implementation(libs.androidx.lifecycle.livedata.ktx)

    // MATERIAL
    implementation(libs.material)
//    implementation(libs.androidx.preference.ktx)

    // COROUTINES
    implementation(libs.kotlinx.coroutines.android)
    implementation(libs.kotlinx.coroutines.core)

    // ROOM
    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx)
    ksp(libs.androidx.room.compiler)

    //NETWORKING, RETROFIT, OKHTTP3
    implementation(libs.retrofit2.retrofit)
    implementation(libs.retrofit2.converter.gson)
    implementation(libs.moshi.kotlin)
    implementation(libs.converter.moshi)
    implementation(libs.okhttp3.okhttp)
    implementation(libs.okhttp3.logging.interceptor)

    // IMAGE LOADER
    implementation(libs.coil.compose)
    implementation(libs.coil.network)
    implementation(libs.coil.svg)

    // DI
    implementation(libs.hilt.android)
    ksp(libs.hilt.compiler)
    ksp(libs.androidx.hilt.compiler)
    implementation(libs.androidx.hilt.lifecycle.vm)

    // COMPOSE
    val composeBom = platform(libs.androidx.compose.bom)
    implementation(composeBom)
    testImplementation(composeBom)
    androidTestImplementation(composeBom)
    // Foundation (Border, Background, Box, Image, Scroll, ru.skillbranch.sbdelivery.screens.stuff.lablayouts.ui.getShapes, animations, etc.)
    implementation(libs.androidx.compose.foundation)
    // Compiler |old => implementation("androidx.compose.compiler:compiler")
    implementation(libs.kotlin.compose.compiler)
    implementation(libs.androidx.compose.ui)
    // Tooling support (Previews, etc.)
    implementation(libs.androidx.compose.ui.tooling)
    implementation(libs.androidx.compose.ui.tooling.preview)
    // Material Design
    implementation(libs.androidx.compose.material3)
    // Material design icons
    implementation(libs.androidx.compose.material.icons)
    implementation(libs.androidx.compose.material.icons.ext)
    // Add window size utils
    implementation(libs.androidx.compose.material3.adaptive)
    // Integration with activities
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.compose.runtime.livedata)
    // The constraintLayout-compose artifact has a different versioning than Jetpack Compose
    implementation(libs.androidx.constraintlayout.compose)
    // UI Tests
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.compose.ui.test.manifest)

    // AspectJ
    // https://jdvp.me/articles/Switching-AspectJ-Plugins-Android
    // I no longer recommend using AOP in Android
    // https://github.com/Ibotta/gradle-aspectj-pipeline-plugin
    implementation(libs.aspectj.rt)

    // stetho for debug db ???
    implementation(libs.stetho)

    // LEGACY ???
    implementation(libs.androidx.legacy.support.v4)

    // TEST
    testImplementation(libs.junit)
    androidTestImplementation(libs.mockito.core)
    androidTestImplementation(libs.dexmaker.mockito)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.espresso.contrib)
    androidTestImplementation(libs.androidx.core)
    androidTestImplementation(libs.androidx.runner)
    androidTestImplementation(libs.androidx.rules)
    androidTestImplementation(libs.testing.ktx)
    androidTestImplementation(libs.core.testing)
//    testImplementation 'junit:junit:4.13.2'
//    testImplementation 'org.jetbrains.kotlinx:kotlinx-coroutines-test:1.6.1'
//    testImplementation "io.mockk:mockk:1.12.0"
//    testImplementation 'app.cash.turbine:turbine:0.4.1'
//    testImplementation "com.google.dagger:hilt-android-testing:$hilt_version"
//    // https://truth.dev/
//    testImplementation "com.google.truth:truth:1.1.3"
//
//    androidTestImplementation 'androidx.test.ext:junit:1.1.3'
//    androidTestImplementation 'androidx.test.espresso:espresso-core:3.4.0'
//    kaptTest "com.google.dagger:hilt-compiler:$hilt_version"
}

/*targets.configureEach {
    testTask {
        testLogging {
            exceptionFormat("full")
            events("failed", "passed")
            info.events("failed")
            showExceptions(true)
            showCauses(true)
            showStackTraces(true)
            info.exceptionFormat("full")
        }
    }
}*/

/*tasks.withType<Test> {
    testLogging {
        exceptionFormat "full"
        events "failed", "passed"
        info.events "failed"
        showExceptions true
        showCauses true
        showStackTraces true
        info.exceptionFormat "full"
    }
}*/
