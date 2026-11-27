# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.

# For more details, see
#   https://developer.android.com/studio/build/shrink-code.html

# Keep Application class
-keep class com.nova.assistant.NovaApp { *; }

# Keep security classes
-keep class com.nova.assistant.security.SecureDataManager { *; }

# Keep model classes
-keep class com.nova.assistant.model.** { *; }

# Keep ViewModels and Activities
-keep class com.nova.assistant.ui.** { *; }

# Keep AI providers
-keep class com.nova.assistant.ai.** { *; }

# Retrofit and Gson
-keep class com.squareup.retrofit2.** { *; }
-keep class com.google.gson.** { *; }

# OkHttp
-keep class okhttp3.** { *; }
-keep interface okhttp3.** { *; }

# AndroidX
-keep class androidx.** { *; }

# Keep R class
-keep class com.nova.assistant.R { *; }
-keep class com.nova.assistant.R$* { *; }

# Keep BuildConfig
-keep class com.nova.assistant.BuildConfig { *; }

# Keep Serializable classes
-keepclassmembers class * implements java.io.Serializable {
    static final long serialVersionUID;
    private static final java.io.ObjectStreamField[] serialPersistentFields;
    private void writeObject(java.io.ObjectOutputStream);
    private void readObject(java.io.ObjectInputStream);
    java.lang.Object writeReplace();
    java.lang.Object readResolve();
}

# Keep enum classes
-keepclassmembers enum * {
    public static **[] values();
    public static ** valueOf(java.lang.String);
}

# Keep native methods
-keepclasseswithmembernames class * {
    native <methods>;
}

# Keep MIUI/Xiaomi specific
-keep class com.xiaomi.** { *; }
-keep class miui.** { *; }

# Prevent obfuscation of annotated methods
-keep @interface androidx.annotation.Keep
