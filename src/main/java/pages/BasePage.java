package pages;

import config.Config;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public abstract class BasePage {
    protected final WebDriver driver;
    private final WebDriverWait wait;

    protected BasePage(WebDriver d) {
        driver = d;
        wait = new WebDriverWait(d, Duration.ofSeconds(Config.TIMEOUT_SECONDS));
    }

    protected void click(By b) {
        wait.until(ExpectedConditions.elementToBeClickable(b)).click();
    }

    protected void type(By b, String s) {
        WebElement e = wait.until(ExpectedConditions.visibilityOfElementLocated(b));
        e.clear();
        e.sendKeys(s);
    }

    protected String text(By b) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(b)).getText();
    }

    protected boolean isVisible(By b) {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(b)).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }
}
