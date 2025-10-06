package testpkg;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import basepkg.BaseClass;
import pagepkg.CartPage;
import pagepkg.HomePage;
import pagepkg.LoginPage;
import pagepkg.ProductPage;
import utilitiespkg.excelutilities;

public class ReportClass extends BaseClass {
    WebDriver driver;
    HomePage hp;
    LoginPage ob;
    ProductPage productPage;
    CartPage cartPage;

    ExtentReports extent;
    ExtentTest test;

    @BeforeTest
    public void setupReportAndBrowser() {
        // ----------------- Initialize ExtentReports -----------------
        ExtentSparkReporter spark = new ExtentSparkReporter(
                "C:\\Users\\acer\\eclipse-workspace\\EcommerceSite\\Reports\\NopCommerceReport.html");
        spark.config().setDocumentTitle("Automation Report");
        spark.config().setReportName("Functional Test");
        spark.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(spark);
        extent.setSystemInfo("Host Name", "localhost");
        extent.setSystemInfo("OS", "Windows 11");
        extent.setSystemInfo("Tester Name", "Surya");
        extent.setSystemInfo("Browser", "Chrome");

        // ----------------- Initialize Browser -----------------
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demo.nopcommerce.com/");
    }

    @Test
    public void titleVerification() {
        test = extent.createTest("Title Verification");
        String actual = driver.getTitle();
        Assert.assertTrue(actual.contains("nopCommerce demo store"),
                "Page title does not contain expected text. Actual: " + actual);
        test.log(Status.INFO, "Page title verified: " + actual);
    }

    @Test
    public void buttonTextVerification() {
        test = extent.createTest("Button Text Verification");
        // Add button verification logic here
        test.log(Status.INFO, "Button verification test executed");
    }

    @Test
    public void cartCheckout() throws InterruptedException, IOException {
        test = extent.createTest("Cart Checkout Test");

        hp = new HomePage(driver);
        hp.clickLogin();

        ob = new LoginPage(driver);
        String xl = "C:\\Users\\acer\\Desktop\\Selenium Automation\\DEMODATADRIVEN.xlsx";
        String Sheet = "Sheet1";
        int rowCount = excelutilities.getRowCount(xl, Sheet);

        for (int i = 0; i <= rowCount; i++) {
            int cellCount = excelutilities.getCellCount(xl, Sheet, i);

            for (int j = 0; j < cellCount; j += 2) {
                String userName = excelutilities.getCellValue(xl, Sheet, i, j);
                String pswd = excelutilities.getCellValue(xl, Sheet, i, j + 1);

                ExtentTest loginTest = extent.createTest("Login Test - " + userName);

                ob.Login(userName, pswd);

                if (ob.isLoginSuccessful()) {
                    loginTest.log(Status.PASS, "✅ Login successful for user: " + userName);

                    hp.verifyHomePageLoaded();

                    // ------------------- Product & Cart Actions -------------------
                    productPage = new ProductPage(driver);
                    productPage.selectDesktopCategory();
                    productPage.addFirstProductToCart();
                    productPage.goToCart();

                    cartPage = new CartPage(driver);
                    cartPage.cartp();

                    // Optional: Logout to try next credentials
                    // hp.clickLogout();
                } else {
                    String screenshotPath = captureScreenshot(userName);
                    loginTest.addScreenCaptureFromPath(screenshotPath);
                    loginTest.log(Status.FAIL, "❌ Login failed for user: " + userName);
                }
            }
        }
    }

    // ----------------- Capture Screenshot Method -----------------
    public String captureScreenshot(String name) throws IOException {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String dest = System.getProperty("user.dir") + "/Screenshots/" + name + "_" + timestamp + ".png";
        FileUtils.copyFile(src, new File(dest));
        return dest;
    }

    @AfterMethod
    public void logResults(ITestResult result) throws IOException {
        if (result.getStatus() == ITestResult.FAILURE) {
            test.log(Status.FAIL, "Test Case Failed: " + result.getName());
            test.log(Status.FAIL, "Error: " + result.getThrowable());
            String screenshotPath = captureScreenshot(result.getName());
            test.addScreenCaptureFromPath(screenshotPath);
        } else if (result.getStatus() == ITestResult.SKIP) {
            test.log(Status.SKIP, "Test Case Skipped: " + result.getName());
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            test.log(Status.PASS, "Test Case Passed: " + result.getName());
        }
    }

    @AfterTest
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
        extent.flush();
    }
}
