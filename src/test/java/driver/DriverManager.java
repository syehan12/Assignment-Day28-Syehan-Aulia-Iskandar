package driver;

import utils.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;

public class DriverManager {
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static WebDriver getDriver() {
        if (driver.get() == null) {
            String browser = ConfigReader.getProperty("browser").toLowerCase();
            WebDriver webDriver;

            switch (browser) {
                case "firefox":
                    webDriver = new FirefoxDriver();
                    break;
                case "chrome":
                default:
                    webDriver = new ChromeDriver();
                    break;
            }

            webDriver.manage().window().maximize();
            webDriver.manage().timeouts().implicitlyWait(
                    Duration.ofSeconds(Long.parseLong(ConfigReader.getProperty("implicitWait")))
            );
            driver.set(webDriver);
        }
        return driver.get();
    }

    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}