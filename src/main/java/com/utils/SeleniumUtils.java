package com.utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.UUID;

public class SeleniumUtils {

    private static WebDriver driver;
    private WebDriverWait wait;

    public SeleniumUtils(WebDriver driver, int timeoutSeconds) {
        SeleniumUtils.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
    }

    public static String getTitle() {
        return driver.getTitle();
    }

    public WebElement waitForVisibility(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    public WebElement waitForClickability(WebElement element) {
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public void click(WebElement element) {
        waitForClickability(element).click();
    }

    public void type(WebElement element, String text) {
        WebElement el = waitForVisibility(element);
        el.clear();
        el.sendKeys(text);
    }

    public String getText(WebElement element) {
        return waitForVisibility(element).getText();
    }

    public String getAttribute(WebElement element, String attribute) {
        return waitForVisibility(element).getAttribute(attribute);
    }

    public void selectByText(WebElement element, String text) {
        new Select(waitForVisibility(element)).selectByVisibleText(text);
    }

    public void selectByValue(WebElement element, String value) {
        new Select(waitForVisibility(element)).selectByValue(value);
    }

    public void selectByIndex(WebElement element, int index) {
        new Select(waitForVisibility(element)).selectByIndex(index);
    }

    public void hoverOver(WebElement element) {
        new Actions(driver).moveToElement(waitForVisibility(element)).perform();
    }

    public void dragAndDrop(WebElement source, WebElement target) {
        new Actions(driver).dragAndDrop(waitForVisibility(source), waitForVisibility(target)).perform();
    }

    public void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", waitForVisibility(element));
    }

    public void highlightElement(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].style.border='3px solid red'", waitForVisibility(element));
    }

    public String takeScreenshot(String folderPath) {
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String filePath = folderPath + File.separator + UUID.randomUUID() + ".png";
        try {
            FileUtils.copyFile(src, new File(filePath));
        } catch (IOException e) {
            LoggerUtils.error("Failed to save screenshot", e);
        }
        return filePath;
    }

    public boolean isDisplayed(WebElement element) {
        try {
            return waitForVisibility(element).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isEnabled(WebElement element) {
        try {
            return waitForVisibility(element).isEnabled();
        } catch (Exception e) {
            return false;
        }
    }

    public static String captureBase64(WebDriver driver) {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
    }
}