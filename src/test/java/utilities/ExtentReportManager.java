package utilities;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import testCases.BaseClass;

public class ExtentReportManager implements ITestListener{
	
	public ExtentSparkReporter sparkReporter;  //UI of the report
	public ExtentReports extent;   //populate common info on the report
	public ExtentTest test;   //Creating test cases entries in the report and update status of the test methods
	
	 String repName;
	  public void onTestStart(ITestContext testcontext) {
		  
		  /*SimpleDateFormat df = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");
		  Date dt = new Date();
		  String currentdatetimestamp = df.format(dt);*/
		  
		 String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date()); //timestamp
		 repName = "Test-Report-"+ timeStamp + ".html";
		sparkReporter = new ExtentSparkReporter(".\\reports\\"+ repName);
		  
		  sparkReporter.config().setDocumentTitle("Automation Report");  //title of the report
		  sparkReporter.config().setReportName("Functional Testing");  //name of the report
		  sparkReporter.config().setTheme(Theme.DARK);
		  
		  
		  
		  extent = new ExtentReports();
		  extent.attachReporter(sparkReporter);
		  
		  extent.setSystemInfo("Application", "opencart");
		  extent.setSystemInfo("Module", "Admin");
		  extent.setSystemInfo("Sub Module", "Customers");
		  extent.setSystemInfo("User Name", System.getProperty("user.name"));
		  extent.setSystemInfo("Environment", "QA");
		  
		  String os = testcontext.getCurrentXmlTest().getParameter("os");
		  extent.setSystemInfo("Operating system", os);
		  
		  String browser = testcontext.getCurrentXmlTest().getParameter("browser");
		  extent.setSystemInfo("Browser", browser);
		  
		  List<String> includeGroups = testcontext.getCurrentXmlTest().getIncludedGroups();
		  if(!includeGroups.isEmpty()) {
			  extent.setSystemInfo("Groups", includeGroups.toString());
		  }
		    
		  }
	  
	  public void onTestSuccess(ITestResult result) {
		   
		  test = extent.createTest(result.getClass().getName());//create a new entry in the report
		  test.assignCategory(result.getMethod().getGroups()); //to display groups in report
		  test.log(Status.PASS, "got successfully executed: " +result.getName());  //Update status pass/fail
		  
		  
		  }
	  
	  public void onTestFailure(ITestResult result)  {
		    
		  test = extent.createTest(result.getClass().getName()); //create a new entry in the report
		  test.assignCategory(result.getMethod().getGroups());
		  test.log(Status.FAIL, "got failed is: " +result.getName());  //Update status pass/fail
		  test.log(Status.INFO, result.getThrowable().getMessage()); 
		  
		 
			  String imgPath = new BaseClass().CaptureScreen(result.getName());   //capture method from base class
			  test.addScreenCaptureFromPath(imgPath);
		 
			  
	  }
		  
		  

	  public void onTestSkipped(ITestResult result) {
		  
		  test = extent.createTest(result.getClass().getName()); //create a new entry in the report
		  test.assignCategory(result.getMethod().getGroups());
		  test.log(Status.SKIP, "Test case Skipped is: " +result.getName());  //Update status pass/fail
		  test.log(Status.INFO, result.getThrowable().getMessage()); 
		  
		  
		  }

	  public void onFinish(ITestContext context) {
		    
		  extent.flush();
		  }

}
