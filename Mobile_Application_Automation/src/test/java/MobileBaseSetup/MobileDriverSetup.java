package MobileBaseSetup;




import java.io.File;
import java.net.URI;
import java.time.Duration;

import org.testng.annotations.AfterTest;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class MobileDriverSetup {

	public AndroidDriver AndroidDriver;
	public AppiumDriverLocalService Apservice;
	public UiAutomator2Options uioptions;



	public  void MobileDriver() throws Exception {

		String TestingAppLocation=System.getProperty("user.dir")+"\\Testing Required Data\\Testing Application\\Flutter Testing Apk.apk";


		//Automating the appium server
		Apservice=new AppiumServiceBuilder().withAppiumJS(new File("C:\\Users\\Heli\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js"))
				.withIPAddress("127.0.0.1").usingPort(4723).withTimeout(Duration.ofSeconds(60)).build();

		//Starting the appium service
		try {
			Apservice.stop();
		} catch (Exception e) {
			// TODO: handle exception
		}

		Apservice.start();

		//Creating Mobile Capabilities
		uioptions=new UiAutomator2Options();

		uioptions.setDeviceName("193992f9");


		uioptions.setApp(TestingAppLocation);//Apk file locaton in this computer
		uioptions.autoGrantPermissions();
		Thread.sleep(10000);
		uioptions.setCapability("autoGrantPermissions", true);


		//creating a driver for Android
		//AndroidDriver =new AndroidDriver(new URL("http://127.0.0.1:4723"), uioptions);
		AndroidDriver =new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), uioptions);
		//Driver start configure with server and uiAutomator

		System.out.println("Driver Started");
		Apservice.stop();
		Thread.sleep(5000); // stop the operation for 5 seconds



		}


			//It will stop the driver and Appiun server after all executon of test cases
@AfterTest
public void teardown()
	{
		AndroidDriver.quit();
		Apservice.stop();
	}

}


