package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class MainPage extends BasePage {

    public final String BASE_URL = "https://tms9-dev-ed.develop.lightning.force.com/lightning/setup/SetupOneHome/home";

    public MainPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открыть страницу + проверка перехода на страницу")
    public void open() {
        driver.get(BASE_URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".uiImage")));
    }


}
