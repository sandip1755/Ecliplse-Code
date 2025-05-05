package CommonClasses;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Sheet;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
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

	static WebDriver driver = DriverSetup.driver;
	private static ExtentReports extent;
	private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
	private static String ScreenShotsFileLocation=System.getProperty("user.dir")+("\\Travel_Data_Files\\Selenium Error Screenshots\\");

	@Override
	public void onFinish(ITestContext result) {
		extent.flush();
	}

	@Override
	public void onStart(ITestContext result) {

		ExtentSparkReporter htmlReporter = new ExtentSparkReporter(System.getProperty("user.dir") + ("\\extentReport.html"));
		htmlReporter.config().setTheme(Theme.STANDARD);
		htmlReporter.config().setDocumentTitle("Test Report For Travel");
		htmlReporter.config().setReportName("Automation Test Report");

		ExcelFIleHandler af = new ExcelFIleHandler();
		try {
			af.AdminFileOpen();
		} catch (Exception e) {
			e.printStackTrace();
		}

		Sheet ud = af.AdminGetSheet("Admin_Settings_Data");
		String url = ud.getRow(1).getCell(1).getStringCellValue();

		extent = new ExtentReports();
		extent.attachReporter(htmlReporter);
		extent.setSystemInfo("Environment", url);
		extent.setSystemInfo("User Name", "Krishna");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {

	}

	@Override
	public void onTestFailure(ITestResult result)  {
       String FileName=ScreenShotsFileLocation +result.getMethod().getMethodName()+".png";

		// Creating instance of File
		File File = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);

		try {
			FileUtils.copyFile(File,new File(FileName));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

        test.get().fail(result.getThrowable(), MediaEntityBuilder.createScreenCaptureFromPath(FileName).build());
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
