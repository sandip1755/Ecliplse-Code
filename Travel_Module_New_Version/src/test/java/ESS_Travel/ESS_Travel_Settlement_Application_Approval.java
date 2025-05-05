package ESS_Travel;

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

public class ESS_Travel_Settlement_Application_Approval {

	static TravelExcelFIleHandler ex = new TravelExcelFIleHandler();
	static Travel_Applicant_Details tad = new Travel_Applicant_Details();
	static DriverSetup ds = new DriverSetup();
	
	static double Self_Paid_Amount = 0;
	static double Company_Paid_Amount = 0;
	static boolean Approval = false; // Do not Change to TRUE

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



	static String FolderName ="ESS_Settlement_Appli_Approval";

	@Test(priority = 1)
	public static void ESS_Travel_Settlement_App_Approver_Login() throws Exception {
		Sheet Application_User_Details = ex.TravelApplicationGetSheet("Application_User_Details");
		Sheet SettlementApplication_User_Data = ex.TravelSettlementGetSheet("SettlementApplication_User_Data");
		
		ds.ImpWait(4);

		//		Applicant_Data_Gathering.Travel_Admin_Login();
		//		Applicant_Data_Gathering.Travel_Applicant_User_Details_Gathering();
		//		ds.AdminLogOut();

		String URL = Application_User_Details.getRow(0).getCell(1).getStringCellValue();
		String Applicant_LoginID = SettlementApplication_User_Data.getRow(9).getCell(4).getStringCellValue();
		//String Applicant_LoginID = SettlementApplication_User_Data.getRow(10).getCell(1).getStringCellValue();
		String Applicant_Domain = SettlementApplication_User_Data.getRow(9).getCell(5).getStringCellValue();

		Applicant_LoginID=Applicant_LoginID+"@"+Applicant_Domain;

		ds.getURL(URL);
		ds.idSendkeys("txtusename",Applicant_LoginID);
		ds.idSendkeys("txtpassword","ultimatixh4m5#");
		ds.idClick("btnlogin");

		
		try {
			ds.idClick("ctl00_lbtnEss");
		} catch (Exception e) {		}

		ds.xClick("//a[@role='button']");
		ds.xClick("//span[normalize-space()='Travel Details']");
		ds.xClick("//span[normalize-space()='Travel Reimbursement Approvals']");

		
		Sheet Settlement_Approver_ExpenseData = ex.TravelSettlementGetSheet("Settlement_Approver1_ExpenseDat");
		Settlement_Approver_ExpenseData.getRow(1).createCell(1).setCellValue(Applicant_LoginID);
		
		if(Approval==false){
			ex.TravelSettlementFileWrite();
			}

	}

	@Test(dependsOnMethods = "ESS_Travel_Settlement_App_Approver_Login", priority = 1)
	public static void ESS_Travel_Settlement_App_Approval_Duplication_Validation_and_Application_Selection() throws Exception {
		Sheet Application_User_Details = ex.TravelApplicationGetSheet("Application_User_Details");
		ds.ImpWait(4);

		List<String>totalTravelRecordsID = new ArrayList<String>();
		String TravelApplicationID= Application_User_Details.getRow(6).getCell(1).getStringCellValue();

		ds.xClick("//label[normalize-space()='Pending']");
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
			ds.TakeScreenshotOnImage("Duplicate Travel Records was Generating in ESS travel Settlement Approver "+1+" Side","",FolderName);	            
		} else {
			System.out.println("There are No duplicates in the Travel Records in ESS travel Settlement Approver "+1+" Side");
		}

		for(int a=1;a<=totalExistingTravelRecords;a++) {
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

	@Test(dependsOnMethods = "ESS_Travel_Settlement_App_Approval_Duplication_Validation_and_Application_Selection", priority = 2)
	public static void ESS_Travel_Settlement_Applicant_Profile_Validation() throws Exception {
		Sheet Application_User_Details = ex.TravelApplicationGetSheet("Application_User_Details");
		ds.ImpWait(4);

		String Issues ="";
		// User Profile Data at ApproverSide
		String EmployeeName = ds.idGetText("ctl00_ContentPlaceHolder3_Text_Emp_Name");
		String Band = ds.idGetText("ctl00_ContentPlaceHolder3_lblBandName");
		String BranchName = ds.IDGetAttriVal("ctl00_ContentPlaceHolder3_Txt_Branch","value");
		String Designation = ds.idGetText("ctl00_ContentPlaceHolder3_lblDesigName");
		String Department = ds.idGetText("ctl00_ContentPlaceHolder3_lblDeptName");
		String Grade = ds.idGetText("ctl00_ContentPlaceHolder3_lblGradeName");
		String EmpType = ds.idGetText("ctl00_ContentPlaceHolder3_lblTypeName");
		String BussSegment = ds.idGetText("ctl00_ContentPlaceHolder3_lblSegmentName");
		String VerticalName = ds.idGetText("ctl00_ContentPlaceHolder3_lblVerticalName");
		String SubVerticalName = ds.idGetText("ctl00_ContentPlaceHolder3_lblSubVerticalName");
		String Category = ds.idGetText("ctl00_ContentPlaceHolder3_lblCatName");
		String SubBranch = ds.idGetText("ctl00_ContentPlaceHolder3_lblSubBranchName");

		// Expected :User Profile Data		
		String Exp_EmployeeName = Application_User_Details.getRow(4).getCell(0).getStringCellValue();
		String Exp_Band = Application_User_Details.getRow(4).getCell(3).getStringCellValue();
		String Exp_BranchName = Application_User_Details.getRow(4).getCell(1).getStringCellValue();
		String Exp_Designation = Application_User_Details.getRow(4).getCell(6).getStringCellValue();
		String Exp_Department = Application_User_Details.getRow(4).getCell(10).getStringCellValue();
		String Exp_Grade = Application_User_Details.getRow(4).getCell(2).getStringCellValue();
		String Exp_EmpType = Application_User_Details.getRow(4).getCell(11).getStringCellValue();		
		String Exp_Category = Application_User_Details.getRow(4).getCell(12).getStringCellValue();
		String Exp_SubBranch = Application_User_Details.getRow(4).getCell(13).getStringCellValue();
		String Exp_BussSegment = Application_User_Details.getRow(4).getCell(19).getStringCellValue();
		String Exp_VerticalName = Application_User_Details.getRow(4).getCell(20).getStringCellValue();
		String Exp_SubVerticalName = Application_User_Details.getRow(4).getCell(21).getStringCellValue();

		////////User Data Comparison

		boolean pic =false;

		// EmployeeName Validation
		if( (EmployeeName.contains(Exp_EmployeeName) && !EmployeeName.isEmpty()) || ( Exp_EmployeeName.startsWith("--") && EmployeeName.isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Text_Emp_Name");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_Text_Emp_Name");
			Issues = Issues + "\n "+("Exp_EmployeeName: "+Exp_EmployeeName+" Actual EmployeeName: "+EmployeeName);
		}


		// Band Validation
		if( (Band.equalsIgnoreCase(Exp_Band)&& !Band .isEmpty()) || ( Exp_Band.startsWith("--") && Band .isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblBandName");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblBandName");
			Issues = Issues + "\n "+("Expected Band: "+Exp_Band+" Actual Band: "+Band);
		}

		// BranchName Validation
		if( (BranchName.equalsIgnoreCase(Exp_BranchName)&& !BranchName .isEmpty()) || ( Exp_BranchName.startsWith("--") && BranchName .isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Txt_Branch");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_Txt_Branch");
			Issues = Issues + "\n "+("Expected BranchName: "+Exp_BranchName+" Actual BranchName:"+BranchName);
		}

		// Designation Validation
		if( (Designation.equalsIgnoreCase(Exp_Designation)&& ! Designation.isEmpty()) || ( Exp_Designation.startsWith("--") && Designation.isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblDesigName");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblDesigName");
			Issues = Issues + "\n "+("Expected Designation: "+Exp_Designation+" Actual Designation: "+Designation);
		}

		// Department Validation
		if( (Department.equalsIgnoreCase(Exp_Department)&& ! Department.isEmpty()) || ( Exp_Department.startsWith("--") && Department.isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblDeptName");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblDeptName");
			Issues = Issues + "\n "+("Expected Department: "+Exp_Department+" Actual Department: "+Department);
		}

		// Grade Validation
		if( (Grade.equalsIgnoreCase(Exp_Grade)&& ! Grade.isEmpty()) || ( Exp_Grade.startsWith("--") && Grade.isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblGradeName");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblGradeName");
			Issues = Issues + "\n "+("Expected Grade: "+Exp_Grade+" Actual Grade: "+Grade);
		}

		// EmpType Validation
		if( (EmpType.equalsIgnoreCase(Exp_EmpType)&& ! EmpType.isEmpty()) || ( Exp_EmpType.startsWith("--") && EmpType.isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblTypeName");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblTypeName");
			Issues = Issues + "\n "+("Expected EmpType: "+Exp_EmpType+" Actual EmpType: "+EmpType);
		}

		// BussSegment Validation
		if( (BussSegment.equalsIgnoreCase(Exp_BussSegment)&& ! BussSegment.isEmpty()) || ( Exp_BussSegment.startsWith("--") && BussSegment.isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblSegmentName");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblSegmentName");
			Issues = Issues + "\n "+("Expected BussSegment: "+Exp_BussSegment+" Actual BussSegment: "+BussSegment);
		}

		// VerticalName Validation
		if( (VerticalName.equalsIgnoreCase(Exp_VerticalName)&& ! VerticalName.isEmpty()) || ( Exp_VerticalName.startsWith("--") && VerticalName.isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblVerticalName");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblVerticalName");
			Issues = Issues + "\n "+("Expected VerticalName: "+Exp_VerticalName+" Actual VerticalName: "+VerticalName);
		}

		// SubVerticalName Validation
		if( (SubVerticalName.equalsIgnoreCase(Exp_SubVerticalName)&& ! SubVerticalName.isEmpty()) || ( Exp_SubVerticalName.startsWith("--") && SubVerticalName.isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblSubVerticalName");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblSubVerticalName");
			Issues = Issues + "\n "+("Expected SubVerticalName: "+Exp_SubVerticalName+" Actual SubVerticalName: "+SubVerticalName);
		}

		// Category Validation
		if( (Category.equalsIgnoreCase(Exp_Category)&& ! Category.isEmpty()) || ( Exp_Category.startsWith("--") && Category.isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblCatName");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblCatName");
			Issues = Issues + "\n "+("Expected Category: "+Exp_Category+" Actual Category: "+Category);
		}

		// SubBranch Validation
		if( (SubBranch.equalsIgnoreCase(Exp_SubBranch)&& ! SubBranch.isEmpty()) ||(Exp_SubBranch.startsWith("--") && SubBranch.isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblSubBranchName");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblSubBranchName");
			Issues = Issues + "\n "+("Expected SubBranch: "+Exp_SubBranch+" Actual SubBranch: "+SubBranch);
		}


		if(pic==true) {
			ds.TakeScreenshotOnImage("User Profile data in travel Settlement Approver "+1+" side was not matching with Actual data ",Issues, FolderName);
		}

	}

	@Test(dependsOnMethods = "ESS_Travel_Settlement_App_Approval_Duplication_Validation_and_Application_Selection", priority = 3)
	public static void ESS_Travel_Settlement_App_Approval_Expense_Details_Validation() throws Exception {

		
		Sheet Travel_Settlement_Application = ex.TravelSettlementGetSheet("Travel_Settlement_Application");
		Sheet SettlementApplication_User_Data = ex.TravelSettlementGetSheet("SettlementApplication_User_Data");
		Sheet Expense_Type_Master = ex.TravelAdminGetSheet("Expense Type Master");
		Sheet Settlement_Approver_ExpenseData = ex.TravelSettlementGetSheet("Settlement_Approver1_ExpenseDat");

		ds.xClick("//td[normalize-space()='Expense Detail']");
		double Expected_Travel_Advance_Amount = SettlementApplication_User_Data.getRow(6).getCell(3)
				.getNumericCellValue();
		double Actual_Travel_Advance_Amount = Double.valueOf(ds.IDGetAttriVal("ctl00_ContentPlaceHolder3_Txt_Advance", "value"));

		if (Expected_Travel_Advance_Amount == Actual_Travel_Advance_Amount) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Txt_Advance");
		} else {
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_Txt_Advance");
			ds.TakeScreenshotOnImage("Travel Adcance Amount showing Wrong in Settlement Application","Expected_Travel_Advance_Amount: " + Expected_Travel_Advance_Amount
					+ ", Actual_Travel_Advance_Amount: " + Actual_Travel_Advance_Amount,FolderName);
		}

		// Excel File Side Cells mapping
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
		boolean Upload_File_Column_Visibile = false;


		int Total_Expenses_Table_Headers = ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder3_GridView1']//tr[1]/th");

		for (int i = 1; i <= Total_Expenses_Table_Headers; i++) {

			String HeaderName = ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder3_GridView1']//tr[1]/th[" + i + "]");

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
			if (HeaderName.equalsIgnoreCase("Amount")) {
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
			if (HeaderName.contains("Comments")) {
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
			if (HeaderName.contains("Uploaded Reciept")) {
				Upload_File_Column = i;
				Upload_File_Column_Visibile=true;
			}



		} // Column data allocation for loop end


		int totalExpeses = (int) Travel_Settlement_Application.getRow(4).getCell(1).getNumericCellValue();
		for (int Creation = 1; Creation <= totalExpeses; Creation++) {

			int row = Creation + 5;// Do not change
			String Expense_Type = Travel_Settlement_Application.getRow(row).getCell(Expense_Type_Cell).getStringCellValue();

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
			boolean Fuel_Rate_Setting = Expense_Type_Master.getRow(MasterRowNo).getCell(7).getBooleanCellValue();
			boolean Display_Travel_Mode_Setting = Expense_Type_Master.getRow(MasterRowNo).getCell(9).getBooleanCellValue();
			boolean GST_Applicable_Setting = Expense_Type_Master.getRow(MasterRowNo).getCell(10).getBooleanCellValue();
			boolean Guest_Name_Setting = Expense_Type_Master.getRow(MasterRowNo).getCell(12).getBooleanCellValue();
			String Expense_Limits_Sheet_Name = Expense_Type_Master.getRow(MasterRowNo).getCell(14).getStringCellValue();

			//// Verifying the Travel settlement Application Expense details

			int CurrentFillingRow = 1 + Creation;			
			String BaseXpath = "//table[@id='ctl00_ContentPlaceHolder3_GridView1']//tr[" + CurrentFillingRow + "]/td";

			int ApproverExcelRow = 10+Creation;
			Settlement_Approver_ExpenseData.createRow(ApproverExcelRow);

			boolean pic =false;
			String Issues = "";
			
			Settlement_Approver_ExpenseData.getRow(9).createCell(1).setCellValue(Creation);

			if (Expense_Type_Column_Visibile == true) {
				String Actual_Expense_Type = ds.XpGetText(BaseXpath + "[" + Expense_Type_Column + "]//span[1]");
				String Expected_Expense_Type = Expense_Type;
				Settlement_Approver_ExpenseData.getRow(ApproverExcelRow).createCell(Expense_Type_Cell).setCellValue(Actual_Expense_Type);

				if (Actual_Expense_Type.equals(Expected_Expense_Type)) {
					ds.makeGreen("x", BaseXpath + "[" + Expense_Type_Column + "]//span[1]");
				} else {
					pic=true;
					Issues = Issues +"\n "+("Expected_Expense_Type : "+Expected_Expense_Type+",Actual_Expense_Type : "+Actual_Expense_Type);

					ds.makeRed("x", BaseXpath + "[" + Expense_Type_Column + "]//span[1]");
				}
			}

			if (City_Column_Visibile == true) {
				String Expected_City = Travel_Settlement_Application.getRow(row).getCell(City_Cell).getStringCellValue();
				String Actual_City = ds.XpGetText(BaseXpath + "[" + City_Column + "]//span[1]");
				Settlement_Approver_ExpenseData.getRow(ApproverExcelRow).createCell(City_Cell).setCellValue(Actual_City);

				if (Actual_City.equals(Expected_City)) {
					ds.makeGreen("x", BaseXpath + "[" + City_Column + "]//span[1]");
				} else {
					pic=true;
					Issues = Issues +"\n "+("Expected_City : "+Expected_City+",Actual_City : "+Actual_City);			    	

					ds.makeRed("x", BaseXpath + "[" + City_Column + "]//span[1]");
				}
			}

			if (Travel_Mode_Column_Visibile == true && Display_Travel_Mode_Setting == true) {
				boolean Expected_Travel_Mode_Fillup = Travel_Settlement_Application.getRow(row).getCell(Travel_Mode_Cell).getBooleanCellValue();
				String Actual_Travel_Mode = ds.XpGetText(BaseXpath + "[" + Travel_Mode_Column + "]//span[1]");
				Settlement_Approver_ExpenseData.getRow(ApproverExcelRow).createCell(Travel_Mode_Cell).setCellValue(Actual_Travel_Mode);

				if (Actual_Travel_Mode.equals(Boolean.toString(Expected_Travel_Mode_Fillup))) {
					ds.makeGreen("x", BaseXpath + "[" + Travel_Mode_Column + "]//span[1]");
				} else {
					pic=true;
					Issues = Issues +"\n "+("Expected_Travel_Mode_Fillup : "+Expected_Travel_Mode_Fillup+",Actual_Travel_Mode : "+Actual_Travel_Mode);

					ds.makeRed("x", BaseXpath + "[" + Travel_Mode_Column + "]//span[1]");
				}
			}

			if (For_Date_Column_Visibile == true) {
				String Expected_For_Date = Travel_Settlement_Application.getRow(row).getCell(For_Date_Cell).getStringCellValue();
				String Actual_For_Date = ds.XpGetText(BaseXpath + "[" + For_Date_Column + "]//span[1]");
				Settlement_Approver_ExpenseData.getRow(ApproverExcelRow).createCell(For_Date_Cell).setCellValue(Actual_For_Date);

				if (Actual_For_Date.equals(Expected_For_Date)) {
					ds.makeGreen("x", BaseXpath + "[" + For_Date_Column + "]//span[1]");
				} else {
					pic=true;
					Issues = Issues +"\n "+("Expected_For_Date : "+Expected_For_Date+",Actual_For_Date : "+Actual_For_Date);

					ds.makeRed("x", BaseXpath + "[" + For_Date_Column + "]//span[1]");
				}
			}

			if (From_Time_Column_Visibile == true && Show_From_Time_Setting == true) {
				String Expected_From_Time =ds.TimeToString12HrFormatWithAmPm(Travel_Settlement_Application.getRow(row).getCell(From_Time_Cell).getLocalDateTimeCellValue());
				String Actual_From_Time = ds.XpGetAttriVal(BaseXpath + "[" + From_Time_Column + "]//input[1]","value");
				Settlement_Approver_ExpenseData.getRow(ApproverExcelRow).createCell(From_Time_Cell).setCellValue(Actual_From_Time);

				if (Actual_From_Time.equals(Expected_From_Time)) {
					ds.makeGreen("x", BaseXpath + "[" + From_Time_Column + "]//input[1]");
				} else {
					pic=true;
					Issues = Issues +"\n "+("Expected_From_Time : "+Expected_From_Time+", Actual_From_Time: "+Actual_From_Time);

					ds.makeRed("x", BaseXpath + "[" + From_Time_Column + "]//input[1]");
				}
			}


			if (To_Time_Column_Visibile == true && Show_From_Time_Setting == true) {
				String Expected_To_Time =ds.TimeToString12HrFormatWithAmPm( Travel_Settlement_Application.getRow(row).getCell(To_Time_Cell).getLocalDateTimeCellValue());
				String Actual_To_Time = ds.XpGetAttriVal(BaseXpath + "[" + To_Time_Column + "]//input[1]","value");
				Settlement_Approver_ExpenseData.getRow(ApproverExcelRow).createCell(To_Time_Cell).setCellValue(Actual_To_Time);
				if(Creation<10) {
					Actual_To_Time = ds.IDGetAttriVal("ctl00_ContentPlaceHolder3_GridView1_ctl0"+(Creation+1)+"_txtTo_Time","value");
				}

				if (Actual_To_Time.equals(Expected_To_Time)) {
					try {
						ds.makeGreen("id", ("ctl00_ContentPlaceHolder3_GridView1_ctl0"+(Creation+1)+"_txtTo_Time"));
					} catch (Exception e) {
						ds.makeGreen("x", BaseXpath + "[" + To_Time_Column + "]//input[1]");
					}
				} else {
					pic=true;
					Issues = Issues +"\n "+("Expected_To_Time : "+Expected_To_Time+", Actual_To_Time: "+Actual_To_Time);

					try {
						ds.makeRed("id", ("ctl00_ContentPlaceHolder3_GridView1_ctl0"+(Creation+1)+"_txtTo_Time"));
					} catch (Exception e) {
						ds.makeRed("x", BaseXpath + "[" + To_Time_Column + "]//input[1]");
					}
				}
			}

			if (Duration_Column_Visibile == true && Show_From_Time_Setting == true) {
				double Expected_Duration =ds.TimeToDecimalValue(Travel_Settlement_Application.getRow(row).getCell(Duration_Cell).getLocalDateTimeCellValue());
				double Actual_Duration =Double.valueOf(ds.XpGetText(BaseXpath + "[" + Duration_Column + "]//span[1]"));
				Settlement_Approver_ExpenseData.getRow(ApproverExcelRow).createCell(Duration_Cell).setCellValue(Actual_Duration);
				if (Actual_Duration==(Expected_Duration)) {
					ds.makeGreen("x", BaseXpath + "[" + Duration_Column + "]//span[1]");
				} else {
					pic=true;
					Issues = Issues +"\n "+("Expected_Duration : "+Expected_Duration+",Actual_Duration : "+Actual_Duration);

					ds.makeRed("x", BaseXpath + "[" + Duration_Column + "]//span[1]");
				}
			}

			if (No_of_Days_Column_Visibile == true) {
				double Expected_No_of_Days = Travel_Settlement_Application.getRow(row).getCell(No_of_Days_Cell).getNumericCellValue();
				double Actual_No_of_Days =Double.valueOf(ds.XpGetText(BaseXpath + "[" + No_of_Days_Column + "]//span[1]"));
				Settlement_Approver_ExpenseData.getRow(ApproverExcelRow).createCell(No_of_Days_Cell).setCellValue(Actual_No_of_Days);
				if (Actual_No_of_Days==Expected_No_of_Days) {
					ds.makeGreen("x", BaseXpath + "[" + No_of_Days_Column + "]//span[1]");
				} else {
					pic=true;
					Issues = Issues +"\n "+("Expected_No_of_Days : "+Expected_No_of_Days+",Actual_No_of_Days : "+Actual_No_of_Days);
					System.out.println(Issues);
					ds.makeRed("x", BaseXpath + "[" + No_of_Days_Column + "]//span[1]");
				}
			}

			double Actual_Limit_Amount=0;
			if (Limit_Amount_Column_Visibile == true) {
				Actual_Limit_Amount =Double.valueOf(ds.XpGetText(BaseXpath + "[" + Limit_Amount_Column + "]//span[1]"));
				double Expected_Limit_Amount = Travel_Settlement_Application.getRow(row).getCell(Limit_Amount_Cell).getNumericCellValue();
				Settlement_Approver_ExpenseData.getRow(ApproverExcelRow).createCell(Limit_Amount_Cell).setCellValue(Actual_Limit_Amount);
				if (Actual_Limit_Amount==Expected_Limit_Amount) {
					ds.makeGreen("x", BaseXpath + "[" + Limit_Amount_Column + "]//span[1]");
				} else {
					pic=true;
					Issues = Issues +"\n "+("Actual_Limit_Amount : "+Actual_Limit_Amount+",Expected_Limit_Amount : "+Expected_Limit_Amount);

					ds.makeRed("x", BaseXpath + "[" + Limit_Amount_Column + "]//span[1]");
				}
			}

			// Do Not Change the Position of this variable
			double Expected_Expense_Amount =0;

			if (Expense_KM_Column_Visibile == true && Fuel_Rate_Setting == true) {
				double Expected_Expense_KM = Travel_Settlement_Application.getRow(row).getCell(Expense_KM_Cell).getNumericCellValue();
				double Actual_Expense_KM =Double.valueOf(ds.XpGetAttriVal(BaseXpath + "[" + Expense_KM_Column + "]//input[1]","value"));			    
				Settlement_Approver_ExpenseData.getRow(ApproverExcelRow).createCell(Expense_KM_Cell).setCellValue(Actual_Expense_KM);
				double RatePerKm =Get_User_Expense_Limits_for_Travel_Settlemetns. Get_User_Rate_Per_KM(Expense_Type,Expense_Limits_Sheet_Name);


				if (Actual_Expense_KM==Expected_Expense_KM) {
					ds.makeGreen("x", BaseXpath + "[" + Expense_KM_Column + "]//input[1]");
				} else {
					pic=true;
					Issues = Issues +"\n "+("Expected_Expense_KM : "+Expected_Expense_KM+",Actual_Expense_KM : "+Actual_Expense_KM);
					System.out.println(Issues);
					ds.makeRed("x", BaseXpath + "[" + Expense_KM_Column + "]//input[1]");
				}


				Expected_Expense_Amount = Expected_Expense_KM*RatePerKm;
				double Actual_Expense_Amount =Double.valueOf(ds.XpGetText(BaseXpath + "[" + Expense_Amount_Column + "]//span[1]"));
				Settlement_Approver_ExpenseData.getRow(ApproverExcelRow).createCell(Expense_Amount_Cell).setCellValue(Actual_Expense_Amount);
				if (Actual_Expense_Amount==Expected_Expense_Amount) {
					ds.makeGreen("x", BaseXpath + "[" + Expense_Amount_Column + "]//span[1]");
				} else {
					pic=true;
					Issues = Issues +"\n "+("Expected_Expense_Amount : "+Expected_Expense_Amount+", Actual_Expense_Amount: "+Actual_Expense_Amount+" , Fuel Rate per  KMP: "+RatePerKm);
					System.out.println(Issues);
					ds.makeRed("x", BaseXpath + "[" + Expense_Amount_Column + "]//span[1]");
				}
			}

			if (Expense_Amount_Column_Visibile == true && Fuel_Rate_Setting == false) {
				Expected_Expense_Amount = Travel_Settlement_Application.getRow(row).getCell(Expense_Amount_Cell).getNumericCellValue();
				double Actual_Expense_Amount =Double.valueOf(ds.XpGetText(BaseXpath + "[" + Expense_Amount_Column + "]//span[1]"));
				Settlement_Approver_ExpenseData.getRow(ApproverExcelRow).createCell(Expense_Amount_Cell).setCellValue(Actual_Expense_Amount);
				if (Actual_Expense_Amount==Expected_Expense_Amount) {
					ds.makeGreen("x", BaseXpath + "[" + Expense_Amount_Column + "]//span[1]");
				} else {
					pic=true;
					Issues = Issues +"\n "+("Expected_Expense_Amount : "+Expected_Expense_Amount+", Actual_Expense_Amount: "+Actual_Expense_Amount);
					System.out.println(Issues);
					ds.makeRed("x", BaseXpath + "[" + Expense_Amount_Column + "]//span[1]");
				}
			}

			if (Diff_Amount_Column_Visibile == true) {
				double Expected_Diff_Amount = Actual_Limit_Amount-Expected_Expense_Amount;
				double Actual_Diff_Amount = Double.valueOf(ds.XpGetText(BaseXpath + "[" + Diff_Amount_Column + "]//span[1]"));
				Settlement_Approver_ExpenseData.getRow(ApproverExcelRow).createCell(Diff_Amount_Cell).setCellValue(Actual_Diff_Amount);
				if (Actual_Diff_Amount==Expected_Diff_Amount) {
					ds.makeGreen("x", BaseXpath + "[" + Diff_Amount_Column + "]//span[1]");
				} else {
					pic=true;
					Issues = Issues +"\n "+("Expected_Diff_Amount : "+Expected_Diff_Amount+",Actual_Diff_Amount : "+Actual_Diff_Amount);

					ds.makeRed("x", BaseXpath + "[" + Diff_Amount_Column + "]//span[1]");
				}
			}

			if (Self_Pay_Column_Visibile == true) {
				boolean Expected_Self_Pay = Travel_Settlement_Application.getRow(row).getCell(Self_Pay_Cell).getBooleanCellValue();
				String Actual_Self_Pay = ds.XpGetText(BaseXpath + "[" + Self_Pay_Column + "]//span[1]");
				Settlement_Approver_ExpenseData.getRow(ApproverExcelRow).createCell(Self_Pay_Cell).setCellValue(Actual_Self_Pay);
				
				double Total_Amount = Double.valueOf(ds.XpGetText(BaseXpath + "[" + Expense_Amount_Column + "]//span[1]"));
				if (Actual_Self_Pay.equalsIgnoreCase("Yes")) {
					Self_Paid_Amount = Self_Paid_Amount + Total_Amount;
				} else {
					Company_Paid_Amount = Company_Paid_Amount + Total_Amount;
				}
				
				if ((Actual_Self_Pay.equalsIgnoreCase("Yes") && Expected_Self_Pay==true) ||(Actual_Self_Pay.equalsIgnoreCase("No") && Expected_Self_Pay==false)) {
					ds.makeGreen("x", BaseXpath + "[" + Self_Pay_Column + "]//span[1]");
				} else {
					pic=true;
					Issues = Issues +"\n "+("Expected_Self_Pay : "+Expected_Self_Pay+",Actual_Self_Pay : "+Actual_Self_Pay);

					ds.makeRed("x", BaseXpath + "[" + Self_Pay_Column + "]//span[1]");
				}
			}
			

			if (Comments_Column_Visibile == true) {
				String Expected_Comments = Travel_Settlement_Application.getRow(row).getCell(Comments_Cell).getStringCellValue();
				String Actual_Comments = ds.XpGetText(BaseXpath + "[" + Comments_Column + "]//span[1]");
				Settlement_Approver_ExpenseData.getRow(ApproverExcelRow).createCell(Comments_Cell).setCellValue(Actual_Comments);
				if (Actual_Comments.equals(Expected_Comments)) {
					ds.makeGreen("x", BaseXpath + "[" + Comments_Column + "]//span[1]");
				} else {
					pic=true;
					Issues = Issues +"\n "+("Expected_Comments : "+Expected_Comments+", Actual_Comments: "+Actual_Comments);
					ds.makeRed("x", BaseXpath + "[" + Comments_Column + "]//span[1]");
				}
			}

			if (Receipt_Missing_Column_Visibile == true && Upload_File_Column_Visibile == true) {
				boolean Expected_Receipt_Missing = Travel_Settlement_Application.getRow(row).getCell(Receipt_Missing_Cell).getBooleanCellValue();
				String Actual_Receipt_Missing = ds.XpGetText(BaseXpath + "[" + Receipt_Missing_Column + "]//span[1]");
				Settlement_Approver_ExpenseData.getRow(ApproverExcelRow).createCell(Receipt_Missing_Cell).setCellValue(Actual_Receipt_Missing);
				if ((Actual_Receipt_Missing.equalsIgnoreCase("Yes") && Expected_Receipt_Missing==true) ||(Actual_Receipt_Missing.equalsIgnoreCase("No") && Expected_Receipt_Missing==false)) {
					ds.makeGreen("x", BaseXpath + "[" + Receipt_Missing_Column + "]//span[1]");
					if(Actual_Receipt_Missing.equalsIgnoreCase("No") && Expected_Receipt_Missing==false){
						String Act_uploadFilename = ds.XpGetText( BaseXpath + "[" + Upload_File_Column + "]//a[1]");
						String[] exp_uploadFilename= ESS_Travel_Settlement_Application_Creation.UploadImageFile.split("\\\\");			        	
						String Exp_uploadFilename=exp_uploadFilename[exp_uploadFilename.length-1].replace(" ", "_");

						if(Exp_uploadFilename.contains(Act_uploadFilename)) {
							ds.makeGreen("x",BaseXpath + "[" + Upload_File_Column + "]//a[1]");
						}else {
							pic=true;
							Issues = Issues +"\n "+(" Act_uploadFilename: "+Act_uploadFilename+", Exp_uploadFilename: "+Exp_uploadFilename);
							ds.makeRed("x",BaseXpath + "[" + Upload_File_Column + "]//a[1]");
						}
					}
				} else {
					pic=true;
					Issues = Issues +"\n "+(" Actual_Receipt_Missing: "+Actual_Receipt_Missing+", Expected_Receipt_Missing: "+Expected_Receipt_Missing);
					ds.makeRed("x", BaseXpath + "[" + Receipt_Missing_Column + "]//span[1]");
				}
			}

			boolean Other_Employee_Applicable = Travel_Settlement_Application.getRow(row).getCell(Guest_Name_Available_Cell).getBooleanCellValue();
			if (Other_Employee_Column_Visibile == true && Other_Employee_Applicable == true) {
				String Expected_Other_Employee = Travel_Settlement_Application.getRow(row).getCell(Other_Employee_Cell).getStringCellValue();
				String Actual_Other_Employee = ds.XpGetText(BaseXpath + "[" + Other_Employee_Column + "]//span[1]");
				Settlement_Approver_ExpenseData.getRow(ApproverExcelRow).createCell(Other_Employee_Cell).setCellValue(Actual_Other_Employee);
				if (Actual_Other_Employee.equals(Expected_Other_Employee)) {
					ds.makeGreen("x", BaseXpath + "[" + Other_Employee_Column + "]//span[1]");
				} else {
					pic=true;
					Issues = Issues +"\n "+("Expected_Other_Employee : "+Expected_Other_Employee+", Actual_Other_Employee: "+Actual_Other_Employee);
					System.out.println(Issues);
					ds.makeRed("x", BaseXpath + "[" + Other_Employee_Column + "]//span[1]");
				}
			}

			boolean Guest_Name_Applicable = Travel_Settlement_Application.getRow(row).getCell(Guest_Name_Available_Cell).getBooleanCellValue();
			if (Guest_Name_Column_Visibile == true && Guest_Name_Applicable == true && Guest_Name_Setting==true) {
				String Expected_Guest_Name = Travel_Settlement_Application.getRow(row).getCell(Guest_Name_Cell).getStringCellValue();
				String Actual_Guest_Name = ds.XpGetText(BaseXpath + "[" + Guest_Name_Column + "]//span[1]");
				Settlement_Approver_ExpenseData.getRow(ApproverExcelRow).createCell(Guest_Name_Cell).setCellValue(Actual_Guest_Name);
				if (Actual_Guest_Name.equals(Expected_Guest_Name)) {
					ds.makeGreen("x", BaseXpath + "[" + Guest_Name_Column + "]//span[1]");
				} else {
					pic=true;
					Issues = Issues +"\n "+("Expected_Guest_Name : "+Expected_Guest_Name+",Actual_Guest_Name : "+Actual_Guest_Name);					
					ds.makeRed("x", BaseXpath + "[" + Guest_Name_Column + "]//span[1]");
				}
			}
			
			if(pic==true) {
				ds.TakeScreenshotOnImage("Showing Wrong Expense Details in "+Creation+" Travle Expense ",Issues,FolderName);
			}
			
			Settlement_Approver_ExpenseData.getRow(5).createCell(1).setCellValue(Self_Paid_Amount);
			Settlement_Approver_ExpenseData.getRow(6).createCell(1).setCellValue(Company_Paid_Amount);
		}

		if(Approval==false){
			ex.TravelSettlementFileWrite();
			}
	}

	@Test(dependsOnMethods = "ESS_Travel_Settlement_Applicant_Profile_Validation", priority = 1)
	public static void ESS_Travel_Settlement_Approval_Amounts_Insert_And_Validation() throws Exception {

		ds.ImpWait(5);
		Sheet Travel_Settlement_Application = ex.TravelSettlementGetSheet("Travel_Settlement_Application");
		Sheet SettlementApplication_User_Data = ex.TravelSettlementGetSheet("SettlementApplication_User_Data");

		ds.xClick("//td[normalize-space()='Expense Detail']");

		double Total_Advance_Amount = SettlementApplication_User_Data.getRow(6).getCell(3).getNumericCellValue();

		// Expense Incurred Validation
		double Applicant_selfPay_Amount = Travel_Settlement_Application.getRow(0).getCell(1).getNumericCellValue();
		double Applicant_CompanyPay_Amount = Travel_Settlement_Application.getRow(1).getCell(1).getNumericCellValue();

		double Total_Expected_Expense_Inccured=Applicant_selfPay_Amount+Applicant_CompanyPay_Amount;		
		double Total_Actual_Expense_Inccured=Double.valueOf(ds.IDGetAttriVal("ctl00_ContentPlaceHolder3_Txt_Expense", "value"));

		if(Total_Expected_Expense_Inccured==Total_Actual_Expense_Inccured) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Txt_Expense");			
		}else {
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_Txt_Expense");
			ds.TakeScreenshotOnImage("Expense Incurrend Amount Showing Wrong in Settlement Approval Side ", 
					"Total_Expected_Expense_Inccured: "+Total_Expected_Expense_Inccured+",, Total_Actual_Expense_Inccured: "+Total_Actual_Expense_Inccured,FolderName);
		}



		boolean Approve_As_Effect_In_Salary = SettlementApplication_User_Data.getRow(0).getCell(1).getBooleanCellValue();
		boolean Approve_As_Per_Limit = SettlementApplication_User_Data.getRow(1).getCell(1).getBooleanCellValue();


		if(Approve_As_Effect_In_Salary==true) {
			ds.xClick("//label[normalize-space()='Yes']");
		}else {
			ds.xClick("//label[normalize-space()='No']");
		}

		// TODO Approve As per Limit True Case
		double Actual_Total_Approved_SelfPay_Limit_Amount=0;
		double Expected_Total_Approved_SelfPay_Limit_Amount=0;
		double Total_Expense_Amount =0;


		if(Approve_As_Per_Limit==true) {
			boolean CheckBoxSelect = ds.idSeleced("ctl00_ContentPlaceHolder3_chk_appr_as_limit");
			if(CheckBoxSelect==false) {
				ds.idClick("ctl00_ContentPlaceHolder3_chk_appr_as_limit");
			}

			// Validation of Approval amounts as per the Limits
			int Limit_Amount_Column = 0;				
			int Expense_Amount_Column = 0;
			int Approved_Amount_Column = 0;
			int Self_Pay_Column = 0;

			int Total_Expenses_Table_Headers = ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder3_GridView1']//tr[1]/th");

			for (int i = 1; i <= Total_Expenses_Table_Headers; i++) {

				String HeaderName = ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder3_GridView1']//tr[1]/th[" + i + "]");

				// Storing the Details of Limit Amount
				if (HeaderName.contains("Limit Amount")) {
					Limit_Amount_Column = i;
				}

				// Storing the Details of Expense Amount
				if (HeaderName.equalsIgnoreCase("Amount")) {
					Expense_Amount_Column = i;
				}

				// Storing the Details of Approved Amount
				if (HeaderName.contains("Approved Amount")) {
					Approved_Amount_Column = i;
				}

				// Storing the Details of Self Pay
				if (HeaderName.contains("Self Pay")) {
					Self_Pay_Column = i;
				}	
			}

			String BaseXpath = "//table[@id='ctl00_ContentPlaceHolder3_GridView1']//tr[@class='middle_table class-border-left']";

			int TotalExpenses = ds.xTotalRecords(BaseXpath);


			for(int i=1;i<=TotalExpenses;i++) {

				double Limit_Amount =Double.valueOf( ds.XpGetText(BaseXpath+"["+i+"]/td["+Limit_Amount_Column+"]"));
				double Expense_Amount =Double.valueOf( ds.XpGetText(BaseXpath+"["+i+"]/td["+Expense_Amount_Column+"]//span[1]"));
				//double Approved_Amount =Double.valueOf( ds.XpGetText(BaseXpath+"["+i+"]/td["+Approved_Amount_Column+"]"));
				String Self_Pay = ds.XpGetText(BaseXpath+"["+i+"]/td["+Self_Pay_Column+"]");

				Total_Expense_Amount = Total_Expense_Amount + Expense_Amount;

				if(Self_Pay.equalsIgnoreCase("Yes")) {
					if(Expense_Amount>Limit_Amount) {
						Expected_Total_Approved_SelfPay_Limit_Amount=Expected_Total_Approved_SelfPay_Limit_Amount+Limit_Amount;
					}else {
						Expected_Total_Approved_SelfPay_Limit_Amount=Expected_Total_Approved_SelfPay_Limit_Amount+Expense_Amount;
					}
				}
			}

			Actual_Total_Approved_SelfPay_Limit_Amount = Double.valueOf( ds.idGetText("ctl00_ContentPlaceHolder3_GridView1_ctl10_lblAppTotal"));

			if(Actual_Total_Approved_SelfPay_Limit_Amount==Expected_Total_Approved_SelfPay_Limit_Amount) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder3_GridView1_ctl10_lblAppTotal");
			}else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder3_GridView1_ctl10_lblAppTotal");
				ds.TakeScreenshotOnImage("For Approve as per Limit amount Condition, total Amount showing Wrong ", 
						"Expected TOtal SelfPay Approved Amount: "+Expected_Total_Approved_SelfPay_Limit_Amount+",, Actual TOtal SelfPay Approved Amount: "+Actual_Total_Approved_SelfPay_Limit_Amount,FolderName);
			}

			double Expected_Credit_Amount = Expected_Total_Approved_SelfPay_Limit_Amount -Total_Advance_Amount;
			double Actual_Credit_Amount =Double.valueOf(ds.IDGetAttriVal("ctl00_ContentPlaceHolder3_Txt_Credit_Amount", "value"));

			if(Expected_Credit_Amount==Actual_Credit_Amount) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Txt_Credit_Amount");
			}else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder3_Txt_Credit_Amount");
				ds.TakeScreenshotOnImage("For Approve as per Limit amount Condition, total Amount showing Wrong ", 
						"Expected_Credit_Amount: "+Expected_Credit_Amount+",, Actual_Credit_Amount: "+Actual_Credit_Amount,FolderName);
			}

		}

		else if(Approve_As_Per_Limit==false) {
			boolean CheckBoxSelect = ds.idSeleced("ctl00_ContentPlaceHolder3_chk_appr_as_limit");
			if(CheckBoxSelect==true) {
				ds.idClick("ctl00_ContentPlaceHolder3_chk_appr_as_limit");
			}

			// Validation of Approval amounts as per the Limits
			int Expense_Type_Column = 0;				
			int Expense_Amount_Column = 0;
			int Approved_Amount_Column = 0;
			int Self_Pay_Column = 0;

			int Total_Expenses_Table_Headers = ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder3_GridView1']//tr[1]/th");

			for (int i = 1; i <= Total_Expenses_Table_Headers; i++) {

				String HeaderName = ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder3_GridView1']//tr[1]/th[" + i + "]");

				// Storing the Details of Limit Amount
				if (HeaderName.contains("Expense Type")) {
					Expense_Type_Column = i;
				}

				// Storing the Details of Expense Amount
				if (HeaderName.equalsIgnoreCase("Amount")) {
					Expense_Amount_Column = i;
				}

				// Storing the Details of Approved Amount
				if (HeaderName.contains("Approved Amount")) {
					Approved_Amount_Column = i;
				}

				// Storing the Details of Self Pay
				if (HeaderName.contains("Self Pay")) {
					Self_Pay_Column = i;
				}	
			}

			String BaseXpath = "//table[@id='ctl00_ContentPlaceHolder3_GridView1']//tr[@class='middle_table class-border-left']";

			int TotalExpenses = ds.xTotalRecords(BaseXpath);

			for(int i=1;i<=TotalExpenses;i++) {
				String ExpenseType = ds.XpGetText(BaseXpath+"["+i+"]/td["+Expense_Type_Column+"]");
				int TotalExpensesInExcelFile=(int)Travel_Settlement_Application.getRow(4).getCell(1).getNumericCellValue();

				for(int j=1;j<=TotalExpensesInExcelFile;j++) {
					String Exp_ExpenseType = Travel_Settlement_Application.getRow(5+j).getCell(1).getStringCellValue();

					if(Exp_ExpenseType.equalsIgnoreCase(ExpenseType)) {

						double Approval_Percentage = Travel_Settlement_Application.getRow(5+j).getCell(17).getNumericCellValue();
						double Expense_Amount_In_Page =Double.valueOf(ds.XpGetText(BaseXpath+"["+i+"]/td["+Expense_Amount_Column+"]//span[1]"));

						double Approving_Amount = (Expense_Amount_In_Page/100)*Approval_Percentage;

						ds.xSendkeys((BaseXpath+"["+i+"]/td["+Approved_Amount_Column+"]//input[1]"), String.valueOf(Approving_Amount));
						String Self_Pay = ds.XpGetText(BaseXpath+"["+i+"]/td["+Self_Pay_Column+"]");						

						if(Self_Pay.equalsIgnoreCase("Yes")) {
							Expected_Total_Approved_SelfPay_Limit_Amount=Expected_Total_Approved_SelfPay_Limit_Amount+Approving_Amount;
						}						

						break;						
					}
				}
			}

			Actual_Total_Approved_SelfPay_Limit_Amount = Double.valueOf( ds.idGetText("ctl00_ContentPlaceHolder3_GridView1_ctl10_lblAppTotal"));

			if(Actual_Total_Approved_SelfPay_Limit_Amount==Expected_Total_Approved_SelfPay_Limit_Amount) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder3_GridView1_ctl10_lblAppTotal");
			}else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder3_GridView1_ctl10_lblAppTotal");
				ds.TakeScreenshotOnImage("For Approve as per user defilned amounts , total Amount showing Wrong ", 
						"Expected TOtal SelfPay Approved Amount: "+Expected_Total_Approved_SelfPay_Limit_Amount+",, Actual TOtal SelfPay Approved Amount: "+Actual_Total_Approved_SelfPay_Limit_Amount,FolderName);
			}

			double Expected_Credit_Amount = Expected_Total_Approved_SelfPay_Limit_Amount -Total_Advance_Amount;
			double Actual_Credit_Amount =Double.valueOf(ds.IDGetAttriVal("ctl00_ContentPlaceHolder3_Txt_Credit_Amount", "value"));

			if(Expected_Credit_Amount==Actual_Credit_Amount) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Txt_Credit_Amount");
			}else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder3_Txt_Credit_Amount");
				ds.TakeScreenshotOnImage("For Approve as per user defilned amounts , total Amount showing Wrong ", 
						"Expected_Credit_Amount: "+Expected_Credit_Amount+",, Actual_Credit_Amount: "+Actual_Credit_Amount,FolderName);
			}
		}


		// Bottom Side AMounts validation		
		double Buttom_Actual_Expense_Incurred =Double.valueOf(ds.idGetText("ctl00_ContentPlaceHolder3_LblExpenseIncurred"));
		double Buttom_Actual_Credit_Amoubt =Double.valueOf(ds.idGetText("ctl00_ContentPlaceHolder3_lbl_CreditAmount"));

		double Expected_Credit_Amount = Expected_Total_Approved_SelfPay_Limit_Amount -Total_Advance_Amount;


		boolean pic =false;
		String Issues ="";
		if(Buttom_Actual_Expense_Incurred==Total_Expected_Expense_Inccured) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_LblExpenseIncurred");			
		}else {
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_LblExpenseIncurred");
			pic =true;
			Issues = Issues+"\n "+("Total_Expected_Expense_Inccured :"+Total_Expected_Expense_Inccured+",, Buttom_Actual_Expense_Incurred :"+Buttom_Actual_Expense_Incurred);

		}
		if(Buttom_Actual_Credit_Amoubt==Expected_Credit_Amount) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lbl_CreditAmount");
		}else {
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lbl_CreditAmount");
			pic =true;
			Issues = Issues+"\n "+("Total_Expected_Credit_Amount :"+Expected_Credit_Amount+",, Buttom_Actual_Credit_Amoubt :"+Buttom_Actual_Credit_Amoubt);


		}

		if(pic ==true) {
			ds.TakeScreenshotOnImage("In Buttom Page of Settlement approval side, Amounts Showing Wrong for Approve_As_Per_Limit  "+Approve_As_Per_Limit+" ",Issues,FolderName);
		}

	}

	@Test(dependsOnMethods = "ESS_Travel_Settlement_App_Approval_Duplication_Validation_and_Application_Selection", priority = 4)
	public static void ESS_Travel_Settlement_App_Approval_Travel_Details_Validation() throws Exception {


		Sheet Travel_Application = ex.TravelApplicationGetSheet("Travel_Application");
		Sheet Travel_Settlement_Application = ex.TravelSettlementGetSheet("Travel_Settlement_Application");
		Sheet SettlementApplication_User_Data = ex.TravelSettlementGetSheet("SettlementApplication_User_Data");
		Sheet Settlement_Approver_TravelData = ex.TravelSettlementGetSheet("Settlement_Approver1_TravelData");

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

		ds.xClick("//td[normalize-space()='Travel Details']"); // click on the tab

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

			if (HeaderName.contains("To State")|| HeaderName.equalsIgnoreCase("State")) {
				To_State_Column_No = i;
				To_State_Column_Visible = true;
			}

			if (HeaderName.contains("To City")|| HeaderName.equalsIgnoreCase("City")) {
				To_City_Column_No = i;
				To_City_Column_Visible = true;
			}

			if (HeaderName.contains("Travel Purpose") || HeaderName.contains("Company")) {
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

		int Total_Travel_Details_In_Table = ds.xTotalRecords("(//table[@id='tblrp'])[1]//tr[@class='middle_table']") ;

		for (int i = 1; i <= Total_Travel_Details_In_Table; i++) {
			int Excel_Row = i + 2;
			boolean pic = false;
			String Issue ="";

			String BaseXpath = ("(//table[@id='tblrp'])[1]//tr[@class='middle_table'][" + (i) + "]");

			if (Application_Code_Column_Visible == true) {
				String Expected_Application_Code = Travel_Settlement_Application.getRow(3).getCell(1)
						.getStringCellValue();
				String Actual_Application_Code = ds.XpGetText(BaseXpath + "/td[" + Application_Code_Column_No + "]");

				if (Expected_Application_Code.equalsIgnoreCase(Actual_Application_Code)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + Application_Code_Column_No + "]"));
				} else {
					pic=true;
					Issue = Issue+"\n "+("Expected_Application_Code : "+Expected_Application_Code+", Actual_Application_Code: "+Actual_Application_Code);
					ds.makeRed("x", (BaseXpath + "/td[" + Application_Code_Column_No + "]"));
				}
			}

			if (Country_Column_Visible == true) {
				String Expected_Country = Travel_Application.getRow(Excel_Row).getCell(Country_Cell_No)
						.getStringCellValue();
				String Actual_Country = ds.XpGetText(BaseXpath + "/td[" + Country_Column_No + "]");
				Settlement_Approver_TravelData.getRow(Excel_Row).createCell(Country_Cell_No).setCellValue(Actual_Country);
				if (Expected_Country.equalsIgnoreCase(Actual_Country)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + Country_Column_No + "]"));
				} else {
					pic=true;
					Issue = Issue+"\n "+("Expected_Country : "+Expected_Country+", Actual_Country: "+Actual_Country); 
					ds.makeRed("x", (BaseXpath + "/td[" + Country_Column_No + "]"));
				}
			}

			if (SO_No_From_To_Place_Column_Visible == true) {
				String Expected_SO_No_From_To_Place = Travel_Application.getRow(Excel_Row)
						.getCell(SO_No_From_To_Place_Cell_No).getStringCellValue();
				String Actual_SO_No_From_To_Place = ds
						.XpGetText(BaseXpath + "/td[" + SO_No_From_To_Place_Column_No + "]");
				Settlement_Approver_TravelData.getRow(Excel_Row).createCell(SO_No_From_To_Place_Cell_No)
				.setCellValue(Actual_SO_No_From_To_Place);

				if (Expected_SO_No_From_To_Place.equalsIgnoreCase(Actual_SO_No_From_To_Place)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + SO_No_From_To_Place_Column_No + "]"));
				} else {
					pic=true;
					Issue = Issue+"\n "+("Expected_SO_No_From_To_Place : "+Expected_SO_No_From_To_Place+", Actual_SO_No_From_To_Place: "+Actual_SO_No_From_To_Place); 
					ds.makeRed("x", (BaseXpath + "/td[" + SO_No_From_To_Place_Column_No + "]"));
				}
			}

			if (From_State_Column_Visible == true) {
				String Expected_From_State = Travel_Application.getRow(Excel_Row).getCell(From_State_Cell_No)
						.getStringCellValue();
				String Actual_From_State = ds.XpGetText(BaseXpath + "/td[" + From_State_Column_No + "]");
				Settlement_Approver_TravelData.getRow(Excel_Row).createCell(From_State_Cell_No).setCellValue(Actual_From_State);

				if (Expected_From_State.equalsIgnoreCase(Actual_From_State)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + From_State_Column_No + "]"));
				} else {
					pic=true;
					Issue = Issue+"\n "+("Expected_From_State : "+Expected_From_State+", Actual_From_State: "+Actual_From_State); 
					ds.makeRed("x", (BaseXpath + "/td[" + From_State_Column_No + "]"));
				}
			}

			if (From_City_Column_Visible == true) {
				String Expected_From_City = Travel_Application.getRow(Excel_Row).getCell(From_City_Cell_No)
						.getStringCellValue();
				String Actual_From_City = ds.XpGetText(BaseXpath + "/td[" + From_City_Column_No + "]");
				Settlement_Approver_TravelData.getRow(Excel_Row).createCell(From_City_Cell_No).setCellValue(Actual_From_City);

				if (Expected_From_City.equalsIgnoreCase(Actual_From_City)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + From_City_Column_No + "]"));
				} else {
					pic=true;
					Issue = Issue+"\n "+("Expected_From_City : "+Expected_From_City+", Actual_From_City: "+Actual_From_City); 
					ds.makeRed("x", (BaseXpath + "/td[" + From_City_Column_No + "]"));
				}
			}

			if (To_State_Column_Visible == true) {
				String Expected_To_State = Travel_Application.getRow(Excel_Row).getCell(To_State_Cell_No)
						.getStringCellValue();
				String Actual_To_State = ds.XpGetText(BaseXpath + "/td[" + To_State_Column_No + "]");
				Settlement_Approver_TravelData.getRow(Excel_Row).createCell(To_State_Cell_No).setCellValue(Actual_To_State);

				if (Expected_To_State.equalsIgnoreCase(Actual_To_State)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + To_State_Column_No + "]"));
				} else {
					pic=true;
					Issue = Issue+"\n "+("Expected_To_State : "+Expected_To_State+", Actual_To_State: "+Actual_To_State); 
					ds.makeRed("x", (BaseXpath + "/td[" + To_State_Column_No + "]"));
				}
			}

			if (To_City_Column_Visible == true) {
				String Expected_To_City = Travel_Application.getRow(Excel_Row).getCell(To_City_Cell_No).getStringCellValue();
				String Actual_To_City = ds.XpGetText(BaseXpath + "/td[" + To_City_Column_No + "]");
				Settlement_Approver_TravelData.getRow(Excel_Row).createCell(To_City_Cell_No).setCellValue(Actual_To_City);

				if (Expected_To_City.equalsIgnoreCase(Actual_To_City)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + To_City_Column_No + "]"));
				} else {
					pic=true;
					Issue = Issue+"\n "+("Expected_To_City : "+Expected_To_City+", Actual_To_City: "+Actual_To_City); 
					ds.makeRed("x", (BaseXpath + "/td[" + To_City_Column_No + "]"));
				}
			}

			if (Reason_Column_Visible == true) {
				String Expected_Reason = Travel_Application.getRow(Excel_Row).getCell(Reason_Cell_No).getStringCellValue();
				String Actual_Reason = ds.XpGetText(BaseXpath + "/td[" + Reason_Column_No + "]");
				Settlement_Approver_TravelData.getRow(Excel_Row).createCell(Reason_Cell_No).setCellValue(Actual_Reason);

				if (Expected_Reason.equalsIgnoreCase(Actual_Reason)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + Reason_Column_No + "]"));
				} else {
					pic=true;
					Issue = Issue+"\n "+("Expected_Reason : "+Expected_Reason+", Actual_Reason: "+Actual_Reason); 
					ds.makeRed("x", (BaseXpath + "/td[" + Reason_Column_No + "]"));
				}
			}

			if (Project_Column_Visible == true) {
				String Expected_Project = Travel_Application.getRow(Excel_Row).getCell(Project_Cell_No)
						.getStringCellValue();
				String Actual_Project = ds.XpGetText(BaseXpath + "/td[" + Project_Column_No + "]");
				Settlement_Approver_TravelData.getRow(Excel_Row).createCell(Project_Cell_No).setCellValue(Actual_Project);

				if (Expected_Project.equalsIgnoreCase(Actual_Project)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + Project_Column_No + "]"));
				} else {
					pic=true;
					Issue = Issue+"\n "+("Expected_Project : "+Expected_Project+", Actual_Project: "+Actual_Project); 
					ds.makeRed("x", (BaseXpath + "/td[" + Project_Column_No + "]"));
				}
			}

			if (Purpose_Company_Name_Column_Visible == true) {
				String Expected_Purpose_Company_Name = Travel_Application.getRow(Excel_Row)
						.getCell(Purpose_Company_Name_Cell_No).getStringCellValue();
				String Actual_Purpose_Company_Name = ds
						.XpGetText(BaseXpath + "/td[" + Purpose_Company_Name_Column_No + "]");
				Settlement_Approver_TravelData.getRow(Excel_Row).createCell(Purpose_Company_Name_Cell_No)
				.setCellValue(Actual_Purpose_Company_Name);

				if (Expected_Purpose_Company_Name.equalsIgnoreCase(Actual_Purpose_Company_Name)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + Purpose_Company_Name_Column_No + "]"));
				} else {
					pic=true;
					Issue = Issue+"\n "+("Expected_Purpose_Company_Name : "+Expected_Purpose_Company_Name+", Actual_Purpose_Company_Name: "+Actual_Purpose_Company_Name); 
					ds.makeRed("x", (BaseXpath + "/td[" + Purpose_Company_Name_Column_No + "]"));
				}
			}

			if (Instruct_By_Column_Visible == true) {
				String Expected_Instruct_By = Travel_Application.getRow(Excel_Row).getCell(Instruct_By_Cell_No)
						.getStringCellValue();
				String Actual_Instruct_By = ds.XpGetText(BaseXpath + "/td[" + Instruct_By_Column_No + "]");
				Settlement_Approver_TravelData.getRow(Excel_Row).createCell(Instruct_By_Cell_No).setCellValue(Actual_Instruct_By);

				if (Expected_Instruct_By.equalsIgnoreCase(Actual_Instruct_By)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + Instruct_By_Column_No + "]"));
				} else {
					pic=true;
					Issue = Issue+"\n "+("Expected_Instruct_By : "+Expected_Instruct_By+", Actual_Instruct_By: "+Actual_Instruct_By); 
					ds.makeRed("x", (BaseXpath + "/td[" + Instruct_By_Column_No + "]"));
				}
			}

			if (Departure_Date_Column_Visible == true) {
				String Expected_Departure_Date = ds.DateToString(
						Travel_Application.getRow(Excel_Row).getCell(Departure_Date_Cell_No).getDateCellValue());
				String Actual_Departure_Date = ds.XpGetText(BaseXpath + "/td[" + Departure_Date_Column_No + "]");
				Settlement_Approver_TravelData.getRow(Excel_Row).createCell(Departure_Date_Cell_No)
				.setCellValue(Actual_Departure_Date);

				if (Expected_Departure_Date.equalsIgnoreCase(Actual_Departure_Date)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + Departure_Date_Column_No + "]"));
				} else {
					pic=true;
					Issue = Issue+"\n "+("Expected_Departure_Date : "+Expected_Departure_Date+", Actual_Departure_Date: "+Actual_Departure_Date); 
					ds.makeRed("x", (BaseXpath + "/td[" + Departure_Date_Column_No + "]"));
				}
			}

			if (To_Date_Column_Visible == true) {
				String Expected_To_Date = ds
						.DateToString(Travel_Application.getRow(Excel_Row).getCell(To_Date_Cell_No).getDateCellValue());
				String Actual_To_Date = ds.XpGetText(BaseXpath + "/td[" + To_Date_Column_No + "]");
				Settlement_Approver_TravelData.getRow(Excel_Row).createCell(To_Date_Cell_No).setCellValue(Actual_To_Date);

				if (Expected_To_Date.equalsIgnoreCase(Actual_To_Date)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + To_Date_Column_No + "]"));
				} else {
					pic=true;
					Issue = Issue+"\n "+("Expected_To_Date : "+Expected_To_Date+", Actual_To_Date: "+Actual_To_Date); 
					ds.makeRed("x", (BaseXpath + "/td[" + To_Date_Column_No + "]"));
				}
			}

			if (Manager_Name_Column_Visible == true) {
				String Expected_Manager_Name = SettlementApplication_User_Data.getRow(4).getCell(15)
						.getStringCellValue();
				String Actual_Manager_Name = ds.XpGetText(BaseXpath + "/td[" + Manager_Name_Column_No + "]");

				if (Expected_Manager_Name.contains(Actual_Manager_Name)||Actual_Manager_Name.contains(Expected_Manager_Name) ) {
					ds.makeGreen("x", (BaseXpath + "/td[" + Manager_Name_Column_No + "]"));
				} else {
					pic=true;
					Issue = Issue+"\n "+("Expected_Manager_Name : "+Expected_Manager_Name+", Expected_Manager_Name: "+Expected_Manager_Name); 
					ds.makeRed("x", (BaseXpath + "/td[" + Manager_Name_Column_No + "]"));
				}
			}

			if(pic==true) {
				ds.TakeScreenshotOnImage("In "+i+ "Travel Record, Details Showing Wrong in Settlement Approver side ",Issue,FolderName);
			}

		}

		if(Approval==false){
			ex.TravelSettlementFileWrite();
			}
	}

	@Test(dependsOnMethods = "ESS_Travel_Settlement_App_Approval_Duplication_Validation_and_Application_Selection", priority = 5)
	public static void  ESS_Travel_Settlement_App_Approval_Booking_Details_Validation() throws Exception {

		Sheet Travel_Application = ex.TravelApplicationGetSheet("Travel_Application");
		Sheet Settlement_Approver_TravelData = ex.TravelSettlementGetSheet("Settlement_Approver1_TravelData");
		Sheet Travel_Settlement_Application = ex.TravelSettlementGetSheet("Travel_Settlement_Application");
		Sheet Settlement_Approver_ExpenseData = ex.TravelSettlementGetSheet("Settlement_Approver1_ExpenseDat");
		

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

		ds.xClick("//td[normalize-space()='Travel Details']"); // click on the tab

		int Total_Travel_Details_Table_Headers = ds.xTotalRecords("(//table[@id='tblrp'])[1]//th");

		for (int i = 1; i <= Total_Travel_Details_Table_Headers; i++) {

			String HeaderName = ds.XpGetText("(//table[@id='tblrp'])[1]//th[" + i + "]/a");

			if (HeaderName.contains("Booking Detai")) {
				Booking_Detai_Column_No = i;
			}
		}

		int Total_Travel_Details_In_Table = ds.xTotalRecords("(//table[@id='tblrp'])[1]//tr[@class='middle_table']");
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

			ds.xClick("(//table[@id='tblrp'])[1]//tr[@class='middle_table'][" + i + "]/td[" + Booking_Detai_Column_No + "]//img");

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
										+ " Travel Mode Details, but still showing the booking details in Settlement Application Approval side ");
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
						}

						//// Storing the Booking details in Approver Excel File
						Settlement_Approver_TravelData.getRow(14).createCell(1).setCellValue(TotalBookingDetails);
						Settlement_Approver_TravelData.createRow(ApplicantBookingDetailsRow);

						Settlement_Approver_TravelData.getRow(ApplicantBookingDetailsRow).createCell(ModeCell)
						.setCellValue(Actual_Mode);
						Settlement_Approver_TravelData.getRow(ApplicantBookingDetailsRow).createCell(Outer_DescriptionCell)
						.setCellValue(Actual_OuterDescription);
						Settlement_Approver_TravelData.getRow(ApplicantBookingDetailsRow)
						.createCell(Booking_Details_AvailabilityCell).setCellValue(Booking_Details_Test_Result);

						try {
							Settlement_Approver_TravelData.getRow(ApplicantBookingDetailsRow)
							.createCell(FromPlace_HotelCityCell).setCellValue(Actual_FromPlace_HotelCity);
						} catch (Exception e) {
						}

						try {
							Settlement_Approver_TravelData.getRow(ApplicantBookingDetailsRow)
							.createCell(ToPlace_HotelNameCell).setCellValue(Actual_FromPlace_HotelCity);
						} catch (Exception e) {
						}

						try {
							Settlement_Approver_TravelData.getRow(ApplicantBookingDetailsRow)
							.createCell(BookingDate_DepartureDate_HotelCheckInDateCell)
							.setCellValue(Actual_BookingDate_DepartureDate_HotelCheckInDate);
						} catch (Exception e) {
						}

						try {
							Settlement_Approver_TravelData.getRow(ApplicantBookingDetailsRow)
							.createCell(HotelCheckOutDateCell).setCellValue(Actual_HotelCheckOutDate);
						} catch (Exception e) {
						}

						try {
							Settlement_Approver_TravelData.getRow(ApplicantBookingDetailsRow).createCell(PickUpAddress_BusName_TrainName_AirlineName_BillNoCell).setCellValue(Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo);
						} catch (Exception e) {
						}

						try {
							Settlement_Approver_TravelData.getRow(ApplicantBookingDetailsRow).createCell(DropAddress_BusNo_TrainNo_DescriptionCell).setCellValue(Actual_DropAddress_BusNo_TrainNo_Description);
						} catch (Exception e) {
						}

						try {
							Settlement_Approver_TravelData.getRow(ApplicantBookingDetailsRow).createCell(NoOfpersonCell).setCellValue(Actual_NoOfperson);
						} catch (Exception e) {
						}

						try {
							Settlement_Approver_TravelData.getRow(ApplicantBookingDetailsRow).createCell(RemarksCell)
							.setCellValue(Actual_Remarks);
						} catch (Exception e) {
						}

						try {
							Settlement_Approver_TravelData.getRow(ApplicantBookingDetailsRow)
							.createCell(HotelEarlyCheckInCell).setCellValue(Actual_HotelEarlyCheckIn);
						} catch (Exception e) {
						}

						try {
							Settlement_Approver_TravelData.getRow(ApplicantBookingDetailsRow)
							.createCell(HotelEarlyCheckInTimeCell).setCellValue(Actual_HotelEarlyCheckInTime);
						} catch (Exception e) {
						}

						try {
							Settlement_Approver_TravelData.getRow(ApplicantBookingDetailsRow)
							.createCell(HotelEarlyCheckOutCell).setCellValue(Actual_HotelEarlyCheckOut);
						} catch (Exception e) {
						}

						try {
							Settlement_Approver_TravelData.getRow(ApplicantBookingDetailsRow)
							.createCell(HotelEarlyCheckOutTimeCell).setCellValue(Actual_HotelEarlyCheckOutTime);
						} catch (Exception e) {
						}

						try {
							Settlement_Approver_TravelData.getRow(ApplicantBookingDetailsRow)
							.createCell(Xpath_Of_The_Record_Cell).setCellValue(Xpath_Of_The_Record);
						} catch (Exception e) {
						}

						try {
							Settlement_Approver_TravelData.getRow(ApplicantBookingDetailsRow).createCell(Xpath_Of_The_Booking_Details_Cell).setCellValue(Xpath_Of_The_Booking_Details);
						} catch (Exception e) {
						}

					}
					if (pic == true) {
						ds.TakeScreenshotOnImage(
								"In " + i + " Travel records the booking details was showing Wrong in ESS Settlement Application Approval ",
								Issues, FolderName);
						pic =false;
						Issues="";
					}
				}
			}

		}

		// Closing the Existing opened Travel booking details window
		try {
			ds.xClick("//button[@type='button']");
			Thread.sleep(250);
		} catch (Exception e) {
		}

		String ExpectedTrcVocherNo = Travel_Settlement_Application.getRow(2).getCell(1).getStringCellValue();
		String TrcVocherNo =ds.idGetText("ctl00_ContentPlaceHolder3_lblVoucherNo");
		Settlement_Approver_ExpenseData.getRow(7).createCell(1).setCellValue(TrcVocherNo);

		if(!ExpectedTrcVocherNo.equalsIgnoreCase(TrcVocherNo)) {
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblVoucherNo");
			ds.TakeScreenshotOnImage(
					"In Settlement Application Approval TrcVocherNo Showing Wrong","ExpectedTrcVocherNo: "+ExpectedTrcVocherNo+" , Actual TrcVocherNo: "+TrcVocherNo, FolderName);
		}else {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblVoucherNo");
		}

		if(Approval==false){
			ex.TravelSettlementFileWrite();
			}

	}

	@Test(dependsOnMethods = "ESS_Travel_Settlement_App_Approval_Duplication_Validation_and_Application_Selection", priority = 6)
	public static void  ESS_Travel_Settlement_App_Approval_Agenda_Details_Validation() throws Exception {

			
		Sheet Travel_Application = ex.TravelApplicationGetSheet("Travel_Application");
		Sheet Travel_Settlement_Application = ex.TravelSettlementGetSheet("Travel_Settlement_Application");
		Sheet Settlement_Approver_ExpenseData = ex.TravelSettlementGetSheet("Settlement_Approver1_ExpenseDat");
		Sheet Settlement_Approver_TravelData = ex.TravelSettlementGetSheet("Settlement_Approver1_TravelData");	

		boolean Pic = false;
		String Issues = "";

		ds.xClick("//td[normalize-space()='Agenda Details']");

		{
			String Actual_Tour_Agenda_Planned = ds.idGetText("ctl00_ContentPlaceHolder3_txt_Tour_Agenda");
			String Actual_Business_Appointment_Planned = ds.idGetText("ctl00_ContentPlaceHolder3_Txt_bus_app");
			String Actual_Tour_Appointment_Planned = ds.idGetText("ctl00_ContentPlaceHolder3_txt_KRA");
			
			Settlement_Approver_TravelData.getRow(9).createCell(17).setCellValue(Actual_Tour_Agenda_Planned);
			Settlement_Approver_TravelData.getRow(9).createCell(18).setCellValue(Actual_Business_Appointment_Planned);
			Settlement_Approver_TravelData.getRow(9).createCell(19).setCellValue(Actual_Tour_Appointment_Planned);
			

			String Expected_Tour_Agenda_Planned = Travel_Application.getRow(9).getCell(17).getStringCellValue();
			String Expected_Business_Appointment_Planned = Travel_Application.getRow(9).getCell(18).getStringCellValue();
			String Expected_Tour_Appointment_Planned = Travel_Application.getRow(9).getCell(19).getStringCellValue();

			if (Actual_Tour_Agenda_Planned.equalsIgnoreCase(Expected_Tour_Agenda_Planned)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder3_txt_Tour_Agenda");
			} else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder3_txt_Tour_Agenda");
				Pic = true;
				Issues = Issues+"\n "+("Expected_Tour_Agenda_Planned :"+Expected_Tour_Agenda_Planned+",, Actual_Tour_Agenda_Planned :"+Actual_Tour_Agenda_Planned);
			}

			if (Actual_Business_Appointment_Planned.equalsIgnoreCase(Expected_Business_Appointment_Planned)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Txt_bus_app");
			} else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder3_Txt_bus_app");
				Pic = true;
				Issues = Issues+"\n "+("Expected_Business_Appointment_Planned :"+Expected_Business_Appointment_Planned+",, Actual_Business_Appointment_Planned :"+Actual_Business_Appointment_Planned);
			}

			if (Actual_Tour_Appointment_Planned.equalsIgnoreCase(Expected_Tour_Appointment_Planned)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder3_txt_KRA");
			} else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder3_txt_KRA");
				Pic = true;
				Issues = Issues+"\n "+("Expected_Tour_Appointment_Planned :"+Expected_Tour_Appointment_Planned+",, Actual_Tour_Appointment_Planned :"+Actual_Tour_Appointment_Planned);
			}

			if (Pic == true) {
				ds.TakeScreenshotOnImage("In settlement Approver side Planned Agenda Details was showing wrong ", Issues,
						FolderName);
				Issues="";
			}

		}


		{
			String Expected_Tour_Agenda_Actual = Travel_Settlement_Application.getRow(3).getCell(4).getStringCellValue();
			String Expected_Business_Appointment_Actual = Travel_Settlement_Application.getRow(3).getCell(5).getStringCellValue();
			String Expected_Tour_Appointment_Actual = Travel_Settlement_Application.getRow(3).getCell(6).getStringCellValue();

			String Tour_Agenda_Actual = ds.idGetText("ctl00_ContentPlaceHolder3_Txt_tour_Actual");
			String Business_Appointment_Actual = ds.idGetText("ctl00_ContentPlaceHolder3_Txt_bus_Actual");
			String Tour_Appointment_Actual = ds.idGetText("ctl00_ContentPlaceHolder3_Txt_AA_Actual");
			
			Settlement_Approver_TravelData.getRow(12).createCell(17).setCellValue(Tour_Agenda_Actual);
			Settlement_Approver_TravelData.getRow(12).createCell(18).setCellValue(Business_Appointment_Actual);
			Settlement_Approver_TravelData.getRow(12).createCell(19).setCellValue(Tour_Appointment_Actual);
			
			

			if (Tour_Agenda_Actual.equalsIgnoreCase(Expected_Tour_Agenda_Actual)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Txt_tour_Actual");
			} else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder3_Txt_tour_Actual");
				Pic = true;
				Issues = Issues+"\n "+("Expected_Tour_Agenda_Actual :"+Expected_Tour_Agenda_Actual+",, Tour_Agenda_Actual :"+Tour_Agenda_Actual);
			}

			if (Business_Appointment_Actual.equalsIgnoreCase(Expected_Business_Appointment_Actual)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Txt_bus_Actual");
			} else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder3_Txt_bus_Actual");
				Pic = true;
				Issues = Issues+"\n "+("Expected_Business_Appointment_Actual :"+Expected_Business_Appointment_Actual+",, Business_Appointment_Actual :"+Business_Appointment_Actual);
			}

			if (Tour_Appointment_Actual.equalsIgnoreCase(Expected_Tour_Appointment_Actual)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Txt_AA_Actual");
			} else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder3_Txt_AA_Actual");
				Pic = true;
				Issues = Issues+"\n "+("Expected_Tour_Appointment_Actual :"+Expected_Tour_Appointment_Actual+",, Tour_Appointment_Actual :"+Tour_Appointment_Actual);
			}

			if (Pic == true) {
				ds.TakeScreenshotOnImage("In settlement Apporover side Actual Agenda Details was showing wrong ", Issues,
						FolderName);
			}

		}
		
		String TrcVocherNo =ds.idGetText("ctl00_ContentPlaceHolder3_lblVoucherNo");
		Settlement_Approver_ExpenseData.getRow(7).createCell(1).setCellValue(TrcVocherNo);
		Settlement_Approver_ExpenseData.getRow(8).createCell(1).setCellValue(tad.get_Applicant_Travel_Application_ID());

		if(Approval==false){
			ex.TravelSettlementFileWrite();
			}

	}

	@Test(dependsOnMethods = "ESS_Travel_Settlement_App_Approval_Duplication_Validation_and_Application_Selection", priority = 7)
	public static void ESS_Travel_Settlement_App_Approval_Submission() throws Exception {
		ds.ImpWait(5);
		Sheet Settlement_Approver_ExpenseData = ex.TravelSettlementGetSheet("Settlement_Approver1_ExpenseDat");
		
		String Approval_Status = Settlement_Approver_ExpenseData.getRow(3).getCell(1).getStringCellValue();
		
		Approval = true;
		
		switch(Approval_Status) {
		
		case("Approve"):{
			ds.idSendkeys("ctl00_ContentPlaceHolder3_txt_Sup_Comm", "ESS Travel Settlement Application Approved Through Automation");
			ds.xClick("//label[normalize-space()='Approve']");
			ds.idClick("ctl00_ContentPlaceHolder3_btn_Add");
			try {
				Thread.sleep(1000);
				ds.idClick("ctl00_ContentPlaceHolder3_btn_Add");
			} catch (Exception e) {			}
			
			
			String ApprovalMsg=ds.XpGetText("//h2[@id='swal2-title']");
			if(ApprovalMsg.contains("Successfully")){
				ds.xClick("//button[normalize-space()='OK']");
			}
			
			ds.xClick("//label[normalize-space()='Approved']");
			ds.idClick("ctl00_ContentPlaceHolder3_btsearch");
			
			String BaseXpath = "(//table[@id='tblrp'])[1]/tbody//tr";
			
			String ExpectedTravelID=tad.get_Applicant_Travel_Application_ID();
			
			if(BaseXpath.length()<1) {
				ds.TakeScreenshotOnImage("Approved Applications was not showing in the Hold Panle After Approval in ESS Side ", "",FolderName);
			}
			
			for(int i=1;i<=BaseXpath.length();i++) {
				String TravelSettlementID=ds.XpGetText(BaseXpath+"["+i+"]/td[2]/a");
				if(TravelSettlementID.equalsIgnoreCase(ExpectedTravelID)) {
					ds.makeGreen("xpath", (BaseXpath+"["+i+"]/td[2]/a"));
					ds.xClick(BaseXpath+"["+i+"]/td[2]/a");
					
					FolderName =FolderName +"_After_Approving_Application";
					
					ESS_Travel_Settlement_App_Approval_Expense_Details_Validation();
					ESS_Travel_Settlement_App_Approval_Travel_Details_Validation();
					ESS_Travel_Settlement_App_Approval_Booking_Details_Validation();
					ESS_Travel_Settlement_App_Approval_Agenda_Details_Validation();	
					break;
				}else if(i==BaseXpath.length()){
					ds.makeRed("xpath", (BaseXpath+"["+i+"]/td[2]/a"));
					ds.TakeScreenshotOnImage("Approved Application was not showing in the Hold Panle After Approval in ESS Side ", "Expected Travel Application ID: "+ExpectedTravelID+",, Actual Travel Application ID: "+TravelSettlementID,FolderName);
				}
			
			}
			
			ds.ESSLogOut();	
			
			// TODO Approved Verification Code
						ESS_Travel_Settlement_Application_Creation.ESS_Travel_Settlement_Applicant_Login();
						ds.xClick("//label[normalize-space()='Pending']");
						
						BaseXpath = "(//table[@id='tblrp'])[1]/tbody//tr";
						if(BaseXpath.length()<1) {
							ds.TakeScreenshotOnImage("Pending A Applications was not showing in the Rejected Panle in ESS applicant side ", "",FolderName);
						}
						
						for(int i=1;i<=BaseXpath.length();i++) {
							String TravelSettlementID=ds.XpGetText(BaseXpath+"["+i+"]/td[2]/a");
							if(TravelSettlementID.equalsIgnoreCase(ExpectedTravelID)) {
								ds.makeGreen("xpath", (BaseXpath+"["+i+"]/td[2]/a"));
								
								break;
							}else if(i==BaseXpath.length()){
								ds.makeRed("xpath", (BaseXpath+"["+i+"]/td[2]/a"));
								ds.TakeScreenshotOnImage("Hold Application was not showing in the Rejected Panle After Rejected in ESS applicant side  ", "Expected Travel Application ID: "+ExpectedTravelID+",, Actual Travel Application ID: "+TravelSettlementID,FolderName);
							}
						}
						ESS_Travel_Settlement_Application_Creation.ESS_Travel_Settlement_ApplicantLogout();
			
			break;
		}
		
		case("Reject"):{
			ds.idSendkeys("ctl00_ContentPlaceHolder3_txt_Sup_Comm", "ESS Travel Settlement Application Rejected Through Automation");
			ds.xClick("//label[normalize-space()='Reject']");
			
			ds.idClick("ctl00_ContentPlaceHolder3_btn_Add");
			try {
				Thread.sleep(1000);
				ds.idClick("ctl00_ContentPlaceHolder3_btn_Add");
			} catch (Exception e) {			}
			
			String ApprovalMsg=ds.XpGetText("//h2[@id='swal2-title']");
			if(ApprovalMsg.contains("Successfully")){
				ds.xClick("//button[normalize-space()='OK']");
			}
			ds.xClick("//label[normalize-space()='Rejected']");
			ds.idClick("ctl00_ContentPlaceHolder3_btsearch");
			
			String BaseXpath = "(//table[@id='tblrp'])[1]/tbody//tr";
			
			String ExpectedTravelID=tad.get_Applicant_Travel_Application_ID();
			
			if(BaseXpath.length()<1) {
				ds.TakeScreenshotOnImage("Rejected Applications was not showing in the Hold Panle After Approval in ESS Side ", "",FolderName);
			}
			
			for(int i=1;i<=BaseXpath.length();i++) {
				String TravelSettlementID=ds.XpGetText(BaseXpath+"["+i+"]/td[2]/a");
				if(TravelSettlementID.equalsIgnoreCase(ExpectedTravelID)) {
					ds.makeGreen("xpath", (BaseXpath+"["+i+"]/td[2]/a"));
					ds.xClick(BaseXpath+"["+i+"]/td[2]/a");
					
					FolderName =FolderName +"_After_Rejecting_Application";
					
					ESS_Travel_Settlement_App_Approval_Expense_Details_Validation();
					ESS_Travel_Settlement_App_Approval_Travel_Details_Validation();
					ESS_Travel_Settlement_App_Approval_Booking_Details_Validation();
					ESS_Travel_Settlement_App_Approval_Agenda_Details_Validation();
					
					break;
				}else if(i==BaseXpath.length()){
					ds.makeRed("xpath", (BaseXpath+"["+i+"]/td[2]/a"));
					ds.TakeScreenshotOnImage("Rejected Application was not showing in the Hold Panle After Approval in ESS Side ", "Expected Travel Application ID: "+ExpectedTravelID+",, Actual Travel Application ID: "+TravelSettlementID,FolderName);
				}
			
			}
			
			ds.ESSLogOut();
			
			
			// TODO Reject Verification Code
			ESS_Travel_Settlement_Application_Creation.ESS_Travel_Settlement_Applicant_Login();
			ds.xClick("//label[normalize-space()='Rejected']");
			
			BaseXpath = "(//table[@id='tblrp'])[1]/tbody//tr";
			if(BaseXpath.length()<1) {
				ds.TakeScreenshotOnImage("Hold Applications was not showing in the Rejected Panle in ESS applicant side ", "",FolderName);
			}
			
			for(int i=1;i<=BaseXpath.length();i++) {
				String TravelSettlementID=ds.XpGetText(BaseXpath+"["+i+"]/td[2]/a");
				if(TravelSettlementID.equalsIgnoreCase(ExpectedTravelID)) {
					ds.makeGreen("xpath", (BaseXpath+"["+i+"]/td[2]/a"));
					
					break;
				}else if(i==BaseXpath.length()){
					ds.makeRed("xpath", (BaseXpath+"["+i+"]/td[2]/a"));
					ds.TakeScreenshotOnImage("Hold Application was not showing in the Rejected Panle After Rejected in ESS applicant side  ", "Expected Travel Application ID: "+ExpectedTravelID+",, Actual Travel Application ID: "+TravelSettlementID,FolderName);
				}
			}
			ESS_Travel_Settlement_Application_Creation.ESS_Travel_Settlement_ApplicantLogout();
			
			break;
		}
		
		
		case("Hold"):{
			ds.idSendkeys("ctl00_ContentPlaceHolder3_txt_Sup_Comm", "ESS Travel Settlement Application Hold Through Automation");
			ds.xClick("//label[normalize-space()='Hold']");
			
			ds.idClick("ctl00_ContentPlaceHolder3_btn_Add");
			try {
				Thread.sleep(1000);
				ds.idClick("ctl00_ContentPlaceHolder3_btn_Add");
			} catch (Exception e) {			}
			
			String ApprovalMsg=ds.XpGetText("//h2[@id='swal2-title']");
			if(ApprovalMsg.contains("Successfully")){
				ds.xClick("//button[normalize-space()='OK']");
			}
			
			ds.xClick("//label[normalize-space()='Hold']");
			ds.idClick("ctl00_ContentPlaceHolder3_btsearch");
			
			String BaseXpath = "(//table[@id='tblrp'])[1]/tbody//tr";
			
			String ExpectedTravelID=tad.get_Applicant_Travel_Application_ID();
			
			if(BaseXpath.length()<1) {
				ds.TakeScreenshotOnImage("Hold Applications was not showing in the Hold Panle After Approval in ESS Side ", "",FolderName);
			}
			
			for(int i=1;i<=BaseXpath.length();i++) {
				String TravelSettlementID=ds.XpGetText(BaseXpath+"["+i+"]/td[2]/a");
				if(TravelSettlementID.equalsIgnoreCase(ExpectedTravelID)) {
					ds.makeGreen("xpath", (BaseXpath+"["+i+"]/td[2]/a"));
					
					ds.xClick(BaseXpath+"["+i+"]/td[2]/a");
					
					FolderName =FolderName +"_After_Hold_The_Application";
					
					ESS_Travel_Settlement_App_Approval_Expense_Details_Validation();
					ESS_Travel_Settlement_App_Approval_Travel_Details_Validation();
					ESS_Travel_Settlement_App_Approval_Booking_Details_Validation();
					ESS_Travel_Settlement_App_Approval_Agenda_Details_Validation();				
					
					
					break;
				}else if(i==BaseXpath.length()){
					ds.makeRed("xpath", (BaseXpath+"["+i+"]/td[2]/a"));
					ds.TakeScreenshotOnImage("Hold Application was not showing in the Hold Panle After Approval in ESS Side ", "Expected Travel Application ID: "+ExpectedTravelID+",, Actual Travel Application ID: "+TravelSettlementID,FolderName);
				}
			
			}
			
			ds.ESSLogOut();
			
			// TODO Hold Verification Code
			ESS_Travel_Settlement_Application_Creation.ESS_Travel_Settlement_Applicant_Login();
			ds.xClick("//label[normalize-space()='Hold']");
			
			BaseXpath = "(//table[@id='tblrp'])[1]/tbody//tr";
			if(BaseXpath.length()<1) {
				ds.TakeScreenshotOnImage("Hold Applications was not showing in the Hold Panle After Approval in ESS applicant side ", "",FolderName);
			}
			
			for(int i=1;i<=BaseXpath.length();i++) {
				String TravelSettlementID=ds.XpGetText(BaseXpath+"["+i+"]/td[2]/a");
				if(TravelSettlementID.equalsIgnoreCase(ExpectedTravelID)) {
					ds.makeGreen("xpath", (BaseXpath+"["+i+"]/td[2]/a"));
					
					break;
				}else if(i==BaseXpath.length()){
					ds.makeRed("xpath", (BaseXpath+"["+i+"]/td[2]/a"));
					ds.TakeScreenshotOnImage("Hold Application was not showing in the Hold Panle After Approval in ESS applicant side  ", "Expected Travel Application ID: "+ExpectedTravelID+",, Actual Travel Application ID: "+TravelSettlementID,FolderName);
				}
			}
			ESS_Travel_Settlement_Application_Creation.ESS_Travel_Settlement_ApplicantLogout();
			
			break;
		}
		}

	}

	


}
