package com.tests;

import com.base.BaseTest;
import com.base.ExtentListener;
import com.config.PropertyReader;
import com.pages.*;
import com.utils.LoggerUtils;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Listeners(ExtentListener.class)
public class ParaBankE2ETest extends BaseTest {

    private ParaBankHomePage homePage;
    private String generatedUsername;
    private String password;
    private String checkingAccountId;
    private String savingsAccountId;

    @BeforeClass
    public void loadTestData() {
        PropertyReader.loadProperties("TestData/ParaBankTestData.properties");
        homePage = new ParaBankHomePage(driver);
        generatedUsername = PropertyReader.getProperty("usernamePrefix") + "_" + (System.currentTimeMillis() % 100000);
        password = PropertyReader.getProperty("password");
    }

    @Test(priority = 1, description = "Flow 1: Register a new banking customer -> verify auto-login")
    public void test01_RegisterNewCustomerAndVerifyAutoLogin() {
        homePage.clickRegister();
        RegisterPage registerPage = new RegisterPage(driver);

        registerPage.registerCustomer(
                PropertyReader.getProperty("firstName"),
                PropertyReader.getProperty("lastName"),
                PropertyReader.getProperty("address"),
                PropertyReader.getProperty("city"),
                PropertyReader.getProperty("state"),
                PropertyReader.getProperty("zipCode"),
                PropertyReader.getProperty("phone"),
                PropertyReader.getProperty("ssn"),
                generatedUsername,
                password
        );

        Assert.assertTrue(homePage.isLoggedIn(), "User was not automatically logged in after registration");
        Assert.assertTrue(registerPage.getRegistrationHeading().contains(generatedUsername),
                "Welcome heading does not display generated username");
    }

    @Test(priority = 2, dependsOnMethods = "test01_RegisterNewCustomerAndVerifyAutoLogin",
            description = "Flow 2: Open a new Savings account -> capture generated Account ID")
    public void test02_OpenNewSavingsAccount() {
        homePage.goToAccountsOverview();
        AccountsOverviewPage overviewPage = new AccountsOverviewPage(driver);
        checkingAccountId = overviewPage.getDefaultCheckingAccountId();

        homePage.goToOpenNewAccount();
        OpenAccountPage openAccountPage = new OpenAccountPage(driver);
        savingsAccountId = openAccountPage.openAccount(PropertyReader.getProperty("accountType"));

        Assert.assertNotNull(savingsAccountId, "New Savings Account ID was null");
        Assert.assertFalse(savingsAccountId.isEmpty(), "New Savings Account ID was empty");
        LoggerUtils.info("Checking ID: " + checkingAccountId + " | Savings ID: " + savingsAccountId);
    }

    @Test(priority = 3, dependsOnMethods = "test02_OpenNewSavingsAccount",
            description = "Flow 3: Transfer funds between Checking and Savings -> verify updated balances")
    public void test03_TransferFundsAndVerifyBalances() {
        homePage.goToAccountsOverview();
        AccountsOverviewPage overviewPage = new AccountsOverviewPage(driver);

        double checkingBefore = overviewPage.getAccountBalance(checkingAccountId);
        double savingsBefore = overviewPage.getAccountBalance(savingsAccountId);
        double transferAmt = Double.parseDouble(PropertyReader.getProperty("transferAmount"));

        homePage.goToTransferFunds();
        TransferFundsPage transferPage = new TransferFundsPage(driver);
        String result = transferPage.transferFunds(
                PropertyReader.getProperty("transferAmount"), checkingAccountId, savingsAccountId);

        Assert.assertEquals(result, "Transfer Complete!", "Transfer confirmation heading mismatch");

        homePage.goToAccountsOverview();
        double checkingAfter = overviewPage.getAccountBalance(checkingAccountId);
        double savingsAfter = overviewPage.getAccountBalance(savingsAccountId);

        Assert.assertEquals(checkingAfter, Math.round((checkingBefore - transferAmt) * 100.0) / 100.0,
                "Checking balance did not decrease by transfer amount");
        Assert.assertEquals(savingsAfter, Math.round((savingsBefore + transferAmt) * 100.0) / 100.0,
                "Savings balance did not increase by transfer amount");
    }

    @Test(priority = 4, dependsOnMethods = "test02_OpenNewSavingsAccount",
            description = "Flow 4: Pay an external bill via Bill Pay -> verify payment confirmation")
    public void test04_PayExternalBill() {
        homePage.goToBillPay();
        BillPayPage billPayPage = new BillPayPage(driver);

        String confirmation = billPayPage.payBill(
                PropertyReader.getProperty("payeeName"),
                PropertyReader.getProperty("payeeAddress"),
                PropertyReader.getProperty("payeeCity"),
                PropertyReader.getProperty("payeeState"),
                PropertyReader.getProperty("payeeZip"),
                PropertyReader.getProperty("payeePhone"),
                PropertyReader.getProperty("payeeAccount"),
                PropertyReader.getProperty("billAmount"),
                checkingAccountId
        );

        Assert.assertEquals(confirmation, "Bill Payment Complete", "Bill payment confirmation mismatch");
    }

    @Test(priority = 5, dependsOnMethods = "test04_PayExternalBill",
            description = "Flow 5: Find transactions by Amount or Date Range -> verify ledger entry")
    public void test05_FindTransactionsByAmountAndDateRange() {
        homePage.goToFindTransactions();
        FindTransactionsPage findPage = new FindTransactionsPage(driver);

        int countByAmount = findPage.findByAmount(checkingAccountId, PropertyReader.getProperty("billAmount"));
        Assert.assertTrue(countByAmount >= 1, "Expected at least 1 transaction matching bill amount");

        String today = LocalDate.now().format(DateTimeFormatter.ofPattern("MM-dd-yyyy"));
        homePage.goToFindTransactions();
        int countByDate = findPage.findByDateRange(checkingAccountId, today, today);
        Assert.assertTrue(countByDate >= 1, "Expected at least 1 transaction for today's date range");
    }

    @Test(priority = 6, dependsOnMethods = "test02_OpenNewSavingsAccount",
            description = "Flow 6: Request a Loan (approved scenario: sufficient down payment/balance)")
    public void test06_RequestLoanApproved() {
        homePage.goToRequestLoan();
        RequestLoanPage loanPage = new RequestLoanPage(driver);

        String status = loanPage.applyForLoan(
                PropertyReader.getProperty("approvedLoanAmount"),
                PropertyReader.getProperty("approvedDownPayment"),
                checkingAccountId
        );

        Assert.assertEquals(status, "Approved", "Expected loan request to be Approved");
    }

    @Test(priority = 7, dependsOnMethods = "test02_OpenNewSavingsAccount",
            description = "Flow 7: Request a Loan (denied scenario: insufficient funds)")
    public void test07_RequestLoanDenied() {
        homePage.goToRequestLoan();
        RequestLoanPage loanPage = new RequestLoanPage(driver);

        String status = loanPage.applyForLoan(
                PropertyReader.getProperty("deniedLoanAmount"),
                PropertyReader.getProperty("deniedDownPayment"),
                checkingAccountId
        );

        Assert.assertEquals(status, "Denied", "Expected loan request to be Denied due to insufficient funds");
    }

    @Test(priority = 8, dependsOnMethods = "test01_RegisterNewCustomerAndVerifyAutoLogin",
            description = "Flow 8: Update contact information -> re-login -> verify persistence")
    public void test08_UpdateContactInfoAndVerifyPersistence() {
        homePage.goToUpdateContactInfo();
        UpdateProfilePage profilePage = new UpdateProfilePage(driver);

        String newAddress = PropertyReader.getProperty("updatedAddress");
        String newCity = PropertyReader.getProperty("updatedCity");
        String newPhone = PropertyReader.getProperty("updatedPhone");

        String heading = profilePage.updateContactInfo(newAddress, newCity, newPhone);
        Assert.assertEquals(heading, "Profile Updated", "Profile update confirmation missing");

        homePage.logout();
        homePage.login(generatedUsername, password);
        Assert.assertTrue(homePage.isLoggedIn(), "Re-login failed after updating profile");

        homePage.goToUpdateContactInfo();
        Assert.assertEquals(profilePage.getPersistedAddress(), newAddress, "Updated address did not persist");
        Assert.assertEquals(profilePage.getPersistedCity(), newCity, "Updated city did not persist");
        Assert.assertEquals(profilePage.getPersistedPhone(), newPhone, "Updated phone did not persist");
    }

    @Test(priority = 9, dependsOnMethods = "test03_TransferFundsAndVerifyBalances",
            description = "Flow 9: Verify Accounts Overview total equals the sum of individual accounts")
    public void test09_VerifyAccountsOverviewTotalEqualsSum() {
        homePage.goToAccountsOverview();
        AccountsOverviewPage overviewPage = new AccountsOverviewPage(driver);

        double individualSum = overviewPage.getSumOfIndividualBalances();
        double displayedTotal = overviewPage.getDisplayedTotalBalance();

        Assert.assertEquals(displayedTotal, individualSum,
                "Accounts Overview Total does not equal sum of individual account balances");
    }

    @Test(priority = 10, dependsOnMethods = "test04_PayExternalBill",
            description = "Flow 10: Cross-check UI transaction history against ParaBank REST API")
    public void test10_CrossCheckUITransactionsWithRestApi() throws Exception {
        homePage.goToAccountsOverview();
        AccountsOverviewPage overviewPage = new AccountsOverviewPage(driver);
        int uiTxnCount = overviewPage.openAccountActivityAndGetTransactionCount(checkingAccountId);

        String apiUrl = PropertyReader.getProperty("apiBaseUrl")
                + "/accounts/" + checkingAccountId + "/transactions";

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(apiUrl))
                .header("Accept", "application/json")
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        Assert.assertEquals(response.statusCode(), 200, "ParaBank REST API did not return HTTP 200");

        String responseBody = response.body();
        int apiTxnCount = responseBody.split("\"id\":").length - 1;
        LoggerUtils.info("API transaction count for account " + checkingAccountId + ": " + apiTxnCount);

        Assert.assertEquals(uiTxnCount, apiTxnCount,
                "UI transaction history count does not match ParaBank REST API count");
    }
}