package pages;

import dto.Account;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import wrappers.Checkbox;
import wrappers.Input;
import wrappers.PickList;
import wrappers.TextArea;

public class NewAccountModule extends BasePage {

    public NewAccountModule(WebDriver driver) {
        super(driver);
    }

    @Override
    public BasePage open() {
        return null;
    }

    @Override
    public BasePage isPageOpened() {
        return null;
    }

    @Step("Заполнение строк")
    public NewAccountModule createAccount(Account account) {
        new Input(driver, "Account Name").write(account.getName());
        new Input(driver, "Phone").write(account.getPhone());
        new Input(driver, "Fax").write(account.getFax());
        new Input(driver, "Account Number").write(account.getNamber());
        new Input(driver, "Account Site").write(account.getSite());
        new PickList(driver, "Rating").select(account.getRating());
        new PickList(driver, "Type").select(account.getType());
        new PickList(driver, "Industry").select(account.getIndustry());
        new PickList(driver, "Ownership").select(account.getOwnership());
        new TextArea(driver, "Billing Street").write(account.getBstreet());
        new TextArea(driver, "Shipping Street").write(account.getSstreet());
        new Checkbox(driver, "VIP Client").findAndMark();
        new Checkbox(driver, "TeachMeSkills").findAndMark();
        return this;
    }

    public AccountPage clickButton(){
        driver.findElement(By.xpath("//*[@name = 'SaveEdit']")).click();
        return new AccountPage(driver);
    }

}
