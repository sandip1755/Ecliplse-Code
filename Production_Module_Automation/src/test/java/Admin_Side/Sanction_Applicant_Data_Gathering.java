<<<<<<< HEAD
package Admin_Side;

import org.apache.poi.ss.usermodel.Sheet;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import BaseSetup.DriverSetup;
import CommonClasses.ProductionExcelFIleHandler;

public class Sanction_Applicant_Data_Gathering {

	static ProductionExcelFIleHandler ex = new ProductionExcelFIleHandler();
	static DriverSetup ds = new DriverSetup();

	@BeforeClass
	public static void FilesOpenBeforeClass() throws Exception {
		ex.ProductionAdminFileOpen();
		ex.SanctionApplicationFileOpen();
	}	

	@AfterClass
	public static void FilesClosingAfterClass() throws Exception {
		
		ex.ProductionAdminFileClose();
		ex.SanctionApplicationFileClose();
	}

	@Test(priority = 1)
	public static void Production_Admin_Login() throws Exception {
		ds.ImpWait(5);
		Sheet Admin_Data = ex.ProductionAdminGetSheet("Admin_Data");		
		String URL = Admin_Data.getRow(0).getCell(1).getStringCellValue();
		String AdminLoginID = Admin_Data.getRow(1).getCell(1).getStringCellValue();

		ds.getURL(URL);
		ds.idSendkeys("txtusename", AdminLoginID);
		ds.idSendkeys("txtpassword", "ultimatixh4m5#");
		ds.idClick("btnlogin");

		ds.idDropDownSelect("ctl00_ContentPlaceHolder1_left_Emp_Search", "Employee Code");

	}
	
	@Test(dependsOnMethods = "Production_Admin_Login", priority = 1)
	public static void Sanction_Applicant_User_Details_Gathering() throws Exception {
		Sheet Sanction_Application_User_Data=ex.SanctionApplicationGetSheet("Sanction_Application_User_Data");
		ds.ImpWait(5);

		ds.idClick("ctl00_LinkButton1");

		ds.idDropDownSelect("ctl00_ContentPlaceHolder1_left_Emp_Search", "Code + Full Name");

		ds.xClick("//span[normalize-space()='Employee']");
		ds.xClick("//span[normalize-space()='Employee Master']");
		
		String empID=Sanction_Application_User_Data.getRow(1).getCell(1).getStringCellValue().split("@")[0];

		ds.idSendkeys("ctl00_ContentPlaceHolder2_txtEmpCodeName", empID);
		ds.idClick("ctl00_ContentPlaceHolder2_btsearch1");

		Thread.sleep(3000);

		boolean userFound=false;

		for(int i=1;i<=ds.xTotalRecords("//table[@id='tblrp']/tbody/tr")-1;i++) {
			Thread.sleep(3000);
			String tableEmpId=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+(i+1)+"]/td[3]");
			if(tableEmpId.equalsIgnoreCase(empID)) {
				ds.xClick("//table[@id='tblrp']/tbody/tr["+(i+1)+"]/td[3]/a");
				userFound=true;
				if(userFound) {
					
					try {
						Thread.sleep(1000);
						ds.acceptAlert();
					} catch (Exception e) {
						// TODO: handle exception
					}

					String Initial = ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlinitial");

					String FirstName="";
					String MiddleName="";
					String ThirdName="";

					try {
						FirstName=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtF_Name","Value").trim();
					} catch (Exception e) {
						FirstName=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtF_Name","Value");
					}
					try {
						MiddleName=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtS_Name","Value").trim();
					} catch (Exception e) {
						MiddleName=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtS_Name","Value");
					}
					try {
						ThirdName=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtT_Name","Value").trim();
					} catch (Exception e) {
						ThirdName=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtT_Name","Value");
					}				
					
					
					if(MiddleName==(null)) {
						MiddleName="";
					}
					if(ThirdName==(null)) {
						ThirdName="";
					}

					String UserName=(Initial+" "+FirstName+" "+MiddleName+" "+ThirdName).trim();
					String BranchName= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlBranch");
					String Grade= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlGrade");
					String DateOfJoining= ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_wucdatejoining","Value");
					String Band= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlBand");
					String Shift= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlshift");
					String Department= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlJdept");
					String Designation= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlJDesig");
					String EmpType= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlJtype");
					String Category= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlCategory");
					String ReportingManager= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlEmp").split("-")[1].trim();;
					String CTC= ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtCTC","Value");
					String GrossSalary= ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtgross","Value");
					String BasicSalary= ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtBsalary","Value");
					String SubBranch= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlsubBranch");
					String DateOfBirth= ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtdob","Value");
					String Gender = ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlPer_Gender");					
					String AadharCardNumber = ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtAadharCardNo", "Value");
					String PanCardNumber = ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtPan", "Value");



					ds.idClick("ctl00_ContentPlaceHolder2_btnContact");
					String MobileNumber = ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtMobNo", "value");
					String WorkPhoneNo	 = ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtWorkNo", "value");
					String PersonalPhoneNo = ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtPTelNo", "value");
					String Email=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtWemail","value");


					ds.idClick("ctl00_ContentPlaceHolder2_btnSalary");

					String BussSegment=ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlBusinessSegment");
					String VerticalName=ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlVertical");
					String SubVerticalName=ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlSubVertical");


					int row=4;
					Sanction_Application_User_Data.createRow(row);
					Sanction_Application_User_Data.getRow(row).createCell(0).setCellValue(UserName);
					Sanction_Application_User_Data.getRow(row).createCell(1).setCellValue(BranchName);
					Sanction_Application_User_Data.getRow(row).createCell(2).setCellValue(Grade);
					Sanction_Application_User_Data.getRow(row).createCell(3).setCellValue(Band);
					Sanction_Application_User_Data.getRow(row).createCell(4).setCellValue(DateOfJoining);
					Sanction_Application_User_Data.getRow(row).createCell(5).setCellValue(Shift);
					Sanction_Application_User_Data.getRow(row).createCell(6).setCellValue(Designation);
					Sanction_Application_User_Data.getRow(row).createCell(7).setCellValue(CTC);
					Sanction_Application_User_Data.getRow(row).createCell(8).setCellValue(BasicSalary);
					Sanction_Application_User_Data.getRow(row).createCell(9).setCellValue(GrossSalary);
					Sanction_Application_User_Data.getRow(row).createCell(10).setCellValue(Department);
					Sanction_Application_User_Data.getRow(row).createCell(11).setCellValue(EmpType);
					Sanction_Application_User_Data.getRow(row).createCell(12).setCellValue(Category);
					Sanction_Application_User_Data.getRow(row).createCell(13).setCellValue(SubBranch);
					Sanction_Application_User_Data.getRow(row).createCell(14).setCellValue(Gender);
					Sanction_Application_User_Data.getRow(row).createCell(15).setCellValue(ReportingManager);
					Sanction_Application_User_Data.getRow(row).createCell(16).setCellValue(DateOfBirth);
					Sanction_Application_User_Data.getRow(row).createCell(17).setCellValue(MobileNumber);
					Sanction_Application_User_Data.getRow(row).createCell(18).setCellValue(Email);
					Sanction_Application_User_Data.getRow(row).createCell(19).setCellValue(BussSegment);
					Sanction_Application_User_Data.getRow(row).createCell(20).setCellValue(VerticalName);
					Sanction_Application_User_Data.getRow(row).createCell(21).setCellValue(SubVerticalName);
					Sanction_Application_User_Data.getRow(row).createCell(22).setCellValue(WorkPhoneNo);
					Sanction_Application_User_Data.getRow(row).createCell(23).setCellValue(PersonalPhoneNo);
					Sanction_Application_User_Data.getRow(row).createCell(24).setCellValue(AadharCardNumber);
					Sanction_Application_User_Data.getRow(row).createCell(25).setCellValue(PanCardNumber);

					
					ds.idClick("ctl00_LinkButton1");
					ds.idDropDownSelect("ctl00_ContentPlaceHolder1_left_Emp_Search", "Employee Code");
					i=ds.xTotalRecords("//table[@id='tblrp']/tbody/tr")+12;
					break;
				}
			}
		}
		ex.SanctionApplicationFileWrite();
	}

	@Test(dependsOnMethods = "Production_Admin_Login", priority = 2)
	public static void Production_Admin_LogOut() {
		ds.AdminLogOut();
	}

}
=======
package Admin_Side;

import org.apache.poi.ss.usermodel.Sheet;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import BaseSetup.DriverSetup;
import CommonClasses.ProductionExcelFIleHandler;

public class Sanction_Applicant_Data_Gathering {

	static ProductionExcelFIleHandler ex = new ProductionExcelFIleHandler();
	static DriverSetup ds = new DriverSetup();

	@BeforeClass
	public static void FilesOpenBeforeClass() throws Exception {
		ex.ProductionAdminFileOpen();
		ex.SanctionApplicationFileOpen();
	}	

	@AfterClass
	public static void FilesClosingAfterClass() throws Exception {
		
		ex.ProductionAdminFileClose();
		ex.SanctionApplicationFileClose();
	}

	@Test(priority = 1)
	public static void Production_Admin_Login() throws Exception {
		ds.ImpWait(5);
		Sheet Admin_Data = ex.ProductionAdminGetSheet("Admin_Data");		
		String URL = Admin_Data.getRow(0).getCell(1).getStringCellValue();
		String AdminLoginID = Admin_Data.getRow(1).getCell(1).getStringCellValue();

		ds.getURL(URL);
		ds.idSendkeys("txtusename", AdminLoginID);
		ds.idSendkeys("txtpassword", "ultimatixh4m5#");
		ds.idClick("btnlogin");

		ds.idDropDownSelect("ctl00_ContentPlaceHolder1_left_Emp_Search", "Employee Code");

	}
	
	@Test(dependsOnMethods = "Production_Admin_Login", priority = 1)
	public static void Sanction_Applicant_User_Details_Gathering() throws Exception {
		Sheet Sanction_Application_User_Data=ex.SanctionApplicationGetSheet("Sanction_Application_User_Data");
		ds.ImpWait(5);

		ds.idClick("ctl00_LinkButton1");

		ds.idDropDownSelect("ctl00_ContentPlaceHolder1_left_Emp_Search", "Code + Full Name");

		ds.xClick("//span[normalize-space()='Employee']");
		ds.xClick("//span[normalize-space()='Employee Master']");
		
		String empID=Sanction_Application_User_Data.getRow(1).getCell(1).getStringCellValue().split("@")[0];

		ds.idSendkeys("ctl00_ContentPlaceHolder2_txtEmpCodeName", empID);
		ds.idClick("ctl00_ContentPlaceHolder2_btsearch1");

		Thread.sleep(3000);

		boolean userFound=false;

		for(int i=1;i<=ds.xTotalRecords("//table[@id='tblrp']/tbody/tr")-1;i++) {
			Thread.sleep(3000);
			String tableEmpId=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+(i+1)+"]/td[3]");
			if(tableEmpId.equalsIgnoreCase(empID)) {
				ds.xClick("//table[@id='tblrp']/tbody/tr["+(i+1)+"]/td[3]/a");
				userFound=true;
				if(userFound) {
					
					try {
						Thread.sleep(1000);
						ds.acceptAlert();
					} catch (Exception e) {
						// TODO: handle exception
					}

					String Initial = ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlinitial");

					String FirstName="";
					String MiddleName="";
					String ThirdName="";

					try {
						FirstName=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtF_Name","Value").trim();
					} catch (Exception e) {
						FirstName=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtF_Name","Value");
					}
					try {
						MiddleName=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtS_Name","Value").trim();
					} catch (Exception e) {
						MiddleName=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtS_Name","Value");
					}
					try {
						ThirdName=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtT_Name","Value").trim();
					} catch (Exception e) {
						ThirdName=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtT_Name","Value");
					}				
					
					
					if(MiddleName==(null)) {
						MiddleName="";
					}
					if(ThirdName==(null)) {
						ThirdName="";
					}

					String UserName=(Initial+" "+FirstName+" "+MiddleName+" "+ThirdName).trim();
					String BranchName= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlBranch");
					String Grade= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlGrade");
					String DateOfJoining= ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_wucdatejoining","Value");
					String Band= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlBand");
					String Shift= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlshift");
					String Department= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlJdept");
					String Designation= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlJDesig");
					String EmpType= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlJtype");
					String Category= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlCategory");
					String ReportingManager= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlEmp").split("-")[1].trim();;
					String CTC= ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtCTC","Value");
					String GrossSalary= ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtgross","Value");
					String BasicSalary= ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtBsalary","Value");
					String SubBranch= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlsubBranch");
					String DateOfBirth= ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtdob","Value");
					String Gender = ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlPer_Gender");					
					String AadharCardNumber = ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtAadharCardNo", "Value");
					String PanCardNumber = ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtPan", "Value");



					ds.idClick("ctl00_ContentPlaceHolder2_btnContact");
					String MobileNumber = ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtMobNo", "value");
					String WorkPhoneNo	 = ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtWorkNo", "value");
					String PersonalPhoneNo = ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtPTelNo", "value");
					String Email=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtWemail","value");


					ds.idClick("ctl00_ContentPlaceHolder2_btnSalary");

					String BussSegment=ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlBusinessSegment");
					String VerticalName=ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlVertical");
					String SubVerticalName=ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlSubVertical");


					int row=4;
					Sanction_Application_User_Data.createRow(row);
					Sanction_Application_User_Data.getRow(row).createCell(0).setCellValue(UserName);
					Sanction_Application_User_Data.getRow(row).createCell(1).setCellValue(BranchName);
					Sanction_Application_User_Data.getRow(row).createCell(2).setCellValue(Grade);
					Sanction_Application_User_Data.getRow(row).createCell(3).setCellValue(Band);
					Sanction_Application_User_Data.getRow(row).createCell(4).setCellValue(DateOfJoining);
					Sanction_Application_User_Data.getRow(row).createCell(5).setCellValue(Shift);
					Sanction_Application_User_Data.getRow(row).createCell(6).setCellValue(Designation);
					Sanction_Application_User_Data.getRow(row).createCell(7).setCellValue(CTC);
					Sanction_Application_User_Data.getRow(row).createCell(8).setCellValue(BasicSalary);
					Sanction_Application_User_Data.getRow(row).createCell(9).setCellValue(GrossSalary);
					Sanction_Application_User_Data.getRow(row).createCell(10).setCellValue(Department);
					Sanction_Application_User_Data.getRow(row).createCell(11).setCellValue(EmpType);
					Sanction_Application_User_Data.getRow(row).createCell(12).setCellValue(Category);
					Sanction_Application_User_Data.getRow(row).createCell(13).setCellValue(SubBranch);
					Sanction_Application_User_Data.getRow(row).createCell(14).setCellValue(Gender);
					Sanction_Application_User_Data.getRow(row).createCell(15).setCellValue(ReportingManager);
					Sanction_Application_User_Data.getRow(row).createCell(16).setCellValue(DateOfBirth);
					Sanction_Application_User_Data.getRow(row).createCell(17).setCellValue(MobileNumber);
					Sanction_Application_User_Data.getRow(row).createCell(18).setCellValue(Email);
					Sanction_Application_User_Data.getRow(row).createCell(19).setCellValue(BussSegment);
					Sanction_Application_User_Data.getRow(row).createCell(20).setCellValue(VerticalName);
					Sanction_Application_User_Data.getRow(row).createCell(21).setCellValue(SubVerticalName);
					Sanction_Application_User_Data.getRow(row).createCell(22).setCellValue(WorkPhoneNo);
					Sanction_Application_User_Data.getRow(row).createCell(23).setCellValue(PersonalPhoneNo);
					Sanction_Application_User_Data.getRow(row).createCell(24).setCellValue(AadharCardNumber);
					Sanction_Application_User_Data.getRow(row).createCell(25).setCellValue(PanCardNumber);

					
					ds.idClick("ctl00_LinkButton1");
					ds.idDropDownSelect("ctl00_ContentPlaceHolder1_left_Emp_Search", "Employee Code");
					i=ds.xTotalRecords("//table[@id='tblrp']/tbody/tr")+12;
					break;
				}
			}
		}
		ex.SanctionApplicationFileWrite();
	}

	@Test(dependsOnMethods = "Production_Admin_Login", priority = 2)
	public static void Production_Admin_LogOut() {
		ds.AdminLogOut();
	}

}
>>>>>>> e4eb1eb381f1529a4ae80be7f394e2c4f5a73425
