package utils;

public final class Config {
    private Config() {}
    public static final String BASE_URL = System.getProperty("baseUrl", "https://www.saucedemo.com/");
    public static final String PASSWORD = System.getProperty("password", "secret_sauce");
}
