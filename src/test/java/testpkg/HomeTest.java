package testpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;
import java.util.List;

import basepkg.BaseClass;
import pagepkg.HomePage;

public class HomeTest extends BaseClass {
	HomePage hp;

	@Test
	public void testhome() {
		hp = new HomePage(driver);

		// Perform search
		hp.advancedSearch("Apple iPhone 16 128GB");
		hp.addToFavorites();

	}
}
