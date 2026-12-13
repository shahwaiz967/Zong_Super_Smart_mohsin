# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.
#
# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

# Preserve line numbers for readable Play Console crash stack traces
# while hiding original source file names.
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile

# Keep Gson model deserialized via reflection from assets/totalips.json
-keep class com.quick.sim.packages.hub.ui.fourg.utils.TotalIps { *; }
