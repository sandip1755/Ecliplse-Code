package ESS_Travel;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.poi.ss.formula.atp.Switch;
import org.apache.poi.ss.usermodel.Sheet;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.reporters.jq.Main;

import Admin_Side.Applicant_Data_Gathering;
import BaseSetup.DriverSetup;
import CommonClasses.TravelExcelFIleHandler;
import CommonClasses.Travel_Applicant_Details;

public class ESS_Travel_Settlement_Application_Creation {

	public static String UploadImageFile = System.getProperty("user.dir")
			+ ("\\Travel_Files\\Travel_Issues_Pictures\\Testing Upload Files\\Test Upload File.png");

	static String FolderName = "ESS_Travel_Settlement_Application";

	static DriverSetup ds = new DriverSetup();
	static TravelExcelFIleHandler ex = new TravelExcelFIleHandler();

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
		
		ex.TravelAdminFileClose();
		ex.TravelAdvanceFileClose();
		ex.TravelApplicationFileClose();
		ex.TravelHelpDeskFileClose();
		ex.TravelSettlementFileClose();
	}
	
	static double Self_Paid_Amount = 0;
	static double Company_Paid_Amount = 0;
	static List<Double> Limit_Amounts = new ArrayList<Double>();

	
	@Test(priority = 1)
	public static void ESS_Travel_Settlement_Applicant_Login() throws Exception {
		Sheet Application_User_Details = ex.TravelApplicationGetSheet("Application_User_Details");
		ds.ImpWait(4);
		
		/* Applicant_Data_Gathering.Travel_Admin_Login();
		//Applicant_Data_Gathering.collectingExpenseTypeMasterData();
		Applicant_Data_Gathering.User_Applicable_Travel_Expences();
		ds.AdminLogOut();	 */


		String URL = Application_User_Details.getRow(0).getCell(1).getStringCellValue();
		String Applicant_LoginID = Application_User_Details.getRow(1).getCell(1).getStringCellValue();
		ds.getURL(URL);
		ds.idSendkeys("txtusename", Applicant_LoginID);
		ds.idSendkeys("txtpassword", "ultimatixh4m5#");
		ds.idClick("btnlogin");

		try {
			ds.idClick("ctl00_lbtnEss");
		} catch (Exception e) {
		}

		// Closing the Change password pop up
		try {
			ds.EnableIdElement("ctl00_ContentPlaceHolder2_btnclosepopup");
			ds.idClick("ctl00_ContentPlaceHolder2_btnclosepopup");
		} catch (Exception e) {
		}

		ds.xClick("//a[@role='button']");
		ds.xClick("//span[normalize-space()='Travel Details']");
		ds.xClick("//span[normalize-space()='Travel Reimbursement']");
	}

	@Test(priority = 1, dependsOnMethods = "ESS_Travel_Settlement_Applicant_Login")
	public static void ESS_Travel_Settlement_User_Profile_Data_Validation() throws Exception {
		ds.ImpWait(5);
		
		Sheet Travel_Settlement_Application = ex.TravelSettlementGetSheet("Travel_Settlement_Application");

		String Issues = "";

		String Travel_ApplicationID = "";
		try {
			Travel_ApplicationID = Travel_Settlement_Application.getRow(3).getCell(1).getStringCellValue();
		} catch (Exception e) {
			Travel_ApplicationID = String
					.valueOf((int) Travel_Settlement_Application.getRow(3).getCell(1).getNumericCellValue());
		}

		int total_pending_Travel_List = ds.xTotalRecords("//table[@id='tblrp']/tbody/tr");
		for (int i = 1; i <= total_pending_Travel_List; i++) {
			String T_Application_No = ds.XpGetText("//table[@id='tblrp']/tbody/tr[" + i + "]/td[2]/a");
			if (T_Application_No.equalsIgnoreCase(Travel_ApplicationID)) {
				ds.xClick("//table[@id='tblrp']/tbody/tr[" + i + "]/td[2]/a");
				break;
			}
		}

		Sheet SettlementApplication_User_Data = ex.TravelSettlementGetSheet("SettlementApplication_User_Data");
		ds.ImpWait(4);

		// User Profile Data at ApproverSide
		String EmployeeName = ds.idGetText("ctl00_ContentPlaceHolder3_Txt_Emp_Name");
		String EmpType = ds.idGetText("ctl00_ContentPlaceHolder3_lblTypeName");
		String BranchName = ds.idGetText("ctl00_ContentPlaceHolder3_lblBranchName");
		String SubBranch = ds.idGetText("ctl00_ContentPlaceHolder3_lblSubBranchName");
		String Designation = ds.idGetText("ctl00_ContentPlaceHolder3_lblDesigName");
		String Department = ds.idGetText("ctl00_ContentPlaceHolder3_lblDeptName");
		String Grade = ds.idGetText("ctl00_ContentPlaceHolder3_lblGradeName");
		
		/*	String Band = ds.idGetText("ctl00_ContentPlaceHolder3_lblBandName");		
		String BussSegment = ds.idGetText("ctl00_ContentPlaceHolder3_lblSegmentName");
		String VerticalName = ds.idGetText("ctl00_ContentPlaceHolder3_lblVerticalName");
		String SubVerticalName = ds.idGetText("ctl00_ContentPlaceHolder3_lblSubVerticalName");
		String Category = ds.idGetText("ctl00_ContentPlaceHolder3_lblCatName");	*/
		
		String TravelApprovalDate = ds.idGetText("ctl00_ContentPlaceHolder3_txtdate");

		// Expected User Profile Data		
		String Exp_EmployeeName = Travel_Applicant_Details.get_Applicant_User_Name();
		//String Exp_ReportingMangerName = Travel_Applicant_Details.get_Applicant_Reporting_Manager();
		String Exp_BranchName = Travel_Applicant_Details.get_Applicant_Branch_Name_();
		String Exp_Designation = Travel_Applicant_Details.get_Applicant_Designation();
		String Exp_Department = Travel_Applicant_Details.get_Applicant_Department();
		String Exp_Grade = Travel_Applicant_Details.get_Applicant_Grade();
		String Exp_EmpType = Travel_Applicant_Details.get_Applicant_Employment_Type();
		String Exp_SubBranch = Travel_Applicant_Details.get_Applicant_Sub_Branch();
		/*String Exp_Category = Travel_Applicant_Details.get_Applicant_Category();
		String Exp_Band = Travel_Applicant_Details.get_Applicant_Band();		
		String Exp_BussSegment = Travel_Applicant_Details.get_Applicant_Bussiness_Segment();
		String Exp_VerticalName = Travel_Applicant_Details.get_Applicant_Vertical_Name();
		String Exp_SubVerticalName = Travel_Applicant_Details.get_Applicant_Sub_Vertical_Name(); */
		String Exp_ApprovalDate = Travel_Applicant_Details.get_Applicant_Today_Date();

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
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblSubBranchName");
		} else {
			pic = true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblSubBranchName");
			Issues = Issues + "\n " + ("Exp_BranchName: " + Exp_BranchName + " Actual BranchName: " + BranchName);
		}

		// Designation Validation
		if ((Designation.equalsIgnoreCase(Exp_Designation) && !Designation.isEmpty())
				|| (Exp_Designation.startsWith("--") && Designation.isEmpty())) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblDesigName");
		} else {
			pic = true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblDesigName");
			Issues = Issues + "\n " + ("Exp_Designation: " + Exp_Designation + " Actual Designation: " + Designation);
		}

		// Department Validation
		if ((Department.equalsIgnoreCase(Exp_Department) && !Department.isEmpty()) || (Exp_Department.startsWith("--") && Department.isEmpty())) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblDeptName");
		} else {
			pic = true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblDeptName");
			Issues = Issues + "\n " + ("Exp_Department: " + Exp_Department + " Actual Department: " + Department);
		}

		// Grade Validation
		if ((Grade.equalsIgnoreCase(Exp_Grade) && !Grade.isEmpty())
				|| (Exp_Grade.startsWith("--") && Grade.isEmpty())) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblGradeName");
		} else {
			pic = true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblGradeName");
			Issues = Issues + "\n " + ("Exp_Grade: " + Exp_Grade + " Actual Grade: " + Grade);
		}

		// EmpType Validation
		if ((EmpType.equalsIgnoreCase(Exp_EmpType) && !EmpType.isEmpty())
				|| (Exp_EmpType.startsWith("--") && EmpType.isEmpty())) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblTypeName");
		} else {
			pic = true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblTypeName");
			Issues = Issues + "\n " + ("Expected Type: " + Exp_EmpType + " Actual Type: " + EmpType);
		}
		
		
		/*
		// Band Validation
				if ((Band.equalsIgnoreCase(Exp_Band) && !Band.isEmpty()) || (Exp_Band.startsWith("--") && Band.isEmpty())) {
					ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblBandName");
				} else {
					pic = true;
					ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblBandName");
					Issues = Issues + "\n " + ("Expected Band: " + Exp_Band + " Actual Band: " + Band);
				}

		// BussSegment Validation
		if ((BussSegment.equalsIgnoreCase(Exp_BussSegment) && !BussSegment.isEmpty())
				|| (Exp_BussSegment.startsWith("--") && BussSegment.isEmpty())) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblSegmentName");
		} else {
			pic = true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblSegmentName");
			Issues = Issues + "\n "
					+ ("Expected BussSegment: " + Exp_BussSegment + " Actual BussSegment: " + BussSegment);
		}

		// VerticalName Validation
		if ((VerticalName.equalsIgnoreCase(Exp_VerticalName) && !VerticalName.isEmpty())
				|| (Exp_VerticalName.startsWith("--") && VerticalName.isEmpty())) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblVerticalName");
		} else {
			pic = true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblVerticalName");
			Issues = Issues + "\n "
					+ ("Expected VerticalName: " + Exp_VerticalName + " Actual VerticalName: " + VerticalName);
		}

		// SubVerticalName Validation
		if ((SubVerticalName.equalsIgnoreCase(Exp_SubVerticalName) && !SubVerticalName.isEmpty())
				|| (Exp_SubVerticalName.startsWith("--") && SubVerticalName.isEmpty())) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblSubVerticalName");
		} else {
			pic = true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblSubVerticalName");
			Issues = Issues + "\n " + ("Expected SubVerticalName: " + Exp_SubVerticalName + " Actual SubVerticalName: "
					+ SubVerticalName);
		}

		// Category Validation
		if ((Category.equalsIgnoreCase(Exp_Category) && !Category.isEmpty())
				|| (Exp_Category.startsWith("--") && Category.isEmpty())) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblCatName");
		} else {
			pic = true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblCatName");
			Issues = Issues + "\n " + ("Expected Category: " + Exp_Category + " Actual Category: " + Category);
		}
		
		*/

		// SubBranch Validation
		if ((SubBranch.equalsIgnoreCase(Exp_SubBranch) && !SubBranch.isEmpty())
				|| (Exp_SubBranch.startsWith("--") && SubBranch.isEmpty())) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblSubBranchName");
		} else {
			pic = true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblSubBranchName");
			Issues = Issues + "\n " + ("Expected SubBranch: " + Exp_SubBranch + " Actual SubBranch: " + SubBranch);
		}

		// ApplicationDate Validation
		if (TravelApprovalDate.equalsIgnoreCase(Exp_ApprovalDate)) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_txtdate");
		} else {
			pic = true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_txtdate");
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
		Sheet Travel_Settlement_Application = ex.TravelSettlementGetSheet("Travel_Settlement_Application");
		Sheet SettlementApplication_User_Data = ex.TravelSettlementGetSheet("SettlementApplication_User_Data");
		Sheet Expense_Type_Master = ex.TravelAdminGetSheet("Expense Type Master");
		ds.ImpWait(5);

		double Expected_Travel_Advance_Amount = SettlementApplication_User_Data.getRow(6).getCell(3)
				.getNumericCellValue();
		double Actual_Travel_Advance_Amount = Double
				.valueOf(ds.IDGetAttriVal("ctl00_ContentPlaceHolder3_Txt_Advance", "value"));

		if (Expected_Travel_Advance_Amount == Actual_Travel_Advance_Amount) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Txt_Advance");
		} else {
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_Txt_Advance");
			ds.TakeScreenshotOnImage("Travel Adcance Amount showing Wrong in Settlement Application",
					"Expected_Travel_Advance_Amount: " + Expected_Travel_Advance_Amount
					+ ", Actual_Travel_Advance_Amount: " + Actual_Travel_Advance_Amount,
					FolderName);
		}

		// Excel File Side Cells mapping
		int Expense_Type_ID_Cell = 0;
		int Expense_Type_Cell = 1;
		int City_Cell = 2;
		int Travel_Mode_Cell = 3;
		int For_Date_Cell = 4;
		int From_Time_Cell = 5;
		int To_Time_Cell = 6;
		int Duration_Cell = 7;
		int No_of_Days_Cell = 8;
		int Expense_KM_Cell = 9;
		int Expense_Amount_Cell = 10;
		int Diff_Amount_Cell = 11;
		int Self_Pay_Cell = 12;
		int Comments_Cell = 13;
		int Receipt_Missing_Cell = 14;
		int Guest_Name_Available_Cell = 15;
		int Other_Employee_Available_Cell = 16;
		int GST_Add_Cell = 18;
		int GST_No_Cell = 19;
		int SGST_Amount_Cell = 20;
		int CGST_Amount_Cell = 21;
		int IGST_Amount_Cell = 22;
		int Guest_Name_Cell = 23;
		int Other_Employee_Cell = 24;
		int Limit_Amount_Cell = 25;

		// Expense Page Side Columns mapping
		int Expense_Type_Column = 0;
		int City_Column = 0;
		int Travel_Mode_Column = 0;
		int For_Date_Column = 0;
		int From_Time_Column = 0;
		int To_Time_Column = 0;
		int Duration_Column = 0;
		int No_of_Days_Column = 0;
		int Limit_Amount_Column = 0;
		int Expense_KM_Column = 0;
		int Expense_Amount_Column = 0;
		int Diff_Amount_Column = 0;
		int Self_Pay_Column = 0;
		int Comments_Column = 0;
		int Receipt_Missing_Column = 0;
		int Guest_Name_Column = 0;
		int Other_Employee_Column = 0;
		int Upload_File_Column = 0;
		int Add_Column = 0;
		int Delete_Column = 0;

		// Expense Page Side Columns Visibility
		boolean Expense_Type_Column_Visibile = false;
		boolean City_Column_Visibile = false;
		boolean Travel_Mode_Column_Visibile = false;
		boolean For_Date_Column_Visibile = false;
		boolean From_Time_Column_Visibile = false;
		boolean To_Time_Column_Visibile = false;
		boolean Duration_Column_Visibile = false;
		boolean No_of_Days_Column_Visibile = false;
		boolean Limit_Amount_Column_Visibile = false;
		boolean Expense_KM_Column_Visibile = false;
		boolean Expense_Amount_Column_Visibile = false;
		boolean Diff_Amount_Column_Visibile = false;
		boolean Self_Pay_Column_Visibile = false;
		boolean Comments_Column_Visibile = false;
		boolean Receipt_Missing_Column_Visibile = false;
		boolean Guest_Name_Column_Visibile = false;
		boolean Other_Employee_Column_Visibile = false;
		boolean Add_Column_Visibile = false;
		boolean Delete_Column_Visibile = false;

		// Expense Page Side Columns Enabled
		boolean Travel_Mode_Column_Enabled = false;
		boolean For_Date_Column_Enabled = false;
		boolean From_Time_Column_Enabled = false;
		boolean To_Time_Column_Enabled = false;
		boolean Duration_Column_Enabled = false;
		boolean No_of_Days_Column_Enabled = false;
		boolean Limit_Amount_Column_Enabled = false;
		boolean Expense_KM_Column_Enabled = false;
		boolean Expense_Amount_Column_Enabled = false;
		boolean Diff_Amount_Column_Enabled = false;
		boolean Self_Pay_Column_Enabled = false;
		boolean Comments_Column_Enabled = false;
		boolean Receipt_Missing_Column_Enabled = false;
		boolean Guest_Name_Column_Enabled = false;
		boolean Other_Employee_Column_Enabled = false;
		boolean Upload_File_Column_Enabled = false;
		boolean Add_Column_Enabled = false;
		boolean Delete_Column_Enabled = false;

		int Total_Expenses_Table_Headers = ds
				.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder3_Grv_Other']//tr[1]/th");

		for (int i = 1; i <= Total_Expenses_Table_Headers; i++) {

			String HeaderName = ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder3_Grv_Other']//tr[1]/th[" + i + "]");

			// Storing the Details of Expense Type
			if (HeaderName.contains("Expense Type")) {
				Expense_Type_Column = i;
				Expense_Type_Column_Visibile = true;

			}

			// Storing the Details of City
			if (HeaderName.contains("City")) {
				City_Column = i;
				City_Column_Visibile = true;

			}

			// Storing the Details of Travel Mode
			if (HeaderName.contains("Travel Mode")) {
				Travel_Mode_Column = i;
				Travel_Mode_Column_Visibile = true;
			}

			// Storing the Details of For Date
			if (HeaderName.contains("For Date")) {
				For_Date_Column = i;
				For_Date_Column_Visibile = true;

			}

			// Storing the Details of From Time
			if (HeaderName.contains("From Time")) {
				From_Time_Column = i;
				From_Time_Column_Visibile = true;

			}

			// Storing the Details of To Time
			if (HeaderName.contains("To Time")) {
				To_Time_Column = i;
				To_Time_Column_Visibile = true;

			}

			// Storing the Details of Duration
			if (HeaderName.contains("Duration")) {
				Duration_Column = i;
				Duration_Column_Visibile = true;

			}

			// Storing the Details of No of Days
			if (HeaderName.contains("No of Days")) {
				No_of_Days_Column = i;
				No_of_Days_Column_Visibile = true;

			}

			// Storing the Details of Limit Amount
			if (HeaderName.contains("Limit Amount")) {
				Limit_Amount_Column = i;
				Limit_Amount_Column_Visibile = true;

			}

			// Storing the Details of Expense KM
			if (HeaderName.contains("Expense KM")) {
				Expense_KM_Column = i;
				Expense_KM_Column_Visibile = true;

			}

			// Storing the Details of Expense Amount
			if (HeaderName.contains("Expense Amount")) {
				Expense_Amount_Column = i;
				Expense_Amount_Column_Visibile = true;

			}

			// Storing the Details of Diff Amount
			if (HeaderName.contains("Diff Amount")) {
				Diff_Amount_Column = i;
				Diff_Amount_Column_Visibile = true;

			}

			// Storing the Details of Self Pay
			if (HeaderName.contains("Self Pay")) {
				Self_Pay_Column = i;
				Self_Pay_Column_Visibile = true;

			}

			// Storing the Details of Comments
			if (HeaderName.contains("Comments") || HeaderName.contains("Description") ) {
				Comments_Column = i;
				Comments_Column_Visibile = true;

			}

			// Storing the Details of Receipt Missing
			if (HeaderName.contains("Receipt Missing")) {
				Receipt_Missing_Column = i;
				Receipt_Missing_Column_Visibile = true;

			}

			// Storing the Details of Guest Name
			if (HeaderName.contains("Guest Name")) {
				Guest_Name_Column = i;
				Guest_Name_Column_Visibile = true;

			}

			// Storing the Details of Other-Employee
			if (HeaderName.contains("Other-Employee")) {
				Other_Employee_Column = i;
				Other_Employee_Column_Visibile = true;

			}

			// Storing the Details of
			if (HeaderName.contains("Upload File")) {
				Upload_File_Column = i;

			}

			// Storing the Details of Add
			if (HeaderName.contains("Add")) {
				Add_Column = i;
				Add_Column_Visibile = true;

			}

			// Storing the Details of Delete
			if (HeaderName.contains("Delete")) {
				Delete_Column = i;
				Delete_Column_Visibile = true;

			}
		} // Column data allocation for loop end

		int totalExpeses = (int) Travel_Settlement_Application.getRow(4).getCell(1).getNumericCellValue();
		for (int Creation = 1; Creation <= totalExpeses; Creation++) {

			int row = Creation + 5;// Do not change

			int Expense_Details_ID = (int) Travel_Settlement_Application.getRow(row).getCell(Expense_Type_ID_Cell)
					.getNumericCellValue();
			String Expense_Type = Travel_Settlement_Application.getRow(row).getCell(Expense_Type_Cell)
					.getStringCellValue();
			String City = Travel_Settlement_Application.getRow(row).getCell(City_Cell).getStringCellValue();
			boolean Travel_Mode_Fillup = Travel_Settlement_Application.getRow(row).getCell(Travel_Mode_Cell)
					.getBooleanCellValue();
			String For_Date = Travel_Settlement_Application.getRow(row).getCell(For_Date_Cell).getStringCellValue();
			LocalDateTime From_Time = Travel_Settlement_Application.getRow(row).getCell(From_Time_Cell)
					.getLocalDateTimeCellValue();
			LocalDateTime To_Time = Travel_Settlement_Application.getRow(row).getCell(To_Time_Cell)
					.getLocalDateTimeCellValue();
			double Duration = Travel_Settlement_Application.getRow(row).getCell(Duration_Cell).getNumericCellValue();
			double No_of_Days = Travel_Settlement_Application.getRow(row).getCell(No_of_Days_Cell)
					.getNumericCellValue();
			double Expense_KM = Travel_Settlement_Application.getRow(row).getCell(Expense_KM_Cell)
					.getNumericCellValue();
			double Expense_Amount = Travel_Settlement_Application.getRow(row).getCell(Expense_Amount_Cell)
					.getNumericCellValue();
			boolean Self_Pay = Travel_Settlement_Application.getRow(row).getCell(Self_Pay_Cell).getBooleanCellValue();
			String Comments = Travel_Settlement_Application.getRow(row).getCell(Comments_Cell).getStringCellValue();
			boolean Receipt_Missing = Travel_Settlement_Application.getRow(row).getCell(Receipt_Missing_Cell)
					.getBooleanCellValue();
			boolean Guest_Name_Avaialble = Travel_Settlement_Application.getRow(row).getCell(Guest_Name_Available_Cell)
					.getBooleanCellValue();
			String Guest_Name = Travel_Settlement_Application.getRow(row).getCell(Guest_Name_Cell).getStringCellValue();
			boolean Other_Employee_Avaialble = Travel_Settlement_Application.getRow(row)
					.getCell(Other_Employee_Available_Cell).getBooleanCellValue();
			String Other_Employee = Travel_Settlement_Application.getRow(row).getCell(Other_Employee_Cell)
					.getStringCellValue();
			boolean GST_Add = Travel_Settlement_Application.getRow(row).getCell(GST_Add_Cell).getBooleanCellValue();
			String GST_No = Travel_Settlement_Application.getRow(row).getCell(GST_No_Cell).getStringCellValue();
			double SGST_Amount = Travel_Settlement_Application.getRow(row).getCell(SGST_Amount_Cell)
					.getNumericCellValue();
			double CGST_Amount = Travel_Settlement_Application.getRow(row).getCell(CGST_Amount_Cell)
					.getNumericCellValue();
			double IGST_Amount = Travel_Settlement_Application.getRow(row).getCell(IGST_Amount_Cell)
					.getNumericCellValue();

			// Getting the Given Expense Master data
			int MasterRowNo = 0;
			{
				int Total_Expenses_In_Master = Expense_Type_Master.getLastRowNum();
				for (int find = 1; find <= Total_Expenses_In_Master; find++) {
					String ExpenseName = Expense_Type_Master.getRow(find).getCell(0).getStringCellValue();
					if (Expense_Type.equalsIgnoreCase(ExpenseName)) {
						MasterRowNo = find;
						break;
					}
				}
			}

			// Getting the Expense Master Settings Details
			
			boolean Show_From_Time_Setting = Expense_Type_Master.getRow(MasterRowNo).getCell(1).getBooleanCellValue();
			boolean City_Category_Wise_Setting = Expense_Type_Master.getRow(MasterRowNo).getCell(2)
					.getBooleanCellValue();
			boolean Expense_Amount_Grade_Setting = Expense_Type_Master.getRow(MasterRowNo).getCell(3)
					.getBooleanCellValue();
			boolean Expense_Amount_Designation_Setting = Expense_Type_Master.getRow(MasterRowNo).getCell(4)
					.getBooleanCellValue();
			boolean Add_to_Overlimit_Setting = Expense_Type_Master.getRow(MasterRowNo).getCell(5).getBooleanCellValue();
			boolean Pre_Post_Date_disable_Setting = Expense_Type_Master.getRow(MasterRowNo).getCell(6)
					.getBooleanCellValue();
			boolean Fuel_Rate_Setting = Expense_Type_Master.getRow(MasterRowNo).getCell(7).getBooleanCellValue();
			boolean Paid_Percentage_When_Receipt_Missing_Setting = Expense_Type_Master.getRow(MasterRowNo).getCell(8)
					.getBooleanCellValue();
			boolean Display_Travel_Mode_Setting = Expense_Type_Master.getRow(MasterRowNo).getCell(9)
					.getBooleanCellValue();
			boolean GST_Applicable_Setting = Expense_Type_Master.getRow(MasterRowNo).getCell(10).getBooleanCellValue();
			boolean No_of_Days_Setting = Expense_Type_Master.getRow(MasterRowNo).getCell(11).getBooleanCellValue();
			boolean Guest_Name_Setting = Expense_Type_Master.getRow(MasterRowNo).getCell(12).getBooleanCellValue();
			String Effective_date_Setting = Expense_Type_Master.getRow(MasterRowNo).getCell(13).getStringCellValue();
			String Expense_Limits_Sheet_Name = Expense_Type_Master.getRow(MasterRowNo).getCell(14).getStringCellValue();
			double Paid_Percentage_Value = Expense_Type_Master.getRow(MasterRowNo).getCell(15).getNumericCellValue();

			//// Filling the Travel settlement Application Expense details

			int CurrentFillingRow = 1 + Creation;
			row = Creation + 5;// Do not change
			String BaseXpath = "//table[@id='ctl00_ContentPlaceHolder3_Grv_Other']//tr[" + CurrentFillingRow + "]";

			// Selecting the Expense Type
			if (Expense_Type_Column_Visibile == true) {
				ds.xDropDownSelect(BaseXpath + "/td[" + Expense_Type_Column + "]/select", Expense_Type);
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
					}
				}
				if (Display_Travel_Mode_Setting == false) {
					if (Travel_Mode_Column_Enabled == false) {
						ds.makeGreen("x", BaseXpath + "/td[" + Travel_Mode_Column + "]//select");
					} else {
						ds.makeRed("x", BaseXpath + "/td[" + Travel_Mode_Column + "]//select");
					}
				}
			}

			// Guest_Name_Setting
			if (Guest_Name_Column_Visibile) {
				if (Guest_Name_Setting == true) {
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
			}

			// Other_Employee_Avaialble
			if (Other_Employee_Column_Visibile) {
				if (Other_Employee_Avaialble == true) {
					Other_Employee_Column_Enabled = ds
							.xEnabled(BaseXpath + "/td[" + Other_Employee_Column + "]//select");
					boolean Other_Employee_option_checked = ds.idSeleced("ctl00_ContentPlaceHolder3_chk_multi_emp");
					if (Other_Employee_option_checked == false) {
						ds.idClick("ctl00_ContentPlaceHolder3_chk_multi_emp");
						Other_Employee_option_checked = ds.idSeleced("ctl00_ContentPlaceHolder3_chk_multi_emp");
					}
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
			}

			// Selecting From Date
			if (For_Date_Column_Visibile) {
				ds.xDropDownSelect(BaseXpath + "/td[" + For_Date_Column + "]/select", (For_Date));
			}

			// Show_From_Time_Setting validation
			if (From_Time_Column_Visibile && To_Time_Column_Visibile) {
				From_Time_Column_Enabled = ds.xEnabled(BaseXpath + "/td[" + From_Time_Column + "]/input");
				To_Time_Column_Enabled = ds.xEnabled(BaseXpath + "/td[" + To_Time_Column + "]/input");
				if (From_Time_Column_Enabled == true) {
					if (To_Time_Column_Enabled == true && Show_From_Time_Setting == true) {
						ds.makeGreen("x", BaseXpath + "/td[" + From_Time_Column + "]");
						ds.makeGreen("x", BaseXpath + "/td[" + To_Time_Column + "]");

						ds.xSendkeysTime(BaseXpath + "/td[" + From_Time_Column + "]/input", (From_Time));
						ds.xSendkeysTime(BaseXpath + "/td[" + To_Time_Column + "]/input", (To_Time));
					} else {
						ds.makeRed("x", BaseXpath + "/td[" + From_Time_Column + "]");
						ds.makeRed("x", BaseXpath + "/td[" + To_Time_Column + "]");
					}
				}
				if (From_Time_Column_Enabled == false) {
					if (To_Time_Column_Enabled == false && Show_From_Time_Setting == false) {
						ds.makeGreen("x", BaseXpath + "/td[" + From_Time_Column + "]");
						ds.makeGreen("x", BaseXpath + "/td[" + To_Time_Column + "]");
					} else {
						ds.makeRed("x", BaseXpath + "/td[" + From_Time_Column + "]");
						ds.makeRed("x", BaseXpath + "/td[" + To_Time_Column + "]");
					}
				}
			}

			// No_of_Days_Setting
			if (No_of_Days_Column_Visibile) {
				if (No_of_Days_Setting == true) {
					No_of_Days_Column_Enabled = ds.xEnabled(BaseXpath + "/td[" + No_of_Days_Column + "]/input");
					if (No_of_Days_Column_Enabled == true) {
						ds.makeGreen("x", BaseXpath + "/td[" + No_of_Days_Column + "]");
						ds.xSendkeys(BaseXpath + "/td[" + No_of_Days_Column + "]/input", String.valueOf(No_of_Days));

					} else {
						ds.makeRed("x", BaseXpath + "/td[" + No_of_Days_Column + "]");
					}
				}
				if (No_of_Days_Setting == false) {
					if (No_of_Days_Column_Enabled == false) {
						ds.makeGreen("x", BaseXpath + "/td[" + No_of_Days_Column + "]");
					} else {
						ds.makeRed("x", BaseXpath + "/td[" + No_of_Days_Column + "]");
					}
				}
			}

			// Limit Amounts
			double MaxLimitExpenseAmount = 0;
			double ExpMaxLimitExpenseAmount = 0;

			// Fuel_Rate_Setting
			if (Expense_KM_Column_Visibile) {
				Expense_Amount_Column_Enabled = ds.xEnabled(BaseXpath + "/td[" + Expense_Amount_Column + "]//input[1]");
				Expense_KM_Column_Enabled = ds.xEnabled(BaseXpath + "/td[" + Expense_KM_Column + "]//input[1]");
				if (Fuel_Rate_Setting == true) {

					if (Expense_KM_Column_Enabled == true) {
						ds.makeGreen("x", BaseXpath + "/td[" + Expense_KM_Column + "]");
						ds.xSendkeys(BaseXpath + "/td[" + Expense_KM_Column + "]/input", String.valueOf(Expense_KM));
						Thread.sleep(500);

						MaxLimitExpenseAmount = Double.valueOf(
								ds.XpGetAttriVal(BaseXpath + "/td[" + Limit_Amount_Column + "]/input[2]", "value"));
						ExpMaxLimitExpenseAmount = Get_User_Expense_Limits_for_Travel_Settlemetns
								.Get_User_Expense_Limits(Expense_Type, Expense_Limits_Sheet_Name);

						if (MaxLimitExpenseAmount == ExpMaxLimitExpenseAmount) {
							ds.makeGreen("x", BaseXpath + "/td[" + Expense_Amount_Column + "]");
						} else {
							ds.makeRed("x", BaseXpath + "/td[" + Expense_Amount_Column + "]");
							System.err.println("Showing Max Limit of Expense Amount :" + MaxLimitExpenseAmount);
							System.out.println("Expected Max Limit of Expense Amount :" + ExpMaxLimitExpenseAmount);
						}

					} else {
						ds.makeRed("x", BaseXpath + "/td[" + Expense_KM_Column + "]/input");
					}
				}
				if (Fuel_Rate_Setting == false) {
					if (Expense_KM_Column_Enabled == false && Expense_Amount_Column_Enabled == true) {
						ds.makeGreen("x", BaseXpath + "/td[" + Expense_KM_Column + "]");
						ds.makeGreen("x", BaseXpath + "/td[" + Expense_Amount_Column + "]");
					} else {
						ds.makeRed("x", BaseXpath + "/td[" + Expense_KM_Column + "]");
						ds.makeRed("x", BaseXpath + "/td[" + Expense_Amount_Column + "]");
					}

					ds.xSendkeys(BaseXpath + "/td[" + Expense_Amount_Column + "]//input[1]",
							String.valueOf(Expense_Amount));
				}
			}

			// Expense_Amount_Column_Visibile
			if (Expense_Amount_Column_Visibile == true) {
				MaxLimitExpenseAmount = Double
						.valueOf(ds.XpGetAttriVal(BaseXpath + "/td[" + Limit_Amount_Column + "]/input[2]", "value"));
				ExpMaxLimitExpenseAmount = Get_User_Expense_Limits_for_Travel_Settlemetns
						.Get_User_Expense_Limits(Expense_Type, Expense_Limits_Sheet_Name);

				if (MaxLimitExpenseAmount == ExpMaxLimitExpenseAmount) {
					ds.makeGreen("x", BaseXpath + "/td[" + Limit_Amount_Column + "]");
				} else {
					ds.makeRed("x", BaseXpath + "/td[" + Limit_Amount_Column + "]");
					System.err.println("Showing Max Limit of Expense Amount :" + MaxLimitExpenseAmount);
					System.out.println("Expected Max Limit of Expense Amount :" + ExpMaxLimitExpenseAmount);
				}
			}
			Travel_Settlement_Application.getRow(row).createCell(Limit_Amount_Cell).setCellValue(ExpMaxLimitExpenseAmount);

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
			if (Receipt_Missing_Column_Visibile) {
				if (Receipt_Missing == true) {
					ds.xClick(BaseXpath + "/td[" + Receipt_Missing_Column + "]/input");

					// Paid_Percentage_When_Receipt_Missing_Setting
					if (Paid_Percentage_When_Receipt_Missing_Setting == true) {
						
						String ExpectedPercentagee = "100";
						try {
							ExpectedPercentagee = ds.GetAlertText();
							ds.acceptAlert();
						} catch (Exception e) {
							ds.TakeScreenshotOnImage("Not showing the Deduction Percentage Alert Message for the Expense "+Expense_Type, "Not showing the Deduction Percentage Alert Message for the Expense: "+Expense_Type,FolderName);
						}
							int Percentage = ds.GetNumBeforeSpecialChar(ExpectedPercentagee);

							ExpMaxLimitExpenseAmount = (ExpMaxLimitExpenseAmount / 100) * Percentage;

							System.out.println("Alert Message: " + ExpectedPercentagee);
							System.out.println("Percent: " + Percentage);
							if (!(Percentage == Paid_Percentage_Value)) {
								// add code
							}
						
						
					}
				} else {
					ds.xSendFile(BaseXpath + "/td[" + Upload_File_Column + "]//input[1]", UploadImageFile);
				}
			}

			// Add_to_Overlimit_Setting
			if (Add_to_Overlimit_Setting == true) {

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
			// Click on Add Button
			ds.xClick(BaseXpath + "/td[" + Add_Column + "]//img");

			Thread.sleep(500);

			double Total_Amount = Double
					.valueOf(ds.XpGetText(BaseXpath + "/td[" + Expense_Amount_Column + "]//span[1]"));

			if (Self_Pay == true) {
				Self_Paid_Amount = Self_Paid_Amount + Total_Amount;
			} else {
				Company_Paid_Amount = Company_Paid_Amount + Total_Amount;
			}

			// Difference Amount Validation
			double Diff_Amount = Double.valueOf(ds.XpGetText(BaseXpath + "/td[" + Diff_Amount_Column + "]//span[1]"));
			Travel_Settlement_Application.getRow(row).createCell(Diff_Amount_Cell).setCellValue(Diff_Amount);

			double Exp_Diff_Ammount = ExpMaxLimitExpenseAmount - Total_Amount;

			if (Diff_Amount == Exp_Diff_Ammount) {
				ds.makeGreen("x", (BaseXpath + "/td[" + Diff_Amount_Column + "]//span[1]"));
			} else {
				ds.makeRed("x", (BaseXpath + "/td[" + Diff_Amount_Column + "]//span[1]"));

				String Issues="";
				
				Issues=Issues+"\n "+("Paid_Percentage_When_Receipt_Missing_Setting : "+ Paid_Percentage_When_Receipt_Missing_Setting);
				Issues=Issues+"\n "+("Paid_Percentage_Value : " + Paid_Percentage_Value);
				Issues=Issues+"\n "+("Expected Limit Amount : " + ExpMaxLimitExpenseAmount);
				Issues=Issues+"\n "+("Actual Limit Amount : " + MaxLimitExpenseAmount);
				Issues=Issues+"\n "+("Expected Difference Amount : " + Exp_Diff_Ammount);
				Issues=Issues+"\n "+("Actual Difference Amount : " + Diff_Amount);
				ds.TakeScreenshotOnImage("Limit Amount showing wrong in "+Expense_Type+" Expense_Type ",Issues, FolderName);
				
			}

			// TODO Duration validation
			if (Duration_Column_Visibile && From_Time_Column_Enabled && To_Time_Column_Enabled) {

			}
		}


		Travel_Settlement_Application.getRow(0).createCell(1).setCellValue(Self_Paid_Amount);
		Travel_Settlement_Application.getRow(1).createCell(1).setCellValue(Company_Paid_Amount);

		System.out.println("Self Paid Amount :" + Self_Paid_Amount);
		System.out.println("Company Paid Amount :" + Company_Paid_Amount);
		System.out.println("Total Expense Incurred Amount :" + (Self_Paid_Amount + Company_Paid_Amount));


		ex.TravelSettlementFileWrite();
	}

	@Test(priority = 3, dependsOnMethods = "ESS_Travel_Settlement_Applicant_Login", enabled = true)
	public static void ESS_Travel_Settlement_Travel_Details_Validation() throws Exception {
		Sheet Travel_Application = ex.TravelApplicationGetSheet("Travel_Application");
		Sheet Travel_Settlement_Application = ex.TravelSettlementGetSheet("Travel_Settlement_Application");
		Sheet SettlementApplication_User_Data = ex.TravelSettlementGetSheet("SettlementApplication_User_Data");
		Sheet Applicant_Travel_Details = ex.TravelSettlementGetSheet("Applicant_Travel_Details");
		ds.ImpWait(5);
		int Country_Cell_No = 1;
		int SO_No_From_To_Place_Cell_No = 2;
		int From_State_Cell_No = 3;
		int From_City_Cell_No = 4;
		int To_State_Cell_No = 5;
		int To_City_Cell_No = 6;
		int Reason_Cell_No = 7;
		int Project_Cell_No = 8;
		int Purpose_Company_Name_Cell_No = 9;
		int Instruct_By_Cell_No = 10;
		int Departure_Date_Cell_No = 11;
		int To_Date_Cell_No = 14;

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

			int Excel_Row = i + 2;

			String BaseXpath = ("(//table[@id='tblrp'])[1]//tr[" + (i) + "]");

			if (Application_Code_Column_Visible == true) {
				String Expected_Application_Code = Travel_Settlement_Application.getRow(3).getCell(1)
						.getStringCellValue();
				String Actual_Application_Code = ds.XpGetText(BaseXpath + "/td[" + Application_Code_Column_No + "]");

				if (Expected_Application_Code.equalsIgnoreCase(Actual_Application_Code)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + Application_Code_Column_No + "]"));
				} else {
					ds.makeRed("x", (BaseXpath + "/td[" + Application_Code_Column_No + "]"));
				}
			}

			if (Country_Column_Visible == true) {
				String Expected_Country = Travel_Application.getRow(Excel_Row).getCell(Country_Cell_No)
						.getStringCellValue();
				String Actual_Country = ds.XpGetText(BaseXpath + "/td[" + Country_Column_No + "]");
				Applicant_Travel_Details.getRow(i + 2).createCell(Country_Cell_No).setCellValue(Actual_Country);
				if (Expected_Country.equalsIgnoreCase(Actual_Country)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + Country_Column_No + "]"));
				} else {
					ds.makeRed("x", (BaseXpath + "/td[" + Country_Column_No + "]"));
				}
			}

			if (SO_No_From_To_Place_Column_Visible == true) {
				String Expected_SO_No_From_To_Place = Travel_Application.getRow(Excel_Row)
						.getCell(SO_No_From_To_Place_Cell_No).getStringCellValue();
				String Actual_SO_No_From_To_Place = ds
						.XpGetText(BaseXpath + "/td[" + SO_No_From_To_Place_Column_No + "]");
				Applicant_Travel_Details.getRow(i + 2).createCell(SO_No_From_To_Place_Cell_No)
				.setCellValue(Actual_SO_No_From_To_Place);

				if (Expected_SO_No_From_To_Place.equalsIgnoreCase(Actual_SO_No_From_To_Place)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + SO_No_From_To_Place_Column_No + "]"));
				} else {
					ds.makeRed("x", (BaseXpath + "/td[" + SO_No_From_To_Place_Column_No + "]"));
				}
			}

			if (From_State_Column_Visible == true) {
				String Expected_From_State = Travel_Application.getRow(Excel_Row).getCell(From_State_Cell_No)
						.getStringCellValue();
				String Actual_From_State = ds.XpGetText(BaseXpath + "/td[" + From_State_Column_No + "]");
				Applicant_Travel_Details.getRow(i + 2).createCell(From_State_Cell_No).setCellValue(Actual_From_State);

				if (Expected_From_State.equalsIgnoreCase(Actual_From_State)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + From_State_Column_No + "]"));
				} else {
					ds.makeRed("x", (BaseXpath + "/td[" + From_State_Column_No + "]"));
				}
			}

			if (From_City_Column_Visible == true) {
				String Expected_From_City = Travel_Application.getRow(Excel_Row).getCell(From_City_Cell_No)
						.getStringCellValue();
				String Actual_From_City = ds.XpGetText(BaseXpath + "/td[" + From_City_Column_No + "]");
				Applicant_Travel_Details.getRow(i + 2).createCell(From_City_Cell_No).setCellValue(Actual_From_City);

				if (Expected_From_City.equalsIgnoreCase(Actual_From_City)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + From_City_Column_No + "]"));
				} else {
					ds.makeRed("x", (BaseXpath + "/td[" + From_City_Column_No + "]"));
				}
			}

			if (To_State_Column_Visible == true) {
				String Expected_To_State = Travel_Application.getRow(Excel_Row).getCell(To_State_Cell_No)
						.getStringCellValue();
				String Actual_To_State = ds.XpGetText(BaseXpath + "/td[" + To_State_Column_No + "]");
				Applicant_Travel_Details.getRow(i + 2).createCell(To_State_Cell_No).setCellValue(Actual_To_State);

				if (Expected_To_State.equalsIgnoreCase(Actual_To_State)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + To_State_Column_No + "]"));
				} else {
					ds.makeRed("x", (BaseXpath + "/td[" + To_State_Column_No + "]"));
				}
			}

			if (To_City_Column_Visible == true) {
				String Expected_To_City = Travel_Application.getRow(Excel_Row).getCell(To_City_Cell_No)
						.getStringCellValue();
				String Actual_To_City = ds.XpGetText(BaseXpath + "/td[" + To_City_Column_No + "]");
				Applicant_Travel_Details.getRow(i + 2).createCell(To_City_Cell_No).setCellValue(Actual_To_City);

				if (Expected_To_City.equalsIgnoreCase(Actual_To_City)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + To_City_Column_No + "]"));
				} else {
					ds.makeRed("x", (BaseXpath + "/td[" + To_City_Column_No + "]"));
				}
			}

			if (Reason_Column_Visible == true) {
				String Expected_Reason = Travel_Application.getRow(Excel_Row).getCell(Reason_Cell_No)
						.getStringCellValue();
				String Actual_Reason = ds.XpGetText(BaseXpath + "/td[" + Reason_Column_No + "]");
				Applicant_Travel_Details.getRow(i + 2).createCell(Reason_Cell_No).setCellValue(Actual_Reason);

				if (Expected_Reason.equalsIgnoreCase(Actual_Reason)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + Reason_Column_No + "]"));
				} else {
					ds.makeRed("x", (BaseXpath + "/td[" + Reason_Column_No + "]"));
				}
			}

			if (Project_Column_Visible == true) {
				String Expected_Project = Travel_Application.getRow(Excel_Row).getCell(Project_Cell_No)
						.getStringCellValue();
				String Actual_Project = ds.XpGetText(BaseXpath + "/td[" + Project_Column_No + "]");
				Applicant_Travel_Details.getRow(i + 2).createCell(Project_Cell_No).setCellValue(Actual_Project);

				if (Expected_Project.equalsIgnoreCase(Actual_Project)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + Project_Column_No + "]"));
				} else {
					ds.makeRed("x", (BaseXpath + "/td[" + Project_Column_No + "]"));
				}
			}

			if (Purpose_Company_Name_Column_Visible == true) {
				String Expected_Purpose_Company_Name = Travel_Application.getRow(Excel_Row)
						.getCell(Purpose_Company_Name_Cell_No).getStringCellValue();
				String Actual_Purpose_Company_Name = ds
						.XpGetText(BaseXpath + "/td[" + Purpose_Company_Name_Column_No + "]");
				Applicant_Travel_Details.getRow(i + 2).createCell(Purpose_Company_Name_Cell_No)
				.setCellValue(Actual_Purpose_Company_Name);

				if (Expected_Purpose_Company_Name.equalsIgnoreCase(Actual_Purpose_Company_Name)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + Purpose_Company_Name_Column_No + "]"));
				} else {
					ds.makeRed("x", (BaseXpath + "/td[" + Purpose_Company_Name_Column_No + "]"));
				}
			}

			if (Instruct_By_Column_Visible == true) {
				String Expected_Instruct_By = Travel_Application.getRow(Excel_Row).getCell(Instruct_By_Cell_No)
						.getStringCellValue();
				String Actual_Instruct_By = ds.XpGetText(BaseXpath + "/td[" + Instruct_By_Column_No + "]");
				Applicant_Travel_Details.getRow(i + 2).createCell(Instruct_By_Cell_No).setCellValue(Actual_Instruct_By);

				if (Expected_Instruct_By.equalsIgnoreCase(Actual_Instruct_By)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + Instruct_By_Column_No + "]"));
				} else {
					ds.makeRed("x", (BaseXpath + "/td[" + Instruct_By_Column_No + "]"));
				}
			}

			if (Departure_Date_Column_Visible == true) {
				String Expected_Departure_Date = ds.DateToString(
						Travel_Application.getRow(Excel_Row).getCell(Departure_Date_Cell_No).getDateCellValue());
				String Actual_Departure_Date = ds.XpGetText(BaseXpath + "/td[" + Departure_Date_Column_No + "]");
				Applicant_Travel_Details.getRow(i + 2).createCell(Departure_Date_Cell_No)
				.setCellValue(Actual_Departure_Date);

				if (Expected_Departure_Date.equalsIgnoreCase(Actual_Departure_Date)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + Departure_Date_Column_No + "]"));
				} else {
					ds.makeRed("x", (BaseXpath + "/td[" + Departure_Date_Column_No + "]"));
				}
			}

			if (To_Date_Column_Visible == true) {
				String Expected_To_Date = ds
						.DateToString(Travel_Application.getRow(Excel_Row).getCell(To_Date_Cell_No).getDateCellValue());
				String Actual_To_Date = ds.XpGetText(BaseXpath + "/td[" + To_Date_Column_No + "]");
				Applicant_Travel_Details.getRow(i + 2).createCell(To_Date_Cell_No).setCellValue(Actual_To_Date);

				if (Expected_To_Date.equalsIgnoreCase(Actual_To_Date)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + To_Date_Column_No + "]"));
				} else {
					ds.makeRed("x", (BaseXpath + "/td[" + To_Date_Column_No + "]"));
				}
			}

			if (Manager_Name_Column_Visible == true) {
				String Expected_Manager_Name = SettlementApplication_User_Data.getRow(4).getCell(15)
						.getStringCellValue();
				String Actual_Manager_Name = ds.XpGetText(BaseXpath + "/td[" + Manager_Name_Column_No + "]");

				if (Actual_Manager_Name.contains(Expected_Manager_Name)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + Manager_Name_Column_No + "]"));
				} else {
					ds.makeRed("x", (BaseXpath + "/td[" + Manager_Name_Column_No + "]"));
				}
			}
		}

		ex.TravelSettlementFileWrite();
	}

	@Test(priority = 4, dependsOnMethods = "ESS_Travel_Settlement_Applicant_Login", enabled = true)
	public static void ESS_Travel_Settlement_Travel_Booking_Details_Validation() throws Exception {
		ds.ImpWait(5);
		Sheet Travel_Application = ex.TravelApplicationGetSheet("Travel_Application");
		Sheet Applicant_Travel_Details = ex.TravelSettlementGetSheet("Applicant_Travel_Details");

		// Applicant side Booking details Column Starts From
		int ApplicantBookingDetailsRow = 15;
		int TotalBookingDetails = 0;

		// Applicant Excel data cell numbers
		int Travel_SNo_MapCell = 0;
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
		int Xpath_Of_The_Record_Cell = 18;
		int Xpath_Of_The_Booking_Details_Cell = 19;

		int Booking_Detai_Column_No = 0;

		ds.xClick("//span[@class='tab-title'][normalize-space()='Travel Details']"); // click on the tab

		int Total_Travel_Details_Table_Headers = ds.xTotalRecords("(//table[@id='tblrp'])[1]//th");

		for (int i = 1; i <= Total_Travel_Details_Table_Headers; i++) {

			String HeaderName = ds.XpGetText("(//table[@id='tblrp'])[1]//th[" + i + "]/a");

			if (HeaderName.contains("Booking Detai")) {
				Booking_Detai_Column_No = i;
			}
		}

		int Total_Travel_Details_In_Table = ds.xTotalRecords("(//table[@id='tblrp'])[1]//tr") - 1;
		for (int i = 1; i <= Total_Travel_Details_In_Table; i++) {

			String Issues = "";
			boolean pic = false;
			String Booking_Details_Test_Result = "";

			// Closing the Existing opened Travel booking details window
			try {
				ds.xClick("//button[@type='button']");
				Thread.sleep(250);
			} catch (Exception e) {
			}

			ds.xClick("(//table[@id='tblrp'])[1]//tr[" + i + "]/td[" + Booking_Detai_Column_No + "]//img");

			// getting the total Booking details in the Applicant Excel File
			int totalBokingDetailsInExcelFile = (int) Travel_Application.getRow(14).getCell(1).getNumericCellValue();

			boolean Booking_Details_Found = false;

			for (int a = 1; a <= totalBokingDetailsInExcelFile; a++) {
				int TravelMap = (int) Travel_Application.getRow(15 + a).getCell(Travel_SNo_MapCell)
						.getNumericCellValue();

				if (TravelMap == i) {

					String Expected_Mode = Travel_Application.getRow(15 + a).getCell(ModeCell).getStringCellValue();
					String Expected_OuterDescription = Travel_Application.getRow(15 + a).getCell(Outer_DescriptionCell)
							.getStringCellValue();
					boolean Booking_Details_Availability = Travel_Application.getRow(15 + a)
							.getCell(Booking_Details_AvailabilityCell).getBooleanCellValue();
					String Xpath_Of_The_Record = "";
					String Xpath_Of_The_Booking_Details = null;

					String Actual_Mode = "";
					String Actual_OuterDescription = "";

					String BaseXpath = "//div[@id='ctl00_ContentPlaceHolder3_Travel_Othr_Details']//table[@id='tblrp']/tbody/tr";

					// Finding the Xpath with matching details
					for (int xfind = 2; xfind <= ds.xTotalRecords(BaseXpath); xfind++) {
						ds.ImpWait(0);
						try {
							Xpath_Of_The_Record = BaseXpath + "[" + (xfind) + "]";
							Xpath_Of_The_Booking_Details = BaseXpath + "[" + (xfind + 1) + "]";
							Actual_Mode = ds.XpGetText(Xpath_Of_The_Record + "/td[3]");
							Actual_OuterDescription = ds.XpGetText(Xpath_Of_The_Record + "/td[4]");
						} catch (Exception e) {
						}

						if (Actual_Mode.equalsIgnoreCase(Expected_Mode)
								&& Actual_OuterDescription.contains(Expected_OuterDescription)) {
							Booking_Details_Found = true;
							ds.makeGreen("x", Xpath_Of_The_Record + "/td[3]");
							ds.makeGreen("x", Xpath_Of_The_Record + "/td[4]");
							break;
						} else {
							Booking_Details_Found = false;
						}
					}

					// Started Comparing the data if Booking details was Found
					if (Booking_Details_Found == true) {
						ds.ImpWait(3);

						// Storing the booking details in the applicant side
						ApplicantBookingDetailsRow++;
						TotalBookingDetails++;

						boolean BookingDetailsValidation = false;

						//// Booking details validations if false
						if (Booking_Details_Availability == false) {
							boolean bookingDetailsOff = ds
									.xDisplayed((Xpath_Of_The_Booking_Details + "//tr[1]/td[" + 5 + "]/span[2]"));
							if (bookingDetailsOff == true) {
								ds.makeRed("x", Xpath_Of_The_Booking_Details);
								BookingDetailsValidation = false;
								Issues = Issues + "\n " + ("Not added the booking details in " + i
										+ " travel record for " + Actual_Mode
										+ " Travel Mode Details, but still showing the booking details In Settlement Application side ");
								Booking_Details_Test_Result = ("Failed, Showing the Details");

							} else {
								Booking_Details_Test_Result = ("Passed, Not Showing the Details");
							}
						}

						if (Booking_Details_Availability == true) {
							boolean bookingDetailsOff = ds
									.xDisplayed((Xpath_Of_The_Booking_Details + "//tr[1]/td[" + 5 + "]/span[2]"));
							if (bookingDetailsOff == true) {
								ds.makeGreen("x", Xpath_Of_The_Booking_Details);
								BookingDetailsValidation = true;
								Booking_Details_Test_Result = ("Passed, Showing the Details");

							} else {
								ds.makeRed("x", Xpath_Of_The_Record);
								Issues = Issues + "\n " + ("added the booking details in " + i + " travel record for "
										+ Actual_Mode
										+ " Travel Mode Details, but Not showing the booking details in the Settlement Application side ");
								Booking_Details_Test_Result = ("Failed, Not Showing the Details");
							}
						}

						// All Actual Values
						String Actual_ToPlace_HotelName = "";
						String Actual_FromPlace_HotelCity = "";
						String Actual_BookingDate_DepartureDate_HotelCheckInDate = "";
						String Actual_HotelCheckOutDate = "";
						int Actual_NoOfperson = 0;
						String Actual_Remarks = "";
						String Actual_HotelEarlyCheckIn = "";
						String Actual_HotelEarlyCheckOut = "";
						String Actual_HotelEarlyCheckInTime = "";
						String Actual_HotelEarlyCheckOutTime = "";
						String Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo = "";
						String Actual_DropAddress_BusNo_TrainNo_Description = "";

						// If validation is true then it will validate the booking details
						if (BookingDetailsValidation == true) {
							pic = false;
							// Booking Details Validation
							String BookingMode = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr/td[1]");

							String bookingMode = "";

							if (BookingMode.contains("Cab")) {
								bookingMode = "Cab";
							} else if (BookingMode.contains("Auto")) {
								bookingMode = "Auto";
							} else if (BookingMode.contains("Bus")) {
								bookingMode = "Bus";
							} else if (BookingMode.contains("Train")) {
								bookingMode = "Train";
							} else if (BookingMode.contains("Hotel")) {
								bookingMode = "Hotel";
							} else if (BookingMode.contains("Flight")) {
								bookingMode = "Flight";
							} else if (BookingMode.contains("Other")) {
								bookingMode = "Other";
							}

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
									ds.TakeScreenshotOnImage("In " + i + " Travel records the booking details for "+ bookingMode + " was not showing Properly", Issues, FolderName);
									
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
									ds.TakeScreenshotOnImage("In " + i + " Travel records the booking details for "+ bookingMode + " was not showing Properly", Issues, FolderName);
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
									ds.TakeScreenshotOnImage("In " + i + " Travel records the booking details for "+ bookingMode + " was not showing Properly", Issues, FolderName);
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
									ds.TakeScreenshotOnImage("In " + i + " Travel records the booking details for "+ bookingMode + " was not showing Properly", Issues, FolderName);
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
								
								ds.TakeScreenshotOnImage("In " + i + " Travel records the booking details for "+ bookingMode + " was not showing Properly", Issues, FolderName);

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
									
									ds.TakeScreenshotOnImage("In " + i + " Travel records the booking details for "+ bookingMode + " was not showing Properly", Issues, FolderName);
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
									
									if(TabName.contains("Auto No")) {
										DropAddress_BusNo_TrainNo_AutoNo_DescriptionColumn=TabDetail;
										DropAddress_BusNo_TrainNo_AutoNo_Description_Visible = true;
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
									ds.TakeScreenshotOnImage("In " + i + " Travel records the booking details for "+ bookingMode + " was not showing Properly", Issues, FolderName);
								}
								
								break;
							}

							}
						}

						//// Storing the Booking details in Approver Excel File
						Applicant_Travel_Details.getRow(14).createCell(1).setCellValue(TotalBookingDetails);
						Applicant_Travel_Details.createRow(ApplicantBookingDetailsRow);

						Applicant_Travel_Details.getRow(ApplicantBookingDetailsRow).createCell(ModeCell)
						.setCellValue(Actual_Mode);
						Applicant_Travel_Details.getRow(ApplicantBookingDetailsRow).createCell(Outer_DescriptionCell)
						.setCellValue(Actual_OuterDescription);
						Applicant_Travel_Details.getRow(ApplicantBookingDetailsRow)
						.createCell(Booking_Details_AvailabilityCell).setCellValue(Booking_Details_Test_Result);

						try {
							Applicant_Travel_Details.getRow(ApplicantBookingDetailsRow)
							.createCell(FromPlace_HotelCityCell).setCellValue(Actual_FromPlace_HotelCity);
						} catch (Exception e) {
						}

						try {
							Applicant_Travel_Details.getRow(ApplicantBookingDetailsRow)
							.createCell(ToPlace_HotelNameCell).setCellValue(Actual_FromPlace_HotelCity);
						} catch (Exception e) {
						}

						try {
							Applicant_Travel_Details.getRow(ApplicantBookingDetailsRow)
							.createCell(BookingDate_DepartureDate_HotelCheckInDateCell)
							.setCellValue(Actual_BookingDate_DepartureDate_HotelCheckInDate);
						} catch (Exception e) {
						}

						try {
							Applicant_Travel_Details.getRow(ApplicantBookingDetailsRow)
							.createCell(HotelCheckOutDateCell).setCellValue(Actual_HotelCheckOutDate);
						} catch (Exception e) {
						}

						try {
							Applicant_Travel_Details.getRow(ApplicantBookingDetailsRow)
							.createCell(PickUpAddress_BusName_TrainName_AirlineName_BillNoCell)
							.setCellValue(Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo);
						} catch (Exception e) {
						}

						try {
							Applicant_Travel_Details.getRow(ApplicantBookingDetailsRow)
							.createCell(DropAddress_BusNo_TrainNo_DescriptionCell)
							.setCellValue(Actual_DropAddress_BusNo_TrainNo_Description);
						} catch (Exception e) {
						}

						try {
							Applicant_Travel_Details.getRow(ApplicantBookingDetailsRow).createCell(NoOfpersonCell)
							.setCellValue(Actual_NoOfperson);
						} catch (Exception e) {
						}

						try {
							Applicant_Travel_Details.getRow(ApplicantBookingDetailsRow).createCell(RemarksCell)
							.setCellValue(Actual_Remarks);
						} catch (Exception e) {
						}

						try {
							Applicant_Travel_Details.getRow(ApplicantBookingDetailsRow)
							.createCell(HotelEarlyCheckInCell).setCellValue(Actual_HotelEarlyCheckIn);
						} catch (Exception e) {
						}

						try {
							Applicant_Travel_Details.getRow(ApplicantBookingDetailsRow)
							.createCell(HotelEarlyCheckInTimeCell).setCellValue(Actual_HotelEarlyCheckInTime);
						} catch (Exception e) {
						}

						try {
							Applicant_Travel_Details.getRow(ApplicantBookingDetailsRow)
							.createCell(HotelEarlyCheckOutCell).setCellValue(Actual_HotelEarlyCheckOut);
						} catch (Exception e) {
						}

						try {
							Applicant_Travel_Details.getRow(ApplicantBookingDetailsRow)
							.createCell(HotelEarlyCheckOutTimeCell).setCellValue(Actual_HotelEarlyCheckOutTime);
						} catch (Exception e) {
						}

						try {
							Applicant_Travel_Details.getRow(ApplicantBookingDetailsRow)
							.createCell(Xpath_Of_The_Record_Cell).setCellValue(Xpath_Of_The_Record);
						} catch (Exception e) {
						}

						try {
							Applicant_Travel_Details.getRow(ApplicantBookingDetailsRow)
							.createCell(Xpath_Of_The_Booking_Details_Cell)
							.setCellValue(Xpath_Of_The_Booking_Details);
						} catch (Exception e) {
						}

					}
				}
			}

			if (pic == true) {
				ds.TakeScreenshotOnImage(
						"In " + i + " Travel records the booking details was showing Wrong in Settlement Application ",
						Issues, FolderName);
			}
		}

		// Closing the Existing opened Travel booking details window
		try {
			ds.xClick("//button[@type='button']");
			Thread.sleep(250);
		} catch (Exception e) {
		}

		
		ex.TravelSettlementFileWrite();
	}

	@Test(priority = 5, dependsOnMethods = "ESS_Travel_Settlement_Applicant_Login")
	public static void ESS_Travel_Settlement_Agenda_Details_Validation() throws Exception {
		Sheet Travel_Application = ex.TravelApplicationGetSheet("Travel_Application");
		Sheet Travel_Settlement_Application = ex.TravelSettlementGetSheet("Travel_Settlement_Application");
		ds.ImpWait(5);
		boolean Pic = false;

		String TrcVocherNo = ds.idGetText("ctl00_ContentPlaceHolder3_lblVoucherNo");

		System.out.println("Vocher No: " + TrcVocherNo);

		Travel_Settlement_Application.getRow(2).createCell(1).setCellValue(TrcVocherNo);

		
		ds.xClick("//td[normalize-space()='Agenda Details']");

		{
			String Actual_Agenda_1 = ds.idGetText("ctl00_ContentPlaceHolder3_txt_Tour_Agenda");
			String Actual_Agenda_2 = ds.idGetText("ctl00_ContentPlaceHolder3_Txt_bus_app");
			String Actual_Agenda_3 = ds.idGetText("ctl00_ContentPlaceHolder3_txt_KRA");

			String Expected_Agenda_1 = Travel_Application.getRow(9).getCell(17).getStringCellValue();
			String Expected_Agenda_2 = Travel_Application.getRow(9).getCell(18).getStringCellValue();
			String Expected_Agenda_3 = Travel_Application.getRow(9).getCell(19).getStringCellValue();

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

		String Tour_Agenda_Actual = Travel_Settlement_Application.getRow(3).getCell(4).getStringCellValue();
		String Business_Appointment_Actual = Travel_Settlement_Application.getRow(3).getCell(5).getStringCellValue();
		String Tour_Appointment_Actual = Travel_Settlement_Application.getRow(3).getCell(6).getStringCellValue();

		ds.idSendkeys("ctl00_ContentPlaceHolder3_Txt_tour_Actual", Tour_Agenda_Actual);
		ds.idSendkeys("ctl00_ContentPlaceHolder3_Txt_bus_Actual", Business_Appointment_Actual);
		ds.idSendkeys("ctl00_ContentPlaceHolder3_Txt_AA_Actual", Tour_Appointment_Actual);

		ex.TravelSettlementFileWrite();
		
	}

	@Test(priority = 1, dependsOnMethods = "ESS_Travel_Settlement_Agenda_Details_Validation")
	public static void ESS_Travel_Settlement_Application_Submittion() throws Exception {
		ds.ImpWait(5);
		Sheet Travel_Settlement_Application = ex.TravelSettlementGetSheet("Travel_Settlement_Application");
		Sheet SettlementApplication_User_Data = ex.TravelSettlementGetSheet("SettlementApplication_User_Data");

		String Issues = "";

		String Travel_ApplicationID = "";
		try {
			Travel_ApplicationID = Travel_Settlement_Application.getRow(3).getCell(1).getStringCellValue();
		} catch (Exception e) {
			Travel_ApplicationID = String
					.valueOf((int) Travel_Settlement_Application.getRow(3).getCell(1).getNumericCellValue());
		}

		//		Travel_Settlement_Application.getRow(0).createCell(1).setCellValue(Self_Paid_Amount);
		//		Travel_Settlement_Application.getRow(1).createCell(1).setCellValue(Company_Paid_Amount);

		Travel_Settlement_Application.getRow(0).createCell(1).setCellValue(Self_Paid_Amount);
		Travel_Settlement_Application.getRow(1).createCell(1).setCellValue(Company_Paid_Amount);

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
			Travel_Settlement_Application.getRow(6+i).createCell(25).setCellValue(Limit_Amounts.get(i));
		}
		// validation of Expense amounts

		double ActualExpenseIncurred =Double.valueOf(ds.IDGetAttriVal("ctl00_ContentPlaceHolder3_Txt_Expense", "value"));
		String actualBalanceAmount =(ds.IDGetAttriVal("ctl00_ContentPlaceHolder3_Txt_Credit_Amount", "value").replace(".00", ""));
		String actualAdvanceAmount =(ds.IDGetAttriVal("ctl00_ContentPlaceHolder3_Txt_Advance", "value").replace(".00", ""));

		int ExpectedAdvanceAmount =(int)SettlementApplication_User_Data.getRow(6).getCell(3).getNumericCellValue();		
		int ExpectedExpenseIncurred =SelfPaidAmount+CompanyPaidAmount;
		int ExpectedBalanceAmount = SelfPaidAmount - ExpectedAdvanceAmount;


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
		ex.TravelSettlementFileWrite();

	}


	@Test(priority = 1, dependsOnMethods = "ESS_Travel_Settlement_Application_Submittion")
	public static void ESS_Travel_Settlement_Pending_Side_Validation() throws Exception {
		
		Sheet Travel_Settlement_Application = ex.TravelSettlementGetSheet("Travel_Settlement_Application");
		Sheet SettlementApplication_User_Data = ex.TravelSettlementGetSheet("SettlementApplication_User_Data");
		Sheet Application_User_Details = ex.TravelApplicationGetSheet("Application_User_Details");
		ds.ImpWait(5);

		ds.xClick("//label[normalize-space()='Pending']");
		String domain = Application_User_Details.getRow(1).getCell(1).getStringCellValue().split("@")[1];

		String Travel_ApplicationID = "";
		try {
			Travel_ApplicationID = Travel_Settlement_Application.getRow(3).getCell(1).getStringCellValue();
		} catch (Exception e) {
			Travel_ApplicationID = String.valueOf((int) Travel_Settlement_Application.getRow(3).getCell(1).getNumericCellValue());
		}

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
						SettlementApplication_User_Data.getRow(8).createCell(2).setCellValue(aa);
						SettlementApplication_User_Data.getRow(aa+8).createCell(4).setCellValue(ApproverID);
						SettlementApplication_User_Data.getRow(aa+8).createCell(5).setCellValue(domain);
					}else {
						break;
					}					
				}				
				break;
			}
		}

		ex.TravelSettlementFileWrite();		
	}

	@Test(priority = 1, dependsOnMethods = "ESS_Travel_Settlement_Pending_Side_Validation")
	public static void ESS_Travel_Settlement_ApplicantLogout() {
		ds.ESSLogOut();
	}



}
