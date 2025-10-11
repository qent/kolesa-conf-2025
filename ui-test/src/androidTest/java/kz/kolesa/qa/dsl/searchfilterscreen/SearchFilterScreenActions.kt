package kz.kolesa.qa.dsl.searchfilterscreen

interface SearchFilterScreenActions {
    fun enterYearFrom(year: String)

    fun assert(block: SearchFilterScreenAssertions.() -> Unit)
    operator fun invoke(block: SearchFilterScreenActions.() -> Unit) { this.block() }
}