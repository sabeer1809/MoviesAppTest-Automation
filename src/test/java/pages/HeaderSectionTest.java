package pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import java.time.Duration;
import org.testng.annotations.Test;
import pages.HeaderSection;
import pages.LoginPage;


public class HeaderSectionTest {

    WebDriver driver;
    LoginPage loginPage;
    HeaderSection headerSection;


    @BeforeMethod
    public void SetUp(){
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\SABEER\\Downloads\\chromedriver-win64 (4)\\chromedriver-win64\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://qamoviesapp.ccbp.tech/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        headerSection = new HeaderSection(driver);

        loginPage = new LoginPage(driver);
        loginPage.validCredentials("rahul", "rahul@2021");
    }



    @Test(priority = 1)
    public void testHeaderUI(){
        Assert.assertTrue(headerSection.isLogoDisplayed(), "Logo is not displayed");
        Assert.assertTrue(headerSection.isHomeDispalyed(), "Home link missing");
        Assert.assertTrue(headerSection.isPopularDisplayed(), "Popular link is missing");
        Assert.assertTrue(headerSection.isAccountDisplayed(), "Account icon missing");
    }

    @Test(priority = 2)
    public void testNavigateHome(){
        headerSection.clickHome();
        Assert.assertTrue(headerSection.isHomePageDisplayed(), "Did not navigate to Home page");

    }

    @Test(priority = 3)
    public void testNavigatePopular(){
        headerSection.clickPopular();
        Assert.assertTrue(driver.getCurrentUrl().contains("popular"), "Did not navigate to Popular page");

    }


    @Test(priority = 4)
    public void testNavigateAccount(){
        headerSection.clickAccount();
        Assert.assertTrue(headerSection.isAccountDisplayed(), "Did not navigate to Accountpage");
    }

    @AfterMethod
    public void tearDown(){
        driver.quit();
    }
}
