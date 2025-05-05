package Travel_Application;

import org.apache.poi.ss.usermodel.Sheet;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import BaseSetup.DriverSetup;
import CommonClasses.ExcelFIleHandler;


public class Travel_Application_Approval {

	public static WebDriver driver = DriverSetup.driver;

	@Test(dataProvider = "Travel_Approvers_login_Data", dataProviderClass = CommonClasses.Travel_Data_Provider.class)
	public static void Travel_Approval(String ApproverID, int cycle) throws Exception {

		System.out.println("Approver: " + cycle + " User Name: " + ApproverID);
		Approver_Login(ApproverID);
		Travel_Approval_Menu();
		Travel_Application_ID_selection(ApproverID);
		Travel_Application_User_Data_validation(cycle);
		Travel_Details_Validation(cycle);
		Travel_Other_details_Module_validation(cycle);
		Travel_Advance_Details_Validation(cycle);
		Travel_Agenda_Details_Validation(ApproverID, cycle);
		Travel_Application_Approve(cycle);
		Travel_Approved_Application_Validation_And_File_Download(cycle);
		Travel_Approver_LogOut(cycle);

	}

	public static void Approver_Login(String ApproverID) throws Exception {
		DriverSetup ds = new DriverSetup();
		ExcelFIleHandler ex = new ExcelFIleHandler();
		ds.ImpWait(3);

		ex.TravelApplicationFileOpen();
		Sheet emp = ex.TravelApplicationGetSheet("User_Details");

		String url = emp.getRow(1).getCell(1).getStringCellValue();

		driver.get(url);

		driver.findElement(By.id("txtusename")).sendKeys(ApproverID);
		driver.findElement(By.id("txtpassword")).sendKeys("ultimatixh4m5#");
		driver.findElement(By.id("btnlogin")).click();

		try {

			for (int i = 1; i < 6; i++) {
				driver.switchTo().alert().accept();
			}

		} catch (Exception e) {
		}

	}

	public static void Travel_Approval_Menu() throws Exception {
		DriverSetup ds = new DriverSetup();
		ds.ImpWait(5);

		try {
			ds.idClick("ctl00_lbtnEss");
		} catch (Exception e) {
		}

		ds.xClick("//a[@role='button']");
		ds.xClick("//span[normalize-space()='Travel Details']");
		ds.xClick("//span[normalize-space()='Travel Approvals']");

	}

	public static void Travel_Application_ID_selection(String ApproverID) throws Exception {
		DriverSetup ds = new DriverSetup();
		ExcelFIleHandler ex = new ExcelFIleHandler();
		Sheet tr = ex.TravelApplicationGetSheet("User_Details");
		ds.ImpWait(5);

		String travelApplicationID = tr.getRow(12).getCell(1).getStringCellValue();

		ds.xClick("//label[normalize-space()='Pending']");
		try {
			ds.idClick("ctl00_ContentPlaceHolder3_btnshow_all");

		} catch (Exception e) {	}

		int totalTravelRecordsInTravelApproverSide = driver
				.findElements(By.xpath("//table[@id='tblrp']/tbody/tr/td[2]")).size();

		for (int i = 1; i <= totalTravelRecordsInTravelApproverSide; i++) {

			String applicationID = ds.XpGetText("//table[@id='tblrp']/tbody/tr[" + i + "]/td[2]");
			if (applicationID.equalsIgnoreCase(travelApplicationID)) {
				ds.idClick("//table[@id='tblrp']/tbody/tr[" + i + "]/td[2]/a");
				break;
			} else if (i == totalTravelRecordsInTravelApproverSide) {

				System.out.println("Travel Application " + travelApplicationID + " is not Found in " + ApproverID);
				Assert.assertTrue(false);

			}
		}

	}

	public static void Travel_Application_User_Data_validation(int cycle) throws Exception {
		DriverSetup ds = new DriverSetup();
		ExcelFIleHandler ex = new ExcelFIleHandler();
		ex.TravelApplicationFileOpen();
		Sheet tr = ex.TravelApplicationGetSheet("User_Details");
		ds.ImpWait(5);

		String ExpectedTravelApplicationCode = tr.getRow(12).getCell(1).getStringCellValue();

		String ActualTravelApplicationCode = ds.idGetText("ctl00_ContentPlaceHolder3_lblApplicationCode");

		if (ActualTravelApplicationCode.equalsIgnoreCase(ExpectedTravelApplicationCode)) {

			int empRow = 4;

			String ExpectedEmployeeName = tr.getRow(empRow).getCell(0).getStringCellValue();
			String ExpectedBranch = tr.getRow(empRow).getCell(1).getStringCellValue();
			String ExpectedSubBranch = tr.getRow(empRow).getCell(2).getStringCellValue();
			String ExpectedDesignation = tr.getRow(empRow).getCell(3).getStringCellValue();
			String ExpectedDepartment = tr.getRow(empRow).getCell(4).getStringCellValue();
			String ExpectedGrade = tr.getRow(empRow).getCell(5).getStringCellValue();
			String ExpectedEmployeeType = tr.getRow(empRow).getCell(6).getStringCellValue();
			String ExpectedBusinessSegment = tr.getRow(empRow).getCell(7).getStringCellValue();
			String ExpectedVertical = tr.getRow(empRow).getCell(8).getStringCellValue();
			String ExpectedSubVertical = tr.getRow(empRow).getCell(9).getStringCellValue();
			String ExpectedCategory = tr.getRow(empRow).getCell(10).getStringCellValue();
			String ExpectedBand = tr.getRow(empRow).getCell(11).getStringCellValue();
			String ExpectedManager = tr.getRow(empRow).getCell(12).getStringCellValue();
			String ExpectedApplicationDate = tr.getRow(empRow).getCell(13).getStringCellValue();

			String ActualEmployeeName = ds.idGetText("ctl00_ContentPlaceHolder3_txtEmpName");
			String ActualBranch = ds.idDisDrp("ctl00_ContentPlaceHolder3_ddlBranch");
			String ActualSubBranch = ds.idGetText("ctl00_ContentPlaceHolder3_lblSubBranchName");
			String ActualDesignation = ds.idDisDrp("ctl00_ContentPlaceHolder3_ddlDesig");
			String ActualDepartment = ds.idGetText("ctl00_ContentPlaceHolder3_lblDeptName");
			String ActualGrade = ds.idGetText("ctl00_ContentPlaceHolder3_lblGradeName");
			String ActualEmployeeType = ds.idGetText("ctl00_ContentPlaceHolder3_lblTypeName");
			String ActualBusinessSegment = ds.idGetText("ctl00_ContentPlaceHolder3_lblSegmentName");
			String ActualVertical = ds.idGetText("ctl00_ContentPlaceHolder3_lblVerticalName");
			String ActualSubVertical = ds.idGetText("ctl00_ContentPlaceHolder3_lblSubVerticalName");
			String ActualCategory = ds.idGetText("ctl00_ContentPlaceHolder3_lblCatName");
			String ActualBand = ds.idGetText("ctl00_ContentPlaceHolder3_lblBandName");
			String ActualReportingManger = ds.idGetText("ctl00_ContentPlaceHolder3_lblEmpSupervisor");
			String ActualApplicationDate = ds.IDGetAttriVal("ctl00_ContentPlaceHolder3_txt_AppDate", "value");

			int ApplicantDataRow = 2;
			Sheet Approver = null;
			if (cycle == 1) {
				Approver = ex.TravelApplicationGetSheet("Approver_1_Data");
			}
			if (cycle == 2) {
				Approver = ex.TravelApplicationGetSheet("Approver_2_Data");
			}
			if (cycle == 3) {
				Approver = ex.TravelApplicationGetSheet("Approver_3_Data");
			}
			if (cycle == 4) {
				Approver = ex.TravelApplicationGetSheet("Approver_4_Data");
			}
			if (cycle == 5) {
				Approver = ex.TravelApplicationGetSheet("Approver_5_Data");
			}

			Approver.createRow(ApplicantDataRow);

			Approver.getRow(ApplicantDataRow).createCell(0).setCellValue(ActualEmployeeName);
			Approver.getRow(ApplicantDataRow).createCell(1).setCellValue(ActualBranch);
			Approver.getRow(ApplicantDataRow).createCell(2).setCellValue(ActualSubBranch);
			Approver.getRow(ApplicantDataRow).createCell(3).setCellValue(ActualDesignation);
			Approver.getRow(ApplicantDataRow).createCell(4).setCellValue(ActualDepartment);
			Approver.getRow(ApplicantDataRow).createCell(5).setCellValue(ActualGrade);
			Approver.getRow(ApplicantDataRow).createCell(6).setCellValue(ActualEmployeeType);
			Approver.getRow(ApplicantDataRow).createCell(7).setCellValue(ActualBusinessSegment);
			Approver.getRow(ApplicantDataRow).createCell(8).setCellValue(ActualVertical);
			Approver.getRow(ApplicantDataRow).createCell(9).setCellValue(ActualSubVertical);
			Approver.getRow(ApplicantDataRow).createCell(10).setCellValue(ActualCategory);
			Approver.getRow(ApplicantDataRow).createCell(11).setCellValue(ActualBand);
			Approver.getRow(ApplicantDataRow).createCell(12).setCellValue(ActualReportingManger);
			Approver.getRow(ApplicantDataRow).createCell(13).setCellValue(ActualApplicationDate);

			if (ActualEmployeeName.equalsIgnoreCase(ExpectedEmployeeName)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder3_txtEmpName");
			} else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder3_txtEmpName");
			}

			if (ActualBranch.equalsIgnoreCase(ExpectedBranch)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder3_ddlBranch");
			} else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder3_ddlBranch");
			}

			if (ActualSubBranch.equalsIgnoreCase(ExpectedSubBranch)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblSubBranchName");
			} else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblSubBranchName");
			}

			if (ActualDepartment.equalsIgnoreCase(ExpectedDepartment)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblDeptName");
			} else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblDeptName");
			}

			if (ActualDesignation.equalsIgnoreCase(ExpectedDesignation)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder3_ddlDesig");
			} else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder3_ddlDesig");
			}

			if (ActualGrade.equalsIgnoreCase(ExpectedGrade)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblGradeName");
			} else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblGradeName");
			}

			if (ActualEmployeeType.equalsIgnoreCase(ExpectedEmployeeType)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblTypeName");
			} else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblTypeName");
			}

			if (ActualBusinessSegment.equalsIgnoreCase(ExpectedBusinessSegment)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblSegmentName");
			} else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblSegmentName");
			}

			if (ActualVertical.equalsIgnoreCase(ExpectedVertical)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblVerticalName");
			} else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblVerticalName");
			}

			if (ActualSubVertical.equalsIgnoreCase(ExpectedSubVertical)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblSubVerticalName");
			} else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblSubVerticalName");
			}

			if (ActualCategory.equalsIgnoreCase(ExpectedCategory)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblCatName");
			} else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblCatName");
			}

			if (ActualBand.equalsIgnoreCase(ExpectedBand)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblBandName");
			} else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblBandName");
			}

			if (ActualReportingManger.equalsIgnoreCase(ExpectedManager)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblEmpSupervisor");
			} else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblEmpSupervisor");
			}

			if (ActualApplicationDate.equalsIgnoreCase(ExpectedApplicationDate)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder3_txt_AppDate");
			} else {
				ds.makeRed("id", "ctl00_ContentPlaceHolder3_txt_AppDate");
			}

			ex.TravelApplicationFileWrite();
			ex.TravelApplicationFileClose();

		} else {
			System.out.println("Application IDs Not Matched");
			System.out.println("Expected: " + ExpectedTravelApplicationCode + "Actual: " + ActualTravelApplicationCode);
			Assert.assertTrue(false);
		}

	}

	public static void Travel_Details_Validation(int cycle) throws Exception {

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

		Sheet Approver = null;
		if (cycle == 1) {
			Approver = ex.TravelApplicationGetSheet("Approver_1_Data");
		}
		if (cycle == 2) {
			Approver = ex.TravelApplicationGetSheet("Approver_2_Data");
		}
		if (cycle == 3) {
			Approver = ex.TravelApplicationGetSheet("Approver_3_Data");
		}
		if (cycle == 4) {
			Approver = ex.TravelApplicationGetSheet("Approver_4_Data");
		}
		if (cycle == 5) {
			Approver = ex.TravelApplicationGetSheet("Approver_5_Data");
		}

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
		int AprLeaveName = 13;

		// Loop for checking the actual data in application web to Excel data expected
		for (int i = 1; i < totalCreatedRecordsByApplicant; i++) {

			int dataRow = i + 1;

			int CreateRow = i + 6;
			Approver.createRow(CreateRow);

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
					Approver.getRow(CreateRow).createCell(AprFromState).setCellValue(ActualFromState);
				} catch (Exception e) {
					Approver.getRow(CreateRow).createCell(AprFromState).setCellValue("");
				}

				// ActualFromCity
				String ActualFromCity = null;
				try {
					ActualFromCity = ds.idGetText("ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_lbl_From_city");
					Approver.getRow(CreateRow).createCell(AprFromCity).setCellValue(ActualFromCity);
				} catch (Exception e) {
					Approver.getRow(CreateRow).createCell(AprFromCity).setCellValue("");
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
				String SelectedLeave = ds.idDisDrp("ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_DdlLeave");

				Approver.getRow(CreateRow).createCell(AprSONoFromToPlaceCell).setCellValue(ActualSONoFromToPlace);
				Approver.getRow(CreateRow).createCell(AprToState).setCellValue(ActualToState);
				Approver.getRow(CreateRow).createCell(AprToCity).setCellValue(ActualToCity);
				Approver.getRow(CreateRow).createCell(AprPurpose_CompanyName).setCellValue(ActualPurposeCompanyName);
				Approver.getRow(CreateRow).createCell(AprDepartureDate).setCellValue(ActualDepartureDate);
				Approver.getRow(CreateRow).createCell(AprPeriod).setCellValue(ActualPeriod);
				Approver.getRow(CreateRow).createCell(AprRemarks).setCellValue(ActualRemarks);
				Approver.getRow(CreateRow).createCell(AprLeaveName).setCellValue(SelectedLeave);

				if (InternationalTravelEnabled) {
					ExpectedCountry = tr.getRow(dataRow).getCell(0).getStringCellValue();
					ActualCountry = ds.idGetText("");
					Approver.getRow(CreateRow).createCell(AprCountry).setCellValue(ActualCountry);

					if (ExpectedCountry.equalsIgnoreCase(ActualCountry)) {
						ds.makeGreen("id", "");
					} else {
						ds.makeRed("id", "");
					}
				}

				if (ReasonEnabled) {
					ExpectedReason = tr.getRow(dataRow).getCell(6).getStringCellValue();
					ActualReason = ds.idGetText("ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_lblReason");
					Approver.getRow(CreateRow).createCell(AprReason).setCellValue(ActualReason);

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
					Approver.getRow(CreateRow).createCell(AprProject).setCellValue(ActualProject);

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
					Approver.getRow(CreateRow).createCell(AprInstructBy).setCellValue(ActualInstructBy);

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
					Approver.getRow(CreateRow).createCell(AprFromState).setCellValue(ActualFromState);
				} catch (Exception e) {
					Approver.getRow(CreateRow).createCell(AprFromState).setCellValue("");
				}

				String ActualFromCity = null;
				try {
					ActualFromCity = ds
							.idGetText("ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_lbl_From_city");
					Approver.getRow(CreateRow).createCell(AprFromCity).setCellValue(ActualFromCity);
				} catch (Exception e) {
					Approver.getRow(CreateRow).createCell(AprFromCity).setCellValue("");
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
				String SelectedLeave = ds.idDisDrp("ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_DdlLeave");

				Approver.getRow(CreateRow).createCell(AprSONoFromToPlaceCell).setCellValue(ActualSONoFromToPlace);
				Approver.getRow(CreateRow).createCell(AprToState).setCellValue(ActualToState);
				Approver.getRow(CreateRow).createCell(AprToCity).setCellValue(ActualToCity);
				Approver.getRow(CreateRow).createCell(AprPurpose_CompanyName).setCellValue(ActualPurposeCompanyName);
				Approver.getRow(CreateRow).createCell(AprDepartureDate).setCellValue(ActualDepartureDate);
				Approver.getRow(CreateRow).createCell(AprPeriod).setCellValue(ActualPeriod);
				Approver.getRow(CreateRow).createCell(AprRemarks).setCellValue(ActualRemarks);
				Approver.getRow(CreateRow).createCell(AprLeaveName).setCellValue(SelectedLeave);

				if (InternationalTravelEnabled) {
					ExpectedCountry = tr.getRow(dataRow).getCell(0).getStringCellValue();
					ActualCountry = ds.idGetText("");
					Approver.getRow(CreateRow).createCell(AprCountry).setCellValue(ActualCountry);

					if (ExpectedCountry.equalsIgnoreCase(ActualCountry)) {
						ds.makeGreen("id", "");
					} else {
						ds.makeRed("id", "");
					}
				}

				if (ReasonEnabled) {
					ExpectedReason = tr.getRow(dataRow).getCell(6).getStringCellValue();
					ActualReason = ds.idGetText("ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_lblReason");
					Approver.getRow(CreateRow).createCell(AprReason).setCellValue(ActualReason);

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
					Approver.getRow(CreateRow).createCell(AprProject).setCellValue(ActualProject);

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
					Approver.getRow(CreateRow).createCell(AprInstructBy).setCellValue(ActualInstructBy);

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

	public static void Travel_Other_details_Module_validation(int cycle) throws Exception {

		DriverSetup ds = new DriverSetup();
		ExcelFIleHandler ex = new ExcelFIleHandler();
		Sheet tr = ex.TravelApplicationGetSheet("Travel_Application");
		ds.ImpWait(5);

		ds.idClick("ctl00_ContentPlaceHolder3_tr_Other_Lbl");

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

		Sheet Approver = null;
		if (cycle == 1) {
			Approver = ex.TravelApplicationGetSheet("Approver_1_Data");
		}
		if (cycle == 2) {
			Approver = ex.TravelApplicationGetSheet("Approver_2_Data");
		}
		if (cycle == 3) {
			Approver = ex.TravelApplicationGetSheet("Approver_3_Data");
		}
		if (cycle == 4) {
			Approver = ex.TravelApplicationGetSheet("Approver_4_Data");
		}
		if (cycle == 5) {
			Approver = ex.TravelApplicationGetSheet("Approver_5_Data");
		}

		for (int i = 1; i <= totalOtherRecordsCreatedByApplicant; i++) {

			int CreateRow = i + 22;
			Approver.createRow(CreateRow);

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

					Approver.getRow(CreateRow).createCell(ToDateCell).setCellValue(ActualToDate);
					Approver.getRow(CreateRow).createCell(ToTimeCell).setCellValue(ExpectedToTime);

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

				Approver.getRow(CreateRow).createCell(ModeCell).setCellValue(ActualMode);
				Approver.getRow(CreateRow).createCell(FromDateCell).setCellValue(ActualFromDate);
				Approver.getRow(CreateRow).createCell(FromTimeCell).setCellValue(ActualFromTime);
				Approver.getRow(CreateRow).createCell(DescriptionCell).setCellValue(ActualDescription);
				Approver.getRow(CreateRow).createCell(AmountCell).setCellValue(ActualAmount);
				Approver.getRow(CreateRow).createCell(SelfPayCell).setCellValue(ActualSelfPay);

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

						String Expected_FromPlace_PickUpAddress_HotelName = tm.getRow(j).getCell(10)
								.getStringCellValue();

						String Expected_ToPlace_DropAddress_HotelCity = tm.getRow(j).getCell(11).getStringCellValue();

						String Expected_Description_Route_Name = tm.getRow(j).getCell(12).getStringCellValue();

						String Expected_HotelCheckOutDate = ds
								.DateToString(tm.getRow(j).getCell(12).getDateCellValue());

						String Expected_VehicelNo_HotelBillNo_BillNo = tm.getRow(j).getCell(13).getStringCellValue();

						String Expected_CabNoOfPessengers = String
								.valueOf((int) tm.getRow(j).getCell(14).getNumericCellValue());

						String Expected_CabBookingDate = ds.DateToString(tm.getRow(j).getCell(15).getDateCellValue());

						String Expected_CabPickUpTime = String
								.valueOf(tm.getRow(j).getCell(16).getLocalDateTimeCellValue());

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

							Approver.getRow(CreateRow).createCell(FromPlace_PickUpAddress_HotelNameCell)
									.setCellValue(Actual_FromPlace_PickUpAddress_HotelName);
							Approver.getRow(CreateRow).createCell(ToPlace_DropAddress_HotelCityCell)
									.setCellValue(Actual_ToPlace_DropAddress_HotelCity);
							Approver.getRow(CreateRow).createCell(VehicelNo_HotelBillNo_BillNoCell)
									.setCellValue(Actual_VehicelNo_HotelBillNo_BillNo);
							Approver.getRow(CreateRow).createCell(Description_Route_NameCell)
									.setCellValue(Actual_Description_Route_Name);

						}

						else if (ModeType.equalsIgnoreCase("Bus")) {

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

							Approver.getRow(CreateRow).createCell(FromPlace_PickUpAddress_HotelNameCell)
									.setCellValue(Actual_FromPlace_PickUpAddress_HotelName);
							Approver.getRow(CreateRow).createCell(ToPlace_DropAddress_HotelCityCell)
									.setCellValue(Actual_ToPlace_DropAddress_HotelCity);
							Approver.getRow(CreateRow).createCell(VehicelNo_HotelBillNo_BillNoCell)
									.setCellValue(Actual_VehicelNo_HotelBillNo_BillNo);
							Approver.getRow(CreateRow).createCell(Description_Route_NameCell)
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

							Approver.getRow(CreateRow).createCell(FromPlace_PickUpAddress_HotelNameCell)
									.setCellValue(Actual_FromPlace_PickUpAddress_HotelName);
							Approver.getRow(CreateRow).createCell(ToPlace_DropAddress_HotelCityCell)
									.setCellValue(Actual_ToPlace_DropAddress_HotelCity);
							Approver.getRow(CreateRow).createCell(CabNoOfPessengersCell)
									.setCellValue(Actual_CabNoOfPessengers);
							Approver.getRow(CreateRow).createCell(CabBookingDateCell)
									.setCellValue(Actual_CabBookingDate);
							Approver.getRow(CreateRow).createCell(CabPickUpTimeCell).setCellValue(Actual_CabPickUpTime);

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

							Approver.getRow(CreateRow).createCell(FromPlace_PickUpAddress_HotelNameCell)
									.setCellValue(Actual_FromPlace_PickUpAddress_HotelName);
							Approver.getRow(CreateRow).createCell(ToPlace_DropAddress_HotelCityCell)
									.setCellValue(Actual_ToPlace_DropAddress_HotelCity);
							Approver.getRow(CreateRow).createCell(VehicelNo_HotelBillNo_BillNoCell)
									.setCellValue(Actual_VehicelNo_HotelBillNo_BillNo);
							Approver.getRow(CreateRow).createCell(Description_Route_NameCell)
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

							Approver.getRow(CreateRow).createCell(FromPlace_PickUpAddress_HotelNameCell)
									.setCellValue(Actual_FromPlace_PickUpAddress_HotelName);
							Approver.getRow(CreateRow).createCell(ToPlace_DropAddress_HotelCityCell)
									.setCellValue(Actual_ToPlace_DropAddress_HotelCity);
							Approver.getRow(CreateRow).createCell(VehicelNo_HotelBillNo_BillNoCell)
									.setCellValue(Actual_VehicelNo_HotelBillNo_BillNo);
							Approver.getRow(CreateRow).createCell(HotelCheckOutDateCell)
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

							Approver.getRow(CreateRow).createCell(VehicelNo_HotelBillNo_BillNoCell)
									.setCellValue(Actual_VehicelNo_HotelBillNo_BillNo);
							Approver.getRow(CreateRow).createCell(Description_Route_NameCell)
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

							Approver.getRow(CreateRow).createCell(FromPlace_PickUpAddress_HotelNameCell)
									.setCellValue(Actual_FromPlace_PickUpAddress_HotelName);
							Approver.getRow(CreateRow).createCell(ToPlace_DropAddress_HotelCityCell)
									.setCellValue(Actual_ToPlace_DropAddress_HotelCity);
							Approver.getRow(CreateRow).createCell(VehicelNo_HotelBillNo_BillNoCell)
									.setCellValue(Actual_VehicelNo_HotelBillNo_BillNo);
							Approver.getRow(CreateRow).createCell(Description_Route_NameCell)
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

					Approver.getRow(CreateRow).createCell(ToDateCell).setCellValue(ActualToDate);
					Approver.getRow(CreateRow).createCell(ToTimeCell).setCellValue(ExpectedToTime);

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

				Approver.getRow(CreateRow).createCell(ModeCell).setCellValue(ActualMode);
				Approver.getRow(CreateRow).createCell(FromDateCell).setCellValue(ActualFromDate);
				Approver.getRow(CreateRow).createCell(FromTimeCell).setCellValue(ActualFromTime);
				Approver.getRow(CreateRow).createCell(DescriptionCell).setCellValue(ActualDescription);
				Approver.getRow(CreateRow).createCell(AmountCell).setCellValue(ActualAmount);
				Approver.getRow(CreateRow).createCell(SelfPayCell).setCellValue(ActualSelfPay);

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

							Approver.getRow(CreateRow).createCell(FromPlace_PickUpAddress_HotelNameCell)
									.setCellValue(Actual_FromPlace_PickUpAddress_HotelName);
							Approver.getRow(CreateRow).createCell(ToPlace_DropAddress_HotelCityCell)
									.setCellValue(Actual_ToPlace_DropAddress_HotelCity);
							Approver.getRow(CreateRow).createCell(VehicelNo_HotelBillNo_BillNoCell)
									.setCellValue(Actual_VehicelNo_HotelBillNo_BillNo);
							Approver.getRow(CreateRow).createCell(Description_Route_NameCell)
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

							Approver.getRow(CreateRow).createCell(FromPlace_PickUpAddress_HotelNameCell)
									.setCellValue(Actual_FromPlace_PickUpAddress_HotelName);
							Approver.getRow(CreateRow).createCell(ToPlace_DropAddress_HotelCityCell)
									.setCellValue(Actual_ToPlace_DropAddress_HotelCity);
							Approver.getRow(CreateRow).createCell(VehicelNo_HotelBillNo_BillNoCell)
									.setCellValue(Actual_VehicelNo_HotelBillNo_BillNo);
							Approver.getRow(CreateRow).createCell(Description_Route_NameCell)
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

							Approver.getRow(CreateRow).createCell(FromPlace_PickUpAddress_HotelNameCell)
									.setCellValue(Actual_FromPlace_PickUpAddress_HotelName);
							Approver.getRow(CreateRow).createCell(ToPlace_DropAddress_HotelCityCell)
									.setCellValue(Actual_ToPlace_DropAddress_HotelCity);
							Approver.getRow(CreateRow).createCell(CabNoOfPessengersCell)
									.setCellValue(Actual_CabNoOfPessengers);
							Approver.getRow(CreateRow).createCell(CabBookingDateCell)
									.setCellValue(Actual_CabBookingDate);
							Approver.getRow(CreateRow).createCell(CabPickUpTimeCell).setCellValue(Actual_CabPickUpTime);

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

							Approver.getRow(CreateRow).createCell(FromPlace_PickUpAddress_HotelNameCell)
									.setCellValue(Actual_FromPlace_PickUpAddress_HotelName);
							Approver.getRow(CreateRow).createCell(ToPlace_DropAddress_HotelCityCell)
									.setCellValue(Actual_ToPlace_DropAddress_HotelCity);
							Approver.getRow(CreateRow).createCell(VehicelNo_HotelBillNo_BillNoCell)
									.setCellValue(Actual_VehicelNo_HotelBillNo_BillNo);
							Approver.getRow(CreateRow).createCell(Description_Route_NameCell)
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

							Approver.getRow(CreateRow).createCell(FromPlace_PickUpAddress_HotelNameCell)
									.setCellValue(Actual_FromPlace_PickUpAddress_HotelName);
							Approver.getRow(CreateRow).createCell(ToPlace_DropAddress_HotelCityCell)
									.setCellValue(Actual_ToPlace_DropAddress_HotelCity);
							Approver.getRow(CreateRow).createCell(VehicelNo_HotelBillNo_BillNoCell)
									.setCellValue(Actual_VehicelNo_HotelBillNo_BillNo);
							Approver.getRow(CreateRow).createCell(HotelCheckOutDateCell)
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

							Approver.getRow(CreateRow).createCell(VehicelNo_HotelBillNo_BillNoCell)
									.setCellValue(Actual_VehicelNo_HotelBillNo_BillNo);
							Approver.getRow(CreateRow).createCell(Description_Route_NameCell)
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

							Approver.getRow(CreateRow).createCell(FromPlace_PickUpAddress_HotelNameCell)
									.setCellValue(Actual_FromPlace_PickUpAddress_HotelName);
							Approver.getRow(CreateRow).createCell(ToPlace_DropAddress_HotelCityCell)
									.setCellValue(Actual_ToPlace_DropAddress_HotelCity);
							Approver.getRow(CreateRow).createCell(VehicelNo_HotelBillNo_BillNoCell)
									.setCellValue(Actual_VehicelNo_HotelBillNo_BillNo);
							Approver.getRow(CreateRow).createCell(Description_Route_NameCell)
									.setCellValue(Actual_Description_Route_Name);

						}

					}

				}

			}

		}
		ex.TravelApplicationFileWrite();

	}

	public static void Travel_Advance_Details_Validation(int cycle) throws Exception {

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

		Sheet Approver = null;
		if (cycle == 1) {
			Approver = ex.TravelApplicationGetSheet("Approver_1_Data");
		}
		if (cycle == 2) {
			Approver = ex.TravelApplicationGetSheet("Approver_2_Data");
		}
		if (cycle == 3) {
			Approver = ex.TravelApplicationGetSheet("Approver_3_Data");
		}
		if (cycle == 4) {
			Approver = ex.TravelApplicationGetSheet("Approver_4_Data");
		}
		if (cycle == 5) {
			Approver = ex.TravelApplicationGetSheet("Approver_5_Data");
		}

		if (enableAdvance) {

			Sheet tr = ex.TravelApplicationGetSheet("Travel_Application");
			ds.ImpWait(5);

			ds.idClick("ctl00_ContentPlaceHolder3_tr_advdetail_lbl");

			int totalUserCreatedAdvanceDetails = (int) tr.getRow(32).getCell(1).getNumericCellValue();

			if (totalUserCreatedAdvanceDetails > 4) {
				totalUserCreatedAdvanceDetails = 4;
			}

			int ExpensesTypeCell = 0;
			int AmountCell = 1;
			int DescriptionCell = 2;

			for (int i = 1; i <= totalUserCreatedAdvanceDetails; i++) {

				int row = i + 33;
				int q = i + 1;

				int createRow = i + 37;
				Approver.createRow(createRow);

				String ExpectedExpensesType = tr.getRow(row).getCell(ExpensesTypeCell).getStringCellValue();
				String ExpectedAmount = String.valueOf((int) tr.getRow(row).getCell(AmountCell).getNumericCellValue());
				String ExpectedDescription = tr.getRow(row).getCell(DescriptionCell).getStringCellValue();

				String ActualExpensesType = ds
						.idGetText("ctl00_ContentPlaceHolder3_grv_AdvanceDetail_ctl0" + q + "_lblExpdata");
				String ActualAmount = ds
						.idGetText("ctl00_ContentPlaceHolder3_grv_AdvanceDetail_ctl0" + q + "_lbl_Amount");
				String ActualDescription = ds
						.idGetText("ctl00_ContentPlaceHolder3_grv_AdvanceDetail_ctl0" + q + "_lbl_Description");

				Approver.getRow(createRow).createCell(ExpensesTypeCell).setCellValue(ActualExpensesType);
				Approver.getRow(createRow).createCell(AmountCell).setCellValue(ActualAmount);
				Approver.getRow(createRow).createCell(DescriptionCell).setCellValue(ActualDescription);

				if (ExpectedExpensesType.equalsIgnoreCase(ActualExpensesType)) {
					ds.makeGreen("id", "ctl00_ContentPlaceHolder3_grv_AdvanceDetail_ctl0" + q + "_lblExpdata");
				} else {
					ds.makeRed("id", "ctl00_ContentPlaceHolder3_grv_AdvanceDetail_ctl0" + q + "_lblExpdata");
				}

				if (ExpectedAmount.equalsIgnoreCase(ActualAmount)) {
					ds.makeGreen("id", "ctl00_ContentPlaceHolder3_grv_AdvanceDetail_ctl0" + q + "_lbl_Amount");
				} else {
					ds.makeRed("id", "ctl00_ContentPlaceHolder3_grv_AdvanceDetail_ctl0" + q + "_lbl_Amount");
				}

				if (ExpectedDescription.equalsIgnoreCase(ActualDescription)) {
					ds.makeGreen("id", "ctl00_ContentPlaceHolder3_grv_AdvanceDetail_ctl0" + q + "_lbl_Description");
				} else {
					ds.makeRed("id", "ctl00_ContentPlaceHolder3_grv_AdvanceDetail_ctl0" + q + "_lbl_Description");
				}

			}

		}
		ex.TravelApplicationFileWrite();

	}

	public static void Travel_Agenda_Details_Validation(String ApproverID, int cycle) throws Exception {

		ExcelFIleHandler ex = new ExcelFIleHandler();
		DriverSetup ds = new DriverSetup();
		Sheet tr = ex.TravelApplicationGetSheet("Travel_Application");
		ds.ImpWait(5);

		ds.idClick("ctl00_ContentPlaceHolder3_tr_agenda_lbl");

		String ExpectedTourAgendaPlanned = tr.getRow(34).getCell(4).getStringCellValue();
		String ExpectedBusinessAppointmentPlanned = tr.getRow(34).getCell(5).getStringCellValue();
		String ExpectedTourAppointmentPlanned = tr.getRow(34).getCell(6).getStringCellValue();

		String ActualTourAgendaPlanned = ds.idGetText("ctl00_ContentPlaceHolder3_txt_Tour_Agenda");
		String ActualBusinessAppointmentPlanned = ds.idGetText("ctl00_ContentPlaceHolder3_Txt_bus_app");
		String ActualTourAppointmentPlanned = ds.idGetText("ctl00_ContentPlaceHolder3_txt_KRA");

		ds.idSendkeys("ctl00_ContentPlaceHolder3_txt_Approval_Comments",
				Keys.ARROW_DOWN + ApproverID + " , level=" + cycle);
		String ApproverComment = ds.idGetText("ctl00_ContentPlaceHolder3_txt_Approval_Comments");

		Sheet Approver = null;
		if (cycle == 1) {
			Approver = ex.TravelApplicationGetSheet("Approver_1_Data");
		}
		if (cycle == 2) {
			Approver = ex.TravelApplicationGetSheet("Approver_2_Data");
		}
		if (cycle == 3) {
			Approver = ex.TravelApplicationGetSheet("Approver_3_Data");
		}
		if (cycle == 4) {
			Approver = ex.TravelApplicationGetSheet("Approver_4_Data");
		}
		if (cycle == 5) {
			Approver = ex.TravelApplicationGetSheet("Approver_5_Data");
		}

		Approver.getRow(34).createCell(4).setCellValue(ActualTourAgendaPlanned);
		Approver.getRow(34).createCell(5).setCellValue(ActualBusinessAppointmentPlanned);
		Approver.getRow(35).createCell(6).setCellValue(ActualTourAppointmentPlanned);
		Approver.getRow(36).createCell(7).setCellValue(ApproverComment);

		if (ExpectedTourAgendaPlanned.equalsIgnoreCase(ActualTourAgendaPlanned)) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_txt_Tour_Agenda");
		} else {
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_txt_Tour_Agenda");
		}

		if (ExpectedBusinessAppointmentPlanned.equalsIgnoreCase(ActualBusinessAppointmentPlanned)) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Txt_bus_app");
		} else {
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_Txt_bus_app");
		}

		if (ExpectedTourAppointmentPlanned.equalsIgnoreCase(ActualTourAppointmentPlanned)) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_txt_KRA");
		} else {
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_txt_KRA");
		}

		ex.TravelApplicationFileWrite();
	}

	public static void Travel_Application_Approve(int cycle) throws Exception {

		DriverSetup ds = new DriverSetup();

		ds.ImpWait(5);
		ds.idClick("ctl00_ContentPlaceHolder3_rdaprstatus_0");
		ds.idClick("ctl00_ContentPlaceHolder3_btn_Add");

		ds.xClick("//button[normalize-space()='OK']");

	}

	public static void Travel_Approved_Application_Validation_And_File_Download(int cycle) throws Exception {
		DriverSetup ds = new DriverSetup();
		ExcelFIleHandler ex = new ExcelFIleHandler();

		ds.idClick("ctl00_ContentPlaceHolder3_RblApr_1");

		Sheet tr = ex.TravelApplicationGetSheet("User_Details");

		String oldFile = ds.LatestDownloadedFile();
		String newFile = null;
		String ExpectedApplicationNumber = null;

		try {
			ExpectedApplicationNumber = String.valueOf((int) tr.getRow(12).getCell(1).getNumericCellValue());
		} catch (Exception e) {
			ExpectedApplicationNumber = tr.getRow(12).getCell(1).getStringCellValue();
		}

		int totolTablerecords = driver.findElements(By.xpath("//table[@id='tblrp']/tbody/tr")).size();

		for (int i = 1; i <= totolTablerecords; i++) {

			String ActualApplicationNumber = ds.XpGetText("//table[@id='tblrp']/tbody/tr[" + i + "]/td[2]");

			if (ActualApplicationNumber.equalsIgnoreCase(ExpectedApplicationNumber)) {

				ds.xClick("//table[@id='tblrp']/tbody/tr[" + i + "]/td[9]/input");
				Thread.sleep(5000);
				newFile = ds.LatestDownloadedFile();
				break;
			}

		}
		if (!(oldFile.equalsIgnoreCase(newFile))) {

		} else {
			Assert.assertTrue(false);
			System.out.println("in " + cycle + " Level Approver the travel apprvoal report was not downloading");
		}
	}

	public static void Travel_Approver_LogOut(int cycle) throws Exception {

		DriverSetup ds = new DriverSetup();
		ds.idClick("ctl00_user_image");
		ds.idClick("ctl00_btnSignOut");


	}

}
