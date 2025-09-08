package pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AccountListPage extends BasePage {

    public final String BASE_URL = "https://tms9-dev-ed.develop.lightning.force.com/lightning/o/Account/new?";


    public AccountListPage(WebDriver driver) {
        super(driver);
    }

    public AccountListPage open(){
        driver.get(BASE_URL);
        return this;
    }

    public NewAccountModule isPageOpened() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//lightning-button/button ")));
        return new NewAccountModule(driver);
    }

}
