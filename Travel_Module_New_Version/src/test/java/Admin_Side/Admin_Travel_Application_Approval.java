package Admin_Side;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import org.apache.poi.ss.usermodel.Sheet;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import BaseSetup.DriverSetup;
import CommonClasses.TravelExcelFIleHandler;
import CommonClasses.Travel_Applicant_Details;

public class Admin_Travel_Application_Approval {

	static String FolderName = "Admin_Travel_Appli_Approval";
	static DriverSetup ds = new DriverSetup();
	static Travel_Applicant_Details tad = new Travel_Applicant_Details();
	static TravelExcelFIleHandler ex= new TravelExcelFIleHandler();


	@BeforeClass
	public static void FilesOpenBeforeClass() throws Exception {
		ex.TravelAdminFileOpen();
		ex.TravelAdvanceFileOpen();
		ex.TravelApplicationFileOpen();
		ex.TravelHelpDeskFileOpen();
		ex.TravelSettlementFileOpen();
	}	

	@AfterClass
	public static void FilesClosingAfterClass() throws Exception {
		ex.TravelAdminFileWrite();
		ex.TravelAdvanceFileWrite();
		ex.TravelApplicationFileWrite();
		ex.TravelHelpDeskFileWrite();
		ex.TravelSettlementFileWrite();


		ex.TravelAdminFileClose();
		ex.TravelAdvanceFileClose();
		ex.TravelApplicationFileClose();
		ex.TravelHelpDeskFileClose();
		ex.TravelSettlementFileClose();
	}


	@Test(priority = 1)
	public static void Admin_Travel_App_Approval_Login() throws Exception {

		Sheet Admin_Settings_Data = ex.TravelAdminGetSheet("Admin_Settings_Data");
		ds.ImpWait(4);

		String URL = Admin_Settings_Data.getRow(0).getCell(1).getStringCellValue();
		String AdminLoginID = Admin_Settings_Data.getRow(1).getCell(1).getStringCellValue();

		ds.getURL(URL);
		ds.idSendkeys("txtusename", AdminLoginID);
		ds.idSendkeys("txtpassword", "ultimatixh4m5#");
		ds.idClick("btnlogin");

		ds.idDropDownSelect("ctl00_ContentPlaceHolder1_left_Emp_Search", "Employee Code");


	}


	@Test(priority = 1,dependsOnMethods = "Admin_Travel_App_Approval_Login")
	public static void Admin_Travel_App_Approval_Duplication_Validation_and_Application_Selection() throws Exception {

		Sheet Application_User_Details = ex.TravelApplicationGetSheet("Application_User_Details");
		ds.ImpWait(4);

		List<String>totalTravelRecordsID = new ArrayList<String>();
		String TravelApplicationID= Application_User_Details.getRow(6).getCell(1).getStringCellValue();

		try {
			ds.xClick("//span[normalize-space()='Loan/Claim']");
			Thread.sleep(500);
			ds.xClick("//span[normalize-space()='Travel']");
			Thread.sleep(500);
			ds.xClick("//span[normalize-space()='Travel Approval']");
		} catch (Exception e) {
			ds.PageRefresh();
			Thread.sleep(500);
			ds.xClick("//span[normalize-space()='Loan/Claim']");
			Thread.sleep(500);
			ds.xClick("//span[normalize-space()='Travel']");
			Thread.sleep(500);
			ds.xClick("//span[normalize-space()='Travel Approval']");
		}

		ds.xClick("//span[normalize-space()='Pending']");

		int totalExistingTravelRecords=ds.xTotalRecords("//table[@id='tblrp']/tbody/tr")-1;

		for(int a=2;a<=totalExistingTravelRecords;a++) {
			String applicationID=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+a+"]/td[2]/a");			
			totalTravelRecordsID.add(applicationID);			
		}

		// duplication validation
		HashSet<String> set = new HashSet<>(totalTravelRecordsID);

		if (set.size() < totalTravelRecordsID.size()) {
			System.err.println("There are duplicates in the Travel Records");	            
			ds.makeRed("x", "//table[@id='tblrp']/tbody/tr/td[2]");
			ds.TakeScreenshotOnImage("Duplicate Travel Records was Generating in ESS travel Approver "+1+" Side","", FolderName);	            
		} else {
			System.out.println("There are No duplicates in the Travel Records in ESS travel Approver "+1+" Side");
		}

		for(int a=2;a<=totalExistingTravelRecords;a++) {
			String applicationID=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+a+"]/td[2]/a");			
			if(applicationID.equalsIgnoreCase(TravelApplicationID)) {
				ds.xClick("//table[@id='tblrp']/tbody/tr["+a+"]/td[2]/a");
				Assert.assertTrue(true);
				break;				
			}else if(a==totalExistingTravelRecords) {
				Assert.assertTrue(false);
			}			
		}		
	}


	@Test(priority = 1,dependsOnMethods = "Admin_Travel_App_Approval_Duplication_Validation_and_Application_Selection")
	public static void Admin_Travel_App_Approval_Travel_Applicant_Profile_Validation() throws Exception {

	ds.ImpWait(4);


		// User Profile Data at ApproverSide
		String EmployeeName = ds.idGetText("ctl00_ContentPlaceHolder3_txtEmpName");
		String ReportingMangerName = ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder3_ddlEmployeeSupervisor");
		String Band = ds.idGetText("ctl00_ContentPlaceHolder3_lblBandName");
		String BranchName = ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder3_ddlBranch");
		String Designation = ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder3_ddlDesig");
		String Department = ds.idGetText("ctl00_ContentPlaceHolder3_lblDepartmentName");
		String Grade = ds.idGetText("ctl00_ContentPlaceHolder3_lblGradeName");
		String EmpType = ds.idGetText("ctl00_ContentPlaceHolder3_lblTypeName");
		String BussSegment = ds.idGetText("ctl00_ContentPlaceHolder3_lblSegmentName");
		String VerticalName = ds.idGetText("ctl00_ContentPlaceHolder3_lblVerticalName");
		String SubVerticalName = ds.idGetText("ctl00_ContentPlaceHolder3_lblSubvertical");
		String Category = ds.idGetText("ctl00_ContentPlaceHolder3_lblCategoryName");
		String SubBranch = ds.idGetText("ctl00_ContentPlaceHolder3_lblSubBranchName");
		String ApplicationDate = ds.IDGetAttriVal("ctl00_ContentPlaceHolder3_txt_AppDate","value");

		// Expected User Profile Data		
		String Exp_EmployeeName = Travel_Applicant_Details.get_Applicant_User_Name();
		String Exp_EmployeeCode = Travel_Applicant_Details.get_Applicant_User_ID();
		String Exp_ReportingMangerName = Travel_Applicant_Details.get_Applicant_Reporting_Manager();
		String Exp_Band = Travel_Applicant_Details.get_Applicant_Band();
		String Exp_BranchName = Travel_Applicant_Details.get_Applicant_Branch_Name_();
		String Exp_Designation = Travel_Applicant_Details.get_Applicant_Designation();
		String Exp_Department = Travel_Applicant_Details.get_Applicant_Department();
		String Exp_Grade = Travel_Applicant_Details.get_Applicant_Grade();
		String Exp_EmpType = Travel_Applicant_Details.get_Applicant_Employment_Type();
		String Exp_Category = Travel_Applicant_Details.get_Applicant_Category();
		String Exp_SubBranch = Travel_Applicant_Details.get_Applicant_Sub_Branch();
		String Exp_BussSegment = Travel_Applicant_Details.get_Applicant_Bussiness_Segment();
		String Exp_VerticalName = Travel_Applicant_Details.get_Applicant_Vertical_Name();
		String Exp_SubVerticalName = Travel_Applicant_Details.get_Applicant_Sub_Vertical_Name();
		String Exp_ApplicationDate =Travel_Applicant_Details.get_Applicant_Today_Date();


		////////User Data Comparison

		boolean pic =false;
		String Issues ="";

		// EmployeeName Validation
		if( (EmployeeName.contains(Exp_EmployeeName)||(EmployeeName.contains(Exp_EmployeeCode)) && !EmployeeName.isEmpty()) || ( Exp_EmployeeName.startsWith("--") && EmployeeName.isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_txtEmpName");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_txtEmpName");
			Issues=Issues+"\n "+("Expected: "+Exp_EmployeeName+" Actual: "+EmployeeName);
		}

		// ReportingMangerName Validation
		if( ((Exp_ReportingMangerName.contains(ReportingMangerName)||ReportingMangerName.contains(Exp_ReportingMangerName)) && ! ReportingMangerName.isEmpty()) || ( Exp_ReportingMangerName.startsWith("--") && ReportingMangerName.isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_ddlEmployeeSupervisor");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_ddlEmployeeSupervisor");
			Issues=Issues+"\n "+("Expected: "+Exp_ReportingMangerName+" Actual: "+ReportingMangerName);
		}

		// Band Validation
		if( (Band.equalsIgnoreCase(Exp_Band)&& !Band .isEmpty()) || ( Exp_Band.startsWith("--") && Band .isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblBandName");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblBandName");
			Issues=Issues+"\n "+("Expected: "+Exp_Band+" Actual: "+Band);
		}

		// BranchName Validation
		if( (BranchName.equalsIgnoreCase(Exp_BranchName)&& !BranchName .isEmpty()) || ( Exp_BranchName.startsWith("--") && BranchName .isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_ddlBranch");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_ddlBranch");
			Issues=Issues+"\n "+("Expected: "+Exp_BranchName+" Actual: "+BranchName);
		}

		// Designation Validation
		if( (Designation.equalsIgnoreCase(Exp_Designation)&& ! Designation.isEmpty()) || ( Exp_Designation.startsWith("--") && Designation.isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_ddlDesig");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_ddlDesig");
			Issues=Issues+"\n "+("Expected: "+Exp_Designation+" Actual: "+Designation);
		}

		// Department Validation
		if( (Department.equalsIgnoreCase(Exp_Department)&& ! Department.isEmpty()) || ( Exp_Department.startsWith("--") && Department.isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblDepartmentName");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblDepartmentName");
			Issues=Issues+"\n "+("Expected: "+Exp_Department+" Actual: "+Department);
		}

		// Grade Validation
		if( (Grade.equalsIgnoreCase(Exp_Grade)&& ! Grade.isEmpty()) || ( Exp_Grade.startsWith("--") && Grade.isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblGradeName");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblGradeName");
			Issues=Issues+"\n "+("Expected: "+Exp_Grade+" Actual: "+Grade);
		}

		// EmpType Validation
		if( (EmpType.equalsIgnoreCase(Exp_EmpType)&& ! EmpType.isEmpty()) || ( Exp_EmpType.startsWith("--") && EmpType.isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblTypeName");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblTypeName");
			Issues=Issues+"\n "+("Expected: "+Exp_EmpType+" Actual: "+EmpType);
		}

		// BussSegment Validation
		if( (BussSegment.equalsIgnoreCase(Exp_BussSegment)&& ! BussSegment.isEmpty()) || ( Exp_BussSegment.startsWith("--") && BussSegment.isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblSegmentName");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblSegmentName");
			Issues=Issues+"\n "+("Expected: "+Exp_BussSegment+" Actual: "+BussSegment);
		}

		// VerticalName Validation
		if( (VerticalName.equalsIgnoreCase(Exp_VerticalName)&& ! VerticalName.isEmpty()) || ( Exp_VerticalName.startsWith("--") && VerticalName.isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblVerticalName");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblVerticalName");
			Issues=Issues+"\n "+("Expected: "+Exp_VerticalName+" Actual: "+VerticalName);
		}

		// SubVerticalName Validation
		if( (SubVerticalName.equalsIgnoreCase(Exp_SubVerticalName)&& ! SubVerticalName.isEmpty()) || ( Exp_SubVerticalName.startsWith("--") && SubVerticalName.isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblSubvertical");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblSubvertical");
			Issues=Issues+"\n "+("Expected: "+Exp_SubVerticalName+" Actual: "+SubVerticalName);
		}

		// Category Validation
		if( (Category.equalsIgnoreCase(Exp_Category)&& ! Category.isEmpty()) || ( Exp_Category.startsWith("--") && Category.isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblCategoryName");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblCategoryName");
			Issues=Issues+"\n "+("Expected: "+Exp_Category+" Actual: "+Category);
		}

		// SubBranch Validation
		if( (SubBranch.equalsIgnoreCase(Exp_SubBranch)&& ! SubBranch.isEmpty()) ||(Exp_SubBranch.startsWith("--") && SubBranch.isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblSubBranchName");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblSubBranchName");
			Issues=Issues+"\n "+("Expected: "+Exp_SubBranch+" Actual: "+SubBranch);
		}

		// ApplicationDate Validation
		if (ApplicationDate.equalsIgnoreCase(Exp_ApplicationDate)) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_txt_AppDate");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_txt_AppDate");
			Issues=Issues+"\n "+("Expected: "+Exp_ApplicationDate+" Actual: "+ApplicationDate);
		}

		if(pic==true) {
			ds.TakeScreenshotOnImage("User Profile data in Admin travel Approver side was not matching with Actual data ",Issues, FolderName);
		}

	}


	@Test(priority = 2,dependsOnMethods = "Admin_Travel_App_Approval_Duplication_Validation_and_Application_Selection")
	public static void Admin_Travel_App_Approval_Records_Validation() throws Exception {

		Sheet Admin_Approval = ex.TravelApplicationGetSheet("Admin_Approval");
		Sheet Travel_Application = ex.TravelApplicationGetSheet("Travel_Application");


		ds.ImpWait(4);

		int total_Travel_Records_Headers = ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail']//th");

		int Country_Column_No = 0;
		int From_To_Place_Column_No = 0;
		int Reason_Column_No = 0;
		int Instruct_By_Column_No = 0;
		int Project_Column_No = 0;
		int From_State_Column_No = 0;
		int From_City_Column_No = 0;	
		int To_State_Column_No = 0;
		int To_City_Column_No = 0;
		int Purpose_Column_No = 0;
		int From_Date_Column_No = 0;
		int Period_Column_No = 0;
		int To_Date_Column_No = 0;
		int Leave_Type_Column_No = 0;
		int Remarks_Column_No = 0;


		boolean Country_Column_Visible = false;
		boolean From_To_Place_Column_Visible = false;
		boolean Reason_Column_Visible = false;
		boolean Instruct_By_Column_Visible = false;
		boolean Project_Column_Visible = false;
		boolean From_State_Column_Visible = false;
		boolean From_City_Column_Visible = false;	
		boolean To_State_Column_Visible = false;
		boolean To_City_Column_Visible = false;
		boolean Purpose_Column_Visible = false;
		boolean From_Date_Column_Visible = false;
		boolean Period_Column_Visible = false;
		boolean To_Date_Column_Visible = false;
		boolean Leave_Type_Column_Visible = false;
		boolean Remarks_Column_Visible = false;



		for(int i=1; i<=total_Travel_Records_Headers; i++) {
			String HeaderName = ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail']//th["+i+"]");

			if(HeaderName.equalsIgnoreCase("From State")) {
				From_State_Column_No = i;
				From_State_Column_Visible = true;
			}
			if(HeaderName.equalsIgnoreCase("From City")) {
				From_City_Column_No = i;
				From_City_Column_Visible = true;
			}
			if(HeaderName.equalsIgnoreCase("To State")||HeaderName.equalsIgnoreCase("State")) {
				To_State_Column_No = i;
				To_State_Column_Visible = true;
			}
			if(HeaderName.equalsIgnoreCase("To City")||HeaderName.equalsIgnoreCase("City")) {
				To_City_Column_No = i;
				To_City_Column_Visible = true;
			}
			if(HeaderName.contains("Purpose")) {
				Purpose_Column_No = i;
				Purpose_Column_Visible = true;
			}
			if(HeaderName.contains("From Date") || HeaderName.contains("Departure Date")) {
				From_Date_Column_No = i;
				From_Date_Column_Visible = true;
			}
			if(HeaderName.contains("Period")) {
				Period_Column_No = i;
				Period_Column_Visible = true;
			}
			if(HeaderName.contains("To Date")) {
				To_Date_Column_No = i;
				To_Date_Column_Visible = true;
			}
			if(HeaderName.contains("Leave Type")) {
				Leave_Type_Column_No = i;
				Leave_Type_Column_Visible = true;
			}
			if(HeaderName.contains("Remarks")) {
				Remarks_Column_No = i;
				Remarks_Column_Visible = true;
			}


			if(HeaderName.contains("Country")) {
				Country_Column_Visible=true;
				Country_Column_No=i;
			}
			if(HeaderName.contains("From & To Place")) {
				From_To_Place_Column_Visible=true;
				From_To_Place_Column_No=i;
			}

			if(HeaderName.contains("Reason")) {
				Reason_Column_Visible=true;
				Reason_Column_No=i;
			}


			if(HeaderName.contains("Project")) {
				Project_Column_Visible=true;
				Project_Column_No=i;
			}

			if(HeaderName.contains("Instruct")) {
				Instruct_By_Column_Visible=true;
				Instruct_By_Column_No=i;
			}
		}




		// In excel sheet header details

		int Country_Cell = 1;
		int From_To_Place_Cell = 2;
		int From_State_Cell = 3;
		int From_City_Cell = 4;
		int To_State_Cell = 5;
		int To_City_Cell = 6;
		int Reason_Cell = 7;
		int Project_Cell = 8;		
		int Purpose_Cell = 9;
		int Instruct_By_Cell=10;
		int From_Date_Cell = 11;
		int Period_Cell = 12;
		int Remarks_Cell = 13;
		int To_Date_Cell = 14;

		int Expected_Total_Travel_Records=(int)Travel_Application.getRow(1).getCell(1).getNumericCellValue();
		int Actual_Total_Travel_Records = ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail']//tr[@class]");

		if(Expected_Total_Travel_Records==Actual_Total_Travel_Records) {
			ds.makeGreen("x", "//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail']//tr[@class]");
		}else{
			ds.makeRed("x", "//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail']//tr[@class]");
		}

		for(int i=1;i<=Actual_Total_Travel_Records;i++) {			

			String Issues="";
			boolean pic =false;

			String BaseXpath="//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail']//tr[@class]";

			if (Country_Column_Visible ==true){
				String Actual_Country = ds.XpGetText(BaseXpath+"["+i+"]/td["+Country_Column_No+"]//span");
				String Expected_Country = Travel_Application.getRow(2+i).getCell(Country_Cell).getStringCellValue();
				Admin_Approval.getRow(i+2).createCell(Country_Cell).setCellValue(Actual_Country);


				if(Actual_Country.equalsIgnoreCase(Expected_Country)) {
					ds.makeGreen("x", BaseXpath+"["+i+"]/td["+Country_Column_No+"]//span");
				}else{
					ds.makeRed("x", BaseXpath+"["+i+"]/td["+Country_Column_No+"]//span");
					pic =true;
					Issues = Issues+"\n"+ ("In "+i+" Record Country Details Missmatched,, Expected: "+Expected_Country+" and Actual :: Value: "+Actual_Country);
				}
			}

			if (From_To_Place_Column_Visible ==true){
				String Actual_From_To_Place = ds.XpGetText(BaseXpath+"["+i+"]/td["+From_To_Place_Column_No+"]//span");
				String Expected_From_To_Place = Travel_Application.getRow(2+i).getCell(From_To_Place_Cell).getStringCellValue();
				Admin_Approval.getRow(i+2).createCell(From_To_Place_Cell).setCellValue(Actual_From_To_Place);

				if(Actual_From_To_Place.equalsIgnoreCase(Expected_From_To_Place)) {
					ds.makeGreen("x", BaseXpath+"["+i+"]/td["+From_To_Place_Column_No+"]//span");
				}else{
					ds.makeRed("x", BaseXpath+"["+i+"]/td["+From_To_Place_Column_No+"]//span");
					pic =true;
					Issues = Issues+"\n"+ ("In "+i+" Record From_To_Place Details Missmatched,, Expected: "+Expected_From_To_Place+" and Actual :: Value: "+Actual_From_To_Place);
				}
			}
			if (Reason_Column_Visible ==true){
				String Actual_Reason = ds.XpGetText(BaseXpath+"["+i+"]/td["+Reason_Column_No+"]//span");
				String Expected_Reason = Travel_Application.getRow(2+i).getCell(Reason_Cell).getStringCellValue();
				Admin_Approval.getRow(i+2).createCell(Reason_Cell).setCellValue(Actual_Reason);

				if(Actual_Reason.equalsIgnoreCase(Expected_Reason)) {
					ds.makeGreen("x", BaseXpath+"["+i+"]/td["+Reason_Column_No+"]//span");
				}else{
					ds.makeRed("x", BaseXpath+"["+i+"]/td["+Reason_Column_No+"]//span");
					pic =true;
					Issues = Issues+"\n"+ ("In "+i+" Record Reason Details Missmatched,, Expected: "+Expected_Reason+" and Actual :: Value: "+Actual_Reason);
				}
			}
			if (Instruct_By_Column_Visible ==true){
				String Actual_Instruct_By = ds.XpGetText(BaseXpath+"["+i+"]/td["+Instruct_By_Column_No+"]//span");
				String Expected_Instruct_By = Travel_Application.getRow(2+i).getCell(Instruct_By_Cell).getStringCellValue();
				Admin_Approval.getRow(i+2).createCell(Instruct_By_Cell).setCellValue(Actual_Instruct_By);

				if(Actual_Instruct_By.equalsIgnoreCase(Expected_Instruct_By)) {
					ds.makeGreen("x", BaseXpath+"["+i+"]/td["+Instruct_By_Column_No+"]//span");
				}else{
					ds.makeRed("x", BaseXpath+"["+i+"]/td["+Instruct_By_Column_No+"]//span");
					pic =true;
					Issues = Issues+"\n"+ ("In "+i+" Record Instruct_By Details Missmatched,, Expected: "+Expected_Instruct_By+" and Actual :: Value: "+Actual_Instruct_By);
				}
			}
			if (Project_Column_Visible ==true){
				String Actual_Project = ds.XpGetText(BaseXpath+"["+i+"]/td["+Project_Column_No+"]//span");
				String Expected_Project = Travel_Application.getRow(2+i).getCell(Project_Cell).getStringCellValue();
				Admin_Approval.getRow(i+2).createCell(Project_Cell).setCellValue(Actual_Project);

				if(Actual_Project.equalsIgnoreCase(Expected_Project)) {
					ds.makeGreen("x", BaseXpath+"["+i+"]/td["+Project_Column_No+"]//span");
				}else{
					ds.makeRed("x", BaseXpath+"["+i+"]/td["+Project_Column_No+"]//span");
					pic =true;
					Issues = Issues+"\n"+ ("In "+i+" Record Project Details Missmatched,, Expected: "+Expected_Project+" and Actual :: Value: "+Actual_Project);
				}
			}
			if (From_State_Column_Visible ==true){
				String Actual_From_State = ds.XpGetText(BaseXpath+"["+i+"]/td["+From_State_Column_No+"]//span");
				String Expected_From_State = Travel_Application.getRow(2+i).getCell(From_State_Cell).getStringCellValue();
				Admin_Approval.getRow(i+2).createCell(From_State_Cell).setCellValue(Actual_From_State);

				if(Actual_From_State.equalsIgnoreCase(Expected_From_State)) {
					ds.makeGreen("x", BaseXpath+"["+i+"]/td["+From_State_Column_No+"]//span");
				}else{
					ds.makeRed("x", BaseXpath+"["+i+"]/td["+From_State_Column_No+"]//span");
					pic =true;
					Issues = Issues+"\n"+ ("In "+i+" Record From_State Details Missmatched,, Expected: "+Expected_From_State+" and Actual :: Value: "+Actual_From_State);
				}
			}
			if (From_City_Column_Visible ==true){
				String Actual_From_City = ds.XpGetText(BaseXpath+"["+i+"]/td["+From_City_Column_No+"]//span");
				String Expected_From_City = Travel_Application.getRow(2+i).getCell(From_City_Cell).getStringCellValue();
				Admin_Approval.getRow(i+2).createCell(From_City_Cell).setCellValue(Actual_From_City);

				if(Actual_From_City.equalsIgnoreCase(Expected_From_City)) {
					ds.makeGreen("x", BaseXpath+"["+i+"]/td["+From_City_Column_No+"]//span");
				}else{
					ds.makeRed("x", BaseXpath+"["+i+"]/td["+From_City_Column_No+"]//span");
					pic =true;
					Issues = Issues+"\n"+ ("In "+i+" Record From_City Details Missmatched,, Expected: "+Expected_From_City+" and Actual :: Value: "+Actual_From_City);
				}
			}	
			if (To_State_Column_Visible ==true){
				String Actual_To_State = ds.XpGetText(BaseXpath+"["+i+"]/td["+To_State_Column_No+"]//span");
				String Expected_To_State = Travel_Application.getRow(2+i).getCell(To_State_Cell).getStringCellValue();
				Admin_Approval.getRow(i+2).createCell(To_State_Cell).setCellValue(Actual_To_State);

				if(Actual_To_State.equalsIgnoreCase(Expected_To_State)) {
					ds.makeGreen("x", BaseXpath+"["+i+"]/td["+To_State_Column_No+"]//span");
				}else{
					ds.makeRed("x", BaseXpath+"["+i+"]/td["+To_State_Column_No+"]//span");
					pic =true;
					Issues = Issues+"\n"+ ("In "+i+" Record To_State Details Missmatched,, Expected: "+Expected_To_State+" and Actual :: Value: "+Actual_To_State);
				}
			}
			if (To_City_Column_Visible ==true){
				String Actual_To_City = ds.XpGetText(BaseXpath+"["+i+"]/td["+To_City_Column_No+"]//span");
				String Expected_To_City = Travel_Application.getRow(2+i).getCell(To_City_Cell).getStringCellValue();
				Admin_Approval.getRow(i+2).createCell(To_City_Cell).setCellValue(Actual_To_City);

				if(Actual_To_City.equalsIgnoreCase(Expected_To_City)) {
					ds.makeGreen("x", BaseXpath+"["+i+"]/td["+To_City_Column_No+"]//span");
				}else{
					ds.makeRed("x", BaseXpath+"["+i+"]/td["+To_City_Column_No+"]//span");
					pic =true;
					Issues = Issues+"\n"+ ("In "+i+" Record To_City Details Missmatched,, Expected: "+Expected_To_City+" and Actual :: Value: "+Actual_To_City);
				}
			}
			if (Purpose_Column_Visible ==true){
				String Actual_Purpose = ds.XpGetText(BaseXpath+"["+i+"]/td["+Purpose_Column_No+"]//span");
				String Expected_Purpose = Travel_Application.getRow(2+i).getCell(Purpose_Cell).getStringCellValue();
				Admin_Approval.getRow(i+2).createCell(Purpose_Cell).setCellValue(Actual_Purpose);

				if(Actual_Purpose.equalsIgnoreCase(Expected_Purpose)) {
					ds.makeGreen("x", BaseXpath+"["+i+"]/td["+Purpose_Column_No+"]//span");
				}else{
					ds.makeRed("x", BaseXpath+"["+i+"]/td["+Purpose_Column_No+"]//span");
					pic =true;
					Issues = Issues+"\n"+ ("In "+i+" Record Purpose Details Missmatched,, Expected: "+Expected_Purpose+" and Actual :: Value: "+Actual_Purpose);
				}
			}
			if (From_Date_Column_Visible ==true){
				String Actual_From_Date = ds.XpGetText(BaseXpath+"["+i+"]/td["+From_Date_Column_No+"]//span");
				String Expected_From_Date =  ds.DateToString(Travel_Application.getRow(2+i).getCell(From_Date_Cell).getDateCellValue());
				Admin_Approval.getRow(i+2).createCell(From_Date_Cell).setCellValue(Actual_From_Date);

				if(Actual_From_Date.equalsIgnoreCase(Expected_From_Date)) {
					ds.makeGreen("x", BaseXpath+"["+i+"]/td["+From_Date_Column_No+"]//span");
				}else{
					ds.makeRed("x", BaseXpath+"["+i+"]/td["+From_Date_Column_No+"]//span");
					pic =true;
					Issues = Issues+"\n"+ ("In "+i+" Record From_Date Details Missmatched,, Expected: "+Expected_From_Date+" and Actual :: Value: "+Actual_From_Date);
				}
			}
			if (Period_Column_Visible ==true){
				double Actual_Period =Double.valueOf( ds.XpGetText(BaseXpath+"["+i+"]/td["+Period_Column_No+"]//span"));
				double Expected_Period = Travel_Application.getRow(2+i).getCell(Period_Cell).getNumericCellValue();
				Admin_Approval.getRow(i+2).createCell(Period_Cell).setCellValue(Actual_Period);

				if(Actual_Period==(Expected_Period)) {
					ds.makeGreen("x", BaseXpath+"["+i+"]/td["+Period_Column_No+"]//span");
				}else{
					ds.makeRed("x", BaseXpath+"["+i+"]/td["+Period_Column_No+"]//span");
					pic =true;
					Issues = Issues+"\n"+ ("In "+i+" Record Period Details Missmatched,, Expected: "+Expected_Period+" and Actual :: Value: "+Actual_Period);
				}
			}
			if (To_Date_Column_Visible ==true){
				String Actual_To_Date = ds.XpGetText(BaseXpath+"["+i+"]/td["+To_Date_Column_No+"]//span");
				String Expected_To_Date = ds.DateToString(Travel_Application.getRow(2+i).getCell(To_Date_Cell).getDateCellValue());
				Admin_Approval.getRow(i+2).createCell(To_Date_Cell).setCellValue(Actual_To_Date);

				if(Actual_To_Date.equalsIgnoreCase(Expected_To_Date)) {
					ds.makeGreen("x", BaseXpath+"["+i+"]/td["+To_Date_Column_No+"]//span");
				}else{
					ds.makeRed("x", BaseXpath+"["+i+"]/td["+To_Date_Column_No+"]//span");
					pic =true;
					Issues = Issues+"\n"+ ("In "+i+" Record To_Date Details Missmatched,, Expected: "+Expected_To_Date+" and Actual :: Value: "+Actual_To_Date);
				}
			}
			if (Leave_Type_Column_Visible ==true){
				String Expected_Leave_Type = Admin_Approval.getRow(1).getCell(1).getStringCellValue();
				ds.xDropDownSelect((BaseXpath+"["+i+"]/td["+Leave_Type_Column_No+"]/select"), Expected_Leave_Type);
				String Actual_Leave_Type = ds.xGetDrpSelectedOption(BaseXpath+"["+i+"]/td["+Leave_Type_Column_No+"]/select");

				if(Actual_Leave_Type.equalsIgnoreCase(Expected_Leave_Type)) {
					ds.makeGreen("x", BaseXpath+"["+i+"]/td["+Leave_Type_Column_No+"]/select");
				}else{
					ds.makeRed("x", BaseXpath+"["+i+"]/td["+Leave_Type_Column_No+"]/select");
					pic =true;
					Issues = Issues+"\n"+ ("In "+i+" Record Leave_Type Details Missmatched,, Expected: "+Expected_Leave_Type+" and Actual :: Value: "+Actual_Leave_Type);
				}
			}
			if (Remarks_Column_Visible ==true){
				String Actual_Remarks = ds.XpGetText(BaseXpath+"["+i+"]/td["+Remarks_Column_No+"]//span");
				String Expected_Remarks = Travel_Application.getRow(2+i).getCell(Remarks_Cell).getStringCellValue();
				Admin_Approval.getRow(i+2).createCell(Remarks_Cell).setCellValue(Actual_Remarks);

				if(Actual_Remarks.equalsIgnoreCase(Expected_Remarks)) {
					ds.makeGreen("x", BaseXpath+"["+i+"]/td["+Remarks_Column_No+"]//span");
				}else{
					ds.makeRed("x", BaseXpath+"["+i+"]/td["+Remarks_Column_No+"]//span");
					pic =true;
					Issues = Issues+"\n"+ ("In "+i+" Record Remarks Details Missmatched,, Expected: "+Expected_Remarks+" and Actual :: Value: "+Actual_Remarks);
				}
			}

			if(pic==true) {
				ds.TakeScreenshotOnImage("In "+i+" Travel_App_Record Details Was Missmatched ",Issues, FolderName);
			}
		}
		ex.TravelApplicationFileWrite();
	}


	@Test(priority = 3,dependsOnMethods = "Admin_Travel_App_Approval_Duplication_Validation_and_Application_Selection")
	public static void Admin_Travel_App_Approval_Booking_Details_Validation() throws Exception {

		Sheet Admin_Approval = ex.TravelApplicationGetSheet("Admin_Approval");
		Sheet Travel_Application = ex.TravelApplicationGetSheet("Travel_Application");
		ds.ImpWait(4);

		boolean Booking_Details_Column_Visible = false;
		int Booking_Details_Column_No =0;

		int total_Travel_Records_Headers = ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail']//th");
		for(int i=1; i<=total_Travel_Records_Headers; i++) {
			String HeaderName = ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail']//th["+i+"]");

			if(HeaderName.contains("Booking Details")) {
				Booking_Details_Column_No = i;
				Booking_Details_Column_Visible = true;
			}
		}

		// Approver side Booking details Column Starts From
		int ApproverBookingDetailsColumn=15;

		String BaseXpath="//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail']//tr[@class='middle_table']";


		for(int i=1; i<=ds.xTotalRecords(BaseXpath); i++) {



			// Closing the Existing opened Travel booking details window
			try {
				ds.xClick("//span[@class='ui-button-icon ui-icon ui-icon-closethick']");
				Thread.sleep(250);
			} catch (Exception e) {			}

			if (Booking_Details_Column_Visible ==true){
				ds.xClick(BaseXpath+"["+i+"]/td["+Booking_Details_Column_No+"]//img[1]");



				int Travel_SNo_MapCell	=0;
				int ModeCell = 1;
				int Outer_DescriptionCell = 2;
				int Booking_Details_AvailabilityCell = 3;
				int FromPlace_HotelCityCell = 4;
				int ToPlace_HotelNameCell = 5;
				int BookingDate_DepartureDate_HotelCheckInDateCell = 6;
				int HotelCheckOutDateCell = 7;
				int PickUpAddress_BusName_TrainName_AirlineName_BillNoCell = 8;
				int DropAddress_BusNo_TrainNo_DescriptionCell = 9;
				int NoOfpersonCell = 10;
				int RemarksCell = 11;
				int HotelEarlyCheckInCell = 12;
				int HotelEarlyCheckInTimeCell = 13;
				int HotelEarlyCheckOutCell = 14;
				int HotelEarlyCheckOutTimeCell = 15;


				int totalBokingDetailsInExcelFile = (int)Travel_Application.getRow(14).getCell(1).getNumericCellValue();

				for(int a=1;a<=totalBokingDetailsInExcelFile;a++) {	
					int TravelMap = (int)Travel_Application.getRow(15+a).getCell(Travel_SNo_MapCell).getNumericCellValue();

					if(TravelMap==i ) {

						String Issues ="";
						boolean pic =false;

						String Expected_Mode = Travel_Application.getRow(15+a).getCell(ModeCell).getStringCellValue();
						String Expected_OuterDescription = Travel_Application.getRow(15+a).getCell(Outer_DescriptionCell).getStringCellValue();
						boolean Booking_Details_Availability = Travel_Application.getRow(15+a).getCell(Booking_Details_AvailabilityCell).getBooleanCellValue();
						String Xpath_Of_The_Record="";
						String Xpath_Of_The_Booking_Details=null;
						//boolean newXpath_Of_The_Booking_Details = false;

						String Actual_Mode = "";
						String Actual_OuterDescription = "";

						for(int xfind=2;xfind<=1000;xfind++) {
							ds.ImpWait(0);
							try {
								Xpath_Of_The_Record = "//table[@id='ctl00_ContentPlaceHolder3_Grv_Other']//tr["+(xfind)+"]";								
								Xpath_Of_The_Booking_Details = "//table[@id='ctl00_ContentPlaceHolder3_Grv_Other']//tr["+(xfind+1)+"]";
								Actual_Mode = ds.XpGetText(Xpath_Of_The_Record+"/td[2]/span");
								Actual_OuterDescription = ds.XpGetText(Xpath_Of_The_Record+"/td[3]//span");
							}catch (Exception e) {			}

							if(Actual_Mode.equalsIgnoreCase(Expected_Mode) && Actual_OuterDescription.contains(Expected_OuterDescription)) {
								break;
							}
						}
						ds.ImpWait(3);

						if(Expected_Mode.equalsIgnoreCase(Actual_Mode)) {
							ds.makeGreen("x", Xpath_Of_The_Record+"/td[2]/span");
						}else {							
							ds.makeRed("x", Xpath_Of_The_Record+"/td[2]/span");
							Issues = Issues+"\n"+ ("In "+i+" Travel Mode Details "+a+" Booking details was not showing Properly,, Expected_Mode: "+Expected_Mode+" Actual_Mode: "+Actual_Mode);
						}

						if(Actual_OuterDescription.contains(Expected_OuterDescription)) {
							ds.makeGreen("x", Xpath_Of_The_Record+"/td[3]//span");
						}else {
							System.out.println("Expected :: Description: "+ Expected_OuterDescription+"Actual :: Description: "+Actual_OuterDescription);
							ds.makeRed("x", Xpath_Of_The_Record+"/td[3]//span");
							Issues = Issues+"\n"+ ("In "+i+" Travel Mode Details "+a+" Booking details was not showing Properly,, Expected_Description: "+Expected_OuterDescription+" Actual_Description: "+Actual_OuterDescription);

						}

						//// Storing the Approver approved travel Application Details
						ApproverBookingDetailsColumn++; // creating the cell 

						Admin_Approval.createRow(ApproverBookingDetailsColumn);
						Admin_Approval.getRow(ApproverBookingDetailsColumn).createCell(Travel_SNo_MapCell).setCellValue(ApproverBookingDetailsColumn-15);
						Admin_Approval.getRow(ApproverBookingDetailsColumn).createCell(ModeCell).setCellValue(Actual_Mode);
						Admin_Approval.getRow(ApproverBookingDetailsColumn).createCell(Outer_DescriptionCell).setCellValue(Actual_OuterDescription);
						Admin_Approval.getRow(ApproverBookingDetailsColumn).createCell(Travel_SNo_MapCell).setCellValue(i);

						//// Booking details validations if false
						if(Booking_Details_Availability==false) {
							boolean bookingDetailsOff = ds.xDisplayed((Xpath_Of_The_Booking_Details+"//tr[1]/td["+5+"]/span[2]"));
							if(bookingDetailsOff==true) {
								ds.makeRed("x", Xpath_Of_The_Booking_Details);
								pic=true;
								Issues = ("Not added the booking details in "+i+" travel record for "+Actual_Mode+" Travel Mode Details, but still showing the booking details ");
								ds.TakeScreenshotOnImage(Issues, "", FolderName);
								Issues ="";
								Admin_Approval.getRow(ApproverBookingDetailsColumn).createCell(Booking_Details_AvailabilityCell).setCellValue("Failed, Showing the Details");

							}else {
								Admin_Approval.getRow(ApproverBookingDetailsColumn).createCell(Booking_Details_AvailabilityCell).setCellValue("Passed, Not Showing the Details");
							}
						}

						// All Actual Values
						String Actual_ToPlace_HotelName  = "";
						String Actual_FromPlace_HotelCity  = "";
						String Actual_BookingDate_DepartureDate_HotelCheckInDate  = "";
						String Actual_HotelCheckOutDate  =  "";
						int Actual_NoOfperson  =  0;
						String Actual_Remarks  =  "";							
						String Actual_HotelEarlyCheckIn  =  "";
						String Actual_HotelEarlyCheckOut  =  "";
						String Actual_HotelEarlyCheckInTime  =  "";								
						String Actual_HotelEarlyCheckOutTime  = "";
						String Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo= "";
						String Actual_DropAddress_BusNo_TrainNo_Description= "";

						//// Booking details validations if true
						if(Booking_Details_Availability==true) {
							Issues = "";
							pic =false;

							// Booking Details Validation
							String BookingMode=ds.XpGetText(Xpath_Of_The_Booking_Details+"//tr/td[1]");							

							String bookingMode="";

							if(BookingMode.contains("Cab")) {bookingMode="Cab";}
							else if(BookingMode.contains("Auto")) {bookingMode="Auto";}
							else if(BookingMode.contains("Bus")) {bookingMode="Bus";}
							else if(BookingMode.contains("Train")) {bookingMode="Train";}						
							else if(BookingMode.contains("Hotel")) {bookingMode="Hotel";}						
							else if(BookingMode.contains("Flight")) {bookingMode="Flight";}
							else if(BookingMode.contains("Other")) {bookingMode="Other";}


							switch (bookingMode) {

							//// TODO Validation Of Cab Details
							case ("Cab"): {
								int FromPlace_HotelCityColumn = 1;
								int ToPlace_HotelNameColumn = 1;
								int BookingDate_DepartureDate_HotelCheckInDateColumn = 1;
								int PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn = 1;
								int DropAddress_BusNo_TrainNo_DescriptionColumn = 1;
								int NoOfpersonColumn = 1;
								int RemarksColumn = 1;

								boolean ToPlace_HotelName_Visible = false;
								boolean FromPlace_HotelCity_Visible = false;
								boolean BookingDate_DepartureDate_HotelCheckInDate_Visible = false;
								boolean NoOfperson_Visible = false;
								boolean Remarks_Visible = false;
								boolean PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible = false;
								boolean DropAddress_BusNo_TrainNo_Description_Visible = false;


								int total_detailsTabs = ds.xTotalRecords(Xpath_Of_The_Booking_Details+ "//tr[1]/td");
								for(int TabDetail=2;TabDetail<=total_detailsTabs;TabDetail++) {

									String TabName=ds.XpGetText(Xpath_Of_The_Booking_Details+ "//tr[1]/td["+TabDetail+"]//span[1]");

									if(TabName.contains("From")||TabName.contains("From Place")) {
										FromPlace_HotelCityColumn=TabDetail;
										FromPlace_HotelCity_Visible = true;
									}
									if(TabName.contains("To")||TabName.contains("To Place")) {
										ToPlace_HotelNameColumn=TabDetail;
										ToPlace_HotelName_Visible = true;
									}
									if(TabName.contains("Booking Date")) {
										BookingDate_DepartureDate_HotelCheckInDateColumn=TabDetail;
										BookingDate_DepartureDate_HotelCheckInDate_Visible = true;
									}
									if(TabName.contains("Pick Up Address")) {
										PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn=TabDetail;
										PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible = true;
									}
									if(TabName.contains("Drop Address")) {
										DropAddress_BusNo_TrainNo_DescriptionColumn=TabDetail;
										DropAddress_BusNo_TrainNo_Description_Visible = true;
									}
									if(TabName.contains("Adult")||TabName.contains("No of person")) {
										NoOfpersonColumn=TabDetail;
										NoOfperson_Visible = true;
									}
									if(TabName.contains("Remarks")) {
										RemarksColumn=TabDetail;
										Remarks_Visible = true;
									}
								}

								if( ToPlace_HotelName_Visible == false||  FromPlace_HotelCity_Visible == false||  BookingDate_DepartureDate_HotelCheckInDate_Visible == false||  NoOfperson_Visible == false|| Remarks_Visible == false||  PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible == false||DropAddress_BusNo_TrainNo_Description_Visible == false) {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[1]");ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td//span[1]");
									Issues = Issues+"\n "+"Not showing Related tab details for "+bookingMode+" Travel MOde in "+i+" Travel Record"; 
									pic =true;
								}


								if(FromPlace_HotelCity_Visible ==true ){
									String Expected_FromPlace_HotelCity = Travel_Application.getRow(15 + a)
											.getCell(FromPlace_HotelCityCell).getStringCellValue();
									Actual_FromPlace_HotelCity = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + FromPlace_HotelCityColumn + "]/span[2]");

									if (Actual_FromPlace_HotelCity.contains(Expected_FromPlace_HotelCity)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ FromPlace_HotelCityColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ FromPlace_HotelCityColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_FromPlace_HotelCity + ", Actual "
												+ Actual_FromPlace_HotelCity);
										pic = true;
									}
								}

								if(ToPlace_HotelName_Visible ==true ){

									String Expected_ToPlace_HotelName = Travel_Application.getRow(15 + a)
											.getCell(ToPlace_HotelNameCell).getStringCellValue();
									Actual_ToPlace_HotelName = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + ToPlace_HotelNameColumn + "]/span[2]");

									if (Actual_ToPlace_HotelName.contains(Expected_ToPlace_HotelName)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ ToPlace_HotelNameColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ ToPlace_HotelNameColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_ToPlace_HotelName + ", Actual "
												+ Actual_ToPlace_HotelName);
										pic = true;
									}
								}

								if(BookingDate_DepartureDate_HotelCheckInDate_Visible ==true ){
									String Expected_BookingDate_DepartureDate_HotelCheckInDate = ds.DateToString(
											Travel_Application.getRow(15 + a).getCell(BookingDate_DepartureDate_HotelCheckInDateCell).getDateCellValue());
									Actual_BookingDate_DepartureDate_HotelCheckInDate = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
									if (Actual_BookingDate_DepartureDate_HotelCheckInDate
											.contains(Expected_BookingDate_DepartureDate_HotelCheckInDate)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_BookingDate_DepartureDate_HotelCheckInDate
												+ ", Actual " + Actual_BookingDate_DepartureDate_HotelCheckInDate);
										pic = true;
									}
								}

								if(PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible ==true ){
									String Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo = Travel_Application.getRow(15 + a)
											.getCell(PickUpAddress_BusName_TrainName_AirlineName_BillNoCell).getStringCellValue();
									Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");

									if (Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo
											.contains(Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected "
												+ Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo + ", Actual "
												+ Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo);
										pic = true;
									}
								}

								if(DropAddress_BusNo_TrainNo_Description_Visible ==true ){
									String Expected_DropAddress_BusNo_TrainNo_Description = Travel_Application.getRow(15 + a)
											.getCell(DropAddress_BusNo_TrainNo_DescriptionCell).getStringCellValue();
									Actual_DropAddress_BusNo_TrainNo_Description = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");

									if (Actual_DropAddress_BusNo_TrainNo_Description
											.contains(Expected_DropAddress_BusNo_TrainNo_Description)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_DropAddress_BusNo_TrainNo_Description
												+ ", Actual " + Actual_DropAddress_BusNo_TrainNo_Description);
										pic = true;
									}
								}


								if(NoOfperson_Visible ==true ){
									int Expected_NoOfperson = (int) Travel_Application.getRow(15 + a).getCell(NoOfpersonCell).getNumericCellValue();
									Actual_NoOfperson = Integer.valueOf(ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn + "]/span[2]"));

									if (Actual_NoOfperson == (Expected_NoOfperson)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
												+ "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
												+ "]/span[2]");
										Issues = Issues+"\n "+(
												"Expected " + Expected_NoOfperson + ", Actual " + Actual_NoOfperson);
										pic = true;
									}
								}

								if(Remarks_Visible ==true ){
									String Expected_Remarks = Travel_Application.getRow(15 + a).getCell(RemarksCell).getStringCellValue();
									Actual_Remarks = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");

									if (Actual_Remarks.contains(Expected_Remarks)) {
										ds.makeGreen("x",
												Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
									} else {
										ds.makeRed("x",
												Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_Remarks + ", Actual " + Actual_Remarks);
										pic = true;
									}
								}


								if (pic == true) {
									Issues = Issues + "\n " + ("In " + i + " Travel records the booking details for "+ bookingMode + " was not showing Properly");
								}

								break;
							}

							//// TODO Validation Of Bus Details
							case ("Bus"): {
								int FromPlace_HotelCityColumn = 1;
								int ToPlace_HotelNameColumn = 1;
								int PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn = 1;
								int DropAddress_BusNo_TrainNo_DescriptionColumn = 1;
								int BookingDate_DepartureDate_HotelCheckInDateColumn = 1;
								int NoOfpersonColumn = 1;
								int RemarksColumn = 1;


								boolean  FromPlace_HotelCity_Visible =false;
								boolean  ToPlace_HotelName_Visible =false;
								boolean  PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible =false;
								boolean  DropAddress_BusNo_TrainNo_Description_Visible =false;
								boolean  BookingDate_DepartureDate_HotelCheckInDate_Visible =false;
								boolean  NoOfperson_Visible =false;
								boolean  Remarks_Visible =false;

								int total_detailsTabs = ds.xTotalRecords(Xpath_Of_The_Booking_Details+ "//tr[1]/td");
								for(int TabDetail=2;TabDetail<=total_detailsTabs;TabDetail++) {

									String TabName=ds.XpGetText(Xpath_Of_The_Booking_Details+ "//tr[1]/td["+TabDetail+"]//span[1]");

									if(TabName.contains("From")||TabName.contains("From Place")) {
										FromPlace_HotelCityColumn=TabDetail;
										FromPlace_HotelCity_Visible = true;
									}
									if(TabName.contains("To")||TabName.contains("To Place")) {
										ToPlace_HotelNameColumn=TabDetail;
										ToPlace_HotelName_Visible = true;
									}
									if(TabName.contains("Booking")||TabName.contains("Departure")) {
										BookingDate_DepartureDate_HotelCheckInDateColumn=TabDetail;
										BookingDate_DepartureDate_HotelCheckInDate_Visible = true;
									}
									if(TabName.contains("Name")) {
										PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn=TabDetail;
										PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible = true;
									}
									if(TabName.contains("No")) {
										DropAddress_BusNo_TrainNo_DescriptionColumn=TabDetail;
										DropAddress_BusNo_TrainNo_Description_Visible = true;
									}
									if(TabName.contains("Adult")||TabName.contains("No of person")) {
										NoOfpersonColumn=TabDetail;
										NoOfperson_Visible = true;
									}
									if(TabName.contains("Remarks")) {
										RemarksColumn=TabDetail;
										Remarks_Visible = true;
									}
								}

								if( ToPlace_HotelName_Visible == false||  FromPlace_HotelCity_Visible == false||  BookingDate_DepartureDate_HotelCheckInDate_Visible == false||  NoOfperson_Visible == false|| Remarks_Visible == false||  PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible == false||DropAddress_BusNo_TrainNo_Description_Visible == false) {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[1]");ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td//span[1]");
									Issues = Issues+"\n "+"Not showing Related tab details for "+bookingMode+" Travel MOde in "+i+" Travel Record"; 
									pic =true;
								}



								if(FromPlace_HotelCity_Visible == true){
									String Expected_FromPlace_HotelCity = Travel_Application.getRow(15 + a)
											.getCell(FromPlace_HotelCityCell).getStringCellValue();
									Actual_FromPlace_HotelCity = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + FromPlace_HotelCityColumn + "]/span[2]");

									if (Actual_FromPlace_HotelCity.contains(Expected_FromPlace_HotelCity)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ FromPlace_HotelCityColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ FromPlace_HotelCityColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_FromPlace_HotelCity + ", Actual "
												+ Actual_FromPlace_HotelCity);
										pic = true;
									}
								}


								if(ToPlace_HotelName_Visible == true){
									String Expected_ToPlace_HotelName = Travel_Application.getRow(15 + a)
											.getCell(ToPlace_HotelNameCell).getStringCellValue();
									Actual_ToPlace_HotelName = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + ToPlace_HotelNameColumn + "]/span[2]");

									if (Actual_ToPlace_HotelName.contains(Expected_ToPlace_HotelName)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ ToPlace_HotelNameColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ ToPlace_HotelNameColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_ToPlace_HotelName + ", Actual "
												+ Actual_ToPlace_HotelName);
										pic = true;
									}
								}


								if(PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible == true){
									String Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo = Travel_Application.getRow(15 + a)
											.getCell(PickUpAddress_BusName_TrainName_AirlineName_BillNoCell).getStringCellValue();
									Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");

									if (Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo
											.contains(Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected "
												+ Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo + ", Actual "
												+ Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo);
										pic = true;
									}
								}


								if(DropAddress_BusNo_TrainNo_Description_Visible == true){
									String Expected_DropAddress_BusNo_TrainNo_Description = Travel_Application.getRow(15 + a)
											.getCell(DropAddress_BusNo_TrainNo_DescriptionCell).getStringCellValue();
									Actual_DropAddress_BusNo_TrainNo_Description = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");


									if (Actual_DropAddress_BusNo_TrainNo_Description
											.contains(Expected_DropAddress_BusNo_TrainNo_Description)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_DropAddress_BusNo_TrainNo_Description
												+ ", Actual " + Actual_DropAddress_BusNo_TrainNo_Description);
										pic = true;
									}
								}


								if(BookingDate_DepartureDate_HotelCheckInDate_Visible == true){
									String Expected_BookingDate_DepartureDate_HotelCheckInDate = ds.DateToString(
											Travel_Application.getRow(15 + a).getCell(BookingDate_DepartureDate_HotelCheckInDateCell).getDateCellValue());
									Actual_BookingDate_DepartureDate_HotelCheckInDate = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");


									if (Actual_BookingDate_DepartureDate_HotelCheckInDate
											.contains(Expected_BookingDate_DepartureDate_HotelCheckInDate)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_BookingDate_DepartureDate_HotelCheckInDate
												+ ", Actual " + Actual_BookingDate_DepartureDate_HotelCheckInDate);
										pic = true;
									}
								}


								if(NoOfperson_Visible == true){
									int Expected_NoOfperson = (int) Travel_Application.getRow(15 + a).getCell(NoOfpersonCell).getNumericCellValue();
									Actual_NoOfperson = Integer.valueOf(ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn + "]/span[2]"));

									if (Actual_NoOfperson == (Expected_NoOfperson)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
												+ "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
												+ "]/span[2]");
										Issues = Issues+"\n "+(
												"Expected " + Expected_NoOfperson + ", Actual " + Actual_NoOfperson);
										pic = true;
									}
								}

								if(Remarks_Visible == true){
									String Expected_Remarks = Travel_Application.getRow(15 + a).getCell(RemarksCell).getStringCellValue();
									Actual_Remarks = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");

									if (Actual_Remarks.contains(Expected_Remarks)) {
										ds.makeGreen("x",
												Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
									} else {
										ds.makeRed("x",
												Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_Remarks + ", Actual " + Actual_Remarks);
										pic = true;
									}
								}


								// Booking details validations


								if (pic == true) {
									Issues = Issues + "\n " + ("In " + i + " Travel records the booking details for "+ bookingMode + " was showing Wrong in Settlement Application Approval ");
								}

								break;
							}

							//// TODO Validation Of Train Details
							case ("Train"): {
								int FromPlace_HotelCityColumn = 1;
								int ToPlace_HotelNameColumn = 1;
								int PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn = 1;
								int DropAddress_BusNo_TrainNo_DescriptionColumn = 1;
								int BookingDate_DepartureDate_HotelCheckInDateColumn = 1;
								int NoOfpersonColumn = 1;
								int RemarksColumn = 1;

								boolean FromPlace_HotelCity_Visible = false;
								boolean ToPlace_HotelName_Visible = false;
								boolean PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible = false;
								boolean DropAddress_BusNo_TrainNo_Description_Visible = false;
								boolean BookingDate_DepartureDate_HotelCheckInDate_Visible = false;
								boolean NoOfperson_Visible = false;
								boolean Remarks_Visible = false;

								int total_detailsTabs = ds.xTotalRecords(Xpath_Of_The_Booking_Details+ "//tr[1]/td");
								for(int TabDetail=2;TabDetail<=total_detailsTabs;TabDetail++) {

									String TabName=ds.XpGetText(Xpath_Of_The_Booking_Details+ "//tr[1]/td["+TabDetail+"]//span[1]");

									if(TabName.contains("From")||TabName.contains("From Place")) {
										FromPlace_HotelCityColumn=TabDetail;
										FromPlace_HotelCity_Visible=true;

									}
									if(TabName.contains("To")||TabName.contains("To Place")) {
										ToPlace_HotelNameColumn=TabDetail;
										ToPlace_HotelName_Visible=true;
									}
									if(TabName.contains("Booking")||TabName.contains("Departure")) {
										BookingDate_DepartureDate_HotelCheckInDateColumn=TabDetail;
										BookingDate_DepartureDate_HotelCheckInDate_Visible=true;
									}
									if(TabName.contains("Name")) {
										PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn=TabDetail;
										PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible=true;
									}
									if(TabName.contains("No")) {
										DropAddress_BusNo_TrainNo_DescriptionColumn=TabDetail;
										DropAddress_BusNo_TrainNo_Description_Visible=true;
									}
									if(TabName.contains("Adult")||TabName.contains("No of person")) {
										NoOfpersonColumn=TabDetail;
										NoOfperson_Visible=true;
									}
									if(TabName.contains("Remarks")) {
										RemarksColumn=TabDetail;
										Remarks_Visible=true;
									}
								}

								if( ToPlace_HotelName_Visible == false||  FromPlace_HotelCity_Visible == false||  BookingDate_DepartureDate_HotelCheckInDate_Visible == false||  NoOfperson_Visible == false|| Remarks_Visible == false||  PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible == false||DropAddress_BusNo_TrainNo_Description_Visible == false) {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[1]");ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td//span[1]");
									Issues = Issues+"\n "+"Not showing Related tab details for "+bookingMode+" Travel MOde in "+i+" Travel Record"; 
									pic =true;
								}


								if(FromPlace_HotelCity_Visible == true){
									String Expected_FromPlace_HotelCity = Travel_Application.getRow(15 + a)
											.getCell(FromPlace_HotelCityCell).getStringCellValue();
									Actual_FromPlace_HotelCity = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + FromPlace_HotelCityColumn + "]/span[2]");

									if (Actual_FromPlace_HotelCity.contains(Expected_FromPlace_HotelCity)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ FromPlace_HotelCityColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ FromPlace_HotelCityColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_FromPlace_HotelCity + ", Actual "
												+ Actual_FromPlace_HotelCity);
										pic = true;
									}
								}

								if(ToPlace_HotelName_Visible == true){
									String Expected_ToPlace_HotelName = Travel_Application.getRow(15 + a)
											.getCell(ToPlace_HotelNameCell).getStringCellValue();
									Actual_ToPlace_HotelName = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + ToPlace_HotelNameColumn + "]/span[2]");

									if (Actual_ToPlace_HotelName.contains(Expected_ToPlace_HotelName)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ ToPlace_HotelNameColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ ToPlace_HotelNameColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_ToPlace_HotelName + ", Actual "
												+ Actual_ToPlace_HotelName);
										pic = true;
									}
								}

								if(PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible == true){
									String Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo = Travel_Application.getRow(15 + a)
											.getCell(PickUpAddress_BusName_TrainName_AirlineName_BillNoCell).getStringCellValue();
									Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");

									if (Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo
											.contains(Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected "
												+ Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo + ", Actual "
												+ Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo);
										pic = true;
									}
								}

								if(DropAddress_BusNo_TrainNo_Description_Visible == true){
									String Expected_DropAddress_BusNo_TrainNo_Description = Travel_Application.getRow(15 + a)
											.getCell(DropAddress_BusNo_TrainNo_DescriptionCell).getStringCellValue();
									Actual_DropAddress_BusNo_TrainNo_Description = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");


									if (Actual_DropAddress_BusNo_TrainNo_Description
											.contains(Expected_DropAddress_BusNo_TrainNo_Description)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_DropAddress_BusNo_TrainNo_Description
												+ ", Actual " + Actual_DropAddress_BusNo_TrainNo_Description);
										pic = true;
									}
								}

								if(BookingDate_DepartureDate_HotelCheckInDate_Visible == true){
									String Expected_BookingDate_DepartureDate_HotelCheckInDate = ds.DateToString(
											Travel_Application.getRow(15 + a).getCell(BookingDate_DepartureDate_HotelCheckInDateCell).getDateCellValue());
									Actual_BookingDate_DepartureDate_HotelCheckInDate = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");


									if (Actual_BookingDate_DepartureDate_HotelCheckInDate
											.contains(Expected_BookingDate_DepartureDate_HotelCheckInDate)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_BookingDate_DepartureDate_HotelCheckInDate
												+ ", Actual " + Actual_BookingDate_DepartureDate_HotelCheckInDate);
										pic = true;
									}
								}

								if(NoOfperson_Visible == true){
									int Expected_NoOfperson = (int) Travel_Application.getRow(15 + a).getCell(NoOfpersonCell).getNumericCellValue();
									Actual_NoOfperson = Integer.valueOf(ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn + "]/span[2]"));

									if (Actual_NoOfperson == (Expected_NoOfperson)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
												+ "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
												+ "]/span[2]");
										Issues = Issues+"\n "+(
												"Expected " + Expected_NoOfperson + ", Actual " + Actual_NoOfperson);
										pic = true;
									}
								}

								if(Remarks_Visible == true){
									String Expected_Remarks = Travel_Application.getRow(15 + a).getCell(RemarksCell).getStringCellValue();
									Actual_Remarks = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");

									if (Actual_Remarks.contains(Expected_Remarks)) {
										ds.makeGreen("x",
												Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
									} else {
										ds.makeRed("x",
												Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_Remarks + ", Actual " + Actual_Remarks);
										pic = true;
									}
								}




								if (pic == true) {
									Issues = Issues + "\n " + ("In " + i + " Travel records the booking details for "
											+ bookingMode + " was showing Wrong in Settlement Application Approval ");
								}

								break;
							}

							//// TODO Validation Of Flight Details
							case ("Flight"): {
								int FromPlace_HotelCityColumn =1;
								int ToPlace_HotelNameColumn = 1;
								int PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn = 1;
								int BookingDate_DepartureDate_HotelCheckInDateColumn = 1;
								int NoOfpersonColumn = 1;
								int RemarksColumn = 1;


								boolean FromPlace_HotelCity_Visible = false;
								boolean ToPlace_HotelName_Visible = false;
								boolean PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible = false;
								boolean BookingDate_DepartureDate_HotelCheckInDate_Visible = false;
								boolean NoOfperson_Visible = false;
								boolean Remarks_Visible = false;

								int total_detailsTabs = ds.xTotalRecords(Xpath_Of_The_Booking_Details+ "//tr[1]/td");
								for(int TabDetail=2;TabDetail<=total_detailsTabs;TabDetail++) {

									String TabName=ds.XpGetText(Xpath_Of_The_Booking_Details+ "//tr[1]/td["+TabDetail+"]//span[1]");
									if(TabName.contains("From")||TabName.contains("From Place")) {
										FromPlace_HotelCityColumn=TabDetail;
										FromPlace_HotelCity_Visible=true;

									}
									if(TabName.contains("To")||TabName.contains("To Place")) {
										ToPlace_HotelNameColumn=TabDetail;
										ToPlace_HotelName_Visible=true;
									}
									if(TabName.contains("Booking")||TabName.contains("Departure")) {
										BookingDate_DepartureDate_HotelCheckInDateColumn=TabDetail;
										BookingDate_DepartureDate_HotelCheckInDate_Visible=true;
									}
									if(TabName.contains("Name")) {
										PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn=TabDetail;
										PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible=true;
									}

									if(TabName.contains("Adult")||TabName.contains("No of person")) {
										NoOfpersonColumn=TabDetail;
										NoOfperson_Visible=true;
									}
									if(TabName.contains("Remarks")) {
										RemarksColumn=TabDetail;
										Remarks_Visible=true;
									}
								}

								if( ToPlace_HotelName_Visible == false||  FromPlace_HotelCity_Visible == false||  BookingDate_DepartureDate_HotelCheckInDate_Visible == false||  NoOfperson_Visible == false|| Remarks_Visible == false||  PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible == false) {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[1]");ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td//span[1]");
									Issues = Issues+"\n "+"Not showing Related tab details for "+bookingMode+" Travel MOde in "+i+" Travel Record"; pic =true;
								}

								if(FromPlace_HotelCity_Visible == true){
									String Expected_FromPlace_HotelCity = Travel_Application.getRow(15 + a)
											.getCell(FromPlace_HotelCityCell).getStringCellValue();
									Actual_FromPlace_HotelCity = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + FromPlace_HotelCityColumn + "]/span[2]");

									if (Actual_FromPlace_HotelCity.contains(Expected_FromPlace_HotelCity)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ FromPlace_HotelCityColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ FromPlace_HotelCityColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_FromPlace_HotelCity + ", Actual "
												+ Actual_FromPlace_HotelCity);
										pic = true;
									}
								}

								if(ToPlace_HotelName_Visible == true){
									String Expected_ToPlace_HotelName = Travel_Application.getRow(15 + a)
											.getCell(ToPlace_HotelNameCell).getStringCellValue();
									Actual_ToPlace_HotelName = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + ToPlace_HotelNameColumn + "]/span[2]");

									if (Actual_ToPlace_HotelName.contains(Expected_ToPlace_HotelName)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ ToPlace_HotelNameColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ ToPlace_HotelNameColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_ToPlace_HotelName + ", Actual "
												+ Actual_ToPlace_HotelName);
										pic = true;
									}
								}

								if(PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible == true){
									String Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo = Travel_Application.getRow(15 + a)
											.getCell(PickUpAddress_BusName_TrainName_AirlineName_BillNoCell).getStringCellValue();
									Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");

									if (Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo
											.contains(Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected "
												+ Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo + ", Actual "
												+ Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo);
										pic = true;
									}
								}


								if(BookingDate_DepartureDate_HotelCheckInDate_Visible == true){
									String Expected_BookingDate_DepartureDate_HotelCheckInDate = ds.DateToString(
											Travel_Application.getRow(15 + a).getCell(BookingDate_DepartureDate_HotelCheckInDateCell).getDateCellValue());
									Actual_BookingDate_DepartureDate_HotelCheckInDate = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");


									if (Actual_BookingDate_DepartureDate_HotelCheckInDate
											.contains(Expected_BookingDate_DepartureDate_HotelCheckInDate)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_BookingDate_DepartureDate_HotelCheckInDate
												+ ", Actual " + Actual_BookingDate_DepartureDate_HotelCheckInDate);
										pic = true;
									}
								}


								if(NoOfperson_Visible == true){
									int Expected_NoOfperson = (int) Travel_Application.getRow(15 + a).getCell(NoOfpersonCell).getNumericCellValue();
									Actual_NoOfperson = Integer.valueOf(ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn + "]/span[2]"));

									if (Actual_NoOfperson == (Expected_NoOfperson)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
												+ "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
												+ "]/span[2]");
										Issues = Issues+"\n "+(
												"Expected " + Expected_NoOfperson + ", Actual " + Actual_NoOfperson);
										pic = true;
									}
								}


								if(Remarks_Visible == true){
									String Expected_Remarks = Travel_Application.getRow(15 + a).getCell(RemarksCell).getStringCellValue();
									Actual_Remarks = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");

									if (Actual_Remarks.contains(Expected_Remarks)) {
										ds.makeGreen("x",
												Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
									} else {
										ds.makeRed("x",
												Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_Remarks + ", Actual " + Actual_Remarks);
										pic = true;
									}
								}


								if (pic == true) {
									Issues = Issues + "\n " + ("In " + i + " Travel records the booking details for "
											+ bookingMode + " was showing Wrong in Settlement Application Approval ");
								}

								break;
							}

							//// TODO Validation Of Other Details
							case ("Other"): {
								int PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn = 1;
								int DropAddress_BusNo_TrainNo_DescriptionColumn = 1;
								int NoOfpersonColumn = 1;
								int RemarksColumn = 1;


								boolean PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible = false;
								boolean DropAddress_BusNo_TrainNo_Description_Visible = false;
								boolean NoOfperson_Visible = false;
								boolean Remarks_Visible = false;

								int total_detailsTabs = ds.xTotalRecords(Xpath_Of_The_Booking_Details+ "//tr[1]/td");
								for(int TabDetail=2;TabDetail<=total_detailsTabs;TabDetail++) {

									String TabName=ds.XpGetText(Xpath_Of_The_Booking_Details+ "//tr[1]/td["+TabDetail+"]//span[1]");

									if(TabName.contains("Bill No")) {
										PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn=TabDetail;
										PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible=true;

									}
									if(TabName.contains("Description")) {
										DropAddress_BusNo_TrainNo_DescriptionColumn=TabDetail;
										DropAddress_BusNo_TrainNo_Description_Visible=true;
									}
									if(TabName.contains("Adult")||TabName.contains("No of person")) {
										NoOfpersonColumn=TabDetail;
										NoOfperson_Visible=true;
									}
									if(TabName.contains("Remarks")) {
										RemarksColumn=TabDetail;
										Remarks_Visible=true;
									}
								}

								if(PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible == false||  DropAddress_BusNo_TrainNo_Description_Visible == false||  NoOfperson_Visible == false|| Remarks_Visible == false) {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[1]");ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td//span[1]");
									Issues = Issues+"\n "+"Not showing Related tab details for "+bookingMode+" Travel MOde in "+i+" Travel Record"; 
									pic =true;
								}


								if( PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible == true) {
									// PickUp Address / Bus Name / Train Name / Airline Name / Bill No
									String Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo = Travel_Application
											.getRow(15 + a).getCell(PickUpAddress_BusName_TrainName_AirlineName_BillNoCell)
											.getStringCellValue();
									Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo = ds
											.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
													+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");

									if (Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo
											.contains(Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected "
												+ Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo + ", Actual "
												+ Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo);
										pic = true;
									}
								}

								if( DropAddress_BusNo_TrainNo_Description_Visible == true) {
									// Drop Address / Bus No / Train No / Description
									String Expected_DropAddress_BusNo_TrainNo_Description = Travel_Application
											.getRow(15 + a).getCell(DropAddress_BusNo_TrainNo_DescriptionCell)
											.getStringCellValue();
									Actual_DropAddress_BusNo_TrainNo_Description = ds
											.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" 
													+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");

									if (Actual_DropAddress_BusNo_TrainNo_Description
											.contains(Expected_DropAddress_BusNo_TrainNo_Description)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_DropAddress_BusNo_TrainNo_Description
												+ ", Actual " + Actual_DropAddress_BusNo_TrainNo_Description);
										pic = true;
									}
								}

								if( NoOfperson_Visible== true) {
									// Number of Persons
									int Expected_NoOfperson = (int) Travel_Application.getRow(15 + a)
											.getCell(NoOfpersonCell).getNumericCellValue();
									Actual_NoOfperson = Integer.valueOf(ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn + "]/span[2]"));

									if (Actual_NoOfperson == (Expected_NoOfperson)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
												+ "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
												+ "]/span[2]");
										Issues = Issues+"\n "+(
												"Expected " + Expected_NoOfperson + ", Actual " + Actual_NoOfperson);
										pic = true;
									}

								}


								if( Remarks_Visible == true) {
									// Remarks
									String Expected_Remarks = Travel_Application.getRow(15 + a)
											.getCell(RemarksCell).getStringCellValue();
									Actual_Remarks = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");

									if (Actual_Remarks.contains(Expected_Remarks)) {
										ds.makeGreen("x",
												Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
									} else {
										ds.makeRed("x",
												Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_Remarks + ", Actual " + Actual_Remarks);
										pic = true;
									}
								}


								if (pic == true) {
									Issues = Issues + "\n " + ("In " + i + " Travel records the booking details for "
											+ bookingMode + " was showing Wrong in Settlement Application Approval ");
								}

								break;
							}

							//// TODO Validation Of Hotel Details
							case ("Hotel"): {
								int ToPlace_HotelNameColumn = 1;
								int FromPlace_HotelCityColumn = 1;
								int BookingDate_DepartureDate_HotelCheckInDateColumn = 1;
								int HotelEarlyCheckInTimeColumn = 1;
								int HotelCheckOutDateColumn = 1;
								int HotelEarlyCheckOutTimeColumn = 1;
								int NoOfpersonColumn = 1;
								int RemarksColumn = 1;
								int HotelEarlyCheckInColumn = 1;
								int HotelEarlyCheckOutColumn = 1;


								boolean ToPlace_HotelName_Visible = false;
								boolean FromPlace_HotelCity_Visible = false;
								boolean BookingDate_DepartureDate_HotelCheckInDate_Visible = false;
								boolean HotelEarlyCheckInTime_Visible = false;
								boolean HotelCheckOutDate_Visible = false;
								boolean HotelEarlyCheckOutTime_Visible = false;
								boolean NoOfperson_Visible = false;
								boolean Remarks_Visible = false;
								boolean HotelEarlyCheckIn_Visible = false;
								boolean HotelEarlyCheckOut_Visible = false;

								int total_detailsTabs = ds.xTotalRecords(Xpath_Of_The_Booking_Details+ "//tr[1]/td");
								for(int TabDetail=2;TabDetail<=total_detailsTabs;TabDetail++) {

									String TabName=ds.XpGetText(Xpath_Of_The_Booking_Details+ "//tr[1]/td["+TabDetail+"]//span[1]");
									if(TabName.contains("City")) {
										FromPlace_HotelCityColumn=TabDetail;
										FromPlace_HotelCity_Visible =true;
									}
									if(TabName.contains("Hotel Name")) {
										ToPlace_HotelNameColumn=TabDetail;
										ToPlace_HotelName_Visible =true;
									}
									if(TabName.contains("Check In Date")) {
										BookingDate_DepartureDate_HotelCheckInDateColumn=TabDetail;
										BookingDate_DepartureDate_HotelCheckInDate_Visible =true;
									}
									if(TabName.contains("Check In Time")) {
										HotelEarlyCheckInTimeColumn=TabDetail;
										HotelEarlyCheckInTime_Visible =true;
									}
									if(TabName.contains("Check Out Date")) {
										HotelCheckOutDateColumn=TabDetail;
										HotelCheckOutDate_Visible =true;
									}
									if(TabName.contains("Check Out Time")) {
										HotelEarlyCheckOutTimeColumn=TabDetail;
										HotelEarlyCheckOutTime_Visible =true;
									}
									if(TabName.contains("EarlyIn")) {
										HotelEarlyCheckInColumn=TabDetail;
										HotelEarlyCheckIn_Visible =true;
									}
									if(TabName.contains("LateOut")) {
										HotelEarlyCheckOutColumn=TabDetail;
										HotelEarlyCheckOut_Visible =true;
									}
									if(TabName.contains("Adult")||TabName.contains("No of person")) {
										NoOfpersonColumn=TabDetail;
										NoOfperson_Visible =true;
									}
									if(TabName.contains("Remarks")) {
										RemarksColumn=TabDetail;
										Remarks_Visible =true;
									}
								}

								if(FromPlace_HotelCity_Visible  == false||ToPlace_HotelName_Visible  == false|| BookingDate_DepartureDate_HotelCheckInDate_Visible  == false||HotelEarlyCheckInTime_Visible == false|| HotelCheckOutDate_Visible == false||  HotelEarlyCheckOutTime_Visible == false||  HotelEarlyCheckIn_Visible == false|| HotelEarlyCheckOut_Visible  == false|| NoOfperson_Visible == false|| Remarks_Visible  == false) {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[1]");ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td//span[1]");
									Issues = Issues+"\n "+"Not showing Related tab details for "+bookingMode+" Travel MOde in "+i+" Travel Record"; 
									pic =true;
								}


								if( ToPlace_HotelName_Visible == true){
									// To Place / Hotel Name
									String Expected_ToPlace_HotelName = Travel_Application.getRow(15 + a)
											.getCell(ToPlace_HotelNameCell).getStringCellValue();
									Actual_ToPlace_HotelName = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ ToPlace_HotelNameColumn + "]/span[2]");

									if ((Actual_ToPlace_HotelName.replace(" ", ""))
											.contains(Expected_ToPlace_HotelName.replace(" ", ""))) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ ToPlace_HotelNameColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ ToPlace_HotelNameColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_ToPlace_HotelName + ", Actual "
												+ Actual_ToPlace_HotelName);
										pic = true;
									}
								}

								if( FromPlace_HotelCity_Visible == true){

									// From Place / Hotel City
									String Expected_FromPlace_HotelCity = Travel_Application.getRow(15 + a)
											.getCell(FromPlace_HotelCityCell).getStringCellValue();
									Actual_FromPlace_HotelCity = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ FromPlace_HotelCityColumn + "]/span[2]");

									if (Actual_FromPlace_HotelCity.replace(" ", "")
											.contains(Expected_FromPlace_HotelCity.replace(" ", ""))) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ FromPlace_HotelCityColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ FromPlace_HotelCityColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_FromPlace_HotelCity + ", Actual "
												+ Actual_FromPlace_HotelCity);
										pic = true;
									}
								}


								if( BookingDate_DepartureDate_HotelCheckInDate_Visible == true){
									// Booking Date / Departure Date / Hotel Check-in Date
									String Expected_BookingDate_DepartureDate_HotelCheckInDate = ds.DateToString(
											Travel_Application.getRow(15 + a).getCell(BookingDate_DepartureDate_HotelCheckInDateCell)
											.getDateCellValue());
									Actual_BookingDate_DepartureDate_HotelCheckInDate = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");


									if (Actual_BookingDate_DepartureDate_HotelCheckInDate
											.contains(Expected_BookingDate_DepartureDate_HotelCheckInDate)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_BookingDate_DepartureDate_HotelCheckInDate
												+ ", Actual " + Actual_BookingDate_DepartureDate_HotelCheckInDate);
										pic = true;
									}
								}


								if( NoOfperson_Visible == true){
									// Number of Persons
									int Expected_NoOfperson = (int) Travel_Application.getRow(15 + a)
											.getCell(NoOfpersonCell).getNumericCellValue();
									Actual_NoOfperson = Integer.valueOf(ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn + "]/span[2]"));

									if (Actual_NoOfperson == (Expected_NoOfperson)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
												+ "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
												+ "]/span[2]");
										Issues = Issues+"\n "+(
												"Expected " + Expected_NoOfperson + ", Actual " + Actual_NoOfperson);
										pic = true;
									}

								}


								if( Remarks_Visible == true){
									// Remarks
									String Expected_Remarks = Travel_Application.getRow(15 + a)
											.getCell(RemarksCell).getStringCellValue();
									Actual_Remarks = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");

									if (Actual_Remarks.contains(Expected_Remarks)) {
										ds.makeGreen("x",
												Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
									} else {
										ds.makeRed("x",
												Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_Remarks + ", Actual " + Actual_Remarks);
										pic = true;
									}

								}


								if( HotelCheckOutDate_Visible == true){
									// Hotel Check-out Date
									String Expected_HotelCheckOutDate = ds.DateToString(
											Travel_Application.getRow(15 + a).getCell(HotelCheckOutDateCell).getDateCellValue());
									Actual_HotelCheckOutDate = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ HotelCheckOutDateColumn + "]/span[2]");

									if (Actual_HotelCheckOutDate.contains(Expected_HotelCheckOutDate)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ HotelCheckOutDateColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ HotelCheckOutDateColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_HotelCheckOutDate + ", Actual "
												+ Actual_HotelCheckOutDate);
										pic = true;
									}
								}


								if( HotelEarlyCheckInTime_Visible == true && HotelEarlyCheckIn_Visible == true){
									// Hotel Early Check-in
									boolean Expected_HotelEarlyCheckIn = Travel_Application.getRow(15 + a)
											.getCell(HotelEarlyCheckInCell).getBooleanCellValue();
									Actual_HotelEarlyCheckIn = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ HotelEarlyCheckInColumn + "]/span[2]");

									// Hotel Early Check-in Time
									String Expected_HotelEarlyCheckInTime = null;
									if (Expected_HotelEarlyCheckIn) {
										Expected_HotelEarlyCheckInTime = ds.TimeToString12HrFormat(
												Travel_Application.getRow(15 + a).getCell(HotelEarlyCheckInTimeCell)
												.getLocalDateTimeCellValue());
									}
									Actual_HotelEarlyCheckInTime = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ HotelEarlyCheckInTimeColumn + "]/span[2]");

									if (Actual_HotelEarlyCheckIn.equalsIgnoreCase("no")
											&& Expected_HotelEarlyCheckIn == false) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ HotelEarlyCheckInColumn + "]/span[2]");
										if (Actual_HotelEarlyCheckInTime.isEmpty()) {
											ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
													+ HotelEarlyCheckInTimeColumn + "]/span[2]");
										} else {
											ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
													+ HotelEarlyCheckInTimeColumn + "]/span[2]");
											Issues = Issues+"\n "+("Expected " + Expected_HotelEarlyCheckInTime + ", Actual "
													+ Actual_HotelEarlyCheckInTime);
											pic = true;
										}
									}
								}


								if( HotelEarlyCheckOutTime_Visible == true && HotelEarlyCheckOut_Visible == true){
									// Hotel Early Check-out
									boolean Expected_HotelEarlyCheckOut = Travel_Application.getRow(15 + a)
											.getCell(HotelEarlyCheckOutCell).getBooleanCellValue();
									Actual_HotelEarlyCheckOut = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ HotelEarlyCheckOutColumn + "]/span[2]");


									// Hotel Early Check-out Time
									String Expected_HotelEarlyCheckOutTime = null;
									if (Expected_HotelEarlyCheckOut) {
										Expected_HotelEarlyCheckOutTime = ds.TimeToString12HrFormat(
												Travel_Application.getRow(15 + a).getCell(HotelEarlyCheckOutTimeCell)
												.getLocalDateTimeCellValue());
									}
									Actual_HotelEarlyCheckOutTime = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ HotelEarlyCheckOutTimeColumn + "]/span[2]");

									// Check Out Date and Time Validation
									if (Actual_HotelEarlyCheckOut.equalsIgnoreCase("yes")
											&& Expected_HotelEarlyCheckOut == true) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ HotelEarlyCheckOutColumn + "]/span[2]");
										if (Expected_HotelEarlyCheckOutTime.contains(Actual_HotelEarlyCheckOutTime)) {
											ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
													+ HotelEarlyCheckOutTimeColumn + "]/span[2]");
										} else {
											ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
													+ HotelEarlyCheckOutTimeColumn + "]/span[2]");
											Issues = Issues+"\n "+("Expected " + Expected_HotelEarlyCheckOutTime + ", Actual "
													+ Actual_HotelEarlyCheckOutTime);
											pic = true;
										}
									} else if ((Actual_HotelEarlyCheckOut.equalsIgnoreCase("no")
											&& Expected_HotelEarlyCheckOut == true)
											|| (Actual_HotelEarlyCheckOut.equalsIgnoreCase("yes")
													&& Expected_HotelEarlyCheckOut == false)) {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ HotelEarlyCheckOutColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_HotelEarlyCheckOut + ", Actual "
												+ Actual_HotelEarlyCheckOut);
										pic = true;
									}

									if (Actual_HotelEarlyCheckOut.equalsIgnoreCase("no")
											&& Expected_HotelEarlyCheckOut == false) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ HotelEarlyCheckOutColumn + "]/span[2]");
										if (Actual_HotelEarlyCheckOutTime.isEmpty()) {
											ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
													+ HotelEarlyCheckOutTimeColumn + "]/span[2]");
										} else {
											ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
													+ HotelEarlyCheckOutTimeColumn + "]/span[2]");
											Issues = Issues+"\n "+("Expected " + Expected_HotelEarlyCheckOutTime + ", Actual "
													+ Actual_HotelEarlyCheckOutTime);
											pic = true;
										}
									}
								}


								// Booking details validations



								if (pic == true) {
									Issues = Issues + "\n " + ("In " + i + " Travel records the booking details for "
											+ bookingMode + " was showing Wrong in Settlement Application Approval ");
								}

								break;
							}

							//// TODO Validation Of Auto Details
							case ("Auto"): {
								int FromPlace_HotelCityColumn = 1;
								int ToPlace_HotelNameColumn = 1;
								int DropAddress_BusNo_TrainNo_DescriptionColumn = 1;
								int DropAddress_BusNo_TrainNo_AutoNo_DescriptionColumn = 1;
								int BookingDate_DepartureDate_HotelCheckInDateColumn = 1;
								int NoOfpersonColumn = 1;
								int RemarksColumn = 1;
								
								
								
								boolean FromPlace_HotelCity_Visible = false;
								boolean ToPlace_HotelName_Visible = false;
								boolean DropAddress_BusNo_TrainNo_Description_Visible = false;
								boolean DropAddress_BusNo_TrainNo_AutoNo_Description_Visible = false;
								boolean BookingDate_DepartureDate_HotelCheckInDate_Visible = false;
								boolean NoOfperson_Visible = false;
								boolean Remarks_Visible = false;


								int total_detailsTabs = ds.xTotalRecords(Xpath_Of_The_Booking_Details+ "//tr[1]/td");
								for(int TabDetail=2;TabDetail<=total_detailsTabs;TabDetail++) {

									String TabName=ds.XpGetText(Xpath_Of_The_Booking_Details+ "//tr[1]/td["+TabDetail+"]//span[1]");
									if(TabName.contains("From")||TabName.contains("From Place")) {
										FromPlace_HotelCityColumn=TabDetail;
										FromPlace_HotelCity_Visible = true;
									}
									if(TabName.contains("To")||TabName.contains("To Place")) {
										ToPlace_HotelNameColumn=TabDetail;
										ToPlace_HotelName_Visible = true;
									}
									if(TabName.contains("Booking Date")||TabName.contains("Departure")) {
										BookingDate_DepartureDate_HotelCheckInDateColumn=TabDetail;
										BookingDate_DepartureDate_HotelCheckInDate_Visible = true;
									}

									if(TabName.contains("Description")) {
										DropAddress_BusNo_TrainNo_DescriptionColumn=TabDetail;
										DropAddress_BusNo_TrainNo_Description_Visible = true;
									}
									if(TabName.contains("Adult")||TabName.contains("No of person")) {
										NoOfpersonColumn=TabDetail;
										NoOfperson_Visible = true;
									}
									if(TabName.contains("Remarks")) {
										RemarksColumn=TabDetail;
										Remarks_Visible = true;
									}
									if(TabName.contains("Auto No")) {
										DropAddress_BusNo_TrainNo_AutoNo_DescriptionColumn=TabDetail;
										DropAddress_BusNo_TrainNo_AutoNo_Description_Visible = true;
									}
								}

								if(FromPlace_HotelCity_Visible  == false||ToPlace_HotelName_Visible  == false|| BookingDate_DepartureDate_HotelCheckInDate_Visible  == false|| NoOfperson_Visible == false|| Remarks_Visible  == false || DropAddress_BusNo_TrainNo_Description_Visible==false) {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[1]");ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td//span[1]");
									Issues = Issues+"\n "+"Not showing Related tab details for "+bookingMode+" Travel MOde in "+i+" Travel Record"; 
									pic =true;
								}

								if( FromPlace_HotelCity_Visible== true) {
									// From Place / Hotel City
									String Expected_FromPlace_HotelCity = Travel_Application.getRow(15 + a)
											.getCell(FromPlace_HotelCityCell).getStringCellValue();
									Actual_FromPlace_HotelCity = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ FromPlace_HotelCityColumn + "]/span[2]");

									if (Actual_FromPlace_HotelCity.contains(Expected_FromPlace_HotelCity)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ FromPlace_HotelCityColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ FromPlace_HotelCityColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_FromPlace_HotelCity + ", Actual "
												+ Actual_FromPlace_HotelCity);
										pic = true;
									}

								}


								if( ToPlace_HotelName_Visible== true) {
									// To Place / Hotel Name
									String Expected_ToPlace_HotelName = Travel_Application.getRow(15 + a)
											.getCell(ToPlace_HotelNameCell).getStringCellValue();
									Actual_ToPlace_HotelName = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ ToPlace_HotelNameColumn + "]/span[2]");

									if (Actual_ToPlace_HotelName.contains(Expected_ToPlace_HotelName)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ ToPlace_HotelNameColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ ToPlace_HotelNameColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_ToPlace_HotelName + ", Actual "
												+ Actual_ToPlace_HotelName);
										pic = true;
									}
								}

								if( DropAddress_BusNo_TrainNo_AutoNo_Description_Visible== true) {
									// Drop Address / Bus No / Train No / Description
									String Expected_DropAddress_BusNo_TrainNo_Description = Travel_Application.getRow(15 + a)
									    .getCell(DropAddress_BusNo_TrainNo_DescriptionCell).getStringCellValue();
									Actual_DropAddress_BusNo_TrainNo_Description = ds.XpGetText(
									    Xpath_Of_The_Booking_Details + "//tr[1]/td[" + DropAddress_BusNo_TrainNo_AutoNo_DescriptionColumn + "]/span[2]");

									
									if (Actual_DropAddress_BusNo_TrainNo_Description
											.contains(Expected_DropAddress_BusNo_TrainNo_Description)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ DropAddress_BusNo_TrainNo_AutoNo_DescriptionColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ DropAddress_BusNo_TrainNo_AutoNo_DescriptionColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_DropAddress_BusNo_TrainNo_Description
												+ ", Actual " + Actual_DropAddress_BusNo_TrainNo_Description);
										pic = true;
									}
								}

								if( DropAddress_BusNo_TrainNo_Description_Visible== true) {
									// Drop Address / Bus No / Train No / Description
									String Expected_DropAddress_BusNo_TrainNo_Description = Travel_Application.getRow(15 + a)
											.getCell(DropAddress_BusNo_TrainNo_DescriptionCell).getStringCellValue();
									Actual_DropAddress_BusNo_TrainNo_Description = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");


									if (Actual_DropAddress_BusNo_TrainNo_Description
											.contains(Expected_DropAddress_BusNo_TrainNo_Description)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_DropAddress_BusNo_TrainNo_Description
												+ ", Actual " + Actual_DropAddress_BusNo_TrainNo_Description);
										pic = true;
									}
								}


								if( BookingDate_DepartureDate_HotelCheckInDate_Visible== true) {
									// Booking Date / Departure Date / Hotel Check-in Date
									String Expected_BookingDate_DepartureDate_HotelCheckInDate = ds.DateToString(
											Travel_Application.getRow(15 + a).getCell(BookingDate_DepartureDate_HotelCheckInDateCell)
											.getDateCellValue());
									Actual_BookingDate_DepartureDate_HotelCheckInDate = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");


									if (Actual_BookingDate_DepartureDate_HotelCheckInDate
											.contains(Expected_BookingDate_DepartureDate_HotelCheckInDate)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_BookingDate_DepartureDate_HotelCheckInDate
												+ ", Actual " + Actual_BookingDate_DepartureDate_HotelCheckInDate);
										pic = true;
									}
								}


								if( NoOfperson_Visible== true) {
									// Number of Persons
									int Expected_NoOfperson = (int) Travel_Application.getRow(15 + a)
											.getCell(NoOfpersonCell).getNumericCellValue();
									Actual_NoOfperson = Integer.valueOf(ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn + "]/span[2]"));

									if (Actual_NoOfperson == (Expected_NoOfperson)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
												+ "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
												+ "]/span[2]");
										Issues = Issues+"\n "+(
												"Expected " + Expected_NoOfperson + ", Actual " + Actual_NoOfperson);
										pic = true;
									}
								}


								if( Remarks_Visible== true) {
									// Remarks
									String Expected_Remarks = Travel_Application.getRow(15 + a)
											.getCell(RemarksCell).getStringCellValue();
									Actual_Remarks = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");

									if (Actual_Remarks.contains(Expected_Remarks)) {
										ds.makeGreen("x",
												Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
									} else {
										ds.makeRed("x",
												Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_Remarks + ", Actual " + Actual_Remarks);
										pic = true;
									}

								}


								if(pic==true) {
									Issues =("In "+i+" Travel records the booking details for "+bookingMode+" was not showing Properly")+"\n "+Issues;
								}

								break;
							}

							}



							//// Storing the Booking details in Approver Excel File
							try {
								Admin_Approval.getRow(ApproverBookingDetailsColumn).createCell(FromPlace_HotelCityCell).setCellValue(Actual_FromPlace_HotelCity);							
							} catch (Exception e) {							}

							try {
								Admin_Approval.getRow(ApproverBookingDetailsColumn).createCell(ToPlace_HotelNameCell).setCellValue(Actual_FromPlace_HotelCity);
							} catch (Exception e) {							}

							try {
								Admin_Approval.getRow(ApproverBookingDetailsColumn).createCell(BookingDate_DepartureDate_HotelCheckInDateCell).setCellValue(Actual_BookingDate_DepartureDate_HotelCheckInDate);
							} catch (Exception e) {							}

							try {
								Admin_Approval.getRow(ApproverBookingDetailsColumn).createCell(HotelCheckOutDateCell).setCellValue(Actual_HotelCheckOutDate);
							} catch (Exception e) {							}

							try {
								Admin_Approval.getRow(ApproverBookingDetailsColumn).createCell(PickUpAddress_BusName_TrainName_AirlineName_BillNoCell).setCellValue(Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo);
							} catch (Exception e) {							}

							try {
								Admin_Approval.getRow(ApproverBookingDetailsColumn).createCell(DropAddress_BusNo_TrainNo_DescriptionCell).setCellValue(Actual_DropAddress_BusNo_TrainNo_Description);
							} catch (Exception e) {							}

							try {
								Admin_Approval.getRow(ApproverBookingDetailsColumn).createCell(NoOfpersonCell).setCellValue(Actual_NoOfperson);
							} catch (Exception e) {							}

							try {
								Admin_Approval.getRow(ApproverBookingDetailsColumn).createCell(RemarksCell).setCellValue(Actual_Remarks);
							} catch (Exception e) {							}

							try {
								Admin_Approval.getRow(ApproverBookingDetailsColumn).createCell(HotelEarlyCheckInCell).setCellValue(Actual_HotelEarlyCheckIn);
							} catch (Exception e) {							}

							try {
								Admin_Approval.getRow(ApproverBookingDetailsColumn).createCell(HotelEarlyCheckInTimeCell).setCellValue(Actual_HotelEarlyCheckInTime);
							} catch (Exception e) {							}

							try {
								Admin_Approval.getRow(ApproverBookingDetailsColumn).createCell(HotelEarlyCheckOutCell).setCellValue(Actual_HotelEarlyCheckOut);
							} catch (Exception e) {							}

							try {
								Admin_Approval.getRow(ApproverBookingDetailsColumn).createCell(HotelEarlyCheckOutTimeCell).setCellValue(Actual_HotelEarlyCheckOutTime);
							} catch (Exception e) {							}

							if(pic==true) {
								ds.TakeScreenshotOnImage("showing Wrong Travel booking data in the "+i+" Travel Record , for "+Actual_Mode+" details ", Issues, FolderName);
								pic=false;
								Issues="";
							}
						}
					}
				}
			}
		}
		// Closing the Existing opened Travel booking details window
		try {
			ds.xClick("//span[@class='ui-button-icon ui-icon ui-icon-closethick']");
			Thread.sleep(250);
		} catch (Exception e) {			}
		ex.TravelApplicationFileWrite();
	}


	@Test(priority = 4,dependsOnMethods = "Admin_Travel_App_Approval_Duplication_Validation_and_Application_Selection")
	public static void Admin_Travel_App_Approval_Advance_Details_Validation() throws Exception {

		Sheet Admin_Approval = ex.TravelApplicationGetSheet("Admin_Approval");
		Sheet Travel_Application = ex.TravelApplicationGetSheet("Travel_Application");
		ds.ImpWait(4);

		ds.xClick("//td[normalize-space()='Advance Details']");

		String baseXpath="//table[@id='ctl00_ContentPlaceHolder3_grv_AdvanceDetail']//tr[@class='middle_table']";

		int totalAdvanceDetails= ds.xTotalRecords(baseXpath);

		for(int i=1;i<=totalAdvanceDetails;i++) {

			String ActualExpenseName = ds.XpGetText(baseXpath+"/td[2]//span");
			double ActualExpenseAmount =Double.valueOf(ds.XpGetText(baseXpath+"/td[3]//span"));
			String ActualExpenseDescription = ds.XpGetText(baseXpath+"/td[4]//span");

			int totalAdvanceRecordsInExcel=(int) Travel_Application.getRow(1).getCell(18).getNumericCellValue();

			for(int a=1;a<=totalAdvanceRecordsInExcel;a++) {
				boolean pic =false;
				String ExpectedExpenseName = Travel_Application.getRow(a+2).getCell(17).getStringCellValue();
				if(ActualExpenseName.equalsIgnoreCase(ExpectedExpenseName)) {
					ds.makeGreen("x", baseXpath+"/td[2]//span");

					double ExpectedExpenseAmount = Travel_Application.getRow(a+2).getCell(18).getNumericCellValue();
					String ExpectedExpenseDescription = Travel_Application.getRow(a+2).getCell(19).getStringCellValue();

					//// Storing the details in the Approver Excel File
					Admin_Approval.getRow(a+2).createCell(17).setCellValue(ActualExpenseName);
					Admin_Approval.getRow(a+2).createCell(18).setCellValue(ExpectedExpenseAmount);
					Admin_Approval.getRow(a+2).createCell(19).setCellValue(ExpectedExpenseDescription);


					if(ExpectedExpenseAmount==(ActualExpenseAmount)) {
						ds.makeGreen("x", baseXpath+"/td[3]//span");
					}else{
						ds.makeRed("x", baseXpath+"/td[3]//span");
						pic=true;
					}
					if(ActualExpenseDescription.equalsIgnoreCase(ExpectedExpenseDescription)) {
						ds.makeGreen("x", baseXpath+"/td[4]//span");
					}else{
						ds.makeRed("x", baseXpath+"/td[4]//span");
						pic=true;
					}

					if(pic==true) {
						ds.TakeScreenshotOnImage("Expense details was showing Wrong","",FolderName);
					}

					break;
				}
			}
		}
		ex.TravelApplicationFileWrite();
	}


	@Test(priority = 5,dependsOnMethods = "Admin_Travel_App_Approval_Duplication_Validation_and_Application_Selection")
	public static void Admin_Travel_App_Approval_Agenda_Details_Validation() throws Exception {

		Sheet Admin_Approval = ex.TravelApplicationGetSheet("Admin_Approval");
		Sheet Travel_Application = ex.TravelApplicationGetSheet("Travel_Application");
		ds.ImpWait(4);

		ds.xClick("//td[normalize-space()='Agenda Details']");

		boolean agendaDetailsPresent = Travel_Application.getRow(7).getCell(18).getBooleanCellValue();
		if(agendaDetailsPresent==true) {

			String ExpectedTour_Agenda_Planned	= Travel_Application.getRow(9).getCell(17).getStringCellValue();
			String ExpectedBusiness_Appointment_Planned	= Travel_Application.getRow(9).getCell(18).getStringCellValue();
			String ExpectedTour_Appointment_Planned	= Travel_Application.getRow(9).getCell(19).getStringCellValue();

			String ActualTour_Agenda_Planned = ds.idGetText("ctl00_ContentPlaceHolder3_txt_Tour_Agenda");
			String ActualBusiness_Appointment_Planned = ds.idGetText("ctl00_ContentPlaceHolder3_Txt_bus_app");
			String ActualTour_Appointment_Planned = ds.idGetText("ctl00_ContentPlaceHolder3_txt_KRA");

			Admin_Approval.getRow(9).createCell(17).setCellValue(ActualTour_Agenda_Planned);
			Admin_Approval.getRow(9).createCell(18).setCellValue(ActualBusiness_Appointment_Planned);
			Admin_Approval.getRow(9).createCell(19).setCellValue(ActualTour_Appointment_Planned);


			boolean pic = false;

			if(ActualTour_Agenda_Planned.equalsIgnoreCase(ExpectedTour_Agenda_Planned)) {
				ds.makeGreen("id","ctl00_ContentPlaceHolder3_txt_Tour_Agenda");
			}else{
				ds.makeRed("id","ctl00_ContentPlaceHolder3_txt_Tour_Agenda");
				pic=true;
			}

			if(ActualBusiness_Appointment_Planned.equalsIgnoreCase(ExpectedBusiness_Appointment_Planned)) {
				ds.makeGreen("id","ctl00_ContentPlaceHolder3_Txt_bus_app");
			}else{
				ds.makeRed("id","ctl00_ContentPlaceHolder3_Txt_bus_app");
				pic=true;
			}

			if(ActualTour_Appointment_Planned.equalsIgnoreCase(ExpectedTour_Appointment_Planned)) {
				ds.makeGreen("id","ctl00_ContentPlaceHolder3_txt_KRA");
			}else{
				ds.makeRed("id","ctl00_ContentPlaceHolder3_txt_KRA");
				pic=true;
			}


			if(pic==true) {
				ds.TakeScreenshotOnImage("Agenda Details was showing Wrong ","",FolderName);
			}
		}

		ex.TravelApplicationFileWrite();

	}


	@Test(priority = 6,dependsOnMethods = "Admin_Travel_App_Approval_Duplication_Validation_and_Application_Selection")
	public static void Admin_Travel_App_Approval() throws Exception {

		Sheet Application_User_Details = ex.TravelApplicationGetSheet("Application_User_Details");
		Sheet Admin_Approval = ex.TravelApplicationGetSheet("1stLevel_Travel_Approver");
		ds.ImpWait(10);


		String Approval = Admin_Approval.getRow(1).getCell(3).getStringCellValue();

		switch(Approval) {


		case ("Approve"):{
			ds.xClick("//label[normalize-space()='Approve']");			
			break;
		}

		case ("Reject"):{
			ds.idSendkeys("ctl00_ContentPlaceHolder3_TxtHold_Sendback_remark", "Application Selected as Reject through Automation Script");
			ds.xClick("//label[normalize-space()='Reject']");
			break;
		}

		case ("Hold"):{
			ds.idSendkeys("ctl00_ContentPlaceHolder3_TxtHold_Sendback_remark", "Application Selected as Hold through Automation Script");
			ds.xClick("//label[normalize-space()='Hold']");
			break;
		}

		case ("Send Back"):{
			ds.idSendkeys("ctl00_ContentPlaceHolder3_TxtHold_Sendback_remark", "Application Selected as Send Back through Automation Script");
			ds.xClick("//label[normalize-space()='Send Back']");
			break;
		}
		}

		for(int a =1; a<=5;a++) {
			try {
				ds.XpWaitClicable(10, "//input[@id='ctl00_ContentPlaceHolder3_btn_Add']");		
				ds.xClick("//input[@id='ctl00_ContentPlaceHolder3_btn_Add']");
				break;
			} catch (Exception e) {
			}
		}

		boolean ApprovalStatus = ds.xDisplayed("//label[normalize-space()='Pending']");
		ds.xClick("//button[normalize-space()='OK']");

		if(ApprovalStatus==true) {

			switch(Approval) {

			case ("Approve"):{
				ds.xClick("//label[normalize-space()='Approved']");
				break;
			}

			case ("Reject"):{
				ds.xClick("//label[normalize-space()='Rejected']");
				break;
			}

			case ("Hold"):{
				ds.xClick("//label[normalize-space()='Hold']");
				break;
			}

			case ("Send Back"):{
				ds.xClick("//label[normalize-space()='Send Back']");
				break;
			}
			}

			Thread.sleep(3000);
			String TravelApplicationID= Application_User_Details.getRow(6).getCell(1).getStringCellValue();

			int totalTableRecords= ds.xTotalRecords("//table[@id='tblrp']/tbody//tr");
			for(int aa =1; aa<=totalTableRecords;aa++) {
				String TravelApplicationIDInTable = ds.XpGetText("//table[@id='tblrp']/tbody//tr["+aa+"]/td[2]/a");

				if(TravelApplicationIDInTable.equalsIgnoreCase(TravelApplicationID)) {
					ds.makeGreen("x", ("//table[@id='tblrp']/tbody//tr["+aa+"]/td[2]/a"));
					Assert.assertTrue(true);
					Application_User_Details.getRow(6).getCell(3).setCellValue(Approval);
					break;
				}
			}

		}else {
			Assert.assertTrue(false);
		}
		ex.TravelApplicationFileWrite();
	}


	@Test(priority = 1,dependsOnMethods = "Admin_Travel_App_Approval")
	public static void Admin_Travel_App_Approval_Approved_Travel_Application_Validation() throws Exception {

		Sheet Application_User_Details = ex.TravelApplicationGetSheet("Application_User_Details");
		ds.ImpWait(10);


		String TravelApplicationID= Application_User_Details.getRow(6).getCell(1).getStringCellValue();
		String Exp_ApplicationDate =ds.DateToString(Application_User_Details.getRow(2).getCell(1).getDateCellValue());

		String Issues="";

		int Application_Code_Column_no = 0;
		int Application_Date_Column_no = 0;
		int Employee_Code_Column_no = 0;
		int Employee_Name_Column_no = 0;
		int Branch_Column_no = 0;
		int Manager_Column_no = 0;
		int Status_Column_no = 0;
		int Doc_Receive_Column_no = 0;
		int TRC_Voucher_No_Column_no = 0;
		int Document_Status_Column_no = 0;
		int Payout_Status_Column_no = 0;

		boolean pic = false;
		boolean Application_Date_Column_Visibile = false;
		boolean Employee_Code_Column_Visibile = false;
		boolean Employee_Name_Column_Visibile = false;
		boolean Branch_Column_Visibile = false;
		boolean Manager_Column_Visibile = false;
		boolean Status_Column_Visibile = false;
		boolean Doc_Receive_Column_Visibile = false;
		boolean TRC_Voucher_No_Column_Visibile = false;
		boolean Document_Status_Column_Visibile = false;
		boolean Payout_Status_Column_Visibile = false;



		int TotalHeaders = ds.xTotalRecords("//table[@id='tblrp']/tbody//tr[1]/td");

		for(int i =1; i<=TotalHeaders;i++) {

			String HeaderName = ds.XpGetText("//table[@id='tblrp']/tbody//tr[1]/td["+i+"]");

			if(HeaderName.equalsIgnoreCase("Application Code")) {		Application_Code_Column_no=i;	}			

			if(HeaderName.equalsIgnoreCase("Application Date")) {		Application_Date_Column_no=i;	Application_Date_Column_Visibile = true;	}

			if(HeaderName.equalsIgnoreCase("Employee Code")) {		Employee_Code_Column_no=i;	Employee_Code_Column_Visibile = true;}

			if(HeaderName.equalsIgnoreCase("Employee Name")) {		Employee_Name_Column_no=i;	Employee_Name_Column_Visibile = true;}

			if(HeaderName.equalsIgnoreCase("Branch")) {			Branch_Column_no=i;			Branch_Column_Visibile = true;		}

			if(HeaderName.equalsIgnoreCase("Manager")) {		Manager_Column_no=i;	Manager_Column_Visibile = true;		}

			if(HeaderName.equalsIgnoreCase("Status")) {			Status_Column_no=i;			Status_Column_Visibile = true;		}

			if(HeaderName.equalsIgnoreCase("Doc Receive")) {		Doc_Receive_Column_no=i;	Doc_Receive_Column_Visibile = true;			}

			if(HeaderName.equalsIgnoreCase("TRC Voucher No")) {		TRC_Voucher_No_Column_no=i;		TRC_Voucher_No_Column_Visibile = true;		}

			if(HeaderName.equalsIgnoreCase("Document Status")) {		Document_Status_Column_no=i;	Document_Status_Column_Visibile = true;	}

			if(HeaderName.equalsIgnoreCase("Payout Status")) {		Payout_Status_Column_no=i;		Payout_Status_Column_Visibile = true;		}

		}




		int totalTableRecords= ds.xTotalRecords("//table[@id='tblrp']/tbody//tr");
		for(int aa =1; aa<=totalTableRecords;aa++) {
			String TravelApplicationIDInTable = ds.XpGetText("//table[@id='tblrp']/tbody//tr["+aa+"]/td["+Application_Code_Column_no+"]/a");

			if(TravelApplicationIDInTable.equalsIgnoreCase(TravelApplicationID)) {
				ds.makeGreen("x", ("//table[@id='tblrp']/tbody//tr["+aa+"]/td["+Application_Code_Column_no+"]/a"));


				if (Application_Date_Column_Visibile == true) {
					String Expected_Application_Date = Exp_ApplicationDate.replace("/0", "/");
					String Actual_Application_Date = ds.XpGetText("//table[@id='tblrp']/tbody//tr["+aa+"]/td["+Application_Date_Column_no+"]/a").replace("/0", "/");
					if(Expected_Application_Date.equalsIgnoreCase(Actual_Application_Date)) {
						ds.makeGreen("x", ("//table[@id='tblrp']/tbody//tr["+aa+"]/td["+Application_Date_Column_no+"]/a"));
					}else{
						pic = true;
						ds.makeRed("x", ("//table[@id='tblrp']/tbody//tr["+aa+"]/td["+Application_Date_Column_no+"]/a"));
						Issues=Issues+"\n "+("Expeced Application_Date:"+Expected_Application_Date+ " Actual Application_Date:"+Actual_Application_Date);
					}
				}

				if (Employee_Code_Column_Visibile == true) {
					String Expected_Employee_Code = Travel_Applicant_Details.get_Applicant_User_ID();
					String Actual_Employee_Code = ds.XpGetText("//table[@id='tblrp']/tbody//tr["+aa+"]/td["+Employee_Code_Column_no+"]/a");
					if(Expected_Employee_Code.equalsIgnoreCase(Actual_Employee_Code)) {
						ds.makeGreen("x", ("//table[@id='tblrp']/tbody//tr["+aa+"]/td["+Employee_Code_Column_no+"]/a"));
					}else{ 
						pic = true;
						ds.makeRed("x", ("//table[@id='tblrp']/tbody//tr["+aa+"]/td["+Employee_Code_Column_no+"]/a"));
						Issues=Issues+"\n "+("Expeced Employee_Code:"+Expected_Employee_Code+ " Actual Employee_Code:"+Actual_Employee_Code);
					}
				}
				if (Employee_Name_Column_Visibile == true) {
					String Expected_Employee_Name = Travel_Applicant_Details.get_Applicant_User_Name();
					String Actual_Employee_Name = ds.XpGetText("//table[@id='tblrp']/tbody//tr["+aa+"]/td["+Employee_Name_Column_no+"]/a");
					if(Expected_Employee_Name.equalsIgnoreCase(Actual_Employee_Name)) {
						ds.makeGreen("x", ("//table[@id='tblrp']/tbody//tr["+aa+"]/td["+Employee_Name_Column_no+"]/a"));
					}else{ 
						pic = true;
						ds.makeRed("x", ("//table[@id='tblrp']/tbody//tr["+aa+"]/td["+Employee_Name_Column_no+"]/a"));
						Issues=Issues+"\n "+("Expeced Employee_Name:"+Expected_Employee_Name+ " Actual Employee_Name:"+Actual_Employee_Name);
					}
				}
				if (Branch_Column_Visibile == true) {
					String Expected_Branch = Travel_Applicant_Details.get_Applicant_Branch_Name_();
					String Actual_Branch = ds.XpGetText("//table[@id='tblrp']/tbody//tr["+aa+"]/td["+Branch_Column_no+"]");
					if(Expected_Branch.equalsIgnoreCase(Actual_Branch)) {
						ds.makeGreen("x", ("//table[@id='tblrp']/tbody//tr["+aa+"]/td["+Branch_Column_no+"]"));
					}else{ 
						pic = true;
						ds.makeRed("x", ("//table[@id='tblrp']/tbody//tr["+aa+"]/td["+Branch_Column_no+"]"));
						Issues=Issues+"\n "+("Expeced Branch:"+Expected_Branch+ " Actual Branch:"+Actual_Branch);
					}
				}
				if (Manager_Column_Visibile == true) {
					String Expected_Manager = Travel_Applicant_Details.get_Applicant_Reporting_Manager();
					String Actual_Manager = ds.XpGetText("//table[@id='tblrp']/tbody//tr["+aa+"]/td["+Manager_Column_no+"]").split(". ")[1];
					if(Expected_Manager.contains(Actual_Manager)||(Actual_Manager.contains(Expected_Manager))) {
						ds.makeGreen("x", ("//table[@id='tblrp']/tbody//tr["+aa+"]/td["+Manager_Column_no+"]"));
					}else{ 
						pic = true;
						ds.makeRed("x", ("//table[@id='tblrp']/tbody//tr["+aa+"]/td["+Manager_Column_no+"]"));
						Issues=Issues+"\n "+("Expeced Manager:"+Expected_Manager+ " Actual Manager:"+Actual_Manager);
					}
				}
				if (Status_Column_Visibile == true) {
					String Expected_Status = "Approve";			
					String Actual_Status = ds.XpGetText("//table[@id='tblrp']/tbody//tr["+aa+"]/td["+Status_Column_no+"]");
					if(Expected_Status.equalsIgnoreCase(Actual_Status)) {
						ds.makeGreen("x", ("//table[@id='tblrp']/tbody//tr["+aa+"]/td["+Status_Column_no+"]"));
					}else{ 
						pic = true;
						ds.makeRed("x", ("//table[@id='tblrp']/tbody//tr["+aa+"]/td["+Status_Column_no+"]"));
						Issues=Issues+"\n "+("Expeced Status:"+Expected_Status+ " Actual Status:"+Actual_Status);
					}
				}
				if (Doc_Receive_Column_Visibile == true) {
					boolean Expected_Doc_Receive = false;
					boolean Actual_Doc_Receive = ds.xpSelected("//table[@id='tblrp']/tbody//tr["+aa+"]/td["+Doc_Receive_Column_no+"]//input");
					if(Expected_Doc_Receive==(Actual_Doc_Receive)) {
						ds.makeGreen("x", ("//table[@id='tblrp']/tbody//tr["+aa+"]/td["+Doc_Receive_Column_no+"]"));
					}else{ 
						pic = true;
						ds.makeRed("x", ("//table[@id='tblrp']/tbody//tr["+aa+"]/td["+Doc_Receive_Column_no+"]"));
						Issues=Issues+"\n "+("Expeced Doc_Receive:"+Expected_Doc_Receive+ " Actual Doc_Receive:"+Actual_Doc_Receive);
					}
				}
				if (TRC_Voucher_No_Column_Visibile == true) {
					String Expected_TRC_Voucher_No = "Settlement Pending";
					String Actual_TRC_Voucher_No = ds.XpGetText("//table[@id='tblrp']/tbody//tr["+aa+"]/td["+TRC_Voucher_No_Column_no+"]/a");
					if(Expected_TRC_Voucher_No.equalsIgnoreCase(Actual_TRC_Voucher_No)) {
						ds.makeGreen("x", ("//table[@id='tblrp']/tbody//tr["+aa+"]/td["+TRC_Voucher_No_Column_no+"]/a"));
					}else{ 
						pic = true;
						ds.makeRed("x", ("//table[@id='tblrp']/tbody//tr["+aa+"]/td["+TRC_Voucher_No_Column_no+"]/a"));
						Issues=Issues+"\n "+("Expeced TRC_Voucher_No:"+Expected_TRC_Voucher_No+ " Actual TRC_Voucher_No:"+Actual_TRC_Voucher_No);
					}
				}
				if (Document_Status_Column_Visibile == true) {
					String Expected_Document_Status = "Pending";
					String Actual_Document_Status = ds.XpGetText("//table[@id='tblrp']/tbody//tr["+aa+"]/td["+Document_Status_Column_no+"]/span");
					if(Expected_Document_Status.equalsIgnoreCase(Actual_Document_Status)) {
						ds.makeGreen("x", ("//table[@id='tblrp']/tbody//tr["+aa+"]/td["+Document_Status_Column_no+"]/span"));
					}else{ 
						pic = true;
						ds.makeRed("x", ("//table[@id='tblrp']/tbody//tr["+aa+"]/td["+Document_Status_Column_no+"]/span"));
						Issues=Issues+"\n "+("Expeced Document_Status:"+Expected_Document_Status+ " Actual Document_Status:"+Actual_Document_Status);
					}
				}
				if (Payout_Status_Column_Visibile == true) {
					String Expected_Payout_Status = "Pending";
					String Actual_Payout_Status = ds.XpGetText("//table[@id='tblrp']/tbody//tr["+aa+"]/td["+Payout_Status_Column_no+"]/span");
					if(Expected_Payout_Status.equalsIgnoreCase(Actual_Payout_Status)) {
						ds.makeGreen("x", ("//table[@id='tblrp']/tbody//tr["+aa+"]/td["+Payout_Status_Column_no+"]/span"));
					}else{ 
						pic = true;
						ds.makeRed("x", ("//table[@id='tblrp']/tbody//tr["+aa+"]/td["+Payout_Status_Column_no+"]/span"));
						Issues=Issues+"\n "+("Expeced Payout_Status:"+Expected_Payout_Status+ " Actual Payout_Status:"+Actual_Payout_Status);
					}
				}

				if(pic==true) {
					ds.TakeScreenshotOnImage("After Approval User Data not matching with Expected Data ",Issues,FolderName);
				}

				Assert.assertTrue(true);
				break;
			}
		}
	}





}
