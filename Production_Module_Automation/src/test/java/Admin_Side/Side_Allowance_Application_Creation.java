<<<<<<< HEAD
package Admin_Side;

import java.util.Date;

import org.apache.poi.ss.usermodel.Sheet;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import BaseSetup.DriverSetup;
import CommonClasses.ProductionExcelFIleHandler;

public class Side_Allowance_Application_Creation {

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
		Sheet Admin_Data = ex.ProductionAdminGetSheet("Admin_Data");		
		String URL = Admin_Data.getRow(0).getCell(1).getStringCellValue();
		String AdminLoginID = Admin_Data.getRow(1).getCell(1).getStringCellValue();

		ds.getURL(URL);
		ds.idSendkeys("txtusename", AdminLoginID);
		ds.idSendkeys("txtpassword", "ultimatixh4m5#");
		ds.idClick("btnlogin");

		ds.idDropDownSelect("ctl00_ContentPlaceHolder1_left_Emp_Search", "Employee Code");
	}
	
	public static void Admin_Side_Allowance_Application() throws Exception {
		
		ds.ImpWait(5);	
		Sheet Side_Allowance_Master = ex.ProductionAdminGetSheet("Side_Allowance_Master");	
		Sheet Side_Allowance_Application = ex.ProductionAdminGetSheet("Side_Allowance_Application");
		
		
		ds.xClick("//span[normalize-space()='Loan/Claim']");
		ds.xClick("//span[normalize-space()='Production']");
		ds.xClick("//span[normalize-space()='Side Allowance Application']");
		
		
		ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");
		
		
		String Application_Type = Side_Allowance_Application.getRow(1).getCell(1).getStringCellValue();
		Date Application_Date = Side_Allowance_Application.getRow(1).getCell(1).getDateCellValue();
		String Application_Shift = Side_Allowance_Application.getRow(1).getCell(1).getStringCellValue();
		int Application_Row_Count = (int)Side_Allowance_Application.getRow(1).getCell(1).getNumericCellValue();

		ds.idDropDownSelect("", Application_Type);
		ds.idSelectDate("ctl00_ContentPlaceHolder2_txtFrom_Date_Search", Application_Date);
		ds.idDropDownSelect("", Application_Shift);
		ds.idSendkeys("ctl00_ContentPlaceHolder2_txtRows", Application_Row_Count);
		
		ds.idClick("ctl00_ContentPlaceHolder2_btnGenerate");
		
		
		int total_Headers = ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder2_GridView1']//th");
		
		
		int EmpID_Column_No	=0;
		int Count_Column_No	=0;
		int Hrs_Column_No	=0;
		int Side_Column_No	=0;
		int Amount_Column_No	=0;
		int Att_Date_Column_No	=0;
		int Name_Column_No	=0;
		int Type_Column_No	=0;
		int Unit_Column_No		=0;
		int Shift_Column_No	=0;
		int Depatment_Column_No	=0;
		
		
		int EmpID_Cell_No	=0;
		int Count_Cell_No	=1;
		int Hrs_Cell_No	=3;
		int Side_Cell_No	=2;
		int Amount_Cell_No	=4;
		int Att_Date_Cell_No	=5;
		int Name_Cell_No	=6;
		int Type_Cell_No	=7;
		int Unit_Cell_No		=8;
		int Shift_Cell_No	=9;
		int Depatment_Cell_No	=10;
		
		for(int a =1; a<= total_Headers; a++) {
			
			String HeaderName =ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_GridView1']//th["+a+"]");

			if(HeaderName.equalsIgnoreCase("Card No.")) {
				EmpID_Column_No	=a;				
			}

			if(HeaderName.equalsIgnoreCase("Count")) {
				Count_Column_No	=a;				
			}

			if(HeaderName.equalsIgnoreCase("Hrs")) {
				Hrs_Column_No	=a;				
			}

			if(HeaderName.equalsIgnoreCase("Side")) {
				Side_Column_No	=a;				
			}

			if(HeaderName.equalsIgnoreCase("Amount")) {
				Amount_Column_No	=a;				
			}

			if(HeaderName.equalsIgnoreCase("Att. Date")) {
				Att_Date_Column_No	=a;				
			}

			if(HeaderName.equalsIgnoreCase("Name")) {
				Name_Column_No	=a;				
			}

			if(HeaderName.equalsIgnoreCase("Type")) {
				Type_Column_No	=a;				
			}

			if(HeaderName.equalsIgnoreCase("Unit")) {
				Unit_Column_No	=a;				
			}

			if(HeaderName.equalsIgnoreCase("Shift")) {
				Shift_Column_No	=a;				
			}

			if(HeaderName.equalsIgnoreCase("Depatment")) {
				Depatment_Column_No	=a;				
			}			
		}
		
		
		String BaseXpath = "//table[@id='ctl00_ContentPlaceHolder2_GridView1']/tbody/tr";
		
		for(int i =1; i<=Application_Row_Count;i++) {
			
			int row = i+6;
			int tableRow = i+1;
			
			String Emp_ID = Side_Allowance_Application.getRow(row).getCell(EmpID_Cell_No).getStringCellValue();
			String Count	 = Side_Allowance_Application.getRow(row).getCell(Count_Cell_No).getStringCellValue();
			int Side = (int)Side_Allowance_Application.getRow(row).getCell(Side_Cell_No).getNumericCellValue();

			
			
			ds.xSendkeys(BaseXpath+"["+tableRow+"]/td["+EmpID_Column_No+"]/input",Emp_ID);
			
			boolean AttendanceAvalable = true;
			boolean ConfigurationAvalable = true;
			
			try {
				ds.acceptAlert();
				AttendanceAvalable = false;
			}
			catch (Exception e) {}
			
			ds.xSendkeys(BaseXpath+"["+tableRow+"]/td["+Count_Column_No+"]/input",Count);
			ds.xSendkeys(BaseXpath+"["+tableRow+"]/td["+Side_Column_No+"]/input",Side);
			
			
			try {
				ds.acceptAlert();
				ConfigurationAvalable = false;
			}
			catch (Exception e) {}
			
			if(AttendanceAvalable==true &&ConfigurationAvalable ==true) {
				
				
				
				
				
				
			}
			
			
			
			
			
		}
		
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

public class Side_Allowance_Application_Creation {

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
		Sheet Admin_Data = ex.ProductionAdminGetSheet("Admin_Data");		
		String URL = Admin_Data.getRow(0).getCell(1).getStringCellValue();
		String AdminLoginID = Admin_Data.getRow(1).getCell(1).getStringCellValue();

		ds.getURL(URL);
		ds.idSendkeys("txtusename", AdminLoginID);
		ds.idSendkeys("txtpassword", "ultimatixh4m5#");
		ds.idClick("btnlogin");

		ds.idDropDownSelect("ctl00_ContentPlaceHolder1_left_Emp_Search", "Employee Code");
	}
	
	public static void Admin_Side_Allowance_Application() throws Exception {
		
		ds.ImpWait(5);	
		Sheet Side_Allowance_Master = ex.ProductionAdminGetSheet("Side_Allowance_Master");	
		Sheet Side_Allowance_Application = ex.ProductionAdminGetSheet("Side_Allowance_Application");
		
		
		ds.xClick("//span[normalize-space()='Loan/Claim']");
		ds.xClick("//span[normalize-space()='Production']");
		ds.xClick("//span[normalize-space()='Side Allowance Application']");
		
		
		ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");
		
		
		String Application_Type = Side_Allowance_Application.getRow(1).getCell(1).getStringCellValue();
		Date Application_Date = Side_Allowance_Application.getRow(1).getCell(1).getDateCellValue();
		String Application_Shift = Side_Allowance_Application.getRow(1).getCell(1).getStringCellValue();
		int Application_Row_Count = (int)Side_Allowance_Application.getRow(1).getCell(1).getNumericCellValue();

		ds.idDropDownSelect("", Application_Type);
		ds.idSelectDate("ctl00_ContentPlaceHolder2_txtFrom_Date_Search", Application_Date);
		ds.idDropDownSelect("", Application_Shift);
		ds.idSendkeys("ctl00_ContentPlaceHolder2_txtRows", Application_Row_Count);
		
		ds.idClick("ctl00_ContentPlaceHolder2_btnGenerate");
		
		
		int total_Headers = ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder2_GridView1']//th");
		
		
		int EmpID_Column_No	=0;
		int Count_Column_No	=0;
		int Hrs_Column_No	=0;
		int Side_Column_No	=0;
		int Amount_Column_No	=0;
		int Att_Date_Column_No	=0;
		int Name_Column_No	=0;
		int Type_Column_No	=0;
		int Unit_Column_No		=0;
		int Shift_Column_No	=0;
		int Depatment_Column_No	=0;
		
		
		int EmpID_Cell_No	=0;
		int Count_Cell_No	=1;
		int Hrs_Cell_No	=3;
		int Side_Cell_No	=2;
		int Amount_Cell_No	=4;
		int Att_Date_Cell_No	=5;
		int Name_Cell_No	=6;
		int Type_Cell_No	=7;
		int Unit_Cell_No		=8;
		int Shift_Cell_No	=9;
		int Depatment_Cell_No	=10;
		
		for(int a =1; a<= total_Headers; a++) {
			
			String HeaderName =ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_GridView1']//th["+a+"]");

			if(HeaderName.equalsIgnoreCase("Card No.")) {
				EmpID_Column_No	=a;				
			}

			if(HeaderName.equalsIgnoreCase("Count")) {
				Count_Column_No	=a;				
			}

			if(HeaderName.equalsIgnoreCase("Hrs")) {
				Hrs_Column_No	=a;				
			}

			if(HeaderName.equalsIgnoreCase("Side")) {
				Side_Column_No	=a;				
			}

			if(HeaderName.equalsIgnoreCase("Amount")) {
				Amount_Column_No	=a;				
			}

			if(HeaderName.equalsIgnoreCase("Att. Date")) {
				Att_Date_Column_No	=a;				
			}

			if(HeaderName.equalsIgnoreCase("Name")) {
				Name_Column_No	=a;				
			}

			if(HeaderName.equalsIgnoreCase("Type")) {
				Type_Column_No	=a;				
			}

			if(HeaderName.equalsIgnoreCase("Unit")) {
				Unit_Column_No	=a;				
			}

			if(HeaderName.equalsIgnoreCase("Shift")) {
				Shift_Column_No	=a;				
			}

			if(HeaderName.equalsIgnoreCase("Depatment")) {
				Depatment_Column_No	=a;				
			}			
		}
		
		
		String BaseXpath = "//table[@id='ctl00_ContentPlaceHolder2_GridView1']/tbody/tr";
		
		for(int i =1; i<=Application_Row_Count;i++) {
			
			int row = i+6;
			int tableRow = i+1;
			
			String Emp_ID = Side_Allowance_Application.getRow(row).getCell(EmpID_Cell_No).getStringCellValue();
			String Count	 = Side_Allowance_Application.getRow(row).getCell(Count_Cell_No).getStringCellValue();
			int Side = (int)Side_Allowance_Application.getRow(row).getCell(Side_Cell_No).getNumericCellValue();

			
			
			ds.xSendkeys(BaseXpath+"["+tableRow+"]/td["+EmpID_Column_No+"]/input",Emp_ID);
			
			boolean AttendanceAvalable = true;
			boolean ConfigurationAvalable = true;
			
			try {
				ds.acceptAlert();
				AttendanceAvalable = false;
			}
			catch (Exception e) {}
			
			ds.xSendkeys(BaseXpath+"["+tableRow+"]/td["+Count_Column_No+"]/input",Count);
			ds.xSendkeys(BaseXpath+"["+tableRow+"]/td["+Side_Column_No+"]/input",Side);
			
			
			try {
				ds.acceptAlert();
				ConfigurationAvalable = false;
			}
			catch (Exception e) {}
			
			if(AttendanceAvalable==true &&ConfigurationAvalable ==true) {
				
				
				
				
				
				
			}
			
			
			
			
			
		}
		
	}
	
	
	
	
	
}
>>>>>>> e4eb1eb381f1529a4ae80be7f394e2c4f5a73425
