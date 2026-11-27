package com.pages;

import com.utils.LoggerUtils;
import com.utils.SeleniumUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class FindTransactionsPage {

    private WebDriver driver;
    private SeleniumUtils seleniumUtils;

    @FindBy(id = "accountId")
    private WebElement accountDropdown;

    @FindBy(id = "amount")
    private WebElement amountInput;

    @FindBy(id = "findByAmount")
    private WebElement findByAmountButton;

    @FindBy(id = "fromDate")
    private WebElement fromDateInput;

    @FindBy(id = "toDate")
    private WebElement toDateInput;

    @FindBy(id = "findByDateRange")
    private WebElement findByDateRangeButton;

    @FindBy(id = "transactionTable")
    private WebElement transactionTable;

    @FindBy(css = "#transactionTable tbody tr")
    private List<WebElement> resultRows;

    public FindTransactionsPage(WebDriver driver) {
        this.driver = driver;
        this.seleniumUtils = new SeleniumUtils(driver, 15);
        PageFactory.initElements(driver, this);
    }

    public int findByAmount(String accountId, String amount) {
        seleniumUtils.selectByValue(accountDropdown, accountId);
        seleniumUtils.type(amountInput, amount);
        seleniumUtils.click(findByAmountButton);
        seleniumUtils.waitForVisibility(transactionTable);
        LoggerUtils.info("Transactions found by amount $" + amount + ": " + resultRows.size());
        return resultRows.size();
    }

    public int findByDateRange(String accountId, String fromDateMMddyyyy, String toDateMMddyyyy) {
        seleniumUtils.selectByValue(accountDropdown, accountId);
        seleniumUtils.type(fromDateInput, fromDateMMddyyyy);
        seleniumUtils.type(toDateInput, toDateMMddyyyy);
        seleniumUtils.click(findByDateRangeButton);
        seleniumUtils.waitForVisibility(transactionTable);
        LoggerUtils.info("Transactions found by date range: " + resultRows.size());
        return resultRows.size();
    }
}