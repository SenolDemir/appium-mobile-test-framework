package tests;

import io.appium.java_client.AppiumDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Listeners;
import utils.AppiumServerManager;
import utils.ConfigReader;
import utils.DriverFactory;
import utils.TestListener;

@Listeners(TestListener.class)
public class BaseTest {

    protected AppiumDriver driver;

    public AppiumDriver getDriver() {
        return driver;
    }

    @BeforeSuite(alwaysRun = true)
    public void startServer() {
        if (!ConfigReader.isCloud()) {
            AppiumServerManager.start();
        }
    }

    @BeforeClass(alwaysRun = true)
    public void startSession() {
        System.out.println(">>> BaseTest.startSession() running");
        System.out.println("Running with profile: " + ConfigReader.getProfile());
        driver = DriverFactory.create();
    }

    @AfterMethod(alwaysRun = true)
    public void reportJobResult(ITestResult result) {
        if (driver != null && ConfigReader.isCloud()) {
            String jobStatus = result.isSuccess() ? "passed" : "failed";
            driver.executeScript("sauce:job-result=" + jobStatus);
        }
    }

    @AfterClass(alwaysRun = true)
    public void stopSession() {
        if (driver != null) {
            driver.quit();
        }
    }

    @AfterSuite(alwaysRun = true)
    public void stopServer() {
        AppiumServerManager.stop();
    }
}
