package tests;

import base.BaseTest;
import config.Config;
import data.TestData;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;
import pages.*;
import utils.PriceReader;

import java.util.*;

public class CheckoutTest extends BaseTest {
    @DataProvider(name = "checkout", parallel = true)
    public Object[][] checkout() {
        return TestData.checkoutErrors();
    }

    @Test(dataProvider = "checkout", groups = "regression")
    @Feature("Checkout")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Checkout form validation")
    public void checkoutFormErrors(String f, String l, String z, String expected) {
        String actual = new LoginPage(getDriver()).loginAs("standard_user").addToCart("Sauce Labs Backpack").openCart().checkout().fill(f, l, z).continueExpectingError();
        Assert.assertEquals(actual, expected);
    }

    @Test(groups = "smoke")
    @Feature("Checkout")
    @Severity(SeverityLevel.BLOCKER)
    @Description("Order totals are calculated correctly")
    public void fullOrder() {
        CheckoutOverviewPage o = new LoginPage(getDriver()).loginAs("standard_user").addToCart("Sauce Labs Backpack").addToCart("Sauce Labs Bike Light").openCart().checkout().fill("Sara", "Ali", "12345").continueToOverview();
        List<Double> prices = o.getItemPrices();
        double item = PriceReader.round2(prices.stream().mapToDouble(Double::doubleValue).sum()), tax = PriceReader.round2(item * Config.TAX_RATE), total = PriceReader.round2(item + tax);
        SoftAssert a = new SoftAssert();
        a.assertEquals(o.getItemTotal(), item);
        a.assertEquals(o.getTax(), tax);
        a.assertEquals(o.getTotal(), total);
        a.assertAll();
        Assert.assertEquals(o.finish().getHeader(), "Thank you for your order!");
    }
}
