package pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;


public class HomePage {
    WebDriver driver;
    WebDriverWait wait;

    By trendingHeadingLocator = By.xpath("//h1[contains(text(), 'Trending Now')]");
    By originalHeadingLocator = By.xpath("//h1[contains(text(),'Originals')]");
    By playButtonLocator = By.className("home-movie-play-button");
    By trendingMoviesLocator = By.xpath("//h1[normalize-space()='Trending Now']/following-sibling::*[1]//img");
    By originalMoviesLocator = By.xpath("//h1[normalize-space()='Originals']/following-sibling::*[1]//img");
    By contactUsLocator = By.xpath("//p[contains(text(),'Contact Us')]");


    public HomePage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }

    public boolean checkTrendingHeading(){
        return driver.findElement(trendingHeadingLocator).isDisplayed();
    }

    public boolean checkOriginalHeading(){
        return driver.findElement(originalHeadingLocator).isDisplayed();
    }

    public boolean checkPlayButton(){
        return driver.findElement(playButtonLocator).isDisplayed();
    }

    public boolean checkTrendingMovies(){
        return driver.findElements(trendingMoviesLocator).size() > 0;
    }

    public boolean checkOriginalMovie(){
        return driver.findElements(originalMoviesLocator).size() > 0;
    }


    public boolean checkUsContactSection(){
        return driver.findElement(contactUsLocator).isDisplayed();
    }


}
