package com.pages;

import com.utils.LoggerUtils;
import com.utils.SeleniumUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class AccountsOverviewPage {

    private WebDriver driver;
    private SeleniumUtils seleniumUtils;

    @FindBy(id = "accountTable")
    private WebElement accountTable;

    @FindBy(css = "#accountTable tbody tr")
    private List<WebElement> accountRows;

    @FindBy(css = "#transactionTable tbody tr")
    private List<WebElement> transactionRows;

    public AccountsOverviewPage(WebDriver driver) {
        this.driver = driver;
        this.seleniumUtils = new SeleniumUtils(driver, 15);
        PageFactory.initElements(driver, this);
    }

    public String getDefaultCheckingAccountId() {
        seleniumUtils.waitForVisibility(accountTable);
        return accountRows.get(0).findElements(By.tagName("td")).get(0).getText().trim();
    }

    public double getAccountBalance(String accountId) {
        seleniumUtils.waitForVisibility(accountTable);
        for (WebElement row : accountRows) {
            List<WebElement> cols = row.findElements(By.tagName("td"));
            if (cols.size() >= 2 && cols.get(0).getText().trim().equals(accountId)) {
                return parseCurrency(cols.get(1).getText());
            }
        }
        throw new RuntimeException("Account ID not found in table: " + accountId);
    }

    public double getSumOfIndividualBalances() {
        seleniumUtils.waitForVisibility(accountTable);
        double sum = 0.0;
        for (int i = 0; i < accountRows.size() - 1; i++) {
            List<WebElement> cols = accountRows.get(i).findElements(By.tagName("td"));
            if (cols.size() >= 2) {
                sum += parseCurrency(cols.get(1).getText());
            }
        }
        LoggerUtils.info("Calculated sum of individual accounts: " + sum);
        return Math.round(sum * 100.0) / 100.0;
    }

    public double getDisplayedTotalBalance() {
        seleniumUtils.waitForVisibility(accountTable);
        WebElement totalRow = accountRows.get(accountRows.size() - 1);
        List<WebElement> cols = totalRow.findElements(By.tagName("td"));
        double total = parseCurrency(cols.get(1).getText());
        LoggerUtils.info("Displayed Total balance: " + total);
        return total;
    }

    public int openAccountActivityAndGetTransactionCount(String accountId) {
        seleniumUtils.waitForVisibility(accountTable);
        driver.findElement(By.linkText(accountId)).click();
        seleniumUtils.waitForVisibility(driver.findElement(By.id("transactionTable")));
        int count = transactionRows.size();
        LoggerUtils.info("UI transaction count for account " + accountId + ": " + count);
        return count;
    }

    private double parseCurrency(String text) {
        return Double.parseDouble(text.replace("$", "").replace(",", "").trim());
    }
}