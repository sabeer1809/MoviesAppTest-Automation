package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.FindBy;


public class HeaderSection {

    WebDriver driver;

    @FindBy(className = "website-logo")
    public WebElement logo;

    @FindBy(xpath = "//a[contains(text(), 'Home')]")
    public WebElement homelink;

    @FindBy(xpath = "//a[contains(text(), 'Popular')]")
    public WebElement popularlink;

    @FindBy(xpath = "//img[@alt='profile']")
    public WebElement accountLink;

    @FindBy(xpath = "//h1[contains(text(),'Trending Now')]")
    public WebElement trendingNowSection;





    public HeaderSection(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }



    public boolean isLogoDisplayed(){
        return logo.isDisplayed();
    }

    public boolean isHomeDispalyed(){
        return homelink.isDisplayed();
    }

    public boolean isPopularDisplayed(){
        return popularlink.isDisplayed();
    }

    public boolean isAccountDisplayed(){
        return accountLink.isDisplayed();
    }

    public boolean isHomePageDisplayed() {
        return trendingNowSection.isDisplayed();
    }


    public void clickHome(){
        homelink.click();
    }

    public void clickPopular(){
        popularlink.click();
    }

    public void clickAccount(){
        accountLink.click();
    }
}
