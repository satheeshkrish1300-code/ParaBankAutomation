package com.pages;

import com.utils.LoggerUtils;
import com.utils.SeleniumUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {

    private WebDriver driver;
    private SeleniumUtils seleniumUtils;

    @FindBy(id = "customer.firstName")
    private WebElement firstNameInput;

    @FindBy(id = "customer.lastName")
    private WebElement lastNameInput;

    @FindBy(id = "customer.address.street")
    private WebElement addressInput;

    @FindBy(id = "customer.address.city")
    private WebElement cityInput;

    @FindBy(id = "customer.address.state")
    private WebElement stateInput;

    @FindBy(id = "customer.address.zipCode")
    private WebElement zipCodeInput;

    @FindBy(id = "customer.phoneNumber")
    private WebElement phoneInput;

    @FindBy(id = "customer.ssn")
    private WebElement ssnInput;

    @FindBy(id = "customer.username")
    private WebElement usernameInput;

    @FindBy(id = "customer.password")
    private WebElement passwordInput;

    @FindBy(id = "repeatedPassword")
    private WebElement confirmPasswordInput;

    @FindBy(xpath = "//input[@value='Register']")
    private WebElement registerSubmitButton;

    @FindBy(css = "#rightPanel h1.title")
    private WebElement welcomeHeading;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        this.seleniumUtils = new SeleniumUtils(driver, 15);
        PageFactory.initElements(driver, this);
    }

    public void registerCustomer(String firstName, String lastName, String address, String city,
                                 String state, String zip, String phone, String ssn,
                                 String username, String password) {
        seleniumUtils.type(firstNameInput, firstName);
        seleniumUtils.type(lastNameInput, lastName);
        seleniumUtils.type(addressInput, address);
        seleniumUtils.type(cityInput, city);
        seleniumUtils.type(stateInput, state);
        seleniumUtils.type(zipCodeInput, zip);
        seleniumUtils.type(phoneInput, phone);
        seleniumUtils.type(ssnInput, ssn);
        seleniumUtils.type(usernameInput, username);
        seleniumUtils.type(passwordInput, password);
        seleniumUtils.type(confirmPasswordInput, password);
        seleniumUtils.click(registerSubmitButton);
        LoggerUtils.info("Submitted registration for username: " + username);
    }

    public String getRegistrationHeading() {
        return seleniumUtils.getText(welcomeHeading);
    }
}