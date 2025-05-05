package ClaimMasterConfiguration;

import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Sheet;
import org.testng.annotations.Test;

import BaseSetup.DriverSetup;
import Claim_Admin_Application_and_Approval.Claim_Master_Configuration;
import CommonClasses.ClaimExcelFIleHandler;

public class Admin_Schemes_Roll_Back {

	@Test(priority = 1)
	public static void Admin_Login() throws Exception {
		DriverSetup ds = new DriverSetup();
		ds.ImpWait(4);
		boolean logoutVisible=ds.idDisplayed("ctl00_lnklogout");

		if(!logoutVisible) {
				Claim_Master_Configuration.Claim_Admin_Login();
			}
	}

	@Test(priority = 2)
	public static void Delete_Applicant_Schemes() throws Exception {
		DriverSetup ds= new DriverSetup();
		ClaimExcelFIleHandler ex= new ClaimExcelFIleHandler();
		ex.ClaimApplicationFileOpen();
		Sheet Application_User_Details=ex.ClaimApplicationGetSheet("Application_User_Details");
		ds.ImpWait(4);

		ds.xClick("//span[normalize-space()='Employee']");
		ds.xClick("//span[normalize-space()='Privileges/Scheme Assign']");
		ds.xClick("//span[normalize-space()='Employee Schemes']");

		String EmpID=Application_User_Details.getRow(1).getCell(1).getStringCellValue().split("@")[0];

		ds.idClickable(5,"ctl00_ContentPlaceHolder2_btn_head_add");
		ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddltype_search", "Claim");
		ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlEmpMain", EmpID);
		ds.idClick("ctl00_ContentPlaceHolder2_btn_go");


		int totalRecords=ds.xTotalRecords("//table[@id='tblrp']/tbody/tr")-2;

		boolean delete=false;
		boolean pic=false;

		for(int i=1;i<totalRecords;i++) {
			Thread.sleep(400);
			String empID = null;
			try {
				empID=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+(i+1)+"]/td[2]").trim();
			} catch (Exception e) {
				break;
			}
			if(empID.equalsIgnoreCase(EmpID)) {
				ds.xClick("//table[@id='tblrp']/tbody/tr["+(i+1)+"]/td[1]/input");
				delete=true;
			}
			else{
				ds.makeRed ("xpath","//table[@id='tblrp']/tbody/tr["+(i+1)+"]/td[2]");
				pic=true;
			}
		}

		if(pic) {
			ds.makeRed("id", "ctl00_ContentPlaceHolder2_ddlEmpMain");
			ds.TakeScreenshotOnImage("In Employee Scheme Details page Employee Filter is not working, showing all Employees list in table ");

		}

		if(delete) {
			ds.idClick("ctl00_ContentPlaceHolder2_btn_delete");
			try {
				ds.acceptAlert();
			} catch (Exception e) {		}
			ds.xClick("//button[normalize-space()='OK']");
		}
	}

	@Test(priority = 3)
	public static void Scheme_details_Roll_Back() throws Exception {
		DriverSetup ds= new DriverSetup();
		ClaimExcelFIleHandler ex= new ClaimExcelFIleHandler();
		ex.ClaimAdminFileOpen();
		Sheet Scheme_Roll_Back=ex.ClaimAdminGetSheet("Scheme Roll Back");

		ds.ImpWait(10);

		// Creating the Claim Details Scheme

		ds.xClick("//span[normalize-space()='Control Panel']");
		ds.xClick("//span[normalize-space()='Scheme']");
		ds.xClick("//span[normalize-space()='Scheme Detail']");

		ds.idDropDownSelect("ctl00_ContentPlaceHolder2_DdlSchemeDetails", "Claim");
		ds.idClick("ctl00_ContentPlaceHolder2_btnsearch_Loan");
		Thread.sleep(1000);

		int Total_Claims_in_Web_Page = ds.xTotalRecords("//table[@id='tblrp']/tbody/tr")-1;
		int Total_Roll_Back_schemes=(int)Scheme_Roll_Back.getRow(8).getCell(0).getNumericCellValue();

		for(int i=1;i<=Total_Roll_Back_schemes;i++) {


			String Scheme_Name_in_excel_Rollback=Scheme_Roll_Back.getRow(0).getCell(i).getStringCellValue();
			int Total_Claims_in_excel_Rollback=(int)Scheme_Roll_Back.getRow(7).getCell(i).getNumericCellValue();
			int Total_Approvers_in_excel_Rollback=(int)Scheme_Roll_Back.getRow(1).getCell(i).getNumericCellValue();

			boolean clickAddButton=true;
			for(int j=1;j<=Total_Claims_in_Web_Page;j++) {
				String Scheme_name_in_Web_Page=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+(j+1)+"]/td[2]");
				if(Scheme_name_in_Web_Page.equalsIgnoreCase(Scheme_Name_in_excel_Rollback)) {
					ds.xClick("//table[@id='tblrp']/tbody/tr["+(j+1)+"]/td[2]/a");
					clickAddButton=false;
					break;
				}
			}

			if(clickAddButton) {
				ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");
			}

			ds.idVisible(5, "ctl00_ContentPlaceHolder2_ddlSchemetype");

			ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlSchemetype", "Claim");
			Thread.sleep(1000);
			ds.idDropDownSelect("ctl00_ContentPlaceHolder2_Ddl_Leave_Scheme", Scheme_Name_in_excel_Rollback);

			ds.idClick("ctl00_ContentPlaceHolder2_rptleave_ctl00_Checkbox7");
			ds.idClick("ctl00_ContentPlaceHolder2_rptleave_ctl00_Checkbox7");

			int totalClaimsInTable=ds.xTotalRecords("//table[@id='Table6']/tbody/tr")-1;
			for(int a =1;a<=totalClaimsInTable;a++) {

				List<String> ClaimsInRollBackExcel=new ArrayList<>();
				for(int b=1;b<=Total_Claims_in_excel_Rollback;b++) {
					String claimName=Scheme_Roll_Back.getRow(b+7).getCell(i).getStringCellValue();
					ClaimsInRollBackExcel.add(claimName);
				}

				String ClaimName=ds.XpGetText("//table[@id='Table6']/tbody/tr["+(a+1)+"]/td[2]");
				if(ClaimsInRollBackExcel.contains(ClaimName)) {
					ds.xClick("//table[@id='Table6']/tbody/tr["+(a+1)+"]/td[1]/input");
				}

			}

			ds.idClick("ctl00_ContentPlaceHolder2_Chk_RM");

			for(int n=1;n<=Total_Approvers_in_excel_Rollback;n++) {
				String Approver=Scheme_Roll_Back.getRow(1+n).getCell(1).getStringCellValue();

				// 1st Level Approver Selection
				if(n==1 && Approver.equalsIgnoreCase("Reporting Manager")) {
					System.out.println(n+" Level Approver for Scheme :"+Scheme_Name_in_excel_Rollback+" Is :"+Approver);
					if(!ds.idSelected("ctl00_ContentPlaceHolder2_Chk_RM")) {
						ds.idClick("ctl00_ContentPlaceHolder2_Chk_RM");
					}

				}else if(n==1){
					System.out.println(n+" Level Approver for Scheme :"+Scheme_Name_in_excel_Rollback+" Is :"+Approver);
					ds.idDropDownSelect("ctl00_ContentPlaceHolder2_Ddl_RM_1", Approver);
				}



				// 2nd Level Approver Selection

				if(n==2 && Approver.equalsIgnoreCase("Branch Manager")) {
					Thread.sleep(2500);
					System.out.println(n+" Level Approver for Scheme :"+Scheme_Name_in_excel_Rollback+" Is :"+Approver);
					ds.idClick("ctl00_ContentPlaceHolder2_Chk_BM_1");
				}else if(n==2 && Approver.equalsIgnoreCase("Reporting To Reporting Manager")) {
					Thread.sleep(2500);
					System.out.println(n+" Level Approver for Scheme :"+Scheme_Name_in_excel_Rollback+" Is :"+Approver);
					ds.idClick("ctl00_ContentPlaceHolder2_Chk_Is_RMToRM");
				}else if(n==2){
					Thread.sleep(2500);
					System.out.println(n+" Level Approver for Scheme :"+Scheme_Name_in_excel_Rollback+" Is :"+Approver);
					ds.idDropDownSelect("ctl00_ContentPlaceHolder2_Ddl_RM_2", Approver);
				}

				// 3nd Level Approver Selection

				if(n==3) {
					Thread.sleep(2500);
					System.out.println(n+" Level Approver for Scheme :"+Scheme_Name_in_excel_Rollback+" Is :"+Approver);
					ds.idDropDownSelect("ctl00_ContentPlaceHolder2_Ddl_RM_3", Approver);
				}

				// 4th Level Approver Selection

				if(n==4) {
					Thread.sleep(2500);
					System.out.println(n+" Level Approver for Scheme :"+Scheme_Name_in_excel_Rollback+" Is :"+Approver);
					ds.idDropDownSelect("ctl00_ContentPlaceHolder2_Ddl_RM_4", Approver);
				}

				// 5th Level Approver Selection

				if(n==5) {
					Thread.sleep(2500);
					System.out.println(n+" Level Approver for Scheme :"+Scheme_Name_in_excel_Rollback+" Is :"+Approver);
					ds.idDropDownSelect("ctl00_ContentPlaceHolder2_Ddl_RM_5", Approver);
				}

			}

			Thread.sleep(2000);
			ds.idClick("ctl00_ContentPlaceHolder2_btnAdd");
			String mess=ds.idGetText("swal2-title");
			if(mess.contains("Successfully")) {
				ds.xClick("//button[normalize-space()='OK']");
				ds.idDropDownSelect("ctl00_ContentPlaceHolder2_DdlSchemeDetails", "Claim");
				ds.idClick("ctl00_ContentPlaceHolder2_btnsearch_Loan");
				Thread.sleep(1000);
			}


		}


	}

	@Test(priority = 4)
	public static void Allocating_Applicant_Old_Schemes() throws Exception {
		DriverSetup ds= new DriverSetup();
		ClaimExcelFIleHandler ex= new ClaimExcelFIleHandler();
		ex.ClaimApplicationFileOpen();
		Sheet Application_User_Details=ex.ClaimApplicationGetSheet("Application_User_Details");
		ds.ImpWait(10);

		ds.xClick("//span[normalize-space()='Employee']");
		ds.xClick("//span[normalize-space()='Privileges/Scheme Assign']");
		ds.xClick("//span[normalize-space()='Employee Schemes']");

		String Empid=Application_User_Details.getRow(1).getCell(1).getStringCellValue().split("@")[0];

//		ds.idClickable(5,"ctl00_ContentPlaceHolder2_btn_head_add");
//		ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddltype_search", "Claim");
//		ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlEmpMain", Empid);
//		ds.idClick("ctl00_ContentPlaceHolder2_btn_go");

		String[] Schemes_From_Excel=Application_User_Details.getRow(8).getCell(1).getStringCellValue().split(",");
		int Schemes_List_From_Excel=Schemes_From_Excel.length;


		for(int i=0; i<Schemes_List_From_Excel;i++) {
			String StringDate=Schemes_From_Excel[i].split("=")[1].trim();
			String StringSchemeNmae=Schemes_From_Excel[i].split("=")[0].trim();
			ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");

			ds.idVisible(10, "ctl00_ContentPlaceHolder2_WucFromDate");
			ds.idClear("ctl00_ContentPlaceHolder2_WucFromDate");
			Thread.sleep(1000);
			ds.idSendStringDate("ctl00_ContentPlaceHolder2_WucFromDate", StringDate);



			//ds.idSendkeys("ctl00_ContentPlaceHolder2_WucFromDate",EffectiveDateForSchemes);

			ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlType", "Claim");
			Thread.sleep(800);
			ds.idClickable(5, "ctl00_ContentPlaceHolder2_ddlScheme");
			ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlScheme", StringSchemeNmae);
			ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlEmp", Empid);
			ds.idClick("ctl00_ContentPlaceHolder2_btnAdd_Search");

			int totalEmp=ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder2_gvFormList']/tbody/tr");
			for(int k=1;k<=totalEmp;k++) {
				String empid=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_gvFormList']/tbody/tr["+k+"]/td[2]/span");
				if(empid.equalsIgnoreCase(Empid)) {
					ds.xClick ("//table[@id='ctl00_ContentPlaceHolder2_gvFormList']/tbody/tr["+k+"]/td[1]/input");
					break;
				}
			}
			if(totalEmp>1 &&i==0) {
				ds.makeRed("xpath", "//table[@id='ctl00_ContentPlaceHolder2_gvFormList']/tbody/tr/td[2]");
				ds.makeRed("id", "ctl00_ContentPlaceHolder2_ddlEmp");
				ds.TakeScreenshotOnImage("In Employee Scheme Allocation page Employee Filter is not working, showing all Employees list in table ");
			}

			ds.idClick("ctl00_ContentPlaceHolder2_btnAdd");

			if(ds.XpGetText("//h2[@id='swal2-title']").equalsIgnoreCase("Records Saved Successfully.")) {
				ds.xClick("//button[normalize-space()='OK']");
				ds.idClickable(5,"ctl00_ContentPlaceHolder2_btn_head_add");
			}
		}
	}



}
