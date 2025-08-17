import org.testng.Assert;
import org.testng.annotations.Test;
import Pages.LoginPage;
import Pages.AdminPage;
import Pages.AddUserPage;
import utilities.DriverManger;

public class UserManagementTest extends BaseTest {

    @Test
    public void testAddAndDeleteUser() {
        LoginPage loginPage = new LoginPage(DriverManger.getDriver());
        AdminPage adminPage = new AdminPage(DriverManger.getDriver());
        AddUserPage addUserPage = new AddUserPage(DriverManger.getDriver());

        loginPage.login("Admin", "admin123");

        adminPage.goToAdmin();

        int beforeCount = adminPage.getNumberOfRecords();
        System.out.println("Number of records before adding user: " + beforeCount);

        adminPage.clickAdd();

        String newUsername = "radwa" + (System.currentTimeMillis() % 10000);
        addUserPage
                .chooseUserRole("Admin")
                .enterEmployeeName("a")
                .enterUsername(newUsername)
                .chooseStatus("Enabled")
                .enterPassword("Radwa_1234")
                .enterConfirmPassword("Radwa_1234")
                .clickSave();

        int afterCount = adminPage.getNumberOfRecords();
        System.out.println("Number of records after adding user: " + afterCount);
        Assert.assertEquals(afterCount, beforeCount + 1, "Record count did not increase by 1!");

        adminPage.searchUser(newUsername);

       adminPage.deleteUser();

        adminPage.goToAdmin();
        int finalCount = adminPage.getNumberOfRecords();
        System.out.println("Number of records after deleting user: " + finalCount);
        Assert.assertEquals(finalCount, beforeCount, "Record count did not decrease by 1!");

    }

}
