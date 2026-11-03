package tests;

import io.appium.java_client.AppiumDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import utils.AppiumServerManager;
import utils.ConfigReader;
import utils.DriverFactory;

public class BaseTest {

    protected AppiumDriver driver;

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
