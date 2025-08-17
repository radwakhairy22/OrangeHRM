package Pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.ElementHelper;
import java.time.Duration;

public class AdminPage {
    WebDriver driver;

    By adminTab = By.xpath("//span[text()='Admin']");
    By recordsFoundText = By.xpath("//span[@class='oxd-text oxd-text--span']");
    By addButton = By.xpath("//button[normalize-space()='Add']");;
    By searchField = By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]");
    By searchButton = By.xpath("//button[normalize-space()='Search']");
    By resultsTable = By.xpath("//div[@class='oxd-table-body']");
    By deleteButton = By.xpath("//button[normalize-space()='Delete Selected']");
    By checkboxToDelete = By.xpath("//div[@role='row']/div[1]//span");
    By confirmDeleteButton = By.xpath("//button[normalize-space()='Yes, Delete']");


    public AdminPage(WebDriver driver) {
        this.driver = driver;
    }

    public void goToAdmin() {
        ElementHelper.click(driver, adminTab);
    }

    public int getNumberOfRecords() {
        WebElement element = driver.findElement(recordsFoundText);
        String text = element.getText();

        try {
            text = text.replaceAll("[^0-9]", "");
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            System.out.println("Failed to parse record count: " + text);
            return 0;
        }
    }

    public AddUserPage clickAdd() {
        ElementHelper.waitForVisibility(driver, addButton).click();
        return new AddUserPage(driver);
    }

    public void searchUser(String username) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(searchField));
        searchInput.clear();
        searchInput.sendKeys(username);
        WebElement searchBtn = wait.until(ExpectedConditions.elementToBeClickable(searchButton));
        searchBtn.click();
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        wait.until(ExpectedConditions.visibilityOfElementLocated(resultsTable));
    }

    public void deleteUser() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement checkbox = wait.until(ExpectedConditions.elementToBeClickable(checkboxToDelete));
        checkbox.click();
        WebElement delBtn = wait.until(ExpectedConditions.elementToBeClickable(deleteButton));
        delBtn.click();
        WebElement confirmBtn = wait.until(ExpectedConditions.elementToBeClickable(confirmDeleteButton));
        confirmBtn.click();
    }




}

