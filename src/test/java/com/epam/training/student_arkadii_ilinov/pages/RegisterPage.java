package com.epam.training.student_arkadii_ilinov.pages;

import com.epam.training.student_arkadii_ilinov.data.User;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterPage extends BasePage {
    private static final String URL_PATH = "/auth/register";

    @FindBy(id = "first_name")
    private WebElement firstNameField;

    @FindBy(id = "last_name")
    private WebElement lastNameField;

    @FindBy(id = "dob")
    private WebElement dateOfBirthField;

    @FindBy(id = "country")
    private WebElement countryDropdown;

    @FindBy(id = "postal_code")
    private WebElement postalCodeField;

    @FindBy(id = "house_number")
    private WebElement houseNumberField;

    @FindBy(id = "street")
    private WebElement streetField;

    @FindBy(id = "phone")
    private WebElement phoneField;

    @FindBy(id = "email")
    private WebElement emailField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(css = "button[data-test='register-submit']")
    private WebElement registerButton;

    public RegisterPage(WebDriver driver) {
        super(driver);
        waitForUrl(URL_PATH);
    }

    public RegisterPage fillRegisterForm(User user) {
        logger.info("Filling registration form for '{}'", user.email());
        type(firstNameField, user.firstName());
        type(lastNameField, user.lastName());
        type(dateOfBirthField, user.dateOfBirth().toString());
        selectByValue(countryDropdown, user.country());
        type(postalCodeField, user.postalCode());
        type(houseNumberField, user.houseNumber());
        type(phoneField, user.phone());
        type(emailField, user.email());
        type(passwordField, user.password());
        waitUntilHasValue(streetField);
        return this;
    }

    public LoginPage clickRegisterButton() {
        logger.info("Submitting registration form");
        clickable(registerButton).click();
        return new LoginPage(driver);
    }
}
