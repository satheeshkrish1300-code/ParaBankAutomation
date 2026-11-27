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

public class TransferFundsPage {

    private WebDriver driver;
    private SeleniumUtils seleniumUtils;

    @FindBy(id = "amount")
    private WebElement amountInput;

    @FindBy(id = "fromAccountId")
    private WebElement fromAccountDropdown;

    @FindBy(id = "toAccountId")
    private WebElement toAccountDropdown;

    @FindBy(xpath = "//input[@value='Transfer']")
    private WebElement transferButton;

    @FindBy(css = "#showResult h1.title")
    private WebElement transferCompleteHeading;

    public TransferFundsPage(WebDriver driver) {
        this.driver = driver;
        this.seleniumUtils = new SeleniumUtils(driver, 15);
        PageFactory.initElements(driver, this);
    }

    public String transferFunds(String amount, String fromAccountId, String toAccountId) {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.attributeToBeNotEmpty(fromAccountDropdown, "value"));
        seleniumUtils.type(amountInput, amount);
        seleniumUtils.selectByValue(fromAccountDropdown, fromAccountId);
        seleniumUtils.selectByValue(toAccountDropdown, toAccountId);
        seleniumUtils.click(transferButton);
        seleniumUtils.waitForVisibility(transferCompleteHeading);
        String status = seleniumUtils.getText(transferCompleteHeading);
        LoggerUtils.info("Transferred $" + amount + " from " + fromAccountId + " to " + toAccountId);
        return status;
    }
}