import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class LoginPage extends BasePage{

    //login
    By usernameField = By.cssSelector("input.input[name='username']");
    By passwordField = By.cssSelector("input[name='password']");
    By loginButton = By.cssSelector("input.button");
    By logoutButton = By.linkText("Log Out");

    //Constructor

    public LoginPage(WebDriver driver) {
        super(driver);

    }

    //Methods and Functions
    public void login(String username, String password){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(usernameField));
        findElement(usernameField).clear();
        findElement(usernameField).sendKeys(username);
        findElement(passwordField).clear();
        findElement(passwordField).sendKeys(password);
        findElement(loginButton).click();
    }
}
