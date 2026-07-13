package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass{

	
	@Test(groups={"Regression","Master"})
	public void verify_account_regisrtation() {
		
		logger.info("****** Starting TC001_AccountRegistrationTest ******* ");
		
	try {
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		logger.info("****** click on my account ******* ");
		hp.clickRegister();
		logger.info("****** click on register link ******* ");
		
		AccountRegistrationPage regpage=new AccountRegistrationPage(driver);
		
		logger.info("****** Providing customer details ******* ");
		regpage.setFirstName(randomeString().toUpperCase());
		regpage.setLastName(randomeString().toUpperCase());
		
		regpage.setEmail(randomeString()+"@gmail.com");
		
		regpage.setTelephone(randomeNumber());
		
		String password=randomeAlphanumeric();
		
		regpage.setPassword(password);
		regpage.setConfirmPassword(password);
		
		regpage.setPrivacyPolicy();
		regpage.clickContinue();
		
		logger.info("****** Validating expected result ******* ");
		String confmsg=regpage.getConfirmationMsg();
		
		if(confmsg.equals("Your Account Has Been Created!")) {
			Assert.assertTrue(true);
		}else {
			
			logger.error("****** Test case failed******* ");
			logger.debug("Debig logs..");
			Assert.assertTrue(false);
		}
		
	 }catch(Exception e) {
			
			Assert.fail();
		}
		
		logger.info("****** TC001 case execution complete ******* ");
		
	}
	
	
}
