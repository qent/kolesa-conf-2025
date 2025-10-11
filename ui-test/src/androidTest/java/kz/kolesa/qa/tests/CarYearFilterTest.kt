package kz.kolesa.qa.tests

import kz.kolesa.qa.framework.ScreensFactory
import org.junit.After
import org.junit.Before
import org.junit.Test

class CarYearFilterTest {
    private val screens = ScreensFactory.getScreens()

    @Before
    fun setUp() = screens.onBefore()

    @After
    fun tearDown() = screens.onAfter()

    @Test
    fun testCarYearFilter() {
        screens.mainCategoriesScreen {
            clickCarsCategory()
        }

        screens.carListScreen {
            openFilter()
        }

        screens.searchFilterScreen {
            enterYearFrom("1")
            assert { yearOfManufactureErrorVisible() }
        }
    }
}