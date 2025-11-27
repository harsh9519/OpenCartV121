package testCases;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;

public class TC001_AccountRegistrationTest extends BaseClass {
	
	/*public WebDriver driver;
	public Logger logger;
	public Properties p;
	
	@BeforeClass(groups = {"Regression", "Masters"})
	@Parameters({"os","browser"})
	public void Setup(String os, String br) throws IOException {
		
		//Loading config.properties file
		
		FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"/resources/Config.properties");
		
		p.load(file);
		
		logger = LogManager.getLogger(this.getClass());
		
		switch(br.toLowerCase()) {
		
		case "chrome" : driver = new ChromeDriver(); break;
		case "edge" : driver = new EdgeDriver(); break;
		case "firefox" : driver = new FirefoxDriver(); break;
		default : System.out.println("Invalid browser name.."); return;
		}
		
		driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://tutorialsninja.com/demo/index.php?route=common/home");
		driver.manage().window().maximize();
	}

	@AfterClass(groups = {"Regression", "Masters"})
	public void tearsDown() {
		
		driver.quit();
		
	}
	*/
	
	
	

	
	@Test(groups = {"Regression", "Masters"})
	public void verify_account_registration() {
		
		logger.info("*******8Starting TC001_AccountRegistrationTest *****");
		
		try {
		HomePage hs = new HomePage(driver);
		
		hs.ClickMyAccount();
		logger.info("Clicked on My Account Link");
		hs.ClickRegister();
		logger.info("Clicked on Register Link");
		
		AccountRegistrationPage ar = new AccountRegistrationPage(driver);
		
		logger.info("Providing Customer Details...");
		ar.setFirstName("testharsh");
		ar.setLastName("test");
		ar.setEmailName(randomeString()+"@gmail.com");
		ar.setTelephoneName("8987888888");
		ar.setPassword("Harsh@12345");
		ar.setConfirmPassword("Harsh@12345");
		
		ar.setPrivacyPolicy();
		ar.clickContinue();
		
		logger.info("Validation Expected Message...");
		String Congfig = ar.getConfirmMsg();
		
		Assert.assertEquals(Congfig, "Your Account Has Been Created!");
	}
	catch(Exception e) {
		logger.error("Test Failed");
		logger.debug("Debug Logs..");
		Assert.fail();
	}
		
		
	

	}
	public String randomeString(){  //random string generate
		
		String generatedString = RandomStringUtils.randomAlphabetic(5);
		return generatedString;
	}
	
}

