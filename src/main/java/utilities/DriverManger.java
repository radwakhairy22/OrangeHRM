package utilities;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;


import java.time.Duration;
public class DriverManger {
    private static WebDriver driver;
    // get it from properties file
    static String BrowserName = LoadProperties.BROWSER;
    static String URL = LoadProperties.URL;

    // private constructor prevents creating new instances
    private DriverManger() {}
    public static void initiation() {
        if (BrowserName.trim().equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        } else if (BrowserName.trim().equalsIgnoreCase("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        } else if (BrowserName.trim().equalsIgnoreCase("edge")) {
            WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();
        } else if (BrowserName.trim().equalsIgnoreCase("remote")) {
        } else {
            System.out.print(" browser name not correct!!");
        }
        driver.get(URL);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.manage().window().maximize();
    }
    public static WebDriver getDriver() {
        if (driver == null) {
            initiation();
        }
        return driver;
    }

    //public static void closeDriver() {
    //driver.quit();
    // }
    public static void closeDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
