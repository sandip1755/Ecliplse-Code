package CommonClasses;

import org.apache.poi.ss.usermodel.Sheet;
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
	//private static String ScreenShotsFileLocation=System.getProperty("user.dir")+("\\Claim_Files\\Claim_Issues_Pictures\\");

	@Override
	public void onFinish(ITestContext result) {
		extent.flush();
	}

	@Override
	public void onStart(ITestContext result) {

		ExtentSparkReporter htmlReporter = new ExtentSparkReporter(System.getProperty("user.dir") + ("\\extentReports.html"));
		htmlReporter.config().setTheme(Theme.STANDARD);
		htmlReporter.config().setDocumentTitle("Test Report For Claim");
		htmlReporter.config().setReportName("Claim Automation Test Report");

		Reimbursement_Excel_FIle_Handler af = new Reimbursement_Excel_FIle_Handler();
		try {
			af.Reimbursement_AdminFileOpen();
		} catch (Exception e) {
			e.printStackTrace();
		}

		Sheet ud = af.Reimbursement_AdminGetSheet("User_Details");
		String url = ud.getRow(0).getCell(1).getStringCellValue();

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
		String fileLocation=System.getProperty("user.dir")+("\\Claim_Files\\Claim_Issues_Pictures\\");
       String FileName = result.getTestName();

        test.get().fail(result.getThrowable(), MediaEntityBuilder.createScreenCaptureFromPath(fileLocation,FileName).build());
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
