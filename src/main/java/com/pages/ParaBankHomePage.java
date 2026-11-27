package com.pages;

import com.utils.LoggerUtils;
import com.utils.SeleniumUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ParaBankHomePage {

    private WebDriver driver;
    private SeleniumUtils seleniumUtils;

    @FindBy(name = "username")
    private WebElement usernameInput;

    @FindBy(name = "password")
    private WebElement passwordInput;

    @FindBy(xpath = "//input[@value='Log In']")
    private WebElement loginButton;

    @FindBy(linkText = "Register")
    private WebElement registerLink;

    @FindBy(linkText = "Open New Account")
    private WebElement openNewAccountLink;

    @FindBy(linkText = "Accounts Overview")
    private WebElement accountsOverviewLink;

    @FindBy(linkText = "Transfer Funds")
    private WebElement transferFundsLink;

    @FindBy(linkText = "Bill Pay")
    private WebElement billPayLink;

    @FindBy(linkText = "Find Transactions")
    private WebElement findTransactionsLink;

    @FindBy(linkText = "Update Contact Info")
    private WebElement updateContactInfoLink;

    @FindBy(linkText = "Request Loan")
    private WebElement requestLoanLink;

    @FindBy(linkText = "Log Out")
    private WebElement logOutLink;

    @FindBy(css = "#leftPanel .smallText")
    private WebElement welcomeText;

    public ParaBankHomePage(WebDriver driver) {
        this.driver = driver;
        this.seleniumUtils = new SeleniumUtils(driver, 15);
        PageFactory.initElements(driver, this);
    }

    public void clickRegister() {
        seleniumUtils.click(registerLink);
    }

    public void login(String username, String password) {
        seleniumUtils.type(usernameInput, username);
        seleniumUtils.type(passwordInput, password);
        seleniumUtils.click(loginButton);
        LoggerUtils.info("Logged in as: " + username);
    }

    public void logout() {
        seleniumUtils.click(logOutLink);
        LoggerUtils.info("Logged out of ParaBank");
    }

    public boolean isLoggedIn() {
        return seleniumUtils.isDisplayed(logOutLink);
    }

    public String getWelcomeMessage() {
        return seleniumUtils.getText(welcomeText);
    }

    public void goToOpenNewAccount() { seleniumUtils.click(openNewAccountLink); }
    public void goToAccountsOverview() { seleniumUtils.click(accountsOverviewLink); }
    public void goToTransferFunds() { seleniumUtils.click(transferFundsLink); }
    public void goToBillPay() { seleniumUtils.click(billPayLink); }
    public void goToFindTransactions() { seleniumUtils.click(findTransactionsLink); }
    public void goToUpdateContactInfo() { seleniumUtils.click(updateContactInfoLink); }
    public void goToRequestLoan() { seleniumUtils.click(requestLoanLink); }
}