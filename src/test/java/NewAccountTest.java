import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class NewAccountTest extends BaseTest {
    @Test
    public void openNewACcountTestCase(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("mesterTester20", "123456789Omar");
        NewAccountPage newAccountPage = new NewAccountPage(driver);
        newAccountPage.openNewAccount( "0", "28218");
    }
}
