package kz.kolesa.qa.framework

import kz.kolesa.qa.dsl.Screens
import kz.kolesa.qa.implementation.ScreensUiAutomator
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.uiautomator.UiDevice

object ScreensFactory {
    fun getScreens(): Screens {
        val device = UiDevice.getInstance(InstrumentationRegistry.getInstrumentation())
        return ScreensUiAutomator(device)
    }
}