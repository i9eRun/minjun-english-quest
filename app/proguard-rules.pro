# Keep Kotlin serialization models
-keepattributes *Annotation*, InnerClasses
-dontnote kotlinx.serialization.AnnotationsKt

-keepclassmembers class kotlinx.serialization.json.** {
    *** Companion;
}
-keepclasseswithmembers class kotlinx.serialization.json.** {
    kotlinx.serialization.KSerializer serializer(...);
}
-keep,includedescriptorclasses class com.minjun.englishquest.model.**$$serializer { *; }
-keep,includedescriptorclasses class com.minjun.englishquest.update.**$$serializer { *; }
-keepclassmembers class com.minjun.englishquest.model.** {
    *** Companion;
}
-keepclassmembers class com.minjun.englishquest.update.** {
    *** Companion;
}
-dontwarn okhttp3.**
-dontwarn okio.**

-keepclasseswithmembers class com.minjun.englishquest.model.** {
    kotlinx.serialization.KSerializer serializer(...);
}
