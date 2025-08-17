package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utilities.ElementHelper;

public class LoginPage {
    WebDriver driver;
    private final By usernameFld = By.name("username");
    private final By passwordFld = By.name("password");
    private final By loginBtn = By.cssSelector("button[type='submit']");


    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void login(String usr, String pwd) {
        ElementHelper.sendText(usr, driver, usernameFld);
        ElementHelper.sendText(pwd, driver, passwordFld);
        ElementHelper.waitForClickable(driver, loginBtn).click();

    }
}

