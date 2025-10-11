package kz.kolesa.qa.implementation.mainscreen

import androidx.test.uiautomator.By
import androidx.test.uiautomator.UiDevice
import androidx.test.uiautomator.UiObject2
import androidx.test.uiautomator.Until

class MainCategoriesScreenUiAutomatorView(private val device: UiDevice) {

    val gridMenu: UiObject2
        get() = device.wait(Until.findObject(By.res("kz.kolesa:id/fragment_list_advert_grid_menu_view")), 5_000)
            ?: throw IllegalStateException("Grid menu not found within 5 seconds")

    val carsCategory: UiObject2
        get() = device.wait(Until.findObject(By.text("Машины")), 5_000)
            ?: throw IllegalStateException("Cars category not found within 5 seconds")
}