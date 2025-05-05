<<<<<<< HEAD
package ESS_Side;

import org.apache.poi.ss.usermodel.Sheet;
import org.testng.Assert;
import org.testng.TestNG;
import org.testng.annotations.Test;
import BaseSetup.DriverSetup;
import CommonClasses.ProductionExcelFIleHandler;
import CommonClasses.Sanction_Applicant_Details;

public class ESS_Sanction_Application_Approval {

	public static DriverSetup ds = new DriverSetup();
    public static ProductionExcelFIleHandler ex = new ProductionExcelFIleHandler();
    static String FolderName = "ESS_Sanction_Application_Approval";
 
    public static int Level;

    @Test(priority = 1)
    public void ESS_Sanction_Application_Approver_Login() throws Exception {
        ds.ImpWait(5);
        String URL = Sanction_Applicant_Details.get_URL();
        
        ds.getURL(URL);
        
        Sheet Sanction_Application_Creation = ex.SanctionApplicationGetSheet("Sanction_Application_Creation");
        String Applicant_Login_ID = Sanction_Application_Creation.getRow(12+Level).getCell(1).getStringCellValue();
	   
        System.out.println("Logging in as: " + Applicant_Login_ID + " at level: " + Level);
        ds.idSendkeys("txtusename", Applicant_Login_ID);
        ds.idSendkeys("txtpassword", "ultimatixh4m5#");
        ds.idClick("btnlogin");
        ds.ImpWait(2);
        
        try {
            ds.idClick("ctl00_lbtnEss");
        } catch (Exception e) {}

        // Close change password pop-up if exists
        try {
            ds.EnableIdElement("ctl00_ContentPlaceHolder2_btnclosepopup");
            ds.idClick("ctl00_ContentPlaceHolder2_btnclosepopup");
        } catch (Exception e) {}

        ds.xClick("//a[@role='button']");
        ds.xClick("//span[normalize-space()='Claim']");
        ds.xClick("//span[normalize-space()='Production']");
        ds.xClick("//span[normalize-space()='Sanction Strength Approval']");
        ds.xClick("//label[normalize-space()='Pending']");

        Thread.sleep(3000);
    }

	@Test(priority = 2,dependsOnMethods = "ESS_Sanction_Application_Approver_Login")
	public static void ESS_Sanction_Approver_Side_Application_Finding() throws Exception {
		String Sanction_Application_ID = Sanction_Applicant_Details.get_Applicant_Sanction_Application_ID();
		ds.ImpWait(5);
		
		 ds.xClick("//label[normalize-space()='Pending']");
		 ds.idClick("ctl00_ContentPlaceHolder2_btnsearch_Sanc");

		try {
			ds.idClick("ctl00_ContentPlaceHolder2_btnShowAll");
			Thread.sleep(2000);
		} catch (Exception e) {

		}

		String BaseXpath = "//table[@id='tblrp']/tbody//tr";

		int total_Records = ds.xTotalRecords(BaseXpath)-1;

		if(total_Records == 0) {
			ds.TakeScreenshotOnImage("Sanction Application was Not Showing in the ESS Sanction Approval Side "+Level+" ","Sanction Application was Not Showing in the ESS Sanction Approval Side "+Level+" ",FolderName);

			Assert.assertTrue(false);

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
		int Employee_Name_Column_No = 0;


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
		boolean Employee_Name_Column_Displayed = false;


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

			if(HeaderName.contains("Employee Name")) {
				Employee_Name_Column_Displayed = true;
				Employee_Name_Column_No = i;
			}


		}

		//String Expected_Reporting_Manager= Sanction_Applicant_Details.get_Applicant_Reporting_Manager();
		String Expected_Employee_Name	 = Sanction_Applicant_Details.get_Applicant_User_Name();		
		String Expected_Employee_Code	 = Sanction_Applicant_Details.get_Applicant_User_ID();
		String Expected_Month			 = Sanction_Applicant_Details.get_Sanction_Month();
		int Expected_Year				 = Sanction_Applicant_Details.get_Sanction_Year();
		String Expected_Branch			 = Sanction_Applicant_Details.get_Sanction_Branch();
		String Expected_Business_Segment = Sanction_Applicant_Details.get_Sanction_Business_Segment();
		String Expected_Department		 = Sanction_Applicant_Details.get_Sanction_Department();
		String Expected_Shift			 = Sanction_Applicant_Details.get_Sanction_Shift();


		boolean pic = false;
		String Issues = "";

		boolean ApplicationFound = false;

		for(int a =1; a<=total_Records;a++) {
			String ID = ds.XpGetText(BaseXpath+"["+a+"]/td["+Application_ID_Column_No+"]/a");

			if(ID.equalsIgnoreCase(Sanction_Application_ID)) {
				ApplicationFound = true;

				ds.makeGreen("x", (BaseXpath+"["+a+"]/td["+Application_ID_Column_No+"]/a"));

				// If application ID is matched with the Expected id then validation begun
				if(Employee_Code_Column_Displayed==true){
					String Actual_Employee_Code = ds.XpGetText((BaseXpath+"["+a+"]/td["+Employee_Code_Column_No+"]"));

					if(Actual_Employee_Code.equalsIgnoreCase(Expected_Employee_Code)) {
						ds.makeGreen("x", (BaseXpath+"["+a+"]/td["+Employee_Code_Column_No+"]"));
					}else {
						ds.makeRed("x", (BaseXpath+"["+a+"]/td["+Employee_Code_Column_No+"]"));
						pic = true;
						Issues = Issues+"\n"+"Expected: "+Expected_Employee_Code+" Actual: "+Actual_Employee_Code;
					}
				}

				if(Employee_Name_Column_Displayed==true){
					String Actual_Employee_Name = ds.XpGetText((BaseXpath+"["+a+"]/td["+Employee_Name_Column_No+"]"));

					if(Actual_Employee_Name.equalsIgnoreCase(Expected_Employee_Name)) {
						ds.makeGreen("x", (BaseXpath+"["+a+"]/td["+Employee_Name_Column_No+"]"));
					}else {
						ds.makeRed("x", (BaseXpath+"["+a+"]/td["+Employee_Name_Column_No+"]"));
						pic = true;
						Issues = Issues+"\n"+"Expected: "+Expected_Employee_Name+" Actual: "+Actual_Employee_Name;
					}
				}	


				if (Branch_Column_Displayed == true) {
					String Actual_Branch = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Branch_Column_No + "]");

					if (Actual_Branch.equalsIgnoreCase(Expected_Branch)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Branch_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Branch_Column_No + "]");
						pic = true;
						Issues = Issues + "\n" + "Expected: " + Expected_Branch + " Actual: " + Actual_Branch;
					}
				}

				if (Business_Segment_Column_Displayed == true) {
					String Actual_Business_Segment = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Business_Segment_Column_No + "]");

					if (Actual_Business_Segment.equalsIgnoreCase(Expected_Business_Segment)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Business_Segment_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Business_Segment_Column_No + "]");
						pic = true;
						Issues = Issues + "\n" + "Expected: " + Expected_Business_Segment + " Actual: " + Actual_Business_Segment;
					}
				}

				if (Department_Column_Displayed == true) {
					String Actual_Department = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Department_Column_No + "]");

					if (Actual_Department.equalsIgnoreCase(Expected_Department)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Department_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Department_Column_No + "]");
						pic = true;
						Issues = Issues + "\n" + "Expected: " + Expected_Department + " Actual: " + Actual_Department;
					}
				}

				if (Shift_Column_Displayed == true) {
					String Actual_Shift = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Shift_Column_No + "]");

					if (Actual_Shift.equalsIgnoreCase(Expected_Shift)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Shift_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Shift_Column_No + "]");
						pic = true;
						Issues = Issues + "\n" + "Expected: " + Expected_Shift + " Actual: " + Actual_Shift;
					}
				}

				if (Month_Column_Displayed == true) {
					String Actual_Month = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Month_Column_No + "]");

					if (Actual_Month.equalsIgnoreCase(Expected_Month)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Month_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Month_Column_No + "]");
						pic = true;
						Issues = Issues + "\n" + "Expected: " + Expected_Month + " Actual: " + Actual_Month;
					}
				}

				if (Year_Column_Displayed == true) {
					String Actual_Year = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Year_Column_No + "]");

					if (Actual_Year.equalsIgnoreCase(String.valueOf(Expected_Year))) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Year_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Year_Column_No + "]");
						pic = true;
						Issues = Issues + "\n" + "Expected: " + Expected_Year + " Actual: " + Actual_Year;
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
						Issues = Issues + "\n" + "Expected: " + Expected_Applied_Date + " Actual: " + Actual_Applied_Date;
					}
				}

				if (Applied_By_Column_Displayed == true) {
					String Actual_Applied_By = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Applied_By_Column_No + "]");
					String Expected_Applied_By =Sanction_Applicant_Details.get_Sanction_Application_AppliedBy();

					if (Actual_Applied_By.equalsIgnoreCase(Expected_Applied_By)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Applied_By_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Applied_By_Column_No + "]");
						pic = true;
						Issues = Issues + "\n" + "Expected: " + Expected_Applied_By + " Actual: " + Actual_Applied_By;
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
						Issues = Issues + "\n" + "Expected: " + Expected_Manager + " Actual: " + Actual_Manager;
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
						Issues = Issues + "\n" + "Expected: " + Expected_Status + " Actual: " + Actual_Status;
					}
				}

				if(pic ==true) {						
					ds.TakeScreenshotOnImage("Application details was not showing properly in records table In ESS Side Sanction Approval "+Level+" ",Issues,FolderName);
				}

				ds.xClick("//table[@id='tblrp']/tbody/tr["+a+"]/td[2]/a");
				Assert.assertTrue(true);
				break;
			}
		}

		if(ApplicationFound == false) {
			ds.TakeScreenshotOnImage("Application ID "+Sanction_Application_ID+" Was Not found in the table "+Level+" ","Application ID "+Sanction_Application_ID+" Was Not found in the table "+Level+" ",FolderName);
			Assert.assertTrue(false);
		}

	}

	@Test(priority = 3,dependsOnMethods = "ESS_Sanction_Approver_Side_Application_Finding")
	public static void ESS_Sanction_Approver_Side_Application_Data_Validation_And_Approval() throws Exception {		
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
		String Actual_reportingManager = ds.idGetText(reportingManagerID);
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
		if(Actual_reportingManager.contains(Expected_Reporting_Manager)) {
			ds.makeGreen("id", reportingManagerID);
		} else {
			ds.makeRed("id", reportingManagerID);
			pic = true;
			Issues = Issues + "\n" + "Reporting Manager Details Not Matching, Expected Reporting Manager : " + Expected_Reporting_Manager + ", Actual Reporting Manager : " + Actual_reportingManager;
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
			ds.TakeScreenshotOnImage("User Data Not Matching with Expected Data After Approving the Application  ",Issues,FolderName);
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
				Issues = Issues+"\n "+i+" Date is not disabled In ESS Sanction Approver Side ";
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
				Issues = Issues+"\n "+i+" Date is not Enabled In ESS Sanction Approver Side ";
			}


			int ActualStrengthRequiredForDate =Integer.valueOf(ds.XpGetAttriVal(BaseXpath+"["+i+"]/input","value"));
			int ExpectedStrengthRequiredForDate =0;


			if(Add_New_Dates_Data==true) {
				ExpectedStrengthRequiredForDate = (int)Sanction_Application_Creation.getRow(8).getCell(i).getNumericCellValue();
			}else {
				ExpectedStrengthRequiredForDate =Expected_SS_New;
			}

			if(ActualStrengthRequiredForDate==ExpectedStrengthRequiredForDate) {
				ds.makeGreen("x", BaseXpath+"["+i+"]/input");
			}else{
				pic=true;
				ds.makeRed("x", BaseXpath+"["+i+"]/input");
				Issues = Issues+"\n for "+i+" Date Expected Strength is:"+ExpectedStrengthRequiredForDate+" But showing Actual Strength: "+ActualStrengthRequiredForDate;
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
				Issues = Issues+"\n "+i+" Date is not disabled In ESS Sanction Approver Side ";
			}
		}

		if(pic ==true) {
			ds.TakeScreenshotOnImage("Dates Issue in ESS Sanction Approver Side "+Level+" ",Issues, FolderName);
		}

		String Approval = Sanction_Applicant_Details.get_Sanction_Application_Approval();
		if(Approval.equalsIgnoreCase("Approve")) {
			ds.xClick("//label[normalize-space()='Approve']");
		}else {
			ds.xClick("//label[normalize-space()='Reject']");
		}

		ds.idClick("ctl00_ContentPlaceHolder2_btnAdd");

		String Message = ds.XpGetText("//h2[@id='swal2-title']");
		if(Message.contains("Records Saved Successfully")) {
			ds.xClick("//button[normalize-space()='OK']");
			Assert.assertTrue(true);
		}else {
			Assert.assertTrue(false);
		}


	}

	@Test(priority = 4,dependsOnMethods = "ESS_Sanction_Approver_Side_Application_Data_Validation_And_Approval")
	public static void ESS_Sanction_Approver_Sid_Application_Finding_After_Approval() throws Exception {
		String Sanction_Application_ID = Sanction_Applicant_Details.get_Applicant_Sanction_Application_ID();
		ds.ImpWait(5);

		ds.xClick("//label[normalize-space()='Approved/Rejected']");

		try {
			ds.idClick("ctl00_ContentPlaceHolder2_btnShowAll");
			Thread.sleep(2000);
		} catch (Exception e) {

		}

		String BaseXpath = "//table[@id='tblrp']/tbody/tr";

		int total_Records = ds.xTotalRecords(BaseXpath)-1;

		if(total_Records == 0) {
			ds.TakeScreenshotOnImage("Sanction Application was Not Showing in the ESS Side After Approval "+Level+" ","Sanction Application was Not Showing in the ESS Side After Approval "+Level+" ",FolderName);

			Assert.assertTrue(false);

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
		int Employee_Name_Column_No = 0;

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
		boolean Employee_Name_Column_Displayed = false;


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

			if(HeaderName.contains("Employee Name")) {
				Employee_Name_Column_Displayed = true;
				Employee_Name_Column_No = i;
			}

		}

		//String Expected_Reporting_Manager= Sanction_Applicant_Details.get_Applicant_Reporting_Manager();
		String Expected_Employee_Name = Sanction_Applicant_Details.get_Applicant_User_Name();
		String Expected_Employee_Code = Sanction_Applicant_Details.get_Applicant_User_ID();
		String Expected_Month			 = Sanction_Applicant_Details.get_Sanction_Month();
		int Expected_Year				 = Sanction_Applicant_Details.get_Sanction_Year();
		String Expected_Branch			 = Sanction_Applicant_Details.get_Sanction_Branch();
		String Expected_Business_Segment = Sanction_Applicant_Details.get_Sanction_Business_Segment();
		String Expected_Department		 = Sanction_Applicant_Details.get_Sanction_Department();
		String Expected_Shift			 = Sanction_Applicant_Details.get_Sanction_Shift();


		boolean pic = false;
		String Issues = "";

		for(int a =1; a<=total_Records;a++) {
			String ID = ds.XpGetText(BaseXpath+"["+a+"]/td["+Application_ID_Column_No+"]/a");

			if(ID.equalsIgnoreCase(Sanction_Application_ID)) {

				ds.makeGreen("x", (BaseXpath+"["+a+"]/td["+Application_ID_Column_No+"]/a"));

				// If application ID is matched with the Expected id then validation begun
				if(Employee_Code_Column_Displayed==true){
					String Actual_Employee_Code = ds.XpGetText((BaseXpath+"["+a+"]/td["+Employee_Code_Column_No+"]"));

					if(Actual_Employee_Code.equalsIgnoreCase(Expected_Employee_Code)) {
						ds.makeGreen("x", (BaseXpath+"["+a+"]/td["+Employee_Code_Column_No+"]"));
					}else {
						ds.makeRed("x", (BaseXpath+"["+a+"]/td["+Employee_Code_Column_No+"]"));
						pic = true;
						Issues = Issues+"\n"+"Expected: "+Expected_Employee_Code+" Actual: "+Actual_Employee_Code;
					}
				}


				if(Employee_Name_Column_Displayed==true){
					String Actual_Employee_Name = ds.XpGetText((BaseXpath+"["+a+"]/td["+Employee_Name_Column_No+"]"));

					if(Actual_Employee_Name.equalsIgnoreCase(Expected_Employee_Name)) {
						ds.makeGreen("x", (BaseXpath+"["+a+"]/td["+Employee_Name_Column_No+"]"));
					}else {
						ds.makeRed("x", (BaseXpath+"["+a+"]/td["+Employee_Name_Column_No+"]"));
						pic = true;
						Issues = Issues+"\n"+"Expected: "+Expected_Employee_Name+" Actual: "+Actual_Employee_Name;
					}
				}		


				if (Branch_Column_Displayed == true) {
					String Actual_Branch = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Branch_Column_No + "]");

					if (Actual_Branch.equalsIgnoreCase(Expected_Branch)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Branch_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Branch_Column_No + "]");
						pic = true;
						Issues = Issues + "\n" + "Expected: " + Expected_Branch + " Actual: " + Actual_Branch;
					}
				}

				if (Business_Segment_Column_Displayed == true) {
					String Actual_Business_Segment = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Business_Segment_Column_No + "]");

					if (Actual_Business_Segment.equalsIgnoreCase(Expected_Business_Segment)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Business_Segment_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Business_Segment_Column_No + "]");
						pic = true;
						Issues = Issues + "\n" + "Expected: " + Expected_Business_Segment + " Actual: " + Actual_Business_Segment;
					}
				}

				if (Department_Column_Displayed == true) {
					String Actual_Department = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Department_Column_No + "]");

					if (Actual_Department.equalsIgnoreCase(Expected_Department)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Department_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Department_Column_No + "]");
						pic = true;
						Issues = Issues + "\n" + "Expected: " + Expected_Department + " Actual: " + Actual_Department;
					}
				}

				if (Shift_Column_Displayed == true) {
					String Actual_Shift = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Shift_Column_No + "]");

					if (Actual_Shift.equalsIgnoreCase(Expected_Shift)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Shift_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Shift_Column_No + "]");
						pic = true;
						Issues = Issues + "\n" + "Expected: " + Expected_Shift + " Actual: " + Actual_Shift;
					}
				}

				if (Month_Column_Displayed == true) {
					String Actual_Month = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Month_Column_No + "]");

					if (Actual_Month.equalsIgnoreCase(Expected_Month)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Month_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Month_Column_No + "]");
						pic = true;
						Issues = Issues + "\n" + "Expected: " + Expected_Month + " Actual: " + Actual_Month;
					}
				}

				if (Year_Column_Displayed == true) {
					String Actual_Year = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Year_Column_No + "]");

					if (Actual_Year.equalsIgnoreCase(String.valueOf(Expected_Year))) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Year_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Year_Column_No + "]");
						pic = true;
						Issues = Issues + "\n" + "Expected: " + Expected_Year + " Actual: " + Actual_Year;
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
						Issues = Issues + "\n" + "Expected: " + Expected_Applied_Date + " Actual: " + Actual_Applied_Date;
					}
				}

				if (Applied_By_Column_Displayed == true) {
					String Actual_Applied_By = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Applied_By_Column_No + "]");
					String Expected_Applied_By =Sanction_Applicant_Details.get_Sanction_Application_AppliedBy();

					if (Actual_Applied_By.equalsIgnoreCase(Expected_Applied_By)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Applied_By_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Applied_By_Column_No + "]");
						pic = true;
						Issues = Issues + "\n" + "Expected: " + Expected_Applied_By + " Actual: " + Actual_Applied_By;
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
						Issues = Issues + "\n" + "Expected: " + Expected_Manager + " Actual: " + Actual_Manager;
					}
				}

				if (Status_Column_Displayed == true) {
					String Actual_Status = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Status_Column_No + "]");
					String Expected_Status =Sanction_Applicant_Details.get_Sanction_Application_Approval();

					if (Actual_Status.contains(Expected_Status)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Status_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Status_Column_No + "]");
						pic = true;
						Issues = Issues + "\n" + "Expected: " + Expected_Status + " Actual: " + Actual_Status;
					}
				}

				if(pic ==true) {						
					ds.TakeScreenshotOnImage("Application details was not showing properly in records table In ESS Side After Approval "+Level+" ",Issues,FolderName);
				}

				ds.xClick("//table[@id='tblrp']/tbody/tr["+a+"]/td[2]/a");
				Thread.sleep(2000);
				boolean ApplicationOpened = ds.idDisplayed("ctl00_ContentPlaceHolder2_ddlmonth");
				if(ApplicationOpened==false) {
					ds.TakeScreenshotOnImage("Unable to Open the Approved Sanction application in the ESS Approver side "+Level+" ","Unable to Open the Approved Sanction application in the ESS Approver side "+Level+" ",FolderName);
					//Assert.assertTrue(false);
				}
				//Assert.assertTrue(ApplicationOpened);
				break;
			}
		}

	}

	@Test(priority = 5,dependsOnMethods = "ESS_Sanction_Approver_Sid_Application_Finding_After_Approval")
	public static void ESS_Sanction_Approver_Side_Application_Data_Validation_After_Approval() throws Exception {		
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
		String Actual_reportingManager = ds.idGetText(reportingManagerID);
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
		if(Actual_reportingManager.contains(Expected_Reporting_Manager)) {
			ds.makeGreen("id", reportingManagerID);
		} else {
			ds.makeRed("id", reportingManagerID);
			pic = true;
			Issues = Issues + "\n" + "Employee Login ID Details Not Matching, Expected Employee : " + Expected_Reporting_Manager + ", Actual Employee : " + Actual_reportingManager;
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
			ds.TakeScreenshotOnImage("User Data Not Matching with Expected Data After Approving the Application In ESS Side "+Level+" ",Issues,FolderName);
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
				Issues = Issues+"\n "+i+" Date is not disabled after Approving the Application in ESS Side ";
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
				Issues = Issues+"\n "+i+" Date is not Enabled after Approving the Application in ESS Side ";
			}


			int ActualStrengthRequiredForDate =Integer.valueOf(ds.XpGetAttriVal(BaseXpath+"["+i+"]/input","value"));
			int ExpectedStrengthRequiredForDate =0;


			if(Add_New_Dates_Data==true) {
				ExpectedStrengthRequiredForDate = (int)Sanction_Application_Creation.getRow(8).getCell(i).getNumericCellValue();
			}else {
				ExpectedStrengthRequiredForDate =Expected_SS_New;
			}

			if(ActualStrengthRequiredForDate==ExpectedStrengthRequiredForDate) {
				ds.makeGreen("x", BaseXpath+"["+i+"]/input");
			}else{
				pic=true;
				ds.makeRed("x", BaseXpath+"["+i+"]/input");
				Issues = Issues+"\n for "+i+" Date Expected Strength is:"+ExpectedStrengthRequiredForDate+" But showing Actual Strength: "+ActualStrengthRequiredForDate;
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
				Issues = Issues+"\n "+i+" Date is not disabled after Approving the Application in ESS Side ";
			}
		}

		if(pic ==true) {
			ds.TakeScreenshotOnImage("Dates Issue in ESS Sanction Application after Approving the Application in ESS Side "+Level+" ",Issues, FolderName);
		}

		//ds.idClick("ctl00_ContentPlaceHolder2_lnkback");


	}

	
	@Test(priority = 6,dependsOnMethods = "ESS_Sanction_Approver_Sid_Application_Finding_After_Approval")
	
	public static void Sanction_Approver_LogOut() throws Exception {
		ds.ESSLogOut();
	}

	@Test(dependsOnMethods = "Sanction_Approver_LogOut")
	public static void Sanction_Approved_Validation_In_Admin_And_ESS_Side() throws Exception {
		int totalApprovalLevels = Sanction_Applicant_Details.get_Sanction_Total_Approval_Levels();
		
		if(Level==totalApprovalLevels) {
			TestNG testng = new TestNG();
			
			// Add the test class you want to run
			testng.setTestClasses(new Class[] { CommonClasses.Sanction_ESS_Applicant_Side_Application_Validation_After_Approval.class });
			CommonClasses. Sanction_ESS_Applicant_Side_Application_Validation_After_Approval.FolderName =FolderName;
			testng.run();
			
			// Add the test class you want to run
			testng.setTestClasses(new Class[] { CommonClasses.Sanction_Admin_Side_Application_Validation_After_Approval.class });
			CommonClasses. Sanction_Admin_Side_Application_Validation_After_Approval.FolderName =FolderName;
			// Run the tests (dependencies will be handled by TestNG automatically)
			testng.run();
		}		
		
	}


}
=======
package ESS_Side;

import org.apache.poi.ss.usermodel.Sheet;
import org.testng.Assert;
import org.testng.TestNG;
import org.testng.annotations.Test;
import BaseSetup.DriverSetup;
import CommonClasses.ProductionExcelFIleHandler;
import CommonClasses.Sanction_Applicant_Details;

public class ESS_Sanction_Application_Approval {

	public static DriverSetup ds = new DriverSetup();
    public static ProductionExcelFIleHandler ex = new ProductionExcelFIleHandler();
    static String FolderName = "ESS_Sanction_Application_Approval";
 
    public static int Level;

    @Test(priority = 1)
    public void ESS_Sanction_Application_Approver_Login() throws Exception {
        ds.ImpWait(5);
        String URL = Sanction_Applicant_Details.get_URL();
        
        ds.getURL(URL);
        
        Sheet Sanction_Application_Creation = ex.SanctionApplicationGetSheet("Sanction_Application_Creation");
        String Applicant_Login_ID = Sanction_Application_Creation.getRow(12+Level).getCell(1).getStringCellValue();
	   
        System.out.println("Logging in as: " + Applicant_Login_ID + " at level: " + Level);
        ds.idSendkeys("txtusename", Applicant_Login_ID);
        ds.idSendkeys("txtpassword", "ultimatixh4m5#");
        ds.idClick("btnlogin");
        ds.ImpWait(2);
        
        try {
            ds.idClick("ctl00_lbtnEss");
        } catch (Exception e) {}

        // Close change password pop-up if exists
        try {
            ds.EnableIdElement("ctl00_ContentPlaceHolder2_btnclosepopup");
            ds.idClick("ctl00_ContentPlaceHolder2_btnclosepopup");
        } catch (Exception e) {}

        ds.xClick("//a[@role='button']");
        ds.xClick("//span[normalize-space()='Claim']");
        ds.xClick("//span[normalize-space()='Production']");
        ds.xClick("//span[normalize-space()='Sanction Strength Approval']");
        ds.xClick("//label[normalize-space()='Pending']");

        Thread.sleep(3000);
    }

	@Test(priority = 2,dependsOnMethods = "ESS_Sanction_Application_Approver_Login")
	public static void ESS_Sanction_Approver_Side_Application_Finding() throws Exception {
		String Sanction_Application_ID = Sanction_Applicant_Details.get_Applicant_Sanction_Application_ID();
		ds.ImpWait(5);
		
		 ds.xClick("//label[normalize-space()='Pending']");
		 ds.idClick("ctl00_ContentPlaceHolder2_btnsearch_Sanc");

		try {
			ds.idClick("ctl00_ContentPlaceHolder2_btnShowAll");
			Thread.sleep(2000);
		} catch (Exception e) {

		}

		String BaseXpath = "//table[@id='tblrp']/tbody//tr";

		int total_Records = ds.xTotalRecords(BaseXpath)-1;

		if(total_Records == 0) {
			ds.TakeScreenshotOnImage("Sanction Application was Not Showing in the ESS Sanction Approval Side "+Level+" ","Sanction Application was Not Showing in the ESS Sanction Approval Side "+Level+" ",FolderName);

			Assert.assertTrue(false);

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
		int Employee_Name_Column_No = 0;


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
		boolean Employee_Name_Column_Displayed = false;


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

			if(HeaderName.contains("Employee Name")) {
				Employee_Name_Column_Displayed = true;
				Employee_Name_Column_No = i;
			}


		}

		//String Expected_Reporting_Manager= Sanction_Applicant_Details.get_Applicant_Reporting_Manager();
		String Expected_Employee_Name	 = Sanction_Applicant_Details.get_Applicant_User_Name();		
		String Expected_Employee_Code	 = Sanction_Applicant_Details.get_Applicant_User_ID();
		String Expected_Month			 = Sanction_Applicant_Details.get_Sanction_Month();
		int Expected_Year				 = Sanction_Applicant_Details.get_Sanction_Year();
		String Expected_Branch			 = Sanction_Applicant_Details.get_Sanction_Branch();
		String Expected_Business_Segment = Sanction_Applicant_Details.get_Sanction_Business_Segment();
		String Expected_Department		 = Sanction_Applicant_Details.get_Sanction_Department();
		String Expected_Shift			 = Sanction_Applicant_Details.get_Sanction_Shift();


		boolean pic = false;
		String Issues = "";

		boolean ApplicationFound = false;

		for(int a =1; a<=total_Records;a++) {
			String ID = ds.XpGetText(BaseXpath+"["+a+"]/td["+Application_ID_Column_No+"]/a");

			if(ID.equalsIgnoreCase(Sanction_Application_ID)) {
				ApplicationFound = true;

				ds.makeGreen("x", (BaseXpath+"["+a+"]/td["+Application_ID_Column_No+"]/a"));

				// If application ID is matched with the Expected id then validation begun
				if(Employee_Code_Column_Displayed==true){
					String Actual_Employee_Code = ds.XpGetText((BaseXpath+"["+a+"]/td["+Employee_Code_Column_No+"]"));

					if(Actual_Employee_Code.equalsIgnoreCase(Expected_Employee_Code)) {
						ds.makeGreen("x", (BaseXpath+"["+a+"]/td["+Employee_Code_Column_No+"]"));
					}else {
						ds.makeRed("x", (BaseXpath+"["+a+"]/td["+Employee_Code_Column_No+"]"));
						pic = true;
						Issues = Issues+"\n"+"Expected: "+Expected_Employee_Code+" Actual: "+Actual_Employee_Code;
					}
				}

				if(Employee_Name_Column_Displayed==true){
					String Actual_Employee_Name = ds.XpGetText((BaseXpath+"["+a+"]/td["+Employee_Name_Column_No+"]"));

					if(Actual_Employee_Name.equalsIgnoreCase(Expected_Employee_Name)) {
						ds.makeGreen("x", (BaseXpath+"["+a+"]/td["+Employee_Name_Column_No+"]"));
					}else {
						ds.makeRed("x", (BaseXpath+"["+a+"]/td["+Employee_Name_Column_No+"]"));
						pic = true;
						Issues = Issues+"\n"+"Expected: "+Expected_Employee_Name+" Actual: "+Actual_Employee_Name;
					}
				}	


				if (Branch_Column_Displayed == true) {
					String Actual_Branch = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Branch_Column_No + "]");

					if (Actual_Branch.equalsIgnoreCase(Expected_Branch)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Branch_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Branch_Column_No + "]");
						pic = true;
						Issues = Issues + "\n" + "Expected: " + Expected_Branch + " Actual: " + Actual_Branch;
					}
				}

				if (Business_Segment_Column_Displayed == true) {
					String Actual_Business_Segment = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Business_Segment_Column_No + "]");

					if (Actual_Business_Segment.equalsIgnoreCase(Expected_Business_Segment)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Business_Segment_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Business_Segment_Column_No + "]");
						pic = true;
						Issues = Issues + "\n" + "Expected: " + Expected_Business_Segment + " Actual: " + Actual_Business_Segment;
					}
				}

				if (Department_Column_Displayed == true) {
					String Actual_Department = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Department_Column_No + "]");

					if (Actual_Department.equalsIgnoreCase(Expected_Department)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Department_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Department_Column_No + "]");
						pic = true;
						Issues = Issues + "\n" + "Expected: " + Expected_Department + " Actual: " + Actual_Department;
					}
				}

				if (Shift_Column_Displayed == true) {
					String Actual_Shift = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Shift_Column_No + "]");

					if (Actual_Shift.equalsIgnoreCase(Expected_Shift)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Shift_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Shift_Column_No + "]");
						pic = true;
						Issues = Issues + "\n" + "Expected: " + Expected_Shift + " Actual: " + Actual_Shift;
					}
				}

				if (Month_Column_Displayed == true) {
					String Actual_Month = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Month_Column_No + "]");

					if (Actual_Month.equalsIgnoreCase(Expected_Month)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Month_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Month_Column_No + "]");
						pic = true;
						Issues = Issues + "\n" + "Expected: " + Expected_Month + " Actual: " + Actual_Month;
					}
				}

				if (Year_Column_Displayed == true) {
					String Actual_Year = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Year_Column_No + "]");

					if (Actual_Year.equalsIgnoreCase(String.valueOf(Expected_Year))) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Year_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Year_Column_No + "]");
						pic = true;
						Issues = Issues + "\n" + "Expected: " + Expected_Year + " Actual: " + Actual_Year;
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
						Issues = Issues + "\n" + "Expected: " + Expected_Applied_Date + " Actual: " + Actual_Applied_Date;
					}
				}

				if (Applied_By_Column_Displayed == true) {
					String Actual_Applied_By = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Applied_By_Column_No + "]");
					String Expected_Applied_By =Sanction_Applicant_Details.get_Sanction_Application_AppliedBy();

					if (Actual_Applied_By.equalsIgnoreCase(Expected_Applied_By)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Applied_By_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Applied_By_Column_No + "]");
						pic = true;
						Issues = Issues + "\n" + "Expected: " + Expected_Applied_By + " Actual: " + Actual_Applied_By;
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
						Issues = Issues + "\n" + "Expected: " + Expected_Manager + " Actual: " + Actual_Manager;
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
						Issues = Issues + "\n" + "Expected: " + Expected_Status + " Actual: " + Actual_Status;
					}
				}

				if(pic ==true) {						
					ds.TakeScreenshotOnImage("Application details was not showing properly in records table In ESS Side Sanction Approval "+Level+" ",Issues,FolderName);
				}

				ds.xClick("//table[@id='tblrp']/tbody/tr["+a+"]/td[2]/a");
				Assert.assertTrue(true);
				break;
			}
		}

		if(ApplicationFound == false) {
			ds.TakeScreenshotOnImage("Application ID "+Sanction_Application_ID+" Was Not found in the table "+Level+" ","Application ID "+Sanction_Application_ID+" Was Not found in the table "+Level+" ",FolderName);
			Assert.assertTrue(false);
		}

	}

	@Test(priority = 3,dependsOnMethods = "ESS_Sanction_Approver_Side_Application_Finding")
	public static void ESS_Sanction_Approver_Side_Application_Data_Validation_And_Approval() throws Exception {		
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
		String Actual_reportingManager = ds.idGetText(reportingManagerID);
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
		if(Actual_reportingManager.contains(Expected_Reporting_Manager)) {
			ds.makeGreen("id", reportingManagerID);
		} else {
			ds.makeRed("id", reportingManagerID);
			pic = true;
			Issues = Issues + "\n" + "Reporting Manager Details Not Matching, Expected Reporting Manager : " + Expected_Reporting_Manager + ", Actual Reporting Manager : " + Actual_reportingManager;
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
			ds.TakeScreenshotOnImage("User Data Not Matching with Expected Data After Approving the Application  ",Issues,FolderName);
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
				Issues = Issues+"\n "+i+" Date is not disabled In ESS Sanction Approver Side ";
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
				Issues = Issues+"\n "+i+" Date is not Enabled In ESS Sanction Approver Side ";
			}


			int ActualStrengthRequiredForDate =Integer.valueOf(ds.XpGetAttriVal(BaseXpath+"["+i+"]/input","value"));
			int ExpectedStrengthRequiredForDate =0;


			if(Add_New_Dates_Data==true) {
				ExpectedStrengthRequiredForDate = (int)Sanction_Application_Creation.getRow(8).getCell(i).getNumericCellValue();
			}else {
				ExpectedStrengthRequiredForDate =Expected_SS_New;
			}

			if(ActualStrengthRequiredForDate==ExpectedStrengthRequiredForDate) {
				ds.makeGreen("x", BaseXpath+"["+i+"]/input");
			}else{
				pic=true;
				ds.makeRed("x", BaseXpath+"["+i+"]/input");
				Issues = Issues+"\n for "+i+" Date Expected Strength is:"+ExpectedStrengthRequiredForDate+" But showing Actual Strength: "+ActualStrengthRequiredForDate;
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
				Issues = Issues+"\n "+i+" Date is not disabled In ESS Sanction Approver Side ";
			}
		}

		if(pic ==true) {
			ds.TakeScreenshotOnImage("Dates Issue in ESS Sanction Approver Side "+Level+" ",Issues, FolderName);
		}

		String Approval = Sanction_Applicant_Details.get_Sanction_Application_Approval();
		if(Approval.equalsIgnoreCase("Approve")) {
			ds.xClick("//label[normalize-space()='Approve']");
		}else {
			ds.xClick("//label[normalize-space()='Reject']");
		}

		ds.idClick("ctl00_ContentPlaceHolder2_btnAdd");

		String Message = ds.XpGetText("//h2[@id='swal2-title']");
		if(Message.contains("Records Saved Successfully")) {
			ds.xClick("//button[normalize-space()='OK']");
			Assert.assertTrue(true);
		}else {
			Assert.assertTrue(false);
		}


	}

	@Test(priority = 4,dependsOnMethods = "ESS_Sanction_Approver_Side_Application_Data_Validation_And_Approval")
	public static void ESS_Sanction_Approver_Sid_Application_Finding_After_Approval() throws Exception {
		String Sanction_Application_ID = Sanction_Applicant_Details.get_Applicant_Sanction_Application_ID();
		ds.ImpWait(5);

		ds.xClick("//label[normalize-space()='Approved/Rejected']");

		try {
			ds.idClick("ctl00_ContentPlaceHolder2_btnShowAll");
			Thread.sleep(2000);
		} catch (Exception e) {

		}

		String BaseXpath = "//table[@id='tblrp']/tbody/tr";

		int total_Records = ds.xTotalRecords(BaseXpath)-1;

		if(total_Records == 0) {
			ds.TakeScreenshotOnImage("Sanction Application was Not Showing in the ESS Side After Approval "+Level+" ","Sanction Application was Not Showing in the ESS Side After Approval "+Level+" ",FolderName);

			Assert.assertTrue(false);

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
		int Employee_Name_Column_No = 0;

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
		boolean Employee_Name_Column_Displayed = false;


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

			if(HeaderName.contains("Employee Name")) {
				Employee_Name_Column_Displayed = true;
				Employee_Name_Column_No = i;
			}

		}

		//String Expected_Reporting_Manager= Sanction_Applicant_Details.get_Applicant_Reporting_Manager();
		String Expected_Employee_Name = Sanction_Applicant_Details.get_Applicant_User_Name();
		String Expected_Employee_Code = Sanction_Applicant_Details.get_Applicant_User_ID();
		String Expected_Month			 = Sanction_Applicant_Details.get_Sanction_Month();
		int Expected_Year				 = Sanction_Applicant_Details.get_Sanction_Year();
		String Expected_Branch			 = Sanction_Applicant_Details.get_Sanction_Branch();
		String Expected_Business_Segment = Sanction_Applicant_Details.get_Sanction_Business_Segment();
		String Expected_Department		 = Sanction_Applicant_Details.get_Sanction_Department();
		String Expected_Shift			 = Sanction_Applicant_Details.get_Sanction_Shift();


		boolean pic = false;
		String Issues = "";

		for(int a =1; a<=total_Records;a++) {
			String ID = ds.XpGetText(BaseXpath+"["+a+"]/td["+Application_ID_Column_No+"]/a");

			if(ID.equalsIgnoreCase(Sanction_Application_ID)) {

				ds.makeGreen("x", (BaseXpath+"["+a+"]/td["+Application_ID_Column_No+"]/a"));

				// If application ID is matched with the Expected id then validation begun
				if(Employee_Code_Column_Displayed==true){
					String Actual_Employee_Code = ds.XpGetText((BaseXpath+"["+a+"]/td["+Employee_Code_Column_No+"]"));

					if(Actual_Employee_Code.equalsIgnoreCase(Expected_Employee_Code)) {
						ds.makeGreen("x", (BaseXpath+"["+a+"]/td["+Employee_Code_Column_No+"]"));
					}else {
						ds.makeRed("x", (BaseXpath+"["+a+"]/td["+Employee_Code_Column_No+"]"));
						pic = true;
						Issues = Issues+"\n"+"Expected: "+Expected_Employee_Code+" Actual: "+Actual_Employee_Code;
					}
				}


				if(Employee_Name_Column_Displayed==true){
					String Actual_Employee_Name = ds.XpGetText((BaseXpath+"["+a+"]/td["+Employee_Name_Column_No+"]"));

					if(Actual_Employee_Name.equalsIgnoreCase(Expected_Employee_Name)) {
						ds.makeGreen("x", (BaseXpath+"["+a+"]/td["+Employee_Name_Column_No+"]"));
					}else {
						ds.makeRed("x", (BaseXpath+"["+a+"]/td["+Employee_Name_Column_No+"]"));
						pic = true;
						Issues = Issues+"\n"+"Expected: "+Expected_Employee_Name+" Actual: "+Actual_Employee_Name;
					}
				}		


				if (Branch_Column_Displayed == true) {
					String Actual_Branch = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Branch_Column_No + "]");

					if (Actual_Branch.equalsIgnoreCase(Expected_Branch)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Branch_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Branch_Column_No + "]");
						pic = true;
						Issues = Issues + "\n" + "Expected: " + Expected_Branch + " Actual: " + Actual_Branch;
					}
				}

				if (Business_Segment_Column_Displayed == true) {
					String Actual_Business_Segment = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Business_Segment_Column_No + "]");

					if (Actual_Business_Segment.equalsIgnoreCase(Expected_Business_Segment)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Business_Segment_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Business_Segment_Column_No + "]");
						pic = true;
						Issues = Issues + "\n" + "Expected: " + Expected_Business_Segment + " Actual: " + Actual_Business_Segment;
					}
				}

				if (Department_Column_Displayed == true) {
					String Actual_Department = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Department_Column_No + "]");

					if (Actual_Department.equalsIgnoreCase(Expected_Department)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Department_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Department_Column_No + "]");
						pic = true;
						Issues = Issues + "\n" + "Expected: " + Expected_Department + " Actual: " + Actual_Department;
					}
				}

				if (Shift_Column_Displayed == true) {
					String Actual_Shift = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Shift_Column_No + "]");

					if (Actual_Shift.equalsIgnoreCase(Expected_Shift)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Shift_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Shift_Column_No + "]");
						pic = true;
						Issues = Issues + "\n" + "Expected: " + Expected_Shift + " Actual: " + Actual_Shift;
					}
				}

				if (Month_Column_Displayed == true) {
					String Actual_Month = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Month_Column_No + "]");

					if (Actual_Month.equalsIgnoreCase(Expected_Month)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Month_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Month_Column_No + "]");
						pic = true;
						Issues = Issues + "\n" + "Expected: " + Expected_Month + " Actual: " + Actual_Month;
					}
				}

				if (Year_Column_Displayed == true) {
					String Actual_Year = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Year_Column_No + "]");

					if (Actual_Year.equalsIgnoreCase(String.valueOf(Expected_Year))) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Year_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Year_Column_No + "]");
						pic = true;
						Issues = Issues + "\n" + "Expected: " + Expected_Year + " Actual: " + Actual_Year;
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
						Issues = Issues + "\n" + "Expected: " + Expected_Applied_Date + " Actual: " + Actual_Applied_Date;
					}
				}

				if (Applied_By_Column_Displayed == true) {
					String Actual_Applied_By = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Applied_By_Column_No + "]");
					String Expected_Applied_By =Sanction_Applicant_Details.get_Sanction_Application_AppliedBy();

					if (Actual_Applied_By.equalsIgnoreCase(Expected_Applied_By)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Applied_By_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Applied_By_Column_No + "]");
						pic = true;
						Issues = Issues + "\n" + "Expected: " + Expected_Applied_By + " Actual: " + Actual_Applied_By;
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
						Issues = Issues + "\n" + "Expected: " + Expected_Manager + " Actual: " + Actual_Manager;
					}
				}

				if (Status_Column_Displayed == true) {
					String Actual_Status = ds.XpGetText(BaseXpath + "[" + a + "]/td[" + Status_Column_No + "]");
					String Expected_Status =Sanction_Applicant_Details.get_Sanction_Application_Approval();

					if (Actual_Status.contains(Expected_Status)) {
						ds.makeGreen("x", BaseXpath + "[" + a + "]/td[" + Status_Column_No + "]");
					} else {
						ds.makeRed("x", BaseXpath + "[" + a + "]/td[" + Status_Column_No + "]");
						pic = true;
						Issues = Issues + "\n" + "Expected: " + Expected_Status + " Actual: " + Actual_Status;
					}
				}

				if(pic ==true) {						
					ds.TakeScreenshotOnImage("Application details was not showing properly in records table In ESS Side After Approval "+Level+" ",Issues,FolderName);
				}

				ds.xClick("//table[@id='tblrp']/tbody/tr["+a+"]/td[2]/a");
				Thread.sleep(2000);
				boolean ApplicationOpened = ds.idDisplayed("ctl00_ContentPlaceHolder2_ddlmonth");
				if(ApplicationOpened==false) {
					ds.TakeScreenshotOnImage("Unable to Open the Approved Sanction application in the ESS Approver side "+Level+" ","Unable to Open the Approved Sanction application in the ESS Approver side "+Level+" ",FolderName);
					//Assert.assertTrue(false);
				}
				//Assert.assertTrue(ApplicationOpened);
				break;
			}
		}

	}

	@Test(priority = 5,dependsOnMethods = "ESS_Sanction_Approver_Sid_Application_Finding_After_Approval")
	public static void ESS_Sanction_Approver_Side_Application_Data_Validation_After_Approval() throws Exception {		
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
		String Actual_reportingManager = ds.idGetText(reportingManagerID);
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
		if(Actual_reportingManager.contains(Expected_Reporting_Manager)) {
			ds.makeGreen("id", reportingManagerID);
		} else {
			ds.makeRed("id", reportingManagerID);
			pic = true;
			Issues = Issues + "\n" + "Employee Login ID Details Not Matching, Expected Employee : " + Expected_Reporting_Manager + ", Actual Employee : " + Actual_reportingManager;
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
			ds.TakeScreenshotOnImage("User Data Not Matching with Expected Data After Approving the Application In ESS Side "+Level+" ",Issues,FolderName);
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
				Issues = Issues+"\n "+i+" Date is not disabled after Approving the Application in ESS Side ";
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
				Issues = Issues+"\n "+i+" Date is not Enabled after Approving the Application in ESS Side ";
			}


			int ActualStrengthRequiredForDate =Integer.valueOf(ds.XpGetAttriVal(BaseXpath+"["+i+"]/input","value"));
			int ExpectedStrengthRequiredForDate =0;


			if(Add_New_Dates_Data==true) {
				ExpectedStrengthRequiredForDate = (int)Sanction_Application_Creation.getRow(8).getCell(i).getNumericCellValue();
			}else {
				ExpectedStrengthRequiredForDate =Expected_SS_New;
			}

			if(ActualStrengthRequiredForDate==ExpectedStrengthRequiredForDate) {
				ds.makeGreen("x", BaseXpath+"["+i+"]/input");
			}else{
				pic=true;
				ds.makeRed("x", BaseXpath+"["+i+"]/input");
				Issues = Issues+"\n for "+i+" Date Expected Strength is:"+ExpectedStrengthRequiredForDate+" But showing Actual Strength: "+ActualStrengthRequiredForDate;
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
				Issues = Issues+"\n "+i+" Date is not disabled after Approving the Application in ESS Side ";
			}
		}

		if(pic ==true) {
			ds.TakeScreenshotOnImage("Dates Issue in ESS Sanction Application after Approving the Application in ESS Side "+Level+" ",Issues, FolderName);
		}

		//ds.idClick("ctl00_ContentPlaceHolder2_lnkback");


	}

	
	@Test(priority = 6,dependsOnMethods = "ESS_Sanction_Approver_Sid_Application_Finding_After_Approval")
	
	public static void Sanction_Approver_LogOut() throws Exception {
		ds.ESSLogOut();
	}

	@Test(dependsOnMethods = "Sanction_Approver_LogOut")
	public static void Sanction_Approved_Validation_In_Admin_And_ESS_Side() throws Exception {
		int totalApprovalLevels = Sanction_Applicant_Details.get_Sanction_Total_Approval_Levels();
		
		if(Level==totalApprovalLevels) {
			TestNG testng = new TestNG();
			
			// Add the test class you want to run
			testng.setTestClasses(new Class[] { CommonClasses.Sanction_ESS_Applicant_Side_Application_Validation_After_Approval.class });
			CommonClasses. Sanction_ESS_Applicant_Side_Application_Validation_After_Approval.FolderName =FolderName;
			testng.run();
			
			// Add the test class you want to run
			testng.setTestClasses(new Class[] { CommonClasses.Sanction_Admin_Side_Application_Validation_After_Approval.class });
			CommonClasses. Sanction_Admin_Side_Application_Validation_After_Approval.FolderName =FolderName;
			// Run the tests (dependencies will be handled by TestNG automatically)
			testng.run();
		}		
		
	}


}
>>>>>>> e4eb1eb381f1529a4ae80be7f394e2c4f5a73425
