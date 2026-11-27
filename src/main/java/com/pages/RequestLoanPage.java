package com.pages;

import com.utils.LoggerUtils;
import com.utils.SeleniumUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RequestLoanPage {

    private WebDriver driver;
    private SeleniumUtils seleniumUtils;

    @FindBy(id = "amount")
    private WebElement loanAmountInput;

    @FindBy(id = "downPayment")
    private WebElement downPaymentInput;

    @FindBy(id = "fromAccountId")
    private WebElement fromAccountDropdown;

    @FindBy(xpath = "//input[@value='Apply Now']")
    private WebElement applyNowButton;

    @FindBy(id = "loanStatus")
    private WebElement loanStatusText;

    public RequestLoanPage(WebDriver driver) {
        this.driver = driver;
        this.seleniumUtils = new SeleniumUtils(driver, 15);
        PageFactory.initElements(driver, this);
    }

    public String applyForLoan(String loanAmount, String downPayment, String fromAccountId) {
        seleniumUtils.type(loanAmountInput, loanAmount);
        seleniumUtils.type(downPaymentInput, downPayment);
        seleniumUtils.selectByValue(fromAccountDropdown, fromAccountId);
        seleniumUtils.click(applyNowButton);

        seleniumUtils.waitForVisibility(loanStatusText);
        String status = seleniumUtils.getText(loanStatusText).trim();
        LoggerUtils.info("Loan status for $" + loanAmount + ": " + status);
        return status;
    }
}