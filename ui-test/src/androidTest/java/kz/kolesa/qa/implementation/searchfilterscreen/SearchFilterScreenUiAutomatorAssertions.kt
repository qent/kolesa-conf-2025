package kz.kolesa.qa.implementation.searchfilterscreen

import kz.kolesa.qa.dsl.searchfilterscreen.SearchFilterScreenAssertions
import org.junit.Assert.assertNotNull

class SearchFilterScreenUiAutomatorAssertions(
    private val view: SearchFilterScreenUiAutomatorView
) : SearchFilterScreenAssertions {

    override fun yearOfManufactureErrorVisible() {
        assertNotNull("Year of manufacture error message not visible", view.yearOfManufactureErrorMessage)
    }
}