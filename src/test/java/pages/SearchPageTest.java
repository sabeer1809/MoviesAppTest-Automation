package pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.SearchPage;
import pages.LoginPage;

import java.time.Duration;

public class SearchPageTest{

    WebDriver driver;
    public LoginPage loginPage;
    public SearchPage searchPage;
    public WebDriverWait wait;


    @BeforeMethod
    public void SetUp(){
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\SABEER\\Downloads\\chromedriver-win64 (3)\\chromedriver-win64\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://qamoviesapp.ccbp.tech/");

        loginPage = new LoginPage(driver);

        searchPage = new SearchPage(driver);

    }

    @Test(priority = 1)
    public void testSearchFunctionality_ValidMovie() {
        loginPage.validCredentials("rahul", "rahul@2021");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        System.out.println("Testing search with a valid movie name...");
        String movieToSearch = "Frozen";
        searchPage.enterSearchQuery(movieToSearch);
        searchPage.clickSearchButton();

        // Verify that movies are displayed
        Assert.assertTrue(searchPage.getMoviesCount() > 0, "No movies were displayed for a valid search query.");
        System.out.println("Search successful. Found " + searchPage.getMoviesCount() + " movies.");
    }










}