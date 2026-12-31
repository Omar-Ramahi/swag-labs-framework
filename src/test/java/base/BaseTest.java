package base;

import config.Config;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.*;

public abstract class BaseTest {
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    public WebDriver getDriver() {
        return DRIVER.get();
    }

    @BeforeMethod(alwaysRun = true)
    public void start() {
        WebDriver d;
        switch (Config.browser().toLowerCase()) {
            case "chrome" -> {
                ChromeOptions o = new ChromeOptions();
                if (Config.headless()) o.addArguments("--headless=new");
                d = new ChromeDriver(o);
            }
            case "edge" -> {
                EdgeOptions o = new EdgeOptions();
                if (Config.headless()) o.addArguments("--headless=new");
                d = new EdgeDriver(o);
            }
            default -> throw new IllegalArgumentException("Unsupported browser: " + Config.browser());
        }
        d.manage().window().setSize(new org.openqa.selenium.Dimension(1920, 1080));
        DRIVER.set(d);
        d.get(Config.BASE_URL);
    }

    @AfterMethod(alwaysRun = true)
    public void stop() {
        WebDriver d = DRIVER.get();
        try {
            if (d != null) d.quit();
        } finally {
            DRIVER.remove();
        }
    }
}
