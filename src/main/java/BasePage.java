import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;

public class BasePage {
    //Attributes
     protected WebDriver driver;





    //Constructor
    public BasePage(WebDriver driver) {
        this.driver = driver;
    }

    //Methods/Functions
    protected WebElement findElement(By by) {
        return driver.findElement(by);
    }

    public void navigateTo(String url) {
        driver.navigate().to(url);
    }

    /*public void maximizeWindow() {
        driver.manage().window().maximize();
    }*/
}
