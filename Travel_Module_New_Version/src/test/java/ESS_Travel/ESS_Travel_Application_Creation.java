package ESS_Travel;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import Admin_Side.Applicant_Data_Gathering;
import BaseSetup.DriverSetup;
import CommonClasses.Booking_Details_Creation_and_Validation;
import CommonClasses.Dates_City_Details_adding_in_Settlement_Application;
import CommonClasses.Travel_Application_Data;
import CommonClasses.Travel_Settlement_Application_Data;
import CommonClasses.Travel_User_Details;

public class ESS_Travel_Application_Creation {


	private static String test_File =System.getProperty("user.dir")+("\\Travel_Files\\Travel_Issues_Pictures\\Testing Upload Files\\Test Upload File.PNG");

	static String FolderName="ESS_Travel_Application_Creation";
	static DriverSetup ds = new DriverSetup();

	public static List<String> totalExistingTravelRecordsID= new ArrayList<>();

	@Test(priority = 1)
	public static void ESS_Applicant_Login() throws Exception {
		ds.ImpWait(4);

		if(Travel_Application_Data.get_Masters_Data_Applicant_Data()==true) {
			Applicant_Data_Gathering.Travel_Admin_Login();
			//Applicant_Data_Gathering.travelModeMasterDataCollection();
			//Applicant_Data_Gathering.travelModesDesignationWise();
			Applicant_Data_Gathering.Travel_Applicant_User_Details_Gathering();

			Applicant_Data_Gathering.User_Applicable_Travel_Modes();
			ds.AdminLogOut();				
		} 

		String URL = Travel_Application_Data.get_Travel_Application_URL();
		String Applicant_LoginID = Travel_Application_Data.get_Travel_Applicant_LoginID();

		ds.getURL(URL);
		ds.idSendkeys("txtusename",Applicant_LoginID);
		ds.idSendkeys("txtpassword","ultimatixh4m5#");
		ds.idClick("btnlogin");

		try {
			ds.idClick("ctl00_lbtnEss");
		} catch (Exception e) {		}

		// Closing the Change password pop up
		try {
			ds.EnableIdElement("ctl00_ContentPlaceHolder2_btnclosepopup");
			ds.idClick("ctl00_ContentPlaceHolder2_btnclosepopup");
		} catch (Exception e) {	}

		ds.xClick("//a[@role='button']");
		ds.xClick("//span[normalize-space()='Travel Tour Details']");
		ds.xClick("//span[normalize-space()='Travel Application']");
	}


	@Test(priority = 1, dependsOnMethods = "ESS_Applicant_Login")
	public static void Existing_Tavel_Tickets_Storing() throws Exception {

		ds.ImpWait(4);

		ds.xClick("//label[normalize-space()='Pending']");
		int totalExistingTravelRecords=ds.xTotalRecords("//table[@id='tblrp']/tbody/tr");

		for(int a=1;a<=totalExistingTravelRecords;a++) {
			String applicationID=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+a+"]/td[2]/a");			
			totalExistingTravelRecordsID.add(applicationID);			
		}

		// duplication validation
		HashSet<String> set = new HashSet<>(totalExistingTravelRecordsID);

		if (set.size() < totalExistingTravelRecordsID.size()) {
			System.err.println("There are duplicates in the Travel Records");	            
			ds.makeRed("x", "//table[@id='tblrp']/tbody/tr/td[2]");
			ds.TakeScreenshotOnImage("Duplicate Travel Records was Generating in ESS travel application","",FolderName);	            
		} else {
			System.out.println("There are No duplicates in the Travel Records");
		}	

	}

	@Test(priority = 2 ,dependsOnMethods = "ESS_Applicant_Login")
	public static void ESS_Applicant_Profile_Data_Validation() throws Exception {
		ds.ImpWait(4);

		try {
			ds.idClick("ctl00_ContentPlaceHolder3_btn_head_add");
		} catch (Exception e) {}

		// User Profile Data
		String EmployeeNameID = "ctl00_ContentPlaceHolder3_lblemp";
		String ReportingMangerNameID = "ctl00_ContentPlaceHolder3_lblEmpSupervisor";
		String BandID = "ctl00_ContentPlaceHolder3_lblBandName";
		String BranchNameID = "ctl00_ContentPlaceHolder3_lblBranchName";
		String DesignationID = "ctl00_ContentPlaceHolder3_lblDesigName";
		String DepartmentID = "ctl00_ContentPlaceHolder3_lblDeptName";
		String GradeID = "ctl00_ContentPlaceHolder3_lblGradeName";
		String EmpTypeID = "ctl00_ContentPlaceHolder3_lblTypeName";
		String BussSegmentID = "ctl00_ContentPlaceHolder3_lblSegmentName";
		String VerticalNameID = "ctl00_ContentPlaceHolder3_lblVerticalName";
		String SubVerticalNameID = "ctl00_ContentPlaceHolder3_lblSubVerticalName";
		String CategoryID = "ctl00_ContentPlaceHolder3_lblCatName";
		String SubBranchID = "ctl00_ContentPlaceHolder3_lblSubBranchName";
		String ApplicationDateID = "ctl00_ContentPlaceHolder3_lblApplicationDate";


		String EmployeeName = ds.idGetText(EmployeeNameID);
		String ReportingMangerName = ds.idGetText(ReportingMangerNameID);
		String Band = ds.idGetText(BandID);
		String BranchName = ds.idGetText(BranchNameID);
		String Designation = ds.idGetText(DesignationID);
		String Department = ds.idGetText(DepartmentID);
		String Grade = ds.idGetText(GradeID);
		String EmpType = ds.idGetText(EmpTypeID);
		String BussSegment = ds.idGetText(BussSegmentID);
		String VerticalName = ds.idGetText(VerticalNameID);
		String SubVerticalName = ds.idGetText(SubVerticalNameID);
		String Category = ds.idGetText(CategoryID);
		String SubBranch = ds.idGetText(SubBranchID);
		String ApplicationDate = ds.idGetText(ApplicationDateID);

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


		String Exp_ApplicationDate =Travel_User_Details.get_Applicant_Today_Date();


		////////User Data Comparison

		boolean pic =false;
		String Issues = "";

		// EmployeeName Validation
		if( (EmployeeName.equalsIgnoreCase(Exp_EmployeeName) && !EmployeeName.isEmpty()) || ( Exp_EmployeeName.startsWith("--") && EmployeeName.isEmpty()) ) {
			ds.makeGreen("id", EmployeeNameID);
		}else {
			pic=true;
			ds.makeRed("id", EmployeeNameID);
			Issues=Issues+"\n "+("Expected: "+Exp_EmployeeName+" Actual: "+EmployeeName);
		}

		// ReportingMangerName Validation
		if( (ReportingMangerName.contains(Exp_ReportingMangerName) && ! ReportingMangerName.isEmpty()) || ( Exp_ReportingMangerName.startsWith("--") && ReportingMangerName.isEmpty()) ) {
			ds.makeGreen("id", ReportingMangerNameID);
		}else {
			pic=true;
			ds.makeRed("id", ReportingMangerNameID);
			Issues=Issues+"\n "+("Expected: "+Exp_ReportingMangerName+" Actual: "+ReportingMangerName);
		}

		// Band Validation
		if( (Band.equalsIgnoreCase(Exp_Band)&& !Band .isEmpty()) || ( Exp_Band.startsWith("--") && Band .isEmpty()) ) {
			ds.makeGreen("id", BandID);
		}else {
			pic=true;
			ds.makeRed("id", BandID);
			Issues=Issues+"\n "+("Expected: "+Exp_Band+" Actual: "+Band);
		}

		// BranchName Validation
		if( (BranchName.equalsIgnoreCase(Exp_BranchName)&& !BranchName .isEmpty()) || ( Exp_BranchName.startsWith("--") && BranchName .isEmpty()) ) {
			ds.makeGreen("id", BranchNameID);
		}else {
			pic=true;
			ds.makeRed("id", BranchNameID);
			Issues=Issues+"\n "+("Expected: "+Exp_BranchName+" Actual: "+BranchName);
		}

		// Designation Validation
		if( (Designation.equalsIgnoreCase(Exp_Designation)&& ! Designation.isEmpty()) || ( Exp_Designation.startsWith("--") && Designation.isEmpty()) ) {
			ds.makeGreen("id", DesignationID);
		}else {
			pic=true;
			ds.makeRed("id", DesignationID);
			Issues=Issues+"\n "+("Expected: "+Exp_Designation+" Actual: "+Designation);
		}

		// Department Validation
		if( (Department.equalsIgnoreCase(Exp_Department)&& ! Department.isEmpty()) || ( Exp_Department.startsWith("--") && Department.isEmpty()) ) {
			ds.makeGreen("id", DepartmentID);
		}else {
			pic=true;
			ds.makeRed("id", DepartmentID);
			Issues=Issues+"\n "+("Expected: "+Exp_Department+" Actual: "+Department);
		}

		// Grade Validation
		if( (Grade.equalsIgnoreCase(Exp_Grade)&& ! Grade.isEmpty()) || ( Exp_Grade.startsWith("--") && Grade.isEmpty()) ) {
			ds.makeGreen("id", GradeID);
		}else {
			pic=true;
			ds.makeRed("id", GradeID);
			Issues=Issues+"\n "+("Expected: "+Exp_Grade+" Actual: "+Grade);
		}

		// EmpType Validation
		if( (EmpType.equalsIgnoreCase(Exp_EmpType)&& ! EmpType.isEmpty()) || ( Exp_EmpType.startsWith("--") && EmpType.isEmpty()) ) {
			ds.makeGreen("id", EmpTypeID);
		}else {
			pic=true;
			ds.makeRed("id", EmpTypeID);
			Issues=Issues+"\n "+("Expected: "+Exp_EmpType+" Actual: "+EmpType);
		}

		// BussSegment Validation
		if( (BussSegment.equalsIgnoreCase(Exp_BussSegment)&& ! BussSegment.isEmpty()) || ( Exp_BussSegment.startsWith("--") && BussSegment.isEmpty()) ) {
			ds.makeGreen("id", BussSegmentID);
		}else {
			pic=true;
			ds.makeRed("id", BussSegmentID);
			Issues=Issues+"\n "+("Expected: "+Exp_BussSegment+" Actual: "+BussSegment);
		}

		// VerticalName Validation
		if( (VerticalName.equalsIgnoreCase(Exp_VerticalName)&& ! VerticalName.isEmpty()) || ( Exp_VerticalName.startsWith("--") && VerticalName.isEmpty()) ) {
			ds.makeGreen("id", VerticalNameID);
		}else {
			pic=true;
			ds.makeRed("id", VerticalNameID);
			Issues=Issues+"\n "+("Expected: "+Exp_VerticalName+" Actual: "+VerticalName);
		}

		// SubVerticalName Validation
		if( (SubVerticalName.equalsIgnoreCase(Exp_SubVerticalName)&& ! SubVerticalName.isEmpty()) || ( Exp_SubVerticalName.startsWith("--") && SubVerticalName.isEmpty()) ) {
			ds.makeGreen("id", SubVerticalNameID);
		}else {
			pic=true;
			ds.makeRed("id", SubVerticalNameID);
			Issues=Issues+"\n "+("Expected: "+Exp_SubVerticalName+" Actual: "+SubVerticalName);
		}

		// Category Validation
		if( (Category.equalsIgnoreCase(Exp_Category)&& ! Category.isEmpty()) || ( Exp_Category.startsWith("--") && Category.isEmpty()) ) {
			ds.makeGreen("id", CategoryID);
		}else {
			pic=true;
			ds.makeRed("id", CategoryID);
			Issues=Issues+"\n "+("Expected: "+Exp_Category+" Actual: "+Category);
		}

		// SubBranch Validation
		if( (SubBranch.equalsIgnoreCase(Exp_SubBranch)&& ! SubBranch.isEmpty()) ||(Exp_SubBranch.startsWith("--") && SubBranch.isEmpty()) ) {
			ds.makeGreen("id", SubBranchID);
		}else {
			pic=true;
			ds.makeRed("id", SubBranchID);
			Issues=Issues+"\n "+("Expected: "+Exp_SubBranch+" Actual: "+SubBranch);
		}

		// ApplicationDate Validation
		if( ApplicationDate.equalsIgnoreCase(Exp_ApplicationDate)) {
			ds.makeGreen("id", ApplicationDateID);
		}else {
			pic=true;
			ds.makeRed("id", ApplicationDateID);
			Issues=Issues+"\n "+("Expected: "+Exp_ApplicationDate+" Actual: "+ApplicationDate);
		}

		if(pic==true) {
			ds.TakeScreenshotOnImage("User Profile data in travel application was not matching with Actual data ",Issues,FolderName);
		}


	}

	@Test(priority = 3,dependsOnMethods = "ESS_Applicant_Login")
	public static void ESS_Travel_Details_Creation() throws Exception {
		ds.ImpWait(4);

		try {
			boolean addVisible=ds.idDisplayed("ctl00_ContentPlaceHolder3_btn_head_add");
			boolean empVisible=ds.idDisplayed("ctl00_ContentPlaceHolder3_lblemp");
			if(addVisible==true && empVisible==false) {
				ds.idClick("ctl00_ContentPlaceHolder3_btn_head_add");
			}
		} catch (Exception e) {}

		boolean pic = false;
		String Issue="";


		//int Sr_No_Column = 0;
		int From_State_Column = 0;
		int From_City_Column = 0;
		int To_State_Column = 0;
		int To_City_Column = 0;
		int Purpose_Column = 0;
		int From_Date_Column = 0;
		int To_Date_Column = 0;
		int Period_Column = 0;
		int Remarks_Column = 0;

		int Add_Column = 0;
		int Country_Column = 0;
		int From_To_Place_Column = 0;
		int Reason_Column = 0;
		int Instruct_By_Column = 0;
		int Project_Column = 0;



		//boolean Sr_No_Visible= false;
		boolean From_State_Visible= false;
		boolean From_City_Visible= false;
		boolean To_State_Visible= false;
		boolean To_City_Visible= false;
		boolean Purpose_Visible= false;
		boolean From_Date_Visible= false;
		boolean Period_Visible= false;
		boolean Remarks_Visible= false;
		boolean To_Date_Visible = false;

		//boolean Add_Visible= false;
		boolean Country_Visible= false;
		boolean From_To_Place_Visible= false;
		boolean Reason_Visible= false;
		boolean Project_Visible= false;
		boolean Instruct_By_Visible= false;




		int totalTableHeaders=ds.xTotalRecords("(//div[@id='ctl00_ContentPlaceHolder3_trTravelDetail']//table)[3]/tbody/tr/th");

		for(int i=1; i<=totalTableHeaders; i++) {

			String tableHeader=ds.XpGetText("(//div[@id='ctl00_ContentPlaceHolder3_trTravelDetail']//table)[3]/tbody/tr/th["+i+"]");

			/*if(tableHeader.contains("Sr.No")) {
				Sr_No_Visible=true;
				Sr_No_Column=i;
			}
			 */

			if(tableHeader.contains("From State")) {
				From_State_Visible	=true;
				From_State_Column=i;
			}
			else if(tableHeader.contains("From City")) {
				From_City_Visible=true;
				From_City_Column=i;
			}
			else if(tableHeader.contains("To State")) {
				To_State_Visible=true;
				To_State_Column=i;
			}
			else if(tableHeader.contains("To City")) {
				To_City_Visible=true;
				To_City_Column=i;
			}
			else if(tableHeader.contains("Purpose")) {
				Purpose_Visible=true;
				Purpose_Column=i;
			}
			else if(tableHeader.contains("From Date")) {
				From_Date_Visible=true;
				From_Date_Column=i;
			}
			else if(tableHeader.contains("Period")) {
				Period_Visible=true;
				Period_Column=i;
			}
			else if(tableHeader.contains("Remarks")) {
				Remarks_Visible=true;
				Remarks_Column=i;
			}			

			else if(tableHeader.contains("Add")) {
				//Add_Visible=true;
				Add_Column=i;
			}

			else if(tableHeader.contains("Country")) {
				Country_Visible=true;
				Country_Column=i;
			}
			else if(tableHeader.contains("From & To Place")) {
				From_To_Place_Visible=true;
				From_To_Place_Column=i;
			}

			else if(tableHeader.contains("Reason")) {
				Reason_Visible=true;
				Reason_Column=i;
			}


			else if(tableHeader.contains("Project")) {
				Project_Visible=true;
				Project_Column=i;
			}

			else if(tableHeader.contains("Instruct")) {
				Instruct_By_Visible=true;
				Instruct_By_Column=i;
			}
			else if(tableHeader.contains("To Date")) {
				To_Date_Visible= true;
				To_Date_Column=i;
			}

		}



		int Total_Travel_Records=Travel_Application_Data.get_Total_Travel_Application_Records();


		String BaseXpath = "(//div[@id='ctl00_ContentPlaceHolder3_trTravelDetail']//table)[3]/tbody/tr";

		for(int i=1;i<=Total_Travel_Records;i++) {

			if(Country_Visible == true) {
				String Country = Travel_Application_Data.get_Travel_Application_Country(i);
				ds.xDropDownSelect(BaseXpath+"["+(i+1)+"]/td["+Country_Column+"]", Country);
			}

			if(From_To_Place_Visible == true) {
				String From_To_Place = Travel_Application_Data.get_Travel_Application_SO_No__FromToPlace(i);
				ds.xDropDownSelect(BaseXpath+"["+(i+1)+"]/td["+From_To_Place_Column+"]", From_To_Place);
			}

			if(From_State_Visible == true) {
				String From_State = Travel_Application_Data.get_Travel_Application_From_State(i);
				ds.xDropDownSelect(BaseXpath+"["+(i+1)+"]/td["+From_State_Column+"]/select", From_State);

			}

			if(From_City_Visible == true) {
				String From_City = Travel_Application_Data.get_Travel_Application_From_City(i);
				ds.xDropDownSelect(BaseXpath+"["+(i+1)+"]/td["+From_City_Column+"]/select", From_City);

			}

			if(To_State_Visible == true) {
				String To_State = Travel_Application_Data.get_Travel_Application_To_State(i);
				ds.xDropDownSelect(BaseXpath+"["+(i+1)+"]/td["+To_State_Column+"]/select",To_State );

			}

			if(To_City_Visible == true) {
				String To_City = Travel_Application_Data.get_Travel_Application_To_City(i);
				ds.xDropDownSelect(BaseXpath+"["+(i+1)+"]/td["+To_City_Column+"]/select", To_City);

			}
			if(Reason_Visible == true) {
				String Reason = Travel_Application_Data.get_Travel_Application_Reason(i);
				ds.xDropDownSelect(BaseXpath+"["+(i+1)+"]/td["+Reason_Column+"]/select", Reason);

			}

			if(Project_Visible == true) {
				String Project = Travel_Application_Data.get_Travel_Application_Project(i);	
				ds.xSendkeys(BaseXpath+"["+(i+1)+"]/td["+Project_Column+"]",Project );

			}

			if(Purpose_Visible == true) {
				String Purpose = Travel_Application_Data.get_Travel_Application_Purpose_Company(i);
				ds.xSendkeys(BaseXpath+"["+(i+1)+"]/td["+Purpose_Column+"]/textarea",Purpose );

			}

			if(Instruct_By_Visible == true) {
				String Instruct_By=Travel_Application_Data.get_Travel_Application_Instruct_By(i);
				ds.xDropDownSelect(BaseXpath+"["+(i+1)+"]/td["+Instruct_By_Column+"]/select",Instruct_By );

			}

			if(From_Date_Visible == true) {
				Date From_Date =Travel_Application_Data.get_Travel_Application_From_Departure_Date(i);
				ds.xSelectDate(BaseXpath+"["+(i+1)+"]/td["+From_Date_Column+"]/input", From_Date);

			}

			if(Period_Visible == true) {
				double Period = Travel_Application_Data.get_Travel_Application_Period(i);
				ds.xSendkeys(BaseXpath+"["+(i+1)+"]/td["+Period_Column+"]/input", String.valueOf(Period));

			}

			if(Remarks_Visible == true) {
				String Remarks = Travel_Application_Data.get_Travel_Application_Remarks(i);
				ds.xSendkeys(BaseXpath+"["+(i+1)+"]/td["+Remarks_Column+"]/textarea",Remarks );
			}


			ds.xClick(BaseXpath+"["+(i+1)+"]/td["+Add_Column+"]" );

			{
				//// TODO Add the Created application data Validation

				if(Country_Visible == true) {
					String Country = Travel_Application_Data.get_Travel_Application_Country(i);
					String Actual_Country=ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+Country_Column+"]//span[1]");
					if(Country.equalsIgnoreCase(Actual_Country)) {
						ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+Country_Column+"]//span[1]"));
					}else {
						ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+Country_Column+"]//span[1]"));
						pic = true;
						Issue=Issue+"\n "+("Country Details Showing Wrong, Expected: "+Country+" Actual: "+Actual_Country);
					}

				}


				if(From_To_Place_Visible == true) {
					String From_To_Place = Travel_Application_Data.get_Travel_Application_SO_No__FromToPlace(i);
					String Actual_From_To_Place=ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+From_To_Place_Column+"]//span[1]");
					if(From_To_Place.equalsIgnoreCase(Actual_From_To_Place)) {
						ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+From_To_Place_Column+"]//span[1]"));
					}else {
						ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+From_To_Place_Column+"]//span[1]"));
						pic = true;
						Issue=Issue+"\n "+("From_To_Place Details Showing Wrong, Expected: "+From_To_Place+" Actual: "+Actual_From_To_Place);
					}
				}


				if(From_State_Visible == true) {
					String From_State = Travel_Application_Data.get_Travel_Application_From_State(i);
					String Actual_From_State=ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+From_State_Column+"]//span[1]");
					if(From_State.equalsIgnoreCase(Actual_From_State)) {
						ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+From_State_Column+"]//span[1]"));
					}else {
						ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+From_State_Column+"]//span[1]"));
						pic = true;
						Issue=Issue+"\n "+("From_State Details Showing Wrong, Expected: "+From_State+" Actual: "+Actual_From_State);
					}
				}


				if(From_City_Visible == true) {
					String From_City = Travel_Application_Data.get_Travel_Application_From_City(i);
					String Actual_From_City=ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+From_City_Column+"]//span[1]");
					if(From_City.equalsIgnoreCase(Actual_From_City)) {
						ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+From_City_Column+"]//span[1]"));
					}else {
						ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+From_City_Column+"]//span[1]"));
						pic = true;
						Issue=Issue+"\n "+("From_City Details Showing Wrong, Expected: "+From_City+" Actual: "+Actual_From_City);
					}
				}


				if(To_State_Visible == true) {
					String To_State = Travel_Application_Data.get_Travel_Application_To_State(i);
					String Actual_To_State=ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+To_State_Column+"]//span[1]");
					if(To_State.equalsIgnoreCase(Actual_To_State)) {
						ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+To_State_Column+"]//span[1]"));
					}else {
						ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+To_State_Column+"]//span[1]"));
						pic = true;
						Issue=Issue+"\n "+("To_State Details Showing Wrong, Expected: "+To_State+" Actual: "+Actual_To_State);
					}
				}

				if(To_City_Visible == true) {
					String To_City = Travel_Application_Data.get_Travel_Application_To_City(i);
					String Actual_To_City=ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+To_City_Column+"]//span[1]");
					if(To_City.equalsIgnoreCase(Actual_To_City)) {
						ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+To_City_Column+"]//span[1]"));
					}else {
						ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+To_City_Column+"]//span[1]"));
						pic = true;
						Issue=Issue+"\n "+("To_City Details Showing Wrong, Expected: "+To_City+" Actual: "+Actual_To_City);
					}
				}
				if(Reason_Visible == true) {
					String Reason = Travel_Application_Data.get_Travel_Application_Reason(i);
					String Actual_Reason=ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+Reason_Column+"]//span[1]");
					if(Reason.equalsIgnoreCase(Actual_Reason)) {
						ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+Reason_Column+"]//span[1]"));
					}else {
						ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+Reason_Column+"]//span[1]"));
						pic = true;
						Issue=Issue+"\n "+("Reason Details Showing Wrong, Expected: "+Reason+" Actual: "+Actual_Reason);
					}
				}

				if(Project_Visible == true) {
					String Project = Travel_Application_Data.get_Travel_Application_Project(i);	
					String Actual_Project=ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+Project_Column+"]//span[1]");
					if(Project.equalsIgnoreCase(Actual_Project)) {
						ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+Project_Column+"]//span[1]"));
					}else {
						ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+Project_Column+"]//span[1]"));
						pic = true;
						Issue=Issue+"\n "+("Project Details Showing Wrong, Expected: "+Project+" Actual: "+Actual_Project);
					}
				}

				if(Purpose_Visible == true) {
					String Purpose = Travel_Application_Data.get_Travel_Application_Purpose_Company(i);
					String Actual_Purpose=ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+Purpose_Column+"]//span[1]");
					if(Purpose.equalsIgnoreCase(Actual_Purpose)) {
						ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+Purpose_Column+"]//span[1]"));
					}else {
						ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+Purpose_Column+"]//span[1]"));
						pic = true;
						Issue=Issue+"\n "+("Purpose Details Showing Wrong, Expected: "+Purpose+" Actual: "+Actual_Purpose);
					}
				}

				if(Instruct_By_Visible == true) {
					String Instruct_By=Travel_Application_Data.get_Travel_Application_Instruct_By(i);
					String Actual_Instruct_By=ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+Instruct_By_Column+"]//span[1]");
					if(Instruct_By.equalsIgnoreCase(Actual_Instruct_By)) {
						ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+Instruct_By_Column+"]//span[1]"));
					}else {
						ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+Instruct_By_Column+"]//span[1]"));
						pic = true;
						Issue=Issue+"\n "+("Instruct_By Details Showing Wrong, Expected: "+Instruct_By+" Actual: "+Actual_Instruct_By);
					}
				}

				if(From_Date_Visible == true) {
					String From_Date =ds.DateToString(Travel_Application_Data.get_Travel_Application_From_Departure_Date(i));
					String Actual_From_Date=ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+From_Date_Column+"]//span[1]");
					if(From_Date.equalsIgnoreCase(Actual_From_Date)) {
						ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+From_Date_Column+"]//span[1]"));
					}else {
						ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+From_Date_Column+"]//span[1]"));
						pic = true;
						Issue=Issue+"\n "+("From_Date Details Showing Wrong, Expected: "+From_Date+" Actual: "+Actual_From_Date);
					}
				}

				if(Period_Visible == true) {
					double Period = Travel_Application_Data.get_Travel_Application_Period(i);
					double Actual_Period=Double.valueOf(ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+Period_Column+"]//span[1]"));
					if(Period==(Actual_Period)) {
						ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+Period_Column+"]//span[1]"));
					}else {
						ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+Period_Column+"]//span[1]"));
						pic = true;
						Issue=Issue+"\n "+("Period Details Showing Wrong, Expected: "+Period+" Actual: "+Actual_Period);
					}
				}

				if(To_Date_Visible == true) {
					String To_Date =ds.DateToString(Travel_Application_Data.get_Travel_Application_To_Date(i));
					String Actual_To_Date=ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+To_Date_Column+"]//span[1]");
					if(To_Date.equalsIgnoreCase(Actual_To_Date)) {
						ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+To_Date_Column+"]//span[1]"));
					}else {
						ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+To_Date_Column+"]//span[1]"));
						pic = true;
						Issue=Issue+"\n "+("To_Date Details Showing Wrong, Expected: "+To_Date+" Actual: "+Actual_To_Date);
					}
				}

				if(Remarks_Visible == true) {
					String Remarks = Travel_Application_Data.get_Travel_Application_Remarks(i);
					String Actual_Remarks=ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+Remarks_Column+"]//span[1]");
					if(Remarks.equalsIgnoreCase(Actual_Remarks)) {
						ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+Remarks_Column+"]//span[1]"));
					}else {
						ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+Remarks_Column+"]//span[1]"));
						pic = true;
						Issue=Issue+"\n "+("Remarks Details Showing Wrong, Expected: "+Remarks+" Actual: "+Actual_Remarks);
					}
				}

				if(pic==true) {
					ds.TakeScreenshotOnImage("In Application Side, Travel Data Showing Wrong after adding the Records ",Issue,FolderName);
				}

			}

		}


	}

	@Test(priority = 4,dependsOnMethods = "ESS_Travel_Details_Creation")
	public static void ESS_Booking_Details_Creation() throws Exception {
		ds.ImpWait(4);

		int Booking_Details_Column = 0;
		//boolean Booking_Details_Visible= false;
		int totalTableHeaders=ds.xTotalRecords("(//div[@id='ctl00_ContentPlaceHolder3_trTravelDetail']//table)[3]/tbody/tr/th");

		for(int i=1; i<=totalTableHeaders; i++) {
			String tableHeader=ds.XpGetText("(//div[@id='ctl00_ContentPlaceHolder3_trTravelDetail']//table)[3]/tbody/tr/th["+i+"]");
			if(tableHeader.contains("Booking Details")) {
				//Booking_Details_Visible=true;
				Booking_Details_Column=i;
			}
		}

		int[] RecordsWiseBookingDetailsAdded= {0,0,0,0,0,0,0,0,0,0};

		int Total_Booking_Details= Travel_Application_Data.get_Total_Travel_Booking_Records();

		int Mode_Column=0;
		int Description_Column=0;
		int Add_Column=0;

		int activeRow=1; // Do Not Change The Value

		for(int i=1; i<=Total_Booking_Details;i++) {

			activeRow=activeRow+1;
			int TravelRecordFor=Travel_Application_Data.get_Current_Travel_Booking_Record(i);
			RecordsWiseBookingDetailsAdded[TravelRecordFor-1] = RecordsWiseBookingDetailsAdded[TravelRecordFor-1]+1;


			ds.xClick("(//div[@id='ctl00_ContentPlaceHolder3_trTravelDetail']//table)[3]/tbody/tr["+(1+TravelRecordFor)+"]/td["+Booking_Details_Column+"]/div");

			if(i==1) {
				int totalBookingHeaders=ds.xTotalRecords("(//tr[@id='ctl00_ContentPlaceHolder3_tr2']//table)[1]/tbody/tr[1]/th");

				for(int a =1; a<=totalBookingHeaders;a++) {
					String HeaderName=ds.XpGetText("(//tr[@id='ctl00_ContentPlaceHolder3_tr2']//table)[1]/tbody/tr[1]/th["+a+"]");
					if(HeaderName.contains("Mode")) {
						Mode_Column=a;
					}
					if(HeaderName.contains("Description")) {
						Description_Column=a; 
					}
					if(HeaderName.contains("Add")) {
						Add_Column=a;
					}


				}
			}

			String Mode = Travel_Application_Data.get_Travel_Booking_Mode(i);
			String Outer_Description = Travel_Application_Data.get_Travel_Booking_Outer_Description(i);			
			boolean BookingAdd=Travel_Application_Data.get_Travel_Booking_Availability(i);

			String BaseXpath = "(//tr[@id='ctl00_ContentPlaceHolder3_tr2']//table)[1]/tbody/tr";

			ds.xDropDownSelect(BaseXpath+"["+activeRow+"]/td["+Mode_Column+"]//td[1]/select", Mode);

			if(BookingAdd==true) {
				ds.xSendkeys(BaseXpath+"[" +activeRow+"]/td["+Description_Column+"]/textarea",
						Outer_Description+" Booking details Added");
			}
			if(BookingAdd==false){
				ds.xSendkeys(BaseXpath+"[" +activeRow+"]/td["+Description_Column+"]/textarea",
						Outer_Description+" Booking details Not Added");
			}

			String ModeType="";

			if(BookingAdd==true) {

				ds.xClick(BaseXpath+"[" +activeRow+"]/td["+Mode_Column+"]//td[2]/div");

				// Getting Travel Mode Type
				{
					int totalTravelModes=Travel_Application_Data.get_totalTravelModes();

					for(int aa=1;aa<=totalTravelModes;aa++) {
						String travelMode=Travel_Application_Data.get_TravelMode(aa);					

						//System.out.println("Expected Travel Mode: "+Mode);
						//System.out.println("Actual Travel Mode: "+travelMode+ " At row "+aa);

						if(travelMode.equalsIgnoreCase(Mode)) {
							ModeType=Travel_Application_Data.get_TravelModeType(aa);
							break;
						}
					}
				}

				String FromPlace_HotelCity = "";
				String ToPlace_HotelName = "";
				Date BookingDate_DepartureDate_HotelCheckInDate = null ;
				Date HotelCheckOutDate = null ;
				String PickUpAddress_BusName_TrainName_AirlineName_BillNo = "";
				String DropAddress_BusNo_TrainNo_Description = "";
				int NoOfperson = 0;
				String Remarks = "";
				boolean HotelEarlyCheckIn = false;
				boolean HotelEarlyCheckOut = false;
				LocalDateTime HotelEarlyCheckInTime = null ;
				LocalDateTime HotelEarlyCheckOutTime = null ;


				try {
					FromPlace_HotelCity = Travel_Application_Data.get_Travel_Booking_From_Place_Hotel_City(i);
				} catch (Exception e) {
				}

				try {
					ToPlace_HotelName = Travel_Application_Data.get_Travel_Booking_To_Place_Hotel_Name(i);
				} catch (Exception e) {
				}

				try {
					BookingDate_DepartureDate_HotelCheckInDate = Travel_Application_Data.get_Travel_Booking_BookingDate_DepartureDate_HotelCheckInDate(i);
				} catch (Exception e) {
				}

				try {
					PickUpAddress_BusName_TrainName_AirlineName_BillNo = Travel_Application_Data.get_Travel_Booking_PickUpAddress_BusName_TrainName_AirlineName_BillNo(i);
				} catch (Exception e) {
				}

				try {
					HotelCheckOutDate = Travel_Application_Data.get_Travel_Booking_Hotel_Checkout_Date(i);
				} catch (Exception e) {
				}

				try {
					DropAddress_BusNo_TrainNo_Description = Travel_Application_Data.get_Travel_Booking_DropAddress_BusNo_TrainNo_Description(i);
				} catch (Exception e) { }

				try {
					NoOfperson = (int) Travel_Application_Data.get_Travel_Booking_No_Of_Person(i);
				} catch (Exception e) {

				}

				try {
					Remarks = Travel_Application_Data.get_Travel_Booking_Remarks(i);
				} catch (Exception e) {
				}

				try {
					HotelEarlyCheckIn = Travel_Application_Data.get_Travel_Booking_HotelEarly_CheckIn(i);
				} catch (Exception e) {

				}

				try {
					HotelEarlyCheckOut = Travel_Application_Data.get_Travel_Booking_HotelEarly_CheckOut(i);
				} catch (Exception e) {
				}

				try {
					HotelEarlyCheckInTime = Travel_Application_Data.get_Travel_Booking_HotelEarly_CheckIn_Time(i);
				} catch (Exception e) {
				}

				try {
					HotelEarlyCheckOutTime = Travel_Application_Data.get_Travel_Booking_HotelEarly_CheckOut_Time(i);
				} catch (Exception e) {}


				switch (ModeType) {

				case ("Train"):{

					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherFromPlace",FromPlace_HotelCity );
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherToPlace", ToPlace_HotelName);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherAirLineName", PickUpAddress_BusName_TrainName_AirlineName_BillNo);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherFlightNo", DropAddress_BusNo_TrainNo_Description);
					ds.idSelectDate("ctl00_ContentPlaceHolder3_txtHotelChkInDate", BookingDate_DepartureDate_HotelCheckInDate);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtAdultsCommanForAllMode", NoOfperson);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtRemarksCommanForAllMode",Remarks );


					ds.idClick("ctl00_ContentPlaceHolder3_lbtn_save");
					break;
				}
				case ("OTHER"):
				case ("Other"):{
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtBillNo", PickUpAddress_BusName_TrainName_AirlineName_BillNo);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtDescription", DropAddress_BusNo_TrainNo_Description);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtAdultsCommanForAllMode",NoOfperson );
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtRemarksCommanForAllMode", Remarks);
					ds.idClick("ctl00_ContentPlaceHolder3_lbtn_save");
					break;
				}
				case ("Hotel"):{
					if(HotelEarlyCheckIn==true) {
						ds.idClick("ctl00_ContentPlaceHolder3_rblEarlyCheckInLateCheckOut_0");						
						ds.idSendkeysTime("ctl00_ContentPlaceHolder3_txtcheckinTime", HotelEarlyCheckInTime);
					}

					if(HotelEarlyCheckOut==true) {
						ds.idClick("ctl00_ContentPlaceHolder3_rblEarlyCheckInLateCheckOut_1");						
						ds.idSendkeysTime("ctl00_ContentPlaceHolder3_txtCheckouttime", HotelEarlyCheckOutTime);
					}

					ds.idSelectDate("ctl00_ContentPlaceHolder3_txtHotelChkInDate", BookingDate_DepartureDate_HotelCheckInDate);
					ds.idSelectDate("ctl00_ContentPlaceHolder3_txtChkOutDate", HotelCheckOutDate);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtHotelCity", FromPlace_HotelCity);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherAirLineName", ToPlace_HotelName);					
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtAdultsCommanForAllMode", NoOfperson);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtRemarksCommanForAllMode", Remarks);

					ds.idClick("ctl00_ContentPlaceHolder3_lbtn_save");
					break;
				}
				case ("Flight"):{


					ds.idSelectDate("ctl00_ContentPlaceHolder3_txtHotelChkInDate", BookingDate_DepartureDate_HotelCheckInDate);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherFromPlace",FromPlace_HotelCity );
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherToPlace", ToPlace_HotelName);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherAirLineName", PickUpAddress_BusName_TrainName_AirlineName_BillNo);					
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtAdultsCommanForAllMode", NoOfperson);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtRemarksCommanForAllMode",Remarks );

					ds.idClick("ctl00_ContentPlaceHolder3_lbtn_save");
					break;
				}
				case ("Bus"):{


					ds.idSelectDate("ctl00_ContentPlaceHolder3_txtHotelChkInDate", BookingDate_DepartureDate_HotelCheckInDate);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherFromPlace",FromPlace_HotelCity );
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherToPlace", ToPlace_HotelName);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherAirLineName", PickUpAddress_BusName_TrainName_AirlineName_BillNo);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherFlightNo", DropAddress_BusNo_TrainNo_Description);					
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtAdultsCommanForAllMode", NoOfperson);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtRemarksCommanForAllMode",Remarks );
					ds.idClick("ctl00_ContentPlaceHolder3_lbtn_save");
					break;
				}
				case ("Auto"):{



					ds.idSelectDate("ctl00_ContentPlaceHolder3_txtHotelChkInDate", BookingDate_DepartureDate_HotelCheckInDate);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherFromPlace",FromPlace_HotelCity );
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherToPlace", ToPlace_HotelName);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherFlightNo", DropAddress_BusNo_TrainNo_Description);					
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtDescription", DropAddress_BusNo_TrainNo_Description+" Description");					
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtAdultsCommanForAllMode", NoOfperson);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtRemarksCommanForAllMode",Remarks );

					ds.idClick("ctl00_ContentPlaceHolder3_lbtn_save");
					break;
				}
				// Filling the Cab Details
				case ("Car/Cab"):{
					ds.idSelectDate("ctl00_ContentPlaceHolder3_txtHotelChkInDate", BookingDate_DepartureDate_HotelCheckInDate);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherFromPlace", FromPlace_HotelCity);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherToPlace", ToPlace_HotelName);									
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtCabPickAddress", PickUpAddress_BusName_TrainName_AirlineName_BillNo);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtCabDropAddress", DropAddress_BusNo_TrainNo_Description);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtAdultsCommanForAllMode", NoOfperson);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtRemarksCommanForAllMode", Remarks);

					ds.idClick("ctl00_ContentPlaceHolder3_lbtn_save");
					break;
				}
				}


				/*switch (ModeType) {

				case "Train":
				case "Bus":
				case "Flight":{
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherFromPlace", FromPlace_HotelCity);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherToPlace", ToPlace_HotelName);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherAirLineName", PickUpAddress_BusName_TrainName_AirlineName_BillNo);
					if (!ModeType.equals("Flight")) {
						ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherFlightNo", DropAddress_BusNo_TrainNo_Description);
					}

					break;
				}

				case "OTHER":
				case "Other": {
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtBillNo", PickUpAddress_BusName_TrainName_AirlineName_BillNo);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtDescription", DropAddress_BusNo_TrainNo_Description);
					break;
				}

				case "Hotel": {
					if (HotelEarlyCheckIn) {
						ds.idClick("ctl00_ContentPlaceHolder3_rblEarlyCheckInLateCheckOut_0");
						ds.idSendkeysTime("ctl00_ContentPlaceHolder3_txtcheckinTime", HotelEarlyCheckInTime);
					}
					if (HotelEarlyCheckOut) {
						ds.idClick("ctl00_ContentPlaceHolder3_rblEarlyCheckInLateCheckOut_1");
						ds.idSendkeysTime("ctl00_ContentPlaceHolder3_txtCheckouttime", HotelEarlyCheckOutTime);
					}
					ds.idSelectDate("ctl00_ContentPlaceHolder3_txtChkOutDate", HotelCheckOutDate);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtHotelCity", FromPlace_HotelCity);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherAirLineName", ToPlace_HotelName);
					break;
				}

				case "Car/Cab": {
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherFromPlace", FromPlace_HotelCity);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherToPlace", ToPlace_HotelName);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtCabPickAddress", PickUpAddress_BusName_TrainName_AirlineName_BillNo);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtCabDropAddress", DropAddress_BusNo_TrainNo_Description);
					break;
				}

				case ("Auto"):{

					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherFromPlace",FromPlace_HotelCity );
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherToPlace", ToPlace_HotelName);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherFlightNo", DropAddress_BusNo_TrainNo_Description);					
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtDescription", DropAddress_BusNo_TrainNo_Description+" Description");

					ds.idClick("ctl00_ContentPlaceHolder3_lbtn_save");
					break;
				}

				// Common setup
				ds.idSelectDate("ctl00_ContentPlaceHolder3_txtHotelChkInDate", BookingDate_DepartureDate_HotelCheckInDate);
				ds.idSendkeys("ctl00_ContentPlaceHolder3_txtAdultsCommanForAllMode", NoOfperson);
				ds.idSendkeys("ctl00_ContentPlaceHolder3_txtRemarksCommanForAllMode", Remarks);

				ds.idClick("ctl00_ContentPlaceHolder3_lbtn_save");
				}*/

			}

			//Click on the add button
			ds.xClick("(//tr[@id='ctl00_ContentPlaceHolder3_tr2']//table)[1]/tbody/tr["+activeRow+"]/td["+Add_Column+"]/a");
			if(BookingAdd==true) {
				activeRow=activeRow+1;
			}
		}

	}

	@Test(priority = 5,dependsOnMethods = "ESS_Booking_Details_Creation")
	public static void ESS_Advance_Agenda_Details_Creation() throws Exception {

		ds.ImpWait(4);

		ds.xClick("//b[normalize-space()='Advance Details (If Needed)']");

		int total_advance_details = Travel_Application_Data.get_Total_Travel_Advance_Records();


		int Expenses_Type_Column = 0;
		int Amount_Column = 0;
		int Description_Column = 0;
		int Add_Column = 0;


		int totalAdvanceHeaders=ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder3_grv_AdvanceDetail']//th");
		for(int b=1;b<=totalAdvanceHeaders;b++) {
			String HeaderName=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder3_grv_AdvanceDetail']//th["+b+"]");

			if(HeaderName.contains("Expenses Type")) {
				Expenses_Type_Column = b;
			}
			if(HeaderName.contains("Amount")) {
				Amount_Column = b;
			}
			if(HeaderName.contains("Description")) {
				Description_Column = b;
			}
			if(HeaderName.contains("Add")) {
				Add_Column = b;
			}			

		}


		for(int a =1; a<=total_advance_details;a++) {
			String Expenses_Type =  Travel_Application_Data.get_Travel_Advance_Type(a);
			int Amount = Travel_Application_Data.get_Travel_Advance_Amount(a);
			String Description =Travel_Application_Data.get_Travel_Advance_Description(a);

			String BaseXpath = "//table[@id='ctl00_ContentPlaceHolder3_grv_AdvanceDetail']//tr";

			ds.xDropDownSelect(BaseXpath +"["+(a+1)+"]/td["+Expenses_Type_Column+"]/select", Expenses_Type);
			ds.xSendkeys(BaseXpath +"["+(a+1)+"]/td["+Amount_Column+"]/input", String.valueOf(Amount));
			ds.xSendkeys(BaseXpath +"["+(a+1)+"]/td["+Description_Column+"]/input", Description);
			ds.xClick(BaseXpath +"["+(a+1)+"]/td["+Add_Column+"]/a");


		}

		//Adding Agenda Details
		if(Travel_Application_Data.get_Agenda_Details_Add()==true) {

			ds.xClick("//b[normalize-space()='Agenda Details']");

			String Tour_Agenda_Planned=Travel_Application_Data.get_Tour_Agenda_Planned();
			String Business_Appointment_Planned=Travel_Application_Data.get_Business_Appointment_Agenda_Planned();
			String Tour_Appointment_Planned=Travel_Application_Data.get_Business_Appointment_Agenda_Planned();

			ds.idSendkeys("ctl00_ContentPlaceHolder3_txt_Tour_Agenda", Tour_Agenda_Planned);
			ds.idSendkeys("ctl00_ContentPlaceHolder3_Txt_bus_app", Business_Appointment_Planned);
			ds.idSendkeys("ctl00_ContentPlaceHolder3_txt_KRA", Tour_Appointment_Planned);

			ds.idSendFile("ctl00_ContentPlaceHolder3_file_upload", test_File);
		}

	}

	@Test(priority = 6, dependsOnMethods = "ESS_Advance_Agenda_Details_Creation")
	public static void ESS_Saving_Travel_Application() throws Exception {
		ds.ImpWait(4);

		ds.idClick("ctl00_ContentPlaceHolder3_btn_Add");
		ds.xClick("//label[normalize-space()='Pending']");

		List<String> NewtotalExistingTravelRecordsID= new ArrayList<>();


		int totalExistingTravelRecords=ds.xTotalRecords("//table[@id='tblrp']/tbody/tr");

		for(int a=1;a<=totalExistingTravelRecords;a++) {
			String applicationID=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+a+"]/td[2]/A");			
			NewtotalExistingTravelRecordsID.add(applicationID);			
		}

		// duplication validation
		HashSet<String> set = new HashSet<>(NewtotalExistingTravelRecordsID);

		if (set.size() < NewtotalExistingTravelRecordsID.size()) {
			System.err.println("There are duplicates in the Travel Records");	            
			ds.makeRed("x", "//table[@id='tblrp']/tbody/tr/td[2]");
			ds.TakeScreenshotOnImage("Duplicate Travel Records was Generating in ESS travel application ","",FolderName);	            
		} else {
			System.out.println("There are No duplicates in the Travel Records");
		}

		NewtotalExistingTravelRecordsID.removeAll(totalExistingTravelRecordsID);
		String TravelApplicationID=NewtotalExistingTravelRecordsID.get(0);

		Travel_Application_Data.put_Travel_Application_ID(TravelApplicationID);
		Travel_Settlement_Application_Data.put_Travel_Application_ID(TravelApplicationID);
		String domain = Travel_User_Details.get_Applicant_Login_ID().split("@")[1];

		// Getting the Travel Application Approvers Details

		for(int a=1;a<=totalExistingTravelRecords;a++) {
			String applicationID=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+a+"]/td[2]/A");			
			if(applicationID.equalsIgnoreCase(TravelApplicationID)) {

				ds.xClick("//table[@id='tblrp']/tbody/tr["+a+"]/td[7]/a");

				for(int aa=1;aa<=8;aa++) {
					String ApproverID=ds.XpGetText("//tr[@id='ctl00_ContentPlaceHolder3_trTrack']//tr[2]/td["+(aa+1)+"]/div");
					if(!(ApproverID.isBlank()||ApproverID.isEmpty())) {
						ApproverID=ApproverID.split("Manager")[1].split(":")[1].split("-")[0].replace(" ", "");
						System.out.println("Approver ID="+ApproverID);
						Travel_Application_Data.put_Total_Approvers_Count(aa);
						Travel_Application_Data.put_Approver_ID(aa, ApproverID+"@"+domain);

					}else {
						break;
					}
				}

				break;
			}	
		}
		Dates_City_Details_adding_in_Settlement_Application.Dates_City_Details_adding_in_Settlement_Application_File();

	}

	@Test(priority = 1 , dependsOnMethods = "ESS_Saving_Travel_Application")
	public static void ESS_Applicant_LogOut() {

		ds.ESSLogOut();
	}

	//////////////////////////////// Admin side Created application Checking ////////////////////////////////

@Test(priority = 2 , dependsOnMethods = "ESS_Saving_Travel_Application")
	public static void Admin_Login() throws Exception {

		String URL = Travel_Application_Data.get_Travel_Application_URL();
		String AdminLoginID = Travel_Application_Data.get_Travel_Admin_LoginID();

		ds.getURL(URL);

		ds.idSendkeys("txtusename", AdminLoginID);
		ds.idSendkeys("txtpassword", "ultimatixh4m5#");
		ds.idClick("btnlogin");

	}

@Test(priority = 1 , dependsOnMethods = "Admin_Login")
	public static void Admin_Travel_Application_Navigation() throws Exception {

		Thread.sleep(500);
		ds.xClick("//span[normalize-space()='Loan/Claim']");
		Thread.sleep(500);
		ds.xClick("//span[normalize-space()='Travel']");
		Thread.sleep(500);
		ds.xClick("//span[normalize-space()='Travel Application']");


	}

@Test(priority = 1 , dependsOnMethods = "Admin_Travel_Application_Navigation")
	public static void Admin_Travel_Application_Finding() throws Exception {
		ds.ImpWait(4);

		String ApplicationID = Travel_Application_Data.get_Travel_Application_ID();
		boolean ApplicationFound = false;
		int totalExistingTravelRecords=ds.xTotalRecords("//table[@id='tblrp']/tbody/tr");

		for(int a=1;a<totalExistingTravelRecords;a++) {
			String applicationID=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+a+"]/td[2]/a");	
			if(applicationID.equalsIgnoreCase(ApplicationID)) {
				ds.xClick("//table[@id='tblrp']/tbody/tr["+a+"]/td[2]/a");
				ApplicationFound = true;
				break;
			}		
		}

		if(ApplicationFound==false) {
			ds.TakeScreenshotOnImage("Application Application "+ApplicationID+" was not found in the travel application page in admin side ","Application Application "+ApplicationID+" was not found in the travel application page in admin side ",FolderName);
			Assert.assertTrue(false);
		}


	}

@Test(priority = 1 , dependsOnMethods = "Admin_Travel_Application_Navigation")
	public static void Admin_side_User_Details_Validation() throws Exception {
		ds.ImpWait(5);

		String ReportingMangerNameID = "ctl00_ContentPlaceHolder3_ddlEmployeeSupervisor",
				BandID = "ctl00_ContentPlaceHolder3_lblbandname",
				BranchNameID = "ctl00_ContentPlaceHolder3_ddlBranch",
				DesignationID = "ctl00_ContentPlaceHolder3_ddlDesig",
				DepartmentID = "ctl00_ContentPlaceHolder3_lbldepartment",
				GradeID = "ctl00_ContentPlaceHolder3_lblGradeName",
				EmpTypeID = "ctl00_ContentPlaceHolder3_lblTypeName",
				BussSegmentID = "ctl00_ContentPlaceHolder3_lblSegmentName",
				VerticalNameID = "ctl00_ContentPlaceHolder3_lblVerticalName",
				SubVerticalNameID = "ctl00_ContentPlaceHolder3_ccc",
				CategoryID = "ctl00_ContentPlaceHolder3_lblCatName",
				SubBranchID = "ctl00_ContentPlaceHolder3_lblSubBranchName",
				PhoneID = "ctl00_ContentPlaceHolder3_lblephone",
				MobileID = "ctl00_ContentPlaceHolder3_lblemobile",
				EmailID = "ctl00_ContentPlaceHolder3_lbleemail";


		String ReportingMangerName = ds.idGetSelectedDropdownValue(ReportingMangerNameID),
				Band = ds.idGetText(BandID),
				BranchName = ds.idGetSelectedDropdownValue(BranchNameID),
				Designation = ds.idGetSelectedDropdownValue(DesignationID),
				Department = ds.idGetText(DepartmentID),
				Grade = ds.idGetText(GradeID),
				EmpType = ds.idGetText(EmpTypeID),
				BussSegment = ds.idGetText(BussSegmentID),
				VerticalName = ds.idGetText(VerticalNameID),
				SubVerticalName = ds.idGetText(SubVerticalNameID),
				Category = ds.idGetText(CategoryID),
				SubBranch = ds.idGetText(SubBranchID),
				Phone = ds.idGetText(PhoneID),
				Mobile = ds.idGetText(MobileID),
				Email = ds.idGetText(EmailID);


		// Expected User Profile Data	
		String Exp_ReportingMangerName = Travel_User_Details.get_Applicant_Reporting_Manager(),
				Exp_Band = Travel_User_Details.get_Applicant_Band(),
				Exp_BranchName = Travel_User_Details.get_Applicant_Branch_Name_(),
				Exp_Designation = Travel_User_Details.get_Applicant_Designation(),
				Exp_Department = Travel_User_Details.get_Applicant_Department(),
				Exp_Grade = Travel_User_Details.get_Applicant_Grade(),
				Exp_EmpType = Travel_User_Details.get_Applicant_Employment_Type(),
				Exp_Category = Travel_User_Details.get_Applicant_Category(),
				Exp_SubBranch = Travel_User_Details.get_Applicant_Sub_Branch(),
				Exp_BussSegment = Travel_User_Details.get_Applicant_Bussiness_Segment(),
				Exp_VerticalName = Travel_User_Details.get_Applicant_Vertical_Name(),
				Exp_SubVerticalName = Travel_User_Details.get_Applicant_Sub_Vertical_Name(),
				Exp_Phone = Travel_User_Details.get_Applicant_Work_Phone_No(),
				Exp_Mobile = Travel_User_Details.get_Applicant_Mobile_Number(),
				Exp_Email = Travel_User_Details.get_Applicant_Email();

		////////User Data Comparison
		String Issues ="";

		boolean pic =false;

		// ReportingMangerName Validation
		if((Exp_ReportingMangerName.contains(ReportingMangerName)||(ReportingMangerName.contains(Exp_ReportingMangerName))) && ! ReportingMangerName.isEmpty() || (Exp_ReportingMangerName.startsWith("--") && ReportingMangerName.isEmpty()) ) {
			ds.makeGreen("id", ReportingMangerNameID );
		}else {
			pic=true;
			ds.makeRed("id", ReportingMangerNameID );
			Issues=Issues+("\n Expected ReportingMangerName: "+Exp_ReportingMangerName+" Actual ReportingMangerName: "+ReportingMangerName);
		}

		// Band Validation
		if( (Band.equalsIgnoreCase(Exp_Band)&& !Band .isEmpty()) || ( Exp_Band.startsWith("--") && Band .isEmpty()) ) {
			ds.makeGreen("id", BandID );
		}else {
			pic=true;
			ds.makeRed("id", BandID );
			Issues=Issues+("\n Expected Band: "+Exp_Band+" Actual Band: "+Band);
		}

		// BranchName Validation
		if( (BranchName.equalsIgnoreCase(Exp_BranchName)&& !BranchName .isEmpty()) || ( Exp_BranchName.startsWith("--") && BranchName .isEmpty()) ) {
			ds.makeGreen("id", BranchNameID );
		}else {
			pic=true;
			ds.makeRed("id", BranchNameID );
			Issues=Issues+("\n Expected BranchName: "+Exp_BranchName+" Actual BranchName: "+BranchName);
		}

		// Designation Validation
		if( (Designation.equalsIgnoreCase(Exp_Designation)&& ! Designation.isEmpty()) || ( Exp_Designation.startsWith("--") && Designation.isEmpty()) ) {
			ds.makeGreen("id", DesignationID );
		}else {
			pic=true;
			ds.makeRed("id", DesignationID );
			Issues=Issues+("\n Expected Designation: "+Exp_Designation+" Actual Designation: "+Designation);
		}

		// Department Validation
		if( (Department.equalsIgnoreCase(Exp_Department)&& ! Department.isEmpty()) || ( Exp_Department.startsWith("--") && Department.isEmpty()) ) {
			ds.makeGreen("id", DepartmentID );
		}else {
			pic=true;
			ds.makeRed("id", DepartmentID );
			Issues=Issues+("\n Expected Department: "+Exp_Department+" Actual Department: "+Department);
		}

		// Grade Validation
		if( (Grade.equalsIgnoreCase(Exp_Grade)&& ! Grade.isEmpty()) || ( Exp_Grade.startsWith("--") && Grade.isEmpty()) ) {
			ds.makeGreen("id", GradeID );
		}else {
			pic=true;
			ds.makeRed("id", GradeID );
			Issues=Issues+("\n Expected Grade: "+Exp_Grade+" Actual Grade: "+Grade);
		}

		// EmpType Validation
		if( (EmpType.equalsIgnoreCase(Exp_EmpType)&& ! EmpType.isEmpty()) || ( Exp_EmpType.startsWith("--") && EmpType.isEmpty()) ) {
			ds.makeGreen("id", EmpTypeID );
		}else {
			pic=true;
			ds.makeRed("id", EmpTypeID );
			Issues=Issues+("\n Expected EmpType: "+Exp_EmpType+" Actual EmpType: "+EmpType);
		}

		// BussSegment Validation
		if( (BussSegment.equalsIgnoreCase(Exp_BussSegment)&& ! BussSegment.isEmpty()) || ( Exp_BussSegment.startsWith("--") && BussSegment.isEmpty()) ) {
			ds.makeGreen("id", BussSegmentID );
		}else {
			pic=true;
			ds.makeRed("id", BussSegmentID );
			Issues=Issues+("\n Expected BussSegment: "+Exp_BussSegment+" Actual BussSegment: "+BussSegment);
		}

		// VerticalName Validation
		if( (VerticalName.equalsIgnoreCase(Exp_VerticalName)&& ! VerticalName.isEmpty()) || ( Exp_VerticalName.startsWith("--") && VerticalName.isEmpty()) ) {
			ds.makeGreen("id", VerticalNameID );
		}else {
			pic=true;
			ds.makeRed("id", VerticalNameID );
			Issues=Issues+("\n Expected VerticalName: "+Exp_VerticalName+" Actual VerticalName: "+VerticalName);
		}

		// SubVerticalName Validation
		if( (SubVerticalName.equalsIgnoreCase(Exp_SubVerticalName)&& ! SubVerticalName.isEmpty()) || ( Exp_SubVerticalName.startsWith("--") && SubVerticalName.isEmpty()) ) {
			ds.makeGreen("id", SubVerticalNameID );
		}else {
			pic=true;
			ds.makeRed("id", SubVerticalNameID );
			Issues=Issues+("\n Expected SubVerticalName: "+Exp_SubVerticalName+" Actual SubVerticalName: "+SubVerticalName);
		}

		// Category Validation
		if( (Category.equalsIgnoreCase(Exp_Category)&& ! Category.isEmpty()) || ( Exp_Category.startsWith("--") && Category.isEmpty()) ) {
			ds.makeGreen("id", CategoryID );
		}else {
			pic=true;
			ds.makeRed("id", CategoryID );
			Issues=Issues+("\n Expected Category: "+Exp_Category+" Actual Category: "+Category);
		}

		// SubBranch Validation
		if( (SubBranch.equalsIgnoreCase(Exp_SubBranch)&& ! SubBranch.isEmpty()) ||(Exp_SubBranch.startsWith("--") && SubBranch.isEmpty()) ) {
			ds.makeGreen("id", SubBranchID );
		}else {
			pic=true;
			ds.makeRed("id", SubBranchID );
			Issues=Issues+("\n Expected SubBranch: "+Exp_SubBranch+" Actual SubBranch: "+SubBranch);
		}

		// Phone Validation
		if( (Phone.equalsIgnoreCase(Exp_Phone) && ! Phone.isEmpty()) || ( Exp_Phone.startsWith("--") && Phone.isEmpty()) ) {
			ds.makeGreen("id", PhoneID );
		}else {
			pic=true;
			ds.makeRed("id", PhoneID );
			Issues=Issues+("\n Expected Phone: "+Exp_Phone+" Actual Phone: "+Phone);
		}

		// Mobile Validation
		if( (Mobile.equalsIgnoreCase(Exp_Mobile) && ! Mobile.isEmpty()) || ( Exp_Mobile.startsWith("--") && Mobile.isEmpty()) ) {
			ds.makeGreen("id", MobileID );
		}else {
			pic=true;
			ds.makeRed("id", MobileID );
			Issues=Issues+("\n Expected Mobile: "+Exp_Mobile+" Actual Mobile: "+Mobile);
		}

		// Email Validation
		if( (Email.equalsIgnoreCase(Exp_Email) && ! Email.isEmpty()) || ( Exp_Email.startsWith("--") && Email.isEmpty()) ) {
			ds.makeGreen("id", EmailID );
		}else {
			pic=true;
			ds.makeRed("id", EmailID );
			Issues=Issues+("\n Expected Email: "+Exp_Email+" Actual Email: "+Email);
		}


		if(pic==true) {
			ds.TakeScreenshotOnImage("User Profile data in Admin travel application was not matching with Actual data ",Issues,FolderName);
			Assert.assertTrue(true);
		}

	}

@Test(priority = 2 , dependsOnMethods = "Admin_Travel_Application_Navigation")
	public static void Admin_side_Travel_Records_Validation() throws Exception {
		ds.ImpWait(5);

		//int Sr_No_Column = 0;
		int From_State_Column = 0,
				From_City_Column = 0,
				To_State_Column = 0,
				To_City_Column = 0,
				Purpose_Column = 0,
				From_Date_Column = 0,
				Period_Column = 0,
				Remarks_Column = 0,
				Add_Column = 0,
				Country_Column = 0,
				From_To_Place_Column = 0,
				Reason_Column = 0,
				Instruct_By_Column = 0,
				Project_Column = 0,
				To_Date_Column = 0;	



		//boolean Sr_No_Visible= false;
		boolean From_State_Visible= false,
				From_City_Visible= false,
				To_State_Visible= false,
				To_City_Visible= false,
				Purpose_Visible= false,
				From_Date_Visible= false,
				Period_Visible= false,
				Remarks_Visible= false,
				To_Date_Visible= false,		
				Country_Visible= false,
				From_To_Place_Visible= false,
				Reason_Visible= false,
				Project_Visible= false,
				Instruct_By_Visible= false;
		//Add_Visible= false;




		int totalTableHeaders=ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail']//th");

		for(int i=1; i<=totalTableHeaders; i++) {

			String tableHeader=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail']//th["+i+"]");

			/*if(tableHeader.contains("Sr.No")) {
						Sr_No_Visible=true;
						Sr_No_Column=i;
					}
			 */

			if (tableHeader.contains("From State")) { From_State_Visible = true; From_State_Column = i; }
			if (tableHeader.contains("From City")) { From_City_Visible = true; From_City_Column = i; }
			if (tableHeader.contains("To State")) { To_State_Visible = true; To_State_Column = i; }
			if (tableHeader.contains("To City")) { To_City_Visible = true; To_City_Column = i; }
			if (tableHeader.contains("Purpose")) { Purpose_Visible = true; Purpose_Column = i; }
			if (tableHeader.contains("From Date")) { From_Date_Visible = true; From_Date_Column = i; }
			if (tableHeader.contains("Period")) { Period_Visible = true; Period_Column = i; }
			if (tableHeader.contains("Remarks")) { Remarks_Visible = true; Remarks_Column = i; }
			if (tableHeader.contains("Add")) { Add_Column = i; } // Add_Visible is commented
			if (tableHeader.contains("Country")) { Country_Visible = true; Country_Column = i; }
			if (tableHeader.contains("From & To Place")) { From_To_Place_Visible = true; From_To_Place_Column = i; }
			if (tableHeader.contains("Reason")) { Reason_Visible = true; Reason_Column = i; }
			if (tableHeader.contains("Project")) { Project_Visible = true; Project_Column = i; }
			if (tableHeader.contains("Instruct")) { Instruct_By_Visible = true; Instruct_By_Column = i; }
			if (tableHeader.contains("To Date")) { To_Date_Visible = true; To_Date_Column = i; }
		}

		int Total_Travel_Records=Travel_Application_Data.get_Total_Travel_Application_Records();


		String BaseXpath = "//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail']//tr";

		for(int i=1;i<=Total_Travel_Records;i++) {
			boolean pic = false;
			String Issue="";

			if(Country_Visible == true) {
				String Country = Travel_Application_Data.get_Travel_Application_Country(i);
				String Actual_Country=ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+Country_Column+"]//span[1]");
				if(Country.equalsIgnoreCase(Actual_Country)) {
					ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+Country_Column+"]//span[1]"));
				}else {
					ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+Country_Column+"]//span[1]"));
					pic = true;
					Issue=Issue+"\n "+("Country Details Showing Wrong, Expected: "+Country+" Actual: "+Actual_Country);
				}

			}


			if(From_To_Place_Visible == true) {
				String From_To_Place = Travel_Application_Data.get_Travel_Application_SO_No__FromToPlace(i);
				String Actual_From_To_Place=ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+From_To_Place_Column+"]//span[1]");
				if(From_To_Place.equalsIgnoreCase(Actual_From_To_Place)) {
					ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+From_To_Place_Column+"]//span[1]"));
				}else {
					ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+From_To_Place_Column+"]//span[1]"));
					pic = true;
					Issue=Issue+"\n "+("From_To_Place Details Showing Wrong, Expected: "+From_To_Place+" Actual: "+Actual_From_To_Place);
				}
			}


			if(From_State_Visible == true) {
				String From_State = Travel_Application_Data.get_Travel_Application_From_State(i);
				String Actual_From_State=ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+From_State_Column+"]//span[1]");
				if(From_State.equalsIgnoreCase(Actual_From_State)) {
					ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+From_State_Column+"]//span[1]"));
				}else {
					ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+From_State_Column+"]//span[1]"));
					pic = true;
					Issue=Issue+"\n "+("From_State Details Showing Wrong, Expected: "+From_State+" Actual: "+Actual_From_State);
				}
			}


			if(From_City_Visible == true) {
				String From_City = Travel_Application_Data.get_Travel_Application_From_City(i);
				String Actual_From_City=ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+From_City_Column+"]//span[1]");
				if(From_City.equalsIgnoreCase(Actual_From_City)) {
					ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+From_City_Column+"]//span[1]"));
				}else {
					ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+From_City_Column+"]//span[1]"));
					pic = true;
					Issue=Issue+"\n "+("From_City Details Showing Wrong, Expected: "+From_City+" Actual: "+Actual_From_City);
				}
			}


			if(To_State_Visible == true) {
				String To_State = Travel_Application_Data.get_Travel_Application_To_State(i);
				String Actual_To_State=ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+To_State_Column+"]//span[1]");
				if(To_State.equalsIgnoreCase(Actual_To_State)) {
					ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+To_State_Column+"]//span[1]"));
				}else {
					ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+To_State_Column+"]//span[1]"));
					pic = true;
					Issue=Issue+"\n "+("To_State Details Showing Wrong, Expected: "+To_State+" Actual: "+Actual_To_State);
				}
			}

			if(To_City_Visible == true) {
				String To_City = Travel_Application_Data.get_Travel_Application_To_City(i);
				String Actual_To_City=ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+To_City_Column+"]//span[1]");
				if(To_City.equalsIgnoreCase(Actual_To_City)) {
					ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+To_City_Column+"]//span[1]"));
				}else {
					ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+To_City_Column+"]//span[1]"));
					pic = true;
					Issue=Issue+"\n "+("To_City Details Showing Wrong, Expected: "+To_City+" Actual: "+Actual_To_City);
				}
			}
			if(Reason_Visible == true) {
				String Reason = Travel_Application_Data.get_Travel_Application_Reason(i);
				String Actual_Reason=ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+Reason_Column+"]//span[1]");
				if(Reason.equalsIgnoreCase(Actual_Reason)) {
					ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+Reason_Column+"]//span[1]"));
				}else {
					ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+Reason_Column+"]//span[1]"));
					pic = true;
					Issue=Issue+"\n "+("Reason Details Showing Wrong, Expected: "+Reason+" Actual: "+Actual_Reason);
				}
			}

			if(Project_Visible == true) {
				String Project = Travel_Application_Data.get_Travel_Application_Project(i);	
				String Actual_Project=ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+Project_Column+"]//span[1]");
				if(Project.equalsIgnoreCase(Actual_Project)) {
					ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+Project_Column+"]//span[1]"));
				}else {
					ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+Project_Column+"]//span[1]"));
					pic = true;
					Issue=Issue+"\n "+("Project Details Showing Wrong, Expected: "+Project+" Actual: "+Actual_Project);
				}
			}

			if(Purpose_Visible == true) {
				String Purpose = Travel_Application_Data.get_Travel_Application_Purpose_Company(i);
				String Actual_Purpose=ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+Purpose_Column+"]//span[1]");
				if(Purpose.equalsIgnoreCase(Actual_Purpose)) {
					ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+Purpose_Column+"]//span[1]"));
				}else {
					ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+Purpose_Column+"]//span[1]"));
					pic = true;
					Issue=Issue+"\n "+("Purpose Details Showing Wrong, Expected: "+Purpose+" Actual: "+Actual_Purpose);
				}
			}

			if(Instruct_By_Visible == true) {
				String Instruct_By=Travel_Application_Data.get_Travel_Application_Instruct_By(i);
				String Actual_Instruct_By=ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+Instruct_By_Column+"]//span[1]");
				if(Instruct_By.equalsIgnoreCase(Actual_Instruct_By)) {
					ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+Instruct_By_Column+"]//span[1]"));
				}else {
					ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+Instruct_By_Column+"]//span[1]"));
					pic = true;
					Issue=Issue+"\n "+("Instruct_By Details Showing Wrong, Expected: "+Instruct_By+" Actual: "+Actual_Instruct_By);
				}
			}

			if(From_Date_Visible == true) {
				String Actual_From_Date=ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+From_Date_Column+"]//span[1]");
				String From_Date =ds.DateToString(Travel_Application_Data.get_Travel_Application_From_Departure_Date(i));
				if(From_Date.equalsIgnoreCase(Actual_From_Date)) {
					ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+From_Date_Column+"]//span[1]"));
				}else {
					ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+From_Date_Column+"]//span[1]"));
					pic = true;
					Issue=Issue+"\n "+("From_Date Details Showing Wrong, Expected: "+From_Date+" Actual: "+Actual_From_Date);
				}
			}

			if(Period_Visible == true) {
				double Period = Travel_Application_Data.get_Travel_Application_Period(i);
				double Actual_Period=Double.valueOf(ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+Period_Column+"]//span[1]"));
				if(Period==(Actual_Period)) {
					ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+Period_Column+"]//span[1]"));
				}else {
					ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+Period_Column+"]//span[1]"));
					pic = true;
					Issue=Issue+"\n "+("Period Details Showing Wrong, Expected: "+Period+" Actual: "+Actual_Period);
				}
			}

			if(To_Date_Visible == true) {
				String To_Date =ds.DateToString(Travel_Application_Data.get_Travel_Application_To_Date(i));
				String Actual_To_Date=ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+To_Date_Column+"]//span[1]");
				if(To_Date.equalsIgnoreCase(Actual_To_Date)) {
					ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+To_Date_Column+"]//span[1]"));
				}else {
					ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+To_Date_Column+"]//span[1]"));
					pic = true;
					Issue=Issue+"\n "+("To_Date Details Showing Wrong, Expected: "+To_Date+" Actual: "+Actual_To_Date);
				}
			}

			if(Remarks_Visible == true) {
				String Remarks = Travel_Application_Data.get_Travel_Application_Remarks(i);
				String Actual_Remarks=ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+Remarks_Column+"]//span[1]");
				if(Remarks.equalsIgnoreCase(Actual_Remarks)) {
					ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+Remarks_Column+"]//span[1]"));
				}else {
					ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+Remarks_Column+"]//span[1]"));
					pic = true;
					Issue=Issue+"\n "+("Remarks Details Showing Wrong, Expected: "+Remarks+" Actual: "+Actual_Remarks);
				}
			}


			if(pic==true) {
				ds.TakeScreenshotOnImage("In Admin Side, Travel "+i+" Data Showing Wrong after creating the Record From ESS SIde ",Issue,FolderName);
			}
		}
	}

@Test(priority = 3 , dependsOnMethods = "Admin_Travel_Application_Navigation")
	public static void Admin_side_Travel_Booking_Records_Validation() throws Exception {
		ds.ImpWait(4);
		int Booking_Details_Column_No =0;
		int total_Travel_Records_Headers = ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail']//th");
		for(int i=1; i<=total_Travel_Records_Headers; i++) {
			String HeaderName = ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail']//th["+i+"]");
			if(HeaderName.contains("Booking Details")) {
				Booking_Details_Column_No = i;
			}
		}
		String BaseXpath="//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail']//tr[@class='middle_table']";

		for(int i=1; i<=ds.xTotalRecords(BaseXpath); i++) {
			// Closing the Existing opened Travel booking details window
			try {
				ds.xClick("//input[@id='ctl00_ContentPlaceHolder3_btnCloseDialog']");
				Thread.sleep(250);
			} catch (Exception e) {			}

			ds.xClick(BaseXpath+"["+i+"]/td["+Booking_Details_Column_No+"]//img[1]");
			String TravelBookingTableXpath = "//table[@id='ctl00_ContentPlaceHolder3_Grv_Other']";
			// It will validate the Booking Details
			Booking_Details_Creation_and_Validation.Travel_Booking_Details_Validation(TravelBookingTableXpath, i, FolderName);
		}

		// Closing the Existing opened Travel booking details window
		try {
			ds.xClick("//input[@id='ctl00_ContentPlaceHolder3_btnCloseDialog']");
			Thread.sleep(250);
		} catch (Exception e) {			}
	}

@Test(priority = 4 , dependsOnMethods = "Admin_Travel_Application_Navigation")
	public static void Admin_side_Travel_Advance_Agenda_Details_Validation() throws Exception {
		ds.ImpWait(4);

		{	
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

				String ActualExpenseName = ds.XpGetText(baseXpath+"/td["+Expenses_Type_Cell+"]//span");
				double ActualExpenseAmount =Double.valueOf(ds.XpGetText(baseXpath+"/td["+Amount_Cell+"]//span"));
				String ActualExpenseDescription = ds.XpGetText(baseXpath+"/td["+Description_Cell+"]//span");

				int totalAdvanceRecordsInExcel= Travel_Application_Data.get_Total_Travel_Advance_Records();

				for(int a=1;a<=totalAdvanceRecordsInExcel;a++) {
					boolean pic =false;
					String Issue = "";
					String ExpectedExpenseName = Travel_Application_Data.get_Travel_Advance_Type(a);
					if(ActualExpenseName.equalsIgnoreCase(ExpectedExpenseName)) {
						ds.makeGreen("x", baseXpath+"/td["+Expenses_Type_Cell+"]//span");

						int ExpectedExpenseAmount = Travel_Application_Data.get_Travel_Advance_Amount(a);
						String ExpectedExpenseDescription = Travel_Application_Data.get_Travel_Advance_Description(a);

						if(ExpectedExpenseAmount==(ActualExpenseAmount)) {
							ds.makeGreen("x", baseXpath+"/td["+Amount_Cell+"]//span");
						}else{
							ds.makeRed("x", baseXpath+"/td["+Amount_Cell+"]//span");
							pic=true;
							Issue=Issue+"\n "+("ExpenseAmount Details Showing Wrong, Expected: "+ExpectedExpenseAmount+" Actual: "+ActualExpenseAmount);
						}
						if(ActualExpenseDescription.equalsIgnoreCase(ExpectedExpenseDescription)) {
							ds.makeGreen("x", baseXpath+"/td["+Description_Cell+"]//span");
						}else{ 
							ds.makeRed("x", baseXpath+"/td["+Description_Cell+"]//span");
							pic=true;
							Issue=Issue+"\n "+("ExpenseDescription Details Showing Wrong, Expected: "+ExpectedExpenseDescription+" Actual: "+ActualExpenseDescription);
						}

						if(pic==true) {
							ds.TakeScreenshotOnImage("Expense details was showing Wrong in record "+a+" in admin side after Creating the Application ",Issue,FolderName);
						}

						break;
					}
				}
			}
		}
		
		//////// Agenda Details Validation
		{
			
			ds.ImpWait(4);

			ds.xClick("//td[normalize-space()='Agenda Details']");

			boolean agendaDetailsPresent = Travel_Application_Data.get_Agenda_Details_Add();
			if(agendaDetailsPresent==true) {

				String ExpectedTour_Agenda_Planned	= Travel_Application_Data.get_Tour_Agenda_Planned();
				String ExpectedBusiness_Appointment_Planned	= Travel_Application_Data.get_Business_Appointment_Agenda_Planned();
				String ExpectedTour_Appointment_Planned	= Travel_Application_Data.get_Business_Appointment_Agenda_Planned();

				String ActualTour_Agenda_Planned = ds.idGetText("ctl00_ContentPlaceHolder3_txt_Tour_Agenda");
				String ActualBusiness_Appointment_Planned = ds.idGetText("ctl00_ContentPlaceHolder3_Txt_bus_app");
				String ActualTour_Appointment_Planned = ds.idGetText("ctl00_ContentPlaceHolder3_txt_KRA");

				boolean pic = false;
				String Issue = "";

				if(ActualTour_Agenda_Planned.equalsIgnoreCase(ExpectedTour_Agenda_Planned)) {
					ds.makeGreen("id","ctl00_ContentPlaceHolder3_txt_Tour_Agenda");
				}else{
					ds.makeRed("id","ctl00_ContentPlaceHolder3_txt_Tour_Agenda");
					pic=true;
					Issue=Issue+"\n "+("Tour_Agenda_Planned Details Showing Wrong, Expected: "+ExpectedTour_Agenda_Planned+" Actual: "+ActualTour_Agenda_Planned);
				}

				if(ActualBusiness_Appointment_Planned.equalsIgnoreCase(ExpectedBusiness_Appointment_Planned)) {
					ds.makeGreen("id","ctl00_ContentPlaceHolder3_Txt_bus_app");
				}else{
					ds.makeRed("id","ctl00_ContentPlaceHolder3_Txt_bus_app");
					pic=true;
					Issue=Issue+"\n "+("Business_Appointment_Planned Details Showing Wrong, Expected: "+ExpectedBusiness_Appointment_Planned+" Actual: "+ActualBusiness_Appointment_Planned);
				}

				if(ActualTour_Appointment_Planned.equalsIgnoreCase(ExpectedTour_Appointment_Planned)) {
					ds.makeGreen("id","ctl00_ContentPlaceHolder3_txt_KRA");
				}else{
					ds.makeRed("id","ctl00_ContentPlaceHolder3_txt_KRA");
					pic=true;
					Issue=Issue+"\n "+("Tour_Appointment_Planned Details Showing Wrong, Expected: "+ExpectedTour_Appointment_Planned+" Actual: "+ActualTour_Appointment_Planned);
				}


				if(pic==true) {
					ds.TakeScreenshotOnImage("Agenda Details was showing Wrong in admin side ",Issue,FolderName);
				}
			}
			
			
		}
	}

@Test(priority = 5 , dependsOnMethods = "Admin_Travel_Application_Navigation")
	public static void Admin_Logout() {
		ds.AdminLogOut();
	}



public static void main(String[] args) throws Exception {
	
	Admin_Login();
	Admin_Travel_Application_Navigation();
	Admin_Travel_Application_Finding();
	//Admin_side_User_Details_Validation();
	//Admin_side_Travel_Records_Validation();
	//dmin_side_Travel_Booking_Records_Validation();
	Admin_side_Travel_Advance_Agenda_Details_Validation();
	Admin_Logout();
	
	
}














}
