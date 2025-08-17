import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utilities.DriverManger;

public class BaseTest {

    @BeforeMethod
    public void setUp() {
        DriverManger.initiation();
    }

    @AfterMethod
    public void tearDown() {
        DriverManger.closeDriver();
    }
}

