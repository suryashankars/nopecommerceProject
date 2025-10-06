package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {
    WebDriver driver;

    @FindBy(xpath = "//a[contains(text(),'Computers')]")
    WebElement computersMenu; 
    @FindBy(xpath = "//h2/a[contains(text(),'Software')]")
    WebElement softwareCategory;

    @FindBy(xpath="(//button[contains(text(),'Add to cart')])[1]")
    WebElement firstProductAddToCart;

    @FindBy(xpath="//span[@class='cart-label']")
    WebElement cartLink;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void selectDesktopCategory() {
    	computersMenu.click();
    	softwareCategory.click();
    }

    public void addFirstProductToCart() {
        firstProductAddToCart.click();
    }

    public void goToCart() {
        cartLink.click();
   }
}
