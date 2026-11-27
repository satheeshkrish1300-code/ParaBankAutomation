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

public class OpenAccountPage {

    private WebDriver driver;
    private SeleniumUtils seleniumUtils;

    @FindBy(id = "type")
    private WebElement accountTypeDropdown;

    @FindBy(id = "fromAccountId")
    private WebElement fromAccountDropdown;

    @FindBy(xpath = "//input[@value='Open New Account']")
    private WebElement openNewAccountButton;

    @FindBy(id = "newAccountId")
    private WebElement newAccountIdLink;

    public OpenAccountPage(WebDriver driver) {
        this.driver = driver;
        this.seleniumUtils = new SeleniumUtils(driver, 15);
        PageFactory.initElements(driver, this);
    }

    public String openAccount(String accountType) {
        seleniumUtils.selectByText(accountTypeDropdown, accountType);
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.attributeToBeNotEmpty(fromAccountDropdown, "value"));
        seleniumUtils.selectByIndex(fromAccountDropdown, 0);
        seleniumUtils.click(openNewAccountButton);

        seleniumUtils.waitForVisibility(newAccountIdLink);
        String createdId = seleniumUtils.getText(newAccountIdLink);
        LoggerUtils.info("Opened new " + accountType + " account with ID: " + createdId);
        return createdId;
    }
}