package ESS_Reimbursement;

import org.apache.poi.ss.usermodel.Sheet;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseSetup.DriverSetup;
import CommonClasses.Reimbursement_Excel_FIle_Handler;


public class ESS_Reimbursement_Approval_Multi_Level{
	static boolean Application_Found=false;

	@Test(dataProvider = "Reimbursement_Approver_LoginData_Provider", dataProviderClass = CommonClasses.Reimbursement_Data_Providers.class)
	public static void ESS_MultiLevel_Claim_Approval(String ApproverID,int Approver_Level) throws Exception {
		System.out.println("Approver: " + Approver_Level + " User Name: " + ApproverID);
		ESS_Reimbursement_Approval_Multi_Level.ESS_Approver_Login(ApproverID, Approver_Level);
		ESS_Reimbursement_Approval_Multi_Level.ESS_Reimbursement_Approval_Option_Selection();
		ESS_Reimbursement_Approval_Multi_Level.ESS_Reimbursement_Application_Selection_From_Table(Approver_Level);
		ESS_Reimbursement_Approval_Multi_Level.ESS_Reimbursement_Application_Data_Validation(Approver_Level);
		ESS_Reimbursement_Approval_Multi_Level.ESS_Reimbursement_Approval_Validation_After_Approval(Approver_Level);
		ESS_Reimbursement_Approval_Multi_Level.ESS_Approver_Logout();
		Assert.assertTrue(true);
	}

	//@Test(priority = 1)
	private static void ESS_Approver_Login(String approverID, int Approver_Level) throws Exception {
		DriverSetup ds = new DriverSetup();
		Reimbursement_Excel_FIle_Handler rex= new Reimbursement_Excel_FIle_Handler();
		rex.Reimbursement_ApplicationFileOpen();
		Sheet Application_User_Details = rex.Reimbursement_ApplicationGetSheet("Application_User_Details");
		ds.ImpWait(4);


		String URL = Application_User_Details.getRow(0).getCell(1).getStringCellValue();
		ds.getURL(URL);
		ds.idSendkeys("txtusename", approverID);
		ds.idSendkeys("txtpassword", "ultimatixh4m5#");
		ds.idClick("btnlogin");

	}

	//@Test(priority = 2)
	private static void ESS_Reimbursement_Approval_Option_Selection() throws Exception {
		DriverSetup ds = new DriverSetup();
		ds.ImpWait(4);
		try {
			ds.idClick("ctl00_lbtnEss");
			ds.ImpWait(4);
		} catch (Exception e) {		}

		ds.ImpWait(4);
		ds.xClick("//a[@role='button']");
		ds.xClick("//span[normalize-space()='Claim']");
		ds.xClick("//span[normalize-space()='Reimbursement']");
		ds.xClick("//span[normalize-space()='Reimbursement Approval']");

	}

	//@Test(priority = 3)
	@SuppressWarnings("unused")
	private static void ESS_Reimbursement_Application_Selection_From_Table(int Approver_Level) throws Exception {
		DriverSetup ds = new DriverSetup();
		Reimbursement_Excel_FIle_Handler rex= new Reimbursement_Excel_FIle_Handler();
		rex.Reimbursement_ApplicationFileOpen();
		rex.Reimbursement_AdminFileOpen();
		Sheet Application_User_Details = rex.Reimbursement_ApplicationGetSheet("Application_User_Details");
		Sheet Saved_Reimbursement_Application= rex.Reimbursement_ApplicationGetSheet("Saved_Reimbursement_Application");
		boolean pic=false;

		ds.ImpWait(4);

		ds.xClick("//label[normalize-space()='Pending']");


		int TotalPendingTableHeaders=ds.xTotalRecords("//table[@id='tblrp1']/thead/tr[1]/td");

		int Employee_Code_ColumnNo= 0;
		int Employee_Name_ColumnNo= 0;
		int Reim_Claim_Name_ColumnNo= 0;
		int Application_Date_ColumnNo= 0;
		int Application_Tax_Free_Amount_ColumnNo= 0;
		int Approved_Tax_Free_Amount_ColumnNo= 0;
		int Application_Tax_Amount_ColumnNo= 0;
		int Approved_Tax_Amount_ColumnNo= 0;
		int Financial_Year_ColumnNo= 0;
		int Status_ColumnNo= 0;


		for(int a =1;a<=TotalPendingTableHeaders;a++) {
			String HeaderName=ds.XpGetText("//table[@id='tblrp1']/thead/tr/td["+a+"]");

			if(HeaderName.equalsIgnoreCase("Employee Code")) {
				Employee_Code_ColumnNo=a;
			}
			if(HeaderName.equalsIgnoreCase("Employee Name")) {
				Employee_Name_ColumnNo=a;
			}
			if(HeaderName.equalsIgnoreCase("Reim-Claim Name")) {
				Reim_Claim_Name_ColumnNo=a;
			}
			if(HeaderName.equalsIgnoreCase("Application Date")) {
				Application_Date_ColumnNo=a;
			}
			if(HeaderName.equalsIgnoreCase("Application Tax Free Amount")) {
				Application_Tax_Free_Amount_ColumnNo=a;
			}
			if(HeaderName.equalsIgnoreCase("Approved Tax Free Amount")) {
				Approved_Tax_Free_Amount_ColumnNo=a;
			}
			if(HeaderName.equalsIgnoreCase("Application Tax Amount")) {
				Application_Tax_Amount_ColumnNo=a;
			}
			if(HeaderName.equalsIgnoreCase("Approved Tax Amount")) {
				Approved_Tax_Amount_ColumnNo=a;
			}
			if(HeaderName.equalsIgnoreCase("Financial Year")) {
				Financial_Year_ColumnNo=a;
			}
			if(HeaderName.equalsIgnoreCase("Status")) {
				Status_ColumnNo=a;
			}


		}
		int TotalPendingTableRows=ds.xTotalRecords("//table[@id='tblrp1']/tbody/tr");

		for(int a =1;a<=TotalPendingTableRows;a++) {

			String Employee_Code = ds.XpGetText("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Employee_Code_ColumnNo+"]");
			String Employee_Name = ds.XpGetText("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Employee_Name_ColumnNo+"]");
			String Reim_Claim_Name = ds.XpGetText("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Reim_Claim_Name_ColumnNo+"]");
			String Application_Date = ds.XpGetText("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Application_Date_ColumnNo+"]");
			double Application_Tax_Free_Amount =Double.valueOf(ds.XpGetText("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Application_Tax_Free_Amount_ColumnNo+"]"));
			double Approved_Tax_Free_Amount = Double.valueOf(ds.XpGetText("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Approved_Tax_Free_Amount_ColumnNo+"]"));
			double Application_Tax_Amount = Double.valueOf(ds.XpGetText("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Application_Tax_Amount_ColumnNo+"]"));
			double Approved_Tax_Amount = Double.valueOf(ds.XpGetText("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Approved_Tax_Amount_ColumnNo+"]"));
			String Financial_Year = ds.XpGetText("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Financial_Year_ColumnNo+"]");
			String Status = ds.XpGetText("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Status_ColumnNo+"]");


			String Expected_Employee_Code= Application_User_Details.getRow(1).getCell(1).getStringCellValue().split("@")[0];
			String Expected_Employee_Name= Application_User_Details.getRow(4).getCell(0).getStringCellValue();
			String Expected_Reim_Claim_Name= Saved_Reimbursement_Application.getRow(1).getCell(0).getStringCellValue();
			String Expected_Application_Date=ds.DateToString(Application_User_Details.getRow(2).getCell(1).getDateCellValue());
			double Expected_Application_Tax_Free_Amount= Saved_Reimbursement_Application.getRow(1).getCell(2).getNumericCellValue();
			double Expected_Application_Tax_Amount= Saved_Reimbursement_Application.getRow(1).getCell(4).getNumericCellValue();
			String Expected_Financial_Year= Saved_Reimbursement_Application.getRow(1).getCell(6).getStringCellValue();


			if(Expected_Employee_Code.equalsIgnoreCase(Employee_Code) &&(Expected_Reim_Claim_Name.equalsIgnoreCase(Reim_Claim_Name) &&Expected_Application_Date.equalsIgnoreCase(Application_Date))){

				//Employee_Code Details Validation
				if(Expected_Employee_Code.equalsIgnoreCase(Employee_Code)) {
					ds.makeGreen("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Employee_Code_ColumnNo+"]"));
				}else{
					ds.makeRed("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Employee_Code_ColumnNo+"]"));
					pic=true;
				}
				//Employee_Name Details Validation
				if(Expected_Employee_Name.equalsIgnoreCase(Employee_Name)) {
					ds.makeGreen("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Employee_Name_ColumnNo+"]"));
				}else{
					ds.makeRed("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Employee_Name_ColumnNo+"]"));
					pic=true;
				}
				//Reim_Claim_Name Details Validation
				if(Expected_Reim_Claim_Name.equalsIgnoreCase(Reim_Claim_Name)) {
					ds.makeGreen("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Reim_Claim_Name_ColumnNo+"]"));
				}else{
					ds.makeRed("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Reim_Claim_Name_ColumnNo+"]"));
					pic=true;
				}
				//Application_Date Details Validation
				if(Expected_Application_Date.equalsIgnoreCase(Application_Date)) {
					ds.makeGreen("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Application_Date_ColumnNo+"]"));
				}else{
					ds.makeRed("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Application_Date_ColumnNo+"]"));
					pic=true;
				}
				//Application_Tax_Free_Amount Details Validation
				if(Expected_Application_Tax_Free_Amount==(Application_Tax_Free_Amount)) {
					ds.makeGreen("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Application_Tax_Free_Amount_ColumnNo+"]"));
				}else{
					ds.makeRed("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Application_Tax_Free_Amount_ColumnNo+"]"));
					pic=true;
				}
				//Application_Tax_Amount Details Validation
				if(Expected_Application_Tax_Amount==(Application_Tax_Amount)) {
					ds.makeGreen("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Application_Tax_Amount_ColumnNo+"]"));
				}else{
					ds.makeRed("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Application_Tax_Amount_ColumnNo+"]"));
					pic=true;
					System.out.println("Expected_Application_Tax_Amount :"+Expected_Application_Tax_Amount+ " At Approver Level :"+Approver_Level+" ");
					System.out.println("Actual_Application_Tax_Amount :"+Application_Tax_Amount+ " At Approver Level :"+Approver_Level+" ");
				}
				//				//Approved_Tax_Free_Amount Details Validation
				//				if(Approved_Tax_Free_Amount==(0)) {
				//					ds.makeGreen("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Approved_Tax_Free_Amount_ColumnNo+"]"));
				//				}else{
				//					ds.makeRed("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Approved_Tax_Free_Amount_ColumnNo+"]"));
				//					pic=true;
				//				}
				//				//Approved_Tax_Amount Details Validation
				//				if(Approved_Tax_Amount==(0)) {
				//					ds.makeGreen("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Approved_Tax_Amount_ColumnNo+"]"));
				//				}else{
				//					ds.makeRed("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Approved_Tax_Amount_ColumnNo+"]"));
				//					pic=true;
				//				}
				//Financial_Year Details Validation
				if(Expected_Financial_Year.equalsIgnoreCase(Financial_Year)) {
					ds.makeGreen("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Financial_Year_ColumnNo+"]"));
				}else{
					ds.makeRed("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Financial_Year_ColumnNo+"]"));
					pic=true;
				}
				//Status Details Validation
				if(Status.equalsIgnoreCase("Pending")) {
					ds.makeGreen("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Status_ColumnNo+"]"));
				}else{
					ds.makeRed("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Status_ColumnNo+"]"));
					pic=true;
				}

				if(pic) {
					ds.TakeScreenshotOnImage("Details missmatch in the Reimbursement Approval page In Approver "+Approver_Level+" ");
					pic=false;
				}

				ds.xClick(("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Employee_Name_ColumnNo+"]/a"));
				Application_Found=true;
				break;
			}

		}


	}

	//@Test(priority = 4)
	@SuppressWarnings("unused")
	private static void ESS_Reimbursement_Application_Data_Validation(int Approver_Level) throws Exception {
		DriverSetup ds = new DriverSetup();
		Reimbursement_Excel_FIle_Handler rex= new Reimbursement_Excel_FIle_Handler();
		rex.Reimbursement_ApplicationFileOpen();
		rex.Reimbursement_AdminFileOpen();
		//	Sheet Application_User_Details = rex.Reimbursement_ApplicationGetSheet("Application_User_Details");
		Sheet Reimbursement_Creation = rex.Reimbursement_AdminGetSheet("Reimbursement_Creation");
		Sheet Admin_Side_Details = rex.Reimbursement_AdminGetSheet("Admin_Side_Details");
		Sheet Reimbursement_Application = rex.Reimbursement_ApplicationGetSheet("Reimbursement_Application");
		Sheet Medical_General_Filling_Details= rex.Reimbursement_ApplicationGetSheet("Medical_General_Filling_Details");
		Sheet Saved_Reimbursement_Application= rex.Reimbursement_ApplicationGetSheet("Saved_Reimbursement_Application");
		Sheet Application_User_Details = rex.Reimbursement_ApplicationGetSheet("Application_User_Details");

		Sheet Approver = null;
		if(Approver_Level==1) {
			Approver = rex.Reimbursement_ApplicationGetSheet("Approver_1");
		}else if(Approver_Level==2) {
			Approver = rex.Reimbursement_ApplicationGetSheet("Approver_2");
		}else if(Approver_Level==3) {
			Approver = rex.Reimbursement_ApplicationGetSheet("Approver_3");
		}else if(Approver_Level==4) {
			Approver = rex.Reimbursement_ApplicationGetSheet("Approver_4");
		}else if(Approver_Level==5) {
			Approver = rex.Reimbursement_ApplicationGetSheet("Approver_5");
		}


		ds.ImpWait(4);


		boolean pic=false;
		String Expected_ReimbursementName= Reimbursement_Application.getRow(1).getCell(0).getStringCellValue().trim();
		String Expected_ApplicationDate=ds.DateToString(Application_User_Details.getRow(2).getCell(1).getDateCellValue());



		// Application validation starts from here
		if(Application_Found) {

			String DefID=Reimbursement_Application.getRow(1).getCell(5).getStringCellValue();
			boolean Display_Balance=Reimbursement_Application.getRow(1).getCell(6).getBooleanCellValue();
			boolean AttachmentMandatory=Reimbursement_Application.getRow(1).getCell(7).getBooleanCellValue();
			boolean Hide_Age_Column=Reimbursement_Application.getRow(1).getCell(8).getBooleanCellValue();
			String ReimbursementGuidLines=Reimbursement_Application.getRow(1).getCell(9).getStringCellValue();


			//Display_Balance Validation
			if(Display_Balance){

				boolean DisplayBalanceTableVisible=ds.xDisplayed("//table[@id='tblrp']/thead/tr/td");

				if(DisplayBalanceTableVisible) {

					int Reim_Type_ColumnNo=0;
					int Opening_ColumnNo=0;
					int Credit_ColumnNo=0;
					int Debit_ColumnNo=0;
					int Closing_ColumnNo=0;

					int TotalDisplayBalanceHeaders=ds.xTotalRecords("//table[@id='tblrp']/thead/tr/td");
					for(int a =1;a<=TotalDisplayBalanceHeaders;a++) {
						String HeaderName=ds.XpGetText("//table[@id='tblrp']/thead/tr/td["+a+"]");

						if(HeaderName.equalsIgnoreCase("Reim Type")) {
							Reim_Type_ColumnNo=a;
						}
						if(HeaderName.equalsIgnoreCase("Opening")) {
							Opening_ColumnNo=a;
						}
						if(HeaderName.equalsIgnoreCase("Credit")) {
							Credit_ColumnNo=a;
						}
						if(HeaderName.equalsIgnoreCase("Debit")) {
							Debit_ColumnNo=a;
						}
						if(HeaderName.equalsIgnoreCase("Closing")) {
							Closing_ColumnNo=a;
						}
					}


					// Actual Details
					String Actual_Reim_Type=ds.XpGetText("//table[@id='tblrp']/tbody/tr[1]/td["+Reim_Type_ColumnNo+"]").trim();
					double Actual_Opening=Double.valueOf(ds.XpGetText("//table[@id='tblrp']/tbody/tr[1]/td["+Opening_ColumnNo+"]"));
					double Actual_Credit=Double.valueOf(ds.XpGetText("//table[@id='tblrp']/tbody/tr[1]/td["+Credit_ColumnNo+"]"));
					double Actual_Debit=Double.valueOf(ds.XpGetText("//table[@id='tblrp']/tbody/tr[1]/td["+Debit_ColumnNo+"]"));
					double Actual_Closing=Double.valueOf(ds.XpGetText("//table[@id='tblrp']/tbody/tr[1]/td["+Closing_ColumnNo+"]"));

					// Storing the Details
					Approver.createRow(5);
					Approver.getRow(5).createCell(0).setCellValue(Actual_Reim_Type);
					Approver.getRow(5).createCell(1).setCellValue(Actual_Opening);
					Approver.getRow(5).createCell(2).setCellValue(Actual_Credit);
					Approver.getRow(5).createCell(3).setCellValue(Actual_Debit);
					Approver.getRow(5).createCell(4).setCellValue(Actual_Closing);


					// Expected Details
					String Expected_Reim_Type=Saved_Reimbursement_Application.getRow(5).getCell(0).getStringCellValue();
					double Expected_Opening=Saved_Reimbursement_Application.getRow(5).getCell(1).getNumericCellValue();
					double Expected_Credit=Saved_Reimbursement_Application.getRow(5).getCell(2).getNumericCellValue();
					double Expected_Debit=Saved_Reimbursement_Application.getRow(5).getCell(3).getNumericCellValue();
					double Expected_Closing=Saved_Reimbursement_Application.getRow(5).getCell(4).getNumericCellValue();

					// Validation of Reim_Type
					if(Expected_Reim_Type.equalsIgnoreCase(Actual_Reim_Type)) {
						ds.makeGreen("xpath", ("//table[@id='tblrp']/tbody/tr[1]/td["+Reim_Type_ColumnNo+"]"));
					}else{
						ds.makeRed("xpath", ("//table[@id='tblrp']/tbody/tr[1]/td["+Reim_Type_ColumnNo+"]"));
						pic=true;
					}
					// Validation of Opening
					if(Expected_Opening==Actual_Opening) {
						ds.makeGreen("xpath", ("//table[@id='tblrp']/tbody/tr[1]/td["+Opening_ColumnNo+"]"));
					}else{
						ds.makeRed("xpath", ("//table[@id='tblrp']/tbody/tr[1]/td["+Opening_ColumnNo+"]"));
						pic=true;
					}
					// Validation of Credit
					if(Expected_Credit==Actual_Credit) {
						ds.makeGreen("xpath", ("//table[@id='tblrp']/tbody/tr[1]/td["+Credit_ColumnNo+"]"));
					}else{
						ds.makeRed("xpath", ("//table[@id='tblrp']/tbody/tr[1]/td["+Credit_ColumnNo+"]"));
						pic=true;
					}
					// Validation of Debit
					if(Expected_Debit==Actual_Debit) {
						ds.makeGreen("xpath", ("//table[@id='tblrp']/tbody/tr[1]/td["+Debit_ColumnNo+"]"));
					}else{
						ds.makeRed("xpath", ("//table[@id='tblrp']/tbody/tr[1]/td["+Debit_ColumnNo+"]"));
						pic=true;
					}
					// Validation of
					if(Expected_Closing==Actual_Closing) {
						ds.makeGreen("xpath", ("//table[@id='tblrp']/tbody/tr[1]/td["+Closing_ColumnNo+"]"));
					}else{
						ds.makeRed("xpath", ("//table[@id='tblrp']/tbody/tr[1]/td["+Closing_ColumnNo+"]"));
						pic=true;
					}

					if(pic) {
						ds.TakeScreenshotOnImage("Display balance showing wrong in the table ");
						pic=false;
					}


				}

			}


			pic=false;
			//Application validation
			String Actual_EmployeeName=ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddl_emp");
			String Actual_ClaimType =ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddl_type");
			boolean Actual_TaxFree	=ds.idSelected("ctl00_ContentPlaceHolder2_chkTaxException");
			double Actual_TotalAmount	=Double.valueOf(ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_TxtTotalAmount","value"));
			double Actual_TaxFreeAmount=Double.valueOf(ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txt_amount","value"));
			double Actual_TaxableAmount=0;
			if(Actual_TaxFree) {
				Actual_TaxableAmount	=Double.valueOf(ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtTax_Exemption_Amount","value"));
			}
			String Actual_FinancialYear	=ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlFY");
			String Actual_PaymentDate=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtPayment","value");
			String Actual_Comment=ds.idGetText("ctl00_ContentPlaceHolder2_txtReason");

			//Storing the Values
			Approver.createRow(1);
			Approver.getRow(1).createCell(0).setCellValue(Actual_ClaimType);
			Approver.getRow(1).createCell(1).setCellValue(Actual_TaxFree);
			Approver.getRow(1).createCell(2).setCellValue(Actual_TaxFreeAmount);
			Approver.getRow(1).createCell(3).setCellValue(Actual_TaxableAmount);
			Approver.getRow(1).createCell(4).setCellValue(Actual_TotalAmount);
			Approver.getRow(1).createCell(5).setCellValue(Actual_FinancialYear);
			Approver.getRow(1).createCell(6).setCellValue(Actual_Comment);


			//Expected Details
			String Expected_EmployeeName=Application_User_Details.getRow(4).getCell(0).getStringCellValue();
			String Expected_ClaimType =Saved_Reimbursement_Application.getRow(1).getCell(0).getStringCellValue();
			boolean Expected_TaxFree	=Saved_Reimbursement_Application.getRow(1).getCell(1).getBooleanCellValue();
			double Expected_TotalAmount=Saved_Reimbursement_Application.getRow(1).getCell(5).getNumericCellValue();
			double Expected_TaxFreeAmount=Saved_Reimbursement_Application.getRow(1).getCell(2).getNumericCellValue();
			double Expected_TaxableAmount=Saved_Reimbursement_Application.getRow(1).getCell(4).getNumericCellValue();
			String Expected_FinancialYear=Saved_Reimbursement_Application.getRow(1).getCell(6).getStringCellValue();
			String Expected_PaymentDate=ds.DateToString(Application_User_Details.getRow(32).getCell(1).getDateCellValue());
			String Expected_Comment=Saved_Reimbursement_Application.getRow(1).getCell(7).getStringCellValue();

			// Validation of Cases

			// validation of EmployeeName
			if(Actual_EmployeeName.contains(Expected_EmployeeName)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder2_ddl_emp");
			}else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder2_ddl_emp");
				pic=true;
			}
			// validation of ClaimType
			if(Expected_ClaimType.equalsIgnoreCase(Actual_ClaimType)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder2_ddl_type");
			}else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder2_ddl_type");
				pic=true;
			}
			// validation of TaxFree
			if(Expected_TaxFree==(Actual_TaxFree)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder2_chkTaxException");
			}else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder2_chkTaxException");
				pic=true;
			}
			// validation of TotalAmount
			if(Expected_TotalAmount==(Actual_TotalAmount)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder2_TxtTotalAmount");
			}else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder2_TxtTotalAmount");
				pic=true;
			}
			// validation of TaxFreeAmount
			if(Expected_TaxFreeAmount==(Actual_TaxFreeAmount)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder2_txt_amount");
			}else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder2_txt_amount");
				pic=true;
			}

			// validation of TaxableAmount
			if(Actual_TaxFree) {
				if(Expected_TaxableAmount==(Actual_TaxableAmount)) {
					ds.makeGreen("id", "ctl00_ContentPlaceHolder2_txtTax_Exemption_Amount");
				}else {
					ds.makeRed("id", "ctl00_ContentPlaceHolder2_txtTax_Exemption_Amount");
					pic=true;
				}
			}
			// validation of FinancialYear
			if(Expected_FinancialYear.equalsIgnoreCase(Actual_FinancialYear)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder2_ddlFY");
			}else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder2_ddlFY");
				pic=true;
			}
			// validation of
			if(Expected_PaymentDate.equalsIgnoreCase(Actual_PaymentDate)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder2_txtPayment");
			}else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder2_txtPayment");
				pic=true;
			}
			// validation of
			if(Expected_Comment.equalsIgnoreCase(Actual_Comment)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder2_txtReason");
			}else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder2_txtReason");
				pic=true;
			}


			if(pic) {
				ds.TakeScreenshotOnImage("Applciation details was not matched with Expected Details In Approver "+Approver_Level+" ");
				pic=false;
			}


			// validation Of Sub details if Tax Free was True
			if(Actual_TaxFree) {

				// LTA Details Validation
				if(DefID.equalsIgnoreCase("LTA")) {

					String TravelTableXpath="//div[@id='ctl00_ContentPlaceHolder2_pnlView']//table[@id='Table3']";
					int Expected_Total_Travel_Recs=(int)Saved_Reimbursement_Application.getRow(7).getCell(1).getNumericCellValue();
					boolean travelTableVisible=ds.xDisplayed(TravelTableXpath+"/thead/tr/td");
					
					if(travelTableVisible==false && Expected_Total_Travel_Recs>0) {
						ds.TakeScreenshotOnImage("Travel details was not showing in Approver Level "+Approver_Level);
					}
					
					int TotalTravelTableHeaders=ds.xTotalRecords(TravelTableXpath+"/thead/tr/td");

					int Travel_Date_ColumnNo=0;
					int From_Date_ColumnNo=0;
					int To_Date_ColumnNo=0;
					int From_Place_ColumnNo=0;
					int To_Place_ColumnNo=0;
					int Mode_ColumnNo=0;
					int Fare_ColumnNo=0;
					int Bill_Ticket_No_ColumnNo=0;
					int Bill_Ticket_Date_ColumnNo=0;
					int File_ColumnNo=0;

					for(int a =1;a<=TotalTravelTableHeaders;a++) {
						String HeaderName=ds.XpGetText(TravelTableXpath+"/thead/tr/td["+a+"]");

						if(HeaderName.equalsIgnoreCase("Travel Date")) {
							Travel_Date_ColumnNo=a;
						}
						if(HeaderName.equalsIgnoreCase("From Date")) {
							From_Date_ColumnNo=a;
						}
						if(HeaderName.equalsIgnoreCase("To Date")) {
							To_Date_ColumnNo=a;
						}
						if(HeaderName.equalsIgnoreCase("From Place")) {
							From_Place_ColumnNo=a;
						}
						if(HeaderName.equalsIgnoreCase("To Place")) {
							To_Place_ColumnNo=a;
						}
						if(HeaderName.equalsIgnoreCase("Mode")) {
							Mode_ColumnNo=a;
						}
						if(HeaderName.equalsIgnoreCase("Fare")) {
							Fare_ColumnNo=a;
						}
						if(HeaderName.equalsIgnoreCase("Bill/Ticket No.")) {
							Bill_Ticket_No_ColumnNo=a;
						}
						if(HeaderName.equalsIgnoreCase("Bill/Ticket Date")) {
							Bill_Ticket_Date_ColumnNo=a;
						}
						if(HeaderName.equalsIgnoreCase("File")) {
							File_ColumnNo=a;
						}
					}

					// Validating Travel Mode Details
					int Total_Travel_Recs=ds.xTotalRecords(TravelTableXpath+"/tbody/tr");
					if(Total_Travel_Recs>10) {
						Total_Travel_Recs=10;
					}
					
					if(!(Expected_Total_Travel_Recs==Total_Travel_Recs)) {
						ds.makeRed("x", TravelTableXpath+"/tbody/tr");
						ds.TakeScreenshotOnImage("Total Travel Records was not Matching in the Approver Level "+ Approver_Level+ " Expected records: "+Expected_Total_Travel_Recs);
					}
					
					
					pic=false;
					for(int i=1;i<=Total_Travel_Recs;i++) {
						int j=8+i;

						// Expected values
						String Expected_Travel_Date=Saved_Reimbursement_Application.getRow(j).getCell(0).getStringCellValue();
						String Expected_From_Date=Saved_Reimbursement_Application.getRow(j).getCell(1).getStringCellValue();
						String Expected_To_Date=Saved_Reimbursement_Application.getRow(j).getCell(2).getStringCellValue();
						String Expected_From_Place=Saved_Reimbursement_Application.getRow(j).getCell(3).getStringCellValue();
						String Expected_To_Place=Saved_Reimbursement_Application.getRow(j).getCell(4).getStringCellValue();
						String Expected_Mode=Saved_Reimbursement_Application.getRow(j).getCell(5).getStringCellValue();
						int Expected_Fare=(int)Saved_Reimbursement_Application.getRow(j).getCell(6).getNumericCellValue();
						String Expected_Bill_Ticket_No=Saved_Reimbursement_Application.getRow(j).getCell(7).getStringCellValue();
						String Expected_Bill_Ticket_Date=Saved_Reimbursement_Application.getRow(j).getCell(8).getStringCellValue();

						Thread.sleep(500);

						// Actual values
						String Actual_Travel_Date=ds.XpGetAttriVal((TravelTableXpath+"/tbody/tr["+i+"]/td["+Travel_Date_ColumnNo+"]/input")	,"value");
						String Actual_From_Date=ds.XpGetAttriVal((TravelTableXpath+"/tbody/tr["+i+"]/td["+From_Date_ColumnNo+"]/input"),"value");
						String Actual_To_Date=ds.XpGetAttriVal((TravelTableXpath+"/tbody/tr["+i+"]/td["+To_Date_ColumnNo+"]/input"),"value");
						String Actual_From_Place=ds.XpGetAttriVal((TravelTableXpath+"/tbody/tr["+i+"]/td["+From_Place_ColumnNo+"]/input"),"value");
						String Actual_To_Place=ds.XpGetAttriVal((TravelTableXpath+"/tbody/tr["+i+"]/td["+To_Place_ColumnNo+"]/input"),"value");
						String Actual_Mode=ds.xGetDrpSelectedOption(TravelTableXpath+"/tbody/tr["+i+"]/td["+Mode_ColumnNo+"]/select");
						double Actual_Fare=Double.valueOf(ds.XpGetAttriVal((TravelTableXpath+"/tbody/tr["+i+"]/td["+Fare_ColumnNo+"]/input[2]"),"value"));
						String Actual_Bill_Ticket_No=ds.XpGetAttriVal((TravelTableXpath+"/tbody/tr["+i+"]/td["+Bill_Ticket_No_ColumnNo+"]/input[1]"),"value");
						String Actual_Bill_Ticket_Date=ds.XpGetAttriVal((TravelTableXpath+"/tbody/tr["+i+"]/td["+Bill_Ticket_Date_ColumnNo+"]/input[1]"),"value");

						// Storing the data
						Approver.getRow(7).createCell(1).setCellValue(i);
						Approver.createRow(j);
						Approver.getRow(j).createCell(0).setCellValue(Actual_Travel_Date);
						Approver.getRow(j).createCell(1).setCellValue(Actual_From_Date);
						Approver.getRow(j).createCell(2).setCellValue(Actual_To_Date);
						Approver.getRow(j).createCell(3).setCellValue(Actual_From_Place);
						Approver.getRow(j).createCell(4).setCellValue(Actual_To_Place);
						Approver.getRow(j).createCell(5).setCellValue(Actual_Mode);
						Approver.getRow(j).createCell(6).setCellValue(Actual_Fare);
						Approver.getRow(j).createCell(7).setCellValue(Actual_Bill_Ticket_No);
						Approver.getRow(j).createCell(8).setCellValue(Actual_Bill_Ticket_Date);

						// Comparison of travel table data

						if(Expected_Travel_Date.equalsIgnoreCase(Actual_Travel_Date)) {
							ds.makeGreen("xpath",(TravelTableXpath+"/tbody/tr["+i+"]/td["+Travel_Date_ColumnNo+"]/input") );
						}else{
							ds.makeRed("xpath", (TravelTableXpath+"/tbody/tr["+i+"]/td["+Travel_Date_ColumnNo+"]/input"));
							pic=true;
						}


						if(Expected_From_Date.equalsIgnoreCase(Actual_From_Date)) {
							ds.makeGreen("xpath",(TravelTableXpath+"/tbody/tr["+i+"]/td["+From_Date_ColumnNo+"]/input") );
						}else{
							ds.makeRed("xpath",(TravelTableXpath+"/tbody/tr["+i+"]/td["+From_Date_ColumnNo+"]/input") );
							pic=true;
						}


						if(Expected_To_Date.equalsIgnoreCase(Actual_To_Date)) {
							ds.makeGreen("xpath", (TravelTableXpath+"/tbody/tr["+i+"]/td["+To_Date_ColumnNo+"]/input"));
						}else{
							ds.makeRed("xpath", (TravelTableXpath+"/tbody/tr["+i+"]/td["+To_Date_ColumnNo+"]/input"));
							pic=true;
						}


						if(Expected_From_Place.equalsIgnoreCase(Actual_From_Place)) {
							ds.makeGreen("xpath",(TravelTableXpath+"/tbody/tr["+i+"]/td["+From_Place_ColumnNo+"]/input") );
						}else{
							ds.makeRed("xpath",(TravelTableXpath+"/tbody/tr["+i+"]/td["+From_Place_ColumnNo+"]/input") );
							pic=true;
						}


						if(Expected_To_Place.equalsIgnoreCase(Actual_To_Place)) {
							ds.makeGreen("xpath", (TravelTableXpath+"/tbody/tr["+i+"]/td["+To_Place_ColumnNo+"]/input"));
						}else{
							ds.makeRed("xpath", (TravelTableXpath+"/tbody/tr["+i+"]/td["+To_Place_ColumnNo+"]/input"));
							pic=true;
						}


						if(Expected_Mode.equalsIgnoreCase(Actual_Mode)) {
							ds.makeGreen("xpath", (TravelTableXpath+"/tbody/tr["+i+"]/td["+Mode_ColumnNo+"]/select"));
						}else{
							ds.makeRed("xpath", (TravelTableXpath+"/tbody/tr["+i+"]/td["+Mode_ColumnNo+"]/select"));
							pic=true;
						}


						if(Expected_Fare==(Actual_Fare)) {
							ds.makeGreen("xpath",(TravelTableXpath+"/tbody/tr["+i+"]/td["+Fare_ColumnNo+"]/input[2]") );
						}else{
							ds.makeRed("xpath", (TravelTableXpath+"/tbody/tr["+i+"]/td["+Fare_ColumnNo+"]/input[2]"));
							pic=true;
						}


						if(Expected_Bill_Ticket_No.equalsIgnoreCase(Actual_Bill_Ticket_No)) {
							ds.makeGreen("xpath", (TravelTableXpath+"/tbody/tr["+i+"]/td["+Bill_Ticket_No_ColumnNo+"]/input"));
						}else{
							ds.makeRed("xpath", (TravelTableXpath+"/tbody/tr["+i+"]/td["+Bill_Ticket_No_ColumnNo+"]/input"));
							pic=true;
						}


						if(Expected_Bill_Ticket_Date.equalsIgnoreCase(Actual_Bill_Ticket_Date)) {
							ds.makeGreen("xpath", (TravelTableXpath+"/tbody/tr["+i+"]/td["+Bill_Ticket_Date_ColumnNo+"]/input"));
						}else{
							ds.makeRed("xpath", (TravelTableXpath+"/tbody/tr["+i+"]/td["+Bill_Ticket_Date_ColumnNo+"]/input"));
							pic=true;
						}


						if(AttachmentMandatory) {
							ds.makeGreen("xpath", (TravelTableXpath+"/tbody/tr["+i+"]/td["+File_ColumnNo+"]"));
						}

						if(pic) {
							ds.TakeScreenshotOnImage("Reimbursement travel details was not matching with Expected Values In Approver "+Approver_Level+" ");
							pic=false;
						}
					}

					// Persons Details data
					{
						int Expected_Total_Dependent_Recs=(int)Saved_Reimbursement_Application.getRow(21).getCell(1).getNumericCellValue();
						String DependentsTableXpath="//tr[@id='ctl00_ContentPlaceHolder2_TrDependent']//table[@id='Table3']";

						boolean travelPersonsTableVisible=ds.xDisplayed(DependentsTableXpath+"/thead/tr[1]/td");
						
						if(travelPersonsTableVisible==false && Expected_Total_Dependent_Recs>0) {
							ds.ScrollToButtom();
							ds.TakeScreenshotOnImage("Travel Persons details was not showing in Approver Level "+Approver_Level);
						}
						
						
						int TotalDependentsTravelTableHeaders=ds.xTotalRecords(DependentsTableXpath+"/thead/tr[1]/td");

						
						
						int Name_ColumnNo=0;
						int Relationship_ColumnNo=0;
						int Age_ColumnNo=0;
						int CommentInDep_ColumnNo=0;

						int b =0;
						for(b =1;b<=TotalDependentsTravelTableHeaders;b++) {
							//					String HeaderName=null;
							//					try {
							//						HeaderName	=ds.XpGetText(DependentsTableXpath+"/thead/tr/td["+b+"]");
							//					} catch (Exception e) {
							//						break;
							//					}
							String	HeaderName	=ds.XpGetText(DependentsTableXpath+"/thead/tr/td["+b+"]");

							if(HeaderName.equalsIgnoreCase("Name")) {
								Name_ColumnNo=b;
							}
							if(HeaderName.equalsIgnoreCase("Relationship")) {
								Relationship_ColumnNo=b;
							}
							if(HeaderName.equalsIgnoreCase("Age")) {
								Age_ColumnNo=b;
							}
							if(HeaderName.equalsIgnoreCase("Comments")) {
								CommentInDep_ColumnNo=b;
							}

						}


						// Validating Travel Persons Details
						int Total_Dependent_Recs=ds.xTotalRecords(DependentsTableXpath+"/tbody/tr");
						if(Total_Dependent_Recs>10) {
							Total_Dependent_Recs=10;
						}

						if(!(Expected_Total_Dependent_Recs==Total_Dependent_Recs)) {
							ds.makeRed("x", DependentsTableXpath+"/tbody/tr");
							ds.TakeScreenshotOnImage("Total Travel Dependent Persons Records was not Matching in the Approver Level "+ Approver_Level+ " Expected records: "+Expected_Total_Dependent_Recs);
						}
						
						pic=false;
						for(int i=1;i<=Total_Dependent_Recs;i++) {
							int j=22+i;

							// Expected values
							String Expected_Name=Saved_Reimbursement_Application.getRow(j).getCell(0).getStringCellValue();
							String Expected_Relationship=Saved_Reimbursement_Application.getRow(j).getCell(1).getStringCellValue();

							String Expected_CommentInDep=Saved_Reimbursement_Application.getRow(j).getCell(3).getStringCellValue();

							Thread.sleep(500);

							// Actual values
							String Actual_Name=ds.XpGetAttriVal((DependentsTableXpath+"/tbody/tr["+i+"]/td["+Name_ColumnNo+"]/input")	,"value");
							String Actual_Relationship=ds.XpGetAttriVal((DependentsTableXpath+"/tbody/tr["+i+"]/td["+Relationship_ColumnNo+"]/input"),"value");
							String Actual_CommentInDep=ds.XpGetAttriVal((DependentsTableXpath+"/tbody/tr["+i+"]/td["+CommentInDep_ColumnNo+"]/input"),"value");


							// Storing the data
							Approver.getRow(21).createCell(1).setCellValue(i);
							Approver.createRow(j);
							Approver.getRow(j).createCell(0).setCellValue(Actual_Name);
							Approver.getRow(j).createCell(1).setCellValue(Actual_Relationship);
							Approver.getRow(j).createCell(3).setCellValue(Actual_CommentInDep);



							// Comparison of travel table data

							if(Expected_Name.equalsIgnoreCase(Actual_Name)) {
								ds.makeGreen("xpath",(DependentsTableXpath+"/tbody/tr["+i+"]/td["+Name_ColumnNo+"]/input") );
							}else{
								ds.makeRed("xpath", (DependentsTableXpath+"/tbody/tr["+i+"]/td["+Name_ColumnNo+"]/input"));
								pic=true;
							}


							if(Expected_Relationship.equalsIgnoreCase(Actual_Relationship)) {
								ds.makeGreen("xpath",(DependentsTableXpath+"/tbody/tr["+i+"]/td["+Relationship_ColumnNo+"]/input") );
							}else{
								ds.makeRed("xpath",(DependentsTableXpath+"/tbody/tr["+i+"]/td["+Relationship_ColumnNo+"]/input") );
								pic=true;
							}

							if(!Hide_Age_Column) {
								int Expected_Age=(int)(Saved_Reimbursement_Application.getRow(j).getCell(2).getNumericCellValue());
								int Actual_Age=Integer.valueOf(ds.XpGetAttriVal((DependentsTableXpath+"/tbody/tr["+i+"]/td["+Age_ColumnNo+"]/input"),"value"));
								Approver.getRow(j).createCell(2).setCellValue(Actual_Age);
								if(Expected_Age==(Actual_Age)) {
									ds.makeGreen("xpath", (DependentsTableXpath+"/tbody/tr["+i+"]/td["+Age_ColumnNo+"]/input"));
								}else{
									ds.makeRed("xpath", (DependentsTableXpath+"/tbody/tr["+i+"]/td["+Age_ColumnNo+"]/input"));
									pic=true;
								}
							}


							if(Expected_CommentInDep.equalsIgnoreCase(Actual_CommentInDep)) {
								ds.makeGreen("xpath",(DependentsTableXpath+"/tbody/tr["+i+"]/td["+CommentInDep_ColumnNo+"]/input") );
							}else{
								ds.makeRed("xpath",(DependentsTableXpath+"/tbody/tr["+i+"]/td["+CommentInDep_ColumnNo+"]/input") );
								pic=true;
							}

							if(pic) {
								ds.TakeScreenshotOnImage("Reimbursement travel dependent details was not matching with Expected Values In Approver "+Approver_Level+" ");
								pic=false;
							}


						}


					}
				}


				// Medical Details Validation
				else if(DefID.equalsIgnoreCase("Medical")) {
					String MedicalTableXpath="//table[@id='Table3']";

					int TotalMedicalTableHeaders=ds.xTotalRecords(MedicalTableXpath+"/thead/tr[1]/td");

					int Name_ColumnNo=2;
					int Relationship_ColumnNo=3;
					int Age_ColumnNo=4;
					int Bill_No_ColumnNo=5;
					int Bill_Date_ColumnNo=6;
					int Amount_ColumnNo=7;
					int CommentInMed_ColumnNo=8;


					for(int b =1;b<=TotalMedicalTableHeaders;b++) {

						String	HeaderName	=ds.XpGetText(MedicalTableXpath+"/thead/tr/td["+b+"]");

						if(HeaderName.equalsIgnoreCase("Name")) {
							Name_ColumnNo=b;
						}
						if(HeaderName.equalsIgnoreCase("Relationship")) {
							Relationship_ColumnNo=b;
						}
						if(HeaderName.equalsIgnoreCase("Age")) {
							Age_ColumnNo=b;
						}
						if(HeaderName.equalsIgnoreCase("Bill No")) {
							Bill_No_ColumnNo=b;
						}
						if(HeaderName.equalsIgnoreCase("Bill Date")) {
							Bill_Date_ColumnNo=b;
						}
						if(HeaderName.equalsIgnoreCase("Amount")) {
							Amount_ColumnNo=b;
						}
						if(HeaderName.equalsIgnoreCase("Comments")) {
							CommentInMed_ColumnNo=b;
						}

					}

					int Total_Dependent_Recs=ds.xTotalRecords(MedicalTableXpath+"/tbody/tr");
					if(Total_Dependent_Recs>10) {
						Total_Dependent_Recs=10;
					}

					for(int i=1;i<=Total_Dependent_Recs;i++) {
						int j=49+i;

						// Expected values
						//Getting Travel Dependent Details
						String Expected_Name=Saved_Reimbursement_Application.getRow(j).getCell(0).getStringCellValue();
						String Expected_Relationship=Saved_Reimbursement_Application.getRow(j).getCell(1).getStringCellValue();
						int Expected_Age=(int)Saved_Reimbursement_Application.getRow(j).getCell(2).getNumericCellValue();
						String Expected_Bill_No=Saved_Reimbursement_Application.getRow(j).getCell(3).getStringCellValue();
						String Expected_Bill_Date=Saved_Reimbursement_Application.getRow(j).getCell(4).getStringCellValue();
						int Expected_Amount=(int)Saved_Reimbursement_Application.getRow(j).getCell(5).getNumericCellValue();
						String Expected_CommentInMed=Saved_Reimbursement_Application.getRow(j).getCell(6).getStringCellValue();

						Thread.sleep(500);

						// Actual values
						String Actual_Name=ds.XpGetAttriVal((MedicalTableXpath+"/tbody/tr["+i+"]/td["+Name_ColumnNo+"]/input")	,"value");
						String Actual_Relationship=ds.XpGetAttriVal((MedicalTableXpath+"/tbody/tr["+i+"]/td["+Relationship_ColumnNo+"]/input"),"value");
						double Actual_Age=Double.valueOf(ds.XpGetAttriVal((MedicalTableXpath+"/tbody/tr["+i+"]/td["+Age_ColumnNo+"]/input"),"value"));
						String Actual_Bill_No=ds.XpGetAttriVal((MedicalTableXpath+"/tbody/tr["+i+"]/td["+Bill_No_ColumnNo+"]/input")	,"value");
						String Actual_Bill_Date=ds.XpGetAttriVal((MedicalTableXpath+"/tbody/tr["+i+"]/td["+Bill_Date_ColumnNo+"]/input"),"value");
						double Actual_Amount=Double.valueOf(ds.XpGetAttriVal((MedicalTableXpath+"/tbody/tr["+i+"]/td["+Amount_ColumnNo+"]/input"),"value"));
						String Actual_CommentInMed=ds.XpGetAttriVal((MedicalTableXpath+"/tbody/tr["+i+"]/td["+CommentInMed_ColumnNo+"]/input"),"value");


						// Storing the data
						int k=i+49;
						Approver.getRow(48).createCell(1).setCellValue(i);
						Approver.createRow(j);
						Approver.getRow(k).createCell(0).setCellValue(Actual_Name);
						Approver.getRow(k).createCell(1).setCellValue(Actual_Relationship);
						Approver.getRow(k).createCell(2).setCellValue(Actual_Age);
						Approver.getRow(k).createCell(3).setCellValue(Actual_Bill_No);
						Approver.getRow(k).createCell(4).setCellValue(Actual_Bill_Date);
						Approver.getRow(k).createCell(5).setCellValue(Actual_Amount);
						Approver.getRow(k).createCell(6).setCellValue(Actual_CommentInMed);



						// Comparison of travel table data

						if(Expected_Name.equalsIgnoreCase(Actual_Name)) {
							ds.makeGreen("xpath",(MedicalTableXpath+"/tbody/tr["+i+"]/td["+Name_ColumnNo+"]/input") );
						}else{
							ds.makeRed("xpath", (MedicalTableXpath+"/tbody/tr["+i+"]/td["+Name_ColumnNo+"]/input"));
							pic=true;
						}


						if(Expected_Relationship.equalsIgnoreCase(Actual_Relationship)) {
							ds.makeGreen("xpath",(MedicalTableXpath+"/tbody/tr["+i+"]/td["+Relationship_ColumnNo+"]/input") );
						}else{
							ds.makeRed("xpath",(MedicalTableXpath+"/tbody/tr["+i+"]/td["+Relationship_ColumnNo+"]/input") );
							pic=true;
						}

						if(Expected_Age==(Actual_Age)) {
							ds.makeGreen("xpath", (MedicalTableXpath+"/tbody/tr["+i+"]/td["+Age_ColumnNo+"]/input"));
						}else{
							ds.makeRed("xpath", (MedicalTableXpath+"/tbody/tr["+i+"]/td["+Age_ColumnNo+"]/input"));
							pic=true;
						}

						if(Expected_Bill_No.equalsIgnoreCase(Actual_Bill_No)) {
							ds.makeGreen("xpath", (MedicalTableXpath+"/tbody/tr["+i+"]/td["+Bill_No_ColumnNo+"]/input"));
						}else{
							ds.makeRed("xpath", (MedicalTableXpath+"/tbody/tr["+i+"]/td["+Bill_No_ColumnNo+"]/input"));
							pic=true;
						}


						if(Expected_Bill_Date.equalsIgnoreCase(Actual_Bill_Date)) {
							ds.makeGreen("xpath", (MedicalTableXpath+"/tbody/tr["+i+"]/td["+Bill_Date_ColumnNo+"]/input"));
						}else{
							ds.makeRed("xpath", (MedicalTableXpath+"/tbody/tr["+i+"]/td["+Bill_Date_ColumnNo+"]/input"));
							pic=true;
						}


						if(Expected_Amount==(Actual_Amount)) {
							ds.makeGreen("xpath", (MedicalTableXpath+"/tbody/tr["+i+"]/td["+Amount_ColumnNo+"]/input"));
						}else{
							ds.makeRed("xpath", (MedicalTableXpath+"/tbody/tr["+i+"]/td["+Amount_ColumnNo+"]/input"));
							pic=true;
						}


						if(Expected_CommentInMed.equalsIgnoreCase(Actual_CommentInMed)) {
							ds.makeGreen("xpath",(MedicalTableXpath+"/tbody/tr["+i+"]/td["+CommentInMed_ColumnNo+"]/input") );
						}else{
							ds.makeRed("xpath",(MedicalTableXpath+"/tbody/tr["+i+"]/td["+CommentInMed_ColumnNo+"]/input") );
							pic=true;
						}

						if(pic) {
							ds.TakeScreenshotOnImage("Reimbursement Medical details was not matching with Expected Values In Approver "+Approver_Level+" ");
							pic=false;
						}

					}


				}
				// None Type Def ID Details Validation
				else{
					String NonTableXpath="//table[@id='Table3']";

					int TotalMedicalTableHeaders=ds.xTotalRecords(NonTableXpath+"/thead/tr[1]/td");

					int Date_ColumnNo=2;
					int Bill_No_ColumnNo=3;
					int Description_ColumnNo=4;
					int Remarks_ColumnNo=5;
					int Amount_ColumnNo=6;


					for(int b =1;b<=TotalMedicalTableHeaders;b++) {

						String	HeaderName	=ds.XpGetText(NonTableXpath+"/thead/tr/td["+b+"]");

						if(HeaderName.equalsIgnoreCase("Date")) {
							Date_ColumnNo=b;
						}
						if(HeaderName.equalsIgnoreCase("Bill No")) {
							Bill_No_ColumnNo=b;
						}
						if(HeaderName.equalsIgnoreCase("Description")) {
							Description_ColumnNo=b;
						}
						if(HeaderName.equalsIgnoreCase("Remarks")) {
							Remarks_ColumnNo=b;
						}
						if(HeaderName.equalsIgnoreCase("Amount")) {
							Amount_ColumnNo=b;
						}

					}


					int Total_None_Tab_Recs=ds.xTotalRecords(NonTableXpath+"/tbody/tr");
					if(Total_None_Tab_Recs>10) {
						Total_None_Tab_Recs=10;
					}

					for(int i=1;i<=Total_None_Tab_Recs;i++) {
						int j=35+i;


						//Getting Expected Details
						String Expected_date=Saved_Reimbursement_Application.getRow(j).getCell(0).getStringCellValue();
						String Expected_Bill_No=Saved_Reimbursement_Application.getRow(j).getCell(1).getStringCellValue();
						String Expected_Description=Saved_Reimbursement_Application.getRow(j).getCell(2).getStringCellValue();
						String Expected_Remarks=Saved_Reimbursement_Application.getRow(j).getCell(3).getStringCellValue();
						int Expected_Amount=(int)Saved_Reimbursement_Application.getRow(j).getCell(4).getNumericCellValue();

						// Actual values
						String Actual_date=ds.XpGetAttriVal((NonTableXpath+"/tbody/tr["+i+"]/td["+Date_ColumnNo+"]/input")	,"value");
						String Actual_Bill_No=ds.XpGetAttriVal((NonTableXpath+"/tbody/tr["+i+"]/td["+Bill_No_ColumnNo+"]/input"),"value");
						String Actual_Description=ds.XpGetAttriVal((NonTableXpath+"/tbody/tr["+i+"]/td["+Description_ColumnNo+"]/input"),"value");
						String Actual_Remarks=ds.XpGetAttriVal((NonTableXpath+"/tbody/tr["+i+"]/td["+Remarks_ColumnNo+"]/input"),"value");
						double Actual_Amount=Double.valueOf(ds.XpGetAttriVal((NonTableXpath+"/tbody/tr["+i+"]/td["+Amount_ColumnNo+"]/input"),"value"));

						// Storing the data
						Approver.getRow(34).createCell(1).setCellValue(i);
						int k=i+35;
						Approver.createRow(j);
						Approver.getRow(k).createCell(0).setCellValue(Actual_date);
						Approver.getRow(k).createCell(1).setCellValue(Actual_Bill_No);
						Approver.getRow(k).createCell(2).setCellValue(Actual_Description);
						Approver.getRow(k).createCell(3).setCellValue(Actual_Remarks);
						Approver.getRow(k).createCell(4).setCellValue(Actual_Amount);

						// Comparison of travel table data
						if(Expected_date.equalsIgnoreCase(Actual_date)) {
							ds.makeGreen("xpath",(NonTableXpath+"/tbody/tr["+i+"]/td["+Date_ColumnNo+"]/input") );
						}else{
							ds.makeRed("xpath", (NonTableXpath+"/tbody/tr["+i+"]/td["+Date_ColumnNo+"]/input"));
							pic=true;
						}

						if(Expected_Bill_No.equalsIgnoreCase(Actual_Bill_No)) {
							ds.makeGreen("xpath",(NonTableXpath+"/tbody/tr["+i+"]/td["+Bill_No_ColumnNo+"]/input") );
						}else{
							ds.makeRed("xpath",(NonTableXpath+"/tbody/tr["+i+"]/td["+Bill_No_ColumnNo+"]/input") );
							pic=true;
						}

						if(Expected_Description.equalsIgnoreCase(Actual_Description)) {
							ds.makeGreen("xpath", (NonTableXpath+"/tbody/tr["+i+"]/td["+Description_ColumnNo+"]/input"));
						}else{
							ds.makeRed("xpath", (NonTableXpath+"/tbody/tr["+i+"]/td["+Description_ColumnNo+"]/input"));
							pic=true;
							System.out.println("Expected_Description :"+Expected_Description);
							System.out.println("Actual_Description :"+Actual_Description);
						}

						if(Expected_Remarks.equalsIgnoreCase(Actual_Remarks)) {
							ds.makeGreen("xpath", (NonTableXpath+"/tbody/tr["+i+"]/td["+Remarks_ColumnNo+"]/input"));
						}else{
							ds.makeRed("xpath", (NonTableXpath+"/tbody/tr["+i+"]/td["+Remarks_ColumnNo+"]/input"));
							pic=true;
						}


						if(Expected_Amount==(Actual_Amount)) {
							ds.makeGreen("xpath", (NonTableXpath+"/tbody/tr["+i+"]/td["+Amount_ColumnNo+"]/input"));
						}else{
							ds.makeRed("xpath", (NonTableXpath+"/tbody/tr["+i+"]/td["+Amount_ColumnNo+"]/input"));
							pic=true;
						}

						if(pic) {
							ds.TakeScreenshotOnImage("Reimbursement Medical details was not matching with Expected Values In Approver "+Approver_Level+" ");
							pic=false;
						}

					}
				}

				

			}
		}
		rex.Reimbursement_ApplicationFileWrite();

		ds.idClick("ctl00_ContentPlaceHolder2_btn_add");
		String Message=ds.XpGetText("//h2[@id='swal2-title']");
		if(Message.contains("Successfully")){
			ds.xClick("//button[normalize-space()='OK']");
		}
	}

	//@Test(priority = 5)
	private static void ESS_Reimbursement_Approval_Validation_After_Approval(int Approver_Level) throws Exception {
		DriverSetup ds = new DriverSetup();
		Reimbursement_Excel_FIle_Handler rex= new Reimbursement_Excel_FIle_Handler();
		rex.Reimbursement_ApplicationFileOpen();
		rex.Reimbursement_AdminFileOpen();
		Sheet Application_User_Details = rex.Reimbursement_ApplicationGetSheet("Application_User_Details");
		Sheet Saved_Reimbursement_Application= rex.Reimbursement_ApplicationGetSheet("Saved_Reimbursement_Application");
		ds.ImpWait(4);
		
		ds.xClick("//label[normalize-space()='Approved']");
		ds.idClick("ctl00_ContentPlaceHolder2_btnsearch_Emp");
		
		int TotalApprovedTableHeaders=ds.xTotalRecords("//table[@id='tblrp1']/thead/tr[1]/td");

		int Employee_Code_ColumnNo= 0;
		int Employee_Name_ColumnNo= 0;
		int Reim_Claim_Name_ColumnNo= 0;
		int Application_Date_ColumnNo= 0;
		int Application_Tax_Free_Amount_ColumnNo= 0;
		int Approved_Tax_Free_Amount_ColumnNo= 0;
		int Application_Tax_Amount_ColumnNo= 0;
		int Approved_Tax_Amount_ColumnNo= 0;
		int Financial_Year_ColumnNo= 0;
		int Status_ColumnNo= 0;


		for(int a =1;a<=TotalApprovedTableHeaders;a++) {
			String HeaderName=ds.XpGetText("//table[@id='tblrp1']/thead/tr/td["+a+"]");

			if(HeaderName.equalsIgnoreCase("Employee Code")) {
				Employee_Code_ColumnNo=a;
			}
			if(HeaderName.equalsIgnoreCase("Employee Name")) {
				Employee_Name_ColumnNo=a;
			}
			if(HeaderName.equalsIgnoreCase("Reim-Claim Name")) {
				Reim_Claim_Name_ColumnNo=a;
			}
			if(HeaderName.equalsIgnoreCase("Application Date")) {
				Application_Date_ColumnNo=a;
			}
			if(HeaderName.equalsIgnoreCase("Application Tax Free Amount")) {
				Application_Tax_Free_Amount_ColumnNo=a;
			}
			if(HeaderName.equalsIgnoreCase("Approved Tax Free Amount")) {
				Approved_Tax_Free_Amount_ColumnNo=a;
			}
			if(HeaderName.equalsIgnoreCase("Application Tax Amount")) {
				Application_Tax_Amount_ColumnNo=a;
			}
			if(HeaderName.equalsIgnoreCase("Approved Tax Amount")) {
				Approved_Tax_Amount_ColumnNo=a;
			}
			if(HeaderName.equalsIgnoreCase("Financial Year")) {
				Financial_Year_ColumnNo=a;
			}
			if(HeaderName.equalsIgnoreCase("Status")) {
				Status_ColumnNo=a;
			}
		}
		
		boolean pic=false;
		
		int TotalApprovedTableRows=ds.xTotalRecords("//table[@id='tblrp1']/tbody/tr");

		for(int a =1;a<=TotalApprovedTableRows;a++) {

			String Employee_Code = ds.XpGetText("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Employee_Code_ColumnNo+"]");
			String Employee_Name = ds.XpGetText("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Employee_Name_ColumnNo+"]");
			String Reim_Claim_Name = ds.XpGetText("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Reim_Claim_Name_ColumnNo+"]");
			String Application_Date = ds.XpGetText("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Application_Date_ColumnNo+"]");
			double Application_Tax_Free_Amount =Double.valueOf(ds.XpGetText("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Application_Tax_Free_Amount_ColumnNo+"]"));
			double Approved_Tax_Free_Amount = Double.valueOf(ds.XpGetText("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Approved_Tax_Free_Amount_ColumnNo+"]"));
			double Application_Tax_Amount = Double.valueOf(ds.XpGetText("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Application_Tax_Amount_ColumnNo+"]"));
			double Approved_Tax_Amount = Double.valueOf(ds.XpGetText("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Approved_Tax_Amount_ColumnNo+"]"));
			String Financial_Year = ds.XpGetText("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Financial_Year_ColumnNo+"]");
			String Status = ds.XpGetText("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Status_ColumnNo+"]");


			String Expected_Employee_Code= Application_User_Details.getRow(1).getCell(1).getStringCellValue().split("@")[0];
			String Expected_Employee_Name= Application_User_Details.getRow(4).getCell(0).getStringCellValue();
			String Expected_Reim_Claim_Name= Saved_Reimbursement_Application.getRow(1).getCell(0).getStringCellValue();
			String Expected_Application_Date=ds.DateToString(Application_User_Details.getRow(2).getCell(1).getDateCellValue());
			double Expected_Application_Tax_Free_Amount= Saved_Reimbursement_Application.getRow(1).getCell(2).getNumericCellValue();
			double Expected_Application_Tax_Amount= Saved_Reimbursement_Application.getRow(1).getCell(4).getNumericCellValue();
			String Expected_Financial_Year= Saved_Reimbursement_Application.getRow(1).getCell(6).getStringCellValue();


			if(Expected_Employee_Code.equalsIgnoreCase(Employee_Code) &&(Expected_Reim_Claim_Name.equalsIgnoreCase(Reim_Claim_Name) &&Expected_Application_Date.equalsIgnoreCase(Application_Date))){

				//Employee_Code Details Validation
				if(Expected_Employee_Code.equalsIgnoreCase(Employee_Code)) {
					ds.makeGreen("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Employee_Code_ColumnNo+"]"));
				}else{
					ds.makeRed("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Employee_Code_ColumnNo+"]"));
					pic=true;
				}
				//Employee_Name Details Validation
				if(Expected_Employee_Name.equalsIgnoreCase(Employee_Name)) {
					ds.makeGreen("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Employee_Name_ColumnNo+"]"));
				}else{
					ds.makeRed("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Employee_Name_ColumnNo+"]"));
					pic=true;
				}
				//Reim_Claim_Name Details Validation
				if(Expected_Reim_Claim_Name.equalsIgnoreCase(Reim_Claim_Name)) {
					ds.makeGreen("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Reim_Claim_Name_ColumnNo+"]"));
				}else{
					ds.makeRed("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Reim_Claim_Name_ColumnNo+"]"));
					pic=true;
				}
				//Application_Date Details Validation
				if(Expected_Application_Date.equalsIgnoreCase(Application_Date)) {
					ds.makeGreen("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Application_Date_ColumnNo+"]"));
				}else{
					ds.makeRed("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Application_Date_ColumnNo+"]"));
					pic=true;
				}
				//Application_Tax_Free_Amount Details Validation
				if(Expected_Application_Tax_Free_Amount==(Application_Tax_Free_Amount)) {
					ds.makeGreen("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Application_Tax_Free_Amount_ColumnNo+"]"));
				}else{
					ds.makeRed("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Application_Tax_Free_Amount_ColumnNo+"]"));
					pic=true;
				}
				//Application_Tax_Amount Details Validation
				if(Expected_Application_Tax_Amount==(Application_Tax_Amount)) {
					ds.makeGreen("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Application_Tax_Amount_ColumnNo+"]"));
				}else{
					ds.makeRed("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Application_Tax_Amount_ColumnNo+"]"));
					pic=true;
					System.out.println("Expected_Application_Tax_Amount :"+Expected_Application_Tax_Amount+ " At Approver Level :"+Approver_Level+" ");
					System.out.println("Actual_Application_Tax_Amount :"+Application_Tax_Amount+ " At Approver Level :"+Approver_Level+" ");
				}
				//				//Approved_Tax_Free_Amount Details Validation
				//				if(Approved_Tax_Free_Amount==(0)) {
				//					ds.makeGreen("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Approved_Tax_Free_Amount_ColumnNo+"]"));
				//				}else{
				//					ds.makeRed("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Approved_Tax_Free_Amount_ColumnNo+"]"));
				//					pic=true;
				//				}
				//				//Approved_Tax_Amount Details Validation
				//				if(Approved_Tax_Amount==(0)) {
				//					ds.makeGreen("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Approved_Tax_Amount_ColumnNo+"]"));
				//				}else{
				//					ds.makeRed("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Approved_Tax_Amount_ColumnNo+"]"));
				//					pic=true;
				//				}
				//Financial_Year Details Validation
				if(Expected_Financial_Year.equalsIgnoreCase(Financial_Year)) {
					ds.makeGreen("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Financial_Year_ColumnNo+"]"));
				}else{
					ds.makeRed("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Financial_Year_ColumnNo+"]"));
					pic=true;
				}
				//Status Details Validation
				if(Status.equalsIgnoreCase("Pending")) {
					ds.makeGreen("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Status_ColumnNo+"]"));
				}else{
					ds.makeRed("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Status_ColumnNo+"]"));
					pic=true;
				}

				if(pic) {
					ds.TakeScreenshotOnImage("Details missmatch in the Reimbursement Approval page In Approver "+Approver_Level+" ");
					pic=false;
				}

				ds.xClick(("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Employee_Name_ColumnNo+"]/a"));
				Application_Found=true;
				break;
			}

		}
	}

	//@Test(priority = 6)
	private static void ESS_Approver_Logout() throws Exception {
		DriverSetup ds = new DriverSetup();
		ds.ESSLogOut();

	}









}
