plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.hilt.android)   // ✅ ADD THIS
    alias(libs.plugins.google.services) // ✅ Firebase
    alias(libs.plugins.kotlin.serialization)
    id("org.jetbrains.kotlin.kapt")
}

android {
    namespace = "com.appyeditors.smartbundle"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.appyeditors.smartbundle"
        minSdk = 24
        targetSdk = 36
        versionCode = 8
        versionName = "8.0-c"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
    base.archivesName.set("Zong_Super_smart_${defaultConfig.versionName}")

        buildTypes {
            release {
                isMinifyEnabled = true
                isShrinkResources = true
                proguardFiles(
                    getDefaultProguardFile("proguard-android-optimize.txt"),
                    "proguard-rules.pro"
                )

                resValue("string", "app_id", "ca-app-pub-8108236472986627~8238620345")
                resValue("string", "collapsible_banner_id", "ca-app-pub-8108236472986627/8514469434")
                resValue("string", "interstitial_id", "ca-app-pub-8108236472986627/9639848849")
                resValue("string", "native_id", "ca-app-pub-8108236472986627/3262142758")
                resValue("string", "app_open_id", "ca-app-pub-8108236472986627/2795093100")

                resValue("string", "facebook_banner_id", "2179120845889599_2179122875889396")
                resValue("string", "facebook_native_banner_id", "2179120845889599_2179122982556052")
                resValue("string", "facebook_inter_id", "2179120845889599_2179122875889396")
                resValue("string", "facebook_native_id", "IMG_16_9_APP_INSTALL#YOUR_PLACEMENT_ID")
                resValue("string", "facebook_reward_ads", "IMG_16_9_APP_INSTALL#YOUR_PLACEMENT_ID")
                resValue("string", "facebook_app_id", "2179120845889599")
                resValue("string", "facebook_client_token", "89599")
            }

            debug {
                isMinifyEnabled = false
                proguardFiles(
                    getDefaultProguardFile("proguard-android-optimize.txt"),
                    "proguard-rules.pro"
                )

                resValue("string", "app_id", "ca-app-pub-3940256099942544~3347511713")
                resValue("string", "collapsible_banner_id", "ca-app-pub-3940256099942544/2014213617")
                resValue("string", "interstitial_id", "ca-app-pub-3940256099942544/1033173712")
                resValue("string", "native_id", "ca-app-pub-3940256099942544/2247696110")
                resValue("string", "app_open_id", "ca-app-pub-3940256099942544/9257395921")

                resValue("string", "facebook_banner_id", "IMG_16_9_APP_INSTALL#YOUR_PLACEMENT_ID")
                resValue("string", "facebook_native_banner_id", "IMG_16_9_APP_INSTALL#YOUR_PLACEMENT_ID")
                resValue("string", "facebook_inter_id", "IMG_16_9_APP_INSTALL#YOUR_PLACEMENT_ID")
                resValue("string", "facebook_native_id", "IMG_16_9_APP_INSTALL#YOUR_PLACEMENT_ID")
                resValue("string", "facebook_reward_ads", "IMG_16_9_APP_INSTALL#YOUR_PLACEMENT_ID")
                resValue("string", "facebook_app_id", "1234")
                resValue("string", "facebook_client_token", "56789")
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
        viewBinding = true
        dataBinding = true
        buildConfig = true
    }
}

dependencies {

    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)


    implementation("androidx.lifecycle:lifecycle-extensions:2.2.0")
    implementation("com.google.android.gms:play-services-location:19.0.1")
    implementation ("com.google.android.gms:play-services-ads:23.2.0")
    implementation("com.intuit.sdp:sdp-android:1.1.0")
    implementation("com.intuit.ssp:ssp-android:1.1.0")


    implementation("com.facebook.android:audience-network-sdk:6.+")
    implementation("androidx.lifecycle:lifecycle-extensions:2.2.0")

    //Dagger-hilt
    implementation(libs.hilt.android)
    kapt(libs.hilt.compiler)


    implementation ("com.github.bumptech.glide:glide:5.0.5")
    kapt ("com.github.bumptech.glide:compiler:5.0.5")

    implementation("com.github.stealthcopter:AndroidNetworkTools:0.4.5.3")
    implementation("com.github.anastr:speedviewlib:1.6.1")
    implementation("com.squareup.okhttp3:okhttp:5.3.2")
    implementation("com.jakewharton.timber:timber:5.0.1")
    implementation("com.google.code.gson:gson:2.13.2")
    implementation("com.tbuonomo:dotsindicator:5.1.0")
    implementation("androidx.swiperefreshlayout:swiperefreshlayout:1.2.0")

    implementation("com.airbnb.android:lottie:6.7.1")
    implementation("pub.devrel:easypermissions:3.0.0")

    // Firebase
    implementation(platform(libs.firebase.bom))
    implementation(libs.firebase.config)
    implementation(libs.firebase.analytics)

    // UMP Consent
    implementation(libs.ump)

    // Kotlinx Serialization
    implementation(libs.kotlinx.serialization.json)

}