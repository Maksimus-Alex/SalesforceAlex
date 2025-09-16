package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AccountPage extends BasePage {


    private final By MESSAGE = By.cssSelector("div[data-key='success']");
    private final By ANCHOR = By.cssSelector(".record-page-decorator > " +
            "records-record-layout-event-broker:nth-child(1)");

    public AccountPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public BasePage open() {
        return null;
    }

    @Override
    public AccountPage isPageOpened() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(MESSAGE));
        return this;
    }
}
