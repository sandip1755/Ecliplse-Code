package Old_Claim_Methods;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.Sheet;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseSetup.DriverSetup;
import CommonClasses.ClaimExcelFIleHandler;

public class ESS_Claim_Application_Creation {
	static WebDriver driver = DriverSetup.driver;
	static Map<String, Boolean> Admin_Settings_Key_Values = new HashMap<>();
	static List<String> Existing_pending_Applications = new ArrayList<>();
	static List<String> Effect_In_Salary_Claims_List= new ArrayList<>();
	static List<String> Effect_In_No_Salary_Claims_List= new ArrayList<>();
	static List<String> Claims_In_Created_Application= new ArrayList<>();
	static String ClaimApplicationAttachmentFile= System.getProperty("user.dir")+("\\Claim_Files\\Claim_Issues_Pictures\\Testing Upload Files\\Test Upload File.PNG");
	@Test(priority = 1)
	public static void ESS_Applicant_Login() throws Exception {
		DriverSetup ds = new DriverSetup();

		//Claim_Master_Configuration.Claim_Admin_Login();
		//		Claim_Master_Configuration.Claim_Applicant_User_Details();
		//Claim_Master_Configuration.Claim_Admin_Settings_Collection();
		//		//Claim_Master_Configuration.Claim_Schemes_Assign_To_User();
		//	ds.AdminLogOut();




		ClaimExcelFIleHandler ex= new ClaimExcelFIleHandler();
		ex.ClaimApplicationFileOpen();
		Sheet ud = ex.ClaimApplicationGetSheet("Application_User_Details");
		ds.ImpWait(4);

		String URL = ud.getRow(0).getCell(1).getStringCellValue();
		String Applicant_LoginID = ud.getRow(1).getCell(1).getStringCellValue();

		driver.get(URL);

		driver.findElement(By.id("txtusename")).sendKeys(Applicant_LoginID);
		driver.findElement(By.id("txtpassword")).sendKeys("ultimatixh4m5#");
		driver.findElement(By.id("btnlogin")).click();
	}

	@Test(dependsOnMethods = "ESS_Applicant_Login",priority = 1)
	public static void ESS_Claim_Application_Option_Selection() throws Exception {
		DriverSetup ds = new DriverSetup();
		ClaimExcelFIleHandler ex= new ClaimExcelFIleHandler();
		ex.ClaimApplicationFileOpen();
		Sheet Claim_Application_Creation = ex.ClaimApplicationGetSheet("Claim_Application_Creation");

		String Claim_Application_Type= Claim_Application_Creation.getRow(0).getCell(1).getStringCellValue();

		try {
			ds.idClick("ctl00_lbtnEss");
			ds.ImpWait(4);
		} catch (Exception e) {		}

		ds.ImpWait(4);
		ds.xClick("//a[@role='button']");
		ds.xClick("//span[normalize-space()='Claim']");
		ds.xClick("//span[normalize-space()='Claims']");


		if(Claim_Application_Type.equalsIgnoreCase("Old")) {
			ds.xClick("//span[normalize-space()='Claim Application']");
		}else if(Claim_Application_Type.equalsIgnoreCase("New")) {
			ds.xClick("//span[normalize-space()='New Claim Application']");
		}

	}

	@Test(dependsOnMethods = "ESS_Claim_Application_Option_Selection")
	public static void ESS_Getting_Admin_Settings_Statuses() throws Exception {

		ClaimExcelFIleHandler ex= new ClaimExcelFIleHandler();

		ex.ClaimAdminFileOpen();
		Sheet Claim_Admin_Settings=ex.ClaimAdminGetSheet("Claim_Admin_Settings");

		int Setting_Available_Cell = 2;
		int User_Input_Cell=4;

		// Getting the Admin settings user changes details
		int afterHideCurrencyInClaimApplication = (int) Claim_Admin_Settings.getRow(1).getCell(User_Input_Cell).getNumericCellValue();
		int afterEnableMonthEndDateSelectionInClaim = (int) Claim_Admin_Settings.getRow(2).getCell(User_Input_Cell).getNumericCellValue();
		int afterEnableCItywiseClaimApplicationSelectionInClaim = (int) Claim_Admin_Settings.getRow(3).getCell(User_Input_Cell).getNumericCellValue();
		int afterSingleClaimTypeAllowInSingleClaimApplication = (int) Claim_Admin_Settings.getRow(4).getCell(User_Input_Cell)
				.getNumericCellValue();

		// Getting the Admin settings Availability
		String settingHideCurrencyInClaimApplication = Claim_Admin_Settings.getRow(1).getCell(Setting_Available_Cell).getStringCellValue();
		String settingEnableMonthEndDateSelectionInClaim = Claim_Admin_Settings.getRow(2).getCell(Setting_Available_Cell).getStringCellValue();
		String settingEnableCItywiseClaimApplicationSelectionInClaim = Claim_Admin_Settings.getRow(3).getCell(Setting_Available_Cell).getStringCellValue();
		String settingSingleClaimTypeAllowInSingleClaimApplication = Claim_Admin_Settings.getRow(4).getCell(Setting_Available_Cell)
				.getStringCellValue();


		// Change the Hide Currency in Claim Application Settings if Both values are not same and Settings should be Available
		if (settingHideCurrencyInClaimApplication.equalsIgnoreCase("yes")) {
			if ((afterHideCurrencyInClaimApplication == 1)) {
				Admin_Settings_Key_Values.put("Hide_Currency_in_Claim_Application", true);
			}else {
				Admin_Settings_Key_Values.put("Hide_Currency_in_Claim_Application", false);
			}
		}


		// Change the Enable Month End Date Selection in Claim Settings if Both values are not same and Settings should be Available
		if (settingEnableMonthEndDateSelectionInClaim.equalsIgnoreCase("yes")) {
			if ((afterEnableMonthEndDateSelectionInClaim == 1)) {
				Admin_Settings_Key_Values.put("Enable_Month_End_Date_Selection", true);
			}else {
				Admin_Settings_Key_Values.put("Enable_Month_End_Date_Selection", false);
			}
		}


		// Change the Enable CItywise Claim Application Selection in Claim if Both values are not same and Settings should be Available
		if (settingEnableCItywiseClaimApplicationSelectionInClaim.equalsIgnoreCase("yes")) {
			if ((afterEnableCItywiseClaimApplicationSelectionInClaim == 1)) {
				Admin_Settings_Key_Values.put("Enable_CItywise_Claim_Application", true);
			}else {
				Admin_Settings_Key_Values.put("Enable_CItywise_Claim_Application", false);
			}
		}


		// Change the Single Claim Type allow in single Claim Application Settings if Both values are not same and Settings should be Available
		if (settingSingleClaimTypeAllowInSingleClaimApplication.equalsIgnoreCase("yes")) {
			if ((afterSingleClaimTypeAllowInSingleClaimApplication == 1)) {
				Admin_Settings_Key_Values.put("Single_Claim_Type_allow_in_single_Claim_Application", true);
			}else {
				Admin_Settings_Key_Values.put("Single_Claim_Type_allow_in_single_Claim_Application", false);
			}
		}

		System.out.println("Claim Admin Settings Statuses: "+Admin_Settings_Key_Values);

	}


	@Test(dependsOnMethods = "ESS_Getting_Admin_Settings_Statuses",priority = 2)
	public static void ESS_Existing_Applications_Storing() throws Exception {
		DriverSetup ds = new DriverSetup();

		int total_Application_In_Table = driver.findElements(By.xpath("//table[@id='tblrp1']/tbody/tr")).size();
		for(int i=1;i<=total_Application_In_Table;i++) {
			String Application_ID= ds.XpGetText("//table[@id='tblrp1']/tbody/tr["+i+"]/td[2]");
			Existing_pending_Applications.add(Application_ID);
		}
		ClaimExcelFIleHandler ex= new ClaimExcelFIleHandler();
		ex.ClaimApplicationFileOpen();
		Sheet Application_User_Details= ex.ClaimApplicationGetSheet("Application_User_Details");

		Application_User_Details.getRow(9).createCell(1).setCellValue(Existing_pending_Applications.toString());
		ex.ClaimApplicationFileWrite();
	}


	@Test(dependsOnMethods = "ESS_Existing_Applications_Storing",priority =1 )
	public static void ESS_User_Data_Validation() throws Exception {
		DriverSetup ds = new DriverSetup();
		ClaimExcelFIleHandler ex= new ClaimExcelFIleHandler();
		ex.ClaimApplicationFileOpen();
		Sheet Application_User_Details = ex.ClaimApplicationGetSheet("Application_User_Details");
		ds.ImpWait(4);


		ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");


		///////// User data in the Application side /////////////
		boolean Application_Date_Status= ds.idEnabled("ctl00_ContentPlaceHolder2_calFromDate");
		String Application_Date= ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_calFromDate","value");
		String Emp_Name= ds.idGetText("ctl00_ContentPlaceHolder2_lblemp");
		String Designation= ds.idGetText("ctl00_ContentPlaceHolder2_lblDesignation");
		String Department= ds.idGetText("ctl00_ContentPlaceHolder2_lblDept");
		String DOJ= ds.idGetText("ctl00_ContentPlaceHolder2_lblDOJ");
		String Grade= ds.idGetText("ctl00_ContentPlaceHolder2_lblGrade");
		String MobileNo=ds.idGetText("ctl00_ContentPlaceHolder2_lblMobileNo");

		Application_User_Details.getRow(12).createCell(1).setCellValue(Application_Date);

		///////// User data in the Excel File side /////////////
		String Ex_Emp_Name= Application_User_Details.getRow(4).getCell(0).getStringCellValue();
		String Ex_Designation= Application_User_Details.getRow(4).getCell(6).getStringCellValue();
		String Ex_Department= Application_User_Details.getRow(4).getCell(10).getStringCellValue();
		String Ex_MobileNo= Application_User_Details.getRow(4).getCell(17).getStringCellValue();


		java.util.Date ex_DOJ;
		try {
			ex_DOJ=Application_User_Details.getRow(4).getCell(4).getDateCellValue();
		} catch (Exception e) {
			ex_DOJ=ds.StringToDate(Application_User_Details.getRow(4).getCell(4).getStringCellValue());
		}
		String Ex_DOJ=ds.DateToString(ex_DOJ);
		String Ex_Grade= Application_User_Details.getRow(4).getCell(2).getStringCellValue();

		boolean pic=false;

		if(Application_Date_Status) {
			ds.makeRed("id", "ctl00_ContentPlaceHolder2_calFromDate");
			ds.TakeScreenshotOnImage("Claim Application Date was Enabled, it should be in disable state ");
		}else {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder2_calFromDate");
		}

		if(!(Emp_Name.replace(" ","")).contains(Ex_Emp_Name.replace(" ",""))) {
			ds.makeRed("id", "ctl00_ContentPlaceHolder2_lblemp");
			System.out.println("Expected :"+Ex_Emp_Name);
			System.out.println("Actual :"+Emp_Name);
			pic=true;
		}else {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder2_lblemp");
		}

		if(!Ex_Designation.equalsIgnoreCase(Designation)) {
			ds.makeRed("id", "ctl00_ContentPlaceHolder2_lblDesignation");
			System.out.println("Expected :"+Ex_Designation);
			System.out.println("Actual :"+Designation);
			pic=true;
		}else {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder2_lblDesignation");
		}


		if(!Ex_Department.equalsIgnoreCase(Department)) {
			ds.makeRed("id", "ctl00_ContentPlaceHolder2_lblDept");
			System.out.println("Expected :"+Ex_Department);
			System.out.println("Actual :"+Department);
			pic=true;
		}else {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder2_lblDept");
		}

		if(!Ex_DOJ.equalsIgnoreCase(DOJ)) {
			ds.makeRed("id", "ctl00_ContentPlaceHolder2_lblDOJ");
			System.out.println("Expected :"+Ex_DOJ);
			System.out.println("Actual :"+DOJ);
			pic=true;
		}else {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder2_lblDOJ");
		}

		if(!Ex_Grade.equalsIgnoreCase(Grade)) {
			ds.makeRed("id", "ctl00_ContentPlaceHolder2_lblGrade");
			System.out.println("Expected :"+Ex_Grade);
			System.out.println("Actual :"+Grade);
			pic=true;
		}else {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder2_lblGrade");
		}

		if(!Ex_MobileNo.equalsIgnoreCase(MobileNo)) {
			ds.makeRed("id", "ctl00_ContentPlaceHolder2_lblMobileNo");
			System.out.println("Expected :"+Ex_MobileNo);
			System.out.println("Actual :"+MobileNo);
			pic=true;
		}else {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder2_lblMobileNo");
		}

		if(pic) {
			ds.TakeScreenshotOnImage("Claim Application User Details Not Matching");
		}


	}


	@Test(dependsOnMethods = "ESS_Existing_Applications_Storing",priority =2 )
	public static void ESS_Claim_Application_Creating() throws Exception {
		DriverSetup ds = new DriverSetup();
		ClaimExcelFIleHandler ex= new ClaimExcelFIleHandler();
		ex.ClaimApplicationFileOpen();
		Sheet Claim_Application_Creation = ex.ClaimApplicationGetSheet("Claim_Application_Creation");
		Sheet Application_User_Details = ex.ClaimApplicationGetSheet("Application_User_Details");
		ex.ClaimAdminFileOpen();
		Sheet Claim_Master = ex.ClaimAdminGetSheet("Claim Master Records Creation");



		boolean Hide_Currency_in_Claim_Application_Setting = Admin_Settings_Key_Values.get("Hide_Currency_in_Claim_Application");
		boolean Enable_Month_End_Date_Selection_Setting = Admin_Settings_Key_Values.get("Enable_Month_End_Date_Selection");
		//boolean Enable_CItywise_Claim_Application_Setting = Admin_Settings_Key_Values.get("Enable_CItywise_Claim_Application");
		boolean Single_Claim_Type_allow_in_single_Claim_Application_Setting = Admin_Settings_Key_Values.get("Single_Claim_Type_allow_in_single_Claim_Application");

		try {
			ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");
		} catch (Exception e) {		}

		ds.ImpWait(10);

		////////////Validating the Single_Claim_Type_allow_in_single_Claim_Application_Setting In Claim application table
		boolean button= ds.idDisplayed("ctl00_ContentPlaceHolder2_grv_ClaimDetail_ctl03_updatepanelattachment");
		if(!Single_Claim_Type_allow_in_single_Claim_Application_Setting || button) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder2_grv_ClaimDetail_ctl03_img_one");
			System.out.println("Single Claim Application Not Enabled");
		}


		/////////////////////////// Creating Claim Application //////////////////////////

		int Total_Claim_Applications = (int)Claim_Application_Creation.getRow(2).getCell(1).getNumericCellValue();

		int Claim_Name_Cell=0;
		int Date_Cell=1;
		int Amount_Cell=2;
		int Currency_Cell=3;
		int Exchange_Amount_Cell=4;
		int Total_Amount_Cell=5;
		int Remarks_Cell=6;
		int KM_Cell=7;


		////////////////// User Details ////////////////

		String userDesignation=Application_User_Details.getRow(4).getCell(6).getStringCellValue();
		String userGender=Application_User_Details.getRow(4).getCell(14).getStringCellValue();
		String userBranch=Application_User_Details.getRow(4).getCell(1).getStringCellValue();
		int userBasic_Salary=0;
		try {
			userBasic_Salary=(int)Application_User_Details.getRow(4).getCell(8).getNumericCellValue();
		} catch (Exception e) {
			userBasic_Salary=Integer.valueOf(Application_User_Details.getRow(4).getCell(8).getStringCellValue());
		}

		int userGross_Salary=0;
		try {
			userGross_Salary=(int)Application_User_Details.getRow(4).getCell(9).getNumericCellValue();
		} catch (Exception e) {
			userGross_Salary=Integer.valueOf(Application_User_Details.getRow(4).getCell(9).getStringCellValue());
		}

		java.util.Date userDOB;
		try {
			userDOB=Application_User_Details.getRow(4).getCell(16).getDateCellValue();
		} catch (Exception e) {
			userDOB=ds.StringToDate(Application_User_Details.getRow(4).getCell(16).getStringCellValue());
		}

		java.util.Date userDOJ;
		try {
			userDOJ=Application_User_Details.getRow(4).getCell(4).getDateCellValue();
		} catch (Exception e) {
			userDOJ=ds.StringToDate(Application_User_Details.getRow(4).getCell(4).getStringCellValue());
		}


		java.util.Date todayDAte;
		try {
			todayDAte=Application_User_Details.getRow(2).getCell(1).getDateCellValue();
		} catch (Exception e) {
			todayDAte=ds.StringToDate(Application_User_Details.getRow(2).getCell(1).getStringCellValue());
		}

		String userGrade=Application_User_Details.getRow(4).getCell(2).getStringCellValue();

		@SuppressWarnings("deprecation")
		int age=todayDAte.getYear()-userDOB.getYear();

		String Expected_Terms_and_conditions="";
		boolean Allow_Claim_beyond_Maximum_Limit_with_Alert=false;
		double Maximum_Claim_Limit=0;
		String Application_Claim_Name="";
		double Maximum_KM_Limit=0;
		double Minimum_KM_Limit=0;







		for(int i=1; i<=Total_Claim_Applications;i++) {


			// restricting if Single Claim Application is Enabled to single creation only
			if(Single_Claim_Type_allow_in_single_Claim_Application_Setting) {
				Total_Claim_Applications=1;
			}

			// Getting the Application Filling Data
			Application_Claim_Name=Claim_Application_Creation.getRow(i+3).getCell(Claim_Name_Cell).getStringCellValue().trim();
			java.util.Date Date_=Claim_Application_Creation.getRow(i+3).getCell(Date_Cell).getDateCellValue();
			String Application_Date=ds.DateToString(Date_);
			String Application_Amount=String.valueOf( Claim_Application_Creation.getRow(i+3).getCell(Amount_Cell).getNumericCellValue());
			String Application_Currency="";
			String Application_ExchangeAmount="";
			String Application_TotalAmount="";
			String Application_Remarks= Claim_Application_Creation.getRow(i+3).getCell(Remarks_Cell).getStringCellValue();


			int row=0;

			// Getting The Claim Master Configuration Data By Matching the Claim Name
			int Total_Claims_in_Claim_Master_Excel= Claim_Master.getPhysicalNumberOfRows();

			for(int find=1; find<Total_Claims_in_Claim_Master_Excel;find++) {
				String Claim_Name_In_Sheet	=Claim_Master.getRow(find).getCell(0).getStringCellValue();
				Claim_Name_In_Sheet=Claim_Name_In_Sheet.trim();
				if(Claim_Name_In_Sheet.length() > 50) {
					Claim_Name_In_Sheet = Claim_Name_In_Sheet.substring(0, 50);
				}

				if(Application_Claim_Name.equalsIgnoreCase(Claim_Name_In_Sheet)) {
					row=find;
					break;
				}
			}

			//	String Main_type	=Claim_Master.getRow(row).getCell(1).getStringCellValue();
			String Claim_Type=Claim_Master.getRow(row).getCell(2).getStringCellValue();
			//String Limit_Type	=Claim_Master.getRow(row).getCell(3).getStringCellValue();
			String Limit_Based_On_	=Claim_Master.getRow(row).getCell(4).getStringCellValue();
			//String Unit	=Claim_Master.getRow(row).getCell(5).getStringCellValue();
			int Claim_Max_Limit	=0;
			try {
				Claim_Max_Limit	=(int)Claim_Master.getRow(row).getCell(6).getNumericCellValue();
			} catch (Exception e) {
				Claim_Max_Limit	=Integer.valueOf(Claim_Master.getRow(row).getCell(6).getStringCellValue());
			}

			int After_Joining_Days	=(int)Claim_Master.getRow(row).getCell(7).getNumericCellValue();
			boolean For_Gender_	=Claim_Master.getRow(row).getCell(8).getBooleanCellValue();
			String	EligibleGender	="";
			if(For_Gender_) {
				EligibleGender=	Claim_Master.getRow(row).getCell(9).getStringCellValue();
			}

			boolean Effect_In_Salary	=Claim_Master.getRow(row).getCell(10).getBooleanCellValue();
			//String Year_Type	=Claim_Master.getRow(row).getCell(11).getStringCellValue();
			Allow_Claim_beyond_Maximum_Limit_with_Alert=Claim_Master.getRow(row).getCell(12).getBooleanCellValue();
			//String Beyond_Maxlimit_Deduct_From_Salary=Claim_Master.getRow(row).getCell(13).getStringCellValue();
			boolean Attachment_Mandatory=Claim_Master.getRow(row).getCell(14).getBooleanCellValue();
			boolean Limit_Not_Visible	=Claim_Master.getRow(row).getCell(15).getBooleanCellValue();
			boolean Auto_Fill_Claim_Amount	=Claim_Master.getRow(row).getCell(16).getBooleanCellValue();

			Expected_Terms_and_conditions	=Claim_Master.getRow(row).getCell(18).getStringCellValue();


			LocalDate DojDate = LocalDate.of(ds.getYear(userDOJ), ds.getMonth(userDOJ), ds.getDay(userDOJ));
			LocalDate TodayDate = LocalDate.of(ds.getYear(todayDAte), ds.getMonth(todayDAte), ds.getDay(todayDAte));

			// Calculate the number of days between the two dates
			int JoiningDaysAsOfNow = (int) ChronoUnit.DAYS.between(DojDate, TodayDate);

			// Getting the Claim Maximum Limit based on the Selected Claim
			int EligibleAfterjoiningDays=0;
			Maximum_KM_Limit=0;
			Minimum_KM_Limit=0;
			double RatePerKilometer=0;
			Maximum_Claim_Limit=0;
			List<Integer>CityWiseMaxAmounts= new ArrayList<>();

			if(Effect_In_Salary) {
				Effect_In_Salary_Claims_List.add(Application_Claim_Name);
			}else{
				Effect_In_No_Salary_Claims_List.add(Application_Claim_Name);
			}


			switch (Limit_Based_On_) {


			case("Fix Limit"):{
				Maximum_Claim_Limit=Claim_Max_Limit;
				EligibleAfterjoiningDays=After_Joining_Days;
				break;
			}
			case("Basic Salary Wise"): {
				Maximum_Claim_Limit=userBasic_Salary;
				EligibleAfterjoiningDays=After_Joining_Days;
				break;
			}
			case("Gross Salary Wise"): {
				Maximum_Claim_Limit= userGross_Salary;
				EligibleAfterjoiningDays=After_Joining_Days;
				break;
			}
			case("Designation Wise"):{
				Sheet Claim_Master_Limit_Sheet = ex.ClaimAdminGetSheet("Designation Wise");

				String ClaimName="";
				String Designation="";

				int TotalRowsInSheet=Claim_Master_Limit_Sheet.getLastRowNum()-1;

				for(int roww=1;roww<=TotalRowsInSheet;roww++) {
					ClaimName=Claim_Master_Limit_Sheet.getRow(roww).getCell(0).getStringCellValue();
					if(ClaimName.contains(Application_Claim_Name)) {
						Designation =Claim_Master_Limit_Sheet.getRow(roww).getCell(1).getStringCellValue();
						if(Designation.equalsIgnoreCase(userDesignation)) {
							EligibleAfterjoiningDays=(int)Claim_Master_Limit_Sheet.getRow(roww).getCell(2).getNumericCellValue();
							Maximum_KM_Limit=Claim_Master_Limit_Sheet.getRow(roww).getCell(3).getNumericCellValue();
							Minimum_KM_Limit=Claim_Master_Limit_Sheet.getRow(roww).getCell(4).getNumericCellValue();
							if(Claim_Type.equalsIgnoreCase("Fuel Claim")) {
								RatePerKilometer=Claim_Master_Limit_Sheet.getRow(roww).getCell(5).getNumericCellValue();
							}
							Maximum_Claim_Limit=(int)Claim_Master_Limit_Sheet.getRow(roww).getCell(6).getNumericCellValue();
							break;
						}
					}

				}

				break;
			}
			case("Grade Wise"):{
				Sheet Claim_Master_Limit_Sheet = ex.ClaimAdminGetSheet("Grade Wise");

				String ClaimName="";
				String Grade="";

				int TotalRowsInSheet=Claim_Master_Limit_Sheet.getLastRowNum()-1;

				for(int roww=1;roww<=TotalRowsInSheet;roww++) {
					ClaimName=Claim_Master_Limit_Sheet.getRow(roww).getCell(0).getStringCellValue();
					if(ClaimName.contains(Application_Claim_Name)) {
						Grade =Claim_Master_Limit_Sheet.getRow(roww).getCell(1).getStringCellValue();
						if(Grade.equalsIgnoreCase(userGrade)) {
							Maximum_KM_Limit=Claim_Master_Limit_Sheet.getRow(roww).getCell(2).getNumericCellValue();
							Minimum_KM_Limit=Claim_Master_Limit_Sheet.getRow(roww).getCell(3).getNumericCellValue();
							EligibleAfterjoiningDays=(int)Claim_Master_Limit_Sheet.getRow(roww).getCell(4).getNumericCellValue();
							if(Claim_Type.equalsIgnoreCase("Fuel Claim")) {
								RatePerKilometer=Claim_Master_Limit_Sheet.getRow(roww).getCell(5).getNumericCellValue();
							}
							Maximum_Claim_Limit=(int)Claim_Master_Limit_Sheet.getRow(roww).getCell(6).getNumericCellValue();
							break;
						}
					}

				}

				break;
			}
			case("Branch Wise"):{
				Sheet Claim_Master_Limit_Sheet = ex.ClaimAdminGetSheet("Branch Wise");
				String ClaimName="";
				String Branch="";

				int TotalRowsInSheet=Claim_Master_Limit_Sheet.getLastRowNum()-1;

				for(int roww=1;roww<=TotalRowsInSheet;roww++) {
					ClaimName=Claim_Master_Limit_Sheet.getRow(roww).getCell(0).getStringCellValue();
					if(ClaimName.contains(Application_Claim_Name)) {
						Branch =Claim_Master_Limit_Sheet.getRow(roww).getCell(1).getStringCellValue();
						if(Branch.equalsIgnoreCase(userBranch)) {
							Maximum_KM_Limit=Claim_Master_Limit_Sheet.getRow(roww).getCell(2).getNumericCellValue();
							Minimum_KM_Limit=Claim_Master_Limit_Sheet.getRow(roww).getCell(3).getNumericCellValue();
							EligibleAfterjoiningDays=(int)Claim_Master_Limit_Sheet.getRow(roww).getCell(4).getNumericCellValue();
							if(Claim_Type.equalsIgnoreCase("Fuel Claim")) {
								RatePerKilometer=Claim_Master_Limit_Sheet.getRow(roww).getCell(5).getNumericCellValue();
							}
							Maximum_Claim_Limit=(int)Claim_Master_Limit_Sheet.getRow(roww).getCell(6).getNumericCellValue();
							break;
						}
					}
				}

				break;
			}
			case("Age Wise"):{
				Sheet Claim_Master_Limit_Sheet = ex.ClaimAdminGetSheet("Age Wise");
				String ClaimName="";
				int TotalRowsInSheet=Claim_Master_Limit_Sheet.getLastRowNum()-1;
				EligibleAfterjoiningDays=After_Joining_Days;
				for(int roww=1;roww<=TotalRowsInSheet;roww++) {
					ClaimName=Claim_Master_Limit_Sheet.getRow(roww).getCell(0).getStringCellValue();
					if(ClaimName.contains(Application_Claim_Name)) {
						int minAge=(int)Claim_Master_Limit_Sheet.getRow(roww).getCell(1).getNumericCellValue();
						int maxAge=(int)Claim_Master_Limit_Sheet.getRow(roww).getCell(2).getNumericCellValue();
						if(age>=minAge && age <=maxAge) {
							Maximum_Claim_Limit=(int)Claim_Master_Limit_Sheet.getRow(roww).getCell(3).getNumericCellValue();
							break;
						}
					}
				}
				break;
			}
			case("Grade + Age Wise"):{
				Sheet Claim_Master_Limit_Sheet = ex.ClaimAdminGetSheet("Grade + Age Wise");
				String ClaimName="";
				String Grade="";
				int TotalRowsInSheet=Claim_Master_Limit_Sheet.getLastRowNum()-1;

				for(int roww=1;roww<=TotalRowsInSheet;roww++) {
					ClaimName=Claim_Master_Limit_Sheet.getRow(roww).getCell(0).getStringCellValue();
					if(ClaimName.contains(Application_Claim_Name)) {
						Grade=Claim_Master_Limit_Sheet.getRow(roww).getCell(1).getStringCellValue();
						EligibleAfterjoiningDays=After_Joining_Days;
						if(Grade.equalsIgnoreCase(userGrade)) {
							int minAge=(int)Claim_Master_Limit_Sheet.getRow(roww).getCell(2).getNumericCellValue();
							int maxAge=(int)Claim_Master_Limit_Sheet.getRow(roww).getCell(3).getNumericCellValue();
							if(age>=minAge && age <=maxAge) {
								Maximum_Claim_Limit=(int)Claim_Master_Limit_Sheet.getRow(roww).getCell(4).getNumericCellValue();

								break;
							}
						}

					}
				}

				break;
			}
			case("Grade + City Wise"):{
				Sheet Claim_Master_Limit_Sheet = ex.ClaimAdminGetSheet("Grade + City Wise");

				String ClaimName="";
				String Grade="";
				int TotalRowsInSheet=Claim_Master_Limit_Sheet.getLastRowNum()-1;

				for(int roww=1;roww<=TotalRowsInSheet;roww++) {
					ClaimName=Claim_Master_Limit_Sheet.getRow(roww).getCell(0).getStringCellValue();
					if(ClaimName.contains(Application_Claim_Name)) {
						Grade=Claim_Master_Limit_Sheet.getRow(roww).getCell(1).getStringCellValue();
						if(Grade.equalsIgnoreCase(userGrade)) {
							EligibleAfterjoiningDays=After_Joining_Days;
							try {
								for(int k=2;k<=12;k++) {
									int CityAmount=(int)Claim_Master_Limit_Sheet.getRow(roww).getCell(k).getNumericCellValue();
									CityWiseMaxAmounts.add(CityAmount);
								}
							} catch (Exception e) {
								break;
							}
						}
					}

				}


				break;
			}
			case("Desig + City Wise"): {
				Sheet Claim_Master_Limit_Sheet = ex.ClaimAdminGetSheet("Desig + City Wise");

				String ClaimName="";
				String Designation="";
				int TotalRowsInSheet=Claim_Master_Limit_Sheet.getLastRowNum()-1;

				for(int roww=1;roww<=TotalRowsInSheet;roww++) {
					ClaimName=Claim_Master_Limit_Sheet.getRow(roww).getCell(0).getStringCellValue();
					if(ClaimName.contains(Application_Claim_Name)) {
						EligibleAfterjoiningDays=After_Joining_Days;
						Designation=Claim_Master_Limit_Sheet.getRow(roww).getCell(1).getStringCellValue();
						if(Designation.equalsIgnoreCase(userDesignation)) {
							try {
								for(int k=2;k<=12;k++) {
									int CityAmount=(int)Claim_Master_Limit_Sheet.getRow(roww).getCell(k).getNumericCellValue();
									CityWiseMaxAmounts.add(CityAmount);
								}
							} catch (Exception e) {
								break;
							}
						}
					}

				}
				break;
			}

			}
			// Storing the Maximum_Claim_Limit
			Claim_Application_Creation.getRow(i+3).createCell(11).setCellValue(Maximum_Claim_Limit);

			Hide_Currency_in_Claim_Application_Setting = Admin_Settings_Key_Values.get("Hide_Currency_in_Claim_Application");
			Enable_Month_End_Date_Selection_Setting = Admin_Settings_Key_Values.get("Enable_Month_End_Date_Selection");
			//Enable_CItywise_Claim_Application_Setting = Admin_Settings_Key_Values.get("Enable_CItywise_Claim_Application");
			Single_Claim_Type_allow_in_single_Claim_Application_Setting = Admin_Settings_Key_Values.get("Single_Claim_Type_allow_in_single_Claim_Application");


			int activeRow=driver.findElements(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr")).size();



			ds.ImpWait(5);

			int ClaimTypeColumnNo=2;
			int DateColumnNo=0;
			int KilometerColumnNo=0;
			int AmountColumnNo=0;
			int CurrencyColumnNo=0;
			int ExchangeAmountColumnNo=0;
			int TotalAmountColumnNo=0;
			int AttachmentColumnNo=0;
			int RemarksColumnNo=0;
			int AddColumnNo=0;

			int Total_Table_Headers=ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr/th");

			for(int h=1;h<=Total_Table_Headers;h++) {

				String HeaderName=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr[1]/th["+h+"]");

				if(HeaderName.contains("Date")) {
					DateColumnNo=h;
				}
				if(HeaderName.contains("Claim Type")||HeaderName.contains("Expense Type")) {
					ClaimTypeColumnNo=h;
				}
				if(HeaderName.equalsIgnoreCase("KiloMeter")) {
					KilometerColumnNo=h;
				}
				if(HeaderName.equalsIgnoreCase("Amount")) {
					AmountColumnNo=h;
				}
				if(HeaderName.contains("Currency")) {
					CurrencyColumnNo = h;
				}
				if(HeaderName.contains("Exchange Amount")) {
					ExchangeAmountColumnNo = h;
				}
				if(HeaderName.contains("Total Amount")) {
					TotalAmountColumnNo = h;
				}

				if(HeaderName.contains("Attachment")) {
					AttachmentColumnNo = h;
				}
				if(HeaderName.contains("Remarks")) {
					RemarksColumnNo = h;
				}
				if(HeaderName.contains("Add")) {
					AddColumnNo = h;
				}

			}

			ds.xDropDownSelect("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+ClaimTypeColumnNo+"]/select", Application_Claim_Name);
			Thread.sleep(2000);

			switch (Claim_Type) {


			case("Other Claim"):{



				//				System.out.println("User Joining Days As of Now :"+JoiningDaysAsOfNow);
				//				System.out.println("User Eligibility To Apply The Claim "+Application_Claim_Name+" is :"+EligibleAfterjoiningDays);

				/////// Joining Days Validation

				if(JoiningDaysAsOfNow<=EligibleAfterjoiningDays) {
					String[] AlertMessageForJoiningDaysIssue=driver.switchTo().alert().getText().split(" ");
					driver.switchTo().alert().accept();
					int currentDays=0;
					for(String a:AlertMessageForJoiningDaysIssue) {
						try {
							currentDays=Integer.valueOf(a);
							break;
						} catch (Exception e) {		}
					}

					int userEligibleDaysAsOFNow=JoiningDaysAsOfNow-EligibleAfterjoiningDays;

					System.out.println("User Eligible days After :"+(userEligibleDaysAsOFNow+1)+" Days");
					System.out.println("Claim Refelcted More Days :"+currentDays);


					break;
				}


				/////////// Gender Claim validation
				if(For_Gender_) {
					if(!EligibleGender.equalsIgnoreCase(userGender)) {

						try {
							String alertMessage=driver.switchTo().alert().getText();
							if(alertMessage.contains(EligibleGender)) {
								ds.acceptAlert();
								System.out.println("Gender Validation is Working Fine For the Claims :"+Application_Claim_Name);
								break;
							}else {
								ds.acceptAlert();
								System.err.println("Gender Validation is Not Working For the Claims :"+Application_Claim_Name);
								break;
							}
						} catch (org.openqa.selenium.NoAlertPresentException e) {	}

						System.err.println("Gender Validation is Not Working For the Claims :"+Application_Claim_Name);
						ds.TakeScreenshotOnImage("Gender validatio is Failed in ESS side for "+Application_Claim_Name);
						break;
					}
				}


				/////////// Limit Not Visible validation

				if(!Limit_Not_Visible) {
					String LimitData=ds.idGetText("ctl00_ContentPlaceHolder2_lblmx_amount");
					if(LimitData.contains("Claim Max Amount")) {
						String a =ds.XpGetText("//span[@id='ctl00_ContentPlaceHolder2_lblmx_amount']/b[1]");

						int visibleLimitAmount=Integer.valueOf(a.replace(".00",""));
						if(visibleLimitAmount==Maximum_Claim_Limit) {
							ds.makeGreen("xpath", "//span[@id='ctl00_ContentPlaceHolder2_lblmx_amount']/b[1]");
						}else{
							ds.makeRed("xpath", "//span[@id='ctl00_ContentPlaceHolder2_lblmx_amount']/b[1]");
						}
					}
				}

				else if(Limit_Not_Visible) {
					String LimitData=ds.idGetText("ctl00_ContentPlaceHolder2_lblmx_amount");
					if(!LimitData.contains("Claim Max Amount")) {

						ds.makeGreen("xpath", "//span[@id='ctl00_ContentPlaceHolder2_lblmx_amount']");
					}else{
						ds.makeRed("xpath", "//span[@id='ctl00_ContentPlaceHolder2_lblmx_amount']");
					}

				}




				//////////////////////////// Validating the Enable_Month_End_Date_Selection_Setting In Claim application table
				if(!Enable_Month_End_Date_Selection_Setting) {
					String date = ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+DateColumnNo+"]/span[2]");

					if(date.contains("Date is invalid")) {
						ds.makeGreen("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+DateColumnNo+"]/span[2]");
					}else {
						ds.makeRed("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+DateColumnNo+"]/span[2]");
					}
					try {
						ds.xSelectDate("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+DateColumnNo+"]/input", Date_);
					} catch (Exception e) {
						ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+DateColumnNo+"]/input", Application_Date.replace("/", ""));
					}
				}else if(Enable_Month_End_Date_Selection_Setting) {
					String date = ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+DateColumnNo+"]/input[1]", "value");
					if(date.startsWith("28") ||date.startsWith("29")||date.startsWith("30")||date.startsWith("31")) {
						ds.makeGreen("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+DateColumnNo+"]/input");
					}else {
						ds.makeRed("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+DateColumnNo+"]/input");
						System.err.println("Date Auto Selection is Not working From Claim Row :"+(activeRow-1));
						ds.TakeScreenshotOnImage("Date is showing null for Claim Record "+Application_Claim_Name);
						ds.xSelectDate("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+DateColumnNo+"]/input", Date_);

					}
				}
				////////////////////////////////////// Validating Auto Fill Amount Setting /////////////////////

				if(Auto_Fill_Claim_Amount) {
					String showingAmount=ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AmountColumnNo+"]/input", "value");

					if(Double.valueOf(showingAmount)==Maximum_Claim_Limit) {
						ds.makeGreen("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AmountColumnNo+"]/input");
						Thread.sleep(1000);
						ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AmountColumnNo+"]/input", String.valueOf(Application_Amount));
						Thread.sleep(1000);
					}else {
						ds.makeRed("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AmountColumnNo+"]/input");
					}
				}else {
					ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AmountColumnNo+"]/input", String.valueOf(Application_Amount));
				}

				//////////////////////////// Validating the Hide_Currency_in_Claim_Application_Setting In Claim application table
				int total_table_Headers = driver.findElements(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr[1]/th")).size();

				System.out.println("Hide_Currency_in_Claim_Application_Setting is: "+Hide_Currency_in_Claim_Application_Setting);
				System.out.println("Single_Claim_Type_allow_in_single_Claim_Application_Setting is: "+Single_Claim_Type_allow_in_single_Claim_Application_Setting);
				System.out.println("total_table_Headers is:"+total_table_Headers);

				/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
				if(Hide_Currency_in_Claim_Application_Setting && Single_Claim_Type_allow_in_single_Claim_Application_Setting) {
					if(!(total_table_Headers==9)) {
						ds.makeRed("xpath", "//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr[1]/th");
					}else {

						// Actual Code
						ds.makeGreen("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+CurrencyColumnNo+"]/select");
						ds.makeGreen("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+ExchangeAmountColumnNo+"]/input");
						ds.makeGreen("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+TotalAmountColumnNo+"]/span");

						Application_Currency=Claim_Application_Creation.getRow(i+3).getCell(Currency_Cell).getStringCellValue();

						Application_ExchangeAmount="";
						try {
							Application_ExchangeAmount = String.valueOf( Claim_Application_Creation.getRow(i+3).getCell(Exchange_Amount_Cell).getNumericCellValue());
						} catch (Exception e) {
							Application_ExchangeAmount = Claim_Application_Creation.getRow(i+3).getCell(Exchange_Amount_Cell).getStringCellValue();
						}

						Application_TotalAmount="";
						try {
							Application_TotalAmount = String.valueOf( Claim_Application_Creation.getRow(i+3).getCell(Total_Amount_Cell).getNumericCellValue());
						} catch (Exception e) {
							Application_TotalAmount = Claim_Application_Creation.getRow(i+3).getCell(Total_Amount_Cell).getStringCellValue();
						}

						ds.xDropDownSelect("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+CurrencyColumnNo+"]/select", Application_Currency);
						String Actual_ExchangeAmount=ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+ExchangeAmountColumnNo+"]/input","value");
						Thread.sleep(2000);

						try {
							int Actual_ExchangeAmountAfterConversion=Integer.valueOf(Actual_ExchangeAmount);
							if(Actual_ExchangeAmountAfterConversion==Integer.valueOf(Application_ExchangeAmount)) {
								ds.makeGreen("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+ExchangeAmountColumnNo+"]/input");
							}else{
								ds.makeRed("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+ExchangeAmountColumnNo+"]/input");
								System.out.println("Expected Exchange Amount :"+Application_ExchangeAmount);
								System.out.println("Actual Exchange Amount :"+Actual_ExchangeAmount);
							}
						} catch (Exception e) {
							ds.makeRed("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+ExchangeAmountColumnNo+"]/input");
							String PicName="Exchage Amount Not Reflecting for the Claim "+ Application_Claim_Name;
							ds.TakeScreenshotOnImage(PicName);
							break;
						}


						String Actual_TotalAmount=ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td[7]/input[2]", "value");
						try {
							int Actual_TotalAmounttAfterConversion=Integer.valueOf(Actual_TotalAmount);
							if(Actual_TotalAmounttAfterConversion==Integer.valueOf(Application_TotalAmount)) {
								ds.makeGreen("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+TotalAmountColumnNo+"]/span");
							}else{
								ds.makeRed("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+TotalAmountColumnNo+"]/span");
								System.out.println("Expected Total Value :"+Application_TotalAmount);
								System.out.println("Actual Total Value :"+Actual_TotalAmount);
							}
						} catch (Exception e) {
							ds.makeRed("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+TotalAmountColumnNo+"]/span");
							String PicName="Total Amount Not Reflecting for the Claim "+ Application_Claim_Name;
							ds.TakeScreenshotOnImage(PicName);
							break;
						}

						ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+RemarksColumnNo+"]/textarea", Application_Remarks);

						// Clicks On Add Button And validating the Attachment Mandatory validation
						if(Attachment_Mandatory) {
							ds.idClick("ctl00_ContentPlaceHolder2_btn_add");
							Thread.sleep(2000);
							String AttachmentAlert=driver.switchTo().alert().getText();
							if(AttachmentAlert.contains("Attachment is Required.")) {
								ds.acceptAlert();
								ds.xSendFile("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AttachmentColumnNo+"]/input", ClaimApplicationAttachmentFile);	//ds.idClick("ctl00_ContentPlaceHolder2_btn_add");
								//ds.idClick("ctl00_ContentPlaceHolder2_chkAcceptTermsConditiondadd");
							}
						}
						//							else if(Attachment_Mandatory==false) {
						//							ds.idClick("ctl00_ContentPlaceHolder2_btn_add");
						//							Thread.sleep(2000);
						//							String Alert="";
						//							try {
						//								Alert=driver.switchTo().alert().getText();
						//								if(Alert.contains("Attachment")) {
						//									System.err.println("For Claim :"+Application_Claim_Name+" Attachment Validation is not wotking");
						//								}
						//							} catch (Exception e) {		}
						//
						//						}
					}
				}

				/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
				if(Hide_Currency_in_Claim_Application_Setting && !Single_Claim_Type_allow_in_single_Claim_Application_Setting) {
					if(!(total_table_Headers==11)) {
						ds.makeRed("xpath", "//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr[1]/th");
					}else {


						ds.makeGreen("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+CurrencyColumnNo+"]/select");
						ds.makeGreen("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/["+ExchangeAmountColumnNo+"]/input");
						ds.makeGreen("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/["+TotalAmountColumnNo+"]/span");

						Application_Currency=Claim_Application_Creation.getRow(i+3).getCell(Currency_Cell).getStringCellValue();


						Application_ExchangeAmount="";
						try {
							Application_ExchangeAmount = String.valueOf( Claim_Application_Creation.getRow(i+3).getCell(Exchange_Amount_Cell).getNumericCellValue());
						} catch (Exception e) {
							Application_ExchangeAmount = Claim_Application_Creation.getRow(i+3).getCell(Exchange_Amount_Cell).getStringCellValue();
						}


						Application_TotalAmount="";
						try {
							Application_TotalAmount = String.valueOf( Claim_Application_Creation.getRow(i+3).getCell(Total_Amount_Cell).getNumericCellValue());
						} catch (Exception e) {
							Application_TotalAmount = Claim_Application_Creation.getRow(i+3).getCell(Total_Amount_Cell).getStringCellValue();
						}

						ds.xDropDownSelect("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+CurrencyColumnNo+"]/select", Application_Currency);

						String Actual_ExchangeAmount=ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/["+ExchangeAmountColumnNo+"]/input","value");
						Thread.sleep(2000);


						try {
							int Actual_ExchangeAmountAfterConversion=Integer.valueOf(Actual_ExchangeAmount);
							if(Actual_ExchangeAmountAfterConversion==Integer.valueOf(Application_ExchangeAmount)) {
								ds.makeGreen("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/["+ExchangeAmountColumnNo+"]/input");
							}else{
								ds.makeRed("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/["+ExchangeAmountColumnNo+"]/input");
								System.out.println("Expected Exchange Amount :"+Application_ExchangeAmount);
								System.out.println("Actual Exchange Amount :"+Actual_ExchangeAmount);
							}
						} catch (Exception e) {
							ds.makeRed("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/["+ExchangeAmountColumnNo+"]/input");
							String PicName="Exchage Amount Not Reflecting for the Claim "+ Application_Claim_Name;
							ds.TakeScreenshotOnImage(PicName);
							break;
						}


						String Actual_TotalAmount=ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/["+TotalAmountColumnNo+"]/input[2]", "value");
						try {
							int Actual_TotalAmounttAfterConversion=Integer.valueOf(Actual_TotalAmount);
							if(Actual_TotalAmounttAfterConversion==Integer.valueOf(Application_TotalAmount)) {
								ds.makeGreen("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/["+TotalAmountColumnNo+"]/span");
							}else{
								ds.makeRed("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/["+TotalAmountColumnNo+"]/span");
								System.out.println("Expected Total Value :"+Application_TotalAmount);
								System.out.println("Actual Total Value :"+Actual_TotalAmount);
							}
						} catch (Exception e) {
							ds.makeRed("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/["+TotalAmountColumnNo+"]/span");
							String PicName="Total Amount Not Reflecting for the Claim "+ Application_Claim_Name;
							ds.TakeScreenshotOnImage(PicName);
							break;
						}



						ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+RemarksColumnNo+"]/textarea", Application_Remarks);
						String showingAmount=ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AmountColumnNo+"]/input[1]", "value");

						// Clicks On Add Button And validating the Attachment Mandatory validation
						if(Attachment_Mandatory) {
							ds.xClick("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AddColumnNo+"]/input");
							String AttachmentAlert=driver.switchTo().alert().getText();
							if(AttachmentAlert.contains("Attachment is Required")) {
								ds.acceptAlert();
								ds.xSendFile("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AttachmentColumnNo+"]/input",ClaimApplicationAttachmentFile );
								ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+RemarksColumnNo+"]/textarea", Application_Remarks);
								ds.xClick("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AddColumnNo+"]/input");
							}

						}else if(!Attachment_Mandatory) {
							ds.xClick("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AddColumnNo+"]/input");
							try {
								String Alert=driver.switchTo().alert().getText();
								if(Alert.contains("Attachment")) {
									System.err.println("For Claim :"+Application_Claim_Name+" Attachment Validation is not wotking");
								}

							} catch (Exception e) {		}

						}

						if(Allow_Claim_beyond_Maximum_Limit_with_Alert) {
							showingAmount=ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AmountColumnNo+"]/input[1]", "value");

							if(Double.valueOf(showingAmount)>Maximum_Claim_Limit) {
								String beyond_Limit_Message=driver.switchTo().alert().getText();
								ds.acceptAlert();
								if(beyond_Limit_Message.contains("Applying More Than Your")) {
									boolean addButtonVIsible=false;
									try {
										ds.xDisplayed("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AddColumnNo+"]/input");
										addButtonVIsible=true;
									} catch (Exception e) {
										addButtonVIsible=false;
									}


									if(addButtonVIsible) {
										ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AddColumnNo+"]/input"));
										ds.TakeScreenshotOnImage("Still showing the add button for Claim Beyond Limit Eligibile Claim "+Application_Claim_Name);
										ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AmountColumnNo+"]/input", String.valueOf(Maximum_Claim_Limit-10));
										ds.xSendFile("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AttachmentColumnNo+"]/input",ClaimApplicationAttachmentFile );
										ds.xClick("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AddColumnNo+"]/input");
									}
								}

							}
						}
						else if(!Allow_Claim_beyond_Maximum_Limit_with_Alert) {
							if(Double.valueOf(showingAmount)>Maximum_Claim_Limit) {
								//String beyond_Limit_Message=driver.switchTo().alert().getText();
								ds.acceptAlert();
								ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AmountColumnNo+"]/input", String.valueOf(Maximum_Claim_Limit-10));
								ds.xSendFile("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AttachmentColumnNo+"]/input",ClaimApplicationAttachmentFile );
								ds.xClick("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AddColumnNo+"]/input");
							}
						}
					}
				}


				/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
				if(!Hide_Currency_in_Claim_Application_Setting && Single_Claim_Type_allow_in_single_Claim_Application_Setting) {
					if(!(total_table_Headers==6)) {
						ds.makeRed("xpath", "//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr[1]/th");
					}else {

						// Actual Code
						ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+RemarksColumnNo+"]/textarea", Application_Remarks);

						// Clicks On Add Button And validating the Attachment Mandatory validation
						if(Attachment_Mandatory ) {
							ds.idClick("ctl00_ContentPlaceHolder2_btn_add");
							Thread.sleep(2000);
							String Alert=driver.switchTo().alert().getText();
							if(Alert.contains("Attachment is Required.")) {
								ds.acceptAlert();
								ds.xSendFile("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AttachmentColumnNo+"]/input", ClaimApplicationAttachmentFile);
								//ds.idClick("ctl00_ContentPlaceHolder2_btn_add");								ds.idClick("ctl00_ContentPlaceHolder2_chkAcceptTermsConditionddtn_add");
							}

						}else if(!Attachment_Mandatory) {
							ds.idClick("ctl00_ContentPlaceHolder2_btn_add");
							Thread.sleep(2000);
							String Alert="";
							try {
								Alert=driver.switchTo().alert().getText();
								if(Alert.contains("Attachment")) {
									System.err.println("For Claim :"+Application_Claim_Name+" Attachment Validation is not wotking");
								}
							}catch (Exception e) {		}

						}
					}
				}

				/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
				if(!Hide_Currency_in_Claim_Application_Setting && !Single_Claim_Type_allow_in_single_Claim_Application_Setting) {
					if(!(total_table_Headers==8)) {
						ds.makeRed("xpath", "//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr[1]/th");
					}else {

						//Actual Code
						Thread.sleep(1000);
						String showingAmount=ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AmountColumnNo+"]/input", "value");

						ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+RemarksColumnNo+"]/textarea", Application_Remarks);
						Thread.sleep(1000);
						// Clicks On Add Button And validating the Attachment Mandatory validation
						if(Attachment_Mandatory) {
							ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+RemarksColumnNo+"]	/textarea", Application_Remarks);

							ds.xClick("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AddColumnNo+"]/input");
							String Alert=driver.switchTo().alert().getText();
							if(Alert.contains("Attachment is Required")) {
								ds.acceptAlert();
								ds.xSendFile("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AttachmentColumnNo+"]/input",ClaimApplicationAttachmentFile );
								ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+RemarksColumnNo+"]	/textarea", Application_Remarks);
								ds.xClick("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AddColumnNo+"]/input");

							}
						}else if(!Attachment_Mandatory) {
							ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+RemarksColumnNo+"]	/textarea", Application_Remarks);

							ds.xClick("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AddColumnNo+"]/input");
							try {
								String Alert=driver.switchTo().alert().getText();
								//ds.acceptAlert();
								if(Alert.contains("Attachment")) {
									System.err.println("For Claim :"+Application_Claim_Name+" Attachment Validation is not wotking");
								}

							} catch (Exception e) {}

						}
						if(Allow_Claim_beyond_Maximum_Limit_with_Alert) {
							//String showingAmount=ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AmountColumnNo+"]/input", "value");

							if(Double.valueOf(showingAmount)>Maximum_Claim_Limit) {
								String beyond_Limit_Message=driver.switchTo().alert().getText();
								ds.acceptAlert();
								if(beyond_Limit_Message.contains("Applying More Than Your")) {
									boolean addButtonVIsible=false;

									try {
										ds.xDisplayed("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AddColumnNo+"]/input");
										addButtonVIsible=true;
									} catch (Exception e) {
										addButtonVIsible=false;
									}

									if(addButtonVIsible) {
										ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AddColumnNo+"]/input"));
										ds.TakeScreenshotOnImage("Still showing the add button for Claim Beyond Limit Eligibile Claim "+Application_Claim_Name);
										ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AmountColumnNo+"]/input", String.valueOf(Maximum_Claim_Limit-10));
										ds.xSendFile("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AttachmentColumnNo+"]/input",ClaimApplicationAttachmentFile );
										ds.xClick("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AddColumnNo+"]/input");
									}
								}

							}
						}
						else if(!Allow_Claim_beyond_Maximum_Limit_with_Alert) {
							if(Double.valueOf(showingAmount)>Maximum_Claim_Limit) {
								//String beyond_Limit_Message=driver.switchTo().alert().getText();
								ds.acceptAlert();
								ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AmountColumnNo+"]/input", String.valueOf(Maximum_Claim_Limit-10));
								ds.xSendFile("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AttachmentColumnNo+"]/input",ClaimApplicationAttachmentFile );
								ds.xClick("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AddColumnNo+"]/input");
							}
						}

					}
				}
				break;
			}


			////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
			////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
			////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
			case("Fuel Claim"):{
				// Fuel Claim AUtomation Code

				double Application_KM =Claim_Application_Creation.getRow(i+3).getCell(KM_Cell).getNumericCellValue();

				ds.xDropDownSelect("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+ClaimTypeColumnNo+"]/select", Application_Claim_Name);
				Thread.sleep(2000);
				//				System.out.println("User Joining Days As of Now :"+JoiningDaysAsOfNow);
				//				System.out.println("User Eligibility To Apply The Claim "+Application_Claim_Name+" is :"+EligibleAfterjoiningDays);

				/////// Joining Days Validation

				if(JoiningDaysAsOfNow<=EligibleAfterjoiningDays) {
					String[] AlertMessageForJoiningDaysIssue=driver.switchTo().alert().getText().split(" ");
					driver.switchTo().alert().accept();
					int currentDays=0;
					for(String a:AlertMessageForJoiningDaysIssue) {
						try {
							currentDays=Integer.valueOf(a);
							break;
						} catch (Exception e) {		}
					}

					int userEligibleDaysAsOFNow=JoiningDaysAsOfNow-EligibleAfterjoiningDays;

					System.out.println("User Eligible days After :"+(userEligibleDaysAsOFNow+1)+" Days");
					System.out.println("Claim Refelcted More Days :"+currentDays);


					break;
				}


				/////////// Gender Claim validation
				if(For_Gender_) {
					if(!EligibleGender.equalsIgnoreCase(userGender)) {

						try {
							String alertMessage=driver.switchTo().alert().getText();
							if(alertMessage.contains(EligibleGender)) {
								ds.acceptAlert();
								System.out.println("Gender Validation is Working Fine For the Claims :"+Application_Claim_Name);
							}else {
								ds.acceptAlert();
								System.err.println("Gender Validation is Not Working For the Claims :"+Application_Claim_Name);
								break;
							}
						} catch (org.openqa.selenium.NoAlertPresentException e) {
							System.err.println("Gender Validation is Not Working For the Claims :"+Application_Claim_Name);
							break;
						}

					}
				}


				/////////// Limit Not Visible validation
				String LimitData=ds.idGetText("ctl00_ContentPlaceHolder2_lblmx_amount");
				double Claim_Showing_Petrol_rate=Double.valueOf(ds.XpGetText("//span[@id='ctl00_ContentPlaceHolder2_lblmx_amount']/b[1]"));
				double Claim_Showing_Min_KM=Double.valueOf(ds.XpGetText("//span[@id='ctl00_ContentPlaceHolder2_lblmx_amount']/b[2]"));

				boolean pic=false;

				if(Claim_Showing_Petrol_rate==RatePerKilometer) {
					ds.makeGreen("xpath", "//span[@id='ctl00_ContentPlaceHolder2_lblmx_amount']/b[1]");
				}else{
					ds.makeRed("xpath", "//span[@id='ctl00_ContentPlaceHolder2_lblmx_amount']/b[1]");
					pic=true;
				}

				if(Claim_Showing_Min_KM==Minimum_KM_Limit) {
					ds.makeGreen("xpath", "//span[@id='ctl00_ContentPlaceHolder2_lblmx_amount']/b[2]");
				}else{
					ds.makeRed("xpath", "//span[@id='ctl00_ContentPlaceHolder2_lblmx_amount']/b[2]");
					pic=true;
				}


				if(!Limit_Not_Visible) {

					if(LimitData.contains("Claim Max Amt ")) {
						String a =ds.XpGetText("//span[@id='ctl00_ContentPlaceHolder2_lblmx_amount']/b[3]");

						int visibleLimitAmount=Integer.valueOf(a.replace(".00",""));
						if(visibleLimitAmount==Maximum_Claim_Limit) {
							ds.makeGreen("xpath", "//span[@id='ctl00_ContentPlaceHolder2_lblmx_amount']/b[3]");
						}else{
							ds.makeRed("xpath", "//span[@id='ctl00_ContentPlaceHolder2_lblmx_amount']/b[3]");
							pic=true;
						}
					}
				}

				else if(Limit_Not_Visible) {
					if(!LimitData.contains("Claim Max Amt")) {

						ds.makeGreen("xpath", "//span[@id='ctl00_ContentPlaceHolder2_lblmx_amount']");
					}else{
						ds.makeRed("xpath", "//span[@id='ctl00_ContentPlaceHolder2_lblmx_amount']");
						pic=true;
					}

				}

				if(pic) {
					ds.TakeScreenshotOnImage("Claim Limit Details Showing Wrong for "+Application_Claim_Name);
				}




				//////////////////////////// Validating the Enable_Month_End_Date_Selection_Setting In Claim application table
				if(!Enable_Month_End_Date_Selection_Setting) {
					String date = ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+DateColumnNo+"]/span[2]");

					if(date.contains("Date is invalid")) {
						ds.makeGreen("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+DateColumnNo+"]/span[2]");
					}else {
						ds.makeRed("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+DateColumnNo+"]/span[2]");
					}
					try {
						ds.xSelectDate("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+DateColumnNo+"]/input", Date_);
					} catch (Exception e) {
						ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+DateColumnNo+"]/input", Application_Date.replace("/", ""));
					}
				}else if(Enable_Month_End_Date_Selection_Setting) {
					String date = ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+DateColumnNo+"]/input[1]", "value");
					if(date.startsWith("28") ||date.startsWith("29")||date.startsWith("30")||date.startsWith("31")) {
						ds.makeGreen("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+DateColumnNo+"]/input");
					}else {
						ds.makeRed("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+DateColumnNo+"]/input");
						System.err.println("Date Auto Selection is Not working From Claim Row :"+(activeRow-1));
						ds.TakeScreenshotOnImage("Date is showing null for Claim Record "+Application_Claim_Name);
						ds.xSelectDate("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+DateColumnNo+"]/input", Date_);

					}
				}
				////////////////////////////////////// Validating Auto Fill Amount Setting /////////////////////

				if(Auto_Fill_Claim_Amount) {
					String showingAmount=ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AmountColumnNo+"]/input", "value");
					String showingMaxKM=ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+KilometerColumnNo+"]/input", "value");

					///// KM Validation
					if(Double.valueOf(showingMaxKM)==Maximum_KM_Limit) {
						ds.makeGreen("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+KilometerColumnNo+"]/input");
						ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+KilometerColumnNo+"]/input", String.valueOf(Application_KM));
						Thread.sleep(1000);
						try {
							String KM_Alert=driver.switchTo().alert().getText();
							if(KM_Alert.contains("Please Enter Minimum Kilometers")) {
								ds.acceptAlert();
								ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+KilometerColumnNo+"]/input", String.valueOf(Minimum_KM_Limit));
							}
						} catch (Exception e) {		}
					}else {
						ds.makeRed("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+KilometerColumnNo+"]/input");
					}


					///// Amount Validation
					if(Double.valueOf(showingAmount)==Maximum_Claim_Limit) {
						ds.makeGreen("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AmountColumnNo+"]/input");
						ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AmountColumnNo+"]/input", String.valueOf(Application_Amount));
						Thread.sleep(1000);
					}else {
						ds.makeRed("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AmountColumnNo+"]/input");
					}
				}else {

					ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+KilometerColumnNo+"]/input", String.valueOf(Application_KM));
					try {
						String KM_Alert=driver.switchTo().alert().getText();
						if(KM_Alert.contains("Please Enter Minimum Kilometers")) {
							ds.acceptAlert();
							ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+KilometerColumnNo+"]/input", String.valueOf(Minimum_KM_Limit));
						}
					} catch (Exception e) {		}
					//ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AmountColumnNo+"]/input", String.valueOf(Application_Amount));

				}

				//////////////////////////// Validating the Hide_Currency_in_Claim_Application_Setting In Claim application table
				int total_table_Headers = driver.findElements(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr[1]/th")).size();

				System.out.println("Hide_Currency_in_Claim_Application_Setting is: "+Hide_Currency_in_Claim_Application_Setting);
				System.out.println("Single_Claim_Type_allow_in_single_Claim_Application_Setting is: "+Single_Claim_Type_allow_in_single_Claim_Application_Setting);
				System.out.println("total_table_Headers is:"+total_table_Headers);

				/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
				if(Hide_Currency_in_Claim_Application_Setting && Single_Claim_Type_allow_in_single_Claim_Application_Setting) {
					if(!(total_table_Headers==10)) {
						ds.makeRed("xpath", "//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr[1]/th");
					}else {

						// Actual Code
						ds.makeGreen("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+CurrencyColumnNo+"]/select");
						ds.makeGreen("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+ExchangeAmountColumnNo+"]/input");
						ds.makeGreen("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+TotalAmountColumnNo+"]/span");

						Application_Currency=Claim_Application_Creation.getRow(i+3).getCell(Currency_Cell).getStringCellValue();

						Application_ExchangeAmount="";
						try {
							Application_ExchangeAmount = String.valueOf( Claim_Application_Creation.getRow(i+3).getCell(Exchange_Amount_Cell).getNumericCellValue());
						} catch (Exception e) {
							Application_ExchangeAmount = Claim_Application_Creation.getRow(i+3).getCell(Exchange_Amount_Cell).getStringCellValue();
						}

						Application_TotalAmount="";
						try {
							Application_TotalAmount = String.valueOf( Claim_Application_Creation.getRow(i+3).getCell(Total_Amount_Cell).getNumericCellValue());
						} catch (Exception e) {
							Application_TotalAmount = Claim_Application_Creation.getRow(i+3).getCell(Total_Amount_Cell).getStringCellValue();
						}

						ds.xDropDownSelect("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+CurrencyColumnNo+"]/select", Application_Currency);
						String Actual_ExchangeAmount=ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+ExchangeAmountColumnNo+"]/input","value");
						Thread.sleep(2000);

						try {
							int Actual_ExchangeAmountAfterConversion=Integer.valueOf(Actual_ExchangeAmount);
							if(Actual_ExchangeAmountAfterConversion==Integer.valueOf(Application_ExchangeAmount)) {
								ds.makeGreen("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+ExchangeAmountColumnNo+"]/input");
							}else{
								ds.makeRed("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+ExchangeAmountColumnNo+"]/input");
								System.out.println("Expected Exchange Amount :"+Application_ExchangeAmount);
								System.out.println("Actual Exchange Amount :"+Actual_ExchangeAmount);
							}
						} catch (Exception e) {
							ds.makeRed("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+ExchangeAmountColumnNo+"]/input");
							String PicName="Exchage Amount Not Reflecting for the Claim "+ Application_Claim_Name;
							ds.TakeScreenshotOnImage(PicName);
							break;
						}


						String Actual_TotalAmount=ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td[7]/input[2]", "value");
						try {
							int Actual_TotalAmounttAfterConversion=Integer.valueOf(Actual_TotalAmount);
							if(Actual_TotalAmounttAfterConversion==Integer.valueOf(Application_TotalAmount)) {
								ds.makeGreen("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+TotalAmountColumnNo+"]/span");
							}else{
								ds.makeRed("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+TotalAmountColumnNo+"]/span");
								System.out.println("Expected Total Value :"+Application_TotalAmount);
								System.out.println("Actual Total Value :"+Actual_TotalAmount);
							}
						} catch (Exception e) {
							ds.makeRed("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+TotalAmountColumnNo+"]/span");
							String PicName="Total Amount Not Reflecting for the Claim "+ Application_Claim_Name;
							ds.TakeScreenshotOnImage(PicName);
							break;
						}

						ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+RemarksColumnNo+"]/textarea", Application_Remarks);

						// Clicks On Add Button And validating the Attachment Mandatory validation
						if(Attachment_Mandatory) {
							ds.idClick("ctl00_ContentPlaceHolder2_btn_add");
							Thread.sleep(2000);
							String AttachmentAlert=driver.switchTo().alert().getText();
							if(AttachmentAlert.contains("Attachment is Required.")) {
								ds.acceptAlert();
								ds.xSendFile("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AttachmentColumnNo+"]/input", ClaimApplicationAttachmentFile);	//ds.idClick("ctl00_ContentPlaceHolder2_btn_add");
								//ds.idClick("ctl00_ContentPlaceHolder2_chkAcceptTermsConditiondadd");
							}
						}
						//							else if(Attachment_Mandatory==false) {
						//							ds.idClick("ctl00_ContentPlaceHolder2_btn_add");
						//							Thread.sleep(2000);
						//							String Alert="";
						//							try {
						//								Alert=driver.switchTo().alert().getText();
						//								if(Alert.contains("Attachment")) {
						//									System.err.println("For Claim :"+Application_Claim_Name+" Attachment Validation is not wotking");
						//								}
						//							} catch (Exception e) {		}
						//
						//						}
					}
				}

				/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
				if(Hide_Currency_in_Claim_Application_Setting && !Single_Claim_Type_allow_in_single_Claim_Application_Setting) {
					if(!(total_table_Headers==12)) {
						ds.makeRed("xpath", "//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr[1]/th");
					}else {


						ds.makeGreen("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+CurrencyColumnNo+"]/select");
						ds.makeGreen("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/["+ExchangeAmountColumnNo+"]/input");
						ds.makeGreen("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/["+TotalAmountColumnNo+"]/span");

						Application_Currency=Claim_Application_Creation.getRow(i+3).getCell(Currency_Cell).getStringCellValue();


						Application_ExchangeAmount="";
						try {
							Application_ExchangeAmount = String.valueOf( Claim_Application_Creation.getRow(i+3).getCell(Exchange_Amount_Cell).getNumericCellValue());
						} catch (Exception e) {
							Application_ExchangeAmount = Claim_Application_Creation.getRow(i+3).getCell(Exchange_Amount_Cell).getStringCellValue();
						}


						Application_TotalAmount="";
						try {
							Application_TotalAmount = String.valueOf( Claim_Application_Creation.getRow(i+3).getCell(Total_Amount_Cell).getNumericCellValue());
						} catch (Exception e) {
							Application_TotalAmount = Claim_Application_Creation.getRow(i+3).getCell(Total_Amount_Cell).getStringCellValue();
						}

						ds.xDropDownSelect("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+CurrencyColumnNo+"]/select", Application_Currency);

						String Actual_ExchangeAmount=ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/["+ExchangeAmountColumnNo+"]/input","value");
						Thread.sleep(2000);


						try {
							int Actual_ExchangeAmountAfterConversion=Integer.valueOf(Actual_ExchangeAmount);
							if(Actual_ExchangeAmountAfterConversion==Integer.valueOf(Application_ExchangeAmount)) {
								ds.makeGreen("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/["+ExchangeAmountColumnNo+"]/input");
							}else{
								ds.makeRed("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/["+ExchangeAmountColumnNo+"]/input");
								System.out.println("Expected Exchange Amount :"+Application_ExchangeAmount);
								System.out.println("Actual Exchange Amount :"+Actual_ExchangeAmount);
							}
						} catch (Exception e) {
							ds.makeRed("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/["+ExchangeAmountColumnNo+"]/input");
							String PicName="Exchage Amount Not Reflecting for the Claim "+ Application_Claim_Name;
							ds.TakeScreenshotOnImage(PicName);
							break;
						}


						String Actual_TotalAmount=ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/["+TotalAmountColumnNo+"]/input[2]", "value");
						try {
							int Actual_TotalAmounttAfterConversion=Integer.valueOf(Actual_TotalAmount);
							if(Actual_TotalAmounttAfterConversion==Integer.valueOf(Application_TotalAmount)) {
								ds.makeGreen("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/["+TotalAmountColumnNo+"]/span");
							}else{
								ds.makeRed("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/["+TotalAmountColumnNo+"]/span");
								System.out.println("Expected Total Value :"+Application_TotalAmount);
								System.out.println("Actual Total Value :"+Actual_TotalAmount);
							}
						} catch (Exception e) {
							ds.makeRed("xpath","//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/["+TotalAmountColumnNo+"]/span");
							String PicName="Total Amount Not Reflecting for the Claim "+ Application_Claim_Name;
							ds.TakeScreenshotOnImage(PicName);
							break;
						}



						ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+RemarksColumnNo+"]/textarea", Application_Remarks);
						String showingAmount=ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AmountColumnNo+"]/input[1]", "value");

						// Clicks On Add Button And validating the Attachment Mandatory validation
						if(Attachment_Mandatory) {
							ds.xClick("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AddColumnNo+"]/input");
							String AttachmentAlert=driver.switchTo().alert().getText();
							if(AttachmentAlert.contains("Attachment is Required")) {
								ds.acceptAlert();
								ds.xSendFile("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AttachmentColumnNo+"]/input",ClaimApplicationAttachmentFile );
								ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+RemarksColumnNo+"]/textarea", Application_Remarks);
								ds.xClick("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AddColumnNo+"]/input");
							}

						}else if(!Attachment_Mandatory) {
							ds.xClick("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AddColumnNo+"]/input");
							try {
								String Alert=driver.switchTo().alert().getText();
								if(Alert.contains("Attachment")) {
									System.err.println("For Claim :"+Application_Claim_Name+" Attachment Validation is not wotking");
								}

							} catch (Exception e) {		}

						}

						if(Allow_Claim_beyond_Maximum_Limit_with_Alert) {
							showingAmount=ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AmountColumnNo+"]/input[1]", "value");

							if(Double.valueOf(showingAmount)>Maximum_Claim_Limit) {
								String beyond_Limit_Message=driver.switchTo().alert().getText();
								ds.acceptAlert();
								if(beyond_Limit_Message.contains("Applying More Than Your")) {
									boolean addButtonVIsible=false;
									try {
										ds.xDisplayed("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AddColumnNo+"]/input");
										addButtonVIsible=true;
									} catch (Exception e) {
										addButtonVIsible=false;
									}


									if(addButtonVIsible) {
										ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AddColumnNo+"]/input"));
										ds.TakeScreenshotOnImage("Still showing the add button for Claim Beyond Limit Eligibile Claim "+Application_Claim_Name);
										ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AmountColumnNo+"]/input", String.valueOf(Maximum_Claim_Limit-10));
										ds.xSendFile("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AttachmentColumnNo+"]/input",ClaimApplicationAttachmentFile );
										ds.xClick("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AddColumnNo+"]/input");
									}
								}

							}
						}
						else if(!Allow_Claim_beyond_Maximum_Limit_with_Alert) {
							if(Double.valueOf(showingAmount)>Maximum_Claim_Limit) {
								//String beyond_Limit_Message=driver.switchTo().alert().getText();
								ds.acceptAlert();
								ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AmountColumnNo+"]/input", String.valueOf(Maximum_Claim_Limit-10));
								ds.xSendFile("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AttachmentColumnNo+"]/input",ClaimApplicationAttachmentFile );
								ds.xClick("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AddColumnNo+"]/input");
							}
						}
					}
				}


				/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
				if(!Hide_Currency_in_Claim_Application_Setting && Single_Claim_Type_allow_in_single_Claim_Application_Setting) {
					if(!(total_table_Headers==7)) {
						ds.makeRed("xpath", "//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr[1]/th");
					}else {

						// Actual Code
						ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+RemarksColumnNo+"]/textarea", Application_Remarks);

						// Clicks On Add Button And validating the Attachment Mandatory validation
						if(Attachment_Mandatory ) {
							ds.idClick("ctl00_ContentPlaceHolder2_btn_add");
							Thread.sleep(2000);
							String Alert=driver.switchTo().alert().getText();
							if(Alert.contains("Attachment is Required.")) {
								ds.acceptAlert();
								ds.xSendFile("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AttachmentColumnNo+"]/input", ClaimApplicationAttachmentFile);
								//ds.idClick("ctl00_ContentPlaceHolder2_btn_add");								ds.idClick("ctl00_ContentPlaceHolder2_chkAcceptTermsConditionddtn_add");
							}

						}else if(!Attachment_Mandatory) {
							ds.idClick("ctl00_ContentPlaceHolder2_btn_add");
							Thread.sleep(2000);
							String Alert="";
							try {
								Alert=driver.switchTo().alert().getText();
								if(Alert.contains("Attachment")) {
									System.err.println("For Claim :"+Application_Claim_Name+" Attachment Validation is not wotking");
								}
							}catch (Exception e) {		}

						}
					}
				}

				/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
				if(!Hide_Currency_in_Claim_Application_Setting && !Single_Claim_Type_allow_in_single_Claim_Application_Setting) {
					if(!(total_table_Headers==9)) {
						ds.makeRed("xpath", "//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr[1]/th");
					}else {

						//Actual Code
						String showingAmount=ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AmountColumnNo+"]/input[1]", "value");
						Thread.sleep(1000);
						ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+RemarksColumnNo+"]/textarea", Application_Remarks);
						Thread.sleep(1000);
						// Clicks On Add Button And validating the Attachment Mandatory validation
						if(Attachment_Mandatory) {
							ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+RemarksColumnNo+"]	/textarea", Application_Remarks);

							ds.xClick("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AddColumnNo+"]/input");
							String Alert=driver.switchTo().alert().getText();
							if(Alert.contains("Attachment is Required")) {
								ds.acceptAlert();
								ds.xSendFile("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AttachmentColumnNo+"]/input",ClaimApplicationAttachmentFile );
								ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+RemarksColumnNo+"]	/textarea", Application_Remarks);
								ds.xClick("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AddColumnNo+"]/input");

							}
						}else if(!Attachment_Mandatory) {
							ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+RemarksColumnNo+"]	/textarea", Application_Remarks);

							ds.xClick("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AddColumnNo+"]/input");
							try {
								String Alert=driver.switchTo().alert().getText();
								//ds.acceptAlert();
								if(Alert.contains("Attachment")) {
									System.err.println("For Claim :"+Application_Claim_Name+" Attachment Validation is not wotking");
								}

							} catch (Exception e) {}

						}
						if(Allow_Claim_beyond_Maximum_Limit_with_Alert) {

							if(Double.valueOf(showingAmount)>Maximum_Claim_Limit) {
								String beyond_Limit_Message=driver.switchTo().alert().getText();
								ds.acceptAlert();
								if(beyond_Limit_Message.contains("Applying More Than Your")) {
									boolean addButtonVIsible=false;

									try {
										ds.xDisplayed("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AddColumnNo+"]/input");
										addButtonVIsible=true;
									} catch (Exception e) {
										addButtonVIsible=false;
									}

									if(addButtonVIsible) {
										ds.makeRed("xpath", ("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AddColumnNo+"]/input"));
										ds.TakeScreenshotOnImage("Still showing the add button for Claim Beyond Limit Eligibile Claim "+Application_Claim_Name);
										ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AmountColumnNo+"]/input", String.valueOf(Maximum_Claim_Limit-10));
										ds.xSendFile("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AttachmentColumnNo+"]/input",ClaimApplicationAttachmentFile );
										ds.xClick("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AddColumnNo+"]/input");
									}
								}

							}
						}
						else if(!Allow_Claim_beyond_Maximum_Limit_with_Alert) {
							if(Double.valueOf(showingAmount)>Maximum_Claim_Limit) {
								//String beyond_Limit_Message=driver.switchTo().alert().getText();
								ds.acceptAlert();
								ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AmountColumnNo+"]/input", String.valueOf(Maximum_Claim_Limit-10));
								ds.xSendFile("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AttachmentColumnNo+"]/input",ClaimApplicationAttachmentFile );
								ds.xClick("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+activeRow+"]/td["+AddColumnNo+"]/input");
							}
						}

					}
				}


				break;
			}

			}// Switch End Here


		}// Claim Creation Loop End Here


		ds.idSendFile("file_upload", ClaimApplicationAttachmentFile);


		if(Single_Claim_Type_allow_in_single_Claim_Application_Setting) {


			// Accepting Terms and Conditions
			if(ds.idDisplayed("ctl00_ContentPlaceHolder2_trTermsAndCondition")) {
				String Actual_terms_Conditions=ds.XpGetText("//tr[@id='ctl00_ContentPlaceHolder2_trTermsAndCondition']//div//span");
				if(Expected_Terms_and_conditions.equalsIgnoreCase(Actual_terms_Conditions)) {
					ds.makeGreen("xpath", "//tr[@id='ctl00_ContentPlaceHolder2_trTermsAndCondition']//div//span");
				}else{
					ds.makeRed("xpath","//tr[@id='ctl00_ContentPlaceHolder2_trTermsAndCondition']//div//span");
				}

				if(!ds.idSeleced("ctl00_ContentPlaceHolder2_chkAcceptTermsCondition")) {
					ds.idClick("ctl00_ContentPlaceHolder2_chkAcceptTermsCondition");
				}
			}

			String showingAmount=ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr[2]/td[4]/input[1]", "value");
			ds.idClick("ctl00_ContentPlaceHolder2_btn_add");
			// Claim Beyond max limit testing
			//////////////
			if(Allow_Claim_beyond_Maximum_Limit_with_Alert) {

				if(Double.valueOf(showingAmount)>Maximum_Claim_Limit) {
					String beyond_Limit_Message=driver.switchTo().alert().getText();
					ds.acceptAlert();
					if(beyond_Limit_Message.contains("Applying More Than Your")) {
						boolean addButtonVIsible=false;
						try {
							ds.idDisplayed("ctl00_ContentPlaceHolder2_btn_add");
							addButtonVIsible=true;
						} catch (Exception e) {
							addButtonVIsible=false;
						}

						if(addButtonVIsible) {
							ds.makeRed("id", "ctl00_ContentPlaceHolder2_btn_add");
							ds.TakeScreenshotOnImage("Still showing the add button for Claim Beyond Limit Eligibile Claim "+Application_Claim_Name);
							ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr[2]/td[4]/input", String.valueOf(Maximum_Claim_Limit-10));

							if(Hide_Currency_in_Claim_Application_Setting) {
								ds.xSendFile("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr[2]/td[8]/input",ClaimApplicationAttachmentFile );
							}
							else if(!Hide_Currency_in_Claim_Application_Setting) {
								ds.xSendFile("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr[2]/td[5]/input",ClaimApplicationAttachmentFile );
							}


							ds.idClick("ctl00_ContentPlaceHolder2_btn_add");
						}
					}

				}
			}
			else if(!Allow_Claim_beyond_Maximum_Limit_with_Alert) {
				if(Double.valueOf(showingAmount)>Maximum_Claim_Limit) {
					//String beyond_Limit_Message=driver.switchTo().alert().getText();
					ds.acceptAlert();
					ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr[2]/td[4]/input", String.valueOf(Maximum_Claim_Limit-10));

					if(Hide_Currency_in_Claim_Application_Setting) {
						ds.xSendFile("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr[2]/td[8]/input",ClaimApplicationAttachmentFile );
					}
					else if(!Hide_Currency_in_Claim_Application_Setting) {
						ds.xSendFile("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr[2]/td[5]/input",ClaimApplicationAttachmentFile );
					}


					ds.idClick("ctl00_ContentPlaceHolder2_btn_add");
				}
			}
			/////////////
		}



		if(!Single_Claim_Type_allow_in_single_Claim_Application_Setting) {

			// Accepting Terms and Conditions
			if(ds.idDisplayed("ctl00_ContentPlaceHolder2_trTermsAndCondition")) {
				String Actual_terms_Conditions=ds.XpGetText("//tr[@id='ctl00_ContentPlaceHolder2_trTermsAndCondition']//div//span");
				if(Expected_Terms_and_conditions.equalsIgnoreCase(Actual_terms_Conditions)) {
					ds.makeGreen("xpath", "//tr[@id='ctl00_ContentPlaceHolder2_trTermsAndCondition']//div//span");
				}else{
					ds.makeRed("xpath","//tr[@id='ctl00_ContentPlaceHolder2_trTermsAndCondition']//div//span");
				}

				if(!ds.idSeleced("ctl00_ContentPlaceHolder2_chkAcceptTermsCondition")) {
					ds.idClick("ctl00_ContentPlaceHolder2_chkAcceptTermsCondition");
				}
			}
			ds.idClick("ctl00_ContentPlaceHolder2_btn_add");
			Application_User_Details.getRow(15).createCell(1).setCellValue(Effect_In_Salary_Claims_List.toString().replace("[", "").replace("]", "").replace(", ", ","));
			Application_User_Details.getRow(16).createCell(1).setCellValue(Effect_In_No_Salary_Claims_List.toString().replace("[", "").replace("]", "").replace(", ", ","));

		}
		try {
			ds.xClick("//button[normalize-space()='OK']");

			int totalRecordsAfterSave=driver.findElements(By.xpath("//table[@id='tblrp1']/tbody/tr")).size();
			for(int i=1;i<=totalRecordsAfterSave;i++) {
				String NewID=ds.XpGetText("//table[@id='tblrp1']/tbody/tr["+i+"]/td[2]");
				if(!Existing_pending_Applications.contains(NewID)){
					Application_User_Details.getRow(11).createCell(1).setCellValue(NewID);
					ex.ClaimApplicationFileWrite();
					break;
				}
			}
		} catch (org.openqa.selenium.NoSuchElementException e) {
			ds.TakeScreenshotOnImage("Claim Application is not Created in ESS Side ");
			Assert.assertTrue(false);
		}



	}


	@Test(dependsOnMethods = "ESS_Claim_Application_Creating",priority =1 )
	public static void Saving_Claim_Application_ESS() throws Exception {


		DriverSetup ds = new DriverSetup();
		ClaimExcelFIleHandler ex= new ClaimExcelFIleHandler();
		ex.ClaimApplicationFileOpen();
		Sheet Saved_Claim_Application = ex.ClaimApplicationGetSheet("Saved_Claim_Application");
		Sheet Application_User_Details = ex.ClaimApplicationGetSheet("Application_User_Details");

		String ExpectedApplicationID=Application_User_Details.getRow(11).getCell(1).getStringCellValue();

		int totalRecordsAfterSave=driver.findElements(By.xpath("//table[@id='tblrp1']/tbody/tr")).size();
		for(int i=1;i<=totalRecordsAfterSave;i++) {
			String ActualID=ds.XpGetText("//table[@id='tblrp1']/tbody/tr["+i+"]/td[2]");
			if(ActualID.equalsIgnoreCase(ExpectedApplicationID)){
				ds.xClick("//table[@id='tblrp1']/tbody/tr["+i+"]/td[2]//a");
				break;
			}
		}

		boolean Hide_Currency_in_Claim_Application_Setting = Admin_Settings_Key_Values.get("Hide_Currency_in_Claim_Application");
		//	boolean Single_Claim_Type_allow_in_single_Claim_Application_Setting = Admin_Settings_Key_Values.get("Single_Claim_Type_allow_in_single_Claim_Application");



		String SrNo = "";
		String ClaimName = null ;
		String Date = null ;
		String KM = "0.00" ;
		String Amount = null ;
		String Currency = null ;
		String Exchange_Amount = null ;
		String Total_Amount = null ;
		boolean Attachment = false ;
		String Remarks = null;


		int SrNo_Cell= 0;
		int ClaimName_Cell= 1 ;
		int Date_Cell= 2 ;
		int KM_Cell= 3 ;
		int Amount_Cell= 4 ;
		int Currency_Cell= 5 ;
		int Exchange_Amount_Cell= 6 ;
		int Total_Amount_Cell= 7 ;
		int Attachment_Cell= 8 ;
		int Remarks_Cell= 9;



		int totalClaimApplicationsHeaders=driver.findElements(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr/th")).size();
		int TotalTableColumns=driver.findElements(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr/td[1]")).size()-1;

		if(Hide_Currency_in_Claim_Application_Setting) {


			for(int i=1;i<=TotalTableColumns;i++) {
				SrNo=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[1]");
				ClaimName=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[2]");
				Date=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[3]");


				if(totalClaimApplicationsHeaders==10 || totalClaimApplicationsHeaders==12) {
					KM=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[4]");
					Amount=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[5]");
					Currency=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[6]");
					Exchange_Amount=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[7]");
					Total_Amount=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[8]");

					String attachment=ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[9]//a","Class");

					try {
						if((attachment.equalsIgnoreCase("commonfile"))) {
							Attachment=true;
						}
					} catch (Exception e) {
						Attachment=false;
					}
					//Attachment=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[9]");
					Remarks=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[10]");
				}

				if(totalClaimApplicationsHeaders==9 ||totalClaimApplicationsHeaders==11) {
					KM="NA";
					Amount=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[4]");
					Currency=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[5]");
					Exchange_Amount=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[6]");
					Total_Amount=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[7]");
					String attachment=ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[8]//a","Class");

					try {
						if((attachment.equalsIgnoreCase("commonfile"))) {
							Attachment=true;
						}
					} catch (Exception e) {
						Attachment=false;
					}
					//Attachment=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[8]");
					Remarks=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[9]");
				}

				Saved_Claim_Application.createRow(i);
				Claims_In_Created_Application.add(ClaimName);
				Saved_Claim_Application.getRow(i).createCell(SrNo_Cell).setCellValue(SrNo);
				Saved_Claim_Application.getRow(i).createCell(ClaimName_Cell).setCellValue(ClaimName);
				Saved_Claim_Application.getRow(i).createCell(Date_Cell).setCellValue(Date);
				Saved_Claim_Application.getRow(i).createCell(KM_Cell).setCellValue(KM);
				Saved_Claim_Application.getRow(i).createCell(Amount_Cell).setCellValue(Amount);
				Saved_Claim_Application.getRow(i).createCell(Currency_Cell).setCellValue(Currency);
				Saved_Claim_Application.getRow(i).createCell(Exchange_Amount_Cell).setCellValue(Exchange_Amount);
				Saved_Claim_Application.getRow(i).createCell(Total_Amount_Cell).setCellValue(Total_Amount);
				Saved_Claim_Application.getRow(i).createCell(Attachment_Cell).setCellValue(Attachment);
				Saved_Claim_Application.getRow(i).createCell(Remarks_Cell).setCellValue(Remarks);

			}

		}


		if(!Hide_Currency_in_Claim_Application_Setting) {


			for(int i=1;i<=TotalTableColumns;i++) {
				SrNo=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[1]");
				ClaimName=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[2]");
				Date=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[3]");


				if(totalClaimApplicationsHeaders==7 ||totalClaimApplicationsHeaders==9) {
					KM=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[4]");
					Amount=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[5]");
					Currency="NA";
					Exchange_Amount="NA";
					Total_Amount="NA";
					String attachment=ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[6]//a","Class");
					try {
						if((attachment.equalsIgnoreCase("commonfile"))) {
							Attachment=true;
						}
					} catch (Exception e) {
						Attachment=false;
					}

					//Attachment=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[6]");
					Remarks=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[7]");
				}

				if(totalClaimApplicationsHeaders==6 || totalClaimApplicationsHeaders==8) {
					KM="NA";
					Amount=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[4]");
					Currency="NA";
					Exchange_Amount="NA";
					Total_Amount="NA";
					String attachment=ds.XpGetAttriVal("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[5]//a","Class");

					try {
						if((attachment.equalsIgnoreCase("commonfile"))) {
							Attachment=true;
						}
					} catch (Exception e) {
						Attachment=false;
					}
					//Attachment=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[5]");
					Remarks=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_grv_ClaimDetail']/tbody/tr["+(i+1)+"]/td[6]");
				}

				Saved_Claim_Application.createRow(i);
				Claims_In_Created_Application.add(ClaimName);
				Saved_Claim_Application.getRow(i).createCell(SrNo_Cell).setCellValue(SrNo);
				Saved_Claim_Application.getRow(i).createCell(ClaimName_Cell).setCellValue(ClaimName);
				Saved_Claim_Application.getRow(i).createCell(Date_Cell).setCellValue(Date);
				Saved_Claim_Application.getRow(i).createCell(KM_Cell).setCellValue(KM);
				Saved_Claim_Application.getRow(i).createCell(Amount_Cell).setCellValue(Amount);
				Saved_Claim_Application.getRow(i).createCell(Currency_Cell).setCellValue(Currency);
				Saved_Claim_Application.getRow(i).createCell(Exchange_Amount_Cell).setCellValue(Exchange_Amount);
				Saved_Claim_Application.getRow(i).createCell(Total_Amount_Cell).setCellValue(Total_Amount);
				Saved_Claim_Application.getRow(i).createCell(Attachment_Cell).setCellValue(Attachment);
				Saved_Claim_Application.getRow(i).createCell(Remarks_Cell).setCellValue(Remarks);

			}

		}
		Collections.sort(Claims_In_Created_Application);
		Application_User_Details.getRow(13).createCell(1).setCellValue(Claims_In_Created_Application.toString().replace("[", "").replace("]", "").replace(", ", ","));
		ex.ClaimApplicationFileWrite();
		driver.navigate().refresh();
	}






}
