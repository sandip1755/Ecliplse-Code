package ClaimMasterConfiguration;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.poi.ss.usermodel.Sheet;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseSetup.DriverSetup;
import CommonClasses.ClaimExcelFIleHandler;

public class Claim_Admin_Payment_Process_For_Effect_On_No_Salary {

	public static boolean Eligible_For_Payment_Process=false;

	@Test(priority = 1)
	public static void AdminLogin() throws Exception {

		DriverSetup ds = new DriverSetup();
		ds.ImpWait(4);
		boolean logoutVisible=ds.idDisplayed("ctl00_lnklogout");
		if(!logoutVisible) {
			Claim_Master_Configuration.Claim_Admin_Login();
		}
	}

	@Test(priority = 2)
	public static void Claim_Payment_Option_Selection() throws Exception {

		DriverSetup ds = new DriverSetup();

		ds.ImpWait(4);
		ds.xClick("//span[normalize-space()='Loan/Claim']");
		ds.xClick("//span[normalize-space()='Claim Details']");
		ds.xClick("//span[normalize-space()='Claim Payment']");

	}

	@Test(priority = 3)
	public static void Claim_Application_Record_selection_in_table() throws Exception {

		DriverSetup ds = new DriverSetup();
		ClaimExcelFIleHandler ex= new ClaimExcelFIleHandler();
		ex.ClaimApplicationFileOpen();
		Sheet Application_User_Details = ex.ClaimApplicationGetSheet("Application_User_Details");
		Sheet Claim_Application_Creation = ex.ClaimApplicationGetSheet("Claim_Application_Creation");

		Eligible_For_Payment_Process=Claim_Application_Creation.getRow(0).getCell(5).getBooleanCellValue();

		// getting the application id from the Excel Sheet
		String Expected_Claim_Application_ID;
		try {
			Expected_Claim_Application_ID=Application_User_Details.getRow(11).getCell(1).getStringCellValue();
		} catch (Exception e) {
			Expected_Claim_Application_ID=String.valueOf((int) Application_User_Details.getRow(11).getCell(1).getNumericCellValue());
		}

		// Getting Effect On No Salary claims Details
		String EffectOnNoSalaryClaim=Application_User_Details.getRow(16).getCell(1).getStringCellValue();
		int EffectOnNoSalaryClaims=EffectOnNoSalaryClaim.length();

		if(EffectOnNoSalaryClaims>5) {
			// Selecting the application id from the Web table
			try {
				ds.idClick("ctl00_ContentPlaceHolder2_Button1");
			} catch (Exception e) {}

			int Total_Table_Rows=ds.xTotalRecords("//table[@id='tblrp']/tbody/tr");
			boolean Found=false;
			try {
				for(int a =1;a<=Total_Table_Rows;a++) {
					String ApplicationID=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+a+"]/td[3]/a");
					if(ApplicationID.equalsIgnoreCase(Expected_Claim_Application_ID)) {
						ds.xClick("//table[@id='tblrp']/tbody/tr["+a+"]/td[3]/a");
						Assert.assertTrue(true);
						Found=true;
						break;
					}
				}
			} catch (Exception e) {
				if(!Found) {
					ds.makeRed("xpath", "//table[@id='tblrp']/tbody/tr/td[3]");
					ds.TakeScreenshotOnImage("Claim Application ID Is Not Found In the Claim Payment Page ");
				}
			}
		}else {
			System.out.println("No Effect on No Salary Claims in the Current Application, So Application is Not Visible in Payment Page ");
			Assert.assertTrue(false);
		}
	}

	@Test(priority = 4)
	public static void Claim_Application_Payment_Process() throws Exception {

		DriverSetup ds = new DriverSetup();
		ClaimExcelFIleHandler ex= new ClaimExcelFIleHandler();
		ex.ClaimApplicationFileOpen();
		Sheet Application_User_Details = ex.ClaimApplicationGetSheet("Application_User_Details");
		Sheet Admin_Claim_Approval = ex.ClaimApplicationGetSheet("Admin_Claim_Approval");
		Sheet Claim_Payment_Process = ex.ClaimApplicationGetSheet("Claim_Payment_Process");
		boolean pic=false;
		int TotalApplicationAmountInPaymentProcess=0;
		int TotalApprovedAmountInPaymentProcess=0;


		String EffectOnNoSalaryClaim=Application_User_Details.getRow(16).getCell(1).getStringCellValue();
		List<String>Approved_Claims=new ArrayList<>();
		List<String>Eft_No_sal_Claims=new ArrayList<>(Arrays.asList(EffectOnNoSalaryClaim.split(",")));

		// Storing the Approved Claim Names
		int Total_Approved_Claims=(int)Admin_Claim_Approval.getRow(1).getCell(12).getNumericCellValue();
		for(int a=1; a<=Total_Approved_Claims;a++) {
			String ClaimName=Admin_Claim_Approval.getRow(a).getCell(1).getStringCellValue();
			String ClaimStatus=Admin_Claim_Approval.getRow(a).getCell(11).getStringCellValue();
			if(ClaimStatus.equalsIgnoreCase("Approve")) {
				Approved_Claims.add(ClaimName);
			}
		}


		// Approved_Effect_On_No_Salary claims
		List<String>Approved_Effect_On_No_Salary_Claims = Eft_No_sal_Claims.stream().filter(Data -> Approved_Claims.contains(Data)).collect(Collectors.toList());


		// User Details Validation
		String Expected_Branch=Application_User_Details.getRow(4).getCell(1).getStringCellValue();
		String Expected_Designation=Application_User_Details.getRow(4).getCell(6).getStringCellValue();
		String Expected_Employee_Code=(Application_User_Details.getRow(1).getCell(1).getStringCellValue()).split("@")[0];

		String Actual_Branch=ds.idDisDrp("ctl00_ContentPlaceHolder2_ddlBranch");
		String Actual_Designation=ds.idDisDrp("ctl00_ContentPlaceHolder2_ddlDesig");
		String Actual_Employee_Code=ds.idDisDrp("ctl00_ContentPlaceHolder2_ddlEmp");


		//Branch Validation
		if(Expected_Branch.equalsIgnoreCase(Actual_Branch)) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder2_ddlBranch");
		}else{
			ds.makeRed("id", "ctl00_ContentPlaceHolder2_ddlBranch");
			pic=true;
		}

		//Designation Validation
		if(Expected_Designation.equalsIgnoreCase(Actual_Designation)) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder2_ddlDesig");
		}else{
			ds.makeRed("id", "ctl00_ContentPlaceHolder2_ddlDesig");
			pic=true;
		}

		//Employee_Code Validation
		if(Actual_Employee_Code.contains(Expected_Employee_Code)) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder2_ddlEmp");
		}else{
			ds.makeRed("id", "ctl00_ContentPlaceHolder2_ddlEmp");
			pic=true;
		}

		if(pic) {
			ds.TakeScreenshotOnImage("User Data MissMatch In Claim payment Process");
			pic=false;
		}


		// Filling the Approval data in Web
		String Voucher_No=Claim_Payment_Process.getRow(0).getCell(1).getStringCellValue();
		String Voucher_Date;
		try {
			 Voucher_Date=Claim_Payment_Process.getRow(1).getCell(1).getStringCellValue();
		} catch (Exception e) {
			 Voucher_Date=ds.DateToString(Claim_Payment_Process.getRow(1).getCell(1).getDateCellValue()).replace("/", "");
		}

		String Payment_Date;
		try {
			Payment_Date=Claim_Payment_Process.getRow(2).getCell(1).getStringCellValue();
		} catch (Exception e) {
			Payment_Date=ds.DateToString(Claim_Payment_Process.getRow(2).getCell(1).getDateCellValue()).replace("/", "");
		}
		String Payment_Type=Claim_Payment_Process.getRow(3).getCell(1).getStringCellValue();
		String Cheque_No=Claim_Payment_Process.getRow(4).getCell(1).getStringCellValue();
		String Bank_Name=Claim_Payment_Process.getRow(5).getCell(1).getStringCellValue();


		ds.idSendkeys("ctl00_ContentPlaceHolder2_txtVoucherNO", Voucher_No);
		ds.idSendkeys("ctl00_ContentPlaceHolder2_TxtVoucherDate", Voucher_Date);
		ds.idSendkeys("ctl00_ContentPlaceHolder2_paymntDate", Payment_Date);
		ds.idDropDownSelect("ctl00_ContentPlaceHolder2_DropDownList1", Payment_Type);
		if(Payment_Type.equalsIgnoreCase("Cheque")) {
			ds.idSendkeys("ctl00_ContentPlaceHolder2_txtChkrsn", Cheque_No);
			ds.idSendkeys("ctl00_ContentPlaceHolder2_txt_bankname", Bank_Name);
		}

		// Employee's Claim Approval Details Validation table data validation
		String Claim_Approval_ID=ds.idGetText("ctl00_ContentPlaceHolder2_grv_claim_details_ctl02_lblclaim_code");

		int total_recs=ds.xTotalRecords("//table[@id='tblrp1']/tbody/tr/td[2]")-1;
		for(int a = 1; a<=total_recs;a++) {
			String id= ds.XpGetText("//table[@id='tblrp1']/tbody/tr["+(a+1)+"]/td[2]");

			// validation of Amount in the sub table
			if(id.equalsIgnoreCase(Claim_Approval_ID)) {
				int TotalApproalAmount= ds.getNumsFromStartingString(ds.XpGetText("//table[@id='tblrp1']/tbody/tr["+(a+1)+"]/td[4]"));
				int Expected_Total_Approval_Amount=(int)Admin_Claim_Approval.getRow(1).getCell(18).getNumericCellValue();
				if(TotalApproalAmount==Expected_Total_Approval_Amount) {
					ds.makeGreen("xpath", ("//table[@id='tblrp1']/tbody/tr["+(a+1)+"]/td[4]"));
				}else{
					ds.makeRed("xpath", ("//table[@id='tblrp1']/tbody/tr["+(a+1)+"]/td[4]"));
					pic=true;
				}
				break;
			}
		}

		//validation of claims data in the table

		int Claim_Apr_ID_ColumnNo=0;
		int Claim_Name_ColumnNo=0;
		int Claim_Apr_Date_ColumnNo=0;
		int KiloMeter_ColumnNo=0;
		int App_Amount_ColumnNo=0;
		int Approved_Amount_ColumnNo=0;
		int Remarks_ColumnNo=0;

		int Total_Cliam_records=ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr")-1;

		int total_headers=ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr/th");
		for(int a =2; a<=total_headers;a++) {
			String HeaderName=ds.XpGetText(("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr/th["+a+"]"));

			if(HeaderName.equalsIgnoreCase("Claim Apr ID")) {
				Claim_Apr_ID_ColumnNo=a;
			}
			if(HeaderName.equalsIgnoreCase("Claim Name")) {
				Claim_Name_ColumnNo=a;
			}
			if(HeaderName.equalsIgnoreCase("Claim Apr Date")) {
				Claim_Apr_Date_ColumnNo=a;
			}
			if(HeaderName.equalsIgnoreCase("KiloMeter")) {
				KiloMeter_ColumnNo=a;
			}
			if(HeaderName.equalsIgnoreCase("App Amount")) {
				App_Amount_ColumnNo=a;
			}
			if(HeaderName.equalsIgnoreCase("Approved Amount")) {
				Approved_Amount_ColumnNo=a;
			}
			if(HeaderName.equalsIgnoreCase("Remarks")) {
				Remarks_ColumnNo=a;
			}
		}

		System.out.println("Claim_Name_ColumnNo"+Claim_Name_ColumnNo);
		System.out.println("Claim_Apr_Date_ColumnNo"+Claim_Apr_Date_ColumnNo);
		System.out.println("KiloMeter_ColumnNo"+KiloMeter_ColumnNo);
		System.out.println("App_Amount_ColumnNo"+App_Amount_ColumnNo);
		System.out.println("Approved_Amount_ColumnNo"+Approved_Amount_ColumnNo);
		System.out.println("Remarks_ColumnNo"+Remarks_ColumnNo);

		// claims validation
		for(int a =1; a<=Total_Cliam_records;a++) {
			String ClaimNameInTable=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr["+(a+1)+"]/td[3]");
			if(Approved_Effect_On_No_Salary_Claims.contains(ClaimNameInTable)) {
				ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr["+(a+1)+"]/td[3]"));
			}
			else{
				ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr["+(a+1)+"]/td[3]"));
				ds.TakeScreenshotOnImage(ClaimNameInTable+" Is Not Approved or Not Belong to Effect On No Salary Claim ");
			}
		}


	// Claims Data validation in table
		for(int a =1; a<=Total_Cliam_records;a++) {

			String ClaimNameInTable=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr["+(a+1)+"]/td["+Claim_Name_ColumnNo+"]");

			if(Approved_Effect_On_No_Salary_Claims.contains(ClaimNameInTable)||Approved_Claims.contains(ClaimNameInTable)) {
				for(int b=1;b<=Total_Approved_Claims;b++) {
					String Excel_Claim_Name=Admin_Claim_Approval.getRow(b).getCell(1).getStringCellValue();
					if(Excel_Claim_Name.equalsIgnoreCase(ClaimNameInTable)) {

						String Exp_Approval_date=Admin_Claim_Approval.getRow(b).getCell(0).getStringCellValue();
						int Exp_Application_Amount=(int)Admin_Claim_Approval.getRow(b).getCell(5).getNumericCellValue();
						int Exp_Kilometer=(int)Admin_Claim_Approval.getRow(b).getCell(6).getNumericCellValue();
						int Exp_Approved_Amt=(int)Admin_Claim_Approval.getRow(b).getCell(7).getNumericCellValue();
						String Exp_Remarks=Admin_Claim_Approval.getRow(b).getCell(9).getStringCellValue();

						String ApprovaID=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr["+(a+1)+"]/td["+Claim_Apr_ID_ColumnNo+"]/span");
						int Actual_Application_Amount=ds.getNumsFromStartingString(ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr["+(a+1)+"]/td["+App_Amount_ColumnNo+"]/span"));
						int Actual_Kilometer=ds.getNumsFromStartingString(ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr["+(a+1)+"]/td["+KiloMeter_ColumnNo+"]/span"));
						int Actual_Approved_Amt=ds.getNumsFromStartingString(ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr["+(a+1)+"]/td["+Approved_Amount_ColumnNo+"]/input","value"));
						String Actual_Remarks=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr["+(a+1)+"]/td["+Remarks_ColumnNo+"]/span");
						String Actual_Approval_date=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr["+(a+1)+"]/td["+Claim_Apr_Date_ColumnNo+"]/span");

						ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr["+(a+1)+"]/td["+Claim_Name_ColumnNo+"]"));

						//// Approval Date Validation
						if(Exp_Approval_date.equalsIgnoreCase(Actual_Approval_date)) {
							ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr["+(a+1)+"]/td["+Claim_Apr_Date_ColumnNo+"]"));
						}
						else {
							ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr["+(a+1)+"]/td["+Claim_Apr_Date_ColumnNo+"]"));
							pic=true;
							}
						/// Application Amount Validation
						if(Exp_Application_Amount==Actual_Application_Amount) {
							ds.makeGreen("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr["+(a+1)+"]/td["+App_Amount_ColumnNo+"]") );
						}
						else {
							ds.makeRed("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr["+(a+1)+"]/td["+App_Amount_ColumnNo+"]") );
							pic=true;
							}
						////Approval Kilometers validation
						if(Exp_Kilometer==Actual_Kilometer) {
							ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr["+(a+1)+"]/td["+KiloMeter_ColumnNo+"]"));
						}
						else {
							ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr["+(a+1)+"]/td["+KiloMeter_ColumnNo+"]"));
							pic=true;
							}
						////Approval Amount validation
						if(Exp_Approved_Amt==Actual_Approved_Amt) {
							ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr["+(a+1)+"]/td["+Approved_Amount_ColumnNo+"]"));
						}
						else {
							ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr["+(a+1)+"]/td["+Approved_Amount_ColumnNo+"]"));
							pic=true;
							}
						//// remarks validation
						if(Exp_Remarks.equalsIgnoreCase(Actual_Remarks)) {
							ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr["+(a+1)+"]/td["+Remarks_ColumnNo+"]"));
						}
						else {
							ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr["+(a+1)+"]/td["+Remarks_ColumnNo+"]"));
							pic=true;
							}

						// Selecting the Check box
						ds.xClick("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr["+(a+1)+"]/td[1]/input[2]");



						TotalApplicationAmountInPaymentProcess=TotalApplicationAmountInPaymentProcess+(Actual_Application_Amount);
						TotalApprovedAmountInPaymentProcess=TotalApprovedAmountInPaymentProcess+(Actual_Approved_Amt);

						Claim_Payment_Process.createRow(9+a);

						Claim_Payment_Process.getRow(9+a).createCell(0).setCellValue(ApprovaID);
						Claim_Payment_Process.getRow(9+a).createCell(1).setCellValue(ClaimNameInTable);
						Claim_Payment_Process.getRow(9+a).createCell(2).setCellValue(Actual_Approval_date);
						Claim_Payment_Process.getRow(9+a).createCell(3).setCellValue(Actual_Kilometer);
						Claim_Payment_Process.getRow(9+a).createCell(4).setCellValue(Actual_Application_Amount);
						Claim_Payment_Process.getRow(9+a).createCell(5).setCellValue(Actual_Approved_Amt);
						Claim_Payment_Process.getRow(9+a).createCell(6).setCellValue(Actual_Remarks);
						Claim_Payment_Process.getRow(10).createCell(7).setCellValue(a);
						Claim_Payment_Process.getRow(6).createCell(1).setCellValue(TotalApplicationAmountInPaymentProcess);
						Claim_Payment_Process.getRow(7).createCell(1).setCellValue(TotalApprovedAmountInPaymentProcess);

						break;
					}
				}
			}
		}

		if(pic) {
			ds.TakeScreenshotOnImage("Claim Detaisl showing Wrong ");
		}

		// Amounts Validation
		int TotalApplicationAmount=ds.getNumsFromStartingString(ds.idGetText("ctl00_ContentPlaceHolder2_lblTotalclaimApplicationAmt"));
		String amount=ds.idGetText("ctl00_ContentPlaceHolder2_lblTotalclaimApprovedAmt").replace(" ", "").split("=")[1];
		int TotalApprovalAmount=ds.getNumsFromStartingString(amount);

		int Expected_Total_Approval_Amount=(int)Admin_Claim_Approval.getRow(1).getCell(14).getNumericCellValue();
		int Expected_Total_Application_Amount=(int)Admin_Claim_Approval.getRow(1).getCell(13).getNumericCellValue();

		if(TotalApplicationAmount==Expected_Total_Application_Amount) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder2_lblTotalclaimApplicationAmt");
		}else{
			ds.makeGreen("id", "ctl00_ContentPlaceHolder2_lblTotalclaimApplicationAmt");
		}

		if(TotalApprovalAmount==Expected_Total_Approval_Amount) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder2_lblTotalclaimApprovedAmt");
		}else{
			ds.makeGreen("id", "ctl00_ContentPlaceHolder2_lblTotalclaimApprovedAmt");
		}

		ex.ClaimApplicationFileWrite();



		// Clicking on Save Button
		ds.idClick("ctl00_ContentPlaceHolder2_btn_add");

		String ApprovalMsg=ds.idGetText("swal2-title");
		if(ApprovalMsg.equalsIgnoreCase("Records Saved Successfully.")) {
			ds.xClick("//button[normalize-space()='OK']");
			Assert.assertTrue(true);
		}else {
			ds.TakeScreenshotOnImage("Unabel to Process the Claim Payment ");
			Assert.assertTrue(false);
		}
	}

	@Test(priority = 5)
	public static void Claim_Payment_Approved_Application_Validation_in_Table() throws Exception {
		DriverSetup ds = new DriverSetup();
		ClaimExcelFIleHandler ex= new ClaimExcelFIleHandler();
		ex.ClaimApplicationFileOpen();
		Sheet Claim_Payment_Process = ex.ClaimApplicationGetSheet("Claim_Payment_Process");
		Sheet Application_User_Details = ex.ClaimApplicationGetSheet("Application_User_Details");


		ds.idClick("ctl00_ContentPlaceHolder2_RblApr_1");

		int total_records_in_table=ds.xTotalRecords("//table[@id='tblrp']/tbody/tr");
		int total_table_headers=ds.xTotalRecords("//table[@id='tblrp']/thead/tr/td");



		int Payment_Code_Column_No=0;
		int Payment_Date_Column_No=0;
		int Claim_Code_Column_No=0;
		int Employee_Code_Column_No=0;
		int Employee_Name_Column_No=0;
	//	int Print_Column_No=0;
		int Status_Column_No=0;

		for(int a=3;a<=total_table_headers;a++) {
			String HeaderName=ds.XpGetText("//table[@id='tblrp']/thead/tr/td["+a+"]");
			if(HeaderName.equalsIgnoreCase("Payment Code")) {
				Payment_Code_Column_No=a;
			}

			if(HeaderName.equalsIgnoreCase("Payment Date")) {
				Payment_Date_Column_No=a;
			}

			if(HeaderName.equalsIgnoreCase("Claim Code")) {
				Claim_Code_Column_No=a;
			}

			if(HeaderName.equalsIgnoreCase("Employee Code")) {
				Employee_Code_Column_No=a;
			}

			if(HeaderName.equalsIgnoreCase("Employee Name")) {
				Employee_Name_Column_No=a;
			}

			if(HeaderName.equalsIgnoreCase("Status")) {
				Status_Column_No=a;
			}

		}

		boolean pic=false;

		String Expected_Claim_Code=Application_User_Details.getRow(11).getCell(1).getStringCellValue();

		for(int a=1;a<=total_records_in_table;a++) {
			String Actual_Claim_Code=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+a+"]/td["+Claim_Code_Column_No+"]/a");

			if(Expected_Claim_Code.equalsIgnoreCase(Actual_Claim_Code)) {

				String Expected_Payment_Date=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+a+"]/td["+Payment_Date_Column_No+"]/a");
				String Expected_Employee_Code=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+a+"]/td["+Employee_Code_Column_No+"]/a");
				String Expected_Employee_Name=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+a+"]/td["+Employee_Name_Column_No+"]/a");
				String Expected_Status=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+a+"]/td["+Status_Column_No+"]");

				String Actual_Payment_Date=ds.DateToString(Claim_Payment_Process.getRow(2).getCell(1).getDateCellValue());
				String Actual_Employee_Code=(Application_User_Details.getRow(1).getCell(1).getStringCellValue()).split("@")[0];
				String Actual_Employee_Name=Application_User_Details.getRow(4).getCell(0).getStringCellValue();
				String Actual_Status="Paid";

				// payment Data Validation
				if(Expected_Payment_Date.equalsIgnoreCase(Actual_Payment_Date)) {
					ds.makeGreen("xpath", ("//table[@id='tblrp']/tbody/tr["+a+"]/td["+Payment_Date_Column_No+"]/a"));
				}else {
					pic=true;
					ds.makeRed("xpath", ("//table[@id='tblrp']/tbody/tr["+a+"]/td["+Payment_Date_Column_No+"]/a"));
				}

				//Employee_Code Validation
				if(Expected_Employee_Code.equalsIgnoreCase(Actual_Employee_Code)) {
					ds.makeGreen("xpath", ("//table[@id='tblrp']/tbody/tr["+a+"]/td["+Employee_Code_Column_No+"]/a"));
				}else {
					pic=true;
					ds.makeRed("xpath", ("//table[@id='tblrp']/tbody/tr["+a+"]/td["+Employee_Code_Column_No+"]/a"));
				}

				//Employee_Name Validation
				if(Expected_Employee_Name.equalsIgnoreCase(Actual_Employee_Name)) {
					ds.makeGreen("xpath",("//table[@id='tblrp']/tbody/tr["+a+"]/td["+Employee_Name_Column_No+"]/a") );
				}else {
					pic=true;
					ds.makeRed("xpath", ("//table[@id='tblrp']/tbody/tr["+a+"]/td["+Employee_Name_Column_No+"]/a"));
				}

				//Status Validation
				if(Expected_Status.equalsIgnoreCase(Actual_Status)) {
					ds.makeGreen("xpath", ("//table[@id='tblrp']/tbody/tr["+a+"]/td["+Status_Column_No+"]"));
				}else {
					pic=true;
					ds.makeRed("xpath", ("//table[@id='tblrp']/tbody/tr["+a+"]/td["+Status_Column_No+"]"));
				}

				// Click on the Application payment Code
				ds.xClick("//table[@id='tblrp']/tbody/tr["+a+"]/td["+Payment_Code_Column_No+"]/a");

				if(pic) {
					ds.TakeScreenshotOnImage("User details miss match in the Claim payment Process Table ");
				}

				Assert.assertTrue(true);
				break;

			}
		}
	}

	@Test(priority = 6)
	public static void Claim_Payment_Approved_Application_Validation() throws Exception {
		DriverSetup ds = new DriverSetup();
		ClaimExcelFIleHandler ex= new ClaimExcelFIleHandler();
		ex.ClaimApplicationFileOpen();
		Sheet Application_User_Details = ex.ClaimApplicationGetSheet("Application_User_Details");
		Sheet Claim_Payment_Process = ex.ClaimApplicationGetSheet("Claim_Payment_Process");
		boolean pic=false;


		// Getting The Expected Data
		String Expected_Voucher_No=Claim_Payment_Process.getRow(0).getCell(1).getStringCellValue();
		String Expected_Voucher_Date=ds.DateToString(Claim_Payment_Process.getRow(1).getCell(1).getDateCellValue());
		String Expected_Branch=Application_User_Details.getRow(4).getCell(1).getStringCellValue();
		String Expected_Designation=Application_User_Details.getRow(4).getCell(6).getStringCellValue();
		String Expected_Employee_Code=(Application_User_Details.getRow(1).getCell(1).getStringCellValue()).split("@")[0];
		String Expected_Payment_Date=ds.DateToString( Claim_Payment_Process.getRow(2).getCell(1).getDateCellValue());
		String Expected_Payment_Type=Claim_Payment_Process.getRow(3).getCell(1).getStringCellValue();



		// Getting the Actual Data
		String Actual_Voucher_No=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtVoucherNO","value");
		String Actual_Voucher_Date=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_TxtVoucherDate", "value");
		String Actual_Branch=ds.idDisDrp("ctl00_ContentPlaceHolder2_ddlBranch");
		String Actual_Designation=ds.idDisDrp("ctl00_ContentPlaceHolder2_ddlDesig");
		String Actual_Employee_Code=ds.idDisDrp("ctl00_ContentPlaceHolder2_ddlEmp");
		String Actual_Payment_Date=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_paymntDate","value");
		String Actual_Payment_Type=ds.idDisDrp("ctl00_ContentPlaceHolder2_DropDownList1");



		//Voucher_No Validation
		if(Expected_Voucher_No.equalsIgnoreCase(Actual_Voucher_No )) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder2_txtVoucherNO");
		}else{
			ds.makeRed("id", "ctl00_ContentPlaceHolder2_txtVoucherNO");
			pic=true;
		}

		//Voucher_Date Validation
		if(Expected_Voucher_Date.equalsIgnoreCase(Actual_Voucher_Date)) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder2_TxtVoucherDate");
		}else{
			ds.makeRed("id", "ctl00_ContentPlaceHolder2_TxtVoucherDate");
			pic=true;
		}

		//Branch Validation
		if(Expected_Branch.equalsIgnoreCase(Actual_Branch)) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder2_ddlBranch");
		}else{
			ds.makeRed("id", "ctl00_ContentPlaceHolder2_ddlBranch");
			pic=true;
		}

		//Designation Validation
		if(Expected_Designation.equalsIgnoreCase(Actual_Designation)) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder2_ddlDesig");
		}else{
			ds.makeRed("id", "ctl00_ContentPlaceHolder2_ddlDesig");
			pic=true;
		}

		//Employee_Code Validation
		if(Actual_Employee_Code.contains(Expected_Employee_Code)) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder2_ddlEmp");
		}else{
			ds.makeRed("id", "ctl00_ContentPlaceHolder2_ddlEmp");
			pic=true;
		}

		//Payment_Date Validation
		if(Expected_Payment_Date.equalsIgnoreCase(Actual_Payment_Date)) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder2_paymntDate");
		}else{
			ds.makeRed("id", "ctl00_ContentPlaceHolder2_paymntDate");
			pic=true;
		}

		//Payment_Type Validation
		if(Expected_Payment_Type.equalsIgnoreCase(Actual_Payment_Type)) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder2_DropDownList1");
		}else{
			ds.makeRed("id", "ctl00_ContentPlaceHolder2_DropDownList1");
			pic=true;
		}

		if(Expected_Payment_Type.equalsIgnoreCase("Cheque") && Actual_Payment_Type.equalsIgnoreCase("Cheque")) {
			String Expected_Cheque_No=Claim_Payment_Process.getRow(4).getCell(1).getStringCellValue();
			String Expected_Bank_Name=Claim_Payment_Process.getRow(5).getCell(1).getStringCellValue();

			String Actual_Cheque_No=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtChkrsn","value");
			String Actual_Bank_Name=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txt_bankname","value");


			//Cheque_No Validation
			if(Expected_Cheque_No.equalsIgnoreCase(Actual_Cheque_No)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder2_txtChkrsn");
			}else{
				ds.makeRed("id", "ctl00_ContentPlaceHolder2_txtChkrsn");
				pic=true;
			}

			//Bank_Name Validation
			if(Expected_Bank_Name.equalsIgnoreCase(Actual_Bank_Name)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder2_txt_bankname");
			}else{
				ds.makeRed("id", "ctl00_ContentPlaceHolder2_txt_bankname");
				pic=true;
			}

		}

		if(pic) {
			ds.TakeScreenshotOnImage("User Data MissMatch After Payment Process Approval ");
		}

		///// Claim records Data validation in Table
		int Total_Cliam_records_in_Table=ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr")-1;
		int Total_Cliam_records_in_Excel=(int)Claim_Payment_Process.getRow(10).getCell(7).getNumericCellValue();


		int Claim_Apr_ID_ColumnNo=0;
		int Claim_Name_ColumnNo=0;
		int Claim_Apr_Date_ColumnNo=0;
		int KiloMeter_ColumnNo=0;
		int Application_Amount_ColumnNo=0;
		int Approved_Amount_ColumnNo=0;
		int Remarks_ColumnNo=0;


		int total_headers=ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr/th");
		for(int a =2; a<=total_headers;a++) {
			String HeaderName=ds.XpGetText(("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr/th["+a+"]"));

			if(HeaderName.equalsIgnoreCase("Claim Apr ID")) {
				Claim_Apr_ID_ColumnNo=a;
			}
			if(HeaderName.equalsIgnoreCase("Claim Name")) {
				Claim_Name_ColumnNo=a;
			}
			if(HeaderName.equalsIgnoreCase("Claim Apr Date")) {
				Claim_Apr_Date_ColumnNo=a;
			}
			if(HeaderName.equalsIgnoreCase("KiloMeter")) {
				KiloMeter_ColumnNo=a;
			}
			if(HeaderName.equalsIgnoreCase("App Amount")) {
				Application_Amount_ColumnNo=a;
			}
			if(HeaderName.equalsIgnoreCase("Approved Amount")) {
				Approved_Amount_ColumnNo=a;
			}
			if(HeaderName.equalsIgnoreCase("Remarks")) {
				Remarks_ColumnNo=a;
			}
		}




		for(int a =1 ; a<=Total_Cliam_records_in_Table;a++) {
			String ActualClaimName=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr["+(a+1)+"]/td["+Claim_Name_ColumnNo+"]/span");

			for(int b=1;b<=Total_Cliam_records_in_Excel;b++) {
				String ExpectedClaimName=Claim_Payment_Process.getRow(b+9).getCell(1).getStringCellValue();
				if(ExpectedClaimName.equalsIgnoreCase(ActualClaimName)) {
					String Expected_Claim_Apr_ID=Claim_Payment_Process.getRow(b+9).getCell(0).getStringCellValue();
					String Expected_Claim_Apr_Date=Claim_Payment_Process.getRow(b+9).getCell(2).getStringCellValue();
					int Expected_KiloMeter=(int)Claim_Payment_Process.getRow(b+9).getCell(3).getNumericCellValue();
					int Expected_Application_Amount=(int)Claim_Payment_Process.getRow(b+9).getCell(4).getNumericCellValue();
					int Expected_Approved_Amount=(int)Claim_Payment_Process.getRow(b+9).getCell(5).getNumericCellValue();
					String Expected_Remarks=Claim_Payment_Process.getRow(b+9).getCell(6).getStringCellValue();

					String Actual_Claim_Apr_ID=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr["+(a+1)+"]/td["+Claim_Apr_ID_ColumnNo+"]/span");
					String Actual_Claim_Apr_Date=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr["+(a+1)+"]/td["+Claim_Apr_Date_ColumnNo+"]/span");
					int Actual_KiloMeter=ds.getNumsFromStartingString(ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr["+(a+1)+"]/td["+KiloMeter_ColumnNo+"]/span"));
					int Actual_Application_Amount=ds.getNumsFromStartingString( ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr["+(a+1)+"]/td["+Application_Amount_ColumnNo+"]/span"));
					int Actual_Approved_Amount	=ds.getNumsFromStartingString( ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr["+(a+1)+"]/td["+Approved_Amount_ColumnNo+"]/input","value"));
					String Actual_Remarks=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr["+(a+1)+"]/td["+Remarks_ColumnNo+"]/span");

					ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr["+(a+1)+"]/td["+Claim_Name_ColumnNo+"]"));

					//// Approval Date Validation
					if(Expected_Claim_Apr_ID.equalsIgnoreCase(Actual_Claim_Apr_ID)) {
						ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr["+(a+1)+"]/td["+Claim_Apr_ID_ColumnNo+"]"));
					}
					else {
						ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr["+(a+1)+"]/td["+Claim_Apr_ID_ColumnNo+"]"));
						pic=true;
					}
					//// Approval Date Validation
					if(Expected_Claim_Apr_Date.equalsIgnoreCase(Actual_Claim_Apr_Date)) {
						ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr["+(a+1)+"]/td["+Claim_Apr_Date_ColumnNo+"]"));
					}
					else {
						ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr["+(a+1)+"]/td["+Claim_Apr_Date_ColumnNo+"]"));
						pic=true;
						}
					/// Application Amount Validation
					if(Expected_Application_Amount==Actual_Application_Amount) {
						ds.makeGreen("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr["+(a+1)+"]/td["+Application_Amount_ColumnNo+"]") );
					}
					else {
						ds.makeRed("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr["+(a+1)+"]/td["+Application_Amount_ColumnNo+"]") );
						pic=true;
						}
					////Approval Kilometers validation
					if(Expected_KiloMeter==Actual_KiloMeter) {
						ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr["+(a+1)+"]/td["+KiloMeter_ColumnNo+"]"));
					}
					else {
						ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr["+(a+1)+"]/td["+KiloMeter_ColumnNo+"]"));
						pic=true;
						}
					////Approval Amount validation
					if(Expected_Approved_Amount==Actual_Approved_Amount) {
						ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr["+(a+1)+"]/td["+Approved_Amount_ColumnNo+"]"));
					}
					else {
						ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr["+(a+1)+"]/td["+Approved_Amount_ColumnNo+"]"));
						pic=true;
						}
					//// remarks validation
					if(Expected_Remarks.equalsIgnoreCase(Actual_Remarks)) {
						ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr["+(a+1)+"]/td["+Remarks_ColumnNo+"]"));
					}
					else {
						ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_claim_details']/tbody/tr["+(a+1)+"]/td["+Remarks_ColumnNo+"]"));
						pic=true;
						}

				break;
				}
			}

		}

		int Expected_TotalApplicationAmount=(int)Claim_Payment_Process.getRow(6).getCell(1).getNumericCellValue();
		int Expected_TotalApprovedAmount=(int)Claim_Payment_Process.getRow(7).getCell(1).getNumericCellValue();
		int Actual_TotalApplicationAmount=ds.getNumsFromStartingString(ds.idGetText("ctl00_ContentPlaceHolder2_lblTotalclaimApplicationAmt"));
		int Actual_TotalApprovedAmount = ds.getNumsFromStartingString(ds.idGetText("ctl00_ContentPlaceHolder2_lblTotalclaimApprovedAmt").replace(" ", "").split("=")[1]);

		if(Expected_TotalApplicationAmount==Actual_TotalApplicationAmount) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder2_lblTotalclaimApplicationAmt");
		}else{
			ds.makeRed("id", "ctl00_ContentPlaceHolder2_lblTotalclaimApplicationAmt");
			pic=true;
		}

		if(Expected_TotalApprovedAmount==Actual_TotalApprovedAmount) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder2_lblTotalclaimApprovedAmt");
		}else{
			ds.makeRed("id", "ctl00_ContentPlaceHolder2_lblTotalclaimApprovedAmt");
			pic=true;
		}

		if(pic) {
			ds.TakeScreenshotOnImage("Data Missmatch After Approving the Claim Payment Process ");
		}

		ds.idClick("ctl00_ContentPlaceHolder2_lnkback");
		Assert.assertTrue(true);

	}



}
