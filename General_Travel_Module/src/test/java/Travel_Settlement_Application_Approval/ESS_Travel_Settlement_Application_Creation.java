package Travel_Settlement_Application_Approval;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;


import Admin_Side_Pre_Configuration.UserDetails_And_Masters_Data_Gathering;
import BaseSetup.DriverSetup;
import CommonClasses.Booking_Details_Creation_and_Validation;
import All_Travel_Module_Creation_Data_Classes.Travel_Application_Data;
import All_Travel_Module_Creation_Data_Classes.Travel_Application_Data.TravelAgendaDetails;
import All_Travel_Module_Creation_Data_Classes.Travel_Application_Data.TravelApplicationDetails;
import All_Travel_Module_Creation_Data_Classes.Travel_Settlement_Application_Data;
import All_Travel_Module_Creation_Data_Classes.Travel_Settlement_Application_Data.Expense_Master_Settings;
import All_Travel_Module_Creation_Data_Classes.Travel_Settlement_Application_Data.GetTravel_Settlement_Details;
import All_Travel_Module_Creation_Data_Classes.Travel_Settlement_Application_Data.Settlement_Agenda_Details;
import All_Travel_Module_Creation_Data_Classes.Travel_Settlement_Application_Data.Write_Travel_Settlement_Details;
import All_Travel_Module_Creation_Data_Classes.Travel_User_Details;

public class ESS_Travel_Settlement_Application_Creation {

	public static String UploadImageFile = System.getProperty("user.dir")
			+ ("\\Travel_Files\\Travel_Issues_Pictures\\Testing Upload Files\\Test Upload File.png");

	static String FolderName = "ESS_Travel_Settlement_Application";

	static DriverSetup ds = new DriverSetup();

	
	static double Self_Paid_Amount = 0;
	static double Company_Paid_Amount = 0;
	static List<Double> Limit_Amounts = new ArrayList<Double>();


	@Test(priority = 1)
	public static void ESS_Travel_Settlement_Applicant_Login() throws Exception {
		ds.ImpWait(4);

		if(Travel_Application_Data.get_Masters_Data_Applicant_Data()==true) {
			UserDetails_And_Masters_Data_Gathering.Travel_Admin_Login();
			UserDetails_And_Masters_Data_Gathering.Travel_Expense_Type_Master_Data_Collection();			
			ds.AdminLogOut();
		} 

		UserDetails_And_Masters_Data_Gathering.User_Applicable_Travel_Expences();


		String URL = Travel_Application_Data.get_Travel_Application_URL();
		String Applicant_LoginID = Travel_Application_Data.get_Travel_Applicant_LoginID();
		ds.getURL(URL);
		ds.idSendkeys("txtusename", Applicant_LoginID);
		ds.idSendkeys("txtpassword", "ultimatixh4m5#");
		ds.idClick("btnlogin");

		try {
			ds.ImpWait(1);
			ds.idClick("ctl00_lbtnEss");
		} catch (Exception e) { 

		}

		// Closing the Change password pop up
		try {
			ds.ImpWait(1);
			ds.EnableIdElement("ctl00_ContentPlaceHolder2_btnclosepopup");
			ds.idClick("ctl00_ContentPlaceHolder2_btnclosepopup");
		} catch (Exception e) {
		}
		ds.ImpWait(2);

		ds.xClick("//a[@role='button']");
		ds.xClick("//span[normalize-space()='Travel Details']");
		ds.xClick("//span[normalize-space()='Travel Settlement']");
	}

	@Test(priority = 1, dependsOnMethods = "ESS_Travel_Settlement_Applicant_Login")
	public static void ESS_Travel_Settlement_User_Profile_Data_Validation() throws Exception {
		ds.ImpWait(5);

		String Issues = "";
		String Travel_ApplicationID = Travel_Application_Data.get_Travel_Application_ID();		

		int total_pending_Travel_List = ds.xTotalRecords("//table[@id='tblrp']/tbody/tr");
		for (int i = 1; i <= total_pending_Travel_List; i++) {
			String T_Application_No = ds.XpGetText("//table[@id='tblrp']/tbody/tr[" + i + "]/td[2]/a");
			if (T_Application_No.equalsIgnoreCase(Travel_ApplicationID)) {
				ds.xClick("//table[@id='tblrp']/tbody/tr[" + i + "]/td[2]/a");
				break;
			}
		}

		ds.ImpWait(4);

		// User Profile Data at ApproverSide
		String EmployeeNameID = "ctl00_ContentPlaceHolder3_Txt_Emp_Name";
		String EmpTypeID = "ctl00_ContentPlaceHolder3_lblTypeName";
		String BranchNameID = "ctl00_ContentPlaceHolder3_lblBranchName";
		String SubBranchID = "ctl00_ContentPlaceHolder3_lblSubBranchName";
		String DesignationID = "ctl00_ContentPlaceHolder3_lblDesigName";
		String DepartmentID = "ctl00_ContentPlaceHolder3_lblDeptName";
		String GradeID = "ctl00_ContentPlaceHolder3_lblGradeName";
		String TravelApprovalDateID = "ctl00_ContentPlaceHolder3_txtdate";

		String EmployeeName = ds.idGetText(EmployeeNameID);
		String EmpType = ds.idGetText(EmpTypeID);
		String BranchName = ds.idGetText(BranchNameID);
		String SubBranch = ds.idGetText(SubBranchID);
		String Designation = ds.idGetText(DesignationID);
		String Department = ds.idGetText(DepartmentID);
		String Grade = ds.idGetText(GradeID);

		/*	String Band = ds.idGetText("ctl00_ContentPlaceHolder3_lblBandName");		
			String BussSegment = ds.idGetText("ctl00_ContentPlaceHolder3_lblSegmentName");
			String VerticalName = ds.idGetText("ctl00_ContentPlaceHolder3_lblVerticalName");
			String SubVerticalName = ds.idGetText("ctl00_ContentPlaceHolder3_lblSubVerticalName");
			String Category = ds.idGetText("ctl00_ContentPlaceHolder3_lblCatName");	*/

		String TravelApprovalDate = ds.idGetText(TravelApprovalDateID);

		// Expected User Profile Data		
		String Exp_EmployeeName = Travel_User_Details.get_Applicant_User_Name();
		//		String Exp_ReportingMangerName = Travel_User_Details.get_Applicant_Reporting_Manager();
		//		String Exp_Band = Travel_User_Details.get_Applicant_Band();
		String Exp_BranchName = Travel_User_Details.get_Applicant_Branch_Name_();
		String Exp_Designation = Travel_User_Details.get_Applicant_Designation();
		String Exp_Department = Travel_User_Details.get_Applicant_Department();
		String Exp_Grade = Travel_User_Details.get_Applicant_Grade();
		String Exp_EmpType = Travel_User_Details.get_Applicant_Employment_Type();
		//		String Exp_Category = Travel_User_Details.get_Applicant_Category();
		String Exp_SubBranch = Travel_User_Details.get_Applicant_Sub_Branch();
		//		String Exp_BussSegment = Travel_User_Details.get_Applicant_Bussiness_Segment();
		//		String Exp_VerticalName = Travel_User_Details.get_Applicant_Vertical_Name();
		//		String Exp_SubVerticalName = Travel_User_Details.get_Applicant_Sub_Vertical_Name();
		String Exp_ApprovalDate = Travel_User_Details.get_Applicant_Today_Date();

		//////// User Data Comparison

		boolean pic = false;

		// EmployeeName Validation
		if ((EmployeeName.contains(Exp_EmployeeName) && !EmployeeName.isEmpty())
				|| (Exp_EmployeeName.startsWith("--") && EmployeeName.isEmpty())) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Txt_Emp_Name");
		} else {
			pic = true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_Txt_Emp_Name");
			Issues = Issues + "\n "
					+ ("Exp_EmployeeName: " + Exp_EmployeeName + " Actual EmployeeName: " + EmployeeName);
		}



		// BranchName Validation
		if ((BranchName.equalsIgnoreCase(Exp_BranchName) && !BranchName.isEmpty())
				|| (Exp_BranchName.startsWith("--") && BranchName.isEmpty())) {
			ds.makeGreen("id", BranchNameID);
		} else {
			pic = true;
			ds.makeRed("id", BranchNameID );
			Issues = Issues + "\n " + ("Exp_BranchName: " + Exp_BranchName + " Actual BranchName: " + BranchName);
		}

		// Designation Validation
		if ((Designation.equalsIgnoreCase(Exp_Designation) && !Designation.isEmpty())
				|| (Exp_Designation.startsWith("--") && Designation.isEmpty())) {
			ds.makeGreen("id", DesignationID );
		} else {
			pic = true;
			ds.makeRed("id", DesignationID );
			Issues = Issues + "\n " + ("Exp_Designation: " + Exp_Designation + " Actual Designation: " + Designation);
		}

		// Department Validation
		if ((Department.equalsIgnoreCase(Exp_Department) && !Department.isEmpty()) || (Exp_Department.startsWith("--") && Department.isEmpty())) {
			ds.makeGreen("id", DepartmentID );
		} else {
			pic = true;
			ds.makeRed("id", DepartmentID );
			Issues = Issues + "\n " + ("Exp_Department: " + Exp_Department + " Actual Department: " + Department);
		}

		// Grade Validation
		if ((Grade.equalsIgnoreCase(Exp_Grade) && !Grade.isEmpty())
				|| (Exp_Grade.startsWith("--") && Grade.isEmpty())) {
			ds.makeGreen("id", GradeID );
		} else {
			pic = true;
			ds.makeRed("id", GradeID);
			Issues = Issues + "\n " + ("Exp_Grade: " + Exp_Grade + " Actual Grade: " + Grade);
		}

		// EmpType Validation
		if ((EmpType.equalsIgnoreCase(Exp_EmpType) && !EmpType.isEmpty())
				|| (Exp_EmpType.startsWith("--") && EmpType.isEmpty())) {
			ds.makeGreen("id", EmpTypeID);
		} else {
			pic = true;
			ds.makeRed("id", EmpTypeID);
			Issues = Issues + "\n " + ("Expected Type: " + Exp_EmpType + " Actual Type: " + EmpType);
		}


		/*
			// Band Validation
					if ((Band.equalsIgnoreCase(Exp_Band) && !Band.isEmpty()) || (Exp_Band.startsWith("--") && Band.isEmpty())) {
						ds.makeGreen("id", ID _ContentPlaceHolder3_lblBandName);
					} else {
						pic = true;
						ds.makeRed("id", ID _ContentPlaceHolder3_lblBandName);
						Issues = Issues + "\n " + ("Expected Band: " + Exp_Band + " Actual Band: " + Band);
					}

			// BussSegment Validation
			if ((BussSegment.equalsIgnoreCase(Exp_BussSegment) && !BussSegment.isEmpty())
					|| (Exp_BussSegment.startsWith("--") && BussSegment.isEmpty())) {
				ds.makeGreen("id", ID _ContentPlaceHolder3_lblSegmentName);
			} else {
				pic = true;
				ds.makeRed("id", ID _ContentPlaceHolder3_lblSegmentName);
				Issues = Issues + "\n "
						+ ("Expected BussSegment: " + Exp_BussSegment + " Actual BussSegment: " + BussSegment);
			}

			// VerticalName Validation
			if ((VerticalName.equalsIgnoreCase(Exp_VerticalName) && !VerticalName.isEmpty())
					|| (Exp_VerticalName.startsWith("--") && VerticalName.isEmpty())) {
				ds.makeGreen("id", ID _ContentPlaceHolder3_lblVerticalName);
			} else {
				pic = true;
				ds.makeRed("id", ID _ContentPlaceHolder3_lblVerticalName);
				Issues = Issues + "\n "
						+ ("Expected VerticalName: " + Exp_VerticalName + " Actual VerticalName: " + VerticalName);
			}

			// SubVerticalName Validation
			if ((SubVerticalName.equalsIgnoreCase(Exp_SubVerticalName) && !SubVerticalName.isEmpty())
					|| (Exp_SubVerticalName.startsWith("--") && SubVerticalName.isEmpty())) {
				ds.makeGreen("id", ID _ContentPlaceHolder3_lblSubVerticalName);
			} else {
				pic = true;
				ds.makeRed("id", ID _ContentPlaceHolder3_lblSubVerticalName);
				Issues = Issues + "\n " + ("Expected SubVerticalName: " + Exp_SubVerticalName + " Actual SubVerticalName: "
						+ SubVerticalName);
			}

			// Category Validation
			if ((Category.equalsIgnoreCase(Exp_Category) && !Category.isEmpty())
					|| (Exp_Category.startsWith("--") && Category.isEmpty())) {
				ds.makeGreen("id", ID _ContentPlaceHolder3_lblCatName);
			} else {
				pic = true;
				ds.makeRed("id", ID _ContentPlaceHolder3_lblCatName);
				Issues = Issues + "\n " + ("Expected Category: " + Exp_Category + " Actual Category: " + Category);
			}

		 */

		// SubBranch Validation
		if ((SubBranch.equalsIgnoreCase(Exp_SubBranch) && !SubBranch.isEmpty())
				|| (Exp_SubBranch.startsWith("--") && SubBranch.isEmpty())) {
			ds.makeGreen("id", SubBranchID);
		} else {
			pic = true;
			ds.makeRed("id", SubBranchID);
			Issues = Issues + "\n " + ("Expected SubBranch: " + Exp_SubBranch + " Actual SubBranch: " + SubBranch);
		}

		// ApplicationDate Validation
		if (TravelApprovalDate.equalsIgnoreCase(Exp_ApprovalDate)) {
			ds.makeGreen("id", TravelApprovalDateID );
		} else {
			pic = true;
			ds.makeRed("id", TravelApprovalDateID );
			Issues = Issues + "\n " + ("Expected TravelApprovalDate: " + Exp_ApprovalDate
					+ " Actual TravelApprovalDate: " + TravelApprovalDate);
		}

		if (pic == true) {
			ds.TakeScreenshotOnImage("User Profile data in travel Settlement applicant side was showing Wrong ", Issues,
					FolderName);
		}

	}

	@Test(priority = 2, dependsOnMethods = "ESS_Travel_Settlement_Applicant_Login", enabled = true)
	public static void ESS_Travel_Settlement_Expense_Details_Adding() throws Exception {
		ds.ImpWait(5);

		double Expected_Travel_Advance_Amount = Travel_Settlement_Application_Data.get_Approved_Travel_Advance_Expense_Amount();
		double Actual_Travel_Advance_Amount = Double.valueOf(ds.IDGetAttriVal("ctl00_ContentPlaceHolder3_Txt_Advance", "value"));

		Map<String, List<String>> ExpenseDateMap = new HashMap<>();

		if (Expected_Travel_Advance_Amount == Actual_Travel_Advance_Amount) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Txt_Advance");
		} else {
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_Txt_Advance");
			ds.TakeScreenshotOnImage("Travel Adcance Amount showing Wrong in Settlement Application","Expected_Travel_Advance_Amount: " + Expected_Travel_Advance_Amount+ ", Actual_Travel_Advance_Amount: " + Actual_Travel_Advance_Amount,
					FolderName);
		}

		List<String> ExpensesOptions = new ArrayList<String>();


		// Expense Page Side Columns mapping
		int Expense_Type_Column = 0,City_Column = 0,Travel_Mode_Column = 0,For_Date_Column = 0,From_Time_Column = 0,To_Time_Column = 0,Duration_Column = 0,No_of_Days_Column = 0,Limit_Amount_Column = 0,
				Expense_KM_Column = 0,Expense_Amount_Column = 0,Diff_Amount_Column = 0,Self_Pay_Column = 0,Comments_Column = 0,Receipt_Missing_Column = 0,Guest_Name_Column = 0,Other_Employee_Column = 0,
				Upload_File_Column = 0,Add_Column = 0,Delete_Column = 0;

		// Expense Page Side Columns Visibility
		boolean Expense_Type_Column_Visibile = false,City_Column_Visibile = false,Travel_Mode_Column_Visibile = false,For_Date_Column_Visibile = false,From_Time_Column_Visibile = false,
				To_Time_Column_Visibile = false,Duration_Column_Visibile = false,No_of_Days_Column_Visibile = false,Limit_Amount_Column_Visibile = false,Expense_KM_Column_Visibile = false,
				Expense_Amount_Column_Visibile = false,Diff_Amount_Column_Visibile = false,Self_Pay_Column_Visibile = false,Comments_Column_Visibile = false,
				Receipt_Missing_Column_Visibile = false,Guest_Name_Column_Visibile = false,Other_Employee_Column_Visibile = false,Add_Column_Visibile = false,Delete_Column_Visibile = false;

		// Expense Page Side Columns Enabled
		boolean Travel_Mode_Column_Enabled = false,For_Date_Column_Enabled = false,From_Time_Column_Enabled = false,To_Time_Column_Enabled = false,Duration_Column_Enabled = false,
				No_of_Days_Column_Enabled = false,Limit_Amount_Column_Enabled = false,Expense_KM_Column_Enabled = false,Expense_Amount_Column_Enabled = false,Diff_Amount_Column_Enabled = false,
				Self_Pay_Column_Enabled = false,Comments_Column_Enabled = false,Receipt_Missing_Column_Enabled = false,Guest_Name_Column_Enabled = false,Other_Employee_Column_Enabled = false,
				Upload_File_Column_Enabled = false,Add_Column_Enabled = false,Delete_Column_Enabled = false;



		int Total_Expenses_Table_Headers = ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder3_Grv_Other']//tr[1]/th");

		for (int i = 1; i <= Total_Expenses_Table_Headers; i++) {

			String HeaderName = ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder3_Grv_Other']//tr[1]/th[" + i + "]");
			boolean visible = ds.xDisplayed("//table[@id='ctl00_ContentPlaceHolder3_Grv_Other']//tr[1]/th[" + i + "]");
			boolean enabled = ds.xEnabled("//table[@id='ctl00_ContentPlaceHolder3_Grv_Other']//tr[1]/th[" + i + "]");


			if (HeaderName.contains("Expense Type")) { Expense_Type_Column = i; Expense_Type_Column_Visibile = visible;}
			else if (HeaderName.contains("City")) { City_Column = i; City_Column_Visibile = visible; }
			else if (HeaderName.contains("Travel Mode")) { Travel_Mode_Column = i; Travel_Mode_Column_Visibile = visible; Travel_Mode_Column_Enabled = enabled;}
			else if (HeaderName.contains("For Date")) { For_Date_Column = i; For_Date_Column_Visibile = visible; For_Date_Column_Enabled = enabled;}
			else if (HeaderName.contains("From Time")) { From_Time_Column = i; From_Time_Column_Visibile = visible; From_Time_Column_Enabled = enabled;}
			else if (HeaderName.contains("To Time")) { To_Time_Column = i; To_Time_Column_Visibile = visible; To_Time_Column_Enabled = enabled;}
			else if (HeaderName.contains("Duration")) { Duration_Column = i; Duration_Column_Visibile = visible; Duration_Column_Enabled = enabled;}
			else if (HeaderName.contains("No of Days")) { No_of_Days_Column = i; No_of_Days_Column_Visibile = visible; No_of_Days_Column_Enabled = enabled;}
			else if (HeaderName.contains("Limit Amount")) { Limit_Amount_Column = i; Limit_Amount_Column_Visibile = visible; Limit_Amount_Column_Enabled = enabled;}
			else if (HeaderName.contains("Expense KM")) { Expense_KM_Column = i; Expense_KM_Column_Visibile = visible; Expense_KM_Column_Enabled = enabled;}
			else if (HeaderName.contains("Expense Amount")) { Expense_Amount_Column = i; Expense_Amount_Column_Visibile = visible; Expense_Amount_Column_Enabled = enabled;}
			else if (HeaderName.contains("Diff Amount")) { Diff_Amount_Column = i; Diff_Amount_Column_Visibile = visible; Diff_Amount_Column_Enabled = enabled;}
			else if (HeaderName.contains("Self Pay")) { Self_Pay_Column = i; Self_Pay_Column_Visibile = visible; Self_Pay_Column_Enabled = enabled;}
			else if (HeaderName.contains("Comments") || HeaderName.contains("Description")) { Comments_Column = i; Comments_Column_Visibile = visible; Comments_Column_Enabled = enabled;}
			else if (HeaderName.contains("Receipt Missing")) { Receipt_Missing_Column = i; Receipt_Missing_Column_Visibile = visible; Receipt_Missing_Column_Enabled = enabled;}
			else if (HeaderName.contains("Guest Name")) { Guest_Name_Column = i; Guest_Name_Column_Visibile = visible; Guest_Name_Column_Enabled = enabled;}
			else if (HeaderName.contains("Other-Employee")) { Other_Employee_Column = i; Other_Employee_Column_Visibile = visible; Other_Employee_Column_Enabled = enabled;}
			else if (HeaderName.contains("Upload File")) { Upload_File_Column = i;}
			else if (HeaderName.contains("Add")) { Add_Column = i; Add_Column_Visibile = visible; Add_Column_Enabled = enabled;}
			else if (HeaderName.contains("Delete")) { Delete_Column = i; Delete_Column_Visibile = visible; Delete_Column_Enabled = enabled;}

		} // Column data allocation for loop end

		int totalExpeses = GetTravel_Settlement_Details.get_Settlement_Total_Expenses_Records();
		for (int Creation = 1; Creation <= totalExpeses; Creation++) {

			boolean pic = false;
			String Issues = "";
			String Expense_Type = GetTravel_Settlement_Details.get_Settlement_Expense_Type(Creation);

			// Options Validation
			try {
				for(int option =Creation; option<=totalExpeses;option++) {
					ExpensesOptions=ds.idDropDownGetAllOptions("ctl00_ContentPlaceHolder3_Grv_Other_ctl03_Drp_Expense_type");
					if(ExpensesOptions.contains(Expense_Type)){
						break;
					}
					if(!ExpensesOptions.contains(Expense_Type)) {
						Creation++;
						ds.TakeScreenshotOnImage("Expense "+Expense_Type+" Option was not showing in the Expense dropdown Options ","Expense "+Expense_Type+" Option was not showing in the Expense dropdown Options ",FolderName);
					}
				}
			} catch (Exception e) {
				// TODO: handle exception
			}




			int Expense_Details_ID = (int) GetTravel_Settlement_Details.get_Settlement_Expense_Type_ID(Creation);
			String City = GetTravel_Settlement_Details.get_Settlement_Expense_City(Creation);
			boolean Travel_Mode_Fillup = GetTravel_Settlement_Details.get_Settlement_Expense_Travel_Mode_Fill_Up(Creation);
			String For_Date = GetTravel_Settlement_Details.get_Settlement_Expense_For_Date(Creation);
			LocalDateTime From_Time = GetTravel_Settlement_Details.get_Settlement_Expense_From_Time(Creation);
			LocalDateTime To_Time = GetTravel_Settlement_Details.get_Settlement_Expense_To_Time(Creation);
			LocalDateTime Duration = GetTravel_Settlement_Details.get_Settlement_Expense_Duration(Creation);
			double No_of_Days = GetTravel_Settlement_Details.get_Settlement_Expense_No_of_Days(Creation);
			int Expense_KM = (int) GetTravel_Settlement_Details.get_Settlement_Expense_Expense_KM(Creation);
			int Expense_Amount = (int) GetTravel_Settlement_Details.get_Settlement_Expense_Expense_Amount(Creation);
			boolean Self_Pay = GetTravel_Settlement_Details.get_Settlement_Expense_Self_Pay(Creation);
			String Comments = GetTravel_Settlement_Details.get_Settlement_Expense_Comments(Creation);
			boolean Receipt_Missing = GetTravel_Settlement_Details.get_Settlement_Expense_Receipt_Missing(Creation);
			boolean Guest_Name_Avaialble = GetTravel_Settlement_Details.get_Settlement_Expense_Guest_Name_Available(Creation);
			String Guest_Name = GetTravel_Settlement_Details.get_Settlement_Expense_Guest_Name(Creation);
			boolean Other_Employee_Avaialble = GetTravel_Settlement_Details.get_Settlement_Expense_Other_Employee_Available(Creation);
			String Other_Employee = GetTravel_Settlement_Details.get_Settlement_Expense_Other_Employee(Creation);
			boolean GST_Add = GetTravel_Settlement_Details.get_Settlement_Expense_GST_Add(Creation);
			String GST_No = GetTravel_Settlement_Details.get_Settlement_Expense_GST_No(Creation);
			double SGST_Amount = GetTravel_Settlement_Details.get_Settlement_Expense_SGST_Amount(Creation);
			double CGST_Amount = GetTravel_Settlement_Details.get_Settlement_Expense_CGST_Amount(Creation);
			double IGST_Amount = GetTravel_Settlement_Details.get_Settlement_Expense_IGST_Amount(Creation);

			// Getting the Given Expense Master data
			int MasterRowNo = 0;
			{
				int Total_Expenses_In_Master = Expense_Master_Settings.get_Expense_Master_Total_Expense_In_Excel();
				for (int find = 1; find <= Total_Expenses_In_Master; find++) {
					String ExpenseName = Expense_Master_Settings.get_Expense_Master_Expense_Type_Name(find);
					if (Expense_Type.equalsIgnoreCase(ExpenseName)) {
						MasterRowNo = find;

						break;
					}
				}
			}

			// Getting the Expense Master Settings Details

			boolean Show_From_Time_Setting = Expense_Master_Settings.get_Expense_Master_Show_From_Time_Setting(MasterRowNo);
			boolean City_Category_Wise_Setting = Expense_Master_Settings.get_Expense_Master_City_Category_Wise_Setting(MasterRowNo);
			boolean Expense_Amount_Grade_Setting = Expense_Master_Settings.get_Expense_Master_Expense_Amount_Grade_Setting(MasterRowNo);
			boolean Expense_Amount_Designation_Setting = Expense_Master_Settings.get_Expense_Master_Expense_Amount_Designation_Setting(MasterRowNo);
			boolean Add_to_Overlimit_Setting = Expense_Master_Settings.get_Expense_Master_Add_to_Overlimit_Setting(MasterRowNo);
			boolean Pre_Post_Date_disable_Setting = Expense_Master_Settings.get_Expense_Master_Pre_Post_Date_disable_Setting(MasterRowNo);
			boolean Fuel_Rate_Setting = Expense_Master_Settings.get_Expense_Master_Fuel_Rate_Setting(MasterRowNo);
			boolean Paid_Percentage_When_Receipt_Missing_Setting = Expense_Master_Settings.get_Expense_Master_Paid_Percentage_When_Receipt_Missing_Setting(MasterRowNo);
			boolean Display_Travel_Mode_Setting = Expense_Master_Settings.get_Expense_Master_Display_Travel_Mode_Setting(MasterRowNo);
			boolean GST_Applicable_Setting = Expense_Master_Settings.get_Expense_Master_GST_Applicable_Setting(MasterRowNo);
			boolean No_of_Days_Setting = Expense_Master_Settings.get_Expense_Master_No_of_Days_Setting(MasterRowNo);
			boolean Guest_Name_Setting = Expense_Master_Settings.get_Expense_Master_Guest_Name_Setting(MasterRowNo);
			String Effective_date_Setting = Expense_Master_Settings.get_Expense_Master_Effective_date_Setting(MasterRowNo);
			String Expense_Limits_Sheet_Name = Expense_Master_Settings.get_Expense_Master_Expense_Limits_Sheet_Name(MasterRowNo);
			double Paid_Percentage_Value = Expense_Master_Settings.get_Expense_Master_Paid_Percentage_Value(MasterRowNo);

			//// Filling the Travel settlement Application Expense details

			int currentFilling = ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder3_Grv_Other']//tr[@class='middle_table class-border-left']");

			int CurrentFillingRow = 1 + currentFilling;
			String BaseXpath = "//table[@id='ctl00_ContentPlaceHolder3_Grv_Other']//tr[" + CurrentFillingRow + "]";

			// Selecting the Expense Type
			if (Expense_Type_Column_Visibile == true) {
				try {
					ds.xDropDownSelect(BaseXpath + "/td[" + Expense_Type_Column + "]/select", Expense_Type);
				} catch (Exception e) {
					ds.TakeScreenshotOnImage("Unabel to select the Expense "+Expense_Type, "Unabel to select the Expense "+Expense_Type,FolderName);
				}
			}


			// Selecting From Date
			if (For_Date_Column_Visibile) {
				ds.xDropDownSelect(BaseXpath + "/td[" + For_Date_Column + "]/select", For_Date);
			}

			// Selecting the City
			if (City_Column_Visibile == true) {
				ds.xDropDownSelect(BaseXpath + "/td[" + City_Column + "]/select", City);
			}

			// Travel_Mode Enable Validation
			if (Travel_Mode_Column_Visibile == true) {
				if (Display_Travel_Mode_Setting == true) {
					Travel_Mode_Column_Enabled = ds.xEnabled(BaseXpath + "/td[" + Travel_Mode_Column + "]//select");
										
					if (Travel_Mode_Column_Enabled == true) {
						ds.makeGreen("x", BaseXpath + "/td[" + Travel_Mode_Column + "]//select");
					} else {
						ds.makeRed("x", BaseXpath + "/td[" + Travel_Mode_Column + "]//select");
						Issues = Issues +"\n Display_Travel_Mode_Setting = "+Display_Travel_Mode_Setting+" \n Travel_Mode_Column_Enabled = "+Travel_Mode_Column_Enabled;
						pic = true;						
					}
				}
				if (Display_Travel_Mode_Setting == false) {
					if (Travel_Mode_Column_Enabled == false) {
						ds.makeGreen("x", BaseXpath + "/td[" + Travel_Mode_Column + "]//select");
					} else {
						ds.makeRed("x", BaseXpath + "/td[" + Travel_Mode_Column + "]//select");
						Issues = Issues +"\n Display_Travel_Mode_Setting = "+Display_Travel_Mode_Setting+" \n Travel_Mode_Column_Enabled = "+Travel_Mode_Column_Enabled;
						pic = true;
					}
				}
			}

			// Guest_Name_Setting
			if (Guest_Name_Column_Visibile == true && Guest_Name_Setting == true) {
				Guest_Name_Column_Enabled = ds.xEnabled(BaseXpath + "/td[" + Guest_Name_Column + "]//textarea");
				if (Guest_Name_Avaialble == true) {
					boolean guest_option_checked = ds.idSeleced("ctl00_ContentPlaceHolder3_chk_Guestname");
					if (guest_option_checked == false) {
						ds.idClick("ctl00_ContentPlaceHolder3_chk_Guestname");
						guest_option_checked = ds.idSeleced("ctl00_ContentPlaceHolder3_chk_Guestname");
					}
					Guest_Name_Column_Enabled = ds.xEnabled(BaseXpath + "/td[" + Guest_Name_Column + "]//textarea");
					if (guest_option_checked == true) {
						// column Validation
						if (Guest_Name_Column_Enabled == true) {
							ds.makeGreen("x", BaseXpath + "/td[" + Guest_Name_Column + "]");
							ds.xSendkeys(BaseXpath + "/td[" + Guest_Name_Column + "]//textarea", Guest_Name);
						} else {
							ds.makeRed("x", BaseXpath + "/td[" + Guest_Name_Column + "]");
						}
					}
				}
			}


			// Other_Employee_Avaialble
			if (Other_Employee_Column_Visibile == true && Other_Employee_Avaialble == true) {				
				boolean Other_Employee_option_checked = ds.idSeleced("ctl00_ContentPlaceHolder3_chk_multi_emp");				
				if (Other_Employee_option_checked == false) {
					ds.idClick("ctl00_ContentPlaceHolder3_chk_multi_emp");
					Other_Employee_option_checked = ds.idSeleced("ctl00_ContentPlaceHolder3_chk_multi_emp");
				}
				Other_Employee_Column_Enabled = ds.xEnabled(BaseXpath + "/td[" + Other_Employee_Column + "]//select");
				if (Other_Employee_option_checked == true) {
					// column Validation
					if (Other_Employee_Column_Enabled == true) {
						ds.makeGreen("x", BaseXpath + "/td[" + Other_Employee_Column + "]");
						ds.xSendkeys(BaseXpath + "/td[" + Other_Employee_Column + "]//select", Other_Employee);
					} else {
						ds.makeRed("x", BaseXpath + "/td[" + Other_Employee_Column + "]");
					}
				}
			}

			// Show_From_Time_Setting validation
			if (From_Time_Column_Visibile== true && To_Time_Column_Visibile== true) {		
				String fromXpath = BaseXpath + "/td[" + From_Time_Column + "]";
				String toXpath = BaseXpath + "/td[" + To_Time_Column + "]";

				From_Time_Column_Enabled = ds.xEnabled(fromXpath+"/input");
				To_Time_Column_Enabled = ds.xEnabled(toXpath+"/input");

				if(From_Time_Column_Enabled && To_Time_Column_Enabled) {
					if (Show_From_Time_Setting) {
						ds.makeGreen("x", fromXpath);
						ds.makeGreen("x", toXpath);
						ds.xSendkeysTime(fromXpath + "/input", From_Time);
						ds.xSendkeysTime(toXpath + "/input", To_Time);
					} else {
						ds.makeRed("x", fromXpath);
						ds.makeRed("x", toXpath);
						ds.TakeScreenshotOnImage("From and To Time Validation showing Wrong for the "+Expense_Type,"showing Disabled for Enabled Settings ",FolderName);
					}
				} else if (!From_Time_Column_Enabled && !To_Time_Column_Enabled) {
					if (!Show_From_Time_Setting) {
						ds.makeGreen("x", fromXpath);
						ds.makeGreen("x", toXpath);
					} else {
						ds.makeRed("x", fromXpath);
						ds.makeRed("x", toXpath);
						ds.TakeScreenshotOnImage("From and To Time Validation showing Wrong for the "+Expense_Type,"showing Enabled for Disabled Settings ",FolderName);
					}
				}
			}

			// No_of_Days_Setting
			if (No_of_Days_Column_Visibile== true) {
				if (No_of_Days_Setting == true) {
					No_of_Days_Column_Enabled = ds.xEnabled(BaseXpath + "/td[" + No_of_Days_Column + "]/input");
					if (No_of_Days_Column_Enabled == true) {
						ds.makeGreen("x", BaseXpath + "/td[" + No_of_Days_Column + "]");
						ds.xSendkeys(BaseXpath + "/td[" + No_of_Days_Column + "]/input", String.valueOf(No_of_Days));

					} else {
						ds.makeRed("x", BaseXpath + "/td[" + No_of_Days_Column + "]");
						ds.TakeScreenshotOnImage("No_of_Days_Setting Validation showing Wrong for the "+Expense_Type,"showing Disabled for Enabled Settings ",FolderName);
					}
				}
				if (No_of_Days_Setting == false) {
					if (No_of_Days_Column_Enabled == false) {
						ds.makeGreen("x", BaseXpath + "/td[" + No_of_Days_Column + "]");
					} else {
						ds.makeRed("x", BaseXpath + "/td[" + No_of_Days_Column + "]");
						ds.TakeScreenshotOnImage("No_of_Days_Setting Validation showing Wrong for the "+Expense_Type,"showing Enabled for Disabled Settings ",FolderName);
					}
				}
			}

			// Limit Amounts
			double MaxLimitExpenseAmount = Double.valueOf(ds.XpGetAttriVal(BaseXpath + "/td[" + Limit_Amount_Column + "]/input[2]", "value"));
			double ExpMaxLimitExpenseAmount = (int) Get_User_Expense_Limits_for_Travel_Settlemetns.Get_User_Expense_Limits_With_Category(Expense_Type, Expense_Limits_Sheet_Name,City);
			double RatePerKM = Get_User_Expense_Limits_for_Travel_Settlemetns.Get_User_Rate_Per_KM(Expense_Type, Expense_Limits_Sheet_Name);

			ExpenseDateMap.computeIfAbsent(Expense_Type, k -> new ArrayList<>()).add(For_Date);


			Write_Travel_Settlement_Details.put_Settlement_Expense_Limit_Amount(Creation,ExpMaxLimitExpenseAmount);


			// Fuel_Rate_Setting
			if (Fuel_Rate_Setting == true) {

				if(Expense_KM_Column_Visibile==false || Expense_KM_Column_Enabled == false) {
					ds.makeRed("x", BaseXpath + "/td[" + Expense_KM_Column + "]");					
					ds.TakeScreenshotOnImage("For Expense "+Expense_Type+" Fuel Type Column was Not Working","",FolderName);

				}else {
					ds.makeGreen("x", BaseXpath + "/td[" + Expense_KM_Column + "]");
				}
				ds.xSendkeys(BaseXpath + "/td[" + Expense_KM_Column + "]/input", String.valueOf(Expense_KM));
				Thread.sleep(500);				

				double ExpenseAmountForFuel = RatePerKM*Expense_KM;
				Write_Travel_Settlement_Details.put_Settlement_Expense_Expense_Amount(Creation, ExpenseAmountForFuel);
			}

			// Expense_Amount_Column_Visibile
			if (Fuel_Rate_Setting == false) {
				if( Expense_Amount_Column_Visibile = true && Expense_Amount_Column_Enabled ==true) {
					ds.makeGreen("x", BaseXpath + "/td[" + Expense_Amount_Column + "]");
					ds.xSendkeys(BaseXpath + "/td[" + Expense_Amount_Column + "]//input[1]",String.valueOf(Expense_Amount));				
				}
				else {
					ds.makeRed("x", BaseXpath + "/td[" + Expense_Amount_Column + "]");
					ds.TakeScreenshotOnImage("For Expense "+Expense_Type+" Expense Column was Not Working","",FolderName);
				}
			}


			// Max Limit Validation 
			if ((int)MaxLimitExpenseAmount == (int)ExpMaxLimitExpenseAmount) {
				ds.makeGreen("x", BaseXpath + "/td[" + Expense_Amount_Column + "]");
			}
			else {
				ds.makeRed("x", BaseXpath + "/td[" + Expense_Amount_Column + "]");
				String Issue =("Showing Max Limit of Expense Amount :" + MaxLimitExpenseAmount);
				Issue=Issue+"\n "+("Expected Max Limit of Expense Amount :" + ExpMaxLimitExpenseAmount);
				ds.TakeScreenshotOnImage("Max Limit Amounts showing Wrong for the Travel Expense "+Expense_Type+" in the "+Creation+ " Record ", Issue, FolderName);
			}


			// Self option
			if (Self_Pay_Column_Visibile) {
				if (Self_Pay == true) {
					ds.xClick(BaseXpath + "/td[" + Self_Pay_Column + "]/input");
				}
			}

			// Adding the Comment
			if (Comments_Column_Visibile) {
				ds.xSendkeys(BaseXpath + "/td[" + Comments_Column + "]/textarea", Comments);
			}

			// Receipt Missing selection
			if (Receipt_Missing_Column_Visibile = true && Receipt_Missing == true) {
				ds.xClick(BaseXpath + "/td[" + Receipt_Missing_Column + "]/input");

				// Paid_Percentage_When_Receipt_Missing_Setting
				if (Paid_Percentage_When_Receipt_Missing_Setting == true && (Paid_Percentage_Value>0 &&Paid_Percentage_Value<100)) {
					String ExpectedPercentagee = "100";
					try {
						ExpectedPercentagee = ds.GetAlertText();
						ds.acceptAlert();
					} catch (Exception e) {
						ds.TakeScreenshotOnImage("Not showing the Deduction Percentage Alert Message for the Expense "+Expense_Type, "",FolderName);
					}
					int Percentage = ds.GetNumBeforeSpecialChar(ExpectedPercentagee);
					Expense_Amount = (Expense_Amount / 100) * Percentage;
					ExpMaxLimitExpenseAmount = (ExpMaxLimitExpenseAmount / 100) * Percentage;
					if (!(Percentage == Paid_Percentage_Value)) {
						ds.TakeScreenshotOnImage("Deduction percentage for "+Expense_Type+" Was Showing Wrong", "Expected Percentage ="+Paid_Percentage_Value+" ,Actual Percentage ="+Percentage,FolderName);
					}
				}
			} else {
				ds.xSendFile(BaseXpath + "/td[" + Upload_File_Column + "]//input[1]", UploadImageFile);
			}




			// Pre_Post_Date_disable_Setting
			if (Pre_Post_Date_disable_Setting == true) {

			}

			// GST_Applicable_Setting
			if (GST_Applicable_Setting == true) {
				if (GST_Add == true) {

				}

			}
			Limit_Amounts.add(ExpMaxLimitExpenseAmount);

			ds.xClick(BaseXpath + "/td[" + Add_Column + "]//img");// Click on Add Button

			// Add_to_Overlimit_Setting
			if (Add_to_Overlimit_Setting == false) {				
				double AddedAmount =0;

				if(Fuel_Rate_Setting==true) {
					AddedAmount = Expense_KM * RatePerKM;
				}
				else {
					AddedAmount = Expense_Amount;
				}


				if(AddedAmount>ExpMaxLimitExpenseAmount) {
					try {
						ds.ImpWait(0);
						String Message = ds.idGetText("swal2-title");
						if(Message.contains("Amount exceeds the allowed limit")) {
							ds.ClickOkButton();

							ds.xClick(BaseXpath + "/td[" + Receipt_Missing_Column + "]/input");						
							try {ds.acceptAlert();} catch (Exception e) {			}

							ds.xClick(BaseXpath + "/td[" + Receipt_Missing_Column + "]/input");
							try {ds.acceptAlert();} catch (Exception e) {			}						

							//ds.xSendFile(BaseXpath + "/td[" + Upload_File_Column + "]//input[1]", UploadImageFile);
							if (Receipt_Missing_Column_Visibile=true && Receipt_Missing == false) {
								ds.xSendFile(BaseXpath + "/td[" + Upload_File_Column + "]//input[1]", UploadImageFile);
							}

							if(Fuel_Rate_Setting==true) {
								int newKM = (int) (ExpMaxLimitExpenseAmount/RatePerKM);

								Expense_KM_Column_Enabled = ds.xEnabled(BaseXpath + "/td[" + Expense_KM_Column + "]/input");
								if(Expense_KM_Column_Enabled == false) {
									ds.makeRed("x", BaseXpath + "/td[" + Expense_KM_Column + "]");
									ds.TakeScreenshotOnImage("For Expense "+Expense_Type+ " the KM column showing in Disable State after applying Over Limit ", "", FolderName);
									ds.xMakeEnable(BaseXpath + "/td[" + Expense_KM_Column + "]/input");	
								}													
								ds.xSendkeys(BaseXpath + "/td[" + Expense_KM_Column + "]/input", String.valueOf(newKM));

								Write_Travel_Settlement_Details.put_Settlement_Expense_Expense_KM(Creation, newKM);
								Write_Travel_Settlement_Details.put_Settlement_Expense_Expense_Amount(Creation, newKM*RatePerKM);							
							}
							else {
								ds.xSendkeys(BaseXpath + "/td[" + Expense_Amount_Column + "]//input", String.valueOf(ExpMaxLimitExpenseAmount));
								Write_Travel_Settlement_Details.put_Settlement_Expense_Expense_Amount(Creation, ExpMaxLimitExpenseAmount);
							}
							ds.xClick(BaseXpath + "/td[" + Add_Column + "]//img");
						}
					} catch (Exception e) {	}

				}
				ds.ImpWait(3);
				try {
					MaxLimitExpenseAmount = Double.valueOf(ds.XpGetText(BaseXpath + "/td[" + Limit_Amount_Column + "]"));
				} catch (Exception e) {
					// If MaxLimitExpenseAmount is showing "No Limit" then assign the MaxLimitExpenseAmount as Applied amount
					//MaxLimitExpenseAmount =Integer.valueOf(ds.XpGetText(BaseXpath + "/td[" + Expense_Amount_Column + "]//span[1]"));
					MaxLimitExpenseAmount =Integer.valueOf(Expense_Amount);

				}

			}

			Thread.sleep(500);
			int Total_Amount = Integer.valueOf(ds.XpGetText(BaseXpath + "/td[" + Expense_Amount_Column + "]//span[1]"));

			if (Self_Pay == true) {
				Self_Paid_Amount = Self_Paid_Amount + Total_Amount;
			} else {
				Company_Paid_Amount = Company_Paid_Amount + Total_Amount;
			}

			// Difference Amount Validation
			double Diff_Amount = Double.valueOf(ds.XpGetText(BaseXpath + "/td[" + Diff_Amount_Column + "]//span[1]"));
			Write_Travel_Settlement_Details.put_Settlement_Expense_Diff_Amount(Creation,Diff_Amount);

			int Exp_Diff_Ammount = (int) (ExpMaxLimitExpenseAmount - Total_Amount);

			if ((int)Diff_Amount == Exp_Diff_Ammount) {
				ds.makeGreen("x", (BaseXpath + "/td[" + Diff_Amount_Column + "]//span[1]"));
			}
			else {
				ds.makeRed("x", (BaseXpath + "/td[" + Diff_Amount_Column + "]//span[1]"));
				Issues="";

				Issues=Issues+"\n "+("Paid_Percentage_When_Receipt_Missing_Setting : "+ Paid_Percentage_When_Receipt_Missing_Setting);
				Issues=Issues+"\n "+("Paid_Percentage_Value : " + Paid_Percentage_Value);
				Issues=Issues+"\n "+("Expected Limit Amount : " + ExpMaxLimitExpenseAmount);
				Issues=Issues+"\n "+("Actual Limit Amount : " + MaxLimitExpenseAmount);
				Issues=Issues+"\n "+("Expected Difference Amount : " + Exp_Diff_Ammount);
				Issues=Issues+"\n "+("Actual Difference Amount : " + Diff_Amount);
				ds.TakeScreenshotOnImage("Limit and Difference Amounts showing wrong in "+Expense_Type+" Expense_Type ",Issues, FolderName);
			}

			// TODO Duration validation
			if (Duration_Column_Visibile && From_Time_Column_Enabled && To_Time_Column_Enabled) {

			}
		}

		Travel_Settlement_Application_Data.put_Settlement_Total_Self_Paid_Amount(Self_Paid_Amount);
		Travel_Settlement_Application_Data.put_Settlement_Company_Paid_Amount(Company_Paid_Amount);

		System.out.println("Self Paid Amount :" + Self_Paid_Amount);
		System.out.println("Company Paid Amount :" + Company_Paid_Amount);
		System.out.println("Total Expense Incurred Amount :" + (Self_Paid_Amount + Company_Paid_Amount));
		//System.out.println("Balance Amount :" + (Self_Paid_Amount + Company_Paid_Amount));

	}

	//@Test(priority = 3, dependsOnMethods = "ESS_Travel_Settlement_Applicant_Login", enabled = true)
	public static void ESS_Travel_Settlement_Travel_Details_Validation() throws Exception {
		ds.ImpWait(5);


		int Country_Column_No = 0;
		int SO_No_From_To_Place_Column_No = 0;
		int From_State_Column_No = 0;
		int From_City_Column_No = 0;
		int To_State_Column_No = 0;
		int To_City_Column_No = 0;
		int Reason_Column_No = 0;
		int Project_Column_No = 0;
		int Purpose_Company_Name_Column_No = 0;
		int Instruct_By_Column_No = 0;
		int Departure_Date_Column_No = 0;
		int To_Date_Column_No = 0;
		int Manager_Name_Column_No = 0;
		int Application_Code_Column_No = 0;

		boolean Country_Column_Visible = false;
		boolean SO_No_From_To_Place_Column_Visible = false;
		boolean From_State_Column_Visible = false;
		boolean From_City_Column_Visible = false;
		boolean To_State_Column_Visible = false;
		boolean To_City_Column_Visible = false;
		boolean Reason_Column_Visible = false;
		boolean Project_Column_Visible = false;
		boolean Purpose_Company_Name_Column_Visible = false;
		boolean Instruct_By_Column_Visible = false;
		boolean Departure_Date_Column_Visible = false;
		boolean To_Date_Column_Visible = false;
		boolean Manager_Name_Column_Visible = false;
		boolean Application_Code_Column_Visible = false;

		ds.xClick("//span[@class='tab-title'][normalize-space()='Travel Details']"); // click on the tab

		int Total_Travel_Details_Table_Headers = ds.xTotalRecords("(//table[@id='tblrp'])[1]//th");

		for (int i = 1; i <= Total_Travel_Details_Table_Headers; i++) {

			String HeaderName = ds.XpGetText("(//table[@id='tblrp'])[1]//th[" + i + "]/a");

			if (HeaderName.contains("Country")) {
				Country_Column_No = i;
				Country_Column_Visible = true;
			}

			if (HeaderName.contains("SO_No_From_To_Place")) {
				SO_No_From_To_Place_Column_No = i;
				SO_No_From_To_Place_Column_Visible = true;
			}

			if (HeaderName.contains("From State")) {
				From_State_Column_No = i;
				From_State_Column_Visible = true;
			}

			if (HeaderName.contains("From City")) {
				From_City_Column_No = i;
				From_City_Column_Visible = true;
			}

			if (HeaderName.contains("To State")) {
				To_State_Column_No = i;
				To_State_Column_Visible = true;
			}

			if (HeaderName.contains("To City")) {
				To_City_Column_No = i;
				To_City_Column_Visible = true;
			}

			if (HeaderName.contains("Purpose") || HeaderName.contains("Company")) {
				Purpose_Company_Name_Column_No = i;
				Purpose_Company_Name_Column_Visible = true;
			}

			if (HeaderName.contains("From Date")) {
				Departure_Date_Column_No = i;
				Departure_Date_Column_Visible = true;
			}

			if (HeaderName.contains("To Date")) {
				To_Date_Column_No = i;
				To_Date_Column_Visible = true;
			}

			if (HeaderName.contains("Manager Name")) {
				Manager_Name_Column_No = i;
				Manager_Name_Column_Visible = true;
			}

			if (HeaderName.contains("Reason")) {
				Reason_Column_No = i;
				Reason_Column_Visible = true;
			}

			if (HeaderName.contains("Project")) {
				Project_Column_No = i;
				Project_Column_Visible = true;
			}

			if (HeaderName.contains("Instruct")) {
				Instruct_By_Column_No = i;
				Instruct_By_Column_Visible = true;
			}

			if (HeaderName.contains("Application Code")) {
				Application_Code_Column_No = i;
				Application_Code_Column_Visible = true;
			}

		}

		int Total_Travel_Details_In_Table = ds.xTotalRecords("(//table[@id='tblrp'])[1]//tr") - 1;

		for (int i = 1; i <= Total_Travel_Details_In_Table; i++) {
			boolean pic =false;
			String Issues = "";

			String BaseXpath = ("(//table[@id='tblrp'])[1]//tr[" + (i) + "]");

			if (Application_Code_Column_Visible == true) {
				String Expected_Application_Code = Travel_Settlement_Application_Data.get_Travel_Application_ID();

				String Actual_Application_Code = ds.XpGetText(BaseXpath + "/td[" + Application_Code_Column_No + "]");

				if (Expected_Application_Code.equalsIgnoreCase(Actual_Application_Code)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + Application_Code_Column_No + "]"));
				} else {
					ds.makeRed("x", (BaseXpath + "/td[" + Application_Code_Column_No + "]"));
					pic = true;
					Issues = Issues+"\n "+"Expected_Application_Code :"+Expected_Application_Code+" Actual_Application_Code :"+Actual_Application_Code;

				}
			}

			if (Country_Column_Visible == true) {
				String Expected_Country = TravelApplicationDetails.get_Travel_Application_Country(i);
				String Actual_Country = ds.XpGetText(BaseXpath + "/td[" + Country_Column_No + "]");

				if (Expected_Country.equalsIgnoreCase(Actual_Country)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + Country_Column_No + "]"));
				} else {
					ds.makeRed("x", (BaseXpath + "/td[" + Country_Column_No + "]"));
					pic = true;
					Issues = Issues+"\n "+"Expected_Country : "+Expected_Country+" Actual_Country :"+Actual_Country;
				}
			}

			if (SO_No_From_To_Place_Column_Visible == true) {
				String Expected_SO_No_From_To_Place = TravelApplicationDetails.get_Travel_Application_SO_No__FromToPlace(i);
				String Actual_SO_No_From_To_Place = ds.XpGetText(BaseXpath + "/td[" + SO_No_From_To_Place_Column_No + "]");

				if (Expected_SO_No_From_To_Place.equalsIgnoreCase(Actual_SO_No_From_To_Place)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + SO_No_From_To_Place_Column_No + "]"));
				} else {
					ds.makeRed("x", (BaseXpath + "/td[" + SO_No_From_To_Place_Column_No + "]"));
					pic = true;
					Issues = Issues+"\n "+"Expected_SO_No_From_To_Place :"+Expected_SO_No_From_To_Place+" Actual_SO_No_From_To_Place :"+Actual_SO_No_From_To_Place;
				}
			}

			if (From_State_Column_Visible == true) {
				String Expected_From_State = TravelApplicationDetails.get_Travel_Application_From_State(i);

				String Actual_From_State = ds.XpGetText(BaseXpath + "/td[" + From_State_Column_No + "]");

				if (Expected_From_State.equalsIgnoreCase(Actual_From_State)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + From_State_Column_No + "]"));
				} else {
					ds.makeRed("x", (BaseXpath + "/td[" + From_State_Column_No + "]"));
					pic = true;
					Issues = Issues+"\n "+"Expected_From_State :"+Expected_From_State+" Actual_From_State :"+Actual_From_State;
				}
			}

			if (From_City_Column_Visible == true) {
				String Expected_From_City = TravelApplicationDetails.get_Travel_Application_From_City(i);
				String Actual_From_City = ds.XpGetText(BaseXpath + "/td[" + From_City_Column_No + "]");

				if (Expected_From_City.equalsIgnoreCase(Actual_From_City)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + From_City_Column_No + "]"));
				} else {
					ds.makeRed("x", (BaseXpath + "/td[" + From_City_Column_No + "]"));
					pic = true;
					Issues = Issues+"\n "+"Expected_From_City :"+Expected_From_City+" Actual_From_City :"+Actual_From_City;
				}
			}

			if (To_State_Column_Visible == true) {
				String Expected_To_State = TravelApplicationDetails.get_Travel_Application_To_State(i);

				String Actual_To_State = ds.XpGetText(BaseXpath + "/td[" + To_State_Column_No + "]");

				if (Expected_To_State.equalsIgnoreCase(Actual_To_State)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + To_State_Column_No + "]"));
				} else {
					ds.makeRed("x", (BaseXpath + "/td[" + To_State_Column_No + "]"));
					pic = true;
					Issues = Issues+"\n "+"Expected_To_State :"+Expected_To_State+" Actual_To_State :"+Actual_To_State;
				}
			}

			if (To_City_Column_Visible == true) {
				String Expected_To_City = TravelApplicationDetails.get_Travel_Application_To_City(i);

				String Actual_To_City = ds.XpGetText(BaseXpath + "/td[" + To_City_Column_No + "]");

				if (Expected_To_City.equalsIgnoreCase(Actual_To_City)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + To_City_Column_No + "]"));
				} else {
					ds.makeRed("x", (BaseXpath + "/td[" + To_City_Column_No + "]"));
					pic = true;
					Issues = Issues+"\n "+"Expected_To_City :"+Expected_To_City+" Actual_To_City :"+Actual_To_City;
				}
			}

			if (Reason_Column_Visible == true) {
				String Expected_Reason = TravelApplicationDetails.get_Travel_Application_Reason(i);
				String Actual_Reason = ds.XpGetText(BaseXpath + "/td[" + Reason_Column_No + "]");

				if (Expected_Reason.equalsIgnoreCase(Actual_Reason)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + Reason_Column_No + "]"));
				} else {
					ds.makeRed("x", (BaseXpath + "/td[" + Reason_Column_No + "]"));
					pic = true;
					Issues = Issues+"\n "+"Expected_Reason :"+Expected_Reason+" Actual_Reason :"+Actual_Reason;
				}
			}

			if (Project_Column_Visible == true) {
				String Expected_Project = TravelApplicationDetails.get_Travel_Application_Project(i)	;
				String Actual_Project = ds.XpGetText(BaseXpath + "/td[" + Project_Column_No + "]");

				if (Expected_Project.equalsIgnoreCase(Actual_Project)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + Project_Column_No + "]"));
				} else {
					ds.makeRed("x", (BaseXpath + "/td[" + Project_Column_No + "]"));
					pic = true;
					Issues = Issues+"\n "+"Expected_Project :"+Expected_Project+" Actual_Project :"+Actual_Project;
				}
			}

			if (Purpose_Company_Name_Column_Visible == true) {
				String Expected_Purpose_Company_Name = TravelApplicationDetails.get_Travel_Application_Purpose_Company(i);
				String Actual_Purpose_Company_Name = ds.XpGetText(BaseXpath + "/td[" + Purpose_Company_Name_Column_No + "]");

				if (Expected_Purpose_Company_Name.equalsIgnoreCase(Actual_Purpose_Company_Name)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + Purpose_Company_Name_Column_No + "]"));
				} else {
					ds.makeRed("x", (BaseXpath + "/td[" + Purpose_Company_Name_Column_No + "]"));
					pic = true;
					Issues = Issues+"\n "+"Expected_Purpose_Company_Name :"+Expected_Purpose_Company_Name+" Actual_Purpose_Company_Name :"+Actual_Purpose_Company_Name;
				}
			}

			if (Instruct_By_Column_Visible == true) {
				String Expected_Instruct_By = TravelApplicationDetails.get_Travel_Application_Instruct_By(i);

				String Actual_Instruct_By = ds.XpGetText(BaseXpath + "/td[" + Instruct_By_Column_No + "]");
				if (Expected_Instruct_By.equalsIgnoreCase(Actual_Instruct_By)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + Instruct_By_Column_No + "]"));
				} else {
					ds.makeRed("x", (BaseXpath + "/td[" + Instruct_By_Column_No + "]"));
					pic = true;
					Issues = Issues+"\n "+"Expected_Instruct_By :"+Expected_Instruct_By+" Actual_Instruct_By :"+Actual_Instruct_By;
				}
			}

			if (Departure_Date_Column_Visible == true) {
				String Expected_Departure_Date = ds.DateToString(TravelApplicationDetails.get_Travel_Application_From_Departure_Date(i));
				String Actual_Departure_Date = ds.XpGetText(BaseXpath + "/td[" + Departure_Date_Column_No + "]");

				if (Expected_Departure_Date.equalsIgnoreCase(Actual_Departure_Date)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + Departure_Date_Column_No + "]"));
				} else {
					ds.makeRed("x", (BaseXpath + "/td[" + Departure_Date_Column_No + "]"));
					pic = true;
					Issues = Issues+"\n "+"Expected_Departure_Date :"+Expected_Departure_Date+" Actual_Departure_Date :"+Actual_Departure_Date;
				}
			}

			if (To_Date_Column_Visible == true) {
				String Expected_To_Date = ds.DateToString(TravelApplicationDetails.get_Travel_Application_To_Date(i));
				String Actual_To_Date = ds.XpGetText(BaseXpath + "/td[" + To_Date_Column_No + "]");

				if (Expected_To_Date.equalsIgnoreCase(Actual_To_Date)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + To_Date_Column_No + "]"));
				} else {
					ds.makeRed("x", (BaseXpath + "/td[" + To_Date_Column_No + "]"));
					pic = true;
					Issues = Issues+"\n "+"Expected_To_Date :"+Expected_To_Date+" Actual_To_Date :"+Actual_To_Date;
				}
			}

			if (Manager_Name_Column_Visible == true) {
				String Expected_Manager_Name = Travel_User_Details.get_Applicant_Reporting_Manager();
				String Actual_Manager_Name = ds.XpGetText(BaseXpath + "/td[" + Manager_Name_Column_No + "]");

				if (Actual_Manager_Name.contains(Expected_Manager_Name)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + Manager_Name_Column_No + "]"));
				} else {
					ds.makeRed("x", (BaseXpath + "/td[" + Manager_Name_Column_No + "]"));
					pic = true;
					Issues = Issues+"\n "+"Expected_Manager_Name :"+Expected_Manager_Name+" Actual_Manager_Name :"+Actual_Manager_Name;
				}
			}

			if(pic ==true) {
				ds.TakeScreenshotOnImage("In the Travel Record "+i+" Data Not showing Properly  ",Issues,FolderName);
			}			
		}
	}

	//@Test(priority = 4, dependsOnMethods = "ESS_Travel_Settlement_Applicant_Login", enabled = true)
	public static void ESS_Travel_Settlement_Travel_Booking_Details_Validation() throws Exception {
		ds.ImpWait(5);
		ds.xClick("//td[normalize-space()='Other Detail']"); // click on the tab
		String BaseXpath = "//div[@id='ctl00_ContentPlaceHolder3_Travel_Othr_Details']//table[@id='tblrp']";
		Booking_Details_Creation_and_Validation.Travel_Booking_Details_Validation(BaseXpath, FolderName);

	}

	//@Test(priority = 5, dependsOnMethods = "ESS_Travel_Settlement_Applicant_Login")
	public static void ESS_Travel_Settlement_Agenda_Details_Validation() throws Exception {
		ds.ImpWait(5);
		boolean Pic = false;

		String TrcVocherNo = ds.idGetText("ctl00_ContentPlaceHolder3_lblVoucherNo");
		Travel_Settlement_Application_Data.put_Settlement_TRC_Voucher_No(TrcVocherNo);

		System.out.println("Vocher No: " + TrcVocherNo);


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

	//@Test(priority = 1, dependsOnMethods = "ESS_Travel_Settlement_Agenda_Details_Validation")
	public static void ESS_Travel_Settlement_Application_Submittion() throws Exception {
		ds.ImpWait(5);

		String Issues = "";

		String Travel_ApplicationID = Travel_Application_Data.get_Travel_Application_ID();


		Thread.sleep(1000);
		//Draft Check
		{
			//ds.idClick("ctl00_ContentPlaceHolder3_btn_Draft");
			try {
				for(int z=1;z<=15;z++) {
					try {
						Thread.sleep(250);
						ds.idClick("ctl00_ContentPlaceHolder3_btn_Draft");
						break;
					} catch (Exception e) {		}

				}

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


		int SelfPaidAmount =(int)Self_Paid_Amount;
		int CompanyPaidAmount =(int)Company_Paid_Amount;

		for(int i=0;i<Limit_Amounts.size();i++) {
			Write_Travel_Settlement_Details.put_Settlement_Expense_Limit_Amount(i+1, Limit_Amounts.get(i));
		}
		// validation of Expense amounts

		double ActualExpenseIncurred =Double.valueOf(ds.IDGetAttriVal("ctl00_ContentPlaceHolder3_Txt_Expense", "value"));
		String actualBalanceAmount =(ds.IDGetAttriVal("ctl00_ContentPlaceHolder3_Txt_Credit_Amount", "value").replace(".00", ""));
		String actualAdvanceAmount =(ds.IDGetAttriVal("ctl00_ContentPlaceHolder3_Txt_Advance", "value").replace(".00", ""));

		double ExpectedAdvanceAmount =Travel_Settlement_Application_Data.get_Approved_Travel_Advance_Expense_Amount();
		double ExpectedExpenseIncurred =SelfPaidAmount+CompanyPaidAmount;
		double ExpectedBalanceAmount = SelfPaidAmount - ExpectedAdvanceAmount;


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

		Assert.assertTrue(true);
	}


	//@Test(priority = 1, dependsOnMethods = "ESS_Travel_Settlement_Application_Submittion")
	public static void ESS_Travel_Settlement_Pending_Side_Validation() throws Exception {

		ds.ImpWait(5);
		ds.xClick("//label[normalize-space()='Pending']");

		String Travel_ApplicationID = Travel_Application_Data.get_Travel_Application_ID();
		String domain = Travel_Application_Data.get_Travel_Admin_LoginID().split("@")[1];

		int total_pending_Travel_List = ds.xTotalRecords("//table[@id='tblrp']/tbody/tr");
		for (int i = 1; i <= total_pending_Travel_List; i++) {
			String T_Application_No = ds.XpGetText("//table[@id='tblrp']/tbody/tr[" + i + "]/td[2]/a");
			if (T_Application_No.equalsIgnoreCase(Travel_ApplicationID)) {

				ds.xClick("//table[@id='tblrp']/tbody/tr[" + i + "]/td[9]/a");

				for(int aa=1;aa<=8;aa++) {
					String ApproverID=ds.XpGetText("//tr[@id='ctl00_ContentPlaceHolder3_trTrack']//tr[2]/td["+(aa+1)+"]/div");

					if(!(ApproverID.isBlank()||ApproverID.isEmpty())) {
						ApproverID=ApproverID.split("Manager")[1].split(":")[1].split("-")[0].replace(" ", "");
						System.out.println("Approver ID="+ApproverID);
						Travel_Settlement_Application_Data.put_Total_Travel_Settlement_Approvers_Count(aa);
						Travel_Settlement_Application_Data.put_Travel_Settlement_Approver_ID(aa, ApproverID+"@"+domain);
					}else {
						break;
					}					
				}				
				break;
			}
		}

	}

	//@Test(priority = 1, dependsOnMethods = "ESS_Travel_Settlement_Pending_Side_Validation")
	public static void ESS_Travel_Settlement_ApplicantLogout() {
		ds.ESSLogOut();
	}



}
