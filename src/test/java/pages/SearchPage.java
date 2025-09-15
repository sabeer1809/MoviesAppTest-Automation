package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class SearchPage {
    public WebDriver driver;

    // Use a robust CSS Selector for the search button (it's a link to /search)
    public By searchButton = By.cssSelector("a[href='/search']");
    public By searchInput = By.id("search");
    public By moviesList = By.cssSelector("ul.movies-list > li.movie-icon-item");
    public By noResultsImage = By.className("no-results-image");
    public By noResultsText = By.className("no-results-text");

    public SearchPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterSearchQuery(String query) {
        WebElement searchField = driver.findElement(searchInput);
        searchField.sendKeys(query);
    }

    // The search page automatically triggers a search on input. No separate click is needed.
    // However, the search button on the home page navigates to the search page.
    public void clickSearchButton() {
        driver.findElement(searchButton).click();
    }

    public List<WebElement> getMoviesList() {
        return driver.findElements(moviesList);
    }

    public int getMoviesCount() {
        return getMoviesList().size();
    }

    public WebElement getNoResultsImage() {
        return driver.findElement(noResultsImage);
    }

    public WebElement getNoResultsText() {
        return driver.findElement(noResultsText);
    }
}