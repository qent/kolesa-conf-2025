package kz.kolesa.qa.implementation.carlistscreen

import androidx.test.uiautomator.By
import androidx.test.uiautomator.UiDevice
import androidx.test.uiautomator.UiObject2
import androidx.test.uiautomator.Until

class CarListScreenUiAutomatorView(private val device: UiDevice) {
    private val filterButtonSelector = By.res("kz.kolesa:id/layout_kolesa_toolbar_filter_button")
    private val listViewSelector = By.res("kz.kolesa:id/fragment_list_advert_list_view")

    val filterButton: UiObject2
        get() = device.wait(Until.findObject(filterButtonSelector), 5_000)
            ?: throw IllegalStateException("Filter button not found within 5 seconds")

    val listView: UiObject2
        get() = device.wait(Until.findObject(listViewSelector), 5_000)
            ?: throw IllegalStateException("Car list screen not visible within 5 seconds")
}