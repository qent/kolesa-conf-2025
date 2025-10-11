package kz.kolesa.qa.dsl.carlistscreen

interface CarListScreenAssertions {
    fun isVisible(): Unit
    operator fun invoke(block: CarListScreenAssertions.() -> Unit) { this.block() }
}