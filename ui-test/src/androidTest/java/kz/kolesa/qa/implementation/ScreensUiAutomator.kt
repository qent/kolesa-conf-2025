package kz.kolesa.qa.implementation

import androidx.test.uiautomator.UiDevice
import kz.kolesa.qa.dsl.Screens
import kz.kolesa.qa.dsl.mainscreen.MainCategoriesScreenActions
import kz.kolesa.qa.dsl.carlistscreen.CarListScreenActions
import kz.kolesa.qa.dsl.searchfilterscreen.SearchFilterScreenActions
import kz.kolesa.qa.implementation.mainscreen.MainCategoriesScreenUiAutomatorActions
import kz.kolesa.qa.implementation.mainscreen.MainCategoriesScreenUiAutomatorAssertions
import kz.kolesa.qa.implementation.mainscreen.MainCategoriesScreenUiAutomatorView
import kz.kolesa.qa.implementation.carlistscreen.CarListScreenUiAutomatorActions
import kz.kolesa.qa.implementation.carlistscreen.CarListScreenUiAutomatorAssertions
import kz.kolesa.qa.implementation.carlistscreen.CarListScreenUiAutomatorView
import kz.kolesa.qa.implementation.searchfilterscreen.SearchFilterScreenUiAutomatorActions
import kz.kolesa.qa.implementation.searchfilterscreen.SearchFilterScreenUiAutomatorAssertions
import kz.kolesa.qa.implementation.searchfilterscreen.SearchFilterScreenUiAutomatorView

class ScreensUiAutomator(
    private val device: UiDevice
) : Screens {

    private val mainCategoriesScreenView by lazy { MainCategoriesScreenUiAutomatorView(device) }
    private val carListScreenView by lazy { CarListScreenUiAutomatorView(device) }
    private val searchFilterScreenView by lazy { SearchFilterScreenUiAutomatorView(device) }

    override val mainCategoriesScreen: MainCategoriesScreenActions
        get() = MainCategoriesScreenUiAutomatorActions(
            mainCategoriesScreenView,
            MainCategoriesScreenUiAutomatorAssertions(mainCategoriesScreenView)
        )

    override val carListScreen: CarListScreenActions
        get() = CarListScreenUiAutomatorActions(
            carListScreenView,
            CarListScreenUiAutomatorAssertions(carListScreenView)
        )

    override val searchFilterScreen: SearchFilterScreenActions
        get() = SearchFilterScreenUiAutomatorActions(
            searchFilterScreenView,
            SearchFilterScreenUiAutomatorAssertions(searchFilterScreenView)
        )

    override fun onBefore() {}
    override fun onAfter() {}
}