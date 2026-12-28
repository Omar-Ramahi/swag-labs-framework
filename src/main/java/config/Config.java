package config;

public final class Config {
    private Config() {
    }

    public static final String BASE_URL = "https://www.saucedemo.com/", PASSWORD = "secret_sauce";
    public static final int TIMEOUT_SECONDS = 10;
    public static final double TAX_RATE = 0.08;

    public static String browser() {
        return System.getProperty("browser", "chrome");
    }

    public static boolean headless() {
        return Boolean.parseBoolean(System.getProperty("headless", "false"));
    }
}
