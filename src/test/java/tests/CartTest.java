package tests;

import base.BaseTest;
import io.qameta.allure.*;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.*;

import java.util.*;

public class CartTest extends BaseTest {
    @Test(groups = "regression")
    @Feature("Cart")
    @Severity(SeverityLevel.NORMAL)
    @Description("Add and remove products by name")
    public void cartChanges() {
        ProductsPage p = new LoginPage(getDriver()).loginAs("standard_user");
        String b = "Sauce Labs Backpack", l = "Sauce Labs Bike Light", o = "Sauce Labs Onesie";
        p.addToCart(b);
        p.addToCart(l);
        p.addToCart(o);
        org.testng.Assert.assertEquals(p.getCartBadgeCount(), 3);
        CartPage c = p.openCart();
        c.remove(l);
        List<String> names = c.getItemNames();
        SoftAssert a = new SoftAssert();
        a.assertEquals(names.size(), 2);
        a.assertFalse(names.contains(l));
        a.assertTrue(names.contains(b));
        a.assertTrue(names.contains(o));
        a.assertAll();
        c.backToProducts();
        org.testng.Assert.assertEquals(new ProductsPage(getDriver()).getCartBadgeCount(), 2);
    }
}
