package Travel_Help_Desk_Approval;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import All_Travel_Module_Creation_Data_Classes.Travel_Application_Data;
import All_Travel_Module_Creation_Data_Classes.Travel_Application_Data.TravelApplicationDetails;
import All_Travel_Module_Creation_Data_Classes.Travel_Application_Data.TravelBookingDetails;
import All_Travel_Module_Creation_Data_Classes.Travel_Application_Data.Travel_Help_Desk_Add_Records;
import All_Travel_Module_Creation_Data_Classes.Travel_User_Details;
import BaseSetup.DriverSetup;
import CommonClasses.Booking_Details_Creation_and_Validation;

public class Travel_Help_Desk_Approval {

	static  DriverSetup ds = new DriverSetup();
	private static String test_File = System.getProperty("user.dir")+("\\Travel_Files\\Travel_Issues_Pictures\\Testing Upload Files\\Test Upload File.PNG");	
	static String FolderName="Travel_Help_Desk_Approval";

	@Test(priority = 1)
	public static void Travel_HelpDesk_User_Login() throws Exception {

		ds.ImpWait(4);

		String URL = Travel_Application_Data.get_Travel_Application_URL();
		String Help_Desk_Approver_Login_ID = Travel_Application_Data.get_Travel_Help_Desk_Approver_Login_ID();

		ds.getURL(URL);
		ds.idSendkeys("txtusename", Help_Desk_Approver_Login_ID);
		ds.idSendkeys("txtpassword", "ultimatixh4m5#");
		ds.idClick("btnlogin");
		
		Thread.sleep(3000);
		try {
			ds.acceptAlert();
			Thread.sleep(1000);
			ds.acceptAlert();
			Thread.sleep(1000);
		} catch (Exception e) {
		}
		
		Thread.sleep(1000);
		
		try {
			ds.idDropDownSelect("ctl00_ContentPlaceHolder1_left_Emp_Search", "Employee Code");
		} catch (Exception e) {			}


	}

	@Test(priority = 1, dependsOnMethods = "Travel_HelpDesk_User_Login")
	public static void Admin_Travel_HelpDesk_Navigate() throws Exception {

		ds.ImpWait(5);

		ds.xClick("//span[normalize-space()='Loan/Claim']");
		Thread.sleep(500);
		ds.xClick("//span[normalize-space()='Travel']");
		Thread.sleep(500);
		ds.xClick("//span[normalize-space()='Travel Approval - Help Desk']");


	}

	@Test(priority = 1, dependsOnMethods = "Admin_Travel_HelpDesk_Navigate")
	public static void Admin_Travel_HelpDesk_Application_Id_Finding() throws Exception {

		ds.ImpWait(5);

		boolean Travel_Help_Desk_Applicable = false;
		boolean pic =false;
		String Issues = "";

		double total_Travel_Booking_records = TravelBookingDetails.get_Total_Travel_Booking_Records();

		if(total_Travel_Booking_records>0) {
			Travel_Help_Desk_Applicable = true;
		}

		if(Travel_Help_Desk_Applicable == true) {
			String Travel_Application_ID = Travel_Application_Data.get_Travel_Application_ID();

			ds.xClick("//label[normalize-space()='Pending']");

			int Application_Code_Column = 0,
					Approval_Date_Column = 0,
					Employee_Code_Column = 0,
					Employee_Name_Column = 0,
					Branch_Column = 0,
					Manager_Column = 0,
					Status_Column= 0;
				//	Count_Column  = 0;

			int total_table_Headers = ds.xTotalRecords("//table[@id='tblrp']//tr[1]/td");
			for(int i=1; i<=total_table_Headers;i++) {
				String HeaderName= ds.XpGetText("//table[@id='tblrp']//tr[1]/td["+i+"]");

				if(HeaderName.contains("Application Code")) {	Application_Code_Column = i;	}

				else if(HeaderName.contains("Approval Date")) {	Approval_Date_Column = i;	}

				else if(HeaderName.contains("Employee Code")) {	Employee_Code_Column = i;	}

				else if(HeaderName.contains("Employee Name")) {	Employee_Name_Column = i;	}

				else if(HeaderName.contains("Branch") || HeaderName.contains("Base Location")) {	Branch_Column = i;	}

				else if(HeaderName.contains("Manager")) {	Manager_Column = i;	}

				//else if(HeaderName.contains("Count")) {	Count_Column = i;	}

				else if(HeaderName.contains("Status")) {	Status_Column = i;	}				
			}

			int total_table_Records = ds.xTotalRecords("//table[@id='tblrp']//tr")-1;
			
			
			// duplication validation
			
			List<String> DuplicateRecods = new ArrayList<String>();
			for(int i=1; i<=total_table_Records;i++) {
				String ApplicationID = ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td["+Application_Code_Column+"]/a");
				DuplicateRecods.add(ApplicationID);
			}
			HashSet<String> set = new HashSet<>(DuplicateRecods);

			if (set.size() < DuplicateRecods.size()) {
				System.err.println("There are duplicates in the Travel Records");	            
				ds.makeRed("x", "//table[@id='tblrp']//tr/td[2]"); 
				ds.TakeScreenshotOnImage("Duplicate Travel Records was Generating in Travel Help desk Approver Side","",FolderName);	            
			} else {
				System.out.println("There are No duplicates in the Travel Records in in Travel Help desk Approver Side");
			}
			

			for(int i=1; i<=total_table_Records;i++) {
				String ApplicationID = ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td["+Application_Code_Column+"]/a");

				if(ApplicationID.equalsIgnoreCase(Travel_Application_ID)) {

					ds.makeGreen("x", "//table[@id='tblrp']//tr["+i+"]/td["+Application_Code_Column+"]/a");

					String Actual_Approval_Date = ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td["+Approval_Date_Column+"]/a");
					String Actual_Employee_Code = ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td["+Employee_Code_Column+"]/a");
					String Actual_Employee_Name = ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td["+Employee_Name_Column+"]/a");
					String Actual_Branch = ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td["+Branch_Column+"]/a");
					String Actual_Manager = ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td["+Manager_Column+"]");
					//double Actual_Count =Double.valueOf(ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td["+Count_Column+"]").split("/")[1].trim());
					String Actual_Status = ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td["+Status_Column+"]");

					String Expected_Approval_Date = Travel_User_Details.get_Application_Creation_Date();
					String Expected_Employee_Code = Travel_User_Details.get_Applicant_User_ID();
					String Expected_Employee_Name = Travel_User_Details.get_Applicant_User_Name();
					String Expected_Branch = Travel_User_Details.get_Applicant_Branch_Name_();
					String Expected_Manager = Travel_User_Details.get_Applicant_Reporting_Manager();
				//	double Expected_Count = total_Travel_Booking_records;
					String Expected_Status = "Pending";

					String BaseXpath = "//table[@id='tblrp']//tr[";

					if(Actual_Approval_Date.contains(Expected_Approval_Date.replace("/0", "/"))) {
						ds.makeGreen("x", (BaseXpath +i+"]/td["+Approval_Date_Column+"]"));
					}else {
						Issues=Issues+"\n "+("Actual_Approval_Date : "+Actual_Approval_Date+" Expected_Approval_Date: "+Expected_Approval_Date);
						ds.makeRed("x", (BaseXpath +i+"]/td["+Approval_Date_Column+"]"));
						pic = true;
					}

					if(Actual_Employee_Code.equalsIgnoreCase(Expected_Employee_Code)) {
						ds.makeGreen("x", (BaseXpath +i+"]/td["+Employee_Code_Column+"]"));
					}else {
						Issues=Issues+"\n "+("Actual_Employee_Code : "+Actual_Employee_Code+" Expected_Employee_Code: "+Expected_Employee_Code);
						ds.makeRed("x", (BaseXpath +i+"]/td["+Employee_Code_Column+"]"));
						pic = true;
					}

					if(Actual_Employee_Name.contains(Expected_Employee_Name)||Expected_Employee_Name.contains(Actual_Employee_Name)) {
						ds.makeGreen("x", (BaseXpath +i+"]/td["+Employee_Name_Column+"]"));
					}else {
						Issues=Issues+"\n "+("Actual_Employee_Name : "+Actual_Employee_Name+" Expected_Employee_Name: "+Expected_Employee_Name);
						ds.makeRed("x", (BaseXpath +i+"]/td["+Employee_Name_Column+"]"));
						pic = true;
					}

					if(Actual_Branch.equalsIgnoreCase(Expected_Branch)) {
						ds.makeGreen("x", (BaseXpath +i+"]/td["+Branch_Column+"]"));
					}else {
						Issues=Issues+"\n "+("Actual_Branch : "+Actual_Branch+" Expected_Branch: "+Expected_Branch);
						ds.makeRed("x", (BaseXpath +i+"]/td["+Branch_Column+"]"));
						pic = true;
					}

					if(Actual_Manager.contains(Expected_Manager)||Expected_Manager.contains(Actual_Manager)) {
						ds.makeGreen("x", (BaseXpath +i+"]/td["+Manager_Column+"]"));
					}else {
						Issues=Issues+"\n "+("Actual_Manager : "+Actual_Manager+" Expected_Manager: "+Expected_Manager);
						ds.makeRed("x", (BaseXpath +i+"]/td["+Manager_Column+"]"));
						pic = true;
					}

//					if(Actual_Count==(Expected_Count)) {
//						ds.makeGreen("x", (BaseXpath +i+"]/td["+Count_Column+"]"));
//					}else {
//						Issues=Issues+"\n "+("Actual_Count : "+Actual_Count+" Expected_Count: "+Expected_Count);
//						ds.makeRed("x", (BaseXpath +i+"]/td["+Count_Column+"]"));
//						pic = true;
//					}

					if(Actual_Status.equalsIgnoreCase(Expected_Status)) {
						ds.makeGreen("x", (BaseXpath +i+"]/td["+Status_Column+"]"));
					}else {
						Issues=Issues+"\n "+("Actual_Status : "+Actual_Status+" Expected_Status: "+Expected_Status);
						ds.makeRed("x", (BaseXpath +i+"]/td["+Status_Column+"]"));
						pic = true;
					}

					if(pic==true) {
						ds.TakeScreenshotOnImage("Travel Help Desk Records showing wrong in records table ",Issues,FolderName);
					}

					Assert.assertTrue(true);

					ds.xClick(BaseXpath +i+"]/td["+Application_Code_Column+"]/a");
					break;

				}
			}
		}
	}

	@Test(priority = 1, dependsOnMethods = "Admin_Travel_HelpDesk_Application_Id_Finding")
	public static void Admin_Travel_HelpDesk_Applicant_Profile_Validation() throws Exception {
		ds.ImpWait(5);

		// User Profile Data at ApproverSide		
		String EmployeeNameID  = "ctl00_ContentPlaceHolder3_txtEmpName",
				ReportingMangerNameID  = "ctl00_ContentPlaceHolder3_ddlEmployeeSupervisor",
				BranchNameID  = "ctl00_ContentPlaceHolder3_ddlBranch",
				DesignationID  = "ctl00_ContentPlaceHolder3_ddlDesig",
				ApplicationDateID  = "ctl00_ContentPlaceHolder3_txt_AppDate",
				AadharCardNoID  = "ctl00_ContentPlaceHolder3_lblAadharCard",
				Mobile_noID  = "ctl00_ContentPlaceHolder3_lblMobile",
				PAN_NoID  = "ctl00_ContentPlaceHolder3_lblPanNo";

		String EmployeeName = ds.IDGetAttriVal(EmployeeNameID,"value"),
				ReportingMangerName = ds.idGetSelectedDropdownValue(ReportingMangerNameID),
				BranchName = ds.idGetSelectedDropdownValue(BranchNameID),
				Designation = ds.idGetSelectedDropdownValue(DesignationID),
				ApplicationDatee = ds.IDGetAttriVal(ApplicationDateID,"value"),
				ApplicationDate =ApplicationDatee.replace("/0", "/"),
				AadharCardNo = ds.idGetText(AadharCardNoID),
				Mobile_no = ds.idGetText(Mobile_noID),
				PAN_No = ds.idGetText(PAN_NoID);


		// Expected User Profile Data	 	
		String Exp_EmployeeName = Travel_User_Details.get_Applicant_User_Name(),
				Exp_ReportingMangerName = Travel_User_Details.get_Applicant_Reporting_Manager(),
				Exp_BranchName = Travel_User_Details.get_Applicant_Branch_Name_(),
				Exp_Designation = Travel_User_Details.get_Applicant_Designation(),
				Exp_AadharCardNo = Travel_User_Details.get_Applicant_Aadhar_Card_No(),
				Exp_Mobile_no = Travel_User_Details.get_Applicant_Mobile_Number(),
				Exp_PAN_No = Travel_User_Details.get_Applicant_Pan_Card_No();

		String Exp_ApplicationDate =Travel_User_Details.get_Application_Creation_Date();
		Exp_ApplicationDate=Exp_ApplicationDate.replace("/0", "/");

		////////User Data Comparison

		boolean pic =false;
		String Issues = "";

		// EmployeeName Validation
		if( (EmployeeName.contains(Exp_EmployeeName) && !EmployeeName.isEmpty()) || ( Exp_EmployeeName.startsWith("--") && EmployeeName.isEmpty()) ||EmployeeName.contains(Travel_User_Details.get_Applicant_User_ID())) {
			ds.makeGreen("id",EmployeeNameID );
		}else {
			pic=true;
			ds.makeRed("id",EmployeeNameID );
			Issues = Issues+"\n "+("Expected: "+Exp_EmployeeName+" Actual: "+EmployeeName);
		}

		// ReportingMangerName Validation
		if( (ReportingMangerName.contains(Exp_ReportingMangerName)||Exp_ReportingMangerName.contains(ReportingMangerName) && ! ReportingMangerName.isEmpty()) || ( Exp_ReportingMangerName.startsWith("--") && ReportingMangerName.isEmpty()) ) {
			ds.makeGreen("id",ReportingMangerNameID );
		}else {
			pic=true;
			ds.makeRed("id",ReportingMangerNameID );
			Issues = Issues+"\n "+("Expected: "+Exp_ReportingMangerName+" Actual: "+ReportingMangerName);
		}

		// BranchName Validation
		if( (BranchName.equalsIgnoreCase(Exp_BranchName)&& !BranchName .isEmpty()) || ( Exp_BranchName.startsWith("--") && BranchName .isEmpty()) ) {
			ds.makeGreen("id",BranchNameID);
		}else {
			pic=true;
			ds.makeRed("id",BranchNameID );
			Issues = Issues+"\n "+("Expected: "+Exp_BranchName+" Actual: "+BranchName);
		}

		// Designation Validation
		if( (Designation.equalsIgnoreCase(Exp_Designation)&& ! Designation.isEmpty()) || ( Exp_Designation.startsWith("--") && Designation.isEmpty()) ) {
			ds.makeGreen("id",DesignationID );
		}else {
			pic=true;
			ds.makeRed("id",DesignationID);
			Issues = Issues+"\n "+("Expected: "+Exp_Designation+" Actual: "+Designation);
		}

		// SubVerticalName Validation
		if( (AadharCardNo.equalsIgnoreCase(Exp_AadharCardNo)&& ! AadharCardNo.isEmpty()) || ( Exp_AadharCardNo.startsWith("--") && AadharCardNo.isEmpty()) ||( Exp_AadharCardNo.isEmpty() && AadharCardNo.isEmpty())) {
			ds.makeGreen("id",AadharCardNoID );
		}else {
			pic=true;
			ds.makeRed("id",AadharCardNoID);
			Issues = Issues+"\n "+("Expected: "+Exp_AadharCardNo+" Actual: "+AadharCardNo);
		}

		// Mobile Validation
		if( (Mobile_no.equalsIgnoreCase(Exp_Mobile_no)&& ! Mobile_no.isEmpty()) || ( Exp_Mobile_no.startsWith("--") && Mobile_no.isEmpty()) || (Mobile_no.isEmpty() && Exp_Mobile_no.isEmpty())) {
			ds.makeGreen("id",Mobile_noID);
		}else {
			pic=true;
			ds.makeRed("id",Mobile_noID);
			Issues = Issues+"\n "+("Expected: "+Exp_Mobile_no+" Actual: "+Mobile_no);
		}

		// SubBranch Validation
		if( (PAN_No.equalsIgnoreCase(Exp_PAN_No)&& ! PAN_No.isEmpty()) ||(Exp_PAN_No.startsWith("--") && PAN_No.isEmpty()) ) {
			ds.makeGreen("id",PAN_NoID);
		}else {
			pic=true;
			ds.makeRed("id",PAN_NoID);
			Issues = Issues+"\n "+("Expected: "+Exp_PAN_No+" Actual: "+PAN_No);
		}

		// ApplicationDate Validation
		if (ApplicationDate.equalsIgnoreCase(Exp_ApplicationDate)) {
			ds.makeGreen("id",ApplicationDateID);
		}else {
			pic=true;
			ds.makeRed("id",ApplicationDateID);
			Issues = Issues+"\n "+("Expected: "+Exp_ApplicationDate+" Actual: "+ApplicationDate);
		}

		if(pic==true) {
			ds.TakeScreenshotOnImage("User Profile data in Admin travel Help Desk side was not matching with Actual data ",Issues, FolderName);
		}



	}

	@Test(priority = 1, dependsOnMethods = "Admin_Travel_HelpDesk_Application_Id_Finding")
	public static void Admin_Travel_HelpDesk_Details_Validation() throws Exception {
		ds.ImpWait(5);
		
		ds.xClick("//td[contains(text(),'Travel Details')]"); // click on the tab
		
		String BaseXpath = "(//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail'])[1]";
		
		Booking_Details_Creation_and_Validation.Travel_Records_Details_Validation(BaseXpath,FolderName);
	}


	@Test(priority = 2, dependsOnMethods = "Admin_Travel_HelpDesk_Application_Id_Finding")
	public static void Admin_Travel_HelpDesk_Booking_Details_Validation() throws Exception {
		ds.ImpWait(5);		
		ds.xClick("//td[normalize-space()='Other Detail']"); // click on the tab

		
			String BaseXpath="//table[@id='ctl00_ContentPlaceHolder3_Grv_Other']";
			Booking_Details_Creation_and_Validation.Travel_Booking_Details_Validation(BaseXpath, FolderName);

	
	}

	@Test(priority = 3, dependsOnMethods = "Admin_Travel_HelpDesk_Application_Id_Finding")
	public static void Admin_Travel_HelpDesk_Booking_Details_Adding() throws Exception {
		ds.ImpWait(4);
		ds.xClick("//td[normalize-space()='Upload Document Here']"); // click on the tab
		int TotalBookingRecords =Travel_Help_Desk_Add_Records.get_Total_Travel_Booking_Records();

		if(TotalBookingRecords>0) {
			String BaseXpath = "//table[@id='ctl00_ContentPlaceHolder3_grv_Docs']";
			int totalHeaders = ds.xTotalRecords(BaseXpath+"//th");
			
			int Upload_File_Column_No = 0;
			boolean Upload_File_Column_Visible = false;
			
			int Description_Column_No = 0;
			boolean Description_Column_Visible = false;
			
			int Add_Column_No = 0;
			boolean Add_Column_Visible = false;
			
			for(int i=1;i<=totalHeaders;i++) {
				String HeaderName = ds.XpGetText(BaseXpath+"//th["+i+"]");
				boolean HeaderVisible = ds.xDisplayed(BaseXpath+"//th["+i+"]");
				
				if(HeaderName.equalsIgnoreCase("Upload File")) {
					Upload_File_Column_No = i;
					Upload_File_Column_Visible = HeaderVisible;
				}
				if(HeaderName.equalsIgnoreCase("Description")) {
					Description_Column_No = i;
					Description_Column_Visible = HeaderVisible;
				}
				if(HeaderName.equalsIgnoreCase("Add")) {
					Add_Column_No = i;
					Add_Column_Visible = HeaderVisible;
				}
			}

			for(int i=1;i<=TotalBookingRecords;i++) {
				boolean FileAvailablility = Travel_Help_Desk_Add_Records.get_Travel_Help_desk_Upload_File(i);
				String Description = Travel_Help_Desk_Add_Records.get_Travel_Help_desk_File_Description(i);
				if(FileAvailablility==true) {
					if(Upload_File_Column_Visible) {
						ds.xSendFile(BaseXpath+"//tr["+(i+1)+"]/td["+Upload_File_Column_No+"]//input", test_File);
					}
					if(Description_Column_Visible) {
						ds.xSendkeys(BaseXpath+"//tr["+(i+1)+"]/td["+Description_Column_No+"]//input", Description);
					}
					if(Add_Column_Visible) {
						ds.xClick(BaseXpath+"//tr["+(i+1)+"]/td["+Add_Column_No+"]//a");
					}
				}
			}
		}

	}

	@Test(priority = 4, dependsOnMethods = "Admin_Travel_HelpDesk_Application_Id_Finding")
	public static void Admin_Travel_HelpDesk_Approval() throws Exception {
		ds.ImpWait(5);


		// Application Approval
		String Approval = Travel_Application_Data.get_Travel_Help_Desk_Approval();
		if(Approval.equalsIgnoreCase("Approve")) {
			ds.xClick("//label[normalize-space()='Approve']");
			ds.idSendkeys("ctl00_ContentPlaceHolder3_txt_Approval_Comments", "Approved From Automation");
		}else{
			ds.xClick("//label[normalize-space()='Reject']");
			ds.idSendkeys("ctl00_ContentPlaceHolder3_txt_Approval_Comments", "Rejected From Automation");
		}

		ds.idClick("ctl00_ContentPlaceHolder3_btn_Add");

		// Approval validation
		String approvalMessage = ds.XpGetText("//h2[@id='swal2-title']");
		if(approvalMessage.contains("Successfully")) {
			ds.xClick("//button[normalize-space()='OK']");
		}		

		if(Approval.equalsIgnoreCase("Approve")) {
			ds.xClick("//label[normalize-space()='Approved']");
		}else{
			ds.xClick("//label[normalize-space()='Rejected']");
		}

		// Validating the application as per approval in table
		int Application_Code_Column = 0;
		int Approval_Date_Column = 0;
		int Employee_Code_Column = 0;
		int Employee_Name_Column = 0;
		int Branch_Column = 0;
		int Manager_Column = 0;
		int Status_Column = 0;

		boolean pic =false; 

		int total_table_Headers = ds.xTotalRecords("//table[@id='tblrp']//tr[1]/td");
		for(int i=1; i<=total_table_Headers;i++) {
			String HeaderName= ds.XpGetText("//table[@id='tblrp']//tr[1]/td["+i+"]");

			if(HeaderName.contains("Application Code")) {	Application_Code_Column = i;	}

			else if(HeaderName.contains("Approval Date")) {	Approval_Date_Column = i;	}

			else if(HeaderName.contains("Employee Code")) {	Employee_Code_Column = i;	}

			else if(HeaderName.contains("Employee Name")) {	Employee_Name_Column = i;	}

			else if(HeaderName.contains("Branch") || HeaderName.contains("Base Location")) {	Branch_Column = i;	}

			else if(HeaderName.contains("Manager")) {	Manager_Column = i;	}

			else if(HeaderName.contains("Status")) {	Status_Column = i;	}	
		}

		String Travel_Application_ID = Travel_Application_Data.get_Travel_Application_ID();
		int total_table_Records = ds.xTotalRecords("//table[@id='tblrp']//tr");

		for(int i=2; i<total_table_Records;i++) {
			String ApplicationID = ds.XpGetText("//table[@id='tblrp']//tr["+(i)+"]/td["+Application_Code_Column+"]/a");			
			if(ApplicationID.equalsIgnoreCase(Travel_Application_ID)) {

				String Issues = "";

				ds.makeGreen("x", "//table[@id='tblrp']//tr["+(i)+"]/td["+Application_Code_Column+"]/a");

				String Actual_Approval_Date = ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td["+Approval_Date_Column+"]/a");
				Actual_Approval_Date =Actual_Approval_Date.replace("/0", "/");
				String Actual_Employee_Code = ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td["+Employee_Code_Column+"]/a");
				String Actual_Employee_Name = ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td["+Employee_Name_Column+"]/a");
				String Actual_Branch = ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td["+Branch_Column+"]/a");
				String Actual_Manager = ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td["+Manager_Column+"]");
				String Actual_Status = ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td["+Status_Column+"]");

				String Expected_Approval_Date = Travel_User_Details.get_Application_Creation_Date();
				Expected_Approval_Date=Expected_Approval_Date.replace("/0", "/");
				String Expected_Employee_Code = Travel_User_Details.get_Applicant_User_ID();
				String Expected_Employee_Name = Travel_User_Details.get_Applicant_User_Name();
				String Expected_Branch = Travel_User_Details.get_Applicant_Branch_Name_();
				String Expected_Manager = Travel_User_Details.get_Applicant_Reporting_Manager();
				String Expected_Status = "Approve";

				if(Actual_Approval_Date.contains(Expected_Approval_Date)) {
					ds.makeGreen("x", ("//table[@id='tblrp']//tr["+i+"]/td["+Approval_Date_Column+"]"));
				}else {
					Issues = Issues+"\n "+("Actual_Approval_Date : "+Actual_Approval_Date+" Expected_Approval_Date: "+Expected_Approval_Date);
					ds.makeRed("x", ("//table[@id='tblrp']//tr["+i+"]/td["+Approval_Date_Column+"]"));
					pic = true;
				}

				if(Actual_Employee_Code.equalsIgnoreCase(Expected_Employee_Code)) {
					ds.makeGreen("x", ("//table[@id='tblrp']//tr["+i+"]/td["+Employee_Code_Column+"]"));
				}else {
					Issues = Issues+"\n "+("Actual_Employee_Code : "+Actual_Employee_Code+" Expected_Employee_Code: "+Expected_Employee_Code);
					ds.makeRed("x", ("//table[@id='tblrp']//tr["+i+"]/td["+Employee_Code_Column+"]"));
					pic = true;
				}

				if(Actual_Employee_Name.equalsIgnoreCase(Expected_Employee_Name)) {
					ds.makeGreen("x", ("//table[@id='tblrp']//tr["+i+"]/td["+Employee_Name_Column+"]"));
				}else {
					ds.makeRed("x", ("//table[@id='tblrp']//tr["+i+"]/td["+Employee_Name_Column+"]"));
					Issues = Issues+"\n "+("Actual_Employee_Code : "+Actual_Employee_Name+" Expected_Employee_Name: "+Expected_Employee_Name);
					pic = true;
				}

				if(Actual_Branch.equalsIgnoreCase(Expected_Branch)) {
					ds.makeGreen("x", ("//table[@id='tblrp']//tr["+i+"]/td["+Branch_Column+"]"));
				}else {
					Issues = Issues+"\n "+("Actual_Branch : "+Actual_Branch+" Expected_Branch: "+Expected_Branch);
					ds.makeRed("x", ("//table[@id='tblrp']//tr["+i+"]/td["+Branch_Column+"]"));
					pic = true;
				}

				if(Actual_Manager.contains(Expected_Manager) ||Expected_Manager.contains(Actual_Manager) ) {
					ds.makeGreen("x", ("//table[@id='tblrp']//tr["+i+"]/td["+Manager_Column+"]"));
				}else {
					Issues = Issues+"\n "+("Actual_Manager : "+Actual_Manager+" Expected_Manager: "+Expected_Manager);
					ds.makeRed("x", ("//table[@id='tblrp']//tr["+i+"]/td["+Manager_Column+"]"));
					pic = true;
				}

				

				if(Actual_Status.equalsIgnoreCase(Expected_Status)) {
					ds.makeGreen("x", ("//table[@id='tblrp']//tr["+i+"]/td["+Status_Column+"]"));
				}else {
					Issues = Issues+"\n "+("Actual_Status : "+Actual_Status+" Expected_Status: "+Expected_Status);
					ds.makeRed("x", ("//table[@id='tblrp']//tr["+i+"]/td["+Status_Column+"]"));
					pic = true;
				}


				if(pic==true) {
					ds.TakeScreenshotOnImage("In Travel Help Desk showing wrong Details in records table ",Issues,FolderName);
				}

				Assert.assertTrue(true);
				break;
			}
		}

	}

	//@Test(priority = 5, dependsOnMethods = "Admin_Travel_HelpDesk_Application_Id_Finding")
	public static void Admin_Travel_HelpDesk_Logout() {
		ds.ImpWait(5);

		ds.AdminLogOut();	
	}



}
