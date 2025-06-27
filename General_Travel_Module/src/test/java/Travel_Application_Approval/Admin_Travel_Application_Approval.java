package Travel_Application_Approval;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import org.apache.poi.ss.usermodel.Sheet;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Admin_Side_Pre_Configuration.UserDetails_And_Masters_Data_Gathering;
import BaseSetup.DriverSetup;
import CommonClasses.Booking_Details_Creation_and_Validation;import All_Travel_Module_Creation_Data_Classes.Travel_Application_Data;
import All_Travel_Module_Creation_Data_Classes.Travel_Application_Data.TravelAdvanceDetails;
import All_Travel_Module_Creation_Data_Classes.Travel_Application_Data.TravelAgendaDetails;
import All_Travel_Module_Creation_Data_Classes.Travel_Application_Data.TravelApplicationDetails;
import All_Travel_Module_Creation_Data_Classes.Travel_Settlement_Application_Data;
import All_Travel_Module_Creation_Data_Classes.Travel_User_Details;

public class Admin_Travel_Application_Approval {

	static String FolderName = "Admin_Travel_Appli_Approval";
	static DriverSetup ds = new DriverSetup();



	@Test(priority = 1)
	public static void Admin_Travel_App_Approval_Login() throws Exception {
		ds.ImpWait(4);

		String URL = Travel_Application_Data.get_Travel_Application_URL();
		String AdminLoginID = Travel_Application_Data.get_Travel_Admin_LoginID();
		ds.getURL(URL);
		ds.idSendkeys("txtusename", AdminLoginID);
		ds.idSendkeys("txtpassword", "ultimatixh4m5#");
		ds.idClick("btnlogin");

		ds.idDropDownSelect("ctl00_ContentPlaceHolder1_left_Emp_Search", "Employee Code");

	}


	@Test(priority = 1,dependsOnMethods = "Admin_Travel_App_Approval_Login")
	public static void Admin_Travel_App_Approval_Duplication_Validation_and_Application_Selection() throws Exception {

		ds.ImpWait(4);

		List<String>totalTravelRecordsID = new ArrayList<String>();
		String TravelApplicationID= Travel_Application_Data.get_Travel_Application_ID();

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
		String Exp_EmployeeName = Travel_User_Details.get_Applicant_User_Name();
		String Exp_EmployeeCode = Travel_User_Details.get_Applicant_User_ID();
		String Exp_ReportingMangerName = Travel_User_Details.get_Applicant_Reporting_Manager();
		String Exp_Band = Travel_User_Details.get_Applicant_Band();
		String Exp_BranchName = Travel_User_Details.get_Applicant_Branch_Name_();
		String Exp_Designation = Travel_User_Details.get_Applicant_Designation();
		String Exp_Department = Travel_User_Details.get_Applicant_Department();
		String Exp_Grade = Travel_User_Details.get_Applicant_Grade();
		String Exp_EmpType = Travel_User_Details.get_Applicant_Employment_Type();
		String Exp_Category = Travel_User_Details.get_Applicant_Category();
		String Exp_SubBranch = Travel_User_Details.get_Applicant_Sub_Branch();
		String Exp_BussSegment = Travel_User_Details.get_Applicant_Bussiness_Segment();
		String Exp_VerticalName = Travel_User_Details.get_Applicant_Vertical_Name();
		String Exp_SubVerticalName = Travel_User_Details.get_Applicant_Sub_Vertical_Name();
		String Exp_ApplicationDate =Travel_User_Details.get_Applicant_Today_Date();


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

	
		ds.ImpWait(4);

		int total_Travel_Records_Headers = ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail']//th");

		int Country_Column_No = 0,
				From_To_Place_Column_No = 0,
				Reason_Column_No = 0,
				Instruct_By_Column_No = 0,
				Project_Column_No = 0,
				From_State_Column_No = 0,
				From_City_Column_No = 0,	
				To_State_Column_No = 0,
				To_City_Column_No = 0,
				Purpose_Column_No = 0,
				From_Date_Column_No = 0,
				Period_Column_No = 0,
				To_Date_Column_No = 0,
				Leave_Type_Column_No = 0,
				Remarks_Column_No = 0;


		boolean Country_Column_Visible = false,
				From_To_Place_Column_Visible = false,
				Reason_Column_Visible = false,
				Instruct_By_Column_Visible = false,
				Project_Column_Visible = false,
				From_State_Column_Visible = false,
				From_City_Column_Visible = false,	
				To_State_Column_Visible = false,
				To_City_Column_Visible = false,
				Purpose_Column_Visible = false,
				From_Date_Column_Visible = false,
				Period_Column_Visible = false,
				To_Date_Column_Visible = false,
				Leave_Type_Column_Visible = false,
				Remarks_Column_Visible = false;



		for(int i=1; i<=total_Travel_Records_Headers; i++) {
			String HeaderName = ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail']//th["+i+"]");

			if (HeaderName.equalsIgnoreCase("From State")) { From_State_Column_No = i; From_State_Column_Visible = true; }
			if (HeaderName.equalsIgnoreCase("From City")) { From_City_Column_No = i; From_City_Column_Visible = true; }
			if (HeaderName.equalsIgnoreCase("To State") || HeaderName.equalsIgnoreCase("State")) { To_State_Column_No = i; To_State_Column_Visible = true; }
			if (HeaderName.equalsIgnoreCase("To City") || HeaderName.equalsIgnoreCase("City")) { To_City_Column_No = i; To_City_Column_Visible = true; }
			if (HeaderName.contains("Purpose")) { Purpose_Column_No = i; Purpose_Column_Visible = true; }
			if (HeaderName.contains("From Date") || HeaderName.contains("Departure Date")) { From_Date_Column_No = i; From_Date_Column_Visible = true; }
			if (HeaderName.contains("Period")) { Period_Column_No = i; Period_Column_Visible = true; }
			if (HeaderName.contains("To Date")) { To_Date_Column_No = i; To_Date_Column_Visible = true; }
			if (HeaderName.contains("Leave Type")) { Leave_Type_Column_No = i; Leave_Type_Column_Visible = true; }
			if (HeaderName.contains("Remarks")) { Remarks_Column_No = i; Remarks_Column_Visible = true; }
			if (HeaderName.contains("Country")) { Country_Column_No = i; Country_Column_Visible = true; }
			if (HeaderName.contains("From & To Place")) { From_To_Place_Column_No = i; From_To_Place_Column_Visible = true; }
			if (HeaderName.contains("Reason")) { Reason_Column_No = i; Reason_Column_Visible = true; }
			if (HeaderName.contains("Project")) { Project_Column_No = i; Project_Column_Visible = true; }
			if (HeaderName.contains("Instruct")) { Instruct_By_Column_No = i; Instruct_By_Column_Visible = true; }

		}


		int Expected_Total_Travel_Records= TravelApplicationDetails.get_Total_Travel_Application_Records();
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
				String Expected_Country = TravelApplicationDetails.get_Travel_Application_Country(i);
				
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
				String Expected_From_To_Place = TravelApplicationDetails.get_Travel_Application_SO_No__FromToPlace(i);	
				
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
				String Expected_Reason = TravelApplicationDetails.get_Travel_Application_Reason(i);
			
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
				String Expected_Instruct_By = TravelApplicationDetails.get_Travel_Application_Instruct_By(i);
				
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
				String Expected_Project = TravelApplicationDetails.get_Travel_Application_Project(i); 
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
				String Expected_From_State = TravelApplicationDetails.get_Travel_Application_From_State(i); 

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
				String Expected_From_City = TravelApplicationDetails.get_Travel_Application_From_City(i);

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
				String Expected_To_State = TravelApplicationDetails.get_Travel_Application_To_State(i);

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
				String Expected_To_City = TravelApplicationDetails.get_Travel_Application_To_City(i);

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
				String Expected_Purpose = TravelApplicationDetails.get_Travel_Application_Purpose_Company(i);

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
				String Expected_From_Date =  ds.DateToString(TravelApplicationDetails.get_Travel_Application_From_Departure_Date(i));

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
				double Expected_Period = TravelApplicationDetails.get_Travel_Application_Period(i);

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
				String Expected_To_Date = ds.DateToString(TravelApplicationDetails.get_Travel_Application_To_Date(i));

				if(Actual_To_Date.equalsIgnoreCase(Expected_To_Date)) {
					ds.makeGreen("x", BaseXpath+"["+i+"]/td["+To_Date_Column_No+"]//span");
				}else{
					ds.makeRed("x", BaseXpath+"["+i+"]/td["+To_Date_Column_No+"]//span");
					pic =true;
					Issues = Issues+"\n"+ ("In "+i+" Record To_Date Details Missmatched,, Expected: "+Expected_To_Date+" and Actual :: Value: "+Actual_To_Date);
				}
			}
			if (Leave_Type_Column_Visible ==true){
				String Expected_Leave_Type = Travel_Application_Data.get_Travel_Approval_Leave_Type(i);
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
				String Expected_Remarks = TravelApplicationDetails.get_Travel_Application_Remarks(i);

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

	}


	@Test(priority = 3,dependsOnMethods = "Admin_Travel_App_Approval_Duplication_Validation_and_Application_Selection")
	public static void Admin_Travel_App_Approval_Booking_Details_Validation() throws Exception {

		ds.ImpWait(4);
		ds.xClick("//td[contains(text(),'Other Details')]");


		String TravelBookingTableXpath = "//table[@id='ctl00_ContentPlaceHolder3_Grv_Other']";
		// It will validate the Booking Details
		Booking_Details_Creation_and_Validation.Travel_Booking_Details_Validation(TravelBookingTableXpath, FolderName);

	}


	@Test(priority = 4,dependsOnMethods = "Admin_Travel_App_Approval_Duplication_Validation_and_Application_Selection")
	public static void Admin_Travel_App_Approval_Advance_Details_Validation() throws Exception {
		ds.ImpWait(5);
		
		ds.xClick("//td[normalize-space()='Advance Details']");
		int Expenses_Type_Cell=0,Amount_Cell=0,Description_Cell=0;
		int totalHeaders = ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder3_grv_AdvanceDetail']//th");
		
		for(int a =1; a<= totalHeaders;a++) {
			String HeaderName = ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder3_grv_AdvanceDetail']//th["+a+"]");
			if(HeaderName.contains("Expenses Type")) {
				Expenses_Type_Cell = a;
			}
			if(HeaderName.contains("Amount")) {
				Amount_Cell = a;
			}
			if(HeaderName.contains("Description")) {
				Description_Cell = a;
			}			
		}

		String baseXpath="//table[@id='ctl00_ContentPlaceHolder3_grv_AdvanceDetail']//tr[@class='middle_table']";

		int totalAdvanceDetails= ds.xTotalRecords(baseXpath);

		for(int i=1;i<=totalAdvanceDetails;i++) {

			String ActualExpenseName = ds.XpGetText(baseXpath+"["+i+"]/td["+Expenses_Type_Cell+"]//span");
			double ActualExpenseAmount =Double.valueOf(ds.XpGetText(baseXpath+"["+i+"]/td["+Amount_Cell+"]//span"));
			String ActualExpenseDescription = ds.XpGetText(baseXpath+"["+i+"]/td["+Description_Cell+"]//span");

			int totalAdvanceRecordsInExcel= TravelAdvanceDetails.get_Total_Travel_Advance_Records();

			for(int a=1;a<=totalAdvanceRecordsInExcel;a++) {
				boolean pic =false;
				String Issue = "";
				String ExpectedExpenseName = TravelAdvanceDetails.get_Travel_Advance_Type(a);
				if(ActualExpenseName.equalsIgnoreCase(ExpectedExpenseName)) {
					ds.makeGreen("x", baseXpath+"["+i+"]/td["+Expenses_Type_Cell+"]//span");

					double ExpectedExpenseAmount = TravelAdvanceDetails.get_Travel_Advance_Amount(a);
					String ExpectedExpenseDescription = TravelAdvanceDetails.get_Travel_Advance_Description(a);

					if(ExpectedExpenseAmount==(ActualExpenseAmount)) {
						ds.makeGreen("x", baseXpath+"["+i+"]/td["+Amount_Cell+"]//span");
					}else{
						ds.makeRed("x", baseXpath+"["+i+"]/td["+Amount_Cell+"]//span");
						pic=true;
						Issue=Issue+"\n "+("ExpenseAmount Details Showing Wrong, Expected: "+ExpectedExpenseAmount+" Actual: "+ActualExpenseAmount);
					}
					if(ActualExpenseDescription.equalsIgnoreCase(ExpectedExpenseDescription)) {
						ds.makeGreen("x", baseXpath+"["+i+"]/td["+Description_Cell+"]//span");
					}else{
						ds.makeRed("x", baseXpath+"["+i+"]/td["+Description_Cell+"]//span");
						pic=true;
						Issue=Issue+"\n "+("ExpenseDescription Details Showing Wrong, Expected: "+ExpectedExpenseDescription+" Actual: "+ActualExpenseDescription);
						
					}

					if(pic==true) {
						ds.TakeScreenshotOnImage("Expense details was showing Wrong for "+ExpectedExpenseName+" ",Issue,FolderName);
					}

					break;
				}
			}
		}
	}


	@Test(priority = 5,dependsOnMethods = "Admin_Travel_App_Approval_Duplication_Validation_and_Application_Selection")
	public static void Admin_Travel_App_Approval_Agenda_Details_Validation() throws Exception {
		ds.ImpWait(4);

		ds.xClick("//td[normalize-space()='Agenda Details']");

		boolean agendaDetailsPresent = TravelAgendaDetails.get_Agenda_Details_Add();
		if(agendaDetailsPresent==true) {

			String ExpectedTour_Agenda_Planned	= TravelAgendaDetails.get_Tour_Agenda_Planned();
			String ExpectedBusiness_Appointment_Planned	= TravelAgendaDetails.get_Business_Appointment_Agenda_Planned();
			String ExpectedTour_Appointment_Planned	= TravelAgendaDetails.get_Tour_Appointment_Agenda_Planned();

			String ActualTour_Agenda_Planned = ds.idGetText("ctl00_ContentPlaceHolder3_txt_Tour_Agenda");
			String ActualBusiness_Appointment_Planned = ds.idGetText("ctl00_ContentPlaceHolder3_Txt_bus_app");
			String ActualTour_Appointment_Planned = ds.idGetText("ctl00_ContentPlaceHolder3_txt_KRA");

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
	}


	@Test(priority = 6,dependsOnMethods = "Admin_Travel_App_Approval_Duplication_Validation_and_Application_Selection")
	public static void Admin_Travel_App_Approval() throws Exception {

		ds.ImpWait(10);


		String Approval = Travel_Application_Data.get_Admin_Travel_Application_Approval();

		switch(Approval) {


		case ("Approved"):
		case ("Approve"):{
			ds.xClick("//label[normalize-space()='Approve']");			
			break;
		}

		case ("Rejected"):{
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

			case ("Approved"):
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
			String TravelApplicationID= Travel_Application_Data.get_Travel_Application_ID();

			int totalTableRecords= ds.xTotalRecords("//table[@id='tblrp']/tbody//tr");
			for(int aa =1; aa<=totalTableRecords;aa++) {
				String TravelApplicationIDInTable = ds.XpGetText("//table[@id='tblrp']/tbody//tr["+aa+"]/td[2]/a");

				if(TravelApplicationIDInTable.equalsIgnoreCase(TravelApplicationID)) {
					ds.makeGreen("x", ("//table[@id='tblrp']/tbody//tr["+aa+"]/td[2]/a"));
					Assert.assertTrue(true);
					break;
				}
			}

		}else {
			Assert.assertTrue(false);
		}
	}


	@Test(priority = 1,dependsOnMethods = "Admin_Travel_App_Approval")
	public static void Admin_Travel_App_Approval_Approved_Travel_Application_Validation() throws Exception {
		ds.ImpWait(10);


		String TravelApplicationID= Travel_Application_Data.get_Travel_Application_ID();
		String Exp_ApplicationDate =ds.DateToString(Travel_Application_Data.get_Today_Date());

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

			if(HeaderName.equalsIgnoreCase("Application Code")) {Application_Code_Column_no=i;}
			else if(HeaderName.equalsIgnoreCase("Application Date")) {Application_Date_Column_no=i;Application_Date_Column_Visibile = true;}
			else if(HeaderName.equalsIgnoreCase("Employee Code")) {Employee_Code_Column_no=i;Employee_Code_Column_Visibile = true;}
			else if(HeaderName.equalsIgnoreCase("Employee Name")) {Employee_Name_Column_no=i;Employee_Name_Column_Visibile = true;}
			else if(HeaderName.equalsIgnoreCase("Branch")) {Branch_Column_no=i;Branch_Column_Visibile = true;}
			else if(HeaderName.equalsIgnoreCase("Manager")) {Manager_Column_no=i;Manager_Column_Visibile = true;}
			else if(HeaderName.equalsIgnoreCase("Status")) {Status_Column_no=i;Status_Column_Visibile = true;}
			else if(HeaderName.equalsIgnoreCase("Doc Receive")) {Doc_Receive_Column_no=i;Doc_Receive_Column_Visibile = true;}
			else if(HeaderName.equalsIgnoreCase("TRC Voucher No")) {TRC_Voucher_No_Column_no=i;TRC_Voucher_No_Column_Visibile = true;}
			else if(HeaderName.equalsIgnoreCase("Document Status")) {Document_Status_Column_no=i;Document_Status_Column_Visibile = true;}
			else if(HeaderName.equalsIgnoreCase("Payout Status")) {Payout_Status_Column_no=i;Payout_Status_Column_Visibile = true;}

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
					String Expected_Employee_Code = Travel_User_Details.get_Applicant_User_ID();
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
					String Expected_Employee_Name = Travel_User_Details.get_Applicant_User_Name();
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
					String Expected_Branch = Travel_User_Details.get_Applicant_Branch_Name_();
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
					String Expected_Manager = Travel_User_Details.get_Applicant_Reporting_Manager();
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

	// After approval validation in user side
	
	
	@Test(priority = 2,dependsOnMethods = "Admin_Travel_App_Approval")
	public static void ESS_Applicant_Login() throws Exception {
		ds.ImpWait(4);

		String URL = Travel_Application_Data.get_Travel_Application_URL();
		String Applicant_LoginID = Travel_Application_Data.get_Travel_Applicant_LoginID();

		ds.getURL(URL);
		ds.idSendkeys("txtusename",Applicant_LoginID);
		ds.idSendkeys("txtpassword","ultimatixh4m5#");
		ds.idClick("btnlogin");
		
		Travel_Application_Data.put_Docuement_Recived_Status("Pending");

		try {
			ds.idClick("ctl00_lbtnEss");
		} catch (Exception e) {		}

		// Closing the Change password pop up
		try {
			ds.EnableIdElement("ctl00_ContentPlaceHolder2_btnclosepopup");
			ds.idClick("ctl00_ContentPlaceHolder2_btnclosepopup");
		} catch (Exception e) {	}

		
		ds.ImpWait(1);
		try {
			ds.acceptAlert();
		} catch (Exception e) {				}
		
		
		ds.xClick("//a[@role='button']");
		ds.xClick("//span[normalize-space()='Travel Details']");
		//ds.xClick("//span[normalize-space()='Travel Tour Details']");
		ds.xClick("//span[normalize-space()='Travel Application']");
		FolderName = "Travel Application After Approval";
	}

	@Test(priority = 1,dependsOnMethods = "ESS_Applicant_Login")
	public static void ESS_Travel_App_Duplication_Validation_and_Application_Selection() throws Exception {
		ds.ImpWait(4);

		List<String>totalTravelRecordsID = new ArrayList<String>();
		String TravelApplicationID= Travel_Application_Data.get_Travel_Application_ID();

		ds.xClick("//label[normalize-space()='Approved']");
		int totalExistingTravelRecords=ds.xTotalRecords("//table[@id='tblrp']/tbody/tr");

		for(int a=1;a<=totalExistingTravelRecords;a++) {
			String applicationID=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+a+"]/td[2]/a");			
			totalTravelRecordsID.add(applicationID);			
		}

		// duplication validation
		HashSet<String> set = new HashSet<>(totalTravelRecordsID);

		if (set.size() < totalTravelRecordsID.size()) {
			System.err.println("There are duplicates in the Travel Records");	            
			ds.makeRed("x", "//table[@id='tblrp']/tbody/tr/td[2]"); 
			ds.TakeScreenshotOnImage("Duplicate Travel Records was Generating in ESS Approved travel application side ","",FolderName);	            
		} else {
			System.out.println("There are No duplicates in the Travel Records in ESS Approved travel application side ");
		}

		for(int a=1;a<=totalExistingTravelRecords;a++) {
			String applicationID=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+a+"]/td[2]/a");	
				if(applicationID.equalsIgnoreCase(TravelApplicationID)) {
				ds.makeGreen("x","//table[@id='tblrp']/tbody/tr["+a+"]/td[2]/a");
				ds.xClick("//table[@id='tblrp']/tbody/tr["+a+"]/td[2]/a");				
				Assert.assertTrue(true);
				break;				
			}else if(a==totalExistingTravelRecords) {
				Assert.assertTrue(false);
			}			
		}		
	}

	@Test(priority = 1,dependsOnMethods = "ESS_Travel_App_Duplication_Validation_and_Application_Selection")
	public static void ESS_Travel_Applicant_Profile_Validation() throws Exception {

		ds.ImpWait(4);

		String Issues = "";

		// Define ID variables
		String idEmpName = "ctl00_ContentPlaceHolder3_lblemp";
		String idSupervisor = "ctl00_ContentPlaceHolder3_lblEmpSupervisor";
		String idBand = "ctl00_ContentPlaceHolder3_lblBandName";
		String idBranch = "ctl00_ContentPlaceHolder3_lblBranchName";
		String idDesig = "ctl00_ContentPlaceHolder3_lblDesigName";
		String idDept = "ctl00_ContentPlaceHolder3_lblDeptName";
		String idGrade = "ctl00_ContentPlaceHolder3_lblGradeName";
		String idType = "ctl00_ContentPlaceHolder3_lblTypeName";
		String idSegment = "ctl00_ContentPlaceHolder3_lblSegmentName";
		String idVertical = "ctl00_ContentPlaceHolder3_lblVerticalName";
		String idSubVertical = "ctl00_ContentPlaceHolder3_lblSubVerticalName";
		String idCategory = "ctl00_ContentPlaceHolder3_lblCatName";
		String idSubBranch = "ctl00_ContentPlaceHolder3_lblSubBranchName";
		String idAppDate = "ctl00_ContentPlaceHolder3_lblApplicationDate";

		// User Profile Data at Approver Side
		String EmployeeName = ds.idGetText(idEmpName);
		String ReportingMangerName = ds.idGetText(idSupervisor);
		String Band = ds.idGetText(idBand);
		String BranchName = ds.idGetText(idBranch);
		String Designation = ds.idGetText(idDesig);
		String Department = ds.idGetText(idDept);
		String Grade = ds.idGetText(idGrade);
		String EmpType = ds.idGetText(idType);
		String BussSegment = ds.idGetText(idSegment);
		String VerticalName = ds.idGetText(idVertical);
		String SubVerticalName = ds.idGetText(idSubVertical);
		String Category = ds.idGetText(idCategory);
		String SubBranch = ds.idGetText(idSubBranch);
		String ApplicationDate = ds.idGetText(idAppDate);

		// Expected User Profile Data
		String Exp_EmployeeName = Travel_User_Details.get_Applicant_User_Name();
		String Exp_ReportingMangerName = Travel_User_Details.get_Applicant_Reporting_Manager();
		String Exp_Band = Travel_User_Details.get_Applicant_Band();
		String Exp_BranchName = Travel_User_Details.get_Applicant_Branch_Name_();
		String Exp_Designation = Travel_User_Details.get_Applicant_Designation();
		String Exp_Department = Travel_User_Details.get_Applicant_Department();
		String Exp_Grade = Travel_User_Details.get_Applicant_Grade();
		String Exp_EmpType = Travel_User_Details.get_Applicant_Employment_Type();
		String Exp_Category = Travel_User_Details.get_Applicant_Category();
		String Exp_SubBranch = Travel_User_Details.get_Applicant_Sub_Branch();
		String Exp_BussSegment = Travel_User_Details.get_Applicant_Bussiness_Segment();
		String Exp_VerticalName = Travel_User_Details.get_Applicant_Vertical_Name();
		String Exp_SubVerticalName = Travel_User_Details.get_Applicant_Sub_Vertical_Name();
		String Exp_ApplicationDate = Travel_User_Details.get_Applicant_Today_Date();

		// User Data Comparison
		boolean pic = false;

		// EmployeeName Validation
		if ((EmployeeName.contains(Exp_EmployeeName) && !EmployeeName.isEmpty()) || (Exp_EmployeeName.startsWith("--") && EmployeeName.isEmpty())) {
			ds.makeGreen("id", idEmpName);
		} else {
			pic = true;
			ds.makeRed("id", idEmpName);
			Issues += "\n Exp_EmployeeName: " + Exp_EmployeeName + " Actual EmployeeName: " + EmployeeName;
		}

		// ReportingMangerName Validation
		if ((ReportingMangerName.contains(Exp_ReportingMangerName) && !ReportingMangerName.isEmpty()) || (Exp_ReportingMangerName.startsWith("--") && ReportingMangerName.isEmpty())) {
			ds.makeGreen("id", idSupervisor);
		} else {
			pic = true;
			ds.makeRed("id", idSupervisor);
			Issues += "\n Expected ReportingMangerName: " + Exp_ReportingMangerName + " Actual ReportingMangerName: " + ReportingMangerName;
		}

		// Band Validation
		if ((Band.equalsIgnoreCase(Exp_Band) && !Band.isEmpty()) || (Exp_Band.startsWith("--") && (Band.isEmpty()||Band.startsWith("--")))) {
			ds.makeGreen("id", idBand);
		} else {
			pic = true;
			ds.makeRed("id", idBand);
			Issues += "\n Expected Band: " + Exp_Band + " Actual Band: " + Band;
		}

		// BranchName Validation
		if ((BranchName.equalsIgnoreCase(Exp_BranchName) && !BranchName.isEmpty()) || (Exp_BranchName.startsWith("--") && BranchName.isEmpty())) {
			ds.makeGreen("id", idBranch);
		} else {
			pic = true;
			ds.makeRed("id", idBranch);
			Issues += "\n Expected BranchName: " + Exp_BranchName + " Actual BranchName: " + BranchName;
		}

		// Designation Validation
		if ((Designation.equalsIgnoreCase(Exp_Designation) && !Designation.isEmpty()) || (Exp_Designation.startsWith("--") && Designation.isEmpty())) {
			ds.makeGreen("id", idDesig);
		} else {
			pic = true;
			ds.makeRed("id", idDesig);
			Issues += "\n Expected Designation: " + Exp_Designation + " Actual Designation: " + Designation;
		}

		// Department Validation
		if ((Department.equalsIgnoreCase(Exp_Department) && !Department.isEmpty()) || (Exp_Department.startsWith("--") && Department.isEmpty())) {
			ds.makeGreen("id", idDept);
		} else {
			pic = true;
			ds.makeRed("id", idDept);
			Issues += "\n Expected Department: " + Exp_Department + " Actual Department: " + Department;
		}

		// Grade Validation
		if ((Grade.equalsIgnoreCase(Exp_Grade) && !Grade.isEmpty()) || (Exp_Grade.startsWith("--") && Grade.isEmpty())) {
			ds.makeGreen("id", idGrade);
		} else {
			pic = true;
			ds.makeRed("id", idGrade);
			Issues += "\n Expected Grade: " + Exp_Grade + " Actual Grade: " + Grade;
		}

		// EmpType Validation
		if ((EmpType.equalsIgnoreCase(Exp_EmpType) && !EmpType.isEmpty()) || (Exp_EmpType.startsWith("--") && EmpType.isEmpty())) {
			ds.makeGreen("id", idType);
		} else {
			pic = true;
			ds.makeRed("id", idType);
			Issues += "\n Expected EmpType: " + Exp_EmpType + " Actual EmpType: " + EmpType;
		}

		// BussSegment Validation
		if ((BussSegment.equalsIgnoreCase(Exp_BussSegment) && !BussSegment.isEmpty()) || (Exp_BussSegment.startsWith("--") && BussSegment.isEmpty())) {
			ds.makeGreen("id", idSegment);
		} else {
			pic = true;
			ds.makeRed("id", idSegment);
			Issues += "\n Expected BussSegment: " + Exp_BussSegment + " Actual BussSegment: " + BussSegment;
		}

		// VerticalName Validation
		if ((VerticalName.equalsIgnoreCase(Exp_VerticalName) && !VerticalName.isEmpty()) || (Exp_VerticalName.startsWith("--") && VerticalName.isEmpty())) {
			ds.makeGreen("id", idVertical);
		} else {
			pic = true;
			ds.makeRed("id", idVertical);
			Issues += "\n Expected VerticalName: " + Exp_VerticalName + " Actual VerticalName: " + VerticalName;
		}

		// SubVerticalName Validation
		if ((SubVerticalName.equalsIgnoreCase(Exp_SubVerticalName) && !SubVerticalName.isEmpty()) || (Exp_SubVerticalName.startsWith("--") && SubVerticalName.isEmpty())) {
			ds.makeGreen("id", idSubVertical);
		} else {
			pic = true;
			ds.makeRed("id", idSubVertical);
			Issues += "\n Expected SubVerticalName: " + Exp_SubVerticalName + " Actual SubVerticalName: " + SubVerticalName;
		}

		// Category Validation
		if ((Category.equalsIgnoreCase(Exp_Category) && !Category.isEmpty()) || (Exp_Category.startsWith("--") && Category.isEmpty())) {
			ds.makeGreen("id", idCategory);
		} else {
			pic = true;
			ds.makeRed("id", idCategory);
			Issues += "\n Expected Category: " + Exp_Category + " Actual Category: " + Category;
		}

		// SubBranch Validation
		if ((SubBranch.equalsIgnoreCase(Exp_SubBranch) && !SubBranch.isEmpty()) || (Exp_SubBranch.startsWith("--") && SubBranch.isEmpty())) {
			ds.makeGreen("id", idSubBranch);
		} else {
			pic = true;
			ds.makeRed("id", idSubBranch);
			Issues += "\n Expected SubBranch: " + Exp_SubBranch + " Actual SubBranch: " + SubBranch;
		}

		// ApplicationDate Validation
		if (ApplicationDate.equalsIgnoreCase(Exp_ApplicationDate)) {
			ds.makeGreen("id", idAppDate);
		} else {
			pic = true;
			ds.makeRed("id", idAppDate);
			Issues += "\n Expected ApplicationDate: " + Exp_ApplicationDate + " Actual ApplicationDate: " + ApplicationDate;
		}


		if(pic==true) {
			ds.TakeScreenshotOnImage("User Profile data in Approved travel application side  was not matching with Actual data ",Issues, FolderName);
		}

	}

	@Test(priority = 2,dependsOnMethods = "ESS_Travel_App_Duplication_Validation_and_Application_Selection")
	public static void ESS_Travel_App_Records_Validation() throws Exception {
		ds.ImpWait(4);

		int total_Travel_Records_Headers = ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail']//th");

		int Country_Column_No = 0,From_To_Place_Column_No = 0,Reason_Column_No = 0,Instruct_By_Column_No = 0,Project_Column_No = 0,From_State_Column_No = 0,
				From_City_Column_No = 0,To_State_Column_No = 0,To_City_Column_No = 0,Purpose_Column_No = 0,From_Date_Column_No = 0,Period_Column_No = 0,
				To_Date_Column_No = 0,Leave_Type_Column_No = 0,Remarks_Column_No = 0,Booking_Details_Column_No = 0,Add_Column_No = 0,Delete_Column_No = 0;


		boolean Country_Column_Visible = false,From_To_Place_Column_Visible = false,Reason_Column_Visible = false,Instruct_By_Column_Visible = false,
				Project_Column_Visible = false,From_State_Column_Visible = false,From_City_Column_Visible = false,To_State_Column_Visible = false,
				To_City_Column_Visible = false,Purpose_Column_Visible = false,From_Date_Column_Visible = false,Period_Column_Visible = false,
				To_Date_Column_Visible = false,Leave_Type_Column_Visible = false,Remarks_Column_Visible = false,Add_Column_Visible = false,
				Delete_Column_Visible = false,Booking_Details_Column_Visible = false;



		for (int i = 1; i <= total_Travel_Records_Headers; i++) {
		    String headerName = ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail']//th[" + i + "]");

		    if (headerName.contains("From State")) {
		        From_State_Column_No = i;
		        From_State_Column_Visible = true;
		    } else if (headerName.contains("From City")) {
		        From_City_Column_No = i;
		        From_City_Column_Visible = true;
		    } else if (headerName.contains("To State")||headerName.equalsIgnoreCase("State")) {
		        To_State_Column_No = i;
		        To_State_Column_Visible = true;
		    } else if (headerName.contains("To City")||headerName.equalsIgnoreCase("City")) {
		        To_City_Column_No = i;
		        To_City_Column_Visible = true;
		    } else if (headerName.contains("Purpose")) {
		        Purpose_Column_No = i;
		        Purpose_Column_Visible = true;
		    } else if (headerName.contains("From Date")) {
		        From_Date_Column_No = i;
		        From_Date_Column_Visible = true;
		    } else if (headerName.contains("Period")) {
		        Period_Column_No = i;
		        Period_Column_Visible = true;
		    } else if (headerName.contains("To Date")) {
		        To_Date_Column_No = i;
		        To_Date_Column_Visible = true;
		    } else if (headerName.contains("Leave Type")) {
		        Leave_Type_Column_No = i;
		        Leave_Type_Column_Visible = true;
		    } else if (headerName.contains("Remarks")) {
		        Remarks_Column_No = i;
		        Remarks_Column_Visible = true;
		    } else if (headerName.contains("Booking Details")) {
		        Booking_Details_Column_No = i;
		        Booking_Details_Column_Visible = true;
		    } else if (headerName.contains("Add")) {
		        Add_Column_No = i;
		        Add_Column_Visible = true;
		    } else if (headerName.contains("Country")) {
		        Country_Column_No = i;
		        Country_Column_Visible = true;
		    } else if (headerName.contains("From & To Place")) {
		        From_To_Place_Column_No = i;
		        From_To_Place_Column_Visible = true;
		    } else if (headerName.contains("Reason")) {
		        Reason_Column_No = i;
		        Reason_Column_Visible = true;
		    } else if (headerName.contains("Project")) {
		        Project_Column_No = i;
		        Project_Column_Visible = true;
		    } else if (headerName.contains("Instruct")) {
		        Instruct_By_Column_No = i;
		        Instruct_By_Column_Visible = true;
		    }
		}


 

		int Expected_Total_Travel_Records=TravelApplicationDetails.get_Total_Travel_Application_Records();
		int Actual_Total_Travel_Records = ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail']//tr[@class]");

		if(Expected_Total_Travel_Records==Actual_Total_Travel_Records) {
			ds.makeGreen("x", "//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail']//tr[@class]");
		}else{
			ds.makeRed("x", "//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail']//tr[@class]");
		}

		for(int i=1;i<=Actual_Total_Travel_Records;i++) {
			boolean pic =false;
			String Issues = "";

			String BaseXpath="//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail']//tr[@class]";

			if (Country_Column_Visible ==true){
				String Actual_Country = ds.XpGetText(BaseXpath+"["+i+"]/td["+Country_Column_No+"]//span");
				String Expected_Country = TravelApplicationDetails.get_Travel_Application_Country(i);


				if(Actual_Country.equalsIgnoreCase(Expected_Country)) {
					ds.makeGreen("x", BaseXpath+"["+i+"]/td["+Country_Column_No+"]//span");
				}else{
					ds.makeRed("x", BaseXpath+"["+i+"]/td["+Country_Column_No+"]//span");
					pic = true; Issues = Issues + "\n "+("Country Details Missmatched ,Expected :: "+Expected_Country+" and Actual :Value: "+Actual_Country);
				}
			}

			if (From_To_Place_Column_Visible ==true){
				String Actual_From_To_Place = ds.XpGetText(BaseXpath+"["+i+"]/td["+From_To_Place_Column_No+"]//span");
				String Expected_From_To_Place = TravelApplicationDetails.get_Travel_Application_SO_No__FromToPlace(i);				
				
				if(Actual_From_To_Place.equalsIgnoreCase(Expected_From_To_Place)) {
					ds.makeGreen("x", BaseXpath+"["+i+"]/td["+From_To_Place_Column_No+"]//span");
				}else{
					ds.makeRed("x", BaseXpath+"["+i+"]/td["+From_To_Place_Column_No+"]//span");
					pic = true; Issues = Issues + "\n "+("From_To_Place Details Missmatched ,, Expected :: "+Expected_From_To_Place+" and Actual :Value: "+Actual_From_To_Place);
				}
			}
			if (Reason_Column_Visible ==true){
				String Actual_Reason = ds.XpGetText(BaseXpath+"["+i+"]/td["+Reason_Column_No+"]//span");
				String Expected_Reason = TravelApplicationDetails.get_Travel_Application_Reason(i);

				if(Actual_Reason.equalsIgnoreCase(Expected_Reason)) {
					ds.makeGreen("x", BaseXpath+"["+i+"]/td["+Reason_Column_No+"]//span");
				}else{
					ds.makeRed("x", BaseXpath+"["+i+"]/td["+Reason_Column_No+"]//span");
					pic = true; Issues = Issues + "\n "+("Reason Details Missmatched ,, Expected :: "+Expected_Reason+" and Actual :Value: "+Actual_Reason);
				}
			}
			if (Instruct_By_Column_Visible ==true){
				String Actual_Instruct_By = ds.XpGetText(BaseXpath+"["+i+"]/td["+Instruct_By_Column_No+"]//span");
				String Expected_Instruct_By = TravelApplicationDetails.get_Travel_Application_Instruct_By(i);

				if(Actual_Instruct_By.equalsIgnoreCase(Expected_Instruct_By)) {
					ds.makeGreen("x", BaseXpath+"["+i+"]/td["+Instruct_By_Column_No+"]//span");
				}else{
					ds.makeRed("x", BaseXpath+"["+i+"]/td["+Instruct_By_Column_No+"]//span");
					pic = true; Issues = Issues + "\n "+("Instruct_By Details Missmatched ,, Expected :: "+Expected_Instruct_By+" and Actual :Value: "+Actual_Instruct_By);
				}
			}
			if (Project_Column_Visible ==true){
				String Actual_Project = ds.XpGetText(BaseXpath+"["+i+"]/td["+Project_Column_No+"]//span");
				String Expected_Project = TravelApplicationDetails.get_Travel_Application_Project(i);

				if(Actual_Project.equalsIgnoreCase(Expected_Project)) {
					ds.makeGreen("x", BaseXpath+"["+i+"]/td["+Project_Column_No+"]//span");
				}else{
					ds.makeRed("x", BaseXpath+"["+i+"]/td["+Project_Column_No+"]//span");
					pic = true; Issues = Issues + "\n "+("Project Details Missmatched ,, Expected :: "+Expected_Project+" and Actual :Value: "+Actual_Project);
				}
			}
			if (From_State_Column_Visible ==true){
				String Actual_From_State = ds.XpGetText(BaseXpath+"["+i+"]/td["+From_State_Column_No+"]//span");
				String Expected_From_State = TravelApplicationDetails.get_Travel_Application_From_State(i);

				if(Actual_From_State.equalsIgnoreCase(Expected_From_State)) {
					ds.makeGreen("x", BaseXpath+"["+i+"]/td["+From_State_Column_No+"]//span");
				}else{
					ds.makeRed("x", BaseXpath+"["+i+"]/td["+From_State_Column_No+"]//span");
					pic = true; Issues = Issues + "\n "+("From_State Details Missmatched ,, Expected :: "+Expected_From_State+" and Actual :Value: "+Actual_From_State);
				}
			}
			if (From_City_Column_Visible ==true){
				String Actual_From_City = ds.XpGetText(BaseXpath+"["+i+"]/td["+From_City_Column_No+"]//span");
				String Expected_From_City = TravelApplicationDetails.get_Travel_Application_From_City(i);

				if(Actual_From_City.equalsIgnoreCase(Expected_From_City)) {
					ds.makeGreen("x", BaseXpath+"["+i+"]/td["+From_City_Column_No+"]//span");
				}else{
					ds.makeRed("x", BaseXpath+"["+i+"]/td["+From_City_Column_No+"]//span");
					pic = true; Issues = Issues + "\n "+("From_City Details Missmatched ,, Expected :: "+Expected_From_City+" and Actual :Value: "+Actual_From_City);
				}
			}	
			if (To_State_Column_Visible ==true){
				String Actual_To_State = ds.XpGetText(BaseXpath+"["+i+"]/td["+To_State_Column_No+"]//span");
				String Expected_To_State = TravelApplicationDetails.get_Travel_Application_To_State(i);				
				if(Actual_To_State.equalsIgnoreCase(Expected_To_State)) {
					ds.makeGreen("x", BaseXpath+"["+i+"]/td["+To_State_Column_No+"]//span");
				}else{
					ds.makeRed("x", BaseXpath+"["+i+"]/td["+To_State_Column_No+"]//span");
					pic = true; Issues = Issues + "\n "+("To_State Details Missmatched ,, Expected :: "+Expected_To_State+" and Actual :Value: "+Actual_To_State);
				}
			}
			if (To_City_Column_Visible ==true){
				String Actual_To_City = ds.XpGetText(BaseXpath+"["+i+"]/td["+To_City_Column_No+"]//span");
				String Expected_To_City = TravelApplicationDetails.get_Travel_Application_To_City(i);

				if(Actual_To_City.equalsIgnoreCase(Expected_To_City)) {
					ds.makeGreen("x", BaseXpath+"["+i+"]/td["+To_City_Column_No+"]//span");
				}else{
					ds.makeRed("x", BaseXpath+"["+i+"]/td["+To_City_Column_No+"]//span");
					pic = true; Issues = Issues + "\n "+("To_City Details Missmatched ,, Expected :: "+Expected_To_City+" and Actual :Value: "+Actual_To_City);
				}
			}
			if (Purpose_Column_Visible ==true){
				String Actual_Purpose = ds.XpGetText(BaseXpath+"["+i+"]/td["+Purpose_Column_No+"]//span");
				String Expected_Purpose = TravelApplicationDetails.get_Travel_Application_Purpose_Company(i);

				if(Actual_Purpose.equalsIgnoreCase(Expected_Purpose)) {
					ds.makeGreen("x", BaseXpath+"["+i+"]/td["+Purpose_Column_No+"]//span");
				}else{
					ds.makeRed("x", BaseXpath+"["+i+"]/td["+Purpose_Column_No+"]//span");
					pic = true; Issues = Issues + "\n "+("Purpose Details Missmatched ,, Expected :: "+Expected_Purpose+" and Actual :Value: "+Actual_Purpose);
				}
			}
			if (From_Date_Column_Visible ==true){
				String Actual_From_Date = ds.XpGetText(BaseXpath+"["+i+"]/td["+From_Date_Column_No+"]//span");
				String Expected_From_Date =  ds.DateToString(TravelApplicationDetails.get_Travel_Application_From_Departure_Date(i));

				if(Actual_From_Date.equalsIgnoreCase(Expected_From_Date)) {
					ds.makeGreen("x", BaseXpath+"["+i+"]/td["+From_Date_Column_No+"]//span");
				}else{
					ds.makeRed("x", BaseXpath+"["+i+"]/td["+From_Date_Column_No+"]//span");
					pic = true; Issues = Issues + "\n "+("From_Date Details Missmatched ,, Expected :: "+Expected_From_Date+" and Actual :Value: "+Actual_From_Date);
				}
			}
			if (Period_Column_Visible ==true){
				double Actual_Period =Double.valueOf( ds.XpGetText(BaseXpath+"["+i+"]/td["+Period_Column_No+"]//span"));
				double Expected_Period = TravelApplicationDetails.get_Travel_Application_Period(i);

				if(Actual_Period==(Expected_Period)) {
					ds.makeGreen("x", BaseXpath+"["+i+"]/td["+Period_Column_No+"]//span");
				}else{
					ds.makeRed("x", BaseXpath+"["+i+"]/td["+Period_Column_No+"]//span");
					pic = true; Issues = Issues + "\n "+("Period Details Missmatched ,, Expected :: "+Expected_Period+" and Actual :Value: "+Actual_Period);
				}
			}
			if (To_Date_Column_Visible ==true){
				String Actual_To_Date = ds.XpGetText(BaseXpath+"["+i+"]/td["+To_Date_Column_No+"]//span");
				String Expected_To_Date = ds.DateToString(TravelApplicationDetails.get_Travel_Application_To_Date(i));

				if(Actual_To_Date.equalsIgnoreCase(Expected_To_Date)) {
					ds.makeGreen("x", BaseXpath+"["+i+"]/td["+To_Date_Column_No+"]//span");
				}else{
					ds.makeRed("x", BaseXpath+"["+i+"]/td["+To_Date_Column_No+"]//span");
					pic = true; Issues = Issues + "\n "+("To_Date Details Missmatched ,, Expected :: "+Expected_To_Date+" and Actual :Value: "+Actual_To_Date);
				}
			}
			if (Leave_Type_Column_Visible ==true){
				String Expected_Leave_Type = Travel_Application_Data.get_Travel_Approval_Leave_Type(1);
				ds.xDropDownSelect((BaseXpath+"["+i+"]/td["+Leave_Type_Column_No+"]/select"), Expected_Leave_Type);
				String Actual_Leave_Type = ds.xGetDrpSelectedOption(BaseXpath+"["+i+"]/td["+Leave_Type_Column_No+"]/select");

				if(Actual_Leave_Type.equalsIgnoreCase(Expected_Leave_Type)) {
					ds.makeGreen("x", BaseXpath+"["+i+"]/td["+Leave_Type_Column_No+"]/select");
				}else{
					ds.makeRed("x", BaseXpath+"["+i+"]/td["+Leave_Type_Column_No+"]/select");
					pic = true; Issues = Issues + "\n "+("Leave_Type Details Missmatched ,, Expected :: "+Expected_Leave_Type+" and Actual :Value: "+Actual_Leave_Type);
				}
			}
			if (Remarks_Column_Visible ==true){
				String Actual_Remarks = ds.XpGetText(BaseXpath+"["+i+"]/td["+Remarks_Column_No+"]//span");
				String Expected_Remarks = TravelApplicationDetails.get_Travel_Application_Remarks(i);				
				if(Actual_Remarks.equalsIgnoreCase(Expected_Remarks)) {
					ds.makeGreen("x", BaseXpath+"["+i+"]/td["+Remarks_Column_No+"]//span");
				}else{
					ds.makeRed("x", BaseXpath+"["+i+"]/td["+Remarks_Column_No+"]//span");
					pic = true; Issues = Issues + "\n "+("Remarks Details Missmatched ,, Expected :: "+Expected_Remarks+" and Actual :Value: "+Actual_Remarks);
				}
			}

			if(pic ==true) {
				ds.TakeScreenshotOnImage("In Travel Record "+i+",  Data Missmatched ",Issues,FolderName);
				pic=false;
				Issues="";
			}
		}
	}

	@Test(priority = 3,dependsOnMethods = "ESS_Travel_App_Duplication_Validation_and_Application_Selection")
	public static void ESSTravel_App_Approval_Booking_Details_Validation() throws Exception {

		ds.ImpWait(4);
		ds.xClick("//td[contains(text(),'Other Details')]");
		String TraveBookingDetailsBaseXpath = "//table[@id='ctl00_ContentPlaceHolder3_Grv_Other']";

		Booking_Details_Creation_and_Validation.Travel_Booking_Details_Validation(TraveBookingDetailsBaseXpath, FolderName);

	}

	@Test(priority = 4,dependsOnMethods = "ESS_Travel_App_Duplication_Validation_and_Application_Selection")
	public static void ESS_Travel_App_Approval_Advance_Details_Validation() throws Exception {
		ds.ImpWait(5);
		
		ds.xClick("//td[normalize-space()='Advance Details']");
		int Expenses_Type_Cell=0,Amount_Cell=0,Description_Cell=0;
		int totalHeaders = ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder3_grv_AdvanceDetail']//th");
		
		for(int a =1; a<= totalHeaders;a++) {
			String HeaderName = ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder3_grv_AdvanceDetail']//th["+a+"]");
			if(HeaderName.contains("Expense")) {
				Expenses_Type_Cell = a;
			}
			if(HeaderName.contains("Amount")) {
				Amount_Cell = a;
			}
			if(HeaderName.contains("Description")) {
				Description_Cell = a;
			}			
		}

		String baseXpath="//table[@id='ctl00_ContentPlaceHolder3_grv_AdvanceDetail']//tr[@class='middle_table']";

		int totalAdvanceDetails= ds.xTotalRecords(baseXpath);

		for(int i=1;i<=totalAdvanceDetails;i++) {

			String ActualExpenseName = ds.XpGetText(baseXpath+"["+i+"]/td["+Expenses_Type_Cell+"]//span");
			double ActualExpenseAmount =Double.valueOf(ds.XpGetText(baseXpath+"["+i+"]/td["+Amount_Cell+"]//span"));
			String ActualExpenseDescription = ds.XpGetText(baseXpath+"["+i+"]/td["+Description_Cell+"]//span");

			int totalAdvanceRecordsInExcel= TravelAdvanceDetails.get_Total_Travel_Advance_Records();

			for(int a=1;a<=totalAdvanceRecordsInExcel;a++) {
				boolean pic =false;
				String Issue = "";
				String ExpectedExpenseName = TravelAdvanceDetails.get_Travel_Advance_Type(a);
				if(ActualExpenseName.equalsIgnoreCase(ExpectedExpenseName)) {
					ds.makeGreen("x", baseXpath+"["+i+"]/td["+Expenses_Type_Cell+"]//span");

					double ExpectedExpenseAmount = TravelAdvanceDetails.get_Travel_Advance_Amount(a);
					String ExpectedExpenseDescription = TravelAdvanceDetails.get_Travel_Advance_Description(a);

					if(ExpectedExpenseAmount==(ActualExpenseAmount)) {
						ds.makeGreen("x", baseXpath+"["+i+"]/td["+Amount_Cell+"]//span");
					}else{
						ds.makeRed("x", baseXpath+"["+i+"]/td["+Amount_Cell+"]//span");
						pic=true;
						Issue=Issue+"\n "+("ExpenseAmount Details Showing Wrong, Expected: "+ExpectedExpenseAmount+" Actual: "+ActualExpenseAmount);
					}
					if(ActualExpenseDescription.equalsIgnoreCase(ExpectedExpenseDescription)) {
						ds.makeGreen("x", baseXpath+"["+i+"]/td["+Description_Cell+"]//span");
					}else{
						ds.makeRed("x", baseXpath+"["+i+"]/td["+Description_Cell+"]//span");
						pic=true;
						Issue=Issue+"\n "+("ExpenseDescription Details Showing Wrong, Expected: "+ExpectedExpenseDescription+" Actual: "+ActualExpenseDescription);
						
					}

					if(pic==true) {
						ds.TakeScreenshotOnImage("Expense details was showing Wrong for "+ExpectedExpenseName+" ",Issue,FolderName);
					}

					break;
				}
			}
		}
	}

	@Test(priority = 5,dependsOnMethods = "ESS_Travel_App_Duplication_Validation_and_Application_Selection")
	public static void ESS_Travel_App_Approval_Agenda_Details_Validation() throws Exception {
		ds.ImpWait(4);

		ds.xClick("//td[normalize-space()='Agenda Details']");

		boolean agendaDetailsPresent = TravelAgendaDetails.get_Agenda_Details_Add();
		if(agendaDetailsPresent==true) {

			String ExpectedTour_Agenda_Planned	= TravelAgendaDetails.get_Tour_Agenda_Planned();
			String ExpectedBusiness_Appointment_Planned	= TravelAgendaDetails.get_Business_Appointment_Agenda_Planned();
			String ExpectedTour_Appointment_Planned	= TravelAgendaDetails.get_Tour_Appointment_Agenda_Planned();

			String ActualTour_Agenda_Planned = ds.idGetText("ctl00_ContentPlaceHolder3_txt_Tour_Agenda");
			String ActualBusiness_Appointment_Planned = ds.idGetText("ctl00_ContentPlaceHolder3_Txt_bus_app");
			String ActualTour_Appointment_Planned = ds.idGetText("ctl00_ContentPlaceHolder3_txt_KRA");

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
				ds.TakeScreenshotOnImage("Agenda Details was showing Wrong in applicant side after approval","",FolderName);
			}
			
		}
	}

	
	
	
	
}
