package pages;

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

    public NewAccountModule createAccount(String name, String phone, String fax, String rating, String namber,
                              String type, String industry, String ownership, String site,
                              String Bstreet, String Sstreet) {
        new Input(driver, "Account Name").write(name);
        new Input(driver, "Phone").write(phone);
        new Input(driver, "Fax").write(fax);
        new Input(driver, "Account Number").write(namber);
        new Input(driver, "Account Site").write(site);
        new PickList(driver, "Rating").select(rating);
        new PickList(driver, "Type").select(type);
        new PickList(driver, "Industry").select(industry);
        new PickList(driver, "Ownership").select(ownership);
        new TextArea(driver, "Billing Street").write(Bstreet);
        new TextArea(driver, "Shipping Street").write(Sstreet);
        new Checkbox(driver, "VIP Client").findAndMark();
        new Checkbox(driver, "TeachMeSkills").findAndMark();
        return this;
    }

    public AccountPage clickButton(){
        driver.findElement(By.xpath("//*[@name = 'SaveEdit']")).click();
        return new AccountPage(driver);
    }

}
