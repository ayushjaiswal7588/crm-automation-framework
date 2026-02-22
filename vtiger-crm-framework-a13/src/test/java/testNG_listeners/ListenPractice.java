package testNG_listeners;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import base_utility.BaseClassOfProject;
import generic_utility.JavaUtility;

public class ListenPractice implements ITestListener, ISuiteListener {
	ExtentReports report;
	ExtentTest test;
	String time = JavaUtility.genCurrentTime();

	@Override
	public void onStart(ISuite suite) {
		ExtentSparkReporter spark = new ExtentSparkReporter("./reports/" + time + ".html");
		spark.config().setDocumentTitle("Vtiger Report");
		spark.config().setReportName("First Report");
		spark.config().setTheme(Theme.DARK);

		report = new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("Browser", "Chromium");
		report.setSystemInfo("Version", "11");
		report.setSystemInfo("Platform", "Window");
	}

	@Override
	public void onFinish(ISuite suite) {
		report.flush();
	}

	@Override
	public void onTestStart(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		test = report.createTest(methodName);
	}
	@Override

	public void onTestSuccess(ITestResult result) {
		test.log(Status.PASS, "Passed");
	}
	@Override

	public void onTestFailure(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		test.log(Status.FAIL, "Failure");
		TakesScreenshot tks=(TakesScreenshot) BaseClassOfProject.sdriver;
		String ss= tks.getScreenshotAs(OutputType.BASE64);
		test.addScreenCaptureFromBase64String(ss, methodName);
		
		System.out.println("ss taken successfully...");
	}
	@Override
	public void onTestSkipped(ITestResult result) {
		test.log(Status.SKIP, "Skipped");
	}

}
