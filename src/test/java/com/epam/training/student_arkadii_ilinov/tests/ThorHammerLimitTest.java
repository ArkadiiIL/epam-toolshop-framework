package com.epam.training.student_arkadii_ilinov.tests;

import com.epam.training.student_arkadii_ilinov.data.ProductFilter;
import com.epam.training.student_arkadii_ilinov.data.ProductFilterFactory;
import com.epam.training.student_arkadii_ilinov.pages.HomePage;
import com.epam.training.student_arkadii_ilinov.pages.ProductPage;
import org.testng.annotations.Test;

import java.util.List;

import static org.testng.Assert.*;

public class ThorHammerLimitTest extends BaseTest {
    private static final String THOR_HAMMER_NAME = "Thor Hammer";
    private static final String TOAST_LIMIT_MESSAGE =
            "You can only have one %s in the cart.".formatted(THOR_HAMMER_NAME);
    private static final int ITEM_QUANTITY = 2;

    @Test(groups = {"smoke", "regression"})
    public void testThorHammerLimit() {
        ProductFilter filter = ProductFilterFactory.createFilter();
        HomePage homePage = new HomePage(getDriver());
        List<String> filteredItemList = homePage
                .open()
                .sortBy(filter.sortOption())
                .setCategorySelected(filter.category(), true)
                .setMaxPrice(filter.maxPrice())
                .getFilteredProductNames();

        assertTrue(
                filteredItemList.contains(THOR_HAMMER_NAME),
                "%s is not in the filtered list: %s".formatted(THOR_HAMMER_NAME, filteredItemList)
        );

        ProductPage productPage = homePage.clickProduct(THOR_HAMMER_NAME);

        String toastMessage = productPage
                .setQuantity(ITEM_QUANTITY)
                .addToCart()
                .getToastMessage();

        assertEquals(toastMessage, TOAST_LIMIT_MESSAGE);

        boolean isCartNavPresent = productPage.header().isCartNavPresent();

        assertFalse(isCartNavPresent, "Cart icon is shown, but %s should not be added".formatted(THOR_HAMMER_NAME));
    }
}