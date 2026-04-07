package core;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverFactory {
     private static WebDriver driver;

    public static WebDriver getDriver() {
        if (driver == null) {

            String driverPath = ConfigReader.get("driver.path");
            System.setProperty("webdriver.firefox.driver", driverPath);
            driver = new FirefoxDriver();
        }
        return driver;
    }   
}
