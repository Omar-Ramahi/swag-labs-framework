package tests;

import base.BaseTest;
import data.TestData;
import io.qameta.allure.*;
import model.Product;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;
import pages.*;

import java.util.*;

public class ProductsTest extends BaseTest {
    private ProductsPage products() {
        return new LoginPage(getDriver()).loginAs("standard_user");
    }

    @Test(groups = "smoke")
    @Feature("Products")
    @Severity(SeverityLevel.NORMAL)
    @Description("Catalog shows approved names and prices")
    public void catalogMatches() {
        List<Product> ps = products().getProducts();
        SoftAssert a = new SoftAssert();
        a.assertEquals(ps.size(), 6);
        for (int i = 0; i < TestData.NAMES.length; i++) {
            String expectedName = TestData.NAMES[i];
            double expectedPrice = TestData.PRICES[i];
            Product found = ps.stream()
                    .filter(p -> p.getName().equals(expectedName))
                    .findFirst()
                    .orElse(null);
            a.assertNotNull(found, "Missing " + expectedName);
            if (found != null) {
                a.assertEquals(found.getPrice(), expectedPrice,
                        "Wrong price for " + expectedName);
            }
        }
        a.assertAll();
    }

    @DataProvider(name = "sorts", parallel = true)
    public Object[][] sorts() {
        return TestData.sorting();
    }

    @Test(dataProvider = "sorts", groups = "regression")
    @Feature("Products")
    @Severity(SeverityLevel.NORMAL)
    @Description("Sorting matches Java comparator")
    public void sorting(String by, Comparator<Product> comparator) {
        ProductsPage p = products();
        p.sortBy(by);
        List<Product> actual = p.getProducts(), expected = new ArrayList<>(actual);
        expected.sort(comparator);
        org.testng.Assert.assertEquals(actual, expected);
    }

    @DataProvider(name = "imageRows", parallel = true)
    public Object[][] images() {
        return TestData.imageUsers();
    }

    @Test(dataProvider = "imageRows", groups = "regression")
    @Feature("Products")
    @Severity(SeverityLevel.MINOR)
    @Description("Product images are unique")
    public void productImages(String username, boolean knownBug) {
        new LoginPage(getDriver()).open().loginAs(username);
        List<String> src = new ProductsPage(getDriver()).getImageSources();
        SoftAssert a = new SoftAssert();
        a.assertEquals(new HashSet<>(src).size(), src.size(), username + " repeated image source: " + src);
        if (knownBug) a.assertTrue(new HashSet<>(src).size() < src.size(), "Expected known problem_user image defect");
        a.assertAll();
    }
}
