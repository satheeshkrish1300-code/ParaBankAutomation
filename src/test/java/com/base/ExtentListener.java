package com.base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.utils.ExtentManager;
import com.utils.LoggerUtils;
import com.utils.SeleniumUtils;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ExtentListener implements ITestListener {

    private static final ExtentReports extent = ExtentManager.createInstance();

    @Override
    public void onStart(ITestContext context) {
        LoggerUtils.info("Test Suite started: " + context.getName());
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest test = extent.createTest(result.getMethod().getMethodName(),
                result.getMethod().getDescription());
        ExtentManager.setTest(test);
        LoggerUtils.info("Test started: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentTest test = ExtentManager.getTest();
        test.log(Status.PASS, "Test Passed: " + result.getMethod().getMethodName());

        Object instance = result.getInstance();
        if (instance instanceof BaseTest) {
            WebDriver driver = ((BaseTest) instance).getDriver();
            if (driver != null) {
                String base64 = SeleniumUtils.captureBase64(driver);
                test.pass("Screenshot", MediaEntityBuilder.createScreenCaptureFromBase64String(base64).build());
            }
        }
        ExtentManager.removeTest();
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = ExtentManager.getTest();
        test.log(Status.FAIL, "Test Failed: " + result.getThrowable());

        Object instance = result.getInstance();
        if (instance instanceof BaseTest) {
            WebDriver driver = ((BaseTest) instance).getDriver();
            if (driver != null) {
                String base64 = SeleniumUtils.captureBase64(driver);
                test.fail("Failure Screenshot", MediaEntityBuilder.createScreenCaptureFromBase64String(base64).build());
            }
        }
        LoggerUtils.error("Test failed: " + result.getMethod().getMethodName(), result.getThrowable());
        ExtentManager.removeTest();
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTest test = ExtentManager.getTest();
        test.log(Status.SKIP, "Test Skipped: " + result.getThrowable());
        LoggerUtils.warn("Test skipped: " + result.getMethod().getMethodName());
        ExtentManager.removeTest();
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
        LoggerUtils.info("Test Suite finished. Passed: " + context.getPassedTests().size()
                + ", Failed: " + context.getFailedTests().size()
                + ", Skipped: " + context.getSkippedTests().size());
    }
}