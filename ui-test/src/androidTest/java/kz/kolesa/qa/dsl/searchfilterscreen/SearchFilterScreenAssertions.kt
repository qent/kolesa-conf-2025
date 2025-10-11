package kz.kolesa.qa.dsl.searchfilterscreen

interface SearchFilterScreenAssertions {
    fun yearOfManufactureErrorVisible(): Unit
    operator fun invoke(block: SearchFilterScreenAssertions.() -> Unit) { this.block() }
}