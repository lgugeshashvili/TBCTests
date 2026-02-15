package TBCPageTests;

import com.microsoft.playwright.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    protected Playwright playwright;
    protected Browser browser;
    protected Page page;

    @BeforeMethod
    public void setUp() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(false)
                        .setSlowMo(3000)
        );
        page = browser.newPage();

        // პეიჯის პირდაპირი გახსნა
        page.navigate("https://tbcbank.ge/");
    }

    @AfterMethod
    public void tearDown() {
        browser.close();
        playwright.close();
    }
}