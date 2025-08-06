package ui.tests;

import ui.base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import ui.pages.CareersPage;
import ui.pages.CompanyPage;
import ui.pages.HomePage;
import ui.pages.JobListingPage;

public class Tests extends BaseTest {

    @Test
    public void insiderCareerTest() {
        HomePage home = new HomePage(driver);
        CompanyPage company = new CompanyPage(driver);
        CareersPage careers = new CareersPage(driver);
        JobListingPage jobPage = new JobListingPage(driver);

        home.goToHomePage();
        Assert.assertTrue(driver.getTitle().contains("Insider"), "Home page not loaded");

        home.openCompanyCareers();
        Assert.assertTrue(company.isCareerPageVisible(), "Career page not opened");

        Assert.assertTrue(careers.isSectionVisible(By.xpath("//div[@data-elementor-type=\"wp-page\"]/section[3]")), "Locations not visible");
        Assert.assertTrue(careers.isSectionVisible(By.xpath("//div[@data-elementor-type=\"wp-page\"]/div[2]")), "Teams not visible");
        Assert.assertTrue(careers.isSectionVisible(By.xpath("//div[@data-elementor-type=\"wp-page\"]/section[4]")), "Life at Insider not visible");

        careers.goToQAJobs();
        jobPage.filterJobs("Istanbul, Turkiye", "Quality Assurance");

        Assert.assertTrue(jobPage.validateJobListings("Istanbul, Turkiye", "Quality Assurance"), "Job list validation failed");

        jobPage.clickViewRole();
        Assert.assertTrue(jobPage.isRedirectedToLever(), "Did not redirect to Lever");
    }
}