import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TransferFundsTest extends BaseTest {

    @Test
    public void transferFundstestCase(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("mesterTester20", "123456789Omar");
        TransferFundsPage transferFundsPage = new TransferFundsPage(driver);
        transferFundsPage.transferFunds("200", "28218", "28218");
    }
}
