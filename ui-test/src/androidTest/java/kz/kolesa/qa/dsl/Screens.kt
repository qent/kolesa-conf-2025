package kz.kolesa.qa.dsl

import kz.kolesa.qa.dsl.mainscreen.MainCategoriesScreenActions
import kz.kolesa.qa.dsl.carlistscreen.CarListScreenActions
import kz.kolesa.qa.dsl.searchfilterscreen.SearchFilterScreenActions

interface Screens {
    val mainCategoriesScreen: MainCategoriesScreenActions
    val carListScreen: CarListScreenActions
    val searchFilterScreen: SearchFilterScreenActions

    fun onBefore()
    fun onAfter()
}