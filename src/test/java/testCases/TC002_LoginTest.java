package testCases;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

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

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;

public class TC002_LoginTest extends BaseClass{
	
	
	/*public WebDriver driver;
	public Logger logger;
	public Properties p;
	
	@BeforeClass(groups = {"Sanity", "Masters"})
	@Parameters({"os","browser"})
	public void Setup(String os, String br) throws IOException {
		
		//Loading config.properties file
		
		//FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"/resources/Config.properties");
		
		//p.load(file);
		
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

	@AfterClass(groups = {"Sanity", "Masters"})
	public void tearsDown() {
		
		driver.quit();
		
	}*/
	
		
	@Test(groups = {"Sanity", "Masters"})
	public void VerifyLogin() {
		
		logger.info("******Starting TC002_Login******");
		
		try {
		HomePage hp = new HomePage(driver);
		hp.ClickMyAccount();
		hp.ClickLogin();
		
		LoginPage lp = new LoginPage(driver);
		lp.setEmail("testadmin1999@yopmail.com");
		lp.setPassword("Harsh@12345");
		lp.ClickLogin();
		
		
		
		
		//MyAccount Page
		
		MyAccountPage mac = new MyAccountPage(driver);
			
			boolean targetpage = mac.isMyAccountPageExist();
			Assert.assertTrue(targetpage);
		}
		catch(Exception e){
			
			Assert.fail();
		}
			
			logger.info("****Finished TC002******");
		}


	}


