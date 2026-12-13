# R8 rules for the release build (Flutter adds its own on top).

# Conscrypt's pre-Lollipop socket adapters reference platform classes that
# don't exist on minSdk 26; those paths are never reached.
-dontwarn com.android.org.conscrypt.SSLParametersImpl
-dontwarn org.apache.harmony.xnet.provider.jsse.SSLParametersImpl

# 不打扰模式: the privileged process is started by class name, outside R8's
# view (Shizuku UserService, `app_process … PrivilegedDisplayMain` over self-ADB),
# and talks to the app through a hand-written Binder and Parcel/Bundle protocol.
-keep class io.github.ouy09103.dsh_go_root.phone.background.** { *; }

# Independent Shizuku service and self-ADB/app_process command entry points.
-keep class io.github.ouy09103.dsh_go_root.phone.shell.** { *; }

# The one-attempt self-update UserService is loaded by Shizuku outside R8 references.
-keep class io.github.ouy09103.dsh_go_root.update.privileged.** { *; }

# Independent Shizuku service and self-ADB/app_process command entry points.
-keep class io.github.ouy09103.dsh_go_root.phone.shell.** { *; }

# The one-attempt self-update UserService is loaded by Shizuku outside R8 references.
-keep class io.github.ouy09103.dsh_go_root.update.privileged.** { *; }

# ONNX JNI looks up exception/value classes and constructors by their original names.
# Without these, an inference error aborts the process instead of throwing OrtException.
-keep class ai.onnxruntime.** { *; }

# Bouncy Castle is only called directly (the ADB certificate in phone.background,
# libadb's pairing cipher) and no BC provider is registered, so R8 keeps what those
# reach. libadb-android looks Conscrypt up by name for TLS and pairing key export.
-dontwarn org.bouncycastle.**
-keep class org.conscrypt.** { *; }
-keep class io.github.muntashirakon.adb.** { *; }

# The root helper is started by name (`su -c "CLASSPATH=<apk> app_process /system/bin
# io.github.ouy09103.dsh_go_root.root.RootHelperMain"`), which R8 cannot see. Renaming the class
# would make every root command fail with "class not found"; keeping it whole also keeps the
# `main` entry point and the org.json/Base64 calls it makes on the root side.
-keep class io.github.ouy09103.dsh_go_root.root.RootHelperMain { *; }
