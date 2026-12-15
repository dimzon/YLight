# YLight R8 rules.
#
# The vendored MediaServiceCore DTOs are populated by PathBinder via reflection:
# it enumerates declared fields, reads @JsonPath annotations and instantiates the
# model class with newInstance(). R8 must therefore keep the annotated fields,
# their generic signatures and the no-arg constructors.

-keepattributes Signature,*Annotation*,EnclosingMethod,InnerClasses

-keep @interface com.ylight.app.core.jsonpath.JsonPath { *; }
-keep @interface com.ylight.app.core.jsonpath.JsonPaths { *; }

-keepclassmembers class com.ylight.app.core.model.** {
    <fields>;
    <init>();
}

# Keep the reflector itself and its annotation lookups.
-keep class com.ylight.app.core.jsonpath.PathBinder { *; }

# Transpiled EEL programs for the bundled AVS/Milk presets are loaded
# reflectively by GeneratedEel: Class.forName("com.ylight.app.player
# .gen.AvsGenNNN") followed by the static register(Map) method. The
# gen classes are referenced only by those string names, so without
# these keeps R8 strips/renames them; the reflective load then fails
# silently and every preset falls back to no-op EEL code (verified:
# release dex contained zero gen class descriptors before this rule).
-keep class com.ylight.app.player.gen.AvsGen* { *; }
-keep class com.ylight.app.player.gen.MilkGen* { *; }

# Rhino (TV player n transform). It loads classes and message bundles by
# name; shrinking by usage breaks it at runtime (verified with R8).
-keep class org.mozilla.javascript.** { *; }
-dontwarn jdk.dynalink.**
-dontwarn java.beans.**
-dontwarn javax.script.**
