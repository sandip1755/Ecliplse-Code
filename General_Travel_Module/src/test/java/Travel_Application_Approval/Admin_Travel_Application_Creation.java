package Travel_Application_Approval;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import All_Travel_Module_Creation_Data_Classes.Travel_Application_Data;
import All_Travel_Module_Creation_Data_Classes.Travel_Application_Data.TravelAdvanceDetails;
import All_Travel_Module_Creation_Data_Classes.Travel_Application_Data.TravelAgendaDetails;
import All_Travel_Module_Creation_Data_Classes.Travel_Application_Data.TravelApplicationDetails;
import All_Travel_Module_Creation_Data_Classes.Travel_Application_Data.TravelBookingDetails;
import All_Travel_Module_Creation_Data_Classes.Travel_Settlement_Application_Data;
import All_Travel_Module_Creation_Data_Classes.Travel_User_Details;
import BaseSetup.DriverSetup;
import Travel_Settlement_Application_Approval.Travel_Settlement_Details_Adding;

public class Admin_Travel_Application_Creation {


	private static String test_File =System.getProperty("user.dir")+("\\Travel_Files\\Travel_Issues_Pictures\\Testing Upload Files\\Test Upload File.PNG");

	static String FolderName ="Admin_Travel_Application_Creation";	
	public static List<String> totalExistingTravelRecordsID= new ArrayList<>();
	static DriverSetup ds = new DriverSetup();



	@Test(priority = 1)
	public static void Admin_Applicant_Login() throws Exception {
		ds.ImpWait(4);

		String URL = Travel_Application_Data.get_Travel_Application_URL();
		String AdminLoginID = Travel_Application_Data.get_Travel_Admin_LoginID();

		ds.getURL(URL);
		ds.idSendkeys("txtusename", AdminLoginID);
		ds.idSendkeys("txtpassword", "ultimatixh4m5#");
		ds.idClick("btnlogin");

		ds.idDropDownSelect("ctl00_ContentPlaceHolder1_left_Emp_Search", "Employee Code");

		//Applicant_Data_Gathering.travelModeMasterDataCollection();
		//		Applicant_Data_Gathering.travelModesDesignationWise();
		//		Applicant_Data_Gathering.Travel_Applicant_User_Details_Gathering();
		//		Applicant_Data_Gathering.User_Applicable_Travel_Modes();

		try {
			Thread.sleep(500);
			ds.xClick("//span[normalize-space()='Loan/Claim']");
			Thread.sleep(500);
			ds.xClick("//span[normalize-space()='Travel']");
			Thread.sleep(500);
			ds.xClick("//span[normalize-space()='Travel Application']");
		} catch (Exception e) {
			ds.PageRefresh();
			Thread.sleep(500);
			ds.xClick("//span[normalize-space()='Loan/Claim']");
			Thread.sleep(500);
			ds.xClick("//span[normalize-space()='Travel']");
			Thread.sleep(500);
			ds.xClick("//span[normalize-space()='Travel Application']");
		}


	}

	@Test(priority = 1, dependsOnMethods = "Admin_Applicant_Login")
	public static void Existing_Tavel_Tickets_Storing() throws Exception {
		ds.ImpWait(4);

		int totalExistingTravelRecords=ds.xTotalRecords("//table[@id='tblrp']/tbody/tr");

		for(int a=1;a<totalExistingTravelRecords;a++) {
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

	@Test(priority = 2 ,dependsOnMethods = "Admin_Applicant_Login")
	public static void Admin_Applicant_Profile_Data_Validation() throws Exception {		
		ds.ImpWait(4);

		try {
			ds.idClick("ctl00_ContentPlaceHolder3_btn_head_add");
		} catch (Exception e) {}

		// User Profile Data
		ds.idDropDownSelect("ctl00_ContentPlaceHolder3_ddlEmp",Travel_User_Details.get_Applicant_User_ID());
		Assert.assertTrue(true);
		Thread.sleep(15000);
		
		Travel_User_Details.put_Application_Creation_Date(Travel_User_Details.get_Application_Creation_Date());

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
		if( (SubBranch.equalsIgnoreCase(Exp_SubBranch)&& ! SubBranch.isEmpty()) ||(Exp_SubBranch.startsWith("--") && SubBranch.isEmpty()) || (SubBranch.isEmpty() && Exp_SubBranch.isEmpty())) {
			ds.makeGreen("id", SubBranchID );
		}else {
			pic=true;
			ds.makeRed("id", SubBranchID );
			Issues=Issues+("\n Expected SubBranch: "+Exp_SubBranch+" Actual SubBranch: "+SubBranch);
		}

		// Phone Validation
		if( (Phone.equalsIgnoreCase(Exp_Phone) && ! Phone.isEmpty()) || ( Exp_Phone.startsWith("--") && Phone.isEmpty()) || (Phone.isEmpty() && Exp_Phone.isEmpty()) ) {
			ds.makeGreen("id", PhoneID );
		}else {
			pic=true;
			ds.makeRed("id", PhoneID );
			Issues=Issues+("\n Expected Phone: "+Exp_Phone+" Actual Phone: "+Phone);
		}

		// Mobile Validation
		if( (Mobile.equalsIgnoreCase(Exp_Mobile) && ! Mobile.isEmpty()) || ( Exp_Mobile.startsWith("--") && Mobile.isEmpty()) || (Mobile.isEmpty() && Exp_Mobile.isEmpty())) {
			ds.makeGreen("id", MobileID );
		}else {
			pic=true;
			ds.makeRed("id", MobileID );
			Issues=Issues+("\n Expected Mobile: "+Exp_Mobile+" Actual Mobile: "+Mobile);
		}

		// Email Validation
		if( (Email.equalsIgnoreCase(Exp_Email) && ! Email.isEmpty()) || ( Exp_Email.startsWith("--") && Email.isEmpty()) || (Email.isEmpty() && Exp_Email.isEmpty())) {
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

	@Test(priority = 3,dependsOnMethods = "Admin_Applicant_Login")
	public static void Admin_Travel_Details_Creation_and_Validation() throws Exception {

		ds.ImpWait(4);
		try {
			boolean addVisible=ds.idDisplayed("ctl00_ContentPlaceHolder3_btn_head_add");
			boolean empVisible=ds.idDisplayed("ctl00_ContentPlaceHolder3_ddlEmp");
			if(addVisible==false && empVisible==true) {
				ds.idDropDownSelect("ctl00_ContentPlaceHolder3_ddlEmp",Travel_User_Details.get_Applicant_User_ID());
			}
		} catch (Exception e) {}

		//int Sr_No_Column = 0;
		int From_State_Column = 0,From_City_Column = 0,To_State_Column = 0,To_City_Column = 0,Purpose_Column = 0,From_Date_Column = 0,Period_Column = 0,
				Remarks_Column = 0,Add_Column = 0,Country_Column = 0,From_To_Place_Column = 0,Reason_Column = 0,Instruct_By_Column = 0,Project_Column = 0,To_Date_Column = 0;


		//boolean Sr_No_Visible= false;
		boolean From_State_Visible= false,From_City_Visible= false,To_State_Visible= false,To_City_Visible= false,Purpose_Visible= false,From_Date_Visible= false,
				Period_Visible= false,Remarks_Visible= false,To_Date_Visible= false,Country_Visible= false,From_To_Place_Visible= false,Reason_Visible= false,
				Project_Visible= false,Instruct_By_Visible= false;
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



		int Total_Travel_Records=TravelApplicationDetails.get_Total_Travel_Application_Records();

		
		String BaseXpath = "//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail']//tr";

		for(int i=1;i<=Total_Travel_Records;i++) {

			if(Country_Visible == true) {
				String Country = TravelApplicationDetails.get_Travel_Application_Country(i);
				ds.xDropDownSelect(BaseXpath+"["+(i+1)+"]/td["+Country_Column+"]", Country);
			}


			if(From_To_Place_Visible == true) {
				String From_To_Place = TravelApplicationDetails.get_Travel_Application_SO_No__FromToPlace(i);
				ds.xSendkeys(BaseXpath+"["+(i+1)+"]/td["+From_To_Place_Column+"]//textarea", From_To_Place);
			}


			if(From_State_Visible == true) {
				String From_State = TravelApplicationDetails.get_Travel_Application_From_State(i);
				ds.xDropDownSelect(BaseXpath+"["+(i+1)+"]/td["+From_State_Column+"]/select", From_State);
			}


			if(From_City_Visible == true) {
				String From_City = TravelApplicationDetails.get_Travel_Application_From_City(i);
				ds.xDropDownSelect(BaseXpath+"["+(i+1)+"]/td["+From_City_Column+"]/select", From_City);
			}


			if(To_State_Visible == true) {
				String To_State = TravelApplicationDetails.get_Travel_Application_To_State(i);
				ds.xDropDownSelect(BaseXpath+"["+(i+1)+"]/td["+To_State_Column+"]/select",To_State );
			}

			if(To_City_Visible == true) {
				String To_City = TravelApplicationDetails.get_Travel_Application_To_City(i);
				ds.xDropDownSelect(BaseXpath+"["+(i+1)+"]/td["+To_City_Column+"]/select", To_City);
			}
			
			if(Reason_Visible == true) {
				String Reason = TravelApplicationDetails.get_Travel_Application_Reason(i);
				ds.xDropDownSelect(BaseXpath+"["+(i+1)+"]/td["+Reason_Column+"]/select", Reason);
			}

			if(Project_Visible == true) {
				String Project = TravelApplicationDetails.get_Travel_Application_Project(i);	
				ds.xSendkeys(BaseXpath+"["+(i+1)+"]/td["+Project_Column+"]",Project );
			}

			if(Purpose_Visible == true) {
				String Purpose = TravelApplicationDetails.get_Travel_Application_Purpose_Company(i);
				ds.xSendkeys(BaseXpath+"["+(i+1)+"]/td["+Purpose_Column+"]/textarea",Purpose );
			}

			if(Instruct_By_Visible == true) {
				String Instruct_By=TravelApplicationDetails.get_Travel_Application_Instruct_By(i);
				ds.xDropDownSelect(BaseXpath+"["+(i+1)+"]/td["+Instruct_By_Column+"]/select",Instruct_By );
			}

			if(From_Date_Visible == true) {
				Date From_Date =TravelApplicationDetails.get_Travel_Application_From_Departure_Date(i);
				ds.xSelectDate(BaseXpath+"["+(i+1)+"]/td["+From_Date_Column+"]/input", From_Date);
			}

			if(Period_Visible == true) {
				double Period = TravelApplicationDetails.get_Travel_Application_Period(i);
				ds.xSendkeys(BaseXpath+"["+(i+1)+"]/td["+Period_Column+"]/input", String.valueOf(Period));
			}

			if(Remarks_Visible == true) {
				String Remarks = TravelApplicationDetails.get_Travel_Application_Remarks(i);
				ds.xSendkeys(BaseXpath+"["+(i+1)+"]/td["+Remarks_Column+"]/textarea",Remarks );
			}


			ds.xClick(BaseXpath+"["+(i+1)+"]/td["+Add_Column+"]" );
			Thread.sleep(2000);

			{
				//// TODO Add the Created application data Validation

				boolean pic = false;
				String Issue="";

				if(Country_Visible == true) {
					String Country = TravelApplicationDetails.get_Travel_Application_Country(i);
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
					String From_To_Place = TravelApplicationDetails.get_Travel_Application_SO_No__FromToPlace(i);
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
					String From_State = TravelApplicationDetails.get_Travel_Application_From_State(i);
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
					String From_City = TravelApplicationDetails.get_Travel_Application_From_City(i);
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
					String To_State = TravelApplicationDetails.get_Travel_Application_To_State(i);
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
					String To_City = TravelApplicationDetails.get_Travel_Application_To_City(i);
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
					String Reason = TravelApplicationDetails.get_Travel_Application_Reason(i);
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
					String Project = TravelApplicationDetails.get_Travel_Application_Project(i);	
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
					String Purpose = TravelApplicationDetails.get_Travel_Application_Purpose_Company(i);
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
					String Instruct_By=TravelApplicationDetails.get_Travel_Application_Instruct_By(i);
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
					String From_Date =ds.DateToString(TravelApplicationDetails.get_Travel_Application_From_Departure_Date(i));
					if(From_Date.equalsIgnoreCase(Actual_From_Date)) {
						ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+From_Date_Column+"]//span[1]"));
					}else {
						ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+From_Date_Column+"]//span[1]"));
						pic = true;
						Issue=Issue+"\n "+("From_Date Details Showing Wrong, Expected: "+From_Date+" Actual: "+Actual_From_Date);
					}
				}

				if(Period_Visible == true) {
					double Period = TravelApplicationDetails.get_Travel_Application_Period(i);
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
					String To_Date =ds.DateToString(TravelApplicationDetails.get_Travel_Application_To_Date(i));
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
					String Remarks = TravelApplicationDetails.get_Travel_Application_Remarks(i);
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
					ds.TakeScreenshotOnImage("In Admin Side, Travel Data Showing Wrong after adding the "+i+" Record",Issue,FolderName);
				}

			}

		}

	}

	@Test(priority = 4,dependsOnMethods = "Admin_Travel_Details_Creation_and_Validation")
	public static void Admin_Booking_Details_Creation() throws Exception {
		ds.ImpWait(4);
		ds.xClick("//td[normalize-space()='Travel Mode']");
		
		int 	Mode_Column=0,From_Date_Column=0,To_Date_Column=0, From_Time_Column=0, To_Time_Column=0, Description_Column=0, Amount_Column=0, Self_Pay_Column=0, Add_Column=0,Delete_Column=0;		
		boolean Mode_Column_Visible=false,From_Date_Column_Visible=false,To_Date_Column_Visible=false, From_Time_Column_Visible=false, 
				To_Time_Column_Visible=false, Description_Column_Visible=false, Amount_Column_Visible=false, Self_Pay_Column_Visible=false, Add_Column_Visible=false,Delete_Column_Visible=false;
		
		int activeRow=1; // Do Not Change The Value

		int Total_Booking_Details= TravelBookingDetails.get_Total_Travel_Booking_Records();
		for(int i=1; i<=Total_Booking_Details;i++) {

			activeRow=activeRow+1;
		
			if(i==1) {
				int totalBookingHeaders=ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder3_Grv_Other']//th");

				for(int a =1; a<=totalBookingHeaders;a++) {
					String HeaderName=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder3_Grv_Other']//th["+a+"]");
					boolean visisble=ds.xDisplayed("//table[@id='ctl00_ContentPlaceHolder3_Grv_Other']//th["+a+"]");

					if(HeaderName.contains("Mode")) {Mode_Column=a;	Mode_Column_Visible=visisble;}
					if(HeaderName.contains("From Date")) {From_Date_Column=a;From_Date_Column_Visible=visisble;}
					if(HeaderName.contains("To Date")) {To_Date_Column=a;	To_Date_Column_Visible=visisble;}
					if(HeaderName.contains("From Time")) {From_Time_Column=a; From_Time_Column_Visible=visisble;}
					if(HeaderName.contains("To Time")) {To_Time_Column=a;To_Time_Column_Visible=visisble;}
					if(HeaderName.contains("Description")) {Description_Column=a; Description_Column_Visible=visisble;}
					if(HeaderName.contains("Amount")) {Amount_Column=a;Amount_Column_Visible=visisble;}
					if(HeaderName.contains("Self Pay")) {Self_Pay_Column=a; Self_Pay_Column_Visible=visisble;}
					if(HeaderName.contains("Add")) {Add_Column=a;	Add_Column_Visible=visisble;}
					if(HeaderName.contains("Delete")) {Delete_Column=a;Delete_Column_Visible=visisble;}

				}
			}
			
			String Mode = TravelBookingDetails.get_Travel_Booking_Mode(i);
			String From_Date = TravelBookingDetails.get_Travel_Booking_From_Date(i);
			String To_Date  = TravelBookingDetails.get_Travel_Booking_To_Date(i);
			LocalDateTime From_Time  = TravelBookingDetails.get_Travel_Booking_From_Time(i);
			LocalDateTime To_Time  = TravelBookingDetails.get_Travel_Booking_To_Time(i);
			String Outer_Description  = TravelBookingDetails.get_Travel_Booking_Outer_Description(i);
			int Amount  = (int)TravelBookingDetails.get_Travel_Booking_Amount(i);
			boolean Self_Pay  = TravelBookingDetails.get_Travel_Booking_Self_Pay(i);
			boolean BookingAdd = TravelBookingDetails.get_Travel_Booking_Booking_Details_Add(i);

			String BaseXpath = "//table[@id='ctl00_ContentPlaceHolder3_Grv_Other']/tbody/tr";

			
			if(Mode_Column_Visible) {
				ds.xDropDownSelect(BaseXpath+"["+activeRow+"]/td["+Mode_Column+"]//td[1]/select", Mode);
			}
			if(From_Date_Column_Visible) {
				ds.xDropDownSelect(BaseXpath+"["+activeRow+"]/td["+From_Date_Column+"]//select", From_Date);
			}
			if(To_Date_Column_Visible) {
				ds.xDropDownSelect(BaseXpath+"["+activeRow+"]/td["+To_Date_Column+"]//select", To_Date);
			}
			if(From_Time_Column_Visible) {
				ds.xSendkeysTime(BaseXpath+"["+activeRow+"]/td["+From_Time_Column+"]//input[1]", From_Time);
			} 
			if(	To_Time_Column_Visible) {
				ds.xSendkeysTime(BaseXpath+"["+activeRow+"]/td["+To_Time_Column+"]//input[1]", To_Time);
			} 
			if(Description_Column_Visible) {
				if(BookingAdd==true) {
					ds.xSendkeys(BaseXpath+"[" +activeRow+"]/td["+Description_Column+"]/textarea",
							Outer_Description+" Booking details for "+Mode+" Added");
				}else{
					ds.xSendkeys(BaseXpath+"[" +activeRow+"]/td["+Description_Column+"]/textarea",
							Outer_Description+" Booking details for "+Mode+" Not Added");
				}
			}
			if(Amount_Column_Visible) {
				ds.xSendkeys(BaseXpath+"["+activeRow+"]/td["+Amount_Column+"]//input[1]", Amount);
			}
			if(Self_Pay_Column_Visible) {
				if(Self_Pay==true) {
					ds.xClick(BaseXpath+"["+activeRow+"]/td["+Self_Pay_Column+"]//input[1]");
				}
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

				String From_Place__Hotel_City = "";
				String To_Place__Hotel_Name = "";
				Date Booking_Date__Hotel_Date = null;
				LocalDateTime PickUp_Time = null;
				String Bus_Route_Name__Train_Name__Airline_Name__Bill_No = "";
				String Bus_No__Train_No__Flight_No__Auto_No ="";
				int No_of_person = 0;
				String Description = "";



				try {
					From_Place__Hotel_City = TravelBookingDetails.get_Travel_Booking_From_Place__Hotel_City(i);
				} catch (Exception e) {
				}

				try {
					To_Place__Hotel_Name = TravelBookingDetails.get_Travel_Booking_To_Place__Hotel_Name(i);
				} catch (Exception e) {
				}

				try {
					Booking_Date__Hotel_Date = TravelBookingDetails.get_Travel_Booking_Booking_Date__Hotel_Date(i);
				} catch (Exception e) {
				}

				try {
					PickUp_Time = TravelBookingDetails.get_Travel_Booking_PickUp_Time(i);
				} catch (Exception e) {
				}

				try {
					Bus_Route_Name__Train_Name__Airline_Name__Bill_No = TravelBookingDetails.get_Travel_Booking_Bus_Route_Name__Train_Name__Airline_Name__Bill_No(i);
				} catch (Exception e) {
				}

				try {
					Bus_No__Train_No__Flight_No__Auto_No = TravelBookingDetails.get_Travel_Booking_Bus_No__Train_No__Flight_No__Auto_No(i);
				} catch (Exception e) { }

				try {
					No_of_person = TravelBookingDetails.get_Travel_Booking_No_of_person(i);
				} catch (Exception e) {

				}

				try {
					Description = TravelBookingDetails.get_Travel_Booking_Description(i);
				} catch (Exception e) {
				}


				switch (ModeType) {

				case ("Train"):
				case ("Flight"):
				case ("Bus"):{

					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherFromPlace",From_Place__Hotel_City);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherToPlace", To_Place__Hotel_Name);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherAirLineName", Bus_Route_Name__Train_Name__Airline_Name__Bill_No);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherFlightNo", Bus_No__Train_No__Flight_No__Auto_No);

					break;
				}
				case ("OTHER"):
				case ("Other"):{
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtBillNo", Bus_Route_Name__Train_Name__Airline_Name__Bill_No);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtDescription", Description);

					break;
				}
				case ("Hotel"):{
				
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherAirLineName", To_Place__Hotel_Name);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtHotelCity", From_Place__Hotel_City);
					ds.idSelectDate("ctl00_ContentPlaceHolder3_txtChkOutDate", Booking_Date__Hotel_Date);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtBillNo", Bus_Route_Name__Train_Name__Airline_Name__Bill_No);


					break;
				}
				
				case ("Auto"):{

					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherFromPlace",From_Place__Hotel_City );
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherToPlace", To_Place__Hotel_Name);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherFlightNo", Bus_No__Train_No__Flight_No__Auto_No);					
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtDescription", Description);

					break;
				}
				// Filling the Cab Details
				case ("Car/Cab"):{
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtCabPess", No_of_person);
					ds.idSelectDate("ctl00_ContentPlaceHolder3_txtCabBookingDate", Booking_Date__Hotel_Date);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtCabPickAddress", From_Place__Hotel_City);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtCabDropAddress", To_Place__Hotel_Name);
					ds.idSendkeysTime("ctl00_ContentPlaceHolder3_txtCabPickTime", PickUp_Time);

					
					break;
				}
				}
								
				try {
					ds.ImpWait(0);
					ds.idClick("ctl00_ContentPlaceHolder3_lbtn_save");
				} catch (Exception e) {
					ds.ImpWait(0);
					ds.idClick("lbtn_save");
				}

			}

			//Click on the add button
			ds.xClick(BaseXpath+"["+activeRow+"]/td["+Add_Column+"]//a[1]");;
			if(BookingAdd==true) {
				activeRow=activeRow+1;
			}
			ds.xClick("//td[normalize-space()='Travel Mode']");
		}
	}

	@Test(priority = 5,dependsOnMethods = "Admin_Travel_Details_Creation_and_Validation")
	public static void Admin_Advance_Agenda_Details_Creation() throws Exception {

		ds.ImpWait(4);

		ds.xClick("//td[normalize-space()='Advance Details']");

		int total_advance_details = TravelAdvanceDetails.get_Total_Travel_Advance_Records();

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
			String Expenses_Type =  TravelAdvanceDetails.get_Travel_Advance_Type(a);
			double Amount = TravelAdvanceDetails.get_Travel_Advance_Amount(a);
			String Description =TravelAdvanceDetails.get_Travel_Advance_Description(a);

			ds.xDropDownSelect("//table[@id='ctl00_ContentPlaceHolder3_grv_AdvanceDetail']//tr["+(a+1)+"]/td["+Expenses_Type_Column+"]/select", Expenses_Type);
			ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder3_grv_AdvanceDetail']//tr["+(a+1)+"]/td["+Amount_Column+"]/input", String.valueOf(Amount));
			ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder3_grv_AdvanceDetail']//tr["+(a+1)+"]/td["+Description_Column+"]/input", Description);
			ds.xClick("//table[@id='ctl00_ContentPlaceHolder3_grv_AdvanceDetail']//tr["+(a+1)+"]/td["+Add_Column+"]/a");


		}

		//Adding Agenda Details 

		ds.xClick("//td[normalize-space()='Agenda Details']");

		String Tour_Agenda_Planned=TravelAgendaDetails.get_Tour_Agenda_Planned();
		String Business_Appointment_Planned=TravelAgendaDetails.get_Business_Appointment_Agenda_Planned();
		String Tour_Appointment_Planned=TravelAgendaDetails.get_Tour_Appointment_Agenda_Planned();

		ds.idSendkeys("ctl00_ContentPlaceHolder3_txt_Tour_Agenda", Tour_Agenda_Planned);
		ds.idSendkeys("ctl00_ContentPlaceHolder3_Txt_bus_app", Business_Appointment_Planned);
		ds.idSendkeys("ctl00_ContentPlaceHolder3_txt_KRA", Tour_Appointment_Planned);

		ds.idSendFile("ctl00_ContentPlaceHolder3_file_upload", test_File);

	}

	@Test(priority = 6, dependsOnMethods = "Admin_Travel_Details_Creation_and_Validation")
	public static void Admin_Saving_Travel_Application() throws Exception {
		ds.ImpWait(6);

		ds.idClick("ctl00_ContentPlaceHolder3_btn_Add");

		ds.xClick("//button[normalize-space()='OK']");

		List<String> NewtotalExistingTravelRecordsID= new ArrayList<>();
		int totalExistingTravelRecords=ds.xTotalRecords("//table[@id='tblrp']/tbody/tr")-1;

		for(int a=1;a<=totalExistingTravelRecords;a++) {
			String applicationID=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+a+"]/td[2]/a");			
			NewtotalExistingTravelRecordsID.add(applicationID);			
		}

		// duplication validation
		HashSet<String> set = new HashSet<>(NewtotalExistingTravelRecordsID);

		if (set.size() < NewtotalExistingTravelRecordsID.size()) {
			System.err.println("There are duplicates in the Travel Records");	            
			ds.makeRed("x", "//table[@id='tblrp']/tbody/tr/td[2]");
			ds.TakeScreenshotOnImage("Duplicate Travel Records was Generating in ESS travel application","",FolderName);	            
		} else {
			System.out.println("There are No duplicates in the Travel Records");
		}

		NewtotalExistingTravelRecordsID.removeAll(totalExistingTravelRecordsID);
		String TravelApplicationID=NewtotalExistingTravelRecordsID.get(0);

		Travel_Application_Data.put_Travel_Application_ID(TravelApplicationID);
		Travel_Settlement_Application_Data.put_Travel_Application_ID(TravelApplicationID);
		Travel_Settlement_Details_Adding.Dates_City_Details_adding_in_Settlement_Application_File();

	}

	@Test(dependsOnMethods ="Admin_Saving_Travel_Application" )
	public static void Admin_Applicant_LogOut() {
		ds.AdminLogOut();
	}


	@Test(dependsOnMethods = "Admin_Applicant_LogOut")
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
	}

	@Test(dependsOnMethods = "ESS_Applicant_Login")
	public static void ESS_Saving_Travel_Application_Approvers_Data_Gathering() throws Exception {
		ds.ImpWait(4);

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
		Travel_Settlement_Details_Adding.Dates_City_Details_adding_in_Settlement_Application_File();

	}



}
