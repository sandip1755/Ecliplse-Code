package Travel_Application;

import java.time.Duration;

import org.apache.poi.ss.usermodel.Sheet;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseSetup.DriverSetup;
import CommonClasses.ExcelFIleHandler;
import  Delete_Excel_RowData.Delete_Admin_Data;

public class Travel_Admin_Data_Collection {

	 static WebDriver driver = DriverSetup.driver;

	//static String ConfigFile = "C:\\Users\\Heli\\Desktop\\Selenium ScreenShots\\excel fies\\Travel\\Travel_Admin_Settings.xlsx";

	@Test(priority = 1)
	public static void adminLogin() throws Exception {

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		Delete_Admin_Data.deleteAdminData();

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

	@Test(dependsOnMethods = "adminLogin", priority = 2)
	public static void travelAdminSettingsCollection() throws Exception {

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		DriverSetup ds = new DriverSetup();

		ExcelFIleHandler af =new ExcelFIleHandler();
		af.AdminFileOpen();

		Sheet ud = af.AdminGetSheet("Admin_Settings_Data");
		int SettingAvailable = 1;
		int beforeCell = 2;

		ds.xClick("//span[normalize-space()='Control Panel']");
		ds.xClick("//span[normalize-space()='Admin Settings']");
		ds.xClick("//span[normalize-space()='Admin Setting']");

		ds.xClick("//span[text()='General']");
		driver.findElement(By.xpath("//input[@placeholder='Enter Setting Name/Group Name or Description to search.']"))
				.sendKeys("travel");

		try {

			// Collecting the default setting of "Enable Project in Travel"
			int beforeEnableProject = Integer.parseInt(driver
					.findElement(By.xpath(
							"//li[@data-setting-name='Enable Project in Travel']//div[1]//input[1][@type='hidden']"))
					.getAttribute("value"));
			ud.getRow(7).createCell(beforeCell).setCellValue(beforeEnableProject);
			ud.getRow(7).createCell(SettingAvailable).setCellValue("Yes");
		} catch (Exception e) {
			ud.getRow(7).createCell(SettingAvailable).setCellValue("No");
		}

		try {

			// Collecting the default setting of " Purpose Column Mandatory in Travel
			// Application"
			int beforePurposeColumnMandatory = Integer.parseInt(driver.findElement(By.xpath(
					"//li[@data-setting-name='Purpose Column Mandatory in Travel Application']//div[1]//input[1][@type='hidden']"))
					.getAttribute("value"));
			ud.getRow(8).createCell(beforeCell).setCellValue(beforePurposeColumnMandatory);

			ud.getRow(8).createCell(SettingAvailable).setCellValue("Yes");
		} catch (Exception e) {
			ud.getRow(8).createCell(SettingAvailable).setCellValue("No");
		}

		try {
			// Collecting the default setting of "Leave Selection [On Duty] Mandatory for
			// Travel"
			int beforeLeaveSelectionOnDuty = Integer.parseInt(driver.findElement(By.xpath(
					"//li[@data-setting-name='Leave Selection [On Duty] Mandatory for Travel']//div[1]//input[1][@type='hidden']"))
					.getAttribute("value"));
			ud.getRow(9).createCell(beforeCell).setCellValue(beforeLeaveSelectionOnDuty);

			ud.getRow(9).createCell(SettingAvailable).setCellValue("Yes");

		} catch (Exception e) {
			ud.getRow(9).createCell(SettingAvailable).setCellValue("No");
		}

		try {
			// Collecting the default setting of "In Travel Settlement Approval -- Approval
			// Amount should not be greater than Claim Amount"
			int beforeApprovalAmountshouldnotbegreaterthanClaimAmount = Integer.parseInt(driver.findElement(By.xpath(
					"//li[@data-setting-name='In Travel Settlement Approval -- Approval Amount should not be greater than Claim Amount']//div[1]//input[1][@type='hidden']"))
					.getAttribute("value"));
			ud.getRow(10).createCell(beforeCell).setCellValue(beforeApprovalAmountshouldnotbegreaterthanClaimAmount);
			ud.getRow(10).createCell(SettingAvailable).setCellValue("Yes");

		} catch (Exception e) {
			ud.getRow(10).createCell(SettingAvailable).setCellValue("No");
		}

		try {
			// Collecting the default setting of "Travel Claim Submit Limit (days)"
			int beforeTravelClaimSubmitLimitdays = Integer.parseInt(driver
					.findElement(By.xpath(
							"//li[@data-setting-name='Travel Claim Submit Limit']//div[1]//input[1][@type='hidden']"))
					.getAttribute("value"));
			ud.getRow(11).createCell(beforeCell).setCellValue(beforeTravelClaimSubmitLimitdays);
			ud.getRow(11).createCell(SettingAvailable).setCellValue("Yes");

		} catch (Exception e) {
			ud.getRow(11).createCell(SettingAvailable).setCellValue("No");
		}

		try {
			// Collecting the default setting of "Enable Check out Date Option in Travel
			// Application"
			int beforeEnableCheckoutDateOptioninTravelApplication = Integer.parseInt(driver.findElement(By.xpath(
					"//li[@data-setting-name='Enable Check out Date Option in Travel Application']//div[1]//input[1][@type='hidden']"))
					.getAttribute("value"));
			ud.getRow(12).createCell(beforeCell).setCellValue(beforeEnableCheckoutDateOptioninTravelApplication);
			ud.getRow(12).createCell(SettingAvailable).setCellValue("Yes");

		} catch (Exception e) {
			ud.getRow(12).createCell(SettingAvailable).setCellValue("No");
		}

		try {
			// Collecting the default setting of "Enable Instruct By Employee Column in
			// Travel Application"
			int beforeEnableInstructByEmployeeColumninTravelApplication = Integer.parseInt(driver.findElement(By.xpath(
					"//li[@data-setting-name='Enable Instruct By Employee Column in Travel Application']//div[1]//input[1][@type='hidden']"))
					.getAttribute("value"));
			ud.getRow(13).createCell(beforeCell).setCellValue(beforeEnableInstructByEmployeeColumninTravelApplication);
			ud.getRow(13).createCell(SettingAvailable).setCellValue("Yes");

		} catch (Exception e) {
			ud.getRow(13).createCell(SettingAvailable).setCellValue("No");
		}

		try {
			// Collecting the default setting of "Enable International Travel"
			int beforeEnableInternationalTravel = Integer.parseInt(driver
					.findElement(By.xpath(
							"//li[@data-setting-name='Enable International Travel']//div[1]//input[1][@type='hidden']"))
					.getAttribute("value"));
			ud.getRow(14).createCell(beforeCell).setCellValue(beforeEnableInternationalTravel);
			ud.getRow(14).createCell(SettingAvailable).setCellValue("Yes");

		} catch (Exception e) {
			ud.getRow(14).createCell(SettingAvailable).setCellValue("No");
		}

		int beforeEnableTravelTypeinTravelModuleTravelExpense = 0;
		try {
			// Collecting the default setting of "Enable Travel Type in Travel Module /
			// Travel Expense"
			beforeEnableTravelTypeinTravelModuleTravelExpense = Integer.parseInt(driver.findElement(By.xpath(
					"//li[@data-setting-name='Enable Travel Type in Travel Module / Travel Expense']//div[1]//input[1][@type='hidden']"))
					.getAttribute("value"));
			ud.getRow(15).createCell(beforeCell).setCellValue(beforeEnableTravelTypeinTravelModuleTravelExpense);
			ud.getRow(15).createCell(SettingAvailable).setCellValue("Yes");

		} catch (Exception e) {
			ud.getRow(15).createCell(SettingAvailable).setCellValue("No");
		}

		try {
			// Collecting the default setting of "Hide/Show SONo TextBox Prefix"
			int beforeHideShowSONoTextBoxPrefix = Integer.parseInt(driver.findElement(By.xpath(
					"//li[@data-setting-name='Hide/Show SONo TextBox Prefix']//div[1]//input[1][@type='hidden']"))
					.getAttribute("value"));
			ud.getRow(16).createCell(beforeCell).setCellValue(beforeHideShowSONoTextBoxPrefix);
			ud.getRow(16).createCell(SettingAvailable).setCellValue("Yes");

		} catch (Exception e) {
			ud.getRow(16).createCell(SettingAvailable).setCellValue("No");
		}

		try {
			// Collecting the default setting of "Hide/Show Reason List"
			int beforeHideShowReasonList = Integer.parseInt(driver
					.findElement(By.xpath(
							"//li[@data-setting-name='Hide/Show Reason List']//div[1]//input[1][@type='hidden']"))
					.getAttribute("value"));
			ud.getRow(17).createCell(beforeCell).setCellValue(beforeHideShowReasonList);
			ud.getRow(17).createCell(SettingAvailable).setCellValue("Yes");

		} catch (Exception e) {
			ud.getRow(17).createCell(SettingAvailable).setCellValue("No");
		}

		try {
			// Collecting the default setting of "Enable Advance in Travel "
			int beforeEnableAdvanceinTravel = Integer.parseInt(driver
					.findElement(By.xpath(
							"//li[@data-setting-name='Enable Advance in Travel']//div[1]//input[1][@type='hidden']"))
					.getAttribute("value"));
			ud.getRow(18).createCell(beforeCell).setCellValue(beforeEnableAdvanceinTravel);
			ud.getRow(18).createCell(SettingAvailable).setCellValue("Yes");

		} catch (Exception e) {
			ud.getRow(18).createCell(SettingAvailable).setCellValue("No");
		}

		try {
			// Collecting the default setting of "Enable Travel Tracking in Travel Module "
			int beforeEnableTravelTrackinginTravelModule = Integer.parseInt(driver.findElement(By.xpath(
					"//li[@data-setting-name='Enable Travel Tracking in Travel Module']//div[1]//input[1][@type='hidden']"))
					.getAttribute("value"));
			ud.getRow(19).createCell(beforeCell).setCellValue(beforeEnableTravelTrackinginTravelModule);
			ud.getRow(19).createCell(SettingAvailable).setCellValue("Yes");

		} catch (Exception e) {
			ud.getRow(19).createCell(SettingAvailable).setCellValue("No");
		}

		try {
			// Collecting the default setting of "Add Other Employees In Travel Settlement "
			int beforeAddOtherEmployeesInTravelSettlement = Integer.parseInt(driver.findElement(By.xpath(
					"//li[@data-setting-name='Add Other Employees In Travel Settlement']//div[1]//input[1][@type='hidden']"))
					.getAttribute("value"));
			ud.getRow(20).createCell(beforeCell).setCellValue(beforeAddOtherEmployeesInTravelSettlement);
			ud.getRow(20).createCell(SettingAvailable).setCellValue("Yes");

		} catch (Exception e) {
			ud.getRow(20).createCell(SettingAvailable).setCellValue("No");
		}

		af.AdminFileWrite();
		int test = (int) ud.getRow(15).getCell(beforeCell).getNumericCellValue();
		if (test == beforeEnableTravelTypeinTravelModuleTravelExpense) {
			Assert.assertTrue(true);

		}

		af.AdminFileClose();

	}

	@Test(dependsOnMethods = "travelAdminSettingsCollection")
	public static void adminSettingsNewChange() throws Exception {

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		DriverSetup ds = new DriverSetup();

		ExcelFIleHandler af =new ExcelFIleHandler();
		af.AdminFileOpen();

		Sheet ud = af.AdminGetSheet("Admin_Settings_Data");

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

		  ds.idClick("ctl00_ContentPlaceHolder2_tcGusetCaption_TabPanel3_btnAdd_General");
		  boolean updated=ds.xDisplayed("//button[normalize-space()='OK']");
		  Assert.assertTrue(updated); // //
		  ds.xClick("//button[normalize-space()='OK']");
		  driver.navigate().refresh();

	}


	@Test(dependsOnMethods = "adminLogin",priority = 3)
	public static void travelModeMasterDataCollection() throws Exception {
		DriverSetup ds= new DriverSetup();

		ExcelFIleHandler af =new ExcelFIleHandler();
		af.AdminFileOpen();

		Sheet tmn = af.AdminGetSheet("Travel_Mode_Name");

		try {
			ds.xClick("//span[normalize-space()='Masters']");
			ds.xClick("//span[normalize-space()='Travel Master']");
			ds.xClick("//span[normalize-space()='Travel Mode Master']");
		} catch (Exception e) {
			ds.xClick("//a[@href='/admin_associates/travel-mode-master']");
		}

		ds.xClick("//input[@class='showallbutton']");	// click on the Show all Button
		int totalRecords=driver.findElements(By.xpath("//table[@id='tblrp']/tbody[1]/tr/td[2]")).size(); // Getting the size of the Table rows


		int travelModeNameCell=0;
		int gstApplicableCell=1;
		int modeTypeCell=2;


	for(int i=1;i<=totalRecords;i++) {

		String travelModeName	=ds.XpGetText("//table[@id='tblrp']/tbody[1]/tr["+i+"]/td[2]");
		String gstApplicable	=ds.XpGetText("//table[@id='tblrp']/tbody[1]/tr["+i+"]/td[3]");
		String modeType			=ds.XpGetText("//table[@id='tblrp']/tbody[1]/tr["+i+"]/td[4]");

		// Storing the values in the Excel sheet in Travel_Mode_Name page
		tmn.createRow(i);
		tmn.getRow(i).createCell(travelModeNameCell).setCellValue(travelModeName);
		tmn.getRow(i).createCell(gstApplicableCell).setCellValue(gstApplicable);
		tmn.getRow(i).createCell(modeTypeCell).setCellValue(modeType);

	}


		af.AdminFileWrite();


		af.AdminFileClose();

	}

@Test(dependsOnMethods = "adminLogin", priority = 4)
	public static void travelModesDesignationWise() throws Exception {

		DriverSetup ds= new DriverSetup();

		ExcelFIleHandler af =new ExcelFIleHandler();
		af.AdminFileOpen();

		Sheet dtm = af.AdminGetSheet("Desingnation_Travel_Modes");

		try {
			ds.xClick("//span[normalize-space()='Masters']");
			ds.xClick("//span[normalize-space()='Job Master']");
			ds.xClick("//span[normalize-space()='Designation Master']");
		} catch (Exception e) {
			ds.xClick("//a[@href='/admin_associates/master-designation']");
		}

		try {
			ds.xClick("//input[@class='showallbutton']");	// click on the Show all Button
		} catch (Exception e) {

		}

		int totalRecords=driver.findElements(By.xpath("//table[@id='tblrp']/tbody[1]/tr/td[2]")).size(); // Getting the size of the Table rows


		int DesignationCell=0;
		int TravelModeCell=1;
		int statusCell=2;
		int TravelModesOutsideCell=3;



	for(int i=1;i<=totalRecords;i++) {

		String Designation	=ds.XpGetText("//table[@id='tblrp']/tbody[1]/tr["+i+"]/td[2]");
		String 	status	=ds.XpGetText("//table[@id='tblrp']/tbody[1]/tr["+i+"]/td[9]");


		String 	TravelMode	="";
		String 	TravelModesOutside	="";

		if(i<10) {
			TravelModesOutside=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_rpDesignation_ctl0"+i+"_lbl_count_travelmode", "title");

		}else {
			TravelModesOutside=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_rpDesignation_ctl"+i+"_lbl_count_travelmode", "title");
		}

		ds.xClick("//table[@id='tblrp']/tbody[1]/tr["+i+"]/td[2]//a");



		int totalTravelModes=driver.findElements(By.xpath("//table[@id='tbltravelmode']/tbody/tr")).size()-1;

		for (int j = 1; j <= totalTravelModes; j++) {

			boolean typeChecked = driver.findElement(By.xpath("//table[@id='tbltravelmode']/tbody/tr["+ j + "]/td[1]/input")).isSelected();
			if (typeChecked) {
				String a = ds.XpGetText("//table[@id='tbltravelmode']/tbody/tr["+j+"]/td[2]");
				if(TravelMode.equals("")) {TravelMode=a;}
				else {
				TravelMode = TravelMode+ ","+a;
				}
			}
		}
		ds.idClick("ctl00_ContentPlaceHolder2_lnkback");
		// Storing the values in the Excel sheet in Travel_Mode_Name page

		dtm.createRow(i);
		dtm.getRow(i).createCell(DesignationCell).setCellValue(Designation);
		dtm.getRow(i).createCell(TravelModeCell).setCellValue(TravelMode);
		dtm.getRow(i).createCell(statusCell).setCellValue(status);
		dtm.getRow(i).createCell(TravelModesOutsideCell).setCellValue(TravelModesOutside);

	}

		af.AdminFileWrite();


		af.AdminFileClose();

	}

@Test(dependsOnMethods = "adminLogin", priority = 5)
	public static void collectingExpenseTypeMasterData() throws Exception {


		DriverSetup ds= new DriverSetup();
		ExcelFIleHandler af =new ExcelFIleHandler();
		af.AdminFileOpen();

		Sheet ett = af.AdminGetSheet("Expense Type Master");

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
		int totalRecords=driver.findElements(By.xpath("//table[@id='tblrp']/tbody[1]/tr/td[2]")).size(); // Getting the size of the Table rows

			int travelNameCell=0;
			int showFromTimeInSettlementCell=1;
			int CityCategoryWiseCell=2;
			int ExpenseAmountGradeCell=3;
			int ExpenseAmountDesignationCell=4;
			int AddtoOverlimitCell=5;
			int PrePostDatedisableinSettlementCell=6;
			int FuelRateCell=7;
			int PaidPercentageWhenReceiptMissingCell=8;
			int DisplayTravelModeCell=9;
			int gstApplicableCell=10;
			int NoofDaysCell=11;
			int GuestNameCell=12;
			int EffectiveDateCell=13;



		for (int i=1;i<=totalRecords+1;i++) {

			af.AdminFileWrite();

			if(i==totalRecords+1) {
				Assert.assertTrue(true);
				break;
			}

			if(i<10) {
				ds.idClick("ctl00_ContentPlaceHolder2_rpExpenseType_ctl0"+i+"_lnkdept");
			}
			else {
				ds.idClick("ctl00_ContentPlaceHolder2_rpExpenseType_ctl"+i+"_lnkdept");
			}


			String travelName= ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtExpenseName", "value");
			boolean showFromTimeInSettlement= driver.findElement(By.id("ctl00_ContentPlaceHolder2_Chk_Travl")).isSelected();
			boolean CityCategoryWise= driver.findElement(By.id("ctl00_ContentPlaceHolder2_chkCityCat")).isSelected();
			boolean ExpenseAmountGrade= driver.findElement(By.id("ctl00_ContentPlaceHolder2_chkgrd")).isSelected();
			boolean ExpenseAmountDesignation= driver.findElement(By.id("ctl00_ContentPlaceHolder2_ChkDesig")).isSelected();
			boolean AddtoOverlimit= driver.findElement(By.id("ctl00_ContentPlaceHolder2_chk_ovrlmit")).isSelected();
			boolean PrePostDatedisableinSettlement= driver.findElement(By.id("ctl00_ContentPlaceHolder2_chk_preepostdate")).isSelected();
			boolean FuelRate= driver.findElement(By.id("ctl00_ContentPlaceHolder2_chk_is_petrol")).isSelected();
			boolean PaidPercentageWhenReceiptMissing= driver.findElement(By.id("ctl00_ContentPlaceHolder2_chk_deductper")).isSelected();
			boolean DisplayTravelMode= driver.findElement(By.id("ctl00_ContentPlaceHolder2_chk_travel_mode")).isSelected();
			boolean gstApplicable	= driver.findElement(By.id("ctl00_ContentPlaceHolder2_Chk_Gst")).isSelected();
			boolean NoofDays= driver.findElement(By.id("ctl00_ContentPlaceHolder2_Chk_NoofDays")).isSelected();
			boolean GuestName= driver.findElement(By.id("ctl00_ContentPlaceHolder2_Chk_GuestName")).isSelected();
			String EffectiveDate= ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtEffectiveDate", "value");


			ett.createRow(i);

			ett.getRow(i).createCell(travelNameCell).setCellValue(travelName);
			ett.getRow(i).createCell(showFromTimeInSettlementCell).setCellValue(showFromTimeInSettlement);
			ett.getRow(i).createCell(CityCategoryWiseCell).setCellValue(CityCategoryWise);
			ett.getRow(i).createCell(ExpenseAmountGradeCell).setCellValue(ExpenseAmountGrade);
			ett.getRow(i).createCell(ExpenseAmountDesignationCell).setCellValue(ExpenseAmountDesignation);
			ett.getRow(i).createCell(AddtoOverlimitCell).setCellValue(AddtoOverlimit);
			ett.getRow(i).createCell(PrePostDatedisableinSettlementCell).setCellValue(PrePostDatedisableinSettlement);
			ett.getRow(i).createCell(FuelRateCell).setCellValue(FuelRate);
			ett.getRow(i).createCell(PaidPercentageWhenReceiptMissingCell).setCellValue(PaidPercentageWhenReceiptMissing);
			ett.getRow(i).createCell(DisplayTravelModeCell).setCellValue(DisplayTravelMode);
			ett.getRow(i).createCell(gstApplicableCell).setCellValue(gstApplicable);
			ett.getRow(i).createCell(NoofDaysCell).setCellValue(NoofDays);
			ett.getRow(i).createCell(GuestNameCell).setCellValue(GuestName);
			ett.getRow(i).createCell(EffectiveDateCell).setCellValue(EffectiveDate);





			String ExpenseType=travelName;

			// Case for KM rate for Designation if Fuel Category was not selected
			if(!CityCategoryWise&&FuelRate&&ExpenseAmountDesignation) {

				String SheetName="Designation Wise KM Rate";
				ett.getRow(i).createCell(14).setCellValue(SheetName);

				Sheet dkm = af.AdminGetSheet(SheetName);
				int expenseTypeCell=0;
				int statusCell=1;
				int DesignationCell=2;
				int ratePerKmCell=3;
				int maxKMCell=4;

				ds.idClick("ctl00_ContentPlaceHolder2_lnk_mxlmt");

				ds.idClick("__tab_ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search");

				int totalDesigRecords= driver.findElements(By.xpath("//table[@id='Table4']/tbody[1]/tr/td[2]")).size();
				for(int j=1;j<=totalDesigRecords;j++) {

					int newRow=dkm.getLastRowNum()+1;
					dkm.createRow(newRow);

					boolean status=false;

					//Storing the Expense type in Excel
					dkm.getRow(newRow).createCell(expenseTypeCell).setCellValue(ExpenseType);

					String Designation=ds.XpGetText("//table[@id='Table4']/tbody[1]/tr["+j+"]/td[2]");
					dkm.getRow(newRow).createCell(DesignationCell).setCellValue(Designation);

					int ratePerKm=0;
					int maxKM=0;


					if(j<10) {
						status= ds.idSelected("ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search_rpDesig_petrol_ctl0"+j+"_chkgvselect");
						dkm.getRow(newRow).createCell(statusCell).setCellValue(status);

							try {
								ratePerKm=Integer.valueOf(ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search_rpDesig_petrol_ctl0"+j+"_txtRateKm", "value"));
								dkm.getRow(newRow).createCell(ratePerKmCell).setCellValue(ratePerKm);
							} catch (Exception e) {	dkm.getRow(newRow).createCell(ratePerKmCell).setCellValue(0); }

							try {
								maxKM=Integer.valueOf(ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search_rpDesig_petrol_ctl0"+j+"_txtMaxKm", "value"));
								dkm.getRow(newRow).createCell(maxKMCell).setCellValue(maxKM);
							} catch (Exception e) {	dkm.getRow(newRow).createCell(maxKMCell).setCellValue(0); }
						}
					else {
						status= ds.idSelected("ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search_rpDesig_petrol_ctl"+j+"_chkgvselect");
						dkm.getRow(newRow).createCell(statusCell).setCellValue(status);

						try {
							ratePerKm=Integer.valueOf(ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search_rpDesig_petrol_ctl"+j+"_txtRateKm", "value"));
							dkm.getRow(newRow).createCell(ratePerKmCell).setCellValue(ratePerKm);
						} catch (Exception e) {	dkm.getRow(newRow).createCell(ratePerKmCell).setCellValue(0); }

						try {
							maxKM=Integer.valueOf(ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search_rpDesig_petrol_ctl"+j+"_txtMaxKm", "value"));
							dkm.getRow(newRow).createCell(maxKMCell).setCellValue(maxKM);
						} catch (Exception e) {	dkm.getRow(newRow).createCell(maxKMCell).setCellValue(0); }

					}

					af.AdminFileWrite();

				}

				try {
					ds.xClick("//img[@title='Close']");
					ds.idClick("ctl00_ContentPlaceHolder2_lnkback");
				} catch (Exception e) {
					driver.navigate().refresh();
					ds.xClick("//input[@class='showallbutton']");
				}

			}






			// Case for KM rate for Grade if Fuel  Category was not selected
			if(!CityCategoryWise&&FuelRate&&ExpenseAmountGrade) {

				String SheetName="Grade Wise KM Rate";
				ett.getRow(i).createCell(14).setCellValue(SheetName);

				Sheet gkm = af.AdminGetSheet(SheetName);
				int expenseTypeCell=0;
				int statusCell=1;
				int GradeCell=2;
				int ratePerKmCell=3;
				int maxKMCell=4;

				ds.idClick("ctl00_ContentPlaceHolder2_lnk_mxlmt");



				ds.idClick("__tab_ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search");

				int totlGradeRecords= driver.findElements(By.xpath("//table[@id='Table6']/tbody[1]/tr/td[2]")).size();
				for(int j=1;j<=totlGradeRecords;j++) {

					int newRow=gkm.getLastRowNum()+1;
					gkm.createRow(newRow);

					boolean status=false;
					String Grade=ds.XpGetText("//table[@id='Table6']/tbody[1]/tr["+j+"]/td[2]");
					int ratePerKm=0;
					int maxKM=0;


					if(j<10) {
						status= ds.idSelected("ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search_rpGrade_ctl0"+j+"_chkgvselect");

							try {
								ratePerKm=Integer.valueOf(ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search_rpGrade_ctl0"+j+"_txtAmount", "value"));
							} catch (Exception e) {	ratePerKm=0; }

							try {
								maxKM=Integer.valueOf(ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search_rpGrade_ctl0"+j+"_txtMaxKmgrd", "value"));
							} catch (Exception e) {	maxKM=0; }
						}
					else {
						status= ds.idSelected("ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search_rpGrade_ctl"+j+"_chkgvselect");
							try {
								ratePerKm=Integer.valueOf(ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search_rpGrade_ctl"+j+"_txtAmount", "value"));
							} catch (Exception e) {	ratePerKm=0; }

							try {
								maxKM=Integer.valueOf(ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search_rpGrade_ctl"+j+"_txtMaxKmgrd", "value"));
							} catch (Exception e) {	maxKM=0; }
					}

					// Storing data in the Excel sheet
					gkm.getRow(newRow).createCell(expenseTypeCell).setCellValue(ExpenseType);
					gkm.getRow(newRow).createCell(statusCell).setCellValue(status);
					gkm.getRow(newRow).createCell(GradeCell).setCellValue(Grade);
					gkm.getRow(newRow).createCell(ratePerKmCell).setCellValue(ratePerKm);
					gkm.getRow(newRow).createCell(maxKMCell).setCellValue(maxKM);



				}
				af.AdminFileWrite();
				try {
					ds.xClick("//img[@title='Close']");
					ds.idClick("ctl00_ContentPlaceHolder2_lnkback");
				} catch (Exception e) {
					driver.navigate().refresh();
					ds.xClick("//input[@class='showallbutton']");
				}

			}





			// Case for Price rate for Designation if City Category was not selected

			if(CityCategoryWise&&!FuelRate&&ExpenseAmountDesignation) {

				String SheetName="Desig City Wise Price Limit";
				ett.getRow(i).createCell(14).setCellValue(SheetName);

				Sheet dpl = af.AdminGetSheet(SheetName);
				int TotalPriceColumns=0;
				int statusCell=1;
				int expenseTypeCell=2;
				int DesignationCell=3;



				ds.idClick("ctl00_ContentPlaceHolder2_lnk_mxlmt");

				//clicks on the City Category Check box
				ds.idClick("__tab_ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search");

				int totalHeaders= driver.findElements(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search_grd_desig']/tbody[1]/tr/th")).size();

				for(int k=3;k<=totalHeaders;k++) {
					String HeaderName= ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search_grd_desig']/tbody[1]/tr/th["+k+"]");
					dpl.getRow(0).createCell(k+1).setCellValue(HeaderName);
				}


				int totalcityTypes= driver.findElements(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search_grd_desig']/tbody[1]/tr/th")).size()-2;

				int totalDesigRecords= driver.findElements(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search_grd_desig']/tbody[1]/tr/td[2]")).size();



				//Getting the total records details from table records
				for(int j=1;j<=totalDesigRecords;j++) {


					boolean status=false;
					int priceRate=0;


					int newRow=dpl.getLastRowNum()+1;
					dpl.createRow(newRow);


					//Saving the total available city types in excel
					dpl.getRow(newRow).createCell(TotalPriceColumns).setCellValue(totalcityTypes);

					// Saving the Check box is selected or not
					if (j<9) {
							status=ds.idSelected("ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search_grd_desig_ctl0"+(j+1)+"_chkgvselect");
							dpl.getRow(newRow).createCell(statusCell).setCellValue(status);

					}else {
							status=ds.idSelected("ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search_grd_desig_ctl"+(j+1)+"_chkgvselect");
							dpl.getRow(newRow).createCell(statusCell).setCellValue(status);
					}

					//Saving Expense Name in Excel sheet
					String expenseType=travelName;
					dpl.getRow(newRow).createCell(expenseTypeCell).setCellValue(expenseType);


					//Saving Designation names in Excel Sheet
					String designation= ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search_grd_desig']/tbody[1]/tr["+(j+1)+"]/td[2]");
					dpl.getRow(newRow).createCell(DesignationCell).setCellValue(designation);


					//Saving the Total price
					for(int l=3;l<=totalHeaders;l++) {

						if (j < 9) {
							try {
								priceRate = Integer.valueOf(ds
										.IDGetAttriVal("ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search_grd_desig_ctl0" + (j + 1)+"_"+(designation.replace(" ","_"))+"_Txt_" + (l - 1) + "","value"));
								dpl.getRow(newRow).createCell(l+1).setCellValue(priceRate);
							} catch (Exception e) {
								dpl.getRow(newRow).createCell(l+1).setCellValue(0);
							}
						}

						else {

							try {
								priceRate = Integer.valueOf(ds
										.IDGetAttriVal("ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search_grd_desig_ctl"+(j + 1) +"_"+(designation.replace(" ","_"))+"_Txt_" + (l - 1) +"", "value"));
								dpl.getRow(newRow).createCell(l+1).setCellValue(priceRate);
							} catch (Exception e) {
								dpl.getRow(newRow).createCell(l+1).setCellValue(0);
							}

						}

					}

				}
				af.AdminFileWrite();
				try {
					ds.xClick("//img[@title='Close']");
					ds.idClick("ctl00_ContentPlaceHolder2_lnkback");
				} catch (Exception e) {
					driver.navigate().refresh();
					ds.xClick("//input[@class='showallbutton']");
				}

			}






			// Case for Price rate for Grade if City Category was not selected
			if(CityCategoryWise&&!FuelRate&&ExpenseAmountGrade) {

				String SheetName="Grade City Wise Price Limit";
				ett.getRow(i).createCell(14).setCellValue(SheetName);

				Sheet gpl = af.AdminGetSheet(SheetName);
				int TotalPriceColumnsCell=0;
				int statusCell=1;
				int expenseTypeCell=2;
				int GradeCell=3;

				ds.idClick("ctl00_ContentPlaceHolder2_lnk_mxlmt");


				//clicks on the City Category Check box
				ds.idClick("__tab_ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search");

				int totalHeaders= driver.findElements(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search_grd_grade']/tbody[1]/tr/th")).size();

				for(int k=3;k<=totalHeaders;k++) {
					String HeaderName= ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search_grd_grade']/tbody[1]/tr/th["+k+"]");
					gpl.getRow(0).createCell(k+1).setCellValue(HeaderName);
				}


				int totalcityTypes= driver.findElements(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search_grd_grade']/tbody[1]/tr/th")).size()-2;

				int totalGradeRecords= driver.findElements(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search_grd_grade']/tbody[1]/tr/td[2]")).size();



				//Getting the total records details from table records
				for(int j=1;j<=totalGradeRecords;j++) {


					boolean status=false;
					int priceRate=0;

					int newRow=gpl.getLastRowNum()+1;
					gpl.createRow(newRow);


					//Saving the total available city types in excel
					gpl.getRow(newRow).createCell(TotalPriceColumnsCell).setCellValue(totalcityTypes);

					// Saving the Check box is selected or not
					if (j<9) {
							status=ds.idSelected("ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search_grd_grade_ctl0"+(j+1)+"_chkgvselect");
							gpl.getRow(newRow).createCell(statusCell).setCellValue(status);

					}else {
							status=ds.idSelected("ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search_grd_grade_ctl"+(j+1)+"_chkgvselect");
							gpl.getRow(newRow).createCell(statusCell).setCellValue(status);
					}

					//Saving Expense Name in Excel sheet
					String expenseType=travelName;
					gpl.getRow(newRow).createCell(expenseTypeCell).setCellValue(expenseType);


					//Saving Designation names in Excel Sheet
					String grade= ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search_grd_grade']/tbody[1]/tr["+(j+1)+"]/td[2]");
					gpl.getRow(newRow).createCell(GradeCell).setCellValue(grade);


					//Saving the Total price
					for(int l=3;l<=totalHeaders;l++) {

						if (j < 9) {
							try {
								priceRate = Integer.valueOf(ds
										.IDGetAttriVal("ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search_grd_grade_ctl0"+(j+1)+"_"+(grade.replace(" ","_"))+"_Txt_"+(l-1)+"","value"));
								gpl.getRow(newRow).createCell(l+1).setCellValue(priceRate);
							} catch (Exception e) {
								gpl.getRow(newRow).createCell(l+1).setCellValue(0);
							}
						}

						else {

							try {
								priceRate = Integer.valueOf(ds
										.IDGetAttriVal("ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search_grd_grade_ctl"+(j+1)+"_"+(grade.replace(" ","_"))+"_Txt_"+(l-1)+"","value"));
								gpl.getRow(newRow).createCell(l+1).setCellValue(priceRate);
							} catch (Exception e) {
								gpl.getRow(newRow).createCell(l+1).setCellValue(0);
							}

						}

					}

				}
				af.AdminFileWrite();
				try {
					ds.xClick("//img[@title='Close']");
					ds.idClick("ctl00_ContentPlaceHolder2_lnkback");
				} catch (Exception e) {
					driver.navigate().refresh();
					ds.xClick("//input[@class='showallbutton']");
				}

			}



			// Case for Price rate for Grade if Fuel and City Category was not selected
			if(!CityCategoryWise&&!FuelRate&&ExpenseAmountGrade) {

				ds.idClick("ctl00_ContentPlaceHolder2_lnk_mxlmt");

				boolean CountryView= false;

				//clicks on the Country Category Check box
				ds.idClick("__tab_ctl00_ContentPlaceHolder2_Tabbind_TabPanel1");

				try {
					CountryView= driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_Tabbind_TabPanel1_Grd_Country']/tbody[1]/tr[1]/th[1]")).isDisplayed();
				} catch (Exception e) {
					CountryView= false;
				}

				if(CountryView) {

					int TotalPriceColumnsCell=0;
					int statusCell=1;
					int expenseTypeCell=2;
					int GradeCell=3;

					String SheetName="Grade Wise Country rates";
					ett.getRow(i).createCell(14).setCellValue(SheetName);

					Sheet gcr = af.AdminGetSheet(SheetName);

				int totalHeaders= driver.findElements(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_Tabbind_TabPanel1_Grd_Country']/tbody[1]/tr/th")).size();

				for(int k=3;k<=totalHeaders;k++) {
					String HeaderName= ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_Tabbind_TabPanel1_Grd_Country']/tbody[1]/tr/th["+k+"]");
					gcr.getRow(0).createCell(k+1).setCellValue(HeaderName);
				}


				int totalcityTypes= driver.findElements(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_Tabbind_TabPanel1_Grd_Country']/tbody[1]/tr/th")).size()-2;

				int totalGradeRecords= driver.findElements(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_Tabbind_TabPanel1_Grd_Country']/tbody[1]/tr/td[2]")).size();



				//Getting the total records details from table records
				for(int j=1;j<=totalGradeRecords;j++) {


					boolean status=false;
					int priceRate=0;

					int newRow=gcr.getLastRowNum()+1;
					gcr.createRow(newRow);


					//Saving the total available city types in excel
					gcr.getRow(newRow).createCell(TotalPriceColumnsCell).setCellValue(totalcityTypes);

					// Saving the Check box is selected or not
					if (j<9) {
							status=ds.idSelected("ctl00_ContentPlaceHolder2_Tabbind_TabPanel1_Grd_Country_ctl0"+(j+1)+"_chkgvselect_grd");
							gcr.getRow(newRow).createCell(statusCell).setCellValue(status);

					}else {
							status=ds.idSelected("ctl00_ContentPlaceHolder2_Tabbind_TabPanel1_Grd_Country_ctl"+(j+1)+"_chkgvselect_grd");
							gcr.getRow(newRow).createCell(statusCell).setCellValue(status);
					}

					//Saving Expense Name in Excel sheet
					String expenseType=travelName;
					gcr.getRow(newRow).createCell(expenseTypeCell).setCellValue(expenseType);


					//Saving Designation names in Excel Sheet
					String grade= ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_Tabbind_TabPanel1_Grd_Country']/tbody[1]/tr["+(j+1)+"]/td[2]");
					gcr.getRow(newRow).createCell(GradeCell).setCellValue(grade);


					//Saving the Total price
					for(int l=3;l<=totalHeaders;l++) {

						if (j < 9) {
							try {
								priceRate = Integer.valueOf(ds
										.IDGetAttriVal("ctl00_ContentPlaceHolder2_Tabbind_TabPanel1_Grd_Country_ctl0"+(j+1)+"_"+(grade.replace(" ","_"))+"_Txt_"+(l-1)+"","value"));
								gcr.getRow(newRow).createCell(l+1).setCellValue(priceRate);
							} catch (Exception e) {
								gcr.getRow(newRow).createCell(l+1).setCellValue(0);
							}
						}

						else {

							try {
								priceRate = Integer.valueOf(ds
										.IDGetAttriVal("ctl00_ContentPlaceHolder2_Tabbind_TabPanel1_Grd_Country_ctl"+(j+1)+"_"+(grade.replace(" ","_"))+"_Txt_"+(l-1)+"","value"));
								gcr.getRow(newRow).createCell(l+1).setCellValue(priceRate);
							} catch (Exception e) {
								gcr.getRow(newRow).createCell(l+1).setCellValue(0);
							}

						}

					}
				}//here

				}

				else {

					int expenseTypeCell=0;
					int statusCell=1;
					int GradeCell=2;
					int AmountCell=3;
					String SheetName="Grade Wise Country rates-City";
					ett.getRow(i).createCell(14).setCellValue(SheetName);

					Sheet gcr = af.AdminGetSheet(SheetName);

					//clicks on the Country Category Check box
					ds.idClick("__tab_ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search");

					int totalGradeRecords= driver.findElements(By.xpath("//table[@id='Table6']/tbody[1]/tr/td[2]")).size();


					//Getting the total records details from table records
					for(int j=1;j<=totalGradeRecords;j++) {

						boolean status=false;
						int priceRate=0;
						int newRow=gcr.getLastRowNum()+1;
						gcr.createRow(newRow);


						// Saving the Check box is selected or not
						if (j<10) {
								status=ds.idSelected("ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search_rpGrade_ctl0"+j+"_chkgvselect");
								gcr.getRow(newRow).createCell(statusCell).setCellValue(status);

						}else {
								status=ds.idSelected("ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search_rpGrade_ctl"+j+"_chkgvselect");
								gcr.getRow(newRow).createCell(statusCell).setCellValue(status);
						}

						//Saving Expense Name in Excel sheet
						String expenseType=travelName;
						gcr.getRow(newRow).createCell(expenseTypeCell).setCellValue(expenseType);


						//Saving Grade names in Excel Sheet
						String grade= ds.XpGetText("//table[@id='Table6']/tbody[1]/tr["+j+"]/td[2]");
						gcr.getRow(newRow).createCell(GradeCell).setCellValue(grade);

						if(j<10) {
							try {
								priceRate = Integer.valueOf(ds
										.IDGetAttriVal("ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search_rpGrade_ctl0"+j+"_txtAmount","value"));
								gcr.getRow(newRow).createCell(AmountCell).setCellValue(priceRate);
							} catch (Exception e) {
								gcr.getRow(newRow).createCell(AmountCell).setCellValue(0);
							}
						}
						else {
							try {
								priceRate = Integer.valueOf(ds
										.IDGetAttriVal("ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search_rpGrade_ctl"+j+"_txtAmount","value"));
								gcr.getRow(newRow).createCell(AmountCell).setCellValue(priceRate);
							} catch (Exception e) {
								gcr.getRow(newRow).createCell(AmountCell).setCellValue(0);
							}
						}




						}
					}
				af.AdminFileWrite();
				try {
					ds.xClick("//img[@title='Close']");
					ds.idClick("ctl00_ContentPlaceHolder2_lnkback");
				} catch (Exception e) {
					driver.navigate().refresh();
					ds.xClick("//input[@class='showallbutton']");
				}

			}


			// Case for Price rate for Designation if Fuel and City Category was not selected
			if(!CityCategoryWise&&!FuelRate&&ExpenseAmountDesignation) {


				ds.idClick("ctl00_ContentPlaceHolder2_lnk_mxlmt");


				//clicks on the Country Category Check box
				ds.idClick("__tab_ctl00_ContentPlaceHolder2_Tabbind_TabPanel1");


				String SheetName="Designation Wise Country rates";
				ett.getRow(i).createCell(14).setCellValue(SheetName);

				Sheet dcr = af.AdminGetSheet(SheetName);
				int TotalPriceColumnsCell=0;
				int statusCell=1;
				int expenseTypeCell=2;
				int DesignationCell=3;

				int totalHeaders= driver.findElements(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_Tabbind_TabPanel1_grd_desig_country']/tbody[1]/tr/th")).size();

				for(int k=3;k<=totalHeaders;k++) {
					String HeaderName= ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_Tabbind_TabPanel1_grd_desig_country']/tbody[1]/tr/th["+k+"]");
					dcr.getRow(0).createCell(k+1).setCellValue(HeaderName);
				}


				int totalcityTypes= driver.findElements(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_Tabbind_TabPanel1_grd_desig_country']/tbody[1]/tr/th")).size()-2;

				int totalDesignationRecords= driver.findElements(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_Tabbind_TabPanel1_grd_desig_country']/tbody[1]/tr/td[2]")).size();



				//Getting the total records details from table records
				for(int j=1;j<=totalDesignationRecords;j++) {


					boolean status=false;
					int priceRate=0;

					int newRow=dcr.getLastRowNum()+1;
					dcr.createRow(newRow);


					//Saving the total available city types in excel
					dcr.getRow(newRow).createCell(TotalPriceColumnsCell).setCellValue(totalcityTypes);

					// Saving the Check box is selected or not
					if (j<9) {
							status=ds.idSelected("ctl00_ContentPlaceHolder2_Tabbind_TabPanel1_grd_desig_country_ctl0"+(j+1)+"_chkgvselect");
							dcr.getRow(newRow).createCell(statusCell).setCellValue(status);

					}else {
						status=ds.idSelected("ctl00_ContentPlaceHolder2_Tabbind_TabPanel1_grd_desig_country_ctl"+(j+1)+"_chkgvselect");
							dcr.getRow(newRow).createCell(statusCell).setCellValue(status);
					}

					//Saving Expense Name in Excel sheet
					String expenseType=travelName;
					dcr.getRow(newRow).createCell(expenseTypeCell).setCellValue(expenseType);


					//Saving Designation names in Excel Sheet
					String Designation= ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_Tabbind_TabPanel1_grd_desig_country']/tbody[1]/tr["+(j+1)+"]/td[2]");
					dcr.getRow(newRow).createCell(DesignationCell).setCellValue(Designation);


					//Saving the Total price
					for(int l=3;l<=totalHeaders;l++) {

						if (j < 9) {
							try {
								priceRate = Integer.valueOf(ds.IDGetAttriVal
										("ctl00_ContentPlaceHolder2_Tabbind_TabPanel1_grd_desig_country_ctl0"+(j+1)+"_"+(Designation.replace(" ","_"))+"_Txt_"+(l-1)+"","value"));
								dcr.getRow(newRow).createCell(l+1).setCellValue(priceRate);
							} catch (Exception e) {
								dcr.getRow(newRow).createCell(l+1).setCellValue(0);
							}
						}

						else {

							try {
								priceRate = Integer.valueOf(ds.IDGetAttriVal
										("ctl00_ContentPlaceHolder2_Tabbind_TabPanel1_grd_desig_country_ctl"+(j+1)+"_"+(Designation.replace(" ","_"))+"_Txt_"+(l-1)+"","value"));

								dcr.getRow(newRow).createCell(l+1).setCellValue(priceRate);
							} catch (Exception e) {
								dcr.getRow(newRow).createCell(l+1).setCellValue(0);
							}

						}

					}

				}
				af.AdminFileWrite();
				try {ds.xClick("//img[@title='Close']");
				ds.idClick("ctl00_ContentPlaceHolder2_lnkback");
				} catch (Exception e) {
					driver.navigate().refresh();
					ds.xClick("//input[@class='showallbutton']");
				}

			}

		}
		//confWorkBook.write(fos);
		af.AdminFileClose();

	}


@Test(dependsOnMethods = "adminLogin", priority = 1)
	public static void Travel_Applicant_Data_Collection() throws Exception {

		DriverSetup ds= new DriverSetup();

		ExcelFIleHandler ex= new ExcelFIleHandler();
		ex.TravelApplicationFileOpen();
		Sheet emp=ex.TravelApplicationGetSheet("User_Details");


		String empID=emp.getRow(0).getCell(1).getStringCellValue().split("@")[0];

		ds.idClick("ctl00_LinkButton1");

		//Getting user Privilege Name
		ds.idDropDown("ctl00_ContentPlaceHolder1_left_Emp_Search", "Employee Code");

		ds.xClick("//span[normalize-space()='Employee']");
		ds.xClick("//span[normalize-space()='Privileges/Scheme Assign']");
		ds.xClick("//span[normalize-space()='Employee Privileges']");

		ds.idDropDown("ctl00_ContentPlaceHolder2_ddlEmpMain", empID);
		ds.idClick("ctl00_ContentPlaceHolder2_btn_go");
		Thread.sleep(1000);
		String privilege= ds.XpGetText("//table[@id='tblrp']/tbody/tr[2]/td[4]");
		System.out.println(privilege);
		emp.getRow(9).createCell(1).setCellValue(privilege);


		//Getting user Scheme Name for Travel application


		ds.xClick("//span[normalize-space()='Employee']");
		ds.xClick("//span[normalize-space()='Privileges/Scheme Assign']");
		ds.xClick("//span[normalize-space()='Employee Schemes']");

		ds.idDropDown("ctl00_ContentPlaceHolder2_ddlEmpMain", empID);
		ds.idDropDown("ctl00_ContentPlaceHolder2_ddltype_search", "Travel");
		ds.idClick("ctl00_ContentPlaceHolder2_btn_go");
		Thread.sleep(1000);
		String TravelScheme= ds.XpGetText("//table[@id='tblrp']/tbody/tr[2]/td[4]");
		System.out.println(TravelScheme);
		emp.getRow(5).createCell(1).setCellValue(TravelScheme);

		Thread.sleep(1000);
		ds.idDropDown("ctl00_ContentPlaceHolder2_ddltype_search", "Travel Settlement");
		ds.idClick("ctl00_ContentPlaceHolder2_btn_go");
		Thread.sleep(1000);
		String TravelSettlementScheme= ds.XpGetText("//table[@id='tblrp']/tbody/tr[2]/td[4]");
		System.out.println(TravelSettlementScheme);
		emp.getRow(7).createCell(1).setCellValue(TravelSettlementScheme);

		ex.TravelApplicationFileWrite();
		ex.TravelApplicationFileClose();


}

@Test(dependsOnMethods = "adminLogin", priority = 7)
	public static void adminLogout() throws Exception {
	DriverSetup ds = new DriverSetup();
	try {
		ds.idClick("ctl00_lnklogout");
		driver.navigate().refresh();
	} catch (Exception e) {

	}

}




}
