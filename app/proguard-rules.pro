# Kotlin serialization
-keepattributes *Annotation*, InnerClasses
-dontnote kotlinx.serialization.AnnotationsKt
-keepclassmembers class kotlinx.serialization.json.** { *** Companion; }
-keepclasseswithmembers class kotlinx.serialization.json.** { kotlinx.serialization.KSerializer serializer(...); }
-keep,includedescriptorclasses class com.legends.game.**$$serializer { *; }
-keepclassmembers class com.legends.game.** { *** Companion; }
-keepclasseswithmembers class com.legends.game.** { kotlinx.serialization.KSerializer serializer(...); }

# Hilt
-keep class dagger.hilt.** { *; }
-keep class javax.inject.** { *; }

# Google Play Games
-keep class com.google.android.gms.games.** { *; }

# Play Billing
-keep class com.android.billingclient.** { *; }

# DataStore
-keep class androidx.datastore.** { *; }

# Keep domain models
-keep class com.legends.game.domain.model.** { *; }
