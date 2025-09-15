package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;


public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;

    By logoimageLocator = By.className("login-website-logo");
    By headingtextloginLocator = By.className("sign-in-heading");
    By usernamelabelLocator = By.xpath("//label[@for = 'usernameInput']");
    By passwordlabelLocator = By.xpath("//label[@for = 'passwordInput']");
    By loginbuttonLocator = By.className("login-button");
    By usernamefieldLocator = By.id("usernameInput");
    By passwordfieldLocator = By.id("passwordInput");
    By errormessageLocator = By.className("error-message");



    public LoginPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }

    public boolean islogoisDisplayed(){
        return driver.findElement(logoimageLocator).isDisplayed();
    }

    public String getheadingText(){
        return driver.findElement(headingtextloginLocator).getText();
    }

    public String getusernamelabelText(){
        return driver.findElement(usernamelabelLocator).getText();
    }

    public String getpasswordlabelText(){
        return driver.findElement(passwordlabelLocator).getText();
    }

    public boolean isloginbuttonDisplayed(){
        return driver.findElement(loginbuttonLocator).isDisplayed();
    }

    public void enterUsername(String username){
        driver.findElement(usernamefieldLocator).sendKeys(username);
    }

    public void enterPassword(String password){
        driver.findElement(passwordfieldLocator).sendKeys(password);
    }

    public void validCredentials(String username, String password){
         enterUsername(username);
         enterPassword(password);
         clickloginButton();
    }

    public void clickloginButton(){
        driver.findElement(loginbuttonLocator).click();
    }

    public String getErrorMessage(){
         return driver.findElement(errormessageLocator).getText();
    }
}

