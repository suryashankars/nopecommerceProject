package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {
	WebDriver driver;
	@FindBy(id="gender-male")
    WebElement maleRadio;

    @FindBy(id="gender-female")
    WebElement femaleRadio;

	@FindBy(id="FirstName")
	WebElement firstname;
	@FindBy(id="LastName")
	WebElement lastname;
	@FindBy(id="Email")
	WebElement mail;
	@FindBy(name="Company")
	WebElement compan;
	@FindBy(id="Newsletter")
	WebElement optchk;
	@FindBy(name="Password")
	WebElement pswd;
	@FindBy(id="ConfirmPassword")
	WebElement cpswd;
	@FindBy(id="register-button")
	WebElement regbtn;
	public RegisterPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	public void Reg(String gender,String Fname,String Lname,String Ename,String Cname,String Opass,String Cpass) {
		if (gender.equalsIgnoreCase("male")) {
            maleRadio.click();
        } else if (gender.equalsIgnoreCase("female")) {
            femaleRadio.click();
        }
		firstname.sendKeys(Fname);
		lastname.sendKeys(Lname);
		mail.sendKeys(Ename);
		compan.sendKeys(Cname);
		
		
		if (optchk.isDisplayed() && !optchk.isSelected()) {
            optchk.click();
        }

		if (!pswd.equals(cpswd)) {
	        System.out.println("Password and Confirm Password do not match!");
	    }
		pswd.sendKeys(Opass);
		cpswd.sendKeys(Cpass);
		regbtn.click();
		
		
	}
	

}
