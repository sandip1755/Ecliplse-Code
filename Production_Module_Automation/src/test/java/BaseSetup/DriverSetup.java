<<<<<<< HEAD
package BaseSetup;


import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

import javax.imageio.ImageIO;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import io.github.bonigarcia.wdm.WebDriverManager;


public class DriverSetup {

	//private static String fileLocation=System.getProperty("user.dir")+("\\Files\\Issues_Pictures\\");
	private static String fileLocation=ScreecnShotFollder()+("\\");
	
	public static WebDriver driver=ChromeDriver();

	@BeforeClass
	public static WebDriver ChromeDriver() {

		ChromeOptions options = new ChromeOptions();
		//options.addArguments("--remote-allow-origins=*","--incognito");
		options.addArguments("--remote-allow-origins=*");
		
		// Adding Extensions to the Driver
		File SelectorsHubChromeExtension = new File(System.getProperty("user.dir")+("\\Chrome_Extensions\\SelectorsHubChromeExtension.crx"));
		File selectorsHubTestCaseWrirer = new File(System.getProperty("user.dir")+("\\Chrome_Extensions\\selectorsHubTestCaseWrirer.crx"));
		options.addExtensions(SelectorsHubChromeExtension);
		options.addExtensions(selectorsHubTestCaseWrirer);
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();

		return driver;
		//	options.addArguments("--incognito");

	}
	
	
	public static String ScreecnShotFollder() {
	       
        Date currentDate = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        String folderName = sdf.format(currentDate)+" Screen Shots";

        // Create a File object with the folder name
        File folder = new File(System.getProperty("user.dir")+("\\Production_Module_Files\\Production_Issues_Pictures\\") +folderName);
        String folderPath=System.getProperty("user.dir")+("\\Production_Module_Files\\Production_Issues_Pictures\\") ;

        // Check if the folder already exists
        if (!folder.exists()) {
            // Try to create the folder
            boolean created = folder.mkdirs(); // mkdirs() creates the directory and any necessary parent directories
            if (created) {
            	folderPath=System.getProperty("user.dir")+("\\Production_Module_Files\\Production_Issues_Pictures\\") +folderName;
                System.out.println("Folder '" + folderName+ "' created successfully.");
                return folderPath;
            } else {
                System.out.println("Failed to create folder '" + folderName + "'.");
            }
        } else {            
            folderPath=System.getProperty("user.dir")+("\\Production_Module_Files\\Production_Issues_Pictures\\") +folderName;
            System.out.println("Folder '" + folderName + "' already exists.");
            return folderPath;
        }
		return folderPath;
		
    }
	
	public static String Issues_Module_Name(String ModuleFolder) {
	   
        String folderName = ModuleFolder;

        // Create a File object with the folder name
        File folder = new File((fileLocation+folderName));
        String folderPath=fileLocation;

        // Check if the folder already exists
        if (!folder.exists()) {
            // Try to create the folder
            boolean created = folder.mkdirs(); // mkdirs() creates the directory and any necessary parent directories
            if (created) {
            	folderPath=fileLocation+folderName+"\\";
                return folderPath;
            }
        } else {	            
            folderPath=fileLocation+folderName+"\\";
            return folderPath;
        }
		return folderPath;
		
    }

	
 	public void Logout() throws Exception {
		DriverSetup cl = new DriverSetup();
		cl.idClick("ctl00_user_image");
		{
			WebElement dropdown = driver.findElement(By.id("ctl00_user_image"));
			dropdown.findElement(By.xpath("//a[@id='ctl00_btnSignOut']")).click();
			try {driver.switchTo().alert().accept();}
			catch(Exception e) {
				System.out.println(e);
			}
		}
	}

	public  String LatestDownloadedFile() {
		String file="C:\\Users\\Administrator\\Downloads\\";
		File downloadFolder = new File(file);
		File[] files = downloadFolder.listFiles();

		File latestFile = files[0];
		for (File file1 : files) {
			if (file1.lastModified() > latestFile.lastModified()) {
				latestFile = file1;
			}
		}
		String downloadedFile=file+latestFile.getName();
		System.out.println(downloadedFile);
		return downloadedFile;
	}

	public String getCurrentURL() {
		String url=driver.getCurrentUrl();
		return url;
	}

	public void getURL(String URL) {
		driver.get(URL);

	}


	public static void Login(String UserID, String Password) throws Exception {

		driver.findElement(By.id("txtusename")).sendKeys(UserID);
		driver.findElement(By.id("txtpassword")).sendKeys(Password);
		driver.findElement(By.id("btnlogin")).click();


		try {
			Thread.sleep(3000);
			driver.switchTo().alert().accept();
			driver.switchTo().alert().accept();
			driver.switchTo().alert().accept();
			driver.switchTo().alert().accept();
			driver.switchTo().alert().accept();
			driver.switchTo().alert().accept();
		}
		catch (Exception e) {	Thread.sleep(1000);	}

	}




	public void PageRefresh() {
		driver.navigate().refresh();
	}

	public static void DeclineAlert() {
		driver.switchTo().alert().dismiss();
	}


	public void acceptAlert() {
		driver.switchTo().alert().accept();
	}

	public String GetAlertText() {
		String text =driver.switchTo().alert().getText();
		return text;
	}

	public boolean idDisplayed(String id) {
		boolean displayed=false;
		try {
			displayed= driver.findElement(By.id(id)).isDisplayed();
		} catch (Exception e) {
			displayed = false;
		}

		return displayed;
	}




	public  boolean idSelected(String id) {
		DriverSetup.makeOrange("id", id);
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
		return driver.findElement(By.id(id)).isSelected();
	}

	public  boolean xpSelected(String xpath) {
		DriverSetup.makeOrange("xpath", xpath);
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.xpath(xpath)));
		return driver.findElement(By.xpath(xpath)).isSelected();
	}

	public  boolean idEnabled(String id) {
		DriverSetup.makeOrange("id", id);
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
		return driver.findElement(By.id(id)).isEnabled();
	}

	public  boolean idSeleced(String id) {
		try {		
			DriverSetup.makeOrange("id", id);
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
			return driver.findElement(By.id(id)).isSelected();
		} catch (Exception e) {
			return false;
		}
	}

	public void ScrollToButtom() {		
		// Scroll to the bottom of the page using JavaScript
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0, document.body.scrollHeight);");

	}

	public void ScrollToIdElement(String id) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));		
	}


	public void ScrollToXpathElement(String id) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));		
	}

	public boolean xDisplayed(String xpath) {
		boolean result =false;

		try {
			driver.findElement(By.xpath(xpath)).isDisplayed();
			result =true;
		} catch (Exception e) {
			result =false;
		}
		return result;

	}
	public boolean xSelected(String xpath) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.xpath(xpath)));
		return driver.findElement(By.xpath(xpath)).isSelected();
	}
	public boolean xEnabled(String xpath) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.xpath(xpath)));
		return driver.findElement(By.xpath(xpath)).isEnabled();
	}


	public void rejectAlert() {
		driver.switchTo().alert().dismiss();
	}

	public void idSendStringDate(String id,String StringDate) throws Exception {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
		DriverSetup.makeOrange("id", id);
		driver.findElement(By.id(id)).sendKeys(Keys.ARROW_UP,StringDate.replace("/", ""));

	}

	public void idSendDate(String id,Date Date) throws Exception {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
		DriverSetup.makeOrange("id", id);

		driver.findElement(By.id(id)).sendKeys(Keys.ARROW_UP,DateToString(Date).replace("/", ""),Keys.TAB);

	}

	public void xSendDate(String xpath,Date Date) throws Exception {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.xpath(xpath)));
		DriverSetup.makeOrange("xpath", xpath);

		driver.findElement(By.xpath(xpath)).sendKeys(Keys.ARROW_UP,DateToString(Date).replace("/", ""),Keys.TAB);

	}

	public void idClear(String id) throws Exception {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
		DriverSetup.makeOrange("id", id);
		driver.findElement(By.id(id)).clear();
	}

	public void idClick(String id) throws Exception {
		try {
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
			DriverSetup.makeOrange("id", id);
			driver.findElement(By.id(id)).click();
		} catch (Exception e) {
			DriverSetup.makeOrange("id", id);
			driver.findElement(By.id(id)).click();
		}
	}

	public WebElement IdEWbElement(String id) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
		DriverSetup.makeOrange("id", id);
		WebElement element =driver.findElement(By.id(id));
		return element;
	}
	
	public WebElement xWebElement(String xpath) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.xpath(xpath)));
		DriverSetup.makeOrange("x", xpath);
		WebElement element =driver.findElement(By.xpath(xpath));
		return element;
	}

	public int xTotalRecords(String xpath) {
		int a=0;
		a=driver.findElements(By.xpath(xpath)).size();
		return 	a;

	}

	public int idTotalRecords(String id) {
		int aaaaa=0;
		aaaaa=driver.findElements(By.id(id)).size();
		return aaaaa;
	}

	public void xClick(String xpath) throws Exception {
		try {

			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.xpath(xpath)));
			DriverSetup.makeOrange("xpath", xpath);
			driver.findElement(By.xpath(xpath)).click();
			Thread.sleep(500);
		} catch (Exception e) {
			DriverSetup.makeOrange("xpath", xpath);
			driver.findElement(By.xpath(xpath)).click();
			Thread.sleep(500);
		}

	}

	public void ltClick(String LinkText) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.linkText(LinkText)));
		DriverSetup.makeOrange("LinkText", LinkText);
		driver.findElement(By.linkText(LinkText)).click();
	}

	public static void PltClick(String PartialLinkText) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.partialLinkText(PartialLinkText)));

		driver.findElement(By.partialLinkText(PartialLinkText)).click();
	}


	public static void cssClick(String cssSelector) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.cssSelector(cssSelector)));
		driver.findElement(By.cssSelector(cssSelector)).click();
	}


	public void idSendFile(String id,String FileLocationDetails) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
		DriverSetup.makeOrange("id", id);
		WebElement send= driver.findElement(By.id(id));
		send.sendKeys(FileLocationDetails);
	}


	public void idSendkeys(String id,String sendKeysData) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
		DriverSetup.makeOrange("id", id);
		driver.findElement(By.id(id)).clear();
		driver.findElement(By.id(id)).sendKeys(Keys.ARROW_UP,sendKeysData);
	}
	
	public void idSendkeys(String id,double sendKeysData) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
		DriverSetup.makeOrange("id", id);
		driver.findElement(By.id(id)).clear();
		driver.findElement(By.id(id)).sendKeys(Keys.ARROW_UP,String.valueOf(sendKeysData));
	}
	

	public void idSendkeysTime(String id,String sendKeysData) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
		DriverSetup.makeOrange("id", id);
		driver.findElement(By.id(id)).clear();
		driver.findElement(By.id(id)).sendKeys(Keys.ARROW_UP);
		driver.findElement(By.id(id)).sendKeys(sendKeysData);
	}

	public void idSendkeysTime(String id,LocalDateTime sendKeysTime) {				
		WebElement timeInput = driver.findElement(By.id(id));
		int Hour = (sendKeysTime.getHour());
		String amPm = (Hour < 12) ? "AM" : "PM";



		timeInput.clear();
		timeInput.sendKeys(Keys.ARROW_UP);
		String hour = String.valueOf(Hour);
		String minute = String.valueOf(sendKeysTime.getMinute());

		if(Hour>12) {
			Hour=Hour-12;
			if(Hour<10) {
				hour="0"+Hour;
			}
		}




		char[] digit=(hour+minute+amPm).toCharArray();

		for (int a=0;a<digit.length;a++){

			if(digit[a]=='A'||digit[a]=='P') {
				timeInput.sendKeys(amPm);
			}

			if(digit[a]=='0') {
				timeInput.sendKeys(Keys.NUMPAD0);
			}
			else if(digit[a]=='1') {
				timeInput.sendKeys(Keys.NUMPAD1);
			}
			else if(digit[a]=='2') {
				timeInput.sendKeys(Keys.NUMPAD2);
			}
			else if(digit[a]=='3') {
				timeInput.sendKeys(Keys.NUMPAD3);
			}
			else if(digit[a]=='4') {
				timeInput.sendKeys(Keys.NUMPAD4);
			}
			else if(digit[a]=='5') {
				timeInput.sendKeys(Keys.NUMPAD5);
			}
			else if(digit[a]=='6') {
				timeInput.sendKeys(Keys.NUMPAD6);
			}
			else if(digit[a]=='7') {
				timeInput.sendKeys(Keys.NUMPAD7);
			}
			else if(digit[a]=='8') {
				timeInput.sendKeys(Keys.NUMPAD8);
			}
			else if(digit[a]=='9') {
				timeInput.sendKeys(Keys.NUMPAD9);
			}

		}

	}

	public void xSendkeysTime(String xpath,LocalDateTime sendKeysTime) {				
		WebElement timeInput = driver.findElement(By.xpath(xpath));
		int Hour = (sendKeysTime.getHour());
		String amPm = (Hour < 12) ? "AM" : "PM";



		timeInput.clear();
		timeInput.sendKeys(Keys.ARROW_UP);
		String hour = String.valueOf(Hour);
		String minute = String.valueOf(sendKeysTime.getMinute());

		if(Hour>12) {
			Hour=Hour-12;			
		}
		if(Hour<10) {
			hour="0"+Hour;
		}




		char[] digit=(hour+minute+amPm).toCharArray();

		for (int a=0;a<digit.length;a++){

			if(digit[a]=='A'||digit[a]=='P') {
				timeInput.sendKeys(amPm);
			}

			if(digit[a]=='0') {
				timeInput.sendKeys(Keys.NUMPAD0);
			}
			else if(digit[a]=='1') {
				timeInput.sendKeys(Keys.NUMPAD1);
			}
			else if(digit[a]=='2') {
				timeInput.sendKeys(Keys.NUMPAD2);
			}
			else if(digit[a]=='3') {
				timeInput.sendKeys(Keys.NUMPAD3);
			}
			else if(digit[a]=='4') {
				timeInput.sendKeys(Keys.NUMPAD4);
			}
			else if(digit[a]=='5') {
				timeInput.sendKeys(Keys.NUMPAD5);
			}
			else if(digit[a]=='6') {
				timeInput.sendKeys(Keys.NUMPAD6);
			}
			else if(digit[a]=='7') {
				timeInput.sendKeys(Keys.NUMPAD7);
			}
			else if(digit[a]=='8') {
				timeInput.sendKeys(Keys.NUMPAD8);
			}
			else if(digit[a]=='9') {
				timeInput.sendKeys(Keys.NUMPAD9);
			}

		}

	}
	public void idSendkeysDate(String id,String StringDate) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
		DriverSetup.makeOrange("id", id);
		driver.findElement(By.id(id)).sendKeys(Keys.ARROW_UP,StringDate,Keys.TAB);
	}

	public void idSendkeys(String id,int sendKeysData) {
		DriverSetup ds = new DriverSetup();
		ds.idWaitClickable(2, id);
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
		DriverSetup.makeOrange("id", id);
		driver.findElement(By.id(id)).clear();
		driver.findElement(By.id(id)).sendKeys(Keys.BACK_SPACE,String.valueOf(sendKeysData),Keys.TAB);
	}

	public void xSendkeys(String xpath,int sendKeysData) throws InterruptedException {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.xpath(xpath)));
		DriverSetup.makeOrange("xpath", xpath);
		driver.findElement(By.xpath(xpath)).clear();
		Thread.sleep(500);
		driver.findElement(By.xpath(xpath)).sendKeys(Keys.BACK_SPACE,String.valueOf(sendKeysData),Keys.TAB);
	}


	public void xSendkeys(String xPath,String sendKeysData) throws Exception {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.xpath(xPath)));
		DriverSetup.makeOrange("xPath", xPath);
		//driver.findElement(By.xpath(xPath)).click();
		driver.findElement(By.xpath(xPath)).clear();
		Thread.sleep(10);
		driver.findElement(By.xpath(xPath)).sendKeys(Keys.ARROW_UP,sendKeysData);

	}



	public void xSendFile(String xpath,String FileLocationDetails) throws Exception {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.xpath(xpath)));
		DriverSetup.makeOrange("xpath", xpath);
		Thread.sleep(500);
		driver.findElement(By.xpath(xpath)).sendKeys(FileLocationDetails);

	}


	public String idGetText(String id) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
		DriverSetup.makeOrange("id", id);
		return driver.findElement(By.id(id)).getText();
	}

	public String XpGetText(String xpath) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.xpath(xpath)));
		DriverSetup.makeOrange("xpath", xpath);
		return driver.findElement(By.xpath(xpath)).getText();
	}


	
	public String IDGetAttriVal(String idLocator, String AttributeName) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(idLocator)));
		DriverSetup.makeOrange("id", idLocator);
		return driver.findElement(By.id(idLocator)).getAttribute(AttributeName);
	}

	public String XpGetAttriVal(String xpath, String AttributeName) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.xpath(xpath)));
		DriverSetup.makeOrange("xpath", xpath);
		return driver.findElement(By.xpath(xpath)).getAttribute(AttributeName);
	}


	public void XpWaitVisible(int time, String xpath) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(time));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.xpath(xpath)));
	}

	public void XpWaitClicable(int time, String xpath) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(time));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.xpath(xpath)));
	}

	public void idWaitVisible(int time, String id) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(time));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(id)));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
	}

	public void idWaitClickable(int time, String id) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(time));
		wait.until(ExpectedConditions.elementToBeClickable(By.id(id)));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
	}




	public  void ImpWait(int waitTime) {

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(waitTime));

	}

	public static String TakeScreenshotWithDriver(WebDriver driver,String FileName) throws IOException
	{
		SimpleDateFormat formatter = new SimpleDateFormat("dd MM yyyy");
		Date date = new Date();

		FileName=FileName+formatter.format(date);

		// Creating instance of File
		File File = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);

		FileUtils.copyFile(File,new File(fileLocation+ FileName + ".jpeg"));
		return fileLocation+ FileName + ".jpeg";
	}

	public String TakeScreenshot(String FileName) throws IOException
	{
		SimpleDateFormat formatter = new SimpleDateFormat("dd MM yyyy");
		Date date = new Date();

		FileName=FileName+formatter.format(date);

		// Creating instance of File
		File File = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);

		FileUtils.copyFile(File,new File(fileLocation+ FileName + ".jpeg"));
		return fileLocation+ FileName + ".jpeg";
	}

	public void TakeScreenshotOnImage(String Issue_Name) throws IOException	{

		SimpleDateFormat formatter = new SimpleDateFormat("dd MM yyyy");
		Date date = new Date();

		String FileName=Issue_Name+formatter.format(date);
		//	String FileName=String.valueOf(name);


		// Creating instance of File
		File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		BufferedImage originalImage = ImageIO.read(screenshot);


		Font font = new Font("Arial", Font.BOLD, 17);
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
		File output = new File(fileLocation+ FileName + ".png");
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

	public void TakeScreenshotOnImage(String Issue_Name, String ExpectedData) throws IOException {

	    SimpleDateFormat formatter = new SimpleDateFormat("dd MM yyyy");
	    Date date = new Date();

	    String FileName = Issue_Name + formatter.format(date);
	    // Creating instance of File
	    File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	    BufferedImage originalImage = ImageIO.read(screenshot);

	    Font font = new Font("Arial", Font.BOLD, 17);
	    int padding = 10; // Padding around the text

	    // Calculate space for the message
	    BufferedImage tempImage = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
	    Graphics2D tempGraphics = tempImage.createGraphics();
	    tempGraphics.setFont(font);
	    FontMetrics metrics = tempGraphics.getFontMetrics();
	    int messageHeight = metrics.getHeight() + 2 * padding;
	    tempGraphics.dispose();
	    int borderWidth = 2; // Thickness of the border

	    // Split the ExpectedData into multiple lines, each having a maximum of 100 characters per line
	    String[] expectedDataLines =ExpectedData.split("\n");

	    // Calculate the total height of the image with all lines
	    int totalMessageHeight = messageHeight * expectedDataLines.length;

	    // Create a new image with extra space for the text, keeping the width of the original image
	    int newHeight = originalImage.getHeight() + totalMessageHeight;
	    BufferedImage newImage = new BufferedImage(originalImage.getWidth(), newHeight, BufferedImage.TYPE_INT_ARGB);

	    // Draw the new image
	    Graphics2D graphics = newImage.createGraphics();
	    graphics.setColor(Color.white); // Background for the message area
	    graphics.fillRect(0, originalImage.getHeight(), originalImage.getWidth(), totalMessageHeight); // Fill with white background for message area
	    graphics.drawImage(originalImage, 0, 0, null);

	    // Add the border around the message area
	    graphics.setColor(Color.gray); // Border color
	    graphics.setStroke(new BasicStroke(borderWidth)); // Set border thickness
	    graphics.drawRect(0, originalImage.getHeight(), originalImage.getWidth() - 1, totalMessageHeight - 1); // Draw the border

	    // Add the message
	    graphics.setFont(font);
	    graphics.setColor(Color.RED); // Text color

	    // Print the issue name and the lines of ExpectedData
	    int yPosition = originalImage.getHeight() + metrics.getAscent() + padding;
	    graphics.drawString(Issue_Name + " : " + expectedDataLines[0], padding, yPosition);
	    yPosition += messageHeight; // Move to the next line

	    // Loop through the split lines and print them
	    for (int i = 1; i < expectedDataLines.length; i++) {
	        graphics.drawString(expectedDataLines[i], padding, yPosition);
	        yPosition += messageHeight; // Move to the next line
	    }

	    graphics.dispose();

	    // Save the new image
	    File output = new File(fileLocation + FileName + ".png");
	    ImageIO.write(newImage, "png", output);

	    // Sending the test result to Listeners
	    ITestResult result = Reporter.getCurrentTestResult();
	    if (result == null) {
	        try {
	            throw new IllegalStateException(Issue_Name);
	        } catch (Exception e) {
	        }
	    }

	    Throwable throwable = new Throwable(result.getMethod().getMethodName() + ": " + Issue_Name + " due to " + ExpectedData);
	    Reporter.log(result.getMethod().getMethodName() + " failed due to: " + Issue_Name + " due to " + ExpectedData);
	    result.setStatus(ITestResult.FAILURE);
	    result.setThrowable(throwable);
	    result.setTestName((FileName + ".png"));
	}


	
	public void TakeScreenshotOnImage(String Issue_Name, String ExpectedData, String FolderName) throws IOException {
		
	    SimpleDateFormat formatter = new SimpleDateFormat("dd MM yyyy");
	    Date date = new Date();
	    String FileLocation=Issues_Module_Name(FolderName);

	    Issue_Name= Issue_Name.replace(":", "");
	    
	    String FileName = Issue_Name + formatter.format(date);
	    // Creating instance of File
	    File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	    BufferedImage originalImage = ImageIO.read(screenshot);

	    Font font = new Font("Arial", Font.BOLD, 17);
	    int padding = 10; // Padding around the text

	    // Calculate space for the message
	    BufferedImage tempImage = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
	    Graphics2D tempGraphics = tempImage.createGraphics();
	    tempGraphics.setFont(font);
	    FontMetrics metrics = tempGraphics.getFontMetrics();
	    int messageHeight = metrics.getHeight() + 2 * padding;
	    tempGraphics.dispose();
	    int borderWidth = 2; // Thickness of the border

	    // Split the ExpectedData into multiple lines
	    String[] expectedDataLines = ExpectedData.split("\n");

	    // Calculate the total height of the image with all lines
	    int totalMessageHeight = messageHeight * expectedDataLines.length;

	    // Create a new image with extra space for the text, keeping the width of the original image
	    int newHeight = originalImage.getHeight() + totalMessageHeight;
	    BufferedImage newImage = new BufferedImage(originalImage.getWidth(), newHeight, BufferedImage.TYPE_INT_ARGB);

	    // Draw the new image
	    Graphics2D graphics = newImage.createGraphics();
	    graphics.setColor(Color.white); // Background for the message area
	    graphics.fillRect(0, originalImage.getHeight(), originalImage.getWidth(), totalMessageHeight); // Fill with white background for message area
	    graphics.drawImage(originalImage, 0, 0, null);

	    // Add the border around the message area
	    graphics.setColor(Color.gray); // Border color
	    graphics.setStroke(new BasicStroke(borderWidth)); // Set border thickness
	    graphics.drawRect(0, originalImage.getHeight(), originalImage.getWidth() - 1, totalMessageHeight - 1); // Draw the border

	    // Add the message
	    graphics.setFont(font);
	    graphics.setColor(Color.RED); // Text color

	    // Print the issue name and the lines of ExpectedData
	    int yPosition = originalImage.getHeight() + metrics.getAscent() + padding;
	    graphics.drawString(Issue_Name + " : " + expectedDataLines[0], padding, yPosition);
	    yPosition += messageHeight; // Move to the next line

	    // Loop through the split lines and print them
	    for (int i = 1; i < expectedDataLines.length; i++) {
	        graphics.drawString(expectedDataLines[i], padding, yPosition);
	        yPosition += messageHeight; // Move to the next line
	    }

	    graphics.dispose();

	    // Save the new image	    
	    File output = new File(FileLocation + FileName + ".png");
	    ImageIO.write(newImage, "png", output);

	    // Sending the test result to Listeners
	    ITestResult result = Reporter.getCurrentTestResult();
	    if (result == null) {
	        try {
	            throw new IllegalStateException(Issue_Name);
	        } catch (Exception e) {
	        }
	    }

	    //Throwable throwable = new Throwable(result.getMethod().getMethodName() + ": " + Issue_Name + " due to " + ExpectedData);
	   // Reporter.log(result.getMethod().getMethodName() + " failed due to: " + Issue_Name + " Because " + ExpectedData);
	   // result.setStatus(ITestResult.FAILURE);
	   // result.setThrowable(throwable);
	    result.setTestName((FileName + ".png"));
	}


	public void makeRed(String locatorType,String locator) {

		int i = 1;
		if(locatorType.equalsIgnoreCase("id")) { i =1;}
		if(locatorType.contains("x")) { i =2;}
		if(locatorType.equalsIgnoreCase("linktext")) { i =3;}
		switch(i) {
		case 1:
			WebElement ele = driver.findElement(By.id(locator));
			JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
			jsExecutor.executeScript("arguments[0].setAttribute('style', 'border:2px solid red')", ele);
			break;
		case 2:
			WebElement ele1 = driver.findElement(By.xpath(locator));
			JavascriptExecutor jsExecutor1 = (JavascriptExecutor) driver;
			jsExecutor1.executeScript("arguments[0].setAttribute('style', 'border:2px solid red')", ele1);
			break;
		case 3:
			WebElement ele2 = driver.findElement(By.linkText(locator));
			JavascriptExecutor jsExecutor2 = (JavascriptExecutor) driver;
			jsExecutor2.executeScript("arguments[0].setAttribute('style', 'border:2px solid red')", ele2);
			break;
		}

	}
	public static void makeOrange(String locatorType,String locator) {

		int i = 1;
		if(locatorType.equalsIgnoreCase("id")) { i =1;}
		if(locatorType.equalsIgnoreCase("xpath")) { i =2;}
		if(locatorType.equalsIgnoreCase("linktext")) { i =3;}
		switch(i) {
		case 1:
			WebElement ele = driver.findElement(By.id(locator));
			JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
			jsExecutor.executeScript("arguments[0].setAttribute('style', 'border:2px solid orange')", ele);
			break;
		case 2:
			WebElement ele1 = driver.findElement(By.xpath(locator));
			JavascriptExecutor jsExecutor1 = (JavascriptExecutor) driver;
			jsExecutor1.executeScript("arguments[0].setAttribute('style', 'border:2px solid orange')", ele1);
			break;
		case 3:
			WebElement ele2 = driver.findElement(By.linkText(locator));
			JavascriptExecutor jsExecutor2 = (JavascriptExecutor) driver;
			jsExecutor2.executeScript("arguments[0].setAttribute('style', 'border:2px solid orange')", ele2);
			break;
		}
		

	}

	public static void makeYellow(String locatorType,String locator) {

		int i = 1;
		if(locatorType.equalsIgnoreCase("id")) { i =1;}
		if(locatorType.equalsIgnoreCase("xpath")) { i =2;}
		if(locatorType.equalsIgnoreCase("linktext")) { i =3;}
		switch(i) {
		case 1:
			WebElement ele = driver.findElement(By.id(locator));
			JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
			jsExecutor.executeScript("arguments[0].setAttribute('style', 'border:2px solid yellow')", ele);
			break;
		case 2:
			WebElement ele1 = driver.findElement(By.xpath(locator));
			JavascriptExecutor jsExecutor1 = (JavascriptExecutor) driver;
			jsExecutor1.executeScript("arguments[0].setAttribute('style', 'border:2px solid yellow')", ele1);
			break;
		case 3:
			WebElement ele2 = driver.findElement(By.linkText(locator));
			JavascriptExecutor jsExecutor2 = (JavascriptExecutor) driver;
			jsExecutor2.executeScript("arguments[0].setAttribute('style', 'border:2px solid yellow')", ele2);
			break;
		}

	}


	public void makeGreen(String locatorType,String locator) {

		int i = 1;
		if(locatorType.equalsIgnoreCase("id")) { i =1;}
		if(locatorType.contains("x")) { i =2;}
		if(locatorType.equalsIgnoreCase("linktext")) { i =3;}
		switch(i) {
		case 1:
			WebElement ele = driver.findElement(By.id(locator));
			JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
			jsExecutor.executeScript("arguments[0].setAttribute('style', 'border:2px solid green')", ele);
			break;
		case 2:
			WebElement ele1 = driver.findElement(By.xpath(locator));
			JavascriptExecutor jsExecutor1 = (JavascriptExecutor) driver;
			jsExecutor1.executeScript("arguments[0].setAttribute('style', 'border:2px solid green')", ele1);
			break;
		case 3:
			WebElement ele2 = driver.findElement(By.linkText(locator));
			JavascriptExecutor jsExecutor2 = (JavascriptExecutor) driver;
			jsExecutor2.executeScript("arguments[0].setAttribute('style', 'border:2px solid green')", ele2);
			break;
		}

	}


	public void idDropDownSelect(String id, String VisibleTextName) throws Exception {
		DriverSetup ds = new DriverSetup();
		ds.idWaitClickable(3, id);
		Select a = new Select(driver.findElement(By.id(id)));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
		a.selectByVisibleText(VisibleTextName);
	}

	public void idDropDownSelect(String id, int VisibleTextName) throws Exception {
		Select a = new Select(driver.findElement(By.id(id)));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
		a.selectByVisibleText(String.valueOf(VisibleTextName));
	}


	public void idDropDownSelectWithValue(String id, String Value) throws Exception {
		Select a = new Select(driver.findElement(By.id(id)));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
		a.selectByValue(Value);
	}

	public void idDropDownSelectWithIndex(String id, int Value) throws Exception {
		Select a = new Select(driver.findElement(By.id(id)));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
		a.selectByIndex(Value);
	}


	public void xDropDownSelect(String xpath, String VisibleTextName) throws Exception {

		Select a = new Select(driver.findElement(By.xpath(xpath)));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.xpath(xpath)));
		try {
			a.selectByVisibleText(VisibleTextName);
		} catch (Exception e) {
			a.selectByValue(VisibleTextName);
		}

		Thread.sleep(500);

	}

	public void xDropDownSelectByIndex(String xpath, int  indexValue) throws Exception {

		Select a = new Select(driver.findElement(By.xpath(xpath)));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.xpath(xpath)));
		try {
			a.selectByIndex(indexValue);
		} catch (Exception e) {
			a.selectByIndex(indexValue);
		}

		Thread.sleep(500);

	}

	public void idSelectDate(String id, Date date ) throws Exception {
		DriverSetup ds= new DriverSetup();
		int day=ds.getDay(date);
		int month=ds.getMonth(date);
		int year=ds.getYear(date);

		driver.findElement(By.id(id)).click();
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));

		//Selecting Year
		Select a = new Select(driver.findElement(By.xpath("//select[@class='ui-datepicker-year']")));
		try {
			a.selectByVisibleText(Integer.toString(year));
		} catch (Exception e) {
			a.selectByValue(Integer.toString(year));
		}
		Thread.sleep(250);

		// Selecting Month
		Select aa = new Select(driver.findElement(By.xpath("//select[@class='ui-datepicker-month']")));
		try {aa.selectByIndex(month-1);}
		catch (Exception e) {
			aa.selectByVisibleText(Integer.toString(month));
		}
		Thread.sleep(250);

		//Selecting day
		driver.findElement(By.xpath("//td[@data-handler='selectDay']/a[normalize-space()='"+day+"']")).click();
		Thread.sleep(250);

	}

	public void idSelectDate(String id, int day, String month, int year ) throws Exception {
		Thread.sleep(500);
		
		driver.findElement(By.id(id)).click();
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));

		//Selecting Year
		Select a = new Select(driver.findElement(By.xpath("//select[@class='ui-datepicker-year']")));
		try {
			a.selectByVisibleText(Integer.toString(year));
		} catch (Exception e) {
			a.selectByValue(Integer.toString(year));
		}
		Thread.sleep(250);

		// Selecting Month
		Select aa = new Select(driver.findElement(By.xpath("//select[@class='ui-datepicker-month']")));	
		try {
			aa.selectByVisibleText((month));
		} catch (Exception e) {
			month = month.substring(0, 3);
			aa.selectByVisibleText((month));
		}
		
		
		Thread.sleep(250);

		//Selecting day
		driver.findElement(By.xpath("//td[@data-handler='selectDay']/a[normalize-space()='"+day+"']")).click();
		Thread.sleep(250);

	}

	
	
	
	public void xSelectDate(String xPath, Date date ) throws Exception {
		DriverSetup ds= new DriverSetup();
		int day=ds.getDay(date);
		int month=ds.getMonth(date);
		int year=ds.getYear(date);

		driver.findElement(By.xpath(xPath)).click();
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.xpath(xPath)));

		//Selecting Year
		Select a = new Select(driver.findElement(By.xpath("//select[@class='ui-datepicker-year']")));
		try {
			a.selectByVisibleText(Integer.toString(year));
		} catch (Exception e) {
			a.selectByValue(Integer.toString(year));
		}
		Thread.sleep(200);

		// Selecting Month
		Select aa = new Select(driver.findElement(By.xpath("//select[@class='ui-datepicker-month']")));
		try {aa.selectByIndex(month-1);}
		catch (Exception e) {aa.selectByVisibleText(Integer.toString(month));}
		Thread.sleep(200);
		//Selecting day
		driver.findElement(By.xpath("//td[@data-handler='selectDay']/a[normalize-space()='"+day+"']")).click();

		Thread.sleep(200);

	}


	public  String DateToString(Date date) {
		DriverSetup ds= new DriverSetup();
		int day=ds.getDay(date);
		int month=ds.getMonth(date);
		int year=ds.getYear(date);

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
	
	public  String DateToString(LocalDate date) {
		int day=date.getDayOfMonth();
		int month=date.getMonthValue();
		int year=date.getYear();;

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

	public  Date StringToDate(String Stringdate) throws Exception {

		try {
			String datePattern = "dd-MM-yyyy";
			SimpleDateFormat dateFormat = new SimpleDateFormat(datePattern);
			Date date = dateFormat.parse(Stringdate);
			return date;
		} catch (Exception e) {
			String datePattern = "dd/MM/yyyy";
			SimpleDateFormat dateFormat = new SimpleDateFormat(datePattern);
			Date date = dateFormat.parse(Stringdate);
			return date;
		}


	}


	public String TimeToString(LocalDateTime time) {
		int Hour=time.getHour();
		int Minutes=time.getMinute();

		String timeDate= Hour+":"+Minutes;
		return timeDate;

	}
	
	public String TimeToString12HrFormat(LocalDateTime time) {
		int Hour=time.getHour();
		int Minutes=time.getMinute();
		
		if(Hour>12) {
			Hour = Hour-12;
		}

		String hour = null;
		String minute = null;
		
		if(Hour<10) {
			hour= "0"+Hour;
		}else {
			hour=String.valueOf(Hour);
		}
		
		if(Minutes<10) {
			minute= "0"+Minutes;
		}else {
			minute=String.valueOf(Minutes);
		}
		
		String timeDate= hour+":"+minute;
		return timeDate;

	}
	
	public String TimeToString12HrFormatWithAmPm(LocalDateTime time) {
		int Hour=time.getHour();
		int Minutes=time.getMinute();
		String AmPm ="AM";
		
		if(Hour>12) {
			Hour = Hour-12;
			AmPm ="PM";
		}

		String hour = null;
		String minute = null;
		
		if(Hour<10) {
			hour= "0"+Hour;
		}else {
			hour=String.valueOf(Hour);
		}
		
		if(Minutes<10) {
			minute= "0"+Minutes;
		}else {
			minute=String.valueOf(Minutes);
		}
		
		String timeDate= hour+":"+minute+" "+AmPm;
		return timeDate;

	}
	
	public double TimeToDecimalValue(LocalDateTime time) {
		
		int Hour=time.getHour();
		int Minutes=time.getMinute();

		String hour = String.valueOf(Hour);;
		String minute =null;
		
		if(Minutes<10) {
			minute= "0"+Minutes;
		}else {
			minute=String.valueOf(Minutes);
		}
		
		double duration=Double.valueOf(hour+"."+minute);
		
		return duration;
		
	}
	
 	public void EnableIdElement(String id) {
		  // Find the disabled element
        WebElement disabledElement = driver.findElement(By.id(id)); // Enable the element using JavaScript
        DriverSetup.makeOrange("id", id);
        JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
        jsExecutor.executeScript("arguments[0].removeAttribute('disabled');", disabledElement);        
	}
	


	public String idGetSelectedDropdownValue(String id) {

		DriverSetup.makeOrange("id", id);
		WebElement dropdown= driver.findElement(By.id(id));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", dropdown);
		try {
			JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
			jsExecutor.executeScript("arguments[0].removeAttribute('disabled');", dropdown);}
		catch (Exception e) {
			Select s= new Select(dropdown);
			return s.getFirstSelectedOption().getText();
		}
		Select s= new Select(dropdown);
		return s.getFirstSelectedOption().getText();


	}




	public String xGetDrpSelectedOption(String xpath) {

		DriverSetup.makeOrange("xpath", xpath);
		WebElement dropdown= driver.findElement(By.xpath(xpath));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", dropdown);
		try {
			JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
			jsExecutor.executeScript("arguments[0].removeAttribute('disabled');", dropdown);}
		catch (Exception e) {
			Select s= new Select(dropdown);
			return s.getFirstSelectedOption().getText();
		}
		Select s= new Select(dropdown);
		return s.getFirstSelectedOption().getText();


	}


	public void ESSLogOut() {

		driver.findElement(By.xpath("//img[@id='ctl00_user_image']")).click();
		driver.findElement(By.xpath("//a[@id='ctl00_btnSignOut']")).click();
		try {
			driver.switchTo().alert().accept();
			driver.switchTo().alert().accept();
		} catch (Exception e) {		}
	}

	public void AdminLogOut() {
		String id= "ctl00_lnklogout";
		
		DriverSetup.makeOrange("id", id);
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
	
		
		try {
			driver.findElement(By.id(id)).click();
		} catch (Exception e) {
			driver.findElement(By.id("ctl00_LinkButton1")).click();
			driver.findElement(By.id(id)).click();
		}
	}


	public static String splitFromChar(String name,char value) {

		char[] name1=name.toCharArray();
		String c="";
		for(int a=0;a<name1.length;a++) {

			if(name1[a]==value) {
				for(int d=a;d<name1.length;d++){
					char e= name1[d];
					c=c+e;
				}
				break;
			}
		}
		System.out.println("value from given number is: "+c);
		return c;
	}


	public int getNumsFromStartingString(String name) {

		char[] name1 = name.toCharArray();
		String c = "";
		for (int i = 0; i < name.length(); i++) {
			if (Character.isDigit(name1[i])) {
				char d = name1[i];
				c = c + d;
			} else {
				break;
			}
		}
		//	System.out.println("The Number from Text is: "+c);
		return Integer.valueOf(c);
	}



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


	public int GetNumBeforeSpecialChar(String data) {

		String numericData = data.replaceAll("[^0-9]+.*", "").replaceAll("[^0-9]", "");
		int output=Integer.valueOf(numericData);

		return output;
	}





	@AfterClass
	public static void tearDown() {

		driver.quit();

	}

}
=======
package BaseSetup;


import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

import javax.imageio.ImageIO;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import io.github.bonigarcia.wdm.WebDriverManager;


public class DriverSetup {

	//private static String fileLocation=System.getProperty("user.dir")+("\\Files\\Issues_Pictures\\");
	private static String fileLocation=ScreecnShotFollder()+("\\");
	
	public static WebDriver driver=ChromeDriver();

	@BeforeClass
	public static WebDriver ChromeDriver() {

		ChromeOptions options = new ChromeOptions();
		//options.addArguments("--remote-allow-origins=*","--incognito");
		options.addArguments("--remote-allow-origins=*");
		
		// Adding Extensions to the Driver
		File SelectorsHubChromeExtension = new File(System.getProperty("user.dir")+("\\Chrome_Extensions\\SelectorsHubChromeExtension.crx"));
		File selectorsHubTestCaseWrirer = new File(System.getProperty("user.dir")+("\\Chrome_Extensions\\selectorsHubTestCaseWrirer.crx"));
		options.addExtensions(SelectorsHubChromeExtension);
		options.addExtensions(selectorsHubTestCaseWrirer);
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();

		return driver;
		//	options.addArguments("--incognito");

	}
	
	
	public static String ScreecnShotFollder() {
	       
        Date currentDate = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        String folderName = sdf.format(currentDate)+" Screen Shots";

        // Create a File object with the folder name
        File folder = new File(System.getProperty("user.dir")+("\\Production_Module_Files\\Production_Issues_Pictures\\") +folderName);
        String folderPath=System.getProperty("user.dir")+("\\Production_Module_Files\\Production_Issues_Pictures\\") ;

        // Check if the folder already exists
        if (!folder.exists()) {
            // Try to create the folder
            boolean created = folder.mkdirs(); // mkdirs() creates the directory and any necessary parent directories
            if (created) {
            	folderPath=System.getProperty("user.dir")+("\\Production_Module_Files\\Production_Issues_Pictures\\") +folderName;
                System.out.println("Folder '" + folderName+ "' created successfully.");
                return folderPath;
            } else {
                System.out.println("Failed to create folder '" + folderName + "'.");
            }
        } else {            
            folderPath=System.getProperty("user.dir")+("\\Production_Module_Files\\Production_Issues_Pictures\\") +folderName;
            System.out.println("Folder '" + folderName + "' already exists.");
            return folderPath;
        }
		return folderPath;
		
    }
	
	public static String Issues_Module_Name(String ModuleFolder) {
	   
        String folderName = ModuleFolder;

        // Create a File object with the folder name
        File folder = new File((fileLocation+folderName));
        String folderPath=fileLocation;

        // Check if the folder already exists
        if (!folder.exists()) {
            // Try to create the folder
            boolean created = folder.mkdirs(); // mkdirs() creates the directory and any necessary parent directories
            if (created) {
            	folderPath=fileLocation+folderName+"\\";
                return folderPath;
            }
        } else {	            
            folderPath=fileLocation+folderName+"\\";
            return folderPath;
        }
		return folderPath;
		
    }

	
 	public void Logout() throws Exception {
		DriverSetup cl = new DriverSetup();
		cl.idClick("ctl00_user_image");
		{
			WebElement dropdown = driver.findElement(By.id("ctl00_user_image"));
			dropdown.findElement(By.xpath("//a[@id='ctl00_btnSignOut']")).click();
			try {driver.switchTo().alert().accept();}
			catch(Exception e) {
				System.out.println(e);
			}
		}
	}

	public  String LatestDownloadedFile() {
		String file="C:\\Users\\Administrator\\Downloads\\";
		File downloadFolder = new File(file);
		File[] files = downloadFolder.listFiles();

		File latestFile = files[0];
		for (File file1 : files) {
			if (file1.lastModified() > latestFile.lastModified()) {
				latestFile = file1;
			}
		}
		String downloadedFile=file+latestFile.getName();
		System.out.println(downloadedFile);
		return downloadedFile;
	}

	public String getCurrentURL() {
		String url=driver.getCurrentUrl();
		return url;
	}

	public void getURL(String URL) {
		driver.get(URL);

	}


	public static void Login(String UserID, String Password) throws Exception {

		driver.findElement(By.id("txtusename")).sendKeys(UserID);
		driver.findElement(By.id("txtpassword")).sendKeys(Password);
		driver.findElement(By.id("btnlogin")).click();


		try {
			Thread.sleep(3000);
			driver.switchTo().alert().accept();
			driver.switchTo().alert().accept();
			driver.switchTo().alert().accept();
			driver.switchTo().alert().accept();
			driver.switchTo().alert().accept();
			driver.switchTo().alert().accept();
		}
		catch (Exception e) {	Thread.sleep(1000);	}

	}




	public void PageRefresh() {
		driver.navigate().refresh();
	}

	public static void DeclineAlert() {
		driver.switchTo().alert().dismiss();
	}


	public void acceptAlert() {
		driver.switchTo().alert().accept();
	}

	public String GetAlertText() {
		String text =driver.switchTo().alert().getText();
		return text;
	}

	public boolean idDisplayed(String id) {
		boolean displayed=false;
		try {
			displayed= driver.findElement(By.id(id)).isDisplayed();
		} catch (Exception e) {
			displayed = false;
		}

		return displayed;
	}




	public  boolean idSelected(String id) {
		DriverSetup.makeOrange("id", id);
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
		return driver.findElement(By.id(id)).isSelected();
	}

	public  boolean xpSelected(String xpath) {
		DriverSetup.makeOrange("xpath", xpath);
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.xpath(xpath)));
		return driver.findElement(By.xpath(xpath)).isSelected();
	}

	public  boolean idEnabled(String id) {
		DriverSetup.makeOrange("id", id);
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
		return driver.findElement(By.id(id)).isEnabled();
	}

	public  boolean idSeleced(String id) {
		try {		
			DriverSetup.makeOrange("id", id);
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
			return driver.findElement(By.id(id)).isSelected();
		} catch (Exception e) {
			return false;
		}
	}

	public void ScrollToButtom() {		
		// Scroll to the bottom of the page using JavaScript
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0, document.body.scrollHeight);");

	}

	public void ScrollToIdElement(String id) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));		
	}


	public void ScrollToXpathElement(String id) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));		
	}

	public boolean xDisplayed(String xpath) {
		boolean result =false;

		try {
			driver.findElement(By.xpath(xpath)).isDisplayed();
			result =true;
		} catch (Exception e) {
			result =false;
		}
		return result;

	}
	public boolean xSelected(String xpath) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.xpath(xpath)));
		return driver.findElement(By.xpath(xpath)).isSelected();
	}
	public boolean xEnabled(String xpath) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.xpath(xpath)));
		return driver.findElement(By.xpath(xpath)).isEnabled();
	}


	public void rejectAlert() {
		driver.switchTo().alert().dismiss();
	}

	public void idSendStringDate(String id,String StringDate) throws Exception {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
		DriverSetup.makeOrange("id", id);
		driver.findElement(By.id(id)).sendKeys(Keys.ARROW_UP,StringDate.replace("/", ""));

	}

	public void idSendDate(String id,Date Date) throws Exception {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
		DriverSetup.makeOrange("id", id);

		driver.findElement(By.id(id)).sendKeys(Keys.ARROW_UP,DateToString(Date).replace("/", ""),Keys.TAB);

	}

	public void xSendDate(String xpath,Date Date) throws Exception {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.xpath(xpath)));
		DriverSetup.makeOrange("xpath", xpath);

		driver.findElement(By.xpath(xpath)).sendKeys(Keys.ARROW_UP,DateToString(Date).replace("/", ""),Keys.TAB);

	}

	public void idClear(String id) throws Exception {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
		DriverSetup.makeOrange("id", id);
		driver.findElement(By.id(id)).clear();
	}

	public void idClick(String id) throws Exception {
		try {
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
			DriverSetup.makeOrange("id", id);
			driver.findElement(By.id(id)).click();
		} catch (Exception e) {
			DriverSetup.makeOrange("id", id);
			driver.findElement(By.id(id)).click();
		}
	}

	public WebElement IdEWbElement(String id) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
		DriverSetup.makeOrange("id", id);
		WebElement element =driver.findElement(By.id(id));
		return element;
	}
	
	public WebElement xWebElement(String xpath) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.xpath(xpath)));
		DriverSetup.makeOrange("x", xpath);
		WebElement element =driver.findElement(By.xpath(xpath));
		return element;
	}

	public int xTotalRecords(String xpath) {
		int a=0;
		a=driver.findElements(By.xpath(xpath)).size();
		return 	a;

	}

	public int idTotalRecords(String id) {
		int aaaaa=0;
		aaaaa=driver.findElements(By.id(id)).size();
		return aaaaa;
	}

	public void xClick(String xpath) throws Exception {
		try {

			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.xpath(xpath)));
			DriverSetup.makeOrange("xpath", xpath);
			driver.findElement(By.xpath(xpath)).click();
			Thread.sleep(500);
		} catch (Exception e) {
			DriverSetup.makeOrange("xpath", xpath);
			driver.findElement(By.xpath(xpath)).click();
			Thread.sleep(500);
		}

	}

	public void ltClick(String LinkText) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.linkText(LinkText)));
		DriverSetup.makeOrange("LinkText", LinkText);
		driver.findElement(By.linkText(LinkText)).click();
	}

	public static void PltClick(String PartialLinkText) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.partialLinkText(PartialLinkText)));

		driver.findElement(By.partialLinkText(PartialLinkText)).click();
	}


	public static void cssClick(String cssSelector) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.cssSelector(cssSelector)));
		driver.findElement(By.cssSelector(cssSelector)).click();
	}


	public void idSendFile(String id,String FileLocationDetails) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
		DriverSetup.makeOrange("id", id);
		WebElement send= driver.findElement(By.id(id));
		send.sendKeys(FileLocationDetails);
	}


	public void idSendkeys(String id,String sendKeysData) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
		DriverSetup.makeOrange("id", id);
		driver.findElement(By.id(id)).clear();
		driver.findElement(By.id(id)).sendKeys(Keys.ARROW_UP,sendKeysData);
	}
	
	public void idSendkeys(String id,double sendKeysData) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
		DriverSetup.makeOrange("id", id);
		driver.findElement(By.id(id)).clear();
		driver.findElement(By.id(id)).sendKeys(Keys.ARROW_UP,String.valueOf(sendKeysData));
	}
	

	public void idSendkeysTime(String id,String sendKeysData) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
		DriverSetup.makeOrange("id", id);
		driver.findElement(By.id(id)).clear();
		driver.findElement(By.id(id)).sendKeys(Keys.ARROW_UP);
		driver.findElement(By.id(id)).sendKeys(sendKeysData);
	}

	public void idSendkeysTime(String id,LocalDateTime sendKeysTime) {				
		WebElement timeInput = driver.findElement(By.id(id));
		int Hour = (sendKeysTime.getHour());
		String amPm = (Hour < 12) ? "AM" : "PM";



		timeInput.clear();
		timeInput.sendKeys(Keys.ARROW_UP);
		String hour = String.valueOf(Hour);
		String minute = String.valueOf(sendKeysTime.getMinute());

		if(Hour>12) {
			Hour=Hour-12;
			if(Hour<10) {
				hour="0"+Hour;
			}
		}




		char[] digit=(hour+minute+amPm).toCharArray();

		for (int a=0;a<digit.length;a++){

			if(digit[a]=='A'||digit[a]=='P') {
				timeInput.sendKeys(amPm);
			}

			if(digit[a]=='0') {
				timeInput.sendKeys(Keys.NUMPAD0);
			}
			else if(digit[a]=='1') {
				timeInput.sendKeys(Keys.NUMPAD1);
			}
			else if(digit[a]=='2') {
				timeInput.sendKeys(Keys.NUMPAD2);
			}
			else if(digit[a]=='3') {
				timeInput.sendKeys(Keys.NUMPAD3);
			}
			else if(digit[a]=='4') {
				timeInput.sendKeys(Keys.NUMPAD4);
			}
			else if(digit[a]=='5') {
				timeInput.sendKeys(Keys.NUMPAD5);
			}
			else if(digit[a]=='6') {
				timeInput.sendKeys(Keys.NUMPAD6);
			}
			else if(digit[a]=='7') {
				timeInput.sendKeys(Keys.NUMPAD7);
			}
			else if(digit[a]=='8') {
				timeInput.sendKeys(Keys.NUMPAD8);
			}
			else if(digit[a]=='9') {
				timeInput.sendKeys(Keys.NUMPAD9);
			}

		}

	}

	public void xSendkeysTime(String xpath,LocalDateTime sendKeysTime) {				
		WebElement timeInput = driver.findElement(By.xpath(xpath));
		int Hour = (sendKeysTime.getHour());
		String amPm = (Hour < 12) ? "AM" : "PM";



		timeInput.clear();
		timeInput.sendKeys(Keys.ARROW_UP);
		String hour = String.valueOf(Hour);
		String minute = String.valueOf(sendKeysTime.getMinute());

		if(Hour>12) {
			Hour=Hour-12;			
		}
		if(Hour<10) {
			hour="0"+Hour;
		}




		char[] digit=(hour+minute+amPm).toCharArray();

		for (int a=0;a<digit.length;a++){

			if(digit[a]=='A'||digit[a]=='P') {
				timeInput.sendKeys(amPm);
			}

			if(digit[a]=='0') {
				timeInput.sendKeys(Keys.NUMPAD0);
			}
			else if(digit[a]=='1') {
				timeInput.sendKeys(Keys.NUMPAD1);
			}
			else if(digit[a]=='2') {
				timeInput.sendKeys(Keys.NUMPAD2);
			}
			else if(digit[a]=='3') {
				timeInput.sendKeys(Keys.NUMPAD3);
			}
			else if(digit[a]=='4') {
				timeInput.sendKeys(Keys.NUMPAD4);
			}
			else if(digit[a]=='5') {
				timeInput.sendKeys(Keys.NUMPAD5);
			}
			else if(digit[a]=='6') {
				timeInput.sendKeys(Keys.NUMPAD6);
			}
			else if(digit[a]=='7') {
				timeInput.sendKeys(Keys.NUMPAD7);
			}
			else if(digit[a]=='8') {
				timeInput.sendKeys(Keys.NUMPAD8);
			}
			else if(digit[a]=='9') {
				timeInput.sendKeys(Keys.NUMPAD9);
			}

		}

	}
	public void idSendkeysDate(String id,String StringDate) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
		DriverSetup.makeOrange("id", id);
		driver.findElement(By.id(id)).sendKeys(Keys.ARROW_UP,StringDate,Keys.TAB);
	}

	public void idSendkeys(String id,int sendKeysData) {
		DriverSetup ds = new DriverSetup();
		ds.idWaitClickable(2, id);
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
		DriverSetup.makeOrange("id", id);
		driver.findElement(By.id(id)).clear();
		driver.findElement(By.id(id)).sendKeys(Keys.BACK_SPACE,String.valueOf(sendKeysData),Keys.TAB);
	}

	public void xSendkeys(String xpath,int sendKeysData) throws InterruptedException {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.xpath(xpath)));
		DriverSetup.makeOrange("xpath", xpath);
		driver.findElement(By.xpath(xpath)).clear();
		Thread.sleep(500);
		driver.findElement(By.xpath(xpath)).sendKeys(Keys.BACK_SPACE,String.valueOf(sendKeysData),Keys.TAB);
	}


	public void xSendkeys(String xPath,String sendKeysData) throws Exception {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.xpath(xPath)));
		DriverSetup.makeOrange("xPath", xPath);
		//driver.findElement(By.xpath(xPath)).click();
		driver.findElement(By.xpath(xPath)).clear();
		Thread.sleep(10);
		driver.findElement(By.xpath(xPath)).sendKeys(Keys.ARROW_UP,sendKeysData);

	}



	public void xSendFile(String xpath,String FileLocationDetails) throws Exception {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.xpath(xpath)));
		DriverSetup.makeOrange("xpath", xpath);
		Thread.sleep(500);
		driver.findElement(By.xpath(xpath)).sendKeys(FileLocationDetails);

	}


	public String idGetText(String id) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
		DriverSetup.makeOrange("id", id);
		return driver.findElement(By.id(id)).getText();
	}

	public String XpGetText(String xpath) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.xpath(xpath)));
		DriverSetup.makeOrange("xpath", xpath);
		return driver.findElement(By.xpath(xpath)).getText();
	}


	
	public String IDGetAttriVal(String idLocator, String AttributeName) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(idLocator)));
		DriverSetup.makeOrange("id", idLocator);
		return driver.findElement(By.id(idLocator)).getAttribute(AttributeName);
	}

	public String XpGetAttriVal(String xpath, String AttributeName) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.xpath(xpath)));
		DriverSetup.makeOrange("xpath", xpath);
		return driver.findElement(By.xpath(xpath)).getAttribute(AttributeName);
	}


	public void XpWaitVisible(int time, String xpath) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(time));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.xpath(xpath)));
	}

	public void XpWaitClicable(int time, String xpath) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(time));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.xpath(xpath)));
	}

	public void idWaitVisible(int time, String id) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(time));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(id)));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
	}

	public void idWaitClickable(int time, String id) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(time));
		wait.until(ExpectedConditions.elementToBeClickable(By.id(id)));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
	}




	public  void ImpWait(int waitTime) {

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(waitTime));

	}

	public static String TakeScreenshotWithDriver(WebDriver driver,String FileName) throws IOException
	{
		SimpleDateFormat formatter = new SimpleDateFormat("dd MM yyyy");
		Date date = new Date();

		FileName=FileName+formatter.format(date);

		// Creating instance of File
		File File = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);

		FileUtils.copyFile(File,new File(fileLocation+ FileName + ".jpeg"));
		return fileLocation+ FileName + ".jpeg";
	}

	public String TakeScreenshot(String FileName) throws IOException
	{
		SimpleDateFormat formatter = new SimpleDateFormat("dd MM yyyy");
		Date date = new Date();

		FileName=FileName+formatter.format(date);

		// Creating instance of File
		File File = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);

		FileUtils.copyFile(File,new File(fileLocation+ FileName + ".jpeg"));
		return fileLocation+ FileName + ".jpeg";
	}

	public void TakeScreenshotOnImage(String Issue_Name) throws IOException	{

		SimpleDateFormat formatter = new SimpleDateFormat("dd MM yyyy");
		Date date = new Date();

		String FileName=Issue_Name+formatter.format(date);
		//	String FileName=String.valueOf(name);


		// Creating instance of File
		File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		BufferedImage originalImage = ImageIO.read(screenshot);


		Font font = new Font("Arial", Font.BOLD, 17);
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
		File output = new File(fileLocation+ FileName + ".png");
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

	public void TakeScreenshotOnImage(String Issue_Name, String ExpectedData) throws IOException {

	    SimpleDateFormat formatter = new SimpleDateFormat("dd MM yyyy");
	    Date date = new Date();

	    String FileName = Issue_Name + formatter.format(date);
	    // Creating instance of File
	    File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	    BufferedImage originalImage = ImageIO.read(screenshot);

	    Font font = new Font("Arial", Font.BOLD, 17);
	    int padding = 10; // Padding around the text

	    // Calculate space for the message
	    BufferedImage tempImage = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
	    Graphics2D tempGraphics = tempImage.createGraphics();
	    tempGraphics.setFont(font);
	    FontMetrics metrics = tempGraphics.getFontMetrics();
	    int messageHeight = metrics.getHeight() + 2 * padding;
	    tempGraphics.dispose();
	    int borderWidth = 2; // Thickness of the border

	    // Split the ExpectedData into multiple lines, each having a maximum of 100 characters per line
	    String[] expectedDataLines =ExpectedData.split("\n");

	    // Calculate the total height of the image with all lines
	    int totalMessageHeight = messageHeight * expectedDataLines.length;

	    // Create a new image with extra space for the text, keeping the width of the original image
	    int newHeight = originalImage.getHeight() + totalMessageHeight;
	    BufferedImage newImage = new BufferedImage(originalImage.getWidth(), newHeight, BufferedImage.TYPE_INT_ARGB);

	    // Draw the new image
	    Graphics2D graphics = newImage.createGraphics();
	    graphics.setColor(Color.white); // Background for the message area
	    graphics.fillRect(0, originalImage.getHeight(), originalImage.getWidth(), totalMessageHeight); // Fill with white background for message area
	    graphics.drawImage(originalImage, 0, 0, null);

	    // Add the border around the message area
	    graphics.setColor(Color.gray); // Border color
	    graphics.setStroke(new BasicStroke(borderWidth)); // Set border thickness
	    graphics.drawRect(0, originalImage.getHeight(), originalImage.getWidth() - 1, totalMessageHeight - 1); // Draw the border

	    // Add the message
	    graphics.setFont(font);
	    graphics.setColor(Color.RED); // Text color

	    // Print the issue name and the lines of ExpectedData
	    int yPosition = originalImage.getHeight() + metrics.getAscent() + padding;
	    graphics.drawString(Issue_Name + " : " + expectedDataLines[0], padding, yPosition);
	    yPosition += messageHeight; // Move to the next line

	    // Loop through the split lines and print them
	    for (int i = 1; i < expectedDataLines.length; i++) {
	        graphics.drawString(expectedDataLines[i], padding, yPosition);
	        yPosition += messageHeight; // Move to the next line
	    }

	    graphics.dispose();

	    // Save the new image
	    File output = new File(fileLocation + FileName + ".png");
	    ImageIO.write(newImage, "png", output);

	    // Sending the test result to Listeners
	    ITestResult result = Reporter.getCurrentTestResult();
	    if (result == null) {
	        try {
	            throw new IllegalStateException(Issue_Name);
	        } catch (Exception e) {
	        }
	    }

	    Throwable throwable = new Throwable(result.getMethod().getMethodName() + ": " + Issue_Name + " due to " + ExpectedData);
	    Reporter.log(result.getMethod().getMethodName() + " failed due to: " + Issue_Name + " due to " + ExpectedData);
	    result.setStatus(ITestResult.FAILURE);
	    result.setThrowable(throwable);
	    result.setTestName((FileName + ".png"));
	}


	
	public void TakeScreenshotOnImage(String Issue_Name, String ExpectedData, String FolderName) throws IOException {
		
	    SimpleDateFormat formatter = new SimpleDateFormat("dd MM yyyy");
	    Date date = new Date();
	    String FileLocation=Issues_Module_Name(FolderName);

	    Issue_Name= Issue_Name.replace(":", "");
	    
	    String FileName = Issue_Name + formatter.format(date);
	    // Creating instance of File
	    File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	    BufferedImage originalImage = ImageIO.read(screenshot);

	    Font font = new Font("Arial", Font.BOLD, 17);
	    int padding = 10; // Padding around the text

	    // Calculate space for the message
	    BufferedImage tempImage = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
	    Graphics2D tempGraphics = tempImage.createGraphics();
	    tempGraphics.setFont(font);
	    FontMetrics metrics = tempGraphics.getFontMetrics();
	    int messageHeight = metrics.getHeight() + 2 * padding;
	    tempGraphics.dispose();
	    int borderWidth = 2; // Thickness of the border

	    // Split the ExpectedData into multiple lines
	    String[] expectedDataLines = ExpectedData.split("\n");

	    // Calculate the total height of the image with all lines
	    int totalMessageHeight = messageHeight * expectedDataLines.length;

	    // Create a new image with extra space for the text, keeping the width of the original image
	    int newHeight = originalImage.getHeight() + totalMessageHeight;
	    BufferedImage newImage = new BufferedImage(originalImage.getWidth(), newHeight, BufferedImage.TYPE_INT_ARGB);

	    // Draw the new image
	    Graphics2D graphics = newImage.createGraphics();
	    graphics.setColor(Color.white); // Background for the message area
	    graphics.fillRect(0, originalImage.getHeight(), originalImage.getWidth(), totalMessageHeight); // Fill with white background for message area
	    graphics.drawImage(originalImage, 0, 0, null);

	    // Add the border around the message area
	    graphics.setColor(Color.gray); // Border color
	    graphics.setStroke(new BasicStroke(borderWidth)); // Set border thickness
	    graphics.drawRect(0, originalImage.getHeight(), originalImage.getWidth() - 1, totalMessageHeight - 1); // Draw the border

	    // Add the message
	    graphics.setFont(font);
	    graphics.setColor(Color.RED); // Text color

	    // Print the issue name and the lines of ExpectedData
	    int yPosition = originalImage.getHeight() + metrics.getAscent() + padding;
	    graphics.drawString(Issue_Name + " : " + expectedDataLines[0], padding, yPosition);
	    yPosition += messageHeight; // Move to the next line

	    // Loop through the split lines and print them
	    for (int i = 1; i < expectedDataLines.length; i++) {
	        graphics.drawString(expectedDataLines[i], padding, yPosition);
	        yPosition += messageHeight; // Move to the next line
	    }

	    graphics.dispose();

	    // Save the new image	    
	    File output = new File(FileLocation + FileName + ".png");
	    ImageIO.write(newImage, "png", output);

	    // Sending the test result to Listeners
	    ITestResult result = Reporter.getCurrentTestResult();
	    if (result == null) {
	        try {
	            throw new IllegalStateException(Issue_Name);
	        } catch (Exception e) {
	        }
	    }

	    //Throwable throwable = new Throwable(result.getMethod().getMethodName() + ": " + Issue_Name + " due to " + ExpectedData);
	   // Reporter.log(result.getMethod().getMethodName() + " failed due to: " + Issue_Name + " Because " + ExpectedData);
	   // result.setStatus(ITestResult.FAILURE);
	   // result.setThrowable(throwable);
	    result.setTestName((FileName + ".png"));
	}


	public void makeRed(String locatorType,String locator) {

		int i = 1;
		if(locatorType.equalsIgnoreCase("id")) { i =1;}
		if(locatorType.contains("x")) { i =2;}
		if(locatorType.equalsIgnoreCase("linktext")) { i =3;}
		switch(i) {
		case 1:
			WebElement ele = driver.findElement(By.id(locator));
			JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
			jsExecutor.executeScript("arguments[0].setAttribute('style', 'border:2px solid red')", ele);
			break;
		case 2:
			WebElement ele1 = driver.findElement(By.xpath(locator));
			JavascriptExecutor jsExecutor1 = (JavascriptExecutor) driver;
			jsExecutor1.executeScript("arguments[0].setAttribute('style', 'border:2px solid red')", ele1);
			break;
		case 3:
			WebElement ele2 = driver.findElement(By.linkText(locator));
			JavascriptExecutor jsExecutor2 = (JavascriptExecutor) driver;
			jsExecutor2.executeScript("arguments[0].setAttribute('style', 'border:2px solid red')", ele2);
			break;
		}

	}
	public static void makeOrange(String locatorType,String locator) {

		int i = 1;
		if(locatorType.equalsIgnoreCase("id")) { i =1;}
		if(locatorType.equalsIgnoreCase("xpath")) { i =2;}
		if(locatorType.equalsIgnoreCase("linktext")) { i =3;}
		switch(i) {
		case 1:
			WebElement ele = driver.findElement(By.id(locator));
			JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
			jsExecutor.executeScript("arguments[0].setAttribute('style', 'border:2px solid orange')", ele);
			break;
		case 2:
			WebElement ele1 = driver.findElement(By.xpath(locator));
			JavascriptExecutor jsExecutor1 = (JavascriptExecutor) driver;
			jsExecutor1.executeScript("arguments[0].setAttribute('style', 'border:2px solid orange')", ele1);
			break;
		case 3:
			WebElement ele2 = driver.findElement(By.linkText(locator));
			JavascriptExecutor jsExecutor2 = (JavascriptExecutor) driver;
			jsExecutor2.executeScript("arguments[0].setAttribute('style', 'border:2px solid orange')", ele2);
			break;
		}
		

	}

	public static void makeYellow(String locatorType,String locator) {

		int i = 1;
		if(locatorType.equalsIgnoreCase("id")) { i =1;}
		if(locatorType.equalsIgnoreCase("xpath")) { i =2;}
		if(locatorType.equalsIgnoreCase("linktext")) { i =3;}
		switch(i) {
		case 1:
			WebElement ele = driver.findElement(By.id(locator));
			JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
			jsExecutor.executeScript("arguments[0].setAttribute('style', 'border:2px solid yellow')", ele);
			break;
		case 2:
			WebElement ele1 = driver.findElement(By.xpath(locator));
			JavascriptExecutor jsExecutor1 = (JavascriptExecutor) driver;
			jsExecutor1.executeScript("arguments[0].setAttribute('style', 'border:2px solid yellow')", ele1);
			break;
		case 3:
			WebElement ele2 = driver.findElement(By.linkText(locator));
			JavascriptExecutor jsExecutor2 = (JavascriptExecutor) driver;
			jsExecutor2.executeScript("arguments[0].setAttribute('style', 'border:2px solid yellow')", ele2);
			break;
		}

	}


	public void makeGreen(String locatorType,String locator) {

		int i = 1;
		if(locatorType.equalsIgnoreCase("id")) { i =1;}
		if(locatorType.contains("x")) { i =2;}
		if(locatorType.equalsIgnoreCase("linktext")) { i =3;}
		switch(i) {
		case 1:
			WebElement ele = driver.findElement(By.id(locator));
			JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
			jsExecutor.executeScript("arguments[0].setAttribute('style', 'border:2px solid green')", ele);
			break;
		case 2:
			WebElement ele1 = driver.findElement(By.xpath(locator));
			JavascriptExecutor jsExecutor1 = (JavascriptExecutor) driver;
			jsExecutor1.executeScript("arguments[0].setAttribute('style', 'border:2px solid green')", ele1);
			break;
		case 3:
			WebElement ele2 = driver.findElement(By.linkText(locator));
			JavascriptExecutor jsExecutor2 = (JavascriptExecutor) driver;
			jsExecutor2.executeScript("arguments[0].setAttribute('style', 'border:2px solid green')", ele2);
			break;
		}

	}


	public void idDropDownSelect(String id, String VisibleTextName) throws Exception {
		DriverSetup ds = new DriverSetup();
		ds.idWaitClickable(3, id);
		Select a = new Select(driver.findElement(By.id(id)));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
		a.selectByVisibleText(VisibleTextName);
	}

	public void idDropDownSelect(String id, int VisibleTextName) throws Exception {
		Select a = new Select(driver.findElement(By.id(id)));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
		a.selectByVisibleText(String.valueOf(VisibleTextName));
	}


	public void idDropDownSelectWithValue(String id, String Value) throws Exception {
		Select a = new Select(driver.findElement(By.id(id)));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
		a.selectByValue(Value);
	}

	public void idDropDownSelectWithIndex(String id, int Value) throws Exception {
		Select a = new Select(driver.findElement(By.id(id)));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
		a.selectByIndex(Value);
	}


	public void xDropDownSelect(String xpath, String VisibleTextName) throws Exception {

		Select a = new Select(driver.findElement(By.xpath(xpath)));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.xpath(xpath)));
		try {
			a.selectByVisibleText(VisibleTextName);
		} catch (Exception e) {
			a.selectByValue(VisibleTextName);
		}

		Thread.sleep(500);

	}

	public void xDropDownSelectByIndex(String xpath, int  indexValue) throws Exception {

		Select a = new Select(driver.findElement(By.xpath(xpath)));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.xpath(xpath)));
		try {
			a.selectByIndex(indexValue);
		} catch (Exception e) {
			a.selectByIndex(indexValue);
		}

		Thread.sleep(500);

	}

	public void idSelectDate(String id, Date date ) throws Exception {
		DriverSetup ds= new DriverSetup();
		int day=ds.getDay(date);
		int month=ds.getMonth(date);
		int year=ds.getYear(date);

		driver.findElement(By.id(id)).click();
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));

		//Selecting Year
		Select a = new Select(driver.findElement(By.xpath("//select[@class='ui-datepicker-year']")));
		try {
			a.selectByVisibleText(Integer.toString(year));
		} catch (Exception e) {
			a.selectByValue(Integer.toString(year));
		}
		Thread.sleep(250);

		// Selecting Month
		Select aa = new Select(driver.findElement(By.xpath("//select[@class='ui-datepicker-month']")));
		try {aa.selectByIndex(month-1);}
		catch (Exception e) {
			aa.selectByVisibleText(Integer.toString(month));
		}
		Thread.sleep(250);

		//Selecting day
		driver.findElement(By.xpath("//td[@data-handler='selectDay']/a[normalize-space()='"+day+"']")).click();
		Thread.sleep(250);

	}

	public void idSelectDate(String id, int day, String month, int year ) throws Exception {
		Thread.sleep(500);
		
		driver.findElement(By.id(id)).click();
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));

		//Selecting Year
		Select a = new Select(driver.findElement(By.xpath("//select[@class='ui-datepicker-year']")));
		try {
			a.selectByVisibleText(Integer.toString(year));
		} catch (Exception e) {
			a.selectByValue(Integer.toString(year));
		}
		Thread.sleep(250);

		// Selecting Month
		Select aa = new Select(driver.findElement(By.xpath("//select[@class='ui-datepicker-month']")));	
		try {
			aa.selectByVisibleText((month));
		} catch (Exception e) {
			month = month.substring(0, 3);
			aa.selectByVisibleText((month));
		}
		
		
		Thread.sleep(250);

		//Selecting day
		driver.findElement(By.xpath("//td[@data-handler='selectDay']/a[normalize-space()='"+day+"']")).click();
		Thread.sleep(250);

	}

	
	
	
	public void xSelectDate(String xPath, Date date ) throws Exception {
		DriverSetup ds= new DriverSetup();
		int day=ds.getDay(date);
		int month=ds.getMonth(date);
		int year=ds.getYear(date);

		driver.findElement(By.xpath(xPath)).click();
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.xpath(xPath)));

		//Selecting Year
		Select a = new Select(driver.findElement(By.xpath("//select[@class='ui-datepicker-year']")));
		try {
			a.selectByVisibleText(Integer.toString(year));
		} catch (Exception e) {
			a.selectByValue(Integer.toString(year));
		}
		Thread.sleep(200);

		// Selecting Month
		Select aa = new Select(driver.findElement(By.xpath("//select[@class='ui-datepicker-month']")));
		try {aa.selectByIndex(month-1);}
		catch (Exception e) {aa.selectByVisibleText(Integer.toString(month));}
		Thread.sleep(200);
		//Selecting day
		driver.findElement(By.xpath("//td[@data-handler='selectDay']/a[normalize-space()='"+day+"']")).click();

		Thread.sleep(200);

	}


	public  String DateToString(Date date) {
		DriverSetup ds= new DriverSetup();
		int day=ds.getDay(date);
		int month=ds.getMonth(date);
		int year=ds.getYear(date);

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
	
	public  String DateToString(LocalDate date) {
		int day=date.getDayOfMonth();
		int month=date.getMonthValue();
		int year=date.getYear();;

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

	public  Date StringToDate(String Stringdate) throws Exception {

		try {
			String datePattern = "dd-MM-yyyy";
			SimpleDateFormat dateFormat = new SimpleDateFormat(datePattern);
			Date date = dateFormat.parse(Stringdate);
			return date;
		} catch (Exception e) {
			String datePattern = "dd/MM/yyyy";
			SimpleDateFormat dateFormat = new SimpleDateFormat(datePattern);
			Date date = dateFormat.parse(Stringdate);
			return date;
		}


	}


	public String TimeToString(LocalDateTime time) {
		int Hour=time.getHour();
		int Minutes=time.getMinute();

		String timeDate= Hour+":"+Minutes;
		return timeDate;

	}
	
	public String TimeToString12HrFormat(LocalDateTime time) {
		int Hour=time.getHour();
		int Minutes=time.getMinute();
		
		if(Hour>12) {
			Hour = Hour-12;
		}

		String hour = null;
		String minute = null;
		
		if(Hour<10) {
			hour= "0"+Hour;
		}else {
			hour=String.valueOf(Hour);
		}
		
		if(Minutes<10) {
			minute= "0"+Minutes;
		}else {
			minute=String.valueOf(Minutes);
		}
		
		String timeDate= hour+":"+minute;
		return timeDate;

	}
	
	public String TimeToString12HrFormatWithAmPm(LocalDateTime time) {
		int Hour=time.getHour();
		int Minutes=time.getMinute();
		String AmPm ="AM";
		
		if(Hour>12) {
			Hour = Hour-12;
			AmPm ="PM";
		}

		String hour = null;
		String minute = null;
		
		if(Hour<10) {
			hour= "0"+Hour;
		}else {
			hour=String.valueOf(Hour);
		}
		
		if(Minutes<10) {
			minute= "0"+Minutes;
		}else {
			minute=String.valueOf(Minutes);
		}
		
		String timeDate= hour+":"+minute+" "+AmPm;
		return timeDate;

	}
	
	public double TimeToDecimalValue(LocalDateTime time) {
		
		int Hour=time.getHour();
		int Minutes=time.getMinute();

		String hour = String.valueOf(Hour);;
		String minute =null;
		
		if(Minutes<10) {
			minute= "0"+Minutes;
		}else {
			minute=String.valueOf(Minutes);
		}
		
		double duration=Double.valueOf(hour+"."+minute);
		
		return duration;
		
	}
	
 	public void EnableIdElement(String id) {
		  // Find the disabled element
        WebElement disabledElement = driver.findElement(By.id(id)); // Enable the element using JavaScript
        DriverSetup.makeOrange("id", id);
        JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
        jsExecutor.executeScript("arguments[0].removeAttribute('disabled');", disabledElement);        
	}
	


	public String idGetSelectedDropdownValue(String id) {

		DriverSetup.makeOrange("id", id);
		WebElement dropdown= driver.findElement(By.id(id));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", dropdown);
		try {
			JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
			jsExecutor.executeScript("arguments[0].removeAttribute('disabled');", dropdown);}
		catch (Exception e) {
			Select s= new Select(dropdown);
			return s.getFirstSelectedOption().getText();
		}
		Select s= new Select(dropdown);
		return s.getFirstSelectedOption().getText();


	}




	public String xGetDrpSelectedOption(String xpath) {

		DriverSetup.makeOrange("xpath", xpath);
		WebElement dropdown= driver.findElement(By.xpath(xpath));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", dropdown);
		try {
			JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
			jsExecutor.executeScript("arguments[0].removeAttribute('disabled');", dropdown);}
		catch (Exception e) {
			Select s= new Select(dropdown);
			return s.getFirstSelectedOption().getText();
		}
		Select s= new Select(dropdown);
		return s.getFirstSelectedOption().getText();


	}


	public void ESSLogOut() {

		driver.findElement(By.xpath("//img[@id='ctl00_user_image']")).click();
		driver.findElement(By.xpath("//a[@id='ctl00_btnSignOut']")).click();
		try {
			driver.switchTo().alert().accept();
			driver.switchTo().alert().accept();
		} catch (Exception e) {		}
	}

	public void AdminLogOut() {
		String id= "ctl00_lnklogout";
		
		DriverSetup.makeOrange("id", id);
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", driver.findElement(By.id(id)));
	
		
		try {
			driver.findElement(By.id(id)).click();
		} catch (Exception e) {
			driver.findElement(By.id("ctl00_LinkButton1")).click();
			driver.findElement(By.id(id)).click();
		}
	}


	public static String splitFromChar(String name,char value) {

		char[] name1=name.toCharArray();
		String c="";
		for(int a=0;a<name1.length;a++) {

			if(name1[a]==value) {
				for(int d=a;d<name1.length;d++){
					char e= name1[d];
					c=c+e;
				}
				break;
			}
		}
		System.out.println("value from given number is: "+c);
		return c;
	}


	public int getNumsFromStartingString(String name) {

		char[] name1 = name.toCharArray();
		String c = "";
		for (int i = 0; i < name.length(); i++) {
			if (Character.isDigit(name1[i])) {
				char d = name1[i];
				c = c + d;
			} else {
				break;
			}
		}
		//	System.out.println("The Number from Text is: "+c);
		return Integer.valueOf(c);
	}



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


	public int GetNumBeforeSpecialChar(String data) {

		String numericData = data.replaceAll("[^0-9]+.*", "").replaceAll("[^0-9]", "");
		int output=Integer.valueOf(numericData);

		return output;
	}





	@AfterClass
	public static void tearDown() {

		driver.quit();

	}

}
>>>>>>> e4eb1eb381f1529a4ae80be7f394e2c4f5a73425
