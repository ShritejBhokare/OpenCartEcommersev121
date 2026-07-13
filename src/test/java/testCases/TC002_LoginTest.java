package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass{

	@Test(groups={"Sanity", "Master"})
	public void verify_login() {
		
		logger.info("****Starting TC002_LoginTest****");
		
	try {
		HomePage hp=new HomePage(driver);
		logger.info("****Clicking on MyAccount dropdown****");
		hp.clickMyAccount();
		logger.info("****Clicking on Login link****");
		hp.clickLogin();
		logger.info("****LoginPage Opened****");
		
		LoginPage lp=new LoginPage(driver);
		logger.info("****Clicking on Email box****");
		lp.setEmail(p.getProperty("email"));
		logger.info("****Email Entered****");
		
		logger.info("****Clicking on Password box****");
		lp.setPassword(p.getProperty("password"));
		logger.info("****Password Entered****");
		
		lp.clickLogin();
		logger.info("****Clicked on login btn****");
		
		
		MyAccountPage macc=new MyAccountPage(driver);
		
		boolean targetPage=macc.isMyAccountPageExists();
		
		//Assert.assertEquals(targetPage, true, "Login failed");
		Assert.assertTrue(targetPage);
	}catch(Exception e) {
		
		Assert.fail();
	}
		logger.info("*******complete TC002_LoginTest******");
		
	}
}
