package pages;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import java.time.Duration;
import org.openqa.selenium.support.ui.ExpectedConditions;

import pages.LoginPage;

public class LoginPageTest {

    WebDriver driver;
    LoginPage loginPage;


    @BeforeMethod
    public void setup(){
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\SABEER\\Downloads\\chromedriver-win64 (4)\\chromedriver-win64\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://qamoviesapp.ccbp.tech");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        loginPage = new LoginPage(driver);


    }


    @Test(priority = 1)
    public void testLoginPageUI(){
        Assert.assertTrue(loginPage.islogoisDisplayed());
        Assert.assertEquals(loginPage.getheadingText(), "Login");
        Assert.assertEquals(loginPage.getusernamelabelText(), "USERNAME");
        Assert.assertEquals(loginPage.getpasswordlabelText(), "PASSWORD");
        Assert.assertTrue(loginPage.isloginbuttonDisplayed());
    }

    @Test(priority = 2)
    public void testEmptyFieldLogin(){
        loginPage.clickloginButton();
        Assert.assertEquals(loginPage.getErrorMessage(), "*Username or password is invalid");
    }

    @Test(priority = 2)
    public void testEmptyUsername(){
        loginPage.enterPassword("rahul@2021");
        loginPage.clickloginButton();
        Assert.assertEquals(loginPage.getErrorMessage(), "*Username or password is invalid");
    }

    @Test(priority = 4)
    public void testEmptyPassword(){
        loginPage.enterUsername("rahul");
        loginPage.clickloginButton();
        Assert.assertEquals(loginPage.getErrorMessage(), "*Username or password is invalid");
    }


    @Test(priority = 5)
    public void testInvalidCredentials(){
        loginPage.enterUsername("rahul");
        loginPage.enterPassword("wrongpassword");
        loginPage.clickloginButton();
        Assert.assertEquals(loginPage.getErrorMessage(), "*username and password didn't match");
    }

    @Test(priority = 6)
    public void testValidCredentials(){
        loginPage.enterUsername("rahul");
        loginPage.enterPassword("rahul@2021");
        loginPage.clickloginButton();

        String expectedUrl = "https://qamoviesapp.ccbp.tech/";

        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.urlToBe(expectedUrl));
        String actualUrl = driver.getCurrentUrl();

        if(expectedUrl.equals(actualUrl)){
            System.out.println("Successfully logged in with valid credentials");
        } else {
            System.out.println("Failure - Expected: " + expectedUrl + " but got: " + actualUrl);
        }

    }

    @AfterMethod
    public void tearDown(){
        driver.quit();
    }

}
