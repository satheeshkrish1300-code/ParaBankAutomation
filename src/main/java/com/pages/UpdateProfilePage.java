package com.pages;

import com.utils.LoggerUtils;
import com.utils.SeleniumUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class UpdateProfilePage {

    private WebDriver driver;
    private SeleniumUtils seleniumUtils;

    @FindBy(id = "customer.address.street")
    private WebElement addressInput;

    @FindBy(id = "customer.address.city")
    private WebElement cityInput;

    @FindBy(id = "customer.phoneNumber")
    private WebElement phoneInput;

    @FindBy(xpath = "//input[@value='Update Profile']")
    private WebElement updateProfileButton;

    @FindBy(css = "#updateProfileResult h1.title")
    private WebElement profileUpdatedHeading;

    public UpdateProfilePage(WebDriver driver) {
        this.driver = driver;
        this.seleniumUtils = new SeleniumUtils(driver, 15);
        PageFactory.initElements(driver, this);
    }

    public String updateContactInfo(String newAddress, String newCity, String newPhone) {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.attributeToBeNotEmpty(addressInput, "value"));

        seleniumUtils.type(addressInput, newAddress);
        seleniumUtils.type(cityInput, newCity);
        seleniumUtils.type(phoneInput, newPhone);
        seleniumUtils.click(updateProfileButton);

        seleniumUtils.waitForVisibility(profileUpdatedHeading);
        String confirmation = seleniumUtils.getText(profileUpdatedHeading);
        LoggerUtils.info("Profile update result: " + confirmation);
        return confirmation;
    }

    public String getPersistedAddress() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.attributeToBeNotEmpty(addressInput, "value"));
        return seleniumUtils.getAttribute(addressInput, "value");
    }

    public String getPersistedCity() {
        return seleniumUtils.getAttribute(cityInput, "value");
    }

    public String getPersistedPhone() {
        return seleniumUtils.getAttribute(phoneInput, "value");
    }
}