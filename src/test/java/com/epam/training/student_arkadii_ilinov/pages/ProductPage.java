package com.epam.training.student_arkadii_ilinov.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductPage extends BasePage {
    private static final String URL_PATH = "/product/";

    @FindBy(css = "input[data-test='quantity']")
    private WebElement quantityField;

    @FindBy(css = "button[data-test='add-to-cart']")
    private WebElement addToCartButton;

    @FindBy(css = "div[role='alert'].toast-message")
    private WebElement toastMessage;

    public ProductPage(WebDriver driver) {
        super(driver);
        waitForUrl(URL_PATH);
    }

    public ProductPage setQuantity(int quantity) {
        logger.info("Setting quantity to {}", quantity);
        clickable(quantityField).clear();
        type(quantityField, Integer.toString(quantity));
        return this;
    }

    public ProductPage addToCart() {
        logger.info("Adding product to cart");
        clickable(addToCartButton).click();
        return this;
    }

    public String getToastMessage() {
        return visible(toastMessage).getText().strip();
    }
}
