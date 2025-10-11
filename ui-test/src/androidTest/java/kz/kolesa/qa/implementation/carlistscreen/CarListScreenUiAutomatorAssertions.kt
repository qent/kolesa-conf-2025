package kz.kolesa.qa.implementation.carlistscreen

import kz.kolesa.qa.dsl.carlistscreen.CarListScreenAssertions
import org.junit.Assert.assertNotNull

class CarListScreenUiAutomatorAssertions(
    private val view: CarListScreenUiAutomatorView
) : CarListScreenAssertions {

    override fun isVisible() {
        assertNotNull("Car list screen not visible", view.listView)
    }
}