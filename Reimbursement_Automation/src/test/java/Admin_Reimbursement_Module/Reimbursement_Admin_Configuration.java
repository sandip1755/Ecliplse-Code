package Admin_Reimbursement_Module;


import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.poi.ss.usermodel.Sheet;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseSetup.DriverSetup;
import CommonClasses.Reimbursement_Excel_FIle_Handler;

public class Reimbursement_Admin_Configuration {

	static ArrayList<String> Schemes_List_From_Excel = new ArrayList<>();
	static ArrayList<String> Existing_Schemes = new ArrayList<>();
	static List<String> Creating_New_Reimbursement_Scheme_List=new ArrayList<>();
	static Map<String, String> Existing_Allocated_Employee_Reimbursement_Schemes_WithDates = new HashMap<>();



	@Test(priority = 1)
	public static void Admin_Login() throws Exception {
		DriverSetup ds = new DriverSetup();
		Reimbursement_Excel_FIle_Handler rex= new Reimbursement_Excel_FIle_Handler();
		rex.Reimbursement_AdminFileOpen();
		Sheet Admin_Side_Details = rex.Reimbursement_AdminGetSheet("Admin_Side_Details");
		ds.ImpWait(4);

		String URL = Admin_Side_Details.getRow(0).getCell(1).getStringCellValue();
		String AdminLoginID = Admin_Side_Details.getRow(1).getCell(1).getStringCellValue();


		ds.getURL(URL);
		ds.idSendkeys("txtusename", AdminLoginID);
		ds.idSendkeys("txtpassword", "ultimatixh4m5#");
		ds.idClick("btnlogin");
		ds.idDropDownSelect("ctl00_ContentPlaceHolder1_left_Emp_Search", "Employee Code");
	}

	//@Test(priority = 2)
	public static void Getting_All_Active_Grades() throws Exception {
		DriverSetup ds = new DriverSetup();
		Reimbursement_Excel_FIle_Handler rex= new Reimbursement_Excel_FIle_Handler();
		rex.Reimbursement_AdminFileOpen();
		Sheet Grade_Allocation = rex.Reimbursement_AdminGetSheet("Grade_Allocation");

		ds.xClick("//span[normalize-space()='Masters']");
		ds.xClick("//span[normalize-space()='Job Master']");
		ds.xClick("//span[normalize-space()='Grade Master']");
		List<String> Grades = new ArrayList<>();

		int GradeColumnNo=0;
		int StatusColumnNo=0;


		int total_headers = ds.xTotalRecords("//table[@id='tblrp']/thead/tr/th");
		for(int a =1;a<=total_headers;a++) {
			String HeaderName=ds.XpGetText("//table[@id='tblrp']/thead/tr/th["+a+"]");
			if(HeaderName.equalsIgnoreCase("Grade")) {
				GradeColumnNo=a;
			}
			if(HeaderName.equalsIgnoreCase("Status")) {
				StatusColumnNo=a;
			}
		}

		int TotalGrades=ds.xTotalRecords("//table[@id='tblrp']/tbody/tr")-1;
		for(int a =1;a<=TotalGrades;a++) {
			String Status =ds.XpGetText("//table[@id='tblrp']/tbody/tr["+a+"]/td["+StatusColumnNo+"]");
			if(Status.equalsIgnoreCase("Active")) {
				String Grade =ds.XpGetText("//table[@id='tblrp']/tbody/tr["+a+"]/td["+GradeColumnNo+"]");

				Grades.add(Grade);
			}
		}
		String[] GradesArray = Grades.toArray(new String[0]);

		rex.Options_Adding_In_Sheet_Row(Grade_Allocation, GradesArray, 1, 100, 2);

		rex.Reimbursement_AdminFileWrite();
	}

	//@Test(priority = 3)
	public static void Admin_Reimbursement_Option_Selection() throws Exception {
		DriverSetup ds = new DriverSetup();
		ds.ImpWait(5);

		ds.xClick("//span[normalize-space()='Masters']");
		ds.xClick("//span[normalize-space()='Company Structure']");
		ds.xClick("//span[normalize-space()='Allowance Deduction Master']");

	}

	//@Test(priority = 4)
	public static void Admin_Existing_Reimbursements_Storing() throws Exception {
		DriverSetup ds = new DriverSetup();
		Reimbursement_Excel_FIle_Handler rex= new Reimbursement_Excel_FIle_Handler();
		rex.Reimbursement_AdminFileOpen();
		ds.ImpWait(5);
		Sheet Older_Grade_Allocations = rex.Reimbursement_AdminGetSheet("Older_Grade_Allocations");
		Sheet Older_Reimbursements = rex.Reimbursement_AdminGetSheet("Older_Reimbursements");
		Sheet Reimbursement_Creation = rex.Reimbursement_AdminGetSheet("Reimbursement_Creation");


		List<String> Old_Reimbursements = new ArrayList<>();
		int TypeColumnNo=0;
		int AllowanceColumnNo=0;

		int totalHeaders=ds.xTotalRecords("//table[@id='tblrp']/thead/tr/th");
		for(int a =1;a<=totalHeaders;a++) {
			String HeaderName=ds.XpGetText("//table[@id='tblrp']/thead/tr/th["+a+"]");
			if(HeaderName.equalsIgnoreCase("Type")) {
				TypeColumnNo=a;
			}
			if(HeaderName.equalsIgnoreCase("Allowance")) {
				AllowanceColumnNo=a;
			}
		}

		List<String> New_Reimbursements = new ArrayList<>();
		// New Reimbursements getting
		int total_New_Reims=(int)Reimbursement_Creation.getRow(0).getCell(1).getNumericCellValue();
		for(int a =1;a<=total_New_Reims;a++) {
			String ReimbursementName =Reimbursement_Creation.getRow(1).getCell(a).getStringCellValue();
			New_Reimbursements.add(ReimbursementName);
		}

		// Storing the Reimbursement type Allowances In the List
		int TotalAllowances=ds.xTotalRecords("//table[@id='tblrp']/tbody/tr")-1;
		for(int a =1;a<=TotalAllowances;a++) {
			String Type =ds.XpGetText("//table[@id='tblrp']/tbody/tr["+a+"]/td["+TypeColumnNo+"]");
			if(Type.equalsIgnoreCase("Reimbursement")) {
				String Reimbursement =ds.XpGetText("//table[@id='tblrp']/tbody/tr["+a+"]/td["+AllowanceColumnNo+"]");

				Old_Reimbursements.add(Reimbursement);
			}
		}

		//

		int applicationCount=1;
		for(int i=1;i<=TotalAllowances;i++) {

			//System.out.println("TotalAllowances is "+ TotalAllowances);
			Thread.sleep(1000);
			String AllowanceName=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+i+"]/td["+AllowanceColumnNo+"]");
			//System.out.println("AllowanceName is "+ AllowanceName);
			if(New_Reimbursements.contains(AllowanceName)) {

				System.out.println("Collecting the "+AllowanceName+" Details ");
				Older_Reimbursements.getRow(0).createCell(1).setCellValue(applicationCount);
				ds.xClick("//table[@id='tblrp']/tbody/tr["+i+"]/td["+AllowanceColumnNo+"]/a");
				Thread.sleep(2000);

				String ShortName=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtAdSortName", "value");
				String CalculateOn=ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlCalculateOn");
				String Type=ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlFlag");
				int Sorting_Number=ds.getNumsFromStartingString(ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtAdLevel", "value"));
				String DefID=ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddldef");
				//boolean Optional=ds.idSeleced("ctl00_ContentPlaceHolder2_ChkOptional");

				// Settings Data Collections
				ds.idClick("__tab_ctl00_ContentPlaceHolder2_TCEmpInc_Tab4");
				int Effective_Month=0;
				try {
					Effective_Month=ds.getNumsFromStartingString(ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_txteffectivemonth", "value"));
				} catch (Exception e) {
				}

				boolean AutoPaid=ds.idSeleced("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_chkAutoPaid");
				String ReleaseOn = null;
				if(AutoPaid) {
					ReleaseOn=ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_ddlreleaseon");
				}

				//Getting Reimbursement Settings
				int	No_of_Tax_Free_App_Limit=ds.getNumsFromStartingString(ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_txtNon_Taxable_Limit","value"));
				int	No_of_Taxable_App_Limit=ds.getNumsFromStartingString(ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_txtTaxable_limit","value"));
				int	No_of_Monthly_Apps_Limit=ds.getNumsFromStartingString(ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_txtMonthlyLimit","value"));
				int	Min_Leave_for_LTA_Apps_Limit =ds.getNumsFromStartingString(ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_txtLTA_Leave_App_Limit","value"));
				String Reimbursement_Guideline=ds.idGetText("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_txtReimGuideline");
				boolean	Add_Reimbursement_Sub_Expense=ds.idSeleced("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_ChkDefineReimSubExpense");
				boolean Reimbursement_base_Reimbursement=ds.idSeleced("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_ChkDefineReimSubExpense");
				boolean	Display_Balance=ds.idSeleced("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_chkDisplayBalance");
				boolean	Attachment_Mandatory=ds.idSeleced("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_chkAttach");
				boolean	Allow_Negative_Balance=ds.idSeleced("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_chkNegative");
				int	Block_Application_Limit	=ds.getNumsFromStartingString(ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_txtBlock_Application","value"));
				boolean	Display_In_Reimbursement_Slip=ds.idSeleced("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_chkDisplay_In_Salary");
				boolean	Carry_Forward_next_Year=ds.idSeleced("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_chkCF");
				boolean	Quarterly_Reimbursement=ds.idSeleced("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_ChkQuarterly");
				boolean	Active=ds.idSeleced("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_chkActive");
				boolean	Not_Effect_On_Salary=ds.idSeleced("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_chkEffectonSalary");
				boolean	Part_of_CTC=ds.idSeleced("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_chkPart_Of_CTC");
				boolean	For_Full_Final=ds.idSeleced("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_chkForFnF");
				boolean	Is_Rounding=ds.idSeleced("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_Chk_ADRounding");


				//Getting Grade Allocation Details
				ds.idClick("__tab_ctl00_ContentPlaceHolder2_TCEmpInc_Tab2");
				int Total_Grade_Allocation_Table_Rows=ds.xTotalRecords("//table[@id='Table6']/tbody/tr[1]/td");

				int Check_Box_Column_No=1;
				int Grade_ColumnNo=2;
				int Mode_ColumnNo = 0;
				int Amount_ColumnNo = 0;
				int Max_Limit_ColumnNo = 0;
				int Tax_free_Amount_Per_FY_ColumnNo = 0;

				for(int a =1;a<=Total_Grade_Allocation_Table_Rows;a++) {
					String HeaderName=ds.XpGetText("//table[@id='Table6']/tbody/tr[1]/td["+a+"]");

					if(HeaderName.isBlank()) {
						Check_Box_Column_No=a;
					}
					if(HeaderName.contains("Grade")) {
						Grade_ColumnNo=a;
					}
					if(HeaderName.contains("Mode")) {
						Mode_ColumnNo=a;
					}
					if(HeaderName.contains("Amount") &&(!HeaderName.contains("Tax free Amount"))) {
						Amount_ColumnNo=a;
					}
					if(HeaderName.contains("Max Limit")) {
						Max_Limit_ColumnNo=a;
					}
					if(HeaderName.contains("Tax free Amount (Per FY)")) {
						Tax_free_Amount_Per_FY_ColumnNo=a;
					}

				}

				int Total_Grade_Allocation_Data_Rows=ds.xTotalRecords("//table[@id='Table6']/tbody/tr")-2;
				for(int a =1;a<=Total_Grade_Allocation_Data_Rows;a++) {
					Boolean Allocated=ds.xSelected("//table[@id='Table6']/tbody/tr["+(a+1)+"]/td["+Check_Box_Column_No+"]/input");
					String Grade_Name=ds.XpGetText("//table[@id='Table6']/tbody/tr["+(a+1)+"]/td["+Grade_ColumnNo+"]");
					String Mode=ds.xGetDrpSelectedOption("//table[@id='Table6']/tbody/tr["+(a+1)+"]/td["+Mode_ColumnNo+"]/select");
					int Amount=ds.getNumsFromStartingString(ds.XpGetAttriVal("//table[@id='Table6']/tbody/tr["+(a+1)+"]/td["+Amount_ColumnNo+"]/input","value"));
					int Max_Limit=ds.getNumsFromStartingString(ds.XpGetAttriVal("//table[@id='Table6']/tbody/tr["+(a+1)+"]/td["+Max_Limit_ColumnNo+"]/input","value"));
					int Tax_free_Amount_Per_FY=ds.getNumsFromStartingString(ds.XpGetAttriVal("//table[@id='Table6']/tbody/tr["+(a+1)+"]/td["+Tax_free_Amount_Per_FY_ColumnNo+"]/input","value"));

					int b=Older_Grade_Allocations.getLastRowNum()+1;
					Older_Grade_Allocations.createRow(b);

					Older_Grade_Allocations.getRow(b).createCell(0).setCellValue(Allocated);
					Older_Grade_Allocations.getRow(b).createCell(1).setCellValue(AllowanceName);
					Older_Grade_Allocations.getRow(b).createCell(2).setCellValue(Grade_Name);
					Older_Grade_Allocations.getRow(b).createCell(3).setCellValue(Mode);
					Older_Grade_Allocations.getRow(b).createCell(4).setCellValue(Amount);
					Older_Grade_Allocations.getRow(b).createCell(5).setCellValue(Max_Limit);
					Older_Grade_Allocations.getRow(b).createCell(6).setCellValue(Tax_free_Amount_Per_FY);


				}






				// Quarterly_Reimbursement Settings Gathering

				//				if(Quarterly_Reimbursement==true) {
				//					ds.xClick("//span[normalize-space()='Quarter Setting']");
				//
				//					String Financial_Year= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_TCEmpInc_Tab8_ddlFinancialYear");
				//
				//					int Total_Quater_table_Headers=ds.xTotalRecords("//table[@id='tblQuarter']/thead/tr/th");
				//
				//					int Quater_Name_ColumnNo=1;
				//					int From_Date_ColumnNo = 0;
				//					int To_Date_ColumnNo = 0;
				//					int Reimbursement_Upto_Date_ColumnNo = 0;
				//					int Taxable_ColumnNo = 0;
				//
				//					for(int a =1;a<=Total_Quater_table_Headers;a++) {
				//						String HeaderName=ds.XpGetText("//table[@id='tblQuarter']/thead/tr/th["+a+"]");
				//						if(HeaderName.isBlank()) {
				//							Quater_Name_ColumnNo=a;
				//						}
				//						if(HeaderName.equalsIgnoreCase("From Date")) {
				//							From_Date_ColumnNo=a;
				//						}
				//						if(HeaderName.equalsIgnoreCase("To Date")) {
				//							To_Date_ColumnNo=a;
				//						}
				//						if(HeaderName.equalsIgnoreCase("Reimbursement Upto Date")) {
				//							Reimbursement_Upto_Date_ColumnNo=a;
				//						}
				//						if(HeaderName.equalsIgnoreCase("Taxable")) {
				//							Taxable_ColumnNo=a;
				//						}
				//
				//					}
				//
				//					int Total_Quater_table_Rows=ds.xTotalRecords("//table[@id='tblQuarter']/tbody/tr")-1;
				//					for(int a =1;a<=Total_Quater_table_Rows;a++) {
				//						String Quater_Name=ds.idGetText("//table[@id='tblQuarter']/tbody/tr["+a+"]/td["+Quater_Name_ColumnNo+"]/span");
				//						String From_Date=ds.idGetText("//table[@id='tblQuarter']/tbody/tr["+a+"]/td["+From_Date_ColumnNo+"]/span");
				//						String To_Date=ds.idGetText("//table[@id='tblQuarter']/tbody/tr["+a+"]/td["+To_Date_ColumnNo+"]/span");
				//						String Reimbursement_Upto_Date=ds.IDGetAttriVal("//table[@id='tblQuarter']/tbody/tr["+a+"]/td["+Reimbursement_Upto_Date_ColumnNo+"]/span","value");
				//						boolean Taxable=ds.idSeleced("//table[@id='tblQuarter']/tbody/tr["+a+"]/td["+Taxable_ColumnNo+"]/input");
				//
				//						int b=Older_Grade_Allocations.getPhysicalNumberOfRows();
				//						Older_Grade_Allocations.createRow(b);
				//
				//						Older_Quater_Allocations.getRow(b).createCell(0).setCellValue(true);
				//						Older_Quater_Allocations.getRow(b).createCell(1).setCellValue(Financial_Year);
				//						Older_Quater_Allocations.getRow(b).createCell(2).setCellValue(AllowanceName);
				//						Older_Quater_Allocations.getRow(b).createCell(3).setCellValue(Quater_Name);
				//						Older_Quater_Allocations.getRow(b).createCell(4).setCellValue(From_Date);
				//						Older_Quater_Allocations.getRow(b).createCell(5).setCellValue(To_Date);
				//						Older_Quater_Allocations.getRow(b).createCell(6).setCellValue(Reimbursement_Upto_Date);
				//						Older_Quater_Allocations.getRow(b).createCell(7).setCellValue(Taxable);
				//
				//
				//					}
				//				}		a

				// Storing the Reimbursement Settings data
				Older_Reimbursements.getRow(1).createCell(applicationCount).setCellValue(AllowanceName);
				Older_Reimbursements.getRow(2).createCell(applicationCount).setCellValue(ShortName);
				Older_Reimbursements.getRow(3).createCell(applicationCount).setCellValue(CalculateOn);
				Older_Reimbursements.getRow(4).createCell(applicationCount).setCellValue(Type);
				Older_Reimbursements.getRow(5).createCell(applicationCount).setCellValue(Sorting_Number);
				Older_Reimbursements.getRow(6).createCell(applicationCount).setCellValue(DefID);
				Older_Reimbursements.getRow(7).createCell(applicationCount).setCellValue(Effective_Month);
				Older_Reimbursements.getRow(8).createCell(applicationCount).setCellValue(AutoPaid);
				Older_Reimbursements.getRow(9).createCell(applicationCount).setCellValue(ReleaseOn);
				Older_Reimbursements.getRow(10).createCell(applicationCount).setCellValue(No_of_Tax_Free_App_Limit);
				Older_Reimbursements.getRow(11).createCell(applicationCount).setCellValue(No_of_Taxable_App_Limit);
				Older_Reimbursements.getRow(12).createCell(applicationCount).setCellValue(No_of_Monthly_Apps_Limit);
				Older_Reimbursements.getRow(13).createCell(applicationCount).setCellValue(Min_Leave_for_LTA_Apps_Limit);
				Older_Reimbursements.getRow(14).createCell(applicationCount).setCellValue(Reimbursement_Guideline);
				Older_Reimbursements.getRow(15).createCell(applicationCount).setCellValue(Add_Reimbursement_Sub_Expense);
				Older_Reimbursements.getRow(16).createCell(applicationCount).setCellValue(Reimbursement_base_Reimbursement);
				Older_Reimbursements.getRow(17).createCell(applicationCount).setCellValue(Display_Balance);
				Older_Reimbursements.getRow(18).createCell(applicationCount).setCellValue(Attachment_Mandatory);
				Older_Reimbursements.getRow(19).createCell(applicationCount).setCellValue(Allow_Negative_Balance);
				Older_Reimbursements.getRow(20).createCell(applicationCount).setCellValue(Block_Application_Limit);
				Older_Reimbursements.getRow(21).createCell(applicationCount).setCellValue(Display_In_Reimbursement_Slip);
				Older_Reimbursements.getRow(22).createCell(applicationCount).setCellValue(Carry_Forward_next_Year);
				Older_Reimbursements.getRow(23).createCell(applicationCount).setCellValue(Quarterly_Reimbursement);
				Older_Reimbursements.getRow(24).createCell(applicationCount).setCellValue(Active);
				Older_Reimbursements.getRow(25).createCell(applicationCount).setCellValue(Not_Effect_On_Salary);
				Older_Reimbursements.getRow(26).createCell(applicationCount).setCellValue(Part_of_CTC);
				Older_Reimbursements.getRow(27).createCell(applicationCount).setCellValue(For_Full_Final);
				Older_Reimbursements.getRow(28).createCell(applicationCount).setCellValue(Is_Rounding);

				rex.Reimbursement_AdminFileWrite();
				ds.idClick("ctl00_ContentPlaceHolder2_btnback");
				applicationCount=applicationCount+1;
			}

		}


	}

	//@Test(priority = 5)
	public static void Admin_New_Reimbursements_Creation() throws Exception {
		DriverSetup ds = new DriverSetup();
		Reimbursement_Excel_FIle_Handler rex= new Reimbursement_Excel_FIle_Handler();
		rex.Reimbursement_ApplicationFileOpen();
		rex.Reimbursement_AdminFileOpen();
		Sheet Grade_Allocation = rex.Reimbursement_AdminGetSheet("Grade_Allocation");
		Sheet Reimbursement_Creation = rex.Reimbursement_AdminGetSheet("Reimbursement_Creation");

		List<String> New_Reimbursements = new ArrayList<>();
		// New Reimbursements getting
		int total_New_Reims=(int)Reimbursement_Creation.getRow(0).getCell(1).getNumericCellValue();
		for(int a =1;a<=total_New_Reims;a++) {
			String ReimbursementName =Reimbursement_Creation.getRow(1).getCell(a).getStringCellValue();
			New_Reimbursements.add(ReimbursementName);
		}
		int Total_New_Reimbursements=(int)Reimbursement_Creation.getRow(0).getCell(1).getNumericCellValue();

		// Creating the new Reimbursements
		for(int i=1;i<=Total_New_Reimbursements;i++) {


			String ReimbursementName= Reimbursement_Creation.getRow(1).getCell(i).getStringCellValue();
			String ShortName= Reimbursement_Creation.getRow(2).getCell(i).getStringCellValue();
			String CalculateOn	= Reimbursement_Creation.getRow(3).getCell(i).getStringCellValue();
			String Type= Reimbursement_Creation.getRow(4).getCell(i).getStringCellValue();
			int Sorting_Number= (int)Reimbursement_Creation.getRow(5).getCell(i).getNumericCellValue();
			String DefID= Reimbursement_Creation.getRow(6).getCell(i).getStringCellValue();
			int	Effective_Month= (int)Reimbursement_Creation.getRow(7).getCell(i).getNumericCellValue();
			boolean AutoPaid= Reimbursement_Creation.getRow(8).getCell(i).getBooleanCellValue();
			String ReleaseOn= Reimbursement_Creation.getRow(9).getCell(i).getStringCellValue();
			int No_of_Tax_Free_App_Limit= (int)Reimbursement_Creation.getRow(10).getCell(i).getNumericCellValue();
			int No_of_Taxable_App_Limit=(int) Reimbursement_Creation.getRow(11).getCell(i).getNumericCellValue();
			int No_of_Monthly_Apps_Limit= (int)Reimbursement_Creation.getRow(12).getCell(i).getNumericCellValue();
			int Min_Leave_for_LTA_Apps_Limit=(int) Reimbursement_Creation.getRow(13).getCell(i).getNumericCellValue();
			String Reimbursement_Guideline= Reimbursement_Creation.getRow(14).getCell(i).getStringCellValue();
			boolean Add_Reimbursement_Sub_Expense= Reimbursement_Creation.getRow(15).getCell(i).getBooleanCellValue();
			boolean Reimbursement_base_Reimbursement= Reimbursement_Creation.getRow(16).getCell(i).getBooleanCellValue();
			boolean Display_Balance= Reimbursement_Creation.getRow(17).getCell(i).getBooleanCellValue();
			boolean Attachment_Mandatory= Reimbursement_Creation.getRow(18).getCell(i).getBooleanCellValue();
			boolean Allow_Negative_Balance= Reimbursement_Creation.getRow(19).getCell(i).getBooleanCellValue();
			int Block_Application_Limit=(int) Reimbursement_Creation.getRow(20).getCell(i).getNumericCellValue();
			boolean Display_In_Reimbursement_Slip= Reimbursement_Creation.getRow(21).getCell(i).getBooleanCellValue();
			boolean Carry_Forward_next_Year= Reimbursement_Creation.getRow(22).getCell(i).getBooleanCellValue();
			boolean Quarterly_Reimbursement= Reimbursement_Creation.getRow(23).getCell(i).getBooleanCellValue();
			boolean Active= Reimbursement_Creation.getRow(24).getCell(i).getBooleanCellValue();
			boolean Not_Effect_On_Salary= Reimbursement_Creation.getRow(25).getCell(i).getBooleanCellValue();
			boolean Part_of_CTC=	Reimbursement_Creation.getRow(26).getCell(i).getBooleanCellValue();
			boolean For_Full_Final=Reimbursement_Creation.getRow(27).getCell(i).getBooleanCellValue();
			boolean Is_Rounding=	Reimbursement_Creation.getRow(28).getCell(i).getBooleanCellValue();



			//Checking in table the same Reimbursement Name
			int TypeColumnNo=0;
			int AllowanceColumnNo=0;

			int totalHeaders=ds.xTotalRecords("//table[@id='tblrp']/thead/tr/th");
			for(int a =1;a<=totalHeaders;a++) {
				String HeaderName=ds.XpGetText("//table[@id='tblrp']/thead/tr/th["+a+"]");
				if(HeaderName.equalsIgnoreCase("Type")) {
					TypeColumnNo=a;
				}
				if(HeaderName.equalsIgnoreCase("Allowance")) {
					AllowanceColumnNo=a;
				}
			}

			boolean updateApplication=false;

			int TotalAllowances=ds.xTotalRecords("//table[@id='tblrp']/tbody/tr")-1;
			for(int a =1;a<=TotalAllowances;a++) {
				String AllowanceType =ds.XpGetText("//table[@id='tblrp']/tbody/tr["+a+"]/td["+TypeColumnNo+"]");
				if(AllowanceType.equalsIgnoreCase("Reimbursement")) {
					String ReimbursementInTable =ds.XpGetText("//table[@id='tblrp']/tbody/tr["+a+"]/td["+AllowanceColumnNo+"]");
					if(ReimbursementInTable.equalsIgnoreCase(ReimbursementName)) {
						updateApplication=true;
						ds.xClick("//table[@id='tblrp']/tbody/tr["+a+"]/td["+AllowanceColumnNo+"]/a");
						break;
					}
				}
			}

			// Application Creation Starting
			if(!updateApplication) {
				ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");
				ds.idSendkeys("ctl00_ContentPlaceHolder2_txtAdName", ReimbursementName);
			}


			// Short Name
			ds.idSendkeys("ctl00_ContentPlaceHolder2_txtAdSortName", ShortName);

			//Reimbursement Selection
			try {
				ds.xClick("//label[normalize-space()='Reimbursement']");
			} catch (Exception e) {
				ds.idClick("ctl00_ContentPlaceHolder2_rbAllowance_type_1");
			}


			// Calculation on
			ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlCalculateOn", CalculateOn);

			//Type
			ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlFlag", Type);

			// Sorting Number
			ds.idSendkeys("ctl00_ContentPlaceHolder2_txtAdLevel",String.valueOf(Sorting_Number));

			// Def ID Selection
			ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddldef", DefID);

			///////////////////// Selecting the More settings Option
			ds.idClick("__tab_ctl00_ContentPlaceHolder2_TCEmpInc_Tab4");

			//Filling Effective Month
			ds.idSendkeys("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_txteffectivemonth", Effective_Month);

			// Auto Paid section
			boolean ap=ds.idSeleced("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_chkAutoPaid");
			if(!ap && AutoPaid) {
				ds.idClick("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_chkAutoPaid");
				//Release On Selection
				ds.idDropDownSelect("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_ddlreleaseon", ReleaseOn);
			}
			if(ap && !AutoPaid) {
				ds.idClick("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_chkAutoPaid");
			}




			// tax free application limit
			ds.idSendkeys("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_txtNon_Taxable_Limit", No_of_Tax_Free_App_Limit);

			//Taxable App. Limit	selection
			ds.idSendkeys("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_txtTaxable_limit", No_of_Taxable_App_Limit);

			//Monthly Limit	 selection
			ds.idSendkeys("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_txtMonthlyLimit", No_of_Monthly_Apps_Limit);

			if(DefID.equalsIgnoreCase("LTA")) {
				// Min Leave for LTA App selection
				ds.idSendkeys("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_txtLTA_Leave_App_Limit", Min_Leave_for_LTA_Apps_Limit);

				//Block Application Limit selection
				ds.idSendkeys("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_txtBlock_Application", Block_Application_Limit);

			}

			//Reimbursement Guideline
			ds.idSendkeys("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_txtReimGuideline", Reimbursement_Guideline);

			//Add Reimbursement Sub Expense	selection
			{
				boolean Existing_Selection=ds.idSeleced("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_ChkDefineReimSubExpense");
				if((!Existing_Selection &&Add_Reimbursement_Sub_Expense)||(Existing_Selection && !Add_Reimbursement_Sub_Expense)) {
					ds.idClick("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_ChkDefineReimSubExpense");
				}
			}


			//Reimbursement base Reimbursement
			{
				boolean Existing_Selection=ds.idSeleced("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_ChkDefineReimSubExpense");
				if((!Existing_Selection &&Reimbursement_base_Reimbursement)||(Existing_Selection &&!Reimbursement_base_Reimbursement)) {
					ds.idClick("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_ChkDefineReimSubExpense");
				}
			}

			//Display Balance
			{
				boolean Existing_Selection=ds.idSeleced("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_chkDisplayBalance");
				if((!Existing_Selection &&Display_Balance)||(Existing_Selection &&!Display_Balance)) {
					ds.idClick("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_chkDisplayBalance");
				}

			}

			//Attachment Mandatory
			{
				boolean Existing_Selection=ds.idSeleced("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_chkAttach");
				if((!Existing_Selection &&Attachment_Mandatory)||(Existing_Selection &&!Attachment_Mandatory)) {
					ds.idClick("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_chkAttach");
				}
			}

			//Allow Negative Balance
			{
				boolean Existing_Selection=ds.idSeleced("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_chkNegative");
				if((!Existing_Selection && Allow_Negative_Balance)||(Existing_Selection && !Allow_Negative_Balance)) {
					ds.idClick("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_chkNegative");
				}
			}

			//Display In Reimbursement Slip
			{
				boolean Existing_Selection=ds.idSeleced("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_chkDisplay_In_Salary");
				if((!Existing_Selection &&Display_In_Reimbursement_Slip)||(Existing_Selection && !Display_In_Reimbursement_Slip)) {
					ds.idClick("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_chkDisplay_In_Salary");
				}

			}

			//Carry Forward next Year
			{
				boolean Existing_Selection=ds.idSeleced("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_chkCF");
				if((!Existing_Selection && Carry_Forward_next_Year)||(Existing_Selection &&!Carry_Forward_next_Year)) {
					ds.idClick("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_chkCF");
				}

			}

			//Quarterly Reimbursement
			{
				boolean Existing_Selection=ds.idSeleced("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_ChkQuarterly");
				if((!Existing_Selection && Quarterly_Reimbursement)||(Existing_Selection && !Quarterly_Reimbursement)) {
					ds.idClick("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_ChkQuarterly");
				}

			}

			//Active
			{
				boolean Existing_Selection=ds.idSeleced("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_chkActive");
				if((!Existing_Selection && Active)||(Existing_Selection && !Active)) {
					ds.idClick("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_chkActive");
				}

			}

			//Not Effect On Salary
			{
				boolean enabled=ds.idEnabled("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_chkEffectonSalary");
				if(!enabled){
					boolean Existing_Selection=ds.idSeleced("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_chkEffectonSalary");
					if((!Existing_Selection && Not_Effect_On_Salary)||(Existing_Selection &&!Not_Effect_On_Salary)) {
						ds.idClick("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_chkEffectonSalary");
					}
				}else {
					Reimbursement_Creation.getRow(25).createCell(i).setCellValue(true);
				}

			}

			//part of ctc
			{
				boolean Existing_Selection=ds.idSeleced("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_chkPart_Of_CTC");
				if((!Existing_Selection && Part_of_CTC)||(Existing_Selection &&!Part_of_CTC)) {
					ds.idClick("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_chkPart_Of_CTC");
				}

			}

			//Full and Final Settlement
			{
				boolean Existing_Selection=ds.idSeleced("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_chkForFnF");
				if((!Existing_Selection && For_Full_Final)||(Existing_Selection &&!For_Full_Final)) {
					ds.idClick("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_chkForFnF");
				}

			}

			//is Rounding
			{
				boolean Existing_Selection=ds.idSeleced("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_Chk_ADRounding");
				if((!Existing_Selection &&Is_Rounding)||(Existing_Selection && !Is_Rounding)) {
					ds.idClick("ctl00_ContentPlaceHolder2_TCEmpInc_Tab4_Chk_ADRounding");
				}

			}

			////////////// Grade Allocation Selection //////////
			ds.idClick("__tab_ctl00_ContentPlaceHolder2_TCEmpInc_Tab2");
			int Total_Grade_Allocation_Table_Rows=ds.xTotalRecords("//table[@id='Table6']/tbody/tr[1]/td");

			int Check_Box_Column_No=1;
			int Grade_ColumnNo=2;
			int Mode_ColumnNo = 0;
			int Amount_ColumnNo = 0;
			int Max_Limit_ColumnNo = 0;
			int Tax_free_Amount_Per_FY_ColumnNo = 0;

			for(int l =1;l<=Total_Grade_Allocation_Table_Rows;l++) {
				String HeaderName=ds.XpGetText("//table[@id='Table6']/tbody/tr[1]/td["+(l)+"]");

				if(HeaderName.isBlank()) {
					Check_Box_Column_No=l;
				}
				if(HeaderName.contains("Grade")) {
					Grade_ColumnNo=l;
				}
				if(HeaderName.contains("Mode")) {
					Mode_ColumnNo=l;
				}
				if(HeaderName.contains("Amount") &&(!HeaderName.contains("Tax free Amount"))) {
					Amount_ColumnNo=l;
				}
				if(HeaderName.contains("Max Limit")) {
					Max_Limit_ColumnNo=l;
				}
				if(HeaderName.contains("Tax free Amount (Per FY)")) {
					Tax_free_Amount_Per_FY_ColumnNo=l;
					break;
				}

			}

			int total_data_in_Grade_Allocation_Sheet=Grade_Allocation.getPhysicalNumberOfRows();
			int Total_Grade_Allocation_Data_Rows=ds.xTotalRecords("//table[@id='Table6']/tbody/tr")-2;
			//int Total_Grade_Allocation_Data_Rowssta=driver.findElements(By.xpath("//table[@id='Table6']/tbody/tr")).size();

			for(int a =1;a<=Total_Grade_Allocation_Data_Rows;a++) {

				System.out.println("A value is "+a);
				System.out.println("Total_Grade_Allocation_Data_Rows value is "+Total_Grade_Allocation_Data_Rows);

				String Grade_Name=null;
				try {
					Grade_Name=ds.XpGetText("//table[@id='Table6']/tbody/tr["+(a+1)+"]/td["+Grade_ColumnNo+"]");
				} catch (Exception e) {
					break;
				}


				for(int k =1;k<=total_data_in_Grade_Allocation_Sheet;k++) {
					String Reimbursement_Name_In_Excel=Grade_Allocation.getRow(k).getCell(1).getStringCellValue().trim();
					if(Reimbursement_Name_In_Excel.equalsIgnoreCase(ReimbursementName.trim())) {
						String Grade_Name_In_Excel=Grade_Allocation.getRow(k).getCell(2).getStringCellValue();
						if(Grade_Name.equalsIgnoreCase(Grade_Name_In_Excel)) {
							boolean Allocated=ds.xSelected("//table[@id='Table6']/tbody/tr["+(a+1)+"]/td["+Check_Box_Column_No+"]/input");
							boolean Allocated_In_Excel=Grade_Allocation.getRow(k).getCell(0).getBooleanCellValue();
							if((!Allocated && Allocated_In_Excel)||(Allocated &&!Allocated_In_Excel)) {
								ds.xClick("//table[@id='Table6']/tbody/tr["+(a+1)+"]/td["+Check_Box_Column_No+"]/input");
							}
							if(Allocated_In_Excel) {
								String Mode=Grade_Allocation.getRow(k).getCell(3).getStringCellValue();
								int Amount=(int)Grade_Allocation.getRow(k).getCell(4).getNumericCellValue();
								int Max_Limit=(int)Grade_Allocation.getRow(k).getCell(5).getNumericCellValue();
								int Tax_free_Amount_Per_FY=(int)Grade_Allocation.getRow(k).getCell(6).getNumericCellValue();

								ds.xDropDownSelect("//table[@id='Table6']/tbody/tr["+(a+1)+"]/td["+Mode_ColumnNo+"]/select",Mode);
								ds.xSendkeys("//table[@id='Table6']/tbody/tr["+(a+1)+"]/td["+Amount_ColumnNo+"]/input",Amount);
								ds.xSendkeys("//table[@id='Table6']/tbody/tr["+(a+1)+"]/td["+Max_Limit_ColumnNo+"]/input",Max_Limit);
								ds.xSendkeys("//table[@id='Table6']/tbody/tr["+(a+1)+"]/td["+Tax_free_Amount_Per_FY_ColumnNo+"]/input",Tax_free_Amount_Per_FY);
								break;
							}
						}
					}
				}
			}

			//Saving the Created Reimbursement
			ds.idClick("ctl00_ContentPlaceHolder2_btnAdd");

			String saveMessage=ds.XpGetText("//h2[@id='swal2-title']");
			if(saveMessage.contains("Successfully")) {
				ds.xClick("//button[normalize-space()='OK']");
			}
		}


	}

	//@Test(priority = 6)
	//@Test(priority = 6,dependsOnMethods = "Admin_New_Reimbursements_Creation")
	public static void Storing_All_Reimbursements_List() throws Exception {
		Reimbursement_Excel_FIle_Handler rex= new Reimbursement_Excel_FIle_Handler();
		rex.Reimbursement_ApplicationFileOpen();
		rex.Reimbursement_AdminFileOpen();
		Sheet Reimbursement_Creation = rex.Reimbursement_AdminGetSheet("Reimbursement_Creation");
		Sheet Reimbursement_Application = rex.Reimbursement_ApplicationGetSheet("Reimbursement_Application");
		Sheet Application_User_Details = rex.Reimbursement_ApplicationGetSheet("Application_User_Details");
		Sheet Admin_Side_Details = rex.Reimbursement_AdminGetSheet("Admin_Side_Details");

		List<String> New_Reimbursements = new ArrayList<>();
		// New Reimbursements getting
		int total_New_Reims=(int)Reimbursement_Creation.getRow(0).getCell(1).getNumericCellValue();
		for(int a =1;a<=total_New_Reims;a++) {
			String ReimbursementName =Reimbursement_Creation.getRow(1).getCell(a).getStringCellValue();
			New_Reimbursements.add(ReimbursementName);
		}
		String[] totalReimbursements = New_Reimbursements.toArray(new String[0]);

		rex.Options_Adding_In_Sheet_Row(Reimbursement_Application, totalReimbursements, 1, 1, 0);
		rex.Options_Adding_In_Sheet_Row(Application_User_Details, totalReimbursements, 8, 12, 0);
		rex.Options_Adding_In_Sheet_Row(Admin_Side_Details, totalReimbursements, 17, 21, 1);


		rex.Reimbursement_ApplicationFileWrite();
		rex.Reimbursement_AdminFileWrite();
	}

	//@Test(priority = 7)
	public static void Reimbursement_Schemes_Master_Creation() throws Exception {
		DriverSetup ds= new DriverSetup();
		Reimbursement_Excel_FIle_Handler rex= new Reimbursement_Excel_FIle_Handler();
		rex.Reimbursement_AdminFileOpen();
		Sheet Reimbursement_Scheme_Creation=rex.Reimbursement_AdminGetSheet("Reimbursement_Scheme_Creation");

		ds.ImpWait(10);

		// Getting Scheme Names from Excel File
		int Total_Reim_Schemes=(int)Reimbursement_Scheme_Creation.getRow(0).getCell(1).getNumericCellValue();
		for(int j=1;j<=Total_Reim_Schemes;j++) {
			String Scheme_Name=Reimbursement_Scheme_Creation.getRow(1).getCell(j).getStringCellValue();
			Schemes_List_From_Excel.add(Scheme_Name);
		}

		ds.xClick("//span[normalize-space()='Control Panel']");
		ds.xClick("//span[normalize-space()='Scheme']");
		ds.xClick("//span[normalize-space()='Scheme Master']");

		try {
			ds.idClick("ctl00_ContentPlaceHolder2_Btn_ShowAll");
			Thread.sleep(5000);
		} catch (Exception e) {		}

		int total_Scemes=ds.xTotalRecords("//table[@id='tblrp']/tbody/tr")-1;

		// Storing the Reimbursement details from the Reimbursement master table list
		for(int i=1;i<=total_Scemes;i++) {
			String SchemeType=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+(i+1)+"]/td[3]");
			if(SchemeType.equalsIgnoreCase("Reimbursement")) {
				String SchemeName=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+(i+1)+"]/td[2]");
				Existing_Schemes.add(SchemeName);
			}
		}

		Collections.sort(Existing_Schemes);
		Collections.sort(Schemes_List_From_Excel);

		Creating_New_Reimbursement_Scheme_List = Schemes_List_From_Excel.stream().filter(Data -> !Existing_Schemes.contains(Data))
				.collect(Collectors.toList());

		System.out.println("Existing Reimbursement In Scheme Master : "+ Existing_Schemes);
		System.out.println("Reimbursement List from Excel File   : "+ Schemes_List_From_Excel);
		System.out.println("Creating New Reimbursement From Master:"+Creating_New_Reimbursement_Scheme_List);

		// Reimbursements Creating from the Scheme master
		int Reimbursement_Scheme_ListCount= Creating_New_Reimbursement_Scheme_List.size();

		for(int i=1; i<=Reimbursement_Scheme_ListCount; i++) {
			ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");
			ds.idSendkeys("ctl00_ContentPlaceHolder2_Txt_Scheme_Name", Creating_New_Reimbursement_Scheme_List.get(i-1));
			ds.idDropDownSelect("ctl00_ContentPlaceHolder2_Ddl_Scheme_Type", "Reimbursement");
			ds.idClick("ctl00_ContentPlaceHolder2_btnAdd");

			String mes= ds.idGetText("swal2-title");
			if(mes.equalsIgnoreCase("Records Saved Successfully.")) {
				ds.xClick("//button[normalize-space()='OK']");
			}
		}
	}

	//@Test(priority = 8)
	public static void Reimbursement_Scheme_Creation() throws Exception {
		DriverSetup ds= new DriverSetup();
		Reimbursement_Excel_FIle_Handler rex= new Reimbursement_Excel_FIle_Handler();
		rex.Reimbursement_AdminFileOpen();
		Sheet Schem_Roll_Back=rex.Reimbursement_AdminGetSheet("Schem_Roll_Back");
		Sheet Reimbursement_Scheme_Creation=rex.Reimbursement_AdminGetSheet("Reimbursement_Scheme_Creation");



		ds.ImpWait(10);

		// Creating the Reimbursement Details Scheme

		ds.xClick("//span[normalize-space()='Control Panel']");
		ds.xClick("//span[normalize-space()='Scheme']");
		ds.xClick("//span[normalize-space()='Scheme Detail']");

		ds.idDropDownSelect("ctl00_ContentPlaceHolder2_DdlSchemeDetails", "Reimbursement");
		ds.idClick("ctl00_ContentPlaceHolder2_btnsearch_Loan");
		Thread.sleep(1000);

		int Total_Reimbursement_Details_List = ds.xTotalRecords("//table[@id='tblrp']/tbody/tr")-1;


		for(int i=1;i<=Total_Reimbursement_Details_List;i++) {
			Existing_Schemes.add(ds.XpGetText("//table[@id='tblrp']/tbody/tr["+(i+1)+"]/td[2]"));
		}

		Collections.sort(Existing_Schemes);
		Collections.sort(Schemes_List_From_Excel);

		//		List<String> RollBackReimbursements = Schemes_List_From_Excel.stream().filter(Data -> Existing_Schemes.contains(Data))
		//				.collect(Collectors.toList());
		//
		//		List<String> CreateNewSchemes = Schemes_List_From_Excel.stream().filter(Data -> !Existing_Schemes.contains(Data))
		//				.collect(Collectors.toList());


		ArrayList<String> OlderSchemes = new ArrayList<>();

		int total_Records_In_Scheme_Page=ds.xTotalRecords("//table[@id='tblrp']/tbody/tr")-1;

		for(int c=1;c<=total_Records_In_Scheme_Page;c++) {
			String SchemeName=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+(c+1)+"]/td[2]/a");
			OlderSchemes.add(SchemeName);
		}

		if(Schemes_List_From_Excel.size()>0) {
			int totalApprovalLevels=1;
			for(int b=1;b<=Schemes_List_From_Excel.size();b++) {
				String SchemeFromExcel=Schemes_List_From_Excel.get(b-1);

				for(int c=1;c<=total_Records_In_Scheme_Page;c++) {
					String SchemeName=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+(c+1)+"]/td[2]/a");
					if(SchemeName.equalsIgnoreCase(SchemeFromExcel) && OlderSchemes.contains(SchemeFromExcel)) {
						ds.xClick("//table[@id='tblrp']/tbody/tr["+(c+1)+"]/td[2]/a");
						System.out.println("Creating Scheme :"+SchemeName);

						Schem_Roll_Back.getRow(0).createCell(b).setCellValue(SchemeName);

						boolean reportingManagerChecked= ds.idSelected("ctl00_ContentPlaceHolder2_Chk_RM");
						boolean ReToReManagerChecked= ds.idSelected("ctl00_ContentPlaceHolder2_Chk_Is_RMToRM");
						boolean BranchManagerChecked= ds.idSelected("ctl00_ContentPlaceHolder2_Chk_BM_1");
						boolean BranchManager2Checked= ds.idSelected("ctl00_ContentPlaceHolder2_Chk_BM_2");

						// 1st Level Approver
						if(reportingManagerChecked) {
							Schem_Roll_Back.getRow(2).createCell(b).setCellValue("Reporting Manager");
							totalApprovalLevels=1;
						}else {
							String userName=ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_Ddl_RM_1");
							if(!userName.equalsIgnoreCase("--Select Employee--")) {
								Schem_Roll_Back.getRow(2).createCell(b).setCellValue(userName);
								totalApprovalLevels=1;
							}
						}

						// 2nd Level Approver
						if(ReToReManagerChecked) {
							Schem_Roll_Back.getRow(3).createCell(b).setCellValue("Reporting To Reporting Manager");
							totalApprovalLevels=2;
						}else if(BranchManagerChecked) {
							Schem_Roll_Back.getRow(3).createCell(b).setCellValue("Branch Manager");
							totalApprovalLevels=2;
						}else {
							String userName=(ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_Ddl_RM_2"));
							if(!userName.equalsIgnoreCase("--Select Employee--")) {
								Schem_Roll_Back.getRow(3).createCell(b).setCellValue(userName);
								totalApprovalLevels=2;
							}
						}


						//3rd Level Approver
						{
							String userName=(ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_Ddl_RM_3"));
							if(!userName.equalsIgnoreCase("--Select Employee--")) {
								Schem_Roll_Back.getRow(4).createCell(b).setCellValue(userName);
								totalApprovalLevels=3;
							}else if(BranchManager2Checked) {
								Schem_Roll_Back.getRow(4).createCell(b).setCellValue("Branch Manager");
								totalApprovalLevels=3;
							}
						}

						//4th Level Approver
						{
							String userName=(ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_Ddl_RM_4"));
							if(!userName.equalsIgnoreCase("--Select Employee--")) {
								Schem_Roll_Back.getRow(5).createCell(b).setCellValue(userName);
								totalApprovalLevels=4;
							}
						}

						//5th Level Approver
						{
							String userName=(ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_Ddl_RM_5"));
							if(!userName.equalsIgnoreCase("--Select Employee--")) {
								Schem_Roll_Back.getRow(6).createCell(b).setCellValue(userName);
								totalApprovalLevels=5;
							}
						}
						Schem_Roll_Back.getRow(1).createCell(b).setCellValue(totalApprovalLevels);
						Schem_Roll_Back.getRow(8).createCell(1).setCellValue(b);
						rex.Reimbursement_AdminFileWrite();

						// Updating the Scheme Level Approvers data
						int TotalApprovalLevels=(int)Reimbursement_Scheme_Creation.getRow(2).getCell(b).getNumericCellValue();
						reportingManagerChecked= ds.idSelected("ctl00_ContentPlaceHolder2_Chk_RM");
						ReToReManagerChecked= ds.idSelected("ctl00_ContentPlaceHolder2_Chk_Is_RMToRM");
						BranchManagerChecked= ds.idSelected("ctl00_ContentPlaceHolder2_Chk_BM_1");
						BranchManager2Checked= ds.idSelected("ctl00_ContentPlaceHolder2_Chk_BM_2");
						boolean reportingManagerEnabled= ds.idEnabled("ctl00_ContentPlaceHolder2_Chk_RM");

						if(reportingManagerEnabled) {
							reportingManagerChecked= ds.idSelected("ctl00_ContentPlaceHolder2_Chk_RM");
							if(reportingManagerChecked) {
								ds.idClick("ctl00_ContentPlaceHolder2_Chk_RM");
							}
						}else {
							ds.idDropDownSelectWithIndex("ctl00_ContentPlaceHolder2_Ddl_RM_1", 0);
						}

						reportingManagerChecked= ds.idSelected("ctl00_ContentPlaceHolder2_Chk_RM");
						Thread.sleep(3000);

						for(int n=1;n<=TotalApprovalLevels;n++) {
							String Approver=Reimbursement_Scheme_Creation.getRow(2+n).getCell(b).getStringCellValue();

							// 1st Level Approver Selection
							if(n==1 && Approver.equalsIgnoreCase("Reporting Manager")&&!reportingManagerChecked) {
								System.out.println(n+" Level Approver for Scheme :"+SchemeName+" Is :"+Approver);
								ds.idClick("ctl00_ContentPlaceHolder2_Chk_RM");
							}else if(n==1){
								System.out.println(n+" Level Approver for Scheme :"+SchemeName+" Is :"+Approver);
								ds.idDropDownSelect("ctl00_ContentPlaceHolder2_Ddl_RM_1", Approver);
							}



							// 2nd Level Approver Selection

							if(n==2 && Approver.equalsIgnoreCase("Branch Manager")) {
								Thread.sleep(1000);
								System.out.println(n+" Level Approver for Scheme :"+SchemeName+" Is :"+Approver);
								ds.idClick("ctl00_ContentPlaceHolder2_Chk_BM_1");
							}else if(n==2 && Approver.equalsIgnoreCase("Reporting To Reporting Manager")) {
								Thread.sleep(1000);
								System.out.println(n+" Level Approver for Scheme :"+SchemeName+" Is :"+Approver);
								ds.idClick("ctl00_ContentPlaceHolder2_Chk_Is_RMToRM");
							}else if(n==2){
								Thread.sleep(1000);
								System.out.println(n+" Level Approver for Scheme :"+SchemeName+" Is :"+Approver);
								ds.idDropDownSelect("ctl00_ContentPlaceHolder2_Ddl_RM_2", Approver);
							}

							// 3nd Level Approver Selection

							if(n==3) {
								Thread.sleep(1000);
								System.out.println(n+" Level Approver for Scheme :"+SchemeName+" Is :"+Approver);
								ds.idDropDownSelect("ctl00_ContentPlaceHolder2_Ddl_RM_3", Approver);
							}

							// 4th Level Approver Selection

							if(n==4) {
								Thread.sleep(1000);
								System.out.println(n+" Level Approver for Scheme :"+SchemeName+" Is :"+Approver);
								ds.idDropDownSelect("ctl00_ContentPlaceHolder2_Ddl_RM_4", Approver);
							}

							// 5th Level Approver Selection

							if(n==5) {
								Thread.sleep(1000);
								System.out.println(n+" Level Approver for Scheme :"+SchemeName+" Is :"+Approver);
								ds.idDropDownSelect("ctl00_ContentPlaceHolder2_Ddl_RM_5", Approver);
							}
						}

						Thread.sleep(2000);
						ds.idClick("ctl00_ContentPlaceHolder2_btnAdd");
						String mess=ds.idGetText("swal2-title");
						if(mess.contains("Successfully")) {
							ds.xClick("//button[normalize-space()='OK']");
						}
						ds.idDropDownSelect("ctl00_ContentPlaceHolder2_DdlSchemeDetails", "Reimbursement");
						ds.idClick("ctl00_ContentPlaceHolder2_btnsearch_Loan");
						Thread.sleep(1000);
						break;
					}
				}



				if (!OlderSchemes.contains(SchemeFromExcel)) {

					System.out.println("Creating Scheme :"+SchemeFromExcel);

					ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");
					ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlSchemetype", "Reimbursement");
					Thread.sleep(1000);
					ds.idDropDownSelect("ctl00_ContentPlaceHolder2_Ddl_Leave_Scheme", SchemeFromExcel);

					int TotalApprovalLevels=(int)Reimbursement_Scheme_Creation.getRow(2).getCell(b).getNumericCellValue();
					for(int n=1;n<=TotalApprovalLevels;n++) {
						String Approver=Reimbursement_Scheme_Creation.getRow(2+n).getCell(b).getStringCellValue();

						// 1st Level Approver Selection
						if(n==1 && Approver.equalsIgnoreCase("Reporting Manager")) {
							System.out.println(n+" Level Approver for Scheme :"+SchemeFromExcel+" Is :"+Approver);
							ds.idClick("ctl00_ContentPlaceHolder2_Chk_RM");
						}else if(n==1){
							System.out.println(n+" Level Approver for Scheme :"+SchemeFromExcel+" Is :"+Approver);
							ds.idDropDownSelect("ctl00_ContentPlaceHolder2_Ddl_RM_1", Approver);
						}



						// 2nd Level Approver Selection

						if(n==2 && Approver.equalsIgnoreCase("Branch Manager")) {
							Thread.sleep(1000);
							System.out.println(n+" Level Approver for Scheme :"+SchemeFromExcel+" Is :"+Approver);
							ds.idClick("ctl00_ContentPlaceHolder2_Chk_BM_1");
						}else if(n==2 && Approver.equalsIgnoreCase("Reporting To Reporting Manager")) {
							Thread.sleep(1000);
							System.out.println(n+" Level Approver for Scheme :"+SchemeFromExcel+" Is :"+Approver);
							ds.idClick("ctl00_ContentPlaceHolder2_Chk_Is_RMToRM");
						}else if(n==2){
							Thread.sleep(1000);
							System.out.println(n+" Level Approver for Scheme :"+SchemeFromExcel+" Is :"+Approver);
							ds.idDropDownSelect("ctl00_ContentPlaceHolder2_Ddl_RM_2", Approver);
						}

						// 3nd Level Approver Selection

						if(n==3) {
							Thread.sleep(1000);
							System.out.println(n+" Level Approver for Scheme :"+SchemeFromExcel+" Is :"+Approver);
							ds.idDropDownSelect("ctl00_ContentPlaceHolder2_Ddl_RM_3", Approver);
						}

						// 4th Level Approver Selection

						if(n==4) {
							Thread.sleep(1000);
							System.out.println(n+" Level Approver for Scheme :"+SchemeFromExcel+" Is :"+Approver);
							ds.idDropDownSelect("ctl00_ContentPlaceHolder2_Ddl_RM_4", Approver);
						}

						// 5th Level Approver Selection

						if(n==5) {
							Thread.sleep(1000);
							System.out.println(n+" Level Approver for Scheme :"+SchemeFromExcel+" Is :"+Approver);
							ds.idDropDownSelect("ctl00_ContentPlaceHolder2_Ddl_RM_5", Approver);
						}
					}

					Thread.sleep(2000);
					ds.idClick("ctl00_ContentPlaceHolder2_btnAdd");
					String mess=ds.idGetText("swal2-title");
					if(mess.contains("Successfully")) {
						ds.xClick("//button[normalize-space()='OK']");
					}
					ds.idDropDownSelect("ctl00_ContentPlaceHolder2_DdlSchemeDetails", "Reimbursement");
					ds.idClick("ctl00_ContentPlaceHolder2_btnsearch_Loan");
					Thread.sleep(1000);
				}
			}
		}

	}

	//@Test(priority = 9)
	public static void Reimbursement_Applicant_User_Details() throws Exception {
		DriverSetup ds= new DriverSetup();
		Reimbursement_Excel_FIle_Handler rex= new Reimbursement_Excel_FIle_Handler();
		rex.Reimbursement_ApplicationFileOpen();
		Sheet Application_User_Details=rex.Reimbursement_ApplicationGetSheet("Application_User_Details");

		ds.ImpWait(3);

		ds.idClick("ctl00_LinkButton1");
		ds.xClick("//span[normalize-space()='Employee']");
		ds.xClick("//span[normalize-space()='Employee Master']");

		String empID=Application_User_Details.getRow(1).getCell(1).getStringCellValue().split("@")[0];

		ds.idSendkeys("ctl00_ContentPlaceHolder2_txtEmpCodeName", empID);
		ds.idClick("ctl00_ContentPlaceHolder2_btsearch1");

		try {
			ds.idClick("ctl00_ContentPlaceHolder2_btnShowAll");
		} catch (Exception e) {		}

		boolean userFound=false;

		for(int i=1;i<=ds.xTotalRecords("//table[@id='tblrp']/tbody/tr")-1;i++) {

			String tableEmpId=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+(i+1)+"]/td[3]");
			if(tableEmpId.equalsIgnoreCase(empID)) {
				ds.xClick("//table[@id='tblrp']/tbody/tr["+(i+1)+"]/td[3]/a");
				userFound=true;
				break;
			}
		}
		if(userFound) {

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
			String DateOfJoining= ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_wucdatejoining","Value");
			String Band= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlBand");
			String Shift= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlshift");
			String Department= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlJdept");
			String Designation= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlJDesig");
			String EmpType= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlJtype");
			String Category= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlCategory");
			String ReportingManager= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlEmp");
			String CTC= ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtCTC","Value");
			String GrossSalary= ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtgross","Value");
			String BasicSalary= ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtBsalary","Value");
			String SubBranch= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlsubBranch");
			String DateOfBirth= ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtdob","Value");
			String Gender = ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlPer_Gender");
			ds.idClick("ctl00_ContentPlaceHolder2_btnContact");
			String MobileNumber = ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtMobNo", "value");
			String Email=ds.idGetText("ctl00_ContentPlaceHolder2_txtWemail");


			int row=4;
			Application_User_Details.createRow(row);
			Application_User_Details.getRow(row).createCell(0).setCellValue(UserName);
			Application_User_Details.getRow(row).createCell(1).setCellValue(BranchName);
			Application_User_Details.getRow(row).createCell(2).setCellValue(Grade);
			Application_User_Details.getRow(row).createCell(3).setCellValue(Band);
			Application_User_Details.getRow(row).createCell(4).setCellValue(DateOfJoining);
			Application_User_Details.getRow(row).createCell(5).setCellValue(Shift);
			Application_User_Details.getRow(row).createCell(6).setCellValue(Designation);
			Application_User_Details.getRow(row).createCell(7).setCellValue(CTC);
			Application_User_Details.getRow(row).createCell(8).setCellValue(BasicSalary);
			Application_User_Details.getRow(row).createCell(9).setCellValue(GrossSalary);
			Application_User_Details.getRow(row).createCell(10).setCellValue(Department);
			Application_User_Details.getRow(row).createCell(11).setCellValue(EmpType);
			Application_User_Details.getRow(row).createCell(12).setCellValue(Category);
			Application_User_Details.getRow(row).createCell(13).setCellValue(SubBranch);
			Application_User_Details.getRow(row).createCell(14).setCellValue(Gender);
			Application_User_Details.getRow(row).createCell(15).setCellValue(ReportingManager);
			Application_User_Details.getRow(row).createCell(16).setCellValue(DateOfBirth);
			Application_User_Details.getRow(row).createCell(17).setCellValue(MobileNumber);
			Application_User_Details.getRow(row).createCell(18).setCellValue(Email);


			// Getting Dependents Details
			ds.idClick("ctl00_ContentPlaceHolder2_btnDependents");
			Application_User_Details.getRow(14).createCell(4).setCellValue(false);
			try {
				int totalDependents=ds.xTotalRecords("//a[@id='ctl00_ContentPlaceHolder2_rpchildren_ctl00_lbtchildname']/ancestor::tbody[1]/descendant::tr")-1;
				for(int k=1;k<=totalDependents;k++) {
					String Name=ds.XpGetText("//a[@id='ctl00_ContentPlaceHolder2_rpchildren_ctl00_lbtchildname']/ancestor::tbody[1]/descendant::tr["+(k+1)+"]/td[2]");
					String Relationship=ds.XpGetText("//a[@id='ctl00_ContentPlaceHolder2_rpchildren_ctl00_lbtchildname']/ancestor::tbody[1]/descendant::tr["+(k+1)+"]/td[3]");
					double Age=Double.valueOf(ds.XpGetText("//a[@id='ctl00_ContentPlaceHolder2_rpchildren_ctl00_lbtchildname']/ancestor::tbody[1]/descendant::tr["+(k+1)+"]/td[5]"));

					Application_User_Details.getRow(14).createCell(4).setCellValue(true);
					Application_User_Details.getRow(14).createCell(3).setCellValue(k);
					Application_User_Details.getRow(15+k).createCell(2).setCellValue(Name);
					Application_User_Details.getRow(15+k).createCell(3).setCellValue(Relationship);
					Application_User_Details.getRow(15+k).createCell(4).setCellValue(Age);
				}

			} catch (Exception e) {			}

		}
		rex.Reimbursement_ApplicationFileWrite();

	}

	//@Test(priority = 10,dependsOnMethods = "Reimbursement_Applicant_User_Details")
	//@Test(priority = 10)
	public static void Reimbursements_Allocation_To_User() throws Exception {
		DriverSetup ds= new DriverSetup();
		Reimbursement_Excel_FIle_Handler rex= new Reimbursement_Excel_FIle_Handler();
		rex.Reimbursement_ApplicationFileOpen();
		Sheet Application_User_Details=rex.Reimbursement_ApplicationGetSheet("Application_User_Details");

		ds.xClick("//span[normalize-space()='Employee']");
		ds.xClick("//span[normalize-space()='Employee Master']");

		String empID=Application_User_Details.getRow(1).getCell(1).getStringCellValue().split("@")[0];

		ds.idSendkeys("ctl00_ContentPlaceHolder2_txtEmpCodeName", empID);
		ds.idClick("ctl00_ContentPlaceHolder2_btsearch1");

		try {
			ds.idClick("ctl00_ContentPlaceHolder2_btnShowAll");
		} catch (Exception e) {		}

		boolean userFound=false;

		for(int i=1;i<=ds.xTotalRecords("//table[@id='tblrp']/tbody/tr")-1;i++) {

			String tableEmpId=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+(i+1)+"]/td[3]");
			if(tableEmpId.equalsIgnoreCase(empID)) {
				ds.xClick("//table[@id='tblrp']/tbody/tr["+(i+1)+"]/td[3]/a");
				userFound=true;
				break;
			}
		}


		List<String> ReimbursementsWantToAllocate = new ArrayList<>();
		//	HashMap< Integer,Integer> Reimvalues = new HashMap<>();

		int totalReimAllocate=(int)Application_User_Details.getRow(6).getCell(1).getNumericCellValue();
		for(int i=1;i<=totalReimAllocate;i++) {
			String ReimName=Application_User_Details.getRow(7+i).getCell(0).getStringCellValue();
			//		int ReimAmount=(int)Application_User_Details.getRow(7+i).getCell(0).getNumericCellValue();
			//		int ReimPercentage=(int)Application_User_Details.getRow(7+i).getCell(0).getNumericCellValue();

			if(!ReimbursementsWantToAllocate.contains(ReimName)) {
				ReimbursementsWantToAllocate.add(ReimName);
			}
		}

		if(userFound) {
			ds.idClick("ctl00_ContentPlaceHolder2_btnAllowance");

			// Deleting the Allocated same Reimbursements
			int totalAllocance_Allocated = ds.xTotalRecords("//table[@id='tblAllowance']/tbody/tr")-1;
			boolean delete=false;
			for(int j=1;j<=totalAllocance_Allocated;j++) {
				String AllowanceName=ds.XpGetText("//table[@id='tblAllowance']/tbody/tr["+j+"]/td[2]/a");
				if(ReimbursementsWantToAllocate.contains(AllowanceName)) {
					ds.xClick("//table[@id='tblAllowance']/tbody/tr["+j+"]/td[1]/input");
					delete=true;
				}
			}
			if(delete) {
				ds.idClick("ctl00_ContentPlaceHolder2_btn_allow_delete");
				String message=ds.idGetText("swal2-title");
				if(message.contains("deleted successfully")) {
					ds.xClick("//button[normalize-space()='OK']");
				}
			}

			// Allocating the Reimbursements to user

			int totalAllowances=ds.xTotalRecords("//table[@id='tblrp']/tbody/tr")-1;
			for(int k=1;k<=totalAllowances;k++) {
				String AllowanceName=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+k+"]/td[2]");
				if(ReimbursementsWantToAllocate.contains(AllowanceName)) {
					ds.xClick("//table[@id='tblrp']/tbody/tr["+k+"]/td[1]/input");
					String Mode=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+k+"]/td[3]/span");
					String amount=null;
					String perc=null;
					for(int j=1;j<=ReimbursementsWantToAllocate.size();j++) {
						String alName=Application_User_Details.getRow(7+j).getCell(0).getStringCellValue();
						System.out.println("Allowance name "+alName);
						if(alName.equalsIgnoreCase(AllowanceName)) {
							amount=String.valueOf(Application_User_Details.getRow(7+j).getCell(1).getNumericCellValue());
							perc=String.valueOf(Application_User_Details.getRow(7+j).getCell(2).getNumericCellValue());
							break;
						}
					}
					if(Mode.equalsIgnoreCase("AMT")) {
						ds.xSendkeys("//table[@id='tblrp']/tbody/tr["+k+"]/td[5]/input", amount);
					}else {
						ds.xSendkeys("//table[@id='tblrp']/tbody/tr["+k+"]/td[4]/input", perc);
					}
				}
			}
			ds.idClick("ctl00_ContentPlaceHolder2_btn_allow_Save");
			String message=ds.idGetText("swal2-title");
			if(message.contains("inserted successfully")) {
				ds.xClick("//button[normalize-space()='OK']");
			}
		}

		ds.idClick("ctl00_ContentPlaceHolder2_btn_add");
		String message=ds.idGetText("swal2-title");
		if(message.contains("Updated successfully")) {
			ds.xClick("//button[normalize-space()='OK']");
			ds.idClick("ctl00_LinkButton1");
		}
	}

	//@Test(priority = 11)
	public static void Reimbursement_Schemes_Assign_To_User() throws Exception {
		DriverSetup ds= new DriverSetup();
		Reimbursement_Excel_FIle_Handler rex= new Reimbursement_Excel_FIle_Handler();
		rex.Reimbursement_ApplicationFileOpen();
		rex.Reimbursement_AdminFileOpen();
		Sheet Application_User_Details=rex.Reimbursement_ApplicationGetSheet("Application_User_Details");

		Sheet Reimbursement_Scheme_Creation=rex.Reimbursement_AdminGetSheet("Reimbursement_Scheme_Creation");
		ds.ImpWait(5);

		ds.xClick("//span[normalize-space()='Employee']");
		ds.xClick("//span[normalize-space()='Privileges/Scheme Assign']");
		ds.xClick("//span[normalize-space()='Employee Schemes']");

		String EmpID=Application_User_Details.getRow(1).getCell(1).getStringCellValue().split("@")[0];
		///////////////// Collecting Already Existing Reimbursement Schemes For Roll Back Later /////////
		{
			ds.idWaitClickable(5,"ctl00_ContentPlaceHolder2_btn_head_add");
			ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddltype_search", "Reimbursement");
			ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlEmpMain", EmpID);
			ds.idClick("ctl00_ContentPlaceHolder2_btn_go");

			Thread.sleep(1500);
			try {
				ds.idClick("ctl00_ContentPlaceHolder2_btn_ShowAll");
				Thread.sleep(500);
			} catch (Exception e) {			}
			int totalRecords=ds.xTotalRecords("//table[@id='tblrp']/tbody/tr")-2;
			for(int i=1;i<=totalRecords;i++) {
				Thread.sleep(200);
				String empID=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+(i+1)+"]/td[2]");
				if(empID.equalsIgnoreCase(EmpID)) {
					Thread.sleep(200);
					String SchemeName=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+(i+1)+"]/td[4]");
					String EffDate=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+(i+1)+"]/td[5]");
					Existing_Allocated_Employee_Reimbursement_Schemes_WithDates.put(SchemeName,EffDate);
				}
			}
			Application_User_Details.getRow(17).createCell(1).setCellValue(Existing_Allocated_Employee_Reimbursement_Schemes_WithDates.toString().replace("{", "").replace("}", ""));

			System.out.println("Old Existing Reimbursements ;"+Existing_Allocated_Employee_Reimbursement_Schemes_WithDates);

			boolean delete=false;
			boolean pic=false;

			for(int i=1;i<=totalRecords;i++) {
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


			//			try {
			//				ds.idClick("ctl00_ContentPlaceHolder2_btn_delete");
			//				ds.acceptAlert();
			//				ds.xClick("//button[normalize-space()='OK']");
			//			} catch (Exception e) {		}

		}
		///////////// Allocating new Schemes with New Effective date //////////////////////
		Date EffecDateForSchemes= Application_User_Details.getRow(15).getCell(1).getDateCellValue();
		String EffectiveDateForSchemes=ds.DateToString(EffecDateForSchemes);
		Schemes_List_From_Excel.clear();
		int Total_Schemes=(int)Reimbursement_Scheme_Creation.getRow(0).getCell(1).getNumericCellValue();
		for(int j=1;j<=Total_Schemes;j++) {
			String Scheme_Name=Reimbursement_Scheme_Creation.getRow(1).getCell(j).getStringCellValue();
			Schemes_List_From_Excel.add(Scheme_Name);
		}

		for(int i=0; i<Schemes_List_From_Excel.size();i++) {
			ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");

			ds.idClear("ctl00_ContentPlaceHolder2_WucFromDate");
			Thread.sleep(1000);
			ds.idSendStringDate("ctl00_ContentPlaceHolder2_WucFromDate", EffectiveDateForSchemes);

			ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlType", "Reimbursement");
			Thread.sleep(800);
			ds.idWaitClickable(5, "ctl00_ContentPlaceHolder2_ddlScheme");
			ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlScheme", Schemes_List_From_Excel.get(i));
			ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlEmp",EmpID);
			ds.idClick("ctl00_ContentPlaceHolder2_btnAdd_Search");

			int totalEmp=ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder2_gvFormList']/tbody/tr");
			for(int k=1;k<=totalEmp;k++) {
				String empid=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_gvFormList']/tbody/tr["+k+"]/td[2]/span");
				if(empid.equalsIgnoreCase(EmpID)) {
					ds.xClick ("//table[@id='ctl00_ContentPlaceHolder2_gvFormList']/tbody/tr["+k+"]/td[1]/input");
					break;
				}
			}
			// Testing the Employee filters
			if(totalEmp>1 &&i==0) {
				ds.makeRed("xpath", "//table[@id='ctl00_ContentPlaceHolder2_gvFormList']/tbody/tr/td[2]");
				ds.makeRed("id", "ctl00_ContentPlaceHolder2_ddlEmp");
				ds.TakeScreenshotOnImage("In Employee Scheme Allocation page Employee Filter is not working, showing all Employees list in table ");
			}
			ds.idClick("ctl00_ContentPlaceHolder2_btnAdd");

			if(ds.XpGetText("//h2[@id='swal2-title']").equalsIgnoreCase("Records Saved Successfully.")) {
				ds.xClick("//button[normalize-space()='OK']");
				ds.idWaitClickable(5,"ctl00_ContentPlaceHolder2_btn_head_add");
			}
		}

		ds.idWaitClickable(5,"ctl00_ContentPlaceHolder2_btn_head_add");
		ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddltype_search", "Reimbursement");
		ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlEmpMain", EmpID);
		ds.idClick("ctl00_ContentPlaceHolder2_btn_go");

		List<String> SchemesList= new ArrayList<>();
		Thread.sleep(2000);
		int totalRecords=ds.xTotalRecords("//table[@id='tblrp']/tbody/tr")-2;
		boolean filterPic=false;
		for(int i=1;i<=totalRecords;i++) {

			String empID=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+(i+1)+"]/td[2]").trim();
			if(empID.equalsIgnoreCase(EmpID)) {
				String SchemeName=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+(i+1)+"]/td[4]");
				String EffDate=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+(i+1)+"]/td[5]");
				if(EffDate.equalsIgnoreCase(EffectiveDateForSchemes)) {
					SchemesList.add(SchemeName);
					if(SchemesList.equals(Schemes_List_From_Excel)) {
						System.out.println("Allocated Schemes to user :"+SchemesList);
						Application_User_Details.getRow(16).createCell(1).setCellValue(Schemes_List_From_Excel.toString().replace("[", "").replace("]", ""));
						Assert.assertTrue(true);
						break;
					}
				}
			}else {
				ds.makeRed("xpath", ("//table[@id='tblrp']/tbody/tr["+(i+1)+"]/td[2]"));
				filterPic=true;
			}
		}
		rex.Reimbursement_ApplicationFileWrite();
		if(filterPic) {
			ds.TakeScreenshotOnImage("Employee Scheme Search Filter is not Working ");
		}

	}

	//@Test(priority = 12)
	public static void Getting_Admin_Settings_statuses() throws Exception {
		DriverSetup ds= new DriverSetup();
		Reimbursement_Excel_FIle_Handler rex= new Reimbursement_Excel_FIle_Handler();
		rex.Reimbursement_AdminFileOpen();
		Sheet Admin_Side_Details=rex.Reimbursement_AdminGetSheet("Admin_Side_Details");



		ds.xClick("//span[normalize-space()='Control Panel']");
		ds.xClick("//span[normalize-space()='Admin Settings']");
		ds.xClick("//span[normalize-space()='Admin Setting']");
		ds.xClick("//h3[normalize-space()='Reimbursement Settings']");

		//	int Setting_Name_Cell=1;
		int Setting_Available_Cell = 2;
		int Setting_Status_Cell=3;
		int User_Input_Cell=4;

		/////////////////////////// Getting the admin settings For Reimbursement //////////////////////////


		// Collecting the default setting of "Reimbursement application after date of join days"
		try {
			int Reimbursement_Application_After_Date_of_JoinDays = Integer.parseInt(ds.XpGetAttriVal(
					"//li[@data-setting-name='Reimbusement application after date of join days']//div[@id='np']//input","value"));
			Admin_Side_Details.getRow(6).createCell(Setting_Status_Cell).setCellValue(Reimbursement_Application_After_Date_of_JoinDays);
			Admin_Side_Details.getRow(6).createCell(Setting_Available_Cell).setCellValue("Yes");
		} catch (Exception e) {
			Admin_Side_Details.getRow(6).createCell(Setting_Available_Cell).setCellValue("No");
		}



		// Collecting the default setting of "Reimbursement_Not_Effect_in_Salary_Default"
		try {
			int Reimbursement_Not_Effect_in_Salary_Default = Integer.parseInt(ds.XpGetAttriVal("//li[@data-setting-name='Reimbershment Not Effect in Salary Default']//div[@class='panel-right']/input","value"));
			Admin_Side_Details.getRow(7).createCell(Setting_Status_Cell).setCellValue(Reimbursement_Not_Effect_in_Salary_Default);
			Admin_Side_Details.getRow(7).createCell(Setting_Available_Cell).setCellValue("Yes");
		} catch (Exception e) {
			Admin_Side_Details.getRow(7).createCell(Setting_Available_Cell).setCellValue("No");
		}



		// Collecting the default setting of "Hide_Age_Column"
		try {
			int Hide_Age_Column = Integer.parseInt(ds.XpGetAttriVal("//li[@data-setting-name='Hide Age Column']//div[@class='panel-right']/input","value"));
			Admin_Side_Details.getRow(8).createCell(Setting_Status_Cell).setCellValue(Hide_Age_Column);
			Admin_Side_Details.getRow(8).createCell(Setting_Available_Cell).setCellValue("Yes");
		} catch (Exception e) {
			Admin_Side_Details.getRow(8).createCell(Setting_Available_Cell).setCellValue("No");
		}



		// Collecting the default setting of "Disable_Tax_Free_Checkbox"
		try {
			int Disable_Tax_Free_Checkbox = Integer.parseInt(ds.XpGetAttriVal("//li[@data-setting-name='Disable Tax Free Checkbox']//div[@class='panel-right']/input","value"));
			Admin_Side_Details.getRow(9).createCell(Setting_Status_Cell).setCellValue(Disable_Tax_Free_Checkbox);
			Admin_Side_Details.getRow(9).createCell(Setting_Available_Cell).setCellValue("Yes");
		} catch (Exception e) {
			Admin_Side_Details.getRow(9).createCell(Setting_Available_Cell).setCellValue("No");
		}

		rex.Reimbursement_AdminFileWrite();

		/////////////////////////// Getting the admin settings From Excel File //////////////////////////


		// Getting the default admin settings details
		int beforeReimbursement_Application_After_Date_of_JoinDays = (int) Admin_Side_Details.getRow(6).getCell(Setting_Status_Cell).getNumericCellValue();
		int beforeReimbursement_Not_Effect_in_Salary_Default = (int) Admin_Side_Details.getRow(7).getCell(Setting_Status_Cell).getNumericCellValue();
		int beforeHide_Age_Column = (int) Admin_Side_Details.getRow(8).getCell(Setting_Status_Cell).getNumericCellValue();
		int beforeDisable_Tax_Free_Checkbox = (int) Admin_Side_Details.getRow(9).getCell(Setting_Status_Cell)
				.getNumericCellValue();

		// Getting the Admin settings user changes details
		int afterReimbursement_Application_After_Date_of_JoinDays = (int) Admin_Side_Details.getRow(6).getCell(User_Input_Cell).getNumericCellValue();
		int afterReimbursement_Not_Effect_in_Salary_Default = (int) Admin_Side_Details.getRow(7).getCell(User_Input_Cell).getNumericCellValue();
		int afterHide_Age_Column = (int) Admin_Side_Details.getRow(8).getCell(User_Input_Cell).getNumericCellValue();
		int afterDisable_Tax_Free_Checkbox = (int) Admin_Side_Details.getRow(9).getCell(User_Input_Cell)
				.getNumericCellValue();

		// Getting the Admin settings Availability
		String settingReimbursement_Application_After_Date_of_JoinDays = Admin_Side_Details.getRow(6).getCell(Setting_Available_Cell).getStringCellValue();
		String settingReimbursement_Not_Effect_in_Salary_Default = Admin_Side_Details.getRow(7).getCell(Setting_Available_Cell).getStringCellValue();
		String settingHide_Age_Column = Admin_Side_Details.getRow(8).getCell(Setting_Available_Cell).getStringCellValue();
		String settingDisable_Tax_Free_Checkbox = Admin_Side_Details.getRow(9).getCell(Setting_Available_Cell)
				.getStringCellValue();

		/////////////////////////// Changing the admin settings For Reimbursement //////////////////////////

		// Change the Reimbursement_Application_After_Date_of_JoinDays if Both values are not same and Settings should be Available
		if (settingReimbursement_Application_After_Date_of_JoinDays.equalsIgnoreCase("yes")) {
			if (!(afterReimbursement_Application_After_Date_of_JoinDays == beforeReimbursement_Application_After_Date_of_JoinDays)) {

				int currentValue = beforeReimbursement_Application_After_Date_of_JoinDays;

				if (currentValue > afterReimbursement_Application_After_Date_of_JoinDays) {
					// reduce the value
					int reducer = currentValue - afterReimbursement_Application_After_Date_of_JoinDays;
					for (int i = 1; i <= reducer; i++) {
						//Thread.sleep(100);
						ds.xClick(
								"//li[@data-setting-name='Reimbusement application after date of join days']//div[@class='dp-numberPicker-sub'][normalize-space()='-']");
					}
				}

				else
					if (currentValue < afterReimbursement_Application_After_Date_of_JoinDays) {
						// increase the value
						int increaser = afterReimbursement_Application_After_Date_of_JoinDays - currentValue;
						for (int i = 1; i <= increaser; i++) {
							//Thread.sleep(100);
							ds.xClick(
									"//li[@data-setting-name='Reimbusement application after date of join days']//div[@class='dp-numberPicker-add'][normalize-space()='+']");
						}
					}
			}
		}


		// Change the Reimbursement Not Effect in Salary Default if Both values are not same and Settings should be Available
		if (settingReimbursement_Not_Effect_in_Salary_Default.equalsIgnoreCase("yes")) {
			if (!(afterReimbursement_Not_Effect_in_Salary_Default == beforeReimbursement_Not_Effect_in_Salary_Default)) {
				ds.xClick(
						"//label[@for='chk_Reimbershment Not Effect in Salary Default']//span[@class='onoffswitch-switch']");
			}
		}


		// Change the Hide Age Column if Both values are not same and Settings should be Available
		if (settingHide_Age_Column.equalsIgnoreCase("yes")) {
			if (!(afterHide_Age_Column == beforeHide_Age_Column)) {
				ds.xClick(
						"//label[@for='chk_Hide Age Column']//span[@class='onoffswitch-switch']");
			}
		}


		// Change the Disable Tax Free Check box if Both values are not same and Settings should be Available
		if (settingDisable_Tax_Free_Checkbox.equalsIgnoreCase("yes")) {
			if (!(afterDisable_Tax_Free_Checkbox == beforeDisable_Tax_Free_Checkbox)) {
				ds.xClick(
						"//label[@for='chk_Disable Tax Free Checkbox']//span[@class='onoffswitch-switch']");
			}
		}


		////////////// Saving the Changes for Reimbursement admin settings /////////////
		ds.idClick("ctl00_ContentPlaceHolder2_tcGusetCaption_TabPanel3_btnAdd_General");
		boolean updated=ds.xDisplayed("//button[normalize-space()='OK']");
		Assert.assertTrue(updated); // //
		ds.xClick("//button[normalize-space()='OK']");

		rex.Reimbursement_AdminFileWrite();



	}


	//@Test(priority = 13)
	public static void Admin_Reimbursement_Opening() throws Exception {
		DriverSetup ds= new DriverSetup();
		Reimbursement_Excel_FIle_Handler rex= new Reimbursement_Excel_FIle_Handler();
		rex.Reimbursement_AdminFileOpen();
		rex.Reimbursement_ApplicationFileOpen();
		Sheet Admin_Side_Details=rex.Reimbursement_AdminGetSheet("Admin_Side_Details");
		Sheet Application_User_Details=rex.Reimbursement_ApplicationGetSheet("Application_User_Details");

		// Going in to the Reimbursement Opening Option
		String EmpID=Application_User_Details.getRow(1).getCell(1).getStringCellValue().split("@")[0].trim();
		ds.ImpWait(5);
		ds.xClick("//span[normalize-space()='Loan/Claim']");
		ds.xClick("//span[normalize-space()='Reimbursement']");
		ds.xClick("//span[normalize-space()='Reimbursement Opening']");

		boolean Reimbursement_Allocated=Admin_Side_Details.getRow(14).getCell(1).getBooleanCellValue();
		if(Reimbursement_Allocated) {
			int total_Reims_Allocated=(int)Admin_Side_Details.getRow(15).getCell(1).getNumericCellValue();

			for(int i=1;i<=total_Reims_Allocated;i++) {
				Date fromDate			=Admin_Side_Details.getRow(16+i).getCell(0).getDateCellValue();
				String ReimbursementName=Admin_Side_Details.getRow(16+i).getCell(1).getStringCellValue();
				int Amount				=(int)Admin_Side_Details.getRow(16+i).getCell(2).getNumericCellValue();

				ds.idSendDate("ctl00_ContentPlaceHolder2_txtEmpOpeningDt", fromDate);
				Thread.sleep(700);
				ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlEmp", EmpID);
				Thread.sleep(700);
				ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlType", ReimbursementName);
				Thread.sleep(700);

				int totalRows=ds.xTotalRecords("//table[@id='Table3']/tbody/tr")-1;
				for(int a =1;a<=totalRows;a++) {
					String empid=ds.XpGetText("//table[@id='Table3']/tbody/tr["+(a+1)+"]/td[1]");
					if(empid.equalsIgnoreCase(EmpID)) {
						ds.xSendkeys("//table[@id='Table3']/tbody/tr["+(a+1)+"]/td[2]/input", Amount);
						Thread.sleep(1500);
						ds.idClick("ctl00_ContentPlaceHolder2_btn_add");

						String message = ds.XpGetText("//h2[@id='swal2-title']");
						if(message.contains("Successfully")) {
							ds.xClick("//button[normalize-space()='OK']");
							break;
						}
					}
				}
			}
		}
		ds.idClick("ctl00_LinkButton1");
	}

	@Test(priority = 14,dependsOnMethods = "Admin_Login")
	public static void LTA_Leave_Allocation() throws Exception {
		DriverSetup ds= new DriverSetup();
		Reimbursement_Excel_FIle_Handler rex= new Reimbursement_Excel_FIle_Handler();
		rex.Reimbursement_AdminFileOpen();
		rex.Reimbursement_ApplicationFileOpen();
		Sheet Admin_Side_Details=rex.Reimbursement_AdminGetSheet("Admin_Side_Details");
		Sheet Application_User_Details=rex.Reimbursement_ApplicationGetSheet("Application_User_Details");

		boolean LeaveCreated=false;


		String LTA_Leave_Name=Admin_Side_Details.getRow(25).getCell(1).getStringCellValue();

		ds.xClick("//span[normalize-space()='Leave']");
		ds.xClick("//span[normalize-space()='Leave Master']");

		try {
			ds.idClick("ctl00_ContentPlaceHolder2_btnShowAll");
			Thread.sleep(2500);
		} catch (Exception e) {		}

		int totalLeaveMasters=ds.xTotalRecords("//table[@id='tblrp']/tbody/tr")-1;
		boolean LeaveFound=false;
		boolean LeaveCreation=false;


		for(int i=2;i<=totalLeaveMasters;i++) {
			String LeaveName=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+i+"]/td[2]");

			if(LeaveName.equalsIgnoreCase(LTA_Leave_Name)) {
				ds.xClick("//table[@id='tblrp']/tbody/tr["+i+"]/td[2]/a");
				LeaveFound=true;
				break;
			}
		}		

		if(!LeaveFound) {
			ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");
		}

		ds.idSendkeys("ctl00_ContentPlaceHolder2_txtLeaveName", LTA_Leave_Name);
		ds.idSendkeys("ctl00_ContentPlaceHolder2_txtLeaveCode", "LTAT");
		ds.idSendkeys("ctl00_ContentPlaceHolder2_txtLeaveApplicableAfter", 0);
		ds.idDropDownSelectWithIndex("ctl00_ContentPlaceHolder2_ddlLeaveType", 0);

		boolean selected=ds.idSeleced("ctl00_ContentPlaceHolder2_chkPaidUnPaid");
		if(!selected) {
			ds.idClick("ctl00_ContentPlaceHolder2_chkPaidUnPaid");
		}

		selected=ds.idSeleced("ctl00_ContentPlaceHolder2_chkApplyInFraction");
		if(!selected) {
			ds.idClick("ctl00_ContentPlaceHolder2_chkApplyInFraction");
		}

		selected=ds.idSeleced("ctl00_ContentPlaceHolder2_chkDisplayLeaveBalance");
		if(!selected) {
			ds.idClick("ctl00_ContentPlaceHolder2_chkDisplayLeaveBalance");
		}

		selected=ds.idSeleced("ctl00_ContentPlaceHolder2_chkLeaveNegative");
		if(!selected) {
			ds.idClick("ctl00_ContentPlaceHolder2_chkLeaveNegative");
		}

		selected=ds.idSeleced("ctl00_ContentPlaceHolder2_chkEffect_Of_LTA");
		if(!selected) {
			ds.idClick("ctl00_ContentPlaceHolder2_chkEffect_Of_LTA");
		}

		selected=ds.idSeleced("ctl00_ContentPlaceHolder2_chkIsactive");
		if(!selected) {
			ds.idClick("ctl00_ContentPlaceHolder2_chkIsactive");
		}

		ds.idClick("ctl00_ContentPlaceHolder2_btnFinish");
		String message = ds.XpGetText("//h2[@id='swal2-title']");
		if(message.contains("Successfully")) {
			ds.xClick("//button[normalize-space()='OK']");
			LeaveCreation=true;
			Thread.sleep(2000);
		}



		// Leave Details Creation
		boolean LeaveDetails=false;
		if(LeaveCreation) {

			ds.xClick("//span[normalize-space()='Leave']");
			ds.xClick("//span[normalize-space()='Leave Detail']");

			ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");


			ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlLeave", LTA_Leave_Name);
			Thread.sleep(750);
			ds.idDropDownSelectWithIndex("ctl00_ContentPlaceHolder2_ddlGrade", 0);
			ds.idSendkeys("ctl00_ContentPlaceHolder2_txtDays", 100);
			ds.idClick("ctl00_ContentPlaceHolder2_btnAdd");
			ds.acceptAlert();
			message = ds.XpGetText("//h2[@id='swal2-title']");
			if(message.contains("Successfully") || message.contains("Leave name is Already Assigned")) {
				ds.xClick("//button[normalize-space()='OK']");
				LeaveDetails=true;
			}
		}

		//Creating Leave Opening
		boolean LeaveOpening=false;
		if(LeaveDetails) {
			ds.xClick("//span[normalize-space()='Leave']");
			ds.xClick("//span[normalize-space()='Leave Opening']");

			String userGrade=Application_User_Details.getRow(4).getCell(2).getStringCellValue();
			String EmpName=Application_User_Details.getRow(4).getCell(0).getStringCellValue();
			ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");
			ds.xClick("//label[normalize-space()='Leave Wise']");

			//			ds.idClear("ctl00_ContentPlaceHolder2_txtLOpeningDt");
			//			try {
			//				ds.acceptAlert();
			//			} catch (Exception e) {			}


			ds.idSendkeysDate("ctl00_ContentPlaceHolder2_txtLOpeningDt", "01012025");
			ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlggrade1", userGrade);
			ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlleave", LTA_Leave_Name);

			int totalTableRows=ds.xTotalRecords("//table[@id='Table3']/tbody/tr");
			for(int b=1;b<=totalTableRows;b++) {
				String userName=ds.XpGetText("//table[@id='Table3']/tbody/tr["+(b+1)+"]/td[1]");
				if(userName.contains(EmpName)) {
					ds.xSendkeys(("//table[@id='Table3']/tbody/tr["+(b+1)+"]/td[2]/input"), 100);
					ds.idClick("ctl00_ContentPlaceHolder2_btaddEmpLeave");
					break;
				}
			}
			message = ds.XpGetText("//h2[@id='swal2-title']");
			if(message.contains("Successfully")) {
				ds.xClick("//button[normalize-space()='OK']");
				LeaveOpening=true;
			}
		}

		// Leave Application Creation
		if(LeaveOpening) {
			ds.xClick("//span[normalize-space()='Leave']");
			ds.xClick("//a[@href='javascript:;']//span[contains(text(),'Leave Approval')]");
			ds.xClick("//a[@href='/admin_associates/leave-admin-approve']");

			String EmpName=Application_User_Details.getRow(4).getCell(0).getStringCellValue();
			String EmpID=Application_User_Details.getRow(1).getCell(1).getStringCellValue().split("@")[0];
			String LeaveFrom=ds.DateToString(Admin_Side_Details.getRow(26).getCell(1).getDateCellValue());
			String LeaveTo=ds.DateToString(Admin_Side_Details.getRow(27).getCell(1).getDateCellValue());
			double LeavePeriod=Admin_Side_Details.getRow(28).getCell(1).getNumericCellValue();

			ds.idSendStringDate("ctl00_ContentPlaceHolder2_txtsearchLeaveFrom", LeaveFrom);
			ds.idSendStringDate("ctl00_ContentPlaceHolder2_txtsearchLeaveTo", LeaveTo);
			ds.idSendkeys("ctl00_ContentPlaceHolder2_txtCode", EmpID);

			ds.idClick("ctl00_ContentPlaceHolder2_btnsearch");

			int totalLeaveRecs=ds.xTotalRecords("//div[@id='grdSearchLeave']//table[@class='jsgrid-table']/tbody/tr");

			System.out.println("Total leave Records in admin leave approval :"+ totalLeaveRecs);
			
			Thread.sleep(1000);
			
			if(totalLeaveRecs>0) {
				for(int k=1;k<=totalLeaveRecs;k++) {
					try {
						String EmpNameInTable=ds.XpGetText("//div[@id='grdSearchLeave']//table[@class='jsgrid-table']/tbody/tr["+k+"]/td[6]");
						if(EmpName.equalsIgnoreCase(EmpNameInTable)) {
							ds.xClick("//div[@id='grdSearchLeave']//table[@class='jsgrid-table']/tbody/tr["+k+"]/td[2]/input");
							ds.idClick("ctl00_ContentPlaceHolder2_btn_delete");
							ds.acceptAlert();
						}
					} catch (Exception e) {
						break;
					}

				}
			}



			ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");

			ds.idDropDownSelect("empID", EmpID);
			Thread.sleep(750);
			ds.idDropDownSelect("ddlLeave", LTA_Leave_Name);
			Thread.sleep(750);
			ds.idSendkeys("ctl00_ContentPlaceHolder2_calFromDate", LeaveFrom);
			Thread.sleep(1500);
			ds.idSendkeys("ctl00_ContentPlaceHolder2_txtPeriod",String.valueOf(LeavePeriod));

			Thread.sleep(2000);
			
			ds.idClick("btnadd");

			try {
				ds.acceptAlert();
			} catch (Exception e) {			}

			ds.idWaitVisible(10, "ctl00_ContentPlaceHolder2_txtsearchLeaveFrom");

			// Leave Creation validation
			ds.idSendStringDate("ctl00_ContentPlaceHolder2_txtsearchLeaveFrom", LeaveFrom);
			ds.idSendStringDate("ctl00_ContentPlaceHolder2_txtsearchLeaveTo", LeaveTo);
			ds.idSendkeys("ctl00_ContentPlaceHolder2_txtCode", EmpID);

			ds.idClick("ctl00_ContentPlaceHolder2_btnsearch");

			totalLeaveRecs=ds.xTotalRecords("//div[@id='grdSearchLeave']//table[@class='jsgrid-table']/tbody/tr");

			Thread.sleep(2000);
			
			for(int k=1;k<=totalLeaveRecs;k++) {
				String EmpNameInTable=ds.XpGetText("//div[@id='grdSearchLeave']//table[@class='jsgrid-table']/tbody/tr["+k+"]/td[6]");
				String LeaveNameInTable=ds.XpGetText("//div[@id='grdSearchLeave']//table[@class='jsgrid-table']/tbody/tr["+k+"]/td[9]");
				if(EmpName.equalsIgnoreCase(EmpNameInTable) && LeaveNameInTable.equalsIgnoreCase(LTA_Leave_Name)) {
					LeaveCreated=true;
				}
			}
		}

		Admin_Side_Details.getRow(29).createCell(1).setCellValue(LeaveCreated);		
		rex.Reimbursement_AdminFileWrite();
	}


	//@Test(priority = 15)
	public static void Admin_Logout() {
		DriverSetup ds= new DriverSetup();

		ds.AdminLogOut();
	}


}
