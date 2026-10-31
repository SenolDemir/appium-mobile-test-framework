package utils;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;

import java.net.MalformedURLException;
import java.net.URL;

public class DriverFactory {

    private DriverFactory() {
    }

    public static AppiumDriver create() {
        URL serverUrl = resolveServerUrl();
        var caps = CapabilitiesFactory.build();

        String platform = ConfigReader.get("platform").toLowerCase();
        return switch (platform) {
            case "android" -> new AndroidDriver(serverUrl, caps);
            case "ios" -> new IOSDriver(serverUrl, caps);
            default -> throw new IllegalStateException("Unknown platform: " + platform);
        };
    }

    private static URL resolveServerUrl() {
        if (ConfigReader.isCloud()) {
            try {
                return new URL(ConfigReader.get("server.url"));
            } catch (MalformedURLException e) {
                throw new IllegalStateException("Invalid server.url in profile", e);
            }
        }
        return AppiumServerManager.getUrl();
    }
}
