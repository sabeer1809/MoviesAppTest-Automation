package pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import java.time.Duration;
import org.testng.annotations.Test;


import pages.HomePage;
import pages.LoginPage;

public class HomePageTest {

    WebDriver driver;
    HomePage homePage;
    LoginPage loginPage;


    @BeforeMethod
    public void SetUp(){
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\SABEER\\Downloads\\chromedriver-win64 (4)\\chromedriver-win64\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://qamoviesapp.ccbp.tech/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver);

        loginPage.validCredentials("rahul", "rahul@2021");

    }


    @Test(priority = 1)
    public void testHomePageUrl(){
        String expectedUrl = "https://qamoviesapp.ccbp.tech/login";
        String actualUrl = driver.getCurrentUrl();
        Assert.assertEquals(actualUrl, expectedUrl, "Home Page URL is not correct!");
    }

    @Test(priority = 2)
    public void testHeadings(){
        Assert.assertTrue(homePage.checkTrendingHeading(), "Trending heading missing!");
        Assert.assertTrue(homePage.checkOriginalHeading(), "Original heading missing");
    }

    @Test(priority = 3)
    public void testPlayButton(){
        Assert.assertTrue(homePage.checkPlayButton(), "Play button not visible!");
    }

    @Test(priority = 4)
    public void testMoviesSection(){
        Assert.assertTrue(homePage.checkTrendingMovies(), "Trending movies not visible");
        Assert.assertTrue(homePage.checkOriginalMovie(), "Original movies not visible");
    }

    @Test(priority = 5)
    public void testContactUs(){
        Assert.assertTrue(homePage.checkUsContactSection(), "Contact Us section missing!");
    }


    @AfterMethod
    public void tearDown(){
        driver.quit();
    }
}
