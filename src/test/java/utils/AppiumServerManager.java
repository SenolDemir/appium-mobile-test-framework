package utils;

import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import io.appium.java_client.service.local.flags.GeneralServerFlag;
import io.github.cdimascio.dotenv.Dotenv;

import java.io.File;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.URL;
import java.time.Duration;

public class AppiumServerManager {

    private static final Dotenv ENV = Dotenv.configure().ignoreIfMissing().load();
    private static final String HOST = "127.0.0.1";
    private static final int PORT = Integer.parseInt(ENV.get("APPIUM_PORT", "4723"));

    private static AppiumDriverLocalService service;

    private AppiumServerManager() {
    }

    public static synchronized void start() {
        if (service != null && service.isRunning()) {
            return;
        }

        // If you already started Appium manually, reuse it instead of failing.
        if (isPortInUse()) {
            System.out.println("Appium already running on port " + PORT + ". Reusing it.");
            return;
        }

        AppiumServiceBuilder builder = new AppiumServiceBuilder()
                .withIPAddress(HOST)
                .usingPort(PORT)
                .withTimeout(Duration.ofSeconds(60))
                .withArgument(GeneralServerFlag.LOG_LEVEL, "info")
                .withLogFile(new File("target/appium.log"));

        String mainJs = ENV.get("APPIUM_MAIN_JS");
        if (mainJs != null && !mainJs.isBlank()) {
            builder.withAppiumJS(new File(mainJs));
        }

        String nodePath = ENV.get("NODE_PATH_BIN");
        if (nodePath != null && !nodePath.isBlank()) {
            builder.usingDriverExecutable(new File(nodePath));
        }

        service = AppiumDriverLocalService.buildService(builder);
        service.start();
        System.out.println("Appium started at " + service.getUrl());
    }

    public static synchronized void stop() {
        if (service != null && service.isRunning()) {
            service.stop();
            System.out.println("Appium stopped.");
        }
        service = null;
    }

    public static URL getUrl() {
        try {
            return service != null ? service.getUrl() : new URL("http://" + HOST + ":" + PORT);
        } catch (Exception e) {
            throw new IllegalStateException("Invalid Appium URL", e);
        }
    }

    private static boolean isPortInUse() {
        try (Socket socket = new Socket()) {
            socket.connect(new InetSocketAddress(HOST, PORT), 500);
            return true;
        } catch (IOException e) {
            return false;
        }
    }
}
