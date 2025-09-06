package pages;

import org.openqa.selenium.WebDriver;

public class AccountPage extends BasePage {

    public final String BASE_URL = "https://tms9-dev-ed.develop.lightning.force.com/lightning/o/Account/new?count";

    public AccountPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(BASE_URL);
    }
}
