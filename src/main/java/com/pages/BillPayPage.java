package com.pages;

import com.utils.LoggerUtils;
import com.utils.SeleniumUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BillPayPage {

    private WebDriver driver;
    private SeleniumUtils seleniumUtils;

    @FindBy(name = "payee.name")
    private WebElement payeeNameInput;

    @FindBy(name = "payee.address.street")
    private WebElement payeeAddressInput;

    @FindBy(name = "payee.address.city")
    private WebElement payeeCityInput;

    @FindBy(name = "payee.address.state")
    private WebElement payeeStateInput;

    @FindBy(name = "payee.address.zipCode")
    private WebElement payeeZipInput;

    @FindBy(name = "payee.phoneNumber")
    private WebElement payeePhoneInput;

    @FindBy(name = "payee.accountNumber")
    private WebElement payeeAccountInput;

    @FindBy(name = "verifyAccount")
    private WebElement verifyAccountInput;

    @FindBy(name = "amount")
    private WebElement amountInput;

    @FindBy(name = "fromAccountId")
    private WebElement fromAccountDropdown;

    @FindBy(xpath = "//input[@value='Send Payment']")
    private WebElement sendPaymentButton;

    @FindBy(css = "#billpayResult h1.title")
    private WebElement paymentCompleteHeading;

    public BillPayPage(WebDriver driver) {
        this.driver = driver;
        this.seleniumUtils = new SeleniumUtils(driver, 15);
        PageFactory.initElements(driver, this);
    }

    public String payBill(String name, String address, String city, String state, String zip,
                          String phone, String payeeAcct, String amount, String fromAccountId) {
        seleniumUtils.type(payeeNameInput, name);
        seleniumUtils.type(payeeAddressInput, address);
        seleniumUtils.type(payeeCityInput, city);
        seleniumUtils.type(payeeStateInput, state);
        seleniumUtils.type(payeeZipInput, zip);
        seleniumUtils.type(payeePhoneInput, phone);
        seleniumUtils.type(payeeAccountInput, payeeAcct);
        seleniumUtils.type(verifyAccountInput, payeeAcct);
        seleniumUtils.type(amountInput, amount);
        seleniumUtils.selectByValue(fromAccountDropdown, fromAccountId);
        seleniumUtils.click(sendPaymentButton);

        seleniumUtils.waitForVisibility(paymentCompleteHeading);
        String result = seleniumUtils.getText(paymentCompleteHeading);
        LoggerUtils.info("Bill payment result: " + result);
        return result;
    }
}