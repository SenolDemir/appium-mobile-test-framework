package utils;

import org.openqa.selenium.remote.DesiredCapabilities;

import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class CapabilitiesFactory {

    // Appium expects these as text, even if they look like numbers (e.g. 15)
    private static final Set<String> STRING_KEYS =
            Set.of("platformVersion", "deviceName", "udid", "app", "appWaitActivity");

    private CapabilitiesFactory() {
    }

    public static DesiredCapabilities build() {
        DesiredCapabilities caps = new DesiredCapabilities();

        for (Map.Entry<String, String> entry : ConfigReader.getByPrefix("cap.").entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();

            if (key.equals("app")) {
                value = resolveAppPath(value);
            }

            Object typedValue = STRING_KEYS.contains(key) ? value : convert(value);

            // platformName is a standard W3C capability, so it gets no "appium:" prefix
            String capName = key.equals("platformName") ? key : "appium:" + key;
            caps.setCapability(capName, typedValue);
        }

        Map<String, String> sauceOptions = ConfigReader.getByPrefix("sauce.");
        if (!sauceOptions.isEmpty()) {
            caps.setCapability("sauce:options", new LinkedHashMap<String, Object>(sauceOptions));
        }

        return caps;
    }

    private static Object convert(String value) {
        if (value.equalsIgnoreCase("true") || value.equalsIgnoreCase("false")) {
            return Boolean.parseBoolean(value);
        }
        if (value.matches("-?\\d+")) {
            return Integer.parseInt(value);
        }
        return value;
    }

    /** Relative paths become absolute. Cloud ids like bs://... or URLs stay unchanged. */
    private static String resolveAppPath(String app) {
        boolean isRemote = app.startsWith("http") || app.startsWith("bs://") || app.startsWith("storage:");
        if (isRemote || new File(app).isAbsolute()) {
            return app;
        }
        return new File(System.getProperty("user.dir"), app).getAbsolutePath();
    }
}
