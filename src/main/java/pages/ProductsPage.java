package pages;

import io.qameta.allure.Step;
import model.Product;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;
import utils.PriceReader;

import java.util.*;

public class ProductsPage extends BasePage {
    private final By cards = By.className("inventory_item"), cart = By.className("shopping_cart_link"), badge = By.className("shopping_cart_badge"), sort = By.className("product_sort_container");

    public ProductsPage(WebDriver d) {
        super(d);
    }

    @Step("Read products")
    public List<Product> getProducts() {
        List<Product> out = new ArrayList<>();
        for (WebElement c : driver.findElements(cards)) {
            String n = c.findElement(By.className("inventory_item_name")).getText();
            double p = PriceReader.read(c.findElement(By.className("inventory_item_price")).getText());
            out.add(new Product(n, p));
        }
        return out;
    }

    @Step("Sort products by {visibleText}")
    public void sortBy(String visibleText) {
        new Select(driver.findElement(sort)).selectByVisibleText(visibleText);
    }

    @Step("Add {name} to cart")
    public ProductsPage addToCart(String name) {
        WebElement c = card(name);
        c.findElement(By.cssSelector("button")).click();
        return this;
    }

    private WebElement card(String name) {
        return driver.findElements(cards).stream().filter(c -> c.findElement(By.className("inventory_item_name")).getText().equals(name)).findFirst().orElseThrow(() -> new org.openqa.selenium.NoSuchElementException(name));
    }

    @Step("Read cart badge")
    public int getCartBadgeCount() {
        List<WebElement> b = driver.findElements(badge);
        return b.isEmpty() ? 0 : Integer.parseInt(b.get(0).getText());
    }

    @Step("Read image sources")
    public List<String> getImageSources() {
        return driver.findElements(By.cssSelector(".inventory_item_img img")).stream().map(e -> e.getAttribute("src")).toList();
    }

    @Step("Open cart")
    public CartPage openCart() {
        click(cart);
        return new CartPage(driver);
    }
}

