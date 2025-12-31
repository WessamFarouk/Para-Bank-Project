import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class RegisterTest extends BaseTest {

    @Test
    public void RegistertestCase() {
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.register("Omar", "Mester", "123 Main St", "Springfield", "IL", "62701", "2175551234", "1233", "mesterTester20", "123456789Omar");
    }

}
