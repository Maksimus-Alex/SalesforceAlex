package tests;

import dto.Account;
import org.openqa.selenium.By;
import org.testng.annotations.Test;


public class AccountTest extends BaseTest {

    @Test
    public void checkCreateAccount() {
        Account account = new Account("Maksimus", "2986422854", "244585", "Cold",
                "42185497", "Prospect", "Banking", "Private",
                "Crossfit", "void hfnunsdu1253", "street 0021.2254");
        loginStep.auth("tborodich@tms.sandbox", "Password003!");
        accountStep.createAccount(account);
        driver.quit();
    }
//        @Test
//        public void checkAccount () {
//            loginPage.open();
//            loginPage.login("tborodich@tms.sandbox", "Password003!");
//            newAccountModule.createAccount("Maksimus", "2986422854", "244585", "Cold",
//                    "42185497", "Prospect", "Banking", "Private", "Google.com",
//                    "void hfnunsdu1253", "street 0021.2254");
//            driver.findElement(By.xpath("//*[@name = 'SaveEdit']")).click();
//            accountListPage.isPageOpened();
//            driver.quit();
//        }
    }
