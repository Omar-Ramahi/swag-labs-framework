package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.*;
import utils.PriceReader;

import java.util.*;

public class CheckoutOverviewPage extends BasePage {
    private final By total = By.className("summary_subtotal_label"), tax = By.className("summary_tax_label"), grand = By.className("summary_total_label"), prices = By.className("inventory_item_price"), finishButton = By.id("finish");

    public CheckoutOverviewPage(WebDriver d) {
        super(d);
    }

    @Step("Read item total")
    public double getItemTotal() {
        return PriceReader.read(text(total));
    }

    @Step("Read tax")
    public double getTax() {
        return PriceReader.read(text(tax));
    }

    @Step("Read total")
    public double getTotal() {
        return PriceReader.read(text(grand));
    }

    @Step("Read item prices")
    public List<Double> getItemPrices() {
        return driver.findElements(prices).stream().map(e -> PriceReader.read(e.getText())).toList();
    }

    @Step("Finish order")
    public CheckoutCompletePage finish() {
        click(finishButton);
        return new CheckoutCompletePage(driver);
    }
}
