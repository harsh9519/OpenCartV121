package testCases;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.apache.logging.log4j.Logger;

public class BaseClass {

	public static WebDriver driver;
	public Logger logger;
	public Properties p;
	
	
	@BeforeClass(groups = {"Regression", "Masters", "Sanity"})
	@Parameters({"os","browser"})
	public void Setup(String os, String br) throws IOException {
		
		//Loading config.properties file
		
		FileInputStream file = new FileInputStream("/OpenCartV121/src/test/resources/Config.properties");
		p = new Properties();
		p.load(file);
		
		
		logger = LogManager.getLogger(this.getClass());
		
		
		if(p.getProperty("excecution_env").equalsIgnoreCase("remote")) {
			
			DesiredCapabilities cap = new DesiredCapabilities();
			
			//os
			if(os.equalsIgnoreCase("windows")) {
				
				cap.setPlatform(Platform.WIN11);
				
			}
			else {
				System.out.println("no matching");
				return;
			}
			
			//browser grid
			
			switch(br.toLowerCase()) {
			
			case "chrome" : cap.setBrowserName("chrome"); break;
			case "edge" : cap.setBrowserName("MicrosoftEdge"); break;
			default : System.out.println("not matching.."); return;
			}
			
			driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), cap);
					
		}
		if(p.getProperty("excecution_env").equalsIgnoreCase("local")) {
			
			switch(br.toLowerCase()) {
		
		case "chrome" : driver = new ChromeDriver(); break;
		case "edge" : driver = new EdgeDriver(); break;
		case "firefox" : driver = new FirefoxDriver(); break;
		default : System.out.println("Invalid browser name.."); return;
		
		}
	}
		
		/*switch(br.toLowerCase()) {
		
		case "chrome" : driver = new ChromeDriver(); break;
		case "edge" : driver = new EdgeDriver(); break;
		case "firefox" : driver = new FirefoxDriver(); break;
		default : System.out.println("Invalid browser name.."); return;
		}*/
		
		driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://tutorialsninja.com/demo/index.php?route=common/home");   //reading url from properties
		driver.manage().window().maximize();
	}

	@AfterClass(groups = {"Regression", "Masters", "Sanity"})
	public void tearsDown() {
		
		driver.quit();
		
	}
	
	
	public String randomeString(){  //random string generate
		
		String generatedString = RandomStringUtils.randomAlphabetic(5);
		return generatedString;
	}

	
	/*public String randomeTelephonenumber(){       //random Number generate
		
		String generatedNumber = RandomStringUtils.randomNumeric(10);
		return generatedNumber;
	}
	
	public String randomeAplhaNumeric(){       //random Number generate
		
		String generatedString = RandomStringUtils.randomAlphabetic(4);
		String generatedNumber = RandomStringUtils.randomNumeric(4);
		
		return (generatedString+generatedNumber);
	}*/
	
	public String CaptureScreen(String tname) {
		
		String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
		
		TakesScreenshot takesscreenshot = (TakesScreenshot)driver;
		File sourcefile = takesscreenshot.getScreenshotAs(OutputType.FILE);
		
		String targetfile = System.getProperty("user.dir")+"\\screenshots\\"+tname+"-" +timeStamp+ ".png";
		File targetFile = new File(targetfile);
		
		sourcefile.renameTo(targetFile);
		
		return targetfile;
	}
	
}

