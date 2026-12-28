package listeners;

import base.BaseTest;
import io.qameta.allure.Allure;
import org.openqa.selenium.*;
import org.testng.*;

import java.io.*;

public class FailureListener implements ITestListener {
    public void onTestFailure(ITestResult r) {
        Object o = r.getInstance();
        if (o instanceof BaseTest t && t.getDriver() != null) {
            byte[] b = ((TakesScreenshot) t.getDriver()).getScreenshotAs(OutputType.BYTES);
            Allure.addAttachment("Failure screenshot", "image/png", new ByteArrayInputStream(b), "png");
        }
    }
}
