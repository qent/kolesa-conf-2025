package kz.kolesa.qa.implementation.searchfilterscreen

import androidx.test.uiautomator.By
import androidx.test.uiautomator.UiDevice
import androidx.test.uiautomator.UiObject2
import androidx.test.uiautomator.Until

class SearchFilterScreenUiAutomatorView(private val device: UiDevice) {
    private val yearFromInputSelector = By.res("kz.kolesa:id/item_search_filter_input_from_to_left")
    private val yearOfManufactureErrorSelector = By.res("kz.kolesa:id/item_search_filter_input_from_to_error")

    val yearFromInput: UiObject2
        get() = device.wait(Until.findObject(yearFromInputSelector), 5_000)
            ?: throw IllegalStateException("Year from input not found within 5 seconds")

    val yearOfManufactureErrorMessage: UiObject2
        get() = device.wait(Until.findObject(yearOfManufactureErrorSelector), 5_000)
            ?: throw IllegalStateException("Year of manufacture error message not found within 5 seconds")
}