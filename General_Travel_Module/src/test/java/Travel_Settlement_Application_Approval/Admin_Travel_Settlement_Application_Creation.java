package Travel_Settlement_Application_Approval;

import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import All_Travel_Module_Creation_Data_Classes.Travel_Application_Data;
import All_Travel_Module_Creation_Data_Classes.Travel_Application_Data.TravelAgendaDetails;
import All_Travel_Module_Creation_Data_Classes.Travel_Application_Data.TravelApplicationDetails;
import All_Travel_Module_Creation_Data_Classes.Travel_Application_Data.TravelBookingDetails;
import All_Travel_Module_Creation_Data_Classes.Travel_Settlement_Application_Data;
import All_Travel_Module_Creation_Data_Classes.Travel_Settlement_Application_Data.Settlement_Agenda_Details;
import All_Travel_Module_Creation_Data_Classes.Travel_Settlement_Application_Data.Write_Travel_Settlement_Details;
import All_Travel_Module_Creation_Data_Classes.Travel_User_Details;
import BaseSetup.DriverSetup;
import CommonClasses.Booking_Details_Creation_and_Validation;

public class Admin_Travel_Settlement_Application_Creation {
	
	
	public static String UploadImageFile = System.getProperty("user.dir")+ ("\\Travel_Files\\Travel_Issues_Pictures\\Testing Upload Files\\Test Upload File.png");

	static String FolderName = "Admin_Travel_Settlement_Application";
	static DriverSetup ds = new DriverSetup();
	static List<Double> Limit_Amounts = new ArrayList<Double>();



	@Test(priority = 1)
	public static void Admin_User_Login() throws Exception {
		ds.ImpWait(4);

		String URL = Travel_Application_Data.get_Travel_Application_URL();
		String AdminLoginID = Travel_Application_Data.get_Travel_Admin_LoginID();

		ds.getURL(URL);
		ds.idSendkeys("txtusename", AdminLoginID);
		ds.idSendkeys("txtpassword", "ultimatixh4m5#");
		ds.idClick("btnlogin");

		ds.idDropDownSelect("ctl00_ContentPlaceHolder1_left_Emp_Search", "Employee Code");

		try {
			Thread.sleep(500);
			ds.xClick("//span[normalize-space()='Loan/Claim']");
			Thread.sleep(500);
			ds.xClick("//span[normalize-space()='Travel']");
			Thread.sleep(500);
			ds.xClick("//span[normalize-space()='Travel Settlement Application']");
			Thread.sleep(500);
			ds.xClick("//label[normalize-space()='Travel List']");

		} catch (Exception e) {
			ds.PageRefresh();
			Thread.sleep(500);
			ds.xClick("//span[normalize-space()='Loan/Claim']");
			Thread.sleep(500);
			ds.xClick("//span[normalize-space()='Travel']");
			Thread.sleep(500);
			ds.xClick("//span[normalize-space()='Travel Reimbursement Application']");
			Thread.sleep(500);
			ds.xClick("//label[normalize-space()='Travel List']");
		}



	}

	@Test(priority = 1, dependsOnMethods = "Admin_User_Login")
	public static void Admin_Travel_Settlement_Applicant_Profile_Data_Validation() throws Exception {
		ds.ImpWait(5);
		String Issues = "";

		String Travel_ApplicationID = Travel_Application_Data.get_Travel_Application_ID();

		int total_pending_Travel_List = ds.xTotalRecords("//table[@id='tblrp']/tbody/tr")-1;
		for (int i = 1; i <= total_pending_Travel_List; i++) {
			String T_Application_No = ds.XpGetText("//table[@id='tblrp']/tbody/tr[" + (i+1) + "]/td[2]/a");
			if (T_Application_No.equalsIgnoreCase(Travel_ApplicationID)) {
				ds.xClick("//table[@id='tblrp']/tbody/tr[" + (i+1) + "]/td[2]/a");
				break;
			}
		}

		ds.ImpWait(4);

		// User Profile Data at ApproverSide
		String EmployeeNameID ="ctl00_ContentPlaceHolder3_Txt_Emp_Name",BandID ="ctl00_ContentPlaceHolder3_lblbandname",BranchNameID ="ctl00_ContentPlaceHolder3_lbl_branch",
				DesignationID ="ctl00_ContentPlaceHolder3_lbl_desig",DepartmentID ="ctl00_ContentPlaceHolder3_Label3",GradeID ="ctl00_ContentPlaceHolder3_Label4",
				EmpTypeID ="ctl00_ContentPlaceHolder3_lblTypeName",BussSegmentID ="ctl00_ContentPlaceHolder3_lblSegmentName",VerticalNameID ="ctl00_ContentPlaceHolder3_lblVerticalName",
				SubVerticalNameID ="ctl00_ContentPlaceHolder3_lblSubVerticalName",CategoryID ="ctl00_ContentPlaceHolder3_lblCatName",SubBranchID ="ctl00_ContentPlaceHolder3_lblSubBranchName",
				TravelApprovalDateID = "ctl00_ContentPlaceHolder3_txtdate";

		// User Profile Data at ApproverSide
		String EmployeeName = ds.idGetText(EmployeeNameID),Band = ds.idGetText(BandID),BranchName = ds.idGetText(BranchNameID),Designation = ds.idGetText(DesignationID),
				Department = ds.idGetText(DepartmentID),Grade = ds.idGetText(GradeID),EmpType = ds.idGetText(EmpTypeID),BussSegment = ds.idGetText(BussSegmentID),
				VerticalName = ds.idGetText(VerticalNameID),SubVerticalName = ds.idGetText(SubVerticalNameID),Category = ds.idGetText(CategoryID),SubBranch = ds.idGetText(SubBranchID),
				TravelApprovalDate = ds.IDGetAttriVal(TravelApprovalDateID,"value");

		// Expected User Profile Data
		String Exp_EmployeeName = Travel_User_Details.get_Applicant_Reporting_Manager(),Exp_Band = Travel_User_Details.get_Applicant_Band(),Exp_BranchName = Travel_User_Details.get_Applicant_Branch_Name_(),
				Exp_Designation = Travel_User_Details.get_Applicant_Designation(),Exp_Department = Travel_User_Details.get_Applicant_Department(),Exp_Grade = Travel_User_Details.get_Applicant_Grade(),
				Exp_EmpType = Travel_User_Details.get_Applicant_Employment_Type(),Exp_Category = Travel_User_Details.get_Applicant_Category(),Exp_SubBranch = Travel_User_Details.get_Applicant_Sub_Branch(),
				Exp_BussSegment = Travel_User_Details.get_Applicant_Bussiness_Segment(),Exp_VerticalName = Travel_User_Details.get_Applicant_Vertical_Name(),
				Exp_SubVerticalName = Travel_User_Details.get_Applicant_Sub_Vertical_Name(),Exp_ApprovalDate = Travel_User_Details.get_Application_Creation_Date();

		//////// User Data Comparison

		boolean pic = false;

		// EmployeeName Validation
		if ((EmployeeName.contains(Exp_EmployeeName) && !EmployeeName.isEmpty())
				|| (Exp_EmployeeName.startsWith("--") && EmployeeName.isEmpty())) {
			ds.makeGreen("id", EmployeeNameID);
		} else {
			pic = true;
			ds.makeRed("id", EmployeeNameID);
			Issues += "\n Exp_EmployeeName: " + Exp_EmployeeName + " Actual EmployeeName: " + EmployeeName;
		}

		// Band Validation
		if ((Band.equalsIgnoreCase(Exp_Band) && !Band.isEmpty()) || (Exp_Band.startsWith("--") && Band.isEmpty())) {
			ds.makeGreen("id", BandID);
		} else {
			pic = true;
			ds.makeRed("id", BandID);
			Issues += "\n Expected Band: " + Exp_Band + " Actual Band: " + Band;
		}

		// BranchName Validation
		if ((BranchName.equalsIgnoreCase(Exp_BranchName) && !BranchName.isEmpty())
				|| (Exp_BranchName.startsWith("--") && BranchName.isEmpty())) {
			ds.makeGreen("id", BranchNameID);
		} else {
			pic = true;
			ds.makeRed("id", BranchNameID);
			Issues += "\n Exp_BranchName: " + Exp_BranchName + " Actual BranchName: " + BranchName;
		}

		// Designation Validation
		if ((Designation.equalsIgnoreCase(Exp_Designation) && !Designation.isEmpty())
				|| (Exp_Designation.startsWith("--") && Designation.isEmpty())) {
			ds.makeGreen("id", DesignationID);
		} else {
			pic = true;
			ds.makeRed("id", DesignationID);
			Issues += "\n Exp_Designation: " + Exp_Designation + " Actual Designation: " + Designation;
		}

		// Department Validation
		if ((Department.equalsIgnoreCase(Exp_Department) && !Department.isEmpty())
				|| (Exp_Department.startsWith("--") && Department.isEmpty())) {
			ds.makeGreen("id", DepartmentID);
		} else {
			pic = true;
			ds.makeRed("id", DepartmentID);
			Issues += "\n Exp_Department: " + Exp_Department + " Actual Department: " + Department;
		}

		// Grade Validation
		if ((Grade.equalsIgnoreCase(Exp_Grade) && !Grade.isEmpty())
				|| (Exp_Grade.startsWith("--") && Grade.isEmpty())) {
			ds.makeGreen("id", GradeID);
		} else {
			pic = true;
			ds.makeRed("id", GradeID);
			Issues += "\n Exp_Grade: " + Exp_Grade + " Actual Grade: " + Grade;
		}

		// EmpType Validation
		if ((EmpType.equalsIgnoreCase(Exp_EmpType) && !EmpType.isEmpty())
				|| (Exp_EmpType.startsWith("--") && EmpType.isEmpty())) {
			ds.makeGreen("id", EmpTypeID);
		} else {
			pic = true;
			ds.makeRed("id", EmpTypeID);
			Issues += "\n Expected Type: " + Exp_EmpType + " Actual Type: " + EmpType;
		}

		// BussSegment Validation
		if ((BussSegment.equalsIgnoreCase(Exp_BussSegment) && !BussSegment.isEmpty())
				|| (Exp_BussSegment.startsWith("--") && BussSegment.isEmpty())) {
			ds.makeGreen("id", BussSegmentID);
		} else {
			pic = true;
			ds.makeRed("id", BussSegmentID);
			Issues += "\n Expected BussSegment: " + Exp_BussSegment + " Actual BussSegment: " + BussSegment;
		}

		// VerticalName Validation
		if ((VerticalName.equalsIgnoreCase(Exp_VerticalName) && !VerticalName.isEmpty())
				|| (Exp_VerticalName.startsWith("--") && VerticalName.isEmpty())) {
			ds.makeGreen("id", VerticalNameID);
		} else {
			pic = true;
			ds.makeRed("id", VerticalNameID);
			Issues += "\n Expected VerticalName: " + Exp_VerticalName + " Actual VerticalName: " + VerticalName;
		}

		// SubVerticalName Validation
		if ((SubVerticalName.equalsIgnoreCase(Exp_SubVerticalName) && !SubVerticalName.isEmpty())
				|| (Exp_SubVerticalName.startsWith("--") && SubVerticalName.isEmpty())) {
			ds.makeGreen("id", SubVerticalNameID);
		} else {
			pic = true;
			ds.makeRed("id", SubVerticalNameID);
			Issues += "\n Expected SubVerticalName: " + Exp_SubVerticalName + " Actual SubVerticalName: " + SubVerticalName;
		}

		// Category Validation
		if ((Category.equalsIgnoreCase(Exp_Category) && !Category.isEmpty())
				|| (Exp_Category.startsWith("--") && Category.isEmpty())) {
			ds.makeGreen("id", CategoryID);
		} else {
			pic = true;
			ds.makeRed("id", CategoryID);
			Issues += "\n Expected Category: " + Exp_Category + " Actual Category: " + Category;
		}

		// SubBranch Validation
		if ((SubBranch.equalsIgnoreCase(Exp_SubBranch) && !SubBranch.isEmpty())
				|| (Exp_SubBranch.startsWith("--") && SubBranch.isEmpty())) {
			ds.makeGreen("id", SubBranchID);
		} else {
			pic = true;
			ds.makeRed("id", SubBranchID);
			Issues += "\n Expected SubBranch: " + Exp_SubBranch + " Actual SubBranch: " + SubBranch;
		}

		// TravelApprovalDate Validation
		if (TravelApprovalDate.equalsIgnoreCase(Exp_ApprovalDate)) {
			ds.makeGreen("id", TravelApprovalDateID);
		} else {
			pic = true;
			ds.makeRed("id", TravelApprovalDateID);
			Issues += "\n Expected TravelApprovalDate: " + Exp_ApprovalDate + " Actual TravelApprovalDate: " + TravelApprovalDate;
		}

		if (pic == true) {
			ds.TakeScreenshotOnImage("User Profile data in travel Settlement applicant side was showing Wrong ", Issues,
					FolderName);
		}

	}

	//@Test(priority = 2, dependsOnMethods = "Admin_User_Login", enabled = true)
	public static void Admin_Travel_Settlement_Applicant_Expense_Details_Adding() throws Exception {
		ds.ImpWait(5);

		double Expected_Travel_Advance_Amount = Travel_Settlement_Application_Data.get_Approved_Travel_Advance_Expense_Amount();
		double Actual_Travel_Advance_Amount = Double.valueOf(ds.IDGetAttriVal("ctl00_ContentPlaceHolder3_Txt_Advance", "value"));

		if (Expected_Travel_Advance_Amount == Actual_Travel_Advance_Amount) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Txt_Advance");
		} else {
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_Txt_Advance");
			ds.TakeScreenshotOnImage("Travel Adcance Amount showing Wrong in Settlement Application",
					"Expected_Travel_Advance_Amount: " + Expected_Travel_Advance_Amount
					+ ", Actual_Travel_Advance_Amount: " + Actual_Travel_Advance_Amount,
					FolderName);
		}
		
		String ExpenseDetailsTableXpath = "//table[@id='ctl00_ContentPlaceHolder3_gridSettlement']";
		Travel_Settlement_Details_Adding.Travel_Settlement_Applicant_Expense_Details_Adding(ExpenseDetailsTableXpath,FolderName);
		
		
	}

	@Test(priority = 3, dependsOnMethods = "Admin_User_Login", enabled = true)
	public static void Admin_Travel_Settlement_Applicant_Travel_Details_Validation() throws Exception {	
		ds.ImpWait(5);

		String BaseXpath = "(//table[@id='tblrp'])[1]";
		
		Booking_Details_Creation_and_Validation.Travel_Records_Details_Validation(BaseXpath, FolderName);

	}

	//@Test(priority = 4, dependsOnMethods = "Admin_User_Login", enabled = true)
	public static void Admin_Travel_Settlement_Applicant_Travel_Booking_Details_Validation() throws Exception {
		ds.ImpWait(5);
		ds.xClick("//td[contains(text(),'Other Details')]");

		String BaseXpath = "//div[@id='ctl00_ContentPlaceHolder3_Travel_Othr_Details']//table[@id='tblrp']";

		Booking_Details_Creation_and_Validation.Travel_Booking_Details_Validation(BaseXpath, FolderName);
	}

	//@Test(priority = 5, dependsOnMethods = "Admin_User_Login")
	public static void Admin_Travel_Settlement_Applicant_Agenda_Details_Validation() throws Exception {
		ds.ImpWait(5);
		boolean Pic = false;

		ds.xClick("//td[normalize-space()='Agenda Details']");

		{
			String Actual_Agenda_1 = ds.idGetText("ctl00_ContentPlaceHolder3_txt_Tour_Agenda");
			String Actual_Agenda_2 = ds.idGetText("ctl00_ContentPlaceHolder3_Txt_bus_app");
			String Actual_Agenda_3 = ds.idGetText("ctl00_ContentPlaceHolder3_txt_KRA");

			String Expected_Agenda_1 = TravelAgendaDetails.get_Tour_Agenda_Planned();
			String Expected_Agenda_2 = TravelAgendaDetails.get_Business_Appointment_Agenda_Planned();
			String Expected_Agenda_3 = TravelAgendaDetails.get_Tour_Appointment_Agenda_Planned();

			if (Actual_Agenda_1.equalsIgnoreCase(Expected_Agenda_1)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder3_txt_Tour_Agenda");
			} else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder3_txt_Tour_Agenda");
				Pic = true;
			}

			if (Actual_Agenda_2.equalsIgnoreCase(Expected_Agenda_2)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Txt_bus_app");
			} else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder3_Txt_bus_app");
				Pic = true;
			}

			if (Actual_Agenda_3.equalsIgnoreCase(Expected_Agenda_3)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder3_txt_KRA");
			} else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder3_txt_KRA");
				Pic = true;
			}

			if (Pic == true) {
				ds.TakeScreenshotOnImage("In settlement application side Planned Agenda Details was showing wrong ", "",
						FolderName);
			}

		}

		String Tour_Agenda_Actual = Settlement_Agenda_Details.get_Tour_Agenda_Actual();
		String Business_Appointment_Actual = Settlement_Agenda_Details.get_Business_Appointment_Actual();
		String Tour_Appointment_Actual = Settlement_Agenda_Details.get_Tour_Appointment_Actual();

		ds.idSendkeys("ctl00_ContentPlaceHolder3_Txt_tour_Actual", Tour_Agenda_Actual);
		ds.idSendkeys("ctl00_ContentPlaceHolder3_Txt_bus_Actual", Business_Appointment_Actual);
		ds.idSendkeys("ctl00_ContentPlaceHolder3_Txt_AA_Actual", Tour_Appointment_Actual);

	}

	//@Test(priority = 6, dependsOnMethods = "Admin_Travel_Settlement_Applicant_Expense_Details_Adding")
	public static void Admin_Travel_Settlement_Applicant_Application_Submittion() throws Exception {
		ds.ImpWait(5);
		String Issues = "";

		Thread.sleep(1000);
		//Draft Check
		
		 
		

		// * Draft in admin side not avaialble
		/*	
		 {
		 
		  String Travel_ApplicationID = Travel_Settlement_Application_Data.get_Travel_Application_ID();
		 ds.idClick("ctl00_ContentPlaceHolder3_btn_Draft");
			try {

				ds.idClick("ctl00_ContentPlaceHolder3_btn_Draft");
			} catch (Exception e) {
				Thread.sleep(1000);
				ds.idClick("ctl00_ContentPlaceHolder3_btn_Draft");
			}


			ds.XpWaitClicable(10, "//label[normalize-space()='Travel List']");
			ds.xClick("//label[normalize-space()='Travel List']");

			int total_pending_Travel_List = ds.xTotalRecords("//table[@id='tblrp']/tbody/tr");
			for (int i = 1; i <= total_pending_Travel_List; i++) {
				String T_Application_No = ds.XpGetText("//table[@id='tblrp']/tbody/tr[" + i + "]/td[2]/a");
				if (T_Application_No.equalsIgnoreCase(Travel_ApplicationID)) {

					String drafted = ds.XpGetText("//table[@id='tblrp']/tbody/tr["+i+"]/td[9]");
					if(drafted.contains("Drafted")) {
						ds.makeGreen("x", "//table[@id='tblrp']/tbody/tr["+i+"]/td[9]");
					}else {
						ds.makeRed("x", "//table[@id='tblrp']/tbody/tr["+i+"]/td[9]");
					}

					ds.xClick("//table[@id='tblrp']/tbody/tr[" + i + "]/td[2]/a");
					break;
				}
			}
		}
		
		*/


		// validation of Expense amounts
		ds.idWaitVisible(5, "ctl00_ContentPlaceHolder3_Txt_Expense");
		
		double ActualExpenseIncurred =Double.valueOf(ds.IDGetAttriVal("ctl00_ContentPlaceHolder3_Txt_Expense", "value"));
		
		String actualBalanceAmount =(ds.IDGetAttriVal("ctl00_ContentPlaceHolder3_Txt_Credit_Amount", "value").replace(".00", ""));
		String actualAdvanceAmount =(ds.IDGetAttriVal("ctl00_ContentPlaceHolder3_Txt_Advance", "value").replace(".00", ""));
													   				   
		double ExpectedAdvanceAmount =Travel_Settlement_Application_Data.get_Approved_Travel_Advance_Expense_Amount();
		double SelfPaidAmount = Travel_Settlement_Application_Data.get_Settlement_Total_Self_Paid_Amount();
		double CompanyPaidAmount = Travel_Settlement_Application_Data.get_Settlement_Company_Paid_Amount();
		double ExpectedExpenseIncurred =SelfPaidAmount+CompanyPaidAmount;
		double ExpectedBalanceAmount = ExpectedAdvanceAmount - SelfPaidAmount;

 
		int ActualBalanceAmount =0;
		int ActualAdvanceAmount =0;
		if(actualBalanceAmount.contains(",")) {
			ActualBalanceAmount= Integer.valueOf(actualBalanceAmount.replace(",", ""));
		}else {
			ActualBalanceAmount= Integer.valueOf(actualBalanceAmount);
		}

		if(actualAdvanceAmount.contains(",")) {
			ActualAdvanceAmount= Integer.valueOf(actualAdvanceAmount.replace(",", ""));
		}else {
			ActualAdvanceAmount= Integer.valueOf(actualAdvanceAmount);
		}

		

		// Validation

		boolean pic = false;

		if(ActualAdvanceAmount == ExpectedAdvanceAmount) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Txt_Advance");
		}else {
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_Txt_Advance");
			pic = true;
			Issues = Issues+"\n "+("ActualAdvanceAmount: "+ActualAdvanceAmount+", ExpectedAdvanceAmount: "+ExpectedAdvanceAmount);
		}

		if(ActualExpenseIncurred == ExpectedExpenseIncurred) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Txt_Expense");
		}else {
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_Txt_Expense");
			pic = true;
			Issues = Issues+"\n "+("ActualExpenseIncurred: "+ActualExpenseIncurred+", ExpectedExpenseIncurred: "+ExpectedExpenseIncurred);
		}

		if(ActualBalanceAmount == ExpectedBalanceAmount) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Txt_Credit_Amount");
		}else {
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_Txt_Credit_Amount");
			pic = true;
			Issues = Issues+"\n "+("ActualBalanceAmount: "+ActualBalanceAmount+", ExpectedBalanceAmount: "+ExpectedBalanceAmount);
		}

		System.out.println(Issues);

		if(pic == true) {
			ds.TakeScreenshotOnImage("Amounts Showing Wrong in Settlement Application in ESS Side ",Issues, FolderName);
		}

		ds.idClick("ctl00_ContentPlaceHolder3_btn_Add");
		try {
			ds.idClick("ctl00_ContentPlaceHolder3_btn_Add");
		} catch (Exception e) {		}
		
		try {
			String SubmitMessage = ds.getPopUpMessage();			
			if(SubmitMessage.contains("Saved Successfully")) {
				ds.ClickOkButton();
			}
		} catch (Exception e) {		}


		Assert.assertTrue(true);

	}

	//@Test(priority = 1, dependsOnMethods = "Admin_Travel_Settlement_Applicant_Application_Submittion")
	public static void Admin_Travel_Settlement_Applicant_Pending_Side_Validation() throws Exception {

		ds.ImpWait(5);

		ds.xClick("//label[normalize-space()='Pending']");
		Thread.sleep(2000);

		String Travel_ApplicationID = Travel_Application_Data.get_Travel_Application_ID();


		int total_pending_Travel_List = ds.xTotalRecords("//table[@id='tblrp']/tbody/tr")-1;
		for (int i = 1; i <= total_pending_Travel_List; i++) {
			String T_Application_No = ds.XpGetText("//table[@id='tblrp']/tbody/tr[" + (i+1) + "]/td[2]/a");
			if (T_Application_No.equalsIgnoreCase(Travel_ApplicationID)) {
				Assert.assertTrue(true);
				break;				
			}
			else if(i==total_pending_Travel_List) {
				Assert.assertTrue(false);
				ds.TakeScreenshotOnImage("Created application was not showing in the Admin side","Expected Application ID: "+ Travel_ApplicationID,FolderName);
			}
		}
	}

	//@Test(priority = 1, dependsOnMethods = "Admin_Travel_Settlement_Applicant_Pending_Side_Validation")
	public static void Admin_Travel_Settlement_Admin_Logout() {
		ds.AdminLogOut();
	}



}
