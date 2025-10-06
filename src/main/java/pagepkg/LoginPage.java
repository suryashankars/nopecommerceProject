package pagepkg;

import java.time.Duration;

import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
    WebDriver driver;
    WebDriverWait wait;

    @FindBy(id = "Email")
    WebElement oemail;

    @FindBy(id = "Password")
    WebElement lpassword;

    @FindBy(xpath = "//button[text()='Log in']")
    WebElement logBtn;
    @FindBy(xpath = "//a[@class='ico-account']")   // My account link after successful login
    WebElement myAccount;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void Login(String Lemail, String Lpassword) {
        oemail.clear();
        oemail.sendKeys(Lemail);

        lpassword.clear();
        lpassword.sendKeys(Lpassword);

        logBtn.click();
    }
    public boolean isLoginSuccessful() {
        try {
            return myAccount.isDisplayed();  // if "My account" link is visible → login success
        } catch (NoSuchElementException e) {
            return false;
        }
}
}
