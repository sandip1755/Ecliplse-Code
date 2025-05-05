package Base_Setup_Web;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginSetup extends DriverSetup{


	public String UserName="0006@less";
	public String Password="admin";
	public static String URL="http://192.168.1.200:1123";

	public void UserLogin() {


		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(URL);
		driver.manage().window().maximize();
		driver.findElement(By.id("txtusename")).sendKeys(UserName);
		driver.findElement(By.id("txtpassword")).sendKeys(Password);
		driver.findElement(By.id("btnlogin")).click();

		try {
			String loginAlert = driver.switchTo().alert().getText();
			System.out.print("######### Alert Fount :");
			System.err.println(loginAlert);
			driver.switchTo().alert().accept();
		}
		catch (Exception e) {
			System.err.println("No Alert Found");
		}

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//a[@role='button']"))));
		int i =1;


		if (i==1) {
			System.out.println("################ Login Successful ##########");
		} else {System.err.println("################ Login Faild ##########");}


	}
	public void Logout() throws Exception {
		DriverSetup cl = new DriverSetup();
		cl.idClick("ctl00_user_image");

		{
			WebElement dropdown = driver.findElement(By.id("ctl00_user_image"));
			dropdown.findElement(By.xpath("//a[@id='ctl00_btnSignOut']")).click();
			try {driver.switchTo().alert().accept();}
			catch(Exception e) {System.out.println(e);}

		}



	}



}
