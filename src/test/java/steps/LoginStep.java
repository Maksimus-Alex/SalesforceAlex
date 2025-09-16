package steps;

import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pages.LoginPage;

public class LoginStep {

    LoginPage loginPage;

    public LoginStep (WebDriver driver){
        loginPage = new LoginPage(driver);
    }

    public void auth(String user, String password) {
        loginPage.open()
                .login(user, password);
    }
}
