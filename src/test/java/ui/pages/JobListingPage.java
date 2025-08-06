package ui.pages;

import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ui.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.time.Duration;
import java.util.List;

public class JobListingPage extends BasePage {

    WebDriver driver;
    By filterByLocation = By.xpath("//form[@id='top-filter-form']/div[1]//span[@aria-labelledby='select2-filter-by-location-container']");
    By filterByDepartment = By.xpath("//form[@id='top-filter-form']/div[2]//span[@aria-labelledby='select2-filter-by-department-container']");

    public JobListingPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    public void filterJobs(String location, String department) {
        waitBySeconds(3);
        click(filterByLocation);
        click(By.xpath("//li[text() = '" + location + "']"));
        click(filterByDepartment);
        waitBySeconds(1);
        click(By.xpath("//li[text() = '" + department + "']"));
        waitBySeconds(1);

    }

    public boolean validateJobListings(String location, String department) {
        List<WebElement> jobs = driver.findElements(By.cssSelector(".position-list-item"));
        for (WebElement job : jobs) {
            String position = job.findElement(By.cssSelector(".position-title")).getText();
            String dept = job.findElement(By.cssSelector(".position-department")).getText();
            String loc = job.findElement(By.cssSelector(".position-location")).getText();

            if (!position.contains("Quality Assurance") || !dept.contains(department) || !loc.contains(location)) {
                return false;
            }
        }
        return true;
    }

    public void clickViewRole() {
        if (driver.findElements(By.id("cookie-law-info-bar")).size() > 0) {
            driver.findElement(By.id("wt-cli-reject-btn")).click();
        }
        WebElement target = driver.findElement(By.xpath("(//div[@data-animate='fade-in'])[3]"));

        Actions actions = new Actions(driver);
        actions.moveToElement(target).perform(); // 🔁 Üzerine gel

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//a[@class='btn btn-navy rounded pt-2 pr-5 pb-2 pl-5'])[1]"))).click();
        waitBySeconds(5);
    }

    public boolean isRedirectedToLever() {
        return driver.getCurrentUrl().contains("lever.co");
    }
}