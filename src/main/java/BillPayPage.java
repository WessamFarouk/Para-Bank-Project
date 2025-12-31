import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BillPayPage extends BasePage {
    By billPayLink = By.xpath("//a[text()='Bill Pay']");
    By PayeeNameField = By.cssSelector("input.input[name='payee.name']");
    By addressField = By.cssSelector("input.input[name='payee.address.street']");
    By cityField = By.cssSelector("input.input[name='payee.address.city']");
    By stateField = By.cssSelector("input.input[name='payee.address.state']");
    By zipCodeField = By.cssSelector("input.input[name='payee.address.zipCode']");
    By phoneNumber = By.cssSelector("input[name='payee.phoneNumber']");
    By accountnumber = By.cssSelector("input[name='payee.accountNumber']");
    By verifyAccountNumber = By.cssSelector("input[name='verifyAccount']");
    By amount = By.cssSelector("input[name='amount']");
    By fromAccount = By.cssSelector("select[name='fromAccountId']");
    By sendPaymentButton = By.cssSelector("input[value = 'Send Payment']");



    //Constructor


    public BillPayPage(WebDriver driver) {
        super(driver);
    }

    //Methods and Functions
    public void payBill(String payeeName, String address, String city, String state, String zipCode, String phone, String accountNumber, String verifyAccount, String amountValue) {
        findElement(billPayLink).click();
        findElement(PayeeNameField).sendKeys(payeeName);
        findElement(addressField).sendKeys(address);
        findElement(cityField).sendKeys(city);
        findElement(stateField).sendKeys(state);
        findElement(zipCodeField).sendKeys(zipCode);
        findElement(phoneNumber).sendKeys(phone);
        findElement(accountnumber).sendKeys(accountNumber);
        findElement(verifyAccountNumber).sendKeys(verifyAccount);
        findElement(amount).sendKeys(amountValue);
        findElement(fromAccount).click();
        /*Select fromAccountSelect = new Select(findElement(fromAccount));
        fromAccountSelect.selectByValue(fromAccountValue);*/
        findElement(sendPaymentButton).click();

    }
}
