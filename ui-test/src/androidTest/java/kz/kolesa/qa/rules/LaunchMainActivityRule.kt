package kz.kolesa.qa.rules

import android.app.Instrumentation
import android.content.Intent
import android.util.Log
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.uiautomator.By
import androidx.test.uiautomator.UiDevice
import androidx.test.uiautomator.Until
import org.junit.rules.TestRule
import org.junit.runner.Description
import org.junit.runners.model.Statement

/**
 * Ensures the target application is launched before each test and returns to the launcher afterwards.
 */
class LaunchMainActivityRule(
    private val targetPackage: String = DEFAULT_TARGET_PACKAGE,
    private val launchTimeoutMs: Long = DEFAULT_LAUNCH_TIMEOUT_MS
) : TestRule {

    override fun apply(base: Statement, description: Description): Statement {
        return object : Statement() {
            override fun evaluate() {
                val instrumentation = InstrumentationRegistry.getInstrumentation()
                val device = UiDevice.getInstance(instrumentation)

                wakeAndUnlock(device)
                device.pressHome()

                launchTargetApp(device, instrumentation)

                try {
                    base.evaluate()
                } finally {
                    device.pressHome()
                }
            }
        }
    }

    private fun launchTargetApp(device: UiDevice, instrumentation: Instrumentation) {
        val monkeyResult = device.executeShellCommand(
            "monkey -p $targetPackage -c android.intent.category.LAUNCHER 1"
        )
        Log.i(TAG, "monkey output: $monkeyResult")
        check(!monkeyResult.contains("Error")) {
            "Failed to start application $targetPackage via monkey command: $monkeyResult"
        }

        instrumentation.waitForIdleSync()

        val appStarted = device.wait(Until.hasObject(By.pkg(targetPackage).depth(0)), launchTimeoutMs)
        check(appStarted) { "Application $targetPackage did not appear within ${launchTimeoutMs}ms" }
    }

    private fun wakeAndUnlock(device: UiDevice) {
        if (!device.isScreenOn) {
            device.wakeUp()
        }
        device.pressMenu()
    }

    companion object {
        private const val DEFAULT_TARGET_PACKAGE = "kz.kolesa"
        private const val DEFAULT_LAUNCH_TIMEOUT_MS = 10_000L
        private const val TAG = "LaunchMainActivityRule"
    }
}
