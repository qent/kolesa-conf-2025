package kz.kolesa.qa.dsl.mainscreen

interface MainCategoriesScreenAssertions {
    fun isVisible(): Unit
    operator fun invoke(block: MainCategoriesScreenAssertions.() -> Unit) { this.block() }
}