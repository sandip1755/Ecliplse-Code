package Masters_Creation;

import org.testng.annotations.Test;

import BaseSetup.DriverSetup;
import Colony_data.Colony_Module_Master_Creation_Data.Colony_master;
import Colony_data.Colony_Module_Master_Creation_Data.Login_Data;

public class Colony_Master_Creation {
	static String FolderName ="Colony_Master_Creation";
	static DriverSetup ds = new DriverSetup();
	
	@Test(priority = 1)
	public static void Admin_Login() throws Exception {
		
		ds.ImpWait(4);

		String URL = Login_Data.get_URL();
		String AdminLoginID = Login_Data.get_Admin_Login_ID();

		ds.getURL(URL);
		ds.idSendkeys("txtusename", AdminLoginID);
		ds.idSendkeys("txtpassword", "ultimatixh4m5#");
		ds.idClick("btnlogin");

		ds.idDropDownSelect("ctl00_ContentPlaceHolder1_left_Emp_Search", "Employee Code");

		
	}
	
	
	@Test(dependsOnMethods = "Admin_Login",priority = 1)
	public static void Colony_Master_Navigation() throws Exception {
		ds.ImpWait(4);
		ds.xClick("//span[normalize-space()='Masters']");
		ds.xClick("//span[normalize-space()='Job Master']");
		ds.xClick("//span[normalize-space()='Colony Master']");
		
	}

	
	public static void Colony_Master_Creating() throws Exception {
		ds.ImpWait(5);
		
		ds.idClick("ctl00_ContentPlaceHolder2_btnShowAll");
		Thread.sleep(2000);
		
		int Colony_ID_No=0,	Colony_Code_No=0,Colony_Name_No=0,CreatedAt_No=0;
		
		int Total_Headers = ds.xTotalRecords("//table[@id='tblrp']//th");
		
		for(int i = 1; i<=Total_Headers;i++) {
			String HeaderName = ds.XpGetText("//table[@id='tblrp']//th["+i+"]");
			if(HeaderName.equalsIgnoreCase("Colony ID")) {
				Colony_ID_No=i;
			}
			else if(HeaderName.equalsIgnoreCase("Colony Code")) {
				Colony_Code_No=i;
			}
			else if(HeaderName.equalsIgnoreCase("Colony Name")) {
				Colony_Name_No=i;
			}
			else if(HeaderName.equalsIgnoreCase("CreatedAt")) {
				CreatedAt_No=i;
			}
			
		}
		
		String BaseXpath = "//table[@id='tblrp']/tbody/tr";
		
		int Total_Records = ds.xTotalRecords(BaseXpath)-1;
		
		for(int i =1;i<=Total_Records;i++) {

			String Colony_ID = ds.XpGetText(BaseXpath+"["+i+"]//td["+Colony_ID_No+"]");
			String Colony_Code = ds.XpGetText(BaseXpath+"["+i+"]//td["+Colony_Code_No+"]");
			String Colony_Name = ds.XpGetText(BaseXpath+"["+i+"]//td["+Colony_Name_No+"]");
			String CreatedAt = ds.XpGetText(BaseXpath+"["+i+"]//td["+CreatedAt_No+"]");

			Colony_master.put_Colony_Master_Existing_Records(i);
			Colony_master.put_Colony_Master_ID(i, Colony_ID);
			Colony_master.put_Colony_Master_Code(i, Colony_Code);
			Colony_master.put_Colony_Master_Name(i, Colony_Name);
			Colony_master.put_Colony_Master_Creation_date(i, CreatedAt);
			Colony_master.put_Colony_Master_Creation_Status(i, "Old");
			
		}
		
		// Creating the New Colony Records 
		
		int total_New_Colony_Records = Colony_master.get_Colony_Master_Creating_Records();
		for(int i=1;i<=total_New_Colony_Records;i++) {	
			ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");
			
			String NameXpath = "ctl00_ContentPlaceHolder2_txtColony";
			String CodeXpath = "ctl00_ContentPlaceHolder2_txtCode";
			
			// Mandatory Fields Validation
			if(i==1) {
				ds.idClick("ctl00_ContentPlaceHolder2_btn_Add");

				boolean validator1 = ds.idDisplayed("ctl00_ContentPlaceHolder2_RequiredFieldValidator1");
				boolean validator2 = ds.idDisplayed("ctl00_ContentPlaceHolder2_RequiredFieldValidator2");

				if(validator1 &&validator2 ==false) {
					ds.TakeScreenshotOnImage("Validation for the Blank save is Not working in Colony Master ","",FolderName);
				}

				ds.idSendkeys(NameXpath, "Clear Validation Name");
				ds.idSendkeys(CodeXpath, "Clear Validation Code");
				
				// Clear Button validation
			}
						
			String ColonyName = Colony_master.get_Colony_Master_Name(i);
			String ColonyCode = Colony_master.get_Colony_Master_Code(i);
			
			ds.idSendkeys(NameXpath, ColonyName);
			ds.idSendkeys(CodeXpath, ColonyCode);
		
			ds.idClick("ctl00_ContentPlaceHolder2_btn_Add");
			
			ds.
		
		
		}
		
	}
	
}
