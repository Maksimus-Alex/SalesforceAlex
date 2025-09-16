package pages;


import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

@Log4j2
public class AccountListPage extends BasePage {

    public final String BASE_URL = "https://tms9-dev-ed.develop.lightning.force.com/lightning/o/Account/new?";


    public AccountListPage(WebDriver driver) {
        super(driver);
    }

    public AccountListPage open(){
        driver.get(BASE_URL);
        return this;
    }

    @Override
    public NewAccountModule isPageOpened(){
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@title='New']")));
        } catch (TimeoutException e) {
            log.error(e.getMessage());
            Assert.fail("Page isn't opened");
        }
        return new NewAccountModule(driver);
    }

}
