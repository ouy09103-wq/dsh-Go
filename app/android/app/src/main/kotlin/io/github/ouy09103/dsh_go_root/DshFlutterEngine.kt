package io.github.ouy09103.dsh_go_root

import android.content.Context
import io.flutter.embedding.engine.FlutterEngine
import io.flutter.embedding.engine.FlutterEngineCache
import io.flutter.embedding.engine.dart.DartExecutor
import io.flutter.plugin.common.MethodChannel
import io.github.ouy09103.dsh_go_root.files.FilesPlugin
import io.github.ouy09103.dsh_go_root.links.LinksPlugin
import io.github.ouy09103.dsh_go_root.notify.NotifyPlugin
import io.github.ouy09103.dsh_go_root.phone.PhonePlugin
import io.github.ouy09103.dsh_go_root.remote.RemoteBackgroundService
import io.github.ouy09103.dsh_go_root.runtime.RuntimePlugin
import io.github.ouy09103.dsh_go_root.share.SharePlugin
import io.github.ouy09103.dsh_go_root.shortcuts.ShortcutsPlugin
import io.github.ouy09103.dsh_go_root.update.UpdatePlugin
import io.github.ouy09103.dsh_go_root.voice.VoicePlugin

/** Activity and the companion service own leases on this same process engine. */
object DshFlutterEngine {
    const val ENGINE_ID = "dsh-main"

    @Synchronized
    fun getOrCreate(context: Context): FlutterEngine {
        val cache = FlutterEngineCache.getInstance()
        cache.get(ENGINE_ID)?.let { return it }
        val appContext = context.applicationContext
        return FlutterEngine(appContext).also { engine ->
            val runtime = RuntimePlugin()
            engine.plugins.add(runtime)
            engine.plugins.add(PhonePlugin())
            engine.plugins.add(NotifyPlugin())
            engine.plugins.add(FilesPlugin())
            engine.plugins.add(LinksPlugin())
            engine.plugins.add(UpdatePlugin())
            engine.plugins.add(VoicePlugin())
            engine.plugins.add(SharePlugin())
            engine.plugins.add(ShortcutsPlugin())
            engine.plugins.add(io.github.ouy09103.dsh_go_root.diagnostics.DiagnosticsPlugin())
            engine.plugins.add(io.github.ouy09103.dsh_go_root.media.MediaPlugin())
            engine.plugins.add(io.github.ouy09103.dsh_go_root.media.MediaVideoPlugin())
            engine.plugins.add(io.github.ouy09103.dsh_go_root.icons.LauncherIconPlugin())
            engine.plugins.add(io.github.ouy09103.dsh_go_root.theme.DynamicColorPlugin())
            engine.plugins.add(io.github.ouy09103.dsh_go_root.feel.FeelPlugin())
            engine.plugins.add(io.github.ouy09103.dsh_go_root.performance.PerformancePlugin())
            engine.plugins.add(io.github.ouy09103.dsh_go_root.pet.PetOverlayPlugin())
            engine.plugins.add(io.github.ouy09103.dsh_go_root.islands.IslandsPlugin())
            engine.plugins.add(io.github.ouy09103.dsh_go_root.nativemedia.NativeMediaPlugin())
            engine.plugins.add(io.github.ouy09103.dsh_go_root.nativefiles.NativeFilesPlugin())
            engine.plugins.add(io.github.ouy09103.dsh_go_root.web.WebFilesPlugin())
            engine.plugins.add(io.github.ouy09103.dsh_go_root.launch.LaunchPlugin())
            engine.plugins.add(io.github.ouy09103.dsh_go_root.launch.LaunchClipPlugin())
            engine.plugins.add(io.github.ouy09103.dsh_go_root.icons.PictureShortcutPlugin())
            engine.plugins.add(io.github.ouy09103.dsh_go_root.usage.UsagePlugin())
            engine.plugins.add(io.github.ouy09103.dsh_go_root.root.RootPlugin())
            engine.plugins.add(io.github.ouy09103.dsh_go_root.companion.CompanionVoicePlugin())
            engine.plugins.add(io.github.ouy09103.dsh_go_root.speech.SpeechPlugin())
            engine.plugins.add(io.github.ouy09103.dsh_go_root.companion.CompanionWidgetPlugin())
            engine.plugins.add(io.github.ouy09103.dsh_go_root.companion.CompanionReminderPlugin())
            engine.plugins.add(io.github.ouy09103.dsh_go_root.companion.CompanionMapPlugin())
            engine.plugins.add(io.github.ouy09103.dsh_go_root.companion.CompanionEmbeddingPlugin())
            engine.plugins.add(io.github.ouy09103.dsh_go_root.companion.CompanionNoticesPlugin())
            engine.plugins.add(io.github.ouy09103.dsh_go_root.companion.CompanionAlwaysOnPlugin())
            // A disconnect can arrive after MainActivity has detached from this cached engine.
            MethodChannel(
                engine.dartExecutor.binaryMessenger, "io.github.ouy09103.dsh_go_root/remote_background",
            ).setMethodCallHandler { call, result ->
                when (call.method) {
                    "requestRemoteLocation" -> runtime.requestRemoteLocation(result)
                    "setRemoteActive", "setRemoteWorkActive", "setRemoteAudio", "setRemoteLocation" -> {
                        val enabled = call.arguments as? Boolean
                        if (enabled == null) {
                            result.error("bad_args", "Expected a boolean", null)
                        } else {
                            when (call.method) {
                                "setRemoteActive" -> RemoteBackgroundService.setRemoteActive(appContext, enabled)
                                "setRemoteWorkActive" -> RemoteBackgroundService.setRemoteWorkActive(enabled)
                                "setRemoteAudio" -> RemoteBackgroundService.setRemoteAudio(enabled)
                                "setRemoteLocation" -> RemoteBackgroundService.setRemoteLocation(enabled)
                            }
                            result.success(null)
                        }
                    }
                    else -> result.notImplemented()
                }
            }
            engine.dartExecutor.executeDartEntrypoint(DartExecutor.DartEntrypoint.createDefault())
            cache.put(ENGINE_ID, engine)
        }
    }

}
