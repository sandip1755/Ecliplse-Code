package Admin_Side;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import BaseSetup.DriverSetup;
import CommonClasses.Booking_Details_Creation_and_Validation;
import CommonClasses.Travel_Application_Data;
import CommonClasses.Travel_Settlement_Application_Data;
import CommonClasses.Travel_User_Details;
import ESS_Travel.ESS_Travel_Settlement_Application_Creation;
import ESS_Travel.Get_User_Expense_Limits_for_Travel_Settlemetns;

public class Admin_Travel_Settlement_Application_Approval {

	static 	DriverSetup ds = new DriverSetup();
	static String FolderName ="Admin_Settlement_Appli_Approval";




	@Test(priority = 1)
	public static void Admin_Travel_Settlement_Application_Approval_Login() throws Exception {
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
			ds.xClick("//span[normalize-space()='Travel Reimbursement Approvals']");
			Thread.sleep(500);
		} catch (Exception e) {
			ds.PageRefresh();
			Thread.sleep(500);
			ds.xClick("//span[normalize-space()='Loan/Claim']");
			Thread.sleep(500);
			ds.xClick("//span[normalize-space()='Travel']");
			Thread.sleep(500);
			ds.xClick("//span[normalize-space()='Travel Reimbursement Approvals']");
		}

		ds.xClick("//label[normalize-space()='Pending']");


	}

	@Test(dependsOnMethods = "Admin_Travel_Settlement_Application_Approval_Login", priority = 1)
	public static void Admin_Travel_Settlement_App_Approval_Duplication_Validation_and_Application_Selection() throws Exception {
		ds.ImpWait(4);

		List<String>totalTravelRecordsID = new ArrayList<String>();
		String TravelApplicationID= Travel_Application_Data.get_Travel_Application_ID();

		ds.xClick("//label[normalize-space()='Pending']");
		int totalExistingTravelRecords=ds.xTotalRecords("//table[@id='tblrp']/tbody/tr")-1;

		for(int a=1;a<=totalExistingTravelRecords;a++) {
			String applicationID=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+(a+1)+"]/td[2]");			
			totalTravelRecordsID.add(applicationID);			
		}

		// duplication validation
		HashSet<String> set = new HashSet<>(totalTravelRecordsID);

		if (set.size() < totalTravelRecordsID.size()) {
			System.err.println("There are duplicates in the Travel Records");	            
			ds.makeRed("x", "//table[@id='tblrp']/tbody/tr/td[2]"); 
			ds.TakeScreenshotOnImage("Duplicate Travel Records was Generating in ESS travel Settlement Approver Side","",FolderName);	            
		} else {
			System.out.println("There are No duplicates in the Travel Records in Admin travel Settlement Approver Side");
		}

		for(int a=1;a<=totalExistingTravelRecords;a++) {			
			String applicationID=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+(a+1)+"]/td[2]/a");			
			if(applicationID.equalsIgnoreCase(TravelApplicationID)) {
				ds.xClick("//table[@id='tblrp']/tbody/tr["+(a+1)+"]/td[2]/a");
				Assert.assertTrue(true);
				break;				
			}else if(a==totalExistingTravelRecords) {
				ds.TakeScreenshotOnImage("Travel Settlement Application Id was Not showing in the Admin side","",FolderName);
				Assert.assertTrue(false);
			}			
		}
		if(totalExistingTravelRecords<1) {
			ds.TakeScreenshotOnImage("Travel Settlement Application Id was Not showing in the Admin side","",FolderName);
			Assert.assertTrue(false);			
		}
	}

	@Test(dependsOnMethods = "Admin_Travel_Settlement_App_Approval_Duplication_Validation_and_Application_Selection", priority = 2)
	public static void Admin_Travel_Settlement_App_Approval_Applicant_Profile_Validation() throws Exception {
		ds.ImpWait(4);

		String Issues ="";
		// User Profile Data at ApproverSide

		String EmployeeNameID = "ctl00_ContentPlaceHolder3_Text_Emp_Name",
				BandID = "ctl00_ContentPlaceHolder3_lblbandname",
				BranchNameID = "ctl00_ContentPlaceHolder3_Txt_Branch",
				DesignationID = "ctl00_ContentPlaceHolder3_lbl_desig",
				DepartmentID = "ctl00_ContentPlaceHolder3_lbldepartment",
				GradeID = "ctl00_ContentPlaceHolder3_lbl_grade",
				EmpTypeID = "ctl00_ContentPlaceHolder3_lblTypeName",
				BussSegmentID = "ctl00_ContentPlaceHolder3_lblSegmentName",
				VerticalNameID = "ctl00_ContentPlaceHolder3_lblVerticalName",
				SubVerticalNameID = "ctl00_ContentPlaceHolder3_lblSubVerticalName",
				CategoryID = "ctl00_ContentPlaceHolder3_lblCatName",
				SubBranchID = "ctl00_ContentPlaceHolder3_lblSubBranchName";


		String EmployeeName = ds.idGetText(EmployeeNameID),
				Band = ds.idGetText(BandID),
				BranchName = ds.IDGetAttriVal(BranchNameID,"value"),
				Designation = ds.idGetText(DesignationID),
				Department = ds.idGetText(DepartmentID),
				Grade = ds.idGetText(GradeID),
				EmpType = ds.idGetText(EmpTypeID),
				BussSegment = ds.idGetText(BussSegmentID),
				VerticalName = ds.idGetText(VerticalNameID),
				SubVerticalName = ds.idGetText(SubVerticalNameID),
				Category = ds.idGetText(CategoryID),
				SubBranch = ds.idGetText(SubBranchID);

		// Expected :User Profile Data		
		String Exp_EmployeeName = Travel_User_Details.get_Applicant_User_Name(),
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
				Exp_SubVerticalName = Travel_User_Details.get_Applicant_Sub_Vertical_Name();

		////////User Data Comparison

		boolean pic =false;

		// EmployeeName Validation
		if( (EmployeeName.contains(Exp_EmployeeName) && !EmployeeName.isEmpty()) || ( Exp_EmployeeName.startsWith("--") && EmployeeName.isEmpty()) ) {
			ds.makeGreen("id", EmployeeNameID);
		}else {
			pic=true;
			ds.makeRed("id", EmployeeNameID);
			Issues = Issues + "\n "+("Exp_EmployeeName: "+Exp_EmployeeName+" Actual :EmployeeName: "+EmployeeName);
		}


		// Band Validation
		if( (Band.equalsIgnoreCase(Exp_Band)&& !Band .isEmpty()) || ( Exp_Band.startsWith("--") && Band .isEmpty()) ) {
			ds.makeGreen("id", BandID );
		}else {
			pic=true;
			ds.makeRed("id", BandID );
			Issues = Issues + "\n "+("Expected :Band: "+Exp_Band+" Actual :Band: "+Band);
		}

		// BranchName Validation
		if( (BranchName.equalsIgnoreCase(Exp_BranchName)&& !BranchName .isEmpty()) || ( Exp_BranchName.startsWith("--") && BranchName .isEmpty()) ) {
			ds.makeGreen("id", BranchNameID );
		}else {
			pic=true;
			ds.makeRed("id", BranchNameID );
			Issues = Issues + "\n "+("Expected :BranchName: "+Exp_BranchName+" Actual :BranchName:"+BranchName);
		}

		// Designation Validation
		if( (Designation.equalsIgnoreCase(Exp_Designation)&& ! Designation.isEmpty()) || ( Exp_Designation.startsWith("--") && Designation.isEmpty()) ) {
			ds.makeGreen("id", DesignationID );
		}else {
			pic=true;
			ds.makeRed("id", DesignationID );
			Issues = Issues + "\n "+("Expected :Designation: "+Exp_Designation+" Actual :Designation: "+Designation);
		}

		// Department Validation
		if( (Department.equalsIgnoreCase(Exp_Department)&& ! Department.isEmpty()) || ( Exp_Department.startsWith("--") && Department.isEmpty()) ) {
			ds.makeGreen("id", DepartmentID );
		}else {
			pic=true;
			ds.makeRed("id", DepartmentID );
			Issues = Issues + "\n "+("Expected :Department: "+Exp_Department+" Actual :Department: "+Department);
		}

		// Grade Validation
		if( (Grade.equalsIgnoreCase(Exp_Grade)&& ! Grade.isEmpty()) || ( Exp_Grade.startsWith("--") && Grade.isEmpty()) ) {
			ds.makeGreen("id", GradeID );
		}else {
			pic=true;
			ds.makeRed("id", GradeID );
			Issues = Issues + "\n "+("Expected :Grade: "+Exp_Grade+" Actual :Grade: "+Grade);
		}

		// EmpType Validation
		if( (EmpType.equalsIgnoreCase(Exp_EmpType)&& ! EmpType.isEmpty()) || ( Exp_EmpType.startsWith("--") && EmpType.isEmpty()) ) {
			ds.makeGreen("id", EmpTypeID );
		}else {
			pic=true;
			ds.makeRed("id",EmpTypeID );
			Issues = Issues + "\n "+("Expected :EmpType: "+Exp_EmpType+" Actual :EmpType: "+EmpType);
		}

		// BussSegment Validation
		if( (BussSegment.equalsIgnoreCase(Exp_BussSegment)&& ! BussSegment.isEmpty()) || ( Exp_BussSegment.startsWith("--") && BussSegment.isEmpty()) ) {
			ds.makeGreen("id", BussSegmentID);
		}else {
			pic=true;
			ds.makeRed("id", BussSegmentID);
			Issues = Issues + "\n "+("Expected :BussSegment: "+Exp_BussSegment+" Actual :BussSegment: "+BussSegment);
		}

		// VerticalName Validation
		if( (VerticalName.equalsIgnoreCase(Exp_VerticalName)&& ! VerticalName.isEmpty()) || ( Exp_VerticalName.startsWith("--") && VerticalName.isEmpty()) ) {
			ds.makeGreen("id", VerticalNameID );
		}else {
			pic=true;
			ds.makeRed("id", VerticalNameID );
			Issues = Issues + "\n "+("Expected :VerticalName: "+Exp_VerticalName+" Actual :VerticalName: "+VerticalName);
		}

		// SubVerticalName Validation
		if( (SubVerticalName.equalsIgnoreCase(Exp_SubVerticalName)&& ! SubVerticalName.isEmpty()) || ( Exp_SubVerticalName.startsWith("--") && SubVerticalName.isEmpty()) ) {
			ds.makeGreen("id", SubVerticalNameID );
		}else {
			pic=true;
			ds.makeRed("id", SubVerticalNameID );
			Issues = Issues + "\n "+("Expected :SubVerticalName: "+Exp_SubVerticalName+" Actual :SubVerticalName: "+SubVerticalName);
		}

		// Category Validation
		if( (Category.equalsIgnoreCase(Exp_Category)&& ! Category.isEmpty()) || ( Exp_Category.startsWith("--") && Category.isEmpty()) ) {
			ds.makeGreen("id", CategoryID );
		}else {
			pic=true;
			ds.makeRed("id", CategoryID );
			Issues = Issues + "\n "+("Expected :Category: "+Exp_Category+" Actual :Category: "+Category);
		}

		// SubBranch Validation
		if( (SubBranch.equalsIgnoreCase(Exp_SubBranch)&& ! SubBranch.isEmpty()) ||(Exp_SubBranch.startsWith("--") && SubBranch.isEmpty()) ) {
			ds.makeGreen("id", SubBranchID);
		}else {
			pic=true;
			ds.makeRed("id", SubBranchID );
			Issues = Issues + "\n "+("Expected :SubBranch: "+Exp_SubBranch+" Actual :SubBranch: "+SubBranch);
		}


		if(pic==true) {
			ds.TakeScreenshotOnImage("User Profile data in Admin travel Settlement Approver side was not matching with Actual data ",Issues, FolderName);
		}

	}


	@Test(dependsOnMethods = "Admin_Travel_Settlement_App_Approval_Applicant_Profile_Validation", priority = 1)
	public static void Admin_Travel_Settlement_Approval_Amounts_Insert_And_Validation() throws Exception {

		ds.ImpWait(5);

		ds.xClick("//td[normalize-space()='Expense Detail']");

		double Total_Advance_Amount = Travel_Settlement_Application_Data.get_Approved_Travel_Advance_Expense_Amount();
		double Actual_Travel_Advance_Amount = Double.valueOf(ds.IDGetAttriVal("ctl00_ContentPlaceHolder3_Txt_Advance", "value"));

		if (Total_Advance_Amount == Actual_Travel_Advance_Amount) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Txt_Advance");
		} else {
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_Txt_Advance");
			ds.TakeScreenshotOnImage("Travel Adcance Amount showing Wrong in Settlement Application","Expected_Travel_Advance_Amount: " + Total_Advance_Amount
					+ ", Actual_Travel_Advance_Amount: " + Actual_Travel_Advance_Amount,FolderName);
		}

		// Expense Incurred Validation
		double Applicant_selfPay_Amount = Travel_Settlement_Application_Data.get_Settlement_Total_Self_Paid_Amount();
		double Applicant_CompanyPay_Amount = Travel_Settlement_Application_Data.get_Settlement_Company_Paid_Amount();
		double Total_Expected_Expense_Inccured=Applicant_selfPay_Amount+Applicant_CompanyPay_Amount;		
		double Total_Actual_Expense_Inccured=Double.valueOf(ds.IDGetAttriVal("ctl00_ContentPlaceHolder3_Txt_Expense", "value"));

		if(Total_Expected_Expense_Inccured==Total_Actual_Expense_Inccured) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Txt_Expense");			
		}else {
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_Txt_Expense");
			ds.TakeScreenshotOnImage("Expense Incurrend Amount Showing Wrong in Settlement Approval Side ", 
					"Total_Expected_Expense_Inccured: "+Total_Expected_Expense_Inccured+",, Total_Actual_Expense_Inccured: "+Total_Actual_Expense_Inccured,FolderName);
		}



		boolean Approve_As_Effect_In_Salary = Travel_Settlement_Application_Data.get_Settlement_Approve_As_Effect_In_Salary();
		boolean Approve_As_Per_Limit = Travel_Settlement_Application_Data.get_Settlement_Approve_As_Per_Limit();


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

			Actual_Total_Approved_SelfPay_Limit_Amount = Double.valueOf( ds.idGetText("ctl00_ContentPlaceHolder3_GridView1_ctl09_lblAppTotal"));

			if(Actual_Total_Approved_SelfPay_Limit_Amount==Expected_Total_Approved_SelfPay_Limit_Amount) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder3_GridView1_ctl09_lblAppTotal");
			}else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder3_GridView1_ctl09_lblAppTotal");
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
				int TotalExpensesInExcelFile= Travel_Settlement_Application_Data.get_Settlement_Total_Expenses_Records();

				for(int j=1;j<=TotalExpensesInExcelFile;j++) {
					String Exp_ExpenseType = Travel_Settlement_Application_Data.get_Settlement_Expense_Type(j);

					if(Exp_ExpenseType.equalsIgnoreCase(ExpenseType)) {

						double Approval_Percentage = Travel_Settlement_Application_Data.get_Settlement_Expense_Approval_Amount_Percentage(j);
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


		// Bottom Side AMounts validation, Not applicable in admin side
		/*{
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
		} */

	}


	@Test(dependsOnMethods = "Admin_Travel_Settlement_App_Approval_Duplication_Validation_and_Application_Selection", priority = 3)
	public static void Admin_Travel_Settlement_App_Approval_Expense_Details_Validation() throws Exception {

		ds.ImpWait(5);
		ds.xClick("//td[normalize-space()='Expense Detail']");

		double Self_Paid_Amount = 0;
		double Company_Paid_Amount = 0;

		// Expense Page Side Columns mapping
		int Expense_Type_Column = 0, City_Column = 0, Travel_Mode_Column = 0, For_Date_Column = 0, From_Time_Column = 0,
				To_Time_Column = 0, Duration_Column = 0, No_of_Days_Column = 0, Limit_Amount_Column = 0, Expense_KM_Column = 0,
				Expense_Amount_Column = 0, Diff_Amount_Column = 0, Self_Pay_Column = 0, Comments_Column = 0,
				Receipt_Missing_Column = 0, Guest_Name_Column = 0, Other_Employee_Column = 0, Upload_File_Column = 0;

		// Expense Page Side Columns Visibility
		boolean Expense_Type_Column_Visibile = false, City_Column_Visibile = false, Travel_Mode_Column_Visibile = false,
				For_Date_Column_Visibile = false, From_Time_Column_Visibile = false, To_Time_Column_Visibile = false,
				Duration_Column_Visibile = false, No_of_Days_Column_Visibile = false, Limit_Amount_Column_Visibile = false,
				Expense_KM_Column_Visibile = false, Expense_Amount_Column_Visibile = false, Diff_Amount_Column_Visibile = false,
				Self_Pay_Column_Visibile = false, Comments_Column_Visibile = false, Receipt_Missing_Column_Visibile = false,
				Guest_Name_Column_Visibile = false, Other_Employee_Column_Visibile = false, Upload_File_Column_Visibile = false;


		int Total_Expenses_Table_Headers = ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder3_GridView1']//tr[1]/th");

		for (int i = 1; i <= Total_Expenses_Table_Headers; i++) {

			String HeaderName = ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder3_GridView1']//tr[1]/th[" + i + "]");

			// Storing the Details of Expense Type
			if (HeaderName.contains("Expense Type")) { Expense_Type_Column = i; Expense_Type_Column_Visibile = true; }
			// Storing the Details of City
			if (HeaderName.contains("City")) { City_Column = i; City_Column_Visibile = true; }
			// Storing the Details of Travel Mode
			if (HeaderName.contains("Travel Mode")) { Travel_Mode_Column = i; Travel_Mode_Column_Visibile = true; }
			// Storing the Details of For Date
			if (HeaderName.contains("For Date")) { For_Date_Column = i; For_Date_Column_Visibile = true; }
			// Storing the Details of From Time
			if (HeaderName.contains("From Time")) { From_Time_Column = i; From_Time_Column_Visibile = true; }
			// Storing the Details of To Time
			if (HeaderName.contains("To Time")) { To_Time_Column = i; To_Time_Column_Visibile = true; }
			// Storing the Details of Duration
			if (HeaderName.contains("Duration")) { Duration_Column = i; Duration_Column_Visibile = true; }
			// Storing the Details of No of Days
			if (HeaderName.contains("No of Days")) { No_of_Days_Column = i; No_of_Days_Column_Visibile = true; }
			// Storing the Details of Limit Amount
			if (HeaderName.contains("Limit Amount")) { Limit_Amount_Column = i; Limit_Amount_Column_Visibile = true; }
			// Storing the Details of Expense KM
			if (HeaderName.contains("Expense KM")) { Expense_KM_Column = i; Expense_KM_Column_Visibile = true; }
			// Storing the Details of Expense Amount
			if (HeaderName.equalsIgnoreCase("Amount")) { Expense_Amount_Column = i; Expense_Amount_Column_Visibile = true; }
			// Storing the Details of Diff Amount
			if (HeaderName.contains("Diff Amount")) { Diff_Amount_Column = i; Diff_Amount_Column_Visibile = true; }
			// Storing the Details of Self Pay
			if (HeaderName.contains("Self Pay")) { Self_Pay_Column = i; Self_Pay_Column_Visibile = true; }
			// Storing the Details of Comments
			if (HeaderName.contains("Comments")) { Comments_Column = i; Comments_Column_Visibile = true; }
			// Storing the Details of Receipt Missing
			if (HeaderName.contains("Receipt Missing")) { Receipt_Missing_Column = i; Receipt_Missing_Column_Visibile = true; }
			// Storing the Details of Guest Name
			if (HeaderName.contains("Guest Name")) { Guest_Name_Column = i; Guest_Name_Column_Visibile = true; }
			// Storing the Details of Other-Employee
			if (HeaderName.contains("Other-Employee")) { Other_Employee_Column = i; Other_Employee_Column_Visibile = true; }
			// Storing the Details of Uploaded Receipt
			if (HeaderName.contains("Uploaded Reciept")) { Upload_File_Column = i; Upload_File_Column_Visibile = true; }

		} // Column data allocation for loop end


		int totalExpeses = Travel_Settlement_Application_Data.get_Settlement_Total_Expenses_Records();
		for (int Creation = 1; Creation <= totalExpeses; Creation++) {

			String Expense_Type = Travel_Settlement_Application_Data.get_Settlement_Expense_Type(Creation);

			// Getting the Given Expense Master data
			int MasterRowNo = 0;
			{
				int Total_Expenses_In_Master = Travel_Settlement_Application_Data.get_Expense_Master_Total_Expense_In_Excel();
				for (int find = 1; find <= Total_Expenses_In_Master; find++) {
					String ExpenseName = Travel_Settlement_Application_Data.get_Expense_Master_Expense_Type_Name(find);
					if (Expense_Type.equalsIgnoreCase(ExpenseName)) {
						MasterRowNo = find;
						break;
					}
				}
			}

			// Getting the Expense Master Settings Details

			boolean Show_From_Time_Setting = Travel_Settlement_Application_Data.get_Expense_Master_Show_From_Time_Setting(MasterRowNo);
			boolean Fuel_Rate_Setting = Travel_Settlement_Application_Data.get_Expense_Master_Fuel_Rate_Setting(MasterRowNo);
			boolean Display_Travel_Mode_Setting = Travel_Settlement_Application_Data.get_Expense_Master_Display_Travel_Mode_Setting(MasterRowNo);
			boolean GST_Applicable_Setting = Travel_Settlement_Application_Data.get_Expense_Master_GST_Applicable_Setting(MasterRowNo);
			boolean Guest_Name_Setting = Travel_Settlement_Application_Data.get_Expense_Master_Guest_Name_Setting(MasterRowNo);
			String Expense_Limits_Sheet_Name = Travel_Settlement_Application_Data.get_Expense_Master_Expense_Limits_Sheet_Name(MasterRowNo);

			//// Verifying the Travel settlement Application Expense details

			int CurrentFillingRow = 1 + Creation;
			String BaseXpath = "//table[@id='ctl00_ContentPlaceHolder3_GridView1']//tr[" + CurrentFillingRow + "]/td";

			boolean pic =false;
			String Issues = "";

			if (Expense_Type_Column_Visibile == true) {
				String Actual_Expense_Type = ds.XpGetText(BaseXpath + "[" + Expense_Type_Column + "]//span[1]");
				String Expected_Expense_Type = Expense_Type;

				if (Actual_Expense_Type.equals(Expected_Expense_Type)) {
					ds.makeGreen("x", BaseXpath + "[" + Expense_Type_Column + "]//span[1]");
				} else {
					pic=true;
					Issues = Issues +"\n "+("Expected_Expense_Type : "+Expected_Expense_Type+",Actual_Expense_Type : "+Actual_Expense_Type);

					ds.makeRed("x", BaseXpath + "[" + Expense_Type_Column + "]//span[1]");
				}
			}

			if (City_Column_Visibile == true) {
				String Expected_City = Travel_Settlement_Application_Data.get_Settlement_Expense_City(Creation);
				String Actual_City = ds.XpGetText(BaseXpath + "[" + City_Column + "]//span[1]");

				if (Actual_City.equals(Expected_City)) {
					ds.makeGreen("x", BaseXpath + "[" + City_Column + "]//span[1]");
				} else {
					pic=true;
					Issues = Issues +"\n "+("Expected_City : "+Expected_City+",Actual_City : "+Actual_City);			    	

					ds.makeRed("x", BaseXpath + "[" + City_Column + "]//span[1]");
				}
			}

			if (Travel_Mode_Column_Visibile == true && Display_Travel_Mode_Setting == true) {
				boolean Expected_Travel_Mode_Fillup = Travel_Settlement_Application_Data.get_Settlement_Expense_Travel_Mode_Fill_Up(Creation);
				String Actual_Travel_Mode = ds.XpGetText(BaseXpath + "[" + Travel_Mode_Column + "]//span[1]");


				if (Actual_Travel_Mode.equals(Boolean.toString(Expected_Travel_Mode_Fillup))) {
					ds.makeGreen("x", BaseXpath + "[" + Travel_Mode_Column + "]//span[1]");
				} else {
					pic=true;
					Issues = Issues +"\n "+("Expected_Travel_Mode_Fillup : "+Expected_Travel_Mode_Fillup+",Actual_Travel_Mode : "+Actual_Travel_Mode);

					ds.makeRed("x", BaseXpath + "[" + Travel_Mode_Column + "]//span[1]");
				}
			}

			if (For_Date_Column_Visibile == true) {
				String Expected_For_Date = Travel_Settlement_Application_Data.get_Settlement_Expense_For_Date(Creation);
				String Actual_For_Date = ds.XpGetText(BaseXpath + "[" + For_Date_Column + "]//span[1]");

				if (Actual_For_Date.equals(Expected_For_Date)) {
					ds.makeGreen("x", BaseXpath + "[" + For_Date_Column + "]//span[1]");
				} else {
					pic=true;
					Issues = Issues +"\n "+("Expected_For_Date : "+Expected_For_Date+",Actual_For_Date : "+Actual_For_Date);

					ds.makeRed("x", BaseXpath + "[" + For_Date_Column + "]//span[1]");
				}
			}

			if (From_Time_Column_Visibile == true && Show_From_Time_Setting == true) {
				String Expected_From_Time =ds.TimeToString12HrFormatWithAmPm(Travel_Settlement_Application_Data.get_Settlement_Expense_From_Time(Creation));
				String Actual_From_Time = ds.XpGetAttriVal(BaseXpath + "[" + From_Time_Column + "]//input[1]","value");


				if (Actual_From_Time.equals(Expected_From_Time)) {
					ds.makeGreen("x", BaseXpath + "[" + From_Time_Column + "]//input[1]");
				} else {
					pic=true;
					Issues = Issues +"\n "+("Expected_From_Time : "+Expected_From_Time+", Actual_From_Time: "+Actual_From_Time);

					ds.makeRed("x", BaseXpath + "[" + From_Time_Column + "]//input[1]");
				}
			}


			if (To_Time_Column_Visibile == true && Show_From_Time_Setting == true) {
				String Expected_To_Time =ds.TimeToString12HrFormatWithAmPm( Travel_Settlement_Application_Data.get_Settlement_Expense_To_Time(Creation));
				String Actual_To_Time = ds.XpGetAttriVal(BaseXpath + "[" + To_Time_Column + "]//input[1]","value");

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
				double Expected_Duration =ds.TimeToDecimalValue(Travel_Settlement_Application_Data.get_Settlement_Expense_Duration(Creation));
				double Actual_Duration =Double.valueOf(ds.XpGetText(BaseXpath + "[" + Duration_Column + "]//span[1]"));


				if (Actual_Duration==(Expected_Duration)) {
					ds.makeGreen("x", BaseXpath + "[" + Duration_Column + "]//span[1]");
				} else {
					pic=true;
					Issues = Issues +"\n "+("Expected_Duration : "+Expected_Duration+",Actual_Duration : "+Actual_Duration);

					ds.makeRed("x", BaseXpath + "[" + Duration_Column + "]//span[1]");
				}
			}

			if (No_of_Days_Column_Visibile == true) {
				double Expected_No_of_Days = Travel_Settlement_Application_Data.get_Settlement_Expense_No_of_Days(Creation);
				double Actual_No_of_Days =Double.valueOf(ds.XpGetText(BaseXpath + "[" + No_of_Days_Column + "]//span[1]"));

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
				double Expected_Limit_Amount = Travel_Settlement_Application_Data.get_Settlement_Expense_Limit_Amount(Creation);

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
				double Expected_Expense_KM = Travel_Settlement_Application_Data.get_Settlement_Expense_Expense_KM(Creation);
				double Actual_Expense_KM =Double.valueOf(ds.XpGetAttriVal(BaseXpath + "[" + Expense_KM_Column + "]//input[1]","value"));			    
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
				Expected_Expense_Amount = Travel_Settlement_Application_Data.get_Settlement_Expense_Expense_Amount(Creation);
				double Actual_Expense_Amount =Double.valueOf(ds.XpGetText(BaseXpath + "[" + Expense_Amount_Column + "]//span[1]"));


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


				if (Actual_Diff_Amount==Expected_Diff_Amount) {
					ds.makeGreen("x", BaseXpath + "[" + Diff_Amount_Column + "]//span[1]");
				} else {
					pic=true;
					Issues = Issues +"\n "+("Expected_Diff_Amount : "+Expected_Diff_Amount+",Actual_Diff_Amount : "+Actual_Diff_Amount);

					ds.makeRed("x", BaseXpath + "[" + Diff_Amount_Column + "]//span[1]");
				}
			}

			if (Self_Pay_Column_Visibile == true) {
				boolean Expected_Self_Pay = Travel_Settlement_Application_Data.get_Settlement_Expense_Self_Pay(Creation);
				String Actual_Self_Pay = ds.XpGetText(BaseXpath + "[" + Self_Pay_Column + "]//span[1]");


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
				String Expected_Comments = Travel_Settlement_Application_Data.get_Settlement_Expense_Comments(Creation);
				String Actual_Comments = ds.XpGetText(BaseXpath + "[" + Comments_Column + "]//span[1]");


				if (Actual_Comments.equals(Expected_Comments)) {
					ds.makeGreen("x", BaseXpath + "[" + Comments_Column + "]//span[1]");
				} else {
					pic=true;
					Issues = Issues +"\n "+("Expected_Comments : "+Expected_Comments+", Actual_Comments: "+Actual_Comments);

					ds.makeRed("x", BaseXpath + "[" + Comments_Column + "]//span[1]");
				}
			}

			if (Receipt_Missing_Column_Visibile == true && Upload_File_Column_Visibile == true) {
				boolean Expected_Receipt_Missing = Travel_Settlement_Application_Data.get_Settlement_Expense_Receipt_Missing(Creation);
				String Actual_Receipt_Missing = ds.XpGetText(BaseXpath + "[" + Receipt_Missing_Column + "]//span[1]");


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

			boolean Other_Employee_Applicable = Travel_Settlement_Application_Data.get_Settlement_Expense_Other_Employee_Available(Creation);
			if (Other_Employee_Column_Visibile == true && Other_Employee_Applicable == true) {
				String Expected_Other_Employee = Travel_Settlement_Application_Data.get_Settlement_Expense_Other_Employee(Creation);
				String Actual_Other_Employee = ds.XpGetText(BaseXpath + "[" + Other_Employee_Column + "]//span[1]");


				if (Actual_Other_Employee.equals(Expected_Other_Employee)) {
					ds.makeGreen("x", BaseXpath + "[" + Other_Employee_Column + "]//span[1]");
				} else {
					pic=true;
					Issues = Issues +"\n "+("Expected_Other_Employee : "+Expected_Other_Employee+", Actual_Other_Employee: "+Actual_Other_Employee);
					System.out.println(Issues);
					ds.makeRed("x", BaseXpath + "[" + Other_Employee_Column + "]//span[1]");
				}
			}

			boolean Guest_Name_Applicable = Travel_Settlement_Application_Data.get_Settlement_Expense_Guest_Name_Available(Creation); 
			if (Guest_Name_Column_Visibile == true && Guest_Name_Applicable == true && Guest_Name_Setting==true) {
				String Expected_Guest_Name = Travel_Settlement_Application_Data.get_Settlement_Expense_Guest_Name(Creation);
				String Actual_Guest_Name = ds.XpGetText(BaseXpath + "[" + Guest_Name_Column + "]//span[1]");


				if (Actual_Guest_Name.equals(Expected_Guest_Name)) {
					ds.makeGreen("x", BaseXpath + "[" + Guest_Name_Column + "]//span[1]");
				} else {
					pic=true;
					Issues = Issues +"\n "+("Expected_Guest_Name : "+Expected_Guest_Name+",Actual_Guest_Name : "+Actual_Guest_Name);					
					ds.makeRed("x", BaseXpath + "[" + Guest_Name_Column + "]//span[1]");
				}
			}

			if(pic==true) {
				ds.TakeScreenshotOnImage("In Admin Travel Seetlement Approver side Showing Wrong Expense Details in "+Creation+" Travle Expense ",Issues,FolderName);
			}
		}
	}

	@Test(dependsOnMethods = "Admin_Travel_Settlement_App_Approval_Duplication_Validation_and_Application_Selection", priority = 4)
	public static void Admin_Travel_Settlement_App_Approval_Travel_Details_Validation() throws Exception {
		ds.ImpWait(5);
		// Travel Request Page Side Columns mapping
		int Country_Column_No = 0, SO_No_From_To_Place_Column_No = 0, From_State_Column_No = 0, From_City_Column_No = 0,
				To_State_Column_No = 0, To_City_Column_No = 0, Reason_Column_No = 0, Project_Column_No = 0,
				Purpose_Company_Name_Column_No = 0, Instruct_By_Column_No = 0, Departure_Date_Column_No = 0,
				To_Date_Column_No = 0, Manager_Name_Column_No = 0, Application_Code_Column_No = 0;

		// Travel Request Page Side Columns Visibility
		boolean Country_Column_Visible = false, SO_No_From_To_Place_Column_Visible = false, From_State_Column_Visible = false,
				From_City_Column_Visible = false, To_State_Column_Visible = false, To_City_Column_Visible = false,
				Reason_Column_Visible = false, Project_Column_Visible = false, Purpose_Company_Name_Column_Visible = false,
				Instruct_By_Column_Visible = false, Departure_Date_Column_Visible = false, To_Date_Column_Visible = false,
				Manager_Name_Column_Visible = false, Application_Code_Column_Visible = false;


		ds.xClick("//td[normalize-space()='Travel Details']"); // click on the tab

		int Total_Travel_Details_Table_Headers = ds.xTotalRecords("(//table[@id='tblrp'])[1]//th");

		for (int i = 1; i <= Total_Travel_Details_Table_Headers; i++) {

			String HeaderName = ds.XpGetText("(//table[@id='tblrp'])[1]//th[" + i + "]/a");

			if (HeaderName.contains("Country")) { Country_Column_No = i; Country_Column_Visible = true; }
			else if (HeaderName.contains("SO_No_From_To_Place")) { SO_No_From_To_Place_Column_No = i; SO_No_From_To_Place_Column_Visible = true; }
			else if (HeaderName.contains("From State")) { From_State_Column_No = i; From_State_Column_Visible = true; }
			else if (HeaderName.contains("From City")) { From_City_Column_No = i; From_City_Column_Visible = true; }
			else if (HeaderName.contains("To State") || HeaderName.equalsIgnoreCase("State")) { To_State_Column_No = i; To_State_Column_Visible = true; }
			else if (HeaderName.contains("To City") || HeaderName.equalsIgnoreCase("City")) { To_City_Column_No = i; To_City_Column_Visible = true; }
			else if (HeaderName.contains("Travel Purpose") || HeaderName.contains("Company")) { Purpose_Company_Name_Column_No = i; Purpose_Company_Name_Column_Visible = true; }
			else if (HeaderName.contains("From Date")) { Departure_Date_Column_No = i; Departure_Date_Column_Visible = true; }
			else if (HeaderName.contains("To Date")) { To_Date_Column_No = i; To_Date_Column_Visible = true; }
			else if (HeaderName.contains("Manager Name")) { Manager_Name_Column_No = i; Manager_Name_Column_Visible = true; }
			else if (HeaderName.contains("Reason")) { Reason_Column_No = i; Reason_Column_Visible = true; }
			else if (HeaderName.contains("Project")) { Project_Column_No = i; Project_Column_Visible = true; }
			else if (HeaderName.contains("Instruct")) { Instruct_By_Column_No = i; Instruct_By_Column_Visible = true; }
			else if (HeaderName.contains("Application Code")) { Application_Code_Column_No = i; Application_Code_Column_Visible = true; }


		}

		int Total_Travel_Details_In_Table = ds.xTotalRecords("(//table[@id='tblrp'])[1]//tr[@class='middle_table class-border-left']") ;

		for (int i = 1; i <= Total_Travel_Details_In_Table; i++) {

			boolean pic = false;
			String Issue ="";

			String BaseXpath = ("(//table[@id='tblrp'])[1]//tr[@class='middle_table class-border-left'][" + (i) + "]");

			if (Application_Code_Column_Visible == true) {
				String Expected_Application_Code = Travel_Application_Data.get_Travel_Application_ID();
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
				String Expected_Country = Travel_Application_Data.get_Travel_Application_Country(i);
				String Actual_Country = ds.XpGetText(BaseXpath + "/td[" + Country_Column_No + "]");

				if (Expected_Country.equalsIgnoreCase(Actual_Country)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + Country_Column_No + "]"));
				} else {
					pic=true;
					Issue = Issue+"\n "+("Expected_Country : "+Expected_Country+", Actual_Country: "+Actual_Country); 
					ds.makeRed("x", (BaseXpath + "/td[" + Country_Column_No + "]"));
				}
			}

			if (SO_No_From_To_Place_Column_Visible == true) {
				String Expected_SO_No_From_To_Place = Travel_Application_Data.get_Travel_Application_SO_No__FromToPlace(i);
				String Actual_SO_No_From_To_Place = ds.XpGetText(BaseXpath + "/td[" + SO_No_From_To_Place_Column_No + "]");

				if (Expected_SO_No_From_To_Place.equalsIgnoreCase(Actual_SO_No_From_To_Place)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + SO_No_From_To_Place_Column_No + "]"));
				} else {
					pic=true;
					Issue = Issue+"\n "+("Expected_SO_No_From_To_Place : "+Expected_SO_No_From_To_Place+", Actual_SO_No_From_To_Place: "+Actual_SO_No_From_To_Place); 
					ds.makeRed("x", (BaseXpath + "/td[" + SO_No_From_To_Place_Column_No + "]"));
				}
			}

			if (From_State_Column_Visible == true) {
				String Expected_From_State = Travel_Application_Data.get_Travel_Application_From_State(i);
				String Actual_From_State = ds.XpGetText(BaseXpath + "/td[" + From_State_Column_No + "]");


				if (Expected_From_State.equalsIgnoreCase(Actual_From_State)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + From_State_Column_No + "]"));
				} else {
					pic=true;
					Issue = Issue+"\n "+("Expected_From_State : "+Expected_From_State+", Actual_From_State: "+Actual_From_State); 
					ds.makeRed("x", (BaseXpath + "/td[" + From_State_Column_No + "]"));
				}
			}

			if (From_City_Column_Visible == true) {
				String Expected_From_City = Travel_Application_Data.get_Travel_Application_From_City(i);
				String Actual_From_City = ds.XpGetText(BaseXpath + "/td[" + From_City_Column_No + "]");


				if (Expected_From_City.equalsIgnoreCase(Actual_From_City)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + From_City_Column_No + "]"));
				} else {
					pic=true;
					Issue = Issue+"\n "+("Expected_From_City : "+Expected_From_City+", Actual_From_City: "+Actual_From_City); 
					ds.makeRed("x", (BaseXpath + "/td[" + From_City_Column_No + "]"));
				}
			}

			if (To_State_Column_Visible == true) {
				String Expected_To_State = Travel_Application_Data.get_Travel_Application_To_State(i);
				String Actual_To_State = ds.XpGetText(BaseXpath + "/td[" + To_State_Column_No + "]");


				if (Expected_To_State.equalsIgnoreCase(Actual_To_State)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + To_State_Column_No + "]"));
				} else {
					pic=true;
					Issue = Issue+"\n "+("Expected_To_State : "+Expected_To_State+", Actual_To_State: "+Actual_To_State); 
					ds.makeRed("x", (BaseXpath + "/td[" + To_State_Column_No + "]"));
				}
			}

			if (To_City_Column_Visible == true) {
				String Expected_To_City = Travel_Application_Data.get_Travel_Application_To_City(i);
				String Actual_To_City = ds.XpGetText(BaseXpath + "/td[" + To_City_Column_No + "]");


				if (Expected_To_City.equalsIgnoreCase(Actual_To_City)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + To_City_Column_No + "]"));
				} else {
					pic=true;
					Issue = Issue+"\n "+("Expected_To_City : "+Expected_To_City+", Actual_To_City: "+Actual_To_City); 
					ds.makeRed("x", (BaseXpath + "/td[" + To_City_Column_No + "]"));
				}
			}

			if (Reason_Column_Visible == true) {
				String Expected_Reason = Travel_Application_Data.get_Travel_Application_Reason(i);
				String Actual_Reason = ds.XpGetText(BaseXpath + "/td[" + Reason_Column_No + "]");


				if (Expected_Reason.equalsIgnoreCase(Actual_Reason)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + Reason_Column_No + "]"));
				} else {
					pic=true;
					Issue = Issue+"\n "+("Expected_Reason : "+Expected_Reason+", Actual_Reason: "+Actual_Reason); 
					ds.makeRed("x", (BaseXpath + "/td[" + Reason_Column_No + "]"));
				}
			}

			if (Project_Column_Visible == true) {
				String Expected_Project = Travel_Application_Data.get_Travel_Application_Project(i);
				String Actual_Project = ds.XpGetText(BaseXpath + "/td[" + Project_Column_No + "]");


				if (Expected_Project.equalsIgnoreCase(Actual_Project)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + Project_Column_No + "]"));
				} else {
					pic=true;
					Issue = Issue+"\n "+("Expected_Project : "+Expected_Project+", Actual_Project: "+Actual_Project); 
					ds.makeRed("x", (BaseXpath + "/td[" + Project_Column_No + "]"));
				}
			}

			if (Purpose_Company_Name_Column_Visible == true) {
				String Expected_Purpose_Company_Name = Travel_Application_Data.get_Travel_Application_Purpose_Company(i);
				String Actual_Purpose_Company_Name = ds.XpGetText(BaseXpath + "/td[" + Purpose_Company_Name_Column_No + "]");


				if (Expected_Purpose_Company_Name.equalsIgnoreCase(Actual_Purpose_Company_Name)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + Purpose_Company_Name_Column_No + "]"));
				} else {
					pic=true;
					Issue = Issue+"\n "+("Expected_Purpose_Company_Name : "+Expected_Purpose_Company_Name+", Actual_Purpose_Company_Name: "+Actual_Purpose_Company_Name); 
					ds.makeRed("x", (BaseXpath + "/td[" + Purpose_Company_Name_Column_No + "]"));
				}
			}

			if (Instruct_By_Column_Visible == true) {
				String Expected_Instruct_By = Travel_Application_Data.get_Travel_Application_Instruct_By(i);
				String Actual_Instruct_By = ds.XpGetText(BaseXpath + "/td[" + Instruct_By_Column_No + "]");


				if (Expected_Instruct_By.equalsIgnoreCase(Actual_Instruct_By)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + Instruct_By_Column_No + "]"));
				} else {
					pic=true;
					Issue = Issue+"\n "+("Expected_Instruct_By : "+Expected_Instruct_By+", Actual_Instruct_By: "+Actual_Instruct_By); 
					ds.makeRed("x", (BaseXpath + "/td[" + Instruct_By_Column_No + "]"));
				}
			}

			if (Departure_Date_Column_Visible == true) {
				String Expected_Departure_Date = ds.DateToString(Travel_Application_Data.get_Travel_Application_From_Departure_Date(i));
				String Actual_Departure_Date = ds.XpGetText(BaseXpath + "/td[" + Departure_Date_Column_No + "]");


				if (Expected_Departure_Date.equalsIgnoreCase(Actual_Departure_Date)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + Departure_Date_Column_No + "]"));
				} else {
					pic=true;
					Issue = Issue+"\n "+("Expected_Departure_Date : "+Expected_Departure_Date+", Actual_Departure_Date: "+Actual_Departure_Date); 
					ds.makeRed("x", (BaseXpath + "/td[" + Departure_Date_Column_No + "]"));
				}
			}

			if (To_Date_Column_Visible == true) {
				String Expected_To_Date = ds.DateToString(Travel_Application_Data.get_Travel_Application_To_Date(i));
				String Actual_To_Date = ds.XpGetText(BaseXpath + "/td[" + To_Date_Column_No + "]");

				if (Expected_To_Date.equalsIgnoreCase(Actual_To_Date)) {
					ds.makeGreen("x", (BaseXpath + "/td[" + To_Date_Column_No + "]"));
				} else {
					pic=true;
					Issue = Issue+"\n "+("Expected_To_Date : "+Expected_To_Date+", Actual_To_Date: "+Actual_To_Date); 
					ds.makeRed("x", (BaseXpath + "/td[" + To_Date_Column_No + "]"));
				}
			}

			if (Manager_Name_Column_Visible == true) {
				String Expected_Manager_Name = Travel_User_Details.get_Applicant_Reporting_Manager();
				String Actual_Manager_Name = ds.XpGetText(BaseXpath + "/td[" + Manager_Name_Column_No + "]").split(". ")[1];

				if (Expected_Manager_Name.contains(Actual_Manager_Name)||(Actual_Manager_Name.contains(Expected_Manager_Name))) {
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
	}

	@Test(dependsOnMethods = "Admin_Travel_Settlement_App_Approval_Duplication_Validation_and_Application_Selection", priority = 5)
	public static void Admin_Travel_Settlement_App_Approval_Booking_Details_Validation() throws Exception {

		int Booking_Detai_Column_No = 0;

		ds.xClick("//td[normalize-space()='Travel Details']"); // click on the tab

		int Total_Travel_Details_Table_Headers = ds.xTotalRecords("(//table[@id='tblrp'])[1]//th");

		for (int i = 1; i <= Total_Travel_Details_Table_Headers; i++) {

			String HeaderName = ds.XpGetText("(//table[@id='tblrp'])[1]//th[" + i + "]/a");

			if (HeaderName.contains("Booking Detai")) {
				Booking_Detai_Column_No = i;
			}
		}

		int Total_Travel_Details_In_Table = ds.xTotalRecords("(//table[@id='tblrp'])[1]//tr[@class='middle_table class-border-left']");
		for (int i = 1; i <= Total_Travel_Details_In_Table; i++) {			

			// Closing the Existing opened Travel booking details window
			try {
				ds.xClick("//button[@type='button']");
				Thread.sleep(250);
			} catch (Exception e) {

			}

			ds.xClick("(//table[@id='tblrp'])[1]//tr[@class='middle_table class-border-left'][" + i + "]/td[" + Booking_Detai_Column_No + "]//img");
			String BaseXpath = "//div[@id='ctl00_ContentPlaceHolder3_Travel_Othr_Details']//table[@id='tblrp']";

			Booking_Details_Creation_and_Validation.Travel_Booking_Details_Validation(BaseXpath, i, FolderName);

		}

		// Closing the Existing opened Travel booking details window
		try {
			ds.xClick("//button[@type='button']");
			Thread.sleep(250);
		} catch (Exception e) {
		}

		String ExpectedTrcVocherNo = Travel_Settlement_Application_Data.get_Settlement_TRC_Voucher_No();
		String TrcVocherNo =ds.idGetText("ctl00_ContentPlaceHolder3_lblVoucherNo");

		if(!ExpectedTrcVocherNo.equalsIgnoreCase(TrcVocherNo)) {
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblVoucherNo");
			ds.TakeScreenshotOnImage(
					"In Settlement Application Approval TrcVocherNo Showing Wrong","ExpectedTrcVocherNo: "+ExpectedTrcVocherNo+" , Actual TrcVocherNo: "+TrcVocherNo, FolderName);
		}else {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblVoucherNo");
		}

	}

	@Test(dependsOnMethods = "Admin_Travel_Settlement_App_Approval_Duplication_Validation_and_Application_Selection", priority = 6)
	public static void Admin_Travel_Settlement_App_Approval_Agenda_Details_Validation() throws Exception {

		boolean Pic = false;
		String Issues = "";

		ds.xClick("//td[normalize-space()='Agenda Details']");

		{
			String Actual_Tour_Agenda_Planned = ds.idGetText("ctl00_ContentPlaceHolder3_txt_Tour_Agenda");
			String Actual_Business_Appointment_Planned = ds.idGetText("ctl00_ContentPlaceHolder3_Txt_bus_app");
			String Actual_Tour_Appointment_Planned = ds.idGetText("ctl00_ContentPlaceHolder3_txt_KRA");

			String Expected_Tour_Agenda_Planned = Travel_Application_Data.get_Tour_Agenda_Planned();
			String Expected_Business_Appointment_Planned = Travel_Application_Data.get_Business_Appointment_Agenda_Planned();
			String Expected_Tour_Appointment_Planned = Travel_Application_Data.get_Tour_Appointment_Agenda_Planned();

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
			String Expected_Tour_Agenda_Actual = Travel_Settlement_Application_Data.get_Tour_Agenda_Actual();
			String Expected_Business_Appointment_Actual = Travel_Settlement_Application_Data.get_Business_Appointment_Actual();
			String Expected_Tour_Appointment_Actual = Travel_Settlement_Application_Data.get_Tour_Appointment_Actual();

			String Tour_Agenda_Actual = ds.idGetText("ctl00_ContentPlaceHolder3_Txt_tour_Actual");
			String Business_Appointment_Actual = ds.idGetText("ctl00_ContentPlaceHolder3_Txt_bus_Actual");
			String Tour_Appointment_Actual = ds.idGetText("ctl00_ContentPlaceHolder3_Txt_AA_Actual");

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
	}


	public static void Admin_Travel_Settlement_App_Approval_Submission() throws Exception {
		ds.ImpWait(5);


		String Approval = Travel_Settlement_Application_Data.get_Travel_Settlement_Application_Approval(1);

		switch(Approval) {

		case("Approved"):{
			ds.idSendkeys("ctl00_ContentPlaceHolder3_RequiredFieldValidator1", "Admin Travel Settlement Application Approved Through Automation");
			ds.xClick("//label[normalize-space()='Approve']");



			break;
		}

		case("Rejected"):{
			ds.idSendkeys("ctl00_ContentPlaceHolder3_RequiredFieldValidator1", "Admin Travel Settlement Application Rejected Through Automation");
			ds.xClick("//label[normalize-space()='Reject']");




			break;
		}


		case("Hold"):{
			ds.idSendkeys("ctl00_ContentPlaceHolder3_RequiredFieldValidator1", "Admin Travel Settlement Application Hold Through Automation");
			ds.xClick("//label[normalize-space()='Hold']");



			break;
		}
		}

	}


}
