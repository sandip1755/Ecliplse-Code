package Mobile_Modules;

import org.apache.poi.ss.usermodel.Sheet;
import org.testng.annotations.Test;

import Base_Configuration_Mobile.Android_Driver;
import Base_Configuration_Mobile.MobileExcelFIleHandler;
public class Mobile_Clocking_Testing {


	@Test
	public static void Clocking() throws Exception {
		Android_Driver ad= new Android_Driver();

		MobileExcelFIleHandler ex= new MobileExcelFIleHandler();
		ex.MobileApplicationFileOpen();
		Sheet Mobile_User_Details = ex.MobileApplicationGetSheet("Mobile_User_Details");
		Sheet Clocking = ex.MobileApplicationGetSheet("Clocking");

		String Server=Mobile_User_Details.getRow(0).getCell(1).getStringCellValue();
		String LoginID=Mobile_User_Details.getRow(1).getCell(1).getStringCellValue();
		boolean rememberMe=Mobile_User_Details.getRow(2).getCell(1).getBooleanCellValue();
		String ClockingType=Clocking.getRow(5).getCell(1).getStringCellValue();

		boolean Login = ad.Mobile_User_Login(Server, LoginID, rememberMe);

		ad.ImpWait(10);

		if(Login) {
			ad.xpathClick("//android.widget.ScrollView/following-sibling::android.widget.ImageView[1]");
			ad.AccessClick("Clocking");
			ad.AccessClick("Select Clocking Type");
			ad.AccessClick(ClockingType);
			ad.xpathSendKeys("//android.widget.Button[@content-desc='"+ClockingType+"']/ancestor::android.widget.Button[1]/following-sibling::android.widget.ImageView[1]", "Clocking Through Appium ");

			String CurrentClockingLocation=ad.xpathGetAttribute("//android.widget.Button[1]/following-sibling::android.view.View[1]","content-desc");
			String LastClockingDate=ad.xpathGetAttribute("//android.widget.Button[1]/following-sibling::android.view.View[3]","content-desc");
			String LastClockingTime=ad.xpathGetAttribute("//android.widget.Button[1]/following-sibling::android.view.View[4]","content-desc");
			String LastClockingAddress=ad.xpathGetAttribute("//android.widget.Button[1]/following-sibling::android.view.View[5]","content-desc");

			Clocking.getRow(6).createCell(1).setCellValue(CurrentClockingLocation);
			Clocking.getRow(7).createCell(1).setCellValue(LastClockingDate);
			Clocking.getRow(8).createCell(1).setCellValue(LastClockingTime);
			Clocking.getRow(9).createCell(1).setCellValue(LastClockingAddress);

			//System.out.println("ClockingLocation: "+CurrentClockingLocation);

			try {
				ad.AccessClick("Check In");
			} catch (Exception e) {
				ad.AccessClick("Check Out");
			}
			try {
				ad.xpathClick("//android.widget.Button/following-sibling::android.view.View[2]");
				ad.AccessClick("Confirm");
			} catch (Exception e) {
				System.out.println("Camera was not enabled for Clocking");
			}

			ad.xpathClick("//android.view.View[1]/android.widget.ImageView[1]");

			// Dash Board side Clocking data validation
			String dbLastClockingDate=ad.xpathGetAttribute("//android.view.View[@content-desc='Last Clocking']/following-sibling::android.view.View[1]","content-desc");
			String dbLastClockingTime=ad.xpathGetAttribute("//android.view.View[@content-desc='Last Clocking']/following-sibling::android.view.View[3]","content-desc");
			String dbLastClockingAddress=ad.xpathGetAttribute("//android.view.View[@content-desc='Last Clocking']/following-sibling::android.view.View[4]","content-desc");

			// LastClocking Time Validation
			{
				int hour=Integer.valueOf(LastClockingTime.split(":")[0]);if(hour>12) {hour=hour-12;}
				int min=Integer.valueOf(LastClockingTime.split(":")[1]);
				int year=Integer.valueOf(LastClockingDate.split("-")[0]);
				int day=Integer.valueOf(LastClockingDate.split("-")[2]);
				//int month=(int)Integer.valueOf(LastClockingDate.split("-")[1]);

				int DBhour=Integer.valueOf(dbLastClockingTime.split(":")[0]);
				int DBmin=Integer.valueOf(dbLastClockingTime.split(":")[1].split(" ")[0]);
				int DByear=Integer.valueOf(dbLastClockingDate.split(",")[2].trim());
				int DBday=Integer.valueOf(dbLastClockingDate.split(",")[1].split(" ")[2]);
				//int DBmonth=(int)Integer.valueOf(LastClockingDate.split(",")[2]);

				if(!(hour==DBhour) ||!(min==DBmin) ||!(year==DByear) ||!(day==DBday)) {
					ad.TakeScreenShotOnImage("Clocking Info Not matching ");
					System.out.println("Expected: ");
					System.out.println("hour "+hour);
					System.out.println("min "+min);
					System.out.println("year "+year);
					System.out.println("day "+day);
					System.out.println("Actual: ");
					System.out.println("DBhour "+DBhour);
					System.out.println("DBmin "+DBmin);
					System.out.println("DByear "+DByear);
					System.out.println("DBday "+DBday);
				}

				if(!LastClockingAddress.equalsIgnoreCase(dbLastClockingAddress)) {
					ad.TakeScreenShotOnImage("Clocking Address Info Not matching ");
					System.out.println(LastClockingAddress);
					System.out.println(dbLastClockingAddress);
				}
			}

		ex.MobileApplicationFileWrite();

		}
	}

}
