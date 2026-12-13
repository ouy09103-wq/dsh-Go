package io.github.ouy09103.dsh_go_root.performance

import android.content.Context

// Probe data is already available; the finite scheduling barrier is after read,
// before Handler enqueues its callback. No never-resolving probe is substituted.
class DeviceProfile
object DevicePerformance {
    fun read(context: Context): DeviceProfile = DeviceProfile()
}
object PerformancePolicy {
    fun autoStart(context: Context, profile: DeviceProfile): Boolean =
        context.getSharedPreferences("FlutterSharedPreferences", Context.MODE_PRIVATE)
            .getBoolean("flutter.auto_start_local", true)
}
