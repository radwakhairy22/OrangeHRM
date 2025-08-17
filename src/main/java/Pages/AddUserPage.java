package Pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.ElementHelper;
import java.time.Duration;
import java.util.List;

public class AddUserPage {
    WebDriver driver;

 By userRoleDropdown = By.xpath("//label[text()='User Role']/following::div[1]");
 By employeeNameField = By.xpath("//label[text()='Employee Name']/following::input[1]");
 By usernameField = By.xpath("//label[text()='Username']/following::input[1]");
 By statusDropdown = By.xpath("//label[text()='Status']/following::div[1]");
 By passwordField = By.xpath("//label[text()='Password']/following::input[1]");
 By confirmPasswordField = By.xpath("//label[text()='Confirm Password']/following::input[1]");
 By saveButton = By.xpath("//button[normalize-space()='Save']");

    public AddUserPage(WebDriver driver) {
        this.driver = driver;
    }

    public AddUserPage chooseUserRole(String role) {
        ElementHelper.selectTextFromDropDownByText(role, driver, userRoleDropdown);
        return this;
    }

    public AddUserPage chooseStatus(String status) {
        ElementHelper.selectTextFromDropDownByText(status, driver, statusDropdown);
        return this;
    }


    public AddUserPage enterEmployeeName(String empName) {
        WebElement input = driver.findElement(employeeNameField);
        input.clear();
        input.sendKeys(empName);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        List<WebElement> suggestions = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        By.xpath("//div[@role='listbox']//span")
                )
        );
        if (!suggestions.isEmpty()) {
            WebElement firstOption = suggestions.get(0);
            firstOption.click();
        } else {
            throw new RuntimeException("No employee suggestions found for: " + empName);
        }
        return this;
    }

    public AddUserPage enterUsername(String username) {
        WebElement input = driver.findElement(usernameField);
        input.clear();
        for (char ch : username.toCharArray()) {
            input.sendKeys(Character.toString(ch));
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        return this;
    }

    public AddUserPage enterPassword(String password) {
        ElementHelper.waitForVisibility(driver, passwordField).sendKeys(password);
        return this;
    }

    public AddUserPage enterConfirmPassword(String password) {
        ElementHelper.waitForVisibility(driver, confirmPasswordField).sendKeys(password);
        return this;
    }

    public void clickSave() {
        ElementHelper.waitForVisibility(driver, saveButton).click();
    }











}

