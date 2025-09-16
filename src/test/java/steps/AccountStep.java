package steps;

import dto.Account;
import org.openqa.selenium.WebDriver;
import pages.AccountListPage;
import pages.AccountPage;
import pages.NewAccountModule;

public class AccountStep {

    AccountPage accountPage;
    AccountListPage accountListPage;
    NewAccountModule newAccountModule;

    public AccountStep (WebDriver driver) {
        accountListPage = new AccountListPage(driver);
        newAccountModule = new NewAccountModule(driver);
        accountPage = new AccountPage(driver);
    }

    public void createAccount (Account account){
        accountListPage.open()
                .isPageOpened()
                .createAccount(account)
                .clickButton()
                .isPageOpened();
    }
}
