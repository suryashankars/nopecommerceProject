package testpkg;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;

import org.openqa.selenium.bidi.network.Cookie;
import org.testng.annotations.Test;

import java.net.HttpURLConnection;

import basepkg.BaseClass;
import pagepkg.CartPage;
import pagepkg.CheckoutPage;
import pagepkg.HomePage;
import pagepkg.LoginPage;
import pagepkg.ProductPage;
import utilitiespkg.excelutilities;

public class CheckoutTest extends BaseClass {
	LoginPage ob;
	HomePage hp;
	ProductPage productPage;

	CartPage cartPage;
	CheckoutPage cop;

	@Test
	public void cartcheckout() throws InterruptedException, IOException {

		hp = new HomePage(driver);
//		hp.advancedSearch("Apple iPhone 16 128GB");
//		hp.addToFavorites();
		hp.clickLogin();
		

		ob = new LoginPage(driver);
		cop= new CheckoutPage(driver);
		
		String xl = "C:\\Users\\acer\\Desktop\\Selenium Automation\\DEMODATADRIVEN.xlsx";
		String Sheet = "Sheet1";
		int rowCount = excelutilities.getRowCount(xl, Sheet);
		System.out.println(rowCount);

		for (int i = 0; i <= rowCount; i++) {
			int cellCount = excelutilities.getCellCount(xl, Sheet, i);
			System.out.println("Cell Count : " + cellCount);
			for (int j = 0; j < cellCount; j += 2) {
				String userName = excelutilities.getCellValue(xl, Sheet, i, j);
				System.out.println("UserName = " + userName);

				String pswd = excelutilities.getCellValue(xl, Sheet, i, j + 1);
				System.out.println("Password = " + pswd);

				ob.Login(userName, pswd);
				if (ob.isLoginSuccessful()) {
	                System.out.println("✅ Login successful for user: " + userName);
	                hp.verifyHomePageLoaded();

	                // ------------------- Product & Cart Actions -------------------
	                productPage = new ProductPage(driver);
	                productPage.selectDesktopCategory();
	                productPage.addFirstProductToCart();
	                productPage.goToCart();

	                cartPage = new CartPage(driver);
	                cartPage.cartp();
	                cop.fillBillingDetails("demotoolsshop@gmail.com","Luminar TechnoLab","United States of America","California","Los Angeles", "123 Main Street","90001","0000000000");
		                	
	                	    
	                	    
	                	    
	                	    
	                	    
	                	   
	                	    
	                	    
	                // Logout after successful checkout to try next credentials
	                //hp.clickLogout();
	                cop.completeCheckoutFlow();
	                
	             

	            } else {
	                System.out.println("❌ Login failed for user: " + userName);
	                
	            }
	        }
	    }
		
	
	}
}