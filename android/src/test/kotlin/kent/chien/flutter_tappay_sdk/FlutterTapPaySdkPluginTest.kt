package kent.chien.flutter_tappay_sdk

import android.app.Activity
import android.content.Context
import io.flutter.embedding.engine.plugins.FlutterPlugin
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding
import io.flutter.plugin.common.BinaryMessenger
import io.flutter.plugin.common.PluginRegistry
import kotlin.test.Test
import org.mockito.ArgumentMatchers
import org.mockito.Mockito

internal class FlutterTapPaySdkPluginTest {
  private fun createAttachedPlugin(): Triple<FlutterTapPaySdkPlugin, ActivityPluginBinding, Activity> {
    val plugin = FlutterTapPaySdkPlugin()
    val mockPluginBinding = Mockito.mock(FlutterPlugin.FlutterPluginBinding::class.java)
    val mockMessenger = Mockito.mock(BinaryMessenger::class.java)
    val mockContext = Mockito.mock(Context::class.java)
    Mockito.`when`(mockPluginBinding.binaryMessenger).thenReturn(mockMessenger)
    Mockito.`when`(mockPluginBinding.applicationContext).thenReturn(mockContext)

    val mockActivityBinding = Mockito.mock(ActivityPluginBinding::class.java)
    val mockActivity = Mockito.mock(Activity::class.java)
    Mockito.`when`(mockActivityBinding.activity).thenReturn(mockActivity)

    plugin.onAttachedToEngine(mockPluginBinding)
    plugin.onAttachedToActivity(mockActivityBinding)
    return Triple(plugin, mockActivityBinding, mockActivity)
  }

  @Test
  fun onDetachedFromActivity_doesNotThrowAndRemovesListener() {
    val (plugin, mockActivityBinding, _) = createAttachedPlugin()

    plugin.onDetachedFromActivity()

    Mockito.verify(mockActivityBinding)
      .removeActivityResultListener(ArgumentMatchers.any(PluginRegistry.ActivityResultListener::class.java))
  }

  @Test
  fun onDetachedFromActivityForConfigChanges_andReattach_doesNotThrow() {
    val (plugin, mockActivityBinding, _) = createAttachedPlugin()

    plugin.onDetachedFromActivityForConfigChanges()
    plugin.onReattachedToActivityForConfigChanges(mockActivityBinding)
    plugin.onDetachedFromActivity()

    Mockito.verify(mockActivityBinding, Mockito.times(2))
      .removeActivityResultListener(ArgumentMatchers.any(PluginRegistry.ActivityResultListener::class.java))
  }
}
