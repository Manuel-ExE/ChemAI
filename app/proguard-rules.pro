# ChemAI (native) — ProGuard/R8 rules

# Keep line numbers helpful for crash reports but hide the original source file name.
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile

# Kotlin metadata
-keep class kotlin.Metadata { *; }

# Room generates implementations reflectively referenced via the annotation processor output;
# these are kept automatically, but keep entity/dao names stable for clarity.
-keep class com.chemai.learn.data.local.** { *; }

# org.json is part of the Android platform; nothing to keep.

# Compose: default rules shipped with the Compose runtime/UI AARs handle this.
