package kz.kolesa.qa.implementation.mainscreen

import kz.kolesa.qa.dsl.mainscreen.MainCategoriesScreenAssertions
import org.junit.Assert.assertNotNull

class MainCategoriesScreenUiAutomatorAssertions(
    private val view: MainCategoriesScreenUiAutomatorView
) : MainCategoriesScreenAssertions {

    override fun isVisible() {
        assertNotNull("Main categories screen not visible", view.gridMenu)
    }
}