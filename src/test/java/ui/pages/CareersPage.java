package ui.pages;

import ui.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CareersPage extends BasePage {

    WebDriver driver;
    By seeAllQAjobs = By.linkText("See all QA jobs");


    public CareersPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    public boolean isSectionVisible(By sectionId) {
        return driver.findElement(sectionId).isDisplayed();
    }

    public void goToQAJobs() {
        driver.get("https://useinsider.com/careers/quality-assurance/");
        click(seeAllQAjobs);
    }
}