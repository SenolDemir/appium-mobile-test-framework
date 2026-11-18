package utils;

import io.github.cdimascio.dotenv.Dotenv;
import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class ConfigReader {
    private static final String DEFAULT_PROFILE = "android-emulator";
    private static final Pattern PLACEHOLDER = Pattern.compile("\\$\\{([^}]+)}");
    private static final Dotenv ENV = Dotenv.configure().ignoreIfMissing().load();

    private static final String PROFILE = resolveProfile();
    private static final Properties PROPS = loadProfile(PROFILE);

    private ConfigReader() {
    }

    public static String getProfile() {
        return PROFILE;
    }

    public static String get(String key) {
        String value = rawValue(key);
        if (value == null) {
            throw new IllegalStateException(
                    "Missing config key '" + key + "' in profile '" + PROFILE + "'");
        }
        return resolvePlaceholders(value.trim());
    }

    public static String get(String key, String defaultValue) {
        return has(key) ? get(key) : defaultValue;
    }

    public static String getDemoUsername() {
        return getDemoCredential("DEMO_USERNAME");
    }

    public static String getDemoPassword() {
        return getDemoCredential("DEMO_PASSWORD");
    }

    public static boolean has(String key) {
        return rawValue(key) != null;
    }

    public static int getInt(String key) {
        return Integer.parseInt(get(key));
    }

    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(get(key));
    }

    public static boolean isCloud() {
        return "cloud".equalsIgnoreCase(get("execution.mode", "local"));
    }

    /** Returns all keys starting with the prefix, with the prefix removed. */
    public static Map<String, String> getByPrefix(String prefix) {
        Map<String, String> result = new LinkedHashMap<>();
        for (String key : PROPS.stringPropertyNames()) {
            if (key.startsWith(prefix)) {
                result.put(key.substring(prefix.length()), get(key));
            }
        }
        return result;
    }

    // ---------- internals ----------

    /** Priority: -Dkey=value, then the profile file. */
    private static String rawValue(String key) {
        String override = System.getProperty(key);
        return override != null ? override : PROPS.getProperty(key);
    }

    /** Priority: -Dprofile, then PROFILE env var, then .env, then default. */
    private static String resolveProfile() {
        String profile = System.getProperty("profile");
        if (profile == null || profile.isBlank()) profile = System.getenv("PROFILE");
        if (profile == null || profile.isBlank()) profile = ENV.get("PROFILE");
        return (profile == null || profile.isBlank()) ? DEFAULT_PROFILE : profile.trim();
    }

    private static Properties loadProfile(String profile) {
        String path = "config/" + profile + ".properties";
        try (InputStream in = ConfigReader.class.getClassLoader().getResourceAsStream(path)) {
            if (in == null) {
                throw new IllegalStateException("Profile file not found on classpath: " + path);
            }
            Properties props = new Properties();
            props.load(in);
            return props;
        } catch (IOException e) {
            throw new IllegalStateException("Could not read " + path, e);
        }
    }

    /** Replaces ${NAME} with an environment variable or a .env value. */
    private static String resolvePlaceholders(String value) {
        Matcher m = PLACEHOLDER.matcher(value);
        StringBuilder sb = new StringBuilder();
        while (m.find()) {
            String name = m.group(1);
            String replacement = System.getenv(name);
            if (replacement == null) replacement = ENV.get(name);
            if (replacement == null) {
                throw new IllegalStateException(
                        "Value for ${" + name + "} not found. Add it to .env or set it as an environment variable.");
            }
            m.appendReplacement(sb, Matcher.quoteReplacement(replacement));
        }
        m.appendTail(sb);
        return sb.toString();
    }

    private static String getDemoCredential(String key) {
        String value = System.getenv(key);
        if (value == null) value = ENV.get(key);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException(
                    "Missing demo credential '" + key + "'. Add it to .env or set it as an environment variable.");
        }
        return value;
    }
}
