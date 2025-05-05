<<<<<<< HEAD
package Admin_Side;

import java.util.Date;

import org.apache.poi.ss.usermodel.Sheet;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import BaseSetup.DriverSetup;
import CommonClasses.ProductionExcelFIleHandler;
import CommonClasses.Sanction_Applicant_Details;

public class Masters_Data_Creation {
	
	public static DriverSetup ds = new DriverSetup();
	public static ProductionExcelFIleHandler ex = new ProductionExcelFIleHandler();

	@BeforeClass
	public static void All_Files_Open() throws Exception {
		ex.ProductionAdminFileOpen();
	}
	
	@AfterClass
	public static void All_Files_close() throws Exception {
		ex.ProductionAdminFileClose();
	}

	@Test(priority = 1)
	public static void Admin_Login() throws Exception {
		ds.ImpWait(5);
		String URL = Sanction_Applicant_Details.get_URL();
		String AdminLoginID = Sanction_Applicant_Details.get_Admin_Login_ID();

		ds.getURL(URL);
		ds.idSendkeys("txtusename", AdminLoginID);
		ds.idSendkeys("txtpassword", "ultimatixh4m5#");
		ds.idClick("btnlogin");

		ds.idDropDownSelect("ctl00_ContentPlaceHolder1_left_Emp_Search", "Employee Code");
	}
	
	@Test(priority = 1, dependsOnMethods = "Admin_Login")
	public static void Side_Allowance_Master_Creation() throws Exception {	
		ds.ImpWait(5);	
		Sheet Side_Allowance_Master = ex.ProductionAdminGetSheet("Side_Allowance_Master");	

		ds.xClick("//span[normalize-space()='Masters']");
		ds.xClick("//span[normalize-space()='Job Master']");
		ds.xClick("//span[normalize-space()='Side Allowance Master']");
		
		int total_Creation_Side_Allowance_Masters =(int)Side_Allowance_Master.getRow(1).getCell(1).getNumericCellValue();
		int total_Existing_Side_Allowance_Masters =(int)Side_Allowance_Master.getRow(1).getCell(11).getNumericCellValue();
		
		// Masters Duplicate Comparison
		
		for(int i =1; i<=total_Creation_Side_Allowance_Masters;i++) {
			
			boolean Create_Side_Allowance_Master = true;
			
			int row = i+2;
			
			String New_Count			= Side_Allowance_Master.getRow(row).getCell(0).getStringCellValue();
			double New_NoOfSpindle		= Side_Allowance_Master.getRow(row).getCell(1).getNumericCellValue();
			double New_Sides			= Side_Allowance_Master.getRow(row).getCell(2).getNumericCellValue();
			double New_Amount			= Side_Allowance_Master.getRow(row).getCell(3).getNumericCellValue();
			String New_BusinessSegment	= Side_Allowance_Master.getRow(row).getCell(4).getStringCellValue();	
			String New_Department		= Side_Allowance_Master.getRow(row).getCell(5).getStringCellValue();	
			Date New_EffectiveDate		= Side_Allowance_Master.getRow(row).getCell(6).getDateCellValue();
			String New_Active			= Side_Allowance_Master.getRow(row).getCell(7).getStringCellValue();

			for(int j =1; j<=total_Existing_Side_Allowance_Masters;j++) {
				int Row =j+2;
				
				String Existing_Count			= Side_Allowance_Master.getRow(Row).getCell(10).getStringCellValue();
				double Existing_NoOfSpindle		= Side_Allowance_Master.getRow(Row).getCell(11).getNumericCellValue();
				double Existing_Sides			= Side_Allowance_Master.getRow(Row).getCell(12).getNumericCellValue();
				double Existing_Amount			= Side_Allowance_Master.getRow(Row).getCell(13).getNumericCellValue();
				String Existing_BusinessSegment	= Side_Allowance_Master.getRow(Row).getCell(14).getStringCellValue();	
				String Existing_Department		= Side_Allowance_Master.getRow(Row).getCell(15).getStringCellValue();	
				String Existing_EffectiveDate	= Side_Allowance_Master.getRow(Row).getCell(16).getStringCellValue();
				String Existing_Active			= Side_Allowance_Master.getRow(Row).getCell(17).getStringCellValue();

				if(New_Count.equalsIgnoreCase(Existing_Count) && New_NoOfSpindle==(Existing_NoOfSpindle) && New_Sides==(Existing_Sides) && New_Amount==(Existing_Amount) && New_BusinessSegment.equalsIgnoreCase(Existing_BusinessSegment) && New_Department.equalsIgnoreCase(Existing_Department) && New_Active.equalsIgnoreCase(Existing_Active) && (Existing_EffectiveDate.equalsIgnoreCase(ds.DateToString(New_EffectiveDate) ))) {
					
					Create_Side_Allowance_Master = false;
					break;
				}else {
					Create_Side_Allowance_Master = true;
				}
			}
			
			if(Create_Side_Allowance_Master == true) {
				ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");
				
				ds.idSendkeys("ctl00_ContentPlaceHolder2_txtSideAllCount",New_Count );
				ds.idSendkeys("ctl00_ContentPlaceHolder2_txtSpindle", New_NoOfSpindle);
				ds.idSendkeys("ctl00_ContentPlaceHolder2_txtsides", New_Sides);
				ds.idSendkeys("ctl00_ContentPlaceHolder2_txtAmt", New_Amount);
				ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlVertical",New_BusinessSegment );
				ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlDepat", New_Department);
				ds.idSelectDate("ctl00_ContentPlaceHolder2_txtEffectiveDate", New_EffectiveDate);
				
				boolean Selected = ds.idSeleced("ctl00_ContentPlaceHolder2_chkIsactive");
				
				if((New_Active.equalsIgnoreCase("Active") && Selected ==false) || (New_Active.equalsIgnoreCase("InActive") && Selected ==true) ) {
					ds.idClick("ctl00_ContentPlaceHolder2_chkIsactive");
				}
				
				ds.idClick("ctl00_ContentPlaceHolder2_btnAdd");
				
				String Message = ds.XpGetText("//h2[@id='swal2-title']");				
				ds.xClick("//button[normalize-space()='OK']");
				
				if(Message.contains("already exists")) {
					ds.idClick("ctl00_ContentPlaceHolder2_lnkback");
				}
			}			
		}
		
		Masters_Data_Gethering.Existing_Side_Allowance_Master_Details();
		
		
		
		
		
	}

	@AfterClass
	public static void AdminLogout() {
		ds.AdminLogOut();
	}
	
}
=======
package Admin_Side;

import java.util.Date;

import org.apache.poi.ss.usermodel.Sheet;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import BaseSetup.DriverSetup;
import CommonClasses.ProductionExcelFIleHandler;
import CommonClasses.Sanction_Applicant_Details;

public class Masters_Data_Creation {
	
	public static DriverSetup ds = new DriverSetup();
	public static ProductionExcelFIleHandler ex = new ProductionExcelFIleHandler();

	@BeforeClass
	public static void All_Files_Open() throws Exception {
		ex.ProductionAdminFileOpen();
	}
	
	@AfterClass
	public static void All_Files_close() throws Exception {
		ex.ProductionAdminFileClose();
	}

	@Test(priority = 1)
	public static void Admin_Login() throws Exception {
		ds.ImpWait(5);
		String URL = Sanction_Applicant_Details.get_URL();
		String AdminLoginID = Sanction_Applicant_Details.get_Admin_Login_ID();

		ds.getURL(URL);
		ds.idSendkeys("txtusename", AdminLoginID);
		ds.idSendkeys("txtpassword", "ultimatixh4m5#");
		ds.idClick("btnlogin");

		ds.idDropDownSelect("ctl00_ContentPlaceHolder1_left_Emp_Search", "Employee Code");
	}
	
	@Test(priority = 1, dependsOnMethods = "Admin_Login")
	public static void Side_Allowance_Master_Creation() throws Exception {	
		ds.ImpWait(5);	
		Sheet Side_Allowance_Master = ex.ProductionAdminGetSheet("Side_Allowance_Master");	

		ds.xClick("//span[normalize-space()='Masters']");
		ds.xClick("//span[normalize-space()='Job Master']");
		ds.xClick("//span[normalize-space()='Side Allowance Master']");
		
		int total_Creation_Side_Allowance_Masters =(int)Side_Allowance_Master.getRow(1).getCell(1).getNumericCellValue();
		int total_Existing_Side_Allowance_Masters =(int)Side_Allowance_Master.getRow(1).getCell(11).getNumericCellValue();
		
		// Masters Duplicate Comparison
		
		for(int i =1; i<=total_Creation_Side_Allowance_Masters;i++) {
			
			boolean Create_Side_Allowance_Master = true;
			
			int row = i+2;
			
			String New_Count			= Side_Allowance_Master.getRow(row).getCell(0).getStringCellValue();
			double New_NoOfSpindle		= Side_Allowance_Master.getRow(row).getCell(1).getNumericCellValue();
			double New_Sides			= Side_Allowance_Master.getRow(row).getCell(2).getNumericCellValue();
			double New_Amount			= Side_Allowance_Master.getRow(row).getCell(3).getNumericCellValue();
			String New_BusinessSegment	= Side_Allowance_Master.getRow(row).getCell(4).getStringCellValue();	
			String New_Department		= Side_Allowance_Master.getRow(row).getCell(5).getStringCellValue();	
			Date New_EffectiveDate		= Side_Allowance_Master.getRow(row).getCell(6).getDateCellValue();
			String New_Active			= Side_Allowance_Master.getRow(row).getCell(7).getStringCellValue();

			for(int j =1; j<=total_Existing_Side_Allowance_Masters;j++) {
				int Row =j+2;
				
				String Existing_Count			= Side_Allowance_Master.getRow(Row).getCell(10).getStringCellValue();
				double Existing_NoOfSpindle		= Side_Allowance_Master.getRow(Row).getCell(11).getNumericCellValue();
				double Existing_Sides			= Side_Allowance_Master.getRow(Row).getCell(12).getNumericCellValue();
				double Existing_Amount			= Side_Allowance_Master.getRow(Row).getCell(13).getNumericCellValue();
				String Existing_BusinessSegment	= Side_Allowance_Master.getRow(Row).getCell(14).getStringCellValue();	
				String Existing_Department		= Side_Allowance_Master.getRow(Row).getCell(15).getStringCellValue();	
				String Existing_EffectiveDate	= Side_Allowance_Master.getRow(Row).getCell(16).getStringCellValue();
				String Existing_Active			= Side_Allowance_Master.getRow(Row).getCell(17).getStringCellValue();

				if(New_Count.equalsIgnoreCase(Existing_Count) && New_NoOfSpindle==(Existing_NoOfSpindle) && New_Sides==(Existing_Sides) && New_Amount==(Existing_Amount) && New_BusinessSegment.equalsIgnoreCase(Existing_BusinessSegment) && New_Department.equalsIgnoreCase(Existing_Department) && New_Active.equalsIgnoreCase(Existing_Active) && (Existing_EffectiveDate.equalsIgnoreCase(ds.DateToString(New_EffectiveDate) ))) {
					
					Create_Side_Allowance_Master = false;
					break;
				}else {
					Create_Side_Allowance_Master = true;
				}
			}
			
			if(Create_Side_Allowance_Master == true) {
				ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");
				
				ds.idSendkeys("ctl00_ContentPlaceHolder2_txtSideAllCount",New_Count );
				ds.idSendkeys("ctl00_ContentPlaceHolder2_txtSpindle", New_NoOfSpindle);
				ds.idSendkeys("ctl00_ContentPlaceHolder2_txtsides", New_Sides);
				ds.idSendkeys("ctl00_ContentPlaceHolder2_txtAmt", New_Amount);
				ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlVertical",New_BusinessSegment );
				ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlDepat", New_Department);
				ds.idSelectDate("ctl00_ContentPlaceHolder2_txtEffectiveDate", New_EffectiveDate);
				
				boolean Selected = ds.idSeleced("ctl00_ContentPlaceHolder2_chkIsactive");
				
				if((New_Active.equalsIgnoreCase("Active") && Selected ==false) || (New_Active.equalsIgnoreCase("InActive") && Selected ==true) ) {
					ds.idClick("ctl00_ContentPlaceHolder2_chkIsactive");
				}
				
				ds.idClick("ctl00_ContentPlaceHolder2_btnAdd");
				
				String Message = ds.XpGetText("//h2[@id='swal2-title']");				
				ds.xClick("//button[normalize-space()='OK']");
				
				if(Message.contains("already exists")) {
					ds.idClick("ctl00_ContentPlaceHolder2_lnkback");
				}
			}			
		}
		
		Masters_Data_Gethering.Existing_Side_Allowance_Master_Details();
		
		
		
		
		
	}

	@AfterClass
	public static void AdminLogout() {
		ds.AdminLogOut();
	}
	
}
>>>>>>> e4eb1eb381f1529a4ae80be7f394e2c4f5a73425
