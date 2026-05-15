# Add project specific ProGuard rules here.
# By default, the flags in this file are appended to flags specified
# in /usr/local/android-sdk/tools/proguard/proguard-android.txt

-keep class com.example.virasatnamma.model.** { *; }
-keep class com.google.firebase.** { *; }
-keep class com.google.mlkit.** { *; }
-dontwarn com.google.firebase.**
-dontwarn com.google.mlkit.**
