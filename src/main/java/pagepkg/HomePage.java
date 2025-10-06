package pagepkg;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class HomePage {
    WebDriver driver;

    @FindBy(linkText = "Register") 
    WebElement registerLink;
    @FindBy(linkText = "Log in")
    WebElement loginLink;
    @FindBy(id = "small-searchterms")
    WebElement search;
    @FindBy(xpath = "//*[@id='small-search-box-form']/button")
    WebElement searchBtn;
    @FindBy(id = "advs")
    WebElement advCheck;
    @FindBy(id = "cid") 
    WebElement category;
    @FindBy(id = "isc")
    WebElement subCatCheck;
    @FindBy(id = "mid")
    WebElement manufacturer;
    @FindBy(id = "sid")
    WebElement descCheck;
    @FindBy(xpath = "//button[@class='button-1 search-button']")
    WebElement finalSearchBtn;
    
    @FindBy(xpath = "(//button[contains(@class,'add-to-wishlist-button') and @title='Add to wishlist'])[1]")  WebElement favBtn;
    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void clickRegister() { registerLink.click(); }
    public void clickLogin() { loginLink.click(); }

    public void advancedSearch(String searchText) {
        search.clear();
        search.sendKeys(searchText);
        searchBtn.click();
        favBtn.click();

    }
 // Add first product to favorites
    public void addToFavorites() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(favBtn));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", favBtn);
        favBtn.click();
        System.out.println("✅ Product added to favorites!");
    }
    
     



    public void verifyHomePageLoaded() {
        String expectedTitle = "nopCommerce demo store";
        if (!driver.getTitle().contains(expectedTitle)) {
            throw new IllegalStateException("Home page not loaded properly!");
        }
    }
}
