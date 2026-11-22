package utils;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import tests.BaseTest;
import org.openqa.selenium.Capabilities;

public class TestListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        String description = result.getMethod().getDescription();
        ExtentTest test = ExtentTestManager.start(
                result.getMethod().getMethodName(),
                description == null ? "" : description);
        test.assignCategory(result.getMethod().getGroups());
        test.assignDevice(ConfigReader.getProfile());

        // for reporting details (device, platform, automation, session ID) in the report
        AppiumDriver driver = ((BaseTest) result.getInstance()).getDriver();
        Capabilities caps = driver.getCapabilities();
        String[][] rows = {
                {"Profile", ConfigReader.getProfile()},
                {"Device", cap(caps, "deviceName")},
                {"Platform version", cap(caps, "platformVersion")},
                {"Automation", cap(caps, "automationName")},
                {"Session ID", driver.getSessionId().toString()}
        };
        test.info(MarkupHelper.createTable(rows));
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

    // helper: the server may return keys with or without the "appium:" prefix
    // using in the report to show the capabilities used for the test
    private static String cap(Capabilities caps, String name) {
        Object v = caps.getCapability("appium:" + name);
        if (v == null) v = caps.getCapability(name);
        return v == null ? "n/a" : v.toString();
    }
}
