package All_Travel_Module_Creation_Data_Classes;


import java.time.LocalDate;
import java.util.Date;

import org.apache.poi.ss.usermodel.Sheet;

import BaseSetup.DriverSetup;
import CommonClasses.TravelExcelFIleHandler;

public class Travel_User_Details {

	static TravelExcelFIleHandler ex = new TravelExcelFIleHandler();
	static Sheet Application_User_Details = ex.TravelApplicationGetSheet("Application_User_Details");
	static DriverSetup ds = new DriverSetup();

	// get_Applicantter methods for each variable
	public static String get_Applicant_Login_ID() throws Exception {
		String Login_ID = null;
		Login_ID = Application_User_Details.getRow(1).getCell(1).getStringCellValue(); 
		return Login_ID;
	}

	public static String get_Applicant_User_ID() throws Exception {
		String User_ID = null;
		User_ID = (Application_User_Details.getRow(1).getCell(1).getStringCellValue()).split("@")[0]; 
		return User_ID;
	}

	public static String get_Applicant_Today_Date()throws Exception {
		LocalDate currentDate = LocalDate.now();
		String Today_Date =ds.DateToString(currentDate); 
		return Today_Date;
	}
	
	public static String get_Application_Creation_Date()throws Exception {
		String currentDate = Application_User_Details.getRow(2).getCell(3).getStringCellValue();
		return currentDate;
	}
	
	public static void put_Application_Creation_Date(String currentDate)throws Exception {
		Application_User_Details.getRow(2).createCell(3).setCellValue(currentDate);
		ex.TravelApplicationFileWrite();
	}
	
	

	public static String get_Applicant_User_Name()throws Exception {		
		String User_Name =null;
		User_Name = Application_User_Details.getRow(4).getCell(0).getStringCellValue();
		User_Name = User_Name.replace("  ", " ");
		return User_Name;
	}

	public static String get_Applicant_Branch_Name_()throws Exception {		
		String Branch_Name_ =null;
		Branch_Name_ = Application_User_Details.getRow(4).getCell(1).getStringCellValue(); 
		return Branch_Name_;
	}

	public static String get_Applicant_Grade()throws Exception {		
		String Grade = null;
		Grade = Application_User_Details.getRow(4).getCell(2).getStringCellValue(); 
		return Grade;
	}

	public static String get_Applicant_Band()throws Exception {		
		String Band = null;
		Band = Application_User_Details.getRow(4).getCell(3).getStringCellValue(); 
		return Band;
	}

	public static String get_Applicant_Date_Of_Join()throws Exception {		
		String Date_Of_Join = null; 
		Date_Of_Join = Application_User_Details.getRow(4).getCell(4).getStringCellValue(); 
		return Date_Of_Join;
	}

	public static String get_Applicant_Shift_Name()throws Exception {		
		String Shift_Name = null; 
		Shift_Name = Application_User_Details.getRow(4).getCell(5).getStringCellValue(); 
		return Shift_Name;
	}

	public static String get_Applicant_Designation()throws Exception {		
		String Designation = null; 
		Designation = Application_User_Details.getRow(4).getCell(6).getStringCellValue(); 
		return Designation;
	}

	public static String get_Applicant_Monthly_CTC()throws Exception {		
		String Monthly_CTC = null; 
		Monthly_CTC = Application_User_Details.getRow(4).getCell(7).getStringCellValue();
		return Monthly_CTC;
	}

	public static String get_Applicant_Monthly_Basic()throws Exception {
		String Monthly_Basic =null;
		Monthly_Basic =Application_User_Details.getRow(4).getCell(8).getStringCellValue(); 
		return Monthly_Basic;
	}

	public static String get_Applicant_Monthly_Gross()throws Exception {		
		String Monthly_Gross = null;
		Monthly_Gross = Application_User_Details.getRow(4).getCell(9).getStringCellValue();
		return Monthly_Gross;
	}

	public static String get_Applicant_Department()throws Exception {		
		String Department = null;
		Department=  Application_User_Details.getRow(4).getCell(10).getStringCellValue(); 
		return Department;
	}

	public static String get_Applicant_Employment_Type()throws Exception {		 
		String Employment_Type = null;
		Employment_Type=  Application_User_Details.getRow(4).getCell(11).getStringCellValue();
		return Employment_Type;
	}

	public static String get_Applicant_Category()throws Exception {		 
		String Category = null;
		Category=  Application_User_Details.getRow(4).getCell(12).getStringCellValue(); 
		return Category;
	}

	public static String get_Applicant_Sub_Branch()throws Exception {		
		String Sub_Branch = null;
		Sub_Branch=  Application_User_Details.getRow(4).getCell(13).getStringCellValue(); 
		return Sub_Branch;
	}

	public static String get_Applicant_Gender()throws Exception {		
		String Gender = null;
		Gender=  Application_User_Details.getRow(4).getCell(14).getStringCellValue(); 
		return Gender;
	}

	public static String get_Applicant_Reporting_Manager()throws Exception {		
		String Reporting_Manager = null;
		Reporting_Manager=  Application_User_Details.getRow(4).getCell(15).getStringCellValue(); 
		return Reporting_Manager;
	}

	public static String get_Applicant_Date_Of_Birth()throws Exception {		
		String Date_Of_Birth = null;
		Date_Of_Birth=  Application_User_Details.getRow(4).getCell(16).getStringCellValue(); 
		return Date_Of_Birth;
	}

	public static String get_Applicant_Mobile_Number()throws Exception {		
		String Mobile_Number = null;
		Mobile_Number=  Application_User_Details.getRow(4).getCell(17).getStringCellValue();		
		return Mobile_Number;
	}

	public static String get_Applicant_Email()throws Exception {		
		String Email = null;
		Email=  Application_User_Details.getRow(4).getCell(18).getStringCellValue(); 
		return Email;
	}

	public static String get_Applicant_Bussiness_Segment()throws Exception {		
		String Bussiness_Segment = null;
		Bussiness_Segment=  Application_User_Details.getRow(4).getCell(19).getStringCellValue();
		return Bussiness_Segment;
	}

	public static String get_Applicant_Vertical_Name()throws Exception {				
		String Vertical_Name = null;
		Vertical_Name=  Application_User_Details.getRow(4).getCell(20).getStringCellValue(); 
		return Vertical_Name;
	}

	public static String get_Applicant_Sub_Vertical_Name()throws Exception {				
		String Sub_Vertical_Name = null;
		Sub_Vertical_Name=  Application_User_Details.getRow(4).getCell(21).getStringCellValue();
		return Sub_Vertical_Name;
	}

	public static String get_Applicant_Work_Phone_No()throws Exception {				
		String Sub_Vertical_Name = null;
		Sub_Vertical_Name=  Application_User_Details.getRow(4).getCell(22).getStringCellValue();
		return Sub_Vertical_Name;
	}

	public static String get_Applicant_Personal_Phone_No()throws Exception {				
		String Sub_Vertical_Name = null;
		Sub_Vertical_Name=  Application_User_Details.getRow(4).getCell(23).getStringCellValue();
		return Sub_Vertical_Name;
	}

	public static String get_Applicant_Aadhar_Card_No()throws Exception {				
		String Sub_Vertical_Name = "";
		try {
			Sub_Vertical_Name=  Application_User_Details.getRow(4).getCell(24).getStringCellValue();
		} catch (Exception e) {		}
		
		return Sub_Vertical_Name;
	}
	
	public static String get_Applicant_Pan_Card_No()throws Exception {				
		String Sub_Vertical_Name = "";
		try {
			Sub_Vertical_Name=  Application_User_Details.getRow(4).getCell(25).getStringCellValue();
		} catch (Exception e) {		}		
		return Sub_Vertical_Name;
	}

	public static String get_Bank_Name()throws Exception {				
		String Bank_Name = null;
		Bank_Name=  Application_User_Details.getRow(4).getCell(26).getStringCellValue();
		return Bank_Name;
	}

	public static String get_Bank_Account_No()throws Exception {				
		String Bank_Account_No = "";
		Bank_Account_No=  Application_User_Details.getRow(4).getCell(27).getStringCellValue();
		return Bank_Account_No;
	}

	public static String get_Applicant_Travel_Application_ID()throws Exception {	
		String TravelApplicationID= null;
		TravelApplicationID= Application_User_Details.getRow(6).getCell(1).getStringCellValue();
		return TravelApplicationID;
	}

	

	
}
