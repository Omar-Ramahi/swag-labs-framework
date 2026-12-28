package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.*;

public class CheckoutInfoPage extends BasePage {
    private final By first = By.id("first-name"), last = By.id("last-name"), zip = By.id("postal-code"), cont = By.id("continue"), error = By.cssSelector("[data-test='error']");

    public CheckoutInfoPage(WebDriver d) {
        super(d);
    }

    @Step("Fill checkout information")
    public CheckoutInfoPage fill(String f, String l, String z) {
        type(first, f);
        type(last, l);
        type(zip, z);
        return this;
    }

    @Step("Continue to order overview")
    public CheckoutOverviewPage continueToOverview() {
        click(cont);
        return new CheckoutOverviewPage(driver);
    }

    @Step("Continue expecting validation error")
    public String continueExpectingError() {
        click(cont);
        return text(error);
    }
}
