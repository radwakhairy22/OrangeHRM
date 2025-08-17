package utilities;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import java.util.List;

public class ElementHelper {
    private static final int waitingTime = 20;

    public static WebElement waitForVisibility(WebDriver driver, By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(waitingTime));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static WebElement waitForClickable(WebDriver driver, By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(waitingTime));
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public static void click(WebDriver driver, By locator) {
        waitForClickable(driver, locator).click();
    }

    public static void sendText(String text, WebDriver driver, By locator) {
        WebElement element = waitForVisibility(driver, locator);
        element.clear();
        element.sendKeys(text);
    }

    public static  String getCurrentUrl(WebDriver driver){
        return driver.getCurrentUrl();}
    public static List<WebElement> getElements(WebDriver driver, By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(waitingTime));
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
        return driver.findElements(locator);
    }

    public static void selectTextFromDropDownByText(String text, WebDriver driver, By dropdownLocator) {
        WebElement dropdown = waitForVisibility(driver, dropdownLocator);
        dropdown.click();
        List<WebElement> options = dropdown.findElements(By.xpath(".//span"));
        boolean found = false;
        for (WebElement option : options) {
            if (option.getText().trim().equals(text)) {
                option.click();
                found = true;
                break;
            }
        }
        if (!found) {
            throw new RuntimeException("Option '" + text + "' not found in dropdown");
        }
    }

}

