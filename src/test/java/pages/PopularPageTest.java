package pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.time.Duration;

import pages.PopularPage;
import pages.LoginPage;
import pages.HeaderSection;

public class PopularPageTest {

    WebDriver driver;
    LoginPage loginPage;
    HeaderSection headerSection;
    PopularPage popularPage;


    @BeforeMethod
    public void SetUp(){
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\SABEER\\Downloads\\chromedriver-win64 (4)\\chromedriver-win64\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://qamoviesapp.ccbp.tech/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        loginPage = new LoginPage(driver);
        loginPage.validCredentials("rahul", "rahul@2021");


        headerSection = new HeaderSection(driver);
        headerSection.clickPopular();

        popularPage = new PopularPage(driver);

    }


    @Test(priority = 1)
    public void testPopularMoviesDisplayed() {
        Assert.assertTrue(popularPage.areMoviesDisplayed(),
                "Movies are not displayed on the Popular page");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }

}
