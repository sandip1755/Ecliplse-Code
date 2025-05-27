package Masters_Creation;

import org.testng.annotations.Test;

import BaseSetup.DriverSetup;
import Colony_data.Colony_Module_Master_Creation_Data;
import Colony_data.Colony_Module_Master_Creation_Data.All_Employee_Details;
import Colony_data.Colony_Module_Master_Creation_Data.Login_Data;

public class Employee_Data_Gethering {
	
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

		ds.idDropDownSelectByText("ctl00_ContentPlaceHolder1_left_Emp_Search", "Employee Code");

		
	}
	
	@Test(dependsOnMethods = "Admin_Login")
	public static void Employee_Master_Details_Gethering() throws Exception {
		ds.ImpWait(4);
		ds.xClick("//span[normalize-space()='Employee']");
		ds.xClick("//span[normalize-space()='Employee Master']");

		try {
			ds.idClick("ctl00_ContentPlaceHolder2_btnShowAll");
		} catch (Exception e) {		}
		
		Thread.sleep(4000);
		
		All_Employee_Details.Delete_Emp_Details();		
		
		for(int i=1;i<=ds.xTotalRecords("//table[@id='tblrp']/tbody/tr")-1;i++) {

			String EmpId=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+(i+1)+"]/td[3]/a");
			String EmpName=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+(i+1)+"]/td[4]/a");
			
			All_Employee_Details.put_Emp_Id(i, EmpId);
			All_Employee_Details.put_Emp_Name(i, EmpName);
					
		}		
	
		ds.AdminLogOut();
		
	}
	
	
	
	
}
