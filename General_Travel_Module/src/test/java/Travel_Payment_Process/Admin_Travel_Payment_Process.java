package Travel_Payment_Process;

import java.util.Date;
import java.util.Set;

import org.testng.Assert;
import org.testng.annotations.Test;

import All_Travel_Module_Creation_Data_Classes.Travel_Application_Data;
import All_Travel_Module_Creation_Data_Classes.Travel_Settlement_Application_Data;
import All_Travel_Module_Creation_Data_Classes.Travel_Settlement_Application_Data.Expense_Master_Settings;
import All_Travel_Module_Creation_Data_Classes.Travel_User_Details;
import BaseSetup.DriverSetup;

public class Admin_Travel_Payment_Process {

	static DriverSetup ds = new DriverSetup();
	static String Folder ="Admin_Travel_Payment_Process";


	@Test
	public static void Admin_Side_Travel_Payment_Approver_Login() throws Exception {

		ds.ImpWait(4);
		String URL = Travel_Application_Data.get_Travel_Application_URL();
		String AdminLoginID = Payment_Process_Data.get_Travel_Amount_Payment_UserID();

		ds.getURL(URL);
		ds.idSendkeys("txtusename", AdminLoginID);
		ds.idSendkeys("txtpassword", "ultimatixh4m5#");
		ds.idClick("btnlogin");

		ds.idDropDownSelect("ctl00_ContentPlaceHolder1_left_Emp_Search", "Employee Code");
	}

	@Test(dependsOnMethods = "Admin_Side_Travel_Payment_Approver_Login",priority = 1)
	public static void Admin_getting_Settlement_Approval_Code() throws Exception {
		ds.ImpWait(5);
		ds.xClick("//span[normalize-space()='Loan/Claim']");
		ds.xClick("//span[normalize-space()='Travel']");
		ds.xClick("//span[normalize-space()='Travel Reimbursement Approvals']");
		Thread.sleep(3000);
		ds.xClick("//label[normalize-space()='Sanctioned']");

		boolean pic =false;
		String Issues ="";

		int travelApplicationCodeCol = 0, travelApprovalCodeCol = 0, settlementApprovalCodeCol = 0,approvalDateCol = 0, employeeCodeCol = 0, employeeNameCol = 0,advanceAmountCol = 0, expenseCol = 0, approvedExpenseCol = 0,statusCol = 0;

		boolean travelApprovalCodeVisible = false, settlementApprovalCodeVisible = false,		approvalDateVisible = false, employeeCodeVisible = false, employeeNameVisible = false, advanceAmountVisible = false, expenseVisible = false, approvedExpenseVisible = false,	statusVisible = false;

		int totalHeaders = ds.xTotalRecords("//table[@id='tblrp']//tr[1]/td");

		for (int i = 1; i <= totalHeaders; i++) {
			String header = ds.XpGetText("//table[@id='tblrp']//tr[1]/td[" + i + "]");

			if (header.contains("Travel Application Code")) { travelApplicationCodeCol = i; }
			else if (header.contains("Travel Approval Code")) { travelApprovalCodeCol = i; travelApprovalCodeVisible = true; }
			else if (header.contains("Settlement Approval Code")) { settlementApprovalCodeCol = i; settlementApprovalCodeVisible = true; }
			else if (header.contains("Approval Date")) { approvalDateCol = i; approvalDateVisible = true; }
			else if (header.contains("Employee Code")) { employeeCodeCol = i; employeeCodeVisible = true; }
			else if (header.contains("Employee Name")) { employeeNameCol = i; employeeNameVisible = true; }
			else if (header.contains("Advance Amount")) { advanceAmountCol = i; advanceAmountVisible = true; }
			else if (header.equalsIgnoreCase("Expense")) { expenseCol = i; expenseVisible = true; }
			else if (header.contains("Approved Expense")) { approvedExpenseCol = i; approvedExpenseVisible = true; }
			else if (header.contains("Status")) { statusCol = i; statusVisible = true; }
		}

		String TravelApplicationCode = Travel_Application_Data.get_Travel_Application_ID();

		String BaseXpath = "//table[@id='tblrp']//tr";
		int totalRecords = ds.xTotalRecords(BaseXpath)-1;

		for(int i =1; i<=totalRecords;i++) {

			String ApplicationCode = ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+travelApplicationCodeCol+"]");

			if(ApplicationCode.equalsIgnoreCase(TravelApplicationCode)) {

				String TravelApprovalCode = travelApprovalCodeVisible ? ds.XpGetText(BaseXpath + "[" + (i + 1) + "]/td[" + travelApprovalCodeCol + "]") : "";
				String SettlementApprovalCode = settlementApprovalCodeVisible ? ds.XpGetText(BaseXpath + "[" + (i + 1) + "]/td[" + settlementApprovalCodeCol + "]") : "";
				String ApprovalDate = approvalDateVisible ? ds.XpGetText(BaseXpath + "[" + (i + 1) + "]/td[" + approvalDateCol + "]") : "";
				String EmpCode = employeeCodeVisible ? ds.XpGetText(BaseXpath + "[" + (i + 1) + "]/td[" + employeeCodeCol + "]") : "";
				String EmpName = employeeNameVisible ? ds.XpGetText(BaseXpath + "[" + (i + 1) + "]/td[" + employeeNameCol + "]") : "";
				double AdvanceAmt = advanceAmountVisible ?Double.valueOf(ds.XpGetText(BaseXpath + "[" + (i + 1) + "]/td[" + advanceAmountCol + "]")) : 0;
				double Expense = expenseVisible ?Double.valueOf( ds.XpGetText(BaseXpath + "[" + (i + 1) + "]/td[" + expenseCol + "]")) : 0;
				double ApprovedExpense = approvedExpenseVisible ?Double.valueOf( ds.XpGetText(BaseXpath + "[" + (i + 1) + "]/td[" + approvedExpenseCol + "]")) : 0;
				String Status = statusVisible ? ds.XpGetText(BaseXpath + "[" + (i + 1) + "]/td[" + statusCol + "]") : "";

				String ExpectedApprovalDate =ds.DateToString(Travel_Application_Data.get_Today_Date());
				String ExpectedEmpCode = Travel_User_Details.get_Applicant_User_ID();
				String ExpectedEmpName = Travel_User_Details.get_Applicant_User_Name();
				double ExpectedAdvanceAmt = Travel_Settlement_Application_Data.get_Approved_Travel_Advance_Expense_Amount();
				double ExpectedExpense = Expense_Master_Settings.get_Total_Expense_Amount_Applied();
				double ExpectedApprovedExpense = Travel_Settlement_Application_Data.get_Travel_approverd_SelfPay_Yes_Amount()+Travel_Settlement_Application_Data.get_Travel_approverd_SelfPay_No_Amount();
				String ExpectedStatus = "Senctioned";

				Travel_Settlement_Application_Data.put_Travel_Settlement_Approval_Code(SettlementApprovalCode);
				Travel_Settlement_Application_Data.put_Travel_Approval_Code(TravelApprovalCode);

				if (ApprovalDate.equals(ExpectedApprovalDate)) {
					ds.makeGreen("x", BaseXpath + "[" + (i + 1) + "]/td[" + approvalDateCol + "]");
				} else {
					ds.makeRed("x", BaseXpath + "[" + (i + 1) + "]/td[" + approvalDateCol + "]");
					pic = true;
					Issues += "\n Approval Date mismatch. Expected: " + ExpectedApprovalDate + " , Actual: " + ApprovalDate;
				}

				if (EmpCode.equals(ExpectedEmpCode)) {
					ds.makeGreen("x", BaseXpath + "[" + (i + 1) + "]/td[" + employeeCodeCol + "]");
				} else {
					ds.makeRed("x", BaseXpath + "[" + (i + 1) + "]/td[" + employeeCodeCol + "]");
					pic = true;
					Issues += "\n Employee Code mismatch. Expected: " + ExpectedEmpCode + " , Actual: " + EmpCode;
				}

				if (EmpName.contains(ExpectedEmpName)) {
					ds.makeGreen("x", BaseXpath + "[" + (i + 1) + "]/td[" + employeeNameCol + "]");
				} else {
					ds.makeRed("x", BaseXpath + "[" + (i + 1) + "]/td[" + employeeNameCol + "]");
					pic = true;
					Issues += "\n Employee Name mismatch. Expected: " + ExpectedEmpName + " , Actual: " + EmpName;
				}

				if ((int)AdvanceAmt == (int)ExpectedAdvanceAmt) {
					ds.makeGreen("x", BaseXpath + "[" + (i + 1) + "]/td[" + advanceAmountCol + "]");
				} else {
					ds.makeRed("x", BaseXpath + "[" + (i + 1) + "]/td[" + advanceAmountCol + "]");
					pic = true;
					Issues += "\n Advance Amount mismatch. Expected: " + ExpectedAdvanceAmt + " , Actual: " + AdvanceAmt;
				}

				if ((int)Expense == (int)ExpectedExpense){
					ds.makeGreen("x", BaseXpath + "[" + (i + 1) + "]/td[" + expenseCol + "]");
				} else {
					ds.makeRed("x", BaseXpath + "[" + (i + 1) + "]/td[" + expenseCol + "]");
					pic = true;
					Issues += "\n Expense mismatch. Expected: " + ExpectedExpense + " , Actual: " + Expense;
				}

				if ((int)ApprovedExpense == (int)ExpectedApprovedExpense) {
					ds.makeGreen("x", BaseXpath + "[" + (i + 1) + "]/td[" + approvedExpenseCol + "]");
				} else {
					ds.makeRed("x", BaseXpath + "[" + (i + 1) + "]/td[" + approvedExpenseCol + "]");
					pic = true;
					Issues += "\n Approved Expense mismatch. Expected: " + ExpectedApprovedExpense + " , Actual: " + ApprovedExpense;
				}

				if (Status.equals(ExpectedStatus)) {
					ds.makeGreen("x", BaseXpath + "[" + (i + 1) + "]/td[" + statusCol + "]");
				} else {
					ds.makeRed("x", BaseXpath + "[" + (i + 1) + "]/td[" + statusCol + "]");
					pic = true;
					Issues += "\n Status mismatch. Expected: " + ExpectedStatus + " , Actual: " + Status;
				}

				if(pic==true) {
					ds.TakeScreenshotOnImage("Applicant Details Showing Wrong in admin Travel Settlement Approval side ",Issues, Folder);
				}


				break;
			}
		}
	}

	@Test(dependsOnMethods = "Admin_Side_Travel_Payment_Approver_Login",priority = 2)
	public static void Admin_Travel_Document_Status_Update() throws Exception {
		ds.ImpWait(5);
		ds.xClick("//span[normalize-space()='Loan/Claim']");
		ds.xClick("//span[normalize-space()='Travel']");
		ds.xClick("//span[normalize-space()='Travel Approval']");
		ds.xClick("//label[normalize-space()='Approved']");
		Thread.sleep(3000);

		boolean pic = false;
		String Issues = "";

		int appCodeCol = 0, appDateCol = 0, empCodeCol = 0, empNameCol = 0, branchCol = 0, managerCol = 0;
		int statusCol = 0, docReceiveCol = 0, trcVoucherCol = 0, docStatusCol = 0, payoutStatusCol = 0;

		boolean appDateVisible = false, empCodeVisible = false, empNameVisible = false, branchVisible = false;
		boolean managerVisible = false, statusVisible = false, docReceiveVisible = false, trcVoucherVisible = false;
		boolean docStatusVisible = false, payoutStatusVisible = false;

		try {
			ds.idClick("ctl00_ContentPlaceHolder3_btnshow_all");
			Thread.sleep(3000);
		} catch (Exception e) {	}
		
		int totalHeaders = ds.xTotalRecords("//table[@id='tblrp']//tr[1]//td");

		// Map column indices based on headers
		for (int i = 1; i <= totalHeaders; i++) {
			String header = ds.XpGetText("//table[@id='tblrp']//tr[1]//td[" + i + "]");

			if (header.equalsIgnoreCase("Application Code")) { appCodeCol = i; }
			else if (header.equalsIgnoreCase("Application Date")) { appDateCol = i; appDateVisible = true; }
			else if (header.equalsIgnoreCase("Employee Code")) { empCodeCol = i; empCodeVisible = true; }
			else if (header.equalsIgnoreCase("Employee Name")) { empNameCol = i; empNameVisible = true; }
			else if (header.equalsIgnoreCase("Branch")) { branchCol = i; branchVisible = true; }
			else if (header.equalsIgnoreCase("Manager")) { managerCol = i; managerVisible = true; }
			else if (header.equalsIgnoreCase("Status")) { statusCol = i; statusVisible = true; }
			else if (header.equalsIgnoreCase("Doc Receive")) { docReceiveCol = i; docReceiveVisible = true; }
			else if (header.equalsIgnoreCase("TRC Voucher No")) { trcVoucherCol = i; trcVoucherVisible = true; }
			else if (header.equalsIgnoreCase("Document Status")) { docStatusCol = i; docStatusVisible = true; }
			else if (header.equalsIgnoreCase("Payout Status")) { payoutStatusCol = i; payoutStatusVisible = true; }
		}

		

		String TargetAppCode = Travel_Application_Data.get_Travel_Application_ID();
		String BaseXpath = "//table[@id='tblrp']//tr";
		int totalRecords = ds.xTotalRecords(BaseXpath) - 2;

		for (int i = 1; i <= totalRecords; i++) {
			String ApplicationCode = ds.XpGetText(BaseXpath + "[" + (i + 1) + "]/td[" + appCodeCol + "]");

			if (ApplicationCode.equalsIgnoreCase(TargetAppCode)) {
				
				String AppDate = appDateVisible ? ds.XpGetText(BaseXpath + "[" + (i + 1) + "]/td[" + appDateCol + "]") : "";
				String EmpCode = empCodeVisible ? ds.XpGetText(BaseXpath + "[" + (i + 1) + "]/td[" + empCodeCol + "]") : "";
				String EmpName = empNameVisible ? ds.XpGetText(BaseXpath + "[" + (i + 1) + "]/td[" + empNameCol + "]") : "";
				String Branch = branchVisible ? ds.XpGetText(BaseXpath + "[" + (i + 1) + "]/td[" + branchCol + "]") : "";
				String Manager = managerVisible ? ds.XpGetText(BaseXpath + "[" + (i + 1) + "]/td[" + managerCol + "]") : "";
				String Status = statusVisible ? ds.XpGetText(BaseXpath + "[" + (i + 1) + "]/td[" + statusCol + "]") : "";
				String TRCVoucher = trcVoucherVisible ? ds.XpGetText(BaseXpath + "[" + (i + 1) + "]/td[" + trcVoucherCol + "]") : "";
				String DocStatus = docStatusVisible ? ds.XpGetText(BaseXpath + "[" + (i + 1) + "]/td[" + docStatusCol + "]") : "";
				String PayoutStatus = payoutStatusVisible ? ds.XpGetText(BaseXpath + "[" + (i + 1) + "]/td[" + payoutStatusCol + "]") : "";

				// Expected values from your data layer
				String ExpectedAppDate = ds.DateToString(Travel_Application_Data.get_Today_Date());
				String ExpectedEmpCode = Travel_User_Details.get_Applicant_User_ID();
				String ExpectedEmpName = Travel_User_Details.get_Applicant_User_Name();
				String ExpectedBranch = Travel_User_Details.get_Applicant_Branch_Name_();
				String ExpectedManager = Travel_User_Details.get_Applicant_Reporting_Manager();
				String ExpectedStatus = "Approved";
				String ExpectedTRCVoucher = Travel_Settlement_Application_Data.get_Settlement_TRC_Voucher_No();
				//String ExpectedDocStatus = Travel_Application_Data.get_Docuement_Recived_Status();
				String ExpectedDocStatus = "Pending";
				String ExpectedPayoutStatus = "Pending";

				// Compare and color logic (example for Application Date)
				if (AppDate.replace("0", "").equals(ExpectedAppDate.replace("0", ""))) {
					ds.makeGreen("x", BaseXpath + "[" + (i + 1) + "]/td[" + appDateCol + "]");
				} else {
					ds.makeRed("x", BaseXpath + "[" + (i + 1) + "]/td[" + appDateCol + "]");
					pic = true;
					Issues += "\n Application Date mismatch. Expected: " + ExpectedAppDate + " , Actual: " + AppDate;
				}

				// Repeat this pattern for each column...

				// Example: Employee Code check
				if (EmpCode.equals(ExpectedEmpCode)) {
					ds.makeGreen("x", BaseXpath + "[" + (i + 1) + "]/td[" + empCodeCol + "]");
				} else {
					ds.makeRed("x", BaseXpath + "[" + (i + 1) + "]/td[" + empCodeCol + "]");
					pic = true;
					Issues += "\n Employee Code mismatch. Expected: " + ExpectedEmpCode + " , Actual: " + EmpCode;
				}

				// Employee Name Check
				if (EmpName.contains(ExpectedEmpName)) {
					ds.makeGreen("x", BaseXpath + "[" + (i + 1) + "]/td[" + empNameCol + "]");
				} else {
					ds.makeRed("x", BaseXpath + "[" + (i + 1) + "]/td[" + empNameCol + "]");
					pic = true;
					Issues += "\n Employee Name mismatch. Expected: " + ExpectedEmpName + " , Actual: " + EmpName;
				}

				// Branch Check
				if (Branch.equalsIgnoreCase(ExpectedBranch)) {
					ds.makeGreen("x", BaseXpath + "[" + (i + 1) + "]/td[" + branchCol + "]");
				} else {
					ds.makeRed("x", BaseXpath + "[" + (i + 1) + "]/td[" + branchCol + "]");
					pic = true;
					Issues += "\n Branch mismatch. Expected: " + ExpectedBranch + " , Actual: " + Branch;
				}

				// Manager Check
				if (Manager.contains(ExpectedManager)) {
					ds.makeGreen("x", BaseXpath + "[" + (i + 1) + "]/td[" + managerCol + "]");
				} else {
					ds.makeRed("x", BaseXpath + "[" + (i + 1) + "]/td[" + managerCol + "]");
					pic = true;
					Issues += "\n Manager mismatch. Expected: " + ExpectedManager + " , Actual: " + Manager;
				}

				// Status Check
				if (ExpectedStatus.contains(Status)) {
					ds.makeGreen("x", BaseXpath + "[" + (i + 1) + "]/td[" + statusCol + "]");
				} else {
					ds.makeRed("x", BaseXpath + "[" + (i + 1) + "]/td[" + statusCol + "]");
					pic = true;
					Issues += "\n Status mismatch. Expected: " + ExpectedStatus + " , Actual: " + Status;
				}

				// Doc Receive Check
				if( docReceiveVisible) {
					ds.xClick(BaseXpath + "[" + (i + 1) + "]/td[" + docReceiveCol + "]//input");
				}		        

				// TRC Voucher No Check
				if (TRCVoucher.equalsIgnoreCase(ExpectedTRCVoucher)) {
					ds.makeGreen("x", BaseXpath + "[" + (i + 1) + "]/td[" + trcVoucherCol + "]");
				} else {
					ds.makeRed("x", BaseXpath + "[" + (i + 1) + "]/td[" + trcVoucherCol + "]");
					pic = true;
					Issues += "\n TRC Voucher mismatch. Expected: " + ExpectedTRCVoucher + " , Actual: " + TRCVoucher;
				}

				// Document Status Check
				if (DocStatus.equalsIgnoreCase(ExpectedDocStatus)) {
					ds.makeGreen("x", BaseXpath + "[" + (i + 1) + "]/td[" + docStatusCol + "]");
				} else {
					ds.makeRed("x", BaseXpath + "[" + (i + 1) + "]/td[" + docStatusCol + "]");
					pic = true;
					Issues += "\n Document Status mismatch. Expected: " + ExpectedDocStatus + " , Actual: " + DocStatus;
				}

				// Payout Status Check
				if (PayoutStatus.equalsIgnoreCase(ExpectedPayoutStatus)) {
					ds.makeGreen("x", BaseXpath + "[" + (i + 1) + "]/td[" + payoutStatusCol + "]");
				} else {
					ds.makeRed("x", BaseXpath + "[" + (i + 1) + "]/td[" + payoutStatusCol + "]");
					pic = true;
					Issues += "\n Payout Status mismatch. Expected: " + ExpectedPayoutStatus + " , Actual: " + PayoutStatus;
				}

				// If any mismatch occurred
				if (pic) {
					ds.TakeScreenshotOnImage("Mismatch in Travel Application Approved Record ", Issues, Folder);
					pic = false;
					Issues ="";
				}

				ds.idClick("ctl00_ContentPlaceHolder3_btn_DocReceive");

				String Message = ds.getPopUpMessage();
				if(Message.contains("Successfully")) {
					ds.ClickOkButton();
				}

				DocStatus = ds.XpGetText(BaseXpath + "[" + (i + 1) + "]/td[" + docStatusCol + "]") ;

				// Document Status Check
				if(!DocStatus.equalsIgnoreCase("Pending")) {					
					ExpectedDocStatus = "Received";
					if (DocStatus.equalsIgnoreCase(ExpectedDocStatus)) {
						ds.makeGreen("x", BaseXpath + "[" + (i + 1) + "]/td[" + docStatusCol + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + (i + 1) + "]/td[" + docStatusCol + "]");
						pic = true;
						Issues += "\n Document Status mismatch. Expected: " + ExpectedDocStatus + " , Actual: " + DocStatus;
					}
				}

				if (pic) {
					ds.TakeScreenshotOnImage("After approve the Document status, not update the status as Received ", Issues, Folder);
					pic = false;
					Issues ="";
				}

				Travel_Application_Data.put_Docuement_Recived_Status("Received");
				break; // Found the matching row; exit loop
			}
		}

	}

	@Test(priority = 3,dependsOnMethods = "Admin_Travel_Document_Status_Update")
	//@Test(priority = 3,dependsOnMethods = "Admin_Side_Travel_Payment_Approver_Login")
	public static void Admin_Side_Travel_Payment_Process_Approval() throws Exception {
		String Applicant = Travel_User_Details.get_Applicant_User_ID();

		ds.ImpWait(4);

		ds.xClick("//span[normalize-space()='Salary Details']");
		ds.xClick("//span[normalize-space()='Other Payment Process']");
		ds.xClick("//span[normalize-space()='Payment Process']");

		ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");		

		ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlAddProcess", "Travel Amount");
		ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlEmp", Applicant);

		double PaymentAmount = Travel_Settlement_Application_Data.get_Travel_approverd_SelfPay_Yes_Amount()-Travel_Settlement_Application_Data.get_Approved_Travel_Advance_Expense_Amount();
		boolean pic =false;
		String Issues = "";
		ds.idClick("ctl00_ContentPlaceHolder2_btn_go_filter");

		try {
			String Message =ds.XpGetText("//h2[@id='swal2-title']");

			if(Message.equalsIgnoreCase("No Pending Travel Amount exists for selected month.")) {
				ds.TakeScreenshotOnImage("Approved Settlement Application was not showing In the Travle Amount Payment side ","",Folder);
				ds.ClickOkButton();
				Assert.assertTrue(false);
			}


		} catch (Exception e) {		}

		{
			int totalHeaders = ds.xTotalRecords("//table[@class='jsgrid-table']//th");

			int Settlement_Approval_Code_Column_No = 0,Travel_Date_Column_No = 0,Employee_Name_Column_No = 0,Amount_Column_No = 0,Document_Status_Column_No = 0;
			boolean Travel_Date_Visible = false,Employee_Name_Visible = false,Amount_Visible = false,Document_Status_Visible = false;

			for(int i =1;i<=totalHeaders;i++) {
				String Header = ds.XpGetText("//table[@class='jsgrid-table']//th["+i+"]");

				if(Header.contains("Settlement Approval Code")) {Settlement_Approval_Code_Column_No=i;}
				else if(Header.contains("Travel Date")) {Travel_Date_Column_No=i;Travel_Date_Visible = true;}
				else if(Header.contains("Employee Name")) {Employee_Name_Column_No=i;Employee_Name_Visible = true;}
				else if(Header.contains("Amount")) {Amount_Column_No=i;Amount_Visible = true;}
				else if(Header.contains("Document Status")) {Document_Status_Column_No=i;Document_Status_Visible = true;}

			}

			String  Settlement_Approval_Code = "",Travel_Date = "",Employee_Name = "",Document_Status = "";
			double Amount = 0;

			String BaseXpath =("(//table[@class='jsgrid-table'])[2]/tbody//tr");
			int totalRecords = ds.xTotalRecords(BaseXpath);

			String Expected_Settlement_ApprovalCode = Travel_Settlement_Application_Data.get_Travel_Settlement_Approval_Code();
			String ExpectedTravelDate =ds.DateToString(Travel_Application_Data.get_Today_Date());
			String Expected_Employee_Name = Travel_User_Details.get_Applicant_User_Name();
			double Expected_Amount = PaymentAmount;
			String Expected_Document_Status = Travel_Application_Data.get_Docuement_Recived_Status();


			for(int i =1;i<=totalRecords;i++) {

				Settlement_Approval_Code = ds.XpGetText(BaseXpath+"["+i+"]/td["+Settlement_Approval_Code_Column_No+"]");
				if(Settlement_Approval_Code.equalsIgnoreCase(Expected_Settlement_ApprovalCode)) {

					if(Travel_Date_Visible  == true ){
						Travel_Date = ds.XpGetText(BaseXpath+"["+i+"]/td["+Travel_Date_Column_No+"]");
						if(Travel_Date.equalsIgnoreCase(ExpectedTravelDate)) {
							ds.makeGreen("x", (BaseXpath+"["+i+"]/td["+Travel_Date_Column_No+"]"));
						}else {
							ds.makeRed("x", (BaseXpath+"["+i+"]/td["+Travel_Date_Column_No+"]"));
							pic =true;
							Issues = Issues+"\n "+"Travel Date showing Wrong, Expected :"+ExpectedTravelDate+" , Actual: "+Travel_Date;
						}
					}
					if(Employee_Name_Visible  == true ){
						Employee_Name = ds.XpGetText(BaseXpath+"["+i+"]/td["+Employee_Name_Column_No+"]");

						if(Employee_Name.contains(Expected_Employee_Name)) {
							ds.makeGreen("x", (BaseXpath+"["+i+"]/td["+Employee_Name_Column_No+"]"));
						}else {
							ds.makeRed("x", (BaseXpath+"["+i+"]/td["+Employee_Name_Column_No+"]"));
							pic =true;
							Issues = Issues+"\n "+"Employee_Name showing Wrong, Expected :"+Expected_Employee_Name+" , Actual: "+Employee_Name;
						}
					}
					if(Amount_Visible  == true ){
						Amount = Double.valueOf(ds.XpGetText(BaseXpath+"["+i+"]/td["+Amount_Column_No+"]"));

						if(Amount==(Expected_Amount)) {
							ds.makeGreen("x", (BaseXpath+"["+i+"]/td["+Amount_Column_No+"]"));
						}else {
							ds.makeRed("x", (BaseXpath+"["+i+"]/td["+Amount_Column_No+"]"));
							pic =true;
							Issues = Issues+"\n "+"Amount showing Wrong, Expected :"+Expected_Amount+" , Actual: "+Amount;
							Issues = Issues+"\n "+" Approved Self Paid Amount id:"+Travel_Settlement_Application_Data.get_Travel_approverd_SelfPay_Yes_Amount()+" , Advance Amount is "+Travel_Settlement_Application_Data.get_Approved_Travel_Advance_Expense_Amount();
							Issues = Issues+"\n "+" "+Travel_Settlement_Application_Data.get_Travel_approverd_SelfPay_Yes_Amount()+"-"+Travel_Settlement_Application_Data.get_Approved_Travel_Advance_Expense_Amount()+"= "+Expected_Amount;

						}
					}
					if(Document_Status_Visible  == true ){
						Document_Status = ds.XpGetText(BaseXpath+"["+i+"]/td["+Document_Status_Column_No+"]");

						if(Document_Status.equalsIgnoreCase(Expected_Document_Status)) {
							ds.makeGreen("x", (BaseXpath+"["+i+"]/td["+Document_Status_Column_No+"]"));
						}else {
							ds.makeRed("x", (BaseXpath+"["+i+"]/td["+Document_Status_Column_No+"]"));
							pic =true;
							Issues = Issues+"\n "+"Document_Status showing Wrong, Expected :"+Expected_Document_Status+" , Actual: "+Document_Status;
						}
					}
					ds.xClick(BaseXpath+"["+i+"]/td["+2+"]//input");

					break;
				}
				else if(i==totalRecords) {
					ds.TakeScreenshotOnImage("Expected Travel Settlement Applciation code was not showing in the Travel payment Process ", "Expected Settlement Approval code :"+Expected_Settlement_ApprovalCode+" , Actual settlement approval code :"+Settlement_Approval_Code+" ",Folder);

					Assert.assertTrue(false);

				}

			}

			if(pic == true) {
				ds.TakeScreenshotOnImage("Payment data showing wrong in the travel Information in payment process ", Issues,Folder);
				pic = false;
				Issues = "";
			}

		}


		ds.idClick("ctl00_ContentPlaceHolder2_btnNext");

		{

			int Emp_Code_Column_No = 0,Bank_Name_Column_No = 0,Account_No_Column_No = 0,Payment_Column_No = 0,Cheque_No_UTI_No_Column_no = 0,Payment_Date_Column_no = 0,Net_Salary_Column_No = 0,
					Status_Column_No = 0,Process_Column_No = 0,Employee_Name_Column_No = 0;

			boolean Bank_Name_Column_Visible = false,Account_No_Column_Visible = false,Payment_Column_Visible = false,Cheque_No_UTI_No_Column_Visible = false,
					Payment_Date_Column_Visible = false,Net_Salary_Column_Visible = false,Status_Column_Visible = false,Process_Column_Visible = false,Employee_Name_Visible = false ;

			int totalHeaders = ds.xTotalRecords("//table[@id='tblprocess']//th");

			for(int i =1;i<=totalHeaders;i++) {
				String Header = ds.XpGetText("//table[@id='tblprocess']//th["+i+"]").trim();

				System.out.println(Header);

				if(Header.contains("Emp Code")) { Emp_Code_Column_No = i; }
				else if(Header.contains("Employee Name")) { Employee_Name_Visible = true; Employee_Name_Column_No = i;}
				else if(Header.contains("Bank Name")) { Bank_Name_Column_No = i; Bank_Name_Column_Visible = true; }
				else if(Header.contains("A/C No.")) { Account_No_Column_No = i; Account_No_Column_Visible = true; }
				else if(Header.equalsIgnoreCase("Payment")) { Payment_Column_No = i; Payment_Column_Visible = true; }
				else if(Header.contains("Cheque No") || Header.contains("UTI No")||Header.contains("Cheque No / UTI No")) { Cheque_No_UTI_No_Column_no = i; Cheque_No_UTI_No_Column_Visible = true; }
				else if(Header.contains("Payment Date")) { Payment_Date_Column_no = i; Payment_Date_Column_Visible = true; }
				else if(Header.contains("Net Salary")) { Net_Salary_Column_No = i; Net_Salary_Column_Visible = true; }
				else if(Header.contains("Status")) { Status_Column_No = i; Status_Column_Visible = true; }
				else if(Header.contains("Process")) { Process_Column_No = i; Process_Column_Visible = true; }

			}


			String Expected_Emp_Code = Travel_User_Details.get_Applicant_User_ID();
			String Expected_Bank_Name = Travel_User_Details.get_Bank_Name();
			String Expected_Account_No = Travel_User_Details.get_Bank_Account_No();
			String Expected_Payment = "Bank Transfer";
			String Expected_Cheque_No_UTI_No = Payment_Process_Data.get_Travel_Amount_Payment_Approval_Cheque_No();
			Date Expected_Payment_Date  = Travel_Application_Data.get_Today_Date();
			double Expected_Net_Salary = PaymentAmount;
			String Expected_Status = Payment_Process_Data.get_Travel_Amount_Payment_Approval_Status_Selection();
			String Expected_Process = "Travel Amount";
			String Expected_Employee_Name = Travel_User_Details.get_Applicant_User_Name();

			int totalRecords = ds.xTotalRecords("//table[@id='tblprocess']/tbody//tr");
			for(int i =1;i<=totalRecords;i++) {
				String Emp_Code = ds.XpGetText("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Emp_Code_Column_No+"]");
				if(Emp_Code.equalsIgnoreCase(Expected_Emp_Code)) {


					String Employee_Name = ds.XpGetText("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Employee_Name_Column_No+"]");
					String Bank_Name = ds.XpGetText("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Bank_Name_Column_No+"]");
					String Account_No = ds.XpGetText("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Account_No_Column_No+"]");
					String Payment = ds.XpGetText("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Payment_Column_No+"]");
					double Net_Salary =Double.valueOf(ds.XpGetText("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Net_Salary_Column_No+"]"));
					String Process = ds.XpGetText("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Process_Column_No+"]");

					if(Employee_Name_Visible) {
						if(Employee_Name.contains(Expected_Employee_Name)) {
							ds.makeGreen("x", ("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Employee_Name_Column_No+"]"));
						}else {
							ds.makeRed("x", ("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Employee_Name_Column_No+"]"));
							pic =true;
							Issues = Issues+"\n "+"Employee_Name showing wrong, Expected_Employee_Name :"+Expected_Employee_Name+" Actual Employee_Name :"+Employee_Name; 
						}
					}

					if(Bank_Name_Column_Visible) {
						if(Bank_Name.contains(Expected_Bank_Name)) {
							ds.makeGreen("x", ("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Bank_Name_Column_No+"]"));
						}else {
							ds.makeRed("x", ("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Bank_Name_Column_No+"]"));
							pic =true;
							Issues = Issues+"\n "+"Bank_Name showing wrong, Expected_Bank_Name :"+Expected_Bank_Name+" Actual Bank_Name :"+Bank_Name; 
						}
					}

					if(Account_No_Column_Visible) {
						if(Account_No.contains(Expected_Account_No) ||(Expected_Account_No.equals("0")&&(Account_No.isBlank()||Account_No.isEmpty()))) {
							ds.makeGreen("x", ("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Account_No_Column_No+"]"));
						}else {
							ds.makeRed("x", ("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Account_No_Column_No+"]"));
							pic =true;
							Issues = Issues+"\n "+"Account_No showing wrong, Expected_Account_No :"+Expected_Account_No+" Actual Account_No :"+Account_No; 
						}
					}

					if(Payment_Column_Visible) {
						if(Payment.contains(Expected_Payment)) {
							ds.makeGreen("x", ("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Payment_Column_No+"]"));
						}else {
							ds.makeRed("x", ("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Payment_Column_No+"]"));
							pic =true;
							Issues = Issues+"\n "+"Account_No showing wrong, Expected_Account_No :"+Expected_Payment+" Actual Account_No :"+Payment; 
						}
					}

					if(Net_Salary_Column_Visible) {
						if(Net_Salary==(Expected_Net_Salary)) {
							ds.makeGreen("x", ("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Net_Salary_Column_No+"]"));
						}else {
							ds.makeRed("x", ("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Net_Salary_Column_No+"]"));
							pic =true;
							Issues = Issues+"\n "+"Net_Salary showing wrong, Expected_Net_Salary :"+Expected_Net_Salary+" Actual Net_Salary :"+Net_Salary; 
							Issues = Issues+"\n "+" Approved Self Paid Amount id:"+Travel_Settlement_Application_Data.get_Travel_approverd_SelfPay_Yes_Amount()+" , Advance Amount is "+Travel_Settlement_Application_Data.get_Approved_Travel_Advance_Expense_Amount();
							Issues = Issues+"\n "+" "+Travel_Settlement_Application_Data.get_Travel_approverd_SelfPay_Yes_Amount()+"-"+Travel_Settlement_Application_Data.get_Approved_Travel_Advance_Expense_Amount()+"= "+Expected_Net_Salary;
						}
					}

					if(Process_Column_Visible) {
						if(Process.contains(Expected_Process)) {
							ds.makeGreen("x", ("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Process_Column_No+"]"));
						}else {
							ds.makeRed("x", ("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Process_Column_No+"]"));
							pic =false;
							Issues = Issues+"\n "+"Process showing wrong, Expected_Process :"+Expected_Process+" Actual Process :"+Process; 
						}
					}

					if(Cheque_No_UTI_No_Column_Visible) {
						ds.xSendkeys("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Cheque_No_UTI_No_Column_no+"]//input",Expected_Cheque_No_UTI_No);					

					}
					if(Payment_Date_Column_Visible) {
						ds.xSelectDate ("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Payment_Date_Column_no+"]/input",Expected_Payment_Date);

					}
					if(Status_Column_Visible) {
						ds.xDropDownSelect("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Status_Column_No+"]/select",Expected_Status);

					}

					if(pic ==true) {
						ds.TakeScreenshotOnImage("Data showing wrong in the Payment Process ",Issues,Folder);
					}

					ds.idClick("ctl00_ContentPlaceHolder2_btnFinish");
					String message = ds.getPopUpMessage();
					if(message.contains("Success")) {
						ds.ClickOkButton();
					}
				}
			}
		}
	}

	@Test(priority =1,dependsOnMethods = "Admin_Side_Travel_Payment_Process_Approval" )
	//@Test(priority =2,dependsOnMethods = "Admin_Side_Travel_Payment_Approver_Login" )
	public static void Admin_Side_Approved_Travel_Payment_Validation() throws Exception {


		ds.ImpWait(4);
		ds.xClick("//span[normalize-space()='Salary Details']");
		ds.xClick("//span[normalize-space()='Other Payment Process']");
		ds.xClick("//span[normalize-space()='Payment Process']");
		ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlSearchProcess", "Travel Amount");
		ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlstatus", "All");
		ds.idClick("ctl00_ContentPlaceHolder2_btn_go");

		Thread.sleep(5000);
		
		boolean pic =false;
		String Issues = "";

		
		
		int Emp_Code_Column_No = 0, Employee_Name_Column_No = 0, Branch_Name_Column_No = 0, For_Date_Column_No = 0,
			    Payment_Mode_Column_No = 0, Payment_Date_Column_No = 0, Claim_Name_Column_No = 0,
			    Cheque_No_UTI_No_Column_No = 0, Net_Amount_Column_No = 0, Status_Column_No = 0, Process_Column_No = 0,Voucher_Column_No;

			boolean Employee_Name_Visible = false, Branch_Name_Visible = false, For_Date_Visible = false,
			    Payment_Mode_Visible = false, Payment_Date_Visible = false, Claim_Name_Visible = false,
			    Cheque_No_UTI_No_Visible = false, Net_Amount_Visible = false, Status_Visible = false, Process_Visible = false;

			int totalHeaders = ds.xTotalRecords("//table[@id='tblrp']//tr[1]/td");
			Voucher_Column_No = totalHeaders;
			for (int i = 1; i <= totalHeaders; i++) {
			    String Header = ds.XpGetText("//table[@id='tblrp']//tr[1]/td[" + i + "]").trim();

			    if (Header.contains("Employee Code")) Emp_Code_Column_No = i;
			    else if (Header.contains("Employee Name")) { Employee_Name_Column_No = i; Employee_Name_Visible = true; }
			    else if (Header.contains("Branch Name")) { Branch_Name_Column_No = i; Branch_Name_Visible = true; }
			    else if (Header.contains("For Date")) { For_Date_Column_No = i; For_Date_Visible = true; }
			    else if (Header.contains("Payment Mode")) { Payment_Mode_Column_No = i; Payment_Mode_Visible = true; }
			    else if (Header.contains("Payment Date")) { Payment_Date_Column_No = i; Payment_Date_Visible = true; }
			    else if (Header.contains("Claim Name")) { Claim_Name_Column_No = i; Claim_Name_Visible = true; }
			    else if (Header.contains("Cheque No") || Header.contains("UTI No")) { Cheque_No_UTI_No_Column_No = i; Cheque_No_UTI_No_Visible = true; }
			    else if (Header.contains("Net Amount")) { Net_Amount_Column_No = i; Net_Amount_Visible = true; }
			    else if (Header.contains("Status")) { Status_Column_No = i; Status_Visible = true; }
			    else if (Header.contains("Process")) { Process_Column_No = i; Process_Visible = true; }
			}

		
		
			String Expected_Emp_Code = Travel_User_Details.get_Applicant_User_ID();
			String Expected_Employee_Name = Travel_User_Details.get_Applicant_User_Name();
			String Expected_Branch_Name = Travel_User_Details.get_Applicant_Branch_Name_();
			String Expected_For_Date = ds.DateToString(Travel_Application_Data.get_Today_Date());
			String Expected_Payment_Mode = "Bank Transfer";
			String Expected_Payment_Date =ds.DateToString(Travel_Application_Data.get_Today_Date());
			String Expected_Claim_Name = "";
			String Expected_Cheque_No_UTI_No = Payment_Process_Data.get_Travel_Amount_Payment_Approval_Cheque_No();
			double Expected_Net_Amount = Travel_Settlement_Application_Data.get_Travel_approverd_SelfPay_Yes_Amount()-Travel_Settlement_Application_Data.get_Approved_Travel_Advance_Expense_Amount();
			
			String Expected_Status = Payment_Process_Data.get_Travel_Amount_Payment_Approval_Status_Selection();
			String Expected_Process = "Travel Amount";

		
			String BaseXpath = "//table[@id='tblrp']//tr";
			int totalRecords = ds.xTotalRecords(BaseXpath)-2;

			for (int i = 1; i <= totalRecords; i++) {
			    String Emp_Code = ds.XpGetText(BaseXpath +"[" +(i+1) + "]/td[" + Emp_Code_Column_No + "]");
			    if (Emp_Code.equalsIgnoreCase(Expected_Emp_Code)) {

			        if (Employee_Name_Visible) {
			            String actual = ds.XpGetText(BaseXpath +"[" +(i+1) + "]/td[" + Employee_Name_Column_No + "]");
			            if (actual.equalsIgnoreCase(Expected_Employee_Name)) {
			                ds.makeGreen("x", BaseXpath +"[" +(i+1) + "]/td[" + Employee_Name_Column_No + "]");
			            } else {
			                ds.makeRed("x", BaseXpath +"[" +(i+1) + "]/td[" + Employee_Name_Column_No + "]");
			                pic = true;
			                Issues += "\n Employee Name mismatch. Expected: " + Expected_Employee_Name + ", Actual: " + actual;
			            }
			        }

			        if (Branch_Name_Visible) {
			            String actual = ds.XpGetText(BaseXpath +"[" +(i+1) + "]/td[" + Branch_Name_Column_No + "]");
			            if (actual.equalsIgnoreCase(Expected_Branch_Name)) {
			                ds.makeGreen("x", BaseXpath +"[" +(i+1) + "]/td[" + Branch_Name_Column_No + "]");
			            } else {
			                ds.makeRed("x", BaseXpath +"[" +(i+1) + "]/td[" + Branch_Name_Column_No + "]");
			                pic = true;
			                Issues += "\n Branch Name mismatch. Expected: " + Expected_Branch_Name + ", Actual: " + actual;
			            }
			        }

			        if (For_Date_Visible) {
			            String actual = ds.XpGetText(BaseXpath +"[" +(i+1) + "]/td[" + For_Date_Column_No + "]");
			            if (actual.equalsIgnoreCase(Expected_For_Date)) {
			                ds.makeGreen("x", BaseXpath +"[" +(i+1) + "]/td[" + For_Date_Column_No + "]");
			            } else {
			                ds.makeRed("x", BaseXpath +"[" +(i+1) + "]/td[" + For_Date_Column_No + "]");
			                pic = true;
			                Issues += "\n For date mismatch. Expected: " + Expected_For_Date + ", Actual: " + actual;
			            }
			        }

			        if (Payment_Mode_Visible) {
			            String actual = ds.XpGetText(BaseXpath +"[" +(i+1) + "]/td[" + Payment_Mode_Column_No + "]");
			            if (actual.equalsIgnoreCase(Expected_Payment_Mode)) {
			                ds.makeGreen("x", BaseXpath +"[" +(i+1) + "]/td[" + Payment_Mode_Column_No + "]");
			            } else {
			                ds.makeRed("x", BaseXpath +"[" +(i+1) + "]/td[" + Payment_Mode_Column_No + "]");
			                pic = true;
			                Issues += "\n Payment Mode mismatch. Expected: " + Expected_Payment_Mode + ", Actual: " + actual;
			            }
			        }
			        
			        if (Claim_Name_Visible) {
			            String actual = ds.XpGetText(BaseXpath +"[" +(i+1) + "]/td[" + Claim_Name_Column_No + "]");
			            if (actual.equalsIgnoreCase(Expected_Claim_Name)) {
			                ds.makeGreen("x", BaseXpath +"[" +(i+1) + "]/td[" + Claim_Name_Column_No + "]");
			            } else {
			                ds.makeRed("x", BaseXpath +"[" +(i+1) + "]/td[" + Claim_Name_Column_No + "]");
			                pic = true;
			                Issues += "\n Claim Name mismatch. Expected: " + Expected_Claim_Name + ", Actual: " + actual;
			            }
			        }

			        if (Payment_Date_Visible) {
			            String actual = ds.XpGetText(BaseXpath +"[" +(i+1) + "]/td[" + Payment_Date_Column_No + "]");
			            if (actual.equalsIgnoreCase(Expected_Payment_Date)) {
			                ds.makeGreen("x", BaseXpath +"[" +(i+1) + "]/td[" + Payment_Date_Column_No + "]");
			            } else {
			                ds.makeRed("x", BaseXpath +"[" +(i+1) + "]/td[" + Payment_Date_Column_No + "]");
			                pic = true;
			                Issues += "\n Payment_Date mismatch. Expected: " + Expected_Payment_Date + ", Actual: " + actual;
			            }
			        }

			        if (Cheque_No_UTI_No_Visible) {
			             
			            String actual = ds.XpGetText(BaseXpath +"[" +(i+1) + "]/td[" + Cheque_No_UTI_No_Column_No + "]");
			            if (actual.equalsIgnoreCase(Expected_Cheque_No_UTI_No)) {
			                ds.makeGreen("x", BaseXpath +"[" +(i+1) + "]/td[" + Cheque_No_UTI_No_Column_No + "]");
			            } else {
			                ds.makeRed("x", BaseXpath +"[" +(i+1) + "]/td[" + Cheque_No_UTI_No_Column_No + "]");
			                pic = true;
			                Issues += "\n Cheque_No_UTI_No  mismatch. Expected: " + Expected_Cheque_No_UTI_No + ", Actual: " + actual;
			            }
			        }

			        if (Net_Amount_Visible) {
			            double actual = Double.parseDouble(ds.XpGetText(BaseXpath +"[" +(i+1) + "]/td[" + Net_Amount_Column_No + "]"));
			            if (actual == Expected_Net_Amount) {
			                ds.makeGreen("x", BaseXpath +"[" +(i+1) + "]/td[" + Net_Amount_Column_No + "]");
			            } else {
			                ds.makeRed("x", BaseXpath +"[" +(i+1) + "]/td[" + Net_Amount_Column_No + "]");
			                pic = true;
			                Issues += "\n Net Amount mismatch. Expected: " + Expected_Net_Amount + ", Actual: " + actual;
			            }
			        }

			        if (Status_Visible) {
			            
			            String actual = ds.XpGetText(BaseXpath +"[" +(i+1) + "]/td[" + Status_Column_No + "]");
			            if (actual.equalsIgnoreCase(Expected_Status)) {
			                ds.makeGreen("x", BaseXpath +"[" +(i+1) + "]/td[" + Status_Column_No + "]");
			            } else {
			                ds.makeRed("x", BaseXpath +"[" +(i+1) + "]/td[" + Status_Column_No + "]");
			                pic = true;
			                Issues += "\n Status  mismatch. Expected: " + Expected_Status + ", Actual: " + actual;
			            }
			        }

			        if (Process_Visible) {
			            String actual = ds.XpGetText(BaseXpath +"[" +(i+1) + "]/td[" + Process_Column_No + "]");
			            if (actual.equalsIgnoreCase(Expected_Process)) {
			                ds.makeGreen("x", BaseXpath +"[" +(i+1) + "]/td[" + Process_Column_No + "]");
			            } else {
			                ds.makeRed("x", BaseXpath +"[" +(i+1) + "]/td[" + Process_Column_No + "]");
			                pic = true;
			                Issues += "\n Process mismatch. Expected: " + Expected_Process + ", Actual: " + actual;
			            }
			        }

			        if (pic) {
			            ds.TakeScreenshotOnImage("Data mismatch in the Payment Process", Issues, Folder);
			            pic =false;
			            Issues ="";
			        }
			        
			        String ParentWindow = ds.CurrentWindowID();
			        
			        // Validating Voucher
			        ds.xClick(BaseXpath +"[" +(i+1) + "]/td[" + Voucher_Column_No + "]/a");			        
			       Set<String> allWindows = ds.allWindowsID();
			       
			       //Switching To New Window
			       for (String NewWindow : allWindows) {
			    	   if(!NewWindow.equals(ParentWindow)) {
			    		   ds.SwitchToWindow(NewWindow);
			    		   break;
			    	   }			    	   
			       }
			       
			       String ApplicantNameXpath = ("//span[normalize-space()='Employee Name :']/parent::td[1]");
			       String ProcessNameXpath = ("//span[normalize-space()='Process Name :']/parent::td[1]");
			       String TravelAmountXpath = ("//td[normalize-space()='Travel Amount']/following-sibling::td[1]");
			       String EarningAmountXpath = ("//td[normalize-space()='Earning Amount']/following-sibling::td[1]");
			        
			       
			       String ApplicantName = ds.XpGetText(ApplicantNameXpath);
			       String ProcessName = ds.XpGetText(ProcessNameXpath);
			       double TravelAmount = Double.valueOf(ds.XpGetText(TravelAmountXpath));
			       double EarningAmount = Double.valueOf(ds.XpGetText(EarningAmountXpath));
			        
			       
			       if(ApplicantName.contains(Expected_Employee_Name)) {
			    	   ds.makeGreen("x",ApplicantNameXpath );
		            } else {
		                ds.makeRed("x", ApplicantNameXpath);
		                pic = true;
		                Issues += "\n ApplicantName mismatch In Voucher page, Expected: " + Expected_Employee_Name + ", Actual: " + ApplicantName;		            
			       }
			       
			       if(ProcessName.contains("Travel Amount")) {
			    	   ds.makeGreen("x", ProcessNameXpath);
		            } else {
		                ds.makeRed("x", ProcessNameXpath);
		                pic = true;
		                Issues += "\n ProcessName mismatch In Voucher page, Expected: Travel Amount"  + ", Actual: " + ProcessName;		            
			       }
			       
			       if((int)TravelAmount==((int)Expected_Net_Amount)) {
			    	   ds.makeGreen("x", TravelAmountXpath);
		            } else {
		                ds.makeRed("x", TravelAmountXpath);
		                pic = true;
		                Issues += "\n TravelAmount mismatch In Voucher page, Expected: " + (int)Expected_Net_Amount + ", Actual: " + (int)TravelAmount;		            
			       }
			       
			       if((int)EarningAmount==((int)Expected_Net_Amount)) {
			    	   ds.makeGreen("x", EarningAmountXpath);
		            } else {
		                ds.makeRed("x", EarningAmountXpath);
		                pic = true;
		                Issues += "\n EarningAmount mismatch In Voucher page, Expected: " + (int)Expected_Net_Amount + ", Actual: " + (int)EarningAmount;		            
			       }
			        
			       if (pic) {
			            ds.TakeScreenshotOnImage("Data mismatch in the Payment Voucher window ", Issues, Folder);
			            pic =false;
			            Issues ="";
			        }
			       
			       ds.SwitchToWindow(ParentWindow);
			       
			       ds.xClick( BaseXpath +"[" +(i+1) + "]/td[1]//input");			       
			       ds.idClick("ctl00_ContentPlaceHolder2_btnEmailSS");
			       
			       String Message = ds.getPopUpMessage();
			       if(Message.contains("Error")) {
			    	   ds.TakeScreenshotOnImage("Unable to Send the Email to Employee after Payment Approval ", "",Folder);			    	  
			       }
			       ds.ClickOkButton();

			        break; // Stop after the matching record
			    }
			}
		
	}



}
