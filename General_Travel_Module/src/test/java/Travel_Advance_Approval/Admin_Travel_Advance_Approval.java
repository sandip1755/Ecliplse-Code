package Travel_Advance_Approval;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.testng.Assert;
import org.testng.annotations.Test;

import All_Travel_Module_Creation_Data_Classes.Travel_Application_Data;
import All_Travel_Module_Creation_Data_Classes.Travel_Application_Data.TravelAdvanceDetails;
import All_Travel_Module_Creation_Data_Classes.Travel_Application_Data.TravelApplicationDetails;
import All_Travel_Module_Creation_Data_Classes.Travel_Settlement_Application_Data;
import All_Travel_Module_Creation_Data_Classes.Travel_User_Details;
import BaseSetup.DriverSetup;
import CommonClasses.Booking_Details_Creation_and_Validation;
import Travel_Payment_Process.Payment_Process_Data;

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

		int Country_Column_No = 0,SO_No_From_To_Place_Column_No = 0,From_State_Column_No = 0,From_City_Column_No = 0,To_State_Column_No = 0,To_City_Column_No = 0,
				Reason_Column_No = 0,Project_Column_No = 0,Purpose_Company_Name_Column_No = 0,Instruct_By_Column_No = 0,Departure_Date_Column_No = 0,
				To_Date_Column_No = 0,Remarks_Column_No = 0,Period_Column_No = 0;

		boolean Country_Column_Visible = false,SO_No_From_To_Place_Column_Visible = false,From_State_Column_Visible = false,
				From_City_Column_Visible = false,To_State_Column_Visible = false,To_City_Column_Visible = false,Reason_Column_Visible = false,
				Project_Column_Visible = false,Purpose_Company_Name_Column_Visible = false,Instruct_By_Column_Visible = false,
				Departure_Date_Column_Visible = false,To_Date_Column_Visible = false,Period_Column_Visible = false,Remarks_Column_Visible = false;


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

//	@Test(dependsOnMethods = "Admin_Travel_Advance_Logout")
//	public static void Advance_Amount_Alocation() throws Exception {
//		String Approval = Travel_Application_Data.get_Travel_Advance_Approval();
//		
//		if(Approval.contains("Approve")) {			
//			TestNG testng = new TestNG();
//	        testng.setTestClasses(new Class[] { Travel_Payment_Process.Admin_Advance_Payment_Process.class });  // Add your test class
//	        testng.run();
//		}
//	}

	static String Folder ="Admin_Advance_Payment_Process";


	@Test(dependsOnMethods = "Admin_Travel_Advance_Logout")
	public static void Admin_Side_Travel_Advance_Payment_Approver_Login() throws Exception {

		ds.ImpWait(4);
		String URL = Travel_Application_Data.get_Travel_Application_URL();
		String AdminLoginID = Payment_Process_Data.get_Advance_Payment_UserID();

		ds.getURL(URL);
		ds.idSendkeys("txtusename", AdminLoginID);
		ds.idSendkeys("txtpassword", "ultimatixh4m5#");
		ds.idClick("btnlogin");

		ds.idDropDownSelect("ctl00_ContentPlaceHolder1_left_Emp_Search", "Employee Code");
	}

	@Test(priority = 1,dependsOnMethods = "Admin_Side_Travel_Advance_Payment_Approver_Login")
	public static void Admin_Side_Travel_Advance_Payment_Process_Approval() throws Exception {
		String Applicant = Travel_User_Details.get_Applicant_User_ID();

		ds.ImpWait(4);

		ds.xClick("//span[normalize-space()='Salary Details']");
		ds.xClick("//span[normalize-space()='Other Payment Process']");
		ds.xClick("//span[normalize-space()='Payment Process']");

		ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");		

		ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlAddProcess", "Travel Advance Amount");
		ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlEmp", Applicant);

		double PaymentAmount = Travel_Settlement_Application_Data.get_Approved_Travel_Advance_Expense_Amount();
		boolean pic =false;
		String Issues = "";
		ds.idClick("ctl00_ContentPlaceHolder2_btn_go_filter");

		try {
			String Message =ds.XpGetText("//h2[@id='swal2-title']");

			if(Message.equalsIgnoreCase("No Pending Travel Advance Amount exists for selected month.")) {
				ds.TakeScreenshotOnImage("Approved Travel Advance Application was not showing In the Travel Advance Amount Payment side ","",Folder);
				ds.ClickOkButton();
				Assert.assertTrue(false);
			}


		} catch (Exception e) {		}

		{
			int totalHeaders = ds.xTotalRecords("//table[@class='jsgrid-table']//th");

			int Travel_Approval_Code_Column_No = 0,Travel_Date_Column_No = 0,Employee_Name_Column_No = 0,Amount_Column_No = 0,Document_Status_Column_No = 0;
			boolean Travel_Date_Visible = false,Employee_Name_Visible = false,Amount_Visible = false,Document_Status_Visible = false;

			for(int i =1;i<=totalHeaders;i++) {
				String Header = ds.XpGetText("//table[@class='jsgrid-table']//th["+i+"]");

				if(Header.contains("Travel Approval Code")) {Travel_Approval_Code_Column_No=i;}
				else if(Header.contains("Travel Date")) {Travel_Date_Column_No=i;Travel_Date_Visible = true;}
				else if(Header.contains("Employee Name")) {Employee_Name_Column_No=i;Employee_Name_Visible = true;}
				else if(Header.contains("Amount")) {Amount_Column_No=i;Amount_Visible = true;}
				else if(Header.contains("Document Status")) {Document_Status_Column_No=i;Document_Status_Visible = true;}

			}

			String  Travel_Approval_Code = "",Travel_Date = "",Employee_Name = "",Document_Status = "";
			double Amount = 0;

			String BaseXpath =("(//table[@class='jsgrid-table'])[2]/tbody//tr");
			int totalRecords = ds.xTotalRecords(BaseXpath);

			String Expected_Travel_ApprovalCode = Travel_Application_Data.get_Travel_Application_ID();
			String ExpectedTravelDate =ds.DateToString(Travel_Application_Data.get_Today_Date());
			String Expected_Employee_Name = Travel_User_Details.get_Applicant_User_Name();
			double Expected_Amount = PaymentAmount;
			String Expected_Document_Status = Travel_Application_Data.get_Docuement_Recived_Status();


			for(int i =1;i<=totalRecords;i++) {

				Travel_Approval_Code = ds.XpGetText(BaseXpath+"["+i+"]/td["+Travel_Approval_Code_Column_No+"]");
				if(Travel_Approval_Code.equalsIgnoreCase(Expected_Travel_ApprovalCode)) {

					if(Travel_Date_Visible  == true ){
						Travel_Date = ds.XpGetText(BaseXpath+"["+i+"]/td["+Travel_Date_Column_No+"]");
						if(Travel_Date.equalsIgnoreCase(ExpectedTravelDate)) {
							ds.makeGreen("x", (BaseXpath+"["+i+"]/td["+Travel_Date_Column_No+"]"));
						}else {
							ds.makeRed("x", (BaseXpath+"["+i+"]/td["+Travel_Date_Column_No+"]"));
							pic =true;
							Issues = Issues+"\n "+"Travel Date showing Wrong, Expected :"+ExpectedTravelDate+" , Actual: "+Travel_Date;
						}
					}
					if(Employee_Name_Visible  == true ){
						Employee_Name = ds.XpGetText(BaseXpath+"["+i+"]/td["+Employee_Name_Column_No+"]");

						if(Employee_Name.contains(Expected_Employee_Name)) {
							ds.makeGreen("x", (BaseXpath+"["+i+"]/td["+Employee_Name_Column_No+"]"));
						}else {
							ds.makeRed("x", (BaseXpath+"["+i+"]/td["+Employee_Name_Column_No+"]"));
							pic =true;
							Issues = Issues+"\n "+"Employee_Name showing Wrong, Expected :"+Expected_Employee_Name+" , Actual: "+Employee_Name;
						}
					}
					if(Amount_Visible  == true ){
						Amount = Double.valueOf(ds.XpGetText(BaseXpath+"["+i+"]/td["+Amount_Column_No+"]"));

						if(Amount==(Expected_Amount)) {
							ds.makeGreen("x", (BaseXpath+"["+i+"]/td["+Amount_Column_No+"]"));
						}else {
							ds.makeRed("x", (BaseXpath+"["+i+"]/td["+Amount_Column_No+"]"));
							pic =true;
							Issues = Issues+"\n "+"Advance Amount showing Wrong, Expected Advance Amount:"+Expected_Amount+" , Actual Advance Amount: "+Amount;							
						}
					}
					if(Document_Status_Visible  == true ){
						Document_Status = ds.XpGetText(BaseXpath+"["+i+"]/td["+Document_Status_Column_No+"]");

						if(Document_Status.equalsIgnoreCase(Expected_Document_Status)) {
							ds.makeGreen("x", (BaseXpath+"["+i+"]/td["+Document_Status_Column_No+"]"));
						}else {
							ds.makeRed("x", (BaseXpath+"["+i+"]/td["+Document_Status_Column_No+"]"));
							pic =true;
							Issues = Issues+"\n "+"Document_Status showing Wrong, Expected :"+Expected_Document_Status+" , Actual: "+Document_Status;
						}
					}
					ds.xClick(BaseXpath+"["+i+"]/td["+2+"]//input");

					break;
				}
				else if(totalRecords==i) {
					ds.TakeScreenshotOnImage("Expected Travel Applciation code was not showing in the Travel payment Process ", "Expected Travel Approval code :"+Expected_Travel_ApprovalCode+" , Actual Travel approval code :"+Travel_Approval_Code+" ",Folder);
					Assert.assertTrue(false);
				}
			}

			if(pic == true) {
				ds.TakeScreenshotOnImage("Payment data showing wrong in the travel Information in payment process ", Issues,Folder);
				pic = false;
				Issues = "";
			}
		}


		ds.idClick("ctl00_ContentPlaceHolder2_btnNext");

		{

			int Emp_Code_Column_No = 0,Bank_Name_Column_No = 0,Account_No_Column_No = 0,Payment_Column_No = 0,Cheque_No_UTI_No_Column_no = 0,Payment_Date_Column_no = 0,Net_Salary_Column_No = 0,
					Status_Column_No = 0,Process_Column_No = 0,Employee_Name_Column_No = 0;

			boolean Bank_Name_Column_Visible = false,Account_No_Column_Visible = false,Payment_Column_Visible = false,Cheque_No_UTI_No_Column_Visible = false,
					Payment_Date_Column_Visible = false,Net_Salary_Column_Visible = false,Status_Column_Visible = false,Process_Column_Visible = false,Employee_Name_Visible = false ;

			int totalHeaders = ds.xTotalRecords("//table[@id='tblprocess']//th");

			for(int i =1;i<=totalHeaders;i++) {
				String Header = ds.XpGetText("//table[@id='tblprocess']//th["+i+"]").trim();

				System.out.println(Header);

				if(Header.contains("Emp Code")) { Emp_Code_Column_No = i; }
				else if(Header.contains("Employee Name")) { Employee_Name_Visible = true; Employee_Name_Column_No = i;}
				else if(Header.contains("Bank Name")) { Bank_Name_Column_No = i; Bank_Name_Column_Visible = true; }
				else if(Header.contains("A/C No.")) { Account_No_Column_No = i; Account_No_Column_Visible = true; }
				else if(Header.equalsIgnoreCase("Payment")) { Payment_Column_No = i; Payment_Column_Visible = true; }
				else if(Header.contains("Cheque No") || Header.contains("UTI No")||Header.contains("Cheque No / UTI No")) { Cheque_No_UTI_No_Column_no = i; Cheque_No_UTI_No_Column_Visible = true; }
				else if(Header.contains("Payment Date")) { Payment_Date_Column_no = i; Payment_Date_Column_Visible = true; }
				else if(Header.contains("Net Salary")) { Net_Salary_Column_No = i; Net_Salary_Column_Visible = true; }
				else if(Header.contains("Status")) { Status_Column_No = i; Status_Column_Visible = true; }
				else if(Header.contains("Process")) { Process_Column_No = i; Process_Column_Visible = true; }

			}


			String Expected_Emp_Code = Travel_User_Details.get_Applicant_User_ID();
			String Expected_Bank_Name = Travel_User_Details.get_Bank_Name();
			String Expected_Account_No = Travel_User_Details.get_Bank_Account_No();
			String Expected_Payment = "Bank Transfer";
			String Expected_Cheque_No_UTI_No = Payment_Process_Data.get_Advance_Payment_Approval_Cheque_No();
			Date Expected_Payment_Date  = Travel_Application_Data.get_Today_Date();
			double Expected_Net_Salary = PaymentAmount;
			String Expected_Status = Payment_Process_Data.get_Advance_Payment_Approval_Status_Selection();
			String Expected_Process = "Travel Advance Amount";
			String Expected_Employee_Name = Travel_User_Details.get_Applicant_User_Name();

			int totalRecords = ds.xTotalRecords("//table[@id='tblprocess']/tbody//tr");
			for(int i =1;i<=totalRecords;i++) {
				String Emp_Code = ds.XpGetText("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Emp_Code_Column_No+"]");
				if(Emp_Code.equalsIgnoreCase(Expected_Emp_Code)) {


					String Employee_Name = ds.XpGetText("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Employee_Name_Column_No+"]");
					String Bank_Name = ds.XpGetText("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Bank_Name_Column_No+"]");
					String Account_No = ds.XpGetText("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Account_No_Column_No+"]");
					String Payment = ds.XpGetText("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Payment_Column_No+"]");
					double Net_Salary =Double.valueOf(ds.XpGetText("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Net_Salary_Column_No+"]"));
					String Process = ds.XpGetText("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Process_Column_No+"]");

					if(Employee_Name_Visible) {
						if(Employee_Name.contains(Expected_Employee_Name)) {
							ds.makeGreen("x", ("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Employee_Name_Column_No+"]"));
						}else {
							ds.makeRed("x", ("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Employee_Name_Column_No+"]"));
							pic =true;
							Issues = Issues+"\n "+"Employee_Name showing wrong, Expected_Employee_Name :"+Expected_Employee_Name+" Actual Employee_Name :"+Employee_Name; 
						}
					}

					if(Bank_Name_Column_Visible) {
						if(Bank_Name.contains(Expected_Bank_Name)) {
							ds.makeGreen("x", ("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Bank_Name_Column_No+"]"));
						}else {
							ds.makeRed("x", ("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Bank_Name_Column_No+"]"));
							pic =true;
							Issues = Issues+"\n "+"Bank_Name showing wrong, Expected_Bank_Name :"+Expected_Bank_Name+" Actual Bank_Name :"+Bank_Name; 
						}
					}

					if(Account_No_Column_Visible) {
						if(Account_No.contains(Expected_Account_No) ||(Expected_Account_No.equals("0")&&(Account_No.isBlank()||Account_No.isEmpty()))) {
							ds.makeGreen("x", ("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Account_No_Column_No+"]"));
						}else {
							ds.makeRed("x", ("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Account_No_Column_No+"]"));
							pic =true;
							Issues = Issues+"\n "+"Account_No showing wrong, Expected_Account_No :"+Expected_Account_No+" Actual Account_No :"+Account_No; 
						}
					}

					if(Payment_Column_Visible) {
						if(Payment.contains(Expected_Payment)) {
							ds.makeGreen("x", ("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Payment_Column_No+"]"));
						}else {
							ds.makeRed("x", ("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Payment_Column_No+"]"));
							pic =true;
							Issues = Issues+"\n "+"Account_No showing wrong, Expected_Account_No :"+Expected_Payment+" Actual Account_No :"+Payment; 
						}
					}

					if(Net_Salary_Column_Visible) {
						if(Net_Salary==(Expected_Net_Salary)) {
							ds.makeGreen("x", ("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Net_Salary_Column_No+"]"));
						}else {
							ds.makeRed("x", ("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Net_Salary_Column_No+"]"));
							pic =true;
							Issues = Issues+"\n "+"Advance Amount showing wrong, Expected Advance Amount :"+Expected_Net_Salary+" Actual Advance Amount :"+Net_Salary; 
							
						}
					}

					if(Process_Column_Visible) {
						if(Process.contains(Expected_Process)) {
							ds.makeGreen("x", ("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Process_Column_No+"]"));
						}else {
							ds.makeRed("x", ("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Process_Column_No+"]"));
							pic =false;
							Issues = Issues+"\n "+"Process showing wrong, Expected_Process :"+Expected_Process+" Actual Process :"+Process; 
						}
					}

					if(Cheque_No_UTI_No_Column_Visible) {
						ds.xSendkeys("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Cheque_No_UTI_No_Column_no+"]//input",Expected_Cheque_No_UTI_No);					

					}
					if(Payment_Date_Column_Visible) {
						ds.xSelectDate ("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Payment_Date_Column_no+"]/input",Expected_Payment_Date);

					}
					if(Status_Column_Visible) {
						ds.xDropDownSelect("//table[@id='tblprocess']/tbody//tr["+i+"]/td["+Status_Column_No+"]/select",Expected_Status);

					}

					if(pic ==true) {
						ds.TakeScreenshotOnImage("Data showing wrong in the Payment Process ",Issues,Folder);
					}

					ds.idClick("ctl00_ContentPlaceHolder2_btnFinish");
					String message = ds.getPopUpMessage();
					if(message.contains("Success")) {
						ds.ClickOkButton();
					}
				}else if(totalRecords==i) {
					Assert.assertTrue(false);
					ds.TakeScreenshotOnImage("Application Was Not Found in the Payment Process page ", "",Folder);
				}
			}
		}
	}

	@Test(priority =1,dependsOnMethods = "Admin_Side_Travel_Advance_Payment_Process_Approval" )
	//@Test(priority =2,dependsOnMethods = "Admin_Side_Travel_Advance_Payment_Approver_Login" )
	public static void Admin_Side_Approved_Travel_Advance_Payment_Validation() throws Exception {


		ds.ImpWait(4);
		ds.xClick("//span[normalize-space()='Salary Details']");
		ds.xClick("//span[normalize-space()='Other Payment Process']");
		ds.xClick("//span[normalize-space()='Payment Process']");
		ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlSearchProcess", "Travel Advance Amount");
		ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlstatus", "All");
		ds.idClick("ctl00_ContentPlaceHolder2_btn_go");

		Thread.sleep(5000);
		
		boolean pic =false;
		String Issues = "";

		
		
		int Emp_Code_Column_No = 0, Employee_Name_Column_No = 0, Branch_Name_Column_No = 0, For_Date_Column_No = 0,
			    Payment_Mode_Column_No = 0, Payment_Date_Column_No = 0, Claim_Name_Column_No = 0,
			    Cheque_No_UTI_No_Column_No = 0, Net_Amount_Column_No = 0, Status_Column_No = 0, Process_Column_No = 0,Voucher_Column_No;

			boolean Employee_Name_Visible = false, Branch_Name_Visible = false, For_Date_Visible = false,
			    Payment_Mode_Visible = false, Payment_Date_Visible = false, Claim_Name_Visible = false,
			    Cheque_No_UTI_No_Visible = false, Net_Amount_Visible = false, Status_Visible = false, Process_Visible = false;

			int totalHeaders = ds.xTotalRecords("//table[@id='tblrp']//tr[1]/td");
			Voucher_Column_No = totalHeaders;
			for (int i = 1; i <= totalHeaders; i++) {
			    String Header = ds.XpGetText("//table[@id='tblrp']//tr[1]/td[" + i + "]").trim();

			    if (Header.contains("Employee Code")) Emp_Code_Column_No = i;
			    else if (Header.contains("Employee Name")) { Employee_Name_Column_No = i; Employee_Name_Visible = true; }
			    else if (Header.contains("Branch Name")) { Branch_Name_Column_No = i; Branch_Name_Visible = true; }
			    else if (Header.contains("For Date")) { For_Date_Column_No = i; For_Date_Visible = true; }
			    else if (Header.contains("Payment Mode")) { Payment_Mode_Column_No = i; Payment_Mode_Visible = true; }
			    else if (Header.contains("Payment Date")) { Payment_Date_Column_No = i; Payment_Date_Visible = true; }
			    else if (Header.contains("Claim Name")) { Claim_Name_Column_No = i; Claim_Name_Visible = true; }
			    else if (Header.contains("Cheque No") || Header.contains("UTI No")) { Cheque_No_UTI_No_Column_No = i; Cheque_No_UTI_No_Visible = true; }
			    else if (Header.contains("Net Amount")) { Net_Amount_Column_No = i; Net_Amount_Visible = true; }
			    else if (Header.contains("Status")) { Status_Column_No = i; Status_Visible = true; }
			    else if (Header.contains("Process")) { Process_Column_No = i; Process_Visible = true; }
			}

		
		
			String Expected_Emp_Code = Travel_User_Details.get_Applicant_User_ID();
			String Expected_Employee_Name = Travel_User_Details.get_Applicant_User_Name();
			String Expected_Branch_Name = Travel_User_Details.get_Applicant_Branch_Name_();
			String Expected_For_Date = ds.DateToString(Travel_Application_Data.get_Today_Date());
			String Expected_Payment_Mode = "Bank Transfer";
			String Expected_Payment_Date =ds.DateToString(Travel_Application_Data.get_Today_Date());
			String Expected_Claim_Name = "";
			String Expected_Cheque_No_UTI_No = Payment_Process_Data.get_Advance_Payment_Approval_Cheque_No();
			double Expected_Net_Amount = Travel_Settlement_Application_Data.get_Approved_Travel_Advance_Expense_Amount();
			
			String Expected_Status = Payment_Process_Data.get_Advance_Payment_Approval_Status_Selection();
			String Expected_Process = "Travel Advance Amount";

		
			String BaseXpath = "//table[@id='tblrp']//tr";
			int totalRecords = ds.xTotalRecords(BaseXpath)-2;

			for (int i = 1; i <= totalRecords; i++) {
			    String Emp_Code = ds.XpGetText(BaseXpath +"[" +(i+1) + "]/td[" + Emp_Code_Column_No + "]");
			    if (Emp_Code.equalsIgnoreCase(Expected_Emp_Code)) {

			        if (Employee_Name_Visible) {
			            String actual = ds.XpGetText(BaseXpath +"[" +(i+1) + "]/td[" + Employee_Name_Column_No + "]");
			            if (actual.equalsIgnoreCase(Expected_Employee_Name)) {
			                ds.makeGreen("x", BaseXpath +"[" +(i+1) + "]/td[" + Employee_Name_Column_No + "]");
			            } else {
			                ds.makeRed("x", BaseXpath +"[" +(i+1) + "]/td[" + Employee_Name_Column_No + "]");
			                pic = true;
			                Issues += "\n Employee Name mismatch. Expected: " + Expected_Employee_Name + ", Actual: " + actual;
			            }
			        }

			        if (Branch_Name_Visible) {
			            String actual = ds.XpGetText(BaseXpath +"[" +(i+1) + "]/td[" + Branch_Name_Column_No + "]");
			            if (actual.equalsIgnoreCase(Expected_Branch_Name)) {
			                ds.makeGreen("x", BaseXpath +"[" +(i+1) + "]/td[" + Branch_Name_Column_No + "]");
			            } else {
			                ds.makeRed("x", BaseXpath +"[" +(i+1) + "]/td[" + Branch_Name_Column_No + "]");
			                pic = true;
			                Issues += "\n Branch Name mismatch. Expected: " + Expected_Branch_Name + ", Actual: " + actual;
			            }
			        }

			        if (For_Date_Visible) {
			            String actual = ds.XpGetText(BaseXpath +"[" +(i+1) + "]/td[" + For_Date_Column_No + "]");
			            if (actual.equalsIgnoreCase(Expected_For_Date)) {
			                ds.makeGreen("x", BaseXpath +"[" +(i+1) + "]/td[" + For_Date_Column_No + "]");
			            } else {
			                ds.makeRed("x", BaseXpath +"[" +(i+1) + "]/td[" + For_Date_Column_No + "]");
			                pic = true;
			                Issues += "\n For date mismatch. Expected: " + Expected_For_Date + ", Actual: " + actual;
			            }
			        }

			        if (Payment_Mode_Visible) {
			            String actual = ds.XpGetText(BaseXpath +"[" +(i+1) + "]/td[" + Payment_Mode_Column_No + "]");
			            if (actual.equalsIgnoreCase(Expected_Payment_Mode)) {
			                ds.makeGreen("x", BaseXpath +"[" +(i+1) + "]/td[" + Payment_Mode_Column_No + "]");
			            } else {
			                ds.makeRed("x", BaseXpath +"[" +(i+1) + "]/td[" + Payment_Mode_Column_No + "]");
			                pic = true;
			                Issues += "\n Payment Mode mismatch. Expected: " + Expected_Payment_Mode + ", Actual: " + actual;
			            }
			        }
			        
			        if (Claim_Name_Visible) {
			            String actual = ds.XpGetText(BaseXpath +"[" +(i+1) + "]/td[" + Claim_Name_Column_No + "]");
			            if (actual.equalsIgnoreCase(Expected_Claim_Name)) {
			                ds.makeGreen("x", BaseXpath +"[" +(i+1) + "]/td[" + Claim_Name_Column_No + "]");
			            } else {
			                ds.makeRed("x", BaseXpath +"[" +(i+1) + "]/td[" + Claim_Name_Column_No + "]");
			                pic = true;
			                Issues += "\n Claim Name mismatch. Expected: " + Expected_Claim_Name + ", Actual: " + actual;
			            }
			        }

			        if (Payment_Date_Visible) {
			            String actual = ds.XpGetText(BaseXpath +"[" +(i+1) + "]/td[" + Payment_Date_Column_No + "]");
			            if (actual.equalsIgnoreCase(Expected_Payment_Date)) {
			                ds.makeGreen("x", BaseXpath +"[" +(i+1) + "]/td[" + Payment_Date_Column_No + "]");
			            } else {
			                ds.makeRed("x", BaseXpath +"[" +(i+1) + "]/td[" + Payment_Date_Column_No + "]");
			                pic = true;
			                Issues += "\n Payment_Date mismatch. Expected: " + Expected_Payment_Date + ", Actual: " + actual;
			            }
			        }

			        if (Cheque_No_UTI_No_Visible) {
			             
			            String actual = ds.XpGetText(BaseXpath +"[" +(i+1) + "]/td[" + Cheque_No_UTI_No_Column_No + "]");
			            if (actual.equalsIgnoreCase(Expected_Cheque_No_UTI_No)) {
			                ds.makeGreen("x", BaseXpath +"[" +(i+1) + "]/td[" + Cheque_No_UTI_No_Column_No + "]");
			            } else {
			                ds.makeRed("x", BaseXpath +"[" +(i+1) + "]/td[" + Cheque_No_UTI_No_Column_No + "]");
			                pic = true;
			                Issues += "\n Cheque_No_UTI_No  mismatch. Expected: " + Expected_Cheque_No_UTI_No + ", Actual: " + actual;
			            }
			        }

			        if (Net_Amount_Visible) {
			            double actual = Double.parseDouble(ds.XpGetText(BaseXpath +"[" +(i+1) + "]/td[" + Net_Amount_Column_No + "]"));
			            if (actual == Expected_Net_Amount) {
			                ds.makeGreen("x", BaseXpath +"[" +(i+1) + "]/td[" + Net_Amount_Column_No + "]");
			            } else {
			                ds.makeRed("x", BaseXpath +"[" +(i+1) + "]/td[" + Net_Amount_Column_No + "]");
			                pic = true;
			                Issues += "\n Advance Amount mismatch. Expected Advance Amount: " + Expected_Net_Amount + ", Actual Advance Amount: " + actual;
			            }
			        }

			        if (Status_Visible) {
			            
			            String actual = ds.XpGetText(BaseXpath +"[" +(i+1) + "]/td[" + Status_Column_No + "]");
			            if (actual.equalsIgnoreCase(Expected_Status)) {
			                ds.makeGreen("x", BaseXpath +"[" +(i+1) + "]/td[" + Status_Column_No + "]");
			            } else {
			                ds.makeRed("x", BaseXpath +"[" +(i+1) + "]/td[" + Status_Column_No + "]");
			                pic = true;
			                Issues += "\n Status  mismatch. Expected: " + Expected_Status + ", Actual: " + actual;
			            }
			        }

			        if (Process_Visible) {
			            String actual = ds.XpGetText(BaseXpath +"[" +(i+1) + "]/td[" + Process_Column_No + "]");
			            if (actual.equalsIgnoreCase(Expected_Process)) {
			                ds.makeGreen("x", BaseXpath +"[" +(i+1) + "]/td[" + Process_Column_No + "]");
			            } else {
			                ds.makeRed("x", BaseXpath +"[" +(i+1) + "]/td[" + Process_Column_No + "]");
			                pic = true;
			                Issues += "\n Process mismatch. Expected: " + Expected_Process + ", Actual: " + actual;
			            }
			        }

			        if (pic) {
			            ds.TakeScreenshotOnImage("Data mismatch in the Payment Process", Issues, Folder);
			            pic =false;
			            Issues ="";
			        }
			        
			        String ParentWindow = ds.CurrentWindowID();
			        
			        // Validating Voucher
			        ds.xClick(BaseXpath +"[" +(i+1) + "]/td[" + Voucher_Column_No + "]/a");			        
			       Set<String> allWindows = ds.allWindowsID();
			       
			       //Switching To New Window
			       for (String NewWindow : allWindows) {
			    	   if(!NewWindow.equals(ParentWindow)) {
			    		   ds.SwitchToWindow(NewWindow);
			    		   break;
			    	   }			    	   
			       }
			       
			       String ApplicantNameXpath = ("//span[normalize-space()='Employee Name :']/parent::td[1]");
			       String ProcessNameXpath = ("//span[normalize-space()='Process Name :']/parent::td[1]");
			       String TravelAmountXpath = ("//td[normalize-space()='Travel Advance Amount']/following-sibling::td[1]");
			       String EarningAmountXpath = ("//td[normalize-space()='Earning Amount']/following-sibling::td[1]");
			        
			       
			       String ApplicantName = ds.XpGetText(ApplicantNameXpath);
			       String ProcessName = ds.XpGetText(ProcessNameXpath);
			       double TravelAdvanceAmount = Double.valueOf(ds.XpGetText(TravelAmountXpath));
			       double EarningAmount = Double.valueOf(ds.XpGetText(EarningAmountXpath));
			        
			       
			       if(ApplicantName.contains(Expected_Employee_Name)) {
			    	   ds.makeGreen("x",ApplicantNameXpath );
		            } else {
		                ds.makeRed("x", ApplicantNameXpath);
		                pic = true;
		                Issues += "\n ApplicantName mismatch In Voucher page, Expected: " + Expected_Employee_Name + ", Actual: " + ApplicantName;		            
			       }
			       
			       if(ProcessName.contains("Travel Advance Amount")) {
			    	   ds.makeGreen("x", ProcessNameXpath);
		            } else {
		                ds.makeRed("x", ProcessNameXpath);
		                pic = true;
		                Issues += "\n ProcessName mismatch In Voucher page, Expected: Travel Advance Amount"  + ", Actual: " + ProcessName;		            
			       }
			       
			       if((int)TravelAdvanceAmount==((int)Expected_Net_Amount)) {
			    	   ds.makeGreen("x", TravelAmountXpath);
		            } else {
		                ds.makeRed("x", TravelAmountXpath);
		                pic = true;
		                Issues += "\n TravelAmount mismatch In Voucher page, Expected: " + (int)Expected_Net_Amount + ", Actual: " + (int)TravelAdvanceAmount;		            
			       }
			       
			       if((int)EarningAmount==((int)Expected_Net_Amount)) {
			    	   ds.makeGreen("x", EarningAmountXpath);
		            } else {
		                ds.makeRed("x", EarningAmountXpath);
		                pic = true;
		                Issues += "\n Earning Advance Amount mismatch In Voucher page, Expected: " + (int)Expected_Net_Amount + ", Actual: " + (int)EarningAmount;		            
			       }
			        
			       if (pic) {
			            ds.TakeScreenshotOnImage("Data mismatch in the Payment Voucher window ", Issues, Folder);
			            pic =false;
			            Issues ="";
			        }
			       
			       ds.SwitchToWindow(ParentWindow);
			       
			       ds.xClick( BaseXpath +"[" +(i+1) + "]/td[1]//input");			       
			       ds.idClick("ctl00_ContentPlaceHolder2_btnEmailSS");
			       
			       String Message = ds.getPopUpMessage();
			       if(Message.contains("Error")) {
			    	   ds.TakeScreenshotOnImage("Unable to Send the Email to Employee after Payment Approval ", "",Folder);			    	  
			       }
			       ds.ClickOkButton();

			        break; // Stop after the matching record
			    }else if(totalRecords==i) {
					Assert.assertTrue(false);
					ds.TakeScreenshotOnImage("Application Was Not Found in the after Payment Process page ", "",Folder);
				}
			}
		
	}





}
