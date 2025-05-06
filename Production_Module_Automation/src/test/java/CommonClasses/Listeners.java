package CommonClasses;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import BaseSetup.DriverSetup;

public class Listeners implements ITestListener {

	private static DriverSetup ds = new DriverSetup();
	private static ExtentReports extent;
	private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

	@Override
	public void onFinish(ITestContext result) {
		extent.flush();

	}

	@Override
	public void onStart(ITestContext result) {

		ProductionExcelFIleHandler ex= new ProductionExcelFIleHandler();
		try {
			ex.ProductionAdminFileOpen();
			ex.SanctionApplicationFileOpen();
		} catch (Exception e) {
			e.printStackTrace();
		}

		ExtentSparkReporter htmlReporter = new ExtentSparkReporter(System.getProperty("user.dir") + ("\\extentReports.html"));
		htmlReporter.config().setTheme(Theme.STANDARD);
		htmlReporter.config().setDocumentTitle("Test Report For Production Module");
		htmlReporter.config().setReportName("Production Module Automation Test Report");


		extent = new ExtentReports();
		extent.attachReporter(htmlReporter);
		extent.setSystemInfo("User Name", "Krishna");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {

	}

	@Override
	public void onTestFailure(ITestResult result)  {
		System.out.println("Test Case: "+result.getMethod().getMethodName()+" is Failed");
		System.out.println(" Due to "+result.getThrowable());

		try {
			ds.TakeScreenshotOnImage(result.getInstanceName(),"Due To :"+result.getThrowable(),result.getInstance().getClass().getSimpleName());
		} catch (IOException e) {
			
		}

	}

	@Override
	public void onTestSkipped(ITestResult result) {
		test.get().skip("Test Skipped");
	}

	@Override
	public void onTestStart(ITestResult result) {
		ExtentTest extentTest = extent.createTest(result.getMethod().getMethodName());
		test.set(extentTest);

	}

	@Override
	public void onTestSuccess(ITestResult result) {
		test.get().pass("Test Passed");
		System.out.println("Test Case: "+result.getMethod().getMethodName()+" is Passed");

	}

}
