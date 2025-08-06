package ui.pages;

import ui.base.BasePage;
import org.openqa.selenium.WebDriver;

public class CompanyPage extends BasePage {

    WebDriver driver;

    public CompanyPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    public boolean isCareerPageVisible() {
        return driver.getCurrentUrl().contains("careers");
    }
}