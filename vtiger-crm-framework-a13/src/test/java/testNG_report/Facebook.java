package testNG_report;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import generic_utility.JavaUtility;

public class Facebook {
	String time = JavaUtility.genCurrentTime(); 
	ExtentReports report;
	@BeforeSuite
	public void reportConfig() {
		ExtentSparkReporter spark = new ExtentSparkReporter("./reports/"+time+".html");
		spark.config().setDocumentTitle("Facebook Reports");
		spark.config().setReportName("Initial reports");
		spark.config().setTheme(Theme.STANDARD);

		report = new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("Browser", "Chromium");
		report.setSystemInfo("Version", "11");
		report.setSystemInfo("Platform", "Window");
	}
	@Test
	public void case1() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		driver.get("https://www.facebook.com/");
		
		ExtentTest test = report.createTest("Facebook");
		test.log(Status.INFO, "this is information");
		driver.quit();
	}
	@AfterSuite
	public void backupReport() {
		report.flush();
		
	}
}
