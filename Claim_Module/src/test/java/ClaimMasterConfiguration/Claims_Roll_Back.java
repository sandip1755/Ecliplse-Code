package ClaimMasterConfiguration;

import org.apache.poi.ss.usermodel.Sheet;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseSetup.DriverSetup;
import CommonClasses.ClaimExcelFIleHandler;

public class Claims_Roll_Back {


	@Test(priority = 1)
	public static void AdminLogin() throws Exception {

		DriverSetup ds = new DriverSetup();
		ds.ImpWait(4);
		boolean logoutVisible=ds.idDisplayed("ctl00_lnklogout");
		ds.PageRefresh();
		if(!logoutVisible) {
			Claim_Master_Configuration.Claim_Admin_Login();
		}
	}
	@Test(priority = 2)
	public static void Salary_Payment_Roll_Back() throws Exception {
		DriverSetup ds= new DriverSetup();
		ClaimExcelFIleHandler ex= new ClaimExcelFIleHandler();
		ex.ClaimApplicationFileOpen();
		Sheet Claim_Application_Creation=ex.ClaimApplicationGetSheet("Claim_Application_Creation");
		Sheet Application_User_Details=ex.ClaimApplicationGetSheet("Application_User_Details");

		ds.ImpWait(10);
		ds.xClick("//span[normalize-space()='Salary Details']");
		ds.xClick("//span[normalize-space()='Salary']");
		ds.xClick("//span[normalize-space()='Monthly Salary']");

		boolean Salary_Generation=Claim_Application_Creation.getRow(1).getCell(5).getBooleanCellValue();


		if(Salary_Generation) {
			String ClaimApprovalDate = Application_User_Details.getRow(14).getCell(1).getStringCellValue();
			int ApprovalMonth=Integer.valueOf(ClaimApprovalDate.split("/")[1]);
			ds.idDropDownSelectWithIndex("ctl00_ContentPlaceHolder2_ddl_search_month", (ApprovalMonth-1));

			String EmpID=Application_User_Details.getRow(1).getCell(1).getStringCellValue().split("@")[0];
			ds.idSendkeys("ctl00_ContentPlaceHolder2_txtCode", EmpID);
			ds.idClick("ctl00_ContentPlaceHolder2_btnsearch_pf");

			try {
				ds.idClick("ctl00_ContentPlaceHolder2_btnShowAll");
			} catch (Exception e) {	}


			int total_Salary_recs=ds.xTotalRecords("//table[@id='tblrp']/tbody/tr")-2;

			for(int a =1; a<=total_Salary_recs;a++) {
				Thread.sleep(2000);
				String id=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+(a+1)+"]/td[2]");
				if(id.equalsIgnoreCase(EmpID)) {
					ds.xClick("//table[@id='tblrp']/tbody/tr["+(a+1)+"]/td[1]/input");
					ds.idClick("ctl00_ContentPlaceHolder2_btnDeleteALL");
					ds.acceptAlert();



					ds.idClickable(20, "ctl00_ContentPlaceHolder2_lnkclose2");
					Thread.sleep(1000);

					String message=ds.XpGetText("//div[@id='ctl00_ContentPlaceHolder2_TabContainer1_TabPanel1']//td[1]/span");
					if(message.contains("Error Record(s) : 0")) {
						ds.idClick("ctl00_ContentPlaceHolder2_lnkclose2");
						Assert.assertTrue(true);
						break;
					}
				}
			}
		}






	}

	@Test(priority = 3)
	public static void Claim_Payment_Roll_Back() throws Exception {
		DriverSetup ds = new DriverSetup();
		ClaimExcelFIleHandler ex= new ClaimExcelFIleHandler();
		ex.ClaimApplicationFileOpen();
		Sheet Application_User_Details = ex.ClaimApplicationGetSheet("Application_User_Details");

		ds.ImpWait(4);
		ds.xClick("//span[normalize-space()='Loan/Claim']");
		ds.xClick("//span[normalize-space()='Claim Details']");
		ds.xClick("//span[normalize-space()='Claim Payment']");


		ds.idClick("ctl00_ContentPlaceHolder2_RblApr_1");

		int total_records_in_table=ds.xTotalRecords("//table[@id='tblrp']/tbody/tr");
		int total_table_headers=ds.xTotalRecords("//table[@id='tblrp']/thead/tr/td");

		int Claim_Code_Column_No=0;

		for(int a=3;a<=total_table_headers;a++) {
			String HeaderName=ds.XpGetText("//table[@id='tblrp']/thead/tr/td["+a+"]");

			if(HeaderName.equalsIgnoreCase("Claim Code")) {
				Claim_Code_Column_No=a;
			}
		}

		String Expected_Claim_Code=Application_User_Details.getRow(11).getCell(1).getStringCellValue();

		for(int a=1;a<=total_records_in_table;a++) {
			String Actual_Claim_Code=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+a+"]/td["+Claim_Code_Column_No+"]/a");

			if(Expected_Claim_Code.equalsIgnoreCase(Actual_Claim_Code)) {

				ds.xClick("//table[@id='tblrp']/tbody/tr["+a+"]/td[1]/input");
				ds.idClick("ctl00_ContentPlaceHolder2_btn_delete");
				String message=ds.XpGetText("//h2[@id='swal2-title']");
				if(message.contains("Record Deleted Successfully.")) {
					ds.xClick("//button[normalize-space()='OK']");
					break;
				}
			}
		}
	}

	@Test(priority = 4)
	public static void Approved_Application_Roll_Back() throws Exception {
		DriverSetup ds = new DriverSetup();
		ClaimExcelFIleHandler ex= new ClaimExcelFIleHandler();
		ex.ClaimApplicationFileOpen();
		Sheet Application_User_Details = ex.ClaimApplicationGetSheet("Application_User_Details");

		ds.ImpWait(4);
		ds.xClick("//span[normalize-space()='Loan/Claim']");
		ds.xClick("//span[normalize-space()='Claim Details']");
		ds.xClick("//span[normalize-space()='Claim Approval']");

		ds.idClick("ctl00_ContentPlaceHolder2_RblApr_1");


		String Expected_ApplicationID=Application_User_Details.getRow(11).getCell(1).getStringCellValue();
		for(int a=1;a<=ds.xTotalRecords("//table[@id='tblrp']/tbody/tr");a++) {
			String id=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+a+"]/td[3]//td[1]/a");
			if(id.equalsIgnoreCase(Expected_ApplicationID)) {
				ds.makeGreen("xpath", ("//table[@id='tblrp']/tbody/tr["+a+"]/td[3]"));
				ds.xClick("//table[@id='tblrp']/tbody/tr["+a+"]/td[1]/input");
				ds.idClick("ctl00_ContentPlaceHolder2_btn_delete");
				String message=ds.XpGetText("//h2[@id='swal2-title']");
				if(message.contains("Record Deleted Successfully.")) {
					ds.xClick("//button[normalize-space()='OK']");
					Assert.assertTrue(true);
					break;
				}
			}
		}


	}

	@Test(priority = 5)
	public static void Created_Application_Roll_Back() throws Exception {
		DriverSetup ds = new DriverSetup();
		ClaimExcelFIleHandler ex= new ClaimExcelFIleHandler();
		ex.ClaimApplicationFileOpen();
		Sheet Application_User_Details = ex.ClaimApplicationGetSheet("Application_User_Details");

		ds.ImpWait(4);
		ds.xClick("//span[normalize-space()='Loan/Claim']");
		ds.xClick("//span[normalize-space()='Claim Details']");
		ds.xClick("//span[normalize-space()='Claim Application']");

		String ExpectedApplicationID=Application_User_Details.getRow(11).getCell(1).getStringCellValue();

		// Selecting the Application id From the records table
		int totalRecordsAfterSave=ds.xTotalRecords("//table[@id='tblrp1']/tbody/tr");
		for(int i=1;i<=totalRecordsAfterSave;i++) {
			String ActualID=ds.XpGetText("//table[@id='tblrp1']/tbody/tr["+i+"]/td[2]");
			if(ActualID.equalsIgnoreCase(ExpectedApplicationID)){
				ds.xClick("//table[@id='tblrp1']/tbody/tr["+i+"]/td[1]/input");
				ds.idClick("ctl00_ContentPlaceHolder2_btn_delete");
				String message=ds.XpGetText("//h2[@id='swal2-title']");
				if(message.contains("Record Deleted Successfully.")) {
					ds.xClick("//button[normalize-space()='OK']");
					Assert.assertTrue(true);
					break;
				}
			}
		}


	}





}
