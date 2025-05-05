<<<<<<< HEAD
package ESS_Side;

import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Sheet;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import Admin_Side.*;
import BaseSetup.DriverSetup;
import CommonClasses.ProductionExcelFIleHandler;
import CommonClasses.Sanction_Applicant_Details;

public class ESS_Sanction_Application_Creation {

	
	public static DriverSetup ds = new DriverSetup();
	public static ProductionExcelFIleHandler ex = new ProductionExcelFIleHandler();
	public static List<String> AdminSideTotalExsitingSanctionRecordsIDs = new ArrayList<String>();
	static String FolderName = "ESS_Sanction_Application_Creation";
	public static String Application_Applied_By = "";


	public static void All_Files_Open() throws Exception {
		ex.ProductionAdminFileOpen();
	}

	@AfterClass
	public static void All_Files_close() throws Exception {
		ex.ProductionAdminFileClose();
	}



	@Test(priority = 1)
	public static void Sanction_Applicant_Login() throws Exception {
		ds.ImpWait(1);
		
		String URL = Sanction_Applicant_Details.get_URL();
		Application_Applied_By =Sanction_Applicant_Details.get_Applicant_Login_ID();
		boolean data_Gathering = Sanction_Applicant_Details.get_User_Masters_Data_Gathering();
		
		if(data_Gathering==true) {
			Masters_Data_Gethering.Admin_Login();
			Masters_Data_Gethering.Admin_Business_Segment_Data_Gathering();
			Masters_Data_Gethering.Admin_Department_Data_Gathering();
			Masters_Data_Gethering.Admin_Shift_Data_Gathering();
			Sanction_Applicant_Data_Gathering.Sanction_Applicant_User_Details_Gathering();
			Sanction_Applicant_Data_Gathering.Production_Admin_LogOut();
		}
		
		ds.getURL(URL);
		ds.idSendkeys("txtusename",Application_Applied_By);
		ds.idSendkeys("txtpassword","ultimatixh4m5#");
		ds.idClick("btnlogin");

		try {
			ds.idClick("ctl00_lbtnEss");
		} catch (Exception e) {		}

		// Closing the Change password pop up
		try {
			ds.EnableIdElement("ctl00_ContentPlaceHolder2_btnclosepopup");
			ds.idClick("ctl00_ContentPlaceHolder2_btnclosepopup");
		} catch (Exception e) {	}
		
		

		Sheet Sanction_Application_Creation = ex.SanctionApplicationGetSheet("Sanction_Application_Creation");
		Sanction_Application_Creation.getRow(10).createCell(1).setCellValue(Application_Applied_By);
		ex.SanctionApplicationFileWrite();

	}

	
	@Test(priority = 1,dependsOnMethods = "Sanction_Applicant_Login")
	public static void ESS_Sanction_Application_Navigation() throws Exception {
		
		ds.ImpWait(5);

		ds.xClick("//a[@role='button']");
		ds.xClick("//span[normalize-space()='Claim']");
		ds.xClick("//span[normalize-space()='Production']");
		ds.xClick("//span[normalize-space()='Sanction Strength Application']");


	}


	@Test(priority = 2,dependsOnMethods = "ESS_Sanction_Application_Navigation")
	public static void ESS_Sanction_Application_Existing_Application_IDs_Storing() throws Exception {
		ds.ImpWait(5);
		
		ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddl_search_month", Sanction_Applicant_Details.get_Sanction_Month());
		ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddl_search_year", Sanction_Applicant_Details.get_Sanction_Year());
		ds.idClick("ctl00_ContentPlaceHolder2_btnsearch_Sanc");
		Thread.sleep(2000);
		try {
			ds.idClick("ctl00_ContentPlaceHolder2_btnShowAll");
			Thread.sleep(2000);
		} catch (Exception e) {

		}

		int total_Records = ds.xTotalRecords("//table[@id='tblrp']/tbody/tr")-1;
		for(int a =1; a<=total_Records;a++) {
			String ID = ds.XpGetText("//table[@id='tblrp']/tbody/tr["+a+"]/td[2]/a");
			AdminSideTotalExsitingSanctionRecordsIDs.add(ID);		
		}

	}

	@Test(priority = 3,dependsOnMethods = "ESS_Sanction_Application_Navigation")
	public static void ESS_Sanction_Application_Creating() throws Exception {
		ds.ImpWait(5);
		Sheet Sanction_Application_Creation = ex.SanctionApplicationGetSheet("Sanction_Application_Creation");

		ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");
		
		try {
			String Message = ds.XpGetText("//h2[@id='swal2-title']");
			if(Message.equalsIgnoreCase("Sanction scheme is not assigned to employee.")) {
				ds.TakeScreenshotOnImage("Scheme Not Assigned to User "+Application_Applied_By,Message,FolderName);
				Assert.assertTrue(false);
			}			
		} catch (Exception e) {

		}
		

		//String Employee_Login_ID = Sanction_Applicant_Details.get_Applicant_User_ID();
		//String Reporting_Manager= Sanction_Applicant_Details.get_Applicant_Reporting_Manager();		
		//String Employee = Sanction_Applicant_Details.get_Applicant_User_Name();
		String Month			 = Sanction_Applicant_Details.get_Sanction_Month();
		int Year				 = Sanction_Applicant_Details.get_Sanction_Year();
		String Branch			 = Sanction_Applicant_Details.get_Sanction_Branch();
		String Business_Segment  = Sanction_Applicant_Details.get_Sanction_Business_Segment();
		String Department		 = Sanction_Applicant_Details.get_Sanction_Department();
		String Shift			 = Sanction_Applicant_Details.get_Sanction_Shift();
		int SS_ID				 = Sanction_Applicant_Details.get_Sanction_SS_ID();
		int SS_Change_Dated_From = Sanction_Applicant_Details.get_Sanction_SS_Change_Dated_From();
		int SS_Change_Dated_To	 = Sanction_Applicant_Details.get_Sanction_SS_Change_Dated_To();
		int SS_Present			 = Sanction_Applicant_Details.get_Sanction_SS_Present();
		int SS_New				 = Sanction_Applicant_Details.get_Sanction_SS_New();
		boolean Add_New_Dates_Data= Sanction_Applicant_Details.get_Sanction_Add_New_Dates_Data();


		//Element ID Values
		String monthID = "ctl00_ContentPlaceHolder2_ddlmonth";
		String yearID = "ctl00_ContentPlaceHolder2_ddlYear_WhosOff";
		String branchID = "ctl00_ContentPlaceHolder2_ddl_branch";
		String segmentID = "ctl00_ContentPlaceHolder2_ddlUnit";
		String departmentID = "ctl00_ContentPlaceHolder2_ddlDepartment";		
		String shiftID = "ctl00_ContentPlaceHolder2_ddlShift";
		String ssId = "ctl00_ContentPlaceHolder2_txtSSId";
		String fromDateID = "ctl00_ContentPlaceHolder2_txtFrom_Date";
		String toDateID = "ctl00_ContentPlaceHolder2_txtTodate";
		String ssPresentID = "ctl00_ContentPlaceHolder2_txtSSPresent";
		String ssNewID = "ctl00_ContentPlaceHolder2_txtSSNew";

		ds.idDropDownSelect(monthID, Month);

		ds.idDropDownSelect(yearID, Year);
		Thread.sleep(500);
		ds.idDropDownSelect(branchID, Branch);
		Thread.sleep(500);
		ds.idDropDownSelect(segmentID, Business_Segment);
		Thread.sleep(500);
		ds.idDropDownSelect(departmentID, Department);
		Thread.sleep(500);
		ds.idDropDownSelect(shiftID, Shift);
		Thread.sleep(500);
		ds.idSendkeys(ssId, SS_ID);
		Thread.sleep(500);
		ds.idSelectDate(fromDateID, SS_Change_Dated_From, Month, Year);
		Thread.sleep(500);
		ds.idSelectDate(toDateID, SS_Change_Dated_To, Month, Year);
		Thread.sleep(500);
		ds.idSendkeys(ssPresentID, SS_Present);
		Thread.sleep(500);
		ds.idSendkeys(ssNewID, SS_New);

		Thread.sleep(1500);

		String BaseXpath = "//table[@id='ctl00_ContentPlaceHolder2_GridView1']//tbody/tr[2]/td";

		int totalDates = ds.xTotalRecords(BaseXpath);
		int limit =0;
		// Validating the dates as per user added dates count and Current month dates count
		if(totalDates>SS_Change_Dated_To) {
			limit = SS_Change_Dated_To;
		}else {
			limit = totalDates;
		}

		boolean pic = false;
		String Issues = "";


		// Auto Filled data validation
		for(int i =SS_Change_Dated_From;i<=limit;i++) {
			int ExsitingValue =Integer.valueOf(ds.XpGetAttriVal(BaseXpath+"["+i+"]/input","value"));

			if(SS_New==ExsitingValue) {
				ds.makeGreen("x", BaseXpath+"["+i+"]/input");
			}else{
				pic=true;
				ds.makeRed("x", BaseXpath+"["+i+"]/input");
				Issues = Issues+"/n "+i+" Date data is not filled with auto data ";
			}
		}
		if(pic ==true) {
			ds.TakeScreenshotOnImage("Dates data is not filled with auto data ",Issues, FolderName);
			pic = false;
			Issues = "";
		}



		// Previous days Disable validation 
		for(int i =1;i<SS_Change_Dated_From;i++) {
			boolean disabled = ds.xEnabled(BaseXpath+"["+i+"]/input");

			if(disabled==false) {
				ds.makeGreen("x", BaseXpath+"["+i+"]/input");
			}else{
				pic=true;
				ds.makeRed("x", BaseXpath+"["+i+"]/input");
				Issues = Issues+"/n "+i+" Date is not disabled ";
			}
		}


		// Filling the data in the table
		if(Add_New_Dates_Data==true) {
			for(int i =SS_Change_Dated_From;i<=limit;i++) {
				boolean Enabled = ds.xEnabled(BaseXpath+"["+i+"]/input");

				if(Enabled==true) {
					ds.makeGreen("x", BaseXpath+"["+i+"]");
				}else{
					pic=true;
					ds.makeRed("x", BaseXpath+"["+i+"]");
					Issues = Issues+"/n "+i+" Date is not Enabled ";
				}

				int StrentRequiredForDate = (int)Sanction_Application_Creation.getRow(8).getCell(i).getNumericCellValue();
				ds.xSendkeys(BaseXpath+"["+i+"]/input", StrentRequiredForDate);
			}
		}

		// After days Disable validation 
		for(int i =SS_Change_Dated_To+1;i<=totalDates;i++) {
			boolean disabled = ds.xEnabled(BaseXpath+"["+i+"]/input");

			if(disabled==false) {
				ds.makeGreen("x", BaseXpath+"["+i+"]/input");
			}else{
				pic=true;
				ds.makeRed("x", BaseXpath+"["+i+"]/input");
				Issues = Issues+"/n "+i+" Date is not disabled ";
			}
		}

		if(pic ==true) {
			ds.TakeScreenshotOnImage("Dates Issue in Admin Sanction Appplication ",Issues, FolderName);
		}

		ds.idClick("ctl00_ContentPlaceHolder2_btnAdd");
		
		String Message = ds.XpGetText("//h2[@id='swal2-title']");
		if(Message.isEmpty()) {
			ds.xClick("//button[normalize-space()='OK']");
			Assert.assertTrue(true);
		}else {
			Assert.assertTrue(false);
		}


	}

	

	@Test(priority = 3,dependsOnMethods = "ESS_Sanction_Application_Creating")
	public static void ESS_Sanction_Applicant_Side_Application_Finding() throws Exception {
		Sheet Sanction_Application_Creation = ex.SanctionApplicationGetSheet("Sanction_Application_Creation");
		ds.ImpWait(5);
		
		ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddl_search_month", Sanction_Applicant_Details.get_Sanction_Month());
		ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddl_search_year", Sanction_Applicant_Details.get_Sanction_Year());
		ds.idClick("ctl00_ContentPlaceHolder2_btnsearch_Sanc");
		Thread.sleep(2000);
		try {
			ds.idClick("ctl00_ContentPlaceHolder2_btnShowAll");
			Thread.sleep(2000);
		} catch (Exception e) {

		}
		
		int Application_ID_Column_No = 0;
		int Employee_Code_Column_No = 0;
		int Branch_Column_No = 0;
		int Business_Segment_Column_No = 0;
		int Department_Column_No = 0;
		int Shift_Column_No = 0;
		int Month_Column_No = 0;
		int Year_Column_No = 0;
		int Applied_Date_Column_No = 0;
		int Applied_By_Column_No = 0;
		int Manager_Column_No = 0;
		int Status_Column_No = 0;
		int View_Column_No = 0;
		
		
		boolean Employee_Code_Column_Displayed = false;
		boolean Branch_Column_Displayed = false;
		boolean Business_Segment_Column_Displayed = false;
		boolean Department_Column_Displayed = false;
		boolean Shift_Column_Displayed = false;
		boolean Month_Column_Displayed = false;
		boolean Year_Column_Displayed = false;
		boolean Applied_Date_Column_Displayed = false;
		boolean Applied_By_Column_Displayed = false;
		boolean Manager_Column_Displayed = false;
		boolean Status_Column_Displayed = false;
		boolean View_Column_Displayed = false;
		

		int totalTableHeaders = ds.xTotalRecords("//table[@id='tblrp']//thead//td");

		for(int i=1; i<= totalTableHeaders; i++) {

			String HeaderName = ds.XpGetText("//table[@id='tblrp']//thead//td["+i+"]");

			if(HeaderName.contains("Application ID")) {
				Application_ID_Column_No = i;
			}

			if(HeaderName.contains("Employee Code")) {
				Employee_Code_Column_Displayed = true;
				Employee_Code_Column_No = i;
			}

			if(HeaderName.contains("Branch Name")) {
				Branch_Column_Displayed = true;
				Branch_Column_No = i;
			}

			if(HeaderName.contains("Business Segment Name")) {
				Business_Segment_Column_Displayed = true;
				Business_Segment_Column_No = i;
			}

			if(HeaderName.contains("Department Name")) {
				Department_Column_Displayed = true;
				Department_Column_No = i;
			}

			if(HeaderName.contains("Shift Name")) {
				Shift_Column_Displayed = true;
				Shift_Column_No = i;
			}

			if(HeaderName.contains("Month")) {
				Month_Column_Displayed = true;
				Month_Column_No = i;
			}

			if(HeaderName.contains("Year")) {
				Year_Column_Displayed = true;
				Year_Column_No = i;
			}

			if(HeaderName.contains("App. Date")) {
				Applied_Date_Column_Displayed = true;
				Applied_Date_Column_No = i;
			}

			if(HeaderName.contains("App. User")) {
				Applied_By_Column_Displayed = true;
				Applied_By_Column_No = i;
			}
			
			if(HeaderName.contains("Manager")) {
				Manager_Column_Displayed = true;
				Manager_Column_No = i;
			}
			
			if(HeaderName.contains("Status")) {
				Status_Column_Displayed = true;
				Status_Column_No = i;
			}
			
			if(HeaderName.contains("View")) {
				View_Column_Displayed = true;
				View_Column_No = i;
			}

			
		}

		String Expected_Employee_Code = Sanction_Applicant_Details.get_Applicant_User_ID();
		String Expected_Month			 = Sanction_Applicant_Details.get_Sanction_Month();
		int Expected_Year				 = Sanction_Applicant_Details.get_Sanction_Year();
		String Expected_Branch			 = Sanction_Applicant_Details.get_Sanction_Branch();
		String Expected_Business_Segment = Sanction_Applicant_Details.get_Sanction_Business_Segment();
		String Expected_Department		 = Sanction_Applicant_Details.get_Sanction_Department();
		String Expected_Shift			 = Sanction_Applicant_Details.get_Sanction_Shift();
		
		
		String BaseXpath = "//table[@id='tblrp']/tbody/tr";

		int total_Records = ds.xTotalRecords(BaseXpath)-1;
		
		List<String> AdminSideNewExsitingSanctionRecordsIDs = new ArrayList<String>();

		for(int a =1; a<=total_Records;a++) {
			String ID = ds.XpGetText("//table[@id='tblrp']/tbody/tr["+a+"]/td[2]/a");
			AdminSideNewExsitingSanctionRecordsIDs.add(ID);		
		}

		AdminSideNewExsitingSanctionRecordsIDs.removeAll(AdminSideTotalExsitingSanctionRecordsIDs);
		String Sanction_Application_ID=AdminSideNewExsitingSanctionRecordsIDs.get(0);

		Sanction_Application_Creation.getRow(11).createCell(1).setCellValue(Sanction_Application_ID);

		
		boolean pic = false;
		String Issues = "";

		for(int a =1; a<=total_Records;a++) {
			String ID = ds.XpGetText(BaseXpath+"["+a+"]/td["+Application_ID_Column_No+"]/a");
			
			if(ID.equalsIgnoreCase(Sanction_Application_ID)) {
				
				ds.makeGreen("x", (BaseXpath+"["+a+"]/td["+Application_ID_Column_No+"]/a"));

				// If application ID is matched with the Expected id then validation begun
				if(Employee_Code_Column_Displayed==true){
					String Actual_Employee_Code = ds.XpGetText((BaseXpath+"["+a+"]/td["+Employee_Code_Column_No+"]/a"));

					if(Actual_Employee_Code.equalsIgnoreCase(Expected_Employee_Code)) {
						ds.makeGreen("x", (BaseXpath+"["+a+"]/td["+Employee_Code_Column_No+"]/a"));
					}else {
						ds.makeRed("x", (BaseXpath+"["+a+"]/td["+Employee_Code_Column_No+"]/a"));
						pic = true;
						Issues = Issues+"/n"+"Expected: "+Expected_Employee_Code+" Actual: "+Actual_Employee_Code;
					}

				}
				if (Branch_Column_Displayed == true) {
					String Actual_Branch = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Branch_Column_No + "]");

					if (Actual_Branch.equalsIgnoreCase(Expected_Branch)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Branch_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Branch_Column_No + "]");
						pic = true;
						Issues = Issues + "/n" + "Expected: " + Expected_Branch + " Actual: " + Actual_Branch;
					}
				}

				if (Business_Segment_Column_Displayed == true) {
					String Actual_Business_Segment = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Business_Segment_Column_No + "]");

					if (Actual_Business_Segment.equalsIgnoreCase(Expected_Business_Segment)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Business_Segment_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Business_Segment_Column_No + "]");
						pic = true;
						Issues = Issues + "/n" + "Expected: " + Expected_Business_Segment + " Actual: " + Actual_Business_Segment;
					}
				}

				if (Department_Column_Displayed == true) {
					String Actual_Department = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Department_Column_No + "]");

					if (Actual_Department.equalsIgnoreCase(Expected_Department)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Department_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Department_Column_No + "]");
						pic = true;
						Issues = Issues + "/n" + "Expected: " + Expected_Department + " Actual: " + Actual_Department;
					}
				}

				if (Shift_Column_Displayed == true) {
					String Actual_Shift = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Shift_Column_No + "]");

					if (Actual_Shift.equalsIgnoreCase(Expected_Shift)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Shift_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Shift_Column_No + "]");
						pic = true;
						Issues = Issues + "/n" + "Expected: " + Expected_Shift + " Actual: " + Actual_Shift;
					}
				}

				if (Month_Column_Displayed == true) {
					String Actual_Month = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Month_Column_No + "]");

					if (Actual_Month.equalsIgnoreCase(Expected_Month)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Month_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Month_Column_No + "]");
						pic = true;
						Issues = Issues + "/n" + "Expected: " + Expected_Month + " Actual: " + Actual_Month;
					}
				}

				if (Year_Column_Displayed == true) {
					String Actual_Year = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Year_Column_No + "]");

					if (Actual_Year.equalsIgnoreCase(String.valueOf(Expected_Year))) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Year_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Year_Column_No + "]");
						pic = true;
						Issues = Issues + "/n" + "Expected: " + Expected_Year + " Actual: " + Actual_Year;
					}
				}

				if (Applied_Date_Column_Displayed == true) {
					String Actual_Applied_Date = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Applied_Date_Column_No + "]");
					String Expected_Applied_Date = Sanction_Applicant_Details.get_Applicant_Today_Date();

					if (Actual_Applied_Date.equalsIgnoreCase(Expected_Applied_Date)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Applied_Date_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Applied_Date_Column_No + "]");
						pic = true;
						Issues = Issues + "/n" + "Expected: " + Expected_Applied_Date + " Actual: " + Actual_Applied_Date;
					}
				}

				if (Applied_By_Column_Displayed == true) {
					String Actual_Applied_By = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Applied_By_Column_No + "]");
					String Expected_Applied_By =Application_Applied_By;

					if (Actual_Applied_By.equalsIgnoreCase(Expected_Applied_By)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Applied_By_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Applied_By_Column_No + "]");
						pic = true;
						Issues = Issues + "/n" + "Expected: " + Expected_Applied_By + " Actual: " + Actual_Applied_By;
					}
				}
				
				
				if (Manager_Column_Displayed == true) {
					String Actual_Manager = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Manager_Column_No + "]");
					String Expected_Manager =Sanction_Applicant_Details.get_Applicant_Reporting_Manager();

					if (Actual_Manager.contains(Expected_Manager)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Manager_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Manager_Column_No + "]");
						pic = true;
						Issues = Issues + "/n" + "Expected: " + Expected_Manager + " Actual: " + Actual_Manager;
					}
				}
				
				if (Status_Column_Displayed == true) {
					String Actual_Status = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Status_Column_No + "]");
					String Expected_Status ="Pending";

					if (Actual_Status.contains(Expected_Status)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Status_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Status_Column_No + "]");
						pic = true;
						Issues = Issues + "/n" + "Expected: " + Expected_Status + " Actual: " + Actual_Status;
					}
				}
				
				if (View_Column_Displayed == true) {
					ds.xClick(BaseXpath + "[" + a + "]/td[" + View_Column_No + "]/a");
					String domain = Sanction_Applicant_Details.get_Applicant_Login_ID().split("@")[1];
					
					for(int aa=1;aa<=8;aa++) {
						String ApproverID=ds.XpGetText("//tr[@id='ctl00_ContentPlaceHolder2_trTrack']//tr[2]/td["+(aa+1)+"]/div");
						if(!(ApproverID.isBlank()||ApproverID.isEmpty())) {
							ApproverID=ApproverID.split("Manager")[1].split(":")[1].split("-")[0].replace(" ", "");
							System.out.println("Approver ID="+ApproverID);
							Sanction_Application_Creation.getRow(12).createCell(1).setCellValue(aa);
							Sanction_Application_Creation.getRow(aa+12).createCell(1).setCellValue(ApproverID+"@"+domain);
						}else {
							break;
						}
					}
					ex.SanctionApplicationFileWrite();
				}
				
				if(pic ==true) {						
					ds.TakeScreenshotOnImage("Application details was not showing properly in records table In ESS Side ",Issues,FolderName);
				}

				ds.xClick("//table[@id='tblrp']/tbody/tr["+a+"]/td[2]/a");
				break;
			}
		}


	}

	
	@Test(priority = 4,dependsOnMethods = "ESS_Sanction_Applicant_Side_Application_Finding")
	public static void Ess_Saved_Sanction_Application_Validation_and_Recheck_Data() throws Exception {
		ds.ImpWait(5);
		Sheet Sanction_Application_Creation = ex.SanctionApplicationGetSheet("Sanction_Application_Creation");

		//Element ID Values
		String monthID = "ctl00_ContentPlaceHolder2_ddlmonth";
		String yearID = "ctl00_ContentPlaceHolder2_ddlYear_WhosOff";
		String branchID = "ctl00_ContentPlaceHolder2_ddl_branch";
		String segmentID = "ctl00_ContentPlaceHolder2_ddlUnit";
		String departmentID = "ctl00_ContentPlaceHolder2_ddlDepartment";
		String EmployeeID = "ctl00_ContentPlaceHolder2_lblemp";
		String reportingManagerID = "ctl00_ContentPlaceHolder2_lblEmployeeSupervisor";
		String shiftID = "ctl00_ContentPlaceHolder2_ddlShift";
		String ssId = "ctl00_ContentPlaceHolder2_txtSSId";
		String fromDateID = "ctl00_ContentPlaceHolder2_txtFrom_Date";
		String toDateID = "ctl00_ContentPlaceHolder2_txtTodate";
		String ssPresentID = "ctl00_ContentPlaceHolder2_txtSSPresent";
		String ssNewID = "ctl00_ContentPlaceHolder2_txtSSNew";


		// After Submission Data Validation Start		
		String Actual_Month = ds.idGetSelectedDropdownValue(monthID);        
		String Actual_Year = ds.idGetSelectedDropdownValue(yearID);        
		String Actual_Branch = ds.idGetSelectedDropdownValue(branchID);        
		String Actual_Business_Segment = ds.idGetSelectedDropdownValue(segmentID);        
		String Actual_Department = ds.idGetSelectedDropdownValue(departmentID);        
		String Actual_Employee = ds.idGetText(EmployeeID);  
		String Actual_ReportingManager = ds.idGetText(reportingManagerID);  
		String Actual_Shift = ds.idGetSelectedDropdownValue(shiftID);
		String Actual_SS_ID = ds.IDGetAttriVal(ssId, "value");        
		String Actual_SS_Change_Dated_From = ds.IDGetAttriVal(fromDateID, "value");
		String Actual_SS_Change_Dated_To = ds.IDGetAttriVal(toDateID, "value");
		String Actual_SS_Present = ds.IDGetAttriVal(ssPresentID, "value");
		String Actual_SS_New = ds.IDGetAttriVal(ssNewID, "value");


		String Expected_Reporting_Manager= Sanction_Applicant_Details.get_Applicant_Reporting_Manager();		
		String Expected_Employee = Sanction_Applicant_Details.get_Applicant_User_Name();
		String Expected_Month			 = Sanction_Applicant_Details.get_Sanction_Month();
		int Expected_Year				 = Sanction_Applicant_Details.get_Sanction_Year();
		String Expected_Branch			 = Sanction_Applicant_Details.get_Sanction_Branch();
		String Expected_Business_Segment = Sanction_Applicant_Details.get_Sanction_Business_Segment();
		String Expected_Department		 = Sanction_Applicant_Details.get_Sanction_Department();
		String Expected_Shift			 = Sanction_Applicant_Details.get_Sanction_Shift();
		int Expected_SS_ID				 = Sanction_Applicant_Details.get_Sanction_SS_ID();
		int Expected_SS_Change_Dated_From= Sanction_Applicant_Details.get_Sanction_SS_Change_Dated_From();
		int Expected_SS_Change_Dated_To	 = Sanction_Applicant_Details.get_Sanction_SS_Change_Dated_To();
		int Expected_SS_Present			 = Sanction_Applicant_Details.get_Sanction_SS_Present();
		int Expected_SS_New				 = Sanction_Applicant_Details.get_Sanction_SS_New();
		boolean Add_New_Dates_Data		 = Sanction_Applicant_Details.get_Sanction_Add_New_Dates_Data();

		boolean pic = false;
		String Issues ="";

		// Compare Month
		if(Actual_Month.equalsIgnoreCase(Expected_Month)) {
			ds.makeGreen("id", monthID);
		} else {
			ds.makeRed("id", monthID);
			pic = true;
			Issues = Issues + "\n" + "Month Details Not Matching, Expected Month: " + Expected_Month + ", Actual Month: " + Actual_Month;
		}

		// Compare Year
		if(Actual_Year.equalsIgnoreCase(String.valueOf(Expected_Year))) {
			ds.makeGreen("id", yearID);
		} else {
			ds.makeRed("id", yearID);
			pic = true;
			Issues = Issues + "\n" + "Year Details Not Matching, Expected Year: " + Expected_Year + ", Actual Year: " + Actual_Year;
		}

		// Compare Branch
		if(Actual_Branch.equalsIgnoreCase(Expected_Branch)) {
			ds.makeGreen("id", branchID);
		} else {
			ds.makeRed("id", branchID);
			pic = true;
			Issues = Issues + "\n" + "Branch Details Not Matching, Expected Branch: " + Expected_Branch + ", Actual Branch: " + Actual_Branch;
		}

		// Compare Business Segment
		if(Actual_Business_Segment.equalsIgnoreCase(Expected_Business_Segment)) {
			ds.makeGreen("id", segmentID);
		} else {
			ds.makeRed("id", segmentID);
			pic = true;
			Issues = Issues + "\n" + "Business Segment Details Not Matching, Expected Business Segment: " + Expected_Business_Segment + ", Actual Business Segment: " + Actual_Business_Segment;
		}

		// Compare Department
		if(Actual_Department.equalsIgnoreCase(Expected_Department)) {
			ds.makeGreen("id", departmentID);
		} else {
			ds.makeRed("id", departmentID);
			pic = true;
			Issues = Issues + "\n" + "Department Details Not Matching, Expected Department: " + Expected_Department + ", Actual Department: " + Actual_Department;
		}

		// Compare Employee Login ID
		if(Actual_Employee.contains(Expected_Employee)) {
			ds.makeGreen("id", EmployeeID);
		} else {
			ds.makeRed("id", EmployeeID);
			pic = true;
			Issues = Issues + "\n" + "Employee Login ID Details Not Matching, Expected Employee : " + Expected_Employee + ", Actual Employee : " + Actual_Employee;
		}

		// Compare Reporting Manager
		if(Actual_ReportingManager.contains(Expected_Reporting_Manager)) {
			ds.makeGreen("id", reportingManagerID);
		} else {
			ds.makeRed("id", reportingManagerID);
			pic = true;
			Issues = Issues + "\n" + "Employee Login ID Details Not Matching, Expected Employee : " + Expected_Reporting_Manager + ", Actual Employee : " + Actual_ReportingManager;
		}

		// Compare Shift
		if(Actual_Shift.equalsIgnoreCase(Expected_Shift)) {
			ds.makeGreen("id", shiftID);
		} else {
			ds.makeRed("id", shiftID);
			pic = true;
			Issues = Issues + "\n" + "Shift Details Not Matching, Expected Shift: " + Expected_Shift + ", Actual Shift: " + Actual_Shift;
		}

		// Compare SS ID
		if(Actual_SS_ID.equalsIgnoreCase(String.valueOf(Expected_SS_ID))) {
			ds.makeGreen("id", ssId);
		} else {
			ds.makeRed("id", ssId);
			pic = true;
			Issues = Issues + "\n" + "SS ID Details Not Matching, Expected SS ID: " + Expected_SS_ID + ", Actual SS ID: " + Actual_SS_ID;
		}

		// Compare SS Change Date From
		if(Actual_SS_Change_Dated_From.startsWith(String.valueOf(Expected_SS_Change_Dated_From))) {
			ds.makeGreen("id", fromDateID);
		} else {
			ds.makeRed("id", fromDateID);
			pic = true;
			Issues = Issues + "\n" + "SS Change Date From Details Not Matching, Expected From Date: " + Expected_SS_Change_Dated_From + ", Actual From Date: " + Actual_SS_Change_Dated_From;
		}

		// Compare SS Change Date To
		if(Actual_SS_Change_Dated_To.startsWith(String.valueOf(Expected_SS_Change_Dated_To))) {
			ds.makeGreen("id", toDateID);
		} else {
			ds.makeRed("id", toDateID);
			pic = true;
			Issues = Issues + "\n" + "SS Change Date To Details Not Matching, Expected To Date: " + Expected_SS_Change_Dated_To + ", Actual To Date: " + Actual_SS_Change_Dated_To;
		}

		// Compare SS Present
		if(Actual_SS_Present.equalsIgnoreCase(String.valueOf(Expected_SS_Present))) {
			ds.makeGreen("id", ssPresentID);
		} else {
			ds.makeRed("id", ssPresentID);
			pic = true;
			Issues = Issues + "\n" + "SS Present Details Not Matching, Expected SS Present: " + Expected_SS_Present + ", Actual SS Present: " + Actual_SS_Present;
		}

		// Compare SS New
		if(Actual_SS_New.equalsIgnoreCase(String.valueOf(Expected_SS_New))) {
			ds.makeGreen("id", ssNewID);
		} else {
			ds.makeRed("id", ssNewID);
			pic = true;
			Issues = Issues + "\n" + "SS New Details Not Matching, Expected SS New: " + Expected_SS_New + ", Actual SS New: " + Actual_SS_New;
		}

		// Output the issues if any
		if (pic) {
			ds.TakeScreenshotOnImage("User Data Not Matching with Expected Data ",Issues,FolderName);
			Issues = "";
			pic =false;
		} 


		String BaseXpath = "//table[@id='ctl00_ContentPlaceHolder2_GridView1']//tbody/tr[2]/td";

		int totalDates = ds.xTotalRecords(BaseXpath);
		int limit =0;
		// Validating the dates as per user added dates count and Current month dates count
		if(totalDates>Expected_SS_Change_Dated_To) {
			limit = Expected_SS_Change_Dated_To;
		}else {
			limit = totalDates;
		}



		// Previous days Disable validation 
		for(int i =1;i<Expected_SS_Change_Dated_From;i++) {
			boolean disabled = ds.xEnabled(BaseXpath+"["+i+"]/input");

			if(disabled==false) {
				ds.makeGreen("x", BaseXpath+"["+i+"]/input");
			}else{
				pic=true;
				ds.makeRed("x", BaseXpath+"["+i+"]/input");
				Issues = Issues+"/n "+i+" Date is not disabled after Creating Application ";
			}
		}


		// Comparing the data in the table

		for(int i =Expected_SS_Change_Dated_From;i<=limit;i++) {
			boolean Enabled = ds.xEnabled(BaseXpath+"["+i+"]/input");
			if(Enabled==true) {
				ds.makeGreen("x", BaseXpath+"["+i+"]");
			}else{
				pic=true;
				ds.makeRed("x", BaseXpath+"["+i+"]");
				Issues = Issues+"/n "+i+" Date is not Enabled after Creating Application ";
			}


			int ActualStrentRequiredForDate =Integer.valueOf(ds.XpGetAttriVal(BaseXpath+"["+i+"]/input","value"));
			int ExpectedStrentRequiredForDate =0;


			if(Add_New_Dates_Data==true) {
				ExpectedStrentRequiredForDate = (int)Sanction_Application_Creation.getRow(8).getCell(i).getNumericCellValue();
			}else {
				ExpectedStrentRequiredForDate =Expected_SS_New;
			}

			if(ActualStrentRequiredForDate==ExpectedStrentRequiredForDate) {
				ds.makeGreen("x", BaseXpath+"["+i+"]/input");
			}else{
				pic=true;
				ds.makeRed("x", BaseXpath+"["+i+"]/input");
				Issues = Issues+"/n for "+i+" Date Expected Strength is:"+ExpectedStrentRequiredForDate+" Bus showing Actual Strength: "+ActualStrentRequiredForDate;
			}

		}


		// After days Disable validation 
		for(int i =Expected_SS_Change_Dated_To+1;i<=totalDates;i++) {
			boolean disabled = ds.xEnabled(BaseXpath+"["+i+"]/input");

			if(disabled==false) {
				ds.makeGreen("x", BaseXpath+"["+i+"]/input");
			}else{
				pic=true;
				ds.makeRed("x", BaseXpath+"["+i+"]/input");
				Issues = Issues+"/n "+i+" Date is not disabled after Creating Application ";
			}
		}

		if(pic ==true) {
			ds.TakeScreenshotOnImage("Dates Issue in Admin Sanction Appplication after Creating Application ",Issues, FolderName);
		}

		ds.idClick("ctl00_ContentPlaceHolder2_lnkback");
		ds.ESSLogOut();

		ex.SanctionApplicationFileWrite();
	}

	@Test(priority = 5,dependsOnMethods = "Ess_Saved_Sanction_Application_Validation_and_Recheck_Data")
	public static void Admin_Sanction_Applicant_Side_Login() throws Exception {
		
		ds.ImpWait(5);
		Sheet Admin_Data = ex.ProductionAdminGetSheet("Admin_Data");		
		String URL = Admin_Data.getRow(0).getCell(1).getStringCellValue();
		String AdminLoginID = Admin_Data.getRow(1).getCell(1).getStringCellValue();

		ds.getURL(URL);
		ds.idSendkeys("txtusename", AdminLoginID);
		ds.idSendkeys("txtpassword", "ultimatixh4m5#");
		ds.idClick("btnlogin");

		//Sanction_Applicant_Data_Gathering.Sanction_Applicant_User_Details_Gathering();

		ds.idDropDownSelect("ctl00_ContentPlaceHolder1_left_Emp_Search", "Employee Code");
		
		
		ds.ImpWait(5);

		ds.xClick("//span[normalize-space()='Loan/Claim']");
		ds.xClick("//span[normalize-space()='Production']");
		ds.xClick("//span[normalize-space()='Sanction Strength Application']");
	}

	@Test(priority = 6,dependsOnMethods = "Admin_Sanction_Applicant_Side_Login")
	public static void Admin_Sanction_Applicant_Side_Application_Finding() throws Exception {

		String Sanction_Application_ID = Sanction_Applicant_Details.get_Applicant_Sanction_Application_ID();
		ds.ImpWait(5);
		
		ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddl_search_month", Sanction_Applicant_Details.get_Sanction_Month());
		ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddl_search_year", Sanction_Applicant_Details.get_Sanction_Year());
		ds.idClick("ctl00_ContentPlaceHolder2_btnsearch_Sanc");
		Thread.sleep(2000);
		try {
			ds.idClick("ctl00_ContentPlaceHolder2_btnShowAll");
			Thread.sleep(2000);
		} catch (Exception e) {

		}



		int total_Records = ds.xTotalRecords("//table[@id='tblrp']/tbody/tr")-1;

		int Application_ID_Column_No = 0;
		int Employee_Code_Column_No = 0;
		int Branch_Column_No = 0;
		int Business_Segment_Column_No = 0;
		int Department_Column_No = 0;
		int Shift_Column_No = 0;
		int Month_Column_No = 0;
		int Year_Column_No = 0;
		int Applied_Date_Column_No = 0;
		int Applied_By_Column_No = 0;
		int Manager_Column_No = 0;
		int Status_Column_No = 0;
		
		boolean Employee_Code_Column_Displayed = false;
		boolean Branch_Column_Displayed = false;
		boolean Business_Segment_Column_Displayed = false;
		boolean Department_Column_Displayed = false;
		boolean Shift_Column_Displayed = false;
		boolean Month_Column_Displayed = false;
		boolean Year_Column_Displayed = false;
		boolean Applied_Date_Column_Displayed = false;
		boolean Applied_By_Column_Displayed = false;
		boolean Manager_Column_Displayed = false;
		boolean Status_Column_Displayed = false;
		

		int totalTableHeaders = ds.xTotalRecords("//table[@id='tblrp']//th");

		for(int i=1; i<= totalTableHeaders; i++) {

			String HeaderName = ds.XpGetText("//table[@id='tblrp']//th["+i+"]");

			if(HeaderName.contains("Application ID")) {
				Application_ID_Column_No = i;
			}

			if(HeaderName.contains("Employee Code")) {
				Employee_Code_Column_Displayed = true;
				Employee_Code_Column_No = i;
			}

			if(HeaderName.contains("Branch Name")) {
				Branch_Column_Displayed = true;
				Branch_Column_No = i;
			}

			if(HeaderName.contains("Business Segment Name")) {
				Business_Segment_Column_Displayed = true;
				Business_Segment_Column_No = i;
			}

			if(HeaderName.contains("Department Name")) {
				Department_Column_Displayed = true;
				Department_Column_No = i;
			}

			if(HeaderName.contains("Shift Name")) {
				Shift_Column_Displayed = true;
				Shift_Column_No = i;
			}

			if(HeaderName.contains("Month")) {
				Month_Column_Displayed = true;
				Month_Column_No = i;
			}

			if(HeaderName.contains("Year")) {
				Year_Column_Displayed = true;
				Year_Column_No = i;
			}

			if(HeaderName.contains("App. Date")) {
				Applied_Date_Column_Displayed = true;
				Applied_Date_Column_No = i;
			}

			if(HeaderName.contains("App. User")) {
				Applied_By_Column_Displayed = true;
				Applied_By_Column_No = i;
			}
			
			if(HeaderName.contains("Manager")) {
				Manager_Column_Displayed = true;
				Manager_Column_No = i;
			}
			
			if(HeaderName.contains("Status")) {
				Status_Column_Displayed = true;
				Status_Column_No = i;
			}

			
		}

		String Expected_Employee_Code = Sanction_Applicant_Details.get_Applicant_User_ID();
		String Expected_Month			 = Sanction_Applicant_Details.get_Sanction_Month();
		int Expected_Year				 = Sanction_Applicant_Details.get_Sanction_Year();
		String Expected_Branch			 = Sanction_Applicant_Details.get_Sanction_Branch();
		String Expected_Business_Segment = Sanction_Applicant_Details.get_Sanction_Business_Segment();
		String Expected_Department		 = Sanction_Applicant_Details.get_Sanction_Department();
		String Expected_Shift			 = Sanction_Applicant_Details.get_Sanction_Shift();
		
		String BaseXpath = "//table[@id='tblrp']/tbody/tr";

		boolean pic = false;
		String Issues = "";

		for(int a =1; a<=total_Records;a++) {
			String ID = ds.XpGetText(BaseXpath+"["+a+"]/td["+Application_ID_Column_No+"]/a");
			
			if(ID.equalsIgnoreCase(Sanction_Application_ID)) {
				
				ds.makeGreen("x", (BaseXpath+"["+a+"]/td["+Application_ID_Column_No+"]/a"));

				// If application ID is matched with the Expected id then validation begun
				if(Employee_Code_Column_Displayed==true){
					String Actual_Employee_Code = ds.XpGetText((BaseXpath+"["+a+"]/td["+Employee_Code_Column_No+"]/a"));

					if(Actual_Employee_Code.equalsIgnoreCase(Expected_Employee_Code)) {
						ds.makeGreen("x", (BaseXpath+"["+a+"]/td["+Employee_Code_Column_No+"]/a"));
					}else {
						ds.makeRed("x", (BaseXpath+"["+a+"]/td["+Employee_Code_Column_No+"]/a"));
						pic = true;
						Issues = Issues+"/n"+"Expected: "+Expected_Employee_Code+" Actual: "+Actual_Employee_Code;
					}

				}
				if (Branch_Column_Displayed == true) {
					String Actual_Branch = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Branch_Column_No + "]");

					if (Actual_Branch.equalsIgnoreCase(Expected_Branch)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Branch_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Branch_Column_No + "]");
						pic = true;
						Issues = Issues + "/n" + "Expected: " + Expected_Branch + " Actual: " + Actual_Branch;
					}
				}

				if (Business_Segment_Column_Displayed == true) {
					String Actual_Business_Segment = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Business_Segment_Column_No + "]");

					if (Actual_Business_Segment.equalsIgnoreCase(Expected_Business_Segment)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Business_Segment_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Business_Segment_Column_No + "]");
						pic = true;
						Issues = Issues + "/n" + "Expected: " + Expected_Business_Segment + " Actual: " + Actual_Business_Segment;
					}
				}

				if (Department_Column_Displayed == true) {
					String Actual_Department = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Department_Column_No + "]");

					if (Actual_Department.equalsIgnoreCase(Expected_Department)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Department_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Department_Column_No + "]");
						pic = true;
						Issues = Issues + "/n" + "Expected: " + Expected_Department + " Actual: " + Actual_Department;
					}
				}

				if (Shift_Column_Displayed == true) {
					String Actual_Shift = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Shift_Column_No + "]");

					if (Actual_Shift.equalsIgnoreCase(Expected_Shift)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Shift_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Shift_Column_No + "]");
						pic = true;
						Issues = Issues + "/n" + "Expected: " + Expected_Shift + " Actual: " + Actual_Shift;
					}
				}

				if (Month_Column_Displayed == true) {
					String Actual_Month = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Month_Column_No + "]");

					if (Actual_Month.equalsIgnoreCase(Expected_Month)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Month_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Month_Column_No + "]");
						pic = true;
						Issues = Issues + "/n" + "Expected: " + Expected_Month + " Actual: " + Actual_Month;
					}
				}

				if (Year_Column_Displayed == true) {
					String Actual_Year = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Year_Column_No + "]");

					if (Actual_Year.equalsIgnoreCase(String.valueOf(Expected_Year))) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Year_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Year_Column_No + "]");
						pic = true;
						Issues = Issues + "/n" + "Expected: " + Expected_Year + " Actual: " + Actual_Year;
					}
				}

				if (Applied_Date_Column_Displayed == true) {
					String Actual_Applied_Date = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Applied_Date_Column_No + "]");
					String Expected_Applied_Date = Sanction_Applicant_Details.get_Applicant_Today_Date();

					if (Actual_Applied_Date.equalsIgnoreCase(Expected_Applied_Date)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Applied_Date_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Applied_Date_Column_No + "]");
						pic = true;
						Issues = Issues + "/n" + "Expected: " + Expected_Applied_Date + " Actual: " + Actual_Applied_Date;
					}
				}

				if (Applied_By_Column_Displayed == true) {
					String Actual_Applied_By = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Applied_By_Column_No + "]");
					String Expected_Applied_By =Application_Applied_By;

					if (Actual_Applied_By.equalsIgnoreCase(Expected_Applied_By)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Applied_By_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Applied_By_Column_No + "]");
						pic = true;
						Issues = Issues + "/n" + "Expected: " + Expected_Applied_By + " Actual: " + Actual_Applied_By;
					}
				}
				
				
				if (Manager_Column_Displayed == true) {
					String Actual_Manager = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Manager_Column_No + "]");
					String Expected_Manager =Sanction_Applicant_Details.get_Applicant_Reporting_Manager();

					if (Actual_Manager.contains(Expected_Manager)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Manager_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Manager_Column_No + "]");
						pic = true;
						Issues = Issues + "/n" + "Expected: " + Expected_Manager + " Actual: " + Actual_Manager;
					}
				}
				
				if (Status_Column_Displayed == true) {
					String Actual_Status = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Status_Column_No + "]");
					String Expected_Status ="Pending";

					if (Actual_Status.contains(Expected_Status)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Status_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Status_Column_No + "]");
						pic = true;
						Issues = Issues + "/n" + "Expected: " + Expected_Status + " Actual: " + Actual_Status;
					}
				}
				
				if(pic ==true) {						
					ds.TakeScreenshotOnImage("Application details was not showing properly in records table In Admin Side ",Issues,FolderName);
				}

				ds.xClick("//table[@id='tblrp']/tbody/tr["+a+"]/td[2]/a");
				Assert.assertTrue(true);
				break;
			}
		}







	}

	@Test(priority = 7,dependsOnMethods = "Admin_Sanction_Applicant_Side_Application_Finding")
	public static void Sanction_Admin_Side_Application_Data_Validation() throws Exception {		
		Sheet Sanction_Application_Creation = ex.SanctionApplicationGetSheet("Sanction_Application_Creation");

		//Element ID Values
		String monthID = "ctl00_ContentPlaceHolder2_ddlmonth";
		String yearID = "ctl00_ContentPlaceHolder2_ddlYear_WhosOff";
		String branchID = "ctl00_ContentPlaceHolder2_ddl_branch";
		String segmentID = "ctl00_ContentPlaceHolder2_ddlUnit";
		String departmentID = "ctl00_ContentPlaceHolder2_ddlDepartment";
		String EmployeeID = "ctl00_ContentPlaceHolder2_ddl_emp";
		String shiftID = "ctl00_ContentPlaceHolder2_ddlShift";
		String ssId = "ctl00_ContentPlaceHolder2_txtSSId";
		String fromDateID = "ctl00_ContentPlaceHolder2_txtFrom_Date";
		String toDateID = "ctl00_ContentPlaceHolder2_txtTodate";
		String ssPresentID = "ctl00_ContentPlaceHolder2_txtSSPresent";
		String ssNewID = "ctl00_ContentPlaceHolder2_txtSSNew";


		// After Submission Data Validation Start		
		String Actual_Month = ds.idGetSelectedDropdownValue(monthID);        
		String Actual_Year = ds.idGetSelectedDropdownValue(yearID);        
		String Actual_Branch = ds.idGetSelectedDropdownValue(branchID);        
		String Actual_Business_Segment = ds.idGetSelectedDropdownValue(segmentID);        
		String Actual_Department = ds.idGetSelectedDropdownValue(departmentID);        
		String Actual_Employee = ds.idGetSelectedDropdownValue(EmployeeID);
		String Actual_Shift = ds.idGetSelectedDropdownValue(shiftID);
		String Actual_SS_ID = ds.IDGetAttriVal(ssId, "value");        
		String Actual_SS_Change_Dated_From = ds.IDGetAttriVal(fromDateID, "value");
		String Actual_SS_Change_Dated_To = ds.IDGetAttriVal(toDateID, "value");
		String Actual_SS_Present = ds.IDGetAttriVal(ssPresentID, "value");
		String Actual_SS_New = ds.IDGetAttriVal(ssNewID, "value");

		String Expected_Employee_ID = Sanction_Applicant_Details.get_Applicant_User_ID();
		String Expected_Month			 = Sanction_Applicant_Details.get_Sanction_Month();
		int Expected_Year				 = Sanction_Applicant_Details.get_Sanction_Year();
		String Expected_Branch			 = Sanction_Applicant_Details.get_Sanction_Branch();
		String Expected_Business_Segment = Sanction_Applicant_Details.get_Sanction_Business_Segment();
		String Expected_Department		 = Sanction_Applicant_Details.get_Sanction_Department();
		String Expected_Shift			 = Sanction_Applicant_Details.get_Sanction_Shift();
		int Expected_SS_ID				 = Sanction_Applicant_Details.get_Sanction_SS_ID();
		int Expected_SS_Change_Dated_From= Sanction_Applicant_Details.get_Sanction_SS_Change_Dated_From();
		int Expected_SS_Change_Dated_To	 = Sanction_Applicant_Details.get_Sanction_SS_Change_Dated_To();
		int Expected_SS_Present			 = Sanction_Applicant_Details.get_Sanction_SS_Present();
		int Expected_SS_New				 = Sanction_Applicant_Details.get_Sanction_SS_New();
		boolean Add_New_Dates_Data		 = Sanction_Applicant_Details.get_Sanction_Add_New_Dates_Data();

		boolean pic = false;
		String Issues ="";

		// Compare Month
		if(Actual_Month.equalsIgnoreCase(Expected_Month)) {
			ds.makeGreen("id", monthID);
		} else {
			ds.makeRed("id", monthID);
			pic = true;
			Issues = Issues + "\n" + "Month Details Not Matching, Expected Month: " + Expected_Month + ", Actual Month: " + Actual_Month;
		}

		// Compare Year
		if(Actual_Year.equalsIgnoreCase(String.valueOf(Expected_Year))) {
			ds.makeGreen("id", yearID);
		} else {
			ds.makeRed("id", yearID);
			pic = true;
			Issues = Issues + "\n" + "Year Details Not Matching, Expected Year: " + Expected_Year + ", Actual Year: " + Actual_Year;
		}

		// Compare Branch
		if(Actual_Branch.equalsIgnoreCase(Expected_Branch)) {
			ds.makeGreen("id", branchID);
		} else {
			ds.makeRed("id", branchID);
			pic = true;
			Issues = Issues + "\n" + "Branch Details Not Matching, Expected Branch: " + Expected_Branch + ", Actual Branch: " + Actual_Branch;
		}

		// Compare Business Segment
		if(Actual_Business_Segment.equalsIgnoreCase(Expected_Business_Segment)) {
			ds.makeGreen("id", segmentID);
		} else {
			ds.makeRed("id", segmentID);
			pic = true;
			Issues = Issues + "\n" + "Business Segment Details Not Matching, Expected Business Segment: " + Expected_Business_Segment + ", Actual Business Segment: " + Actual_Business_Segment;
		}

		// Compare Department
		if(Actual_Department.equalsIgnoreCase(Expected_Department)) {
			ds.makeGreen("id", departmentID);
		} else {
			ds.makeRed("id", departmentID);
			pic = true;
			Issues = Issues + "\n" + "Department Details Not Matching, Expected Department: " + Expected_Department + ", Actual Department: " + Actual_Department;
		}

		
		// Compare Employee Login ID
		if(Actual_Employee.contains(Expected_Employee_ID)) {
			ds.makeGreen("id", EmployeeID);
		} else {
			ds.makeRed("id", EmployeeID);
			pic = true;
			Issues = Issues + "\n" + "Employee Login ID Details Not Matching, Expected Employee : " + Expected_Employee_ID + ", Actual Employee : " + Actual_Employee;
		}
		

		// Compare Shift
		if(Actual_Shift.equalsIgnoreCase(Expected_Shift)) {
			ds.makeGreen("id", shiftID);
		} else {
			ds.makeRed("id", shiftID);
			pic = true;
			Issues = Issues + "\n" + "Shift Details Not Matching, Expected Shift: " + Expected_Shift + ", Actual Shift: " + Actual_Shift;
		}

		// Compare SS ID
		if(Actual_SS_ID.equalsIgnoreCase(String.valueOf(Expected_SS_ID))) {
			ds.makeGreen("id", ssId);
		} else {
			ds.makeRed("id", ssId);
			pic = true;
			Issues = Issues + "\n" + "SS ID Details Not Matching, Expected SS ID: " + Expected_SS_ID + ", Actual SS ID: " + Actual_SS_ID;
		}

		// Compare SS Change Date From
		if(Actual_SS_Change_Dated_From.startsWith(String.valueOf(Expected_SS_Change_Dated_From))) {
			ds.makeGreen("id", fromDateID);
		} else {
			ds.makeRed("id", fromDateID);
			pic = true;
			Issues = Issues + "\n" + "SS Change Date From Details Not Matching, Expected From Date: " + Expected_SS_Change_Dated_From + ", Actual From Date: " + Actual_SS_Change_Dated_From;
		}

		// Compare SS Change Date To
		if(Actual_SS_Change_Dated_To.startsWith(String.valueOf(Expected_SS_Change_Dated_To))) {
			ds.makeGreen("id", toDateID);
		} else {
			ds.makeRed("id", toDateID);
			pic = true;
			Issues = Issues + "\n" + "SS Change Date To Details Not Matching, Expected To Date: " + Expected_SS_Change_Dated_To + ", Actual To Date: " + Actual_SS_Change_Dated_To;
		}

		// Compare SS Present
		if(Actual_SS_Present.equalsIgnoreCase(String.valueOf(Expected_SS_Present))) {
			ds.makeGreen("id", ssPresentID);
		} else {
			ds.makeRed("id", ssPresentID);
			pic = true;
			Issues = Issues + "\n" + "SS Present Details Not Matching, Expected SS Present: " + Expected_SS_Present + ", Actual SS Present: " + Actual_SS_Present;
		}

		// Compare SS New
		if(Actual_SS_New.equalsIgnoreCase(String.valueOf(Expected_SS_New))) {
			ds.makeGreen("id", ssNewID);
		} else {
			ds.makeRed("id", ssNewID);
			pic = true;
			Issues = Issues + "\n" + "SS New Details Not Matching, Expected SS New: " + Expected_SS_New + ", Actual SS New: " + Actual_SS_New;
		}

		// Output the issues if any
		if (pic) {
			ds.TakeScreenshotOnImage("User Data Not Matching with Expected Data ",Issues,FolderName);
			Issues = "";
			pic =false;
		} 


		String BaseXpath = "//table[@id='ctl00_ContentPlaceHolder2_GridView1']//tbody/tr[2]/td";

		int totalDates = ds.xTotalRecords(BaseXpath);
		int limit =0;
		// Validating the dates as per user added dates count and Current month dates count
		if(totalDates>Expected_SS_Change_Dated_To) {
			limit = Expected_SS_Change_Dated_To;
		}else {
			limit = totalDates;
		}



		// Previous days Disable validation 
		for(int i =1;i<Expected_SS_Change_Dated_From;i++) {
			boolean disabled = ds.xEnabled(BaseXpath+"["+i+"]/input");

			if(disabled==false) {
				ds.makeGreen("x", BaseXpath+"["+i+"]/input");
			}else{
				pic=true;
				ds.makeRed("x", BaseXpath+"["+i+"]/input");
				Issues = Issues+"/n "+i+" Date is not disabled after Creating Application ";
			}
		}


		// Comparing the data in the table

		for(int i =Expected_SS_Change_Dated_From;i<=limit;i++) {
			boolean Enabled = ds.xEnabled(BaseXpath+"["+i+"]/input");
			if(Enabled==true) {
				ds.makeGreen("x", BaseXpath+"["+i+"]");
			}else{
				pic=true;
				ds.makeRed("x", BaseXpath+"["+i+"]");
				Issues = Issues+"/n "+i+" Date is not Enabled after Creating Application ";
			}


			int ActualStrentRequiredForDate =Integer.valueOf(ds.XpGetAttriVal(BaseXpath+"["+i+"]/input","value"));
			int ExpectedStrentRequiredForDate =0;


			if(Add_New_Dates_Data==true) {
				ExpectedStrentRequiredForDate = (int)Sanction_Application_Creation.getRow(8).getCell(i).getNumericCellValue();
			}else {
				ExpectedStrentRequiredForDate =Expected_SS_New;
			}

			if(ActualStrentRequiredForDate==ExpectedStrentRequiredForDate) {
				ds.makeGreen("x", BaseXpath+"["+i+"]/input");
			}else{
				pic=true;
				ds.makeRed("x", BaseXpath+"["+i+"]/input");
				Issues = Issues+"/n for "+i+" Date Expected Strength is:"+ExpectedStrentRequiredForDate+" Bus showing Actual Strength: "+ActualStrentRequiredForDate;
			}

		}


		// After days Disable validation 
		for(int i =Expected_SS_Change_Dated_To+1;i<=totalDates;i++) {
			boolean disabled = ds.xEnabled(BaseXpath+"["+i+"]/input");

			if(disabled==false) {
				ds.makeGreen("x", BaseXpath+"["+i+"]/input");
			}else{
				pic=true;
				ds.makeRed("x", BaseXpath+"["+i+"]/input");
				Issues = Issues+"/n "+i+" Date is not disabled after Creating Application ";
			}
		}

		if(pic ==true) {
			ds.TakeScreenshotOnImage("Dates Issue in Admin Sanction Appplication after Creating Application ",Issues, FolderName);
		}

		//ds.idClick("ctl00_ContentPlaceHolder2_lnkback");


	}

	@Test(priority = 7,dependsOnMethods = "Sanction_Admin_Side_Application_Data_Validation")
	public static void Sanction_Admin_LogOut() {
		ds.AdminLogOut();

	}
	
	
	
	
	
	
	
}
=======
package ESS_Side;

import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Sheet;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import Admin_Side.*;
import BaseSetup.DriverSetup;
import CommonClasses.ProductionExcelFIleHandler;
import CommonClasses.Sanction_Applicant_Details;

public class ESS_Sanction_Application_Creation {

	
	public static DriverSetup ds = new DriverSetup();
	public static ProductionExcelFIleHandler ex = new ProductionExcelFIleHandler();
	public static List<String> AdminSideTotalExsitingSanctionRecordsIDs = new ArrayList<String>();
	static String FolderName = "ESS_Sanction_Application_Creation";
	public static String Application_Applied_By = "";


	public static void All_Files_Open() throws Exception {
		ex.ProductionAdminFileOpen();
	}

	@AfterClass
	public static void All_Files_close() throws Exception {
		ex.ProductionAdminFileClose();
	}



	@Test(priority = 1)
	public static void Sanction_Applicant_Login() throws Exception {
		ds.ImpWait(1);
		
		String URL = Sanction_Applicant_Details.get_URL();
		Application_Applied_By =Sanction_Applicant_Details.get_Applicant_Login_ID();
		boolean data_Gathering = Sanction_Applicant_Details.get_User_Masters_Data_Gathering();
		
		if(data_Gathering==true) {
			Masters_Data_Gethering.Admin_Login();
			Masters_Data_Gethering.Admin_Business_Segment_Data_Gathering();
			Masters_Data_Gethering.Admin_Department_Data_Gathering();
			Masters_Data_Gethering.Admin_Shift_Data_Gathering();
			Sanction_Applicant_Data_Gathering.Sanction_Applicant_User_Details_Gathering();
			Sanction_Applicant_Data_Gathering.Production_Admin_LogOut();
		}
		
		ds.getURL(URL);
		ds.idSendkeys("txtusename",Application_Applied_By);
		ds.idSendkeys("txtpassword","ultimatixh4m5#");
		ds.idClick("btnlogin");

		try {
			ds.idClick("ctl00_lbtnEss");
		} catch (Exception e) {		}

		// Closing the Change password pop up
		try {
			ds.EnableIdElement("ctl00_ContentPlaceHolder2_btnclosepopup");
			ds.idClick("ctl00_ContentPlaceHolder2_btnclosepopup");
		} catch (Exception e) {	}
		
		

		Sheet Sanction_Application_Creation = ex.SanctionApplicationGetSheet("Sanction_Application_Creation");
		Sanction_Application_Creation.getRow(10).createCell(1).setCellValue(Application_Applied_By);
		ex.SanctionApplicationFileWrite();

	}

	
	@Test(priority = 1,dependsOnMethods = "Sanction_Applicant_Login")
	public static void ESS_Sanction_Application_Navigation() throws Exception {
		
		ds.ImpWait(5);

		ds.xClick("//a[@role='button']");
		ds.xClick("//span[normalize-space()='Claim']");
		ds.xClick("//span[normalize-space()='Production']");
		ds.xClick("//span[normalize-space()='Sanction Strength Application']");


	}


	@Test(priority = 2,dependsOnMethods = "ESS_Sanction_Application_Navigation")
	public static void ESS_Sanction_Application_Existing_Application_IDs_Storing() throws Exception {
		ds.ImpWait(5);
		
		ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddl_search_month", Sanction_Applicant_Details.get_Sanction_Month());
		ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddl_search_year", Sanction_Applicant_Details.get_Sanction_Year());
		ds.idClick("ctl00_ContentPlaceHolder2_btnsearch_Sanc");
		Thread.sleep(2000);
		try {
			ds.idClick("ctl00_ContentPlaceHolder2_btnShowAll");
			Thread.sleep(2000);
		} catch (Exception e) {

		}

		int total_Records = ds.xTotalRecords("//table[@id='tblrp']/tbody/tr")-1;
		for(int a =1; a<=total_Records;a++) {
			String ID = ds.XpGetText("//table[@id='tblrp']/tbody/tr["+a+"]/td[2]/a");
			AdminSideTotalExsitingSanctionRecordsIDs.add(ID);		
		}

	}

	@Test(priority = 3,dependsOnMethods = "ESS_Sanction_Application_Navigation")
	public static void ESS_Sanction_Application_Creating() throws Exception {
		ds.ImpWait(5);
		Sheet Sanction_Application_Creation = ex.SanctionApplicationGetSheet("Sanction_Application_Creation");

		ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");
		
		try {
			String Message = ds.XpGetText("//h2[@id='swal2-title']");
			if(Message.equalsIgnoreCase("Sanction scheme is not assigned to employee.")) {
				ds.TakeScreenshotOnImage("Scheme Not Assigned to User "+Application_Applied_By,Message,FolderName);
				Assert.assertTrue(false);
			}			
		} catch (Exception e) {

		}
		

		//String Employee_Login_ID = Sanction_Applicant_Details.get_Applicant_User_ID();
		//String Reporting_Manager= Sanction_Applicant_Details.get_Applicant_Reporting_Manager();		
		//String Employee = Sanction_Applicant_Details.get_Applicant_User_Name();
		String Month			 = Sanction_Applicant_Details.get_Sanction_Month();
		int Year				 = Sanction_Applicant_Details.get_Sanction_Year();
		String Branch			 = Sanction_Applicant_Details.get_Sanction_Branch();
		String Business_Segment  = Sanction_Applicant_Details.get_Sanction_Business_Segment();
		String Department		 = Sanction_Applicant_Details.get_Sanction_Department();
		String Shift			 = Sanction_Applicant_Details.get_Sanction_Shift();
		int SS_ID				 = Sanction_Applicant_Details.get_Sanction_SS_ID();
		int SS_Change_Dated_From = Sanction_Applicant_Details.get_Sanction_SS_Change_Dated_From();
		int SS_Change_Dated_To	 = Sanction_Applicant_Details.get_Sanction_SS_Change_Dated_To();
		int SS_Present			 = Sanction_Applicant_Details.get_Sanction_SS_Present();
		int SS_New				 = Sanction_Applicant_Details.get_Sanction_SS_New();
		boolean Add_New_Dates_Data= Sanction_Applicant_Details.get_Sanction_Add_New_Dates_Data();


		//Element ID Values
		String monthID = "ctl00_ContentPlaceHolder2_ddlmonth";
		String yearID = "ctl00_ContentPlaceHolder2_ddlYear_WhosOff";
		String branchID = "ctl00_ContentPlaceHolder2_ddl_branch";
		String segmentID = "ctl00_ContentPlaceHolder2_ddlUnit";
		String departmentID = "ctl00_ContentPlaceHolder2_ddlDepartment";		
		String shiftID = "ctl00_ContentPlaceHolder2_ddlShift";
		String ssId = "ctl00_ContentPlaceHolder2_txtSSId";
		String fromDateID = "ctl00_ContentPlaceHolder2_txtFrom_Date";
		String toDateID = "ctl00_ContentPlaceHolder2_txtTodate";
		String ssPresentID = "ctl00_ContentPlaceHolder2_txtSSPresent";
		String ssNewID = "ctl00_ContentPlaceHolder2_txtSSNew";

		ds.idDropDownSelect(monthID, Month);

		ds.idDropDownSelect(yearID, Year);
		Thread.sleep(500);
		ds.idDropDownSelect(branchID, Branch);
		Thread.sleep(500);
		ds.idDropDownSelect(segmentID, Business_Segment);
		Thread.sleep(500);
		ds.idDropDownSelect(departmentID, Department);
		Thread.sleep(500);
		ds.idDropDownSelect(shiftID, Shift);
		Thread.sleep(500);
		ds.idSendkeys(ssId, SS_ID);
		Thread.sleep(500);
		ds.idSelectDate(fromDateID, SS_Change_Dated_From, Month, Year);
		Thread.sleep(500);
		ds.idSelectDate(toDateID, SS_Change_Dated_To, Month, Year);
		Thread.sleep(500);
		ds.idSendkeys(ssPresentID, SS_Present);
		Thread.sleep(500);
		ds.idSendkeys(ssNewID, SS_New);

		Thread.sleep(1500);

		String BaseXpath = "//table[@id='ctl00_ContentPlaceHolder2_GridView1']//tbody/tr[2]/td";

		int totalDates = ds.xTotalRecords(BaseXpath);
		int limit =0;
		// Validating the dates as per user added dates count and Current month dates count
		if(totalDates>SS_Change_Dated_To) {
			limit = SS_Change_Dated_To;
		}else {
			limit = totalDates;
		}

		boolean pic = false;
		String Issues = "";


		// Auto Filled data validation
		for(int i =SS_Change_Dated_From;i<=limit;i++) {
			int ExsitingValue =Integer.valueOf(ds.XpGetAttriVal(BaseXpath+"["+i+"]/input","value"));

			if(SS_New==ExsitingValue) {
				ds.makeGreen("x", BaseXpath+"["+i+"]/input");
			}else{
				pic=true;
				ds.makeRed("x", BaseXpath+"["+i+"]/input");
				Issues = Issues+"/n "+i+" Date data is not filled with auto data ";
			}
		}
		if(pic ==true) {
			ds.TakeScreenshotOnImage("Dates data is not filled with auto data ",Issues, FolderName);
			pic = false;
			Issues = "";
		}



		// Previous days Disable validation 
		for(int i =1;i<SS_Change_Dated_From;i++) {
			boolean disabled = ds.xEnabled(BaseXpath+"["+i+"]/input");

			if(disabled==false) {
				ds.makeGreen("x", BaseXpath+"["+i+"]/input");
			}else{
				pic=true;
				ds.makeRed("x", BaseXpath+"["+i+"]/input");
				Issues = Issues+"/n "+i+" Date is not disabled ";
			}
		}


		// Filling the data in the table
		if(Add_New_Dates_Data==true) {
			for(int i =SS_Change_Dated_From;i<=limit;i++) {
				boolean Enabled = ds.xEnabled(BaseXpath+"["+i+"]/input");

				if(Enabled==true) {
					ds.makeGreen("x", BaseXpath+"["+i+"]");
				}else{
					pic=true;
					ds.makeRed("x", BaseXpath+"["+i+"]");
					Issues = Issues+"/n "+i+" Date is not Enabled ";
				}

				int StrentRequiredForDate = (int)Sanction_Application_Creation.getRow(8).getCell(i).getNumericCellValue();
				ds.xSendkeys(BaseXpath+"["+i+"]/input", StrentRequiredForDate);
			}
		}

		// After days Disable validation 
		for(int i =SS_Change_Dated_To+1;i<=totalDates;i++) {
			boolean disabled = ds.xEnabled(BaseXpath+"["+i+"]/input");

			if(disabled==false) {
				ds.makeGreen("x", BaseXpath+"["+i+"]/input");
			}else{
				pic=true;
				ds.makeRed("x", BaseXpath+"["+i+"]/input");
				Issues = Issues+"/n "+i+" Date is not disabled ";
			}
		}

		if(pic ==true) {
			ds.TakeScreenshotOnImage("Dates Issue in Admin Sanction Appplication ",Issues, FolderName);
		}

		ds.idClick("ctl00_ContentPlaceHolder2_btnAdd");
		
		String Message = ds.XpGetText("//h2[@id='swal2-title']");
		if(Message.isEmpty()) {
			ds.xClick("//button[normalize-space()='OK']");
			Assert.assertTrue(true);
		}else {
			Assert.assertTrue(false);
		}


	}

	

	@Test(priority = 3,dependsOnMethods = "ESS_Sanction_Application_Creating")
	public static void ESS_Sanction_Applicant_Side_Application_Finding() throws Exception {
		Sheet Sanction_Application_Creation = ex.SanctionApplicationGetSheet("Sanction_Application_Creation");
		ds.ImpWait(5);
		
		ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddl_search_month", Sanction_Applicant_Details.get_Sanction_Month());
		ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddl_search_year", Sanction_Applicant_Details.get_Sanction_Year());
		ds.idClick("ctl00_ContentPlaceHolder2_btnsearch_Sanc");
		Thread.sleep(2000);
		try {
			ds.idClick("ctl00_ContentPlaceHolder2_btnShowAll");
			Thread.sleep(2000);
		} catch (Exception e) {

		}
		
		int Application_ID_Column_No = 0;
		int Employee_Code_Column_No = 0;
		int Branch_Column_No = 0;
		int Business_Segment_Column_No = 0;
		int Department_Column_No = 0;
		int Shift_Column_No = 0;
		int Month_Column_No = 0;
		int Year_Column_No = 0;
		int Applied_Date_Column_No = 0;
		int Applied_By_Column_No = 0;
		int Manager_Column_No = 0;
		int Status_Column_No = 0;
		int View_Column_No = 0;
		
		
		boolean Employee_Code_Column_Displayed = false;
		boolean Branch_Column_Displayed = false;
		boolean Business_Segment_Column_Displayed = false;
		boolean Department_Column_Displayed = false;
		boolean Shift_Column_Displayed = false;
		boolean Month_Column_Displayed = false;
		boolean Year_Column_Displayed = false;
		boolean Applied_Date_Column_Displayed = false;
		boolean Applied_By_Column_Displayed = false;
		boolean Manager_Column_Displayed = false;
		boolean Status_Column_Displayed = false;
		boolean View_Column_Displayed = false;
		

		int totalTableHeaders = ds.xTotalRecords("//table[@id='tblrp']//thead//td");

		for(int i=1; i<= totalTableHeaders; i++) {

			String HeaderName = ds.XpGetText("//table[@id='tblrp']//thead//td["+i+"]");

			if(HeaderName.contains("Application ID")) {
				Application_ID_Column_No = i;
			}

			if(HeaderName.contains("Employee Code")) {
				Employee_Code_Column_Displayed = true;
				Employee_Code_Column_No = i;
			}

			if(HeaderName.contains("Branch Name")) {
				Branch_Column_Displayed = true;
				Branch_Column_No = i;
			}

			if(HeaderName.contains("Business Segment Name")) {
				Business_Segment_Column_Displayed = true;
				Business_Segment_Column_No = i;
			}

			if(HeaderName.contains("Department Name")) {
				Department_Column_Displayed = true;
				Department_Column_No = i;
			}

			if(HeaderName.contains("Shift Name")) {
				Shift_Column_Displayed = true;
				Shift_Column_No = i;
			}

			if(HeaderName.contains("Month")) {
				Month_Column_Displayed = true;
				Month_Column_No = i;
			}

			if(HeaderName.contains("Year")) {
				Year_Column_Displayed = true;
				Year_Column_No = i;
			}

			if(HeaderName.contains("App. Date")) {
				Applied_Date_Column_Displayed = true;
				Applied_Date_Column_No = i;
			}

			if(HeaderName.contains("App. User")) {
				Applied_By_Column_Displayed = true;
				Applied_By_Column_No = i;
			}
			
			if(HeaderName.contains("Manager")) {
				Manager_Column_Displayed = true;
				Manager_Column_No = i;
			}
			
			if(HeaderName.contains("Status")) {
				Status_Column_Displayed = true;
				Status_Column_No = i;
			}
			
			if(HeaderName.contains("View")) {
				View_Column_Displayed = true;
				View_Column_No = i;
			}

			
		}

		String Expected_Employee_Code = Sanction_Applicant_Details.get_Applicant_User_ID();
		String Expected_Month			 = Sanction_Applicant_Details.get_Sanction_Month();
		int Expected_Year				 = Sanction_Applicant_Details.get_Sanction_Year();
		String Expected_Branch			 = Sanction_Applicant_Details.get_Sanction_Branch();
		String Expected_Business_Segment = Sanction_Applicant_Details.get_Sanction_Business_Segment();
		String Expected_Department		 = Sanction_Applicant_Details.get_Sanction_Department();
		String Expected_Shift			 = Sanction_Applicant_Details.get_Sanction_Shift();
		
		
		String BaseXpath = "//table[@id='tblrp']/tbody/tr";

		int total_Records = ds.xTotalRecords(BaseXpath)-1;
		
		List<String> AdminSideNewExsitingSanctionRecordsIDs = new ArrayList<String>();

		for(int a =1; a<=total_Records;a++) {
			String ID = ds.XpGetText("//table[@id='tblrp']/tbody/tr["+a+"]/td[2]/a");
			AdminSideNewExsitingSanctionRecordsIDs.add(ID);		
		}

		AdminSideNewExsitingSanctionRecordsIDs.removeAll(AdminSideTotalExsitingSanctionRecordsIDs);
		String Sanction_Application_ID=AdminSideNewExsitingSanctionRecordsIDs.get(0);

		Sanction_Application_Creation.getRow(11).createCell(1).setCellValue(Sanction_Application_ID);

		
		boolean pic = false;
		String Issues = "";

		for(int a =1; a<=total_Records;a++) {
			String ID = ds.XpGetText(BaseXpath+"["+a+"]/td["+Application_ID_Column_No+"]/a");
			
			if(ID.equalsIgnoreCase(Sanction_Application_ID)) {
				
				ds.makeGreen("x", (BaseXpath+"["+a+"]/td["+Application_ID_Column_No+"]/a"));

				// If application ID is matched with the Expected id then validation begun
				if(Employee_Code_Column_Displayed==true){
					String Actual_Employee_Code = ds.XpGetText((BaseXpath+"["+a+"]/td["+Employee_Code_Column_No+"]/a"));

					if(Actual_Employee_Code.equalsIgnoreCase(Expected_Employee_Code)) {
						ds.makeGreen("x", (BaseXpath+"["+a+"]/td["+Employee_Code_Column_No+"]/a"));
					}else {
						ds.makeRed("x", (BaseXpath+"["+a+"]/td["+Employee_Code_Column_No+"]/a"));
						pic = true;
						Issues = Issues+"/n"+"Expected: "+Expected_Employee_Code+" Actual: "+Actual_Employee_Code;
					}

				}
				if (Branch_Column_Displayed == true) {
					String Actual_Branch = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Branch_Column_No + "]");

					if (Actual_Branch.equalsIgnoreCase(Expected_Branch)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Branch_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Branch_Column_No + "]");
						pic = true;
						Issues = Issues + "/n" + "Expected: " + Expected_Branch + " Actual: " + Actual_Branch;
					}
				}

				if (Business_Segment_Column_Displayed == true) {
					String Actual_Business_Segment = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Business_Segment_Column_No + "]");

					if (Actual_Business_Segment.equalsIgnoreCase(Expected_Business_Segment)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Business_Segment_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Business_Segment_Column_No + "]");
						pic = true;
						Issues = Issues + "/n" + "Expected: " + Expected_Business_Segment + " Actual: " + Actual_Business_Segment;
					}
				}

				if (Department_Column_Displayed == true) {
					String Actual_Department = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Department_Column_No + "]");

					if (Actual_Department.equalsIgnoreCase(Expected_Department)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Department_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Department_Column_No + "]");
						pic = true;
						Issues = Issues + "/n" + "Expected: " + Expected_Department + " Actual: " + Actual_Department;
					}
				}

				if (Shift_Column_Displayed == true) {
					String Actual_Shift = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Shift_Column_No + "]");

					if (Actual_Shift.equalsIgnoreCase(Expected_Shift)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Shift_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Shift_Column_No + "]");
						pic = true;
						Issues = Issues + "/n" + "Expected: " + Expected_Shift + " Actual: " + Actual_Shift;
					}
				}

				if (Month_Column_Displayed == true) {
					String Actual_Month = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Month_Column_No + "]");

					if (Actual_Month.equalsIgnoreCase(Expected_Month)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Month_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Month_Column_No + "]");
						pic = true;
						Issues = Issues + "/n" + "Expected: " + Expected_Month + " Actual: " + Actual_Month;
					}
				}

				if (Year_Column_Displayed == true) {
					String Actual_Year = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Year_Column_No + "]");

					if (Actual_Year.equalsIgnoreCase(String.valueOf(Expected_Year))) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Year_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Year_Column_No + "]");
						pic = true;
						Issues = Issues + "/n" + "Expected: " + Expected_Year + " Actual: " + Actual_Year;
					}
				}

				if (Applied_Date_Column_Displayed == true) {
					String Actual_Applied_Date = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Applied_Date_Column_No + "]");
					String Expected_Applied_Date = Sanction_Applicant_Details.get_Applicant_Today_Date();

					if (Actual_Applied_Date.equalsIgnoreCase(Expected_Applied_Date)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Applied_Date_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Applied_Date_Column_No + "]");
						pic = true;
						Issues = Issues + "/n" + "Expected: " + Expected_Applied_Date + " Actual: " + Actual_Applied_Date;
					}
				}

				if (Applied_By_Column_Displayed == true) {
					String Actual_Applied_By = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Applied_By_Column_No + "]");
					String Expected_Applied_By =Application_Applied_By;

					if (Actual_Applied_By.equalsIgnoreCase(Expected_Applied_By)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Applied_By_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Applied_By_Column_No + "]");
						pic = true;
						Issues = Issues + "/n" + "Expected: " + Expected_Applied_By + " Actual: " + Actual_Applied_By;
					}
				}
				
				
				if (Manager_Column_Displayed == true) {
					String Actual_Manager = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Manager_Column_No + "]");
					String Expected_Manager =Sanction_Applicant_Details.get_Applicant_Reporting_Manager();

					if (Actual_Manager.contains(Expected_Manager)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Manager_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Manager_Column_No + "]");
						pic = true;
						Issues = Issues + "/n" + "Expected: " + Expected_Manager + " Actual: " + Actual_Manager;
					}
				}
				
				if (Status_Column_Displayed == true) {
					String Actual_Status = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Status_Column_No + "]");
					String Expected_Status ="Pending";

					if (Actual_Status.contains(Expected_Status)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Status_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Status_Column_No + "]");
						pic = true;
						Issues = Issues + "/n" + "Expected: " + Expected_Status + " Actual: " + Actual_Status;
					}
				}
				
				if (View_Column_Displayed == true) {
					ds.xClick(BaseXpath + "[" + a + "]/td[" + View_Column_No + "]/a");
					String domain = Sanction_Applicant_Details.get_Applicant_Login_ID().split("@")[1];
					
					for(int aa=1;aa<=8;aa++) {
						String ApproverID=ds.XpGetText("//tr[@id='ctl00_ContentPlaceHolder2_trTrack']//tr[2]/td["+(aa+1)+"]/div");
						if(!(ApproverID.isBlank()||ApproverID.isEmpty())) {
							ApproverID=ApproverID.split("Manager")[1].split(":")[1].split("-")[0].replace(" ", "");
							System.out.println("Approver ID="+ApproverID);
							Sanction_Application_Creation.getRow(12).createCell(1).setCellValue(aa);
							Sanction_Application_Creation.getRow(aa+12).createCell(1).setCellValue(ApproverID+"@"+domain);
						}else {
							break;
						}
					}
					ex.SanctionApplicationFileWrite();
				}
				
				if(pic ==true) {						
					ds.TakeScreenshotOnImage("Application details was not showing properly in records table In ESS Side ",Issues,FolderName);
				}

				ds.xClick("//table[@id='tblrp']/tbody/tr["+a+"]/td[2]/a");
				break;
			}
		}


	}

	
	@Test(priority = 4,dependsOnMethods = "ESS_Sanction_Applicant_Side_Application_Finding")
	public static void Ess_Saved_Sanction_Application_Validation_and_Recheck_Data() throws Exception {
		ds.ImpWait(5);
		Sheet Sanction_Application_Creation = ex.SanctionApplicationGetSheet("Sanction_Application_Creation");

		//Element ID Values
		String monthID = "ctl00_ContentPlaceHolder2_ddlmonth";
		String yearID = "ctl00_ContentPlaceHolder2_ddlYear_WhosOff";
		String branchID = "ctl00_ContentPlaceHolder2_ddl_branch";
		String segmentID = "ctl00_ContentPlaceHolder2_ddlUnit";
		String departmentID = "ctl00_ContentPlaceHolder2_ddlDepartment";
		String EmployeeID = "ctl00_ContentPlaceHolder2_lblemp";
		String reportingManagerID = "ctl00_ContentPlaceHolder2_lblEmployeeSupervisor";
		String shiftID = "ctl00_ContentPlaceHolder2_ddlShift";
		String ssId = "ctl00_ContentPlaceHolder2_txtSSId";
		String fromDateID = "ctl00_ContentPlaceHolder2_txtFrom_Date";
		String toDateID = "ctl00_ContentPlaceHolder2_txtTodate";
		String ssPresentID = "ctl00_ContentPlaceHolder2_txtSSPresent";
		String ssNewID = "ctl00_ContentPlaceHolder2_txtSSNew";


		// After Submission Data Validation Start		
		String Actual_Month = ds.idGetSelectedDropdownValue(monthID);        
		String Actual_Year = ds.idGetSelectedDropdownValue(yearID);        
		String Actual_Branch = ds.idGetSelectedDropdownValue(branchID);        
		String Actual_Business_Segment = ds.idGetSelectedDropdownValue(segmentID);        
		String Actual_Department = ds.idGetSelectedDropdownValue(departmentID);        
		String Actual_Employee = ds.idGetText(EmployeeID);  
		String Actual_ReportingManager = ds.idGetText(reportingManagerID);  
		String Actual_Shift = ds.idGetSelectedDropdownValue(shiftID);
		String Actual_SS_ID = ds.IDGetAttriVal(ssId, "value");        
		String Actual_SS_Change_Dated_From = ds.IDGetAttriVal(fromDateID, "value");
		String Actual_SS_Change_Dated_To = ds.IDGetAttriVal(toDateID, "value");
		String Actual_SS_Present = ds.IDGetAttriVal(ssPresentID, "value");
		String Actual_SS_New = ds.IDGetAttriVal(ssNewID, "value");


		String Expected_Reporting_Manager= Sanction_Applicant_Details.get_Applicant_Reporting_Manager();		
		String Expected_Employee = Sanction_Applicant_Details.get_Applicant_User_Name();
		String Expected_Month			 = Sanction_Applicant_Details.get_Sanction_Month();
		int Expected_Year				 = Sanction_Applicant_Details.get_Sanction_Year();
		String Expected_Branch			 = Sanction_Applicant_Details.get_Sanction_Branch();
		String Expected_Business_Segment = Sanction_Applicant_Details.get_Sanction_Business_Segment();
		String Expected_Department		 = Sanction_Applicant_Details.get_Sanction_Department();
		String Expected_Shift			 = Sanction_Applicant_Details.get_Sanction_Shift();
		int Expected_SS_ID				 = Sanction_Applicant_Details.get_Sanction_SS_ID();
		int Expected_SS_Change_Dated_From= Sanction_Applicant_Details.get_Sanction_SS_Change_Dated_From();
		int Expected_SS_Change_Dated_To	 = Sanction_Applicant_Details.get_Sanction_SS_Change_Dated_To();
		int Expected_SS_Present			 = Sanction_Applicant_Details.get_Sanction_SS_Present();
		int Expected_SS_New				 = Sanction_Applicant_Details.get_Sanction_SS_New();
		boolean Add_New_Dates_Data		 = Sanction_Applicant_Details.get_Sanction_Add_New_Dates_Data();

		boolean pic = false;
		String Issues ="";

		// Compare Month
		if(Actual_Month.equalsIgnoreCase(Expected_Month)) {
			ds.makeGreen("id", monthID);
		} else {
			ds.makeRed("id", monthID);
			pic = true;
			Issues = Issues + "\n" + "Month Details Not Matching, Expected Month: " + Expected_Month + ", Actual Month: " + Actual_Month;
		}

		// Compare Year
		if(Actual_Year.equalsIgnoreCase(String.valueOf(Expected_Year))) {
			ds.makeGreen("id", yearID);
		} else {
			ds.makeRed("id", yearID);
			pic = true;
			Issues = Issues + "\n" + "Year Details Not Matching, Expected Year: " + Expected_Year + ", Actual Year: " + Actual_Year;
		}

		// Compare Branch
		if(Actual_Branch.equalsIgnoreCase(Expected_Branch)) {
			ds.makeGreen("id", branchID);
		} else {
			ds.makeRed("id", branchID);
			pic = true;
			Issues = Issues + "\n" + "Branch Details Not Matching, Expected Branch: " + Expected_Branch + ", Actual Branch: " + Actual_Branch;
		}

		// Compare Business Segment
		if(Actual_Business_Segment.equalsIgnoreCase(Expected_Business_Segment)) {
			ds.makeGreen("id", segmentID);
		} else {
			ds.makeRed("id", segmentID);
			pic = true;
			Issues = Issues + "\n" + "Business Segment Details Not Matching, Expected Business Segment: " + Expected_Business_Segment + ", Actual Business Segment: " + Actual_Business_Segment;
		}

		// Compare Department
		if(Actual_Department.equalsIgnoreCase(Expected_Department)) {
			ds.makeGreen("id", departmentID);
		} else {
			ds.makeRed("id", departmentID);
			pic = true;
			Issues = Issues + "\n" + "Department Details Not Matching, Expected Department: " + Expected_Department + ", Actual Department: " + Actual_Department;
		}

		// Compare Employee Login ID
		if(Actual_Employee.contains(Expected_Employee)) {
			ds.makeGreen("id", EmployeeID);
		} else {
			ds.makeRed("id", EmployeeID);
			pic = true;
			Issues = Issues + "\n" + "Employee Login ID Details Not Matching, Expected Employee : " + Expected_Employee + ", Actual Employee : " + Actual_Employee;
		}

		// Compare Reporting Manager
		if(Actual_ReportingManager.contains(Expected_Reporting_Manager)) {
			ds.makeGreen("id", reportingManagerID);
		} else {
			ds.makeRed("id", reportingManagerID);
			pic = true;
			Issues = Issues + "\n" + "Employee Login ID Details Not Matching, Expected Employee : " + Expected_Reporting_Manager + ", Actual Employee : " + Actual_ReportingManager;
		}

		// Compare Shift
		if(Actual_Shift.equalsIgnoreCase(Expected_Shift)) {
			ds.makeGreen("id", shiftID);
		} else {
			ds.makeRed("id", shiftID);
			pic = true;
			Issues = Issues + "\n" + "Shift Details Not Matching, Expected Shift: " + Expected_Shift + ", Actual Shift: " + Actual_Shift;
		}

		// Compare SS ID
		if(Actual_SS_ID.equalsIgnoreCase(String.valueOf(Expected_SS_ID))) {
			ds.makeGreen("id", ssId);
		} else {
			ds.makeRed("id", ssId);
			pic = true;
			Issues = Issues + "\n" + "SS ID Details Not Matching, Expected SS ID: " + Expected_SS_ID + ", Actual SS ID: " + Actual_SS_ID;
		}

		// Compare SS Change Date From
		if(Actual_SS_Change_Dated_From.startsWith(String.valueOf(Expected_SS_Change_Dated_From))) {
			ds.makeGreen("id", fromDateID);
		} else {
			ds.makeRed("id", fromDateID);
			pic = true;
			Issues = Issues + "\n" + "SS Change Date From Details Not Matching, Expected From Date: " + Expected_SS_Change_Dated_From + ", Actual From Date: " + Actual_SS_Change_Dated_From;
		}

		// Compare SS Change Date To
		if(Actual_SS_Change_Dated_To.startsWith(String.valueOf(Expected_SS_Change_Dated_To))) {
			ds.makeGreen("id", toDateID);
		} else {
			ds.makeRed("id", toDateID);
			pic = true;
			Issues = Issues + "\n" + "SS Change Date To Details Not Matching, Expected To Date: " + Expected_SS_Change_Dated_To + ", Actual To Date: " + Actual_SS_Change_Dated_To;
		}

		// Compare SS Present
		if(Actual_SS_Present.equalsIgnoreCase(String.valueOf(Expected_SS_Present))) {
			ds.makeGreen("id", ssPresentID);
		} else {
			ds.makeRed("id", ssPresentID);
			pic = true;
			Issues = Issues + "\n" + "SS Present Details Not Matching, Expected SS Present: " + Expected_SS_Present + ", Actual SS Present: " + Actual_SS_Present;
		}

		// Compare SS New
		if(Actual_SS_New.equalsIgnoreCase(String.valueOf(Expected_SS_New))) {
			ds.makeGreen("id", ssNewID);
		} else {
			ds.makeRed("id", ssNewID);
			pic = true;
			Issues = Issues + "\n" + "SS New Details Not Matching, Expected SS New: " + Expected_SS_New + ", Actual SS New: " + Actual_SS_New;
		}

		// Output the issues if any
		if (pic) {
			ds.TakeScreenshotOnImage("User Data Not Matching with Expected Data ",Issues,FolderName);
			Issues = "";
			pic =false;
		} 


		String BaseXpath = "//table[@id='ctl00_ContentPlaceHolder2_GridView1']//tbody/tr[2]/td";

		int totalDates = ds.xTotalRecords(BaseXpath);
		int limit =0;
		// Validating the dates as per user added dates count and Current month dates count
		if(totalDates>Expected_SS_Change_Dated_To) {
			limit = Expected_SS_Change_Dated_To;
		}else {
			limit = totalDates;
		}



		// Previous days Disable validation 
		for(int i =1;i<Expected_SS_Change_Dated_From;i++) {
			boolean disabled = ds.xEnabled(BaseXpath+"["+i+"]/input");

			if(disabled==false) {
				ds.makeGreen("x", BaseXpath+"["+i+"]/input");
			}else{
				pic=true;
				ds.makeRed("x", BaseXpath+"["+i+"]/input");
				Issues = Issues+"/n "+i+" Date is not disabled after Creating Application ";
			}
		}


		// Comparing the data in the table

		for(int i =Expected_SS_Change_Dated_From;i<=limit;i++) {
			boolean Enabled = ds.xEnabled(BaseXpath+"["+i+"]/input");
			if(Enabled==true) {
				ds.makeGreen("x", BaseXpath+"["+i+"]");
			}else{
				pic=true;
				ds.makeRed("x", BaseXpath+"["+i+"]");
				Issues = Issues+"/n "+i+" Date is not Enabled after Creating Application ";
			}


			int ActualStrentRequiredForDate =Integer.valueOf(ds.XpGetAttriVal(BaseXpath+"["+i+"]/input","value"));
			int ExpectedStrentRequiredForDate =0;


			if(Add_New_Dates_Data==true) {
				ExpectedStrentRequiredForDate = (int)Sanction_Application_Creation.getRow(8).getCell(i).getNumericCellValue();
			}else {
				ExpectedStrentRequiredForDate =Expected_SS_New;
			}

			if(ActualStrentRequiredForDate==ExpectedStrentRequiredForDate) {
				ds.makeGreen("x", BaseXpath+"["+i+"]/input");
			}else{
				pic=true;
				ds.makeRed("x", BaseXpath+"["+i+"]/input");
				Issues = Issues+"/n for "+i+" Date Expected Strength is:"+ExpectedStrentRequiredForDate+" Bus showing Actual Strength: "+ActualStrentRequiredForDate;
			}

		}


		// After days Disable validation 
		for(int i =Expected_SS_Change_Dated_To+1;i<=totalDates;i++) {
			boolean disabled = ds.xEnabled(BaseXpath+"["+i+"]/input");

			if(disabled==false) {
				ds.makeGreen("x", BaseXpath+"["+i+"]/input");
			}else{
				pic=true;
				ds.makeRed("x", BaseXpath+"["+i+"]/input");
				Issues = Issues+"/n "+i+" Date is not disabled after Creating Application ";
			}
		}

		if(pic ==true) {
			ds.TakeScreenshotOnImage("Dates Issue in Admin Sanction Appplication after Creating Application ",Issues, FolderName);
		}

		ds.idClick("ctl00_ContentPlaceHolder2_lnkback");
		ds.ESSLogOut();

		ex.SanctionApplicationFileWrite();
	}

	@Test(priority = 5,dependsOnMethods = "Ess_Saved_Sanction_Application_Validation_and_Recheck_Data")
	public static void Admin_Sanction_Applicant_Side_Login() throws Exception {
		
		ds.ImpWait(5);
		Sheet Admin_Data = ex.ProductionAdminGetSheet("Admin_Data");		
		String URL = Admin_Data.getRow(0).getCell(1).getStringCellValue();
		String AdminLoginID = Admin_Data.getRow(1).getCell(1).getStringCellValue();

		ds.getURL(URL);
		ds.idSendkeys("txtusename", AdminLoginID);
		ds.idSendkeys("txtpassword", "ultimatixh4m5#");
		ds.idClick("btnlogin");

		//Sanction_Applicant_Data_Gathering.Sanction_Applicant_User_Details_Gathering();

		ds.idDropDownSelect("ctl00_ContentPlaceHolder1_left_Emp_Search", "Employee Code");
		
		
		ds.ImpWait(5);

		ds.xClick("//span[normalize-space()='Loan/Claim']");
		ds.xClick("//span[normalize-space()='Production']");
		ds.xClick("//span[normalize-space()='Sanction Strength Application']");
	}

	@Test(priority = 6,dependsOnMethods = "Admin_Sanction_Applicant_Side_Login")
	public static void Admin_Sanction_Applicant_Side_Application_Finding() throws Exception {

		String Sanction_Application_ID = Sanction_Applicant_Details.get_Applicant_Sanction_Application_ID();
		ds.ImpWait(5);
		
		ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddl_search_month", Sanction_Applicant_Details.get_Sanction_Month());
		ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddl_search_year", Sanction_Applicant_Details.get_Sanction_Year());
		ds.idClick("ctl00_ContentPlaceHolder2_btnsearch_Sanc");
		Thread.sleep(2000);
		try {
			ds.idClick("ctl00_ContentPlaceHolder2_btnShowAll");
			Thread.sleep(2000);
		} catch (Exception e) {

		}



		int total_Records = ds.xTotalRecords("//table[@id='tblrp']/tbody/tr")-1;

		int Application_ID_Column_No = 0;
		int Employee_Code_Column_No = 0;
		int Branch_Column_No = 0;
		int Business_Segment_Column_No = 0;
		int Department_Column_No = 0;
		int Shift_Column_No = 0;
		int Month_Column_No = 0;
		int Year_Column_No = 0;
		int Applied_Date_Column_No = 0;
		int Applied_By_Column_No = 0;
		int Manager_Column_No = 0;
		int Status_Column_No = 0;
		
		boolean Employee_Code_Column_Displayed = false;
		boolean Branch_Column_Displayed = false;
		boolean Business_Segment_Column_Displayed = false;
		boolean Department_Column_Displayed = false;
		boolean Shift_Column_Displayed = false;
		boolean Month_Column_Displayed = false;
		boolean Year_Column_Displayed = false;
		boolean Applied_Date_Column_Displayed = false;
		boolean Applied_By_Column_Displayed = false;
		boolean Manager_Column_Displayed = false;
		boolean Status_Column_Displayed = false;
		

		int totalTableHeaders = ds.xTotalRecords("//table[@id='tblrp']//th");

		for(int i=1; i<= totalTableHeaders; i++) {

			String HeaderName = ds.XpGetText("//table[@id='tblrp']//th["+i+"]");

			if(HeaderName.contains("Application ID")) {
				Application_ID_Column_No = i;
			}

			if(HeaderName.contains("Employee Code")) {
				Employee_Code_Column_Displayed = true;
				Employee_Code_Column_No = i;
			}

			if(HeaderName.contains("Branch Name")) {
				Branch_Column_Displayed = true;
				Branch_Column_No = i;
			}

			if(HeaderName.contains("Business Segment Name")) {
				Business_Segment_Column_Displayed = true;
				Business_Segment_Column_No = i;
			}

			if(HeaderName.contains("Department Name")) {
				Department_Column_Displayed = true;
				Department_Column_No = i;
			}

			if(HeaderName.contains("Shift Name")) {
				Shift_Column_Displayed = true;
				Shift_Column_No = i;
			}

			if(HeaderName.contains("Month")) {
				Month_Column_Displayed = true;
				Month_Column_No = i;
			}

			if(HeaderName.contains("Year")) {
				Year_Column_Displayed = true;
				Year_Column_No = i;
			}

			if(HeaderName.contains("App. Date")) {
				Applied_Date_Column_Displayed = true;
				Applied_Date_Column_No = i;
			}

			if(HeaderName.contains("App. User")) {
				Applied_By_Column_Displayed = true;
				Applied_By_Column_No = i;
			}
			
			if(HeaderName.contains("Manager")) {
				Manager_Column_Displayed = true;
				Manager_Column_No = i;
			}
			
			if(HeaderName.contains("Status")) {
				Status_Column_Displayed = true;
				Status_Column_No = i;
			}

			
		}

		String Expected_Employee_Code = Sanction_Applicant_Details.get_Applicant_User_ID();
		String Expected_Month			 = Sanction_Applicant_Details.get_Sanction_Month();
		int Expected_Year				 = Sanction_Applicant_Details.get_Sanction_Year();
		String Expected_Branch			 = Sanction_Applicant_Details.get_Sanction_Branch();
		String Expected_Business_Segment = Sanction_Applicant_Details.get_Sanction_Business_Segment();
		String Expected_Department		 = Sanction_Applicant_Details.get_Sanction_Department();
		String Expected_Shift			 = Sanction_Applicant_Details.get_Sanction_Shift();
		
		String BaseXpath = "//table[@id='tblrp']/tbody/tr";

		boolean pic = false;
		String Issues = "";

		for(int a =1; a<=total_Records;a++) {
			String ID = ds.XpGetText(BaseXpath+"["+a+"]/td["+Application_ID_Column_No+"]/a");
			
			if(ID.equalsIgnoreCase(Sanction_Application_ID)) {
				
				ds.makeGreen("x", (BaseXpath+"["+a+"]/td["+Application_ID_Column_No+"]/a"));

				// If application ID is matched with the Expected id then validation begun
				if(Employee_Code_Column_Displayed==true){
					String Actual_Employee_Code = ds.XpGetText((BaseXpath+"["+a+"]/td["+Employee_Code_Column_No+"]/a"));

					if(Actual_Employee_Code.equalsIgnoreCase(Expected_Employee_Code)) {
						ds.makeGreen("x", (BaseXpath+"["+a+"]/td["+Employee_Code_Column_No+"]/a"));
					}else {
						ds.makeRed("x", (BaseXpath+"["+a+"]/td["+Employee_Code_Column_No+"]/a"));
						pic = true;
						Issues = Issues+"/n"+"Expected: "+Expected_Employee_Code+" Actual: "+Actual_Employee_Code;
					}

				}
				if (Branch_Column_Displayed == true) {
					String Actual_Branch = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Branch_Column_No + "]");

					if (Actual_Branch.equalsIgnoreCase(Expected_Branch)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Branch_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Branch_Column_No + "]");
						pic = true;
						Issues = Issues + "/n" + "Expected: " + Expected_Branch + " Actual: " + Actual_Branch;
					}
				}

				if (Business_Segment_Column_Displayed == true) {
					String Actual_Business_Segment = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Business_Segment_Column_No + "]");

					if (Actual_Business_Segment.equalsIgnoreCase(Expected_Business_Segment)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Business_Segment_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Business_Segment_Column_No + "]");
						pic = true;
						Issues = Issues + "/n" + "Expected: " + Expected_Business_Segment + " Actual: " + Actual_Business_Segment;
					}
				}

				if (Department_Column_Displayed == true) {
					String Actual_Department = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Department_Column_No + "]");

					if (Actual_Department.equalsIgnoreCase(Expected_Department)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Department_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Department_Column_No + "]");
						pic = true;
						Issues = Issues + "/n" + "Expected: " + Expected_Department + " Actual: " + Actual_Department;
					}
				}

				if (Shift_Column_Displayed == true) {
					String Actual_Shift = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Shift_Column_No + "]");

					if (Actual_Shift.equalsIgnoreCase(Expected_Shift)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Shift_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Shift_Column_No + "]");
						pic = true;
						Issues = Issues + "/n" + "Expected: " + Expected_Shift + " Actual: " + Actual_Shift;
					}
				}

				if (Month_Column_Displayed == true) {
					String Actual_Month = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Month_Column_No + "]");

					if (Actual_Month.equalsIgnoreCase(Expected_Month)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Month_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Month_Column_No + "]");
						pic = true;
						Issues = Issues + "/n" + "Expected: " + Expected_Month + " Actual: " + Actual_Month;
					}
				}

				if (Year_Column_Displayed == true) {
					String Actual_Year = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Year_Column_No + "]");

					if (Actual_Year.equalsIgnoreCase(String.valueOf(Expected_Year))) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Year_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Year_Column_No + "]");
						pic = true;
						Issues = Issues + "/n" + "Expected: " + Expected_Year + " Actual: " + Actual_Year;
					}
				}

				if (Applied_Date_Column_Displayed == true) {
					String Actual_Applied_Date = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Applied_Date_Column_No + "]");
					String Expected_Applied_Date = Sanction_Applicant_Details.get_Applicant_Today_Date();

					if (Actual_Applied_Date.equalsIgnoreCase(Expected_Applied_Date)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Applied_Date_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Applied_Date_Column_No + "]");
						pic = true;
						Issues = Issues + "/n" + "Expected: " + Expected_Applied_Date + " Actual: " + Actual_Applied_Date;
					}
				}

				if (Applied_By_Column_Displayed == true) {
					String Actual_Applied_By = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Applied_By_Column_No + "]");
					String Expected_Applied_By =Application_Applied_By;

					if (Actual_Applied_By.equalsIgnoreCase(Expected_Applied_By)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Applied_By_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Applied_By_Column_No + "]");
						pic = true;
						Issues = Issues + "/n" + "Expected: " + Expected_Applied_By + " Actual: " + Actual_Applied_By;
					}
				}
				
				
				if (Manager_Column_Displayed == true) {
					String Actual_Manager = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Manager_Column_No + "]");
					String Expected_Manager =Sanction_Applicant_Details.get_Applicant_Reporting_Manager();

					if (Actual_Manager.contains(Expected_Manager)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Manager_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Manager_Column_No + "]");
						pic = true;
						Issues = Issues + "/n" + "Expected: " + Expected_Manager + " Actual: " + Actual_Manager;
					}
				}
				
				if (Status_Column_Displayed == true) {
					String Actual_Status = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Status_Column_No + "]");
					String Expected_Status ="Pending";

					if (Actual_Status.contains(Expected_Status)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Status_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Status_Column_No + "]");
						pic = true;
						Issues = Issues + "/n" + "Expected: " + Expected_Status + " Actual: " + Actual_Status;
					}
				}
				
				if(pic ==true) {						
					ds.TakeScreenshotOnImage("Application details was not showing properly in records table In Admin Side ",Issues,FolderName);
				}

				ds.xClick("//table[@id='tblrp']/tbody/tr["+a+"]/td[2]/a");
				Assert.assertTrue(true);
				break;
			}
		}







	}

	@Test(priority = 7,dependsOnMethods = "Admin_Sanction_Applicant_Side_Application_Finding")
	public static void Sanction_Admin_Side_Application_Data_Validation() throws Exception {		
		Sheet Sanction_Application_Creation = ex.SanctionApplicationGetSheet("Sanction_Application_Creation");

		//Element ID Values
		String monthID = "ctl00_ContentPlaceHolder2_ddlmonth";
		String yearID = "ctl00_ContentPlaceHolder2_ddlYear_WhosOff";
		String branchID = "ctl00_ContentPlaceHolder2_ddl_branch";
		String segmentID = "ctl00_ContentPlaceHolder2_ddlUnit";
		String departmentID = "ctl00_ContentPlaceHolder2_ddlDepartment";
		String EmployeeID = "ctl00_ContentPlaceHolder2_ddl_emp";
		String shiftID = "ctl00_ContentPlaceHolder2_ddlShift";
		String ssId = "ctl00_ContentPlaceHolder2_txtSSId";
		String fromDateID = "ctl00_ContentPlaceHolder2_txtFrom_Date";
		String toDateID = "ctl00_ContentPlaceHolder2_txtTodate";
		String ssPresentID = "ctl00_ContentPlaceHolder2_txtSSPresent";
		String ssNewID = "ctl00_ContentPlaceHolder2_txtSSNew";


		// After Submission Data Validation Start		
		String Actual_Month = ds.idGetSelectedDropdownValue(monthID);        
		String Actual_Year = ds.idGetSelectedDropdownValue(yearID);        
		String Actual_Branch = ds.idGetSelectedDropdownValue(branchID);        
		String Actual_Business_Segment = ds.idGetSelectedDropdownValue(segmentID);        
		String Actual_Department = ds.idGetSelectedDropdownValue(departmentID);        
		String Actual_Employee = ds.idGetSelectedDropdownValue(EmployeeID);
		String Actual_Shift = ds.idGetSelectedDropdownValue(shiftID);
		String Actual_SS_ID = ds.IDGetAttriVal(ssId, "value");        
		String Actual_SS_Change_Dated_From = ds.IDGetAttriVal(fromDateID, "value");
		String Actual_SS_Change_Dated_To = ds.IDGetAttriVal(toDateID, "value");
		String Actual_SS_Present = ds.IDGetAttriVal(ssPresentID, "value");
		String Actual_SS_New = ds.IDGetAttriVal(ssNewID, "value");

		String Expected_Employee_ID = Sanction_Applicant_Details.get_Applicant_User_ID();
		String Expected_Month			 = Sanction_Applicant_Details.get_Sanction_Month();
		int Expected_Year				 = Sanction_Applicant_Details.get_Sanction_Year();
		String Expected_Branch			 = Sanction_Applicant_Details.get_Sanction_Branch();
		String Expected_Business_Segment = Sanction_Applicant_Details.get_Sanction_Business_Segment();
		String Expected_Department		 = Sanction_Applicant_Details.get_Sanction_Department();
		String Expected_Shift			 = Sanction_Applicant_Details.get_Sanction_Shift();
		int Expected_SS_ID				 = Sanction_Applicant_Details.get_Sanction_SS_ID();
		int Expected_SS_Change_Dated_From= Sanction_Applicant_Details.get_Sanction_SS_Change_Dated_From();
		int Expected_SS_Change_Dated_To	 = Sanction_Applicant_Details.get_Sanction_SS_Change_Dated_To();
		int Expected_SS_Present			 = Sanction_Applicant_Details.get_Sanction_SS_Present();
		int Expected_SS_New				 = Sanction_Applicant_Details.get_Sanction_SS_New();
		boolean Add_New_Dates_Data		 = Sanction_Applicant_Details.get_Sanction_Add_New_Dates_Data();

		boolean pic = false;
		String Issues ="";

		// Compare Month
		if(Actual_Month.equalsIgnoreCase(Expected_Month)) {
			ds.makeGreen("id", monthID);
		} else {
			ds.makeRed("id", monthID);
			pic = true;
			Issues = Issues + "\n" + "Month Details Not Matching, Expected Month: " + Expected_Month + ", Actual Month: " + Actual_Month;
		}

		// Compare Year
		if(Actual_Year.equalsIgnoreCase(String.valueOf(Expected_Year))) {
			ds.makeGreen("id", yearID);
		} else {
			ds.makeRed("id", yearID);
			pic = true;
			Issues = Issues + "\n" + "Year Details Not Matching, Expected Year: " + Expected_Year + ", Actual Year: " + Actual_Year;
		}

		// Compare Branch
		if(Actual_Branch.equalsIgnoreCase(Expected_Branch)) {
			ds.makeGreen("id", branchID);
		} else {
			ds.makeRed("id", branchID);
			pic = true;
			Issues = Issues + "\n" + "Branch Details Not Matching, Expected Branch: " + Expected_Branch + ", Actual Branch: " + Actual_Branch;
		}

		// Compare Business Segment
		if(Actual_Business_Segment.equalsIgnoreCase(Expected_Business_Segment)) {
			ds.makeGreen("id", segmentID);
		} else {
			ds.makeRed("id", segmentID);
			pic = true;
			Issues = Issues + "\n" + "Business Segment Details Not Matching, Expected Business Segment: " + Expected_Business_Segment + ", Actual Business Segment: " + Actual_Business_Segment;
		}

		// Compare Department
		if(Actual_Department.equalsIgnoreCase(Expected_Department)) {
			ds.makeGreen("id", departmentID);
		} else {
			ds.makeRed("id", departmentID);
			pic = true;
			Issues = Issues + "\n" + "Department Details Not Matching, Expected Department: " + Expected_Department + ", Actual Department: " + Actual_Department;
		}

		
		// Compare Employee Login ID
		if(Actual_Employee.contains(Expected_Employee_ID)) {
			ds.makeGreen("id", EmployeeID);
		} else {
			ds.makeRed("id", EmployeeID);
			pic = true;
			Issues = Issues + "\n" + "Employee Login ID Details Not Matching, Expected Employee : " + Expected_Employee_ID + ", Actual Employee : " + Actual_Employee;
		}
		

		// Compare Shift
		if(Actual_Shift.equalsIgnoreCase(Expected_Shift)) {
			ds.makeGreen("id", shiftID);
		} else {
			ds.makeRed("id", shiftID);
			pic = true;
			Issues = Issues + "\n" + "Shift Details Not Matching, Expected Shift: " + Expected_Shift + ", Actual Shift: " + Actual_Shift;
		}

		// Compare SS ID
		if(Actual_SS_ID.equalsIgnoreCase(String.valueOf(Expected_SS_ID))) {
			ds.makeGreen("id", ssId);
		} else {
			ds.makeRed("id", ssId);
			pic = true;
			Issues = Issues + "\n" + "SS ID Details Not Matching, Expected SS ID: " + Expected_SS_ID + ", Actual SS ID: " + Actual_SS_ID;
		}

		// Compare SS Change Date From
		if(Actual_SS_Change_Dated_From.startsWith(String.valueOf(Expected_SS_Change_Dated_From))) {
			ds.makeGreen("id", fromDateID);
		} else {
			ds.makeRed("id", fromDateID);
			pic = true;
			Issues = Issues + "\n" + "SS Change Date From Details Not Matching, Expected From Date: " + Expected_SS_Change_Dated_From + ", Actual From Date: " + Actual_SS_Change_Dated_From;
		}

		// Compare SS Change Date To
		if(Actual_SS_Change_Dated_To.startsWith(String.valueOf(Expected_SS_Change_Dated_To))) {
			ds.makeGreen("id", toDateID);
		} else {
			ds.makeRed("id", toDateID);
			pic = true;
			Issues = Issues + "\n" + "SS Change Date To Details Not Matching, Expected To Date: " + Expected_SS_Change_Dated_To + ", Actual To Date: " + Actual_SS_Change_Dated_To;
		}

		// Compare SS Present
		if(Actual_SS_Present.equalsIgnoreCase(String.valueOf(Expected_SS_Present))) {
			ds.makeGreen("id", ssPresentID);
		} else {
			ds.makeRed("id", ssPresentID);
			pic = true;
			Issues = Issues + "\n" + "SS Present Details Not Matching, Expected SS Present: " + Expected_SS_Present + ", Actual SS Present: " + Actual_SS_Present;
		}

		// Compare SS New
		if(Actual_SS_New.equalsIgnoreCase(String.valueOf(Expected_SS_New))) {
			ds.makeGreen("id", ssNewID);
		} else {
			ds.makeRed("id", ssNewID);
			pic = true;
			Issues = Issues + "\n" + "SS New Details Not Matching, Expected SS New: " + Expected_SS_New + ", Actual SS New: " + Actual_SS_New;
		}

		// Output the issues if any
		if (pic) {
			ds.TakeScreenshotOnImage("User Data Not Matching with Expected Data ",Issues,FolderName);
			Issues = "";
			pic =false;
		} 


		String BaseXpath = "//table[@id='ctl00_ContentPlaceHolder2_GridView1']//tbody/tr[2]/td";

		int totalDates = ds.xTotalRecords(BaseXpath);
		int limit =0;
		// Validating the dates as per user added dates count and Current month dates count
		if(totalDates>Expected_SS_Change_Dated_To) {
			limit = Expected_SS_Change_Dated_To;
		}else {
			limit = totalDates;
		}



		// Previous days Disable validation 
		for(int i =1;i<Expected_SS_Change_Dated_From;i++) {
			boolean disabled = ds.xEnabled(BaseXpath+"["+i+"]/input");

			if(disabled==false) {
				ds.makeGreen("x", BaseXpath+"["+i+"]/input");
			}else{
				pic=true;
				ds.makeRed("x", BaseXpath+"["+i+"]/input");
				Issues = Issues+"/n "+i+" Date is not disabled after Creating Application ";
			}
		}


		// Comparing the data in the table

		for(int i =Expected_SS_Change_Dated_From;i<=limit;i++) {
			boolean Enabled = ds.xEnabled(BaseXpath+"["+i+"]/input");
			if(Enabled==true) {
				ds.makeGreen("x", BaseXpath+"["+i+"]");
			}else{
				pic=true;
				ds.makeRed("x", BaseXpath+"["+i+"]");
				Issues = Issues+"/n "+i+" Date is not Enabled after Creating Application ";
			}


			int ActualStrentRequiredForDate =Integer.valueOf(ds.XpGetAttriVal(BaseXpath+"["+i+"]/input","value"));
			int ExpectedStrentRequiredForDate =0;


			if(Add_New_Dates_Data==true) {
				ExpectedStrentRequiredForDate = (int)Sanction_Application_Creation.getRow(8).getCell(i).getNumericCellValue();
			}else {
				ExpectedStrentRequiredForDate =Expected_SS_New;
			}

			if(ActualStrentRequiredForDate==ExpectedStrentRequiredForDate) {
				ds.makeGreen("x", BaseXpath+"["+i+"]/input");
			}else{
				pic=true;
				ds.makeRed("x", BaseXpath+"["+i+"]/input");
				Issues = Issues+"/n for "+i+" Date Expected Strength is:"+ExpectedStrentRequiredForDate+" Bus showing Actual Strength: "+ActualStrentRequiredForDate;
			}

		}


		// After days Disable validation 
		for(int i =Expected_SS_Change_Dated_To+1;i<=totalDates;i++) {
			boolean disabled = ds.xEnabled(BaseXpath+"["+i+"]/input");

			if(disabled==false) {
				ds.makeGreen("x", BaseXpath+"["+i+"]/input");
			}else{
				pic=true;
				ds.makeRed("x", BaseXpath+"["+i+"]/input");
				Issues = Issues+"/n "+i+" Date is not disabled after Creating Application ";
			}
		}

		if(pic ==true) {
			ds.TakeScreenshotOnImage("Dates Issue in Admin Sanction Appplication after Creating Application ",Issues, FolderName);
		}

		//ds.idClick("ctl00_ContentPlaceHolder2_lnkback");


	}

	@Test(priority = 7,dependsOnMethods = "Sanction_Admin_Side_Application_Data_Validation")
	public static void Sanction_Admin_LogOut() {
		ds.AdminLogOut();

	}
	
	
	
	
	
	
	
}
>>>>>>> e4eb1eb381f1529a4ae80be7f394e2c4f5a73425
