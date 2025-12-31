import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class NewAccountPage extends BasePage{

    //new account
    By openNewAccountLink = By.linkText("Open New Account");
    //By accountTypeDropdown = new ByChained(By.cssSelector("select#type"), By.cssSelector("option[value='0']"));  // 0 for Checking, 1 for Savings
    By accountTypeDropdown = By.cssSelector("select#type");
    By accountNumberField = By.cssSelector("select#fromAccountId.input");
    By openAccountButton = By.cssSelector("input.button");

    //Constructor
    public NewAccountPage(WebDriver driver) {
        super(driver);
    }

    //Methods and Functions
    public void openNewAccount(String accountTypeValue, String accountNumber){
        findElement(openNewAccountLink).click();
        Select accountTypeDropdownSelect = new Select(findElement(accountTypeDropdown));
        accountTypeDropdownSelect.selectByValue(accountTypeValue);
        Select accountNumberSelect = new Select(findElement(accountNumberField));
        accountNumberSelect.selectByValue(accountNumber);
        findElement(openAccountButton).click();
    }





}
