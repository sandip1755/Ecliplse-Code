package Admin_Side;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseSetup.DriverSetup;
import CommonClasses.TravelExcelFIleHandler;
import CommonClasses.Travel_Settlement_Application_Data;
import CommonClasses.Travel_User_Details;

public class Applicant_Data_Gathering {

	static TravelExcelFIleHandler ex = new TravelExcelFIleHandler();
	static Travel_User_Details tad = new Travel_User_Details();
	static DriverSetup ds = new DriverSetup();
	

	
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

	@Test(dependsOnMethods = "Travel_Admin_Login",priority = 3)
	public static void travelModeMasterDataCollection() throws Exception {
		Sheet tmn = ex.TravelAdminGetSheet("Travel_Mode_Name");

		try {
			ds.xClick("//span[normalize-space()='Masters']");
			ds.xClick("//span[normalize-space()='Travel Master']");
			ds.xClick("//span[normalize-space()='Travel Mode Master']");
		} catch (Exception e) {
			ds.xClick("//a[@href='/admin_associates/travel-mode-master']");
		}

		ds.xClick("//input[@class='showallbutton']");	// click on the Show all Button
		int totalRecords=ds.xTotalRecords("//table[@id='tblrp']/tbody[1]/tr/td[2]"); // Getting the size of the Table rows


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


		ex.TravelAdminFileWrite();

	}

	@Test(dependsOnMethods = "Travel_Admin_Login", priority = 4)
	public static void travelModesDesignationWise() throws Exception {

		DriverSetup ds= new DriverSetup();

		Sheet Desingnation_Travel_Modes = ex.TravelAdminGetSheet("Desingnation_Travel_Modes");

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

		int totalRecords=ds.xTotalRecords("//table[@id='tblrp']/tbody[1]/tr/td[2]"); // Getting the size of the Table rows


		int DesignationCell=0;
		int TravelModeCell=1;
		int statusCell=2;
		int TravelModesOutsideCell=3;



		for(int i=1;i<=totalRecords;i++) {

			String Designation	=ds.XpGetText("//table[@id='tblrp']/tbody[1]/tr["+i+"]/td[2]");
			String 	status	=ds.XpGetText("//table[@id='tblrp']/tbody[1]/tr["+i+"]/td[9]");


			String 	TravelMode	="";
			String 	TravelModesOutside=ds.XpGetAttriVal("//table[@id='tblrp']/tbody[1]/tr["+i+"]/td[8]/span", "title").trim();

			ds.xClick("//table[@id='tblrp']/tbody[1]/tr["+i+"]/td[2]//a");

			int totalTravelModes=ds.xTotalRecords("//table[@id='Table6']/tbody/tr")-1;

			for (int j = 1; j <= totalTravelModes; j++) {

				boolean typeChecked = ds.xSelected("//table[@id='Table6']/tbody/tr["+ j + "]/td[1]/input");
				if (typeChecked) {
					String a = ds.XpGetText("//table[@id='Table6']/tbody/tr["+j+"]/td[2]");
					if(TravelMode.equals("")) {TravelMode=a;}
					else {
						TravelMode = TravelMode+ ","+a;
					}
				}
			}
			ds.idClick("ctl00_ContentPlaceHolder2_lnkback");
			// Storing the values in the Excel sheet in Travel_Mode_Name page

			List<String> TravelModeData=new ArrayList<>(Arrays.asList(TravelMode.split(",")));
			Collections.sort(TravelModeData); 


			List<String> TravelModesOutsideData=new ArrayList<>(Arrays.asList(TravelModesOutside.split(", ")));
			Collections.sort(TravelModesOutsideData);

			if(!TravelModesOutsideData.equals(TravelModeData)) {
				ds.makeRed("x", "//table[@id='tblrp']/tbody[1]/tr["+i+"]/td[8]/span");
				ds.TakeScreenshotOnImage("Travel Modes Not showing Exactly the same ", "Expected data: "+TravelModeData+" Actual data: "+TravelModesOutsideData);
			}

			Desingnation_Travel_Modes.createRow(i);
			Desingnation_Travel_Modes.getRow(i).createCell(DesignationCell).setCellValue(Designation);
			Desingnation_Travel_Modes.getRow(i).createCell(TravelModeCell).setCellValue(TravelMode);
			Desingnation_Travel_Modes.getRow(i).createCell(statusCell).setCellValue(status);
			Desingnation_Travel_Modes.getRow(i).createCell(TravelModesOutsideCell).setCellValue(TravelModesOutside);

		}

		ex.TravelAdminFileWrite();

	}

	@Test(dependsOnMethods = "Travel_Admin_Login", priority = 5)
	public static void Travel_Expense_Type_Master_Data_Collection() throws Exception {
		
		String FolderName = "Expense Type Master";
		
		Sheet Expense_Type_Master = ex.TravelAdminGetSheet("Expense Type Master");
		Delete_Exsting_Master_Data(1,"Grade Wise KM Rate");
		Delete_Exsting_Master_Data(1,"Designation Wise KM Rate");
		Delete_Exsting_Master_Data(1,"Desig City Wise Price Limit");
		Delete_Exsting_Master_Data(1,"Grade City Wise Price Limit");
		Delete_Exsting_Master_Data(1,"Grade Wise Country rates");
		Delete_Exsting_Master_Data(1,"Designation Wise Country rates");
		Delete_Exsting_Master_Data(1,"Grade Wise Country rates-City");
		ds.ImpWait(3);

		try {
			ds.xClick("//span[normalize-space()='Masters']");
			ds.xClick("//span[normalize-space()='Travel Master']");
			ds.xClick("//span[normalize-space()='Expense Type Master']");
		} catch (Exception e) {
			ds.xClick("//span[normalize-space()='Expense Type Master']");
			ds.xClick("//a[@href='/admin_associates/master-expense-type']");
		}

		try{ds.xClick("//input[@class='showallbutton']");}
		catch (Exception e) {
		}// click on the Show all Button
		int totalRecords=ds.xTotalRecords("//table[@id='tblrp']/tbody[1]/tr/td[2]"); // Getting the size of the Table rows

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
		int PaidPercentageCell=16;



		for (int i=1;i<=totalRecords+1;i++) {
			//	for (int i=14;i<=14;i++) {


			if(i==totalRecords+1) {
				Assert.assertTrue(true);
				break;
			}
			ds.xClick("//table[@id='tblrp']//tbody/tr["+i+"]/td[2]/a");



			String travelName= ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtExpenseName", "value");
			boolean showFromTimeInSettlement= ds.idSeleced("ctl00_ContentPlaceHolder2_Chk_Travl");
			boolean CityCategoryWise= ds.idSeleced("ctl00_ContentPlaceHolder2_chkCityCat");
			boolean ExpenseAmountGrade= ds.idSeleced("ctl00_ContentPlaceHolder2_chkgrd");
			boolean ExpenseAmountDesignation= ds.idSeleced("ctl00_ContentPlaceHolder2_ChkDesig");
			boolean AddtoOverlimit= ds.idSeleced("ctl00_ContentPlaceHolder2_chk_ovrlmit");
			boolean PrePostDatedisableinSettlement= ds.idSeleced("ctl00_ContentPlaceHolder2_chk_preepostdate");
			boolean FuelRate=  ds.idSeleced("ctl00_ContentPlaceHolder2_chk_is_petrol");
			boolean PaidPercentageWhenReceiptMissing=  ds.idSeleced("ctl00_ContentPlaceHolder2_chk_deductper");
			boolean DisplayTravelMode= ds.idSeleced("ctl00_ContentPlaceHolder2_chk_travel_mode");
			boolean gstApplicable	= ds.idSeleced("ctl00_ContentPlaceHolder2_Chk_Gst");
			boolean NoofDays= ds.idSeleced("ctl00_ContentPlaceHolder2_Chk_NoofDays");
			boolean GuestName= ds.idSeleced("ctl00_ContentPlaceHolder2_Chk_GuestName");
			String EffectiveDate= ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtEffectiveDate", "value");
			double PaidPercentage = 0;

			if(PaidPercentageWhenReceiptMissing==true) {
				PaidPercentage=Double.valueOf( ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtper", "value"));
			}

			Expense_Type_Master.createRow(i);

			Expense_Type_Master.getRow(i).createCell(travelNameCell).setCellValue(travelName);
			Expense_Type_Master.getRow(i).createCell(showFromTimeInSettlementCell).setCellValue(showFromTimeInSettlement);
			Expense_Type_Master.getRow(i).createCell(CityCategoryWiseCell).setCellValue(CityCategoryWise);
			Expense_Type_Master.getRow(i).createCell(ExpenseAmountGradeCell).setCellValue(ExpenseAmountGrade);
			Expense_Type_Master.getRow(i).createCell(ExpenseAmountDesignationCell).setCellValue(ExpenseAmountDesignation);
			Expense_Type_Master.getRow(i).createCell(AddtoOverlimitCell).setCellValue(AddtoOverlimit);
			Expense_Type_Master.getRow(i).createCell(PrePostDatedisableinSettlementCell).setCellValue(PrePostDatedisableinSettlement);
			Expense_Type_Master.getRow(i).createCell(FuelRateCell).setCellValue(FuelRate);
			Expense_Type_Master.getRow(i).createCell(PaidPercentageWhenReceiptMissingCell).setCellValue(PaidPercentageWhenReceiptMissing);
			Expense_Type_Master.getRow(i).createCell(DisplayTravelModeCell).setCellValue(DisplayTravelMode);
			Expense_Type_Master.getRow(i).createCell(gstApplicableCell).setCellValue(gstApplicable);
			Expense_Type_Master.getRow(i).createCell(NoofDaysCell).setCellValue(NoofDays);
			Expense_Type_Master.getRow(i).createCell(GuestNameCell).setCellValue(GuestName);
			Expense_Type_Master.getRow(i).createCell(EffectiveDateCell).setCellValue(EffectiveDate);
			Expense_Type_Master.getRow(i).createCell(PaidPercentageCell).setCellValue(PaidPercentage);





			String ExpenseType=travelName;

			ds.idClick("ctl00_ContentPlaceHolder2_lnk_mxlmt");
			ds.ImpWait(1);

			String CaseName = "";
			String CityTableXpath = "";
			String CountryTableXpath = "";
			String SheetNameCity="";
			String SheetNameCountry="";

			int expenseTypeCell=0;
			int statusCell=0;
			int DesignationCell=0;
			int ratePerKmCell=0;
			int maxKMCell=0;
			int TotalPriceColumnsCell=0;
			int GradeCell=0;

			String TableCategory = "";

			//			boolean DesignationOnly = false;
			//			boolean Designation_FuelRate_Only = false;
			//			boolean Grade_Only = false;
			//			boolean Grade_FuelRate = false;
			//			boolean CityCat_Designation = false;
			//			boolean CityCat_Designation_FuelRate = false;
			//			boolean CityCat_Grade = false;
			//			boolean CityCat_Grade_FuelRate = false;

			if(CityCategoryWise== false && ExpenseAmountGrade == false && FuelRate == false) {
				//DesignationOnly=true;
				CaseName = "DesignationOnly";
				CityTableXpath = "";// Not applicable
				CountryTableXpath = "//table[@id='ctl00_ContentPlaceHolder2_Tabbind_TabPanel1_grd_desig_country']";
				SheetNameCountry="Designation Wise Country rates";
				SheetNameCity="Desig City Wise Price Limit";


				TotalPriceColumnsCell=0;
				statusCell=1;
				expenseTypeCell=2;
				DesignationCell=3;
			}

			else if(CityCategoryWise== false && ExpenseAmountGrade == false && FuelRate == true) {
				//Designation_FuelRate_Only=true;
				CaseName = "Designation_FuelRate_Only";
				CityTableXpath = "//table[@id='Table4']";
				CountryTableXpath = "//table[@id='ctl00_ContentPlaceHolder2_Tabbind_TabPanel1_grd_desig_country']";
				SheetNameCity="Designation Wise KM Rate";
				SheetNameCountry="Designation Wise Country rates";

				expenseTypeCell=0;
				statusCell=1;
				DesignationCell=2;
				ratePerKmCell=3;
				maxKMCell=4;
			}

			else if(CityCategoryWise== false && ExpenseAmountGrade == true && FuelRate == false) {
				//Grade_Only=true;
				CaseName = "Grade_Only";
				CityTableXpath = "//table[@id='Table6']";
				CountryTableXpath = "//table[@id='ctl00_ContentPlaceHolder2_Tabbind_TabPanel1_Grd_Country']";
				SheetNameCountry="Grade Wise Country rates";
				SheetNameCity="Grade Wise Country rates-City";


				TotalPriceColumnsCell=0;
				statusCell=1;
				expenseTypeCell=2;
				GradeCell=3;
			}

			else if(CityCategoryWise== false && ExpenseAmountGrade == true && FuelRate == true) {
				//Grade_FuelRate=true;
				CaseName = "Grade_FuelRate";
				CityTableXpath = "//table[@id='Table6']";
				CountryTableXpath = "//table[@id='ctl00_ContentPlaceHolder2_Tabbind_TabPanel1_Grd_Country']";
				SheetNameCity="Grade Wise KM Rate";
				SheetNameCountry = "Grade Wise Country rates";

				expenseTypeCell=0;
				statusCell=1;
				GradeCell=2;
				ratePerKmCell=3;
				maxKMCell=4;
			}

			else if(CityCategoryWise== true && ExpenseAmountGrade == false && FuelRate == false) {
				//CityCat_Designation=true;
				CaseName = "CityCat_Designation";
				CityTableXpath = "//table[@id='ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search_grd_desig']";
				CountryTableXpath = "//table[@id='ctl00_ContentPlaceHolder2_Tabbind_TabPanel1_grd_desig_country']";
				SheetNameCity = "Desig City Wise Price Limit";
				SheetNameCountry = "Designation Wise Country rates";

				statusCell=1;
				expenseTypeCell=2;
				DesignationCell=3;
			}

			else if(CityCategoryWise== true && ExpenseAmountGrade == true && FuelRate == false) {
				//CityCat_Grade=true;
				CaseName = "CityCat_Grade";
				CityTableXpath = "//table[@id='ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search_grd_grade']";
				CountryTableXpath = "//table[@id='ctl00_ContentPlaceHolder2_Tabbind_TabPanel1_Grd_Country']";
				SheetNameCity = "Grade City Wise Price Limit";
				SheetNameCountry = "Grade Wise Country rates";

				TotalPriceColumnsCell=0;
				statusCell=1;
				expenseTypeCell=2;
				GradeCell=3;
			}

			else if(CityCategoryWise== true && ExpenseAmountGrade == true && FuelRate == true) {
				//CityCat_Grade_FuelRate=true;
				CaseName = "CityCat_Grade_FuelRate";
				CityTableXpath = "";
				CountryTableXpath = "";
				SheetNameCity="";
			}

			else if(CityCategoryWise== true && ExpenseAmountGrade == false && FuelRate == true) {
				//CityCat_Designation_FuelRate	=true;
				CaseName = "CityCat_Designation_FuelRate";
				CityTableXpath = "";
				CountryTableXpath = "";
				SheetNameCity="";
			}

			ds.ImpWait(0);

			switch(CaseName) {

			// TODO
			case("DesignationOnly"):{

				//clicks on the City Category Check box
				{
					int TotalPriceColumns=0;
					statusCell=1;
					expenseTypeCell=2;
					DesignationCell=3;

					Sheet dpl = ex.TravelAdminGetSheet(SheetNameCity);

					ds.idClick("__tab_ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search"); 
					TableCategory = "City Table";

					int totalHeaders= ds.xTotalRecords(CityTableXpath+"//th");





					int totalcityTypes= ds.xTotalRecords(CityTableXpath+"/tbody[1]/tr/th")-2;
					int totalDesigRecords= ds.xTotalRecords(CityTableXpath+"/tbody[1]/tr/td[2]//span[1]");

					//Getting the total records details from table records
					for(int j=1;j<=totalDesigRecords;j++) {

						boolean status=false;
						double priceRate=0;
						String Designation= "";

						int newRow=dpl.getLastRowNum ()+1;

						status = ds.xSelected(CityTableXpath+"/tbody[1]/tr["+(j+1)+"]/td[1]/input");
						Designation = ds.XpGetText(CityTableXpath+"/tbody[1]/tr["+(j+1)+"]/td[2]");

						if(!Designation.isBlank()|| !Designation.isEmpty()) {
							if(j==1) {
								for(int k=3;k<=totalHeaders;k++) {
									String HeaderName= ds.XpGetText(CityTableXpath+"//th["+k+"]");
									dpl.getRow(0).createCell(k+1).setCellValue(HeaderName);
								}
							}
							Expense_Type_Master.getRow(i).createCell(14).setCellValue(SheetNameCity);
							dpl.createRow(newRow);
							//Saving the total available city types in excel
							dpl.getRow(newRow).createCell(TotalPriceColumns).setCellValue(totalcityTypes);					
							dpl.getRow(newRow).createCell(statusCell).setCellValue(status);
							dpl.getRow(newRow).createCell(expenseTypeCell).setCellValue(ExpenseType);
							dpl.getRow(newRow).createCell(DesignationCell).setCellValue(Designation);


							//Saving the Total price
							for(int l=3;l<=totalHeaders;l++) {
								try {
									priceRate = Double.valueOf(ds.XpGetAttriVal(CityTableXpath +"/tbody[1]/tr["+(j+1)+"]/td["+(l)+"]/input","value"));								
								} catch (Exception e) {							}
								dpl.getRow(newRow).createCell(l+1).setCellValue(priceRate);
							}
						}else {
							System.out.println(ExpenseType);
							System.out.println(CaseName);
							ds.TakeScreenshotOnImage("Expense Data Null In "+TableCategory+" "+ExpenseType+" "+CaseName," ", FolderName); 
							break;
						}
					}
				}

				//clicks on the Country Category Check box
				{
					int TotalPriceColumns=0;
					statusCell=1;
					expenseTypeCell=2;
					DesignationCell=3;

					ds.idClick("__tab_ctl00_ContentPlaceHolder2_Tabbind_TabPanel1"); 

					TableCategory = "Country Table";

					Sheet dcr = ex.TravelAdminGetSheet(SheetNameCountry);

					int totalHeaders= ds.xTotalRecords(CountryTableXpath + "//th");

					int totalcityTypes=ds.xTotalRecords(CountryTableXpath + "//th")-2;
					int totalDesignationRecords=ds.xTotalRecords(CountryTableXpath + "//tr/td[2]//span");

					//Getting the total records details from table records
					for(int j=1;j<=totalDesignationRecords;j++) {
						boolean status=false;
						double priceRate=0;

						int newRow=dcr.getLastRowNum()+1;
						status=ds.xSelected(CountryTableXpath + "/tbody[1]/tr["+(j+1)+"]/td[1]//input");
						String Designation= ds.XpGetText(CountryTableXpath +"/tbody[1]/tr["+(j+1)+"]/td[2]//span");

						if(!Designation.isBlank()|| !Designation.isEmpty()) {
							if(j==1) {
								for(int k=3;k<=totalHeaders;k++) {
									String HeaderName= ds.XpGetText(CountryTableXpath + "//th["+k+"]");
									dcr.getRow(0).createCell(k+1).setCellValue(HeaderName);
								}
							}
							Expense_Type_Master.getRow(i).createCell(14).setCellValue(SheetNameCountry);						
							dcr.createRow(newRow);

							dcr.getRow(newRow).createCell(TotalPriceColumns).setCellValue(totalcityTypes);
							dcr.getRow(newRow).createCell(statusCell).setCellValue(status);
							dcr.getRow(newRow).createCell(DesignationCell).setCellValue(Designation);
							dcr.getRow(newRow).createCell(expenseTypeCell).setCellValue(ExpenseType);

							//Saving the Total price
							for(int l=3;l<=totalHeaders;l++) {
								priceRate =0;
								try {
									priceRate = Double.valueOf(ds.XpGetAttriVal(CountryTableXpath +"/tbody[1]/tr["+(j+1)+"]/td["+(l)+"]/input","value"));							
								} catch (Exception e) {		}						
								dcr.getRow(newRow).createCell(l+1).setCellValue(priceRate);
							}
						}else {
							System.out.println(ExpenseType);
							System.out.println(CaseName);
							ds.TakeScreenshotOnImage("Expense Data Null In "+TableCategory+" "+ExpenseType+" "+CaseName,"", FolderName);
							break;
						}
					}
				}
				break;
			}

			// TODO
			case("Designation_FuelRate_Only"):{

				Sheet dkm = ex.TravelAdminGetSheet(SheetNameCity);				

				ds.idClick("__tab_ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search"); 
				TableCategory = "City Table";
				{
					int totalDesigRecords=ds.xTotalRecords(CityTableXpath+"/tbody/tr/td[2]");
					for(int j=1;j<=totalDesigRecords;j++) {

						int newRow=dkm.getLastRowNum ()+1;

						String Designation="";
						boolean status=false;
						double ratePerKm=0;
						double maxKM=0;

						//Storing the Expense type in Excel
						status= ds.xSelected(CityTableXpath+"/tbody[1]/tr["+j+"]/td[1]//input");
						Designation=ds.XpGetText(CityTableXpath+"/tbody[1]/tr["+j+"]/td[2]");

						if(!Designation.isBlank()|| !Designation.isEmpty()) {
							Expense_Type_Master.getRow(i).createCell(14).setCellValue(SheetNameCity);

							dkm.createRow(newRow);
							try {
								ratePerKm=Double.valueOf(ds.XpGetAttriVal(CityTableXpath+"/tbody[1]/tr["+j+"]/td[3]/input", "value"));
							} catch (Exception e) {						}
							try {
								maxKM=Double.valueOf(ds.XpGetAttriVal(CityTableXpath+"/tbody[1]/tr["+j+"]/td[4]/input", "value"));
							} catch (Exception e) {						}

							dkm.getRow(newRow).createCell(maxKMCell).setCellValue(maxKM);
							dkm.getRow(newRow).createCell(ratePerKmCell).setCellValue(ratePerKm);
							dkm.getRow(newRow).createCell(statusCell).setCellValue(status);
							dkm.getRow(newRow).createCell(DesignationCell).setCellValue(Designation);
							dkm.getRow(newRow).createCell(expenseTypeCell).setCellValue(ExpenseType);
						}else {
							System.out.println(ExpenseType);
							System.out.println(CaseName);
							ds.TakeScreenshotOnImage("Expense Data Null In "+TableCategory+" "+ExpenseType+" "+CaseName," ", FolderName); 
							break;
						}
					}
				}


				//clicks on the Country Category Check box
				ds.idClick("__tab_ctl00_ContentPlaceHolder2_Tabbind_TabPanel1"); 
				TableCategory = "Country Table";
				{
					TotalPriceColumnsCell=0;
					statusCell=1;
					expenseTypeCell=2;
					DesignationCell=3;

					Sheet dcr = ex.TravelAdminGetSheet(SheetNameCountry);
					int totalHeaders= ds.xTotalRecords(CountryTableXpath + "//th");					

					int totalcityTypes=ds.xTotalRecords(CountryTableXpath + "//th")-2;
					int totalDesignationRecords=ds.xTotalRecords(CountryTableXpath + "//tr/td[2]//span");

					//Getting the total records details from table records
					for(int j=1;j<=totalDesignationRecords;j++) {
						boolean status=false;
						double priceRate=0;

						int newRow=dcr.getLastRowNum()+1;
						status=ds.xSelected(CountryTableXpath + "/tbody[1]/tr["+(j+1)+"]/td[1]//input");
						String Designation= ds.XpGetText(CountryTableXpath +"/tbody[1]/tr["+(j+1)+"]/td[2]//span");

						if(!Designation.isBlank()|| !Designation.isEmpty()) {
							if(j==1) {
								for(int k=3;k<=totalHeaders;k++) {
									String HeaderName= ds.XpGetText(CountryTableXpath + "//th["+k+"]");
									dcr.getRow(0).createCell(k+1).setCellValue(HeaderName);
								}
							}
							Expense_Type_Master.getRow(i).createCell(15).setCellValue(SheetNameCountry);

							dcr.createRow(newRow);
							dcr.getRow(newRow).createCell(TotalPriceColumnsCell).setCellValue(totalcityTypes);
							dcr.getRow(newRow).createCell(statusCell).setCellValue(status);
							dcr.getRow(newRow).createCell(DesignationCell).setCellValue(Designation);
							dcr.getRow(newRow).createCell(expenseTypeCell).setCellValue(ExpenseType);


							//Saving the Total price
							for(int l=3;l<=totalHeaders;l++) {
								priceRate =0;
								try {
									priceRate = Double.valueOf(ds.XpGetAttriVal(CountryTableXpath +"/tbody[1]/tr["+(j+1)+"]/td["+l+"]/input","value"));							
								} catch (Exception e) {		}						
								dcr.getRow(newRow).createCell(l+1).setCellValue(priceRate);
							}
						}else {
							System.out.println(ExpenseType);
							System.out.println(CaseName);
							ds.TakeScreenshotOnImage("Expense Data Null In "+TableCategory+" "+ExpenseType+" "+CaseName," ", FolderName); 
							break;
						}
					}
				}

				break;
			}

			// TODO
			case("Grade_Only"):{

				{
					Sheet gkm = ex.TravelAdminGetSheet(SheetNameCity);

					ds.idClick("__tab_ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search");
					TableCategory = "City Table";

					expenseTypeCell=0;
					statusCell=1;
					GradeCell=2;
					int Amount_Cell=3;


					int totlGradeRecords= ds.xTotalRecords(CityTableXpath+"/tbody[1]/tr/td[2]");
					for(int j=1;j<=totlGradeRecords;j++) {
						int newRow=gkm.getLastRowNum ()+1;

						boolean status=ds.xSelected(CityTableXpath+"/tbody[1]/tr["+j+"]/td[1]//input"); 
						String Grade=ds.XpGetText(CityTableXpath+"/tbody[1]/tr["+j+"]/td[2]");

						if(!Grade.isBlank()|| !Grade.isEmpty()) {
							gkm.createRow(newRow);
							Expense_Type_Master.getRow(i).createCell(15).setCellValue(SheetNameCity);							
							double Amount= 0;
							try {
								Amount = Double.valueOf(ds.XpGetAttriVal(CityTableXpath+"/tbody[1]/tr["+j+"]/td[3]/input","value"));
							} catch (Exception e) {
							}

							// Storing data in the Excel sheet
							gkm.getRow(newRow).createCell(expenseTypeCell).setCellValue(ExpenseType);
							gkm.getRow(newRow).createCell(statusCell).setCellValue(status);
							gkm.getRow(newRow).createCell(GradeCell).setCellValue(Grade);
							gkm.getRow(newRow).createCell(Amount_Cell).setCellValue(Amount);
						}else {
							System.out.println(ExpenseType);
							System.out.println(CaseName);
							ds.TakeScreenshotOnImage("Expense Data Null In "+TableCategory+" "+ExpenseType+" "+CaseName,"", FolderName);
							break; 
						}
					}
				}

				//clicks on the Country Category Check box
				ds.idClick("__tab_ctl00_ContentPlaceHolder2_Tabbind_TabPanel1");
				TableCategory = "Country Table";
				{
					boolean CountryView= ds.xDisplayed(CountryTableXpath+"//th[1]");

					if(CountryView) {

						TotalPriceColumnsCell=0;
						statusCell=1;
						expenseTypeCell=2;
						GradeCell=3;

						Sheet gcr = ex.TravelAdminGetSheet(SheetNameCountry);

						int totalHeaders= ds.xTotalRecords(CountryTableXpath+"//th");

						int totalcityTypes= ds.xTotalRecords(CountryTableXpath+"//th")-2;
						int totalGradeRecords= ds.xTotalRecords(CountryTableXpath+"/tbody[1]/tr/td[2]//span");

						//Getting the total records details from table records
						for(int j=1;j<=totalGradeRecords;j++) {

							boolean status=false; 
							double priceRate=0;

							int newRow=gcr.getLastRowNum ()+1;

							status = ds.xSelected(CountryTableXpath+"/tbody[1]/tr["+(j+1)+"]/td[1]/input");
							String Grade= ds.XpGetText(CountryTableXpath+"/tbody[1]/tr["+(j+1)+"]/td[2]");

							if(!Grade.isBlank()|| !Grade.isEmpty()) {
								Expense_Type_Master.getRow(i).createCell(14).setCellValue(SheetNameCountry);

								if(j==1) {
									for(int k=3;k<=totalHeaders;k++) {
										String HeaderName= ds.XpGetText(CountryTableXpath+"//th["+k+"]");
										gcr.getRow(0).createCell(k+1).setCellValue(HeaderName);
									}
								}

								gcr.createRow(newRow);
								//Saving the Total price
								for(int l=3;l<=totalHeaders;l++) {
									priceRate=0;
									try {
										priceRate = Double.valueOf(ds.XpGetAttriVal(CountryTableXpath +"/tbody[1]/tr["+(j+1)+"]/td["+l+"]/input","value"));
									}catch (Exception e) {								}
									gcr.getRow(newRow).createCell(l+1).setCellValue(priceRate);
								}

								gcr.getRow(newRow).createCell(statusCell).setCellValue(status);
								gcr.getRow(newRow).createCell(GradeCell).setCellValue(Grade);
								gcr.getRow(newRow).createCell(expenseTypeCell).setCellValue(ExpenseType);
								gcr.getRow(newRow).createCell(TotalPriceColumnsCell).setCellValue(totalcityTypes);
							}else {
								System.out.println(ExpenseType);
								System.out.println(CaseName);
								ds.TakeScreenshotOnImage("Expense Data Null In "+TableCategory+" "+ExpenseType+" "+CaseName," ", FolderName); 
								break;
							}
						}
					}
				}

				break;
			}

			// TODO
			case("Grade_FuelRate"):{				

				{
					Sheet gkm = ex.TravelAdminGetSheet(SheetNameCity);
					ds.idClick("__tab_ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search");
					TableCategory = "City Table";

					int totlGradeRecords= ds.xTotalRecords(CityTableXpath+"/tbody[1]/tr/td[2]");
					for(int j=1;j<=totlGradeRecords;j++) {

						int newRow=gkm.getLastRowNum ()+1;

						double ratePerKm=0;
						double maxKM= 0;
						boolean status=ds.xSelected(CityTableXpath+"/tbody[1]/tr["+j+"]/td[1]//input"); 
						String Grade=ds.XpGetText(CityTableXpath+"/tbody[1]/tr["+j+"]/td[2]");					

						if(!Grade.isBlank()|| !Grade.isEmpty()) {
							Expense_Type_Master.getRow(i).createCell(14).setCellValue(SheetNameCity);

							gkm.createRow(newRow);
							try {
								ratePerKm= Double.valueOf( ds.XpGetAttriVal(CityTableXpath+"/tbody[1]/tr["+j+"]/td[3]//input", "value"));
							} catch (Exception e) {		}
							try {
								maxKM= Double.valueOf( ds.XpGetAttriVal(CityTableXpath+"/tbody[1]/tr["+j+"]/td[4]//input", "value"));
							} catch (Exception e) {		}		

							// Storing data in the Excel sheet
							gkm.getRow(newRow).createCell(expenseTypeCell).setCellValue(ExpenseType);
							gkm.getRow(newRow).createCell(statusCell).setCellValue(status);
							gkm.getRow(newRow).createCell(GradeCell).setCellValue(Grade);
							gkm.getRow(newRow).createCell(ratePerKmCell).setCellValue(ratePerKm);
							gkm.getRow(newRow).createCell(maxKMCell).setCellValue(maxKM);
						}else {
							System.out.println(ExpenseType);
							System.out.println(CaseName);
							ds.TakeScreenshotOnImage("Expense Data Null In "+TableCategory+" "+ExpenseType+" "+CaseName," ", FolderName); 
							break;
						}
					}
				}

				//clicks on the Country Category Check box
				ds.idClick("__tab_ctl00_ContentPlaceHolder2_Tabbind_TabPanel1"); 
				TableCategory = "Country Table";

				{
					TotalPriceColumnsCell=0;
					statusCell = 1;			
					expenseTypeCell = 2;
					GradeCell = 3;

					Sheet dcr = ex.TravelAdminGetSheet(SheetNameCountry);

					int totalHeaders= ds.xTotalRecords(CountryTableXpath + "//th");

					int totalcityTypes=ds.xTotalRecords(CountryTableXpath + "//th")-2;
					int totalGradeRecords=ds.xTotalRecords(CountryTableXpath + "//tr/td[2]//span");

					//Getting the total records details from table records
					for(int j=1;j<=totalGradeRecords;j++) {
						boolean status=false;
						double priceRate=0;

						int newRow=dcr.getLastRowNum ()+1;

						status=ds.xSelected(CountryTableXpath + "/tbody[1]/tr["+(j+1)+"]/td[1]//input");
						String Grade= ds.XpGetText(CountryTableXpath +"/tbody[1]/tr["+(j+1)+"]/td[2]//span");

						if(!Grade.isBlank()|| !Grade.isEmpty()) {
							if(j==1) {
								for(int k=3;k<=totalHeaders;k++) {
									String HeaderName= ds.XpGetText(CountryTableXpath + "//th["+k+"]");
									dcr.getRow(0).createCell(k+1).setCellValue(HeaderName);
								}
							}
							Expense_Type_Master.getRow(i).createCell(15).setCellValue(SheetNameCountry);

							dcr.createRow(newRow);
							dcr.getRow(newRow).createCell(TotalPriceColumnsCell).setCellValue(totalcityTypes);
							dcr.getRow(newRow).createCell(statusCell).setCellValue(status);
							dcr.getRow(newRow).createCell(GradeCell).setCellValue(Grade);
							dcr.getRow(newRow).createCell(expenseTypeCell).setCellValue(ExpenseType);


							//Saving the Total price
							for(int l=3;l<=totalHeaders;l++) {
								priceRate=0;
								try {
									priceRate = Double.valueOf(ds.XpGetAttriVal(CountryTableXpath +"/tbody[1]/tr["+(j+1)+"]/td["+(l)+"]/input","value"));
								} catch (Exception e) {			}							
								dcr.getRow(newRow).createCell(l+1).setCellValue(priceRate);
							}
						}else {
							System.out.println(ExpenseType);
							System.out.println(CaseName);
							ds.TakeScreenshotOnImage("Expense Data Null In "+TableCategory+" "+ExpenseType+" "+CaseName," ", FolderName); 
							break;
						}
					}
				}
				break;
			}


			// TODO
			case("CityCat_Designation"):{
				//clicks on the City Category Check box
				{
					Sheet dpl = ex.TravelAdminGetSheet(SheetNameCity);
					int TotalPriceColumns=0;
					ds.idClick("__tab_ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search"); 
					TableCategory = "City Table";

					int totalHeaders= ds.xTotalRecords(CityTableXpath+"//th");

					int totalcityTypes= ds.xTotalRecords(CityTableXpath+"/tbody[1]/tr/th")-2;
					int totalDesigRecords= ds.xTotalRecords(CityTableXpath+"/tbody[1]/tr/td[2]//span[1]");

					//Getting the total records details from table records
					for(int j=1;j<=totalDesigRecords;j++) {

						boolean status=false;
						double priceRate=0;
						String Designation= "";

						int newRow=dpl.getLastRowNum ()+1;

						status = ds.xSelected(CityTableXpath+"/tbody[1]/tr["+(j+1)+"]/td[1]/input");
						Designation = ds.XpGetText(CityTableXpath+"/tbody[1]/tr["+(j+1)+"]/td[2]");

						if(!Designation.isBlank()|| !Designation.isEmpty()) {
							if(j==1) {
								for(int k=3;k<=totalHeaders;k++) {
									String HeaderName= ds.XpGetText(CityTableXpath+"//th["+k+"]");
									dpl.getRow(0).createCell(k+1).setCellValue(HeaderName);
								}
							}
							Expense_Type_Master.getRow(i).createCell(14).setCellValue(SheetNameCity);

							dpl.createRow(newRow);
							//Saving the total available city types in excel
							dpl.getRow(newRow).createCell(TotalPriceColumns).setCellValue(totalcityTypes);					
							dpl.getRow(newRow).createCell(statusCell).setCellValue(status);
							dpl.getRow(newRow).createCell(expenseTypeCell).setCellValue(ExpenseType);
							dpl.getRow(newRow).createCell(DesignationCell).setCellValue(Designation);


							//Saving the Total price
							for(int l=3;l<=totalHeaders;l++) {
								try {
									priceRate = Double.valueOf(ds.XpGetAttriVal(CityTableXpath +"/tbody[1]/tr["+(j+1)+"]/td["+(l)+"]/input","value"));								
								} catch (Exception e) {							}
								dpl.getRow(newRow).createCell(l+1).setCellValue(priceRate);
							}
						}else {
							System.out.println(ExpenseType);
							System.out.println(CaseName);
							ds.TakeScreenshotOnImage("Expense Data Null In "+TableCategory+" "+ExpenseType+" "+CaseName," ", FolderName); 
							break;
						}
					}
				}


				//clicks on the Country Category Check box
				ds.idClick("__tab_ctl00_ContentPlaceHolder2_Tabbind_TabPanel1"); 
				TableCategory = "Country Table";

				{
					TotalPriceColumnsCell=0;
					statusCell=1;
					expenseTypeCell=2;
					DesignationCell=3;

					Sheet dcr = ex.TravelAdminGetSheet(SheetNameCountry);

					int totalHeaders= ds.xTotalRecords(CountryTableXpath + "//th");					

					int totalcityTypes=ds.xTotalRecords(CountryTableXpath + "//th")-2;
					int totalDesignationRecords=ds.xTotalRecords(CountryTableXpath + "//tr/td[2]//span");

					//Getting the total records details from table records
					for(int j=1;j<=totalDesignationRecords;j++) {
						boolean status=false;
						double priceRate=0;

						int newRow=dcr.getLastRowNum ()+1;						

						status=ds.xSelected(CountryTableXpath + "/tbody[1]/tr["+(j+1)+"]/td[1]//input");
						String Designation= ds.XpGetText(CountryTableXpath +"/tbody[1]/tr["+(j+1)+"]/td[2]//span");

						if(!Designation.isBlank()|| !Designation.isEmpty()) {
							if(j==1) {
								for(int k=3;k<=totalHeaders;k++) {
									String HeaderName= ds.XpGetText(CountryTableXpath + "//th["+k+"]");
									dcr.getRow(0).createCell(k+1).setCellValue(HeaderName);
								}
							}
							Expense_Type_Master.getRow(i).createCell(15).setCellValue(SheetNameCountry);

							dcr.createRow(newRow);
							dcr.getRow(newRow).createCell(TotalPriceColumnsCell).setCellValue(totalcityTypes);
							dcr.getRow(newRow).createCell(statusCell).setCellValue(status);
							dcr.getRow(newRow).createCell(DesignationCell).setCellValue(Designation);
							dcr.getRow(newRow).createCell(expenseTypeCell).setCellValue(ExpenseType);


							//Saving the Total price
							for(int l=3;l<=totalHeaders;l++) {
								priceRate=0;
								try {
									priceRate = Double.valueOf(ds.XpGetAttriVal(CountryTableXpath +"/tbody[1]/tr["+(j+1)+"]/td["+(l)+"]/input","value"));
								}catch (Exception e) {	System.out.println(ExpenseType);		}
								dcr.getRow(newRow).createCell(l+1).setCellValue(priceRate);
							}
						}else {
							System.out.println(ExpenseType);
							System.out.println(CaseName);
							ds.TakeScreenshotOnImage("Expense Data Null In "+TableCategory+" "+ExpenseType+" "+CaseName," ", FolderName); 
							break;
						}
					}
				}

				break;
			}


			// TODO
			case("CityCat_Grade"):{

				//clicks on the City Category Check box
				ds.idClick("__tab_ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search"); 
				TableCategory = "City Table";

				{
					Sheet gpl = ex.TravelAdminGetSheet(SheetNameCity);				

					int totalHeaders= ds.xTotalRecords(CityTableXpath+"//th");

					int totalcityTypes= ds.xTotalRecords(CityTableXpath+"//th")-2;
					int totalGradeRecords= ds.xTotalRecords(CityTableXpath+"/tbody[1]/tr/td[2]//span[1]");

					//Getting the total records details from table records
					for(int j=1;j<=totalGradeRecords;j++) {
						boolean status=false;
						double priceRate=0;
						String Grade= "";

						int newRow=gpl.getLastRowNum ()+1;

						status=ds.xSelected(CityTableXpath+"/tbody[1]/tr["+(j+1)+"]/td[1]/input");
						Grade= ds.XpGetText(CityTableXpath+"/tbody[1]/tr["+(j+1)+"]/td[2]");

						if(!Grade.isBlank()|| !Grade.isEmpty()) {

							if(j==1) {
								for(int k=3;k<=totalHeaders;k++) {
									String HeaderName= ds.XpGetText(CityTableXpath+"//th["+k+"]");
									gpl.getRow(0).createCell(k+1).setCellValue(HeaderName);
								}
							}
							Expense_Type_Master.getRow(i).createCell(14).setCellValue(SheetNameCity);

							gpl.createRow(newRow);
							//Saving the rates
							for(int l=3;l<=totalHeaders;l++) {
								try {
									priceRate = Double.valueOf(ds.XpGetAttriVal(CityTableXpath+"/tbody[1]/tr["+(j+1)+"]/td["+(l)+"]/input","value"));
								} catch (Exception e) {							}

								gpl.getRow(newRow).createCell(l+1).setCellValue(priceRate);
							}

							gpl.getRow(newRow).createCell(statusCell).setCellValue(status);
							gpl.getRow(newRow).createCell(TotalPriceColumnsCell).setCellValue(totalcityTypes);
							gpl.getRow(newRow).createCell(expenseTypeCell).setCellValue(ExpenseType);
							gpl.getRow(newRow).createCell(GradeCell).setCellValue(Grade);
						}else {
							System.out.println(ExpenseType);
							System.out.println(CaseName);
							ds.TakeScreenshotOnImage("Expense Data Null In "+TableCategory+" "+ExpenseType+" "+CaseName," ", FolderName); 
							break;
						}
					}
				} 

				//clicks on the Country Category Check box
				ds.idClick("__tab_ctl00_ContentPlaceHolder2_Tabbind_TabPanel1"); 
				TableCategory = "Country Table";

				{
					TotalPriceColumnsCell=0;
					statusCell=1;
					expenseTypeCell=2;
					GradeCell=3;

					Sheet dcr = ex.TravelAdminGetSheet(SheetNameCountry);

					int totalHeaders= ds.xTotalRecords(CountryTableXpath + "//th");

					int totalcityTypes=ds.xTotalRecords(CountryTableXpath + "//th")-2;
					int totalGradeRecords=ds.xTotalRecords(CountryTableXpath + "//tr/td[2]//span");

					//Getting the total records details from table records
					for(int j=1;j<=totalGradeRecords;j++) {
						boolean status=false;
						double priceRate=0;

						int newRow=dcr.getLastRowNum()+1;

						status=ds.xSelected(CountryTableXpath + "/tbody[1]/tr["+(j+1)+"]/td[1]//input");
						String Grade= ds.XpGetText(CountryTableXpath +"/tbody[1]/tr["+(j+1)+"]/td[2]//span");

						if(!Grade.isBlank()|| !Grade.isEmpty()) {

							if(j==1) {
								for(int k=3;k<=totalHeaders;k++) {
									String HeaderName= ds.XpGetText(CountryTableXpath + "//th["+k+"]");
									dcr.getRow(0).createCell(k+1).setCellValue(HeaderName);
								}
							}
							Expense_Type_Master.getRow(i).createCell(15).setCellValue(SheetNameCountry);

							dcr.createRow(newRow);
							dcr.getRow(newRow).createCell(TotalPriceColumnsCell).setCellValue(totalcityTypes);
							dcr.getRow(newRow).createCell(statusCell).setCellValue(status);
							dcr.getRow(newRow).createCell(GradeCell).setCellValue(Grade);
							dcr.getRow(newRow).createCell(expenseTypeCell).setCellValue(ExpenseType);


							//Saving the Total price
							for(int l=3;l<=totalHeaders;l++) {
								priceRate=0;
								try {
									priceRate = Double.valueOf(ds.XpGetAttriVal(CountryTableXpath +"/tbody[1]/tr["+(j+1)+"]/td["+(l)+"]/input","value"));
								}catch (Exception e) {							}
								dcr.getRow(newRow).createCell(l+1).setCellValue(priceRate);
							}
						}else {
							System.out.println(ExpenseType);
							System.out.println(CaseName);
							ds.TakeScreenshotOnImage("Expense Data Null In "+TableCategory+" "+ExpenseType+" "+CaseName," ", FolderName); 
							break;
						}
					}
				}
				break;
			}


			// TODO
			case("CityCat_Grade_FuelRate"):{

				break;
			}
			// TODO
			case("CityCat_Designation_FuelRate"):{

				break;
			}


			}

			ex.TravelAdminFileWrite();

			try {
				ds.xClick("//img[@title='Close']");
				ds.idClick("ctl00_ContentPlaceHolder2_lnkback");
			} catch (Exception e) {			}

			ds.ImpWait(2);
			ds.PageRefresh();
			ds.xClick("//input[@class='showallbutton']");
		}

	}


	//@Test(dependsOnMethods = "Travel_Admin_Login", priority = 5)
	public static void Travel_Applicant_User_Details_Gathering() throws Exception {
		Sheet SettlementApplication_User_Data=ex.TravelSettlementGetSheet("SettlementApplication_User_Data");
		Sheet Application_User_Details=ex.TravelApplicationGetSheet("Application_User_Details");

		ds.ImpWait(3);

		ds.idClick("ctl00_LinkButton1");

		ds.idDropDownSelect("ctl00_ContentPlaceHolder1_left_Emp_Search", "Code + Full Name");

		ds.xClick("//span[normalize-space()='Employee']");
		ds.xClick("//span[normalize-space()='Employee Master']");

		String empID=Application_User_Details.getRow(1).getCell(1).getStringCellValue().split("@")[0];

		ds.idSendkeys("ctl00_ContentPlaceHolder2_txtEmpCodeName", empID);
		ds.idClick("ctl00_ContentPlaceHolder2_btsearch1");

		try {
			ds.idClick("ctl00_ContentPlaceHolder2_btnShowAll");
		} catch (Exception e) {		}

		boolean userFound=false;

		for(int i=1;i<=ds.xTotalRecords("//table[@id='tblrp']/tbody/tr")-1;i++) {

			String tableEmpId=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+(i+1)+"]/td[3]");
			if(tableEmpId.equalsIgnoreCase(empID)) {
				ds.xClick("//table[@id='tblrp']/tbody/tr["+(i+1)+"]/td[3]/a");
				userFound=true;
				if(userFound) {

					String Initial = ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlinitial");

					String FirstName="";
					String MiddleName="";
					String ThirdName="";

					FirstName=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtF_Name","Value");
					MiddleName=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtS_Name","Value");
					ThirdName=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtT_Name","Value");
					if(MiddleName==(null)) {MiddleName="";}
					if(ThirdName==(null)) {ThirdName="";}

					String UserName=(Initial+" "+FirstName+" "+MiddleName+" "+ThirdName).trim();
					String BranchName= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlBranch");
					String Grade= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlGrade");
					String DateOfJoining= ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_wucdatejoining","Value");
					String Band= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlBand");
					String Shift= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlshift");
					String Department= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlJdept");
					String Designation= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlJDesig");
					String EmpType= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlJtype");
					String Category= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlCategory");
					String ReportingManager= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlEmp").split("-")[1].trim();;
					String CTC= ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtCTC","Value");
					String GrossSalary= ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtgross","Value");
					String BasicSalary= ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtBsalary","Value");
					String SubBranch= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlsubBranch");
					String DateOfBirth= ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtdob","Value");
					String Gender = ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlPer_Gender");					
					String AadharCardNumber = ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtAadharCardNo", "Value");
					String PanCardNumber = ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtPan", "Value");



					ds.idClick("ctl00_ContentPlaceHolder2_btnContact");
					String MobileNumber = ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtMobNo", "value");
					String WorkPhoneNo	 = ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtWorkNo", "value");
					String PersonalPhoneNo = ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtPTelNo", "value");
					String Email=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtWemail","value");


					ds.idClick("ctl00_ContentPlaceHolder2_btnSalary");

					String Bank = ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlbank");
					String Accout_No = ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtaccNo", "value");
					String BussSegment=ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlBusinessSegment");
					String VerticalName=ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlVertical");
					String SubVerticalName=ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlSubVertical");


					int row=4;
					Application_User_Details.createRow(row);
					Application_User_Details.getRow(row).createCell(0).setCellValue(UserName);
					Application_User_Details.getRow(row).createCell(1).setCellValue(BranchName);
					Application_User_Details.getRow(row).createCell(2).setCellValue(Grade);
					Application_User_Details.getRow(row).createCell(3).setCellValue(Band);
					Application_User_Details.getRow(row).createCell(4).setCellValue(DateOfJoining);
					Application_User_Details.getRow(row).createCell(5).setCellValue(Shift);
					Application_User_Details.getRow(row).createCell(6).setCellValue(Designation);
					Application_User_Details.getRow(row).createCell(7).setCellValue(CTC);
					Application_User_Details.getRow(row).createCell(8).setCellValue(BasicSalary);
					Application_User_Details.getRow(row).createCell(9).setCellValue(GrossSalary);
					Application_User_Details.getRow(row).createCell(10).setCellValue(Department);
					Application_User_Details.getRow(row).createCell(11).setCellValue(EmpType);
					Application_User_Details.getRow(row).createCell(12).setCellValue(Category);
					Application_User_Details.getRow(row).createCell(13).setCellValue(SubBranch);
					Application_User_Details.getRow(row).createCell(14).setCellValue(Gender);
					Application_User_Details.getRow(row).createCell(15).setCellValue(ReportingManager);
					Application_User_Details.getRow(row).createCell(16).setCellValue(DateOfBirth);
					Application_User_Details.getRow(row).createCell(17).setCellValue(MobileNumber);
					Application_User_Details.getRow(row).createCell(18).setCellValue(Email);
					Application_User_Details.getRow(row).createCell(19).setCellValue(BussSegment);
					Application_User_Details.getRow(row).createCell(20).setCellValue(VerticalName);
					Application_User_Details.getRow(row).createCell(21).setCellValue(SubVerticalName);
					Application_User_Details.getRow(row).createCell(22).setCellValue(WorkPhoneNo);
					Application_User_Details.getRow(row).createCell(23).setCellValue(PersonalPhoneNo);
					Application_User_Details.getRow(row).createCell(24).setCellValue(AadharCardNumber);
					Application_User_Details.getRow(row).createCell(25).setCellValue(PanCardNumber); 
					Application_User_Details.getRow(row).createCell(26).setCellValue(Bank);
					Application_User_Details.getRow(row).createCell(27).setCellValue(Accout_No); 

					// Storing in Settlement Application File
					SettlementApplication_User_Data.createRow(row);
					SettlementApplication_User_Data.getRow(row).createCell(0).setCellValue(UserName);
					SettlementApplication_User_Data.getRow(row).createCell(1).setCellValue(BranchName);
					SettlementApplication_User_Data.getRow(row).createCell(2).setCellValue(Grade);
					SettlementApplication_User_Data.getRow(row).createCell(3).setCellValue(Band);
					SettlementApplication_User_Data.getRow(row).createCell(4).setCellValue(DateOfJoining);
					SettlementApplication_User_Data.getRow(row).createCell(5).setCellValue(Shift);
					SettlementApplication_User_Data.getRow(row).createCell(6).setCellValue(Designation);
					SettlementApplication_User_Data.getRow(row).createCell(7).setCellValue(CTC);
					SettlementApplication_User_Data.getRow(row).createCell(8).setCellValue(BasicSalary);
					SettlementApplication_User_Data.getRow(row).createCell(9).setCellValue(GrossSalary);
					SettlementApplication_User_Data.getRow(row).createCell(10).setCellValue(Department);
					SettlementApplication_User_Data.getRow(row).createCell(11).setCellValue(EmpType);
					SettlementApplication_User_Data.getRow(row).createCell(12).setCellValue(Category);
					SettlementApplication_User_Data.getRow(row).createCell(13).setCellValue(SubBranch);
					SettlementApplication_User_Data.getRow(row).createCell(14).setCellValue(Gender);
					SettlementApplication_User_Data.getRow(row).createCell(15).setCellValue(ReportingManager);
					SettlementApplication_User_Data.getRow(row).createCell(16).setCellValue(DateOfBirth);
					SettlementApplication_User_Data.getRow(row).createCell(17).setCellValue(MobileNumber);
					SettlementApplication_User_Data.getRow(row).createCell(18).setCellValue(Email);
					SettlementApplication_User_Data.getRow(row).createCell(19).setCellValue(BussSegment);
					SettlementApplication_User_Data.getRow(row).createCell(20).setCellValue(VerticalName);
					SettlementApplication_User_Data.getRow(row).createCell(21).setCellValue(SubVerticalName);
					SettlementApplication_User_Data.getRow(row).createCell(22).setCellValue(WorkPhoneNo);
					SettlementApplication_User_Data.getRow(row).createCell(23).setCellValue(PersonalPhoneNo);
					SettlementApplication_User_Data.getRow(row).createCell(24).setCellValue(AadharCardNumber);
					SettlementApplication_User_Data.getRow(row).createCell(25).setCellValue(PanCardNumber);
					SettlementApplication_User_Data.getRow(row).createCell(26).setCellValue(Bank);
					SettlementApplication_User_Data.getRow(row).createCell(27).setCellValue(Accout_No); 



					ds.idClick("ctl00_LinkButton1");
					ds.idDropDownSelect("ctl00_ContentPlaceHolder1_left_Emp_Search", "Employee Code");
					i=ds.xTotalRecords("//table[@id='tblrp']/tbody/tr")+12;
					break;
				}
			}
		}
		ex.TravelApplicationFileWrite();
		ex.TravelSettlementFileWrite();
	}


	//@Test(priority = 6)
	//@Test(dependsOnMethods = "Travel_Applicant_User_Details_Gathering", priority = 6 )
	public static void User_Applicable_Travel_Modes() throws Exception {
		
		Sheet Desingnation_Travel_Modes=ex.TravelAdminGetSheet("Desingnation_Travel_Modes");
		Sheet Application_User_Details=ex.TravelApplicationGetSheet("Application_User_Details");
		Sheet SettlementApplication_User_Data=ex.TravelSettlementGetSheet("SettlementApplication_User_Data");

		String UserDesignation=Application_User_Details.getRow(4).getCell(6).getStringCellValue();

		int totalDesignations= Desingnation_Travel_Modes.getLastRowNum();

		for(int a=9;a<=100;a++){	
			Row row=SettlementApplication_User_Data.getRow(a);
			if (row != null) {
				// Get the 2nd cell (index 1)
				Cell cell = row.getCell(0); // 2nd cell in the row (0-based index)

				if (cell != null) {
					// Clear the value of the cell or set it to BLANK
					row.removeCell(cell); // This effectively removes the cell
				}
			}
		}


		for(int a=9;a<=100;a++){
			Row row1=Application_User_Details.getRow(a);
			if (row1 != null) {
				// Get the 2nd cell (index 1)
				Cell cell1 = row1.getCell(0); // 2nd cell in the row (0-based index)

				if (cell1 != null) {
					// Clear the value of the cell or set it to BLANK
					row1.removeCell(cell1); // This effectively removes the cell
				}
			}
		}


		ex.TravelApplicationFileWrite();
		ex.TravelSettlementFileWrite();


		for(int i=1;i<=totalDesignations;i++) {
			String UserDesignationInSheet=Desingnation_Travel_Modes.getRow(i).getCell(0).getStringCellValue();
			if(UserDesignation.equalsIgnoreCase(UserDesignationInSheet)) {

				String travelModes=Desingnation_Travel_Modes.getRow(i).getCell(1).getStringCellValue();

				int totalModes = travelModes.split(",").length;
				for(int a =0;a<totalModes;a++) {
					String Mode=travelModes.split(",")[a];

					int row=9+a;

					try {	Application_User_Details.getRow(row).createCell(0).setCellValue(Mode);	}
					catch (Exception e) {
						Application_User_Details.createRow(row);
						Application_User_Details.getRow(row).createCell(0).setCellValue(Mode);
					}
					try {	SettlementApplication_User_Data.getRow(row).createCell(0).setCellValue(Mode);	}
					catch (Exception e1) {
						SettlementApplication_User_Data.createRow(row);
						SettlementApplication_User_Data.getRow(row).createCell(0).setCellValue(Mode);					
					}

				}
				break;				
			}

		}
		ex.TravelApplicationFileWrite();
		ex.TravelSettlementFileWrite();
	}

	//@Test(dependsOnMethods = "Travel_Applicant_User_Details_Gathering", priority = 7)
	
	public static void User_Applicable_Travel_Expences_PageSide() throws Exception {
		Sheet SettlementApplication_User_Data=ex.TravelSettlementGetSheet("SettlementApplication_User_Data");


		String UserGrade=SettlementApplication_User_Data.getRow(4).getCell(2).getStringCellValue();
		String UserDesignation=SettlementApplication_User_Data.getRow(4).getCell(6).getStringCellValue();
		List<String> TotalApplicableTravelExpenses = new ArrayList<String>();

		ds.idClick("ctl00_LinkButton1");

		try {
			ds.xClick("//span[normalize-space()='Masters']");
			ds.xClick("//span[normalize-space()='Travel Master']");
			ds.xClick("//span[normalize-space()='Expense Type Master']");
		} catch (Exception e) {
			ds.xClick("//a[@href='/admin_associates/master-expense-type']");
		}


		// click on the Show all Button
		try{
			ds.xClick("//input[@class='showallbutton']");
		}
		catch (Exception e) {	}

		int totalRecords=ds.xTotalRecords("//table[@id='tblrp']/tbody[1]/tr/td[2]"); // Getting the size of the Table rows

		int ExpenseFillingRow=9;

		for(int a=ExpenseFillingRow;a<=100;a++){			
			Row row=SettlementApplication_User_Data.getRow(a);
			if (row != null) {
				// Get the 2nd cell (index 1)
				Cell cell = row.getCell(1); // 2nd cell in the row (0-based index)

				if (cell != null) {
					// Clear the value of the cell or set it to BLANK
					row.removeCell(cell); // This effectively removes the cell
				}			
			}
			ex.TravelSettlementFileWrite();
		}



		for(int i=1;i<=totalRecords;i++) {

			ds.xClick("//table[@id='tblrp']/tbody[1]/tr["+i+"]/td[2]/a");

			String ExpenseName=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtExpenseName", "value");			

			boolean GradeExpense = ds.idSeleced("ctl00_ContentPlaceHolder2_chkgrd");
			boolean DesigExpense = ds.idSeleced("ctl00_ContentPlaceHolder2_ChkDesig");
			boolean CitySelected = ds.idSeleced("ctl00_ContentPlaceHolder2_chkCityCat");
			boolean FuelExpense = ds.idSeleced("ctl00_ContentPlaceHolder2_chk_is_petrol");


			ds.idClick("ctl00_ContentPlaceHolder2_lnk_mxlmt");

			//// If Grade was selected for the Application

			if(GradeExpense==true) {

				String Table="";
				int GradeStart=0;
				if(CitySelected==true) {
					Table="ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search_grd_grade";
					GradeStart=2;
				}
				else {
					Table="Table6";
					GradeStart=1;
				}

				if(FuelExpense==false) {
					{
						ds.idClick("__tab_ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search");
						int totalCityGrades=ds.xTotalRecords("//table[@id='"+Table+"']//tr");
						for(int grades=GradeStart;grades<=totalCityGrades;grades++){

							String GradeName=ds.XpGetText("//table[@id='"+Table+"']//tbody/tr["+grades+"]/td[2]");
							boolean GradeSelected=ds.xSelected("//table[@id='"+Table+"']//tbody/tr["+grades+"]/td[1]/input");

							if(GradeName.equalsIgnoreCase(UserGrade) && GradeSelected==true ) {
								TotalApplicableTravelExpenses.add(ExpenseName);
								break;
							}
							if(GradeName.equalsIgnoreCase(UserGrade) && GradeSelected==false) {
								break;
							}
						}
					}

					try {
						ds.idClick("__tab_ctl00_ContentPlaceHolder2_Tabbind_TabPanel1");
						int totalCountryGrades=ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder2_Tabbind_TabPanel1_Grd_Country']//tr");
						for(int grades=2;grades<=totalCountryGrades;grades++){

							String GradeName=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_Tabbind_TabPanel1_Grd_Country']//tr["+grades+"]/td[2]/span");
							boolean GradeSelected=ds.xSelected("//table[@id='ctl00_ContentPlaceHolder2_Tabbind_TabPanel1_Grd_Country']//tr["+grades+"]/td[1]/input");

							if(GradeName.equalsIgnoreCase(UserGrade) && GradeSelected==true ) {
								TotalApplicableTravelExpenses.add(ExpenseName);
								break;
							}
							if(GradeName.equalsIgnoreCase(UserGrade) && GradeSelected==false) {
								break;
							}
						}
					}catch (Exception e) {			}
				}

				// Fuel Expense if selected
				if(FuelExpense==true) {
					{
						ds.idClick("__tab_ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search");

						int totalCityGrades=ds.xTotalRecords("//table[@id='Table6']//tr");
						for(int grades=1;grades<=totalCityGrades;grades++){

							String GradeName=ds.XpGetText("//table[@id='Table6']//tr["+grades+"]/td[2]");
							boolean GradeSelected=ds.xSelected("//table[@id='Table6']//tr["+grades+"]/td[1]/input");

							if(GradeName.equalsIgnoreCase(UserGrade) && GradeSelected==true ) {
								TotalApplicableTravelExpenses.add(ExpenseName);
								break;

							}
							if(GradeName.equalsIgnoreCase(UserGrade) && GradeSelected==false) {
								break;
							}
						}
					}

					try {
						ds.idClick("__tab_ctl00_ContentPlaceHolder2_Tabbind_TabPanel1");
						int totalCountryGrades=ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder2_Tabbind_TabPanel1_Grd_Country']//tr");
						for(int grades=2;grades<=totalCountryGrades;grades++){

							String GradeName=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_Tabbind_TabPanel1_Grd_Country']//tr["+grades+"]/td[2]/span");
							boolean GradeSelected=ds.xSelected("//table[@id='ctl00_ContentPlaceHolder2_Tabbind_TabPanel1_Grd_Country']//tr["+grades+"]/td[1]/input");

							if(GradeName.equalsIgnoreCase(UserGrade) && GradeSelected==true ) {
								TotalApplicableTravelExpenses.add(ExpenseName);
								break;
							}
							if(GradeName.equalsIgnoreCase(UserGrade) && GradeSelected==false) {
								break;
							}
						}
					}catch (Exception e) {			}
				}
			}


			//// If designation was selected for the Application

			if(DesigExpense==true) {


				if(FuelExpense==false) {
					{
						String Table="";
						int DesignationStart=0;
						if(CitySelected==true) {
							Table="ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search_grd_desig";
							DesignationStart=2;
						}
						else {
							Table="Table4";
							DesignationStart=1;
						}

						ds.idClick("__tab_ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search");

						int totalCityGrades=ds.xTotalRecords("//table[@id='"+Table+"']//tr");
						for(int Designation=DesignationStart;Designation<=totalCityGrades;Designation++){

							String DesignationName=ds.XpGetText("//table[@id='"+Table+"']//tr["+Designation+"]/td[2]");
							boolean DesignationSelected=ds.xSelected("//table[@id='"+Table+"']//tr["+Designation+"]/td[1]/input");

							if(DesignationName.equalsIgnoreCase(UserDesignation) && DesignationSelected==true ) {
								TotalApplicableTravelExpenses.add(ExpenseName);
								break;
							}
							if(DesignationName.equalsIgnoreCase(UserDesignation) && DesignationSelected==false) {
								break;
							}
						}
					}

					try {
						ds.idClick("__tab_ctl00_ContentPlaceHolder2_Tabbind_TabPanel1");
						int totalCountryDesignations=ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder2_Tabbind_TabPanel1_grd_desig_country']//tr");
						for(int Designation=2;Designation<=totalCountryDesignations;Designation++){

							String DesignationName=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_Tabbind_TabPanel1_grd_desig_country']//tr["+Designation+"]/td[2]/span");
							boolean DesignationSelected=ds.xSelected("//table[@id='ctl00_ContentPlaceHolder2_Tabbind_TabPanel1_grd_desig_country']//tr["+Designation+"]/td[1]/input");

							if(DesignationName.equalsIgnoreCase(UserDesignation) && DesignationSelected==true ) {
								TotalApplicableTravelExpenses.add(ExpenseName);
								break;
							}
							if(DesignationName.equalsIgnoreCase(UserDesignation) && DesignationSelected==false) {
								break;
							}
						}
					}catch (Exception e) {			}

				}

				if(FuelExpense==true) {
					ds.idClick("__tab_ctl00_ContentPlaceHolder2_Tabbind_Tab_City_Search");

					int totalCityGrades=ds.xTotalRecords("//table[@id='Table4']//tr")-2;
					for(int Designation=1;Designation<=totalCityGrades;Designation++){

						String DesignationName=ds.XpGetText("//table[@id='Table4']//tr["+Designation+"]/td[2]");
						boolean DesignationSelected=ds.xSelected("//table[@id='Table4']//tr["+Designation+"]/td[1]/input");

						if(DesignationName.equalsIgnoreCase(UserDesignation) && DesignationSelected==true ) {
							TotalApplicableTravelExpenses.add(ExpenseName);
							break;
						}
						if(DesignationName.equalsIgnoreCase(UserDesignation) && DesignationSelected==false) {
							break;
						}
					}

					try {
						ds.idClick("__tab_ctl00_ContentPlaceHolder2_Tabbind_TabPanel1");
						int totalCountryDesignations=ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder2_Tabbind_TabPanel1_grd_desig_country']//tr");
						for(int Designation=2;Designation<=totalCountryDesignations;Designation++){

							String DesignationName=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_Tabbind_TabPanel1_grd_desig_country']//tr["+Designation+"]/td[2]/span");
							boolean DesignationSelected=ds.xSelected("//table[@id='ctl00_ContentPlaceHolder2_Tabbind_TabPanel1_grd_desig_country']//tr["+Designation+"]/td[1]/input");

							if(DesignationName.equalsIgnoreCase(UserDesignation) && DesignationSelected==true ) {
								TotalApplicableTravelExpenses.add(ExpenseName);
								break;
							}
							if(DesignationName.equalsIgnoreCase(UserDesignation) && DesignationSelected==false) {
								break;
							}
						}
					}catch (Exception e) {			}

				}
			}
			ds.xClick("//img[@title='Close']");
			ds.idClick("ctl00_ContentPlaceHolder2_lnkback");

		}

		for(int b = 0; b<TotalApplicableTravelExpenses.size();b++) {
			try {
				SettlementApplication_User_Data.getRow(ExpenseFillingRow+b).createCell(1).setCellValue(TotalApplicableTravelExpenses.get(b));				
			} catch (Exception e) {
				SettlementApplication_User_Data.createRow(ExpenseFillingRow+b);
				SettlementApplication_User_Data.getRow(ExpenseFillingRow+b).createCell(1).setCellValue(TotalApplicableTravelExpenses.get(b));

			}
			ex.TravelSettlementFileWrite();
		}


	}



	public static void User_Applicable_Travel_Expences() throws Exception {
		Sheet SettlementApplication_User_Data=ex.TravelSettlementGetSheet("SettlementApplication_User_Data");
		
		String ApplicantGrade=Travel_User_Details.get_Applicant_Grade();
		String ApplicantDesignation=Travel_User_Details.get_Applicant_Designation();
		List<String> TotalApplicableTravelExpenses = new ArrayList<String>();
		int ExpenseFillingRow=9;

		int totalTravelExpenses = Travel_Settlement_Application_Data.get_Expense_Master_Total_Expense_In_Excel();

		for(int i=1;i<totalTravelExpenses;i++) {

			String ExpenseName = Travel_Settlement_Application_Data.get_Expense_Master_Expense_Type_Name(i);
			String SheetName = Travel_Settlement_Application_Data.get_Expense_Master_Expense_Limits_Sheet_Name(i);

			Sheet expenseDetails=ex.TravelAdminGetSheet(SheetName);
			int lastRow= expenseDetails.getLastRowNum();

			int ExpenseTypeCell=0;
			int ActiveCell=0;
			int Grade_DesignationCell=0;

			switch(SheetName) {

			// Validating where the Expense is active and assigned to the applicant's Grade/Designation
			case("Grade Wise KM Rate"): {
				ExpenseTypeCell=0;
				ActiveCell=1;
				Grade_DesignationCell=2;

				for(int k=1; k<=lastRow;k++) {
					String expenseName=expenseDetails.getRow(k).getCell(ExpenseTypeCell).getStringCellValue();
					String Grade= expenseDetails.getRow(k).getCell(Grade_DesignationCell).getStringCellValue();
					boolean ExpenseStatus=expenseDetails.getRow(k).getCell(ActiveCell).getBooleanCellValue();
					if(expenseName.equalsIgnoreCase(ExpenseName) && Grade.equalsIgnoreCase(ApplicantGrade) && ExpenseStatus ==true) { // comparing the expense name
						TotalApplicableTravelExpenses.add(expenseName);
						break;								
					}
				}
				break;
			}
			case("Designation Wise KM Rate"): {
				ExpenseTypeCell=0;
				ActiveCell=1;
				Grade_DesignationCell=2;

				for(int k=1; k<=lastRow;k++) {
					String expenseName=expenseDetails.getRow(k).getCell(ExpenseTypeCell).getStringCellValue();
					String Designation= expenseDetails.getRow(k).getCell(Grade_DesignationCell).getStringCellValue();
					boolean ExpenseStatus=expenseDetails.getRow(k).getCell(ActiveCell).getBooleanCellValue();
					if(expenseName.equalsIgnoreCase(ExpenseName)&&Designation.equalsIgnoreCase(ApplicantDesignation)&&ExpenseStatus==true) {
						TotalApplicableTravelExpenses.add(expenseName);
						break;
					}
				}
				break;
			}
			case("Desig City Wise Price Limit"): {
				ExpenseTypeCell=2;
				ActiveCell=1;
				Grade_DesignationCell=3;


				for(int k=1; k<=lastRow;k++) {
					String expenseName=expenseDetails.getRow(k).getCell(ExpenseTypeCell).getStringCellValue();
					String Designation= expenseDetails.getRow(k).getCell(Grade_DesignationCell).getStringCellValue();
					boolean ExpenseStatus=expenseDetails.getRow(k).getCell(ActiveCell).getBooleanCellValue();
					if(expenseName.equalsIgnoreCase(ExpenseName) && Designation.equalsIgnoreCase(ApplicantDesignation) &&  ExpenseStatus ==true) {				
						TotalApplicableTravelExpenses.add(expenseName);
						break;								
					}
				}
				break;
			}
			case("Grade City Wise Price Limit"): {
				ExpenseTypeCell=2;
				ActiveCell=1;
				Grade_DesignationCell=3;

				for(int k=1; k<=lastRow;k++) {
					String expenseName=expenseDetails.getRow(k).getCell(ExpenseTypeCell).getStringCellValue();
					String Grade= expenseDetails.getRow(k).getCell(Grade_DesignationCell).getStringCellValue();
					boolean ExpenseStatus=expenseDetails.getRow(k).getCell(ActiveCell).getBooleanCellValue();
					if(expenseName.equalsIgnoreCase(ExpenseName) && Grade.equalsIgnoreCase(ApplicantGrade) && ExpenseStatus ==true) { // comparing the expense name
						TotalApplicableTravelExpenses.add(expenseName);
						break;								
					}
				}
				break;
			}
			case("Grade Wise Country rates"): {
				ExpenseTypeCell=2;
				ActiveCell=1;
				Grade_DesignationCell=3;

				for(int k=1; k<=lastRow;k++) {
					String expenseName=expenseDetails.getRow(k).getCell(ExpenseTypeCell).getStringCellValue();
					String Grade= expenseDetails.getRow(k).getCell(Grade_DesignationCell).getStringCellValue();
					boolean ExpenseStatus=expenseDetails.getRow(k).getCell(ActiveCell).getBooleanCellValue();
					if(expenseName.equalsIgnoreCase(ExpenseName) && Grade.equalsIgnoreCase(ApplicantGrade) && ExpenseStatus ==true) { // comparing the expense name
						TotalApplicableTravelExpenses.add(expenseName);
						break;								
					}
				}
				break;
			}
			case("Designation Wise Country rates"): {
				ExpenseTypeCell=2;
				ActiveCell=1;
				Grade_DesignationCell=3;

				for(int k=1; k<=lastRow;k++) {
					String expenseName=expenseDetails.getRow(k).getCell(ExpenseTypeCell).getStringCellValue();
					String Designation= expenseDetails.getRow(k).getCell(Grade_DesignationCell).getStringCellValue();
					boolean ExpenseStatus=expenseDetails.getRow(k).getCell(ActiveCell).getBooleanCellValue();
					if(expenseName.equalsIgnoreCase(ExpenseName)&&Designation.equalsIgnoreCase(ApplicantDesignation)&&ExpenseStatus==true) {
						TotalApplicableTravelExpenses.add(expenseName);
						break;
					}
				}
				break;
			}
			case("Grade Wise Country rates-City"): {
				ExpenseTypeCell=0;
				ActiveCell=1;
				Grade_DesignationCell=2;

				for(int k=1; k<=lastRow;k++) {
					String expenseName=expenseDetails.getRow(k).getCell(ExpenseTypeCell).getStringCellValue();
					String Grade= expenseDetails.getRow(k).getCell(Grade_DesignationCell).getStringCellValue();
					boolean ExpenseStatus=expenseDetails.getRow(k).getCell(ActiveCell).getBooleanCellValue();
					if(expenseName.equalsIgnoreCase(ExpenseName) && Grade.equalsIgnoreCase(ApplicantGrade) && ExpenseStatus ==true) { // comparing the expense name
						TotalApplicableTravelExpenses.add(expenseName);
						break;								
					}
				}
				break;
			}

			}
		}


		for(int b = 0; b<TotalApplicableTravelExpenses.size();b++) {
			try {
				SettlementApplication_User_Data.getRow(ExpenseFillingRow+b).createCell(1).setCellValue(TotalApplicableTravelExpenses.get(b));				
			} catch (Exception e) {
				SettlementApplication_User_Data.createRow(ExpenseFillingRow+b);
				SettlementApplication_User_Data.getRow(ExpenseFillingRow+b).createCell(1).setCellValue(TotalApplicableTravelExpenses.get(b));

			}
			ex.TravelSettlementFileWrite();
		}
		System.out.println("Done");


	}

	public static void Delete_Exsting_Master_Data(int FromRow,String AdminFileSheetName) throws Exception {
		Sheet sheetName = ex.TravelAdminGetSheet(AdminFileSheetName);
		
		int totalrecords=sheetName.getLastRowNum();
		for(int i=FromRow;i<=totalrecords;i++) {
			Row rowToDelete = sheetName.getRow(i);
			if(!(rowToDelete==null)) {
				sheetName.removeRow(rowToDelete);
			}
		}
		ex.TravelAdminFileWrite();
	}

	
	

}
