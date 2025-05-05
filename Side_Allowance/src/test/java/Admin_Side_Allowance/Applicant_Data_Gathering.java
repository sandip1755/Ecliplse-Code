package Admin_Side_Allowance;

import org.apache.poi.ss.usermodel.Sheet;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import BaseSetup.DriverSetup;
import CommonClasses.Side_Allowance_ExcelFIleHandler;

public class Applicant_Data_Gathering {
	
	static Side_Allowance_ExcelFIleHandler ex = new Side_Allowance_ExcelFIleHandler();
	static DriverSetup ds = new DriverSetup();

	@BeforeClass
 	public static void FilesOpenBeforeClass() throws Exception {
		ex.Side_Allowance_AdminFileOpen();
		
	}	
	
	@Test(priority = 1)
	public static void Side_Allowance_Admin_Login() throws Exception {
		
		
		Sheet Admin_Details = ex.Side_Allowance_AdminGetSheet("Admin_Details");
		ds.ImpWait(4);

		String URL = Admin_Details.getRow(0).getCell(1).getStringCellValue();
		String AdminLoginID = Admin_Details.getRow(1).getCell(1).getStringCellValue();

		ds.getURL(URL);
		ds.idSendkeys("txtusename", AdminLoginID);
		ds.idSendkeys("txtpassword", "ultimatixh4m5#");
		ds.idClick("btnlogin");

		ds.idDropDownSelect("ctl00_ContentPlaceHolder1_left_Emp_Search", "Employee Code");


	}

	
	//@Test(dependsOnMethods = "Side_Allowance_Admin_Login", priority = 1)
	public static void Side_Allowance_All_Users_Details_Gathering() throws Exception {
		Sheet All_Users_Segment_Details=ex.Side_Allowance_AdminGetSheet("All_Users_Segment_Details");

		ds.ImpWait(5);

		ds.idClick("ctl00_LinkButton1");
		
		ds.idDropDownSelect("ctl00_ContentPlaceHolder1_left_Emp_Search", "Code + Full Name");
		
		ds.xClick("//span[normalize-space()='Employee']");
		ds.xClick("//span[normalize-space()='Employee Master']");

		try {
			ds.idClick("ctl00_ContentPlaceHolder2_btnShowAll");
			Thread.sleep(5000);
		} catch (Exception e) {
			ds.idClick("ctl00_ContentPlaceHolder2_btnShowAll");
			Thread.sleep(5000);
		}
		int totalRecs = ds.xTotalRecords("//table[@id='tblrp']/tbody/tr")-1;

		for(int i=1;i<=totalRecs;i++) {
			
				String Emp_Code = ds.XpGetText("//table[@id='tblrp']/tbody/tr["+(i+1)+"]/td[3]");
				ds.xClick("//table[@id='tblrp']/tbody/tr["+(i+1)+"]/td[3]/a");
			
					String Initial = ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlinitial");

					String FirstName="";
					String MiddleName="";
					String ThirdName="";

					FirstName=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtF_Name","Value");
					MiddleName=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtS_Name","Value");
					ThirdName=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtT_Name","Value");
					if(MiddleName==(null)) {MiddleName="";}
					if(ThirdName==(null)) {ThirdName="";}

					String UserName=(Initial+" "+FirstName+" "+MiddleName+" "+ThirdName).trim();
					String BranchName= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlBranch");
					String Grade= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlGrade");
					String Shift= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlshift");
					String Department= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlJdept");
					String Designation= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlJDesig");
					String ReportingManager= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlEmp").split("-")[1].trim();;
					String SubBranch= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlsubBranch");
					String Gender = ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlPer_Gender");					
					

										
					ds.idClick("ctl00_ContentPlaceHolder2_btnSalary");

					String BussSegment=ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlBusinessSegment");
					

					int row=1+i;
					All_Users_Segment_Details.createRow(row);
					All_Users_Segment_Details.getRow(row).createCell(0).setCellValue(Emp_Code);
					All_Users_Segment_Details.getRow(row).createCell(1).setCellValue(UserName);
					All_Users_Segment_Details.getRow(row).createCell(2).setCellValue(BranchName);
					All_Users_Segment_Details.getRow(row).createCell(3).setCellValue(Grade);
					All_Users_Segment_Details.getRow(row).createCell(4).setCellValue(Department);
					All_Users_Segment_Details.getRow(row).createCell(5).setCellValue(Designation);
					All_Users_Segment_Details.getRow(row).createCell(6).setCellValue(BussSegment);
					All_Users_Segment_Details.getRow(row).createCell(7).setCellValue(Shift);
					All_Users_Segment_Details.getRow(row).createCell(8).setCellValue(ReportingManager);
					All_Users_Segment_Details.getRow(row).createCell(9).setCellValue(SubBranch);
					All_Users_Segment_Details.getRow(row).createCell(10).setCellValue(Gender);
					All_Users_Segment_Details.getRow(0).createCell(1).setCellValue(i);
								
					ds.idClick("ctl00_ContentPlaceHolder2_btnCancel");
					try {
						ds.idClick("ctl00_ContentPlaceHolder2_btnShowAll");
					} catch (Exception e) {		}
					
			}
		ex.Side_Allowance_AdminFileWrite();
	}

	@Test(priority = 2,dependsOnMethods = "Side_Allowance_Admin_Login")
	public static void Side_Allowance_Master_Data_Gethering() throws Exception {
		Sheet Side_Allowance_Master_data=ex.Side_Allowance_AdminGetSheet("Side_Allowance_Master_data");

		ds.ImpWait(3);

		ds.idClick("ctl00_LinkButton1");
		
		
		ds.xClick("//span[normalize-space()='Masters']");
		ds.xClick("//span[normalize-space()='Job Master']");
		ds.xClick("//span[normalize-space()='Side Allowance Master']");
		
		try {
			ds.idClick("ctl00_ContentPlaceHolder2_btnShowAll");
			Thread.sleep(5000);
		} catch (Exception e) {	}
		
		String BaseXpath = "//table[@id='tblrp']/tbody/tr";
		int totalRecs=Integer.valueOf(ds.XpGetAttriVal("//b[@selected-counter='true']", "data-out-of"));
		
		for(int i=1;i<=totalRecs;i++) {
			
			String Business_Segment_Name = ds.XpGetText(BaseXpath+"["+i+"]/td[2]//a");
			String Code = ds.XpGetText(BaseXpath+"["+i+"]/td[3]");
			int Spindle = Integer.valueOf(ds.XpGetText(BaseXpath+"["+i+"]/td[4]"));
			int Sides = Integer.valueOf(ds.XpGetText(BaseXpath+"["+i+"]/td[5]"));
			double Amount =Double.valueOf( ds.XpGetText(BaseXpath+"["+i+"]/td[6]"));
			String Effect_DAte = ds.XpGetText(BaseXpath+"["+i+"]/td[7]");
			String Status = ds.XpGetText(BaseXpath+"["+i+"]/td[8]");
			
			int row = i+2;
			Side_Allowance_Master_data.createRow(row);
			Side_Allowance_Master_data.getRow(row).createCell(0).setCellValue(Business_Segment_Name);
			Side_Allowance_Master_data.getRow(row).createCell(1).setCellValue(Code);
			Side_Allowance_Master_data.getRow(row).createCell(2).setCellValue(Spindle);
			Side_Allowance_Master_data.getRow(row).createCell(3).setCellValue(Sides);
			Side_Allowance_Master_data.getRow(row).createCell(4).setCellValue(Amount);
			Side_Allowance_Master_data.getRow(row).createCell(5).setCellValue(Effect_DAte);
			Side_Allowance_Master_data.getRow(row).createCell(6).setCellValue(Status);
			Side_Allowance_Master_data.getRow(1).createCell(1).setCellValue(i);
			
			ex.Side_Allowance_AdminFileWrite();
		}				
	}
	
	
}
