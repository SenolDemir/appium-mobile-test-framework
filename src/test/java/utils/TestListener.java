package utils;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.ExtentTest;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import tests.BaseTest;

public class TestListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        String description = result.getMethod().getDescription();
        ExtentTest test = ExtentTestManager.start(
                result.getMethod().getMethodName(),
                description == null ? "" : description);
        test.assignCategory(result.getMethod().getGroups());
        test.assignDevice(ConfigReader.getProfile());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentTestManager.get().pass("Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = ExtentTestManager.get();
        test.fail(result.getThrowable());
        try {
            AppiumDriver driver = ((BaseTest) result.getInstance()).getDriver();
            String base64 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
            test.fail("Screenshot at failure",
                    MediaEntityBuilder.createScreenCaptureFromBase64String(base64).build());
        } catch (Exception e) {
            test.warning("Could not capture screenshot: " + e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTestManager.get().skip(
                result.getThrowable() != null ? result.getThrowable().getMessage() : "Test skipped");
    }

    @Override
    public void onFinish(ITestContext context) {
        ExtentManager.get().flush();
        ExtentTestManager.remove();
    }
}
