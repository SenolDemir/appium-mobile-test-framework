package utils;

import com.aventstack.extentreports.ExtentTest;

public class ExtentTestManager {

    private static final ThreadLocal<ExtentTest> TEST = new ThreadLocal<>();

    private ExtentTestManager() {
    }

    public static ExtentTest start(String name, String description) {
        ExtentTest test = ExtentManager.get().createTest(name, description);
        TEST.set(test);
        return test;
    }

    public static ExtentTest get() {
        return TEST.get();
    }

    public static void info(String message) {
        if (TEST.get() != null) {
            TEST.get().info(message);
        }
    }

    public static void remove() {
        TEST.remove();
    }
}
