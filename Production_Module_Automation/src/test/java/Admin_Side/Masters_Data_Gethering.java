<<<<<<< HEAD
package Admin_Side;

import java.util.Date;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import BaseSetup.DriverSetup;
import CommonClasses.ProductionExcelFIleHandler;

public class Masters_Data_Gethering {

	public static DriverSetup ds = new DriverSetup();
	public static ProductionExcelFIleHandler ex = new ProductionExcelFIleHandler();

	@BeforeClass
	public static void All_Files_Open() throws Exception {
		ex.ProductionAdminFileOpen();
		ex.SanctionApplicationFileOpen();
	}
	
	@AfterClass
	public static void All_Files_close() throws Exception {
		ex.ProductionAdminFileClose();
		ex.SanctionApplicationFileClose();
	}

	@Test(priority = 1)
	public static void Admin_Login() throws Exception {
		ds.ImpWait(5);
		Sheet Admin_Data = ex.ProductionAdminGetSheet("Admin_Data");		
		String URL = Admin_Data.getRow(0).getCell(1).getStringCellValue();
		String AdminLoginID = Admin_Data.getRow(1).getCell(1).getStringCellValue();

		ds.getURL(URL);
		ds.idSendkeys("txtusename", AdminLoginID);
		ds.idSendkeys("txtpassword", "ultimatixh4m5#");
		ds.idClick("btnlogin");

		ds.idDropDownSelect("ctl00_ContentPlaceHolder1_left_Emp_Search", "Employee Code");

	}

	@Test(priority = 1, dependsOnMethods = "Admin_Login")
	public static void Admin_Department_Data_Gathering() throws Exception {
		ds.ImpWait(5);
		Sheet Department_Shift_Buss_Segments = ex.ProductionAdminGetSheet("Department_Shift_Buss_Segments");
		Sheet Sanc_Depart_Shift_Buss_Segments = ex.SanctionApplicationGetSheet("Sanc_Depart_Shift_Buss_Segments");
		
		ds.xClick("//span[normalize-space()='Masters']");
		ds.xClick("//span[normalize-space()='Job Master']");
		ds.xClick("//span[normalize-space()='Department Master']");
		
		try {
			ds.idClick("ctl00_ContentPlaceHolder2_btnShowAll");
			Thread.sleep(5000);
		} catch (Exception e) {
		}
		
		String BaseXpath = "//table[@id='tblrp']/tbody/tr";
		
		ds.XpWaitClicable(15, (BaseXpath+"[1]/td[2]/a"));
		int total_Departments = 0;
		try {
			total_Departments =Integer.valueOf(ds.XpGetText("//span[@class='selected-item-counter']").split(" ")[0]);
		} catch (Exception e) {
			total_Departments = ds.xTotalRecords(BaseXpath)-1;
		}
		
		
		
		for(int a =1;a <= total_Departments;a++) {			
			String Department_Name = ds.XpGetText(BaseXpath+"["+a+"]/td[2]/a");
			String Department_Status = ds.XpGetText(BaseXpath+"["+a+"]/td[5]/span");

			int row = a+1;
			Department_Shift_Buss_Segments.createRow(row);			
			Department_Shift_Buss_Segments.getRow(row).createCell(0).setCellValue(Department_Name);
			Department_Shift_Buss_Segments.getRow(row).createCell(1).setCellValue(Department_Status);			
			Department_Shift_Buss_Segments.getRow(0).createCell(1).setCellValue(total_Departments);	
			
			Sanc_Depart_Shift_Buss_Segments.createRow(row);
			Sanc_Depart_Shift_Buss_Segments.getRow(row).createCell(0).setCellValue(Department_Name);
			Sanc_Depart_Shift_Buss_Segments.getRow(row).createCell(1).setCellValue(Department_Status);			
			Sanc_Depart_Shift_Buss_Segments.getRow(0).createCell(1).setCellValue(total_Departments);	
		}		
		
		ex.ProductionAdminFileWrite();
		ex.SanctionApplicationFileWrite();
		
	}

	@Test(priority = 2, dependsOnMethods = "Admin_Login")
	public static void Admin_Shift_Data_Gathering() throws Exception {
		ds.ImpWait(5);
		Sheet Department_Shift_Buss_Segments = ex.ProductionAdminGetSheet("Department_Shift_Buss_Segments");
		Sheet Sanc_Depart_Shift_Buss_Segments = ex.SanctionApplicationGetSheet("Sanc_Depart_Shift_Buss_Segments");
		
		ds.xClick("//span[normalize-space()='Masters']");
		ds.xClick("//span[normalize-space()='Job Master']");
		ds.xClick("//span[normalize-space()='Shift Master']");
		
		try {
			ds.idClick("ctl00_ContentPlaceHolder2_Button1");
			Thread.sleep(3000);
		} catch (Exception e) {
		}
		
		String BaseXpath = "//table[@id='tblrp']/tbody/tr";
		ds.XpWaitClicable(15, (BaseXpath+"[1]/td[3]/a"));		
		
		int total_Shifts = ds.xTotalRecords(BaseXpath)-1;
		Department_Shift_Buss_Segments.getRow(0).createCell(7).setCellValue(total_Shifts);	
		Sanc_Depart_Shift_Buss_Segments.getRow(0).createCell(7).setCellValue(total_Shifts);	
		
		for(int a =1;a <= total_Shifts;a++) {			
			String Shift_Name = ds.XpGetText(BaseXpath+"["+a+"]/td[3]/a");
			String Shift_Start_Time = ds.XpGetText(BaseXpath+"["+a+"]/td[4]");
			String Shift_End_Time = ds.XpGetText(BaseXpath+"["+a+"]/td[5]");
			String Shift_Duration = ds.XpGetText(BaseXpath+"["+a+"]/td[6]");
			String Shift_Status = ds.XpGetText(BaseXpath+"["+a+"]/td[12]/span");
			
			int row = a+1;
			
			try {
				Department_Shift_Buss_Segments.getRow(row).createCell(6).setCellValue(Shift_Name);
				Department_Shift_Buss_Segments.getRow(row).createCell(7).setCellValue(Shift_Status);
				Department_Shift_Buss_Segments.getRow(row).createCell(8).setCellValue(Shift_Start_Time);
				Department_Shift_Buss_Segments.getRow(row).createCell(9).setCellValue(Shift_End_Time);
				Department_Shift_Buss_Segments.getRow(row).createCell(10).setCellValue(Shift_Duration);
				
				
				Sanc_Depart_Shift_Buss_Segments.getRow(row).createCell(6).setCellValue(Shift_Name);
				Sanc_Depart_Shift_Buss_Segments.getRow(row).createCell(7).setCellValue(Shift_Status);
				Sanc_Depart_Shift_Buss_Segments.getRow(row).createCell(8).setCellValue(Shift_Start_Time);
				Sanc_Depart_Shift_Buss_Segments.getRow(row).createCell(9).setCellValue(Shift_End_Time);
				Sanc_Depart_Shift_Buss_Segments.getRow(row).createCell(10).setCellValue(Shift_Duration);
			} catch (Exception e) {
				Department_Shift_Buss_Segments.createRow(row);			
				Department_Shift_Buss_Segments.getRow(row).createCell(6).setCellValue(Shift_Name);
				Department_Shift_Buss_Segments.getRow(row).createCell(7).setCellValue(Shift_Status);
				Department_Shift_Buss_Segments.getRow(row).createCell(8).setCellValue(Shift_Start_Time);
				Department_Shift_Buss_Segments.getRow(row).createCell(9).setCellValue(Shift_End_Time);
				Department_Shift_Buss_Segments.getRow(row).createCell(10).setCellValue(Shift_Duration);
				
				Sanc_Depart_Shift_Buss_Segments.createRow(row);			
				Sanc_Depart_Shift_Buss_Segments.getRow(row).createCell(6).setCellValue(Shift_Name);
				Sanc_Depart_Shift_Buss_Segments.getRow(row).createCell(7).setCellValue(Shift_Status);
				Sanc_Depart_Shift_Buss_Segments.getRow(row).createCell(8).setCellValue(Shift_Start_Time);
				Sanc_Depart_Shift_Buss_Segments.getRow(row).createCell(9).setCellValue(Shift_End_Time);
				Sanc_Depart_Shift_Buss_Segments.getRow(row).createCell(10).setCellValue(Shift_Duration);
			}				
		}	
		
		ex.ProductionAdminFileWrite();
		ex.SanctionApplicationFileWrite();
		
	}

	@Test(priority = 3, dependsOnMethods = "Admin_Login")
	public static void Admin_Business_Segment_Data_Gathering() throws Exception {
		ds.ImpWait(5);
		Sheet Department_Shift_Buss_Segments = ex.ProductionAdminGetSheet("Department_Shift_Buss_Segments");
		Sheet Sanc_Depart_Shift_Buss_Segments = ex.SanctionApplicationGetSheet("Sanc_Depart_Shift_Buss_Segments");
		
		ds.xClick("//span[normalize-space()='Masters']");
		ds.xClick("//span[normalize-space()='Job Master']");		
		try {
			ds.xClick("//span[normalize-space()='Internal Unit Master']");
		} catch (Exception e) {
			ds.xClick("//span[normalize-space()='Business Segment Master']");
		}

		
		String BaseXpath = "//table[@id='tblrp']/tbody/tr";
		int total_Buss_Segms = ds.xTotalRecords(BaseXpath);
		Department_Shift_Buss_Segments.getRow(0).createCell(4).setCellValue(total_Buss_Segms);	
		Sanc_Depart_Shift_Buss_Segments.getRow(0).createCell(4).setCellValue(total_Buss_Segms);	
		
		for(int a =1;a <= total_Buss_Segms;a++) {			
			String Buss_Segm_Name = ds.XpGetText(BaseXpath+"["+a+"]/td[2]/a");
			//String Buss_Segm_Status = ds.XpGetText(BaseXpath+"["+a+"]/td[5]/span");
			
			int row = a+1;
			
			try {
				Department_Shift_Buss_Segments.getRow(row).createCell(3).setCellValue(Buss_Segm_Name);
				//Department_Shift_Buss_Segments.getRow(row).createCell(4).setCellValue(Buss_Segm_Status);
				
				Sanc_Depart_Shift_Buss_Segments.getRow(row).createCell(3).setCellValue(Buss_Segm_Name);
				//Sanc_Depart_Shift_Buss_Segments.getRow(row).createCell(4).setCellValue(Buss_Segm_Status);
			} catch (Exception e) {
				Department_Shift_Buss_Segments.createRow(row);			
				Department_Shift_Buss_Segments.getRow(row).createCell(3).setCellValue(Buss_Segm_Name);
				//Department_Shift_Buss_Segments.getRow(row).createCell(4).setCellValue(Buss_Segm_Status);				
				
				Sanc_Depart_Shift_Buss_Segments.createRow(row);			
				Sanc_Depart_Shift_Buss_Segments.getRow(row).createCell(3).setCellValue(Buss_Segm_Name);
				//Sanc_Depart_Shift_Buss_Segments.getRow(row).createCell(4).setCellValue(Buss_Segm_Status);
			}				
		}
				
		ex.ProductionAdminFileWrite();	
		ex.SanctionApplicationFileWrite();
	}

	@Test(priority = 4, dependsOnMethods = "Admin_Login", enabled = false)
	public static void Users_Attendance_Gathering() throws Exception {
		ds.ImpWait(5);
		Sheet Side_Allowance_Application = ex.ProductionAdminGetSheet("Side_Allowance_Application");
		Sheet Users_Attendance_Details = ex.ProductionAdminGetSheet("Users_Attendance_Details");

		{
			int totalrecords=Users_Attendance_Details.getLastRowNum();
			for(int FromRow=2;FromRow<=totalrecords;FromRow++) {
				Row rowToDelete = Users_Attendance_Details.getRow(FromRow);
				if(!(rowToDelete==null)) {
					Users_Attendance_Details.removeRow(rowToDelete);
				}
			}
			ex.ProductionAdminFileWrite();
		}		
		
		Date SideAllowanceDate = Side_Allowance_Application.getRow(2).getCell(1).getDateCellValue();
		
		ds.xClick("//span[normalize-space()='Employee']");
		ds.xClick("(//span[normalize-space()='Employee In Out'])[1]");
		ds.xClick("//span[normalize-space()='Employee In Out Record']");		
		
		ds.idSendDate("ctl00_ContentPlaceHolder2_WucFromDate", SideAllowanceDate);
		ds.idSendDate("ctl00_ContentPlaceHolder2_WucToDate", SideAllowanceDate);
		ds.idClick("ctl00_ContentPlaceHolder2_btn_add");
		
		String BaseXpath = "//table[@id='tblrp']/tbody/tr";
		
		ds.XpWaitVisible(20, BaseXpath);
		
		int total_Attendance_Records = ds.xTotalRecords(BaseXpath);
		Users_Attendance_Details.getRow(0).createCell(1).setCellValue(total_Attendance_Records);	
		
		for(int i =1; i<= total_Attendance_Records;i++) {
			
			String code	= ds.XpGetText(BaseXpath+"["+i+"]/td[1]");
			String Employee_name = ds.XpGetText(BaseXpath+"["+i+"]/td[2]");
			String For_date	= ds.XpGetText(BaseXpath+"["+i+"]/td[3]");
			String Shift_Name = ds.XpGetText(BaseXpath+"["+i+"]/td[4]");
			String Working_Hours = ds.XpGetText(BaseXpath+"["+i+"]/td[5]");
			String WeekDay_OT_Hrs = ds.XpGetText(BaseXpath+"["+i+"]/td[6]");
			String WeekOff_OT_Hrs = ds.XpGetText(BaseXpath+"["+i+"]/td[7]");
			String Holiday_OT_Hrs = ds.XpGetText(BaseXpath+"["+i+"]/td[8]");
			String Present = ds.XpGetText(BaseXpath+"["+i+"]/td[9]");

			int row = i+1;
			Users_Attendance_Details.createRow(row);
			
			Users_Attendance_Details.getRow(row).createCell(0).setCellValue(code);
			Users_Attendance_Details.getRow(row).createCell(1).setCellValue(Employee_name);
			Users_Attendance_Details.getRow(row).createCell(2).setCellValue(For_date);
			Users_Attendance_Details.getRow(row).createCell(3).setCellValue(Shift_Name);
			Users_Attendance_Details.getRow(row).createCell(4).setCellValue(Working_Hours);
			Users_Attendance_Details.getRow(row).createCell(5).setCellValue(WeekDay_OT_Hrs);
			Users_Attendance_Details.getRow(row).createCell(6).setCellValue(WeekOff_OT_Hrs);
			Users_Attendance_Details.getRow(row).createCell(7).setCellValue(Holiday_OT_Hrs);
			Users_Attendance_Details.getRow(row).createCell(8).setCellValue(Present);
			
			
			
		}
		
		ex.ProductionAdminFileWrite();
	}

	@Test(priority = 5, dependsOnMethods = "Admin_Login")	
	public static void Existing_Side_Allowance_Master_Details() throws Exception {
		ds.ImpWait(5);	
		Sheet Side_Allowance_Master = ex.ProductionAdminGetSheet("Side_Allowance_Master");	

		ds.xClick("//span[normalize-space()='Masters']");
		ds.xClick("//span[normalize-space()='Job Master']");
		ds.xClick("//span[normalize-space()='Side Allowance Master']");
				
		try {
			ds.idClick("ctl00_ContentPlaceHolder2_btnShowAll");
			Thread.sleep(2000);
		} catch (Exception e) {		}
		
		
		String BaseXpath = "//table[@id='tblrp']/tbody/tr";		
		int total_side_allowances = ds.xTotalRecords(BaseXpath);
		
		for(int i =1; i<= total_side_allowances;i++) {			
			
			String Business_Segment_Name = ds.XpGetText(BaseXpath+"["+i+"]/td[2]");
			String Department_Name	= ds.XpGetText(BaseXpath+"["+i+"]/td[3]");
			String Count = ds.XpGetText(BaseXpath+"["+i+"]/td[4]");
			double Spindle =Double.valueOf( ds.XpGetText(BaseXpath+"["+i+"]/td[5]"));
			double Sides =Double.valueOf(ds.XpGetText(BaseXpath+"["+i+"]/td[6]"));
			double Amount =Double.valueOf( ds.XpGetText(BaseXpath+"["+i+"]/td[7]"));
			String Effective_Date = ds.XpGetText(BaseXpath+"["+i+"]/td[8]");
			String Status = ds.XpGetText(BaseXpath+"["+i+"]/td[9]");
		
			int row = i+2;
			
			for(int a =1; a<=2;a++) {
				try {
					Side_Allowance_Master.getRow(row).createCell(10).setCellValue(Count);
					Side_Allowance_Master.getRow(row).createCell(11).setCellValue(Spindle);
					Side_Allowance_Master.getRow(row).createCell(12).setCellValue(Sides);
					Side_Allowance_Master.getRow(row).createCell(13).setCellValue(Amount);
					Side_Allowance_Master.getRow(row).createCell(14).setCellValue(Business_Segment_Name);
					Side_Allowance_Master.getRow(row).createCell(15).setCellValue(Department_Name);
					Side_Allowance_Master.getRow(row).createCell(16).setCellValue(Effective_Date);
					Side_Allowance_Master.getRow(row).createCell(17).setCellValue(Status);
					break;
				} catch (Exception e) {
					Side_Allowance_Master.createRow(row);
				}
			}
		}
		Side_Allowance_Master.getRow(1).createCell(11).setCellValue(total_side_allowances);
		
		ex.ProductionAdminFileWrite();
	}	
	
	@AfterClass
	public static void AdminLogout() {
		ds.AdminLogOut();
	}


}
=======
package Admin_Side;

import java.util.Date;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import BaseSetup.DriverSetup;
import CommonClasses.ProductionExcelFIleHandler;

public class Masters_Data_Gethering {

	public static DriverSetup ds = new DriverSetup();
	public static ProductionExcelFIleHandler ex = new ProductionExcelFIleHandler();

	@BeforeClass
	public static void All_Files_Open() throws Exception {
		ex.ProductionAdminFileOpen();
		ex.SanctionApplicationFileOpen();
	}
	
	@AfterClass
	public static void All_Files_close() throws Exception {
		ex.ProductionAdminFileClose();
		ex.SanctionApplicationFileClose();
	}

	@Test(priority = 1)
	public static void Admin_Login() throws Exception {
		ds.ImpWait(5);
		Sheet Admin_Data = ex.ProductionAdminGetSheet("Admin_Data");		
		String URL = Admin_Data.getRow(0).getCell(1).getStringCellValue();
		String AdminLoginID = Admin_Data.getRow(1).getCell(1).getStringCellValue();

		ds.getURL(URL);
		ds.idSendkeys("txtusename", AdminLoginID);
		ds.idSendkeys("txtpassword", "ultimatixh4m5#");
		ds.idClick("btnlogin");

		ds.idDropDownSelect("ctl00_ContentPlaceHolder1_left_Emp_Search", "Employee Code");

	}

	@Test(priority = 1, dependsOnMethods = "Admin_Login")
	public static void Admin_Department_Data_Gathering() throws Exception {
		ds.ImpWait(5);
		Sheet Department_Shift_Buss_Segments = ex.ProductionAdminGetSheet("Department_Shift_Buss_Segments");
		Sheet Sanc_Depart_Shift_Buss_Segments = ex.SanctionApplicationGetSheet("Sanc_Depart_Shift_Buss_Segments");
		
		ds.xClick("//span[normalize-space()='Masters']");
		ds.xClick("//span[normalize-space()='Job Master']");
		ds.xClick("//span[normalize-space()='Department Master']");
		
		try {
			ds.idClick("ctl00_ContentPlaceHolder2_btnShowAll");
			Thread.sleep(5000);
		} catch (Exception e) {
		}
		
		String BaseXpath = "//table[@id='tblrp']/tbody/tr";
		
		ds.XpWaitClicable(15, (BaseXpath+"[1]/td[2]/a"));
		int total_Departments = 0;
		try {
			total_Departments =Integer.valueOf(ds.XpGetText("//span[@class='selected-item-counter']").split(" ")[0]);
		} catch (Exception e) {
			total_Departments = ds.xTotalRecords(BaseXpath)-1;
		}
		
		
		
		for(int a =1;a <= total_Departments;a++) {			
			String Department_Name = ds.XpGetText(BaseXpath+"["+a+"]/td[2]/a");
			String Department_Status = ds.XpGetText(BaseXpath+"["+a+"]/td[5]/span");

			int row = a+1;
			Department_Shift_Buss_Segments.createRow(row);			
			Department_Shift_Buss_Segments.getRow(row).createCell(0).setCellValue(Department_Name);
			Department_Shift_Buss_Segments.getRow(row).createCell(1).setCellValue(Department_Status);			
			Department_Shift_Buss_Segments.getRow(0).createCell(1).setCellValue(total_Departments);	
			
			Sanc_Depart_Shift_Buss_Segments.createRow(row);
			Sanc_Depart_Shift_Buss_Segments.getRow(row).createCell(0).setCellValue(Department_Name);
			Sanc_Depart_Shift_Buss_Segments.getRow(row).createCell(1).setCellValue(Department_Status);			
			Sanc_Depart_Shift_Buss_Segments.getRow(0).createCell(1).setCellValue(total_Departments);	
		}		
		
		ex.ProductionAdminFileWrite();
		ex.SanctionApplicationFileWrite();
		
	}

	@Test(priority = 2, dependsOnMethods = "Admin_Login")
	public static void Admin_Shift_Data_Gathering() throws Exception {
		ds.ImpWait(5);
		Sheet Department_Shift_Buss_Segments = ex.ProductionAdminGetSheet("Department_Shift_Buss_Segments");
		Sheet Sanc_Depart_Shift_Buss_Segments = ex.SanctionApplicationGetSheet("Sanc_Depart_Shift_Buss_Segments");
		
		ds.xClick("//span[normalize-space()='Masters']");
		ds.xClick("//span[normalize-space()='Job Master']");
		ds.xClick("//span[normalize-space()='Shift Master']");
		
		try {
			ds.idClick("ctl00_ContentPlaceHolder2_Button1");
			Thread.sleep(3000);
		} catch (Exception e) {
		}
		
		String BaseXpath = "//table[@id='tblrp']/tbody/tr";
		ds.XpWaitClicable(15, (BaseXpath+"[1]/td[3]/a"));		
		
		int total_Shifts = ds.xTotalRecords(BaseXpath)-1;
		Department_Shift_Buss_Segments.getRow(0).createCell(7).setCellValue(total_Shifts);	
		Sanc_Depart_Shift_Buss_Segments.getRow(0).createCell(7).setCellValue(total_Shifts);	
		
		for(int a =1;a <= total_Shifts;a++) {			
			String Shift_Name = ds.XpGetText(BaseXpath+"["+a+"]/td[3]/a");
			String Shift_Start_Time = ds.XpGetText(BaseXpath+"["+a+"]/td[4]");
			String Shift_End_Time = ds.XpGetText(BaseXpath+"["+a+"]/td[5]");
			String Shift_Duration = ds.XpGetText(BaseXpath+"["+a+"]/td[6]");
			String Shift_Status = ds.XpGetText(BaseXpath+"["+a+"]/td[12]/span");
			
			int row = a+1;
			
			try {
				Department_Shift_Buss_Segments.getRow(row).createCell(6).setCellValue(Shift_Name);
				Department_Shift_Buss_Segments.getRow(row).createCell(7).setCellValue(Shift_Status);
				Department_Shift_Buss_Segments.getRow(row).createCell(8).setCellValue(Shift_Start_Time);
				Department_Shift_Buss_Segments.getRow(row).createCell(9).setCellValue(Shift_End_Time);
				Department_Shift_Buss_Segments.getRow(row).createCell(10).setCellValue(Shift_Duration);
				
				
				Sanc_Depart_Shift_Buss_Segments.getRow(row).createCell(6).setCellValue(Shift_Name);
				Sanc_Depart_Shift_Buss_Segments.getRow(row).createCell(7).setCellValue(Shift_Status);
				Sanc_Depart_Shift_Buss_Segments.getRow(row).createCell(8).setCellValue(Shift_Start_Time);
				Sanc_Depart_Shift_Buss_Segments.getRow(row).createCell(9).setCellValue(Shift_End_Time);
				Sanc_Depart_Shift_Buss_Segments.getRow(row).createCell(10).setCellValue(Shift_Duration);
			} catch (Exception e) {
				Department_Shift_Buss_Segments.createRow(row);			
				Department_Shift_Buss_Segments.getRow(row).createCell(6).setCellValue(Shift_Name);
				Department_Shift_Buss_Segments.getRow(row).createCell(7).setCellValue(Shift_Status);
				Department_Shift_Buss_Segments.getRow(row).createCell(8).setCellValue(Shift_Start_Time);
				Department_Shift_Buss_Segments.getRow(row).createCell(9).setCellValue(Shift_End_Time);
				Department_Shift_Buss_Segments.getRow(row).createCell(10).setCellValue(Shift_Duration);
				
				Sanc_Depart_Shift_Buss_Segments.createRow(row);			
				Sanc_Depart_Shift_Buss_Segments.getRow(row).createCell(6).setCellValue(Shift_Name);
				Sanc_Depart_Shift_Buss_Segments.getRow(row).createCell(7).setCellValue(Shift_Status);
				Sanc_Depart_Shift_Buss_Segments.getRow(row).createCell(8).setCellValue(Shift_Start_Time);
				Sanc_Depart_Shift_Buss_Segments.getRow(row).createCell(9).setCellValue(Shift_End_Time);
				Sanc_Depart_Shift_Buss_Segments.getRow(row).createCell(10).setCellValue(Shift_Duration);
			}				
		}	
		
		ex.ProductionAdminFileWrite();
		ex.SanctionApplicationFileWrite();
		
	}

	@Test(priority = 3, dependsOnMethods = "Admin_Login")
	public static void Admin_Business_Segment_Data_Gathering() throws Exception {
		ds.ImpWait(5);
		Sheet Department_Shift_Buss_Segments = ex.ProductionAdminGetSheet("Department_Shift_Buss_Segments");
		Sheet Sanc_Depart_Shift_Buss_Segments = ex.SanctionApplicationGetSheet("Sanc_Depart_Shift_Buss_Segments");
		
		ds.xClick("//span[normalize-space()='Masters']");
		ds.xClick("//span[normalize-space()='Job Master']");		
		try {
			ds.xClick("//span[normalize-space()='Internal Unit Master']");
		} catch (Exception e) {
			ds.xClick("//span[normalize-space()='Business Segment Master']");
		}

		
		String BaseXpath = "//table[@id='tblrp']/tbody/tr";
		int total_Buss_Segms = ds.xTotalRecords(BaseXpath);
		Department_Shift_Buss_Segments.getRow(0).createCell(4).setCellValue(total_Buss_Segms);	
		Sanc_Depart_Shift_Buss_Segments.getRow(0).createCell(4).setCellValue(total_Buss_Segms);	
		
		for(int a =1;a <= total_Buss_Segms;a++) {			
			String Buss_Segm_Name = ds.XpGetText(BaseXpath+"["+a+"]/td[2]/a");
			//String Buss_Segm_Status = ds.XpGetText(BaseXpath+"["+a+"]/td[5]/span");
			
			int row = a+1;
			
			try {
				Department_Shift_Buss_Segments.getRow(row).createCell(3).setCellValue(Buss_Segm_Name);
				//Department_Shift_Buss_Segments.getRow(row).createCell(4).setCellValue(Buss_Segm_Status);
				
				Sanc_Depart_Shift_Buss_Segments.getRow(row).createCell(3).setCellValue(Buss_Segm_Name);
				//Sanc_Depart_Shift_Buss_Segments.getRow(row).createCell(4).setCellValue(Buss_Segm_Status);
			} catch (Exception e) {
				Department_Shift_Buss_Segments.createRow(row);			
				Department_Shift_Buss_Segments.getRow(row).createCell(3).setCellValue(Buss_Segm_Name);
				//Department_Shift_Buss_Segments.getRow(row).createCell(4).setCellValue(Buss_Segm_Status);				
				
				Sanc_Depart_Shift_Buss_Segments.createRow(row);			
				Sanc_Depart_Shift_Buss_Segments.getRow(row).createCell(3).setCellValue(Buss_Segm_Name);
				//Sanc_Depart_Shift_Buss_Segments.getRow(row).createCell(4).setCellValue(Buss_Segm_Status);
			}				
		}
				
		ex.ProductionAdminFileWrite();	
		ex.SanctionApplicationFileWrite();
	}

	@Test(priority = 4, dependsOnMethods = "Admin_Login", enabled = false)
	public static void Users_Attendance_Gathering() throws Exception {
		ds.ImpWait(5);
		Sheet Side_Allowance_Application = ex.ProductionAdminGetSheet("Side_Allowance_Application");
		Sheet Users_Attendance_Details = ex.ProductionAdminGetSheet("Users_Attendance_Details");

		{
			int totalrecords=Users_Attendance_Details.getLastRowNum();
			for(int FromRow=2;FromRow<=totalrecords;FromRow++) {
				Row rowToDelete = Users_Attendance_Details.getRow(FromRow);
				if(!(rowToDelete==null)) {
					Users_Attendance_Details.removeRow(rowToDelete);
				}
			}
			ex.ProductionAdminFileWrite();
		}		
		
		Date SideAllowanceDate = Side_Allowance_Application.getRow(2).getCell(1).getDateCellValue();
		
		ds.xClick("//span[normalize-space()='Employee']");
		ds.xClick("(//span[normalize-space()='Employee In Out'])[1]");
		ds.xClick("//span[normalize-space()='Employee In Out Record']");		
		
		ds.idSendDate("ctl00_ContentPlaceHolder2_WucFromDate", SideAllowanceDate);
		ds.idSendDate("ctl00_ContentPlaceHolder2_WucToDate", SideAllowanceDate);
		ds.idClick("ctl00_ContentPlaceHolder2_btn_add");
		
		String BaseXpath = "//table[@id='tblrp']/tbody/tr";
		
		ds.XpWaitVisible(20, BaseXpath);
		
		int total_Attendance_Records = ds.xTotalRecords(BaseXpath);
		Users_Attendance_Details.getRow(0).createCell(1).setCellValue(total_Attendance_Records);	
		
		for(int i =1; i<= total_Attendance_Records;i++) {
			
			String code	= ds.XpGetText(BaseXpath+"["+i+"]/td[1]");
			String Employee_name = ds.XpGetText(BaseXpath+"["+i+"]/td[2]");
			String For_date	= ds.XpGetText(BaseXpath+"["+i+"]/td[3]");
			String Shift_Name = ds.XpGetText(BaseXpath+"["+i+"]/td[4]");
			String Working_Hours = ds.XpGetText(BaseXpath+"["+i+"]/td[5]");
			String WeekDay_OT_Hrs = ds.XpGetText(BaseXpath+"["+i+"]/td[6]");
			String WeekOff_OT_Hrs = ds.XpGetText(BaseXpath+"["+i+"]/td[7]");
			String Holiday_OT_Hrs = ds.XpGetText(BaseXpath+"["+i+"]/td[8]");
			String Present = ds.XpGetText(BaseXpath+"["+i+"]/td[9]");

			int row = i+1;
			Users_Attendance_Details.createRow(row);
			
			Users_Attendance_Details.getRow(row).createCell(0).setCellValue(code);
			Users_Attendance_Details.getRow(row).createCell(1).setCellValue(Employee_name);
			Users_Attendance_Details.getRow(row).createCell(2).setCellValue(For_date);
			Users_Attendance_Details.getRow(row).createCell(3).setCellValue(Shift_Name);
			Users_Attendance_Details.getRow(row).createCell(4).setCellValue(Working_Hours);
			Users_Attendance_Details.getRow(row).createCell(5).setCellValue(WeekDay_OT_Hrs);
			Users_Attendance_Details.getRow(row).createCell(6).setCellValue(WeekOff_OT_Hrs);
			Users_Attendance_Details.getRow(row).createCell(7).setCellValue(Holiday_OT_Hrs);
			Users_Attendance_Details.getRow(row).createCell(8).setCellValue(Present);
			
			
			
		}
		
		ex.ProductionAdminFileWrite();
	}

	@Test(priority = 5, dependsOnMethods = "Admin_Login")	
	public static void Existing_Side_Allowance_Master_Details() throws Exception {
		ds.ImpWait(5);	
		Sheet Side_Allowance_Master = ex.ProductionAdminGetSheet("Side_Allowance_Master");	

		ds.xClick("//span[normalize-space()='Masters']");
		ds.xClick("//span[normalize-space()='Job Master']");
		ds.xClick("//span[normalize-space()='Side Allowance Master']");
				
		try {
			ds.idClick("ctl00_ContentPlaceHolder2_btnShowAll");
			Thread.sleep(2000);
		} catch (Exception e) {		}
		
		
		String BaseXpath = "//table[@id='tblrp']/tbody/tr";		
		int total_side_allowances = ds.xTotalRecords(BaseXpath);
		
		for(int i =1; i<= total_side_allowances;i++) {			
			
			String Business_Segment_Name = ds.XpGetText(BaseXpath+"["+i+"]/td[2]");
			String Department_Name	= ds.XpGetText(BaseXpath+"["+i+"]/td[3]");
			String Count = ds.XpGetText(BaseXpath+"["+i+"]/td[4]");
			double Spindle =Double.valueOf( ds.XpGetText(BaseXpath+"["+i+"]/td[5]"));
			double Sides =Double.valueOf(ds.XpGetText(BaseXpath+"["+i+"]/td[6]"));
			double Amount =Double.valueOf( ds.XpGetText(BaseXpath+"["+i+"]/td[7]"));
			String Effective_Date = ds.XpGetText(BaseXpath+"["+i+"]/td[8]");
			String Status = ds.XpGetText(BaseXpath+"["+i+"]/td[9]");
		
			int row = i+2;
			
			for(int a =1; a<=2;a++) {
				try {
					Side_Allowance_Master.getRow(row).createCell(10).setCellValue(Count);
					Side_Allowance_Master.getRow(row).createCell(11).setCellValue(Spindle);
					Side_Allowance_Master.getRow(row).createCell(12).setCellValue(Sides);
					Side_Allowance_Master.getRow(row).createCell(13).setCellValue(Amount);
					Side_Allowance_Master.getRow(row).createCell(14).setCellValue(Business_Segment_Name);
					Side_Allowance_Master.getRow(row).createCell(15).setCellValue(Department_Name);
					Side_Allowance_Master.getRow(row).createCell(16).setCellValue(Effective_Date);
					Side_Allowance_Master.getRow(row).createCell(17).setCellValue(Status);
					break;
				} catch (Exception e) {
					Side_Allowance_Master.createRow(row);
				}
			}
		}
		Side_Allowance_Master.getRow(1).createCell(11).setCellValue(total_side_allowances);
		
		ex.ProductionAdminFileWrite();
	}	
	
	@AfterClass
	public static void AdminLogout() {
		ds.AdminLogOut();
	}


}
>>>>>>> e4eb1eb381f1529a4ae80be7f394e2c4f5a73425
