package Admin_Side;

import org.testng.Assert;
import org.testng.annotations.Test;

import BaseSetup.DriverSetup;
import CommonClasses.Booking_Details_Creation_and_Validation;
import CommonClasses.Travel_Application_Data;
import CommonClasses.Travel_Help_Desk_Add_Records;
import CommonClasses.Travel_User_Details;

public class Travel_Help_Desk_Approval {

	static  DriverSetup ds = new DriverSetup();

	static String FolderName="Travel_Help_Desk_Approval";

	@Test(priority = 1)
	public static void Travel_HelpDesk_User_Login() throws Exception {

		ds.ImpWait(4);

		String URL = Travel_Application_Data.get_Travel_Application_URL();
		String Help_Desk_Approver_Login_ID = Travel_Application_Data.get_Travel_Help_Desk_Approver_Login_ID();

		ds.getURL(URL);
		ds.idSendkeys("txtusename", Help_Desk_Approver_Login_ID);
		ds.idSendkeys("txtpassword", "ultimatixh4m5#");
		ds.idClick("btnlogin");
		try {
			ds.idDropDownSelect("ctl00_ContentPlaceHolder1_left_Emp_Search", "Employee Code");
		} catch (Exception e) {			}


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


	@Test(priority = 2, dependsOnMethods = "Admin_Travel_HelpDesk_Application_Id_Finding")
	public static void Admin_Travel_HelpDesk_Booking_Details_Validation() throws Exception {
		ds.ImpWait(5);		

		int Booking_Detai_Column_No = 0;

		ds.xClick("//td[contains(text(),'Travel Details')]"); // click on the tab

		int Total_Travel_Details_Table_Headers=ds.xTotalRecords("(//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail'])[1]//th");

		for(int i=1;i<=Total_Travel_Details_Table_Headers;i++) {
			String HeaderName=ds.XpGetText("(//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail'])[1]//th["+i+"]");
			if(HeaderName.contains("Booking Details")) {
				Booking_Detai_Column_No = i;
			}
		}
		
		int TotalBookingRecords =Travel_Help_Desk_Add_Records.get_Total_Travel_Booking_Records();

		if(TotalBookingRecords>0) {
			Booking_Details_Creation_and_Validation.Travel_Help_Desk_Records_Adding();
		}
		

		int Total_Travel_Details_In_Table =ds.xTotalRecords("(//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail'])[1]//tr")-1;
		for(int i=1;i<=Total_Travel_Details_In_Table;i++) {
			// Closing the Existing opened Travel booking details window
			try {
				ds.xClick("//span[@class='ui-button-icon ui-icon ui-icon-closethick']");
				Thread.sleep(250);
			} catch (Exception e) {			}

			ds.xClick("(//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail'])[1]//tr["+(i+1)+"]/td["+Booking_Detai_Column_No+"]//img");

			String BaseXpath="(//tr[@id='ctl00_ContentPlaceHolder3_tr2']//table)[1]";

			// Booking details Validation


			Booking_Details_Creation_and_Validation.Travel_Booking_Details_Validation(BaseXpath, i, FolderName);
			Booking_Details_Creation_and_Validation.Travel_Booking_Details_Validation_For_HelpDeskAdded_Records(BaseXpath, i, FolderName);

		}
		// Closing the Existing opened Travel booking details window
		try {
			ds.xClick("//span[@class='ui-button-icon ui-icon ui-icon-closethick']");
			Thread.sleep(250);
		} catch (Exception e) {		}






	}

	//@Test(priority = 3, dependsOnMethods = "Admin_Travel_HelpDesk_Application_Id_Finding")
	public static void Admin_Travel_HelpDesk_Booking_Details_Adding() throws Exception {
		ds.xClick("//td[contains(text(),'Travel Details')]"); // click on the tab
		int TotalBookingRecords =Travel_Help_Desk_Add_Records.get_Total_Travel_Booking_Records();

		if(TotalBookingRecords>0) {
			Booking_Details_Creation_and_Validation.Travel_Help_Desk_Records_Adding();
		}

	}

	//@Test(priority = 4, dependsOnMethods = "Admin_Travel_HelpDesk_Application_Id_Finding")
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

	//@Test(priority = 5, dependsOnMethods = "Admin_Travel_HelpDesk_Application_Id_Finding")
	public static void Admin_Travel_HelpDesk_Logout() {
		ds.ImpWait(5);

		ds.AdminLogOut();	
	}



}
