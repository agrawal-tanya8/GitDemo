package SwagLabsTest.TestComponents;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import SwagLabsTest.Resources.ExtentReportedNG;

public class Listeners extends BaseTest implements ITestListener {
	ExtentTest test;
	ExtentReports extent = ExtentReportedNG.getReportObject();
	
	//if we now run xml with listener class in parallel then we will not get the correct data in the report as test overlaps on one another,, 
	//so if any test case is failed, we get name of some other java class adjacent to it
	//Therefor we use ThreadLocal
	
	ThreadLocal<ExtentTest> extentTest = new ThreadLocal<ExtentTest>(); //Thread safe
	

	@Override
	public void onTestStart(ITestResult results) {
		test = extent.createTest(results.getMethod().getMethodName());
		extentTest.set(test); //unique thread id

	}

	@Override
	public void onTestSuccess(ITestResult results) {
		extentTest.get().log(Status.PASS, "Test Passed");
	}

	@Override
	public void onTestFailure(ITestResult results) {
		// test.log(Status.FAIL, "Test Failed");
		extentTest.get().fail(results.getThrowable()); // this will print that the tc is failed with the error

		// Screenshots --> Take SS and attach to the report

		// ✅ fetch driver from the current test instance (reflection)
		try {
			driver = (WebDriver) results.getTestClass().getRealClass().getField("driver")
					.get(results.getInstance());
		} catch (Exception e1) {
			e1.printStackTrace();
		}

		String filepath = null;
		try {
			filepath = getScreenshot(results.getMethod().getMethodName(), driver);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		extentTest.get().addScreenCaptureFromPath(filepath, results.getMethod().getMethodName());
	}

	@Override
	public void onTestSkipped(ITestResult results) {
		extentTest.get().log(Status.SKIP, "Test Passed");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult results) {

	}

	@Override
	public void onStart(ITestContext results) {

	}

	@Override
	public void onFinish(ITestContext results) {

		extent.flush();
	}

}
