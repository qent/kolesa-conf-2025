package kz.kolesa.qa.implementation.carlistscreen

import kz.kolesa.qa.dsl.carlistscreen.CarListScreenActions
import kz.kolesa.qa.dsl.carlistscreen.CarListScreenAssertions

class CarListScreenUiAutomatorActions(
    private val view: CarListScreenUiAutomatorView,
    private val assertions: CarListScreenAssertions
) : CarListScreenActions {

    override fun openFilter() {
        view.filterButton.click()
    }

    override fun assert(block: CarListScreenAssertions.() -> Unit) {
        assertions.block()
    }
}