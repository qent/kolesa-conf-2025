package kz.kolesa.qa.dsl.carlistscreen

interface CarListScreenActions {
    fun openFilter()

    fun assert(block: CarListScreenAssertions.() -> Unit)
    operator fun invoke(block: CarListScreenActions.() -> Unit) { this.block() }
}