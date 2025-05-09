package Admin_Side;

import org.testng.Assert;
import org.testng.annotations.Test;

import BaseSetup.DriverSetup;
import CommonClasses.Travel_Application_Data;
import CommonClasses.Travel_User_Details;

public class Travel_Help_Desk_Approval {

	static  DriverSetup ds = new DriverSetup();
	private static String test_File = System.getProperty("user.dir")+("\\Travel_Files\\Travel_Issues_Pictures\\Testing Upload Files\\Test Upload File.PNG");

	static String FolderName="Travel_Help_Desk_Approval";

	@Test(priority = 1)
	public static void Travel_HelpDesk_User_Login() throws Exception {

		ds.ImpWait(4);

		String URL = Travel_Application_Data.get_Travel_Application_URL();
		String AdminLoginID = Travel_Application_Data.get_Travel_Admin_LoginID();

		ds.getURL(URL);
		ds.idSendkeys("txtusename", AdminLoginID);
		ds.idSendkeys("txtpassword", "ultimatixh4m5#");
		ds.idClick("btnlogin");

		ds.idDropDownSelect("ctl00_ContentPlaceHolder1_left_Emp_Search", "Employee Code");

	}

	@Test(priority = 1, dependsOnMethods = "Travel_HelpDesk_User_Login")
	public static void Admin_Travel_HelpDesk_Navigate() throws Exception {

		ds.ImpWait(5);

		ds.xClick("//span[normalize-space()='Loan/Claim']");
		Thread.sleep(500);
		ds.xClick("//span[normalize-space()='Travel']");
		Thread.sleep(500);
		ds.xClick("//span[normalize-space()='Travel Desk']");


	}

	@Test(priority = 1, dependsOnMethods = "Admin_Travel_HelpDesk_Navigate")
	public static void Admin_Travel_HelpDesk_Application_Id_Finding() throws Exception {

		ds.ImpWait(5);

		boolean Travel_Help_Desk_Applicable = false;
		boolean pic =false;
		String Issues = "";

		double total_Travel_Booking_records = Travel_Application_Data.get_Total_Travel_Booking_Records();

		if(total_Travel_Booking_records>0) {
			Travel_Help_Desk_Applicable = true;
		}

		if(Travel_Help_Desk_Applicable == true) {
			String Travel_Application_ID = Travel_Application_Data.get_Travel_Application_ID();

			ds.xClick("//label[normalize-space()='Pending']");

			int Application_Code_Column = 0,
					Approval_Date_Column = 0,
					Employee_Code_Column = 0,
					Employee_Name_Column = 0,
					Branch_Column = 0,
					Manager_Column = 0,
					Count_Column = 0,
					Status_Column = 0;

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

					String Expected_Approval_Date = Travel_User_Details.get_Applicant_Today_Date();
					String Expected_Employee_Code = Travel_User_Details.get_Applicant_User_ID();
					String Expected_Employee_Name = Travel_User_Details.get_Applicant_User_Name();
					String Expected_Branch = Travel_User_Details.get_Applicant_Branch_Name_();
					String Expected_Manager = Travel_User_Details.get_Applicant_Reporting_Manager();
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
		ds.ImpWait(5);

		// User Profile Data at ApproverSide		
		String EmployeeNameID  = "ctl00_ContentPlaceHolder3_txtEmpName",
				ReportingMangerNameID  = "ctl00_ContentPlaceHolder3_ddlEmployeeSupervisor",
				BranchNameID  = "ctl00_ContentPlaceHolder3_ddlBranch",
				DesignationID  = "ctl00_ContentPlaceHolder3_ddlDesig",
				ApplicationDateID  = "ctl00_ContentPlaceHolder3_txt_AppDate",
				AadharCardNoID  = "ctl00_ContentPlaceHolder3_lblAadharCard",
				Mobile_noID  = "ctl00_ContentPlaceHolder3_lblMobile",
				PAN_NoID  = "ctl00_ContentPlaceHolder3_lblPanNo";

		String EmployeeName = ds.IDGetAttriVal(EmployeeNameID,"value"),
				ReportingMangerName = ds.idGetSelectedDropdownValue(ReportingMangerNameID),
				BranchName = ds.idGetSelectedDropdownValue(BranchNameID),
				Designation = ds.idGetSelectedDropdownValue(DesignationID),
				ApplicationDatee = ds.IDGetAttriVal(ApplicationDateID,"value"),
				ApplicationDate =ApplicationDatee.replace("/0", "/"),
				AadharCardNo = ds.idGetText(AadharCardNoID),
				Mobile_no = ds.idGetText(Mobile_noID),
				PAN_No = ds.idGetText(PAN_NoID);


		// Expected User Profile Data	 	
		String Exp_EmployeeName = Travel_User_Details.get_Applicant_User_Name(),
				Exp_ReportingMangerName = Travel_User_Details.get_Applicant_Reporting_Manager(),
				Exp_BranchName = Travel_User_Details.get_Applicant_Branch_Name_(),
				Exp_Designation = Travel_User_Details.get_Applicant_Designation(),
				Exp_AadharCardNo = Travel_User_Details.get_Applicant_Aadhar_Card_No(),
				Exp_Mobile_no = Travel_User_Details.get_Applicant_Mobile_Number(),
				Exp_PAN_No = Travel_User_Details.get_Applicant_Pan_Card_No();

		String Exp_ApplicationDate =Travel_User_Details.get_Applicant_Today_Date();
		Exp_ApplicationDate=Exp_ApplicationDate.replace("/0", "/");

		////////User Data Comparison

		boolean pic =false;
		String Issues = "";

		// EmployeeName Validation
		if( (EmployeeName.contains(Exp_EmployeeName) && !EmployeeName.isEmpty()) || ( Exp_EmployeeName.startsWith("--") && EmployeeName.isEmpty()) ) {
			ds.makeGreen("id",EmployeeNameID );
		}else {
			pic=true;
			ds.makeRed("id",EmployeeNameID );
			Issues = Issues+"\n "+("Expected: "+Exp_EmployeeName+" Actual: "+EmployeeName);
		}

		// ReportingMangerName Validation
		if( (ReportingMangerName.contains(Exp_ReportingMangerName)||Exp_ReportingMangerName.contains(ReportingMangerName) && ! ReportingMangerName.isEmpty()) || ( Exp_ReportingMangerName.startsWith("--") && ReportingMangerName.isEmpty()) ) {
			ds.makeGreen("id",ReportingMangerNameID );
		}else {
			pic=true;
			ds.makeRed("id",ReportingMangerNameID );
			Issues = Issues+"\n "+("Expected: "+Exp_ReportingMangerName+" Actual: "+ReportingMangerName);
		}

		// BranchName Validation
		if( (BranchName.equalsIgnoreCase(Exp_BranchName)&& !BranchName .isEmpty()) || ( Exp_BranchName.startsWith("--") && BranchName .isEmpty()) ) {
			ds.makeGreen("id",BranchNameID);
		}else {
			pic=true;
			ds.makeRed("id",BranchNameID );
			Issues = Issues+"\n "+("Expected: "+Exp_BranchName+" Actual: "+BranchName);
		}

		// Designation Validation
		if( (Designation.equalsIgnoreCase(Exp_Designation)&& ! Designation.isEmpty()) || ( Exp_Designation.startsWith("--") && Designation.isEmpty()) ) {
			ds.makeGreen("id",DesignationID );
		}else {
			pic=true;
			ds.makeRed("id",DesignationID);
			Issues = Issues+"\n "+("Expected: "+Exp_Designation+" Actual: "+Designation);
		}

		// SubVerticalName Validation
		if( (AadharCardNo.equalsIgnoreCase(Exp_AadharCardNo)&& ! AadharCardNo.isEmpty()) || ( Exp_AadharCardNo.startsWith("--") && AadharCardNo.isEmpty()) ) {
			ds.makeGreen("id",AadharCardNoID );
		}else {
			pic=true;
			ds.makeRed("id",AadharCardNoID);
			Issues = Issues+"\n "+("Expected: "+Exp_AadharCardNo+" Actual: "+AadharCardNo);
		}

		// Category Validation
		if( (Mobile_no.equalsIgnoreCase(Exp_Mobile_no)&& ! Mobile_no.isEmpty()) || ( Exp_Mobile_no.startsWith("--") && Mobile_no.isEmpty()) ) {
			ds.makeGreen("id",Mobile_noID);
		}else {
			pic=true;
			ds.makeRed("id",Mobile_noID);
			Issues = Issues+"\n "+("Expected: "+Exp_Mobile_no+" Actual: "+Mobile_no);
		}

		// SubBranch Validation
		if( (PAN_No.equalsIgnoreCase(Exp_PAN_No)&& ! PAN_No.isEmpty()) ||(Exp_PAN_No.startsWith("--") && PAN_No.isEmpty()) ) {
			ds.makeGreen("id",PAN_NoID);
		}else {
			pic=true;
			ds.makeRed("id",PAN_NoID);
			Issues = Issues+"\n "+("Expected: "+Exp_PAN_No+" Actual: "+PAN_No);
		}

		// ApplicationDate Validation
		if (ApplicationDate.equalsIgnoreCase(Exp_ApplicationDate)) {
			ds.makeGreen("id",ApplicationDateID);
		}else {
			pic=true;
			ds.makeRed("id",ApplicationDateID);
			Issues = Issues+"\n "+("Expected: "+Exp_ApplicationDate+" Actual: "+ApplicationDate);
		}

		if(pic==true) {
			ds.TakeScreenshotOnImage("User Profile data in Admin travel Help Desk side was not matching with Actual data ",Issues, FolderName);
		}



	}

	@Test(priority = 1, dependsOnMethods = "Admin_Travel_HelpDesk_Application_Id_Finding")
	public static void Admin_Travel_HelpDesk_Details_Validation() throws Exception {
		ds.ImpWait(5);

		int Country_Column_No = 0,
				SO_No_From_To_Place_Column_No = 0,
				From_State_Column_No = 0,
				From_City_Column_No = 0,
				To_State_Column_No = 0,
				To_City_Column_No = 0,
				Reason_Column_No = 0,
				Project_Column_No = 0,
				Purpose_Company_Name_Column_No = 0,
				Instruct_By_Column_No = 0,
				Departure_Date_Column_No = 0,
				To_Date_Column_No = 0,
				Remarks_Column_No = 0,
				Period_Column_No = 0;


		boolean Country_Column_Visible = false,
				SO_No_From_To_Place_Column_Visible = false,
				From_State_Column_Visible = false,
				From_City_Column_Visible = false,
				To_State_Column_Visible = false,
				To_City_Column_Visible = false,
				Reason_Column_Visible = false,
				Project_Column_Visible = false,
				Purpose_Company_Name_Column_Visible = false,
				Instruct_By_Column_Visible = false,
				Departure_Date_Column_Visible = false,
				To_Date_Column_Visible = false,
				Period_Column_Visible = false,
				Remarks_Column_Visible = false;


		ds.xClick("//td[contains(text(),'Travel Details')]"); // click on the tab

		int Total_Travel_Details_Table_Headers=ds.xTotalRecords("(//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail'])[1]//th");

		for(int i=1;i<=Total_Travel_Details_Table_Headers;i++) {

			String HeaderName=ds.XpGetText("(//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail'])[1]//th["+i+"]");

			if (HeaderName.contains("Country")) { Country_Column_No = i; Country_Column_Visible = true; }
			if (HeaderName.contains("SO_No_From_To_Place")) { SO_No_From_To_Place_Column_No = i; SO_No_From_To_Place_Column_Visible = true; }
			if (HeaderName.equalsIgnoreCase("From State")) { From_State_Column_No = i; From_State_Column_Visible = true; }
			if (HeaderName.equalsIgnoreCase("From City")) { From_City_Column_No = i; From_City_Column_Visible = true; }
			if (HeaderName.equalsIgnoreCase("To State") || HeaderName.equalsIgnoreCase("State")) { To_State_Column_No = i; To_State_Column_Visible = true; }
			if (HeaderName.equalsIgnoreCase("To City") || HeaderName.equalsIgnoreCase("City")) { To_City_Column_No = i; To_City_Column_Visible = true; }
			if (HeaderName.contains("Purpose") || HeaderName.contains("Company")) { Purpose_Company_Name_Column_No = i; Purpose_Company_Name_Column_Visible = true; }
			if (HeaderName.contains("From Date")) { Departure_Date_Column_No = i; Departure_Date_Column_Visible = true; }
			if (HeaderName.contains("To Date")) { To_Date_Column_No = i; To_Date_Column_Visible = true; }
			if (HeaderName.contains("Reason")) { Reason_Column_No = i; Reason_Column_Visible = true; }
			if (HeaderName.contains("Project")) { Project_Column_No = i; Project_Column_Visible = true; }
			if (HeaderName.contains("Instruct")) { Instruct_By_Column_No = i; Instruct_By_Column_Visible = true; }
			if (HeaderName.contains("Period")) { Period_Column_No = i; Period_Column_Visible = true; }
			if (HeaderName.contains("Remarks")) { Remarks_Column_No = i; Remarks_Column_Visible = true; }


		}


		int Total_Travel_Details_In_Table =ds.xTotalRecords("(//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail'])[1]//tr")-1;

		for(int i=1;i<=Total_Travel_Details_In_Table;i++) {
			String BaseXpath= ("(//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail'])[1]//tr["+(i+1)+"]");

			if( Country_Column_Visible == true ) {
				String Expected_Country = Travel_Application_Data.get_Travel_Application_Country(i);
				String Actual_Country = ds.XpGetText(BaseXpath+"/td["+Country_Column_No+"]//span[1]");

				if(Expected_Country.equalsIgnoreCase(Actual_Country)) {
					ds.makeGreen("x", (BaseXpath+"/td["+Country_Column_No+"]//span[1]"));
				}else{
					ds.makeRed("x", (BaseXpath+"/td["+Country_Column_No+"]//span[1]"));
				}	
			}


			if( SO_No_From_To_Place_Column_Visible == true ) {
				String Expected_SO_No_From_To_Place = Travel_Application_Data.get_Travel_Application_SO_No__FromToPlace(i);
				String Actual_SO_No_From_To_Place = ds.XpGetText(BaseXpath+"/td["+SO_No_From_To_Place_Column_No+"]//span[1]");

				if(Expected_SO_No_From_To_Place.equalsIgnoreCase(Actual_SO_No_From_To_Place)) {
					ds.makeGreen("x", (BaseXpath+"/td["+SO_No_From_To_Place_Column_No+"]//span[1]"));
				}else{
					ds.makeRed("x", (BaseXpath+"/td["+SO_No_From_To_Place_Column_No+"]//span[1]"));
				}	
			}


			if( From_State_Column_Visible == true ) {
				String Expected_From_State = Travel_Application_Data.get_Travel_Application_From_State(i);
				String Actual_From_State = ds.XpGetText(BaseXpath+"/td["+From_State_Column_No+"]//span[1]");


				if(Expected_From_State.equalsIgnoreCase(Actual_From_State)) {
					ds.makeGreen("x", (BaseXpath+"/td["+From_State_Column_No+"]//span[1]"));
				}else{
					ds.makeRed("x", (BaseXpath+"/td["+From_State_Column_No+"]//span[1]"));
				}	
			}


			if( From_City_Column_Visible == true ) {
				String Expected_From_City = Travel_Application_Data.get_Travel_Application_From_City(i);
				String Actual_From_City = ds.XpGetText(BaseXpath+"/td["+From_City_Column_No+"]//span[1]");


				if(Expected_From_City.equalsIgnoreCase(Actual_From_City)) {
					ds.makeGreen("x", (BaseXpath+"/td["+From_City_Column_No+"]//span[1]"));
				}else{
					ds.makeRed("x", (BaseXpath+"/td["+From_City_Column_No+"]//span[1]"));
				}	
			}


			if( To_State_Column_Visible == true ) {
				String Expected_To_State = Travel_Application_Data.get_Travel_Application_To_State(i);
				String Actual_To_State = ds.XpGetText(BaseXpath+"/td["+To_State_Column_No+"]//span[1]");


				if(Expected_To_State.equalsIgnoreCase(Actual_To_State)) {
					ds.makeGreen("x", (BaseXpath+"/td["+To_State_Column_No+"]//span[1]"));
				}else{
					ds.makeRed("x", (BaseXpath+"/td["+To_State_Column_No+"]//span[1]"));
				}	
			}


			if( To_City_Column_Visible == true ) {
				String Expected_To_City = Travel_Application_Data.get_Travel_Application_To_City(i);
				String Actual_To_City = ds.XpGetText(BaseXpath+"/td["+To_City_Column_No+"]//span[1]");


				if(Expected_To_City.equalsIgnoreCase(Actual_To_City)) {
					ds.makeGreen("x", (BaseXpath+"/td["+To_City_Column_No+"]//span[1]"));
				}else{
					ds.makeRed("x", (BaseXpath+"/td["+To_City_Column_No+"]//span[1]"));
				}	
			}


			if( Reason_Column_Visible == true ) {
				String Expected_Reason = Travel_Application_Data.get_Travel_Application_Reason(i);
				String Actual_Reason = ds.XpGetText(BaseXpath+"/td["+Reason_Column_No+"]//span[1]");

				if(Expected_Reason.equalsIgnoreCase(Actual_Reason)) {
					ds.makeGreen("x", (BaseXpath+"/td["+Reason_Column_No+"]//span[1]"));
				}else{
					ds.makeRed("x", (BaseXpath+"/td["+Reason_Column_No+"]//span[1]"));
				}	
			}


			if( Project_Column_Visible == true ) {
				String Expected_Project = Travel_Application_Data.get_Travel_Application_Project(i);
				String Actual_Project = ds.XpGetText(BaseXpath+"/td["+Project_Column_No+"]//span[1]");


				if(Expected_Project.equalsIgnoreCase(Actual_Project)) {
					ds.makeGreen("x", (BaseXpath+"/td["+Project_Column_No+"]//span[1]"));
				}else{
					ds.makeRed("x", (BaseXpath+"/td["+Project_Column_No+"]//span[1]"));
				}	
			}


			if( Purpose_Company_Name_Column_Visible == true ) {
				String Expected_Purpose_Company_Name = Travel_Application_Data.get_Travel_Application_Purpose_Company(i);
				String Actual_Purpose_Company_Name = ds.XpGetText(BaseXpath+"/td["+Purpose_Company_Name_Column_No+"]//span[1]");


				if(Expected_Purpose_Company_Name.equalsIgnoreCase(Actual_Purpose_Company_Name)) {
					ds.makeGreen("x", (BaseXpath+"/td["+Purpose_Company_Name_Column_No+"]//span[1]"));
				}else{
					ds.makeRed("x", (BaseXpath+"/td["+Purpose_Company_Name_Column_No+"]//span[1]"));
				}	
			}


			if( Instruct_By_Column_Visible == true ) {
				String Expected_Instruct_By = Travel_Application_Data.get_Travel_Application_Instruct_By(i);
				String Actual_Instruct_By = ds.XpGetText(BaseXpath+"/td["+Instruct_By_Column_No+"]//span[1]");

				if(Expected_Instruct_By.equalsIgnoreCase(Actual_Instruct_By)) {
					ds.makeGreen("x", (BaseXpath+"/td["+Instruct_By_Column_No+"]//span[1]"));
				}else{
					ds.makeRed("x", (BaseXpath+"/td["+Instruct_By_Column_No+"]//span[1]"));
				}	
			}


			if( Departure_Date_Column_Visible == true ) {
				String Expected_Departure_Date = ds.DateToString(Travel_Application_Data.get_Travel_Application_From_Departure_Date(i));
				String Actual_Departure_Date = ds.XpGetText(BaseXpath+"/td["+ Departure_Date_Column_No+"]//span[1]");

				if(Expected_Departure_Date.equalsIgnoreCase(Actual_Departure_Date)) {
					ds.makeGreen("x", (BaseXpath+"/td["+ Departure_Date_Column_No+"]//span[1]"));
				}else{
					ds.makeRed("x", (BaseXpath+"/td["+ Departure_Date_Column_No+"]//span[1]"));
				}	
			}

			if( Period_Column_Visible == true ) {
				double Expected_Period =(Travel_Application_Data.get_Travel_Application_Period(i));
				double Actual_Period =Double.valueOf( ds.XpGetText(BaseXpath+"/td["+Period_Column_No+"]//span[1]"));

				if(Expected_Period==(Actual_Period)) {
					ds.makeGreen("x", (BaseXpath+"/td["+Period_Column_No+"]//span[1]"));
				}else{
					ds.makeRed("x", (BaseXpath+"/td["+Period_Column_No+"]//span[1]"));
				}	
			}


			if( To_Date_Column_Visible == true ) {
				String Expected_To_Date = ds.DateToString(Travel_Application_Data.get_Travel_Application_To_Date(i));
				String Actual_To_Date = ds.XpGetText(BaseXpath+"/td["+To_Date_Column_No+"]//span[1]");


				if(Expected_To_Date.equalsIgnoreCase(Actual_To_Date)) {
					ds.makeGreen("x", (BaseXpath+"/td["+To_Date_Column_No+"]//span[1]"));
				}else{
					ds.makeRed("x", (BaseXpath+"/td["+To_Date_Column_No+"]//span[1]"));
				}	
			}


			if( Remarks_Column_Visible == true ) {
				String Expected_Remarks = Travel_Application_Data.get_Travel_Application_Remarks(i);
				String Actual_Remarks = ds.XpGetText(BaseXpath+"/td["+Remarks_Column_No+"]//span[1]");

				if(Expected_Remarks.contains(Actual_Remarks)) {
					ds.makeGreen("x", (BaseXpath+"/td["+Remarks_Column_No+"]//span[1]"));
				}else{
					ds.makeRed("x", (BaseXpath+"/td["+Remarks_Column_No+"]//span[1]"));
				}	
			}
		}

	}

	@SuppressWarnings("unused")
	@Test(priority = 2, dependsOnMethods = "Admin_Travel_HelpDesk_Application_Id_Finding")
	public static void Admin_Travel_HelpDesk_Booking_Details_Validation() throws Exception {
		ds.ImpWait(5);
		String Current_Date =Travel_User_Details.get_Applicant_Today_Date();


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
			int totalBokingDetailsInExcelFile = Travel_Application_Data.get_Total_Travel_Booking_Records();

			boolean Booking_Details_Found=false;

			for(int a=1;a<=totalBokingDetailsInExcelFile;a++) {
				int TravelMap = Travel_Application_Data.get_Travel_Booking_SNo_Map(a);

				// Columns details was getting from the booking details table 
				if(i==1) {
					int totalBookingHeaders=ds.xTotalRecords("(//tr[@id='ctl00_ContentPlaceHolder3_tr2']//table)[1]/tbody/tr[1]/th");

					for(int k =1; k<=totalBookingHeaders;k++) {
						String HeaderName=ds.XpGetText("(//tr[@id='ctl00_ContentPlaceHolder3_tr2']//table)[1]/tbody/tr[1]/th["+k+"]");

						if (HeaderName.contains("Mode")) { Mode_Column = k; }
						if (HeaderName.contains("Description")) { Description_Column = k; }
						if (HeaderName.contains("Add")) { Add_Column = k; }
						if (HeaderName.contains("HelpDesk Amount")) { HelpDesk_Amount_Column = k; }
						if (HeaderName.contains("Self Book")) { Self_Book_Column = k; }
						if (HeaderName.contains("Upload File")) { Upload_File_Column = k; }
						if (HeaderName.contains("Status")) { Status_Column = k; }
						if (HeaderName.contains("Booked by")) { Booked_by_Column = k; }
						if (HeaderName.contains("Booking Date")) { Booking_Date_Column = k; }

					}
				}

				if(TravelMap==i ) {
					String Issues = "";
					boolean pic =false;

					String Expected_Mode = Travel_Application_Data.get_Travel_Booking_Mode(i);
					String Expected_OuterDescription = Travel_Application_Data.get_Travel_Booking_Outer_Description(i);
					boolean Booking_Details_Availability = Travel_Application_Data.get_Travel_Booking_Availability(i);
					double Help_Desk_Amount= Travel_Application_Data.get_Travel_Help_desk_Booking_Approval_Amount(i);
					boolean Self_Book=Travel_Application_Data.get_Travel_Help_desk_Self_Book(i);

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
							}else {
								ds.xSendFile( Xpath_Of_The_Record+"/td["+Upload_File_Column+"]/label//input[1]", test_File);
								Thread.sleep(1500);
								Booked_Status = ds.XpGetText( Xpath_Of_The_Record+"/td["+Status_Column+"]//span[1]");
								if(Booked_Status.equalsIgnoreCase("Booked")) {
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
										pic=false;
									}

								}else{
									ds.makeRed("x", Xpath_Of_The_Record+"/td["+Status_Column+"]//span[1]");
									Issues =("In Travel Help Desk after adding the booking attachment not showing the status as Booked In "+i+" booking details  "+Actual_Mode+" Mode ");
									ds.TakeScreenshotOnImage(Issues,"",FolderName);
									Issues="";
									pic=false;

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



						// If validation is true then it will validate the booking details
						if (BookingDetailsValidation == true) {

							// Booking Details Validation
							String BookingMode = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr/td[1]");

							String bookingMode = "";
							if (BookingMode.contains("Cab")) {
								bookingMode = "Cab";
							} else if (BookingMode.contains("Auto")) {
								bookingMode = "Auto";
							} else if (BookingMode.contains("Bus")) {
								bookingMode = "Bus";
							} else if (BookingMode.contains("Train")) {
								bookingMode = "Train";
							} else if (BookingMode.contains("Hotel")) {
								bookingMode = "Hotel";
							} else if (BookingMode.contains("Flight")) {
								bookingMode = "Flight";
							} else if (BookingMode.contains("Other")) {
								bookingMode = "Other";
							}


							// All Expected Values

							String Expected_ToPlace_HotelName = null, Expected_FromPlace_HotelCity = null,Expected_BookingDate_DepartureDate_HotelCheckInDate = null,
									Expected_HotelCheckOutDate = null,Expected_Remarks = null,Expected_HotelEarlyCheckInTime = null	,
									Expected_HotelEarlyCheckOutTime = null,
									Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo = null,
									Expected_DropAddress_BusNo_TrainNo_Description = null;
							int Expected_NoOfperson = 0;
							boolean Expected_HotelEarlyCheckIn = false, Expected_HotelEarlyCheckOut = false;

							try {
								Expected_ToPlace_HotelName = Travel_Application_Data.get_Travel_Booking_To_Place_Hotel_Name(a);							
							}catch (Exception e) {	}

							try {
								Expected_FromPlace_HotelCity = Travel_Application_Data.get_Travel_Booking_From_Place_Hotel_City(a);
							}
							catch (Exception e) {	}

							try {
								Expected_BookingDate_DepartureDate_HotelCheckInDate = ds.DateToString(Travel_Application_Data.get_Travel_Booking_BookingDate_DepartureDate_HotelCheckInDate(a));
							}
							catch (Exception e) {	}

							try {
								Expected_HotelCheckOutDate = ds.DateToString(Travel_Application_Data.get_Travel_Booking_Hotel_Checkout_Date(a));
							}
							catch (Exception e) {	}

							try {
								Expected_NoOfperson = (int) Travel_Application_Data.get_Travel_Booking_No_Of_Person(a);
							}
							catch (Exception e) {	}

							try {
								Expected_Remarks = Travel_Application_Data.get_Travel_Booking_Remarks(a);
							}
							catch (Exception e) {	}

							try {
								Expected_HotelEarlyCheckIn = Travel_Application_Data.get_Travel_Booking_HotelEarly_CheckIn(a);
							}
							catch (Exception e) {	}

							try {
								Expected_HotelEarlyCheckOut = Travel_Application_Data.get_Travel_Booking_HotelEarly_CheckOut(a);
							}
							catch (Exception e) {	}

							try {
								Expected_HotelEarlyCheckInTime = ds.TimeToString12HrFormat(Travel_Application_Data.get_Travel_Booking_HotelEarly_CheckIn_Time(a));
							}
							catch (Exception e) {	}
							try {
								Expected_HotelEarlyCheckOutTime = ds.TimeToString12HrFormat( Travel_Application_Data.get_Travel_Booking_HotelEarly_CheckOut_Time(a));
							}
							catch (Exception e) {	}

							try {
								Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo = Travel_Application_Data.get_Travel_Booking_PickUpAddress_BusName_TrainName_AirlineName_BillNo(a);
							}
							catch (Exception e) {	}

							try {
								Expected_DropAddress_BusNo_TrainNo_Description = Travel_Application_Data.get_Travel_Booking_DropAddress_BusNo_TrainNo_Description(a);
							}catch (Exception e) {	}


							// All Actual Values
							String Actual_ToPlace_HotelName = "",
									Actual_FromPlace_HotelCity = "",
									Actual_BookingDate_DepartureDate_HotelCheckInDate = "",
									Actual_HotelCheckOutDate = "",						
									Actual_Remarks = "",
									Actual_HotelEarlyCheckIn = "",
									Actual_HotelEarlyCheckOut = "",
									Actual_HotelEarlyCheckInTime = "",
									Actual_HotelEarlyCheckOutTime = "",
									Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo = "",
									Actual_DropAddress_BusNo_TrainNo_Description = "";
							int Actual_NoOfperson = 0;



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
									Actual_FromPlace_HotelCity = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + FromPlace_HotelCityColumn + "]/span[2]");

									if (Actual_FromPlace_HotelCity.contains(Expected_FromPlace_HotelCity)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ FromPlace_HotelCityColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ FromPlace_HotelCityColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_FromPlace_HotelCity + ", Actual "
												+ Actual_FromPlace_HotelCity);
										pic = true;
									}
								}

								if(ToPlace_HotelName_Visible ==true ){
									Actual_ToPlace_HotelName = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + ToPlace_HotelNameColumn + "]/span[2]");

									if (Actual_ToPlace_HotelName.contains(Expected_ToPlace_HotelName)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ ToPlace_HotelNameColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ ToPlace_HotelNameColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_ToPlace_HotelName + ", Actual "
												+ Actual_ToPlace_HotelName);
										pic = true;
									}
								}

								if(BookingDate_DepartureDate_HotelCheckInDate_Visible ==true ){

									Actual_BookingDate_DepartureDate_HotelCheckInDate = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
									if (Actual_BookingDate_DepartureDate_HotelCheckInDate
											.contains(Expected_BookingDate_DepartureDate_HotelCheckInDate)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_BookingDate_DepartureDate_HotelCheckInDate
												+ ", Actual " + Actual_BookingDate_DepartureDate_HotelCheckInDate);
										pic = true;
									}
								}

								if(PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible ==true ){

									Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");

									if (Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo
											.contains(Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected "
												+ Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo + ", Actual "
												+ Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo);
										pic = true;
									}
								}

								if(DropAddress_BusNo_TrainNo_Description_Visible ==true ){
									Actual_DropAddress_BusNo_TrainNo_Description = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");

									if (Actual_DropAddress_BusNo_TrainNo_Description
											.contains(Expected_DropAddress_BusNo_TrainNo_Description)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_DropAddress_BusNo_TrainNo_Description
												+ ", Actual " + Actual_DropAddress_BusNo_TrainNo_Description);
										pic = true;
									}
								}


								if(NoOfperson_Visible ==true ){
									Actual_NoOfperson = Integer.valueOf(ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn + "]/span[2]"));

									if (Actual_NoOfperson == (Expected_NoOfperson)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
												+ "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
												+ "]/span[2]");
										Issues = Issues+"\n "+(
												"Expected " + Expected_NoOfperson + ", Actual " + Actual_NoOfperson);
										pic = true;
									}
								}

								if(Remarks_Visible ==true ){
									Actual_Remarks = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");

									if (Actual_Remarks.contains(Expected_Remarks)) {
										ds.makeGreen("x",
												Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
									} else {
										ds.makeRed("x",
												Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_Remarks + ", Actual " + Actual_Remarks);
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
									Actual_FromPlace_HotelCity = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + FromPlace_HotelCityColumn + "]/span[2]");

									if (Actual_FromPlace_HotelCity.contains(Expected_FromPlace_HotelCity)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ FromPlace_HotelCityColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ FromPlace_HotelCityColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_FromPlace_HotelCity + ", Actual "
												+ Actual_FromPlace_HotelCity);
										pic = true;
									}
								}


								if(ToPlace_HotelName_Visible == true){
									Actual_ToPlace_HotelName = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + ToPlace_HotelNameColumn + "]/span[2]");

									if (Actual_ToPlace_HotelName.contains(Expected_ToPlace_HotelName)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ ToPlace_HotelNameColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ ToPlace_HotelNameColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_ToPlace_HotelName + ", Actual "
												+ Actual_ToPlace_HotelName);
										pic = true;
									}
								}


								if(PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible == true){									
									Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");

									if (Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo
											.contains(Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected "
												+ Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo + ", Actual "
												+ Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo);
										pic = true;
									}
								}


								if(DropAddress_BusNo_TrainNo_Description_Visible == true){
									Actual_DropAddress_BusNo_TrainNo_Description = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");


									if (Actual_DropAddress_BusNo_TrainNo_Description
											.contains(Expected_DropAddress_BusNo_TrainNo_Description)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_DropAddress_BusNo_TrainNo_Description
												+ ", Actual " + Actual_DropAddress_BusNo_TrainNo_Description);
										pic = true;
									}
								}


								if(BookingDate_DepartureDate_HotelCheckInDate_Visible == true){
									Actual_BookingDate_DepartureDate_HotelCheckInDate = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");


									if (Actual_BookingDate_DepartureDate_HotelCheckInDate
											.contains(Expected_BookingDate_DepartureDate_HotelCheckInDate)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_BookingDate_DepartureDate_HotelCheckInDate
												+ ", Actual " + Actual_BookingDate_DepartureDate_HotelCheckInDate);
										pic = true;
									}
								}


								if(NoOfperson_Visible == true){
									Actual_NoOfperson = Integer.valueOf(ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn + "]/span[2]"));

									if (Actual_NoOfperson == (Expected_NoOfperson)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
												+ "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
												+ "]/span[2]");
										Issues = Issues+"\n "+(
												"Expected " + Expected_NoOfperson + ", Actual " + Actual_NoOfperson);
										pic = true;
									}
								}

								if(Remarks_Visible == true){
									Actual_Remarks = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");

									if (Actual_Remarks.contains(Expected_Remarks)) {
										ds.makeGreen("x",
												Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
									} else {
										ds.makeRed("x",
												Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_Remarks + ", Actual " + Actual_Remarks);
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
									Actual_FromPlace_HotelCity = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + FromPlace_HotelCityColumn + "]/span[2]");

									if (Actual_FromPlace_HotelCity.contains(Expected_FromPlace_HotelCity)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ FromPlace_HotelCityColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ FromPlace_HotelCityColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_FromPlace_HotelCity + ", Actual "
												+ Actual_FromPlace_HotelCity);
										pic = true;
									}
								}

								if(ToPlace_HotelName_Visible == true){
									Actual_ToPlace_HotelName = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + ToPlace_HotelNameColumn + "]/span[2]");

									if (Actual_ToPlace_HotelName.contains(Expected_ToPlace_HotelName)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ ToPlace_HotelNameColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ ToPlace_HotelNameColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_ToPlace_HotelName + ", Actual "
												+ Actual_ToPlace_HotelName);
										pic = true;
									}
								}

								if(PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible == true){

									Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");

									if (Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo
											.contains(Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected "
												+ Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo + ", Actual "
												+ Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo);
										pic = true;
									}
								}

								if(DropAddress_BusNo_TrainNo_Description_Visible == true){
									Actual_DropAddress_BusNo_TrainNo_Description = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");


									if (Actual_DropAddress_BusNo_TrainNo_Description
											.contains(Expected_DropAddress_BusNo_TrainNo_Description)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_DropAddress_BusNo_TrainNo_Description
												+ ", Actual " + Actual_DropAddress_BusNo_TrainNo_Description);
										pic = true;
									}
								}

								if(BookingDate_DepartureDate_HotelCheckInDate_Visible == true){
									Actual_BookingDate_DepartureDate_HotelCheckInDate = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");


									if (Actual_BookingDate_DepartureDate_HotelCheckInDate
											.contains(Expected_BookingDate_DepartureDate_HotelCheckInDate)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_BookingDate_DepartureDate_HotelCheckInDate
												+ ", Actual " + Actual_BookingDate_DepartureDate_HotelCheckInDate);
										pic = true;
									}
								}

								if(NoOfperson_Visible == true){

									Actual_NoOfperson = Integer.valueOf(ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn + "]/span[2]"));

									if (Actual_NoOfperson == (Expected_NoOfperson)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
												+ "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
												+ "]/span[2]");
										Issues = Issues+"\n "+(
												"Expected " + Expected_NoOfperson + ", Actual " + Actual_NoOfperson);
										pic = true;
									}
								}

								if(Remarks_Visible == true){
									Actual_Remarks = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");

									if (Actual_Remarks.contains(Expected_Remarks)) {
										ds.makeGreen("x",
												Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
									} else {
										ds.makeRed("x",
												Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_Remarks + ", Actual " + Actual_Remarks);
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
									Actual_FromPlace_HotelCity = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + FromPlace_HotelCityColumn + "]/span[2]");

									if (Actual_FromPlace_HotelCity.contains(Expected_FromPlace_HotelCity)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ FromPlace_HotelCityColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ FromPlace_HotelCityColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_FromPlace_HotelCity + ", Actual "
												+ Actual_FromPlace_HotelCity);
										pic = true;
									}
								}

								if(ToPlace_HotelName_Visible == true){
									Actual_ToPlace_HotelName = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + ToPlace_HotelNameColumn + "]/span[2]");

									if (Actual_ToPlace_HotelName.contains(Expected_ToPlace_HotelName)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ ToPlace_HotelNameColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ ToPlace_HotelNameColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_ToPlace_HotelName + ", Actual "
												+ Actual_ToPlace_HotelName);
										pic = true;
									}
								}

								if(PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible == true){
									Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");

									if (Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo
											.contains(Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected "
												+ Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo + ", Actual "
												+ Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo);
										pic = true;
									}
								}


								if(BookingDate_DepartureDate_HotelCheckInDate_Visible == true){
									Actual_BookingDate_DepartureDate_HotelCheckInDate = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");


									if (Actual_BookingDate_DepartureDate_HotelCheckInDate
											.contains(Expected_BookingDate_DepartureDate_HotelCheckInDate)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_BookingDate_DepartureDate_HotelCheckInDate
												+ ", Actual " + Actual_BookingDate_DepartureDate_HotelCheckInDate);
										pic = true;
									}
								}


								if(NoOfperson_Visible == true){
									Actual_NoOfperson = Integer.valueOf(ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn + "]/span[2]"));

									if (Actual_NoOfperson == (Expected_NoOfperson)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
												+ "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
												+ "]/span[2]");
										Issues = Issues+"\n "+(
												"Expected " + Expected_NoOfperson + ", Actual " + Actual_NoOfperson);
										pic = true;
									}
								}


								if(Remarks_Visible == true){
									Actual_Remarks = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");

									if (Actual_Remarks.contains(Expected_Remarks)) {
										ds.makeGreen("x",
												Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
									} else {
										ds.makeRed("x",
												Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_Remarks + ", Actual " + Actual_Remarks);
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
										Issues = Issues+"\n "+("Expected "
												+ Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo + ", Actual "
												+ Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo);
										pic = true;
									}
								}

								if( DropAddress_BusNo_TrainNo_Description_Visible == true) {
									// Drop Address / Bus No / Train No / Description
									Actual_DropAddress_BusNo_TrainNo_Description = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" 
											+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");

									if (Actual_DropAddress_BusNo_TrainNo_Description
											.contains(Expected_DropAddress_BusNo_TrainNo_Description)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_DropAddress_BusNo_TrainNo_Description
												+ ", Actual " + Actual_DropAddress_BusNo_TrainNo_Description);
										pic = true;
									}
								}

								if( NoOfperson_Visible== true) {
									// Number of Persons
									Actual_NoOfperson = Integer.valueOf(ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn + "]/span[2]"));

									if (Actual_NoOfperson == (Expected_NoOfperson)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
												+ "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
												+ "]/span[2]");
										Issues = Issues+"\n "+(
												"Expected " + Expected_NoOfperson + ", Actual " + Actual_NoOfperson);
										pic = true;
									}

								}


								if( Remarks_Visible == true) {
									// Remarks
									Actual_Remarks = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");

									if (Actual_Remarks.contains(Expected_Remarks)) {
										ds.makeGreen("x",
												Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
									} else {
										ds.makeRed("x",
												Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_Remarks + ", Actual " + Actual_Remarks);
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
									Actual_ToPlace_HotelName = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ ToPlace_HotelNameColumn + "]/span[2]");

									if ((Actual_ToPlace_HotelName.replace(" ", ""))
											.contains(Expected_ToPlace_HotelName.replace(" ", ""))) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ ToPlace_HotelNameColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ ToPlace_HotelNameColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_ToPlace_HotelName + ", Actual "
												+ Actual_ToPlace_HotelName);
										pic = true;
									}
								}

								if( FromPlace_HotelCity_Visible == true){

									// From Place / Hotel City
									Actual_FromPlace_HotelCity = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ FromPlace_HotelCityColumn + "]/span[2]");

									if (Actual_FromPlace_HotelCity.replace(" ", "")
											.contains(Expected_FromPlace_HotelCity.replace(" ", ""))) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ FromPlace_HotelCityColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ FromPlace_HotelCityColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_FromPlace_HotelCity + ", Actual "
												+ Actual_FromPlace_HotelCity);
										pic = true;
									}
								}


								if( BookingDate_DepartureDate_HotelCheckInDate_Visible == true){
									// Booking Date / Departure Date / Hotel Check-in Date
									Actual_BookingDate_DepartureDate_HotelCheckInDate = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");


									if (Actual_BookingDate_DepartureDate_HotelCheckInDate
											.contains(Expected_BookingDate_DepartureDate_HotelCheckInDate)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_BookingDate_DepartureDate_HotelCheckInDate
												+ ", Actual " + Actual_BookingDate_DepartureDate_HotelCheckInDate);
										pic = true;
									}
								}


								if( NoOfperson_Visible == true){
									// Number of Persons
									Actual_NoOfperson = Integer.valueOf(ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn + "]/span[2]"));

									if (Actual_NoOfperson == (Expected_NoOfperson)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
												+ "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
												+ "]/span[2]");
										Issues = Issues+"\n "+(
												"Expected " + Expected_NoOfperson + ", Actual " + Actual_NoOfperson);
										pic = true;
									}

								}


								if( Remarks_Visible == true){
									// Remarks
									Actual_Remarks = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");

									if (Actual_Remarks.contains(Expected_Remarks)) {
										ds.makeGreen("x",
												Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
									} else {
										ds.makeRed("x",
												Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_Remarks + ", Actual " + Actual_Remarks);
										pic = true;
									}

								}


								if( HotelCheckOutDate_Visible == true){
									// Hotel Check-out Date
									Actual_HotelCheckOutDate = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ HotelCheckOutDateColumn + "]/span[2]");

									if (Actual_HotelCheckOutDate.contains(Expected_HotelCheckOutDate)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ HotelCheckOutDateColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ HotelCheckOutDateColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_HotelCheckOutDate + ", Actual "
												+ Actual_HotelCheckOutDate);
										pic = true;
									}
								}


								if( HotelEarlyCheckInTime_Visible == true && HotelEarlyCheckIn_Visible == true){
									// Hotel Early Check-in
									Actual_HotelEarlyCheckIn = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ HotelEarlyCheckInColumn + "]/span[2]");

									// Hotel Early Check-in Time
									if (Expected_HotelEarlyCheckIn) {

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
											Issues = Issues+"\n "+("Expected " + Expected_HotelEarlyCheckInTime + ", Actual "
													+ Actual_HotelEarlyCheckInTime);
											pic = true;
										}
									}
								}


								if( HotelEarlyCheckOutTime_Visible == true && HotelEarlyCheckOut_Visible == true){
									// Hotel Early Check-out
									Actual_HotelEarlyCheckOut = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ HotelEarlyCheckOutColumn + "]/span[2]");


									// Hotel Early Check-out Time

									if (Expected_HotelEarlyCheckOut) {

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
											Issues = Issues+"\n "+("Expected " + Expected_HotelEarlyCheckOutTime + ", Actual "
													+ Actual_HotelEarlyCheckOutTime);
											pic = true;
										}
									} else if ((Actual_HotelEarlyCheckOut.equalsIgnoreCase("no")
											&& Expected_HotelEarlyCheckOut == true)
											|| (Actual_HotelEarlyCheckOut.equalsIgnoreCase("yes")
													&& Expected_HotelEarlyCheckOut == false)) {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ HotelEarlyCheckOutColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_HotelEarlyCheckOut + ", Actual "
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
											Issues = Issues+"\n "+("Expected " + Expected_HotelEarlyCheckOutTime + ", Actual "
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

									if(TabName.contains("Auto No")) {
										DropAddress_BusNo_TrainNo_AutoNo_DescriptionColumn=TabDetail;
										DropAddress_BusNo_TrainNo_AutoNo_Description_Visible = true;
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
								}

								if(FromPlace_HotelCity_Visible  == false||ToPlace_HotelName_Visible  == false|| BookingDate_DepartureDate_HotelCheckInDate_Visible  == false|| NoOfperson_Visible == false|| Remarks_Visible  == false || DropAddress_BusNo_TrainNo_Description_Visible==false) {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[1]");ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td//span[1]");
									Issues = Issues+"\n "+"Not showing Related tab details for "+bookingMode+" Travel MOde in "+i+" Travel Record"; 
									pic =true;
								}

								if( FromPlace_HotelCity_Visible== true) {
									// From Place / Hotel City
									Actual_FromPlace_HotelCity = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ FromPlace_HotelCityColumn + "]/span[2]");

									if (Actual_FromPlace_HotelCity.contains(Expected_FromPlace_HotelCity)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ FromPlace_HotelCityColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ FromPlace_HotelCityColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_FromPlace_HotelCity + ", Actual "
												+ Actual_FromPlace_HotelCity);
										pic = true;
									}

								}


								if( ToPlace_HotelName_Visible== true) {
									// To Place / Hotel Name
									Actual_ToPlace_HotelName = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ ToPlace_HotelNameColumn + "]/span[2]");

									if (Actual_ToPlace_HotelName.contains(Expected_ToPlace_HotelName)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ ToPlace_HotelNameColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ ToPlace_HotelNameColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_ToPlace_HotelName + ", Actual "
												+ Actual_ToPlace_HotelName);
										pic = true;
									}
								}

								if( DropAddress_BusNo_TrainNo_AutoNo_Description_Visible== true) {
									// Drop Address / Bus No / Train No / Description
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
									Actual_DropAddress_BusNo_TrainNo_Description = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");


									if (Actual_DropAddress_BusNo_TrainNo_Description
											.contains(Expected_DropAddress_BusNo_TrainNo_Description)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_DropAddress_BusNo_TrainNo_Description
												+ ", Actual " + Actual_DropAddress_BusNo_TrainNo_Description);
										pic = true;
									}
								}


								if( BookingDate_DepartureDate_HotelCheckInDate_Visible== true) {
									// Booking Date / Departure Date / Hotel Check-in Date
									Actual_BookingDate_DepartureDate_HotelCheckInDate = ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");


									if (Actual_BookingDate_DepartureDate_HotelCheckInDate
											.contains(Expected_BookingDate_DepartureDate_HotelCheckInDate)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_BookingDate_DepartureDate_HotelCheckInDate
												+ ", Actual " + Actual_BookingDate_DepartureDate_HotelCheckInDate);
										pic = true;
									}
								}


								if( NoOfperson_Visible== true) {
									// Number of Persons
									Actual_NoOfperson = Integer.valueOf(ds.XpGetText(
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn + "]/span[2]"));

									if (Actual_NoOfperson == (Expected_NoOfperson)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
												+ "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
												+ "]/span[2]");
										Issues = Issues+"\n "+(	"Expected " + Expected_NoOfperson + ", Actual " + Actual_NoOfperson);
										pic = true;
									}
								}


								if( Remarks_Visible== true) {
									// Remarks
									Actual_Remarks = ds.XpGetText(											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");

									if (Actual_Remarks.contains(Expected_Remarks)) {
										ds.makeGreen("x",
												Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
									} else {
										ds.makeRed("x",
												Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_Remarks + ", Actual " + Actual_Remarks);
										pic = true;
									}

								}


								if(pic==true) {
									Issues =("In "+i+" Travel records the booking details for "+bookingMode+" was not showing Properly")+"\n "+Issues;
								}

								break;
							}

							}
						}

					}
					if (pic == true) {
						ds.TakeScreenshotOnImage("In " + i + " Travel records the booking details was showing Wrong  ",	Issues, FolderName);
						pic = false;
					}

				}
			}



		}

		// Closing the Existing opened Travel booking details window
		try {
			ds.xClick("//span[@class='ui-button-icon ui-icon ui-icon-closethick']");
			Thread.sleep(250);
		} catch (Exception e) {			}
	}

	@Test(priority = 3, dependsOnMethods = "Admin_Travel_HelpDesk_Application_Id_Finding")
	public static void Admin_Travel_HelpDesk_Approval() throws Exception {
		ds.ImpWait(5);


		// Application Approval
		String Approval = Travel_Application_Data.get_Travel_Help_Desk_Approval();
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

		String Travel_Application_ID = Travel_Application_Data.get_Travel_Application_ID();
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

				String Expected_Approval_Date = Travel_User_Details.get_Applicant_Today_Date();
				Expected_Approval_Date=Expected_Approval_Date.replace("/0", "/");
				String Expected_Employee_Code = Travel_User_Details.get_Applicant_User_ID();
				String Expected_Employee_Name = Travel_User_Details.get_Applicant_User_Name();
				String Expected_Branch = Travel_User_Details.get_Applicant_Branch_Name_();
				String Expected_Manager = Travel_User_Details.get_Applicant_Reporting_Manager();
				double Expected_Count = Travel_Application_Data.get_Total_Travel_Booking_Records();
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

	}

	@Test(priority = 4, dependsOnMethods = "Admin_Travel_HelpDesk_Application_Id_Finding")
	public static void Admin_Travel_HelpDesk_Logout() {
		ds.ImpWait(5);

		ds.AdminLogOut();	
	}



}
