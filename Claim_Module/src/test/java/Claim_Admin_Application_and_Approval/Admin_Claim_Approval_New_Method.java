package Claim_Admin_Application_and_Approval;

import org.apache.poi.ss.usermodel.Sheet;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseSetup.DriverSetup;
import CommonClasses.ClaimExcelFIleHandler;

public class Admin_Claim_Approval_New_Method {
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
			Admin_Claim_Application_Creation_New_Method.Admin_Getting_Admin_Settings_Statuses();
		}

	}

	@Test(priority = 2)
	public static void Admin_Claim_Approval_Option_Selection() throws Exception {

		DriverSetup ds = new DriverSetup();

		ds.ImpWait(4);
		ds.xClick("//span[normalize-space()='Loan/Claim']");
		ds.xClick("//span[normalize-space()='Claim Details']");
		ds.xClick("//span[normalize-space()='Claim Approval']");


	}


	@Test(priority = 3)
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


	@Test(priority = 4)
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
	@Test(priority = 5)
	public static void Admin_Claim_Application_Data_Validation() throws Exception {
		DriverSetup ds = new DriverSetup();
		ClaimExcelFIleHandler ex= new ClaimExcelFIleHandler();
		ex.ClaimApplicationFileOpen();
		Sheet Saved_Claim_Application=ex.ClaimApplicationGetSheet("Saved_Claim_Application");
		Sheet Admin_Claim_Approval=ex.ClaimApplicationGetSheet("Admin_Claim_Approval");
		Sheet Claim_Application_Creation=ex.ClaimApplicationGetSheet("Claim_Application_Creation");
		Sheet Application_User_Details=ex.ClaimApplicationGetSheet("Application_User_Details");


		boolean Hide_Currency_in_Claim_Application_Setting = Admin_Claim_Application_Creation_New_Method.Admin_Settings_Key_Values.get("Hide_Currency_in_Claim_Application");
		//boolean Single_Claim_Type_allow_in_single_Claim_Application_Setting = Admin_Claim_Application_Creation.Admin_Settings_Key_Values.get("Single_Claim_Type_allow_in_single_Claim_Application");

		int Total_Table_Columns=ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr/th");
		int Total_Claim_Records=ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr/td[1]");
		int Total_Raw_Applications_records=(int)Claim_Application_Creation.getRow(2).getCell(1).getNumericCellValue();

		// Actual Data Variables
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


		// Expected data Variables
		String Expected_Date	="NA";
		String Expected_Expense_Type	="NA";
		String Expected_Kilometer	="0.00";
		String Expected_Currency	="NA";
		String Expected_Exchange_Amount	="NA";
		double Expected_Total_Amount	=0;
		double Expected_Amount	=0;
		double Expected_Approval_KM	=0;
		double Expected_Approval_Amt	=0;
		boolean Expected_Attachment	=false;
		String Expected_Remarks	="NA";
		String Expected_Status	="NA";
		double Claim_Max_Limit=0;

		// page side Column No
		int Date_Column_No	=0;
		int Expense_Type_Column_No	=0;
		int Kilometer_Column_No	=0;
		int Currency_Column_No	=0;
		int Exchange_Amount_Column_No	=0;
		int Total_Amount_Column_No	=0;
		int Approval_KM_Column_No=0;
		int Approval_Amt_Column_No	=0;
		int Attachment_Column_No	=0;
		int Remarks_Column_No	=0;
		int Comments_Column_No	=0;
		int Status_Column_No	=0;

		// page side Column Visibility

		boolean Kilometer_Column_Visibility	=false;
		boolean Currency_Column_Visibility	=false;
		boolean Exchange_Amount_Column_Visibility	=false;
		boolean Total_Amount_Column_Visibility	=false;
		boolean Approval_KM_Column_Visibility=false;
		boolean Approval_Amt_Column_Visibility	=false;



		// Allocation of Columns no
		for (int a=1;a<=Total_Table_Columns;a++) {
			String HeaderName=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr/th["+a+"]");

			if(HeaderName.equalsIgnoreCase("Date")) {
				Date_Column_No=a;
			}
			if(HeaderName.equalsIgnoreCase("Expense Type")) {
				Expense_Type_Column_No=a;
			}
			if(HeaderName.equalsIgnoreCase("Kilometer")) {
				Kilometer_Column_No=a;
				Kilometer_Column_Visibility=true;
			}
			if(HeaderName.equalsIgnoreCase("Currency")) {
				Currency_Column_No=a;
				Currency_Column_Visibility=true;
			}
			if(HeaderName.equalsIgnoreCase("Exchange Amount")) {
				Exchange_Amount_Column_No=a;
				Exchange_Amount_Column_Visibility=true;
			}
			if(HeaderName.equalsIgnoreCase("Total Amount")) {
				Total_Amount_Column_No=a;
				Total_Amount_Column_Visibility=true;
			}
			if(HeaderName.equalsIgnoreCase("Approval KM")) {
				Approval_KM_Column_No=a;
				Approval_KM_Column_Visibility=true;
			}
			if(HeaderName.contains("Approval Amt")) {
				Approval_Amt_Column_No=a;
				Approval_Amt_Column_Visibility=true;
			}
			if(HeaderName.equalsIgnoreCase("Attachment")) {
				Attachment_Column_No=a;
			}
			if(HeaderName.equalsIgnoreCase("Remarks")) {
				Remarks_Column_No=a;
			}
			if(HeaderName.equalsIgnoreCase("Comments")) {
				Comments_Column_No=a;
			}
			if(HeaderName.equalsIgnoreCase("Status")) {
				Status_Column_No=a;
			}

		}



		for(int i=1; i<=Total_Claim_Records;i++) {
			Actual_Attachment	=false;
			String Comments	="Comment "+i;

			Actual_Expense_Type	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Expense_Type_Column_No+"]/span");

			//// Validation Of Application Data
			for(int j=1;j<=Total_Claim_Records;j++) {
				Expected_Expense_Type=Saved_Claim_Application.getRow(j).getCell(1).getStringCellValue();
				boolean pic=false;
				if(Expected_Expense_Type.equalsIgnoreCase(Actual_Expense_Type)) {

					// Claim Type validation
					ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Expense_Type_Column_No+"]"));

					//Date Validation
					Actual_Date	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Date_Column_No+"]");
					Expected_Date	=Saved_Claim_Application.getRow(j).getCell(2).getStringCellValue();
					if(!Expected_Date.equalsIgnoreCase(Actual_Date)) {
						pic=true;
						ds.makeRed("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Date_Column_No+"]") );
					}else{
						ds.makeGreen("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Date_Column_No+"]") );
					}

					// KiloMeter validation
					if(Kilometer_Column_Visibility) {
						Actual_Kilometer=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Kilometer_Column_No+"]");
						Expected_Kilometer	=Saved_Claim_Application.getRow(j).getCell(3).getStringCellValue();
						if(!Expected_Kilometer.equalsIgnoreCase(Actual_Kilometer)) {
							pic=true;
							ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Kilometer_Column_No+"]"));
						}else{
							ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Kilometer_Column_No+"]"));
						}
					}

					// Currency Column validation
					if(Currency_Column_Visibility) {
						Actual_Currency	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Currency_Column_No+"]");
						Expected_Currency	=Saved_Claim_Application.getRow(j).getCell(5).getStringCellValue();
						if(!Expected_Currency.equalsIgnoreCase(Actual_Currency)) {
							pic=true;
							ds.makeRed("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Currency_Column_No+"]") );
						}else{
							ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Currency_Column_No+"]"));
						}
					}

					// Exchange Amount validation
					if(Exchange_Amount_Column_Visibility) {
						Actual_Exchange_Amount	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Exchange_Amount_Column_No+"]");
						Expected_Exchange_Amount	=Saved_Claim_Application.getRow(j).getCell(6).getStringCellValue();
						if(!Actual_Exchange_Amount.contains(Expected_Exchange_Amount)) {
							pic=true;
							ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Exchange_Amount_Column_No+"]"));
						}else{
							ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Exchange_Amount_Column_No+"]"));
						}
					}

					// Total Amount validation
					if(Total_Amount_Column_Visibility) {
						Actual_Total_Amount	=Double.valueOf(ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Total_Amount_Column_No+"]"));
						try {
							Expected_Total_Amount	=Double.valueOf(Saved_Claim_Application.getRow(j).getCell(7).getNumericCellValue());
							Expected_Amount	=Double.valueOf(Saved_Claim_Application.getRow(j).getCell(4).getNumericCellValue());
						} catch (Exception e) {
							Expected_Total_Amount	=Double.valueOf(Saved_Claim_Application.getRow(j).getCell(7).getStringCellValue());
							Expected_Amount	=Double.valueOf(Saved_Claim_Application.getRow(j).getCell(4).getStringCellValue());
						}

						if(!(Actual_Total_Amount==(Expected_Total_Amount) ||Actual_Total_Amount==(Expected_Amount))) {
							pic=true;
							ds.makeRed("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Total_Amount_Column_No+"]") );
						}else{
							ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Total_Amount_Column_No+"]"));
						}
					}

					// Attachment validation
					Actual_attachment	=ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Attachment_Column_No+"]/a","class");
					if(Actual_attachment.equalsIgnoreCase("commonfile")) {
						Actual_Attachment=true;
					}Expected_Attachment	=Saved_Claim_Application.getRow(j).getCell(8).getBooleanCellValue();
					if(!Expected_Attachment==(Actual_Attachment)) {
						pic=true;
						ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Attachment_Column_No+"]"));
					}else{
						ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Attachment_Column_No+"]"));
					}


					// Remarks validation
					Actual_Remarks	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Remarks_Column_No+"]");
					Expected_Remarks	=Saved_Claim_Application.getRow(j).getCell(9).getStringCellValue();
					if(!Expected_Remarks.equalsIgnoreCase(Actual_Remarks)) {
						pic=true;
						ds.makeRed("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Remarks_Column_No+"]") );
					}else{
						ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Remarks_Column_No+"]"));
					}


					// Taking ScreenShot if any data validation is fail
					if(pic) {
						ds.TakeScreenshotOnImage("Data not reflected Properly for "+Expected_Expense_Type);
					}


					////////// Getting the Expected Approval amounts data
					for(int k=1+3;k<=Total_Raw_Applications_records+3;k++) {
						Expected_Expense_Type=Claim_Application_Creation.getRow(k).getCell(0).getStringCellValue();
						if(Expected_Expense_Type.equalsIgnoreCase(Actual_Expense_Type)) {
							Expected_Approval_KM=Claim_Application_Creation.getRow(k).getCell(9).getNumericCellValue();
							Expected_Approval_Amt=Claim_Application_Creation.getRow(k).getCell(10).getNumericCellValue();
							Expected_Status=Claim_Application_Creation.getRow(k).getCell(8).getStringCellValue();
							Claim_Max_Limit=Claim_Application_Creation.getRow(k).getCell(11).getNumericCellValue();
							int Claim_Max_KiloMeter_Limit=0;
							int Rate_per_KM=0;
							int Claim_Min_KiloMeter_Limit=0;


							String	Claim_Type=Claim_Application_Creation.getRow(k).getCell(12).getStringCellValue();
							if(Claim_Type.contains("Fuel Claim")) {
								Claim_Max_KiloMeter_Limit=(int) Claim_Application_Creation.getRow(k).getCell(14).getNumericCellValue();
								Rate_per_KM=(int) Claim_Application_Creation.getRow(k).getCell(15).getNumericCellValue();
								Claim_Min_KiloMeter_Limit=(int) Claim_Application_Creation.getRow(k).getCell(13).getNumericCellValue();

							}


							// Approval KM selection
							//							if(Claim_Type.contains("Fuel Claim")) {
							//								if(Approval_KM_Column_Visibility) {
							//									if(!(Expected_Approval_KM==Actual_Approval_KM)) {
							//										int new_Amount=(int) (Expected_Approval_KM*Rate_per_KM);
							//
							//											driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Approval_KM_Column_No+"]/input[1]")).clear();
							//											try {
							//												String text=ds.GetAlertText();
							//												ds.acceptAlert();
							//												ds.TakeScreenshotOnImage("Showing Alert without Filling the KM Details for "+Actual_Expense_Type+" and Alert is "+text);
							//											} catch (Exception e) {		}
							//											ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Approval_KM_Column_No+"]/input[1]",String.valueOf(Expected_Approval_KM));
							//											try {
							//												String text=ds.GetAlertText();
							//												ds.acceptAlert();
							//												ds.TakeScreenshotOnImage("Showing Alert for "+Actual_Expense_Type+" and Alert is "+text);
							//											} catch (Exception e) {		}
							//
							//										if(new_Amount>Claim_Max_Limit || Expected_Approval_KM>Claim_Max_KiloMeter_Limit) {
							//											ds.acceptAlert();
							//										}
							//									}
							//								}
							//							}

							// Approval Amount Selection
							if(Approval_Amt_Column_Visibility) {
								if(!(Expected_Approval_Amt==Actual_Approval_Amt)) {
									driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Approval_Amt_Column_No+"]/input[1]")).clear();
									try {
										String text=ds.GetAlertText();
										ds.acceptAlert();
										ds.TakeScreenshotOnImage("Showing Alert without Filling the Amount Details for "+Actual_Expense_Type+" and Alert is "+text);
									} catch (Exception e) {		}
									ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Approval_Amt_Column_No+"]/input[1]",String.valueOf(Expected_Approval_Amt));
									if(Expected_Approval_Amt>Claim_Max_Limit) {
										try {
											 ds.acceptAlert();
										} catch (Exception e) {
										}
									}
									try {
										//if(Expected_Approval_Amt<Claim_Max_Limit) {
											String text=ds.GetAlertText();
											ds.acceptAlert();
											ds.TakeScreenshotOnImage("Claim Max Limit Failed for "+Actual_Expense_Type+" and Alert is "+text);
										//}
									} catch (Exception e) {		}
								}
							}

							// adding the Comment
							ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Comments_Column_No+"]/textarea", Comments);


							// Status Column Selection
							Actual_Status	=ds.xGetDrpSelectedOption("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Status_Column_No+"]/select");
							if(!Expected_Status.equalsIgnoreCase(Actual_Status)) {
								ds.xDropDownSelect("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Status_Column_No+"]/select",Expected_Status);
							}
						}
					}

					/// Getting the Details again to Store the Changed Data
					Actual_Date	=driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Date_Column_No+"]")).getText();

					Actual_Expense_Type	=driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Expense_Type_Column_No+"]/span")).getText();

					if(Kilometer_Column_Visibility) {
						Actual_Kilometer	=driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Kilometer_Column_No+"]")).getText();
					}
					if(Currency_Column_Visibility) {
						Actual_Currency	=driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Currency_Column_No+"]")).getText();
					}
					if(Exchange_Amount_Column_Visibility) {
						Actual_Exchange_Amount	=driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Exchange_Amount_Column_No+"]")).getText();
					}
					if(Total_Amount_Column_Visibility) {
						Actual_Total_Amount	=Double.valueOf(driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Total_Amount_Column_No+"]")).getText());
					}
					if(Approval_KM_Column_Visibility) {
						Actual_Approval_KM	=Double.valueOf(driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Approval_KM_Column_No+"]/input")).getAttribute("value"));
					}
					if(Approval_Amt_Column_Visibility) {
						Actual_Approval_Amt	=Double.valueOf(driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Approval_Amt_Column_No+"]/input")).getAttribute("value"));
					}
					Actual_attachment	=driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Attachment_Column_No+"]/a")).getAttribute("class");
					if(Actual_attachment.equalsIgnoreCase("commonfile")) {
						Actual_Attachment=true;
					}
					Actual_Remarks	=driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Remarks_Column_No+"]")).getText();

					Actual_Status	=ds.xGetDrpSelectedOption("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Status_Column_No+"]/select");

					applicationCreatedTotalAmount=applicationCreatedTotalAmount+Actual_Total_Amount;
					applicationApprovedTotalAmount=applicationApprovedTotalAmount+Actual_Approval_Amt;


					// Adding the Details in the Excel File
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

					Admin_Claim_Approval.getRow(1).createCell(13).setCellValue(applicationCreatedTotalAmount);
					Admin_Claim_Approval.getRow(1).createCell(14).setCellValue(applicationApprovedTotalAmount);



					break;
				}
			}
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

		Thread.sleep(1000);
		driver.findElement(By.id("ctl00_ContentPlaceHolder2_btn_save")).click();
		//ds.idClick("ctl00_ContentPlaceHolder2_btn_save");

		Thread.sleep(2000);
		try {


			String save_Message=ds.idGetText("swal2-title");

			if(save_Message.contains("Success")) {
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
			else {
				ds.TakeScreenshotOnImage("Unabel to save the Claim application in the admin side ");
				Assert.assertTrue(false);
			}
		}
		catch (Exception e) {
			ds.TakeScreenshotOnImage("Unabel to save the Claim application in the admin side ");
			Assert.assertTrue(false);
		}


	}


	@Test(priority = 6)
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
					int Total_Table_Columns=ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr/th");
					int Total_Claim_Records=ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr/td[1]");
					int Total_Approved_Applications_records=(int)Admin_Claim_Approval.getRow(1).getCell(12).getNumericCellValue();

					// Actual Data Variables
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
					String Actual_Comments;
					String Actual_Status	="NA";


					// Expected data Variables
					String Expected_Date	="NA";
					String Expected_Expense_Type	="NA";
					//double Expected_Amount	=0;
					String Expected_Kilometer	="0.00";
					String Expected_Currency	="NA";
					String Expected_Exchange_Amount	="NA";
					double Expected_Total_Amount	=0;
					double Expected_Approval_KM	=0;
					double Expected_Approval_Amt	=0;
					boolean Expected_Attachment	=false;
					String Expected_Remarks	="NA";
					String Expected_Comments;
					String Expected_Status	="NA";
				//	double Claim_Max_Limit=0;

					// page side Column No
					int Date_Column_No	=0;
					int Expense_Type_Column_No	=0;
					int Kilometer_Column_No	=0;
					int Currency_Column_No	=0;
					int Exchange_Amount_Column_No	=0;
					int Total_Amount_Column_No	=0;
					int Approval_KM_Column_No=0;
					int Approval_Amt_Column_No	=0;
					int Attachment_Column_No	=0;
					int Remarks_Column_No	=0;
					int Comments_Column_No	=0;
					int Status_Column_No	=0;

					// page side Column Visibility

					boolean Kilometer_Column_Visibility	=false;
					boolean Currency_Column_Visibility	=false;
					boolean Exchange_Amount_Column_Visibility	=false;
					boolean Total_Amount_Column_Visibility	=false;
					boolean Approval_KM_Column_Visibility=false;
					boolean Approval_Amt_Column_Visibility	=false;



					// Allocation of Columns no
					for (int a=1;a<=Total_Table_Columns;a++) {
						String HeaderName=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr/th["+a+"]");

						if(HeaderName.equalsIgnoreCase("Date")) {
							Date_Column_No=a;
						}
						if(HeaderName.equalsIgnoreCase("Expense Type")||HeaderName.equalsIgnoreCase("Claim Type")) {
							Expense_Type_Column_No=a;
						}
						if(HeaderName.equalsIgnoreCase("Kilometer")) {
							Kilometer_Column_No=a;
							Kilometer_Column_Visibility=true;
						}
						if(HeaderName.equalsIgnoreCase("Currency")) {
							Currency_Column_No=a;
							Currency_Column_Visibility=true;
						}
						if(HeaderName.equalsIgnoreCase("Exchange Amount")) {
							Exchange_Amount_Column_No=a;
							Exchange_Amount_Column_Visibility=true;
						}
						if(HeaderName.equalsIgnoreCase("Total Amount")) {
							Total_Amount_Column_No=a;
							Total_Amount_Column_Visibility=true;
						}
						if(HeaderName.equalsIgnoreCase("Approval KM")) {
							Approval_KM_Column_No=a;
							Approval_KM_Column_Visibility=true;
						}
						if(HeaderName.contains("Approval Amt")||HeaderName.contains("Approval Amount")) {
							Approval_Amt_Column_No=a;
							Approval_Amt_Column_Visibility=true;
						}
						if(HeaderName.equalsIgnoreCase("Attachment")) {
							Attachment_Column_No=a;
						}
						if(HeaderName.equalsIgnoreCase("Remarks")) {
							Remarks_Column_No=a;
						}
						if(HeaderName.equalsIgnoreCase("Comments")) {
							Comments_Column_No=a;
						}
						if(HeaderName.equalsIgnoreCase("Status")) {
							Status_Column_No=a;
						}

					}



					for(int i=1; i<=Total_Claim_Records;i++) {
						Actual_Attachment	=false;



						Actual_Date	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Date_Column_No+"]");
						Actual_Expense_Type	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Expense_Type_Column_No+"]/span");

						if(Kilometer_Column_Visibility) {
							Actual_Kilometer	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Kilometer_Column_No+"]");
						}

						if(Currency_Column_Visibility) {
							Actual_Currency	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Currency_Column_No+"]");
						}

						if(Exchange_Amount_Column_Visibility) {
							Actual_Exchange_Amount	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Exchange_Amount_Column_No+"]");
						}

						if(Total_Amount_Column_Visibility) {
							Actual_Total_Amount	=ds.getNumsFromStartingString((ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Total_Amount_Column_No+"]")));
						}

						if(Approval_KM_Column_Visibility) {
							Actual_Approval_KM	=ds.getNumsFromStartingString((ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Approval_KM_Column_No+"]/input","value")));
						}

						if(Approval_Amt_Column_Visibility) {
							Actual_Approval_Amt	=ds.getNumsFromStartingString((ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Approval_Amt_Column_No+"]/input","value")));
						}



						Actual_attachment	=ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Attachment_Column_No+"]/a","class");
						if(Actual_attachment.equalsIgnoreCase("commonfile")) {
							Actual_Attachment=true;
						}else{
							Actual_Attachment=false;
						}

						Actual_Remarks	=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Remarks_Column_No+"]");
						Actual_Comments=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Comments_Column_No+"]/textarea");
						Actual_Status	=ds.xGetDrpSelectedOption("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Status_Column_No+"]/select");


						for(int j=1;j<=Total_Approved_Applications_records;j++) {
							Expected_Expense_Type=Admin_Claim_Approval.getRow(j).getCell(1).getStringCellValue();
							if(Expected_Expense_Type.equalsIgnoreCase(Actual_Expense_Type)) {
								Expected_Date	=Admin_Claim_Approval.getRow(j).getCell(0).getStringCellValue();
								Expected_Attachment	=Admin_Claim_Approval.getRow(j).getCell(8).getBooleanCellValue();
								Expected_Remarks	=Admin_Claim_Approval.getRow(j).getCell(9).getStringCellValue();
								Expected_Comments =Admin_Claim_Approval.getRow(j).getCell(10).getStringCellValue();
								Expected_Status =Admin_Claim_Approval.getRow(j).getCell(11).getStringCellValue();


								if(!Expected_Date.equalsIgnoreCase(Actual_Date)) {
									System.out.println("Expected: "+Expected_Date);
									System.out.println("Actual: "+Actual_Date);
									ds.makeRed("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Date_Column_No+"]") );
								}else{
									ds.makeGreen("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Date_Column_No+"]") );
								}

								ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Expense_Type_Column_No+"]"));

								if(Kilometer_Column_Visibility) {
									Expected_Kilometer	=Admin_Claim_Approval.getRow(j).getCell(2).getStringCellValue();
									if(!Expected_Kilometer.equalsIgnoreCase(Actual_Kilometer)) {
										System.out.println("Expected: "+Expected_Kilometer);
										System.out.println("Actual: "+Actual_Kilometer);
										ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Kilometer_Column_No+"]"));
									}else{
										ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Kilometer_Column_No+"]"));
									}
								}

								if(Currency_Column_Visibility) {
									Expected_Currency	=Admin_Claim_Approval.getRow(j).getCell(3).getStringCellValue();
									if(!Expected_Currency.equalsIgnoreCase(Actual_Currency)) {
										System.out.println("Expected: "+Expected_Currency);
										System.out.println("Actual: "+Actual_Currency);
										ds.makeRed("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Currency_Column_No+"]") );
									}else{
										ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Currency_Column_No+"]"));
									}
								}





								if(Exchange_Amount_Column_Visibility) {
									Expected_Exchange_Amount	=Admin_Claim_Approval.getRow(j).getCell(4).getStringCellValue();
									if(!Actual_Exchange_Amount.contains(Expected_Exchange_Amount)) {
										System.out.println("Expected: "+Expected_Exchange_Amount);
										System.out.println("Actual: "+Actual_Exchange_Amount);
										ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Exchange_Amount_Column_No+"]"));
									}else{
										ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Exchange_Amount_Column_No+"]"));
									}
								}

								if(Total_Amount_Column_Visibility) {
									Expected_Total_Amount	=Admin_Claim_Approval.getRow(j).getCell(5).getNumericCellValue();
									if(!(Actual_Total_Amount==(Expected_Total_Amount))) {
										System.out.println("Expected: "+Expected_Total_Amount);
										System.out.println("Actual: "+Actual_Total_Amount);
										ds.makeRed("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Total_Amount_Column_No+"]") );
									}else{
										ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Total_Amount_Column_No+"]"));
									}
								}

								if(Approval_KM_Column_Visibility) {
									Expected_Approval_KM=Admin_Claim_Approval.getRow(j).getCell(6).getNumericCellValue();

									if(!(Actual_Approval_KM==(Expected_Approval_KM))) {
										System.out.println("Expected: "+Expected_Approval_KM);
										System.out.println("Actual: "+Actual_Approval_KM);
										ds.makeRed("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Approval_KM_Column_No+"]") );
									}else{
										ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Approval_KM_Column_No+"]"));
									}
								}

								if(Approval_Amt_Column_Visibility) {
									Expected_Approval_Amt	=Admin_Claim_Approval.getRow(j).getCell(7).getNumericCellValue();
									if(!(Actual_Approval_Amt==(Expected_Approval_Amt))) {
										System.out.println("Expected: "+Expected_Approval_Amt);
										System.out.println("Actual: "+Actual_Approval_Amt);
										ds.makeRed("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Approval_Amt_Column_No+"]") );
									}else{
										ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Approval_Amt_Column_No+"]"));
									}
								}


								if(!Expected_Attachment==(Actual_Attachment)) {
									System.out.println("Expected: "+Expected_Attachment);
									System.out.println("Actual: "+Actual_Attachment);
									ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Attachment_Column_No+"]"));
								}else{
									ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Attachment_Column_No+"]"));
								}


								if(!Actual_Remarks.equalsIgnoreCase(Expected_Remarks)) {
									System.out.println("Expected: "+Expected_Remarks);
									System.out.println("Actual: "+Actual_Remarks);
									ds.makeRed("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Remarks_Column_No+"]") );
								}else{
									ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Remarks_Column_No+"]"));
								}


								if(!Expected_Comments.equalsIgnoreCase(Actual_Comments)) {
									System.out.println("Expected: "+Expected_Comments);
									System.out.println("Actual: "+Actual_Comments);
									ds.makeRed("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Comments_Column_No+"]") );
								}else{
									ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Comments_Column_No+"]"));
								}


								if(!Expected_Status.equalsIgnoreCase(Actual_Status)) {
									System.out.println("Expected: "+Expected_Status);
									System.out.println("Actual: "+Actual_Status);
									ds.makeRed("xpath",("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Status_Column_No+"]") );
								}else{
									ds.makeGreen("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td["+Status_Column_No+"]"));
								}

								break;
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
				Total_Credit_Amounts_Calculation();

	}


	public static void Total_Credit_Amounts_Calculation() throws Exception {
		ClaimExcelFIleHandler ex= new ClaimExcelFIleHandler();
		ex.ClaimApplicationFileOpen();
		Sheet Admin_Claim_Approval=ex.ClaimApplicationGetSheet("Admin_Claim_Approval");
		Sheet Claim_Application_Creation=ex.ClaimApplicationGetSheet("Claim_Application_Creation");

		int Total_Effect_On_Salary_Reflect_Amount = 0;
		int Total_Effect_On_No_Salary_Reflect_Amount=0;
		int Total_Effect_On_Salary_Amount = 0;
		int Total_Effect_On_No_Salary_Amount=0;
		boolean Payment_Process=false;
		boolean Salary_Generation=false;


		Claim_Application_Creation.getRow(0).createCell(5).setCellValue(Payment_Process);
		Claim_Application_Creation.getRow(1).createCell(5).setCellValue(Salary_Generation);

		// Calculation Of Effect On salary Case
		int TotalClaimsInApplication=(int)Admin_Claim_Approval.getRow(1).getCell(12).getNumericCellValue();
		for(int a = 1;a<=TotalClaimsInApplication;a++) {
			String Claim_name_in_application=Admin_Claim_Approval.getRow(a).getCell(1).getStringCellValue();
			String ApplicationStatus=Admin_Claim_Approval.getRow(a).getCell(11).getStringCellValue();
			if(ApplicationStatus.equalsIgnoreCase("Approve")) {

				int Total_Raw_Claims=(int)Claim_Application_Creation.getRow(2).getCell(1).getNumericCellValue();
				for(int b=4;b<=Total_Raw_Claims+3;b++) {
					String Claim_name_in_Raw_application=Claim_Application_Creation.getRow(b).getCell(0).getStringCellValue();
					if(Claim_name_in_application.equalsIgnoreCase(Claim_name_in_Raw_application)) {

						boolean Allow_Claim_beyond_Maximum_Limit_with_Alert=Claim_Application_Creation.getRow(b).getCell(16).getBooleanCellValue();
						String Beyond_Maxlimit_Deduct_From_Salary=Claim_Application_Creation.getRow(b).getCell(17).getStringCellValue();
						boolean effect_on_Salary_Claim=Claim_Application_Creation.getRow(b).getCell(18).getBooleanCellValue();
						int Claim_max_limit=(int)Claim_Application_Creation.getRow(b).getCell(11).getNumericCellValue();
						int Approved_Total_Amount=(int)Admin_Claim_Approval.getRow(a).getCell(7).getNumericCellValue();


						if(effect_on_Salary_Claim) {
							Total_Effect_On_Salary_Amount=Total_Effect_On_Salary_Amount+Approved_Total_Amount;
							Salary_Generation=true;
						}else {
							Total_Effect_On_No_Salary_Amount=Total_Effect_On_No_Salary_Amount+Approved_Total_Amount;
							Payment_Process=true;
						}

						Claim_Application_Creation.getRow(0).createCell(5).setCellValue(Payment_Process);
						Claim_Application_Creation.getRow(1).createCell(5).setCellValue(Salary_Generation);


						if(Allow_Claim_beyond_Maximum_Limit_with_Alert) {

								if(effect_on_Salary_Claim && Beyond_Maxlimit_Deduct_From_Salary.equalsIgnoreCase("yes")) {
									if(Approved_Total_Amount>=Claim_max_limit) {
										Total_Effect_On_Salary_Reflect_Amount=Total_Effect_On_Salary_Reflect_Amount+Claim_max_limit;
									}else {
										Total_Effect_On_Salary_Reflect_Amount=Total_Effect_On_Salary_Reflect_Amount+Approved_Total_Amount;
									}
								}

								else
									if(effect_on_Salary_Claim && Beyond_Maxlimit_Deduct_From_Salary.equalsIgnoreCase("No")) {
										Total_Effect_On_Salary_Reflect_Amount=Total_Effect_On_Salary_Reflect_Amount+Approved_Total_Amount;
								}

								else
									if(!effect_on_Salary_Claim && Beyond_Maxlimit_Deduct_From_Salary.equalsIgnoreCase("yes")) {
										if(Approved_Total_Amount>=Claim_max_limit) {
											Total_Effect_On_No_Salary_Reflect_Amount=Total_Effect_On_No_Salary_Reflect_Amount+Claim_max_limit;
										}else {
											Total_Effect_On_No_Salary_Reflect_Amount=Total_Effect_On_No_Salary_Reflect_Amount+Approved_Total_Amount;
										}
								}

								else
									if(!effect_on_Salary_Claim && Beyond_Maxlimit_Deduct_From_Salary.equalsIgnoreCase("No")) {
										Total_Effect_On_No_Salary_Reflect_Amount=Total_Effect_On_No_Salary_Reflect_Amount+Approved_Total_Amount;
								}

						}else {
								if(effect_on_Salary_Claim) {
									Total_Effect_On_Salary_Reflect_Amount=Total_Effect_On_Salary_Reflect_Amount+Approved_Total_Amount;
								}else {
									Total_Effect_On_No_Salary_Reflect_Amount=Total_Effect_On_No_Salary_Reflect_Amount+Approved_Total_Amount;
								}
						}

						break;
					}
				}
			}

			System.out.println("Total_Effect_On_Salary_Amount To Be Credit On Salary "+Total_Effect_On_Salary_Reflect_Amount);
			System.out.println("Total_Effect_On_No_Salary_Amount "+Total_Effect_On_No_Salary_Reflect_Amount);
		}

		Admin_Claim_Approval.getRow(1).createCell(15).setCellValue(Total_Effect_On_Salary_Reflect_Amount);
		Admin_Claim_Approval.getRow(1).createCell(16).setCellValue(Total_Effect_On_No_Salary_Reflect_Amount);
		Admin_Claim_Approval.getRow(1).createCell(17).setCellValue(Total_Effect_On_Salary_Amount);
		Admin_Claim_Approval.getRow(1).createCell(18).setCellValue(Total_Effect_On_No_Salary_Amount);

		ex.ClaimApplicationFileWrite();
	}


}
