package Travel_Advance_Approval;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import org.testng.Assert;
import org.testng.TestNG;
import org.testng.annotations.Test;

import All_Travel_Module_Creation_Data_Classes.Travel_Application_Data;
import All_Travel_Module_Creation_Data_Classes.Travel_Application_Data.TravelAdvanceDetails;
import All_Travel_Module_Creation_Data_Classes.Travel_Application_Data.TravelApplicationDetails;
import All_Travel_Module_Creation_Data_Classes.Travel_Settlement_Application_Data;
import All_Travel_Module_Creation_Data_Classes.Travel_User_Details;
import BaseSetup.DriverSetup;
import CommonClasses.Booking_Details_Creation_and_Validation;

public class Admin_Travel_Advance_Approval {

	static String FolderName = "Travel_Advance";
	static DriverSetup ds = new DriverSetup();


	@Test(priority = 1)
	public static void Travel_Advance_User_Login() throws Exception {

		ds.ImpWait(4);

		String URL = Travel_Application_Data.get_Travel_Application_URL();
		String Advance_Approver_Login_ID = Travel_Application_Data.get_Travel_Advance_Approver_Login_ID();

		ds.getURL(URL);
		ds.idSendkeys("txtusename", Advance_Approver_Login_ID);
		ds.idSendkeys("txtpassword", "ultimatixh4m5#");
		ds.idClick("btnlogin");
		try {
	ds.idDropDownSelect("ctl00_ContentPlaceHolder1_left_Emp_Search", "Employee Code");
		} catch (Exception e) {		}
		
	}

	@Test(priority = 1, dependsOnMethods = "Travel_Advance_User_Login")
	public static void Admin_Travel_Advance_Navigate() throws Exception {

		ds.ImpWait(5);

		try {
			ds.xClick("//span[normalize-space()='Loan/Claim']");
			Thread.sleep(500);
			ds.xClick("//span[normalize-space()='Travel']");
			Thread.sleep(500);
			ds.xClick("//span[normalize-space()='Travel Account - Desk']");
		} catch (Exception e) {
			try {
				ds.PageRefresh();
				Thread.sleep(2000);
				ds.xClick("//span[normalize-space()='Loan/Claim']");
				Thread.sleep(500);
				ds.xClick("//span[normalize-space()='Travel']");
				Thread.sleep(500);
				ds.xClick("//span[normalize-space()='Travel Account - Desk']");
			} catch(Exception e1){			
				Travel_Settlement_Application_Data.put_Approved_Travel_Advance_Expense_Amount(0);				
			}			
		}

	}

	@Test(priority = 1, dependsOnMethods = "Admin_Travel_Advance_Navigate")
	public static void Admin_Travel_Advance_Application_Id_Finding() throws Exception {	

		ds.ImpWait(5);

		boolean Travel_Advance_Applicable = false;
		boolean pic =false;
		String Issues ="";

		double total_Travel_Advance_records = TravelAdvanceDetails.get_Total_Travel_Advance_Records();		
		double total_Advance_Amount=0;

		if(total_Travel_Advance_records>0) {
			Travel_Advance_Applicable = true;
			for(int z=1;z<=total_Travel_Advance_records;z++) {
				double amount= TravelAdvanceDetails.get_Travel_Advance_Amount(z);
				total_Advance_Amount=total_Advance_Amount+amount;
			}
		}

		if(Travel_Advance_Applicable == true) {
			String Travel_Application_ID = Travel_Application_Data.get_Travel_Application_ID();

			ds.xClick("//label[normalize-space()='Pending']");

			int Application_Code_Column = 0,
					Approval_Date_Column = 0,
					Employee_Code_Column = 0,
					Employee_Name_Column = 0,
					Branch_Column = 0,
					Manager_Column = 0,
					Advance_Amount_Column = 0,
					Status_Column = 0;

			int total_table_Headers = ds.xTotalRecords("//table[@id='tblrp']//tr[1]/td");
			for(int i=1; i<=total_table_Headers;i++) {
				String HeaderName= ds.XpGetText("//table[@id='tblrp']//tr[1]/td["+i+"]");

				if(HeaderName.contains("Application Code")) {	Application_Code_Column = i;	}

				if(HeaderName.contains("Approval Date")) {	Approval_Date_Column = i;	}

				if(HeaderName.contains("Employee Code")) {	Employee_Code_Column = i;	}

				if(HeaderName.contains("Employee Name")) {	Employee_Name_Column = i;	}

				if(HeaderName.contains("Branch")) {	Branch_Column = i;	}

				if(HeaderName.contains("Manager")) {	Manager_Column = i;	}

				if(HeaderName.contains("Advance Amount")) {	Advance_Amount_Column = i;	}

				if(HeaderName.contains("Status")) {	Status_Column = i;	}				
			}

			int total_table_Records = ds.xTotalRecords("//table[@id='tblrp']//tr");

			// duplication validation

			List<String> DuplicateRecods = new ArrayList<String>();
			for(int i=1; i<total_table_Records;i++) {
				String ApplicationID = ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td["+Application_Code_Column+"]/a");
				DuplicateRecods.add(ApplicationID);
			}
			HashSet<String> set = new HashSet<>(DuplicateRecods);

			if (set.size() < DuplicateRecods.size()) {
				System.err.println("There are duplicates in the Travel Records");	            
				ds.makeRed("x", "//table[@id='tblrp']//tr/td[2]"); 
				ds.TakeScreenshotOnImage("Duplicate Travel Records was Generating in Travel Advance desk Approver Side ","",FolderName);	            
			} else {
				System.out.println("There are No duplicates in the Travel Records in Travel Advance desk Approver Side ");
			}


			for(int i=1; i<total_table_Records;i++) {
				String ApplicationID = ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td["+Application_Code_Column+"]/a");

				if(ApplicationID.equalsIgnoreCase(Travel_Application_ID)) {

					ds.makeGreen("x", "//table[@id='tblrp']//tr["+i+"]/td["+Application_Code_Column+"]/a");

					String Actual_Approval_Date = ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td["+Approval_Date_Column+"]/a").replace("/0", "/");
					String Actual_Employee_Code = ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td["+Employee_Code_Column+"]/a");
					String Actual_Employee_Name = ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td["+Employee_Name_Column+"]/a");
					String Actual_Branch = ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td["+Branch_Column+"]/a");
					String Actual_Manager = ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td["+Manager_Column+"]");
					double Actual_Advance_Amount =Double.valueOf(ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td["+Advance_Amount_Column+"]"));
					String Actual_Status = ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td["+Status_Column+"]");

					String Expected_Approval_Date =ds.DateToString(Travel_Application_Data.get_Today_Date()).replace("/0", "/");
					String Expected_Employee_Code = Travel_Application_Data.get_Travel_Applicant_LoginID().split("@")[0];
					String Expected_Employee_Name = Travel_User_Details.get_Applicant_User_Name();
					String Expected_Branch = Travel_User_Details.get_Applicant_Branch_Name_();
					String Expected_Manager = Travel_User_Details.get_Applicant_Reporting_Manager();
					double Expected_Advance_Amount = total_Advance_Amount;
					String Expected_Status = "Pending";

					if(Actual_Approval_Date.equalsIgnoreCase(Expected_Approval_Date)) {
						ds.makeGreen("x", ("//table[@id='tblrp']//tr["+i+"]/td["+Approval_Date_Column+"]"));
					}else {
						Issues = Issues+"\n In "+i+" Travel Record Data showing Wrong,, "+("Actual_Approval_Date : "+Actual_Approval_Date+" Expected_Approval_Date: "+Expected_Approval_Date);
						ds.makeRed("x", ("//table[@id='tblrp']//tr["+i+"]/td["+Approval_Date_Column+"]"));
						pic = true;
					}

					if(Actual_Employee_Code.equalsIgnoreCase(Expected_Employee_Code)) {
						ds.makeGreen("x", ("//table[@id='tblrp']//tr["+i+"]/td["+Employee_Code_Column+"]"));
					}else {
						Issues = Issues+"\n In "+i+" Travel Record Data showing Wrong,, "+("Actual_Employee_Code : "+Actual_Employee_Code+" Expected_Employee_Code: "+Expected_Employee_Code);
						ds.makeRed("x", ("//table[@id='tblrp']//tr["+i+"]/td["+Employee_Code_Column+"]"));
						pic = true;
					}

					if(Actual_Employee_Name.equalsIgnoreCase(Expected_Employee_Name)) {
						ds.makeGreen("x", ("//table[@id='tblrp']//tr["+i+"]/td["+Employee_Name_Column+"]"));
					}else {
						ds.makeRed("x", ("//table[@id='tblrp']//tr["+i+"]/td["+Employee_Name_Column+"]"));
						pic = true;
						Issues = Issues+"\n In "+i+" Travel Record Data showing Wrong,, "+("Actual_Employee_Name : "+Actual_Employee_Name+" Expected_Employee_Name: "+Expected_Employee_Name);
					}

					if(Actual_Branch.equalsIgnoreCase(Expected_Branch)) {
						ds.makeGreen("x", ("//table[@id='tblrp']//tr["+i+"]/td["+Branch_Column+"]"));
					}else {
						ds.makeRed("x", ("//table[@id='tblrp']//tr["+i+"]/td["+Branch_Column+"]"));
						pic = true;
						Issues = Issues+"\n In "+i+" Travel Record Data showing Wrong,, "+("Actual_Branch : "+Actual_Branch+" Expected_Branch: "+Expected_Branch);
					}

					if(Actual_Manager.contains(Expected_Manager) || Expected_Manager.contains(Actual_Manager)) {
						ds.makeGreen("x", ("//table[@id='tblrp']//tr["+i+"]/td["+Manager_Column+"]"));
					}else {
						ds.makeRed("x", ("//table[@id='tblrp']//tr["+i+"]/td["+Manager_Column+"]"));
						pic = true;
						Issues = Issues+"\n In "+i+" Travel Record Data showing Wrong,, "+("Actual_Manager : "+Actual_Manager+" Expected_Manager: "+Expected_Manager);
					}

					if(Actual_Advance_Amount==(Expected_Advance_Amount)) {
						ds.makeGreen("x", ("//table[@id='tblrp']//tr["+i+"]/td["+Advance_Amount_Column+"]"));
					}else {
						ds.makeRed("x", ("//table[@id='tblrp']//tr["+i+"]/td["+Advance_Amount_Column+"]"));
						pic = true;
						Issues = Issues+"\n In "+i+" Travel Record Data showing Wrong,, "+("Actual_Advance_Amount : "+Actual_Advance_Amount+" Expected_Advance_Amount: "+Expected_Advance_Amount);
					}

					if(Actual_Status.equalsIgnoreCase(Expected_Status)) {
						ds.makeGreen("x", ("//table[@id='tblrp']//tr["+i+"]/td["+Status_Column+"]"));
					}else {
						ds.makeRed("x", ("//table[@id='tblrp']//tr["+i+"]/td["+Status_Column+"]"));
						pic = true;
						Issues = Issues+"\n In "+i+" Travel Record Data showing Wrong,, "+("Actual_Status : "+Actual_Status+" Actual_Status: "+Actual_Status);
					}
					Assert.assertTrue(true);
					
					if(pic==true) {
						ds.TakeScreenshotOnImage("Advance Details showing wrong in records table ",Issues,FolderName);
					}

					ds.xClick("//table[@id='tblrp']//tr["+i+"]/td["+Application_Code_Column+"]/a");
					break;

				}
			}
		}
	}

	@Test(priority = 1, dependsOnMethods = "Admin_Travel_Advance_Application_Id_Finding")
	public static void Admin_Travel_Advance_Applicant_Profile_Validation() throws Exception {


		// User Profile Data at ApproverSide
		String EmployeeName = ds.idGetText("ctl00_ContentPlaceHolder3_txtEmpName");
		String ReportingMangerName = ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder3_ddlEmployeeSupervisor");
		String BranchName = ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder3_ddlBranch");
		String Designation = ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder3_ddlDesig");
		String ApplicationDate = ds.IDGetAttriVal("ctl00_ContentPlaceHolder3_txt_AppDate","value");


		// Expected :: User Profile Data	 	
		String Exp_EmployeeName = Travel_User_Details.get_Applicant_User_Name();
		String Exp_ReportingMangerName = Travel_User_Details.get_Applicant_Reporting_Manager();
		String Exp_BranchName = Travel_User_Details.get_Applicant_Branch_Name_();
		String Exp_Designation = Travel_User_Details.get_Applicant_Designation();
		String Exp_ApplicationDate =Travel_User_Details.get_Applicant_Today_Date();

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
		if( (ReportingMangerName.contains(Exp_ReportingMangerName) && ! ReportingMangerName.isEmpty()) || ( Exp_ReportingMangerName.startsWith("--") && ReportingMangerName.isEmpty()) ) {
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





		// ApplicationDate Validation
		if (ApplicationDate.equalsIgnoreCase(Exp_ApplicationDate)) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_txt_AppDate");
		}else {
			pic=true;
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_txt_AppDate");
			Issues = Issues+"\n "+("Expected: "+Exp_ApplicationDate+" Actual: "+ApplicationDate);
		}

		if(pic==true) {
			ds.TakeScreenshotOnImage("User Profile data in Admin travel Advance Allocation side was not matching with Actual data ",Issues, FolderName);
		}



	}

	@Test(priority = 1, dependsOnMethods = "Admin_Travel_Advance_Application_Id_Finding")
	public static void Admin_Travel_Application_Details_Validation() throws Exception {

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


		ds.xClick("//td[normalize-space()='Travel Details']"); // click on the tab

		int Total_Travel_Details_Table_Headers=ds.xTotalRecords("(//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail'])[1]//th");

		for(int i=1;i<=Total_Travel_Details_Table_Headers;i++) {

			String HeaderName=ds.XpGetText("(//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail'])[1]//th["+i+"]");

			if (HeaderName.contains("Country")) { Country_Column_No = i; Country_Column_Visible = true; }
			if (HeaderName.contains("SO_No_From_To_Place")) { SO_No_From_To_Place_Column_No = i; SO_No_From_To_Place_Column_Visible = true; }
			if (HeaderName.contains("From State")) { From_State_Column_No = i; From_State_Column_Visible = true; }
			if (HeaderName.contains("From City")) { From_City_Column_No = i; From_City_Column_Visible = true; }
			if (HeaderName.contains("To State")) { To_State_Column_No = i; To_State_Column_Visible = true; }
			if (HeaderName.contains("To City")) { To_City_Column_No = i; To_City_Column_Visible = true; }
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
			boolean pic =false;
			String Issues = "";

			String BaseXpath= ("(//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail'])[1]//tr["+(i+1)+"]");



			if( Country_Column_Visible == true ) {
				String Expected_Country = TravelApplicationDetails.get_Travel_Application_Country(i);
				String Actual_Country = ds.XpGetText(BaseXpath+"/td["+Country_Column_No+"]//span[1]");

				if(Expected_Country.equalsIgnoreCase(Actual_Country)) {
					ds.makeGreen("x", (BaseXpath+"/td["+Country_Column_No+"]//span[1]"));
				}else{
					ds.makeRed("x", (BaseXpath+"/td["+Country_Column_No+"]//span[1]"));
					pic=true;
					Issues = Issues+"\n "+("Expected_Country : "+Expected_Country+", Actual_Country : "+Actual_Country);
				}	
			}


			if( SO_No_From_To_Place_Column_Visible == true ) {
				String Expected_SO_No_From_To_Place = TravelApplicationDetails.get_Travel_Application_SO_No__FromToPlace(i);
				String Actual_SO_No_From_To_Place = ds.XpGetText(BaseXpath+"/td["+SO_No_From_To_Place_Column_No+"]//span[1]");

				if(Expected_SO_No_From_To_Place.equalsIgnoreCase(Actual_SO_No_From_To_Place)) {
					ds.makeGreen("x", (BaseXpath+"/td["+SO_No_From_To_Place_Column_No+"]//span[1]"));
				}else{
					ds.makeRed("x", (BaseXpath+"/td["+SO_No_From_To_Place_Column_No+"]//span[1]"));
					pic=true;
					Issues = Issues+"\n "+("Expected_SO_No_From_To_Place : "+Expected_SO_No_From_To_Place+", Actual_SO_No_From_To_Place : "+Actual_SO_No_From_To_Place);
				}	
			}


			if( From_State_Column_Visible == true ) {
				String Expected_From_State = TravelApplicationDetails.get_Travel_Application_From_State(i);
				String Actual_From_State = ds.XpGetText(BaseXpath+"/td["+From_State_Column_No+"]//span[1]");

				if(Expected_From_State.equalsIgnoreCase(Actual_From_State)) {
					ds.makeGreen("x", (BaseXpath+"/td["+From_State_Column_No+"]//span[1]"));
				}else{
					ds.makeRed("x", (BaseXpath+"/td["+From_State_Column_No+"]//span[1]"));
					pic=true;
					Issues = Issues+"\n "+("Expected_From_State : "+Expected_From_State+", Actual_From_State: "+Actual_From_State);
				}	
			}


			if( From_City_Column_Visible == true ) {
				String Expected_From_City = TravelApplicationDetails.get_Travel_Application_From_City(i);
				String Actual_From_City = ds.XpGetText(BaseXpath+"/td["+From_City_Column_No+"]//span[1]");

				if(Expected_From_City.equalsIgnoreCase(Actual_From_City)) {
					ds.makeGreen("x", (BaseXpath+"/td["+From_City_Column_No+"]//span[1]"));
				}else{
					ds.makeRed("x", (BaseXpath+"/td["+From_City_Column_No+"]//span[1]"));
					pic=true;
					Issues = Issues+"\n "+("Expected_From_City : "+Expected_From_City+", Actual_From_City: "+Actual_From_City);
				}	
			}


			if( To_State_Column_Visible == true ) {
				String Expected_To_State = TravelApplicationDetails.get_Travel_Application_To_State(i);
				String Actual_To_State = ds.XpGetText(BaseXpath+"/td["+To_State_Column_No+"]//span[1]");


				if(Expected_To_State.equalsIgnoreCase(Actual_To_State)) {
					ds.makeGreen("x", (BaseXpath+"/td["+To_State_Column_No+"]//span[1]"));
				}else{
					ds.makeRed("x", (BaseXpath+"/td["+To_State_Column_No+"]//span[1]"));
					pic=true;
					Issues = Issues+"\n "+("Expected_To_State : "+Expected_To_State+", Actual_To_State: "+Actual_To_State);
				}	
			}


			if( To_City_Column_Visible == true ) {
				String Expected_To_City = TravelApplicationDetails.get_Travel_Application_To_City(i);
				String Actual_To_City = ds.XpGetText(BaseXpath+"/td["+To_City_Column_No+"]//span[1]");


				if(Expected_To_City.equalsIgnoreCase(Actual_To_City)) {
					ds.makeGreen("x", (BaseXpath+"/td["+To_City_Column_No+"]//span[1]"));
				}else{
					ds.makeRed("x", (BaseXpath+"/td["+To_City_Column_No+"]//span[1]"));
					pic=true;
					Issues = Issues+"\n "+("Expected_To_City : "+Expected_To_City+", Actual_To_City: "+Actual_To_City);
				}	
			}


			if( Reason_Column_Visible == true ) {
				String Expected_Reason = TravelApplicationDetails.get_Travel_Application_Reason(i);
				String Actual_Reason = ds.XpGetText(BaseXpath+"/td["+Reason_Column_No+"]//span[1]");


				if(Expected_Reason.equalsIgnoreCase(Actual_Reason)) {
					ds.makeGreen("x", (BaseXpath+"/td["+Reason_Column_No+"]//span[1]"));
				}else{
					ds.makeRed("x", (BaseXpath+"/td["+Reason_Column_No+"]//span[1]"));
					pic=true;
					Issues = Issues+"\n "+("Expected_Reason : "+Expected_Reason+", Actual_Reason: "+Actual_Reason);
				}	
			}


			if( Project_Column_Visible == true ) {
				String Expected_Project = TravelApplicationDetails.get_Travel_Application_Project(i);
				String Actual_Project = ds.XpGetText(BaseXpath+"/td["+Project_Column_No+"]//span[1]");


				if(Expected_Project.equalsIgnoreCase(Actual_Project)) {
					ds.makeGreen("x", (BaseXpath+"/td["+Project_Column_No+"]//span[1]"));
				}else{
					ds.makeRed("x", (BaseXpath+"/td["+Project_Column_No+"]//span[1]"));
					pic=true;
					Issues = Issues+"\n "+("Expected_Project : "+Expected_Project+", Actual_Project: "+Actual_Project);
				}	
			}


			if( Purpose_Company_Name_Column_Visible == true ) {
				String Expected_Purpose_Company_Name = TravelApplicationDetails.get_Travel_Application_Purpose_Company(i);
				String Actual_Purpose_Company_Name = ds.XpGetText(BaseXpath+"/td["+Purpose_Company_Name_Column_No+"]//span[1]");


				if(Expected_Purpose_Company_Name.equalsIgnoreCase(Actual_Purpose_Company_Name)) {
					ds.makeGreen("x", (BaseXpath+"/td["+Purpose_Company_Name_Column_No+"]//span[1]"));
				}else{
					ds.makeRed("x", (BaseXpath+"/td["+Purpose_Company_Name_Column_No+"]//span[1]"));
					pic=true;
					Issues = Issues+"\n "+("Expected_Purpose_Company_Name : "+Expected_Purpose_Company_Name+", Actual_Purpose_Company_Name: "+Actual_Purpose_Company_Name);
				}	
			}


			if( Instruct_By_Column_Visible == true ) {
				String Expected_Instruct_By = TravelApplicationDetails.get_Travel_Application_Instruct_By(i);
				String Actual_Instruct_By = ds.XpGetText(BaseXpath+"/td["+Instruct_By_Column_No+"]//span[1]");


				if(Expected_Instruct_By.equalsIgnoreCase(Actual_Instruct_By)) {
					ds.makeGreen("x", (BaseXpath+"/td["+Instruct_By_Column_No+"]//span[1]"));
				}else{
					ds.makeRed("x", (BaseXpath+"/td["+Instruct_By_Column_No+"]//span[1]"));
					pic=true;
					Issues = Issues+"\n "+("Expected_Instruct_By : "+Expected_Instruct_By+", Actual_Instruct_By: "+Actual_Instruct_By);
				}	
			}


			if( Departure_Date_Column_Visible == true ) {
				String Expected_Departure_Date = ds.DateToString(TravelApplicationDetails.get_Travel_Application_From_Departure_Date(i));
				String Actual_Departure_Date = ds.XpGetText(BaseXpath+"/td["+ Departure_Date_Column_No+"]//span[1]");


				if(Expected_Departure_Date.equalsIgnoreCase(Actual_Departure_Date)) {
					ds.makeGreen("x", (BaseXpath+"/td["+ Departure_Date_Column_No+"]//span[1]"));
				}else{
					ds.makeRed("x", (BaseXpath+"/td["+ Departure_Date_Column_No+"]//span[1]"));
					pic=true;
					Issues = Issues+"\n "+("Expected_Departure_Date : "+Expected_Departure_Date+", Actual_Departure_Date: "+Actual_Departure_Date);
				}	
			}

			if( Period_Column_Visible == true ) {
				double Expected_Period = TravelApplicationDetails.get_Travel_Application_Period(i);
				double Actual_Period =Double.valueOf( ds.XpGetText(BaseXpath+"/td["+Period_Column_No+"]//span[1]"));

				if(Expected_Period==(Actual_Period)) {
					ds.makeGreen("x", (BaseXpath+"/td["+Period_Column_No+"]//span[1]"));
				}else{
					ds.makeRed("x", (BaseXpath+"/td["+Period_Column_No+"]//span[1]"));
					pic=true;
					Issues = Issues+"\n "+("Expected_Period : "+Expected_Period+", Actual_Period: "+Actual_Period);
				}	
			}


			if( To_Date_Column_Visible == true ) {
				String Expected_To_Date = ds.DateToString(TravelApplicationDetails.get_Travel_Application_To_Date(i));
				String Actual_To_Date = ds.XpGetText(BaseXpath+"/td["+To_Date_Column_No+"]//span[1]");


				if(Expected_To_Date.equalsIgnoreCase(Actual_To_Date)) {
					ds.makeGreen("x", (BaseXpath+"/td["+To_Date_Column_No+"]//span[1]"));
				}else{
					ds.makeRed("x", (BaseXpath+"/td["+To_Date_Column_No+"]//span[1]"));
					pic=true;
					Issues = Issues+"\n "+("Expected_To_Date : "+Expected_To_Date+", Actual_To_Date: "+Actual_To_Date);
				}	
			}


			if( Remarks_Column_Visible == true ) {
				String Expected_Remarks = TravelApplicationDetails.get_Travel_Application_Remarks(i);
				String Actual_Remarks = ds.XpGetText(BaseXpath+"/td["+Remarks_Column_No+"]//span[1]");


				if(Expected_Remarks.contains(Actual_Remarks)) {
					ds.makeGreen("x", (BaseXpath+"/td["+Remarks_Column_No+"]//span[1]"));
				}else{
					ds.makeRed("x", (BaseXpath+"/td["+Remarks_Column_No+"]//span[1]"));
					pic=true;
					Issues = Issues+"\n "+("Expected_Remarks : "+Expected_Remarks+", Actual_Remarks: "+Actual_Remarks);
				}	
			}

			if(pic==true) {
				ds.TakeScreenshotOnImage("Not showing the Travel data in the Record "+i+"",Issues, FolderName);
			}
		}


	}

	@Test(priority = 2, dependsOnMethods = "Admin_Travel_Advance_Application_Id_Finding")
	public static void Admin_Travel_Advance_Booking_Details_Validation() throws Exception {
		ds.ImpWait(5);
		ds.xClick("//td[normalize-space()='Other Detail']"); 
		String BaseXpath="//table[@id='ctl00_ContentPlaceHolder3_Grv_Other']";

		Booking_Details_Creation_and_Validation.Travel_Booking_Details_Validation(BaseXpath,FolderName);

	}

	@Test(priority = 3, dependsOnMethods = "Admin_Travel_Advance_Application_Id_Finding")
	public static void Admin_Travel_Advance_Details_Validation_And_Approval() throws Exception {
		ds.ImpWait(5);
		double Total_Aproved_Advanced_Amount =0;

		ds.xClick("//td[normalize-space()='Advance Amount Details']");
		int total_Travel_Advance_Records = ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder3_grv_AdvanceDetail']//tr")-2;
		for(int i =1; i<=total_Travel_Advance_Records; i++) {

			String AdvanceName= ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder3_grv_AdvanceDetail']//tr["+(i+1)+"]/td[2]//span");

			double total_Travel_Advance_records_In_Excel = TravelAdvanceDetails.get_Total_Travel_Advance_Records();
			for(int j =1; j<=total_Travel_Advance_records_In_Excel; j++) {
				String AdvanceName_In_Excel= TravelAdvanceDetails.get_Travel_Advance_Type(j);
				boolean pic = false;
				String Issues ="";
				if(AdvanceName.equalsIgnoreCase(AdvanceName_In_Excel)) {

					ds.makeGreen("x", ("//table[@id='ctl00_ContentPlaceHolder3_grv_AdvanceDetail']//tr["+(i+1)+"]/td[2]//span"));

					double Actual_Amount=Double.valueOf( ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder3_grv_AdvanceDetail']//tr["+(i+1)+"]/td[3]//span"));
					String Actual_DesCription= ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder3_grv_AdvanceDetail']//tr["+(i+1)+"]/td[4]//span");

					double Amount_In_Excel=TravelAdvanceDetails.get_Travel_Advance_Amount(j);
					String DesCription_In_Excel= TravelAdvanceDetails.get_Travel_Advance_Description(j);

					Total_Aproved_Advanced_Amount=Total_Aproved_Advanced_Amount+Actual_Amount;

					// Amount Validation
					if(Actual_Amount==Amount_In_Excel) {
						ds.makeGreen("x", ("//table[@id='ctl00_ContentPlaceHolder3_grv_AdvanceDetail']//tr["+(i+1)+"]/td[3]//span"));
					}else {
						ds.makeRed("x", ("//table[@id='ctl00_ContentPlaceHolder3_grv_AdvanceDetail']//tr["+(i+1)+"]/td[3]//span"));
						pic = true;
						Issues = Issues +"\n In "+i+" Advance Record data showing Wrong "+("Expected Amount:"+Amount_In_Excel+" Actual Amount:"+Actual_Amount);
					}

					// Description Validation
					if(Actual_DesCription.equalsIgnoreCase(DesCription_In_Excel)) {
						ds.makeGreen("x", ("//table[@id='ctl00_ContentPlaceHolder3_grv_AdvanceDetail']//tr["+(i+1)+"]/td[4]//span"));
					}else {
						ds.makeRed("x", ("//table[@id='ctl00_ContentPlaceHolder3_grv_AdvanceDetail']//tr["+(i+1)+"]/td[4]//span"));
						pic = true;
						Issues = Issues +"\n In "+i+" Advance Record data showing Wrong "+("Expected DesCription:"+DesCription_In_Excel+" Actual_DesCription:"+Actual_DesCription);

					}

				}
				if(pic==true) {
					ds.TakeScreenshotOnImage("In Travel Advance details showing wrong details in the admin side advance approval ",Issues, FolderName);
				}
			}

		}

		// Application Approval
		String Approval = Travel_Application_Data.get_Travel_Advance_Approval();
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
		if(approvalMessage.contains("successfully")) {
			ds.xClick("//button[normalize-space()='OK']");
		}		

		if(Approval.equalsIgnoreCase("Approve")) {
			ds.xClick("//label[normalize-space()='Approved']");
			Travel_Settlement_Application_Data.put_Approved_Travel_Advance_Expense_Amount(Total_Aproved_Advanced_Amount);
		}else{
			ds.xClick("//label[normalize-space()='Rejected']");			
			Travel_Settlement_Application_Data.put_Approved_Travel_Advance_Expense_Amount(0);
		}

		// Validating the application as per approval in table
		int Application_Code_Column = 0;
		int total_table_Headers = ds.xTotalRecords("//table[@id='tblrp']//tr[1]/td");
		for(int i=1; i<=total_table_Headers;i++) {
			String HeaderName= ds.XpGetText("//table[@id='tblrp']//tr[1]/td["+i+"]");

			if(HeaderName.contains("Application Code")) {
				Application_Code_Column = i;
			}
		}

		String Travel_Application_ID = Travel_Application_Data.get_Travel_Application_ID();
		int total_table_Records = ds.xTotalRecords("//table[@id='tblrp']//tr")-1;

		for(int i=1; i<=total_table_Records;i++) {
			String ApplicationID = ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td["+Application_Code_Column+"]/a");			
			if(ApplicationID.equalsIgnoreCase(Travel_Application_ID)) {
				ds.makeGreen("x", "//table[@id='tblrp']//tr["+i+"]/td["+Application_Code_Column+"]/a");
								
				Assert.assertTrue(true);
				break;
			}
		}


	}

	@Test(priority = 4, dependsOnMethods = "Admin_Travel_Advance_Details_Validation_And_Approval")
	public static void Admin_Travel_Advance_Logout() {

		ds.AdminLogOut();	
	}

	@Test(dependsOnMethods = "Admin_Travel_Advance_Logout")
	public static void Advance_Amount_Alocation() throws Exception {
		String Approval = Travel_Application_Data.get_Travel_Advance_Approval();
		
		if(Approval.contains("Approve")) {
			
			TestNG testng = new TestNG();
	        testng.setTestClasses(new Class[] { Travel_Payment_Process.Admin_Advance_Payment_Process.class });  // Add your test class
	        testng.run();
		}
		
		
	}





}
