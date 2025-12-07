plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.example.episoftapp"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.episoftapp"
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

    // --- DEPENDENCIAS DEL PROTOTIPO MVVM (VISTAS TRADICIONALES/XML) ---

    // UI/Layout Base (Necesarias para usar layouts XML)
    implementation("androidx.appcompat:appcompat:1.6.1") // Si no está en libs
    implementation("com.google.android.material:material:1.11.0") // Si no está en libs
    implementation("androidx.constraintlayout:constraintlayout:2.1.4") // Si no está en libs

    // Dependencias de Arquitectura (ViewModel y LiveData)
    // Se necesitan para el patrón MVVM y la sintaxis by viewModels()
    implementation("androidx.activity:activity-ktx:1.8.2") // Necesario para by viewModels()
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.7.0")

    // RecyclerView (Para la ListaProductosActivity)
    implementation("androidx.recyclerview:recyclerview:1.3.2")

    // CardView (Usado en item_producto.xml)
    implementation("androidx.cardview:cardview:1.0.0")


    // --- DEPENDENCIAS ORIGINALES (Compose y KTX) ---

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)

    // (Mantengo las de Compose aunque no las uses en las Views por ahora)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)

    // Testing
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}