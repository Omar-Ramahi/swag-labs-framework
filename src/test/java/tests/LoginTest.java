package tests;

import base.BaseTest;
import data.TestData;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.LoginPage;

public class LoginTest extends BaseTest {
    @DataProvider(name = "login", parallel = true)
    public Object[][] data() {
        return TestData.loginErrors();
    }

    @Test(dataProvider = "login", groups = "regression")
    @Feature("Login")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Validate login error messages")
    public void loginErrors(String u, String p, String expected) {
        Assert.assertEquals(new LoginPage(getDriver()).loginExpectingError(u, p), expected);
    }

    @Test(groups = "smoke")
    @Feature("Login")
    @Severity(SeverityLevel.BLOCKER)
    @Description("Valid user can log in")
    public void validLogin() {
        new LoginPage(getDriver()).loginAs("standard_user");
        Assert.assertTrue(getDriver().getCurrentUrl().contains("inventory.html"));
    }
}
