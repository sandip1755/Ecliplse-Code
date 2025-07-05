package Travel_Payment_Process;

import org.testng.Assert;
import org.testng.annotations.Test;

import All_Travel_Module_Creation_Data_Classes.Travel_Application_Data;
import All_Travel_Module_Creation_Data_Classes.Travel_Settlement_Application_Data;
import All_Travel_Module_Creation_Data_Classes.Travel_User_Details;
import BaseSetup.DriverSetup;

public class Admin_Salary_Process {

	static DriverSetup ds = new DriverSetup();
	static String Folder ="Admin_Salary_Process";

	@Test(priority = 1)
	public static void Travel_Admin_Login() throws Exception {
		ds.ImpWait(4);

		String URL = Travel_Application_Data.get_Travel_Application_URL();
		String AdminLoginID = Travel_Application_Data.get_Travel_Admin_LoginID();

		ds.getURL(URL);
		ds.idSendkeys("txtusename", AdminLoginID);
		ds.idSendkeys("txtpassword", "ultimatixh4m5#");
		ds.idClick("btnlogin");

		ds.idDropDownSelect("ctl00_ContentPlaceHolder1_left_Emp_Search", "Employee Code");


	}

	@Test(priority = 2)
	public static void Admin_Salary_Process_Selection() throws Exception {

		ds.ImpWait(10);
		ds.xClick("//span[normalize-space()='Salary Details']");
		ds.xClick("//span[normalize-space()='Salary']");
		ds.xClick("//span[normalize-space()='Monthly Salary']");

	}

	@Test(priority = 3)
	public static void User_salary_Exisitng_Validation() throws Exception {
		ds.ImpWait(4);


		String ApprovalDate =ds.DateToString(Travel_Application_Data.get_Today_Date());
		int ApprovalMonth=Integer.valueOf(ApprovalDate.split("/")[1]);
		ds.idDropDownSelectWithIndex("ctl00_ContentPlaceHolder2_ddl_search_month", (ApprovalMonth-1));

		String EmpID=Travel_User_Details.get_Applicant_User_ID();
		ds.idSendkeys("ctl00_ContentPlaceHolder2_txtCode", EmpID);
		ds.idClick("ctl00_ContentPlaceHolder2_btnsearch_pf");

		try {
			ds.idClick("ctl00_ContentPlaceHolder2_btnShowAll");
		} catch (Exception e) {	}


		int total_Salary_recs=ds.xTotalRecords("//table[@id='tblrp']/tbody/tr")-2;

		for(int a =1; a<=total_Salary_recs;a++) {
			Thread.sleep(2000);
			String id=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+(a+1)+"]/td[2]");
			if(id.equalsIgnoreCase(EmpID)) {
				ds.xClick("//table[@id='tblrp']/tbody/tr["+(a+1)+"]/td[1]/input");
				ds.idClick("ctl00_ContentPlaceHolder2_btnDeleteALL");
				ds.acceptAlert();

				String message=ds.XpGetText("//div[@id='ctl00_ContentPlaceHolder2_TabContainer1_TabPanel1']//td[1]/span");
				if(message.contains("Error Record(s) : 0")) {
					ds.idClick("ctl00_ContentPlaceHolder2_lnkclose2");
					Assert.assertTrue(true);
					break;
				}
			}
		}
	}

	@Test(priority = 4)
	public static void User_Salary_Generation() throws Exception {
		ds.ImpWait(4);
		ds.PageRefresh();
		Thread.sleep(2000);

		ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");
		String ApprovalDate = ds.DateToString(Travel_Application_Data.get_Today_Date());
		int ApprovalMonth=Integer.valueOf(ApprovalDate.split("/")[1]);
		ds.idDropDownSelectWithIndex("ctl00_ContentPlaceHolder2_ddlmonth", (ApprovalMonth-1));

		String EmpID=Travel_User_Details.get_Applicant_User_ID();
		ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlEmp", EmpID);
		ds.idClick("ctl00_ContentPlaceHolder2_btn_go");

		ds.idClick("ctl00_ContentPlaceHolder2_rpEmp_ctl01_chkselect");
		ds.idClick("ctl00_ContentPlaceHolder2_btn_add");


		ds.idWaitVisible(45, "ctl00_ContentPlaceHolder2_Tabbind_TabSalaryMsg_salaryProcessMsg");
		Thread.sleep(1000);

		String Message=ds.idGetText("ctl00_ContentPlaceHolder2_Tabbind_TabSalaryMsg_salaryProcessMsg");
		if(Message.contains("Success process Record(s) : 1")) {
			ds.idClick("ctl00_ContentPlaceHolder2_lnkclose1");
		}else {
			ds.TakeScreenshotOnImage ("Issue in Salary Generation ","",Folder);
		}
		
		Message = ds.getPopUpMessage();
		if(Message.contains("Successfully")) {
			ds.ClickOkButton();
		}
	}

	@Test(priority = 5)
	public static void validation_Of_Travel_Amount_In_PaySlip() throws Exception {
		ds.ImpWait(5);
		boolean pic = false;
		boolean SalarySlipFound = false;
		String Issues ="";


		double Total_Approved_Self_Pay_Yes_Amount=Travel_Settlement_Application_Data.get_Travel_approverd_SelfPay_Yes_Amount();
		double Travel_Advance_Amount = Travel_Settlement_Application_Data.get_Approved_Travel_Advance_Expense_Amount();

		String ClaimApprovalDate = Travel_User_Details.get_Application_Creation_Date();
		int ApprovalMonth=Integer.valueOf(ClaimApprovalDate.split("/")[1]);
		ds.idDropDownSelectWithIndex("ctl00_ContentPlaceHolder2_ddl_search_month", (ApprovalMonth-1));

		String EmpID=Travel_User_Details.get_Applicant_User_ID();
		ds.idSendkeys("ctl00_ContentPlaceHolder2_txtCode", EmpID);
		ds.idClick("ctl00_ContentPlaceHolder2_btnsearch_pf");
		Thread.sleep(2000);
		try {
			ds.idClick("ctl00_ContentPlaceHolder2_btnShowAll");
		} catch (Exception e) {	}

		String BaseXpath ="//table[@id='tblrp']/tbody/tr";
		int total_Salary_recs=ds.xTotalRecords(BaseXpath +"")-2;

		for(int a =1; a<=total_Salary_recs;a++) {
			Thread.sleep(1000);			
			String id=ds.XpGetText(BaseXpath +"["+(a+1)+"]/td[2]");			
			if(id.equalsIgnoreCase(EmpID)) {
				ds.xClick(BaseXpath +"["+(a+1)+"]/td[10]//img");
				SalarySlipFound = true;
			}
		}

		String BaseXpathSlip = "//table[@id='tbl_SalStruct']/tbody/tr";

		if(SalarySlipFound==true) {
			int total_rows_in_salary_slip=ds.xTotalRecords(BaseXpathSlip);
			// Getting the Approved Self Pay Yes Amount				
			for(int a=1;a<=total_rows_in_salary_slip;a++) {
				String Earning_Component_Name=ds.XpGetText(BaseXpathSlip + "["+a+"]/td[1]/span");
				if(Earning_Component_Name.equalsIgnoreCase("Travel Amount")) {
					
					ds.makeGreen("xpath",BaseXpathSlip + "["+a+"]/td[1]/span");
					
					double Earning_Amount=Double.valueOf(ds.XpGetText(BaseXpathSlip + "["+a+"]/td[3]/span"));
					if(Earning_Amount==Total_Approved_Self_Pay_Yes_Amount) {
						ds.makeGreen("x", BaseXpathSlip + "["+a+"]/td[3]/span");
					}else {
						ds.makeRed("x", BaseXpathSlip + "["+a+"]/td[3]/span");
						pic =true;
						Issues = Issues+"\n "+"Approved Self Pay Amount was not matched, Expected Approved Self Pay Amount :"+Total_Approved_Self_Pay_Yes_Amount +" Displayed Amount "+Earning_Amount;							
					}
					break;
				}
			}

			// Getting the Approved Advance Amount
			for(int b=1;b<=total_rows_in_salary_slip;b++) {
				String Deduction_Component_Name=ds.XpGetText(BaseXpathSlip + "["+b+"]/td[4]/span");
				if(Deduction_Component_Name.equalsIgnoreCase("Travel Advance Amount")) {
					
					ds.makeGreen("xpath",BaseXpathSlip + "["+b+"]/td[4]/span");
					
					double Deduction_Amount=Double.valueOf(ds.XpGetText(BaseXpathSlip + "["+b+"]/td[6]/span"));
					if(Deduction_Amount==Travel_Advance_Amount) {
						ds.makeGreen("xpath", BaseXpathSlip + "["+b+"]/td[6]/span");
					}else {
						ds.makeRed("x", BaseXpathSlip + "["+b+"]/td[6]/span");
						pic =true;
						Issues = Issues+"\n "+"Approved Advance Amount was not matched, Expected Approved Advance Amount :"+Total_Approved_Self_Pay_Yes_Amount +" Displayed Advance Amount "+Deduction_Amount;							
					}
					break;
				}
			}
		}

		if(pic==true) {
			ds.TakeScreenshotOnImage ("In Salary The Travel Amounts Showing Wrong ",Issues,Folder);
		}
		if(SalarySlipFound==true) {
			ds.xClick("//div[@class='modal-content']//button[@type='button'][normalize-space()='Close']");

		}
	}


}
