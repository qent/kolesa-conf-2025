plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "kz.kolesa.qa.stub"
    compileSdk = 34

    defaultConfig {
        applicationId = "kz.kolesa.qa.stub"
        minSdk = 24
        targetSdk = 34
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        getByName("debug") {
            isMinifyEnabled = false
        }
        getByName("release") {
            isMinifyEnabled = false
            isDebuggable = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    buildFeatures {
        buildConfig = false
    }

    packaging {
        resources.excludes += "META-INF/{AL2.0,LGPL2.1}"
    }
}

dependencies {
    androidTestImplementation("androidx.test.ext:junit:1.2.1")
    androidTestImplementation("androidx.test:runner:1.6.2")
    androidTestImplementation("androidx.test:rules:1.6.1")
    androidTestImplementation("androidx.test.uiautomator:uiautomator:2.3.0")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.6.1")
    androidTestImplementation("org.hamcrest:hamcrest-library:2.2")
}

val installTargetApp by tasks.registering(Exec::class) {
    group = "verification"
    description = "Installs the target APK split set using adb install-multiple"
    val apkDir = rootProject.layout.projectDirectory.dir("app_extracted")
    val allApks = apkDir.asFileTree.matching { include("*.apk") }
        .files
        .sortedBy { it.name }

    if (allApks.isEmpty()) {
        throw GradleException("No APK files found under ${apkDir.asFile.absolutePath}")
    }

    val baseApks = allApks.filterNot { it.name.startsWith("config") || it.name.startsWith("split") }
    if (baseApks.isEmpty()) {
        throw GradleException("Unable to locate a base APK (non-config) under ${apkDir.asFile.absolutePath}")
    }

    val orderedApks = baseApks + (allApks - baseApks)

    commandLine = listOf("adb", "install-multiple", "-r") + orderedApks.map { it.absolutePath }
}

tasks.matching { it.name.startsWith("connected") && it.name.endsWith("AndroidTest") }
    .configureEach { dependsOn(installTargetApp) }
