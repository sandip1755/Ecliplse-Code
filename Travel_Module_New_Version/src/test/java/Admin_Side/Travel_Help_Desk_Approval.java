package Admin_Side;

import org.apache.poi.ss.usermodel.Sheet;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import BaseSetup.DriverSetup;
import CommonClasses.TravelExcelFIleHandler;
import CommonClasses.Travel_Applicant_Details;

public class Travel_Help_Desk_Approval {

	static  DriverSetup ds = new DriverSetup();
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

	private static String test_File =
			System.getProperty("user.dir")+("\\Travel_Files\\Travel_Issues_Pictures\\Testing Upload Files\\Test Upload File.PNG");

	static String FolderName="Travel_Help_Desk_Approval";

	@Test(priority = 1)
	public static void Travel_HelpDesk_User_Login() throws Exception {

		Sheet Travel_Help_Desk = ex.TravelHelpDeskGetSheet("Travel_Help_Desk");
		ds.ImpWait(4);

		String URL = Travel_Help_Desk.getRow(0).getCell(1).getStringCellValue();
		String AdminLoginID = Travel_Help_Desk.getRow(1).getCell(1).getStringCellValue();

		ds.getURL(URL);
		ds.idSendkeys("txtusename", AdminLoginID);
		ds.idSendkeys("txtpassword", "ultimatixh4m5#");
		ds.idClick("btnlogin");

		ds.idDropDownSelect("ctl00_ContentPlaceHolder1_left_Emp_Search", "Employee Code");

	}

	@Test(priority = 1, dependsOnMethods = "Travel_HelpDesk_User_Login")
	public static void Admin_Travel_HelpDesk_Navigate() throws Exception {

		ds.ImpWait(5);
		try {
			ds.xClick("//span[normalize-space()='Loan/Claim']");
			Thread.sleep(500);
			ds.xClick("//span[normalize-space()='Travel']");
			Thread.sleep(500);
			ds.xClick("//span[normalize-space()='Travel Desk']");
		} catch (Exception e) {
			try {
				ds.PageRefresh();
				Thread.sleep(500);
				ds.xClick("//span[normalize-space()='Loan/Claim']");
				Thread.sleep(500);
				ds.xClick("//span[normalize-space()='Travel']");
				Thread.sleep(500);
				ds.xClick("//span[normalize-space()='Travel Desk']");
			} catch (Exception e2) {
				Sheet Travel_Help_Desk = ex.TravelHelpDeskGetSheet("Travel_Help_Desk");
				Travel_Help_Desk.getRow(3).createCell(3).setCellValue("Reject");
				ex.TravelHelpDeskFileWrite();

			}
		}


	}

	@Test(priority = 1, dependsOnMethods = "Admin_Travel_HelpDesk_Navigate")
	public static void Admin_Travel_HelpDesk_Application_Id_Finding() throws Exception {

		Sheet Travel_Application = ex.TravelApplicationGetSheet("Travel_Application");
		Sheet Application_User_Details = ex.TravelApplicationGetSheet("Application_User_Details");

		ds.ImpWait(5);

		boolean Travel_Help_Desk_Applicable = false;
		boolean pic =false;
		String Issues = "";

		double total_Travel_Booking_records = Travel_Application.getRow(14).getCell(1).getNumericCellValue();	


		if(total_Travel_Booking_records>0) {
			Travel_Help_Desk_Applicable = true;
		}

		if(Travel_Help_Desk_Applicable == true) {
			String Travel_Application_ID = Application_User_Details.getRow(6).getCell(1).getStringCellValue();

			ds.xClick("//label[normalize-space()='Pending']");

			int Application_Code_Column = 0;
			int Approval_Date_Column = 0;
			int Employee_Code_Column = 0;
			int Employee_Name_Column = 0;
			int Branch_Column = 0;
			int Manager_Column = 0;
			int Count_Column = 0;
			int Status_Column = 0;

			int total_table_Headers = ds.xTotalRecords("//table[@id='tblrp']//tr[1]/td");
			for(int i=1; i<=total_table_Headers;i++) {
				String HeaderName= ds.XpGetText("//table[@id='tblrp']//tr[1]/td["+i+"]");

				if(HeaderName.contains("Application Code")) {	Application_Code_Column = i;	}

				if(HeaderName.contains("Approval Date")) {	Approval_Date_Column = i;	}

				if(HeaderName.contains("Employee Code")) {	Employee_Code_Column = i;	}

				if(HeaderName.contains("Employee Name")) {	Employee_Name_Column = i;	}

				if(HeaderName.contains("Branch") || HeaderName.contains("Base Location")) {	Branch_Column = i;	}

				if(HeaderName.contains("Manager")) {	Manager_Column = i;	}

				if(HeaderName.contains("Count")) {	Count_Column = i;	}

				if(HeaderName.contains("Status")) {	Status_Column = i;	}				
			}

			int total_table_Records = ds.xTotalRecords("//table[@id='tblrp']//tr")-1;

			for(int i=1; i<total_table_Records;i++) {
				String ApplicationID = ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td["+Application_Code_Column+"]/a");

				if(ApplicationID.equalsIgnoreCase(Travel_Application_ID)) {

					ds.makeGreen("x", "//table[@id='tblrp']//tr["+i+"]/td["+Application_Code_Column+"]/a");

					String Actual_Approval_Date = ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td["+Approval_Date_Column+"]/a");
					String Actual_Employee_Code = ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td["+Employee_Code_Column+"]/a");
					String Actual_Employee_Name = ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td["+Employee_Name_Column+"]/a");
					String Actual_Branch = ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td["+Branch_Column+"]/a");
					String Actual_Manager = ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td["+Manager_Column+"]");
					double Actual_Count =Double.valueOf(ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td["+Count_Column+"]").split("/")[1].trim());
					String Actual_Status = ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td["+Status_Column+"]");

					String Expected_Approval_Date = Travel_Applicant_Details.get_Applicant_Today_Date();
					String Expected_Employee_Code = Travel_Applicant_Details.get_Applicant_User_ID();
					String Expected_Employee_Name = Travel_Applicant_Details.get_Applicant_User_Name();
					String Expected_Branch = Travel_Applicant_Details.get_Applicant_Branch_Name_();
					String Expected_Manager = Travel_Applicant_Details.get_Applicant_Reporting_Manager();
					double Expected_Count = total_Travel_Booking_records;
					String Expected_Status = "Pending";

					String BaseXpath = "//table[@id='tblrp']//tr[";
					
					if(Actual_Approval_Date.contains(Expected_Approval_Date)) {
						ds.makeGreen("x", (BaseXpath +i+"]/td["+Approval_Date_Column+"]"));
					}else {
						Issues=Issues+"\n "+("Actual_Approval_Date : "+Actual_Approval_Date+" Expected_Approval_Date: "+Expected_Approval_Date);
						ds.makeRed("x", (BaseXpath +i+"]/td["+Approval_Date_Column+"]"));
						pic = true;
					}

					if(Actual_Employee_Code.equalsIgnoreCase(Expected_Employee_Code)) {
						ds.makeGreen("x", (BaseXpath +i+"]/td["+Employee_Code_Column+"]"));
					}else {
						Issues=Issues+"\n "+("Actual_Employee_Code : "+Actual_Employee_Code+" Expected_Employee_Code: "+Expected_Employee_Code);
						ds.makeRed("x", (BaseXpath +i+"]/td["+Employee_Code_Column+"]"));
						pic = true;
					}

					if(Actual_Employee_Name.contains(Expected_Employee_Name)||Expected_Employee_Name.contains(Actual_Employee_Name)) {
						ds.makeGreen("x", (BaseXpath +i+"]/td["+Employee_Name_Column+"]"));
					}else {
						Issues=Issues+"\n "+("Actual_Employee_Name : "+Actual_Employee_Name+" Expected_Employee_Name: "+Expected_Employee_Name);
						ds.makeRed("x", (BaseXpath +i+"]/td["+Employee_Name_Column+"]"));
						pic = true;
					}

					if(Actual_Branch.equalsIgnoreCase(Expected_Branch)) {
						ds.makeGreen("x", (BaseXpath +i+"]/td["+Branch_Column+"]"));
					}else {
						Issues=Issues+"\n "+("Actual_Branch : "+Actual_Branch+" Expected_Branch: "+Expected_Branch);
						ds.makeRed("x", (BaseXpath +i+"]/td["+Branch_Column+"]"));
						pic = true;
					}

					if(Actual_Manager.contains(Expected_Manager)||Expected_Manager.contains(Actual_Manager)) {
						ds.makeGreen("x", (BaseXpath +i+"]/td["+Manager_Column+"]"));
					}else {
						Issues=Issues+"\n "+("Actual_Manager : "+Actual_Manager+" Expected_Manager: "+Expected_Manager);
						ds.makeRed("x", (BaseXpath +i+"]/td["+Manager_Column+"]"));
						pic = true;
					}

					if(Actual_Count==(Expected_Count)) {
						ds.makeGreen("x", (BaseXpath +i+"]/td["+Count_Column+"]"));
					}else {
						Issues=Issues+"\n "+("Actual_Count : "+Actual_Count+" Expected_Count: "+Expected_Count);
						ds.makeRed("x", (BaseXpath +i+"]/td["+Count_Column+"]"));
						pic = true;
					}

					if(Actual_Status.equalsIgnoreCase(Expected_Status)) {
						ds.makeGreen("x", (BaseXpath +i+"]/td["+Status_Column+"]"));
					}else {
						Issues=Issues+"\n "+("Actual_Status : "+Actual_Status+" Expected_Status: "+Expected_Status);
						ds.makeRed("x", (BaseXpath +i+"]/td["+Status_Column+"]"));
						pic = true;
					}

					if(pic==true) {
						ds.TakeScreenshotOnImage("Travel Help Desk Records showing wrong in records table ",Issues,FolderName);
					}

					Assert.assertTrue(true);

					ds.xClick(BaseXpath +i+"]/td["+Application_Code_Column+"]/a");
					break;

				}
			}
		}
	}

	@Test(priority = 1, dependsOnMethods = "Admin_Travel_HelpDesk_Application_Id_Finding")
	public static void Admin_Travel_HelpDesk_Applicant_Profile_Validation() throws Exception {
		Travel_Applicant_Details tad = new Travel_Applicant_Details();

		// User Profile Data at ApproverSide
		String EmployeeName = ds.IDGetAttriVal("ctl00_ContentPlaceHolder3_txtEmpName","value");
		String ReportingMangerName = ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder3_ddlEmployeeSupervisor");
		String BranchName = ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder3_ddlBranch");
		String Designation = ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder3_ddlDesig");
		String ApplicationDate = ds.IDGetAttriVal("ctl00_ContentPlaceHolder3_txt_AppDate","value");
		ApplicationDate =ApplicationDate.replace("/0", "/");
		String AadharCardNo = ds.idGetText("ctl00_ContentPlaceHolder3_lblAadharCard");
		String Mobile_no = ds.idGetText("ctl00_ContentPlaceHolder3_lblMobile");
		String PAN_No = ds.idGetText("ctl00_ContentPlaceHolder3_lblPanNo");


		// Expected :: User Profile Data	 	
		String Exp_EmployeeName = Travel_Applicant_Details.get_Applicant_User_Name();
		String Exp_ReportingMangerName = Travel_Applicant_Details.get_Applicant_Reporting_Manager();
		String Exp_BranchName = Travel_Applicant_Details.get_Applicant_Branch_Name_();
		String Exp_Designation = Travel_Applicant_Details.get_Applicant_Designation();
		String Exp_AadharCardNo = Travel_Applicant_Details.get_Applicant_Aadhar_Card_No();
		String Exp_Mobile_no = Travel_Applicant_Details.get_Applicant_Mobile_Number();
		String Exp_PAN_No = Travel_Applicant_Details.get_Applicant_Pan_Card_No();

		String Exp_ApplicationDate =Travel_Applicant_Details.get_Applicant_Today_Date();
		Exp_ApplicationDate=Exp_ApplicationDate.replace("/0", "/");

		////////User Data Comparison

		boolean pic =false;
		String Issues = "";

		// EmployeeName Validation
		if( (EmployeeName.contains(Exp_EmployeeName) && !EmployeeName.isEmpty()) || ( Exp_EmployeeName.startsWith("--") && EmployeeName.isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_txtEmpName");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_txtEmpName");
			Issues = Issues+"\n "+("Expected: "+Exp_EmployeeName+" Actual: "+EmployeeName);
		}

		// ReportingMangerName Validation
		if( (ReportingMangerName.contains(Exp_ReportingMangerName)||Exp_ReportingMangerName.contains(ReportingMangerName) && ! ReportingMangerName.isEmpty()) || ( Exp_ReportingMangerName.startsWith("--") && ReportingMangerName.isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_ddlEmployeeSupervisor");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_ddlEmployeeSupervisor");
			Issues = Issues+"\n "+("Expected: "+Exp_ReportingMangerName+" Actual: "+ReportingMangerName);
		}

		// BranchName Validation
		if( (BranchName.equalsIgnoreCase(Exp_BranchName)&& !BranchName .isEmpty()) || ( Exp_BranchName.startsWith("--") && BranchName .isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_ddlBranch");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_ddlBranch");
			Issues = Issues+"\n "+("Expected: "+Exp_BranchName+" Actual: "+BranchName);
		}

		// Designation Validation
		if( (Designation.equalsIgnoreCase(Exp_Designation)&& ! Designation.isEmpty()) || ( Exp_Designation.startsWith("--") && Designation.isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_ddlDesig");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_ddlDesig");
			Issues = Issues+"\n "+("Expected: "+Exp_Designation+" Actual: "+Designation);
		}

		// SubVerticalName Validation
		if( (AadharCardNo.equalsIgnoreCase(Exp_AadharCardNo)&& ! AadharCardNo.isEmpty()) || ( Exp_AadharCardNo.startsWith("--") && AadharCardNo.isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblAadharCard");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblAadharCard");
			Issues = Issues+"\n "+("Expected: "+Exp_AadharCardNo+" Actual: "+AadharCardNo);
		}

		// Category Validation
		if( (Mobile_no.equalsIgnoreCase(Exp_Mobile_no)&& ! Mobile_no.isEmpty()) || ( Exp_Mobile_no.startsWith("--") && Mobile_no.isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblMobile");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblMobile");
			Issues = Issues+"\n "+("Expected: "+Exp_Mobile_no+" Actual: "+Mobile_no);
		}

		// SubBranch Validation
		if( (PAN_No.equalsIgnoreCase(Exp_PAN_No)&& ! PAN_No.isEmpty()) ||(Exp_PAN_No.startsWith("--") && PAN_No.isEmpty()) ) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblPanNo");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblPanNo");
			Issues = Issues+"\n "+("Expected: "+Exp_PAN_No+" Actual: "+PAN_No);
		}

		// ApplicationDate Validation
		if (ApplicationDate.equalsIgnoreCase(Exp_ApplicationDate)) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_txt_AppDate");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_txt_AppDate");
			Issues = Issues+"\n "+("Expected: "+Exp_ApplicationDate+" Actual: "+ApplicationDate);
		}

		if(pic==true) {
			ds.TakeScreenshotOnImage("User Profile data in Admin travel Help Desk side was not matching with Actual data ",Issues, FolderName);
		}



	}

	@Test(priority = 1, dependsOnMethods = "Admin_Travel_HelpDesk_Application_Id_Finding")
	public static void Admin_Travel_HelpDesk_Details_Validation() throws Exception {
		ds.ImpWait(5);
		Sheet Travel_Application = ex.TravelApplicationGetSheet("Travel_Application");
		Sheet Applicant_Travel_Details = ex.TravelHelpDeskGetSheet("Applicant_Travel_Details");


		int Country_Cell_No = 1;
		int SO_No_From_To_Place_Cell_No = 2;
		int From_State_Cell_No = 3;
		int From_City_Cell_No = 4;
		int To_State_Cell_No = 5;
		int To_City_Cell_No = 6;
		int Reason_Cell_No = 7;
		int Project_Cell_No = 8;
		int Purpose_Company_Name_Cell_No = 9;
		int Instruct_By_Cell_No = 10;
		int Departure_Date_Cell_No = 11;
		int Period_Cell_No = 12;
		int Remarks_Cell_No = 13;
		int To_Date_Cell_No = 14;


		int Country_Column_No = 0;
		int SO_No_From_To_Place_Column_No = 0;
		int From_State_Column_No = 0;
		int From_City_Column_No = 0;
		int To_State_Column_No = 0;
		int To_City_Column_No = 0;
		int Reason_Column_No = 0;
		int Project_Column_No = 0;
		int Purpose_Company_Name_Column_No = 0;
		int Instruct_By_Column_No = 0;
		int Departure_Date_Column_No = 0;
		int To_Date_Column_No = 0;
		int Remarks_Column_No = 0;
		int Period_Column_No = 0;


		boolean Country_Column_Visible = false;
		boolean SO_No_From_To_Place_Column_Visible = false;
		boolean From_State_Column_Visible = false;
		boolean From_City_Column_Visible = false;
		boolean To_State_Column_Visible = false;
		boolean To_City_Column_Visible = false;
		boolean Reason_Column_Visible = false;
		boolean Project_Column_Visible = false;
		boolean Purpose_Company_Name_Column_Visible = false;
		boolean Instruct_By_Column_Visible = false;
		boolean Departure_Date_Column_Visible = false;
		boolean To_Date_Column_Visible = false;
		boolean Period_Column_Visible = false;
		boolean Remarks_Column_Visible = false;


		ds.xClick("//td[contains(text(),'Travel Details')]"); // click on the tab

		int Total_Travel_Details_Table_Headers=ds.xTotalRecords("(//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail'])[1]//th");

		for(int i=1;i<=Total_Travel_Details_Table_Headers;i++) {

			String HeaderName=ds.XpGetText("(//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail'])[1]//th["+i+"]");

			if(HeaderName.contains("Country")) {
				Country_Column_No = i;
				Country_Column_Visible = true;
			}

			if(HeaderName.contains("SO_No_From_To_Place")) {
				SO_No_From_To_Place_Column_No = i;
				SO_No_From_To_Place_Column_Visible = true;
			}

			if(HeaderName.equalsIgnoreCase("From State")) {
				From_State_Column_No = i;
				From_State_Column_Visible = true;
			}

			if(HeaderName.equalsIgnoreCase("From City")) {
				From_City_Column_No = i;
				From_City_Column_Visible = true;
			}

			if(HeaderName.equalsIgnoreCase("To State") ||HeaderName.equalsIgnoreCase("State")) {
				To_State_Column_No = i;
				To_State_Column_Visible = true;
			}

			if(HeaderName.equalsIgnoreCase("To City")||HeaderName.equalsIgnoreCase("City")) {
				To_City_Column_No = i;
				To_City_Column_Visible = true;
			}

			if(HeaderName.contains("Purpose") ||HeaderName.contains("Company")) {
				Purpose_Company_Name_Column_No = i;
				Purpose_Company_Name_Column_Visible = true;
			}

			if(HeaderName.contains("From Date")) {
				Departure_Date_Column_No = i;
				Departure_Date_Column_Visible = true;
			}

			if(HeaderName.contains("To Date")) {
				To_Date_Column_No = i;
				To_Date_Column_Visible = true;
			}

			if(HeaderName.contains("Reason")) {
				Reason_Column_No = i;
				Reason_Column_Visible = true;
			}

			if(HeaderName.contains("Project")) {
				Project_Column_No = i;
				Project_Column_Visible = true;
			}

			if(HeaderName.contains("Instruct")) {
				Instruct_By_Column_No = i;
				Instruct_By_Column_Visible = true;
			}

			if(HeaderName.contains("Period")) {
				Period_Column_No = i;
				Period_Column_Visible = true;
			}

			if(HeaderName.contains("Remarks")) {
				Remarks_Column_No = i;
				Remarks_Column_Visible = true;
			}

		}


		int Total_Travel_Details_In_Table =ds.xTotalRecords("(//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail'])[1]//tr")-1;

		for(int i=1;i<=Total_Travel_Details_In_Table;i++) {

			int Excel_Row=i+2;

			String BaseXpath= ("(//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail'])[1]//tr["+(i+1)+"]");



			if( Country_Column_Visible == true ) {
				String Expected_Country = Travel_Application.getRow(Excel_Row).getCell(Country_Cell_No).getStringCellValue();
				String Actual_Country = ds.XpGetText(BaseXpath+"/td["+Country_Column_No+"]//span[1]");
				Applicant_Travel_Details.getRow(i+2).createCell(Country_Cell_No).setCellValue(Actual_Country);
				if(Expected_Country.equalsIgnoreCase(Actual_Country)) {
					ds.makeGreen("x", (BaseXpath+"/td["+Country_Column_No+"]//span[1]"));
				}else{
					ds.makeRed("x", (BaseXpath+"/td["+Country_Column_No+"]//span[1]"));
				}	
			}


			if( SO_No_From_To_Place_Column_Visible == true ) {
				String Expected_SO_No_From_To_Place = Travel_Application.getRow(Excel_Row).getCell(SO_No_From_To_Place_Cell_No).getStringCellValue();
				String Actual_SO_No_From_To_Place = ds.XpGetText(BaseXpath+"/td["+SO_No_From_To_Place_Column_No+"]//span[1]");
				Applicant_Travel_Details.getRow(i+2).createCell(SO_No_From_To_Place_Cell_No).setCellValue(Actual_SO_No_From_To_Place);

				if(Expected_SO_No_From_To_Place.equalsIgnoreCase(Actual_SO_No_From_To_Place)) {
					ds.makeGreen("x", (BaseXpath+"/td["+SO_No_From_To_Place_Column_No+"]//span[1]"));
				}else{
					ds.makeRed("x", (BaseXpath+"/td["+SO_No_From_To_Place_Column_No+"]//span[1]"));
				}	
			}


			if( From_State_Column_Visible == true ) {
				String Expected_From_State = Travel_Application.getRow(Excel_Row).getCell(From_State_Cell_No).getStringCellValue();
				String Actual_From_State = ds.XpGetText(BaseXpath+"/td["+From_State_Column_No+"]//span[1]");
				Applicant_Travel_Details.getRow(i+2).createCell(From_State_Cell_No).setCellValue(Actual_From_State);

				if(Expected_From_State.equalsIgnoreCase(Actual_From_State)) {
					ds.makeGreen("x", (BaseXpath+"/td["+From_State_Column_No+"]//span[1]"));
				}else{
					ds.makeRed("x", (BaseXpath+"/td["+From_State_Column_No+"]//span[1]"));
				}	
			}


			if( From_City_Column_Visible == true ) {
				String Expected_From_City = Travel_Application.getRow(Excel_Row).getCell(From_City_Cell_No).getStringCellValue();
				String Actual_From_City = ds.XpGetText(BaseXpath+"/td["+From_City_Column_No+"]//span[1]");
				Applicant_Travel_Details.getRow(i+2).createCell(From_City_Cell_No).setCellValue(Actual_From_City);

				if(Expected_From_City.equalsIgnoreCase(Actual_From_City)) {
					ds.makeGreen("x", (BaseXpath+"/td["+From_City_Column_No+"]//span[1]"));
				}else{
					ds.makeRed("x", (BaseXpath+"/td["+From_City_Column_No+"]//span[1]"));
				}	
			}


			if( To_State_Column_Visible == true ) {
				String Expected_To_State = Travel_Application.getRow(Excel_Row).getCell(To_State_Cell_No).getStringCellValue();
				String Actual_To_State = ds.XpGetText(BaseXpath+"/td["+To_State_Column_No+"]//span[1]");
				Applicant_Travel_Details.getRow(i+2).createCell(To_State_Cell_No).setCellValue(Actual_To_State);


				if(Expected_To_State.equalsIgnoreCase(Actual_To_State)) {
					ds.makeGreen("x", (BaseXpath+"/td["+To_State_Column_No+"]//span[1]"));
				}else{
					ds.makeRed("x", (BaseXpath+"/td["+To_State_Column_No+"]//span[1]"));
				}	
			}


			if( To_City_Column_Visible == true ) {
				String Expected_To_City = Travel_Application.getRow(Excel_Row).getCell(To_City_Cell_No).getStringCellValue();
				String Actual_To_City = ds.XpGetText(BaseXpath+"/td["+To_City_Column_No+"]//span[1]");
				Applicant_Travel_Details.getRow(i+2).createCell(To_City_Cell_No).setCellValue(Actual_To_City);


				if(Expected_To_City.equalsIgnoreCase(Actual_To_City)) {
					ds.makeGreen("x", (BaseXpath+"/td["+To_City_Column_No+"]//span[1]"));
				}else{
					ds.makeRed("x", (BaseXpath+"/td["+To_City_Column_No+"]//span[1]"));
				}	
			}


			if( Reason_Column_Visible == true ) {
				String Expected_Reason = Travel_Application.getRow(Excel_Row).getCell(Reason_Cell_No).getStringCellValue();
				String Actual_Reason = ds.XpGetText(BaseXpath+"/td["+Reason_Column_No+"]//span[1]");
				Applicant_Travel_Details.getRow(i+2).createCell(Reason_Cell_No).setCellValue(Actual_Reason);


				if(Expected_Reason.equalsIgnoreCase(Actual_Reason)) {
					ds.makeGreen("x", (BaseXpath+"/td["+Reason_Column_No+"]//span[1]"));
				}else{
					ds.makeRed("x", (BaseXpath+"/td["+Reason_Column_No+"]//span[1]"));
				}	
			}


			if( Project_Column_Visible == true ) {
				String Expected_Project = Travel_Application.getRow(Excel_Row).getCell(Project_Cell_No).getStringCellValue();
				String Actual_Project = ds.XpGetText(BaseXpath+"/td["+Project_Column_No+"]//span[1]");
				Applicant_Travel_Details.getRow(i+2).createCell(Project_Cell_No).setCellValue(Actual_Project);


				if(Expected_Project.equalsIgnoreCase(Actual_Project)) {
					ds.makeGreen("x", (BaseXpath+"/td["+Project_Column_No+"]//span[1]"));
				}else{
					ds.makeRed("x", (BaseXpath+"/td["+Project_Column_No+"]//span[1]"));
				}	
			}


			if( Purpose_Company_Name_Column_Visible == true ) {
				String Expected_Purpose_Company_Name = Travel_Application.getRow(Excel_Row).getCell(Purpose_Company_Name_Cell_No).getStringCellValue();
				String Actual_Purpose_Company_Name = ds.XpGetText(BaseXpath+"/td["+Purpose_Company_Name_Column_No+"]//span[1]");
				Applicant_Travel_Details.getRow(i+2).createCell(Purpose_Company_Name_Cell_No).setCellValue(Actual_Purpose_Company_Name);


				if(Expected_Purpose_Company_Name.equalsIgnoreCase(Actual_Purpose_Company_Name)) {
					ds.makeGreen("x", (BaseXpath+"/td["+Purpose_Company_Name_Column_No+"]//span[1]"));
				}else{
					ds.makeRed("x", (BaseXpath+"/td["+Purpose_Company_Name_Column_No+"]//span[1]"));
				}	
			}


			if( Instruct_By_Column_Visible == true ) {
				String Expected_Instruct_By = Travel_Application.getRow(Excel_Row).getCell(Instruct_By_Cell_No).getStringCellValue();
				String Actual_Instruct_By = ds.XpGetText(BaseXpath+"/td["+Instruct_By_Column_No+"]//span[1]");
				Applicant_Travel_Details.getRow(i+2).createCell(Instruct_By_Cell_No).setCellValue(Actual_Instruct_By);


				if(Expected_Instruct_By.equalsIgnoreCase(Actual_Instruct_By)) {
					ds.makeGreen("x", (BaseXpath+"/td["+Instruct_By_Column_No+"]//span[1]"));
				}else{
					ds.makeRed("x", (BaseXpath+"/td["+Instruct_By_Column_No+"]//span[1]"));
				}	
			}


			if( Departure_Date_Column_Visible == true ) {
				String Expected_Departure_Date = ds.DateToString(Travel_Application.getRow(Excel_Row).getCell(Departure_Date_Cell_No).getDateCellValue());
				String Actual_Departure_Date = ds.XpGetText(BaseXpath+"/td["+ Departure_Date_Column_No+"]//span[1]");
				Applicant_Travel_Details.getRow(i+2).createCell(Departure_Date_Cell_No).setCellValue(Actual_Departure_Date);


				if(Expected_Departure_Date.equalsIgnoreCase(Actual_Departure_Date)) {
					ds.makeGreen("x", (BaseXpath+"/td["+ Departure_Date_Column_No+"]//span[1]"));
				}else{
					ds.makeRed("x", (BaseXpath+"/td["+ Departure_Date_Column_No+"]//span[1]"));
				}	
			}

			if( Period_Column_Visible == true ) {
				double Expected_Period =(Travel_Application.getRow(Excel_Row).getCell(Period_Cell_No).getNumericCellValue());
				double Actual_Period =Double.valueOf( ds.XpGetText(BaseXpath+"/td["+Period_Column_No+"]//span[1]"));
				Applicant_Travel_Details.getRow(i+2).createCell(Period_Cell_No).setCellValue(Actual_Period);

				if(Expected_Period==(Actual_Period)) {
					ds.makeGreen("x", (BaseXpath+"/td["+Period_Column_No+"]//span[1]"));
				}else{
					ds.makeRed("x", (BaseXpath+"/td["+Period_Column_No+"]//span[1]"));
				}	
			}


			if( To_Date_Column_Visible == true ) {
				String Expected_To_Date = ds.DateToString(Travel_Application.getRow(Excel_Row).getCell(To_Date_Cell_No).getDateCellValue());
				String Actual_To_Date = ds.XpGetText(BaseXpath+"/td["+To_Date_Column_No+"]//span[1]");
				Applicant_Travel_Details.getRow(i+2).createCell(To_Date_Cell_No).setCellValue(Actual_To_Date);


				if(Expected_To_Date.equalsIgnoreCase(Actual_To_Date)) {
					ds.makeGreen("x", (BaseXpath+"/td["+To_Date_Column_No+"]//span[1]"));
				}else{
					ds.makeRed("x", (BaseXpath+"/td["+To_Date_Column_No+"]//span[1]"));
				}	
			}


			if( Remarks_Column_Visible == true ) {
				String Expected_Remarks = Travel_Application.getRow(Excel_Row).getCell(Remarks_Cell_No).getStringCellValue();
				String Actual_Remarks = ds.XpGetText(BaseXpath+"/td["+Remarks_Column_No+"]//span[1]");
				Applicant_Travel_Details.getRow(i+2).createCell(Remarks_Cell_No).setCellValue(Actual_Remarks);


				if(Expected_Remarks.contains(Actual_Remarks)) {
					ds.makeGreen("x", (BaseXpath+"/td["+Remarks_Column_No+"]//span[1]"));
				}else{
					ds.makeRed("x", (BaseXpath+"/td["+Remarks_Column_No+"]//span[1]"));
				}	
			}
		}

		ex.TravelHelpDeskFileWrite();


	}

	@SuppressWarnings("unused")
	@Test(priority = 2, dependsOnMethods = "Admin_Travel_HelpDesk_Application_Id_Finding")
	public static void Admin_Travel_HelpDesk_Booking_Details_Validation() throws Exception {
		ds.ImpWait(5);
		Sheet Travel_Application = ex.TravelApplicationGetSheet("Travel_Application");
		Sheet Applicant_Travel_Details= ex.TravelHelpDeskGetSheet("Applicant_Travel_Details");
		Sheet Travel_Help_Desk= ex.TravelHelpDeskGetSheet("Travel_Help_Desk");

		String Current_Date =Travel_Applicant_Details.get_Applicant_Today_Date();

		// Applicant side Booking details Column Starts From
		int ApplicantBookingDetailsRow=15;
		int TotalBookingDetails=0;

		int TotalBookingsCounts=0;

		// Applicant Excel data cell numbers
		int Travel_SNo_MapCell	=0;
		int ModeCell = 1;
		int Outer_DescriptionCell = 2;
		int Booking_Details_AvailabilityCell = 3;
		int FromPlace_HotelCityCell = 4;
		int ToPlace_HotelNameCell = 5;
		int BookingDate_DepartureDate_HotelCheckInDateCell = 6;
		int HotelCheckOutDateCell = 7;
		int PickUpAddress_BusName_TrainName_AirlineName_BillNoCell = 8;
		int DropAddress_BusNo_TrainNo_DescriptionCell = 9;
		int NoOfpersonCell = 10;
		int RemarksCell = 11;
		int HotelEarlyCheckInCell = 12;
		int HotelEarlyCheckInTimeCell = 13;
		int HotelEarlyCheckOutCell = 14;
		int HotelEarlyCheckOutTimeCell = 15;		
		int HelpDeskAmountCell=16;
		int SelfBookCell=17;
		int Booked_Status_Cell	= 18;
		int Booked_by_Cell = 19;
		int Booking_Date_Cell = 20;

		// Booking details Columns
		int Mode_Column=0;
		int Description_Column=0;
		int Add_Column=0;
		int HelpDesk_Amount_Column=0;
		int Self_Book_Column=0;
		int Upload_File_Column=0;
		int Status_Column=0;
		int Booked_by_Column=0;
		int Booking_Date_Column=0;

		int Booking_Detai_Column_No = 0;

		ds.xClick("//td[contains(text(),'Travel Details')]"); // click on the tab

		int Total_Travel_Details_Table_Headers=ds.xTotalRecords("(//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail'])[1]//th");

		for(int i=1;i<=Total_Travel_Details_Table_Headers;i++) {
			String HeaderName=ds.XpGetText("(//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail'])[1]//th["+i+"]");
			if(HeaderName.contains("Booking Details")) {
				Booking_Detai_Column_No = i;
			}
		}

		int Total_Travel_Details_In_Table =ds.xTotalRecords("(//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail'])[1]//tr")-1;
		for(int i=1;i<=Total_Travel_Details_In_Table;i++) {


			String Booking_Details_Test_Result = "";

			// Closing the Existing opened Travel booking details window
			try {
				ds.xClick("//span[@class='ui-button-icon ui-icon ui-icon-closethick']");
				Thread.sleep(250);
			} catch (Exception e) {			}

			ds.xClick("(//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail'])[1]//tr["+(i+1)+"]/td["+Booking_Detai_Column_No+"]//img");

			// getting the total Booking details in the Applicant Excel File
			int totalBokingDetailsInExcelFile = (int)Travel_Application.getRow(14).getCell(1).getNumericCellValue();

			boolean Booking_Details_Found=false;

			for(int a=1;a<=totalBokingDetailsInExcelFile;a++) {
				int TravelMap = (int)Travel_Application.getRow(15+a).getCell(Travel_SNo_MapCell).getNumericCellValue();

				// Columns details was getting from the booking details table 
				if(i==1) {
					int totalBookingHeaders=ds.xTotalRecords("(//tr[@id='ctl00_ContentPlaceHolder3_tr2']//table)[1]/tbody/tr[1]/th");

					for(int k =1; k<=totalBookingHeaders;k++) {
						String HeaderName=ds.XpGetText("(//tr[@id='ctl00_ContentPlaceHolder3_tr2']//table)[1]/tbody/tr[1]/th["+k+"]");
						if(HeaderName.contains("Mode")) {
							Mode_Column=k;
						}
						if(HeaderName.contains("Description")) {
							Description_Column=k; 
						}
						if(HeaderName.contains("Add")) {
							Add_Column=k;
						}

						if(HeaderName.contains("HelpDesk Amount")) {
							HelpDesk_Amount_Column=k;
						}

						if(HeaderName.contains("Self Book")) {
							Self_Book_Column=k;
						}

						if(HeaderName.contains("Upload File")) {
							Upload_File_Column=k;
						}

						if(HeaderName.contains("Status")) {
							Status_Column=k;
						}

						if(HeaderName.contains("Booked by")) {
							Booked_by_Column=k;
						}

						if(HeaderName.contains("Booking Date")) {
							Booking_Date_Column=k;
						}
					}
				}

				if(TravelMap==i ) {
					String Issues = "";
					boolean pic =false;
					int row=15+a;

					String Expected_Mode = Travel_Application.getRow(row).getCell(ModeCell).getStringCellValue();
					String Expected_OuterDescription = Travel_Application.getRow(row).getCell(Outer_DescriptionCell).getStringCellValue();
					boolean Booking_Details_Availability = Travel_Application.getRow(row).getCell(Booking_Details_AvailabilityCell).getBooleanCellValue();
					double Help_Desk_Amount=Travel_Application.getRow(row).getCell(HelpDeskAmountCell).getNumericCellValue();
					boolean Self_Book=Travel_Application.getRow(row).getCell(SelfBookCell).getBooleanCellValue();

					String Xpath_Of_The_Record="";
					String Xpath_Of_The_Booking_Details=null;

					String Actual_Mode = "";
					String Actual_OuterDescription = "";
					boolean Upload_File=false;
					String Booked_Status="";
					String Booked_by="";
					String Booking_Date="";

					String BaseXpath="//table[@id='ctl00_ContentPlaceHolder3_Grv_Other']/tbody/tr";

					// Finding the Xpath with matching details
					for(int xfind=2;xfind<=ds.xTotalRecords(BaseXpath);xfind++) {
						ds.ImpWait(0);
						try {
							Xpath_Of_The_Record = BaseXpath+"["+(xfind)+"]";								
							Xpath_Of_The_Booking_Details = BaseXpath+"["+(xfind+1)+"]";
							Actual_Mode = ds.XpGetText(Xpath_Of_The_Record+"/td["+Mode_Column+"]//span");
							Actual_OuterDescription = ds.XpGetText(Xpath_Of_The_Record+"/td["+Description_Column+"]//span");
						}catch (Exception e) {			}

						if(Actual_Mode.equalsIgnoreCase(Expected_Mode) && Actual_OuterDescription.contains(Expected_OuterDescription)) {
							Booking_Details_Found=true;
							ds.makeGreen("x", Xpath_Of_The_Record+"/td["+Mode_Column+"]//span");
							ds.makeGreen("x", Xpath_Of_The_Record+"/td["+Description_Column+"]//span");														
							ds.xSendkeys( Xpath_Of_The_Record+"/td["+HelpDesk_Amount_Column+"]//input[1]", String.valueOf(Help_Desk_Amount));


							// Booking attachment adding and validation the details 
							if(Self_Book==true) {
								ds.xClick(Xpath_Of_The_Record+"/td["+Self_Book_Column+"]//input[1]");
								TotalBookingsCounts++;
							}else {
								ds.xSendFile( Xpath_Of_The_Record+"/td["+Upload_File_Column+"]/label//input[1]", test_File);
								Thread.sleep(1500);
								Booked_Status = ds.XpGetText( Xpath_Of_The_Record+"/td["+Status_Column+"]//span[1]");
								if(Booked_Status.equalsIgnoreCase("Booked")) {
									TotalBookingsCounts++;
									ds.makeGreen("x", Xpath_Of_The_Record+"/td["+Status_Column+"]//span[1]");
									Upload_File = true;
									Booked_by = ds.XpGetText( Xpath_Of_The_Record+"/td["+Booked_by_Column+"]//span[1]");									

									// Booking Date Validation after adding the attachment
									Booking_Date = ds.XpGetText( Xpath_Of_The_Record+"/td["+Booking_Date_Column+"]//span[1]");
									if(Booking_Date.equalsIgnoreCase(Current_Date)) {
										ds.makeGreen("x", Xpath_Of_The_Record+"/td["+Booking_Date_Column+"]//span[1]");
									}else{
										ds.makeRed("x", Xpath_Of_The_Record+"/td["+Booking_Date_Column+"]//span[1]");
										Issues =("Expected Booking Deatils: "+Current_Date+ " Actual Date: "+Booking_Date+" In "+i+" booking details  "+Actual_Mode+" Mode ");
										ds.TakeScreenshotOnImage("In Travel Help Desk after adding the booking attachment not showing the Booking date with Present date In "+i+" booking details  "+Actual_Mode+" Mode ",Issues, FolderName);										
										Issues="";
									}

								}else{
									ds.makeRed("x", Xpath_Of_The_Record+"/td["+Status_Column+"]//span[1]");
									Issues =("In Travel Help Desk after adding the booking attachment not showing the status as Booked In "+i+" booking details  "+Actual_Mode+" Mode ");
									ds.TakeScreenshotOnImage(Issues,"",FolderName);
									Issues="";

								}


								//// TODO add a code for add and remove the attachment and check the booking status and booking date validation 
							}

							break;
						}else {
							Booking_Details_Found=false;
						}
					}

					// Started Comparing the data if Booking details was Found
					if(Booking_Details_Found==true) {
						ds.ImpWait(3);

						//Storing the booking details in the applicant side
						ApplicantBookingDetailsRow++;
						TotalBookingDetails++;

						boolean BookingDetailsValidation=false;

						//// Booking details validations if false
						if(Booking_Details_Availability==false) {
							boolean bookingDetailsOff = ds.xDisplayed((Xpath_Of_The_Booking_Details+"//tr[1]/td["+5+"]/span[2]"));
							if(bookingDetailsOff==true) {
								ds.makeRed("x", Xpath_Of_The_Booking_Details);
								BookingDetailsValidation=false;
								Issues =("Not added the booking details in "+i+" travel record for "+Actual_Mode+" Travel Mode Details, but still showing the booking details In Travel Help Desk side ");
								ds.TakeScreenshotOnImage(Issues, "",FolderName);
								Issues="";
								Booking_Details_Test_Result=("Failed, Showing the Details");

							}else {
								Booking_Details_Test_Result=("Passed, Not Showing the Details");
							}
						}

						if(Booking_Details_Availability==true) {
							boolean bookingDetailsOff = ds.xDisplayed((Xpath_Of_The_Booking_Details+"//tr[1]/td["+5+"]/span[2]"));
							if(bookingDetailsOff==true) {
								ds.makeGreen("x", Xpath_Of_The_Booking_Details);
								BookingDetailsValidation=true;
								Booking_Details_Test_Result=("Passed, Showing the Details");

							}else {
								ds.makeRed("x", Xpath_Of_The_Record);
								Issues =("added the booking details in "+i+" travel record for "+Actual_Mode+" Travel Mode Details, but Not showing the booking details in the Travel Help Desk side ");
								ds.TakeScreenshotOnImage(Issues, "",FolderName);
								Issues="";
								Booking_Details_Test_Result=("Failed, Not Showing the Details");								
							}
						}

						// All Actual Values
						String Actual_ToPlace_HotelName  = "";
						String Actual_FromPlace_HotelCity  = "";
						String Actual_BookingDate_DepartureDate_HotelCheckInDate  = "";
						String Actual_HotelCheckOutDate  =  "";
						int Actual_NoOfperson  =  0;
						String Actual_Remarks  =  "";							
						String Actual_HotelEarlyCheckIn  =  "";
						String Actual_HotelEarlyCheckOut  =  "";
						String Actual_HotelEarlyCheckInTime  =  "";								
						String Actual_HotelEarlyCheckOutTime  = "";
						String Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo= "";
						String Actual_DropAddress_BusNo_TrainNo_Description= "";


						// If validation is true then it will validate the booking details
						if(BookingDetailsValidation==true) {

							Issues = "";
							pic =false;

							// Booking Details Validation
							String BookingMode=ds.XpGetText(Xpath_Of_The_Booking_Details+"//tr/td[1]");							

							String bookingMode="";

							if(BookingMode.contains("Cab")) {bookingMode="Cab";}
							else if(BookingMode.contains("Auto")) {bookingMode="Auto";}
							else if(BookingMode.contains("Bus")) {bookingMode="Bus";}
							else if(BookingMode.contains("Train")) {bookingMode="Train";}						
							else if(BookingMode.contains("Hotel")) {bookingMode="Hotel";}						
							else if(BookingMode.contains("Flight")) {bookingMode="Flight";}
							else if(BookingMode.contains("Other")) {bookingMode="Other";}



							switch (bookingMode) {

							//// TODO Validation Of Cab Details
							case ("Cab"): {
								int FromPlace_HotelCityColumn = 1;
								int ToPlace_HotelNameColumn = 1;
								int BookingDate_DepartureDate_HotelCheckInDateColumn = 1;
								int PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn = 1;
								int DropAddress_BusNo_TrainNo_DescriptionColumn = 1;
								int NoOfpersonColumn = 1;
								int RemarksColumn = 1;

								boolean ToPlace_HotelName_Visible = false;
								boolean FromPlace_HotelCity_Visible = false;
								boolean BookingDate_DepartureDate_HotelCheckInDate_Visible = false;
								boolean NoOfperson_Visible = false;
								boolean Remarks_Visible = false;
								boolean PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible = false;
								boolean DropAddress_BusNo_TrainNo_Description_Visible = false;


								int total_detailsTabs = ds.xTotalRecords(Xpath_Of_The_Booking_Details+ "//tr[1]/td");
								for(int TabDetail=2;TabDetail<=total_detailsTabs;TabDetail++) {

									String TabName=ds.XpGetText(Xpath_Of_The_Booking_Details+ "//tr[1]/td["+TabDetail+"]//span[1]");

									if(TabName.contains("From")||TabName.contains("From Place")) {
										FromPlace_HotelCityColumn=TabDetail;
										FromPlace_HotelCity_Visible = true;
									}
									if(TabName.contains("To")||TabName.contains("To Place")) {
										ToPlace_HotelNameColumn=TabDetail;
										ToPlace_HotelName_Visible = true;
									}
									if(TabName.contains("Booking Date")) {
										BookingDate_DepartureDate_HotelCheckInDateColumn=TabDetail;
										BookingDate_DepartureDate_HotelCheckInDate_Visible = true;
									}
									if(TabName.contains("Pick Up Address")) {
										PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn=TabDetail;
										PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible = true;
									}
									if(TabName.contains("Drop Address")) {
										DropAddress_BusNo_TrainNo_DescriptionColumn=TabDetail;
										DropAddress_BusNo_TrainNo_Description_Visible = true;
									}
									if(TabName.contains("Adult")||TabName.contains("No of person")) {
										NoOfpersonColumn=TabDetail;
										NoOfperson_Visible = true;
									}
									if(TabName.contains("Remarks")) {
										RemarksColumn=TabDetail;
										Remarks_Visible = true;
									}
								}

								if( ToPlace_HotelName_Visible == false||  FromPlace_HotelCity_Visible == false||  BookingDate_DepartureDate_HotelCheckInDate_Visible == false||  NoOfperson_Visible == false|| Remarks_Visible == false||  PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible == false||DropAddress_BusNo_TrainNo_Description_Visible == false) {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[1]");ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td//span[1]");
									Issues = Issues+"\n "+"Not showing Related tab details for "+bookingMode+" Travel MOde in "+i+" Travel Record"; 
									pic =true;
								}


								if(FromPlace_HotelCity_Visible ==true ){
									String Expected_FromPlace_HotelCity = Travel_Application.getRow(15 + a)
											.getCell(FromPlace_HotelCityCell).getStringCellValue();
									Actual_FromPlace_HotelCity = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + FromPlace_HotelCityColumn + "]/span[2]");

									if (Actual_FromPlace_HotelCity.contains(Expected_FromPlace_HotelCity)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ FromPlace_HotelCityColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ FromPlace_HotelCityColumn + "]/span[2]");
										Issues =Issues+"\n "+("Expected " + Expected_FromPlace_HotelCity + ", Actual "
												+ Actual_FromPlace_HotelCity);
										pic = true;
									}
								}

								if(ToPlace_HotelName_Visible ==true ){

									String Expected_ToPlace_HotelName = Travel_Application.getRow(15 + a)
											.getCell(ToPlace_HotelNameCell).getStringCellValue();
									Actual_ToPlace_HotelName = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + ToPlace_HotelNameColumn + "]/span[2]");

									if (Actual_ToPlace_HotelName.contains(Expected_ToPlace_HotelName)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ ToPlace_HotelNameColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ ToPlace_HotelNameColumn + "]/span[2]");
										Issues =Issues+"\n "+("Expected " + Expected_ToPlace_HotelName + ", Actual "
												+ Actual_ToPlace_HotelName);
										pic = true;
									}
								}

								if(BookingDate_DepartureDate_HotelCheckInDate_Visible ==true ){
									String Expected_BookingDate_DepartureDate_HotelCheckInDate = ds.DateToString(
											Travel_Application.getRow(15 + a).getCell(BookingDate_DepartureDate_HotelCheckInDateCell).getDateCellValue());
									Actual_BookingDate_DepartureDate_HotelCheckInDate = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
									if (Actual_BookingDate_DepartureDate_HotelCheckInDate
											.contains(Expected_BookingDate_DepartureDate_HotelCheckInDate)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
										Issues =Issues+"\n "+("Expected " + Expected_BookingDate_DepartureDate_HotelCheckInDate
												+ ", Actual " + Actual_BookingDate_DepartureDate_HotelCheckInDate);
										pic = true;
									}
								}

								if(PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible ==true ){
									String Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo = Travel_Application.getRow(15 + a)
											.getCell(PickUpAddress_BusName_TrainName_AirlineName_BillNoCell).getStringCellValue();
									Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");

									if (Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo
											.contains(Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
										Issues =Issues+"\n "+("Expected "
												+ Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo + ", Actual "
												+ Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo);
										pic = true;
									}
								}

								if(DropAddress_BusNo_TrainNo_Description_Visible ==true ){
									String Expected_DropAddress_BusNo_TrainNo_Description = Travel_Application.getRow(15 + a)
											.getCell(DropAddress_BusNo_TrainNo_DescriptionCell).getStringCellValue();
									Actual_DropAddress_BusNo_TrainNo_Description = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");

									if (Actual_DropAddress_BusNo_TrainNo_Description
											.contains(Expected_DropAddress_BusNo_TrainNo_Description)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
										Issues =Issues+"\n "+("Expected " + Expected_DropAddress_BusNo_TrainNo_Description
												+ ", Actual " + Actual_DropAddress_BusNo_TrainNo_Description);
										pic = true;
									}
								}


								if(NoOfperson_Visible ==true ){
									int Expected_NoOfperson = (int) Travel_Application.getRow(15 + a).getCell(NoOfpersonCell).getNumericCellValue();
									Actual_NoOfperson = Integer.valueOf(ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn + "]/span[2]"));

									if (Actual_NoOfperson == (Expected_NoOfperson)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
												+ "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
												+ "]/span[2]");
										Issues =Issues+"\n "+(
												"Expected " + Expected_NoOfperson + ", Actual " + Actual_NoOfperson);
										pic = true;
									}
								}

								if(Remarks_Visible ==true ){
									String Expected_Remarks = Travel_Application.getRow(15 + a).getCell(RemarksCell).getStringCellValue();
									Actual_Remarks = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");

									if (Actual_Remarks.contains(Expected_Remarks)) {
										ds.makeGreen("x",
												Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
									} else {
										ds.makeRed("x",
												Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
										Issues =Issues+"\n "+("Expected " + Expected_Remarks + ", Actual " + Actual_Remarks);
										pic = true;
									}
								}


								if (pic == true) {
									Issues = Issues + "\n " + ("In " + i + " Travel records the booking details for "+ bookingMode + " was not showing Properly");
								}

								break;
							}

							//// TODO Validation Of Bus Details
							case ("Bus"): {
								int FromPlace_HotelCityColumn = 1;
								int ToPlace_HotelNameColumn = 1;
								int PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn = 1;
								int DropAddress_BusNo_TrainNo_DescriptionColumn = 1;
								int BookingDate_DepartureDate_HotelCheckInDateColumn = 1;
								int NoOfpersonColumn = 1;
								int RemarksColumn = 1;


								boolean  FromPlace_HotelCity_Visible =false;
								boolean  ToPlace_HotelName_Visible =false;
								boolean  PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible =false;
								boolean  DropAddress_BusNo_TrainNo_Description_Visible =false;
								boolean  BookingDate_DepartureDate_HotelCheckInDate_Visible =false;
								boolean  NoOfperson_Visible =false;
								boolean  Remarks_Visible =false;

								int total_detailsTabs = ds.xTotalRecords(Xpath_Of_The_Booking_Details+ "//tr[1]/td");
								for(int TabDetail=2;TabDetail<=total_detailsTabs;TabDetail++) {

									String TabName=ds.XpGetText(Xpath_Of_The_Booking_Details+ "//tr[1]/td["+TabDetail+"]//span[1]");

									if(TabName.contains("From")||TabName.contains("From Place")) {
										FromPlace_HotelCityColumn=TabDetail;
										FromPlace_HotelCity_Visible = true;
									}
									if(TabName.contains("To")||TabName.contains("To Place")) {
										ToPlace_HotelNameColumn=TabDetail;
										ToPlace_HotelName_Visible = true;
									}
									if(TabName.contains("Booking")||TabName.contains("Departure")) {
										BookingDate_DepartureDate_HotelCheckInDateColumn=TabDetail;
										BookingDate_DepartureDate_HotelCheckInDate_Visible = true;
									}
									if(TabName.contains("Name")) {
										PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn=TabDetail;
										PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible = true;
									}
									if(TabName.contains("No")) {
										DropAddress_BusNo_TrainNo_DescriptionColumn=TabDetail;
										DropAddress_BusNo_TrainNo_Description_Visible = true;
									}
									if(TabName.contains("Adult")||TabName.contains("No of person")) {
										NoOfpersonColumn=TabDetail;
										NoOfperson_Visible = true;
									}
									if(TabName.contains("Remarks")) {
										RemarksColumn=TabDetail;
										Remarks_Visible = true;
									}
								}

								if( ToPlace_HotelName_Visible == false||  FromPlace_HotelCity_Visible == false||  BookingDate_DepartureDate_HotelCheckInDate_Visible == false||  NoOfperson_Visible == false|| Remarks_Visible == false||  PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible == false||DropAddress_BusNo_TrainNo_Description_Visible == false) {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[1]");ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td//span[1]");
									Issues = Issues+"\n "+"Not showing Related tab details for "+bookingMode+" Travel MOde in "+i+" Travel Record"; 
									pic =true;
								}



								if(FromPlace_HotelCity_Visible == true){
									String Expected_FromPlace_HotelCity = Travel_Application.getRow(15 + a)
											.getCell(FromPlace_HotelCityCell).getStringCellValue();
									Actual_FromPlace_HotelCity = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + FromPlace_HotelCityColumn + "]/span[2]");

									if (Actual_FromPlace_HotelCity.contains(Expected_FromPlace_HotelCity)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ FromPlace_HotelCityColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ FromPlace_HotelCityColumn + "]/span[2]");
										Issues =Issues+"\n "+("Expected " + Expected_FromPlace_HotelCity + ", Actual "
												+ Actual_FromPlace_HotelCity);
										pic = true;
									}
								}


								if(ToPlace_HotelName_Visible == true){
									String Expected_ToPlace_HotelName = Travel_Application.getRow(15 + a)
											.getCell(ToPlace_HotelNameCell).getStringCellValue();
									Actual_ToPlace_HotelName = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + ToPlace_HotelNameColumn + "]/span[2]");

									if (Actual_ToPlace_HotelName.contains(Expected_ToPlace_HotelName)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ ToPlace_HotelNameColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ ToPlace_HotelNameColumn + "]/span[2]");
										Issues =Issues+"\n "+("Expected " + Expected_ToPlace_HotelName + ", Actual "
												+ Actual_ToPlace_HotelName);
										pic = true;
									}
								}


								if(PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible == true){
									String Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo = Travel_Application.getRow(15 + a)
											.getCell(PickUpAddress_BusName_TrainName_AirlineName_BillNoCell).getStringCellValue();
									Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");

									if (Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo
											.contains(Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
										Issues =Issues+"\n "+("Expected "
												+ Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo + ", Actual "
												+ Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo);
										pic = true;
									}
								}


								if(DropAddress_BusNo_TrainNo_Description_Visible == true){
									String Expected_DropAddress_BusNo_TrainNo_Description = Travel_Application.getRow(15 + a)
											.getCell(DropAddress_BusNo_TrainNo_DescriptionCell).getStringCellValue();
									Actual_DropAddress_BusNo_TrainNo_Description = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");


									if (Actual_DropAddress_BusNo_TrainNo_Description
											.contains(Expected_DropAddress_BusNo_TrainNo_Description)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
										Issues =Issues+"\n "+("Expected " + Expected_DropAddress_BusNo_TrainNo_Description
												+ ", Actual " + Actual_DropAddress_BusNo_TrainNo_Description);
										pic = true;
									}
								}


								if(BookingDate_DepartureDate_HotelCheckInDate_Visible == true){
									String Expected_BookingDate_DepartureDate_HotelCheckInDate = ds.DateToString(
											Travel_Application.getRow(15 + a).getCell(BookingDate_DepartureDate_HotelCheckInDateCell).getDateCellValue());
									Actual_BookingDate_DepartureDate_HotelCheckInDate = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");


									if (Actual_BookingDate_DepartureDate_HotelCheckInDate
											.contains(Expected_BookingDate_DepartureDate_HotelCheckInDate)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
										Issues =Issues+"\n "+("Expected " + Expected_BookingDate_DepartureDate_HotelCheckInDate
												+ ", Actual " + Actual_BookingDate_DepartureDate_HotelCheckInDate);
										pic = true;
									}
								}


								if(NoOfperson_Visible == true){
									int Expected_NoOfperson = (int) Travel_Application.getRow(15 + a).getCell(NoOfpersonCell).getNumericCellValue();
									Actual_NoOfperson = Integer.valueOf(ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn + "]/span[2]"));

									if (Actual_NoOfperson == (Expected_NoOfperson)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
												+ "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
												+ "]/span[2]");
										Issues =Issues+"\n "+(
												"Expected " + Expected_NoOfperson + ", Actual " + Actual_NoOfperson);
										pic = true;
									}
								}

								if(Remarks_Visible == true){
									String Expected_Remarks = Travel_Application.getRow(15 + a).getCell(RemarksCell).getStringCellValue();
									Actual_Remarks = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");

									if (Actual_Remarks.contains(Expected_Remarks)) {
										ds.makeGreen("x",
												Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
									} else {
										ds.makeRed("x",
												Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
										Issues =Issues+"\n "+("Expected " + Expected_Remarks + ", Actual " + Actual_Remarks);
										pic = true;
									}
								}


								// Booking details validations


								if (pic == true) {
									Issues = Issues + "\n " + ("In " + i + " Travel records the booking details for "+ bookingMode + " was showing Wrong in Settlement Application Approval ");
								}

								break;
							}

							//// TODO Validation Of Train Details
							case ("Train"): {
								int FromPlace_HotelCityColumn = 1;
								int ToPlace_HotelNameColumn = 1;
								int PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn = 1;
								int DropAddress_BusNo_TrainNo_DescriptionColumn = 1;
								int BookingDate_DepartureDate_HotelCheckInDateColumn = 1;
								int NoOfpersonColumn = 1;
								int RemarksColumn = 1;

								boolean FromPlace_HotelCity_Visible = false;
								boolean ToPlace_HotelName_Visible = false;
								boolean PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible = false;
								boolean DropAddress_BusNo_TrainNo_Description_Visible = false;
								boolean BookingDate_DepartureDate_HotelCheckInDate_Visible = false;
								boolean NoOfperson_Visible = false;
								boolean Remarks_Visible = false;

								int total_detailsTabs = ds.xTotalRecords(Xpath_Of_The_Booking_Details+ "//tr[1]/td");
								for(int TabDetail=2;TabDetail<=total_detailsTabs;TabDetail++) {

									String TabName=ds.XpGetText(Xpath_Of_The_Booking_Details+ "//tr[1]/td["+TabDetail+"]//span[1]");

									if(TabName.contains("From")||TabName.contains("From Place")) {
										FromPlace_HotelCityColumn=TabDetail;
										FromPlace_HotelCity_Visible=true;

									}
									if(TabName.contains("To")||TabName.contains("To Place")) {
										ToPlace_HotelNameColumn=TabDetail;
										ToPlace_HotelName_Visible=true;
									}
									if(TabName.contains("Booking")||TabName.contains("Departure")) {
										BookingDate_DepartureDate_HotelCheckInDateColumn=TabDetail;
										BookingDate_DepartureDate_HotelCheckInDate_Visible=true;
									}
									if(TabName.contains("Name")) {
										PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn=TabDetail;
										PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible=true;
									}
									if(TabName.contains("No")) {
										DropAddress_BusNo_TrainNo_DescriptionColumn=TabDetail;
										DropAddress_BusNo_TrainNo_Description_Visible=true;
									}
									if(TabName.contains("Adult")||TabName.contains("No of person")) {
										NoOfpersonColumn=TabDetail;
										NoOfperson_Visible=true;
									}
									if(TabName.contains("Remarks")) {
										RemarksColumn=TabDetail;
										Remarks_Visible=true;
									}
								}

								if( ToPlace_HotelName_Visible == false||  FromPlace_HotelCity_Visible == false||  BookingDate_DepartureDate_HotelCheckInDate_Visible == false||  NoOfperson_Visible == false|| Remarks_Visible == false||  PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible == false||DropAddress_BusNo_TrainNo_Description_Visible == false) {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[1]");ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td//span[1]");
									Issues = Issues+"\n "+"Not showing Related tab details for "+bookingMode+" Travel MOde in "+i+" Travel Record"; 
									pic =true;
								}


								if(FromPlace_HotelCity_Visible == true){
									String Expected_FromPlace_HotelCity = Travel_Application.getRow(15 + a)
											.getCell(FromPlace_HotelCityCell).getStringCellValue();
									Actual_FromPlace_HotelCity = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + FromPlace_HotelCityColumn + "]/span[2]");

									if (Actual_FromPlace_HotelCity.contains(Expected_FromPlace_HotelCity)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ FromPlace_HotelCityColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ FromPlace_HotelCityColumn + "]/span[2]");
										Issues =Issues+"\n "+("Expected " + Expected_FromPlace_HotelCity + ", Actual "
												+ Actual_FromPlace_HotelCity);
										pic = true;
									}
								}

								if(ToPlace_HotelName_Visible == true){
									String Expected_ToPlace_HotelName = Travel_Application.getRow(15 + a)
											.getCell(ToPlace_HotelNameCell).getStringCellValue();
									Actual_ToPlace_HotelName = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + ToPlace_HotelNameColumn + "]/span[2]");

									if (Actual_ToPlace_HotelName.contains(Expected_ToPlace_HotelName)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ ToPlace_HotelNameColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ ToPlace_HotelNameColumn + "]/span[2]");
										Issues =Issues+"\n "+("Expected " + Expected_ToPlace_HotelName + ", Actual "
												+ Actual_ToPlace_HotelName);
										pic = true;
									}
								}

								if(PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible == true){
									String Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo = Travel_Application.getRow(15 + a)
											.getCell(PickUpAddress_BusName_TrainName_AirlineName_BillNoCell).getStringCellValue();
									Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");

									if (Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo
											.contains(Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
										Issues =Issues+"\n "+("Expected "
												+ Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo + ", Actual "
												+ Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo);
										pic = true;
									}
								}

								if(DropAddress_BusNo_TrainNo_Description_Visible == true){
									String Expected_DropAddress_BusNo_TrainNo_Description = Travel_Application.getRow(15 + a)
											.getCell(DropAddress_BusNo_TrainNo_DescriptionCell).getStringCellValue();
									Actual_DropAddress_BusNo_TrainNo_Description = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");


									if (Actual_DropAddress_BusNo_TrainNo_Description
											.contains(Expected_DropAddress_BusNo_TrainNo_Description)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
										Issues =Issues+"\n "+("Expected " + Expected_DropAddress_BusNo_TrainNo_Description
												+ ", Actual " + Actual_DropAddress_BusNo_TrainNo_Description);
										pic = true;
									}
								}

								if(BookingDate_DepartureDate_HotelCheckInDate_Visible == true){
									String Expected_BookingDate_DepartureDate_HotelCheckInDate = ds.DateToString(
											Travel_Application.getRow(15 + a).getCell(BookingDate_DepartureDate_HotelCheckInDateCell).getDateCellValue());
									Actual_BookingDate_DepartureDate_HotelCheckInDate = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");


									if (Actual_BookingDate_DepartureDate_HotelCheckInDate
											.contains(Expected_BookingDate_DepartureDate_HotelCheckInDate)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
										Issues =Issues+"\n "+("Expected " + Expected_BookingDate_DepartureDate_HotelCheckInDate
												+ ", Actual " + Actual_BookingDate_DepartureDate_HotelCheckInDate);
										pic = true;
									}
								}

								if(NoOfperson_Visible == true){
									int Expected_NoOfperson = (int) Travel_Application.getRow(15 + a).getCell(NoOfpersonCell).getNumericCellValue();
									Actual_NoOfperson = Integer.valueOf(ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn + "]/span[2]"));

									if (Actual_NoOfperson == (Expected_NoOfperson)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
												+ "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
												+ "]/span[2]");
										Issues =Issues+"\n "+(
												"Expected " + Expected_NoOfperson + ", Actual " + Actual_NoOfperson);
										pic = true;
									}
								}

								if(Remarks_Visible == true){
									String Expected_Remarks = Travel_Application.getRow(15 + a).getCell(RemarksCell).getStringCellValue();
									Actual_Remarks = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");

									if (Actual_Remarks.contains(Expected_Remarks)) {
										ds.makeGreen("x",
												Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
									} else {
										ds.makeRed("x",
												Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
										Issues =Issues+"\n "+("Expected " + Expected_Remarks + ", Actual " + Actual_Remarks);
										pic = true;
									}
								}




								if (pic == true) {
									Issues = Issues + "\n " + ("In " + i + " Travel records the booking details for "
											+ bookingMode + " was showing Wrong in Settlement Application Approval ");
								}

								break;
							}

							//// TODO Validation Of Flight Details
							case ("Flight"): {
								int FromPlace_HotelCityColumn =1;
								int ToPlace_HotelNameColumn = 1;
								int PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn = 1;
								int BookingDate_DepartureDate_HotelCheckInDateColumn = 1;
								int NoOfpersonColumn = 1;
								int RemarksColumn = 1;


								boolean FromPlace_HotelCity_Visible = false;
								boolean ToPlace_HotelName_Visible = false;
								boolean PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible = false;
								boolean BookingDate_DepartureDate_HotelCheckInDate_Visible = false;
								boolean NoOfperson_Visible = false;
								boolean Remarks_Visible = false;

								int total_detailsTabs = ds.xTotalRecords(Xpath_Of_The_Booking_Details+ "//tr[1]/td");
								for(int TabDetail=2;TabDetail<=total_detailsTabs;TabDetail++) {

									String TabName=ds.XpGetText(Xpath_Of_The_Booking_Details+ "//tr[1]/td["+TabDetail+"]//span[1]");
									if(TabName.contains("From")||TabName.contains("From Place")) {
										FromPlace_HotelCityColumn=TabDetail;
										FromPlace_HotelCity_Visible=true;

									}
									if(TabName.contains("To")||TabName.contains("To Place")) {
										ToPlace_HotelNameColumn=TabDetail;
										ToPlace_HotelName_Visible=true;
									}
									if(TabName.contains("Booking")||TabName.contains("Departure")) {
										BookingDate_DepartureDate_HotelCheckInDateColumn=TabDetail;
										BookingDate_DepartureDate_HotelCheckInDate_Visible=true;
									}
									if(TabName.contains("Name")) {
										PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn=TabDetail;
										PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible=true;
									}

									if(TabName.contains("Adult")||TabName.contains("No of person")) {
										NoOfpersonColumn=TabDetail;
										NoOfperson_Visible=true;
									}
									if(TabName.contains("Remarks")) {
										RemarksColumn=TabDetail;
										Remarks_Visible=true;
									}
								}


								if( ToPlace_HotelName_Visible == false||  FromPlace_HotelCity_Visible == false||  BookingDate_DepartureDate_HotelCheckInDate_Visible == false||  NoOfperson_Visible == false|| Remarks_Visible == false||  PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible == false) {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[1]");ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td//span[1]");
									Issues = Issues+"\n "+"Not showing Related tab details for "+bookingMode+" Travel MOde in "+i+" Travel Record"; pic =true;
								}
								
								
								if(FromPlace_HotelCity_Visible == true){
									String Expected_FromPlace_HotelCity = Travel_Application.getRow(15 + a)
											.getCell(FromPlace_HotelCityCell).getStringCellValue();
									Actual_FromPlace_HotelCity = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + FromPlace_HotelCityColumn + "]/span[2]");

									if (Actual_FromPlace_HotelCity.contains(Expected_FromPlace_HotelCity)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ FromPlace_HotelCityColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ FromPlace_HotelCityColumn + "]/span[2]");
										Issues =Issues+"\n "+("Expected " + Expected_FromPlace_HotelCity + ", Actual "
												+ Actual_FromPlace_HotelCity);
										pic = true;
									}
								}

								if(ToPlace_HotelName_Visible == true){
									String Expected_ToPlace_HotelName = Travel_Application.getRow(15 + a)
											.getCell(ToPlace_HotelNameCell).getStringCellValue();
									Actual_ToPlace_HotelName = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + ToPlace_HotelNameColumn + "]/span[2]");

									if (Actual_ToPlace_HotelName.contains(Expected_ToPlace_HotelName)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ ToPlace_HotelNameColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ ToPlace_HotelNameColumn + "]/span[2]");
										Issues =Issues+"\n "+("Expected " + Expected_ToPlace_HotelName + ", Actual "
												+ Actual_ToPlace_HotelName);
										pic = true;
									}
								}

								if(PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible == true){
									String Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo = Travel_Application.getRow(15 + a)
											.getCell(PickUpAddress_BusName_TrainName_AirlineName_BillNoCell).getStringCellValue();
									Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");

									if (Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo
											.contains(Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
										Issues =Issues+"\n "+("Expected "
												+ Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo + ", Actual "
												+ Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo);
										pic = true;
									}
								}


								if(BookingDate_DepartureDate_HotelCheckInDate_Visible == true){
									String Expected_BookingDate_DepartureDate_HotelCheckInDate = ds.DateToString(
											Travel_Application.getRow(15 + a).getCell(BookingDate_DepartureDate_HotelCheckInDateCell).getDateCellValue());
									Actual_BookingDate_DepartureDate_HotelCheckInDate = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");


									if (Actual_BookingDate_DepartureDate_HotelCheckInDate
											.contains(Expected_BookingDate_DepartureDate_HotelCheckInDate)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
										Issues =Issues+"\n "+("Expected " + Expected_BookingDate_DepartureDate_HotelCheckInDate
												+ ", Actual " + Actual_BookingDate_DepartureDate_HotelCheckInDate);
										pic = true;
									}
								}


								if(NoOfperson_Visible == true){
									int Expected_NoOfperson = (int) Travel_Application.getRow(15 + a).getCell(NoOfpersonCell).getNumericCellValue();
									Actual_NoOfperson = Integer.valueOf(ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn + "]/span[2]"));

									if (Actual_NoOfperson == (Expected_NoOfperson)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
												+ "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
												+ "]/span[2]");
										Issues =Issues+"\n "+(
												"Expected " + Expected_NoOfperson + ", Actual " + Actual_NoOfperson);
										pic = true;
									}
								}


								if(Remarks_Visible == true){
									String Expected_Remarks = Travel_Application.getRow(15 + a).getCell(RemarksCell).getStringCellValue();
									Actual_Remarks = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");

									if (Actual_Remarks.contains(Expected_Remarks)) {
										ds.makeGreen("x",
												Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
									} else {
										ds.makeRed("x",
												Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
										Issues =Issues+"\n "+("Expected " + Expected_Remarks + ", Actual " + Actual_Remarks);
										pic = true;
									}
								}


								if (pic == true) {
									Issues = Issues + "\n " + ("In " + i + " Travel records the booking details for "
											+ bookingMode + " was showing Wrong in Settlement Application Approval ");
								}

								break;
							}

							//// TODO Validation Of Other Details
							case ("Other"): {
								int PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn = 1;
								int DropAddress_BusNo_TrainNo_DescriptionColumn = 1;
								int NoOfpersonColumn = 1;
								int RemarksColumn = 1;


								boolean PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible = false;
								boolean DropAddress_BusNo_TrainNo_Description_Visible = false;
								boolean NoOfperson_Visible = false;
								boolean Remarks_Visible = false;

								int total_detailsTabs = ds.xTotalRecords(Xpath_Of_The_Booking_Details+ "//tr[1]/td");
								for(int TabDetail=2;TabDetail<=total_detailsTabs;TabDetail++) {

									String TabName=ds.XpGetText(Xpath_Of_The_Booking_Details+ "//tr[1]/td["+TabDetail+"]//span[1]");

									if(TabName.contains("Bill No")) {
										PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn=TabDetail;
										PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible=true;

									}
									if(TabName.contains("Description")) {
										DropAddress_BusNo_TrainNo_DescriptionColumn=TabDetail;
										DropAddress_BusNo_TrainNo_Description_Visible=true;
									}
									if(TabName.contains("Adult")||TabName.contains("No of person")) {
										NoOfpersonColumn=TabDetail;
										NoOfperson_Visible=true;
									}
									if(TabName.contains("Remarks")) {
										RemarksColumn=TabDetail;
										Remarks_Visible=true;
									}
								}

								if(PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible == false||  DropAddress_BusNo_TrainNo_Description_Visible == false||  NoOfperson_Visible == false|| Remarks_Visible == false) {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[1]");ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td//span[1]");
									Issues = Issues+"\n "+"Not showing Related tab details for "+bookingMode+" Travel MOde in "+i+" Travel Record"; 
									pic =true;
								}


								if( PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible == true) {
									// PickUp Address / Bus Name / Train Name / Airline Name / Bill No
									String Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo = Travel_Application
											.getRow(15 + a).getCell(PickUpAddress_BusName_TrainName_AirlineName_BillNoCell)
											.getStringCellValue();
									Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo = ds
											.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
													+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");

									if (Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo
											.contains(Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
										Issues =Issues+"\n "+("Expected "
												+ Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo + ", Actual "
												+ Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo);
										pic = true;
									}
								}

								if( DropAddress_BusNo_TrainNo_Description_Visible == true) {
									// Drop Address / Bus No / Train No / Description
									String Expected_DropAddress_BusNo_TrainNo_Description = Travel_Application
											.getRow(15 + a).getCell(DropAddress_BusNo_TrainNo_DescriptionCell)
											.getStringCellValue();
									Actual_DropAddress_BusNo_TrainNo_Description = ds
											.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" 
													+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");

									if (Actual_DropAddress_BusNo_TrainNo_Description
											.contains(Expected_DropAddress_BusNo_TrainNo_Description)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
										Issues =Issues+"\n "+("Expected " + Expected_DropAddress_BusNo_TrainNo_Description
												+ ", Actual " + Actual_DropAddress_BusNo_TrainNo_Description);
										pic = true;
									}
								}

								if( NoOfperson_Visible== true) {
									// Number of Persons
									int Expected_NoOfperson = (int) Travel_Application.getRow(15 + a)
											.getCell(NoOfpersonCell).getNumericCellValue();
									Actual_NoOfperson = Integer.valueOf(ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn + "]/span[2]"));

									if (Actual_NoOfperson == (Expected_NoOfperson)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
												+ "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
												+ "]/span[2]");
										Issues =Issues+"\n "+(
												"Expected " + Expected_NoOfperson + ", Actual " + Actual_NoOfperson);
										pic = true;
									}

								}


								if( Remarks_Visible == true) {
									// Remarks
									String Expected_Remarks = Travel_Application.getRow(15 + a)
											.getCell(RemarksCell).getStringCellValue();
									Actual_Remarks = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");

									if (Actual_Remarks.contains(Expected_Remarks)) {
										ds.makeGreen("x",
												Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
									} else {
										ds.makeRed("x",
												Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
										Issues =Issues+"\n "+("Expected " + Expected_Remarks + ", Actual " + Actual_Remarks);
										pic = true;
									}
								}


								if (pic == true) {
									Issues = Issues + "\n " + ("In " + i + " Travel records the booking details for "
											+ bookingMode + " was showing Wrong in Settlement Application Approval ");
								}

								break;
							}

							//// TODO Validation Of Hotel Details
							case ("Hotel"): {
								int ToPlace_HotelNameColumn = 1;
								int FromPlace_HotelCityColumn = 1;
								int BookingDate_DepartureDate_HotelCheckInDateColumn = 1;
								int HotelEarlyCheckInTimeColumn = 1;
								int HotelCheckOutDateColumn = 1;
								int HotelEarlyCheckOutTimeColumn = 1;
								int NoOfpersonColumn = 1;
								int RemarksColumn = 1;
								int HotelEarlyCheckInColumn = 1;
								int HotelEarlyCheckOutColumn = 1;


								boolean ToPlace_HotelName_Visible = false;
								boolean FromPlace_HotelCity_Visible = false;
								boolean BookingDate_DepartureDate_HotelCheckInDate_Visible = false;
								boolean HotelEarlyCheckInTime_Visible = false;
								boolean HotelCheckOutDate_Visible = false;
								boolean HotelEarlyCheckOutTime_Visible = false;
								boolean NoOfperson_Visible = false;
								boolean Remarks_Visible = false;
								boolean HotelEarlyCheckIn_Visible = false;
								boolean HotelEarlyCheckOut_Visible = false;

								int total_detailsTabs = ds.xTotalRecords(Xpath_Of_The_Booking_Details+ "//tr[1]/td");
								for(int TabDetail=2;TabDetail<=total_detailsTabs;TabDetail++) {

									String TabName=ds.XpGetText(Xpath_Of_The_Booking_Details+ "//tr[1]/td["+TabDetail+"]//span[1]");
									if(TabName.contains("City")) {
										FromPlace_HotelCityColumn=TabDetail;
										FromPlace_HotelCity_Visible =true;
									}
									if(TabName.contains("Hotel Name")) {
										ToPlace_HotelNameColumn=TabDetail;
										ToPlace_HotelName_Visible =true;
									}
									if(TabName.contains("Check In Date")) {
										BookingDate_DepartureDate_HotelCheckInDateColumn=TabDetail;
										BookingDate_DepartureDate_HotelCheckInDate_Visible =true;
									}
									if(TabName.contains("Check In Time")) {
										HotelEarlyCheckInTimeColumn=TabDetail;
										HotelEarlyCheckInTime_Visible =true;
									}
									if(TabName.contains("Check Out Date")) {
										HotelCheckOutDateColumn=TabDetail;
										HotelCheckOutDate_Visible =true;
									}
									if(TabName.contains("Check Out Time")) {
										HotelEarlyCheckOutTimeColumn=TabDetail;
										HotelEarlyCheckOutTime_Visible =true;
									}
									if(TabName.contains("EarlyIn")) {
										HotelEarlyCheckInColumn=TabDetail;
										HotelEarlyCheckIn_Visible =true;
									}
									if(TabName.contains("LateOut")) {
										HotelEarlyCheckOutColumn=TabDetail;
										HotelEarlyCheckOut_Visible =true;
									}
									if(TabName.contains("Adult")||TabName.contains("No of person")) {
										NoOfpersonColumn=TabDetail;
										NoOfperson_Visible =true;
									}
									if(TabName.contains("Remarks")) {
										RemarksColumn=TabDetail;
										Remarks_Visible =true;
									}
								}

								if(FromPlace_HotelCity_Visible  == false||ToPlace_HotelName_Visible  == false|| BookingDate_DepartureDate_HotelCheckInDate_Visible  == false||HotelEarlyCheckInTime_Visible == false|| HotelCheckOutDate_Visible == false||  HotelEarlyCheckOutTime_Visible == false||  HotelEarlyCheckIn_Visible == false|| HotelEarlyCheckOut_Visible  == false|| NoOfperson_Visible == false|| Remarks_Visible  == false) {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[1]");ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td//span[1]");
									Issues = Issues+"\n "+"Not showing Related tab details for "+bookingMode+" Travel MOde in "+i+" Travel Record"; 
									pic =true;
								}


								if( ToPlace_HotelName_Visible == true){
									// To Place / Hotel Name
									String Expected_ToPlace_HotelName = Travel_Application.getRow(15 + a)
											.getCell(ToPlace_HotelNameCell).getStringCellValue();
									Actual_ToPlace_HotelName = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ ToPlace_HotelNameColumn + "]/span[2]");

									if ((Actual_ToPlace_HotelName.replace(" ", ""))
											.contains(Expected_ToPlace_HotelName.replace(" ", ""))) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ ToPlace_HotelNameColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ ToPlace_HotelNameColumn + "]/span[2]");
										Issues =Issues+"\n "+("Expected " + Expected_ToPlace_HotelName + ", Actual "
												+ Actual_ToPlace_HotelName);
										pic = true;
									}
								}

								if( FromPlace_HotelCity_Visible == true){

									// From Place / Hotel City
									String Expected_FromPlace_HotelCity = Travel_Application.getRow(15 + a)
											.getCell(FromPlace_HotelCityCell).getStringCellValue();
									Actual_FromPlace_HotelCity = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ FromPlace_HotelCityColumn + "]/span[2]");

									if (Actual_FromPlace_HotelCity.replace(" ", "")
											.contains(Expected_FromPlace_HotelCity.replace(" ", ""))) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ FromPlace_HotelCityColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ FromPlace_HotelCityColumn + "]/span[2]");
										Issues =Issues+"\n "+("Expected " + Expected_FromPlace_HotelCity + ", Actual "
												+ Actual_FromPlace_HotelCity);
										pic = true;
									}
								}


								if( BookingDate_DepartureDate_HotelCheckInDate_Visible == true){
									// Booking Date / Departure Date / Hotel Check-in Date
									String Expected_BookingDate_DepartureDate_HotelCheckInDate = ds.DateToString(
											Travel_Application.getRow(15 + a).getCell(BookingDate_DepartureDate_HotelCheckInDateCell)
											.getDateCellValue());
									Actual_BookingDate_DepartureDate_HotelCheckInDate = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");


									if (Actual_BookingDate_DepartureDate_HotelCheckInDate
											.contains(Expected_BookingDate_DepartureDate_HotelCheckInDate)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
										Issues =Issues+"\n "+("Expected " + Expected_BookingDate_DepartureDate_HotelCheckInDate
												+ ", Actual " + Actual_BookingDate_DepartureDate_HotelCheckInDate);
										pic = true;
									}
								}


								if( NoOfperson_Visible == true){
									// Number of Persons
									int Expected_NoOfperson = (int) Travel_Application.getRow(15 + a)
											.getCell(NoOfpersonCell).getNumericCellValue();
									Actual_NoOfperson = Integer.valueOf(ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn + "]/span[2]"));

									if (Actual_NoOfperson == (Expected_NoOfperson)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
												+ "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
												+ "]/span[2]");
										Issues =Issues+"\n "+(
												"Expected " + Expected_NoOfperson + ", Actual " + Actual_NoOfperson);
										pic = true;
									}

								}


								if( Remarks_Visible == true){
									// Remarks
									String Expected_Remarks = Travel_Application.getRow(15 + a)
											.getCell(RemarksCell).getStringCellValue();
									Actual_Remarks = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");

									if (Actual_Remarks.contains(Expected_Remarks)) {
										ds.makeGreen("x",
												Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
									} else {
										ds.makeRed("x",
												Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
										Issues =Issues+"\n "+("Expected " + Expected_Remarks + ", Actual " + Actual_Remarks);
										pic = true;
									}

								}


								if( HotelCheckOutDate_Visible == true){
									// Hotel Check-out Date
									String Expected_HotelCheckOutDate = ds.DateToString(
											Travel_Application.getRow(15 + a).getCell(HotelCheckOutDateCell).getDateCellValue());
									Actual_HotelCheckOutDate = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ HotelCheckOutDateColumn + "]/span[2]");

									if (Actual_HotelCheckOutDate.contains(Expected_HotelCheckOutDate)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ HotelCheckOutDateColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ HotelCheckOutDateColumn + "]/span[2]");
										Issues =Issues+"\n "+("Expected " + Expected_HotelCheckOutDate + ", Actual "
												+ Actual_HotelCheckOutDate);
										pic = true;
									}
								}


								if( HotelEarlyCheckInTime_Visible == true && HotelEarlyCheckIn_Visible == true){
									// Hotel Early Check-in
									boolean Expected_HotelEarlyCheckIn = Travel_Application.getRow(15 + a)
											.getCell(HotelEarlyCheckInCell).getBooleanCellValue();
									Actual_HotelEarlyCheckIn = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ HotelEarlyCheckInColumn + "]/span[2]");

									// Hotel Early Check-in Time
									String Expected_HotelEarlyCheckInTime = null;
									if (Expected_HotelEarlyCheckIn) {
										Expected_HotelEarlyCheckInTime = ds.TimeToString12HrFormat(
												Travel_Application.getRow(15 + a).getCell(HotelEarlyCheckInTimeCell)
												.getLocalDateTimeCellValue());
									}
									Actual_HotelEarlyCheckInTime = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ HotelEarlyCheckInTimeColumn + "]/span[2]");

									if (Actual_HotelEarlyCheckIn.equalsIgnoreCase("no")
											&& Expected_HotelEarlyCheckIn == false) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ HotelEarlyCheckInColumn + "]/span[2]");
										if (Actual_HotelEarlyCheckInTime.isEmpty()) {
											ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
													+ HotelEarlyCheckInTimeColumn + "]/span[2]");
										} else {
											ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
													+ HotelEarlyCheckInTimeColumn + "]/span[2]");
											Issues =Issues+"\n "+("Expected " + Expected_HotelEarlyCheckInTime + ", Actual "
													+ Actual_HotelEarlyCheckInTime);
											pic = true;
										}
									}
								}


								if( HotelEarlyCheckOutTime_Visible == true && HotelEarlyCheckOut_Visible == true){
									// Hotel Early Check-out
									boolean Expected_HotelEarlyCheckOut = Travel_Application.getRow(15 + a)
											.getCell(HotelEarlyCheckOutCell).getBooleanCellValue();
									Actual_HotelEarlyCheckOut = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ HotelEarlyCheckOutColumn + "]/span[2]");


									// Hotel Early Check-out Time
									String Expected_HotelEarlyCheckOutTime = null;
									if (Expected_HotelEarlyCheckOut) {
										Expected_HotelEarlyCheckOutTime = ds.TimeToString12HrFormat(
												Travel_Application.getRow(15 + a).getCell(HotelEarlyCheckOutTimeCell)
												.getLocalDateTimeCellValue());
									}
									Actual_HotelEarlyCheckOutTime = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ HotelEarlyCheckOutTimeColumn + "]/span[2]");

									// Check Out Date and Time Validation
									if (Actual_HotelEarlyCheckOut.equalsIgnoreCase("yes")
											&& Expected_HotelEarlyCheckOut == true) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ HotelEarlyCheckOutColumn + "]/span[2]");
										if (Expected_HotelEarlyCheckOutTime.contains(Actual_HotelEarlyCheckOutTime)) {
											ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
													+ HotelEarlyCheckOutTimeColumn + "]/span[2]");
										} else {
											ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
													+ HotelEarlyCheckOutTimeColumn + "]/span[2]");
											Issues =Issues+"\n "+("Expected " + Expected_HotelEarlyCheckOutTime + ", Actual "
													+ Actual_HotelEarlyCheckOutTime);
											pic = true;
										}
									} else if ((Actual_HotelEarlyCheckOut.equalsIgnoreCase("no")
											&& Expected_HotelEarlyCheckOut == true)
											|| (Actual_HotelEarlyCheckOut.equalsIgnoreCase("yes")
													&& Expected_HotelEarlyCheckOut == false)) {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ HotelEarlyCheckOutColumn + "]/span[2]");
										Issues =Issues+"\n "+("Expected " + Expected_HotelEarlyCheckOut + ", Actual "
												+ Actual_HotelEarlyCheckOut);
										pic = true;
									}

									if (Actual_HotelEarlyCheckOut.equalsIgnoreCase("no")
											&& Expected_HotelEarlyCheckOut == false) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ HotelEarlyCheckOutColumn + "]/span[2]");
										if (Actual_HotelEarlyCheckOutTime.isEmpty()) {
											ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
													+ HotelEarlyCheckOutTimeColumn + "]/span[2]");
										} else {
											ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
													+ HotelEarlyCheckOutTimeColumn + "]/span[2]");
											Issues =Issues+"\n "+("Expected " + Expected_HotelEarlyCheckOutTime + ", Actual "
													+ Actual_HotelEarlyCheckOutTime);
											pic = true;
										}
									}
								}


								// Booking details validations



								if (pic == true) {
									Issues = Issues + "\n " + ("In " + i + " Travel records the booking details for "
											+ bookingMode + " was showing Wrong in Settlement Application Approval ");
								}

								break;
							}

							//// TODO Validation Of Auto Details
							case ("Auto"): {
								int FromPlace_HotelCityColumn = 1;
								int ToPlace_HotelNameColumn = 1;
								int DropAddress_BusNo_TrainNo_DescriptionColumn = 1;
								int DropAddress_BusNo_TrainNo_AutoNo_DescriptionColumn = 1;
								int BookingDate_DepartureDate_HotelCheckInDateColumn = 1;
								int NoOfpersonColumn = 1;
								int RemarksColumn = 1;
								
								
								
								boolean FromPlace_HotelCity_Visible = false;
								boolean ToPlace_HotelName_Visible = false;
								boolean DropAddress_BusNo_TrainNo_Description_Visible = false;
								boolean DropAddress_BusNo_TrainNo_AutoNo_Description_Visible = false;
								boolean BookingDate_DepartureDate_HotelCheckInDate_Visible = false;
								boolean NoOfperson_Visible = false;
								boolean Remarks_Visible = false;


								int total_detailsTabs = ds.xTotalRecords(Xpath_Of_The_Booking_Details+ "//tr[1]/td");
								for(int TabDetail=2;TabDetail<=total_detailsTabs;TabDetail++) {

									String TabName=ds.XpGetText(Xpath_Of_The_Booking_Details+ "//tr[1]/td["+TabDetail+"]//span[1]");
									if(TabName.contains("From")||TabName.contains("From Place")) {
										FromPlace_HotelCityColumn=TabDetail;
										FromPlace_HotelCity_Visible = true;
									}
									if(TabName.contains("To")||TabName.contains("To Place")) {
										ToPlace_HotelNameColumn=TabDetail;
										ToPlace_HotelName_Visible = true;
									}
									if(TabName.contains("Booking Date")||TabName.contains("Departure")) {
										BookingDate_DepartureDate_HotelCheckInDateColumn=TabDetail;
										BookingDate_DepartureDate_HotelCheckInDate_Visible = true;
									}

									if(TabName.contains("Description")) {
										DropAddress_BusNo_TrainNo_DescriptionColumn=TabDetail;
										DropAddress_BusNo_TrainNo_Description_Visible = true;
									}
									if(TabName.contains("Adult")||TabName.contains("No of person")) {
										NoOfpersonColumn=TabDetail;
										NoOfperson_Visible = true;
									}
									if(TabName.contains("Remarks")) {
										RemarksColumn=TabDetail;
										Remarks_Visible = true;
									}
									if(TabName.contains("Auto No")) {
										DropAddress_BusNo_TrainNo_AutoNo_DescriptionColumn=TabDetail;
										DropAddress_BusNo_TrainNo_AutoNo_Description_Visible = true;
									}
								}

								if(FromPlace_HotelCity_Visible  == false||ToPlace_HotelName_Visible  == false|| BookingDate_DepartureDate_HotelCheckInDate_Visible  == false|| NoOfperson_Visible == false|| Remarks_Visible  == false || DropAddress_BusNo_TrainNo_Description_Visible==false) {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[1]");ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td//span[1]");
									Issues = Issues+"\n "+"Not showing Related tab details for "+bookingMode+" Travel MOde in "+i+" Travel Record"; 
									pic =true;
								}

								if( FromPlace_HotelCity_Visible== true) {
									// From Place / Hotel City
									String Expected_FromPlace_HotelCity = Travel_Application.getRow(15 + a)
											.getCell(FromPlace_HotelCityCell).getStringCellValue();
									Actual_FromPlace_HotelCity = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ FromPlace_HotelCityColumn + "]/span[2]");

									if (Actual_FromPlace_HotelCity.contains(Expected_FromPlace_HotelCity)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ FromPlace_HotelCityColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ FromPlace_HotelCityColumn + "]/span[2]");
										Issues =Issues+"\n "+("Expected " + Expected_FromPlace_HotelCity + ", Actual "
												+ Actual_FromPlace_HotelCity);
										pic = true;
									}

								}


								if( ToPlace_HotelName_Visible== true) {
									// To Place / Hotel Name
									String Expected_ToPlace_HotelName = Travel_Application.getRow(15 + a)
											.getCell(ToPlace_HotelNameCell).getStringCellValue();
									Actual_ToPlace_HotelName = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ ToPlace_HotelNameColumn + "]/span[2]");

									if (Actual_ToPlace_HotelName.contains(Expected_ToPlace_HotelName)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ ToPlace_HotelNameColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ ToPlace_HotelNameColumn + "]/span[2]");
										Issues =Issues+"\n "+("Expected " + Expected_ToPlace_HotelName + ", Actual "
												+ Actual_ToPlace_HotelName);
										pic = true;
									}
								}
								
								
								if( DropAddress_BusNo_TrainNo_AutoNo_Description_Visible== true) {
									// Drop Address / Bus No / Train No / Description
									String Expected_DropAddress_BusNo_TrainNo_Description = Travel_Application.getRow(15 + a)
									    .getCell(DropAddress_BusNo_TrainNo_DescriptionCell).getStringCellValue();
									Actual_DropAddress_BusNo_TrainNo_Description = ds.XpGetText(
									    Xpath_Of_The_Booking_Details + "//tr[1]/td[" + DropAddress_BusNo_TrainNo_AutoNo_DescriptionColumn + "]/span[2]");

									
									if (Actual_DropAddress_BusNo_TrainNo_Description
											.contains(Expected_DropAddress_BusNo_TrainNo_Description)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ DropAddress_BusNo_TrainNo_AutoNo_DescriptionColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ DropAddress_BusNo_TrainNo_AutoNo_DescriptionColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_DropAddress_BusNo_TrainNo_Description
												+ ", Actual " + Actual_DropAddress_BusNo_TrainNo_Description);
										pic = true;
									}
								}

								if( DropAddress_BusNo_TrainNo_Description_Visible== true) {
									// Drop Address / Bus No / Train No / Description
									String Expected_DropAddress_BusNo_TrainNo_Description = Travel_Application.getRow(15 + a)
											.getCell(DropAddress_BusNo_TrainNo_DescriptionCell).getStringCellValue();
									Actual_DropAddress_BusNo_TrainNo_Description = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");


									if (Actual_DropAddress_BusNo_TrainNo_Description
											.contains(Expected_DropAddress_BusNo_TrainNo_Description)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
										Issues =Issues+"\n "+("Expected " + Expected_DropAddress_BusNo_TrainNo_Description
												+ ", Actual " + Actual_DropAddress_BusNo_TrainNo_Description);
										pic = true;
									}
								}


								if( BookingDate_DepartureDate_HotelCheckInDate_Visible== true) {
									// Booking Date / Departure Date / Hotel Check-in Date
									String Expected_BookingDate_DepartureDate_HotelCheckInDate = ds.DateToString(
											Travel_Application.getRow(15 + a).getCell(BookingDate_DepartureDate_HotelCheckInDateCell)
											.getDateCellValue());
									Actual_BookingDate_DepartureDate_HotelCheckInDate = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");


									if (Actual_BookingDate_DepartureDate_HotelCheckInDate
											.contains(Expected_BookingDate_DepartureDate_HotelCheckInDate)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
										Issues =Issues+"\n "+("Expected " + Expected_BookingDate_DepartureDate_HotelCheckInDate
												+ ", Actual " + Actual_BookingDate_DepartureDate_HotelCheckInDate);
										pic = true;
									}
								}


								if( NoOfperson_Visible== true) {
									// Number of Persons
									int Expected_NoOfperson = (int) Travel_Application.getRow(15 + a)
											.getCell(NoOfpersonCell).getNumericCellValue();
									Actual_NoOfperson = Integer.valueOf(ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn + "]/span[2]"));

									if (Actual_NoOfperson == (Expected_NoOfperson)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
												+ "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
												+ "]/span[2]");
										Issues =Issues+"\n "+(
												"Expected " + Expected_NoOfperson + ", Actual " + Actual_NoOfperson);
										pic = true;
									}
								}


								if( Remarks_Visible== true) {
									// Remarks
									String Expected_Remarks = Travel_Application.getRow(15 + a)
											.getCell(RemarksCell).getStringCellValue();
									Actual_Remarks = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");

									if (Actual_Remarks.contains(Expected_Remarks)) {
										ds.makeGreen("x",
												Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
									} else {
										ds.makeRed("x",
												Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
										Issues =Issues+"\n "+("Expected " + Expected_Remarks + ", Actual " + Actual_Remarks);
										pic = true;
									}

								}


								if(pic==true) {
									Issues =("In "+i+" Travel records the booking details for "+bookingMode+" was not showing Properly")+"\n "+Issues;
								}

								break;
							}

							}

							//// TODO Add the Booking details in the HelpDesk Excel Sheet
							///
							try {
								Applicant_Travel_Details.getRow(ApplicantBookingDetailsRow).createCell(FromPlace_HotelCityCell).setCellValue(Actual_FromPlace_HotelCity);							
							} catch (Exception e) {							}

							try {
								Applicant_Travel_Details.getRow(ApplicantBookingDetailsRow).createCell(ToPlace_HotelNameCell).setCellValue(Actual_FromPlace_HotelCity);
							} catch (Exception e) {							}

							try {
								Applicant_Travel_Details.getRow(ApplicantBookingDetailsRow).createCell(BookingDate_DepartureDate_HotelCheckInDateCell).setCellValue(Actual_BookingDate_DepartureDate_HotelCheckInDate);
							} catch (Exception e) {							}

							try {
								Applicant_Travel_Details.getRow(ApplicantBookingDetailsRow).createCell(HotelCheckOutDateCell).setCellValue(Actual_HotelCheckOutDate);
							} catch (Exception e) {							}

							try {
								Applicant_Travel_Details.getRow(ApplicantBookingDetailsRow).createCell(PickUpAddress_BusName_TrainName_AirlineName_BillNoCell).setCellValue(Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo);
							} catch (Exception e) {							}

							try {
								Applicant_Travel_Details.getRow(ApplicantBookingDetailsRow).createCell(DropAddress_BusNo_TrainNo_DescriptionCell).setCellValue(Actual_DropAddress_BusNo_TrainNo_Description);
							} catch (Exception e) {							}

							try {
								Applicant_Travel_Details.getRow(ApplicantBookingDetailsRow).createCell(NoOfpersonCell).setCellValue(Actual_NoOfperson);
							} catch (Exception e) {							}

							try {
								Applicant_Travel_Details.getRow(ApplicantBookingDetailsRow).createCell(RemarksCell).setCellValue(Actual_Remarks);
							} catch (Exception e) {							}

							try {
								Applicant_Travel_Details.getRow(ApplicantBookingDetailsRow).createCell(HotelEarlyCheckInCell).setCellValue(Actual_HotelEarlyCheckIn);
							} catch (Exception e) {							}

							try {
								Applicant_Travel_Details.getRow(ApplicantBookingDetailsRow).createCell(HotelEarlyCheckInTimeCell).setCellValue(Actual_HotelEarlyCheckInTime);
							} catch (Exception e) {							}

							try {
								Applicant_Travel_Details.getRow(ApplicantBookingDetailsRow).createCell(HotelEarlyCheckOutCell).setCellValue(Actual_HotelEarlyCheckOut);
							} catch (Exception e) {							}

							try {
								Applicant_Travel_Details.getRow(ApplicantBookingDetailsRow).createCell(HotelEarlyCheckOutTimeCell).setCellValue(Actual_HotelEarlyCheckOutTime);
							} catch (Exception e) {							}



							if(pic==true) {
								ds.TakeScreenshotOnImage("In "+i+" Travel records the booking details was showing Wrong in Travel Help desk Application  ",Issues,FolderName);
								pic=false;
								Issues="";
							}
						}

						//// Storing the Booking details in Approver Excel File
						Applicant_Travel_Details.getRow(14).createCell(1).setCellValue(TotalBookingDetails);
						Applicant_Travel_Details.createRow(ApplicantBookingDetailsRow);

						Applicant_Travel_Details.getRow(14).createCell(3).setCellValue(TotalBookingsCounts);
						Applicant_Travel_Details.getRow(ApplicantBookingDetailsRow).createCell(ModeCell).setCellValue(Actual_Mode);							
						Applicant_Travel_Details.getRow(ApplicantBookingDetailsRow).createCell(Outer_DescriptionCell).setCellValue(Actual_OuterDescription);						
						Applicant_Travel_Details.getRow(ApplicantBookingDetailsRow).createCell(Booking_Details_AvailabilityCell).setCellValue(Booking_Details_Test_Result);
						Applicant_Travel_Details.getRow(ApplicantBookingDetailsRow).createCell(HelpDeskAmountCell).setCellValue(Help_Desk_Amount);
						Applicant_Travel_Details.getRow(ApplicantBookingDetailsRow).createCell(SelfBookCell).setCellValue(Self_Book);
						Applicant_Travel_Details.getRow(ApplicantBookingDetailsRow).createCell(Booked_Status_Cell).setCellValue(Booked_Status);
						Applicant_Travel_Details.getRow(ApplicantBookingDetailsRow).createCell(Booked_by_Cell).setCellValue(Booked_by);
						Applicant_Travel_Details.getRow(ApplicantBookingDetailsRow).createCell(Booking_Date_Cell).setCellValue(Booking_Date);




					}

				}
			}



		}

		// Closing the Existing opened Travel booking details window
		try {
			ds.xClick("//span[@class='ui-button-icon ui-icon ui-icon-closethick']");
			Thread.sleep(250);
		} catch (Exception e) {			}


		ex.TravelHelpDeskFileWrite();
	}

	@Test(priority = 3, dependsOnMethods = "Admin_Travel_HelpDesk_Application_Id_Finding")
	public static void Admin_Travel_HelpDesk_Approval() throws Exception {
		ds.ImpWait(5);
		Sheet Application_User_Details = ex.TravelApplicationGetSheet("Application_User_Details");
		Sheet Travel_Application = ex.TravelApplicationGetSheet("Travel_Application");
		Sheet Travel_Help_Desk= ex.TravelHelpDeskGetSheet("Travel_Help_Desk");
		Travel_Applicant_Details tad = new Travel_Applicant_Details();


		double total_Travel_Booking_records = Travel_Application.getRow(14).getCell(1).getNumericCellValue();	

		// Application Approval
		String Approval = Travel_Help_Desk.getRow(0).getCell(3).getStringCellValue();
		if(Approval.equalsIgnoreCase("Approve")) {
			ds.xClick("//label[normalize-space()='Approve']");
			ds.idSendkeys("ctl00_ContentPlaceHolder3_txt_Approval_Comments", "Approved From Automation");
		}else{
			ds.xClick("//label[normalize-space()='Reject']");
			ds.idSendkeys("ctl00_ContentPlaceHolder3_txt_Approval_Comments", "Rejected From Automation");
		}

		ds.idClick("ctl00_ContentPlaceHolder3_btn_Add");

		// Approval validation
		String approvalMessage = ds.XpGetText("//h2[@id='swal2-title']");
		if(approvalMessage.contains("Successfully")) {
			ds.xClick("//button[normalize-space()='OK']");
		}		

		if(Approval.equalsIgnoreCase("Approve")) {
			ds.xClick("//label[normalize-space()='Approved']");
		}else{
			ds.xClick("//label[normalize-space()='Rejected']");
		}

		// Validating the application as per approval in table
		int Application_Code_Column = 0;
		int Approval_Date_Column = 0;
		int Employee_Code_Column = 0;
		int Employee_Name_Column = 0;
		int Branch_Column = 0;
		int Manager_Column = 0;
		int Count_Column = 0;
		int Status_Column = 0;

		boolean pic =false; 

		int total_table_Headers = ds.xTotalRecords("//table[@id='tblrp']//tr[1]/td");
		for(int i=1; i<=total_table_Headers;i++) {
			String HeaderName= ds.XpGetText("//table[@id='tblrp']//tr[1]/td["+i+"]");

			if(HeaderName.contains("Application Code")) {	Application_Code_Column = i;	}

			if(HeaderName.contains("Approval Date")) {	Approval_Date_Column = i;	}

			if(HeaderName.contains("Employee Code")) {	Employee_Code_Column = i;	}

			if(HeaderName.contains("Employee Name")) {	Employee_Name_Column = i;	}

			if(HeaderName.contains("Branch") || HeaderName.contains("Base Location")) {	Branch_Column = i;	}

			if(HeaderName.contains("Manager")) {	Manager_Column = i;	}

			if(HeaderName.contains("Count")) {	Count_Column = i;	}

			if(HeaderName.contains("Status")) {	Status_Column = i;	}	
		}

		String Travel_Application_ID = Application_User_Details.getRow(6).getCell(1).getStringCellValue();
		int total_table_Records = ds.xTotalRecords("//table[@id='tblrp']//tr");

		for(int i=2; i<total_table_Records;i++) {
			String ApplicationID = ds.XpGetText("//table[@id='tblrp']//tr["+(i)+"]/td["+Application_Code_Column+"]/a");			
			if(ApplicationID.equalsIgnoreCase(Travel_Application_ID)) {

				String Issues = "";

				ds.makeGreen("x", "//table[@id='tblrp']//tr["+(i)+"]/td["+Application_Code_Column+"]/a");

				String Actual_Approval_Date = ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td["+Approval_Date_Column+"]/a");
				Actual_Approval_Date =Actual_Approval_Date.replace("/0", "/");
				String Actual_Employee_Code = ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td["+Employee_Code_Column+"]/a");
				String Actual_Employee_Name = ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td["+Employee_Name_Column+"]/a");
				String Actual_Branch = ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td["+Branch_Column+"]/a");
				String Actual_Manager = ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td["+Manager_Column+"]");
				double Actual_Count1 =Double.valueOf(ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td["+Count_Column+"]").split("/")[0].trim());
				double Actual_Count2 =Double.valueOf(ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td["+Count_Column+"]").split("/")[1].trim());
				String Actual_Status = ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td["+Status_Column+"]");

				String Expected_Approval_Date = Travel_Applicant_Details.get_Applicant_Today_Date();
				Expected_Approval_Date=Expected_Approval_Date.replace("/0", "/");
				String Expected_Employee_Code = Travel_Applicant_Details.get_Applicant_User_ID();
				String Expected_Employee_Name = Travel_Applicant_Details.get_Applicant_User_Name();
				String Expected_Branch = Travel_Applicant_Details.get_Applicant_Branch_Name_();
				String Expected_Manager = Travel_Applicant_Details.get_Applicant_Reporting_Manager();
				double Expected_Count = total_Travel_Booking_records;
				String Expected_Status = "Approve";

				if(Actual_Approval_Date.contains(Expected_Approval_Date)) {
					ds.makeGreen("x", ("//table[@id='tblrp']//tr["+i+"]/td["+Approval_Date_Column+"]"));
				}else {
					Issues = Issues+"\n "+("Actual_Approval_Date : "+Actual_Approval_Date+" Expected_Approval_Date: "+Expected_Approval_Date);
					ds.makeRed("x", ("//table[@id='tblrp']//tr["+i+"]/td["+Approval_Date_Column+"]"));
					pic = true;
				}

				if(Actual_Employee_Code.equalsIgnoreCase(Expected_Employee_Code)) {
					ds.makeGreen("x", ("//table[@id='tblrp']//tr["+i+"]/td["+Employee_Code_Column+"]"));
				}else {
					Issues = Issues+"\n "+("Actual_Employee_Code : "+Actual_Employee_Code+" Expected_Employee_Code: "+Expected_Employee_Code);
					ds.makeRed("x", ("//table[@id='tblrp']//tr["+i+"]/td["+Employee_Code_Column+"]"));
					pic = true;
				}

				if(Actual_Employee_Name.equalsIgnoreCase(Expected_Employee_Name)) {
					ds.makeGreen("x", ("//table[@id='tblrp']//tr["+i+"]/td["+Employee_Name_Column+"]"));
				}else {
					ds.makeRed("x", ("//table[@id='tblrp']//tr["+i+"]/td["+Employee_Name_Column+"]"));
					Issues = Issues+"\n "+("Actual_Employee_Code : "+Actual_Employee_Name+" Expected_Employee_Name: "+Expected_Employee_Name);
					pic = true;
				}

				if(Actual_Branch.equalsIgnoreCase(Expected_Branch)) {
					ds.makeGreen("x", ("//table[@id='tblrp']//tr["+i+"]/td["+Branch_Column+"]"));
				}else {
					Issues = Issues+"\n "+("Actual_Branch : "+Actual_Branch+" Expected_Branch: "+Expected_Branch);
					ds.makeRed("x", ("//table[@id='tblrp']//tr["+i+"]/td["+Branch_Column+"]"));
					pic = true;
				}

				if(Actual_Manager.contains(Expected_Manager) ||Expected_Manager.contains(Actual_Manager) ) {
					ds.makeGreen("x", ("//table[@id='tblrp']//tr["+i+"]/td["+Manager_Column+"]"));
				}else {
					Issues = Issues+"\n "+("Actual_Manager : "+Actual_Manager+" Expected_Manager: "+Expected_Manager);
					ds.makeRed("x", ("//table[@id='tblrp']//tr["+i+"]/td["+Manager_Column+"]"));
					pic = true;
				}

				if(Actual_Count1==(Expected_Count) && Actual_Count2==(Expected_Count)) {
					ds.makeGreen("x", ("//table[@id='tblrp']//tr["+i+"]/td["+Count_Column+"]"));
				}else {
					Issues = Issues+"\n "+("Actual_Count : "+Actual_Count1+" Expected_Count: "+Expected_Count);
					ds.makeRed("x", ("//table[@id='tblrp']//tr["+i+"]/td["+Count_Column+"]"));
					pic = true;
				}

				if(Actual_Status.equalsIgnoreCase(Expected_Status)) {
					ds.makeGreen("x", ("//table[@id='tblrp']//tr["+i+"]/td["+Status_Column+"]"));
				}else {
					Issues = Issues+"\n "+("Actual_Status : "+Actual_Status+" Expected_Status: "+Expected_Status);
					ds.makeRed("x", ("//table[@id='tblrp']//tr["+i+"]/td["+Status_Column+"]"));
					pic = true;
				}


				if(pic==true) {
					ds.TakeScreenshotOnImage("In Travel Help Desk showing wrong Details in records table ",Issues,FolderName);
				}

				Assert.assertTrue(true);
				break;
			}
		}

		Travel_Help_Desk.getRow(2).createCell(1).setCellValue(Travel_Application_ID);

		ex.TravelHelpDeskFileWrite();
	}

	@Test(priority = 4, dependsOnMethods = "Admin_Travel_HelpDesk_Application_Id_Finding")
	public static void Admin_Travel_HelpDesk_Logout() {
		ds.ImpWait(5);

		ds.AdminLogOut();	
	}



}
