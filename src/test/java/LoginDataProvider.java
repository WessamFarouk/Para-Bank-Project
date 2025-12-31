import org.testng.annotations.DataProvider;

public class LoginDataProvider {

    @DataProvider(name = "loginCredentials")
    public Object[][] getLoginCredentials() {
        return new Object[][]{

                //Negative path
                {"hahaha", "123456789Omar"},
                {"mesterTester20", "12"},
                {" ", "123456789Omar"},
                {"mesterTester20", ""},
                {" ", " "},
                //Happy path
                {"mesterTester20", "123456789Omar"},

        };
    }
}
