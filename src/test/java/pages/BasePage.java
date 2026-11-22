package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;
import utils.ExtentTestManager;

import java.time.Duration;
import java.util.Map;

public class BasePage {

    private static final By IOS_SAVE_PASSWORD_NOT_NOW = AppiumBy.accessibilityId("Not Now");

    protected final AppiumDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.wait.ignoring(StaleElementReferenceException.class);
    }

    protected boolean isAndroid() {
        return driver instanceof AndroidDriver;
    }

    protected void click(By locator) {
        ExtentTestManager.info("Click: " + locator);
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void enterText(By locator, String text) {
        var element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(text);
    }

    protected void scrollIntoView(By locator) {
        var element = (RemoteWebElement) wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        driver.executeScript("mobile: scroll", Map.of("element", element.getId(), "toVisible", true));
    }

    protected String getText(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
    }

    protected boolean isVisible(By locator) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    /**
     * Clicks an element that is present in the accessibility tree but may be reported as
     * not visible (e.g. iOS controls rendered behind an overlapping label).
     */
    protected void clickPresent(By locator) {
        wait.until(ExpectedConditions.presenceOfElementLocated(locator)).click();
    }

    /**
     * Reads a WebElement attribute from an element that may not be considered "visible"
     * by the platform's accessibility tree, only waiting for its presence.
     */
    protected String getPresentAttribute(By locator, String attribute) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator)).getAttribute(attribute);
    }

    protected void dismissIosSavePasswordPromptIfPresent(By nextPage) {
        if (isAndroid()) {
            return;
        }
        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(IOS_SAVE_PASSWORD_NOT_NOW),
                ExpectedConditions.visibilityOfElementLocated(nextPage)));
        if (driver.findElements(IOS_SAVE_PASSWORD_NOT_NOW).stream().anyMatch(WebElement::isDisplayed)) {
            click(IOS_SAVE_PASSWORD_NOT_NOW);
        }
    }
}
