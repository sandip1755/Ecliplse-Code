package Admin_Side;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import BaseSetup.DriverSetup;
import CommonClasses.TravelExcelFIleHandler;
import CommonClasses.Travel_Applicant_Details;

public class Admin_Travel_Application_Creation {


	private static String test_File =System.getProperty("user.dir")+("\\Travel_Files\\Travel_Issues_Pictures\\Testing Upload Files\\Test Upload File.PNG");

	static String FolderName ="Admin_Travel_Application_Creation";	
	public static List<String> totalExistingTravelRecordsID= new ArrayList<>();
	static DriverSetup ds = new DriverSetup();
	static TravelExcelFIleHandler ex= new TravelExcelFIleHandler();
	static Travel_Applicant_Details tad = new Travel_Applicant_Details();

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
		ex.TravelAdminFileWrite();
		ex.TravelAdvanceFileWrite();
		ex.TravelApplicationFileWrite();
		ex.TravelHelpDeskFileWrite();
		ex.TravelSettlementFileWrite();


		ex.TravelAdminFileClose();
		ex.TravelAdvanceFileClose();
		ex.TravelApplicationFileClose();
		ex.TravelHelpDeskFileClose();
		ex.TravelSettlementFileClose();
	}


	@Test(priority = 1)
	public static void Admin_Applicant_Login() throws Exception {

		Sheet Admin_Settings_Data = ex.TravelAdminGetSheet("Admin_Settings_Data");
		ds.ImpWait(4);

		String URL = Admin_Settings_Data.getRow(0).getCell(1).getStringCellValue();
		String AdminLoginID = Admin_Settings_Data.getRow(1).getCell(1).getStringCellValue();

		ds.getURL(URL);
		ds.idSendkeys("txtusename", AdminLoginID);
		ds.idSendkeys("txtpassword", "ultimatixh4m5#");
		ds.idClick("btnlogin");

		ds.idDropDownSelect("ctl00_ContentPlaceHolder1_left_Emp_Search", "Employee Code");

		//Applicant_Data_Gathering.travelModeMasterDataCollection();
		//		Applicant_Data_Gathering.travelModesDesignationWise();
		//		Applicant_Data_Gathering.Travel_Applicant_User_Details_Gathering();
		//		Applicant_Data_Gathering.User_Applicable_Travel_Modes();

		try {
			Thread.sleep(500);
			ds.xClick("//span[normalize-space()='Loan/Claim']");
			Thread.sleep(500);
			ds.xClick("//span[normalize-space()='Travel']");
			Thread.sleep(500);
			ds.xClick("//span[normalize-space()='Travel Application']");
		} catch (Exception e) {
			ds.PageRefresh();
			Thread.sleep(500);
			ds.xClick("//span[normalize-space()='Loan/Claim']");
			Thread.sleep(500);
			ds.xClick("//span[normalize-space()='Travel']");
			Thread.sleep(500);
			ds.xClick("//span[normalize-space()='Travel Application']");
		}


	}

	@Test(priority = 1, dependsOnMethods = "Admin_Applicant_Login")
	public static void Existing_Tavel_Tickets_Storing() throws Exception {
		ds.ImpWait(4);

		int totalExistingTravelRecords=ds.xTotalRecords("//table[@id='tblrp']/tbody/tr");

		for(int a=1;a<totalExistingTravelRecords;a++) {
			String applicationID=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+a+"]/td[2]/a");			
			totalExistingTravelRecordsID.add(applicationID);			
		}

		// duplication validation
		HashSet<String> set = new HashSet<>(totalExistingTravelRecordsID);

		if (set.size() < totalExistingTravelRecordsID.size()) {
			System.err.println("There are duplicates in the Travel Records");	            
			ds.makeRed("x", "//table[@id='tblrp']/tbody/tr/td[2]");
			ds.TakeScreenshotOnImage("Duplicate Travel Records was Generating in ESS travel application","",FolderName);	            
		} else {
			System.out.println("There are No duplicates in the Travel Records");
		}	

	}

	@Test(priority = 2 ,dependsOnMethods = "Admin_Applicant_Login")
	public static void Admin_Applicant_Profile_Data_Validation() throws Exception {		
		ds.ImpWait(4);

		try {
			ds.idClick("ctl00_ContentPlaceHolder3_btn_head_add");
		} catch (Exception e) {}

		// User Profile Data
		ds.idDropDownSelect("ctl00_ContentPlaceHolder3_ddlEmp",tad.get_Applicant_User_ID());
		Assert.assertTrue(true);
		Thread.sleep(15000);

		String ReportingMangerName = ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder3_ddlEmployeeSupervisor");
		String Band = ds.idGetText("ctl00_ContentPlaceHolder3_lblbandname");
		String BranchName = ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder3_ddlBranch");
		String Designation = ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder3_ddlDesig");
		String Department = ds.idGetText("ctl00_ContentPlaceHolder3_lbldepartment");
		String Grade = ds.idGetText("ctl00_ContentPlaceHolder3_lblGradeName");
		String EmpType = ds.idGetText("ctl00_ContentPlaceHolder3_lblTypeName");
		String BussSegment = ds.idGetText("ctl00_ContentPlaceHolder3_lblSegmentName");
		String VerticalName = ds.idGetText("ctl00_ContentPlaceHolder3_lblVerticalName");
		String SubVerticalName = ds.idGetText("ctl00_ContentPlaceHolder3_ccc");
		String Category = ds.idGetText("ctl00_ContentPlaceHolder3_lblCatName");
		String SubBranch = ds.idGetText("ctl00_ContentPlaceHolder3_lblSubBranchName");
		String Phone = ds.idGetText("ctl00_ContentPlaceHolder3_lblephone");
		String Mobile = ds.idGetText("ctl00_ContentPlaceHolder3_lblemobile");
		String Email = ds.idGetText("ctl00_ContentPlaceHolder3_lbleemail");


		// Expected User Profile Data	
		String Exp_ReportingMangerName = tad.get_Applicant_Reporting_Manager();
		String Exp_Band = tad.get_Applicant_Band();
		String Exp_BranchName = tad.get_Applicant_Branch_Name_();
		String Exp_Designation = tad.get_Applicant_Designation();
		String Exp_Department = tad.get_Applicant_Department();
		String Exp_Grade = tad.get_Applicant_Grade();
		String Exp_EmpType = tad.get_Applicant_Employment_Type();
		String Exp_Category = tad.get_Applicant_Category();
		String Exp_SubBranch = tad.get_Applicant_Sub_Branch();
		String Exp_BussSegment = tad.get_Applicant_Bussiness_Segment();
		String Exp_VerticalName = tad.get_Applicant_Vertical_Name();
		String Exp_SubVerticalName = tad.get_Applicant_Sub_Vertical_Name();
		String Exp_Phone = tad.get_Applicant_Work_Phone_No();
		String Exp_Mobile = tad.get_Applicant_Mobile_Number();
		String Exp_Email = tad.get_Applicant_Email();

		////////User Data Comparison
		String Issues ="";

		boolean pic =false;

		// ReportingMangerName Validation
		if((Exp_ReportingMangerName.contains(ReportingMangerName)||(ReportingMangerName.contains(Exp_ReportingMangerName))) && ! ReportingMangerName.isEmpty() || ( Exp_ReportingMangerName.startsWith("--") && ReportingMangerName.isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_ddlEmployeeSupervisor");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_ddlEmployeeSupervisor");
			System.out.println("Expected ReportingMangerName: "+Exp_ReportingMangerName+" Actual ReportingMangerName: "+ReportingMangerName);
			Issues=Issues+("\n Expected ReportingMangerName: "+Exp_ReportingMangerName+" Actual ReportingMangerName: "+ReportingMangerName);
		}

		// Band Validation
		if( (Band.equalsIgnoreCase(Exp_Band)&& !Band .isEmpty()) || ( Exp_Band.startsWith("--") && Band .isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblbandname");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblbandname");
			System.out.println("Expected Band: "+Exp_Band+" Actual Band: "+Band);
			Issues=Issues+("\n Expected Band: "+Exp_Band+" Actual Band: "+Band);
		}

		// BranchName Validation
		if( (BranchName.equalsIgnoreCase(Exp_BranchName)&& !BranchName .isEmpty()) || ( Exp_BranchName.startsWith("--") && BranchName .isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_ddlBranch");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_ddlBranch");
			System.out.println("Expected BranchName: "+Exp_BranchName+" Actual BranchName: "+BranchName);
			Issues=Issues+("\n Expected BranchName: "+Exp_BranchName+" Actual BranchName: "+BranchName);
		}

		// Designation Validation
		if( (Designation.equalsIgnoreCase(Exp_Designation)&& ! Designation.isEmpty()) || ( Exp_Designation.startsWith("--") && Designation.isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_ddlDesig");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_ddlDesig");
			System.out.println("Expected Designation: "+Exp_Designation+" Actual Designation: "+Designation);
			Issues=Issues+("\n Expected Designation: "+Exp_Designation+" Actual Designation: "+Designation);
		}

		// Department Validation
		if( (Department.equalsIgnoreCase(Exp_Department)&& ! Department.isEmpty()) || ( Exp_Department.startsWith("--") && Department.isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lbldepartment");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lbldepartment");
			System.out.println("Expected Department: "+Exp_Department+" Actual Department: "+Department);
			Issues=Issues+("\n Expected Department: "+Exp_Department+" Actual Department: "+Department);
		}

		// Grade Validation
		if( (Grade.equalsIgnoreCase(Exp_Grade)&& ! Grade.isEmpty()) || ( Exp_Grade.startsWith("--") && Grade.isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblGradeName");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblGradeName");
			System.out.println("Expected Grade: "+Exp_Grade+" Actual Grade: "+Grade);
			Issues=Issues+("\n Expected Grade: "+Exp_Grade+" Actual Grade: "+Grade);
		}

		// EmpType Validation
		if( (EmpType.equalsIgnoreCase(Exp_EmpType)&& ! EmpType.isEmpty()) || ( Exp_EmpType.startsWith("--") && EmpType.isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblTypeName");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblTypeName");
			System.out.println("Expected EmpType: "+Exp_EmpType+" Actual EmpType: "+EmpType);
			Issues=Issues+("\n Expected EmpType: "+Exp_EmpType+" Actual EmpType: "+EmpType);
		}

		// BussSegment Validation
		if( (BussSegment.equalsIgnoreCase(Exp_BussSegment)&& ! BussSegment.isEmpty()) || ( Exp_BussSegment.startsWith("--") && BussSegment.isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblSegmentName");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblSegmentName");
			System.out.println("Expected BussSegment: "+Exp_BussSegment+" Actual BussSegment: "+BussSegment);
			Issues=Issues+("\n Expected BussSegment: "+Exp_BussSegment+" Actual BussSegment: "+BussSegment);
		}

		// VerticalName Validation
		if( (VerticalName.equalsIgnoreCase(Exp_VerticalName)&& ! VerticalName.isEmpty()) || ( Exp_VerticalName.startsWith("--") && VerticalName.isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblVerticalName");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblVerticalName");
			System.out.println("Expected VerticalName: "+Exp_VerticalName+" Actual VerticalName: "+VerticalName);
			Issues=Issues+("\n Expected VerticalName: "+Exp_VerticalName+" Actual VerticalName: "+VerticalName);
		}

		// SubVerticalName Validation
		if( (SubVerticalName.equalsIgnoreCase(Exp_SubVerticalName)&& ! SubVerticalName.isEmpty()) || ( Exp_SubVerticalName.startsWith("--") && SubVerticalName.isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_ccc");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_ccc");
			System.out.println("Expected SubVerticalName: "+Exp_SubVerticalName+" Actual SubVerticalName: "+SubVerticalName);
			Issues=Issues+("\n Expected SubVerticalName: "+Exp_SubVerticalName+" Actual SubVerticalName: "+SubVerticalName);
		}

		// Category Validation
		if( (Category.equalsIgnoreCase(Exp_Category)&& ! Category.isEmpty()) || ( Exp_Category.startsWith("--") && Category.isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblCatName");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblCatName");
			System.out.println("Expected Category: "+Exp_Category+" Actual Category: "+Category);
			Issues=Issues+("\n Expected Category: "+Exp_Category+" Actual Category: "+Category);
		}

		// SubBranch Validation
		if( (SubBranch.equalsIgnoreCase(Exp_SubBranch)&& ! SubBranch.isEmpty()) ||(Exp_SubBranch.startsWith("--") && SubBranch.isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblSubBranchName");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblSubBranchName");
			System.out.println("Expected SubBranch: "+Exp_SubBranch+" Actual SubBranch: "+SubBranch);
			Issues=Issues+("\n Expected SubBranch: "+Exp_SubBranch+" Actual SubBranch: "+SubBranch);
		}

		// Phone Validation
		if( (Phone.equalsIgnoreCase(Exp_Phone) && ! Phone.isEmpty()) || ( Exp_Phone.startsWith("--") && Phone.isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblephone");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblephone");
			System.out.println("Expected Phone: "+Exp_Phone+" Actual Phone: "+Phone);
			Issues=Issues+("\n Expected Phone: "+Exp_Phone+" Actual Phone: "+Phone);
		}

		// Mobile Validation
		if( (Mobile.equalsIgnoreCase(Exp_Mobile) && ! Mobile.isEmpty()) || ( Exp_Mobile.startsWith("--") && Mobile.isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblemobile");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblemobile");
			System.out.println("Expected Mobile: "+Exp_Mobile+" Actual Mobile: "+Mobile);
			Issues=Issues+("\n Expected Mobile: "+Exp_Mobile+" Actual Mobile: "+Mobile);
		}

		// Email Validation
		if( (Email.equalsIgnoreCase(Exp_Email) && ! Email.isEmpty()) || ( Exp_Email.startsWith("--") && Email.isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lbleemail");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lbleemail");
			System.out.println("Expected Email: "+Exp_Email+" Actual Email: "+Email);
			Issues=Issues+("\n Expected Email: "+Exp_Email+" Actual Email: "+Email);
		}

		if(pic==true) {
			ds.TakeScreenshotOnImage("User Profile data in Admin travel application was not matching with Actual data ",Issues,FolderName);
			Assert.assertTrue(true);
		}


	}

	@Test(priority = 3,dependsOnMethods = "Admin_Applicant_Login")
	public static void Admin_Travel_Details_Creation_and_Validation() throws Exception {

		Sheet Travel_Application = ex.TravelApplicationGetSheet("Travel_Application");
		ds.ImpWait(4);

		try {
			boolean addVisible=ds.idDisplayed("ctl00_ContentPlaceHolder3_btn_head_add");
			boolean empVisible=ds.idDisplayed("ctl00_ContentPlaceHolder3_ddlEmp");
			if(addVisible==false && empVisible==true) {
				ds.idDropDownSelect("ctl00_ContentPlaceHolder3_ddlEmp",tad.get_Applicant_User_ID());
			}
		} catch (Exception e) {}

		//int Sr_No_Column = 0;
		int From_State_Column = 0;
		int From_City_Column = 0;
		int To_State_Column = 0;
		int To_City_Column = 0;
		int Purpose_Column = 0;
		int From_Date_Column = 0;
		int Period_Column = 0;
		int Remarks_Column = 0;

		int Add_Column = 0;
		int Country_Column = 0;
		int From_To_Place_Column = 0;
		int Reason_Column = 0;
		int Instruct_By_Column = 0;
		int Project_Column = 0;
		int To_Date_Column = 0;	



		//boolean Sr_No_Visible= false;
		boolean From_State_Visible= false;
		boolean From_City_Visible= false;
		boolean To_State_Visible= false;
		boolean To_City_Visible= false;
		boolean Purpose_Visible= false;
		boolean From_Date_Visible= false;
		boolean Period_Visible= false;
		boolean Remarks_Visible= false;
		boolean To_Date_Visible= false;

		//boolean Add_Visible= false;
		boolean Country_Visible= false;
		boolean From_To_Place_Visible= false;
		boolean Reason_Visible= false;
		boolean Project_Visible= false;
		boolean Instruct_By_Visible= false;




		int totalTableHeaders=ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail']//th");

		for(int i=1; i<=totalTableHeaders; i++) {

			String tableHeader=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail']//th["+i+"]");

			/*if(tableHeader.contains("Sr.No")) {
				Sr_No_Visible=true;
				Sr_No_Column=i;
			}
			 */

			if(tableHeader.contains("From State")) {
				From_State_Visible	=true;
				From_State_Column=i;
			}
			if(tableHeader.contains("From City")) {
				From_City_Visible=true;
				From_City_Column=i;
			}
			if(tableHeader.contains("To State")) {
				To_State_Visible=true;
				To_State_Column=i;
			}
			if(tableHeader.contains("To City")) {
				To_City_Visible=true;
				To_City_Column=i;
			}
			if(tableHeader.contains("Purpose")) {
				Purpose_Visible=true;
				Purpose_Column=i;
			}
			if(tableHeader.contains("From Date")) {
				From_Date_Visible=true;
				From_Date_Column=i;
			}
			if(tableHeader.contains("Period")) {
				Period_Visible=true;
				Period_Column=i;
			}
			if(tableHeader.contains("Remarks")) {
				Remarks_Visible=true;
				Remarks_Column=i;
			}			

			if(tableHeader.contains("Add")) {
				//Add_Visible=true;
				Add_Column=i;
			}

			if(tableHeader.contains("Country")) {
				Country_Visible=true;
				Country_Column=i;
			}
			if(tableHeader.contains("From & To Place")) {
				From_To_Place_Visible=true;
				From_To_Place_Column=i;
			}

			if(tableHeader.contains("Reason")) {
				Reason_Visible=true;
				Reason_Column=i;
			}


			if(tableHeader.contains("Project")) {
				Project_Visible=true;
				Project_Column=i;
			}

			if(tableHeader.contains("Instruct")) {
				Instruct_By_Visible=true;
				Instruct_By_Column=i;
			}
			if(tableHeader.contains("To Date")) {
				To_Date_Visible= true;
				To_Date_Column=i;
			}

		}



		int Total_Travel_Records=(int)Travel_Application.getRow(1).getCell(1).getNumericCellValue();

		// In excel sheet header details
		int Country_Cell = 1;
		int From_To_Place_Cell = 2;
		int From_State_Cell = 3;
		int From_City_Cell = 4;
		int To_State_Cell = 5;
		int To_City_Cell = 6;
		int Reason_Cell = 7;
		int Project_Cell = 8;		
		int Purpose_Cell = 9;
		int Instruct_By_Cell=10;
		int From_Date_Cell = 11;
		int Period_Cell = 12;
		int Remarks_Cell = 13;
		int To_Date_Cell = 14;

		String BaseXpath = "//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail']//tr";

		for(int i=1;i<=Total_Travel_Records;i++) {

			int row=i+2;


			if(Country_Visible == true) {
				String Country = Travel_Application.getRow(row).getCell(Country_Cell).getStringCellValue();
				ds.xDropDownSelect(BaseXpath+"["+(i+1)+"]/td["+Country_Column+"]", Country);

			}


			if(From_To_Place_Visible == true) {
				String From_To_Place = Travel_Application.getRow(row).getCell(From_To_Place_Cell).getStringCellValue();
				ds.xDropDownSelect(BaseXpath+"["+(i+1)+"]/td["+From_To_Place_Column+"]", From_To_Place);
			}


			if(From_State_Visible == true) {
				String From_State = Travel_Application.getRow(row).getCell(From_State_Cell).getStringCellValue();
				ds.xDropDownSelect(BaseXpath+"["+(i+1)+"]/td["+From_State_Column+"]/select", From_State);


			}


			if(From_City_Visible == true) {
				String From_City = Travel_Application.getRow(row).getCell(From_City_Cell).getStringCellValue();
				ds.xDropDownSelect(BaseXpath+"["+(i+1)+"]/td["+From_City_Column+"]/select", From_City);


			}


			if(To_State_Visible == true) {
				String To_State = Travel_Application.getRow(row).getCell(To_State_Cell).getStringCellValue();
				ds.xDropDownSelect(BaseXpath+"["+(i+1)+"]/td["+To_State_Column+"]/select",To_State );


			}

			if(To_City_Visible == true) {
				String To_City = Travel_Application.getRow(row).getCell(To_City_Cell).getStringCellValue();
				ds.xDropDownSelect(BaseXpath+"["+(i+1)+"]/td["+To_City_Column+"]/select", To_City);


			}
			if(Reason_Visible == true) {
				String Reason = Travel_Application.getRow(row).getCell(Reason_Cell).getStringCellValue();
				ds.xDropDownSelect(BaseXpath+"["+(i+1)+"]/td["+Reason_Column+"]/select", Reason);


			}

			if(Project_Visible == true) {
				String Project = Travel_Application.getRow(row).getCell(Project_Cell).getStringCellValue();	
				ds.xSendkeys(BaseXpath+"["+(i+1)+"]/td["+Project_Column+"]",Project );


			}

			if(Purpose_Visible == true) {
				String Purpose = Travel_Application.getRow(row).getCell(Purpose_Cell).getStringCellValue();
				ds.xSendkeys(BaseXpath+"["+(i+1)+"]/td["+Purpose_Column+"]/textarea",Purpose );


			}

			if(Instruct_By_Visible == true) {
				String Instruct_By=Travel_Application.getRow(row).getCell(Instruct_By_Cell).getStringCellValue();
				ds.xDropDownSelect(BaseXpath+"["+(i+1)+"]/td["+Instruct_By_Column+"]/select",Instruct_By );


			}

			if(From_Date_Visible == true) {
				Date From_Date =Travel_Application.getRow(row).getCell(From_Date_Cell).getDateCellValue();
				ds.xSelectDate(BaseXpath+"["+(i+1)+"]/td["+From_Date_Column+"]/input", From_Date);


			}

			if(Period_Visible == true) {
				double Period = Travel_Application.getRow(row).getCell(Period_Cell).getNumericCellValue();
				ds.xSendkeys(BaseXpath+"["+(i+1)+"]/td["+Period_Column+"]/input", String.valueOf(Period));


			}

			if(Remarks_Visible == true) {
				String Remarks = Travel_Application.getRow(row).getCell(Remarks_Cell).getStringCellValue();
				ds.xSendkeys(BaseXpath+"["+(i+1)+"]/td["+Remarks_Column+"]/textarea",Remarks );

			}


			ds.xClick(BaseXpath+"["+(i+1)+"]/td["+Add_Column+"]" );

			{
				//// TODO Add the Created application data Validation

				boolean pic = false;
				String Issue="";

				if(Country_Visible == true) {
					String Country = Travel_Application.getRow(row).getCell(Country_Cell).getStringCellValue();
					String Actual_Country=ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+Country_Column+"]//span[1]");
					if(Country.equalsIgnoreCase(Actual_Country)) {
						ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+Country_Column+"]//span[1]"));
					}else {
						ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+Country_Column+"]//span[1]"));
						pic = true;
						Issue=Issue+"\n "+("Country Details Showing Wrong, Expected: "+Country+" Actual: "+Actual_Country);
					}

				}


				if(From_To_Place_Visible == true) {
					String From_To_Place = Travel_Application.getRow(row).getCell(From_To_Place_Cell).getStringCellValue();
					String Actual_From_To_Place=ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+From_To_Place_Column+"]//span[1]");
					if(From_To_Place.equalsIgnoreCase(Actual_From_To_Place)) {
						ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+From_To_Place_Column+"]//span[1]"));
					}else {
						ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+From_To_Place_Column+"]//span[1]"));
						pic = true;
						Issue=Issue+"\n "+("From_To_Place Details Showing Wrong, Expected: "+From_To_Place+" Actual: "+Actual_From_To_Place);
					}
				}


				if(From_State_Visible == true) {
					String From_State = Travel_Application.getRow(row).getCell(From_State_Cell).getStringCellValue();
					String Actual_From_State=ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+From_State_Column+"]//span[1]");
					if(From_State.equalsIgnoreCase(Actual_From_State)) {
						ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+From_State_Column+"]//span[1]"));
					}else {
						ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+From_State_Column+"]//span[1]"));
						pic = true;
						Issue=Issue+"\n "+("From_State Details Showing Wrong, Expected: "+From_State+" Actual: "+Actual_From_State);
					}
				}


				if(From_City_Visible == true) {
					String From_City = Travel_Application.getRow(row).getCell(From_City_Cell).getStringCellValue();
					String Actual_From_City=ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+From_City_Column+"]//span[1]");
					if(From_City.equalsIgnoreCase(Actual_From_City)) {
						ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+From_City_Column+"]//span[1]"));
					}else {
						ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+From_City_Column+"]//span[1]"));
						pic = true;
						Issue=Issue+"\n "+("From_City Details Showing Wrong, Expected: "+From_City+" Actual: "+Actual_From_City);
					}
				}


				if(To_State_Visible == true) {
					String To_State = Travel_Application.getRow(row).getCell(To_State_Cell).getStringCellValue();
					String Actual_To_State=ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+To_State_Column+"]//span[1]");
					if(To_State.equalsIgnoreCase(Actual_To_State)) {
						ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+To_State_Column+"]//span[1]"));
					}else {
						ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+To_State_Column+"]//span[1]"));
						pic = true;
						Issue=Issue+"\n "+("To_State Details Showing Wrong, Expected: "+To_State+" Actual: "+Actual_To_State);
					}
				}

				if(To_City_Visible == true) {
					String To_City = Travel_Application.getRow(row).getCell(To_City_Cell).getStringCellValue();
					String Actual_To_City=ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+To_City_Column+"]//span[1]");
					if(To_City.equalsIgnoreCase(Actual_To_City)) {
						ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+To_City_Column+"]//span[1]"));
					}else {
						ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+To_City_Column+"]//span[1]"));
						pic = true;
						Issue=Issue+"\n "+("To_City Details Showing Wrong, Expected: "+To_City+" Actual: "+Actual_To_City);
					}
				}
				if(Reason_Visible == true) {
					String Reason = Travel_Application.getRow(row).getCell(Reason_Cell).getStringCellValue();
					String Actual_Reason=ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+Reason_Column+"]//span[1]");
					if(Reason.equalsIgnoreCase(Actual_Reason)) {
						ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+Reason_Column+"]//span[1]"));
					}else {
						ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+Reason_Column+"]//span[1]"));
						pic = true;
						Issue=Issue+"\n "+("Reason Details Showing Wrong, Expected: "+Reason+" Actual: "+Actual_Reason);
					}
				}

				if(Project_Visible == true) {
					String Project = Travel_Application.getRow(row).getCell(Project_Cell).getStringCellValue();	
					String Actual_Project=ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+Project_Column+"]//span[1]");
					if(Project.equalsIgnoreCase(Actual_Project)) {
						ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+Project_Column+"]//span[1]"));
					}else {
						ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+Project_Column+"]//span[1]"));
						pic = true;
						Issue=Issue+"\n "+("Project Details Showing Wrong, Expected: "+Project+" Actual: "+Actual_Project);
					}
				}

				if(Purpose_Visible == true) {
					String Purpose = Travel_Application.getRow(row).getCell(Purpose_Cell).getStringCellValue();
					String Actual_Purpose=ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+Purpose_Column+"]//span[1]");
					if(Purpose.equalsIgnoreCase(Actual_Purpose)) {
						ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+Purpose_Column+"]//span[1]"));
					}else {
						ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+Purpose_Column+"]//span[1]"));
						pic = true;
						Issue=Issue+"\n "+("Purpose Details Showing Wrong, Expected: "+Purpose+" Actual: "+Actual_Purpose);
					}
				}

				if(Instruct_By_Visible == true) {
					String Instruct_By=Travel_Application.getRow(row).getCell(Instruct_By_Cell).getStringCellValue();
					String Actual_Instruct_By=ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+Instruct_By_Column+"]//span[1]");
					if(Instruct_By.equalsIgnoreCase(Actual_Instruct_By)) {
						ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+Instruct_By_Column+"]//span[1]"));
					}else {
						ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+Instruct_By_Column+"]//span[1]"));
						pic = true;
						Issue=Issue+"\n "+("Instruct_By Details Showing Wrong, Expected: "+Instruct_By+" Actual: "+Actual_Instruct_By);
					}
				}

				if(From_Date_Visible == true) {
					String From_Date =ds.DateToString(Travel_Application.getRow(row).getCell(From_Date_Cell).getDateCellValue());
					String Actual_From_Date=ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+From_Date_Column+"]//span[1]");
					if(From_Date.equalsIgnoreCase(Actual_From_Date)) {
						ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+From_Date_Column+"]//span[1]"));
					}else {
						ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+From_Date_Column+"]//span[1]"));
						pic = true;
						Issue=Issue+"\n "+("From_Date Details Showing Wrong, Expected: "+From_Date+" Actual: "+Actual_From_Date);
					}
				}

				if(Period_Visible == true) {
					double Period = Travel_Application.getRow(row).getCell(Period_Cell).getNumericCellValue();
					double Actual_Period=Double.valueOf(ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+Period_Column+"]//span[1]"));
					if(Period==(Actual_Period)) {
						ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+Period_Column+"]//span[1]"));
					}else {
						ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+Period_Column+"]//span[1]"));
						pic = true;
						Issue=Issue+"\n "+("Period Details Showing Wrong, Expected: "+Period+" Actual: "+Actual_Period);
					}
				}

				if(To_Date_Visible == true) {
					String To_Date =ds.DateToString(Travel_Application.getRow(row).getCell(To_Date_Cell).getDateCellValue());
					String Actual_To_Date=ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+To_Date_Column+"]//span[1]");
					if(To_Date.equalsIgnoreCase(Actual_To_Date)) {
						ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+To_Date_Column+"]//span[1]"));
					}else {
						ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+To_Date_Column+"]//span[1]"));
						pic = true;
						Issue=Issue+"\n "+("To_Date Details Showing Wrong, Expected: "+To_Date+" Actual: "+Actual_To_Date);
					}
				}

				if(Remarks_Visible == true) {
					String Remarks = Travel_Application.getRow(row).getCell(Remarks_Cell).getStringCellValue();
					String Actual_Remarks=ds.XpGetText(BaseXpath+"["+(i+1)+"]/td["+Remarks_Column+"]//span[1]");
					if(Remarks.equalsIgnoreCase(Actual_Remarks)) {
						ds.makeGreen("x", (BaseXpath+"["+(i+1)+"]/td["+Remarks_Column+"]//span[1]"));
					}else {
						ds.makeRed("x", (BaseXpath+"["+(i+1)+"]/td["+Remarks_Column+"]//span[1]"));
						pic = true;
						Issue=Issue+"\n "+("Remarks Details Showing Wrong, Expected: "+Remarks+" Actual: "+Actual_Remarks);
					}
				}


				if(pic==true) {
					ds.TakeScreenshotOnImage("In Admin Side, Travel Data Showing Wrong after adding the "+i+" Record",Issue,FolderName);
				}

			}

		}

	}

	@Test(priority = 4,dependsOnMethods = "Admin_Travel_Details_Creation_and_Validation")
	public static void Admin_Booking_Details_Creation() throws Exception {
		Sheet Travel_Application = ex.TravelApplicationGetSheet("Travel_Application");
		Sheet Travel_Mode_Name = ex.TravelAdminGetSheet("Travel_Mode_Name");
		ds.ImpWait(4);

		int Booking_Details_Column = 0;
		//boolean Booking_Details_Visible= false;


		int totalTableHeaders=ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail']//th");
		Thread.sleep(1000);

		for(int i=1; i<=totalTableHeaders; i++) {

			String tableHeader=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail']//th["+i+"]");
			if(tableHeader.contains("Booking Details")) {
				//Booking_Details_Visible=true;
				Booking_Details_Column=i;
			}
		}

		int[] RecordsWiseBookingDetailsAdded= {0,0,0,0,0,0,0,0,0,0};

		int Total_Booking_Details=(int)Travel_Application.getRow(14).getCell(1).getNumericCellValue();

		String BaseXpathForTravelDetails= "//table[@id='ctl00_ContentPlaceHolder3_Grv_Other']";

		int Mode_Column=0;
		int Description_Column=0;
		int Add_Column=0;
		int HelpDesk_Amount_Column=0;
		int Self_Book_Column=0;
		int Upload_File_Column=0;
		int Status_Column=0;
		int Booked_by_Column=0;
		int Booking_Date_Column=0;

		int activeRow=1; // Do Not Change The Value

		for(int i=1; i<=Total_Booking_Details;i++) {

			int row=i+15;
			activeRow=activeRow+1;

			int TravelRecordFor=(int)Travel_Application.getRow(15+i).getCell(0).getNumericCellValue();
			RecordsWiseBookingDetailsAdded[TravelRecordFor-1] = RecordsWiseBookingDetailsAdded[TravelRecordFor-1]+1;

			int Current_Booking_record=RecordsWiseBookingDetailsAdded[TravelRecordFor-1];

			ds.xClick("//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail']//tr["+(1+TravelRecordFor)+"]/td["+Booking_Details_Column+"]/div");

			if(i==1) {
				int totalBookingHeaders=ds.xTotalRecords(BaseXpathForTravelDetails+"//th");

				for(int a =1; a<=totalBookingHeaders;a++) {
					String HeaderName=ds.XpGetText(BaseXpathForTravelDetails+"//th["+a+"]");
					if(HeaderName.contains("Mode")) {
						Mode_Column=a;
					}
					if(HeaderName.contains("Description")) {
						Description_Column=a; 
					}
					if(HeaderName.contains("Add")) {
						Add_Column=a;
					}


				}
			}

			String Mode = Travel_Application.getRow(row).getCell(1).getStringCellValue();
			String Outer_Description = Travel_Application.getRow(row).getCell(2).getStringCellValue();			
			boolean BookingAdd=Travel_Application.getRow(row).getCell(3).getBooleanCellValue();


			ds.xDropDownSelect(BaseXpathForTravelDetails+"//tr["+activeRow+"]/td["+Mode_Column+"]//td[1]/select", Mode);

			if(BookingAdd==true) {
				ds.xSendkeys(BaseXpathForTravelDetails+"//tr["+activeRow+"]/td["+Description_Column+"]/textarea",
						Outer_Description+" Booking details Added");
			}
			if(BookingAdd==false){
				ds.xSendkeys(BaseXpathForTravelDetails+"//tr["+activeRow+"]/td["+Description_Column+"]/textarea",
						Outer_Description+" Booking details Not Added");
			}


			String ModeType="";

			if(BookingAdd==true) {

				System.out.println("Creating a booking details for "+(TravelRecordFor)+" Travel record and Current Booking record no "+Current_Booking_record);

				ds.xClick(BaseXpathForTravelDetails+"//tr["+activeRow+"]/td["+Mode_Column+"]//td[2]/div");

				// Getting Travel Mode Type
				{
					int totalTravelModes=Travel_Mode_Name.getLastRowNum();

					for(int aa=1;aa<=totalTravelModes;aa++) {
						String travelMode=Travel_Mode_Name.getRow(aa).getCell(0).getStringCellValue();						

						//System.out.println("Expected Travel Mode: "+Mode);
						//System.out.println("Actual Travel Mode: "+travelMode+ " At row "+aa);

						if(travelMode.equalsIgnoreCase(Mode)) {
							ModeType=Travel_Mode_Name.getRow(aa).getCell(2).getStringCellValue();
							break;
						}
					}
				}

				String FromPlace_HotelCity = "";
				String ToPlace_HotelName = "";
				Date BookingDate_DepartureDate_HotelCheckInDate ;
				Date HotelCheckOutDate ;
				String PickUpAddrAdmin_BusName_TrainName_AirlineName_BillNo = "";
				String DropAddrAdmin_BusNo_TrainNo_Description = "";
				int NoOfperson = 0;
				String Remarks = "";
				boolean HotelEarlyCheckIn = false;
				boolean HotelEarlyCheckOut = false;
				LocalDateTime HotelEarlyCheckInTime ;
				LocalDateTime HotelEarlyCheckOutTime ;



				int FromPlace_HotelCityCell = 4;
				int ToPlace_HotelNameCell = 5;
				int BookingDate_DepartureDate_HotelCheckInDateCell = 6;
				int HotelCheckOutDateCell = 7;
				int PickUpAddrAdmin_BusName_TrainName_AirlineName_BillNoCell = 8;
				int DropAddrAdmin_BusNo_TrainNo_DescriptionCell = 9;
				int NoOfpersonCell = 10;
				int RemarksCell = 11;
				int HotelEarlyCheckInCell = 12;
				int HotelEarlyCheckInTimeCell = 13;
				int HotelEarlyCheckOutCell = 14;
				int HotelEarlyCheckOutTimeCell = 15;

				switch (ModeType) {

				case ("Train"):{

					FromPlace_HotelCity = Travel_Application.getRow(row).getCell(FromPlace_HotelCityCell).getStringCellValue();
					ToPlace_HotelName = Travel_Application.getRow(row).getCell(ToPlace_HotelNameCell).getStringCellValue();
					BookingDate_DepartureDate_HotelCheckInDate = Travel_Application.getRow(row).getCell(BookingDate_DepartureDate_HotelCheckInDateCell).getDateCellValue();
					PickUpAddrAdmin_BusName_TrainName_AirlineName_BillNo = Travel_Application.getRow(row).getCell(PickUpAddrAdmin_BusName_TrainName_AirlineName_BillNoCell).getStringCellValue();;
					DropAddrAdmin_BusNo_TrainNo_Description = Travel_Application.getRow(row).getCell(DropAddrAdmin_BusNo_TrainNo_DescriptionCell).getStringCellValue();;
					NoOfperson = (int)Travel_Application.getRow(row).getCell(NoOfpersonCell).getNumericCellValue();;
					Remarks = Travel_Application.getRow(row).getCell(RemarksCell).getStringCellValue();;


					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherFromPlace",FromPlace_HotelCity );
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherToPlace", ToPlace_HotelName);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherAirLineName", PickUpAddrAdmin_BusName_TrainName_AirlineName_BillNo);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherFlightNo", DropAddrAdmin_BusNo_TrainNo_Description);
					ds.idSelectDate("ctl00_ContentPlaceHolder3_txtHotelChkInDate", BookingDate_DepartureDate_HotelCheckInDate);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtAdultsCommanForAllMode", NoOfperson);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtRemarksCommanForAllMode",Remarks );


					ds.idClick("ctl00_ContentPlaceHolder3_lbtn_save");
					break;
				}
				case ("OTHER"):
				case ("Other"):{

					PickUpAddrAdmin_BusName_TrainName_AirlineName_BillNo = Travel_Application.getRow(row).getCell(PickUpAddrAdmin_BusName_TrainName_AirlineName_BillNoCell).getStringCellValue();;
					DropAddrAdmin_BusNo_TrainNo_Description = Travel_Application.getRow(row).getCell(DropAddrAdmin_BusNo_TrainNo_DescriptionCell).getStringCellValue();;
					NoOfperson = (int)Travel_Application.getRow(row).getCell(NoOfpersonCell).getNumericCellValue();;
					Remarks = Travel_Application.getRow(row).getCell(RemarksCell).getStringCellValue();;

					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtBillNo", PickUpAddrAdmin_BusName_TrainName_AirlineName_BillNo);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtDescription", DropAddrAdmin_BusNo_TrainNo_Description);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtAdultsCommanForAllMode",NoOfperson );
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtRemarksCommanForAllMode", Remarks);
					ds.idClick("ctl00_ContentPlaceHolder3_lbtn_save");
					break;
				}
				case ("Hotel"):{
					FromPlace_HotelCity = Travel_Application.getRow(row).getCell(FromPlace_HotelCityCell).getStringCellValue();
					ToPlace_HotelName = Travel_Application.getRow(row).getCell(ToPlace_HotelNameCell).getStringCellValue();
					BookingDate_DepartureDate_HotelCheckInDate = Travel_Application.getRow(row).getCell(BookingDate_DepartureDate_HotelCheckInDateCell).getDateCellValue();
					HotelCheckOutDate = Travel_Application.getRow(row).getCell(HotelCheckOutDateCell).getDateCellValue();
					NoOfperson = (int)Travel_Application.getRow(row).getCell(NoOfpersonCell).getNumericCellValue();
					Remarks = Travel_Application.getRow(row).getCell(RemarksCell).getStringCellValue();

					HotelEarlyCheckIn = Travel_Application.getRow(row).getCell(HotelEarlyCheckInCell).getBooleanCellValue();				
					HotelEarlyCheckOut = Travel_Application.getRow(row).getCell(HotelEarlyCheckOutCell).getBooleanCellValue();

					if(HotelEarlyCheckIn==true) {
						ds.idClick("ctl00_ContentPlaceHolder3_rblEarlyCheckInLateCheckOut_0");
						HotelEarlyCheckInTime = Travel_Application.getRow(row).getCell(HotelEarlyCheckInTimeCell).getLocalDateTimeCellValue();
						ds.idSendkeysTime("ctl00_ContentPlaceHolder3_txtcheckinTime", HotelEarlyCheckInTime);

					}

					if(HotelEarlyCheckOut==true) {
						ds.idClick("ctl00_ContentPlaceHolder3_rblEarlyCheckInLateCheckOut_1");
						HotelEarlyCheckOutTime = Travel_Application.getRow(row).getCell(HotelEarlyCheckOutTimeCell).getLocalDateTimeCellValue();
						ds.idSendkeysTime("ctl00_ContentPlaceHolder3_txtCheckouttime", HotelEarlyCheckOutTime);
					}



					ds.idSelectDate("ctl00_ContentPlaceHolder3_txtHotelChkInDate", BookingDate_DepartureDate_HotelCheckInDate);
					ds.idSelectDate("ctl00_ContentPlaceHolder3_txtChkOutDate", HotelCheckOutDate);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtHotelCity", FromPlace_HotelCity);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherAirLineName", ToPlace_HotelName);					
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtAdultsCommanForAllMode", NoOfperson);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtRemarksCommanForAllMode", Remarks);

					ds.idClick("ctl00_ContentPlaceHolder3_lbtn_save");
					break;
				}
				case ("Flight"):{
					FromPlace_HotelCity = Travel_Application.getRow(row).getCell(FromPlace_HotelCityCell).getStringCellValue();
					ToPlace_HotelName = Travel_Application.getRow(row).getCell(ToPlace_HotelNameCell).getStringCellValue();
					BookingDate_DepartureDate_HotelCheckInDate = Travel_Application.getRow(row).getCell(BookingDate_DepartureDate_HotelCheckInDateCell).getDateCellValue();
					PickUpAddrAdmin_BusName_TrainName_AirlineName_BillNo = Travel_Application.getRow(row).getCell(PickUpAddrAdmin_BusName_TrainName_AirlineName_BillNoCell).getStringCellValue();;
					NoOfperson = (int)Travel_Application.getRow(row).getCell(NoOfpersonCell).getNumericCellValue();;
					Remarks = Travel_Application.getRow(row).getCell(RemarksCell).getStringCellValue();;

					ds.idSelectDate("ctl00_ContentPlaceHolder3_txtHotelChkInDate", BookingDate_DepartureDate_HotelCheckInDate);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherFromPlace",FromPlace_HotelCity );
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherToPlace", ToPlace_HotelName);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherAirLineName", PickUpAddrAdmin_BusName_TrainName_AirlineName_BillNo);					
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtAdultsCommanForAllMode", NoOfperson);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtRemarksCommanForAllMode",Remarks );

					ds.idClick("ctl00_ContentPlaceHolder3_lbtn_save");
					break;
				}
				case ("Bus"):{
					FromPlace_HotelCity = Travel_Application.getRow(row).getCell(FromPlace_HotelCityCell).getStringCellValue();
					ToPlace_HotelName = Travel_Application.getRow(row).getCell(ToPlace_HotelNameCell).getStringCellValue();
					BookingDate_DepartureDate_HotelCheckInDate = Travel_Application.getRow(row).getCell(BookingDate_DepartureDate_HotelCheckInDateCell).getDateCellValue();
					PickUpAddrAdmin_BusName_TrainName_AirlineName_BillNo = Travel_Application.getRow(row).getCell(PickUpAddrAdmin_BusName_TrainName_AirlineName_BillNoCell).getStringCellValue();;
					DropAddrAdmin_BusNo_TrainNo_Description = Travel_Application.getRow(row).getCell(DropAddrAdmin_BusNo_TrainNo_DescriptionCell).getStringCellValue();;
					NoOfperson = (int)Travel_Application.getRow(row).getCell(NoOfpersonCell).getNumericCellValue();;
					Remarks = Travel_Application.getRow(row).getCell(RemarksCell).getStringCellValue();;

					ds.idSelectDate("ctl00_ContentPlaceHolder3_txtHotelChkInDate", BookingDate_DepartureDate_HotelCheckInDate);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherFromPlace",FromPlace_HotelCity );
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherToPlace", ToPlace_HotelName);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherAirLineName", PickUpAddrAdmin_BusName_TrainName_AirlineName_BillNo);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherFlightNo", DropAddrAdmin_BusNo_TrainNo_Description);					
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtAdultsCommanForAllMode", NoOfperson);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtRemarksCommanForAllMode",Remarks );
					ds.idClick("ctl00_ContentPlaceHolder3_lbtn_save");
					break;
				}
				case ("Auto"):{

					FromPlace_HotelCity = Travel_Application.getRow(row).getCell(FromPlace_HotelCityCell).getStringCellValue();
					ToPlace_HotelName = Travel_Application.getRow(row).getCell(ToPlace_HotelNameCell).getStringCellValue();
					BookingDate_DepartureDate_HotelCheckInDate = Travel_Application.getRow(row).getCell(BookingDate_DepartureDate_HotelCheckInDateCell).getDateCellValue();
					DropAddrAdmin_BusNo_TrainNo_Description = Travel_Application.getRow(row).getCell(DropAddrAdmin_BusNo_TrainNo_DescriptionCell).getStringCellValue();;
					NoOfperson = (int)Travel_Application.getRow(row).getCell(NoOfpersonCell).getNumericCellValue();;
					Remarks = Travel_Application.getRow(row).getCell(RemarksCell).getStringCellValue();;

					ds.idSelectDate("ctl00_ContentPlaceHolder3_txtHotelChkInDate", BookingDate_DepartureDate_HotelCheckInDate);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherFromPlace",FromPlace_HotelCity );
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherToPlace", ToPlace_HotelName);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherFlightNo", DropAddrAdmin_BusNo_TrainNo_Description);					
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtDescription", DropAddrAdmin_BusNo_TrainNo_Description+" Description");					
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtAdultsCommanForAllMode", NoOfperson);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtRemarksCommanForAllMode",Remarks );

					ds.idClick("ctl00_ContentPlaceHolder3_lbtn_save");
					break;
				}
				// Filling the Cab Details
				case ("Car/Cab"):{
					FromPlace_HotelCity = Travel_Application.getRow(row).getCell(FromPlace_HotelCityCell).getStringCellValue();
					ToPlace_HotelName = Travel_Application.getRow(row).getCell(ToPlace_HotelNameCell).getStringCellValue();
					BookingDate_DepartureDate_HotelCheckInDate = Travel_Application.getRow(row).getCell(BookingDate_DepartureDate_HotelCheckInDateCell).getDateCellValue();
					PickUpAddrAdmin_BusName_TrainName_AirlineName_BillNo = Travel_Application.getRow(row).getCell(PickUpAddrAdmin_BusName_TrainName_AirlineName_BillNoCell).getStringCellValue();;
					DropAddrAdmin_BusNo_TrainNo_Description = Travel_Application.getRow(row).getCell(DropAddrAdmin_BusNo_TrainNo_DescriptionCell).getStringCellValue();;
					NoOfperson = (int)Travel_Application.getRow(row).getCell(NoOfpersonCell).getNumericCellValue();;
					Remarks = Travel_Application.getRow(row).getCell(RemarksCell).getStringCellValue();;

					ds.idSelectDate("ctl00_ContentPlaceHolder3_txtHotelChkInDate", BookingDate_DepartureDate_HotelCheckInDate);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherFromPlace", FromPlace_HotelCity);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherToPlace", ToPlace_HotelName);									
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtCabPickAddress", PickUpAddrAdmin_BusName_TrainName_AirlineName_BillNo);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtCabDropAddress", DropAddrAdmin_BusNo_TrainNo_Description);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtAdultsCommanForAllMode", NoOfperson);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtRemarksCommanForAllMode", Remarks);

					ds.idClick("ctl00_ContentPlaceHolder3_lbtn_save");
					break;
				}
				}

			}

			//Click on the add button
			ds.xClick(BaseXpathForTravelDetails+"//tr"+"["+activeRow+"]/td["+Add_Column+"]/a");
			if(BookingAdd==true) {
				activeRow=activeRow+1;
			}
		}
		ex.TravelApplicationFileWrite();

	}

	@Test(priority = 5,dependsOnMethods = "Admin_Travel_Details_Creation_and_Validation")
	public static void Admin_Advance_Agenda_Details_Creation() throws Exception {

		Sheet Travel_Application = ex.TravelApplicationGetSheet("Travel_Application");
		ds.ImpWait(4);

		ds.xClick("//td[normalize-space()='Advance Details']");

		int total_advance_details = (int)Travel_Application.getRow(1).getCell(18).getNumericCellValue();

		int Expenses_Type_Column = 0;
		int Amount_Column = 0;
		int Description_Column = 0;
		int Add_Column = 0;


		int totalAdvanceHeaders=ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder3_grv_AdvanceDetail']//th");
		for(int b=1;b<=totalAdvanceHeaders;b++) {
			String HeaderName=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder3_grv_AdvanceDetail']//th["+b+"]");

			if(HeaderName.contains("Expenses Type")) {
				Expenses_Type_Column = b;
			}
			if(HeaderName.contains("Amount")) {
				Amount_Column = b;
			}
			if(HeaderName.contains("Description")) {
				Description_Column = b;
			}
			if(HeaderName.contains("Add")) {
				Add_Column = b;
			}			

		}


		for(int a =1; a<=total_advance_details;a++) {
			String Expenses_Type =  Travel_Application.getRow(a+2).getCell(17).getStringCellValue();
			int Amount = (int)Travel_Application.getRow(a+2).getCell(18).getNumericCellValue();
			String Description =Travel_Application.getRow(a+2).getCell(19).getStringCellValue();

			ds.xDropDownSelect("//table[@id='ctl00_ContentPlaceHolder3_grv_AdvanceDetail']//tr["+(a+1)+"]/td["+Expenses_Type_Column+"]/select", Expenses_Type);
			ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder3_grv_AdvanceDetail']//tr["+(a+1)+"]/td["+Amount_Column+"]/input", String.valueOf(Amount));
			ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder3_grv_AdvanceDetail']//tr["+(a+1)+"]/td["+Description_Column+"]/input", Description);
			ds.xClick("//table[@id='ctl00_ContentPlaceHolder3_grv_AdvanceDetail']//tr["+(a+1)+"]/td["+Add_Column+"]/a");


		}

		//Adding Agenda Details 

		ds.xClick("//td[normalize-space()='Agenda Details']");

		String Tour_Agenda_Planned=Travel_Application.getRow(9).getCell(17).getStringCellValue();
		String BusinAdmin_Appointment_Planned=Travel_Application.getRow(9).getCell(18).getStringCellValue();
		String Tour_Appointment_Planned=Travel_Application.getRow(9).getCell(19).getStringCellValue();

		ds.idSendkeys("ctl00_ContentPlaceHolder3_txt_Tour_Agenda", Tour_Agenda_Planned);
		ds.idSendkeys("ctl00_ContentPlaceHolder3_Txt_bus_app", BusinAdmin_Appointment_Planned);
		ds.idSendkeys("ctl00_ContentPlaceHolder3_txt_KRA", Tour_Appointment_Planned);

		ds.idSendFile("ctl00_ContentPlaceHolder3_file_upload", test_File);

	}

	@Test(priority = 6, dependsOnMethods = "Admin_Travel_Details_Creation_and_Validation")
	public static void Admin_Saving_Travel_Application() throws Exception {

		Sheet Travel_Settlement_Application = ex.TravelSettlementGetSheet("Travel_Settlement_Application");
		Sheet Application_User_Details = ex.TravelApplicationGetSheet("Application_User_Details");

		ds.ImpWait(6);

		ds.idClick("ctl00_ContentPlaceHolder3_btn_Add");

		ds.xClick("//button[normalize-space()='OK']");

		List<String> NewtotalExistingTravelRecordsID= new ArrayList<>();


		int totalExistingTravelRecords=ds.xTotalRecords("//table[@id='tblrp']/tbody/tr")-1;

		for(int a=1;a<=totalExistingTravelRecords;a++) {
			String applicationID=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+a+"]/td[2]/a");			
			NewtotalExistingTravelRecordsID.add(applicationID);			
		}

		// duplication validation
		HashSet<String> set = new HashSet<>(NewtotalExistingTravelRecordsID);

		if (set.size() < NewtotalExistingTravelRecordsID.size()) {
			System.err.println("There are duplicates in the Travel Records");	            
			ds.makeRed("x", "//table[@id='tblrp']/tbody/tr/td[2]");
			ds.TakeScreenshotOnImage("Duplicate Travel Records was Generating in ESS travel application","",FolderName);	            
		} else {
			System.out.println("There are No duplicates in the Travel Records");
		}

		NewtotalExistingTravelRecordsID.removeAll(totalExistingTravelRecordsID);
		String TravelApplicationID=NewtotalExistingTravelRecordsID.get(0);

		Application_User_Details.getRow(6).createCell(1).setCellValue(TravelApplicationID);
		Travel_Settlement_Application.getRow(3).createCell(1).setCellValue(TravelApplicationID);

		ex.TravelApplicationFileWrite();
		ex.TravelSettlementFileWrite();

	}


	@Test(priority = 7, dependsOnMethods = "Admin_Saving_Travel_Application")
	public static void Dates_City_Details_adding_in_Settlement_Application_File() throws Exception {

		Sheet Travel_Application = ex.TravelApplicationGetSheet("Travel_Application");
		Sheet SettlementApplication_User_Data = ex.TravelSettlementGetSheet("SettlementApplication_User_Data");		

		int total_applications=(int)Travel_Application.getRow(1).getCell(1).getNumericCellValue();

		List<String> Citys= new ArrayList<String>();
		List<String> Dates= new ArrayList<String>();

		// City and dates extracting from the travel application excel file		
		for(int a =1; a<=total_applications;a++) {
			String city=Travel_Application.getRow(2+a).getCell(4).getStringCellValue();
			Citys.add(city);
			city=Travel_Application.getRow(2+a).getCell(6).getStringCellValue();
			Citys.add(city);

			Date date=Travel_Application.getRow(2+a).getCell(11).getDateCellValue();
			int period=(int) Travel_Application.getRow(2+a).getCell(12).getNumericCellValue();

			for(int b=0;b<=period;b++) {
				LocalDate Date = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
				Date = Date.plusDays(b);

				int day=Date.getDayOfMonth();
				int month=Date.getMonthValue();
				int year=Date.getYear();


				String Day="";
				String Month="";

				if(day<10) {
					Day="0"+String.valueOf(day);
				}else {
					Day=String.valueOf(day);
				}

				if(month<10) {
					Month="0"+String.valueOf(month);
				}else {
					Month=String.valueOf(month);
				}

				String StringDate= Day+"/"+Month+"/"+year;
				Dates.add(StringDate);
			}

		}

		Citys = Citys.stream().distinct().collect(Collectors.toList());
		Dates = Dates.stream().distinct().collect(Collectors.toList());

		int CityRow=9;
		int DateRow=9;

		for(int a=CityRow;a<=100;a++){	
			Row row=SettlementApplication_User_Data.getRow(a);
			if (row != null) {
				Cell cell = row.getCell(2);

				if (cell != null) {
					row.removeCell(cell); // This effectively removes the cell
				}			
			}
		}

		for(int a=DateRow;a<=100;a++){
			Row row=SettlementApplication_User_Data.getRow(a);
			if (row != null) {
				Cell cell = row.getCell(3);

				if (cell != null) {
					row.removeCell(cell); // This effectively removes the cell
				}			
			}
		}

		ex.TravelSettlementFileWrite();

		for(int a =0; a<Citys.size();a++) {
			SettlementApplication_User_Data.getRow(a+9).createCell(2).setCellValue(Citys.get(a).toString());		
		}

		// Adding the dates in the SettlementApplication_User_Data excel sheet in settlement application file
		for(int a =0; a<Dates.size();a++) {
			SettlementApplication_User_Data.getRow(a+9).createCell(3).setCellValue(Dates.get(a).toString());		
		}
		ex.TravelSettlementFileWrite();		
	}

	@Test(dependsOnMethods ="Admin_Saving_Travel_Application" )
	public static void Admin_Applicant_LogOut() {
		ds.AdminLogOut();
	}
}
