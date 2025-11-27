package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import utilities.DataProviders;

/*Data is valid - login success - test pass - logout
 * Data is valid - login failed - test fail
 * 
 * Data is invalid - login success - test fail - logout
 * Data is invalid - login failed - test pass 
 */

public class TC003_LoginDDT extends BaseClass {

	@Test(dataProvider = "LoginData" , dataProviderClass = DataProviders.class)//getting data provider from different class
	public void Verify_LoginDDT(String email, String pwd , String exp ) {
		logger.info("*****starting TC_003_Logout****");
		try {
		//HomePage
		HomePage hp = new HomePage(driver);
		hp.ClickMyAccount();
		hp.ClickLogin();
		
		//Login
		LoginPage lp = new LoginPage(driver);
		lp.setEmail(email);
		lp.setPassword(pwd);
		lp.ClickLogin();
		
		
		//MyAccount Page
		
		/*Data is valid - login success - test pass - logout
		 * Data is valid - login failed - test fail
		 * 
		 * Data is invalid - login success - test fail - logout
		 * Data is invalid - login failed - test pass 
		 */
		
		MyAccountPage mac = new MyAccountPage(driver);
			
			boolean targetpage = mac.isMyAccountPageExist();
			
			if(exp.equalsIgnoreCase("Valid")) {
				
				if(targetpage==true) {
					
					mac.logoutbtn();
					Assert.assertTrue(true);
					
				}
				else {
					Assert.assertTrue(false);
				}
			}
			if(exp.equalsIgnoreCase("Invalid")) {
				if(targetpage==true) {
					
					mac.logoutbtn();;
					Assert.assertTrue(false);
					
				}
				else {
					Assert.assertTrue(true);
				}
				
			}
		}catch(Exception e){
			Assert.fail();
		}
			
			logger.info("*****Finished TC_003_Logout****");
		}


	}
	

