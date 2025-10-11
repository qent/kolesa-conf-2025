package kz.kolesa.qa.dsl.mainscreen

interface MainCategoriesScreenActions {
    fun clickCarsCategory()

    fun assert(block: MainCategoriesScreenAssertions.() -> Unit)
    operator fun invoke(block: MainCategoriesScreenActions.() -> Unit) { this.block() }
}