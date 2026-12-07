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
