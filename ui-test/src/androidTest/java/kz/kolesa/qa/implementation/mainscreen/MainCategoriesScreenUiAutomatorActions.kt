package kz.kolesa.qa.implementation.mainscreen

import kz.kolesa.qa.dsl.mainscreen.MainCategoriesScreenActions
import kz.kolesa.qa.dsl.mainscreen.MainCategoriesScreenAssertions

class MainCategoriesScreenUiAutomatorActions(
    private val view: MainCategoriesScreenUiAutomatorView,
    private val assertions: MainCategoriesScreenAssertions
) : MainCategoriesScreenActions {

    override fun clickCarsCategory() {
        view.carsCategory.click()
    }

    override fun assert(block: MainCategoriesScreenAssertions.() -> Unit) {
        assertions.block()
    }
}