package ui.base;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;
import ui.utils.DriverFactory;
import ui.utils.ScreenshotUtil;

public class BaseTest {

    protected WebDriver driver;

    @Parameters("browser")
    @BeforeMethod
    public void setUp(@Optional("chrome") String browser) {
        driver = DriverFactory.initializeDriver(browser);
        driver.manage().window().maximize();
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (!result.isSuccess()) {
            ScreenshotUtil.capture(driver, result.getName());
        }
        if (driver != null) {
            driver.quit();
        }
    }
}