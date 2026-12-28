package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.*;

public class CheckoutCompletePage extends BasePage {
    private final By header = By.className("complete-header"), back = By.id("back-to-products");

    public CheckoutCompletePage(WebDriver d) {
        super(d);
    }

    @Step("Read completion header")
    public String getHeader() {
        return text(header);
    }

    @Step("Return to products")
    public ProductsPage backHome() {
        click(back);
        return new ProductsPage(driver);
    }
}
