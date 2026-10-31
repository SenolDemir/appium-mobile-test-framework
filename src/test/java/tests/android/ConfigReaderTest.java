package tests.android;

import org.testng.annotations.Test;
import utils.ConfigReader;

public class ConfigReaderTest {


    @Test
    public void printConfig() {
        System.out.println("Profile:  " + ConfigReader.getProfile());
        System.out.println("Platform: " + ConfigReader.get("platform"));
        System.out.println("Cloud:    " + ConfigReader.isCloud());
        System.out.println("Caps:     " + ConfigReader.getByPrefix("cap."));
    }
}
