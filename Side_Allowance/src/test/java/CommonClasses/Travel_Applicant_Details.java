package CommonClasses;

import java.sql.Date;
import java.time.LocalDate;

import org.apache.poi.ss.usermodel.Sheet;

import BaseSetup.DriverSetup;

public class Travel_Applicant_Details {

	Side_Allowance_ExcelFIleHandler ex = new Side_Allowance_ExcelFIleHandler();
	Sheet Application_User_Details = ex.Side_Allowance_AdminGetSheet("All_Users_Segment_Details");
	DriverSetup ds = new DriverSetup();

	// get_Applicantter methods for each variable
	public String get_Applicant_User_ID() throws Exception {
		
		String User_ID = (Application_User_Details.getRow(1).getCell(1).getStringCellValue()).split("@")[0]; 
		return User_ID;
	}

	public String get_Applicant_Today_Date()throws Exception {
		LocalDate currentDate = LocalDate.now();
		String Today_Date =ds.DateToString(currentDate); 
		return Today_Date;
	}

	public String get_Applicant_User_Name()throws Exception {		
		String User_Name = Application_User_Details.getRow(4).getCell(0).getStringCellValue(); 
		return User_Name;
	}

	public String get_Applicant_Branch_Name_()throws Exception {		
		String Branch_Name_ = Application_User_Details.getRow(4).getCell(1).getStringCellValue(); 
		return Branch_Name_;
	}

	public String get_Applicant_Grade()throws Exception {		
		String Grade = Application_User_Details.getRow(4).getCell(2).getStringCellValue(); 
		return Grade;
	}

	public String get_Applicant_Band()throws Exception {		
		String Band = Application_User_Details.getRow(4).getCell(3).getStringCellValue(); 
		return Band;
	}

	public String get_Applicant_Date_Of_Join()throws Exception {		
		String Date_Of_Join = Application_User_Details.getRow(4).getCell(4).getStringCellValue(); 
		return Date_Of_Join;
	}

	public String get_Applicant_Shift_Name()throws Exception {
		
		String Shift_Name = Application_User_Details.getRow(4).getCell(5).getStringCellValue(); 
		return Shift_Name;
	}

	public String get_Applicant_Designation()throws Exception {
		
		String Designation = Application_User_Details.getRow(4).getCell(6).getStringCellValue(); 
		return Designation;
	}

	public String get_Applicant_Monthly_CTC()throws Exception {
		
		String Monthly_CTC = Application_User_Details.getRow(4).getCell(7).getStringCellValue();
		return Monthly_CTC;
	}

	public String get_Applicant_Monthly_Basic()throws Exception {
		
		

		String Monthly_Basic = Application_User_Details.getRow(4).getCell(8).getStringCellValue(); 
		return Monthly_Basic;
	}

	public String get_Applicant_Monthly_Gross()throws Exception {
		
		String Monthly_Gross = Application_User_Details.getRow(4).getCell(9).getStringCellValue();
		return Monthly_Gross;
	}

	public String get_Applicant_Department()throws Exception {
		
		String Department = Application_User_Details.getRow(4).getCell(10).getStringCellValue(); 
		return Department;
	}

	public String get_Applicant_Employment_Type()throws Exception {
		 
		String Employment_Type = Application_User_Details.getRow(4).getCell(11).getStringCellValue();
		return Employment_Type;
	}

	public String get_Applicant_Category()throws Exception {
		 
		String Category = Application_User_Details.getRow(4).getCell(12).getStringCellValue(); 
		return Category;
	}

	public String get_Applicant_Sub_Branch()throws Exception {
		
		String Sub_Branch = Application_User_Details.getRow(4).getCell(13).getStringCellValue(); 
		return Sub_Branch;
	}

	public String get_Applicant_Gender()throws Exception {
		
		String Gender = Application_User_Details.getRow(4).getCell(14).getStringCellValue(); 
		return Gender;
	}

	public String get_Applicant_Reporting_Manager()throws Exception {
		
		String Reporting_Manager = Application_User_Details.getRow(4).getCell(15).getStringCellValue(); 
		return Reporting_Manager;
	}

	public String get_Applicant_Date_Of_Birth()throws Exception {
		
		String Date_Of_Birth = Application_User_Details.getRow(4).getCell(16).getStringCellValue(); 
		return Date_Of_Birth;
	}

	public String get_Applicant_Mobile_Number()throws Exception {
		
		String Mobile_Number = Application_User_Details.getRow(4).getCell(17).getStringCellValue();		
		return Mobile_Number;
	}

	public String get_Applicant_Email()throws Exception {
		
		String Email = Application_User_Details.getRow(4).getCell(18).getStringCellValue(); 
		return Email;
	}

	public String get_Applicant_Bussiness_Segment()throws Exception {
		
		String Bussiness_Segment = Application_User_Details.getRow(4).getCell(19).getStringCellValue();
		return Bussiness_Segment;
	}

	
	
}
