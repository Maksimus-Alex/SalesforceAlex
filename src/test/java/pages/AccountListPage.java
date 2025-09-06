package pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AccountListPage extends BasePage {

    public final String BASE_URL = "https://tms9-dev-ed.develop.lightning." +
            "force.com/lightning/r/Account/001WU00001DkuBNYAZ/view";

    public AccountListPage(WebDriver driver) {
        super(driver);
    }

    public void isPageOpened() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.forceToastMessage")));
    }
}
