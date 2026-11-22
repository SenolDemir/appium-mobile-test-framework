package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {

    private static ExtentReports extent;

    private ExtentManager() {
    }

    public static synchronized ExtentReports get() {
        if (extent == null) {
            ExtentSparkReporter spark = new ExtentSparkReporter("target/extent-report/index.html");
            spark.config().setDocumentTitle("Appium Mobile Test Report");
            spark.config().setReportName("Sauce Labs My Demo App");
            spark.config().setTheme(Theme.DARK);

            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Profile", ConfigReader.getProfile());
            extent.setSystemInfo("Platform", ConfigReader.get("platform"));
            extent.setSystemInfo("Execution mode", ConfigReader.get("execution.mode", "local"));
        }
        return extent;
    }
}
