package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPageFactory extends BasePage {

    @FindBy(id = "username")
    WebElement userNameField;
    @FindBy(id = "password")
    WebElement passwordField;
    @FindBy(id = "Login")
    WebElement loginButton;

    private final By USERNAME_INPUT = By.xpath("//*[@id='username']");
    private final By PASSWORD = By.xpath("//*[@id='password']");
    private final By LOGIN_BUTTON = By.xpath("//*[@id='Login']");

    public LoginPageFactory(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @Step("Открытие страницы ")
    public BasePage open() {
        driver.get(BASE_URL);
        wait.until(ExpectedConditions.visibilityOf(loginButton));
        return null;
    }

    @Override
    public BasePage isPageOpened() {
        return null;
    }

    @Step("Вход в магазин SauceDemo ")
    public void login(String user, String password) {
        userNameField.sendKeys(user);
        passwordField.sendKeys(password);
        loginButton.click();

    }
}
