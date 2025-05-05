package ClaimMasterConfiguration;

import org.apache.poi.ss.usermodel.Sheet;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseSetup.DriverSetup;
import CommonClasses.ClaimExcelFIleHandler;

public class Claim_Salary_Process_For_Effect_On_Salary {

	public static boolean Salary_Generation=false;

	@Test(priority = 1)
	public static void AdminLogin() throws Exception {

		DriverSetup ds = new DriverSetup();
		ds.ImpWait(4);
		boolean logoutVisible=ds.idDisplayed("ctl00_lnklogout");
		if(!logoutVisible) {
			Claim_Master_Configuration.Claim_Admin_Login();
		}
	}

	@Test(priority = 2)
	public static void Admin_Salary_Process_Selection() throws Exception {
		DriverSetup ds= new DriverSetup();
		ds.ImpWait(10);
		ds.xClick("//span[normalize-space()='Salary Details']");
		ds.xClick("//span[normalize-space()='Salary']");
		ds.xClick("//span[normalize-space()='Monthly Salary']");

	}

	@Test(priority = 3)
	public static void User_salary_Exisitng_Validation() throws Exception {
		DriverSetup ds= new DriverSetup();
		ClaimExcelFIleHandler ex= new ClaimExcelFIleHandler();
		ex.ClaimApplicationFileOpen();
		Sheet Application_User_Details=ex.ClaimApplicationGetSheet("Application_User_Details");
		Sheet Claim_Application_Creation=ex.ClaimApplicationGetSheet("Claim_Application_Creation");
		ds.ImpWait(4);

		Salary_Generation=Claim_Application_Creation.getRow(1).getCell(5).getBooleanCellValue();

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

					String message=ds.XpGetText("//div[@id='ctl00_ContentPlaceHolder2_TabContainer1_TabPanel1']//td[1]/span");
					if(message.contains("Error Record(s) : 0")) {
						ds.idClick("ctl00_ContentPlaceHolder2_lnkclose2");
						Assert.assertTrue(true);
						break;
					}
				}
			}
		}else {
			System.out.println("No Effect On Salary Cases In the Claim Application ");
			Assert.assertTrue(false);
		}

	}

	@Test(priority = 4)
	public static void User_Salary_Generation() throws Exception {

		DriverSetup ds= new DriverSetup();
		ClaimExcelFIleHandler ex= new ClaimExcelFIleHandler();
		ex.ClaimApplicationFileOpen();
		Sheet Application_User_Details=ex.ClaimApplicationGetSheet("Application_User_Details");

		ds.ImpWait(4);
		ds.PageRefresh();
		Thread.sleep(2000);

		ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");
		String ClaimApprovalDate = Application_User_Details.getRow(14).getCell(1).getStringCellValue();
		int ApprovalMonth=Integer.valueOf(ClaimApprovalDate.split("/")[1]);
		ds.idDropDownSelectWithIndex("ctl00_ContentPlaceHolder2_ddlmonth", (ApprovalMonth-1));

		String EmpID=Application_User_Details.getRow(1).getCell(1).getStringCellValue().split("@")[0];
		ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlEmp", EmpID);
		ds.idClick("ctl00_ContentPlaceHolder2_btn_go");

		ds.idClick("ctl00_ContentPlaceHolder2_rpEmp_ctl01_chkselect");
		ds.idClick("ctl00_ContentPlaceHolder2_btn_add");


		ds.idVisible(45, "ctl00_ContentPlaceHolder2_Tabbind_TabSalaryMsg_salaryProcessMsg");
		Thread.sleep(1000);

		String Message=ds.idGetText("ctl00_ContentPlaceHolder2_Tabbind_TabSalaryMsg_salaryProcessMsg");
		if(Message.contains("Success process Record(s) : 1")) {
			ds.idClick("ctl00_ContentPlaceHolder2_lnkclose1");
		}
	}

	@Test(priority = 5)
	public static void validation_Of_Claim_Credited_Amount() throws Exception {
		DriverSetup ds= new DriverSetup();
		ClaimExcelFIleHandler ex= new ClaimExcelFIleHandler();
		ex.ClaimApplicationFileOpen();
		Sheet Application_User_Details=ex.ClaimApplicationGetSheet("Application_User_Details");
		Sheet Admin_Claim_Approval=ex.ClaimApplicationGetSheet("Admin_Claim_Approval");
		ds.ImpWait(5);

		int Total_Effect_On_Salary_Amount=(int)Admin_Claim_Approval.getRow(1).getCell(17).getNumericCellValue();

		String ClaimApprovalDate = Application_User_Details.getRow(14).getCell(1).getStringCellValue();
		int ApprovalMonth=Integer.valueOf(ClaimApprovalDate.split("/")[1]);
		ds.idDropDownSelectWithIndex("ctl00_ContentPlaceHolder2_ddl_search_month", (ApprovalMonth-1));

		String EmpID=Application_User_Details.getRow(1).getCell(1).getStringCellValue().split("@")[0];
		ds.idSendkeys("ctl00_ContentPlaceHolder2_txtCode", EmpID);
		ds.idClick("ctl00_ContentPlaceHolder2_btnsearch_pf");
		Thread.sleep(2000);
		try {
			ds.idClick("ctl00_ContentPlaceHolder2_btnShowAll");
		} catch (Exception e) {	}


		int total_Salary_recs=ds.xTotalRecords("//table[@id='tblrp']/tbody/tr")-2;

		for(int a =1; a<=total_Salary_recs;a++) {
			Thread.sleep(1000);
			String id=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+(a+1)+"]/td[2]");
			if(id.equalsIgnoreCase(EmpID)) {
				ds.xClick("//table[@id='tblrp']/tbody/tr["+(a+1)+"]/td[10]/a/img");

				int total_rows_in_salaryI_slip=ds.xTotalRecords("//table[@id='tbl_SalStruct']/tbody/tr");
				for(int b=1;b<=total_rows_in_salaryI_slip;b++) {
					String Earning_Component_Name=ds.XpGetText("//table[@id='tbl_SalStruct']/tbody/tr["+b+"]/td[1]/span");
					if(Earning_Component_Name.equalsIgnoreCase("Claim Amount")) {
						int Earning_Amount=ds.getNumsFromStartingString(ds.XpGetText("//table[@id='tbl_SalStruct']/tbody/tr["+b+"]/td[3]/span"));
						if(Earning_Amount==Total_Effect_On_Salary_Amount) {
							ds.makeGreen("xpath", "//table[@id='tbl_SalStruct']/tbody/tr["+b+"]");
						}else {
							ds.makeRed("xpath", "//table[@id='tbl_SalStruct']/tbody/tr["+b+"]");
							System.out.println("Expected Amount :"+Total_Effect_On_Salary_Amount);
							System.out.println("Actual Amount :"+Earning_Amount);
							ds.TakeScreenshot("Effect On salary Amount was not matched, Expected Amount "+Total_Effect_On_Salary_Amount +" Actual Amount "+Earning_Amount);
							ds.xClick("//div[@class='modal-content']//button[@type='button'][normalize-space()='Close']");
						}
						break;
					}
				}
				break;
			}
		}
	}




}
