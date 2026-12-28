package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.*;

import java.util.*;

public class CartPage extends BasePage {
    private final By rows = By.className("cart_item"), checkoutButton = By.id("checkout");

    public CartPage(WebDriver d) {
        super(d);
    }

    @Step("Read cart item names")
    public List<String> getItemNames() {
        return driver.findElements(rows).stream().map(r -> r.findElement(By.className("inventory_item_name")).getText()).toList();
    }

    @Step("Remove {name} from cart")
    public CartPage remove(String name) {
        row(name).findElement(By.cssSelector("button")).click();
        return this;
    }

    private WebElement row(String name) {
        return driver.findElements(rows).stream().filter(r -> r.findElement(By.className("inventory_item_name")).getText().equals(name)).findFirst().orElseThrow();
    }

    @Step("Return to products")
    public ProductsPage backToProducts() {
        driver.findElement(By.id("continue-shopping")).click();
        return new ProductsPage(driver);
    }

    @Step("Start checkout")
    public CheckoutInfoPage checkout() {
        click(checkoutButton);
        return new CheckoutInfoPage(driver);
    }
}

