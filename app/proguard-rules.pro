# Keep JNI native bridge methods intact under R8
-keepclasseswithmembernames class * {
    native <methods>;
}
-keep class com.holdemgto.app.engine.HoldemNativeBridge { *; }

# Keep Room entities & generated database classes
-keep class com.holdemgto.app.data.db.** { *; }
-keep class * extends androidx.room.RoomDatabase
-dontwarn androidx.room.**

# Keep Kotlin coroutines metadata
-keepnames class kotlinx.coroutines.internal.MainDispatcherFactory {}
-keepnames class kotlinx.coroutines.CoroutineExceptionHandler {}
