package ui.pages;

import ui.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    WebDriver driver;
    By companyMenu = By.xpath("//ul[@class=\"navbar-nav\"]/li[6]/a");
    By acreerButton = By.xpath("//ul[@class=\"navbar-nav\"]/li[6]/div/div[2]/a[2]");

    public HomePage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    public void goToHomePage() {
        driver.get("https://useinsider.com/");
    }

    public void openCompanyCareers() {
        click(companyMenu);
        click(acreerButton);
    }
}