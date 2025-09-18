package kz.kolesa.qa.tests

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.uiautomator.By
import androidx.test.uiautomator.UiDevice
import androidx.test.uiautomator.Until
import kz.kolesa.qa.rules.LaunchMainActivityRule
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ApplicationLaunchTest {

    @get:Rule
    val launchRule = LaunchMainActivityRule()

    @Test
    fun showsCarsTextWithin5s() {
        val device = UiDevice.getInstance(InstrumentationRegistry.getInstrumentation())
        val found = device.wait(Until.hasObject(By.text("Машины")), 5_000)
        assertTrue("Не удалось найти элемент с текстом \"Машины\" в течение 5 секунд", found)
    }
}
