package Old_Claim_Methods;

import org.apache.poi.ss.usermodel.Sheet;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseSetup.DriverSetup;
import ClaimMasterConfiguration.Claim_Master_Configuration;
import CommonClasses.ClaimExcelFIleHandler;

public class Admin_Claim_Approval {
	static WebDriver driver = DriverSetup.driver;
	static double applicationCreatedTotalAmount=0;
	static double applicationApprovedTotalAmount=0;

	@Test(priority = 1)
	public static void AdminLogin() throws Exception {

		DriverSetup ds = new DriverSetup();

		ds.ImpWait(4);

		boolean logoutVisible=ds.idDisplayed("ctl00_lnklogout");

		if(!logoutVisible) {
			Claim_Master_Configuration.Claim_Admin_Login();
			Admin_Claim_Application_Creation.Admin_Getting_Admin_Settings_Statuses();
		}

	}

	@Test(dependsOnMethods ="AdminLogin", priority = 1)
	public static void Admin_Claim_Approval_Option_Selection() throws Exception {

		DriverSetup ds = new DriverSetup();

		ds.ImpWait(4);
		ds.xClick("//span[normalize-space()='Loan/Claim']");
		ds.xClick("//span[normalize-space()='Claim Details']");
		ds.xClick("//span[normalize-space()='Claim Approval']");


	}


	@Test(dependsOnMethods ="Admin_Claim_Approval_Option_Selection", priority = 1)
	public static void Admin_Claim_Application_Selection_From_Table() throws Exception {
		DriverSetup ds = new DriverSetup();
		ClaimExcelFIleHandler ex= new ClaimExcelFIleHandler();
		ex.ClaimApplicationFileOpen();
		Sheet Application_User_Details=ex.ClaimApplicationGetSheet("Application_User_Details");


		String Expected_ApplicationID=Application_User_Details.getRow(11).getCell(1).getStringCellValue();

		int totalrecords=ds.xTotalRecords("//table[@id='tblrp']/tbody/tr");

		for(int i=1;i<=totalrecords;i++) {

			String ApplicationID=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+i+"]/td[3]//a");
			if(ApplicationID.equalsIgnoreCase(Expected_ApplicationID)) {

				String ApplicationDate=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+i+"]/td[4]");
				String EmployeeName=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+i+"]/td[6]");
				String ApplicationClaims=ds.XpGetAttriVal("//table[@id='tblrp']/tbody/tr["+i+"]/td[7]/input[1]","value");

				String Expected_ApplicationDate=Application_User_Details.getRow(12).getCell(1).getStringCellValue();
				String Expected_EmployeeName=Application_User_Details.getRow(4).getCell(0).getStringCellValue();
				String Expected_ApplicationClaims=Application_User_Details.getRow(13).getCell(1).getStringCellValue();
				boolean pic=false;

				if(ApplicationDate.equalsIgnoreCase(Expected_ApplicationDate)) {
					ds.makeGreen("xpath", ("//table[@id='tblrp']/tbody/tr["+i+"]/td[4]"));
				}else {
					ds.makeRed("xpath",("//table[@id='tblrp']/tbody/tr["+i+"]/td[4]") );
					pic=true;
				}

				if((EmployeeName.replace(" ", "")).equalsIgnoreCase(Expected_EmployeeName.replace(" ", ""))) {
					ds.makeGreen("xpath",("//table[@id='tblrp']/tbody/tr["+i+"]/td[6]"));
				}else {
					ds.makeRed("xpath",("//table[@id='tblrp']/tbody/tr["+i+"]/td[6]"));
					pic=true;
				}

				System.out.println(Expected_ApplicationClaims);
				System.out.println(ApplicationClaims);


				if(Expected_ApplicationClaims.equalsIgnoreCase(ApplicationClaims)) {
					ds.makeGreen("xpath", ("//table[@id='tblrp']/tbody/tr["+i+"]/td[7]"));
				}else {
					ds.makeRed("xpath", ("//table[@id='tblrp']/tbody/tr["+i+"]/td[7]"));
					pic=true;
				}

				if(pic) {
					ds.TakeScreenshot("Claim Details in Records table showing Worng");
				}

				ds.xClick("//table[@id='tblrp']/tbody/tr["+i+"]/td[3]//a");
				Assert.assertTrue(true);
				break;
			}


		}


	}


	@Test(dependsOnMethods = "Admin_Claim_Application_Selection_From_Table",priority = 1)
	public static void Admin_Claim_Application_User_Data_Validatio() throws Exception {
		DriverSetup ds = new DriverSetup();
		ClaimExcelFIleHandler ex= new ClaimExcelFIleHandler();
		ex.ClaimApplicationFileOpen();
		Sheet Application_User_Details=ex.ClaimApplicationGetSheet("Application_User_Details");

		String Actual_Employee_Name =ds.idGetText("ctl00_ContentPlaceHolder2_lblEmp");
		String Actual_ContactNo =ds.idGetText("ctl00_ContentPlaceHolder2_txtcontact");
		String Actual_ApplicationDate =ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtappdate","value");
		String Actual_ApprovalDate =ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtaprdate","value");
		String Actual_Branch =ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtbranch","value");
		String Actual_Designation =ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtDesig","value");
		String Actual_EmailID	 =ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtemail","value");
		String Actual_Grade =ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtgrade","value");


		String Expected_Employee_Name =Application_User_Details.getRow(4).getCell(0).getStringCellValue();
		String Expected_ContactNo =Application_User_Details.getRow(4).getCell(17).getStringCellValue();
		String Expected_ApplicationDate =Application_User_Details.getRow(12).getCell(1).getStringCellValue();
		String Expected_Branch =Application_User_Details.getRow(4).getCell(1).getStringCellValue();
		String Expected_Designation =Application_User_Details.getRow(4).getCell(6).getStringCellValue();
		String Expected_EmailID	 =Application_User_Details.getRow(4).getCell(18).getStringCellValue();
		String Expected_Grade =Application_User_Details.getRow(4).getCell(2).getStringCellValue();

		boolean pic=false;

		if(Actual_Employee_Name.contains(Expected_Employee_Name)) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder2_lblEmp");
		}else {
			ds.makeRed("id", "ctl00_ContentPlaceHolder2_lblEmp");
			pic=true;
		}

		if(Actual_ContactNo.equalsIgnoreCase(Expected_ContactNo)) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder2_txtcontact");
		}else {
			ds.makeRed("id", "ctl00_ContentPlaceHolder2_txtcontact");
			System.out.println("Expected:"+Expected_ContactNo);
			System.out.println("Actual:"+Actual_ContactNo);
			pic=true;
		}

		if(Actual_ApplicationDate.equalsIgnoreCase(Expected_ApplicationDate)) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder2_txtappdate");
		}else {
			ds.makeRed("id", "ctl00_ContentPlaceHolder2_txtappdate");
			System.out.println("Expected:"+Expected_ApplicationDate);
			System.out.println("Actual:"+Actual_ApplicationDate);
			pic=true;
		}

		if(Actual_Branch.equalsIgnoreCase(Expected_Branch)) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder2_txtbranch");
		}else {
			ds.makeRed("id", "ctl00_ContentPlaceHolder2_txtbranch");
			System.out.println("Expected:"+Expected_Branch);
			System.out.println("Actual:"+Actual_Branch);
			pic=true;
		}

		if(Actual_Designation.equalsIgnoreCase(Expected_Designation)) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder2_txtDesig");
		}else {
			ds.makeRed("id", "ctl00_ContentPlaceHolder2_txtDesig");
			System.out.println("Expected:"+Expected_Designation);
			System.out.println("Actual:"+Actual_Designation);
			pic=true;
		}

		if(Actual_EmailID.equalsIgnoreCase(Expected_EmailID)) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder2_txtemail");
		}else {
			ds.makeRed("id", "ctl00_ContentPlaceHolder2_txtemail");
			System.out.println("Expected:"+Expected_EmailID);
			System.out.println("Actual:"+Actual_EmailID);
			pic=true;
		}

		if(Actual_Grade.equalsIgnoreCase(Expected_Grade)) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder2_txtgrade");
		}else {
			ds.makeRed("id", "ctl00_ContentPlaceHolder2_txtgrade");
			System.out.println("Expected:"+Actual_Grade);
			System.out.println("Actual:"+Expected_Grade);
			pic=true;
		}


		if(pic) {
			ds.TakeScreenshotOnImage("User details not matched as Expected in Claim Admin Approver");
		}

		ds.idSendkeys("ctl00_ContentPlaceHolder2_txtComments", "Admin Automation Comment");
		Application_User_Details.getRow(14).createCell(1).setCellValue(Actual_ApprovalDate);
		ex.ClaimApplicationFileWrite();

	}


	@SuppressWarnings("unused")
	@Test(dependsOnMethods = "Admin_Claim_Application_Selection_From_Table",priority = 2)
	public static void Admin_Claim_Application_Data_Validation() throws Exception {
		DriverSetup ds = new DriverSetup();
		ClaimExcelFIleHandler ex= new ClaimExcelFIleHandler();
		ex.ClaimApplicationFileOpen();
		Sheet Saved_Claim_Application=ex.ClaimApplicationGetSheet("Saved_Claim_Application");
		Sheet Admin_Claim_Approval=ex.ClaimApplicationGetSheet("Admin_Claim_Approval");
		Sheet Claim_Application_Creation=ex.ClaimApplicationGetSheet("Claim_Application_Creation");
		Sheet Application_User_Details=ex.ClaimApplicationGetSheet("Application_User_Details");


		boolean Hide_Currency_in_Claim_Application_Setting = Admin_Claim_Application_Creation.Admin_Settings_Key_Values.get("Hide_Currency_in_Claim_Application");
		//boolean Single_Claim_Type_allow_in_single_Claim_Application_Setting = Admin_Claim_Application_Creation.Admin_Settings_Key_Values.get("Single_Claim_Type_allow_in_single_Claim_Application");

		int Total_Table_Columns=ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr/th");
		int Total_Claim_Records=ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr/td[1]");
		int Total_Raw_Applications_records=(int)Claim_Application_Creation.getRow(2).getCell(1).getNumericCellValue();
		String Actual_Date	="NA";
		String Actual_Expense_Type	="NA";
		String Actual_Kilometer	="NA";
		String Actual_Currency	="NA";
		String Actual_Exchange_Amount	="NA";
		double Actual_Total_Amount	=0;
		double Actual_Approval_KM	=0;
		double Actual_Approval_Amt	=0;
		boolean Actual_Attachment	=false;
		String Actual_attachment	="NA";
		String Actual_Remarks	="NA";
		String Actual_Status	="NA";



		String Expected_Date	="NA";
		String Expected_Expense_Type	="NA";
		String Expected_Kilometer	="0.00";
		String Expected_Currency	="NA";
		String Expected_Exchange_Amount	="NA";
		double Expected_Total_Amount	=0;
		double Expected_Approval_KM	=0;
		double Expected_Approval_Amt	=0;
		boolean Expected_Attachment	=false;
		String Expected_Remarks	="NA";
		String Expected_Status	="NA";
		double Claim_Max_Limit=0;





		for(int i=1; i<=Total_Claim_Records;i++) {
			Actual_Attachment	=false;
			String Comments	="Comment "+i;
			if(Hide_Currency_in_Claim_Application_Setting) {

				if(Total_Table_Columns==12) {
					// Fuel Type
					Actual_Date	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[1]");
					Actual_Expense_Type	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[2]/span");
					Actual_Kilometer	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[3]");
					Actual_Currency	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[4]");
					Actual_Exchange_Amount	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[5]");
					Actual_Total_Amount	=Double.valueOf(ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[6]"));
					Actual_Approval_KM	=Double.valueOf(ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[7]/input","value"));
					Actual_Approval_Amt	=Double.valueOf(ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[8]/input","value"));
					Actual_attachment	=ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[9]/a","class");
					if(Actual_attachment.equalsIgnoreCase("commonfile")) {
						Actual_Attachment=true;
					}
					Actual_Remarks	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[10]");
					ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[11]/textarea", Comments);

					Actual_Status	=ds.xGetDrpSelectedOption("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[12]/select");

					////////// Getting the Expected Approval amounts data
					for(int k=1+3;k<=Total_Raw_Applications_records+3;k++) {
						Expected_Expense_Type=Claim_Application_Creation.getRow(k).getCell(0).getStringCellValue();
						if(Expected_Expense_Type.equalsIgnoreCase(Actual_Expense_Type)) {
							Expected_Approval_KM=Claim_Application_Creation.getRow(k).getCell(9).getNumericCellValue();
							Expected_Approval_Amt=Claim_Application_Creation.getRow(k).getCell(10).getNumericCellValue();
							Expected_Status=Claim_Application_Creation.getRow(k).getCell(8).getStringCellValue();
							Claim_Max_Limit=Claim_Application_Creation.getRow(k).getCell(11).getNumericCellValue();
							if(!(Expected_Approval_Amt==Actual_Approval_Amt)) {
								ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[8]/input[1]",String.valueOf(Expected_Approval_Amt));
								if(Expected_Approval_Amt>Claim_Max_Limit) {
									ds.acceptAlert();
								}
							}



							if(!Expected_Status.equalsIgnoreCase(Actual_Status)) {
								ds.xDropDownSelect("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[12]/select",Expected_Status);
							}
						}
					}

					for(int j=1;j<=Total_Claim_Records;j++) {
						Expected_Expense_Type=Saved_Claim_Application.getRow(j).getCell(1).getStringCellValue();
						if(Expected_Expense_Type.equalsIgnoreCase(Actual_Expense_Type)) {
							Expected_Date	=Saved_Claim_Application.getRow(j).getCell(2).getStringCellValue();
							Expected_Kilometer	=Saved_Claim_Application.getRow(j).getCell(3).getStringCellValue();
							Expected_Currency	=Saved_Claim_Application.getRow(j).getCell(5).getStringCellValue();
							Expected_Exchange_Amount	=Saved_Claim_Application.getRow(j).getCell(6).getStringCellValue();
							Expected_Total_Amount	=Double.valueOf(Saved_Claim_Application.getRow(j).getCell(7).getNumericCellValue());
							Expected_Attachment	=Saved_Claim_Application.getRow(j).getCell(8).getBooleanCellValue();
							Expected_Remarks	=Saved_Claim_Application.getRow(j).getCell(9).getStringCellValue();

							ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[2]"));

							if(!Expected_Date.equalsIgnoreCase(Actual_Date)) {
								ds.makeRed("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[1]") );
							}else{
								ds.makeGreen("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[1]") );
							}


							if(!Expected_Kilometer.equalsIgnoreCase(Actual_Kilometer)) {
								ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[3]"));
							}else{
								ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[3]"));
							}


							if(!(Actual_Total_Amount==(Expected_Total_Amount))) {
								ds.makeRed("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[6]") );
							}else{
								ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[6]"));
							}


							if(!Expected_Attachment==(Actual_Attachment)) {
								ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[9]"));
							}else{
								ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[9]"));
							}


							if(!Expected_Remarks.equalsIgnoreCase(Expected_Remarks)) {
								ds.makeRed("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[10]") );
							}else{
								ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[10]"));
							}



							if(!Expected_Currency.equalsIgnoreCase(Actual_Currency)) {
								ds.makeRed("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[4]") );
							}else{
								ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[4]"));
							}


							if(!Actual_Exchange_Amount.contains(Expected_Exchange_Amount)) {
								ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[5]"));
							}else{
								ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[5]"));
							}



							break;
						}
					}
					/// Getting the Details again to Store the Changed Data
					Actual_Date	=driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[1]")).getText();
					Actual_Expense_Type	=driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[2]/span")).getText();
					Actual_Kilometer	=driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[3]")).getText();
					Actual_Currency	=driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[4]")).getText();
					Actual_Exchange_Amount	=driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[5]")).getText();
					Actual_Total_Amount	=Double.valueOf(driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[6]")).getText());
					Actual_Approval_KM	=Double.valueOf(driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[7]/input")).getAttribute("value"));
					Actual_Approval_Amt	=Double.valueOf(driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[8]/input")).getAttribute("value"));
					Actual_attachment	=driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[9]/a")).getAttribute("class");
					if(Actual_attachment.equalsIgnoreCase("commonfile")) {
						Actual_Attachment=true;
					}
					Actual_Remarks	=driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[10]")).getText();
					Actual_Status	=ds.xGetDrpSelectedOption("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[12]/select");

				}


				if(Total_Table_Columns==10 || Total_Table_Columns==11) {

					// Non fuel



					int Date_Column = 1;
					int Expense_Type_Column = 2;
					int Kilo_Meters_Column = 0;
					int Currency_Column = 3;
					int Exchange_Amount_Column = 4;
					int Total_Amount_Column = 5;
					int Approval_Amt_Column = 6;
					int Attachment_Column = 7;
					int Remarks_Column = 8;
					int Comments_Column = 9;
					int Status_Column = 10;

					if(Total_Table_Columns==11) {

						Kilo_Meters_Column = 3;
						ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Kilo_Meters_Column+"]"));
						Currency_Column = 4;
						Exchange_Amount_Column = 5;
						Total_Amount_Column = 6;
						Approval_Amt_Column = 7;
						Attachment_Column = 8;
						Remarks_Column = 9;
						Comments_Column = 10;
						Status_Column = 11;
					}
					Actual_Date	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Date_Column+"]");
					Actual_Expense_Type	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Expense_Type_Column+"]/span");
					Actual_Currency	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Currency_Column+"]");
					Actual_Exchange_Amount	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Exchange_Amount_Column+"]");
					Actual_Total_Amount	=Double.valueOf(ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Total_Amount_Column+"]"));
					Actual_Approval_Amt	=Double.valueOf(ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Approval_Amt_Column+"]/input[1]","value"));
					Actual_attachment	=ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Attachment_Column+"]/a","class");
					if(Actual_attachment.equalsIgnoreCase("commonfile")) {
						Actual_Attachment=true;
					}
					Actual_Remarks	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Remarks_Column+"]");
					ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Comments_Column+"]/textarea", Comments);
					Actual_Status	=ds.xGetDrpSelectedOption("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Status_Column+"]/select");

					////////// Getting the Expected Approval amounts data
					for(int k=1+3;k<=Total_Raw_Applications_records+3;k++) {
						Expected_Expense_Type=Claim_Application_Creation.getRow(k).getCell(0).getStringCellValue();
						if(Expected_Expense_Type.equalsIgnoreCase(Actual_Expense_Type)) {
							Expected_Status=Claim_Application_Creation.getRow(k).getCell(8).getStringCellValue();
							Expected_Approval_Amt=Claim_Application_Creation.getRow(k).getCell(10).getNumericCellValue();
							Claim_Max_Limit=Claim_Application_Creation.getRow(k).getCell(11).getNumericCellValue();
							if(!(Expected_Approval_Amt==Actual_Approval_Amt)) {
								ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Approval_Amt_Column+"]/input[1]",String.valueOf(Expected_Approval_Amt));
								if(Expected_Approval_Amt>Claim_Max_Limit) {
									ds.acceptAlert();
								}
							}

							if(!Expected_Status.equalsIgnoreCase(Actual_Status)) {
								ds.xDropDownSelect("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Status_Column+"]/select",Expected_Status);
							}
						}
					}


					for(int j=1;j<=Total_Claim_Records;j++) {
						Expected_Expense_Type=Saved_Claim_Application.getRow(j).getCell(1).getStringCellValue();
						if(Expected_Expense_Type.equalsIgnoreCase(Actual_Expense_Type)) {
							Expected_Date	=Saved_Claim_Application.getRow(j).getCell(2).getStringCellValue();
							Expected_Currency	=Saved_Claim_Application.getRow(j).getCell(5).getStringCellValue();
							Expected_Exchange_Amount	=Saved_Claim_Application.getRow(j).getCell(6).getStringCellValue();
							Expected_Total_Amount	=Double.valueOf(Saved_Claim_Application.getRow(j).getCell(7).getNumericCellValue());
							Expected_Attachment	=Saved_Claim_Application.getRow(j).getCell(8).getBooleanCellValue();
							Expected_Remarks	=Saved_Claim_Application.getRow(j).getCell(9).getStringCellValue();

							ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Expense_Type_Column+"]"));

							if(!Expected_Date.equalsIgnoreCase(Actual_Date)) {
								ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Date_Column+"]"));
							}else{
								ds.makeGreen("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Date_Column+"]") );
							}


							if(!Expected_Currency.equalsIgnoreCase(Actual_Currency)) {
								ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Currency_Column+"]"));
							}else{
								ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Currency_Column+"]"));
							}


							if(!Actual_Exchange_Amount.contains(Expected_Exchange_Amount)) {
								ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Exchange_Amount_Column+"]"));
							}else{
								ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Exchange_Amount_Column+"]"));
							}


							if(!(Actual_Total_Amount==(Expected_Total_Amount))) {
								ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Total_Amount_Column+"]"));
							}else{
								ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Total_Amount_Column+"]"));
							}


							if(!Expected_Attachment==(Actual_Attachment)) {
								ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Attachment_Column+"]"));
							}else{
								ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Attachment_Column+"]"));
							}


							if(!Expected_Remarks.equalsIgnoreCase(Expected_Remarks)) {
								ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Remarks_Column+"]"));
							}else{
								ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Remarks_Column+"]"));
							}



							break;
						}
					}
					/// Getting the Details again to Store the Changed Data
					Actual_Date	=driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Date_Column+"]")).getText();
					Actual_Expense_Type	=driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Expense_Type_Column+"]/span")).getText();
					Actual_Currency	=driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Currency_Column+"]")).getText();
					Actual_Exchange_Amount	=driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Exchange_Amount_Column+"]")).getText();
					Actual_Total_Amount	=Double.valueOf(driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Total_Amount_Column+"]")).getText());
					Actual_Approval_Amt	=Double.valueOf(driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Approval_Amt_Column+"]/input[1]")).getAttribute("value"));
					Actual_attachment	=driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Attachment_Column+"]/a")).getAttribute("class");
					if(Actual_attachment.equalsIgnoreCase("commonfile")) {
						Actual_Attachment=true;
					}
					Actual_Remarks	=driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Remarks_Column+"]")).getText();
					Actual_Status	=ds.xGetDrpSelectedOption("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Status_Column+"]/select");
					if(Actual_Status.equalsIgnoreCase("Approve")) {
						applicationApprovedTotalAmount=applicationApprovedTotalAmount+Actual_Approval_Amt;
					}
				}
				applicationCreatedTotalAmount=applicationCreatedTotalAmount+Actual_Total_Amount;
			}



			if(!Hide_Currency_in_Claim_Application_Setting) {



				if(Total_Table_Columns==8 ||Total_Table_Columns==9) {
					//Non Fuel Type

					int a=0;

					int Date_Column = 1;
					int Expense_Type_Column = 2;
					int Kilo_Meters_Column = 0+a;
					int Total_Amount_Column = 3+a;
					int Approval_Amt_Column = 4+a;
					int Attachment_Column = 5+a;
					int Remarks_Column = 6+a;
					int Comments_Column = 7+a;
					int Status_Column = 8+a;

					if(Total_Table_Columns==9) {
						a=1;
						Kilo_Meters_Column = 2+a;
						ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Kilo_Meters_Column+"]"));
						Total_Amount_Column = 3+a;
						Approval_Amt_Column = 4+a;
						Attachment_Column = 5+a;
						Remarks_Column = 6+a;
						Comments_Column = 7+a;
						Status_Column = 8+a;
					}

					Actual_Date	= ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Date_Column+"]");
					Actual_Expense_Type	= ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Expense_Type_Column+"]/span");
					Actual_Total_Amount	=Double.valueOf(ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Total_Amount_Column+"]"));
					Actual_Approval_Amt	=Double.valueOf(ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Approval_Amt_Column +"]/input[1]","value"));
					Actual_attachment	= ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Attachment_Column +"]/a","class");
					if(Actual_attachment.equalsIgnoreCase("commonfile")) {
						Actual_Attachment=true;
					}
					Actual_Remarks	= ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Remarks_Column +"]");
					ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Comments_Column+"]/textarea", Comments);
					Actual_Status	=ds.xGetDrpSelectedOption("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Status_Column +"]/select");


					////////// Getting the Expected Approval amounts data
					for(int k=1+3;k<=Total_Raw_Applications_records+3;k++) {
						Expected_Expense_Type=Claim_Application_Creation.getRow(k).getCell(0).getStringCellValue();
						if(Expected_Expense_Type.equalsIgnoreCase(Actual_Expense_Type)) {
							Expected_Status=Claim_Application_Creation.getRow(k).getCell(8).getStringCellValue();
							Expected_Approval_Amt=Claim_Application_Creation.getRow(k).getCell(10).getNumericCellValue();

							Claim_Max_Limit=Claim_Application_Creation.getRow(k).getCell(11).getNumericCellValue();
							if(!(Expected_Approval_Amt==Actual_Approval_Amt)) {
								ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Approval_Amt_Column +"]/input[1]",String.valueOf(Expected_Approval_Amt));
								if(Expected_Approval_Amt>Claim_Max_Limit) {
									ds.acceptAlert();
								}
							}

							if(!Expected_Status.equalsIgnoreCase(Actual_Status)) {
								ds.xDropDownSelect("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Status_Column +"]/select",Expected_Status);
							}
						}
					}


					for(int j=1;j<=Total_Claim_Records;j++) {
						Expected_Expense_Type=Saved_Claim_Application.getRow(j).getCell(1).getStringCellValue();
						if(Expected_Expense_Type.equalsIgnoreCase(Actual_Expense_Type)) {
							Expected_Date	=Saved_Claim_Application.getRow(j).getCell(2).getStringCellValue();
							Expected_Total_Amount	=Double.valueOf(Saved_Claim_Application.getRow(j).getCell(7).getNumericCellValue());
							Expected_Attachment	=Saved_Claim_Application.getRow(j).getCell(8).getBooleanCellValue();
							Expected_Remarks	=Saved_Claim_Application.getRow(j).getCell(9).getStringCellValue();

							ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Expense_Type_Column+"]"));

							if(!Expected_Date.equalsIgnoreCase(Actual_Date)) {
								ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[1]"));
							}else{
								ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[1]"));
							}



							if(!(Actual_Total_Amount==(Expected_Total_Amount))) {
								ds.makeRed("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Total_Amount_Column+"]"));
							}else{
								ds.makeGreen("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Total_Amount_Column+"]"));
							}


							if(!Expected_Attachment==(Actual_Attachment)) {
								ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Attachment_Column +"]"));
							}else{
								ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Attachment_Column +"]"));
							}


							if(!Expected_Remarks.equalsIgnoreCase(Expected_Remarks)) {
								ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Remarks_Column +"]"));
							}else{
								ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Remarks_Column +"]"));
							}

							break;
						}
					}

					/// Getting the Details again to Store the Changed Data
					Actual_Date	=driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Date_Column+"]")).getText();
					Actual_Expense_Type	=driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Expense_Type_Column+"]/span")).getText();
					Actual_Total_Amount	=Double.valueOf(driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Total_Amount_Column+"]")).getText());
					Actual_Approval_Amt	=Double.valueOf(driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Approval_Amt_Column +"]/input[1]")).getAttribute("value"));
					Actual_attachment	=driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Attachment_Column +"]/a")).getAttribute("class");
					if(Actual_attachment.equalsIgnoreCase("commonfile")) {
						Actual_Attachment=true;
					}
					Actual_Remarks	=driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Remarks_Column +"]")).getText();
					Actual_Status	=ds.xGetDrpSelectedOption("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Status_Column +"]/select");


				}


				if(Total_Table_Columns==10) {

					//  fuel Type
					Actual_Date	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[1]");
					Actual_Expense_Type	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[2]/span");
					Actual_Kilometer	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[3]");
					Actual_Total_Amount	=Double.valueOf(ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[4]"));
					Actual_Approval_KM	=Double.valueOf(ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[5]/input[1]","value"));
					Actual_Approval_Amt	=Double.valueOf(ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[6]/input[1]","value"));
					Actual_attachment	=ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[7]/a","class");
					if(Actual_attachment.equalsIgnoreCase("commonfile")) {
						Actual_Attachment=true;
					}
					Actual_Remarks	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[8]");
					ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[9]/textarea", Comments);
					Actual_Status	=ds.xGetDrpSelectedOption("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[10]/select");

					////////// Getting the Expected Approval amounts data
					for(int k=1+3;k<=Total_Raw_Applications_records+3;k++) {
						Expected_Expense_Type=Claim_Application_Creation.getRow(k).getCell(0).getStringCellValue();
						if(Expected_Expense_Type.equalsIgnoreCase(Actual_Expense_Type)) {
							Expected_Approval_KM=Claim_Application_Creation.getRow(k).getCell(9).getNumericCellValue();
							Expected_Approval_Amt=Claim_Application_Creation.getRow(k).getCell(10).getNumericCellValue();
							Expected_Status=Claim_Application_Creation.getRow(k).getCell(8).getStringCellValue();


							Claim_Max_Limit=Claim_Application_Creation.getRow(k).getCell(11).getNumericCellValue();
							if(!(Expected_Approval_Amt==Actual_Approval_Amt)) {
								ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[6]/input[1]",String.valueOf(Expected_Approval_Amt));
								if(Expected_Approval_Amt>Claim_Max_Limit) {
									Thread.sleep(2000);
									ds.acceptAlert();
								}
							}

							if(!Expected_Status.equalsIgnoreCase(Actual_Status)) {
								ds.xDropDownSelect("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[10]/select",Expected_Status);
							}
						}
					}

					for(int j=1;j<=Total_Claim_Records;j++) {
						Expected_Expense_Type=Saved_Claim_Application.getRow(j).getCell(1).getStringCellValue();
						if(Expected_Expense_Type.equalsIgnoreCase(Actual_Expense_Type)) {
							Expected_Date	=Saved_Claim_Application.getRow(j).getCell(2).getStringCellValue();
							Expected_Kilometer	=Saved_Claim_Application.getRow(j).getCell(3).getStringCellValue();
							Expected_Total_Amount	=Double.valueOf(Saved_Claim_Application.getRow(j).getCell(7).getNumericCellValue());
							Expected_Attachment	=Saved_Claim_Application.getRow(j).getCell(8).getBooleanCellValue();
							Expected_Remarks	=Saved_Claim_Application.getRow(j).getCell(9).getStringCellValue();

							ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[2]"));

							if(!Expected_Date.equalsIgnoreCase(Actual_Date)) {
								ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[1]"));
							}else{
								ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[1]"));
							}


							if(!Expected_Kilometer.equalsIgnoreCase(Actual_Kilometer)) {
								ds.makeRed("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[3]") );
								System.out.println("Expected_Kilometer:"+Expected_Kilometer);
								System.out.println("Actual_Kilometer:"+Actual_Kilometer);
							}else{
								ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[3]"));
							}


							if(!(Actual_Total_Amount==(Expected_Total_Amount))) {
								ds.makeRed("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[4]"));
							}else{
								ds.makeGreen("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[4]"));
							}


							if(!Expected_Attachment==(Actual_Attachment)) {
								ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[7]"));
							}else{
								ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[7]"));
							}


							if(!Expected_Remarks.equalsIgnoreCase(Expected_Remarks)) {
								ds.makeRed("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[8]") );
							}else{
								ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[8]"));
							}

							break;
						}
					}
					/// Getting the Details again to Store the Changed Data
					Actual_Date	=driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[1]")).getText();
					Actual_Expense_Type	=driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[2]/span")).getText();
					Actual_Kilometer	=driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[3]")).getText();
					Actual_Total_Amount	=Double.valueOf(driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[4]")).getText());
					Actual_Approval_KM	=Double.valueOf(driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[5]/input[1]")).getAttribute("value"));
					Actual_Approval_Amt	=Double.valueOf(driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[6]/input[1]")).getAttribute("value"));
					Actual_attachment	=driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[7]/a")).getAttribute("class");
					if(Actual_attachment.equalsIgnoreCase("commonfile")) {
						Actual_Attachment=true;
					}
					Actual_Remarks	=driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[8]")).getText();
					Actual_Status	=ds.xGetDrpSelectedOption("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[10]/select");
				if(Actual_Status.equalsIgnoreCase("Approve")) {
					applicationApprovedTotalAmount=applicationApprovedTotalAmount+Actual_Approval_Amt;
				}

				}

				applicationCreatedTotalAmount=applicationCreatedTotalAmount+Actual_Total_Amount;

			}
			if(Total_Table_Columns==9 || Total_Table_Columns==11) {
				ds.TakeScreenshot("should not show the Kilo Meter Column For All Non Fuel Claims ");
			}
			Admin_Claim_Approval.createRow(i);
			Admin_Claim_Approval.getRow(i).createCell(0).setCellValue(Actual_Date);
			Admin_Claim_Approval.getRow(i).createCell(1).setCellValue(Actual_Expense_Type);
			Admin_Claim_Approval.getRow(i).createCell(2).setCellValue(Actual_Kilometer);
			Admin_Claim_Approval.getRow(i).createCell(3).setCellValue(Actual_Currency);
			Admin_Claim_Approval.getRow(i).createCell(4).setCellValue(Actual_Exchange_Amount);
			Admin_Claim_Approval.getRow(i).createCell(5).setCellValue(Actual_Total_Amount);
			Admin_Claim_Approval.getRow(i).createCell(6).setCellValue(Actual_Approval_KM);
			Admin_Claim_Approval.getRow(i).createCell(7).setCellValue(Actual_Approval_Amt);
			Admin_Claim_Approval.getRow(i).createCell(8).setCellValue(Actual_Attachment);
			Admin_Claim_Approval.getRow(i).createCell(9).setCellValue(Actual_Remarks);
			Admin_Claim_Approval.getRow(i).createCell(10).setCellValue(Comments);
			Admin_Claim_Approval.getRow(i).createCell(11).setCellValue(Actual_Status);
			//Total Records Count
			Admin_Claim_Approval.getRow(1).createCell(12).setCellValue(i);


		}
		ex.ClaimApplicationFileWrite();

		ds.ImpWait(5);

		double ShowingApplicationAmount=Double.valueOf(ds.idGetText("ctl00_ContentPlaceHolder2_lblTotalclaimApplicationAmt"));
		double ShowingApprovalAmount=Double.valueOf(ds.idGetText("ctl00_ContentPlaceHolder2_lblTotalclaimApprovalAmt"));

		boolean pic=false;
		if(applicationCreatedTotalAmount==ShowingApplicationAmount) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder2_lblTotalclaimApplicationAmt");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder2_lblTotalclaimApplicationAmt");
		}

		if(applicationApprovedTotalAmount==ShowingApprovalAmount) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder2_lblTotalclaimApprovalAmt");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder2_lblTotalclaimApprovalAmt");
		}

		if(pic) {
			ds.TakeScreenshotOnImage("Amounts showing Wrong in the admin approval page ");
		}

		ds.idClick("ctl00_ContentPlaceHolder2_btn_save");
		ds.xClick("//button[normalize-space()='OK']");
		ds.idClick("ctl00_ContentPlaceHolder2_RblApr_1");

		Thread.sleep(3000);

		String Expected_ApplicationID=Application_User_Details.getRow(11).getCell(1).getStringCellValue();
		for(int a=1;a<=ds.xTotalRecords("//table[@id='tblrp']/tbody/tr");a++) {
			String id=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+a+"]/td[3]//td[1]/a");
			System.out.println(id);
			System.out.println(Expected_ApplicationID);
			if(id.equalsIgnoreCase(Expected_ApplicationID)) {
				ds.makeGreen("xpath", ("//table[@id='tblrp']/tbody/tr["+a+"]/td[3]"));
				Assert.assertTrue(true);
				break;
			}


		}




	}


	@Test(dependsOnMethods = "Admin_Claim_Application_Data_Validation",priority = 1)
	public static void Admin_Claim_Approval_Validation_After_Approval() throws Exception {

		DriverSetup ds = new DriverSetup();
		ClaimExcelFIleHandler ex= new ClaimExcelFIleHandler();
		ex.ClaimApplicationFileOpen();
		Sheet Admin_Claim_Approval=ex.ClaimApplicationGetSheet("Admin_Claim_Approval");
		Sheet Application_User_Details=ex.ClaimApplicationGetSheet("Application_User_Details");


		//// Click on the Approved Claim Application
		String Expected_ApplicationID=Application_User_Details.getRow(11).getCell(1).getStringCellValue();
		boolean recordFound=false;
		for(int a=1;a<=ds.xTotalRecords("//table[@id='tblrp']/tbody/tr");a++) {
			String id=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+a+"]/td[3]//td[1]/a");
			if(id.equalsIgnoreCase(Expected_ApplicationID)) {
				ds.makeGreen("xpath", ("//table[@id='tblrp']/tbody/tr["+a+"]/td[3]"));
				ds.xClick("//table[@id='tblrp']/tbody/tr["+a+"]/td[3]//td[1]/a");
				recordFound=true;
				break;
			}
		}

		if(recordFound) {
			////////// After Approval user data validation

			String Actual_Employee_Name =ds.idGetText("ctl00_ContentPlaceHolder2_lblEmp");
			String Actual_ContactNo =ds.idGetText("ctl00_ContentPlaceHolder2_txtcontact");
			String Actual_ApplicationDate =ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtappdate","value");
			String Actual_ApprovalDate =ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtaprdate","value");
			String Actual_Branch =ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtbranch","value");
			String Actual_Designation =ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtDesig","value");
			String Actual_EmailID	 =ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtemail","value");
			String Actual_Grade =ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtgrade","value");


			String Expected_Employee_Name =Application_User_Details.getRow(4).getCell(0).getStringCellValue();
			String Expected_ContactNo =Application_User_Details.getRow(4).getCell(17).getStringCellValue();
			String Expected_ApplicationDate =Application_User_Details.getRow(12).getCell(1).getStringCellValue();
			String Expected_ApprovalDate =Application_User_Details.getRow(14).getCell(1).getStringCellValue();
			String Expected_Branch =Application_User_Details.getRow(4).getCell(1).getStringCellValue();
			String Expected_Designation =Application_User_Details.getRow(4).getCell(6).getStringCellValue();
			String Expected_EmailID	 =Application_User_Details.getRow(4).getCell(18).getStringCellValue();
			String Expected_Grade =Application_User_Details.getRow(4).getCell(2).getStringCellValue();

			boolean pic=false;

			if(Actual_Employee_Name.contains(Expected_Employee_Name)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder2_lblEmp");
			}else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder2_lblEmp");
				pic=true;
			}

			if(Actual_ContactNo.equalsIgnoreCase(Expected_ContactNo)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder2_txtcontact");
			}else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder2_txtcontact");
				System.out.println("Expected:"+Expected_ContactNo);
				System.out.println("Actual:"+Actual_ContactNo);
				pic=true;
			}

			if(Actual_ApplicationDate.equalsIgnoreCase(Expected_ApplicationDate)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder2_txtappdate");
			}else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder2_txtappdate");
				System.out.println("Expected:"+Expected_ApplicationDate);
				System.out.println("Actual:"+Actual_ApplicationDate);
				pic=true;
			}

			if(Expected_ApprovalDate.equalsIgnoreCase(Actual_ApprovalDate)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder2_txtaprdate");
			}else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder2_txtaprdate");
				System.out.println("Expected:"+Expected_ApprovalDate);
				System.out.println("Actual:"+Actual_ApprovalDate);
				pic=true;
			}

			if(Actual_Branch.equalsIgnoreCase(Expected_Branch)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder2_txtbranch");
			}else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder2_txtbranch");
				System.out.println("Expected:"+Expected_Branch);
				System.out.println("Actual:"+Actual_Branch);
				pic=true;
			}

			if(Actual_Designation.equalsIgnoreCase(Expected_Designation)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder2_txtDesig");
			}else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder2_txtDesig");
				System.out.println("Expected:"+Expected_Designation);
				System.out.println("Actual:"+Actual_Designation);
				pic=true;
			}

			if(Actual_EmailID.equalsIgnoreCase(Expected_EmailID)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder2_txtemail");
			}else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder2_txtemail");
				System.out.println("Expected:"+Expected_EmailID);
				System.out.println("Actual:"+Actual_EmailID);
				pic=true;
			}

			if(Actual_Grade.equalsIgnoreCase(Expected_Grade)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder2_txtgrade");
			}else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder2_txtgrade");
				System.out.println("Expected:"+Actual_Grade);
				System.out.println("Actual:"+Expected_Grade);
				pic=true;
			}


			if(pic) {
				ds.TakeScreenshotOnImage("User details not matched as Expected After Claim Admin Approval");
			}

			//// Application data validation
			boolean Hide_Currency_in_Claim_Application_Setting = Admin_Claim_Application_Creation.Admin_Settings_Key_Values.get("Hide_Currency_in_Claim_Application");

			int Total_Table_Columns=ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr/th");
			int Total_Claim_Records=ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr/td[1]");
			int Total_Approved_Applications_records=(int)Admin_Claim_Approval.getRow(1).getCell(12).getNumericCellValue();

			String Actual_Date	="NA";
			String Actual_Expense_Type	="NA";
			String Actual_Kilometer	="NA";
			String Actual_Currency	="NA";
			String Actual_Exchange_Amount	="NA";
			String Actual_Total_Amount	="NA";
			String Actual_Approval_KM	="NA";
			String Actual_Approval_Amt	="NA";
			boolean Actual_Attachment	=false;
			String Actual_attachment	="NA";
			String Actual_Remarks	="NA";
			String Actual_Status	="NA";
			String Actual_Comments	="NA";



			String Expected_Date	="NA";
			String Expected_Expense_Type	="NA";
			String Expected_Kilometer	="0.00";
			String Expected_Currency	="NA";
			String Expected_Exchange_Amount	="NA";
			String Expected_Total_Amount	="NA";
			String Expected_Approval_KM	="NA";
			String Expected_Approval_Amt	="NA";
			boolean Expected_Attachment	=false;
			String Expected_Remarks	="NA";
			String Expected_Status	="NA";
			String Expected_Comments	="NA";


			for(int i=1; i<=Total_Claim_Records;i++) {
				Actual_Attachment	=false;

				if(Hide_Currency_in_Claim_Application_Setting) {

					if(Total_Table_Columns==12) {
						// Fuel Type
						Actual_Date	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[1]");
						Actual_Expense_Type	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[2]/span");
						Actual_Kilometer	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[3]");
						Actual_Currency	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[4]");
						Actual_Exchange_Amount	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[5]");
						Actual_Total_Amount	=(ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[6]"));
						Actual_Approval_KM	=(ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[7]/input","value"));
						Actual_Approval_Amt	=(ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[8]/input","value"));

						Actual_attachment	=ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[9]/a","class");
						if(Actual_attachment.equalsIgnoreCase("commonfile")) {
							Actual_Attachment=true;
						}

						Actual_Remarks	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[10]");
						Actual_Comments=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[11]/textarea");
						Actual_Status	=ds.xGetDrpSelectedOption("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[12]/select");


						for(int j=1;j<=Total_Approved_Applications_records;j++) {
							Expected_Expense_Type=Admin_Claim_Approval.getRow(j).getCell(1).getStringCellValue();
							if(Expected_Expense_Type.equalsIgnoreCase(Actual_Expense_Type)) {
								Expected_Date	=Admin_Claim_Approval.getRow(j).getCell(0).getStringCellValue();
								Expected_Kilometer	=Admin_Claim_Approval.getRow(j).getCell(2).getStringCellValue();
								Expected_Approval_KM=String.valueOf(Admin_Claim_Approval.getRow(j).getCell(6).getNumericCellValue());
								Expected_Currency	=Admin_Claim_Approval.getRow(j).getCell(3).getStringCellValue();
								Expected_Exchange_Amount	=Admin_Claim_Approval.getRow(j).getCell(4).getStringCellValue();
								Expected_Total_Amount	=String.valueOf((int)Admin_Claim_Approval.getRow(j).getCell(5).getNumericCellValue());
								Expected_Approval_Amt	=String.valueOf((int)Admin_Claim_Approval.getRow(j).getCell(7).getNumericCellValue());
								Expected_Attachment	=Admin_Claim_Approval.getRow(j).getCell(8).getBooleanCellValue();
								Expected_Remarks	=Admin_Claim_Approval.getRow(j).getCell(9).getStringCellValue();
								Expected_Comments =Admin_Claim_Approval.getRow(j).getCell(10).getStringCellValue();
								Expected_Status =Admin_Claim_Approval.getRow(j).getCell(11).getStringCellValue();


								if(!Expected_Date.equalsIgnoreCase(Actual_Date)) {
									System.out.println("Expected: "+Expected_Date);
									System.out.println("Actual: "+Actual_Date);
									ds.makeRed("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[1]") );
								}else{
									ds.makeGreen("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[1]") );
								}

								ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[2]"));


								if(!Expected_Kilometer.equalsIgnoreCase(Actual_Kilometer)) {
									System.out.println("Expected: "+Expected_Kilometer);
									System.out.println("Actual: "+Actual_Kilometer);
									ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[3]"));
								}else{
									ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[3]"));
								}


								if(!Expected_Currency.equalsIgnoreCase(Actual_Currency)) {
									System.out.println("Expected: "+Expected_Currency);
									System.out.println("Actual: "+Actual_Currency);
									ds.makeRed("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[4]") );
								}else{
									ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[4]"));
								}


								if(!Actual_Exchange_Amount.contains(Expected_Exchange_Amount)) {
									System.out.println("Expected: "+Expected_Exchange_Amount);
									System.out.println("Actual: "+Actual_Exchange_Amount);
									ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[5]"));
								}else{
									ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[5]"));
								}

								if(!(Actual_Total_Amount.contains(Expected_Total_Amount))) {
									System.out.println("Expected: "+Expected_Total_Amount);
									System.out.println("Actual: "+Actual_Total_Amount);
									ds.makeRed("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[6]") );
								}else{
									ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[6]"));
								}

								if(!(Actual_Approval_KM.contains(Expected_Approval_KM))) {
									System.out.println("Expected: "+Expected_Approval_KM);
									System.out.println("Actual: "+Actual_Approval_KM);
									ds.makeRed("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[7]") );
								}else{
									ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[7]"));
								}


								if(!(Actual_Approval_Amt.contains(Expected_Approval_Amt))) {
									System.out.println("Expected: "+Expected_Approval_Amt);
									System.out.println("Actual: "+Actual_Approval_Amt);
									ds.makeRed("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[8]") );
								}else{
									ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[8]"));
								}


								if(!Expected_Attachment==(Actual_Attachment)) {
									System.out.println("Expected: "+Expected_Attachment);
									System.out.println("Actual: "+Actual_Attachment);
									ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[9]"));
								}else{
									ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[9]"));
								}


								if(!Actual_Remarks.equalsIgnoreCase(Expected_Remarks)) {
									System.out.println("Expected: "+Expected_Remarks);
									System.out.println("Actual: "+Actual_Remarks);
									ds.makeRed("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[10]") );
								}else{
									ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[10]"));
								}


								if(!Expected_Comments.equalsIgnoreCase(Actual_Comments)) {
									System.out.println("Expected: "+Expected_Comments);
									System.out.println("Actual: "+Actual_Comments);
									ds.makeRed("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[11]") );
								}else{
									ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[11]"));
								}


								if(!Expected_Status.equalsIgnoreCase(Actual_Status)) {
									System.out.println("Expected: "+Expected_Status);
									System.out.println("Actual: "+Actual_Status);
									ds.makeRed("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[12]") );
								}else{
									ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[12]"));
								}

								break;
							}
						}
					}

					if(Total_Table_Columns==10 || Total_Table_Columns==11) {

						// Non fuel



						int Date_Column = 1;
						int Expense_Type_Column = 2;
						int Kilo_Meters_Column = 0;
						int Currency_Column = 3;
						int Exchange_Amount_Column = 4;
						int Total_Amount_Column = 5;
						int Approval_Amt_Column = 6;
						int Attachment_Column = 7;
						int Remarks_Column = 8;
						int Comments_Column = 9;
						int Status_Column = 10;

						if(Total_Table_Columns==11) {

							Kilo_Meters_Column = 3;
							ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Kilo_Meters_Column+"]"));
							Currency_Column = 4;
							Exchange_Amount_Column = 5;
							Total_Amount_Column = 6;
							Approval_Amt_Column = 7;
							Attachment_Column = 8;
							Remarks_Column = 9;
							Comments_Column = 10;
							Status_Column = 11;
						}
						Actual_Date	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Date_Column+"]");
						Actual_Expense_Type	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Expense_Type_Column+"]/span");
						Actual_Currency	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Currency_Column+"]");
						Actual_Exchange_Amount	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Exchange_Amount_Column+"]");
						Actual_Total_Amount	=(ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Total_Amount_Column+"]"));
						Actual_Approval_Amt	=(ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Approval_Amt_Column+"]/input[1]","value"));
						Actual_attachment	=ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Attachment_Column+"]/a","class");
						if(Actual_attachment.equalsIgnoreCase("commonfile")) {
							Actual_Attachment=true;
						}
						Actual_Remarks	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Remarks_Column+"]");
						Actual_Comments=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Comments_Column+"]/textarea");
						Actual_Status	=ds.xGetDrpSelectedOption("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Status_Column+"]/select");



						for(int j=1;j<=Total_Approved_Applications_records;j++) {
							Expected_Expense_Type=Admin_Claim_Approval.getRow(j).getCell(1).getStringCellValue();
							if(Expected_Expense_Type.equalsIgnoreCase(Actual_Expense_Type)) {
								Expected_Date	=Admin_Claim_Approval.getRow(j).getCell(0).getStringCellValue();
								Expected_Currency	=Admin_Claim_Approval.getRow(j).getCell(3).getStringCellValue();
								Expected_Exchange_Amount	=Admin_Claim_Approval.getRow(j).getCell(4).getStringCellValue();
								Expected_Total_Amount	=String.valueOf((int)(Admin_Claim_Approval.getRow(j).getCell(5).getNumericCellValue()));
								Expected_Approval_Amt	=String.valueOf((int)Admin_Claim_Approval.getRow(j).getCell(7).getNumericCellValue());
								Expected_Attachment	=Admin_Claim_Approval.getRow(j).getCell(8).getBooleanCellValue();
								Expected_Remarks	=Admin_Claim_Approval.getRow(j).getCell(9).getStringCellValue();
								Expected_Comments =Admin_Claim_Approval.getRow(j).getCell(10).getStringCellValue();
								Expected_Status =Admin_Claim_Approval.getRow(j).getCell(11).getStringCellValue();


								if(!Expected_Date.equalsIgnoreCase(Actual_Date)) {
									System.out.println("Expected: "+Expected_Date);
									System.out.println("Actual: "+Actual_Date);
									ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Date_Column+"]"));
								}else{
									ds.makeGreen("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Date_Column+"]") );
								}

								ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Expense_Type_Column+"]"));


								if(!Expected_Currency.equalsIgnoreCase(Actual_Currency)) {
									System.out.println("Expected: "+Expected_Currency);
									System.out.println("Actual: "+Actual_Currency);
									ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Currency_Column+"]"));
								}else{
									ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Currency_Column+"]"));
								}


								if(!Actual_Exchange_Amount.contains(Expected_Exchange_Amount)) {
									System.out.println("Expected: "+Expected_Exchange_Amount);
									System.out.println("Actual: "+Actual_Exchange_Amount);
									ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Exchange_Amount_Column+"]"));
								}else{
									ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Exchange_Amount_Column+"]"));
								}


								if(!(Actual_Total_Amount.contains(Expected_Total_Amount))) {
									System.out.println("Expected: "+Expected_Total_Amount);
									System.out.println("Actual: "+Actual_Total_Amount);
									ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Total_Amount_Column+"]"));
								}else{
									ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Total_Amount_Column+"]"));
								}

								if(!(Actual_Approval_Amt.contains(Expected_Approval_Amt))) {
									System.out.println("Expected: "+Expected_Approval_Amt);
									System.out.println("Actual: "+Actual_Approval_Amt);
									ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Approval_Amt_Column+"]"));
								}else{
									ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Approval_Amt_Column+"]"));
								}


								if(!Actual_Attachment==(Expected_Attachment)) {
									System.out.println("Expected: "+Expected_Attachment);
									System.out.println("Actual: "+Actual_Attachment);
									ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Attachment_Column+"]"));
								}else{
									ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Attachment_Column+"]"));
								}


								if(!Expected_Remarks.equalsIgnoreCase(Actual_Remarks)) {
									System.out.println("Expected: "+Expected_Remarks);
									System.out.println("Actual: "+Actual_Remarks);
									ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Remarks_Column+"]"));
								}else{
									ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Remarks_Column+"]"));
								}

								if(!Expected_Comments.equalsIgnoreCase(Actual_Comments)) {
									System.out.println("Expected: "+Expected_Comments);
									System.out.println("Actual: "+Actual_Comments);
									ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Comments_Column+"]"));
								}else{
									ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Comments_Column+"]"));
								}


								if(!Expected_Status.equalsIgnoreCase(Actual_Status)) {
									System.out.println("Expected: "+Expected_Status);
									System.out.println("Actual: "+Actual_Status);
									ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Status_Column+"]"));
								}else{
									ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Status_Column+"]"));
								}

								break;
							}
						}
					}
				}



				if(!Hide_Currency_in_Claim_Application_Setting) {

					if(Total_Table_Columns==8 ||Total_Table_Columns==9) {
						//Non Fuel Type

						int a=0;

						int Date_Column = 1;
						int Expense_Type_Column = 2;
						int Kilo_Meters_Column = 0+a;
						int Total_Amount_Column = 3+a;
						int Approval_Amt_Column = 4+a;
						int Attachment_Column = 5+a;
						int Remarks_Column = 6+a;
						int Comments_Column = 7+a;
						int Status_Column = 8+a;

						if(Total_Table_Columns==9) {
							a=1;
							Kilo_Meters_Column = 2+a;
							ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Kilo_Meters_Column+"]"));
							Total_Amount_Column = 3+a;
							Approval_Amt_Column = 4+a;
							Attachment_Column = 5+a;
							Remarks_Column = 6+a;
							Comments_Column = 7+a;
							Status_Column = 8+a;
						}

						Actual_Date	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Date_Column+"]");
						Actual_Expense_Type	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Expense_Type_Column+"]/span");
						Actual_Total_Amount	=(ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Total_Amount_Column+"]"));
						Actual_Approval_Amt	=(ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Approval_Amt_Column +"]/input[1]","value"));
						Actual_attachment	=ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Attachment_Column +"]/a","class");
						if(Actual_attachment.equalsIgnoreCase("commonfile")) {
							Actual_Attachment=true;
						}
						Actual_Remarks	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Remarks_Column +"]");
						Actual_Comments=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Comments_Column +"]/textarea");
						Actual_Status	=ds.xGetDrpSelectedOption("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Status_Column +"]/select");


						for(int j=1;j<=Total_Approved_Applications_records;j++) {
							Expected_Expense_Type=Admin_Claim_Approval.getRow(j).getCell(1).getStringCellValue();
							if(Expected_Expense_Type.equalsIgnoreCase(Actual_Expense_Type)) {
								Expected_Date	=Admin_Claim_Approval.getRow(j).getCell(0).getStringCellValue();
								Expected_Total_Amount	=String.valueOf((int)(Admin_Claim_Approval.getRow(j).getCell(5).getNumericCellValue()));
								Expected_Approval_Amt	=String.valueOf((int)Admin_Claim_Approval.getRow(j).getCell(7).getNumericCellValue());
								Expected_Attachment	=Admin_Claim_Approval.getRow(j).getCell(8).getBooleanCellValue();
								Expected_Remarks	=Admin_Claim_Approval.getRow(j).getCell(9).getStringCellValue();
								Expected_Comments =Admin_Claim_Approval.getRow(j).getCell(10).getStringCellValue();
								Expected_Status =Admin_Claim_Approval.getRow(j).getCell(11).getStringCellValue();


								if(!Expected_Date.equalsIgnoreCase(Actual_Date)) {
									System.out.println("Expected: "+Expected_Date);
									System.out.println("Actual: "+Actual_Date);
									ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[1]"));
								}else{
									ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[1]"));
								}

								ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Expense_Type_Column+"]"));


								if(!(Actual_Total_Amount.contains(Expected_Total_Amount))) {
									System.out.println("Expected: "+Expected_Total_Amount);
									System.out.println("Actual: "+Actual_Total_Amount);
									ds.makeRed("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Total_Amount_Column+"]"));
								}else{
									ds.makeGreen("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Total_Amount_Column+"]"));
								}


								if(!(Actual_Approval_Amt.contains(Expected_Approval_Amt))) {
									System.out.println("Expected: "+Expected_Approval_Amt);
									System.out.println("Actual: "+Actual_Approval_Amt);
									ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Approval_Amt_Column+"]"));
								}else{
									ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Approval_Amt_Column+"]"));
								}

								if(!Expected_Attachment==(Actual_Attachment)) {
									System.out.println("Expected: "+Expected_Attachment);
									System.out.println("Actual: "+Actual_Attachment);
									ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Attachment_Column +"]"));
								}else{
									ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Attachment_Column +"]"));
								}


								if(!Expected_Remarks.equalsIgnoreCase(Actual_Remarks)) {
									System.out.println("Expected: "+Expected_Remarks);
									System.out.println("Actual: "+Actual_Remarks);
									ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Remarks_Column +"]"));
								}else{
									ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Remarks_Column +"]"));
								}

								if(!Expected_Comments.equalsIgnoreCase(Actual_Comments)) {
									System.out.println("Expected: "+Expected_Comments);
									System.out.println("Actual: "+Actual_Comments);
									ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Comments_Column+"]"));
								}else{
									ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Comments_Column+"]"));
								}


								if(!Expected_Status.equalsIgnoreCase(Actual_Status)) {
									System.out.println("Expected: "+Expected_Status);
									System.out.println("Actual: "+Actual_Status);
									ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Status_Column+"]"));
								}else{
									ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Status_Column+"]"));
								}

								break;
							}
						}
					}


					if(Total_Table_Columns==10) {

						//  fuel Type
						Actual_Date	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[1]");
						Actual_Expense_Type	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[2]/span");
						Actual_Kilometer	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[3]");
						Actual_Total_Amount	=(ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[4]"));
						Actual_Approval_KM	=(ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[5]/input[1]","value"));
						Actual_Approval_Amt	=(ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[6]/input[1]","value"));
						Actual_attachment	=ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[7]/a","class");
						if(Actual_attachment.equalsIgnoreCase("commonfile")) {
							Actual_Attachment=true;
						}
						Actual_Remarks	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[8]");
						Actual_Comments=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[9]/textarea");
						Actual_Status	=ds.xGetDrpSelectedOption("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[10]/select");


						for(int j=1;j<=Total_Approved_Applications_records;j++) {
							Expected_Expense_Type=Admin_Claim_Approval.getRow(j).getCell(1).getStringCellValue();
							if(Expected_Expense_Type.equalsIgnoreCase(Actual_Expense_Type)) {
								Expected_Date	=Admin_Claim_Approval.getRow(j).getCell(0).getStringCellValue();
								Expected_Kilometer	=Admin_Claim_Approval.getRow(j).getCell(2).getStringCellValue();
								Expected_Total_Amount	=String.valueOf((int)(Admin_Claim_Approval.getRow(j).getCell(5).getNumericCellValue()));
								Expected_Approval_KM=String.valueOf(Admin_Claim_Approval.getRow(j).getCell(6).getNumericCellValue());
								Expected_Approval_Amt	=String.valueOf((int)Admin_Claim_Approval.getRow(j).getCell(7).getNumericCellValue());
								Expected_Attachment	=Admin_Claim_Approval.getRow(j).getCell(8).getBooleanCellValue();
								Expected_Remarks	=Admin_Claim_Approval.getRow(j).getCell(9).getStringCellValue();
								Expected_Comments =Admin_Claim_Approval.getRow(j).getCell(10).getStringCellValue();
								Expected_Status =Admin_Claim_Approval.getRow(j).getCell(11).getStringCellValue();



								if(!Expected_Date.equalsIgnoreCase(Actual_Date)) {
									System.out.println("Expected: "+Expected_Date);
									System.out.println("Actual: "+Actual_Date);
									ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[1]"));
								}else{
									ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[1]"));
								}

								ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[2]"));

								if(!Actual_Kilometer.equalsIgnoreCase(Expected_Kilometer)) {
									System.out.println("Expected: "+Expected_Kilometer);
									System.out.println("Actual: "+Actual_Kilometer);
									ds.makeRed("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[3]") );

								}else{
									ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[3]"));
								}


								if(!(Actual_Total_Amount.contains(Expected_Total_Amount))) {
									System.out.println("Expected: "+Expected_Total_Amount);
									System.out.println("Actual: "+Actual_Total_Amount);
									ds.makeRed("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[4]"));
								}else{
									ds.makeGreen("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[4]"));
								}


								if(!(Actual_Approval_KM.contains(Expected_Approval_KM))) {
									System.out.println("Expected: "+Expected_Approval_KM);
									System.out.println("Actual: "+Actual_Approval_KM);
									ds.makeRed("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[5]"));
								}else{
									ds.makeGreen("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[5]"));
								}


								if(!(Actual_Approval_Amt.contains(Expected_Approval_Amt))) {
									System.out.println("Expected: "+Expected_Approval_Amt);
									System.out.println("Actual: "+Actual_Approval_Amt);
									ds.makeRed("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[6]"));
								}else{
									ds.makeGreen("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[6]"));
								}


								if(!Expected_Attachment==(Actual_Attachment)) {
									System.out.println("Expected: "+Expected_Attachment);
									System.out.println("Actual: "+Actual_Attachment);
									ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[7]"));
								}else{
									ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[7]"));
								}


								if(!Expected_Remarks.equalsIgnoreCase(Actual_Remarks)) {
									System.out.println("Expected: "+Expected_Remarks);
									System.out.println("Actual: "+Actual_Remarks);
									ds.makeRed("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[8]") );
								}else{
									ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[8]"));
								}


								if(!Expected_Comments.equalsIgnoreCase(Actual_Comments)) {
									System.out.println("Expected: "+Expected_Comments);
									System.out.println("Actual: "+Actual_Comments);
									ds.makeRed("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[9]") );
								}else{
									ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[9]"));
								}



								if(!Expected_Status.equalsIgnoreCase(Actual_Status)) {
									System.out.println("Expected: "+Expected_Status);
									System.out.println("Actual: "+Actual_Status);
									ds.makeRed("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[10]") );
								}else{
									ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[10]"));
								}

								break;
							}
						}
					}
				}
			}
		}
		boolean pic=false;
		double ShowingApplicationAmount=Double.valueOf(ds.idGetText("ctl00_ContentPlaceHolder2_lblTotalclaimApplicationAmt"));
		double ShowingApprovalAmount=Double.valueOf(ds.idGetText("ctl00_ContentPlaceHolder2_lblTotalclaimApprovalAmt"));

		if(applicationCreatedTotalAmount==ShowingApplicationAmount) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder2_lblTotalclaimApplicationAmt");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder2_lblTotalclaimApplicationAmt");
		}

		if(applicationApprovedTotalAmount==ShowingApprovalAmount) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder2_lblTotalclaimApprovalAmt");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder2_lblTotalclaimApprovalAmt");
		}

		if(pic) {
			ds.TakeScreenshotOnImage("Amounts showing Wrong in the After admin approval verification page ");
		}
	}


}
