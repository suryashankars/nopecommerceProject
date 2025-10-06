package testpkg;

import org.testng.annotations.Test;

import basepkg.BaseClass;
import pagepkg.HomePage;
import pagepkg.RegisterPage;

public class RegisterTest extends BaseClass {
	RegisterPage rp;
	HomePage hp;
	@Test
	public void Regtest() {
		hp=new HomePage(driver);
		
		hp.clickRegister();
		rp= new RegisterPage(driver);
		rp.Reg("Male","USER","DEMO","demotoolsshop@gmail.com","Luminar TechnoLab","Demotools@19","Demotools@19");
	}
	
	

}
