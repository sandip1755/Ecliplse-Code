package Admin_Side;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

import org.apache.poi.ss.usermodel.Sheet;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import BaseSetup.DriverSetup;
import CommonClasses.TravelExcelFIleHandler;
import CommonClasses.Travel_Applicant_Details;

public class AdminSide_Pre_Configuration {

	static TravelExcelFIleHandler ex = new TravelExcelFIleHandler();
	static Travel_Applicant_Details tad = new Travel_Applicant_Details();
	static DriverSetup ds = new DriverSetup();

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




	@Test(priority = 1)	
	public static void Travel_Admin_Login() throws Exception {


		Sheet Admin_Settings_Data = ex.TravelAdminGetSheet("Admin_Settings_Data");
		ds.ImpWait(4);

		String URL = Admin_Settings_Data.getRow(0).getCell(1).getStringCellValue();
		String AdminLoginID = Admin_Settings_Data.getRow(1).getCell(1).getStringCellValue();

		ds.getURL(URL);
		ds.idSendkeys("txtusename", AdminLoginID);
		ds.idSendkeys("txtpassword", "ultimatixh4m5#");
		ds.idClick("btnlogin");

		ds.idDropDownSelect("ctl00_ContentPlaceHolder1_left_Emp_Search", "Employee Code");


	}


	//@Test(dependsOnMethods = "Travel_Admin_Login", priority = 2)
	public static void travelAdminSettingsCollection() throws Exception {

		ds.ImpWait(5);
		Sheet ud = ex.TravelAdminGetSheet("Admin_Settings_Data");
		int SettingAvailable = 1;
		int beforeCell = 2;

		ds.xClick("//span[normalize-space()='Control Panel']");
		ds.xClick("//span[normalize-space()='Admin Settings']");
		ds.xClick("//span[normalize-space()='Admin Setting']");

		ds.xClick("//span[text()='General']");
		ds.xSendkeys("//input[@placeholder='Enter Setting Name/Group Name or Description to search.']","travel");

		try {

			// Collecting the default setting of "Enable Project in Travel"
			int beforeEnableProject = Integer.parseInt(ds.XpGetAttriVal("//li[@data-setting-name='Enable Project in Travel']//div[1]//input[1][@type='hidden']","value"));
			ud.getRow(7).createCell(beforeCell).setCellValue(beforeEnableProject);
			ud.getRow(7).createCell(SettingAvailable).setCellValue("Yes");
		} catch (Exception e) {
			ud.getRow(7).createCell(SettingAvailable).setCellValue("No");
		}

		try {

			// Collecting the default setting of " Purpose Column Mandatory in Travel
			// Application"
			int beforePurposeColumnMandatory = Integer.parseInt(ds.XpGetAttriVal("//li[@data-setting-name='Purpose Column Mandatory in Travel Application']//div[1]//input[1][@type='hidden']","value"));
			ud.getRow(8).createCell(beforeCell).setCellValue(beforePurposeColumnMandatory);

			ud.getRow(8).createCell(SettingAvailable).setCellValue("Yes");
		} catch (Exception e) {
			ud.getRow(8).createCell(SettingAvailable).setCellValue("No");
		}

		try {
			// Collecting the default setting of "Leave Selection [On Duty] Mandatory for
			// Travel"
			int beforeLeaveSelectionOnDuty = Integer.parseInt(ds.XpGetAttriVal("//li[@data-setting-name='Leave Selection [On Duty] Mandatory for Travel']//div[1]//input[1][@type='hidden']","value"));
			ud.getRow(9).createCell(beforeCell).setCellValue(beforeLeaveSelectionOnDuty);

			ud.getRow(9).createCell(SettingAvailable).setCellValue("Yes");

		} catch (Exception e) {
			ud.getRow(9).createCell(SettingAvailable).setCellValue("No");
		}

		try {
			// Collecting the default setting of "In Travel Settlement Approval -- Approval
			// Amount should not be greater than Claim Amount"
			int beforeApprovalAmountshouldnotbegreaterthanClaimAmount = Integer.parseInt(ds.XpGetAttriVal("//li[@data-setting-name='In Travel Settlement Approval -- Approval Amount should not be greater than Claim Amount']//div[1]//input[1][@type='hidden']","value"));
			ud.getRow(10).createCell(beforeCell).setCellValue(beforeApprovalAmountshouldnotbegreaterthanClaimAmount);
			ud.getRow(10).createCell(SettingAvailable).setCellValue("Yes");

		} catch (Exception e) {
			ud.getRow(10).createCell(SettingAvailable).setCellValue("No");
		}

		try {
			// Collecting the default setting of "Travel Claim Submit Limit (days)"
			int beforeTravelClaimSubmitLimitdays = Integer.parseInt(ds.XpGetAttriVal(
					"//li[@data-setting-name='Travel Claim Submit Limit']//div[1]//input[1][@type='hidden']","value"));
			ud.getRow(11).createCell(beforeCell).setCellValue(beforeTravelClaimSubmitLimitdays);
			ud.getRow(11).createCell(SettingAvailable).setCellValue("Yes");

		} catch (Exception e) {
			ud.getRow(11).createCell(SettingAvailable).setCellValue("No");
		}

		try {
			// Collecting the default setting of "Enable Check out Date Option in Travel
			// Application"
			int beforeEnableCheckoutDateOptioninTravelApplication = Integer.parseInt(ds.XpGetAttriVal("//li[@data-setting-name='Enable Check out Date Option in Travel Application']//div[1]//input[1][@type='hidden']","value"));
			ud.getRow(12).createCell(beforeCell).setCellValue(beforeEnableCheckoutDateOptioninTravelApplication);
			ud.getRow(12).createCell(SettingAvailable).setCellValue("Yes");

		} catch (Exception e) {
			ud.getRow(12).createCell(SettingAvailable).setCellValue("No");
		}

		try {
			// Collecting the default setting of "Enable Instruct By Employee Column in
			// Travel Application"
			int beforeEnableInstructByEmployeeColumninTravelApplication = Integer.parseInt(ds.XpGetAttriVal(
					"//li[@data-setting-name='Enable Instruct By Employee Column in Travel Application']//div[1]//input[1][@type='hidden']","value"));
			ud.getRow(13).createCell(beforeCell).setCellValue(beforeEnableInstructByEmployeeColumninTravelApplication);
			ud.getRow(13).createCell(SettingAvailable).setCellValue("Yes");

		} catch (Exception e) {
			ud.getRow(13).createCell(SettingAvailable).setCellValue("No");
		}

		try {
			// Collecting the default setting of "Enable International Travel"
			int beforeEnableInternationalTravel = Integer.parseInt(ds.XpGetAttriVal("//li[@data-setting-name='Enable International Travel']//div[1]//input[1][@type='hidden']","value"));
			ud.getRow(14).createCell(beforeCell).setCellValue(beforeEnableInternationalTravel);
			ud.getRow(14).createCell(SettingAvailable).setCellValue("Yes");

		} catch (Exception e) {
			ud.getRow(14).createCell(SettingAvailable).setCellValue("No");
		}

		int beforeEnableTravelTypeinTravelModuleTravelExpense = 0;
		try {
			// Collecting the default setting of "Enable Travel Type in Travel Module /
			// Travel Expense"
			beforeEnableTravelTypeinTravelModuleTravelExpense = Integer.parseInt(ds.XpGetAttriVal(
					"//li[@data-setting-name='Enable Travel Type in Travel Module / Travel Expense']//div[1]//input[1][@type='hidden']"
					,"value"));
			ud.getRow(15).createCell(beforeCell).setCellValue(beforeEnableTravelTypeinTravelModuleTravelExpense);
			ud.getRow(15).createCell(SettingAvailable).setCellValue("Yes");

		} catch (Exception e) {
			ud.getRow(15).createCell(SettingAvailable).setCellValue("No");
		}

		try {
			// Collecting the default setting of "Hide/Show SONo TextBox Prefix"
			int beforeHideShowSONoTextBoxPrefix = Integer.parseInt(ds.XpGetAttriVal(
					"//li[@data-setting-name='Hide/Show SONo TextBox Prefix']//div[1]//input[1][@type='hidden']"
					,"value"));
			ud.getRow(16).createCell(beforeCell).setCellValue(beforeHideShowSONoTextBoxPrefix);
			ud.getRow(16).createCell(SettingAvailable).setCellValue("Yes");

		} catch (Exception e) {
			ud.getRow(16).createCell(SettingAvailable).setCellValue("No");
		}

		try {
			// Collecting the default setting of "Hide/Show Reason List"
			int beforeHideShowReasonList = Integer.parseInt(ds.XpGetAttriVal(
					"//li[@data-setting-name='Hide/Show Reason List']//div[1]//input[1][@type='hidden']","value"));
			ud.getRow(17).createCell(beforeCell).setCellValue(beforeHideShowReasonList);
			ud.getRow(17).createCell(SettingAvailable).setCellValue("Yes");

		} catch (Exception e) {
			ud.getRow(17).createCell(SettingAvailable).setCellValue("No");
		}

		try {
			// Collecting the default setting of "Enable Advance in Travel "
			int beforeEnableAdvanceinTravel = Integer.parseInt(ds.XpGetAttriVal(
					"//li[@data-setting-name='Enable Advance in Travel']//div[1]//input[1][@type='hidden']"	,"value"));
			ud.getRow(18).createCell(beforeCell).setCellValue(beforeEnableAdvanceinTravel);
			ud.getRow(18).createCell(SettingAvailable).setCellValue("Yes");

		} catch (Exception e) {
			ud.getRow(18).createCell(SettingAvailable).setCellValue("No");
		}

		try {
			// Collecting the default setting of "Enable Travel Tracking in Travel Module "
			int beforeEnableTravelTrackinginTravelModule = Integer.parseInt(ds.XpGetAttriVal(
					"//li[@data-setting-name='Enable Travel Tracking in Travel Module']//div[1]//input[1][@type='hidden']"
					,"value"));
			ud.getRow(19).createCell(beforeCell).setCellValue(beforeEnableTravelTrackinginTravelModule);
			ud.getRow(19).createCell(SettingAvailable).setCellValue("Yes");

		} catch (Exception e) {
			ud.getRow(19).createCell(SettingAvailable).setCellValue("No");
		}

		try {
			// Collecting the default setting of "Add Other Employees In Travel Settlement "
			int beforeAddOtherEmployeesInTravelSettlement = Integer.parseInt(ds.XpGetAttriVal("//li[@data-setting-name='Add Other Employees In Travel Settlement']//div[1]//input[1][@type='hidden']"
					,"value"));
			ud.getRow(20).createCell(beforeCell).setCellValue(beforeAddOtherEmployeesInTravelSettlement);
			ud.getRow(20).createCell(SettingAvailable).setCellValue("Yes");

		} catch (Exception e) {
			ud.getRow(20).createCell(SettingAvailable).setCellValue("No");
		}

		try {
			// Collecting the default setting of "Enable From-To Place in Travel "
			int beforeEnableFrom_ToPlaceInTravel = Integer.parseInt(ds.XpGetAttriVal("//li[@data-setting-name='Enable From-To Place in Travel']//div[1]//input[1][@type='hidden']"
					,"value"));
			ud.getRow(21).createCell(beforeCell).setCellValue(beforeEnableFrom_ToPlaceInTravel);
			ud.getRow(21).createCell(SettingAvailable).setCellValue("Yes");

		} catch (Exception e) {
			ud.getRow(21).createCell(SettingAvailable).setCellValue("No");
		}









		ex.TravelAdminFileWrite();
		int test = (int) ud.getRow(15).getCell(beforeCell).getNumericCellValue();
		if (test == beforeEnableTravelTypeinTravelModuleTravelExpense) {
			Assert.assertTrue(true);

		}

	}

	//@Test(dependsOnMethods = "travelAdminSettingsCollection")
	public static void adminSettingsNewChange() throws Exception {		

		ds.ImpWait(5);

		Sheet ud = ex.TravelAdminGetSheet("Admin_Settings_Data");

		int settingCell = 1;
		int beforeCell = 2;
		int afterCell = 3;

		// Getting the default admin settings details
		int beforeEnableProject = (int) ud.getRow(7).getCell(beforeCell).getNumericCellValue();
		int beforePurposeColumnMandatory = (int) ud.getRow(8).getCell(beforeCell).getNumericCellValue();
		int beforeLeaveSelectionOnDuty = (int) ud.getRow(9).getCell(beforeCell).getNumericCellValue();
		int beforeApprovalAmountshouldnotbegreaterthanClaimAmount = (int) ud.getRow(10).getCell(beforeCell)
				.getNumericCellValue();
		int beforeTravelClaimSubmitLimitdays = (int) ud.getRow(11).getCell(beforeCell).getNumericCellValue();
		int beforeEnableCheckoutDateOptioninTravelApplication = (int) ud.getRow(12).getCell(beforeCell)
				.getNumericCellValue();
		int beforeEnableInstructByEmployeeColumninTravelApplication = (int) ud.getRow(13).getCell(beforeCell)
				.getNumericCellValue();
		int beforeEnableInternationalTravel = (int) ud.getRow(14).getCell(beforeCell).getNumericCellValue();
		int beforeEnableTravelTypeinTravelModuleTravelExpense = (int) ud.getRow(15).getCell(beforeCell)
				.getNumericCellValue();
		int beforeHideShowSONoTextBoxPrefix = (int) ud.getRow(16).getCell(beforeCell).getNumericCellValue();
		int beforeHideShowReasonList = (int) ud.getRow(17).getCell(beforeCell).getNumericCellValue();
		int beforeEnableAdvanceinTravel = (int) ud.getRow(18).getCell(beforeCell).getNumericCellValue();
		int beforeEnableTravelTrackinginTravelModule = (int) ud.getRow(19).getCell(beforeCell).getNumericCellValue();
		int beforeAddOtherEmployeesInTravelSettlement = (int) ud.getRow(20).getCell(beforeCell).getNumericCellValue();
		int beforeEnableFrom_ToPlaceInTravel = (int) ud.getRow(21).getCell(beforeCell).getNumericCellValue();


		// Getting the Admin settings change details
		int afterEnableProject = (int) ud.getRow(7).getCell(afterCell).getNumericCellValue();
		int afterPurposeColumnMandatory = (int) ud.getRow(8).getCell(afterCell).getNumericCellValue();
		int afterLeaveSelectionOnDuty = (int) ud.getRow(9).getCell(afterCell).getNumericCellValue();
		int afterApprovalAmountshouldnotbegreaterthanClaimAmount = (int) ud.getRow(10).getCell(afterCell)
				.getNumericCellValue();
		int afterTravelClaimSubmitLimitdays = (int) ud.getRow(11).getCell(afterCell).getNumericCellValue();
		int afterEnableCheckoutDateOptioninTravelApplication = (int) ud.getRow(12).getCell(afterCell)
				.getNumericCellValue();
		int afterEnableInstructByEmployeeColumninTravelApplication = (int) ud.getRow(13).getCell(afterCell)
				.getNumericCellValue();
		int afterEnableInternationalTravel = (int) ud.getRow(14).getCell(afterCell).getNumericCellValue();
		int afterEnableTravelTypeinTravelModuleTravelExpense = (int) ud.getRow(15).getCell(afterCell)
				.getNumericCellValue();
		int afterHideShowSONoTextBoxPrefix = (int) ud.getRow(16).getCell(afterCell).getNumericCellValue();
		int afterHideShowReasonList = (int) ud.getRow(17).getCell(afterCell).getNumericCellValue();
		int afterEnableAdvanceinTravel = (int) ud.getRow(18).getCell(afterCell).getNumericCellValue();
		int afterEnableTravelTrackinginTravelModule = (int) ud.getRow(19).getCell(afterCell).getNumericCellValue();
		int afterAddOtherEmployeesInTravelSettlement = (int) ud.getRow(20).getCell(afterCell).getNumericCellValue();
		int afterEnableFrom_ToPlaceInTravel = (int) ud.getRow(21).getCell(afterCell).getNumericCellValue();


		// Getting the Admin settings change details
		String settingEnableProject = ud.getRow(7).getCell(settingCell).getStringCellValue();
		String settingPurposeColumnMandatory = ud.getRow(8).getCell(settingCell).getStringCellValue();
		String settingLeaveSelectionOnDuty = ud.getRow(9).getCell(settingCell).getStringCellValue();
		String settingApprovalAmountshouldnotbegreaterthanClaimAmount = ud.getRow(10).getCell(settingCell)
				.getStringCellValue();
		String settingTravelClaimSubmitLimitdays = ud.getRow(11).getCell(settingCell).getStringCellValue();
		String settingEnableCheckoutDateOptioninTravelApplication = ud.getRow(12).getCell(settingCell)
				.getStringCellValue();
		String settingEnableInstructByEmployeeColumninTravelApplication = ud.getRow(13).getCell(settingCell)
				.getStringCellValue();
		String settingEnableInternationalTravel = ud.getRow(14).getCell(settingCell).getStringCellValue();
		String settingEnableTravelTypeinTravelModuleTravelExpense = ud.getRow(15).getCell(settingCell)
				.getStringCellValue();
		String settingHideShowSONoTextBoxPrefix = ud.getRow(16).getCell(settingCell).getStringCellValue();
		String settingHideShowReasonList = ud.getRow(17).getCell(settingCell).getStringCellValue();
		String settingEnableAdvanceinTravel = ud.getRow(18).getCell(settingCell).getStringCellValue();
		String settingEnableTravelTrackinginTravelModule = ud.getRow(19).getCell(settingCell).getStringCellValue();
		String settingAddOtherEmployeesInTravelSettlement = ud.getRow(20).getCell(settingCell).getStringCellValue();
		String settingEnableFrom_ToPlaceInTravel = ud.getRow(21).getCell(settingCell).getStringCellValue();



		// Change the Enable Project in Travel Settings if Both values are not same and Settings should be Available
		if (settingEnableProject.equalsIgnoreCase("yes")) {
			if (!(afterEnableProject == beforeEnableProject)) {
				ds.xClick("//label[@for='chk_Enable Project in Travel']//span[@class='onoffswitch-switch']");
			}
		}



		// Change the Purpose Column Mandatory in Travel Application Settings if Both values are not same and Settings should be Available
		if (settingPurposeColumnMandatory.equalsIgnoreCase("yes")) {
			if (!(afterPurposeColumnMandatory == beforePurposeColumnMandatory)) {
				ds.xClick(
						"//label[@for='chk_Purpose Column Mandatory in Travel Application']//span[@class='onoffswitch-switch']");
			}
		}



		// Change the Leave Selection [On Duty] Mandatory for Travel Settings if Both values are not same and Settings should be Available
		if (settingLeaveSelectionOnDuty.equalsIgnoreCase("yes")) {
			if (!(afterLeaveSelectionOnDuty == beforeLeaveSelectionOnDuty)) {
				ds.xClick(
						"//label[@for='chk_Leave Selection [On Duty] Mandatory for Travel']//span[@class='onoffswitch-switch']");
			}
		}



		// Change the In Travel Settlement Approval -- Approval Amount should not be greater than Claim Amount: Settings if Both values are not same and Settings should be Available
		if (settingApprovalAmountshouldnotbegreaterthanClaimAmount.equalsIgnoreCase("yes")) {
			if (!(afterApprovalAmountshouldnotbegreaterthanClaimAmount == beforeApprovalAmountshouldnotbegreaterthanClaimAmount)) {
				ds.xClick(
						"//label[@for='chk_In Travel Settlement Approval -- Approval Amount should not be greater than Claim Amount']//span[@class='onoffswitch-switch']");
			}
		}


		// Change the Travel Claim Submit Limit (days) Settings if Both values are not same and Settings should be Available
		if (settingTravelClaimSubmitLimitdays.equalsIgnoreCase("yes")) {
			if (!(afterTravelClaimSubmitLimitdays == beforeTravelClaimSubmitLimitdays)) {

				//				try {
				//					WebElement element = driver.findElement(By.xpath(
				//							"//li[@data-setting-name='Travel Claim Submit Limit']//div[1]//input[1][@type='hidden']"));
				//					String value = String.valueOf(afterAddOtherEmployeesInTravelSettlement);
				//					JavascriptExecutor js = (JavascriptExecutor) driver;
				//					js.executeScript("arguments[0].setAttribute('value', " + value + ")", element);
				//				} catch (Exception e) {
				int currentValue = beforeTravelClaimSubmitLimitdays;
				if (currentValue > afterTravelClaimSubmitLimitdays) {
					// reduce the value 5 , 1
					int reducer = currentValue - afterTravelClaimSubmitLimitdays;
					for (int i = 1; i <= reducer; i++) {
						//Thread.sleep(100);
						ds.xClick(
								"//li[@data-setting-name='Travel Claim Submit Limit']//div[@class='dp-numberPicker-sub'][normalize-space()='-']");
					}
				}

				if (currentValue < afterTravelClaimSubmitLimitdays) {
					// increase the value 1, 5
					int increaser = afterTravelClaimSubmitLimitdays - currentValue;
					for (int i = 1; i <= increaser; i++) {
						//Thread.sleep(100);
						ds.xClick(
								"//li[@data-setting-name='Travel Claim Submit Limit']//div[@class='dp-numberPicker-add'][normalize-space()='+']");
					}
				}
			}

		}
		//}

		// Change the Enable Check out Date Option in Travel Application Settings if Both values are not same and Settings should be Available
		if (settingEnableCheckoutDateOptioninTravelApplication.equalsIgnoreCase("yes")) {
			if (!(afterEnableCheckoutDateOptioninTravelApplication == beforeEnableCheckoutDateOptioninTravelApplication)) {
				ds.xClick(
						"//label[@for='chk_Enable Check out Date Option in Travel Application']//span[@class='onoffswitch-switch']");
			}
		}


		// Change the Enable Instruct By Employee Column in Travel Application Settings if Both values are not same and Settings should be Available
		if (settingEnableInstructByEmployeeColumninTravelApplication.equalsIgnoreCase("yes")) {
			if (!(afterEnableInstructByEmployeeColumninTravelApplication == beforeEnableInstructByEmployeeColumninTravelApplication)) {
				ds.xClick(
						"//label[@for='chk_Enable Instruct By Employee Column in Travel Application']//span[@class='onoffswitch-switch']");
			}
		}



		// Change the Enable International Travel Settings if Both values are not same and Settings should be Available
		if (settingEnableInternationalTravel.equalsIgnoreCase("yes")) {
			if (!(afterEnableInternationalTravel == beforeEnableInternationalTravel)) {
				ds.xClick("//label[@for='chk_Enable International Travel']//span[@class='onoffswitch-switch']");
			}
		}



		// Change the Enable Travel Type in Travel Module / Travel Expense Settings if Both values are not same and Settings should be Available
		if (settingEnableTravelTypeinTravelModuleTravelExpense.equalsIgnoreCase("yes")) {
			if (!(afterEnableTravelTypeinTravelModuleTravelExpense == beforeEnableTravelTypeinTravelModuleTravelExpense)) {
				ds.xClick(
						"//label[@for='chk_Enable Travel Type in Travel Module / Travel Expense']//span[@class='onoffswitch-switch']");
			}
		}



		// Change the Hide/Show SONo TextBox Prefix: Settings if Both values are not same and Settings should be Available
		if (settingHideShowSONoTextBoxPrefix.equalsIgnoreCase("yes")) {
			if (!(afterHideShowSONoTextBoxPrefix == beforeHideShowSONoTextBoxPrefix)) {
				ds.xClick("//label[@for='chk_Hide/Show SONo TextBox Prefix']//span[@class='onoffswitch-switch']");
			}
		}

		// Change the Hide/Show Reason List Settings if Both values are not same and Settings should be Available
		if (settingHideShowReasonList.equalsIgnoreCase("yes")) {
			if (!(afterHideShowReasonList == beforeHideShowReasonList)) {
				ds.xClick("//label[@for='chk_Hide/Show Reason List']//span[@class='onoffswitch-switch']");
			}
		}


		// Change the Enable Advance in Travel Settings if Both values are not same and Settings should be Available
		if (settingEnableAdvanceinTravel.equalsIgnoreCase("yes")) {
			if (!(afterEnableAdvanceinTravel == beforeEnableAdvanceinTravel)) {
				ds.xClick("//label[@for='chk_Enable Advance in Travel']//span[@class='onoffswitch-switch']");
			}
		}


		// Change the Enable Travel Tracking in Travel Module Settings if Both values are not same and Settings should be Available
		if (settingEnableTravelTrackinginTravelModule.equalsIgnoreCase("yes")) {
			if (!(afterEnableTravelTrackinginTravelModule == beforeEnableTravelTrackinginTravelModule)) {
				ds.xClick(
						"//label[@for='chk_Enable Travel Tracking in Travel Module']//span[@class='onoffswitch-switch']");
			}
		}



		// Change the Add Other Employees In Travel Settlement Settings if Both values are not same and Settings should be Available
		if (settingAddOtherEmployeesInTravelSettlement.equalsIgnoreCase("yes")) {
			if (!(afterAddOtherEmployeesInTravelSettlement == beforeAddOtherEmployeesInTravelSettlement)) {
				ds.xClick(
						"//label[@for='chk_Add Other Employees In Travel Settlement']//span[@class='onoffswitch-switch']");
			}
		}


		// Change the Enable From_To Place In Travel Settings if Both values are not same and Settings should be Available
		if (settingEnableFrom_ToPlaceInTravel.equalsIgnoreCase("yes")) {
			if (!(afterEnableFrom_ToPlaceInTravel == beforeEnableFrom_ToPlaceInTravel)) {
				ds.xClick(
						"//label[@for='chk_Enable From-To Place in Travel']//span[@class='onoffswitch-switch']");
			}
		}








		ds.idClick("ctl00_ContentPlaceHolder2_tcGusetCaption_TabPanel3_btnAdd_General");
		boolean updated=ds.xDisplayed("//button[normalize-space()='OK']");
		Assert.assertTrue(updated); // //
		ds.xClick("//button[normalize-space()='OK']");


	}

	@Test(dependsOnMethods = "Travel_Admin_Login",priority = 2)
	public static void travelModeMasterCreation() throws Exception {
		Sheet Travel_Modes_Creation = ex.TravelAdminGetSheet("Travel_Modes_Creation");

		try {
			ds.xClick("//span[normalize-space()='Masters']");
			ds.xClick("//span[normalize-space()='Travel Master']");
			ds.xClick("//span[normalize-space()='Travel Mode Master']");
		} catch (Exception e) {
			ds.xClick("//a[@href='/admin_associates/travel-mode-master']");
		}

		try {
			ds.xClick("//input[@class='showallbutton']");	// click on the Show all Button
		} catch (Exception e) {		}

		int ExistingTotalTravelTypes=ds.xTotalRecords("//table[@id='tblrp']/tbody[1]/tr/td[2]"); // Getting the size of the Table rows

		List<String> ExistingExpenseTypes = new ArrayList<String>();
		List<String> ExcelFileCreationExpenseTypes = new ArrayList<String>();

		for(int i=1;i<=ExistingTotalTravelTypes;i++) {
			String ExistingExpenseName = ds.XpGetText("//table[@id='tblrp']/tbody[1]/tr["+i+"]/td[2]");
			ExistingExpenseTypes.add(ExistingExpenseName);			
		}

		int totalCreationModesInExcel = (int)Travel_Modes_Creation.getRow(0).getCell(1).getNumericCellValue();
		for(int i=1;i<=totalCreationModesInExcel;i++) {
			String CreationExpenseName = Travel_Modes_Creation.getRow(i+1).getCell(0).getStringCellValue();
			ExcelFileCreationExpenseTypes.add(CreationExpenseName);			
		}		

		List<String> NewCreatingTravelModes = ExcelFileCreationExpenseTypes.stream().filter(item -> !ExistingExpenseTypes.contains(item)).collect(Collectors.toList()); 

		int newTotalCreatingTravelModes = NewCreatingTravelModes.size();

		for(int i=1;i<=newTotalCreatingTravelModes;i++) {
			ds.idClick("ctl00_ContentPlaceHolder2_btn_travel_add");

			String ExpectedTravelName = NewCreatingTravelModes.get(i-1);

			int rowNum=0;

			for(int a =1;a<=totalCreationModesInExcel;a++) {
				String ActualTravelName = Travel_Modes_Creation.getRow(a+1).getCell(0).getStringCellValue();
				if(ExpectedTravelName.equalsIgnoreCase(ActualTravelName)) {
					rowNum=a+1;
					//System.out.println("Row Number="+rowNum);
					break;
				}
			}


			String Travel_Mode_Name = Travel_Modes_Creation.getRow(rowNum).getCell(0).getStringCellValue();
			boolean GST_Applicable = Travel_Modes_Creation.getRow(rowNum).getCell(1).getBooleanCellValue();
			String Mode_Type = Travel_Modes_Creation.getRow(rowNum).getCell(2).getStringCellValue();

			ds.idSendkeys("ctl00_ContentPlaceHolder2_txtTravel", Travel_Mode_Name);
			if(GST_Applicable==true) {
				ds.idClick("ctl00_ContentPlaceHolder2_Chk_Gst");
			}
			ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlModeType", Mode_Type);

			ds.idClick("ctl00_ContentPlaceHolder2_rpDesig_ctl00_Checkbox7");

			ds.idClick("ctl00_ContentPlaceHolder2_btnAdd");

			try {
				ds.xClick("//button[normalize-space()='OK']");
			} catch (Exception e) {
				ds.TakeScreenshotOnImage("Unable to save the Travel Type master ", "Unable to save the Travel Type master","Travel Type Master");
			}


		}

	}


	//@Test(dependsOnMethods = "Travel_Admin_Login", priority = 4)
	public static void Travel_Expense_Type_Master_Creation() throws Exception {
		ds.ImpWait(6);
		
		Sheet Travel_Expense_Creation = ex.TravelAdminGetSheet("Travel_Expense_Creation");

		try {
			ds.xClick("//span[normalize-space()='Masters']");
			ds.xClick("//span[normalize-space()='Travel Master']");
			ds.xClick("//span[normalize-space()='Expense Type Master']");
		} catch (Exception e) {
			ds.xClick("//a[@href='/admin_associates/master-expense-type']");
		}

		try{ds.xClick("//input[@class='showallbutton']");}
		catch (Exception e) {
		}// click on the Show all Button
		int totalRecords=ds.xTotalRecords("//table[@id='tblrp']/tbody[1]/tr/td[2]"); // Getting the size of the Table rows

		List<String> ExistingExpenseTypes = new ArrayList<String>();
		List<String> ExcelFileCreationExpenseTypes = new ArrayList<String>();

		for(int i=1;i<=totalRecords;i++) {
			String ExistingExpenseName = ds.XpGetText("//table[@id='tblrp']/tbody[1]/tr["+i+"]/td[2]");
			ExistingExpenseTypes.add(ExistingExpenseName);			
		}

		int totalCreationExpesesInExcel = (int)Travel_Expense_Creation.getRow(0).getCell(1).getNumericCellValue();
		for(int i=1;i<=totalCreationExpesesInExcel;i++) {
			String CreationExpenseName = Travel_Expense_Creation.getRow(i+1).getCell(0).getStringCellValue();
			ExcelFileCreationExpenseTypes.add(CreationExpenseName);			
		}		
		
		List<String> NewCreatingTravelExpenses = ExcelFileCreationExpenseTypes.stream().filter(item -> !ExistingExpenseTypes.contains(item)).collect(Collectors.toList()); 

		int newTotalCreatingTravelExpenses = NewCreatingTravelExpenses.size();
		
		for(int i=1;i<=newTotalCreatingTravelExpenses;i++) {
			ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");
			
			String ExpenseName = NewCreatingTravelExpenses.get(i-1);
			
			int rowNum=0;
			
			for(int a =1;a<=totalCreationExpesesInExcel;a++) {
				String ExpectedExpeseName = Travel_Expense_Creation.getRow(a+1).getCell(0).getStringCellValue();
				if(ExpectedExpeseName.equalsIgnoreCase(ExpenseName)) {
					rowNum=a+1;
					//System.out.println("Row Number="+rowNum);
					break;
				}
			}
			
			int Expense_Type_Name_Column_No = 0;
			int Expense_Code_Column_No = 1;
			int Show_From_Time_Column_No = 2;
			int City_Category_Wise_Column_No = 3;
			int Expense_Amount_Grade_Column_No = 4;
			int Expense_Amount_Designation_Column_No = 5;
			int Add_to_Overlimit_Column_No = 6;
			int Pre_Post_Date_disable_Column_No = 7;
			int Fuel_Rate_Column_No = 8;
			int Paid_Percentage_When_Receipt_Missing_Column_No = 9;
			int Deduction_Percentage_Column_No = 10;
			int Display_Travel_Mode_Column_No = 11;
			int GST_Applicable_Column_No = 12;
			int No_of_Days_Column_No = 13;
			int Guest_Name_Column_No = 14;
			int Effective_date_Column_No = 15;

			
			
			String Expense_Type_Name = Travel_Expense_Creation.getRow(rowNum).getCell(Expense_Type_Name_Column_No).getStringCellValue();
			String Expense_Code = Travel_Expense_Creation.getRow(rowNum).getCell(Expense_Code_Column_No).getStringCellValue();
			boolean Show_From_Time = Travel_Expense_Creation.getRow(rowNum).getCell(Show_From_Time_Column_No).getBooleanCellValue();
			boolean City_Category_Wise = Travel_Expense_Creation.getRow(rowNum).getCell(City_Category_Wise_Column_No).getBooleanCellValue();
			boolean Expense_Amount_Grade = Travel_Expense_Creation.getRow(rowNum).getCell(Expense_Amount_Grade_Column_No).getBooleanCellValue();
			boolean Expense_Amount_Designation = Travel_Expense_Creation.getRow(rowNum).getCell(Expense_Amount_Designation_Column_No).getBooleanCellValue();
			boolean Add_to_Overlimit = Travel_Expense_Creation.getRow(rowNum).getCell(Add_to_Overlimit_Column_No).getBooleanCellValue();
			boolean Pre_Post_Date_disable = Travel_Expense_Creation.getRow(rowNum).getCell(Pre_Post_Date_disable_Column_No).getBooleanCellValue();
			boolean Fuel_Rate = Travel_Expense_Creation.getRow(rowNum).getCell(Fuel_Rate_Column_No).getBooleanCellValue();
			boolean Paid_Percentage_When_Receipt_Missing = Travel_Expense_Creation.getRow(rowNum).getCell(Paid_Percentage_When_Receipt_Missing_Column_No).getBooleanCellValue();
			double Deduction_Percentage = Travel_Expense_Creation.getRow(rowNum).getCell(Deduction_Percentage_Column_No).getNumericCellValue();
			boolean Display_Travel_Mode = Travel_Expense_Creation.getRow(rowNum).getCell(Display_Travel_Mode_Column_No).getBooleanCellValue();
			boolean GST_Applicable = Travel_Expense_Creation.getRow(rowNum).getCell(GST_Applicable_Column_No).getBooleanCellValue();
			boolean No_of_Days = Travel_Expense_Creation.getRow(rowNum).getCell(No_of_Days_Column_No).getBooleanCellValue();
			boolean Guest_Name = Travel_Expense_Creation.getRow(rowNum).getCell(Guest_Name_Column_No).getBooleanCellValue();
			Date Effective_date = Travel_Expense_Creation.getRow(rowNum).getCell(Effective_date_Column_No).getDateCellValue();

		
			ds.idSendkeys("ctl00_ContentPlaceHolder2_txtExpenseName", Expense_Type_Name);
			ds.idSendkeys("ctl00_ContentPlaceHolder2_txtExpTypGrp", Expense_Code);
			
			if(Show_From_Time==true) {
				ds.idClick("ctl00_ContentPlaceHolder2_Chk_Travl");
			}

			if(City_Category_Wise==true) {
				ds.idClick("ctl00_ContentPlaceHolder2_chkCityCat");
			}
			if(Expense_Amount_Grade==true) {
				ds.idClick("ctl00_ContentPlaceHolder2_chkgrd");
			}
			if(Expense_Amount_Designation==true) {
				ds.idClick("ctl00_ContentPlaceHolder2_ChkDesig");
			}
			if(Add_to_Overlimit==true) {
				ds.idClick("ctl00_ContentPlaceHolder2_chk_ovrlmit");
			}
			if(Pre_Post_Date_disable==true) {
				ds.idClick("ctl00_ContentPlaceHolder2_chk_preepostdate");
			}
			if(Fuel_Rate==true) {
				ds.idClick("ctl00_ContentPlaceHolder2_chk_is_petrol");
			}
			if(Paid_Percentage_When_Receipt_Missing==true) {
				ds.idClick("ctl00_ContentPlaceHolder2_chk_deductper");
				Thread.sleep(750);
				ds.idSendkeys("ctl00_ContentPlaceHolder2_txtper", Deduction_Percentage);
			}
			if(Display_Travel_Mode==true) {
				ds.idClick("ctl00_ContentPlaceHolder2_chk_travel_mode");
			}
			if(GST_Applicable==true) {
				ds.idClick("ctl00_ContentPlaceHolder2_Chk_Gst");
			}
			if(No_of_Days==true) {
				ds.idClick("");
			}
			if(Guest_Name==true) {
				ds.idClick("");
			}

			ds.idSelectDate("ctl00_ContentPlaceHolder2_txtEffectiveDate", Effective_date);
			
			// clicks to display table
			ds.idClick("ctl00_ContentPlaceHolder2_lnk_mxlmt");
			
			Thread.sleep(750);
			ds.idClick("__tab_ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search");// clicks on City Category
			
			// TODO Condition table 1
			if(!City_Category_Wise&&!Fuel_Rate&&Expense_Amount_Grade) {
				String ID="Table6";				
				int TotalGrades = ds.xTotalRecords("//table[@id='"+ID+"']//tbody/tr//td[1]/input");				  
				  
				  for(int b =1;b<=TotalGrades;b++) {
					  int randomNumber = ThreadLocalRandom.current().nextInt(500, 1500);
					  ds.xClick("//table[@id='"+ID+"']//tbody/tr["+b+"]/td[1]/input");
					  ds.xSendkeys("//table[@id='"+ID+"']//tbody/tr["+b+"]/td[3]/input",randomNumber);					  
				  }
				  ds.xClick("//img[@title='Close']"); // Close the Expense Table
			}
			
			// TODO Condition table 2
			else if(City_Category_Wise&&!Fuel_Rate&&Expense_Amount_Grade) {
				String ID="ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search_grd_grade";				
				int TotalGrades = ds.xTotalRecords("//table[@id='"+ID+"']//tbody/tr//td[1]/input");				  

				for(int b =1;b<=TotalGrades;b++) {
					int randomNumber = ThreadLocalRandom.current().nextInt(500, 1500);
					ds.xClick("//table[@id='"+ID+"']//tbody/tr["+(b+1)+"]/td[1]/input");
					ds.xSendkeys("//table[@id='"+ID+"']//tbody/tr["+(b+1)+"]/td[3]/input",randomNumber);					  
				}
				ds.xClick("//img[@title='Close']"); // Close the Expense Table
			}
			
			// TODO Condition table 3
			else if(City_Category_Wise&&!Fuel_Rate&&Expense_Amount_Designation) {
				String ID="ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search_grd_desig";				
				int TotalGrades = ds.xTotalRecords("//table[@id='"+ID+"']//tbody/tr//td[1]/input");				  

				for(int b =1;b<=TotalGrades;b++) {
					int randomNumber = ThreadLocalRandom.current().nextInt(500, 1500);
					ds.xClick("//table[@id='"+ID+"']//tbody/tr["+(b+1)+"]/td[1]/input");
					ds.xSendkeys("//table[@id='"+ID+"']//tbody/tr["+(b+1)+"]/td[3]/input",randomNumber);					  
				}
				ds.xClick("//img[@title='Close']"); // Close the Expense Table
			}
			
			// TODO Condition table 4
			else if(!City_Category_Wise&&Fuel_Rate&&Expense_Amount_Grade) {
				String ID="Table6";				
				int TotalGrades = ds.xTotalRecords("//table[@id='"+ID+"']//tbody/tr//td[1]/input");				  

				for(int b =1;b<=TotalGrades;b++) {
					int MaxKilometer = ThreadLocalRandom.current().nextInt(100,999);
					int RatePerKM = ThreadLocalRandom.current().nextInt(4, 10);
					ds.xClick("//table[@id='"+ID+"']//tbody/tr["+(b)+"]/td[1]/input");
					ds.xSendkeys("//table[@id='"+ID+"']//tbody/tr["+(b)+"]/td[3]/input",RatePerKM);	
					ds.xSendkeys("//table[@id='"+ID+"']//tbody/tr["+(b)+"]/td[4]/input",MaxKilometer);	
				}
				ds.xClick("//img[@title='Close']"); // Close the Expense Table
			}
			
			// TODO Condition table 5
			else if(!City_Category_Wise&&Fuel_Rate&&Expense_Amount_Designation) {
				String ID="Table4";				
				int TotalGrades = ds.xTotalRecords("//table[@id='"+ID+"']//tbody/tr//td[1]/input");				  

				for(int b =1;b<=TotalGrades;b++) {
					int MaxKilometer = ThreadLocalRandom.current().nextInt(100,999);
					int RatePerKM = ThreadLocalRandom.current().nextInt(4, 10);
					ds.xClick("//table[@id='"+ID+"']//tbody/tr["+(b)+"]/td[1]/input");
					ds.xSendkeys("//table[@id='"+ID+"']//tbody/tr["+(b)+"]/td[3]/input",RatePerKM);	
					ds.xSendkeys("//table[@id='"+ID+"']//tbody/tr["+(b)+"]/td[4]/input",MaxKilometer);	
				}				
				ds.xClick("//img[@title='Close']"); // Close the Expense Table
			}
			
			ds.idClick("ctl00_ContentPlaceHolder2_btn_Add");
			
			try {
				ds.xClick("//button[normalize-space()='OK']");
			} catch (Exception e) {
				ds.TakeScreenshotOnImage("Unable to save the Expese Type master ", "Unable to save the Expese Type master","Expense Type Master");
			}

		}

	}







}
