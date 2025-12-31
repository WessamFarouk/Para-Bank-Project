import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.openqa.selenium.support.ui.Select;


public class TransferFundsPage extends BasePage{

    //Transfer Funds
    By transferFundsLink = By.linkText("Transfer Funds");
    By amountField = By.cssSelector("#amount[type='text']");
    //By fromAccountDropdown = new ByChained(By.cssSelector("select#fromAccountId"), By.id("option[value='13677'][selected='selected']"));
    By fromAccountDropdown = By.cssSelector("#fromAccountId.input");
    //By toAccountDropdown = new ByChained(By.cssSelector("select#toAccountId"), By.id("option[value='13788']"));
    By toAccountDropdown = By.cssSelector("#toAccountId.input");
    By transferButton = By.cssSelector("input.button");
    By accountOverviewLink = By.linkText("Accounts Overview");

    //Constructor

    public TransferFundsPage(WebDriver driver) {
        super(driver);
    }

    //Methods and Functions
    public void transferFunds(String amount, String fromAccountValue, String toAccountValue){
        findElement(transferFundsLink).click();
        findElement(amountField).sendKeys(amount);
        Select fromAccountDropdownSelect = new Select(findElement(fromAccountDropdown));
        fromAccountDropdownSelect.selectByValue(fromAccountValue); // Select the first account
        Select toAccountDropdownSelect = new Select(findElement(toAccountDropdown));
        toAccountDropdownSelect.selectByValue(toAccountValue); // Select the second account
        findElement(transferButton).click();
        findElement(accountOverviewLink).click();
    }
}
