package Travel_Application;

import java.time.Duration;

import org.apache.poi.ss.usermodel.Sheet;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import BaseSetup.DriverSetup;
import CommonClasses.ExcelFIleHandler;

public class Travel_Application_Advance_Approval {
	static WebDriver driver = DriverSetup.driver;
	public static boolean Advance_Approval=false;

	public static void Admin_Login() throws Exception {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		ExcelFIleHandler af =new ExcelFIleHandler();
		af.AdminFileOpen();

		Sheet ud = af.AdminGetSheet("Admin_Settings_Data");

		String url = ud.getRow(1).getCell(1).getStringCellValue();
		String userName = ud.getRow(2).getCell(1).getStringCellValue();
		System.out.println(url);


		try {
			driver.get(url);
		} catch (Exception e) {
			driver.navigate().refresh();
		}

		try {
			driver.findElement(By.id("txtusename")).sendKeys(userName);
			driver.findElement(By.id("txtpassword")).sendKeys("ultimatixh4m5#");
			driver.findElement(By.id("btnlogin")).click();
		} catch (Exception e) {
			driver.navigate().refresh();
			driver.findElement(By.id("txtusename")).sendKeys(userName);
			driver.findElement(By.id("txtpassword")).sendKeys("ultimatixh4m5#");
			driver.findElement(By.id("btnlogin")).click();
		}

		String login = driver.findElement(By.id("ctl00_lbl_name")).getText();
		boolean Login = false;
		if (login.equalsIgnoreCase(userName)) {
			Login = true;
		}

		Assert.assertTrue(Login);
	}

	@Test(dependsOnMethods = "Admin_Login", priority = 1)
	public static void Travel_Account_Desk_Selection() throws Exception {
		DriverSetup ds = new DriverSetup();

		ds.xClick("//span[normalize-space()='Loan/Claim']");
		ds.xClick("//span[normalize-space()='Travel']");
		ds.xClick("//span[normalize-space()='Travel Account - Desk']");

	}

	@Test(dependsOnMethods = "Admin_Login", priority = 2)
	public static void Travel_Advance_Data_Validation_In_Table() throws Exception {
		DriverSetup ds = new DriverSetup();
		ExcelFIleHandler ex= new ExcelFIleHandler();
		Sheet emp= ex.TravelApplicationGetSheet("User_Details");

		try {
			ds.idClick("ctl00_ContentPlaceHolder3_btnshow_all");
		} catch (Exception e) {		}
		ds.ImpWait(5);

		int TotalAdvanceRecords=driver.findElements(By.xpath("//table[@id='tblrp']/tbody/tr/td[2]")).size()-1;
		String ApplicationID = emp.getRow(12).getCell(1).getStringCellValue();

		for(int i = 1;i<=TotalAdvanceRecords;i++) {
			String ExpectedApplicationID=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+(i+1)+"]/td[2]");
			if(ApplicationID.equalsIgnoreCase(ExpectedApplicationID)) {

				System.out.println("Expected Application ID: "+ApplicationID+" is Matched with Application ID :"+ExpectedApplicationID);
				ds.xClick("//table[@id='tblrp']/tbody/tr["+(i+1)+"]/td[2]/a");
			}

		}


	}

	@Test(dependsOnMethods = "Admin_Login", priority = 3)
	public static void Travel_Advance_User_Data_validation() {
		DriverSetup ds = new DriverSetup();
		SoftAssert softAssert = new SoftAssert();
		ExcelFIleHandler ex= new ExcelFIleHandler();
		Sheet emp= ex.TravelApplicationGetSheet("User_Details");

		int empRow = 4;

		String ExpectedEmployeeName = emp.getRow(empRow).getCell(0).getStringCellValue();
		String ExpectedBranch = emp.getRow(empRow).getCell(1).getStringCellValue();
		String ExpectedDesignation = emp.getRow(empRow).getCell(3).getStringCellValue();
		String ExpectedManager = emp.getRow(empRow).getCell(12).getStringCellValue();
		String ExpectedApplicationDate = emp.getRow(empRow).getCell(13).getStringCellValue();

		String ActualEmployeeName = ds.idGetText("ctl00_ContentPlaceHolder3_txtEmpName");
		String ActualBranch = ds.idDisDrp("ctl00_ContentPlaceHolder3_ddlBranch");
		String ActualDesignation = ds.idDisDrp("ctl00_ContentPlaceHolder3_ddlDesig");
		String ActualReportingManger = ds.idGetText("ctl00_ContentPlaceHolder3_ddlEmployeeSupervisor");
		String ActualApplicationDate = ds.IDGetAttriVal("ctl00_ContentPlaceHolder3_txt_AppDate", "value");

		if(ExpectedEmployeeName.equalsIgnoreCase(ActualEmployeeName)) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_txtEmpName");
		}else {
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_txtEmpName");
			softAssert.assertTrue(false);

		}

		if(ExpectedBranch.equalsIgnoreCase(ActualBranch)) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_ddlBranch");
		}else {
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_ddlBranch");
			softAssert.assertTrue(false);
		}

		if(ExpectedDesignation.equalsIgnoreCase(ActualDesignation)) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_ddlDesig");
		}else {
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_ddlDesig");
			softAssert.assertTrue(false);
		}

		if(ExpectedManager.equalsIgnoreCase(ActualReportingManger)) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_ddlEmployeeSupervisor");
		}else {
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_ddlEmployeeSupervisor");
			softAssert.assertTrue(false);
		}

		if(ExpectedApplicationDate.equalsIgnoreCase(ActualApplicationDate)) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_txt_AppDate");
		}else {
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_txt_AppDate");
			softAssert.assertTrue(false);
		}


	}

	@Test(dependsOnMethods = "Admin_Login", priority = 4)
	public static void Travel_Details_Validation() throws Exception {

		DriverSetup ds = new DriverSetup();
		ExcelFIleHandler ex = new ExcelFIleHandler();
		ex.AdminFileOpen();
		Sheet tr = ex.TravelApplicationGetSheet("Travel_Application");
		ds.ImpWait(5);

		// Getting the total travel details records was added by applicant in the travel
		// application
		int totalCreatedRecordsByApplicant = (int) tr.getRow(0).getCell(1).getNumericCellValue();

		if (totalCreatedRecordsByApplicant > 10) {
			totalCreatedRecordsByApplicant = 10;
		}

		// Checking the Admin specific travel settings was enabled or not
		boolean InternationalTravelEnabled = TravelAdminSettingsList.EnableInternationalTravel;
		boolean ReasonEnabled = TravelAdminSettingsList.HideShowReasonList;
		boolean ProjectEnabled = TravelAdminSettingsList.EnableProject;
		boolean InstructByEmployeeEnabled = TravelAdminSettingsList.EnableInstructByEmployeeColumninTravelApplication;

		Sheet Travel_Help_Desk = ex.TravelApplicationGetSheet("Travel_Help_Desk");

		int AprCountry = 0;
		int AprSONoFromToPlaceCell = 1;
		int AprFromState = 2;
		int AprFromCity = 3;
		int AprToState = 4;
		int AprToCity = 5;
		int AprReason = 6;
		int AprProject = 7;
		int AprPurpose_CompanyName = 8;
		int AprInstructBy = 9;
		int AprDepartureDate = 10;
		int AprPeriod = 11;
		int AprRemarks = 12;


		// Loop for checking the actual data in application web to Excel data expected
		for (int i = 1; i < totalCreatedRecordsByApplicant; i++) {

			int dataRow = i + 1;

			int CreateRow = i + 6;
			Travel_Help_Desk.createRow(CreateRow);

			String ExpectedCountry = null;
			String ExpectedReason = null;
			String ExpectedProject = null;
			String ExpectedInstructBy = null;

			String ActualCountry = null;
			String ActualReason = null;
			String ActualProject = null;
			String ActualInstructBy = null;

			// Expected Details
			String ExpectedSONoFromToPlace = tr.getRow(dataRow).getCell(1).getStringCellValue();
			String ExpectedFromState = tr.getRow(dataRow).getCell(2).getStringCellValue();
			String ExpectedFromCity = tr.getRow(dataRow).getCell(3).getStringCellValue();
			String ExpectedToState = tr.getRow(dataRow).getCell(4).getStringCellValue();
			String ExpectedToCity = tr.getRow(dataRow).getCell(5).getStringCellValue();
			String ExpectedPurposeCompanyName = tr.getRow(dataRow).getCell(8).getStringCellValue();
			String ExpectedDepartureDate = String.valueOf(tr.getRow(dataRow).getCell(10).getDateCellValue());
			String ExpectedPeriod = String.valueOf(tr.getRow(dataRow).getCell(11).getNumericCellValue());
			String ExpectedRemarks = tr.getRow(dataRow).getCell(12).getStringCellValue();

			if (i < 9) {

				int q = i + 1;

				// Actual Details //

				// ActualSONoFromToPlace
				String ActualSONoFromToPlace = ds.idGetText("ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_lblPlaceOfVisit");

				//ActualFromState
				String ActualFromState = null;
				try {
					ActualFromState = ds.idGetText("ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_lbl_From_State");
					Travel_Help_Desk.getRow(CreateRow).createCell(AprFromState).setCellValue(ActualFromState);
				} catch (Exception e) {
					Travel_Help_Desk.getRow(CreateRow).createCell(AprFromState).setCellValue("");
				}

				// ActualFromCity
				String ActualFromCity = null;
				try {
					ActualFromCity = ds.idGetText("ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_lbl_From_city");
					Travel_Help_Desk.getRow(CreateRow).createCell(AprFromCity).setCellValue(ActualFromCity);
				} catch (Exception e) {
					Travel_Help_Desk.getRow(CreateRow).createCell(AprFromCity).setCellValue("");
				}

				// ActualToState
				String ActualToState = ds.idGetText("ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_lblState");

				String ActualToCity = ds.idGetText("ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_lbl_city");
				String ActualPurposeCompanyName = ds
						.idGetText("ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_lblPurpose");
				String ActualDepartureDate = ds
						.idGetText("ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_lblDepatureDate");
				String ActualPeriod = ds
						.idGetText("ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_lblPeriod");
				String ActualRemarks = ds
						.idGetText("ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_lbl_Remarks");

				Travel_Help_Desk.getRow(CreateRow).createCell(AprSONoFromToPlaceCell).setCellValue(ActualSONoFromToPlace);
				Travel_Help_Desk.getRow(CreateRow).createCell(AprToState).setCellValue(ActualToState);
				Travel_Help_Desk.getRow(CreateRow).createCell(AprToCity).setCellValue(ActualToCity);
				Travel_Help_Desk.getRow(CreateRow).createCell(AprPurpose_CompanyName).setCellValue(ActualPurposeCompanyName);
				Travel_Help_Desk.getRow(CreateRow).createCell(AprDepartureDate).setCellValue(ActualDepartureDate);
				Travel_Help_Desk.getRow(CreateRow).createCell(AprPeriod).setCellValue(ActualPeriod);
				Travel_Help_Desk.getRow(CreateRow).createCell(AprRemarks).setCellValue(ActualRemarks);

				if (InternationalTravelEnabled) {
					ExpectedCountry = tr.getRow(dataRow).getCell(0).getStringCellValue();
					ActualCountry = ds.idGetText("");
					Travel_Help_Desk.getRow(CreateRow).createCell(AprCountry).setCellValue(ActualCountry);

					if (ExpectedCountry.equalsIgnoreCase(ActualCountry)) {
						ds.makeGreen("id", "");
					} else {
						ds.makeRed("id", "");
					}
				}

				if (ReasonEnabled) {
					ExpectedReason = tr.getRow(dataRow).getCell(6).getStringCellValue();
					ActualReason = ds.idGetText("ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_lblReason");
					Travel_Help_Desk.getRow(CreateRow).createCell(AprReason).setCellValue(ActualReason);

					if (ExpectedReason.equalsIgnoreCase(ActualReason)) {
						ds.makeGreen("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_lblReason");
					} else {
						ds.makeRed("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_lblReason");
					}
				}

				if (ProjectEnabled) {
					ExpectedProject = tr.getRow(dataRow).getCell(7).getStringCellValue();
					ActualProject = ds
							.idGetText("ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_lblprjectname");
					Travel_Help_Desk.getRow(CreateRow).createCell(AprProject).setCellValue(ActualProject);

					if (ExpectedProject.equalsIgnoreCase(ActualProject)) {
						ds.makeGreen("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_lblprjectname");
					} else {
						ds.makeRed("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_lblprjectname");
					}
				}

				if (InstructByEmployeeEnabled) {
					ExpectedInstructBy = tr.getRow(dataRow).getCell(9).getStringCellValue();
					ActualInstructBy = ds
							.idGetText("ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_lblInstructBy");
					Travel_Help_Desk.getRow(CreateRow).createCell(AprInstructBy).setCellValue(ActualInstructBy);

					if (ExpectedInstructBy.contains(ActualInstructBy)) {
						ds.makeGreen("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_lblInstructBy");
					} else {
						ds.makeRed("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_lblInstructBy");
					}
				}

				// ExpectedSONoFromToPlace
				if (ExpectedSONoFromToPlace.equalsIgnoreCase(ActualSONoFromToPlace)) {
					ds.makeGreen("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_lblPlaceOfVisit");
				} else {
					ds.makeRed("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_lblPlaceOfVisit");
				}

				// Comparing the data of From State
				try {
					if (ExpectedFromState.equalsIgnoreCase(ActualFromState)) {
						ds.makeGreen("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_lbl_From_State");
					} else {
						ds.makeRed("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_lbl_From_State");
					}
				} catch (Exception e) {
				}

				// Comparing the data of From City
				try {
					if (ExpectedFromCity.equalsIgnoreCase(ActualFromCity)) {
						ds.makeGreen("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_lbl_From_city");
					} else {
						ds.makeRed("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_lbl_From_city");
					}
				} catch (Exception e) {
				}

				// Comparing the data of To State
				if (ExpectedToState.equalsIgnoreCase(ActualToState)) {
					ds.makeGreen("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_lblState");
				} else {
					ds.makeRed("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_lblState");
				}

				// Comparing the data of To City
				if (ExpectedToCity.equalsIgnoreCase(ActualToCity)) {
					ds.makeGreen("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_lbl_city");
				} else {
					ds.makeRed("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_lbl_city");
				}

				// Comparing the data of Purpose/Company name
				if (ExpectedPurposeCompanyName.equalsIgnoreCase(ActualPurposeCompanyName)) {
					ds.makeGreen("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_lblPurpose");
				} else {
					ds.makeRed("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_lblPurpose");
				}

				// Comparing the data of Departure date
				if (ExpectedDepartureDate.equalsIgnoreCase(ActualDepartureDate)) {
					ds.makeGreen("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_lblDepatureDate");
				} else {
					ds.makeRed("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_lblDepatureDate");
				}

				// Comparing the data of Period
				if (ExpectedPeriod.equalsIgnoreCase(ActualPeriod)) {
					ds.makeGreen("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_lblPeriod");
				} else {
					ds.makeRed("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_lblPeriod");
				}

				// Comparing the data of Remarks
				if (ExpectedRemarks.equalsIgnoreCase(ActualRemarks)) {
					ds.makeGreen("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_lbl_Remarks");
				} else {
					ds.makeRed("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_lbl_Remarks");
				}

			}

			else {

				int q = i + 1;

				// Actual Details
				String ActualSONoFromToPlace = ds
						.idGetText("ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_lblPlaceOfVisit");
				String ActualFromState = null;
				try {
					ActualFromState = ds
							.idGetText("ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_lbl_From_State");
					Travel_Help_Desk.getRow(CreateRow).createCell(AprFromState).setCellValue(ActualFromState);
				} catch (Exception e) {
					Travel_Help_Desk.getRow(CreateRow).createCell(AprFromState).setCellValue("");
				}

				String ActualFromCity = null;
				try {
					ActualFromCity = ds
							.idGetText("ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_lbl_From_city");
					Travel_Help_Desk.getRow(CreateRow).createCell(AprFromCity).setCellValue(ActualFromCity);
				} catch (Exception e) {
					Travel_Help_Desk.getRow(CreateRow).createCell(AprFromCity).setCellValue("");
				}

				String ActualToState = ds.idGetText("ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_lblState");
				String ActualToCity = ds.idGetText("ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_lbl_city");
				String ActualPurposeCompanyName = ds
						.idGetText("ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_lblPurpose");
				String ActualDepartureDate = ds
						.idGetText("ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_lblDepatureDate");
				String ActualPeriod = ds.idGetText("ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_lblPeriod");
				String ActualRemarks = ds
						.idGetText("ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_lbl_Remarks");

				Travel_Help_Desk.getRow(CreateRow).createCell(AprSONoFromToPlaceCell).setCellValue(ActualSONoFromToPlace);
				Travel_Help_Desk.getRow(CreateRow).createCell(AprToState).setCellValue(ActualToState);
				Travel_Help_Desk.getRow(CreateRow).createCell(AprToCity).setCellValue(ActualToCity);
				Travel_Help_Desk.getRow(CreateRow).createCell(AprPurpose_CompanyName).setCellValue(ActualPurposeCompanyName);
				Travel_Help_Desk.getRow(CreateRow).createCell(AprDepartureDate).setCellValue(ActualDepartureDate);
				Travel_Help_Desk.getRow(CreateRow).createCell(AprPeriod).setCellValue(ActualPeriod);
				Travel_Help_Desk.getRow(CreateRow).createCell(AprRemarks).setCellValue(ActualRemarks);

				if (InternationalTravelEnabled) {
					ExpectedCountry = tr.getRow(dataRow).getCell(0).getStringCellValue();
					ActualCountry = ds.idGetText("");
					Travel_Help_Desk.getRow(CreateRow).createCell(AprCountry).setCellValue(ActualCountry);

					if (ExpectedCountry.equalsIgnoreCase(ActualCountry)) {
						ds.makeGreen("id", "");
					} else {
						ds.makeRed("id", "");
					}
				}

				if (ReasonEnabled) {
					ExpectedReason = tr.getRow(dataRow).getCell(6).getStringCellValue();
					ActualReason = ds.idGetText("ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_lblReason");
					Travel_Help_Desk.getRow(CreateRow).createCell(AprReason).setCellValue(ActualReason);

					if (ExpectedReason.equalsIgnoreCase(ActualReason)) {
						ds.makeGreen("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_lblReason");
					} else {
						ds.makeRed("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_lblReason");
					}
				}

				if (ProjectEnabled) {
					ExpectedProject = tr.getRow(dataRow).getCell(7).getStringCellValue();
					ActualProject = ds
							.idGetText("ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_lblprjectname");
					Travel_Help_Desk.getRow(CreateRow).createCell(AprProject).setCellValue(ActualProject);

					if (ExpectedProject.equalsIgnoreCase(ActualProject)) {
						ds.makeGreen("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_lblprjectname");
					} else {
						ds.makeRed("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_lblprjectname");
					}
				}

				if (InstructByEmployeeEnabled) {
					ExpectedInstructBy = tr.getRow(dataRow).getCell(9).getStringCellValue();
					ActualInstructBy = ds
							.idGetText("ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_lblInstructBy");
					Travel_Help_Desk.getRow(CreateRow).createCell(AprInstructBy).setCellValue(ActualInstructBy);

					if (ExpectedInstructBy.contains(ActualInstructBy)) {
						ds.makeGreen("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_lblInstructBy");
					} else {
						ds.makeRed("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_lblInstructBy");
					}
				}

				// ExpectedSONoFromToPlace
				if (ExpectedSONoFromToPlace.equalsIgnoreCase(ActualSONoFromToPlace)) {
					ds.makeGreen("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_lblPlaceOfVisit");
				} else {
					ds.makeRed("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_lblPlaceOfVisit");
				}

				// Comparing the data of From State
				try {
					if (ExpectedFromState.equalsIgnoreCase(ActualFromState)) {
						ds.makeGreen("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_lbl_From_State");
					} else {
						ds.makeRed("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_lbl_From_State");
					}
				} catch (Exception e) {
				}

				// Comparing the data of From City
				try {
					if (ExpectedFromCity.equalsIgnoreCase(ActualFromCity)) {
						ds.makeGreen("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_lbl_From_city");
					} else {
						ds.makeRed("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_lbl_From_city");
					}
				} catch (Exception e) {
				}

				// Comparing the data of To State
				if (ExpectedToState.equalsIgnoreCase(ActualToState)) {
					ds.makeGreen("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_lblState");
				} else {
					ds.makeRed("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_lblState");
				}

				// Comparing the data of To City
				if (ExpectedToCity.equalsIgnoreCase(ActualToCity)) {
					ds.makeGreen("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_lbl_city");
				} else {
					ds.makeRed("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_lbl_city");
				}

				// Comparing the data of Purpose/Company name
				if (ExpectedPurposeCompanyName.equalsIgnoreCase(ActualPurposeCompanyName)) {
					ds.makeGreen("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_lblPurpose");
				} else {
					ds.makeRed("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_lblPurpose");
				}

				// Comparing the data of Departure date
				if (ExpectedDepartureDate.equalsIgnoreCase(ActualDepartureDate)) {
					ds.makeGreen("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_lblDepatureDate");
				} else {
					ds.makeRed("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_lblDepatureDate");
				}

				// Comparing the data of Period
				if (ExpectedPeriod.equalsIgnoreCase(ActualPeriod)) {
					ds.makeGreen("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_lblPeriod");
				} else {
					ds.makeRed("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_lblPeriod");
				}

				// Comparing the data of Remarks
				if (ExpectedRemarks.equalsIgnoreCase(ActualRemarks)) {
					ds.makeGreen("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_lbl_Remarks");
				} else {
					ds.makeRed("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_lbl_Remarks");
				}

			}
			ex.TravelApplicationFileWrite();
		}
	}

	@Test(dependsOnMethods = "Admin_Login", priority = 5)
	public static void Travel_Other_details_Module_validation() throws Exception {

		DriverSetup ds = new DriverSetup();
		ExcelFIleHandler ex = new ExcelFIleHandler();
		Sheet tr = ex.TravelApplicationGetSheet("Travel_Application");
		ds.ImpWait(5);

		ds.idClick("ctl00_ContentPlaceHolder3_DivOtherDtl");

		// Getting the total travel details records was added by applicant in the travel
		// application
		int totalOtherRecordsCreatedByApplicant = (int) tr.getRow(17).getCell(1).getNumericCellValue();

		boolean EnableCheckoutDateOptioninTravelApplication = TravelAdminSettingsList.EnableCheckoutDateOptioninTravelApplication;

		int ModeCell = 0;
		int FromDateCell = 1;
		int ToDateCell = 2;
		int FromTimeCell = 3;
		int ToTimeCell = 4;
		int DescriptionCell = 5;
		int AmountCell = 6;
		int SelfPayCell = 7;
		int AddBookingDetailsCell = 8;

		int FromPlace_PickUpAddress_HotelNameCell = 10;
		int ToPlace_DropAddress_HotelCityCell = 11;
		int Description_Route_NameCell = 12;
		int HotelCheckOutDateCell = 12;
		int VehicelNo_HotelBillNo_BillNoCell = 13;
		int CabNoOfPessengersCell = 14;
		int CabBookingDateCell = 15;
		int CabPickUpTimeCell = 16;

		SoftAssert softAssert = new SoftAssert();

		Sheet Travel_Help_Desk = ex.TravelApplicationGetSheet("Travel_Help_Desk");


		for (int i = 1; i <= totalOtherRecordsCreatedByApplicant; i++) {

			int CreateRow = i + 22;
			Travel_Help_Desk.createRow(CreateRow);

			int row = i + 18;
			int q = i + 1;

			String ExpectedMode = tr.getRow(row).getCell(ModeCell).getStringCellValue();
			String ExpectedFromDate = String.valueOf(tr.getRow(row).getCell(FromDateCell).getDateCellValue());
			String ExpectedFromTime = String.valueOf(tr.getRow(row).getCell(FromTimeCell).getLocalDateTimeCellValue());
			String ExpectedDescription = tr.getRow(row).getCell(DescriptionCell).getStringCellValue();
			String ExpectedAmount = String.valueOf(tr.getRow(row).getCell(AmountCell).getNumericCellValue());
			String ExpectedSelfPay = String.valueOf((int) tr.getRow(row).getCell(SelfPayCell).getNumericCellValue());
			String ExpectedToDate = null;
			String ExpectedToTime = null;

			String ActualMode = null;
			String ActualFromDate = null;
			String ActualFromTime = null;
			String ActualDescription = null;
			String ActualAmount = null;
			String ActualSelfPay = null;
			String ActualToDate = null;
			String ActualToTime = null;

			int AddBookingDetails = (int) tr.getRow(row).getCell(AddBookingDetailsCell).getNumericCellValue();

			if (i < 9) {

				if (EnableCheckoutDateOptioninTravelApplication) {

					ExpectedToDate = String.valueOf(tr.getRow(row).getCell(ToDateCell).getDateCellValue());
					ExpectedToTime = String.valueOf(tr.getRow(row).getCell(ToTimeCell).getLocalDateTimeCellValue());

					ActualToDate = ds.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_lblExpdata_to_Date");
					ActualToTime = ds.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_lbl_to_Time");

					Travel_Help_Desk.getRow(CreateRow).createCell(ToDateCell).setCellValue(ActualToDate);
					Travel_Help_Desk.getRow(CreateRow).createCell(ToTimeCell).setCellValue(ExpectedToTime);

					if (ActualToDate.equalsIgnoreCase(ExpectedToDate)) {
						ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_lblExpdata_to_Date");
					} else {
						ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_lblExpdata_to_Date");
						softAssert.assertTrue(false);
					}

					if (ActualToTime.equalsIgnoreCase(ExpectedToTime)) {
						ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_lbl_to_Time");
					} else {
						ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_lbl_to_Time");
						softAssert.assertTrue(false);
					}

				}

				ActualMode = ds.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_lblExpdata_Other");
				ActualFromDate = ds.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_lblExpdata_For_Date");

				ActualFromTime = ds.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_lbl_From_Time");

				ActualDescription = ds.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_lbl_Description");
				ActualAmount = ds.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_lbl_Amount");

				ActualSelfPay = ds.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_lbl_self_pay");

				Travel_Help_Desk.getRow(CreateRow).createCell(ModeCell).setCellValue(ActualMode);
				Travel_Help_Desk.getRow(CreateRow).createCell(FromDateCell).setCellValue(ActualFromDate);
				Travel_Help_Desk.getRow(CreateRow).createCell(FromTimeCell).setCellValue(ActualFromTime);
				Travel_Help_Desk.getRow(CreateRow).createCell(DescriptionCell).setCellValue(ActualDescription);
				Travel_Help_Desk.getRow(CreateRow).createCell(AmountCell).setCellValue(ActualAmount);
				Travel_Help_Desk.getRow(CreateRow).createCell(SelfPayCell).setCellValue(ActualSelfPay);

				if (ActualMode.equalsIgnoreCase(ExpectedMode)) {
					ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_lblExpdata_Other");
				} else {
					ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_lblExpdata_Other");
					softAssert.assertTrue(false);
				}

				if (ActualFromDate.equalsIgnoreCase(ExpectedFromDate)) {
					ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_lblExpdata_For_Date");
				} else {
					ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_lblExpdata_For_Date");
					softAssert.assertTrue(false);
				}

				if (ActualFromTime.equalsIgnoreCase(ExpectedFromTime)) {
					ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_lbl_From_Time");
				} else {
					ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_lbl_From_Time");
					softAssert.assertTrue(false);
				}

				if (ActualDescription.equalsIgnoreCase(ExpectedDescription)) {
					ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_lbl_Description");
				} else {
					ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_lbl_Description");
					softAssert.assertTrue(false);
				}

				if (ActualAmount.equalsIgnoreCase(ExpectedAmount)) {
					ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_lbl_Amount");
				} else {
					ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_lbl_Amount");
					softAssert.assertTrue(false);
				}

				if (ActualSelfPay.equalsIgnoreCase(ExpectedSelfPay)) {
					ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_lbl_self_pay");
				} else {
					ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_lbl_self_pay");
					softAssert.assertTrue(false);
				}

				if (AddBookingDetails == 1) {

					Sheet tm = ex.AdminGetSheet("Travel_Mode_Name");
					String ModeType = null;
					for (int k = 1; k < tm.getLastRowNum(); k++) {

						int j = k + 18;

						String Mode = tm.getRow(j).getCell(0).getStringCellValue();

						// Getting Mode type from admin master
						if (Mode.equalsIgnoreCase(ActualMode)) {
							ModeType = tm.getRow(j).getCell(2).getStringCellValue();
						}

						String Expected_FromPlace_PickUpAddress_HotelName = tr.getRow(j).getCell(10)
								.getStringCellValue();

						String Expected_ToPlace_DropAddress_HotelCity = tr.getRow(j).getCell(11).getStringCellValue();

						String Expected_Description_Route_Name = tr.getRow(j).getCell(12).getStringCellValue();

						String Expected_HotelCheckOutDate = ds
								.DateToString(tr.getRow(j).getCell(12).getDateCellValue());

						String Expected_VehicelNo_HotelBillNo_BillNo = tr.getRow(j).getCell(13).getStringCellValue();

						String Expected_CabNoOfPessengers = String
								.valueOf((int) tr.getRow(j).getCell(14).getNumericCellValue());

						String Expected_CabBookingDate = ds.DateToString(tr.getRow(j).getCell(15).getDateCellValue());

						String Expected_CabPickUpTime = String
								.valueOf(tr.getRow(j).getCell(16).getLocalDateTimeCellValue());

						if (ModeType.equalsIgnoreCase("Auto")) {

							String Actual_FromPlace_PickUpAddress_HotelName = ds
									.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
											+ "_rpModeDetails_ctl00_lblFromOther");
							if (Actual_FromPlace_PickUpAddress_HotelName
									.equalsIgnoreCase(Expected_FromPlace_PickUpAddress_HotelName)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblFromOther");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblFromOther");
								softAssert.assertTrue(false);
							}

							String Actual_ToPlace_DropAddress_HotelCity = ds.idGetText(
									"ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_rpModeDetails_ctl00_lblToOther");
							if (Actual_ToPlace_DropAddress_HotelCity
									.equalsIgnoreCase(Expected_ToPlace_DropAddress_HotelCity)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblToOther");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblToOther");
								softAssert.assertTrue(false);
							}

							String Actual_VehicelNo_HotelBillNo_BillNo = ds.idGetText(
									"ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_rpModeDetails_ctl00_lblModeNo");
							if (Actual_VehicelNo_HotelBillNo_BillNo
									.equalsIgnoreCase(Expected_VehicelNo_HotelBillNo_BillNo)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblModeNo");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblModeNo");
								softAssert.assertTrue(false);
							}

							String Actual_Description_Route_Name = ds
									.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
											+ "_rpModeDetails_ctl00_lblDescription");
							if (Actual_Description_Route_Name.equalsIgnoreCase(Expected_Description_Route_Name)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblDescription");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblDescription");
								softAssert.assertTrue(false);
							}

							Travel_Help_Desk.getRow(CreateRow).createCell(FromPlace_PickUpAddress_HotelNameCell)
									.setCellValue(Actual_FromPlace_PickUpAddress_HotelName);
							Travel_Help_Desk.getRow(CreateRow).createCell(ToPlace_DropAddress_HotelCityCell)
									.setCellValue(Actual_ToPlace_DropAddress_HotelCity);
							Travel_Help_Desk.getRow(CreateRow).createCell(VehicelNo_HotelBillNo_BillNoCell)
									.setCellValue(Actual_VehicelNo_HotelBillNo_BillNo);
							Travel_Help_Desk.getRow(CreateRow).createCell(Description_Route_NameCell)
									.setCellValue(Actual_Description_Route_Name);

						}

						else if (ModeType.equalsIgnoreCase("Bus")) {

							String Actual_FromPlace_PickUpAddress_HotelName = ds.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_rpModeDetails_ctl00_lblFromOther");
							if (Actual_FromPlace_PickUpAddress_HotelName.equalsIgnoreCase(Expected_FromPlace_PickUpAddress_HotelName)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblFromOther");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q	+ "_rpModeDetails_ctl00_lblFromOther");
								softAssert.assertTrue(false);
							}

							String Actual_ToPlace_DropAddress_HotelCity = ds.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_rpModeDetails_ctl00_lblToOther");
							if (Actual_ToPlace_DropAddress_HotelCity.equalsIgnoreCase(Expected_ToPlace_DropAddress_HotelCity)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblToOther");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblToOther");
								softAssert.assertTrue(false);
							}

							String Actual_VehicelNo_HotelBillNo_BillNo = ds.idGetText(
									"ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_rpModeDetails_ctl00_lblModeNo");
							if (Actual_VehicelNo_HotelBillNo_BillNo
									.equalsIgnoreCase(Expected_VehicelNo_HotelBillNo_BillNo)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblModeNo");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblModeNo");
								softAssert.assertTrue(false);
							}

							String Actual_Description_Route_Name = ds
									.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
											+ "_rpModeDetails_ctl00_lblModeName");
							if (Actual_Description_Route_Name.equalsIgnoreCase(Expected_Description_Route_Name)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblModeName");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblModeName");
								softAssert.assertTrue(false);
							}

							Travel_Help_Desk.getRow(CreateRow).createCell(FromPlace_PickUpAddress_HotelNameCell)
									.setCellValue(Actual_FromPlace_PickUpAddress_HotelName);
							Travel_Help_Desk.getRow(CreateRow).createCell(ToPlace_DropAddress_HotelCityCell)
									.setCellValue(Actual_ToPlace_DropAddress_HotelCity);
							Travel_Help_Desk.getRow(CreateRow).createCell(VehicelNo_HotelBillNo_BillNoCell)
									.setCellValue(Actual_VehicelNo_HotelBillNo_BillNo);
							Travel_Help_Desk.getRow(CreateRow).createCell(Description_Route_NameCell)
									.setCellValue(Actual_Description_Route_Name);

						}

						else if (ModeType.equalsIgnoreCase("Car/Cab")) {

							String Actual_FromPlace_PickUpAddress_HotelName = ds
									.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
											+ "_rpModeDetails_ctl00_lblCabPickupAddress");
							if (Actual_FromPlace_PickUpAddress_HotelName
									.equalsIgnoreCase(Expected_FromPlace_PickUpAddress_HotelName)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblCabPickupAddress");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblCabPickupAddress");
								softAssert.assertTrue(false);
							}

							String Actual_ToPlace_DropAddress_HotelCity = ds
									.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
											+ "_rpModeDetails_ctl00_lblCabDropAddress");
							if (Actual_ToPlace_DropAddress_HotelCity
									.equalsIgnoreCase(Expected_ToPlace_DropAddress_HotelCity)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblCabDropAddress");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblCabDropAddress");
								softAssert.assertTrue(false);
							}

							String Actual_CabNoOfPessengers = ds.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl0"
									+ q + "_rpModeDetails_ctl00_lblCabNoPess");
							if (Actual_CabNoOfPessengers.equalsIgnoreCase(Expected_CabNoOfPessengers)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblCabNoPess");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblCabNoPess");
								softAssert.assertTrue(false);
							}

							String Actual_CabBookingDate = ds.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
									+ "_rpModeDetails_ctl00_lblCabBookDate");
							if (Actual_CabBookingDate.equalsIgnoreCase(Expected_CabBookingDate)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblCabBookDate");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblCabBookDate");
								softAssert.assertTrue(false);
							}

							String Actual_CabPickUpTime = ds.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
									+ "_rpModeDetails_ctl00_lblCabPickupTime");
							if (Actual_CabPickUpTime.equalsIgnoreCase(Expected_CabPickUpTime)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblCabPickupTime");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblCabPickupTime");
								softAssert.assertTrue(false);
							}

							Travel_Help_Desk.getRow(CreateRow).createCell(FromPlace_PickUpAddress_HotelNameCell)
									.setCellValue(Actual_FromPlace_PickUpAddress_HotelName);
							Travel_Help_Desk.getRow(CreateRow).createCell(ToPlace_DropAddress_HotelCityCell)
									.setCellValue(Actual_ToPlace_DropAddress_HotelCity);
							Travel_Help_Desk.getRow(CreateRow).createCell(CabNoOfPessengersCell)
									.setCellValue(Actual_CabNoOfPessengers);
							Travel_Help_Desk.getRow(CreateRow).createCell(CabBookingDateCell)
									.setCellValue(Actual_CabBookingDate);
							Travel_Help_Desk.getRow(CreateRow).createCell(CabPickUpTimeCell).setCellValue(Actual_CabPickUpTime);

						}

						else if (ModeType.equalsIgnoreCase("Flight")) {

							String Actual_FromPlace_PickUpAddress_HotelName = ds
									.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
											+ "_rpModeDetails_ctl00_lblFromOther");
							if (Actual_FromPlace_PickUpAddress_HotelName
									.equalsIgnoreCase(Expected_FromPlace_PickUpAddress_HotelName)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblFromOther");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblFromOther");
								softAssert.assertTrue(false);
							}

							String Actual_ToPlace_DropAddress_HotelCity = ds.idGetText(
									"ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_rpModeDetails_ctl00_lblToOther");
							if (Actual_ToPlace_DropAddress_HotelCity
									.equalsIgnoreCase(Expected_ToPlace_DropAddress_HotelCity)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblToOther");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblToOther");
								softAssert.assertTrue(false);
							}

							String Actual_VehicelNo_HotelBillNo_BillNo = ds.idGetText(
									"ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_rpModeDetails_ctl00_lblModeNo");
							if (Actual_VehicelNo_HotelBillNo_BillNo
									.equalsIgnoreCase(Expected_VehicelNo_HotelBillNo_BillNo)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblModeNo");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblModeNo");
								softAssert.assertTrue(false);
							}

							String Actual_Description_Route_Name = ds
									.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
											+ "_rpModeDetails_ctl00_lblModeName");
							if (Actual_Description_Route_Name.equalsIgnoreCase(Expected_Description_Route_Name)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblModeName");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblModeName");
								softAssert.assertTrue(false);
							}

							Travel_Help_Desk.getRow(CreateRow).createCell(FromPlace_PickUpAddress_HotelNameCell)
									.setCellValue(Actual_FromPlace_PickUpAddress_HotelName);
							Travel_Help_Desk.getRow(CreateRow).createCell(ToPlace_DropAddress_HotelCityCell)
									.setCellValue(Actual_ToPlace_DropAddress_HotelCity);
							Travel_Help_Desk.getRow(CreateRow).createCell(VehicelNo_HotelBillNo_BillNoCell)
									.setCellValue(Actual_VehicelNo_HotelBillNo_BillNo);
							Travel_Help_Desk.getRow(CreateRow).createCell(Description_Route_NameCell)
									.setCellValue(Actual_Description_Route_Name);

						}

						else if (ModeType.equalsIgnoreCase("Hotel")) {

							String Actual_FromPlace_PickUpAddress_HotelName = ds
									.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
											+ "_rpModeDetails_ctl00_lblModeName");
							if (Actual_FromPlace_PickUpAddress_HotelName
									.equalsIgnoreCase(Expected_FromPlace_PickUpAddress_HotelName)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblModeName");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblModeName");
								softAssert.assertTrue(false);
							}

							String Actual_ToPlace_DropAddress_HotelCity = ds
									.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
											+ "_rpModeDetails_ctl00_lblHotelCity");
							if (Actual_ToPlace_DropAddress_HotelCity
									.equalsIgnoreCase(Expected_ToPlace_DropAddress_HotelCity)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblHotelCity");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblHotelCity");
								softAssert.assertTrue(false);
							}

							String Actual_VehicelNo_HotelBillNo_BillNo = ds.idGetText(
									"ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_rpModeDetails_ctl00_lblBillNo");
							if (Actual_VehicelNo_HotelBillNo_BillNo
									.equalsIgnoreCase(Expected_VehicelNo_HotelBillNo_BillNo)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblBillNo");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblBillNo");
								softAssert.assertTrue(false);
							}

							String Actual_HotelCheckOutDate = ds.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl0"
									+ q + "_rpModeDetails_ctl00_lblHotelCheckOutDate");
							if (Actual_HotelCheckOutDate.equalsIgnoreCase(Expected_HotelCheckOutDate)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblHotelCheckOutDate");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblHotelCheckOutDate");
								softAssert.assertTrue(false);
							}

							Travel_Help_Desk.getRow(CreateRow).createCell(FromPlace_PickUpAddress_HotelNameCell)
									.setCellValue(Actual_FromPlace_PickUpAddress_HotelName);
							Travel_Help_Desk.getRow(CreateRow).createCell(ToPlace_DropAddress_HotelCityCell)
									.setCellValue(Actual_ToPlace_DropAddress_HotelCity);
							Travel_Help_Desk.getRow(CreateRow).createCell(VehicelNo_HotelBillNo_BillNoCell)
									.setCellValue(Actual_VehicelNo_HotelBillNo_BillNo);
							Travel_Help_Desk.getRow(CreateRow).createCell(HotelCheckOutDateCell)
									.setCellValue(Actual_HotelCheckOutDate);

						}

						else if (ModeType.equalsIgnoreCase("OTHER")) {

							String Actual_VehicelNo_HotelBillNo_BillNo = ds.idGetText(
									"ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_rpModeDetails_ctl00_lblBillNo");
							if (Actual_VehicelNo_HotelBillNo_BillNo
									.equalsIgnoreCase(Expected_VehicelNo_HotelBillNo_BillNo)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblBillNo");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblBillNo");
								softAssert.assertTrue(false);
							}

							String Actual_Description_Route_Name = ds
									.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
											+ "_rpModeDetails_ctl00_lblDescription");
							if (Actual_Description_Route_Name.equalsIgnoreCase(Expected_Description_Route_Name)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblDescription");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblDescription");
								softAssert.assertTrue(false);
							}

							Travel_Help_Desk.getRow(CreateRow).createCell(VehicelNo_HotelBillNo_BillNoCell)
									.setCellValue(Actual_VehicelNo_HotelBillNo_BillNo);
							Travel_Help_Desk.getRow(CreateRow).createCell(Description_Route_NameCell)
									.setCellValue(Actual_Description_Route_Name);

						}

						else if (ModeType.equalsIgnoreCase("Train")) {

							String Actual_FromPlace_PickUpAddress_HotelName = ds
									.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
											+ "_rpModeDetails_ctl00_lblFromOther");
							if (Actual_FromPlace_PickUpAddress_HotelName
									.equalsIgnoreCase(Expected_FromPlace_PickUpAddress_HotelName)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblFromOther");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblFromOther");
								softAssert.assertTrue(false);
							}

							String Actual_ToPlace_DropAddress_HotelCity = ds.idGetText(
									"ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_rpModeDetails_ctl00_lblToOther");
							if (Actual_ToPlace_DropAddress_HotelCity
									.equalsIgnoreCase(Expected_ToPlace_DropAddress_HotelCity)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblToOther");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblToOther");
								softAssert.assertTrue(false);
							}

							String Actual_VehicelNo_HotelBillNo_BillNo = ds.idGetText(
									"ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_rpModeDetails_ctl00_lblModeNo");
							if (Actual_VehicelNo_HotelBillNo_BillNo
									.equalsIgnoreCase(Expected_VehicelNo_HotelBillNo_BillNo)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblModeNo");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblModeNo");
								softAssert.assertTrue(false);
							}

							String Actual_Description_Route_Name = ds
									.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
											+ "_rpModeDetails_ctl00_lblModeName");
							if (Actual_Description_Route_Name.equalsIgnoreCase(Expected_Description_Route_Name)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblModeName");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q
										+ "_rpModeDetails_ctl00_lblModeName");
								softAssert.assertTrue(false);
							}

							Travel_Help_Desk.getRow(CreateRow).createCell(FromPlace_PickUpAddress_HotelNameCell)
									.setCellValue(Actual_FromPlace_PickUpAddress_HotelName);
							Travel_Help_Desk.getRow(CreateRow).createCell(ToPlace_DropAddress_HotelCityCell)
									.setCellValue(Actual_ToPlace_DropAddress_HotelCity);
							Travel_Help_Desk.getRow(CreateRow).createCell(VehicelNo_HotelBillNo_BillNoCell)
									.setCellValue(Actual_VehicelNo_HotelBillNo_BillNo);
							Travel_Help_Desk.getRow(CreateRow).createCell(Description_Route_NameCell)
									.setCellValue(Actual_Description_Route_Name);

						}

					}

				}

			}

			else {

				if (EnableCheckoutDateOptioninTravelApplication) {

					ExpectedToDate = String.valueOf(tr.getRow(row).getCell(ToDateCell).getDateCellValue());
					ExpectedToTime = String.valueOf(tr.getRow(row).getCell(ToTimeCell).getLocalDateTimeCellValue());

					ActualToDate = ds.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_lblExpdata_to_Date");
					ActualToTime = ds.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_lbl_to_Time");

					Travel_Help_Desk.getRow(CreateRow).createCell(ToDateCell).setCellValue(ActualToDate);
					Travel_Help_Desk.getRow(CreateRow).createCell(ToTimeCell).setCellValue(ExpectedToTime);

					if (ActualToDate.equalsIgnoreCase(ExpectedToDate)) {
						ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_lblExpdata_to_Date");
					} else {
						ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_lblExpdata_to_Date");
						softAssert.assertTrue(false);
					}

					if (ActualToTime.equalsIgnoreCase(ExpectedToTime)) {
						ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_lbl_to_Time");
					} else {
						ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_lbl_to_Time");
						softAssert.assertTrue(false);
					}

				}

				ActualMode = ds.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_lblExpdata_Other");
				ActualFromDate = ds.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_lblExpdata_For_Date");

				ActualFromTime = ds.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_lbl_From_Time");

				ActualDescription = ds.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_lbl_Description");
				ActualAmount = ds.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_lbl_Amount");
				ActualSelfPay = ds.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_lbl_self_pay");

				Travel_Help_Desk.getRow(CreateRow).createCell(ModeCell).setCellValue(ActualMode);
				Travel_Help_Desk.getRow(CreateRow).createCell(FromDateCell).setCellValue(ActualFromDate);
				Travel_Help_Desk.getRow(CreateRow).createCell(FromTimeCell).setCellValue(ActualFromTime);
				Travel_Help_Desk.getRow(CreateRow).createCell(DescriptionCell).setCellValue(ActualDescription);
				Travel_Help_Desk.getRow(CreateRow).createCell(AmountCell).setCellValue(ActualAmount);
				Travel_Help_Desk.getRow(CreateRow).createCell(SelfPayCell).setCellValue(ActualSelfPay);

				if (ActualMode.equalsIgnoreCase(ExpectedMode)) {
					ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_lblExpdata_Other");
				} else {
					ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_lblExpdata_Other");
					softAssert.assertTrue(false);
				}

				if (ActualFromDate.equalsIgnoreCase(ExpectedFromDate)) {
					ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_lblExpdata_For_Date");
				} else {
					ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_lblExpdata_For_Date");
					softAssert.assertTrue(false);
				}

				if (ActualFromTime.equalsIgnoreCase(ExpectedFromTime)) {
					ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_lbl_From_Time");
				} else {
					ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_lbl_From_Time");
					softAssert.assertTrue(false);
				}

				if (ActualDescription.equalsIgnoreCase(ExpectedDescription)) {
					ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_lbl_Description");
				} else {
					ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_lbl_Description");
					softAssert.assertTrue(false);
				}

				if (ActualAmount.equalsIgnoreCase(ExpectedAmount)) {
					ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_lbl_Amount");
				} else {
					ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_lbl_Amount");
					softAssert.assertTrue(false);
				}

				if (ActualSelfPay.equalsIgnoreCase(ExpectedSelfPay)) {
					ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_lbl_self_pay");
				} else {
					ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_lbl_self_pay");
					softAssert.assertTrue(false);
				}

				if (AddBookingDetails == 1) {

					Sheet tm = ex.AdminGetSheet("Travel_Mode_Name");
					String ModeType = null;
					for (int k = 1; k < tm.getLastRowNum(); k++) {

						int j = k + 18;

						String Mode = tm.getRow(j).getCell(0).getStringCellValue();

						// Getting Mode type from admin master
						if (Mode.equalsIgnoreCase(ActualMode)) {
							ModeType = tm.getRow(j).getCell(2).getStringCellValue();
						}

						String Expected_FromPlace_PickUpAddress_HotelName = tr.getRow(j).getCell(10)
								.getStringCellValue();

						String Expected_ToPlace_DropAddress_HotelCity = tr.getRow(j).getCell(11).getStringCellValue();

						String Expected_Description_Route_Name = tr.getRow(j).getCell(12).getStringCellValue();

						String Expected_HotelCheckOutDate = ds
								.DateToString(tr.getRow(j).getCell(12).getDateCellValue());

						String Expected_VehicelNo_HotelBillNo_BillNo = tr.getRow(j).getCell(13).getStringCellValue();

						String Expected_CabNoOfPessengers = String
								.valueOf((int) tr.getRow(j).getCell(14).getNumericCellValue());

						String Expected_CabBookingDate = ds.DateToString(tr.getRow(j).getCell(15).getDateCellValue());

						String Expected_CabPickUpTime = String
								.valueOf(tr.getRow(j).getCell(16).getLocalDateTimeCellValue());

						if (ModeType.equalsIgnoreCase("Auto")) {

							String Actual_FromPlace_PickUpAddress_HotelName = ds
									.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
											+ "_rpModeDetails_ctl00_lblFromOther");
							if (Actual_FromPlace_PickUpAddress_HotelName
									.equalsIgnoreCase(Expected_FromPlace_PickUpAddress_HotelName)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblFromOther");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblFromOther");
								softAssert.assertTrue(false);
							}

							String Actual_ToPlace_DropAddress_HotelCity = ds.idGetText(
									"ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_rpModeDetails_ctl00_lblToOther");
							if (Actual_ToPlace_DropAddress_HotelCity
									.equalsIgnoreCase(Expected_ToPlace_DropAddress_HotelCity)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblToOther");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblToOther");
								softAssert.assertTrue(false);
							}

							String Actual_VehicelNo_HotelBillNo_BillNo = ds.idGetText(
									"ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_rpModeDetails_ctl00_lblModeNo");
							if (Actual_VehicelNo_HotelBillNo_BillNo
									.equalsIgnoreCase(Expected_VehicelNo_HotelBillNo_BillNo)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblModeNo");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblModeNo");
								softAssert.assertTrue(false);
							}

							String Actual_Description_Route_Name = ds
									.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
											+ "_rpModeDetails_ctl00_lblDescription");
							if (Actual_Description_Route_Name.equalsIgnoreCase(Expected_Description_Route_Name)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblDescription");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblDescription");
								softAssert.assertTrue(false);
							}

							Travel_Help_Desk.getRow(CreateRow).createCell(FromPlace_PickUpAddress_HotelNameCell)
									.setCellValue(Actual_FromPlace_PickUpAddress_HotelName);
							Travel_Help_Desk.getRow(CreateRow).createCell(ToPlace_DropAddress_HotelCityCell)
									.setCellValue(Actual_ToPlace_DropAddress_HotelCity);
							Travel_Help_Desk.getRow(CreateRow).createCell(VehicelNo_HotelBillNo_BillNoCell)
									.setCellValue(Actual_VehicelNo_HotelBillNo_BillNo);
							Travel_Help_Desk.getRow(CreateRow).createCell(Description_Route_NameCell)
									.setCellValue(Actual_Description_Route_Name);

						}

						else if (ModeType.equalsIgnoreCase("Bus")) {

							String Actual_FromPlace_PickUpAddress_HotelName = ds
									.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
											+ "_rpModeDetails_ctl00_lblFromOther");
							if (Actual_FromPlace_PickUpAddress_HotelName
									.equalsIgnoreCase(Expected_FromPlace_PickUpAddress_HotelName)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblFromOther");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblFromOther");
								softAssert.assertTrue(false);
							}

							String Actual_ToPlace_DropAddress_HotelCity = ds.idGetText(
									"ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_rpModeDetails_ctl00_lblToOther");
							if (Actual_ToPlace_DropAddress_HotelCity
									.equalsIgnoreCase(Expected_ToPlace_DropAddress_HotelCity)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblToOther");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblToOther");
								softAssert.assertTrue(false);
							}

							String Actual_VehicelNo_HotelBillNo_BillNo = ds.idGetText(
									"ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_rpModeDetails_ctl00_lblModeNo");
							if (Actual_VehicelNo_HotelBillNo_BillNo
									.equalsIgnoreCase(Expected_VehicelNo_HotelBillNo_BillNo)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblModeNo");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblModeNo");
								softAssert.assertTrue(false);
							}

							String Actual_Description_Route_Name = ds.idGetText(
									"ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_rpModeDetails_ctl00_lblModeName");
							if (Actual_Description_Route_Name.equalsIgnoreCase(Expected_Description_Route_Name)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblModeName");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblModeName");
								softAssert.assertTrue(false);
							}

							Travel_Help_Desk.getRow(CreateRow).createCell(FromPlace_PickUpAddress_HotelNameCell)
									.setCellValue(Actual_FromPlace_PickUpAddress_HotelName);
							Travel_Help_Desk.getRow(CreateRow).createCell(ToPlace_DropAddress_HotelCityCell)
									.setCellValue(Actual_ToPlace_DropAddress_HotelCity);
							Travel_Help_Desk.getRow(CreateRow).createCell(VehicelNo_HotelBillNo_BillNoCell)
									.setCellValue(Actual_VehicelNo_HotelBillNo_BillNo);
							Travel_Help_Desk.getRow(CreateRow).createCell(Description_Route_NameCell)
									.setCellValue(Actual_Description_Route_Name);

						}

						else if (ModeType.equalsIgnoreCase("Car/Cab")) {

							String Actual_FromPlace_PickUpAddress_HotelName = ds
									.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
											+ "_rpModeDetails_ctl00_lblCabPickupAddress");
							if (Actual_FromPlace_PickUpAddress_HotelName
									.equalsIgnoreCase(Expected_FromPlace_PickUpAddress_HotelName)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblCabPickupAddress");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblCabPickupAddress");
								softAssert.assertTrue(false);
							}

							String Actual_ToPlace_DropAddress_HotelCity = ds
									.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
											+ "_rpModeDetails_ctl00_lblCabDropAddress");
							if (Actual_ToPlace_DropAddress_HotelCity
									.equalsIgnoreCase(Expected_ToPlace_DropAddress_HotelCity)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblCabDropAddress");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblCabDropAddress");
								softAssert.assertTrue(false);
							}

							String Actual_CabNoOfPessengers = ds.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
									+ "_rpModeDetails_ctl00_lblCabNoPess");
							if (Actual_CabNoOfPessengers.equalsIgnoreCase(Expected_CabNoOfPessengers)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblCabNoPess");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblCabNoPess");
								softAssert.assertTrue(false);
							}

							String Actual_CabBookingDate = ds.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
									+ "_rpModeDetails_ctl00_lblCabBookDate");
							if (Actual_CabBookingDate.equalsIgnoreCase(Expected_CabBookingDate)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblCabBookDate");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblCabBookDate");
								softAssert.assertTrue(false);
							}

							String Actual_CabPickUpTime = ds.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
									+ "_rpModeDetails_ctl00_lblCabPickupTime");
							if (Actual_CabPickUpTime.equalsIgnoreCase(Expected_CabPickUpTime)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblCabPickupTime");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblCabPickupTime");
								softAssert.assertTrue(false);
							}

							Travel_Help_Desk.getRow(CreateRow).createCell(FromPlace_PickUpAddress_HotelNameCell)
									.setCellValue(Actual_FromPlace_PickUpAddress_HotelName);
							Travel_Help_Desk.getRow(CreateRow).createCell(ToPlace_DropAddress_HotelCityCell)
									.setCellValue(Actual_ToPlace_DropAddress_HotelCity);
							Travel_Help_Desk.getRow(CreateRow).createCell(CabNoOfPessengersCell)
									.setCellValue(Actual_CabNoOfPessengers);
							Travel_Help_Desk.getRow(CreateRow).createCell(CabBookingDateCell)
									.setCellValue(Actual_CabBookingDate);
							Travel_Help_Desk.getRow(CreateRow).createCell(CabPickUpTimeCell).setCellValue(Actual_CabPickUpTime);

						}

						else if (ModeType.equalsIgnoreCase("Flight")) {

							String Actual_FromPlace_PickUpAddress_HotelName = ds
									.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
											+ "_rpModeDetails_ctl00_lblFromOther");
							if (Actual_FromPlace_PickUpAddress_HotelName
									.equalsIgnoreCase(Expected_FromPlace_PickUpAddress_HotelName)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblFromOther");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblFromOther");
								softAssert.assertTrue(false);
							}

							String Actual_ToPlace_DropAddress_HotelCity = ds.idGetText(
									"ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_rpModeDetails_ctl00_lblToOther");
							if (Actual_ToPlace_DropAddress_HotelCity
									.equalsIgnoreCase(Expected_ToPlace_DropAddress_HotelCity)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblToOther");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblToOther");
								softAssert.assertTrue(false);
							}

							String Actual_VehicelNo_HotelBillNo_BillNo = ds.idGetText(
									"ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_rpModeDetails_ctl00_lblModeNo");
							if (Actual_VehicelNo_HotelBillNo_BillNo
									.equalsIgnoreCase(Expected_VehicelNo_HotelBillNo_BillNo)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblModeNo");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblModeNo");
								softAssert.assertTrue(false);
							}

							String Actual_Description_Route_Name = ds.idGetText(
									"ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_rpModeDetails_ctl00_lblModeName");
							if (Actual_Description_Route_Name.equalsIgnoreCase(Expected_Description_Route_Name)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblModeName");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblModeName");
								softAssert.assertTrue(false);
							}

							Travel_Help_Desk.getRow(CreateRow).createCell(FromPlace_PickUpAddress_HotelNameCell)
									.setCellValue(Actual_FromPlace_PickUpAddress_HotelName);
							Travel_Help_Desk.getRow(CreateRow).createCell(ToPlace_DropAddress_HotelCityCell)
									.setCellValue(Actual_ToPlace_DropAddress_HotelCity);
							Travel_Help_Desk.getRow(CreateRow).createCell(VehicelNo_HotelBillNo_BillNoCell)
									.setCellValue(Actual_VehicelNo_HotelBillNo_BillNo);
							Travel_Help_Desk.getRow(CreateRow).createCell(Description_Route_NameCell)
									.setCellValue(Actual_Description_Route_Name);

						}

						else if (ModeType.equalsIgnoreCase("Hotel")) {

							String Actual_FromPlace_PickUpAddress_HotelName = ds.idGetText(
									"ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_rpModeDetails_ctl00_lblModeName");
							if (Actual_FromPlace_PickUpAddress_HotelName
									.equalsIgnoreCase(Expected_FromPlace_PickUpAddress_HotelName)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblModeName");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblModeName");
								softAssert.assertTrue(false);
							}

							String Actual_ToPlace_DropAddress_HotelCity = ds
									.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
											+ "_rpModeDetails_ctl00_lblHotelCity");
							if (Actual_ToPlace_DropAddress_HotelCity
									.equalsIgnoreCase(Expected_ToPlace_DropAddress_HotelCity)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblHotelCity");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblHotelCity");
								softAssert.assertTrue(false);
							}

							String Actual_VehicelNo_HotelBillNo_BillNo = ds.idGetText(
									"ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_rpModeDetails_ctl00_lblBillNo");
							if (Actual_VehicelNo_HotelBillNo_BillNo
									.equalsIgnoreCase(Expected_VehicelNo_HotelBillNo_BillNo)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblBillNo");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblBillNo");
								softAssert.assertTrue(false);
							}

							String Actual_HotelCheckOutDate = ds.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
									+ "_rpModeDetails_ctl00_lblHotelCheckOutDate");
							if (Actual_HotelCheckOutDate.equalsIgnoreCase(Expected_HotelCheckOutDate)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblHotelCheckOutDate");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblHotelCheckOutDate");
								softAssert.assertTrue(false);
							}

							Travel_Help_Desk.getRow(CreateRow).createCell(FromPlace_PickUpAddress_HotelNameCell)
									.setCellValue(Actual_FromPlace_PickUpAddress_HotelName);
							Travel_Help_Desk.getRow(CreateRow).createCell(ToPlace_DropAddress_HotelCityCell)
									.setCellValue(Actual_ToPlace_DropAddress_HotelCity);
							Travel_Help_Desk.getRow(CreateRow).createCell(VehicelNo_HotelBillNo_BillNoCell)
									.setCellValue(Actual_VehicelNo_HotelBillNo_BillNo);
							Travel_Help_Desk.getRow(CreateRow).createCell(HotelCheckOutDateCell)
									.setCellValue(Actual_HotelCheckOutDate);

						}

						else if (ModeType.equalsIgnoreCase("OTHER")) {

							String Actual_VehicelNo_HotelBillNo_BillNo = ds.idGetText(
									"ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_rpModeDetails_ctl00_lblBillNo");
							if (Actual_VehicelNo_HotelBillNo_BillNo
									.equalsIgnoreCase(Expected_VehicelNo_HotelBillNo_BillNo)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblBillNo");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblBillNo");
								softAssert.assertTrue(false);
							}

							String Actual_Description_Route_Name = ds
									.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
											+ "_rpModeDetails_ctl00_lblDescription");
							if (Actual_Description_Route_Name.equalsIgnoreCase(Expected_Description_Route_Name)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblDescription");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblDescription");
								softAssert.assertTrue(false);
							}

							Travel_Help_Desk.getRow(CreateRow).createCell(VehicelNo_HotelBillNo_BillNoCell)
									.setCellValue(Actual_VehicelNo_HotelBillNo_BillNo);
							Travel_Help_Desk.getRow(CreateRow).createCell(Description_Route_NameCell)
									.setCellValue(Actual_Description_Route_Name);

						}

						else if (ModeType.equalsIgnoreCase("Train")) {

							String Actual_FromPlace_PickUpAddress_HotelName = ds
									.idGetText("ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
											+ "_rpModeDetails_ctl00_lblFromOther");
							if (Actual_FromPlace_PickUpAddress_HotelName
									.equalsIgnoreCase(Expected_FromPlace_PickUpAddress_HotelName)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblFromOther");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblFromOther");
								softAssert.assertTrue(false);
							}

							String Actual_ToPlace_DropAddress_HotelCity = ds.idGetText(
									"ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_rpModeDetails_ctl00_lblToOther");
							if (Actual_ToPlace_DropAddress_HotelCity
									.equalsIgnoreCase(Expected_ToPlace_DropAddress_HotelCity)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblToOther");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblToOther");
								softAssert.assertTrue(false);
							}

							String Actual_VehicelNo_HotelBillNo_BillNo = ds.idGetText(
									"ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_rpModeDetails_ctl00_lblModeNo");
							if (Actual_VehicelNo_HotelBillNo_BillNo
									.equalsIgnoreCase(Expected_VehicelNo_HotelBillNo_BillNo)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblModeNo");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblModeNo");
								softAssert.assertTrue(false);
							}

							String Actual_Description_Route_Name = ds.idGetText(
									"ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_rpModeDetails_ctl00_lblModeName");
							if (Actual_Description_Route_Name.equalsIgnoreCase(Expected_Description_Route_Name)) {
								ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblModeName");
							} else {
								ds.makeRed("id", "ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q
										+ "_rpModeDetails_ctl00_lblModeName");
								softAssert.assertTrue(false);
							}

							Travel_Help_Desk.getRow(CreateRow).createCell(FromPlace_PickUpAddress_HotelNameCell)
									.setCellValue(Actual_FromPlace_PickUpAddress_HotelName);
							Travel_Help_Desk.getRow(CreateRow).createCell(ToPlace_DropAddress_HotelCityCell)
									.setCellValue(Actual_ToPlace_DropAddress_HotelCity);
							Travel_Help_Desk.getRow(CreateRow).createCell(VehicelNo_HotelBillNo_BillNoCell)
									.setCellValue(Actual_VehicelNo_HotelBillNo_BillNo);
							Travel_Help_Desk.getRow(CreateRow).createCell(Description_Route_NameCell)
									.setCellValue(Actual_Description_Route_Name);

						}

					}

				}

			}

		}
		ex.TravelApplicationFileWrite();

	}

	@Test(dependsOnMethods = "Admin_Login", priority = 6)
	public static void Travel_Advance_Details_Validation() throws Exception {

		SoftAssert softAssert = new SoftAssert();
		DriverSetup ds = new DriverSetup();
		ExcelFIleHandler ex = new ExcelFIleHandler();
		Sheet aud = ex.AdminGetSheet("Admin_Settings_Data");

		boolean enableAdvance = false;
		int status = (int) aud.getRow(18).getCell(3).getNumericCellValue();
		String enabelAdvanceAvailable = aud.getRow(18).getCell(1).getStringCellValue();
		if (enabelAdvanceAvailable.equalsIgnoreCase("Yes")) {
			if (status == 1) {
				enableAdvance = true;
			}
		}

		Sheet Travel_Help_Desk = ex.TravelApplicationGetSheet("Travel_Help_Desk");


		if (enableAdvance) {

			Sheet tr = ex.TravelApplicationGetSheet("Travel_Application");
			ds.ImpWait(5);

			ds.idClick("ctl00_ContentPlaceHolder3_DivAdvanceDtl");

			int totalUserCreatedAdvanceDetails = (int) tr.getRow(32).getCell(1).getNumericCellValue();

			if (totalUserCreatedAdvanceDetails > 4) {
				totalUserCreatedAdvanceDetails = 4;
			}

			int ExpensesTypeCell = 0;
			int AmountCell = 1;
			int DescriptionCell = 2;

			int Actual_Total_Advance_Amount= 0;


			for (int i = 1; i <= totalUserCreatedAdvanceDetails; i++) {

				int row = i + 33;
				int q = i + 1;

				int createRow = i + 37;
				Travel_Help_Desk.createRow(createRow);

				String ExpectedExpensesType = tr.getRow(row).getCell(ExpensesTypeCell).getStringCellValue();
				String ExpectedAmount = String.valueOf((int) tr.getRow(row).getCell(AmountCell).getNumericCellValue());
				String ExpectedDescription = tr.getRow(row).getCell(DescriptionCell).getStringCellValue();

				Actual_Total_Advance_Amount =Actual_Total_Advance_Amount + ((int) tr.getRow(row).getCell(AmountCell).getNumericCellValue());

				String ActualExpensesType = ds
						.idGetText("ctl00_ContentPlaceHolder3_grv_AdvanceDetail_ctl0" + q + "_lblExpdata");
				String ActualAmount = ds
						.idGetText("ctl00_ContentPlaceHolder3_grv_AdvanceDetail_ctl0" + q + "_lbl_Amount");
				String ActualDescription = ds
						.idGetText("ctl00_ContentPlaceHolder3_grv_AdvanceDetail_ctl0" + q + "_lbl_Description");

				Travel_Help_Desk.getRow(createRow).createCell(ExpensesTypeCell).setCellValue(ActualExpensesType);
				Travel_Help_Desk.getRow(createRow).createCell(AmountCell).setCellValue(ActualAmount);
				Travel_Help_Desk.getRow(createRow).createCell(DescriptionCell).setCellValue(ActualDescription);

				if (ExpectedExpensesType.equalsIgnoreCase(ActualExpensesType)) {
					ds.makeGreen("id", "ctl00_ContentPlaceHolder3_grv_AdvanceDetail_ctl0" + q + "_lblExpdata");
				} else {
					ds.makeRed("id", "ctl00_ContentPlaceHolder3_grv_AdvanceDetail_ctl0" + q + "_lblExpdata");
					softAssert.assertTrue(false);
				}

				if (ExpectedAmount.equalsIgnoreCase(ActualAmount)) {
					ds.makeGreen("id", "ctl00_ContentPlaceHolder3_grv_AdvanceDetail_ctl0" + q + "_lbl_Amount");
				} else {
					ds.makeRed("id", "ctl00_ContentPlaceHolder3_grv_AdvanceDetail_ctl0" + q + "_lbl_Amount");
					softAssert.assertTrue(false);
				}

				if (ExpectedDescription.equalsIgnoreCase(ActualDescription)) {
					ds.makeGreen("id", "ctl00_ContentPlaceHolder3_grv_AdvanceDetail_ctl0" + q + "_lbl_Description");
				} else {
					ds.makeRed("id", "ctl00_ContentPlaceHolder3_grv_AdvanceDetail_ctl0" + q + "_lbl_Description");
					softAssert.assertTrue(false);
				}

			}

			int Expected_Total_Advance_Amount=Integer.valueOf( ds.idGetText("ctl00_ContentPlaceHolder3_txtAmount").split(".")[0]);

			if(Actual_Total_Advance_Amount==Expected_Total_Advance_Amount) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder3_txtAmount");
			}else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder3_txtAmount");
				softAssert.assertTrue(false);
			}


		}
		ex.TravelApplicationFileWrite();

	}

	@Test(dependsOnMethods = "Admin_Login", priority = 7)
	public static void Travel_Advance_Approval() throws Exception {

		DriverSetup ds = new DriverSetup();
		ExcelFIleHandler ex= new ExcelFIleHandler();
		Sheet emp= ex.TravelApplicationGetSheet("User_Details");


		ds.idSendkeys("ctl00_ContentPlaceHolder3_txt_Approval_Comments", "Approved Through Automation script");

		ds.idClick("ctl00_ContentPlaceHolder3_rdaprstatus_0");
		ds.idClick("ctl00_ContentPlaceHolder3_btn_Add");


		ds.xClick("//button[normalize-space()='OK']");


		//Checking the application is approved or not by checking the application ID in approved panel
		ds.idClick("ctl00_ContentPlaceHolder3_RblApr_1");

		try {
			ds.idClick("ctl00_ContentPlaceHolder3_btnshow_all");
		} catch (Exception e) {		}
		ds.ImpWait(5);

		int TotalAdvanceRecords=driver.findElements(By.xpath("//table[@id='tblrp']/tbody/tr/td[2]")).size()-1;
		String ApplicationID = emp.getRow(12).getCell(1).getStringCellValue();

		boolean approved=false;

		for(int i = 1;i<=TotalAdvanceRecords;i++) {
			String ExpectedApplicationID=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+(i+1)+"]/td[2]");
			if(ApplicationID.equalsIgnoreCase(ExpectedApplicationID)) {
				System.out.println("After Approval: Expected Application ID: "+ApplicationID+" is Matched with Application ID :"+ExpectedApplicationID +" In Approved page");
				approved=true;
				Advance_Approval = true;
			}
		}
		if(!approved) {
			ds.idClick("ctl00_ContentPlaceHolder3_RblApr_0");

			try {
				ds.idClick("ctl00_ContentPlaceHolder3_btnshow_all");
			} catch (Exception e) {		}

			// Getting total applications in the pending travel advance side
			TotalAdvanceRecords=driver.findElements(By.xpath("//table[@id='tblrp']/tbody/tr/td[2]")).size()-1;

			for(int i = 1;i<=TotalAdvanceRecords;i++) {
				String ExpectedApplicationID=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+(i+1)+"]/td[2]");
				if(ApplicationID.equalsIgnoreCase(ExpectedApplicationID)) {
					System.out.println("After Approval Application ID: "+ApplicationID+" is still showing in the pending page");
					approved=true;
				}
			}

		}

	}

	@Test(dependsOnMethods = "Admin_Login", priority = 8)
	public static void Admin_Logout() {

		DriverSetup ds = new DriverSetup();
		try {
			ds.idClick("ctl00_lnklogout");
			driver.navigate().refresh();
		} catch (Exception e) {

		}


	}


}
