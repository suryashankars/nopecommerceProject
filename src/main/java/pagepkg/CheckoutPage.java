package pagepkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutPage {

    WebDriver driver;
    WebDriverWait wait;

    // ---------- Billing ----------

    @FindBy(id = "billing-address-select")
    WebElement billingAddressDropdown;

    @FindBy(xpath = "//select[@id='billing-address-select']/option[text()='New Address']")
    WebElement newAddressOption;

    @FindBy(id = "BillingNewAddress_Email")
    WebElement email;

    @FindBy(id = "BillingNewAddress_Company")
    WebElement company;

    @FindBy(id = "BillingNewAddress_CountryId")
    WebElement country;

    @FindBy(id = "BillingNewAddress_StateProvinceId")
    WebElement state;

    @FindBy(id = "BillingNewAddress_City")
    WebElement city;

    @FindBy(id = "BillingNewAddress_Address1")
    WebElement address1;

    @FindBy(id = "BillingNewAddress_ZipPostalCode")
    WebElement zip;

    @FindBy(id = "BillingNewAddress_PhoneNumber")
    WebElement phone;

    @FindBy(name = "save")
    WebElement continueBillingBtn;

    // ---------- Shipping ----------
    @FindBy(xpath = "//*[@id='shipping-method-buttons-container']/button")
    WebElement continueShippingBtn;

    // ---------- Payment ----------
    @FindBy(xpath = "//*[@id='payment-method-buttons-container']/button")
    WebElement continuePaymentMethodBtn;

    @FindBy(xpath = "//*[@id='payment-info-buttons-container']/button")
    WebElement continuePaymentInfoBtn;

    @FindBy(xpath = "//*[@id='confirm-order-buttons-container']/button")
    WebElement confirmOrderBtn;

    // ---------- Final Actions ----------
    @FindBy(xpath = "//*[@id='main']/div/div/div/div[2]/div/div[2]/div[2]/a")
    WebElement viewOrderLink;

    @FindBy(xpath = "//*[@id='main']/div/div/div/div[1]/a[2]")
    WebElement printOrderBtn;

    @FindBy(xpath = "/html/body/div[6]/div[1]/div[1]/div[2]/div[1]/ul/li[2]/a")
    WebElement logoutBtn;

    // ---------- Constructor ----------
    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // ---------- Fill Billing Details ----------
    public void fillBillingDetails(String emailVal, String companyVal, String countryVal, String stateVal,
                                   String cityVal, String addressVal, String zipVal, String phoneVal) {

        
        try {
            if (billingAddressDropdown.isDisplayed()) {
                wait.until(ExpectedConditions.elementToBeClickable(billingAddressDropdown)).click();
                wait.until(ExpectedConditions.elementToBeClickable(newAddressOption)).click();
            }
        } catch (Exception e) {
            
        }

        // Fill fields with explicit waits
        wait.until(ExpectedConditions.elementToBeClickable(email)).clear();
        email.sendKeys(emailVal);

        wait.until(ExpectedConditions.elementToBeClickable(company)).clear();
        company.sendKeys(companyVal);

        wait.until(ExpectedConditions.elementToBeClickable(country));
        new Select(country).selectByVisibleText(countryVal);

        wait.until(ExpectedConditions.elementToBeClickable(state));
        new Select(state).selectByVisibleText(stateVal);

        wait.until(ExpectedConditions.elementToBeClickable(city)).sendKeys(cityVal);
        wait.until(ExpectedConditions.elementToBeClickable(address1)).sendKeys(addressVal);
        wait.until(ExpectedConditions.elementToBeClickable(zip)).sendKeys(zipVal);
        wait.until(ExpectedConditions.elementToBeClickable(phone)).sendKeys(phoneVal);
    }

    // ---------- Complete Checkout Flow ----------
    public void completeCheckoutFlow() {

        wait.until(ExpectedConditions.elementToBeClickable(continueBillingBtn)).click();
        wait.until(ExpectedConditions.elementToBeClickable(continueShippingBtn)).click();
        wait.until(ExpectedConditions.elementToBeClickable(continuePaymentMethodBtn)).click();
        wait.until(ExpectedConditions.elementToBeClickable(continuePaymentInfoBtn)).click();
        wait.until(ExpectedConditions.elementToBeClickable(confirmOrderBtn)).click();

        wait.until(ExpectedConditions.elementToBeClickable(viewOrderLink)).click();
        wait.until(ExpectedConditions.elementToBeClickable(printOrderBtn)).click();
        wait.until(ExpectedConditions.elementToBeClickable(logoutBtn)).click();
    }
}
