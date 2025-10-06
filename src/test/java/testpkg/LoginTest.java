package testpkg;


import org.testng.annotations.Test;

import basepkg.BaseClass;
import pagepkg.HomePage;
import pagepkg.LoginPage;
import utilitiespkg.excelutilities;

public class LoginTest extends BaseClass {
	LoginPage ob;
	HomePage hp;

	@Test
	public void Log() {
		hp = new HomePage(driver);
		
		hp.clickLogin();

		ob = new LoginPage(driver);
		String xl = "C:\\Users\\acer\\Desktop\\Selenium Automation\\DEMODATADRIVEN.xlsx";
		String Sheet = "Sheet1";
		int rowCount = excelutilities.getRowCount(xl,Sheet);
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

	                
	                //hp.clickLogout();
	            } else {
	                System.out.println("❌ Login failed for user: " + userName);
	               
	            }
	}
}
	}
}
