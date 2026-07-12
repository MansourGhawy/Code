# ==============================================================================
# SECURE SHIELD - AGGRESSIVE R8 / PROGUARD OBFUSCATION RULES
# ==============================================================================

# 1. Code Shrinking & Optimization
-optimizationpasses 5
-allowaccessmodification
-mergeinterfacesattacks

# 2. Advanced Structural Obfuscation (Package Flattening)
# Scramble internal structures by packaging all classes into a flat, cryptic namespace
-repackageclasses 'com.example.secure'
-flattenpackagehierarchy 'com.example.secure'

# 3. Maximum Metadata Stripping
# Completely remove debugging symbols, variables, source file mapping, and signatures
-keepattributes !SourceFile,!LineNumberTable,!LocalVariableTable,!LocalVariableTypeTable

# Renaming Source Files to make stacktraces unreadable
-renamesourcefileattribute 'SecureApp'

# 4. Remove system logging to prevent string leaks
# Removes Log calls at compile-time so hackers cannot find logs or print key information
-assumenosideeffects class android.util.Log {
    public static boolean isLoggable(java.lang.String, int);
    public static int v(...);
    public static int d(...);
    public static int i(...);
    public static int w(...);
    public static int e(...);
}

# 5. Core Jetpack Compose & Android Preservation
# Keep entry points and system frameworks intact while obfuscating all custom logic
-keep class androidx.compose.** { *; }
-keep class com.example.MainActivity { *; }
-keep class com.example.ui.theme.** { *; }
-keep public class * extends android.app.Activity
-keep public class * extends android.app.Application

# Ensure repository and serialized assets do not break but are kept protected
-keepclassmembers class * extends androidx.lifecycle.ViewModel {
    public <init>(...);
}
