import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class RegisterPage extends BasePage {

    //Register Page Elements
    By registerButton = By.linkText("Register");
    By firstNameField = By.id("customer.firstName");
    By lastNameField = By.id("customer.lastName");
    By addressField = By.id("customer.address.street");
    By cityField = By.id("customer.address.city");
    By stateField = By.id("customer.address.state");
    By zipCodeField = By.id("customer.address.zipCode");
    By phoneField = By.id("customer.phoneNumber");
    By ssnField = By.id("customer.ssn");
    By usernameField = By.id("customer.username");
    By passwordField = By.id("customer.password");
    By confirmPasswordField = By.id("repeatedPassword");
    By submitButton = By.cssSelector("input[value='Register']");

    //Constructor
    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    //Methods and Functions
    public void register(String firstName, String lastName, String address, String city, String state,
                         String zipCode, String phone, String ssn, String username, String password) {
        findElement(registerButton).click();
        findElement(firstNameField).sendKeys(firstName);
        findElement(lastNameField).sendKeys(lastName);
        findElement(addressField).sendKeys(address);
        findElement(cityField).sendKeys(city);
        findElement(stateField).sendKeys(state);
        findElement(zipCodeField).sendKeys(zipCode);
        findElement(phoneField).sendKeys(phone);
        findElement(ssnField).sendKeys(ssn);
        findElement(usernameField).sendKeys(username);
        findElement(passwordField).sendKeys(password);
        findElement(confirmPasswordField).sendKeys(password);
        findElement(submitButton).click();
}



}
