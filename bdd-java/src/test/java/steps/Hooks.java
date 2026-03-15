package steps;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

    static WebDriver driver;

    @Before
    public void setUp() throws MalformedURLException {
        if (driver == null) {
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--window-size=1400,900");
            options.addArguments("--headless=new");
            driver = new RemoteWebDriver(new URL(getSeleniumUrl()), options);
        }
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    private String getSeleniumUrl() {
        String seleniumUrl = System.getenv("SELENIUM_REMOTE_URL");
        if (seleniumUrl == null || seleniumUrl.isBlank()) {
            return "http://localhost:4444/wd/hub";
        }
        return seleniumUrl;
    }
}
