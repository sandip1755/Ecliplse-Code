package Base_Configuration_Mobile;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.text.SimpleDateFormat;
import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.chrono.ChronoLocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.List;

import javax.imageio.ImageIO;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Sheet;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;


public class Android_Driver {
	private static String TestPassfileLocation=System.getProperty("user.dir")+("\\Testing Required Data\\Mobile Issues ScreenShots\\Test Pass\\");
	private static String TestFailfileLocation=System.getProperty("user.dir")+("\\Testing Required Data\\Mobile Issues ScreenShots\\Test Fail\\");


	public static AndroidDriver driver=Mobiledriver();
	public static AppiumDriverLocalService ApService;
	//public UiAutomator2Options uioptions;



	/*
	 ***************** Links used for Appium automation code information  *******************
	 ***************** Parent Link: https://github.com/appium/appium-uiautomator2-driver/blob/master/docs/uiautomator-uiselector.md  *****************

	1. https://www.automationtestinghub.com/uiselector-android/
	 ***How to use UiSelector to inspect elements on Android
	2. https://github.com/appium/appium-uiautomator2-server/blob/master/app/src/test/java/io/appium/uiautomator2/utils/UiAutomatorParserTests.java
	 ***UiAutomatorParserTests.java
	3. https://github.com/appium/appium-uiautomator2-server/blob/master/app/src/test/java/io/appium/uiautomator2/utils/UiScrollableParserTests.java
	 ***UiScrollableParserTests.java
	4. https://github.com/appium/appium-uiautomator2-server/blob/master/app/src/test/java/io/appium/uiautomator2/utils/UiSelectorParserTests.java
	 ***UiSelectorParserTests.java

	 */

	@SuppressWarnings("deprecation")
	@BeforeClass
	public static AndroidDriver Mobiledriver()   {
		String AppiumMainJSfile= "C:\\Users\\Heli\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js";
		String TestingAppLocation=System.getProperty("user.dir")+"\\Testing Required Data\\Testing Application\\Flutter Testing Apk.apk";

		//Automating the Appium server
		ApService=new AppiumServiceBuilder().withAppiumJS(new File(AppiumMainJSfile)).withIPAddress("127.0.0.1").usingPort(4723).withTimeout(Duration.ofSeconds(130)).build();

		//Starting the Appium service
		ApService.start();

		//Creating Mobile Capabilities
		DesiredCapabilities capabilities = new DesiredCapabilities();
		capabilities.setCapability("platformName", "Android");
		//capabilities.setCapability("deviceName", "193992f9");
		capabilities.setCapability("deviceName", "RZ8N920HEJE"); // Heli

		capabilities.setCapability("automationName", "UiAutomator2");
		capabilities.setCapability("appPackage", "com.ultmatix.orange");
		capabilities.setCapability("app", new File(TestingAppLocation).getAbsolutePath());

		// Auto grant permissions
		capabilities.setCapability("autoGrantPermissions", true);

		// not reseting the Existing data of application
		capabilities.setCapability("noReset", true);

		try {
			String[] permissions={"adb shell pm grant com.ultmatix.orange android.permission.ACCESS_FINE_LOCATION",
					"adb shell pm grant com.ultmatix.orange android.permission.CAMERA",
					"adb shell pm grant com.ultmatix.orange android.permission.READ_EXTERNAL_STORAGE",
			"adb shell pm grant com.ultmatix.orange android.permission.WRITE_EXTERNAL_STORAGE"};
			Runtime.getRuntime().exec(permissions);
		} catch (IOException e) {		}
		try {
			Runtime.getRuntime().exec("adb shell pm grant com.ultmatix.orange android.permission.ACCESS_FINE_LOCATION");
			Runtime.getRuntime().exec("adb shell pm grant com.ultmatix.orange android.permission.CAMERA");
			Runtime.getRuntime().exec("adb shell pm grant com.ultmatix.orange android.permission.READ_EXTERNAL_STORAGE");
			Runtime.getRuntime().exec("adb shell pm grant com.ultmatix.orange android.permission.WRITE_EXTERNAL_STORAGE");
		} catch (IOException e) {
			e.printStackTrace();
		}

		try {
			driver =new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), capabilities);
		} catch (Exception e) {
			e.printStackTrace();
		}


		//		try {
		//			Runtime.getRuntime().exec("adb shell pm grant com.ultmatix.orange android.permission.ACCESS_FINE_LOCATION");
		//			Runtime.getRuntime().exec("adb shell pm grant com.ultmatix.orange android.permission.CAMERA");
		//			Runtime.getRuntime().exec("adb shell pm grant com.ultmatix.orange android.permission.READ_EXTERNAL_STORAGE");
		//			Runtime.getRuntime().exec("adb shell pm grant com.ultmatix.orange android.permission.WRITE_EXTERNAL_STORAGE");
		//		} catch (IOException e) {
		//			e.printStackTrace();
		//		}

		driver.activateApp("com.ultmatix.orange");
		System.out.println("Mobile driver Activated");

		return driver;
	}

	@AfterClass
	public static void ServiceStop() {
		ApService.stop();
	}

	public void Uninstall_App() {
		driver.removeApp("com.ultmatix.orange");
		System.out.println("Mobile Application Un-Installation is Completed");
		ApService.stop();
	}


	//////////////////////////////General Shortcuts //////////////////////////////

	public boolean Mobile_User_Login(String Server,String LoginID,boolean remember_me) throws Exception {
		Android_Driver ad= new Android_Driver();
		MobileExcelFIleHandler ex= new MobileExcelFIleHandler();
		ad.ImpWait(15);

		ex.MobileApplicationFileOpen();
		Sheet Mobile_User_Details = ex.MobileApplicationGetSheet("Mobile_User_Details");

		// Old Design Code
		//		try {
		//			ad.xpathSendKeys("//android.view.View[@content-desc='Login']/following-sibling::android.view.View[1]",Server);
		//			ad.AccessClick("Connect");
		//
		//		}catch (Exception e) {
		//			ad.xpathSendKeys("//android.widget.EditText[1]", Server);
		//			ad.AccessClick("Connect");
		//			ad.AccessClick("OK");
		//		}


		boolean new_login=false;

		try {
			if(ad.AccessVisible("Dashboard")) {
				ad.AccessClick("My Profile");
				String UserName=ad.xpathGetAttribute("//android.widget.ScrollView/android.view.View[1]", "content-desc").split("\n")[0];
				String ExpUserName=Mobile_User_Details.getRow(4).getCell(0).getStringCellValue().trim();

				System.out.println("UserName "+UserName);
				System.out.println("ExpUserName "+ExpUserName);

				if(UserName.contains(ExpUserName)) {
					ad.xpathClick("//android.view.View/android.widget.ImageView[1]");
					new_login=false;
					ad.ImpWait(2);
					Thread.sleep(1000);
				}else {
					ad.xpathClick("//android.view.View/android.widget.ImageView[1]");
					new_login=true;
					ad.MobileUserLogout();
				}

			}
		} catch (Exception e) {}


		if(new_login || ad.AccessVisible("Connect")) {
			if(ad.AccessVisible("Connect")) {
				ad.xpathSendKeys("//android.widget.EditText[1]", Server);
				ad.AccessClick("Connect");
				try {
					if(ad.AccessVisible("Connected Successfully")) {
						ad.AccessClick("OK");
					}
				} catch (Exception e) {		}
			}
			ad.ImpWait(5);

			ad.XpExpliWaitVisible(20, "//android.widget.EditText[2]");

			ad.xpathSendKeys("//android.widget.EditText[1]", LoginID);
			ad.xpathSendKeys("//android.widget.EditText[2]", "m5o0t5");

			boolean rem=ad.xSelected("//android.widget.EditText[2]/following-sibling::android.view.View[1]");
			if(!rem==remember_me) {
				ad.xpathClick("//android.widget.EditText[2]/following-sibling::android.view.View[1]");
			}

			ad.xpathClick("//android.widget.Button[@content-desc='Login']");
		}
		// Login validation
		ad.ImpWait(2);
		ad.AccessExpliWaitVisible(10, "Dashboard");
		if(ad.AccessVisible("Dashboard")) {
			System.out.println("Login Done");
			return true;
		}else {
			ad.TakeScreenShotOnImage("Login issue ");
			return false;
		}
	}

	public boolean MobileUserLogout() throws Exception {
		Android_Driver ad= new Android_Driver();
		ad.ImpWait(10);



		ad.xpathClick("//android.view.View[@content-desc='Dashboard']/preceding-sibling::android.widget.ImageView[1]");
		ad.xpathClick("//android.widget.ImageView[@content-desc='Logout']");
		ad.AccessClick("Yes");

		// LogOut validation
		ad.AccessExpliWaitVisible(10, "Remember Me");
		if(ad.AccessVisible("Remember Me")) {
			System.out.println("LogOut Done");
			driver.terminateApp("com.ultmatix.orange");
			Thread.sleep(2000);
			driver.activateApp("com.ultmatix.orange");
			return true;
		}else {
			ad.TakeScreenShotOnImage("LogOut issue ");
			return false;
		}
	}


	public void ImpWait(int time) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(time));
	}

	public String TakePassCaseScreenShot(String Issue_Name) throws IOException {
		SimpleDateFormat formatter = new SimpleDateFormat("dd MM yyyy");
		Date date = new Date();

		Issue_Name=Issue_Name+formatter.format(date);
		// Creating instance of File
		File File = driver.getScreenshotAs(OutputType.FILE);

		FileUtils.copyFile(File,new File(TestPassfileLocation+ Issue_Name + " .jpeg"));
		return TestPassfileLocation+ Issue_Name + " .jpeg";
	}

	public void TakeScreenShotOnImage(String Issue_Name) throws IOException	{

		SimpleDateFormat formatter = new SimpleDateFormat("dd MM yyyy");
		Date date = new Date();

		String FileName=Issue_Name+formatter.format(date);
		//	String FileName=String.valueOf(name);


		// Creating instance of File
		File screenshot = driver.getScreenshotAs(OutputType.FILE);
		BufferedImage originalImage = ImageIO.read(screenshot);


		Font font = new Font("Arial", Font.BOLD, 45);
		int padding = 10; // Padding around the text

		// Calculate space for the message
		BufferedImage tempImage = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
		Graphics2D tempGraphics = tempImage.createGraphics();
		tempGraphics.setFont(font);
		FontMetrics metrics = tempGraphics.getFontMetrics();
		int messageHeight = metrics.getHeight() + 2 * padding;
		int messageWidth = metrics.stringWidth(Issue_Name) + 2 * padding;
		tempGraphics.dispose();
		int borderWidth = 2; // Thickness of the border

		// Create a new image with extra space
		int newHeight = originalImage.getHeight() + messageHeight;
		int newWidth = Math.max(originalImage.getWidth(), messageWidth);
		BufferedImage newImage = new BufferedImage(newWidth, newHeight, BufferedImage.TYPE_INT_ARGB);

		// Draw the new image
		Graphics2D graphics = newImage.createGraphics();
		graphics.setColor(Color.white); // Background for the message area
		graphics.fillRect(0, 0, newWidth, messageHeight);
		graphics.drawImage(originalImage, 0, messageHeight, null);

		// Add the border around the message area
		graphics.setColor(Color.gray); // Border color
		graphics.setStroke(new BasicStroke(borderWidth)); // Set border thickness
		graphics.drawRect(0, 0, newWidth - 1, messageHeight - 1); // Draw the border


		// Add the message
		graphics.setFont(font);
		graphics.setColor(Color.RED); // Text color
		graphics.drawString(Issue_Name, padding, metrics.getAscent() + padding);
		graphics.dispose();

		// Save the new image
		File output = new File(TestFailfileLocation+ FileName + ".png");
		ImageIO.write(newImage, "png", output);

		// Sending the test result to Listeners
		ITestResult result = Reporter.getCurrentTestResult();
		if (result == null) {
			try {
				throw new IllegalStateException(Issue_Name);
			} catch (Exception e) {			}
		}

		Throwable throwable = new Throwable(result.getMethod().getMethodName()+": "+ Issue_Name);
		Reporter.log(result.getMethod().getMethodName()+" failed due to: " +Issue_Name);
		result.setStatus(ITestResult.FAILURE);
		result.setThrowable(throwable);
		result.setTestName((FileName + ".png"));

	}


	public boolean XScrollDown(String xpath) {
		Actions actions = new Actions(driver);

		// Perform swipe action (scroll up)
		actions.moveToElement(driver.findElement(By.xpath(xpath))).clickAndHold()
		.moveByOffset(0, -375) // Move 375 pixels upwards, adjust the number as needed
		.release()
		.perform();

		return true;
	}

	public boolean XScrollDowntoTop(String xpath) {
	    Actions actions = new Actions(driver);

		Dimension screenSize = driver.manage().window().getSize();
		int screenHeight = screenSize.getHeight()/5;
	    // Find the element to scroll to
	    WebElement element = driver.findElement(By.xpath(xpath));

	    // Get the initial position of the element (y-coordinate)
	    int initialElementPosition = element.getLocation().getY();

	    // Scroll up until the element's position reaches 350px from the top of the screen
	    while (initialElementPosition > screenHeight) {
	        // Perform swipe action (scroll up)
	        actions.moveToElement(element).clickAndHold()
	            .moveByOffset(0, -175) // Scroll up by 125px each time
	            .release()
	            .perform();

	        // Recalculate the element's position after the scroll
	        initialElementPosition = element.getLocation().getY();
	    }

	    return true;
	}






	////////////////////////////// By ID Shortcuts //////////////////////////////

	public void idClick(String id) {
		driver.findElement(AppiumBy.id(id)).click();
	}

	public void idSendKeys(String id,String Data) {
		driver.findElement(AppiumBy.id(id)).clear();
		driver.findElement(AppiumBy.id(id)).click();
		driver.findElement(AppiumBy.id(id)).sendKeys(Data);
		driver.hideKeyboard();
	}

	public void idDropdownSelectVisibleValue(String id,String Option) {
		Select drp= new Select(driver.findElement(AppiumBy.id(id)));
		drp.selectByVisibleText(Option);
	}

	public void idDropdownSelectByValue(String id,String Option) {
		Select drp= new Select(driver.findElement(AppiumBy.id(id)));
		drp.selectByValue(Option);
	}

	public void idDropdownSelectByIndex(String id,int index) {
		Select drp= new Select(driver.findElement(AppiumBy.id(id)));
		drp.selectByIndex(index);
	}

	public void scrollToId(String id) {
		// Use UIAutomator for Android to scroll to an element by ID
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(new UiSelector().id(\""+ id +"\")))"));
	}

	public void scrollToResourceId(String id) {
		// Use UIAutomator for Android to scroll to an element by resourceID
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(new UiSelector().resourceId(\""+ id +"\")))"));
	}

	public boolean idSelected(String id) {
		boolean rem;
		rem= driver.findElement(AppiumBy.id(id)).isSelected();
		return rem;
	}

	public boolean idVisible(String id) {
		boolean rem;
		try {
			rem= driver.findElement(AppiumBy.id(id)).isDisplayed();
		} catch (Exception e) {
			rem=false;
		}
		return rem;
	}

	public void idExpliWaitVisible(int time, String id) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(time));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(id)));
	}


	//////////////////////////////By Xpath Shortcuts //////////////////////////////

	public void xpathClick(String xpath) {
		driver.findElement(By.xpath(xpath)).click();
	}

	public String xpathGetText(String xpath) {
		return	driver.findElement(By.xpath(xpath)).getText();

	}

	public String xpathGetAttribute(String xpath,String Attribute) {
		return	driver.findElement(By.xpath(xpath)).getAttribute(Attribute);

	}

	public void xpathSendKeys(String xpath,String Data) {
		driver.findElement(By.xpath(xpath)).click();
		driver.findElement(By.xpath(xpath)).clear();
		driver.findElement(By.xpath(xpath)).sendKeys(Data);
		driver.hideKeyboard();
	}

	public void xpathSendFiles(String xpath)  {

		driver.findElement(By.xpath(xpath)).click();
		driver.findElement(By.xpath("//android.widget.Button[@text='Images']")).click();
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {	}
		driver.findElement(By.xpath("//android.widget.GridView[@resource-id=\"com.google.android.documentsui:id/dir_list\"]/android.widget.LinearLayout[1]//android.widget.LinearLayout[2]")).click();
	}

	public void xpathDropdownSelectVisibleValue(String xpath,String Option) {
		Select drp= new Select(driver.findElement(By.xpath(xpath)));
		drp.selectByVisibleText(Option);
	}

	public void xpathDropdownSelectByValue(String xpath,String Option) {
		Select drp= new Select(driver.findElement(By.xpath(xpath)));
		drp.selectByValue(Option);
	}

	public void xpathDropdownSelectByIndex(String xpath,int index) {
		Select drp= new Select(driver.findElement(By.xpath(xpath)));
		drp.selectByIndex(index);
	}

	public void ScrollToText(String Text) throws Exception {
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\"" + Text + "\"));"));
		//driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\""+Text+"\"));"));
		Thread.sleep(1000);
	}

	public boolean xVisible(String xpath) {
		boolean rem;
		try {
			rem= driver.findElement(By.xpath(xpath)).isDisplayed();
		} catch (Exception e) {
			rem=false;
		}
		return rem;
	}

	public boolean xSelected(String xpath) {
		boolean rem;
		rem= driver.findElement(By.xpath(xpath)).isSelected();
		return rem;
	}

	public void XpExpliWaitVisible(int time, String xpath) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(time));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
	}


	//////////////////////////////By accessibility ID Shortcuts //////////////////////////////

	public boolean AccessClick(String accessibilityId) {
		driver.findElement(AppiumBy.accessibilityId(accessibilityId)).click();
		return true;
	}

	public boolean AccessSelected(String accessibilityId) {
		boolean rem;
		rem= driver.findElement(AppiumBy.accessibilityId(accessibilityId)).isSelected();
		return rem;
	}

	public boolean AccessVisible(String accessibilityId) {
		boolean rem;
		try {
			rem= driver.findElement(AppiumBy.accessibilityId(accessibilityId)).isDisplayed();
		} catch (Exception e) {
			rem=false;
		}
		return rem;
	}

	public void AccessExpliWaitVisible(int time, String accessibilityId) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(time));
		wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId(accessibilityId)));
	}


	///////////// Formating  ////////////////////
	public int getDay(Date date) {
		LocalDate Date = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
		int day=Date.getDayOfMonth();
		return day;
	}

	public int getMonth(Date date) {
		LocalDate Date = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
		int month=Date.getMonthValue();
		return month;
	}

	public int getYear(Date date) {
		LocalDate Date = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
		int year=Date.getYear();
		return year;
	}

	public  String DateToString(Date date) {
		Android_Driver ad= new Android_Driver();
		int day=ad.getDay(date);
		int month=ad.getMonth(date);
		int year=ad.getYear(date);

		String Day="";
		String Month="";

		if(day<10) {
			Day="0"+String.valueOf(day);
		}else {
			Day=String.valueOf(day);
		}
		if(month<10) {
			Month="0"+String.valueOf(month);
		}else {
			Month=String.valueOf(month);
		}
		String dateData= Day+"/"+Month+"/"+year;

		return dateData;
	}

	public int DiffBetweenTwoDates(Date date1, Date date2) {
		Android_Driver ad= new Android_Driver();

		// Convert Date to LocalDate
		LocalDate DojDate = LocalDate.of(ad.getYear(date1), ad.getMonth(date1), ad.getDay(date1));
		LocalDate TodayDate = LocalDate.of(ad.getYear(date2), ad.getMonth(date2), ad.getDay(date2));

		// Calculate the number of days between the two dates
		int JoiningDaysAsOfNow = (int) ChronoUnit.DAYS.between(DojDate, TodayDate);
		return JoiningDaysAsOfNow-1;

	}


	public int DifferenceDaysExcludeWeekoff(Date Today, Date Leave_From_Date, List<String> weekOffDays) throws Exception {
		Android_Driver ad= new Android_Driver();

		ChronoLocalDate TodayDate=LocalDate.of(ad.getYear(Today), ad.getMonth(Today),ad.getDay(Today));
		ChronoLocalDate From_Date=LocalDate.of(ad.getYear(Leave_From_Date), ad.getMonth(Leave_From_Date),ad.getDay(Leave_From_Date));

		System.out.println("Date1 " + TodayDate);
		System.out.println("Date2 " +From_Date );

		int totalDifferenceDays=ad.DiffBetweenTwoDates(Today, Leave_From_Date);
		//System.out.println("totalDifferenceDays " +totalDifferenceDays );

		LocalDate currentDate = (LocalDate) TodayDate;
		while (currentDate.isAfter(From_Date)) {

			if (currentDate.getDayOfWeek() == DayOfWeek.SUNDAY && weekOffDays.contains("Sunday")) {
				totalDifferenceDays=totalDifferenceDays-1;
			}

			if (currentDate.getDayOfWeek() == DayOfWeek.MONDAY && weekOffDays.contains("Monday")) {
				totalDifferenceDays=totalDifferenceDays-1;
			}

			if (currentDate.getDayOfWeek() == DayOfWeek.TUESDAY && weekOffDays.contains("Tuesday")) {
				totalDifferenceDays=totalDifferenceDays-1;
			}

			if (currentDate.getDayOfWeek() == DayOfWeek.WEDNESDAY && weekOffDays.contains("Wednesday")) {
				totalDifferenceDays=totalDifferenceDays-1;
			}

			if (currentDate.getDayOfWeek() == DayOfWeek.THURSDAY && weekOffDays.contains("Thursday")) {
				totalDifferenceDays=totalDifferenceDays-1;
			}

			if (currentDate.getDayOfWeek() == DayOfWeek.FRIDAY && weekOffDays.contains("Friday")) {
				totalDifferenceDays=totalDifferenceDays-1;
			}

			if (currentDate.getDayOfWeek() == DayOfWeek.SATURDAY && weekOffDays.contains("Saturday")) {
				totalDifferenceDays=totalDifferenceDays-1;
			}
			currentDate = currentDate.plusDays(1); // Move to the next day
		}

		while (currentDate.isBefore(From_Date)) {
			// Check if the current day is Sunday
			if (currentDate.getDayOfWeek() == DayOfWeek.SUNDAY && weekOffDays.contains("Sunday")) {
				totalDifferenceDays=totalDifferenceDays-1;
			}

			if (currentDate.getDayOfWeek() == DayOfWeek.MONDAY && weekOffDays.contains("Monday")) {
				totalDifferenceDays=totalDifferenceDays-1;
			}

			if (currentDate.getDayOfWeek() == DayOfWeek.TUESDAY && weekOffDays.contains("Tuesday")) {
				totalDifferenceDays=totalDifferenceDays-1;
			}

			if (currentDate.getDayOfWeek() == DayOfWeek.WEDNESDAY && weekOffDays.contains("Wednesday")) {
				totalDifferenceDays=totalDifferenceDays-1;
			}

			if (currentDate.getDayOfWeek() == DayOfWeek.THURSDAY && weekOffDays.contains("Thursday")) {
				totalDifferenceDays=totalDifferenceDays-1;
			}

			if (currentDate.getDayOfWeek() == DayOfWeek.FRIDAY && weekOffDays.contains("Friday")) {
				totalDifferenceDays=totalDifferenceDays-1;
			}

			if (currentDate.getDayOfWeek() == DayOfWeek.SATURDAY && weekOffDays.contains("Saturday")) {
				totalDifferenceDays=totalDifferenceDays-1;
			}
			currentDate = currentDate.plusDays(1); // Move to the next day
		}

		System.out.println("totalDifferenceDays exclude weekoff " +totalDifferenceDays );
		return totalDifferenceDays;

	}



}
