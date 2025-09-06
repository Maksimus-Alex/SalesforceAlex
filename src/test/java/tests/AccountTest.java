package tests;

import org.openqa.selenium.By;
import org.testng.annotations.Test;


public class AccountTest extends BaseTest {

    @Test
    public void checkCreateAccount() throws InterruptedException {
        loginPage.open();
        loginPage.login("tborodich@tms.sandbox", "Password003!");
        mainPage.open();
        accountPage.open();
        newAccountModule.createAccount("Maksimus", "2986422854", "244585", "Cold",
                "42185497", "Prospect", "Banking", "Private", "Google.com",
                "void hfnunsdu1253", "street 0021.2254");
        driver.findElement(By.xpath("//*[@name = 'SaveEdit']")).click();
        accountListPage.isPageOpened();
        driver.quit();
    }
}
