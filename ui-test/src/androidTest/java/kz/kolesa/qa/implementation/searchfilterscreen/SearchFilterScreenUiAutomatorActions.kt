package kz.kolesa.qa.implementation.searchfilterscreen

import kz.kolesa.qa.dsl.searchfilterscreen.SearchFilterScreenActions
import kz.kolesa.qa.dsl.searchfilterscreen.SearchFilterScreenAssertions

class SearchFilterScreenUiAutomatorActions(
    private val view: SearchFilterScreenUiAutomatorView,
    private val assertions: SearchFilterScreenAssertions
) : SearchFilterScreenActions {

    override fun enterYearFrom(year: String) {
        view.yearFromInput.text = year
    }

    override fun assert(block: SearchFilterScreenAssertions.() -> Unit) {
        assertions.block()
    }
}