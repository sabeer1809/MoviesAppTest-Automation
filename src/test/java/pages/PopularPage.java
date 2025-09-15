package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.FindBy;
import java.util.List;


public class PopularPage {

    WebDriver driver;

    @FindBy(css = ".movie-icon-item")
    public List<WebElement> popularMovies;



    public PopularPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }


    public boolean areMoviesDisplayed(){
        return  popularMovies.size() > 0;
    }



}
