package com.epam.training.student_arkadii_ilinov.pages;

import com.epam.training.student_arkadii_ilinov.config.TestDataReader;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class HomePage extends BasePage {
    private static final String ARIA_VALUE_NOW = "aria-valuenow";
    private static final By CHECKBOX_INPUT_BY = By.tagName("input");

    @FindBy(css = "select[data-test='sort']")
    private WebElement sortDropdown;

    @FindBy(css = ".ngx-slider-pointer-max")
    private WebElement maxSliderPoint;

    @FindBy(xpath = "//fieldset[legend='Categories']//div[contains(@class, 'checkbox')]")
    private List<WebElement> categoryCheckBoxList;

    @FindBy(css = "[data-test='filter_completed'] a[data-test^='product-'] h5")
    private List<WebElement> filteredProductNames;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage open() {
        String url = TestDataReader.getBaseUrl();
        logger.info("Opening home page: {}", url);
        driver.navigate().to(url);
        return this;
    }

    public HomePage sortBy(String sortOption) {
        logger.info("Sorting products by '{}'", sortOption);
        selectByValue(sortDropdown, sortOption);
        return this;
    }

    public HomePage setMaxPrice(int maxPrice) {
        logger.info("Setting max price to {}", maxPrice);
        WebElement clickablePoint = clickable(maxSliderPoint);
        int valueMin = getIntDomAttribute(clickablePoint, "aria-valuemin");
        int valueMax = getIntDomAttribute(clickablePoint, "aria-valuemax");
        if (maxPrice < valueMin || maxPrice > valueMax) {
            throw new IllegalArgumentException(
                    "Max price %d is out of range %d - %d".formatted(maxPrice, valueMin, valueMax));
        }
        int valueNow = getIntDomAttribute(clickablePoint, ARIA_VALUE_NOW);
        Keys stepDirection = valueNow < maxPrice ? Keys.ARROW_RIGHT : Keys.ARROW_LEFT;
        clickablePoint.click();

        while (valueNow != maxPrice) {
            clickablePoint.sendKeys(stepDirection);
            int previousValueNow = valueNow;
            valueNow = getIntDomAttribute(clickablePoint, ARIA_VALUE_NOW);
            if (valueNow == previousValueNow) {
                throw new IllegalStateException(
                        "Slider stopped at %d, expected %d".formatted(valueNow, maxPrice)
                );
            }
        }
        return this;
    }

    public HomePage setCategorySelected(String name, boolean selected) {
        logger.info("Setting category '{}' selected: {}", name, selected);
        WebElement checkBoxInput =
                findElementByTextInList(categoryCheckBoxList, name).findElement(CHECKBOX_INPUT_BY);
        if (checkBoxInput.isSelected() != selected) {
            checkBoxInput.click();
        }
        return this;
    }

    public ProductPage clickProduct(String productName) {
        logger.info("Opening product '{}'", productName);
        findElementByTextInList(filteredProductNames, productName).click();
        return new ProductPage(driver);
    }

    public List<String> getFilteredProductNames() {
        return waitForTexts(filteredProductNames, "No products found after filtering");
    }

    private int getIntDomAttribute(WebElement element, String name) {
        return Integer.parseInt(getDomAttributeValue(element, name));
    }
}
