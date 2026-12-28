package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.*;

public class LoginPage extends BasePage {
    private final By user = By.id("user-name"), pass = By.id("password"), submit = By.id("login-button"), error = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver d) {
        super(d);
    }

    @Step("Open login page")
    public LoginPage open() {
        driver.get(config.Config.BASE_URL);
        return this;
    }

    @Step("Log in as {username}")
    public ProductsPage loginAs(String username) {
        type(user, username);
        type(pass, config.Config.PASSWORD);
        click(submit);
        return new ProductsPage(driver);
    }

    @Step("Submit login expecting error for {username}")
    public String loginExpectingError(String username, String password) {
        type(user, username);
        type(pass, password);
        click(submit);
        return text(error);
    }
}
