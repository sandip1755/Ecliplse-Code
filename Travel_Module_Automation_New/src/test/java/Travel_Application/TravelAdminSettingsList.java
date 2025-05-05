package Travel_Application;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TravelAdminSettingsList {
	static String ConfigFile = "C:\\Users\\Heli\\Desktop\\Selenium ScreenShots\\excel fies\\Travel\\Travel_Admin_Settings.xlsx";

	static boolean EnableProject;
	static boolean PurposeColumnMandatory;
	static boolean LeaveSelectionOnDuty;
	static boolean ApprovalAmountshouldnotbegreaterthanClaimAmount;
	static boolean TravelClaimSubmitLimitdays;
	static boolean EnableCheckoutDateOptioninTravelApplication;
	static boolean EnableInstructByEmployeeColumninTravelApplication;
	static boolean EnableInternationalTravel;
	static boolean EnableTravelTypeinTravelModuleTravelExpense;
	static boolean HideShowSONoTextBoxPrefix;
	static boolean HideShowReasonList;
	static boolean EnableAdvanceinTravel;
	static boolean EnableTravelTrackinginTravelModule;
	static boolean AddOtherEmployeesInTravelSettlement;


	@BeforeClass
	@Test
	public static void GetTravelAdminSettings() throws Exception {



		File conf = new File(ConfigFile);
		FileInputStream confInputStream = new FileInputStream(conf);
		Workbook confWorkBook = WorkbookFactory.create(confInputStream);
		Sheet ud = confWorkBook.getSheet("Admin_Settings_Data");

		int settingCell = 1;
		int afterCell = 3;

		// Getting the Admin settings change details
		int afterEnableProject = (int) ud.getRow(7).getCell(afterCell).getNumericCellValue();
		int afterPurposeColumnMandatory = (int) ud.getRow(8).getCell(afterCell).getNumericCellValue();
		int afterLeaveSelectionOnDuty = (int) ud.getRow(9).getCell(afterCell).getNumericCellValue();
		int afterApprovalAmountshouldnotbegreaterthanClaimAmount = (int) ud.getRow(10).getCell(afterCell)
				.getNumericCellValue();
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

		if (settingEnableProject.equalsIgnoreCase("yes")) {
			if ((afterEnableProject == 1)) {
				EnableProject = true;
			} else {
				EnableProject = false;
			}
		}

		if (settingPurposeColumnMandatory.equalsIgnoreCase("yes")) {
			if ((afterPurposeColumnMandatory == 1)) {
				PurposeColumnMandatory = true;
			} else {
				PurposeColumnMandatory = false;
			}
		}

		if (settingLeaveSelectionOnDuty.equalsIgnoreCase("yes")) {
			if ((afterLeaveSelectionOnDuty == 1)) {
				LeaveSelectionOnDuty = true;
			} else {
				LeaveSelectionOnDuty = false;
			}
		}

		if (settingApprovalAmountshouldnotbegreaterthanClaimAmount.equalsIgnoreCase("yes")) {
			if ((afterApprovalAmountshouldnotbegreaterthanClaimAmount == 1)) {
				ApprovalAmountshouldnotbegreaterthanClaimAmount = true;
			} else {
				ApprovalAmountshouldnotbegreaterthanClaimAmount = false;
			}
		}

		if (settingEnableCheckoutDateOptioninTravelApplication.equalsIgnoreCase("yes")) {
			if ((afterEnableCheckoutDateOptioninTravelApplication == 1)) {
				EnableCheckoutDateOptioninTravelApplication = true;
			} else {
				EnableCheckoutDateOptioninTravelApplication = false;
			}
		}

		if (settingEnableInstructByEmployeeColumninTravelApplication.equalsIgnoreCase("yes")) {
			if ((afterEnableInstructByEmployeeColumninTravelApplication == 1)) {
				EnableInstructByEmployeeColumninTravelApplication = true;
			} else {
				EnableInstructByEmployeeColumninTravelApplication = false;
			}
		}

		if (settingEnableInternationalTravel.equalsIgnoreCase("yes")) {
			if ((afterEnableInternationalTravel == 1)) {
				EnableInternationalTravel = true;
			} else {
				EnableInternationalTravel = false;
			}
		}

		if (settingEnableTravelTypeinTravelModuleTravelExpense.equalsIgnoreCase("yes")) {
			if ((afterEnableTravelTypeinTravelModuleTravelExpense == 1)) {
				EnableTravelTypeinTravelModuleTravelExpense = true;
			} else {
				EnableTravelTypeinTravelModuleTravelExpense = false;
			}
		}

		if (settingHideShowSONoTextBoxPrefix.equalsIgnoreCase("yes")) {
			if ((afterHideShowSONoTextBoxPrefix == 1)) {
				HideShowSONoTextBoxPrefix = true;
			} else {
				HideShowSONoTextBoxPrefix = false;
			}
		}

		if (settingHideShowReasonList.equalsIgnoreCase("yes")) {
			if ((afterHideShowReasonList == 1)) {
				HideShowReasonList = true;
			} else {
				HideShowReasonList = false;
			}
		}

		if (settingEnableAdvanceinTravel.equalsIgnoreCase("yes")) {
			if ((afterEnableAdvanceinTravel == 1)) {
				EnableAdvanceinTravel = true;
			} else {
				EnableAdvanceinTravel = false;
			}
		}

		if (settingEnableTravelTrackinginTravelModule.equalsIgnoreCase("yes")) {
			if ((afterEnableTravelTrackinginTravelModule == 1)) {

				EnableTravelTrackinginTravelModule = true;
			} else {
				EnableTravelTrackinginTravelModule = false;
			}
		}

		if (settingAddOtherEmployeesInTravelSettlement.equalsIgnoreCase("yes")) {
			if ((afterAddOtherEmployeesInTravelSettlement == 1)) {

				AddOtherEmployeesInTravelSettlement = true;
			} else {
				AddOtherEmployeesInTravelSettlement = false;
			}
		}

		System.out.println("EnableProject :"+EnableProject);
		System.out.println("PurposeColumnMandatory :"+PurposeColumnMandatory);
		System.out.println("LeaveSelectionOnDuty :"+LeaveSelectionOnDuty);
		System.out.println("ApprovalAmountshouldnotbegreaterthanClaimAmount :"+ApprovalAmountshouldnotbegreaterthanClaimAmount);
		System.out.println("TravelClaimSubmitLimitdays :"+TravelClaimSubmitLimitdays);
		System.out.println("EnableCheckoutDateOptioninTravelApplication :"+EnableCheckoutDateOptioninTravelApplication);
		System.out.println("EnableInstructByEmployeeColumninTravelApplication :"+EnableInstructByEmployeeColumninTravelApplication);
		System.out.println("EnableInternationalTravel :"+EnableInternationalTravel);
		System.out.println("EnableTravelTypeinTravelModuleTravelExpense :"+EnableTravelTypeinTravelModuleTravelExpense);
		System.out.println("HideShowSONoTextBoxPrefix :"+HideShowSONoTextBoxPrefix);
		System.out.println("HideShowReasonList :"+HideShowReasonList);
		System.out.println("EnableAdvanceinTravel :"+EnableAdvanceinTravel);
		System.out.println("EnableTravelTrackinginTravelModule :"+EnableTravelTrackinginTravelModule);
		System.out.println("AddOtherEmployeesInTravelSettlement :"+AddOtherEmployeesInTravelSettlement);


	}

}
