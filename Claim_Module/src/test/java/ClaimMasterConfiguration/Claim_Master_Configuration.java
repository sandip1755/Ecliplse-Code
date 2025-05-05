package ClaimMasterConfiguration;


import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.poi.ss.usermodel.Sheet;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseSetup.DriverSetup;
import CommonClasses.ClaimExcelFIleHandler;

public class Claim_Master_Configuration {

	static WebDriver driver = DriverSetup.driver;
	static ArrayList<String> Existing_Schemes = new ArrayList<>();
	static ArrayList<String> Schemes_List_From_Excel = new ArrayList<>();
	static Map<String, String> Existing_Allocated_Employee_Claim_Schemes_WithDates = new HashMap<>();

	@Test(priority = 1)
	public static void Claim_Admin_Login() throws Exception {
		DriverSetup ds = new DriverSetup();
		ClaimExcelFIleHandler ex= new ClaimExcelFIleHandler();
		ex.ClaimAdminFileOpen();
		Sheet ud = ex.ClaimAdminGetSheet("User_Details");
		ds.ImpWait(4);

		String URL = ud.getRow(0).getCell(1).getStringCellValue();
		String AdminLoginID = ud.getRow(1).getCell(1).getStringCellValue();

		driver.get(URL);

		driver.findElement(By.id("txtusename")).sendKeys(AdminLoginID);
		driver.findElement(By.id("txtpassword")).sendKeys("ultimatixh4m5#");
		driver.findElement(By.id("btnlogin")).click();
		ds.idDropDownSelect("ctl00_ContentPlaceHolder1_left_Emp_Search", "Employee Code");


	}


	@Test(dependsOnMethods = "Claim_Admin_Login")
	public static void Claim_Master_Option_Selection() throws Exception {
		DriverSetup ds = new DriverSetup();

		ds.xClick("//span[normalize-space()='Loan/Claim']");
		ds.xClick("//span[normalize-space()='Claim Details']");
		ds.xClick("//span[normalize-space()='Claim Master']");
	}


	@Test(dependsOnMethods = "Claim_Master_Option_Selection")
	public static void Claim_Applications_Records_Creation() throws Exception {
		DriverSetup ds = new DriverSetup();
		ClaimExcelFIleHandler ex= new ClaimExcelFIleHandler();
		ex.ClaimAdminFileOpen();
		Sheet eis = ex.ClaimAdminGetSheet("Claim Master Records Creation");
		ds.ImpWait(1);

		// Click on the Show all button
		try {
			ds.idClick("ctl00_ContentPlaceHolder2_Button1");
			Thread.sleep(4000);
		} catch (Exception e) {		}


		// Getting the Table Claim records
		ArrayList<String> Total_Claims_In_Claim_Master_Table = new ArrayList<>();
		int Total_Claims_In_Table = driver.findElements(By.xpath("//table[@id='tblrp']/tbody/tr")).size();
		Thread.sleep(1000);
		for(int a=1;a<=Total_Claims_In_Table;a++) {
			String ClaimName=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+a+"]/td[2]");
			ClaimName=ClaimName.trim();
			Total_Claims_In_Claim_Master_Table.add(ClaimName);
		}
		System.out.println("total claims in table is: "+Total_Claims_In_Claim_Master_Table.size());

		// Getting the Claims from the Excel sheet
		ArrayList<String> Total_Claims_In_Excel_Sheet = new ArrayList<>();
		int total_Claims_count_In_Sheet=eis.getPhysicalNumberOfRows();
		for(int i=1; i<total_Claims_count_In_Sheet;i++) {
			String Claim_Name_In_Sheet	=eis.getRow(i).getCell(0).getStringCellValue();
			Claim_Name_In_Sheet=Claim_Name_In_Sheet.trim();
			if(Claim_Name_In_Sheet.length() > 50) {
				Claim_Name_In_Sheet = Claim_Name_In_Sheet.substring(0, 50);
			}
			eis.getRow(i).createCell(0).setCellValue(Claim_Name_In_Sheet);
			Total_Claims_In_Excel_Sheet.add(Claim_Name_In_Sheet);
		}
		ex.ClaimAdminFileWrite();

		System.out.println("total claims in Excel Sheet is: "+Total_Claims_In_Excel_Sheet.size());
		// Getting the Not Available Claim Records
		List<String> Creating_New_Claims_List = Total_Claims_In_Excel_Sheet.stream().filter(Data ->!Total_Claims_In_Claim_Master_Table.contains(Data))
				.collect(Collectors.toList());

		//	System.out.println("Creating_New_Claims_List data: "+Creating_New_Claims_List);

		if(Creating_New_Claims_List.size()>0) {
			System.out.println("Creating New Claim Records for the Missing Claims in ClaIm Master :"+Creating_New_Claims_List);
		}

		// Creating the Claim master records for Missing Claim Applications
		for(int No=1; No<=Creating_New_Claims_List.size();No++) {

			String Claim_name_From_List=Creating_New_Claims_List.get(No-1);
			int i=0;
			for(int a=1;a<total_Claims_count_In_Sheet;a++) {
				//System.out.println("A Value is "+ a);
				String Claim_Name=eis.getRow(a).getCell(0).getStringCellValue();
				Claim_Name=Claim_Name.trim();
				if(Claim_Name.length() > 50) {Claim_Name = Claim_Name.substring(0, 50);}

				if(Claim_Name.equalsIgnoreCase(Claim_name_From_List)) {
					i=a;
					break;
				}
			}


			System.err.println("Creating the Master Claims : "+Claim_name_From_List);
			System.out.println(Claim_name_From_List+" Record Row Number From Excel Sheet : "+i);

			String Main_type	=eis.getRow(i).getCell(1).getStringCellValue();
			String Claim_Type	=eis.getRow(i).getCell(2).getStringCellValue();
			String Limit_Type	=eis.getRow(i).getCell(3).getStringCellValue();
			String Limit_Based_On_	=eis.getRow(i).getCell(4).getStringCellValue();
			String Unit	=eis.getRow(i).getCell(5).getStringCellValue();
			int Claim_Max_Limit	=(int)eis.getRow(i).getCell(6).getNumericCellValue();
			int After_Joining_Days	=(int)eis.getRow(i).getCell(7).getNumericCellValue();
			boolean For_Gender_	=eis.getRow(i).getCell(8).getBooleanCellValue();
			String	Gender	=eis.getRow(i).getCell(9).getStringCellValue();
			boolean Effect_In_Salary	=eis.getRow(i).getCell(10).getBooleanCellValue();
			String Year_Type	=eis.getRow(i).getCell(11).getStringCellValue();
			boolean Allow_Claim_beyond_Maximum_Limit_with_Alert=eis.getRow(i).getCell(12).getBooleanCellValue();
			String Beyond_Maxlimit_Deduct_From_Salary=eis.getRow(i).getCell(13).getStringCellValue();
			boolean Attachment_Mandatory=eis.getRow(i).getCell(14).getBooleanCellValue();
			boolean Limit_Not_Visible	=eis.getRow(i).getCell(15).getBooleanCellValue();
			boolean Auto_Fill_Claim_Amount	=eis.getRow(i).getCell(16).getBooleanCellValue();

			String Terms_and_conditions	=eis.getRow(i).getCell(18).getStringCellValue();
			//	boolean Applicable_Once_in_Employee_Life_Cycle_=eis.getRow(i).getCell(19).getBooleanCellValue();
			int	Sorting_No=(int)eis.getRow(i).getCell(20).getNumericCellValue();


			Thread.sleep(1000);

			ds.idClickable(10, "ctl00_ContentPlaceHolder2_btn_head_add");
			ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");
			Thread.sleep(1000);
			ds.idSendkeys("ctl00_ContentPlaceHolder2_txtClaim", Claim_name_From_List);
			if(Main_type.equalsIgnoreCase("Fix")) {
				ds.idClick("ctl00_ContentPlaceHolder2_rdoClaimType_0");
			}else {
				ds.idClick("ctl00_ContentPlaceHolder2_rdoClaimType_1");
			}

			if(Claim_Type.equalsIgnoreCase("Other Claim")) {
				ds.idClick("ctl00_ContentPlaceHolder2_RdClaimType_0");
				if(Limit_Based_On_.equalsIgnoreCase("Fix Limit")) {
					ds.idSendkeys("ctl00_ContentPlaceHolder2_txtClaim_Limit", String.valueOf(Claim_Max_Limit));
				}

			}
			if(Claim_Type.equalsIgnoreCase("Fuel Claim")) {
				ds.idClick("ctl00_ContentPlaceHolder2_RdClaimType_1");
			}


			ds.idDropDownSelect("ctl00_ContentPlaceHolder2_drpLimitType", Limit_Type);
			ds.idDropDownSelect("ctl00_ContentPlaceHolder2_drpLimitBasedOn", Limit_Based_On_);


			if(Limit_Based_On_.equalsIgnoreCase("Designation Wise")){
				int total_Desig= driver.findElements(By.xpath("//table[@id='table_designation']/tbody/tr")).size()-1;

				int AfterJoiningDays = 10;
				int MaximumAmount = 500;

				for(int row=1;row<=total_Desig;row++) {

					int NewAfterJoiningDays = AfterJoiningDays+row;
					int NewMaximumAmount = MaximumAmount+9+row;
					int MaxUnitLitreKM	= 100+row;
					int MinUnitLitreKM	=10+row;
					int RateKilometer =4;

					String Designation=ds.XpGetText("//table[@id='table_designation']/tbody/tr["+row+"]/td[1]");
					ds.xSendkeys("//table[@id='table_designation']/tbody/tr["+row+"]/td[2]/input", String.valueOf(NewAfterJoiningDays));
					ds.xSendkeys("//table[@id='table_designation']/tbody/tr["+row+"]/td[3]/input", String.valueOf(MaxUnitLitreKM));
					ds.xSendkeys("//table[@id='table_designation']/tbody/tr["+row+"]/td[4]/input", String.valueOf(MinUnitLitreKM));

					Sheet claimSheet=ex.ClaimAdminGetSheet(Limit_Based_On_);
					int SheetLastRow=claimSheet.getPhysicalNumberOfRows();
					claimSheet.createRow(SheetLastRow);


					if(Claim_Type.equalsIgnoreCase("Fuel Claim")) {
						ds.xSendkeys("//table[@id='table_designation']/tbody/tr["+row+"]/td[5]/div/input", String.valueOf(RateKilometer+(row/10)));
						claimSheet.getRow(SheetLastRow).createCell(5).setCellValue(RateKilometer+(row/10));
					}
					ds.xSendkeys("//table[@id='table_designation']/tbody/tr["+row+"]/td[6]/input", String.valueOf(NewMaximumAmount));



					claimSheet.getRow(SheetLastRow).createCell(0).setCellValue(Claim_name_From_List);
					claimSheet.getRow(SheetLastRow).createCell(1).setCellValue(Designation);
					claimSheet.getRow(SheetLastRow).createCell(2).setCellValue(NewAfterJoiningDays);
					claimSheet.getRow(SheetLastRow).createCell(3).setCellValue(MaxUnitLitreKM);
					claimSheet.getRow(SheetLastRow).createCell(4).setCellValue(MinUnitLitreKM);

					claimSheet.getRow(SheetLastRow).createCell(6).setCellValue(NewMaximumAmount);


				}

			}


			if(Limit_Based_On_.equalsIgnoreCase("Grade Wise")){
				int total_Grades= driver.findElements(By.xpath("//table[@id='table_grade']/tbody/tr")).size()-1;

				int AfterJoiningDays = 10;
				int MaximumAmount = 150;

				for(int row=1;row<=total_Grades;row++) {

					int NewAfterJoiningDays = AfterJoiningDays+row;
					int NewMaximumAmount = MaximumAmount+9+row;
					int MaxUnitLitreKM	= 100+row;
					int MinUnitLitreKM	=10+row;
					int RateKilometer =4;


					String Grade=ds.XpGetText("//table[@id='table_grade']/tbody/tr["+row+"]/td[1]");
					ds.xSendkeys("//table[@id='table_grade']/tbody/tr["+row+"]/td[2]/input", String.valueOf(MaxUnitLitreKM));
					ds.xSendkeys("//table[@id='table_grade']/tbody/tr["+row+"]/td[3]/input", String.valueOf(MinUnitLitreKM));
					ds.xSendkeys("//table[@id='table_grade']/tbody/tr["+row+"]/td[4]/input", String.valueOf(NewAfterJoiningDays));

					Sheet claimSheet=ex.ClaimAdminGetSheet(Limit_Based_On_);
					int SheetLastRow=claimSheet.getPhysicalNumberOfRows();
					claimSheet.createRow(SheetLastRow);


					if(Claim_Type.equalsIgnoreCase("Fuel Claim")) {
						ds.xSendkeys("//table[@id='table_grade']/tbody/tr["+row+"]/td[5]/div/input", String.valueOf(RateKilometer+(row/10)));
						claimSheet.getRow(SheetLastRow).createCell(5).setCellValue(RateKilometer+(row/10));
					}
					ds.xSendkeys("//table[@id='table_grade']/tbody/tr["+row+"]/td[6]/input", String.valueOf(NewMaximumAmount));


					claimSheet.getRow(SheetLastRow).createCell(0).setCellValue(Claim_name_From_List);
					claimSheet.getRow(SheetLastRow).createCell(1).setCellValue(Grade);
					claimSheet.getRow(SheetLastRow).createCell(2).setCellValue(MaxUnitLitreKM);
					claimSheet.getRow(SheetLastRow).createCell(3).setCellValue(MinUnitLitreKM);
					claimSheet.getRow(SheetLastRow).createCell(4).setCellValue(NewAfterJoiningDays);

					claimSheet.getRow(SheetLastRow).createCell(6).setCellValue(NewMaximumAmount);

				}
			}



			if(Limit_Based_On_.equalsIgnoreCase("Branch Wise")){
				int total_Branches= driver.findElements(By.xpath("//table[@id='table_branch']/tbody/tr")).size()-1;

				int AfterJoiningDays = 10;
				int MaximumAmount = 150;

				for(int row=1;row<=total_Branches;row++) {

					int NewAfterJoiningDays = AfterJoiningDays+row;
					int NewMaximumAmount = MaximumAmount+9+row;
					int MaxUnitLitreKM	= 100+row;
					int MinUnitLitreKM	=10+row;
					int RateKilometer =4;


					String Branch=ds.XpGetText("//table[@id='table_branch']/tbody/tr["+row+"]/td[1]");
					ds.xSendkeys("//table[@id='table_branch']/tbody/tr["+row+"]/td[2]/input", String.valueOf(MaxUnitLitreKM));
					ds.xSendkeys("//table[@id='table_branch']/tbody/tr["+row+"]/td[3]/input", String.valueOf(MinUnitLitreKM));
					ds.xSendkeys("//table[@id='table_branch']/tbody/tr["+row+"]/td[4]/input", String.valueOf(NewAfterJoiningDays));


					Sheet claimSheet=ex.ClaimAdminGetSheet(Limit_Based_On_);
					int SheetLastRow=claimSheet.getPhysicalNumberOfRows();
					claimSheet.createRow(SheetLastRow);

					if(Claim_Type.equalsIgnoreCase("Fuel Claim")) {
						ds.xSendkeys("//table[@id='table_branch']/tbody/tr["+row+"]/td[5]/div/input", String.valueOf(RateKilometer+(row/10)));
						claimSheet.getRow(SheetLastRow).createCell(5).setCellValue(RateKilometer+(row/10));
					}
					ds.xSendkeys("//table[@id='table_branch']/tbody/tr["+row+"]/td[6]/input", String.valueOf(NewMaximumAmount));



					claimSheet.getRow(SheetLastRow).createCell(0).setCellValue(Claim_name_From_List);
					claimSheet.getRow(SheetLastRow).createCell(1).setCellValue(Branch);
					claimSheet.getRow(SheetLastRow).createCell(2).setCellValue(MaxUnitLitreKM);
					claimSheet.getRow(SheetLastRow).createCell(3).setCellValue(MinUnitLitreKM);
					claimSheet.getRow(SheetLastRow).createCell(4).setCellValue(NewAfterJoiningDays);

					claimSheet.getRow(SheetLastRow).createCell(6).setCellValue(NewMaximumAmount);

				}
			}



			if(Limit_Based_On_.equalsIgnoreCase("Age Wise")) {

				int minAge=18;

				for(int row=1;row<=5;row++) {
					int maxAge=minAge+10;
					int MaxAmount=100+maxAge;
					ds.xSendkeys("//table[@id='table_Age']/tbody/tr["+row+"]/td[1]/input",String.valueOf(minAge) );
					ds.xSendkeys("//table[@id='table_Age']/tbody/tr["+row+"]/td[2]/input",String.valueOf(maxAge) );
					ds.xSendkeys("//table[@id='table_Age']/tbody/tr["+row+"]/td[3]/input",String.valueOf(MaxAmount) );
					ds.xClick("//a[@onclick='AddRow();']");
					if(row==5) {
						ds.xClick("//table[@id='table_Age']/tbody/tr["+(row+1)+"]/td[4]");
					}

					Sheet claimSheet=ex.ClaimAdminGetSheet(Limit_Based_On_);
					int SheetLastRow=claimSheet.getPhysicalNumberOfRows();
					claimSheet.createRow(SheetLastRow);

					claimSheet.getRow(SheetLastRow).createCell(0).setCellValue(Claim_name_From_List);
					claimSheet.getRow(SheetLastRow).createCell(1).setCellValue(minAge);
					claimSheet.getRow(SheetLastRow).createCell(2).setCellValue(maxAge);
					claimSheet.getRow(SheetLastRow).createCell(3).setCellValue(MaxAmount);

					minAge=maxAge+1;
				}

				//
				//				driver.findElement(By.cssSelector("td:nth-child(1) > .txtMinAge")).click();
				//				driver.findElement(By.cssSelector("td:nth-child(1) > .txtMinAge")).sendKeys("18");
				//				driver.findElement(By.cssSelector("td:nth-child(2) > .txtMaxAge")).click();
				//				driver.findElement(By.cssSelector("td:nth-child(2) > .txtMaxAge")).sendKeys("99");
				//				driver.findElement(By.cssSelector("td:nth-child(3) > .txtAmount")).click();
				//				driver.findElement(By.cssSelector("td:nth-child(3) > .txtAmount")).sendKeys("2500");
			}


			if(Limit_Based_On_.equalsIgnoreCase("Grade + Age Wise")) {

				int minAge=18;

				Select GradeDropdown = new Select(driver.findElement(By.id("drpGrade")));
				int total_Grades= GradeDropdown.getOptions().size()-1;

				for(int row=1;row<=total_Grades;row++) {

					int maxAge=minAge+10;
					int MaxAmount=100+maxAge;

					Select dp= new Select(driver.findElement(By.xpath("//table[@id='table_GradeAge']/tbody/tr["+row+"]/td[1]/select")));
					dp.selectByIndex(row);
					String grade= dp.getFirstSelectedOption().getText();


					ds.xSendkeys("//table[@id='table_GradeAge']/tbody/tr["+row+"]/td[2]/input",String.valueOf(minAge) );
					ds.xSendkeys("//table[@id='table_GradeAge']/tbody/tr["+row+"]/td[3]/input",String.valueOf(maxAge) );
					ds.xSendkeys("//table[@id='table_GradeAge']/tbody/tr["+row+"]/td[4]/input",String.valueOf(MaxAmount) );
					ds.xClick("//a[@onclick='AddGradeAgeRow();']");
					if(row==total_Grades) {
						ds.xClick("//table[@id='table_GradeAge']/tbody/tr["+(row+1)+"]/td[5]");
					}

					Sheet claimSheet=ex.ClaimAdminGetSheet(Limit_Based_On_);
					int SheetLastRow=claimSheet.getPhysicalNumberOfRows();
					claimSheet.createRow(SheetLastRow);

					claimSheet.getRow(SheetLastRow).createCell(0).setCellValue(Claim_name_From_List);
					claimSheet.getRow(SheetLastRow).createCell(1).setCellValue(grade);
					claimSheet.getRow(SheetLastRow).createCell(2).setCellValue(minAge);
					claimSheet.getRow(SheetLastRow).createCell(3).setCellValue(maxAge);
					claimSheet.getRow(SheetLastRow).createCell(4).setCellValue(MaxAmount);

					minAge=maxAge+1;
				}




				//				ds.idDropDown("drpGrade", "A5");
				//				driver.findElement(By.cssSelector("td:nth-child(2) > .txtMinAge")).click();
				//				driver.findElement(By.cssSelector("td:nth-child(2) > .txtMinAge")).sendKeys("18");
				//				driver.findElement(By.cssSelector("td:nth-child(3) > .txtMaxAge")).click();
				//				driver.findElement(By.cssSelector("td:nth-child(3) > .txtMaxAge")).sendKeys("99");
				//				driver.findElement(By.cssSelector("td:nth-child(4) > .txtAmount")).click();
				//				driver.findElement(By.cssSelector("td:nth-child(4) > .txtAmount")).sendKeys("2450");
			}


			if(Limit_Based_On_.equalsIgnoreCase("Grade + City Wise")) {

				ds.idSendkeys("ctl00_ContentPlaceHolder2_txtEffectiveDate", "08-10-2024");


				int Amount=100;
				int total_Grades= driver.findElements(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_Grd_Grade_City']/tbody/tr")).size()-1;
				int totalRows=driver.findElements(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_Grd_Grade_City']/tbody/tr[1]/th")).size()-2;


				for(int row=1;row<=total_Grades;row++) {
					String GradeName=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_Grd_Grade_City']/tbody/tr["+(row+1)+"]/td[2]");

					Sheet claimSheet=ex.ClaimAdminGetSheet(Limit_Based_On_);
					int SheetLastRow=claimSheet.getPhysicalNumberOfRows();
					claimSheet.createRow(SheetLastRow);

					claimSheet.getRow(SheetLastRow).createCell(0).setCellValue(Claim_name_From_List);
					claimSheet.getRow(SheetLastRow).createCell(1).setCellValue(GradeName);

					for(int city=1;city<=totalRows;city++) {
						ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_Grd_Grade_City']/tbody/tr["+(row+1)+"]/td["+(city+2)+"]/input", String.valueOf(Amount+(50/city)));
						claimSheet.getRow(SheetLastRow).createCell(city+1).setCellValue(Amount+(50/city));
					}

					Amount=Amount+50;
				}

			}


			if(Limit_Based_On_.equalsIgnoreCase("Desig + City Wise")){
				ds.idSendkeys("ctl00_ContentPlaceHolder2_txtEffectiveDate", "08-10-2024");


				int Amount=100;
				int total_Desig= driver.findElements(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_Grd_Desig_City']/tbody/tr")).size()-1;
				int totalRows=driver.findElements(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_Grd_Desig_City']/tbody/tr[1]/th")).size()-2;


				for(int row=1;row<=total_Desig;row++) {
					String DesigName=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_Grd_Desig_City']/tbody/tr["+(row+1)+"]/td[2]");

					Sheet claimSheet=ex.ClaimAdminGetSheet(Limit_Based_On_);
					int SheetLastRow=claimSheet.getPhysicalNumberOfRows();
					claimSheet.createRow(SheetLastRow);

					claimSheet.getRow(SheetLastRow).createCell(0).setCellValue(Claim_name_From_List);
					claimSheet.getRow(SheetLastRow).createCell(1).setCellValue(DesigName);

					for(int city=1;city<=totalRows;city++) {
						ds.xSendkeys("//table[@id='ctl00_ContentPlaceHolder2_Grd_Desig_City']/tbody/tr["+(row+1)+"]/td["+(city+2)+"]/input", String.valueOf(Amount*city));
						claimSheet.getRow(SheetLastRow).createCell(city+1).setCellValue(Amount*city);
					}

					Amount=Amount+50;
				}
			}






			try {
				ds.idDropDownSelect("ctl00_ContentPlaceHolder2_drpUnit", Unit);
			} catch (Exception e) {
			}



			ds.idSendkeys("ctl00_ContentPlaceHolder2_txtAfterJoiningDays", String.valueOf(After_Joining_Days));

			if(For_Gender_) {
				ds.idClick("ctl00_ContentPlaceHolder2_chkgender_wise");
				if(Gender.equalsIgnoreCase("Male")) {
					ds.idClick("ctl00_ContentPlaceHolder2_Rdb_Gender_0");
				}else {
					ds.idClick("ctl00_ContentPlaceHolder2_Rdb_Gender_1");
				}
			}


			if(Effect_In_Salary) {
				ds.idClick("ctl00_ContentPlaceHolder2_Rdfrom_0");
			}else {
				ds.idClick("ctl00_ContentPlaceHolder2_Rdfrom_1");
			}


			if(Year_Type.equalsIgnoreCase("Calendar")) {
				ds.idClick("ctl00_ContentPlaceHolder2_Rdyear_0");
			}else{
				ds.idClick("ctl00_ContentPlaceHolder2_Rdyear_1");
			}


			if(Allow_Claim_beyond_Maximum_Limit_with_Alert) {
				ds.idClick("ctl00_ContentPlaceHolder2_chkspecialaprl");
				if(Beyond_Maxlimit_Deduct_From_Salary.equalsIgnoreCase("yes")) {
					ds.idClick("ctl00_ContentPlaceHolder2_Rdb_Dedt_Salary_1");
				}else {
					ds.idClick("ctl00_ContentPlaceHolder2_Rdb_Dedt_Salary_0");
				}
			}


			if(Attachment_Mandatory) {
				ds.idClick("ctl00_ContentPlaceHolder2_chkAttechMand");
			}


			if(Limit_Not_Visible) {
				ds.idClick("ctl00_ContentPlaceHolder2_Chklimit");
			}

			if(Auto_Fill_Claim_Amount) {
				ds.idClick("ctl00_ContentPlaceHolder2_ChkAutoFill");
			}

			try {
				ds.ImpWait(1);
				String Allow_Application_Limit_Wise_	=eis.getRow(i).getCell(17).getStringCellValue();
				ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddl_app_limitwise", Allow_Application_Limit_Wise_);
			}catch (Exception e) {		}

			//	ds.ImpWait(10);
			ds.idSendkeys("ctl00_ContentPlaceHolder2_txt_Terms_and_Conditions", Terms_and_conditions);

			//			if(Applicable_Once_in_Employee_Life_Cycle_) {
			//				ds.idClick("ctl00_ContentPlaceHolder2_chkOnceApplicable");
			//			}

			ds.idSendkeys("ctl00_ContentPlaceHolder2_TxtSorting", String.valueOf(Sorting_No));
			ds.idClick("ctl00_ContentPlaceHolder2_btnAdd");

			try {
				String Allert =ds.GetAlertText();
				ds.acceptAlert();
				if(Allert.contains("please select atleast one limit")) {

					ds.idDropDownSelectWithIndex("ctl00_ContentPlaceHolder2_drpLimitType", 2);
					ds.idDropDownSelectWithIndex("ctl00_ContentPlaceHolder2_drpLimitType", 3);
					ds.idDropDownSelect("ctl00_ContentPlaceHolder2_drpLimitType", Limit_Type);


					ds.idDropDownSelectWithIndex("ctl00_ContentPlaceHolder2_drpLimitBasedOn", 2);
					ds.idDropDownSelectWithIndex("ctl00_ContentPlaceHolder2_drpLimitBasedOn", 3);
					ds.idDropDownSelect("ctl00_ContentPlaceHolder2_drpLimitBasedOn", Limit_Based_On_);

					ds.idSendkeys("ctl00_ContentPlaceHolder2_txtClaim_Limit", String.valueOf(Claim_Max_Limit));
					ds.idClick("ctl00_ContentPlaceHolder2_btnAdd");
				}
			} catch (Exception e) {
				// TODO: handle exception
			}

			



			String mes="";

			try {
				ds.ImpWait(3);
				mes=	ds.idGetText("swal2-title");

				if(mes.equalsIgnoreCase("Claim Name can't Saved. it is already exists.")){
					ds.xClick("//button[normalize-space()='OK']");
					driver.navigate().refresh();
				}
				if(mes.equalsIgnoreCase("Records Saved Successfully.")){
					ds.ImpWait(5);
					ds.xClick("//button[normalize-space()='OK']");
					System.out.println("Total Applications created "+ i);

					ex.ClaimAdminFileWrite();

				}
			} catch (Exception e) {
			}

		}
		ex.ClaimAdminFileClose();
	}


	@Test(dependsOnMethods = "Claim_Applications_Records_Creation")
	public static void Claim_Admin_Settings_Collection() throws Exception {
		DriverSetup ds= new DriverSetup();
		ClaimExcelFIleHandler ex= new ClaimExcelFIleHandler();
		ex.ClaimAdminFileOpen();
		Sheet Claim_Admin_Settings=ex.ClaimAdminGetSheet("Claim_Admin_Settings");

		ds.ImpWait(10);


		ds.xClick("//span[normalize-space()='Control Panel']");
		ds.xClick("//span[normalize-space()='Admin Settings']");
		ds.xClick("//span[normalize-space()='Admin Setting']");
		ds.xClick("//h3[normalize-space()='Claim Settings']");

		//	int Setting_Name_Cell=1;
		int Setting_Available_Cell = 2;
		int Setting_Status_Cell=3;
		int User_Input_Cell=4;

		/////////////////////////// Getting the admin settings For claim //////////////////////////


		// Collecting the default setting of "HideCurrencyInClaimApplication"
		try {
			int HideCurrencyInClaimApplication = Integer.parseInt(driver
					.findElement(By.xpath(
							"//li[@data-setting-name='Hide Currency in Claim Application']//div[1]//input[1][@type='hidden']"))
					.getAttribute("value"));
			Claim_Admin_Settings.getRow(1).createCell(Setting_Status_Cell).setCellValue(HideCurrencyInClaimApplication);
			Claim_Admin_Settings.getRow(1).createCell(Setting_Available_Cell).setCellValue("Yes");
		} catch (Exception e) {
			Claim_Admin_Settings.getRow(1).createCell(Setting_Available_Cell).setCellValue("No");
		}



		// Collecting the default setting of "Enable Month End Date Selection in Claim"
		try {
			int EnableMonthEndDateSelectionInClaim = Integer.parseInt(driver
					.findElement(By.xpath(
							"//li[@data-setting-name='Enable Month End Date Selection in Claim']//div[1]//input[1][@type='hidden']"))
					.getAttribute("value"));
			Claim_Admin_Settings.getRow(2).createCell(Setting_Status_Cell).setCellValue(EnableMonthEndDateSelectionInClaim);
			Claim_Admin_Settings.getRow(2).createCell(Setting_Available_Cell).setCellValue("Yes");
		} catch (Exception e) {
			Claim_Admin_Settings.getRow(2).createCell(Setting_Available_Cell).setCellValue("No");
		}



		// Collecting the default setting of "Enable CItywise Claim Application Selection in Claim"
		try {
			int EnableCItywiseClaimApplicationSelectionInClaim = Integer.parseInt(driver
					.findElement(By.xpath(
							"//li[@data-setting-name='Enable CItywise Claim Application Selection in Claim']//div[1]//input[1][@type='hidden']"))
					.getAttribute("value"));
			Claim_Admin_Settings.getRow(3).createCell(Setting_Status_Cell).setCellValue(EnableCItywiseClaimApplicationSelectionInClaim);
			Claim_Admin_Settings.getRow(3).createCell(Setting_Available_Cell).setCellValue("Yes");
		} catch (Exception e) {
			Claim_Admin_Settings.getRow(3).createCell(Setting_Available_Cell).setCellValue("No");
		}



		// Collecting the default setting of "Single Claim Type allow in single Claim Application"
		try {
			int SingleClaimTypeAllowInSingleClaimApplication = Integer.parseInt(driver
					.findElement(By.xpath(
							"//li[@data-setting-name='Single Claim Type allow in single Claim Application']//div[1]//input[1][@type='hidden']"))
					.getAttribute("value"));
			Claim_Admin_Settings.getRow(4).createCell(Setting_Status_Cell).setCellValue(SingleClaimTypeAllowInSingleClaimApplication);
			Claim_Admin_Settings.getRow(4).createCell(Setting_Available_Cell).setCellValue("Yes");
		} catch (Exception e) {
			Claim_Admin_Settings.getRow(4).createCell(Setting_Available_Cell).setCellValue("No");
		}


		/////////////////////////// Getting the admin settings From Excel File //////////////////////////


		// Getting the default admin settings details
		int beforeHideCurrencyInClaimApplication = (int) Claim_Admin_Settings.getRow(1).getCell(Setting_Status_Cell).getNumericCellValue();
		int beforeEnableMonthEndDateSelectionInClaim = (int) Claim_Admin_Settings.getRow(2).getCell(Setting_Status_Cell).getNumericCellValue();
		int beforeEnableCItywiseClaimApplicationSelectionInClaim = (int) Claim_Admin_Settings.getRow(3).getCell(Setting_Status_Cell).getNumericCellValue();
		int beforeSingleClaimTypeAllowInSingleClaimApplication = (int) Claim_Admin_Settings.getRow(4).getCell(Setting_Status_Cell)
				.getNumericCellValue();

		// Getting the Admin settings user changes details
		int afterHideCurrencyInClaimApplication = (int) Claim_Admin_Settings.getRow(1).getCell(User_Input_Cell).getNumericCellValue();
		int afterEnableMonthEndDateSelectionInClaim = (int) Claim_Admin_Settings.getRow(2).getCell(User_Input_Cell).getNumericCellValue();
		int afterEnableCItywiseClaimApplicationSelectionInClaim = (int) Claim_Admin_Settings.getRow(3).getCell(User_Input_Cell).getNumericCellValue();
		int afterSingleClaimTypeAllowInSingleClaimApplication = (int) Claim_Admin_Settings.getRow(4).getCell(User_Input_Cell)
				.getNumericCellValue();

		// Getting the Admin settings Availability
		String settingHideCurrencyInClaimApplication = Claim_Admin_Settings.getRow(1).getCell(Setting_Available_Cell).getStringCellValue();
		String settingEnableMonthEndDateSelectionInClaim = Claim_Admin_Settings.getRow(2).getCell(Setting_Available_Cell).getStringCellValue();
		String settingEnableCItywiseClaimApplicationSelectionInClaim = Claim_Admin_Settings.getRow(3).getCell(Setting_Available_Cell).getStringCellValue();
		String settingSingleClaimTypeAllowInSingleClaimApplication = Claim_Admin_Settings.getRow(4).getCell(Setting_Available_Cell)
				.getStringCellValue();

		/////////////////////////// Changing the admin settings For claim //////////////////////////

		// Change the Hide Currency in Claim Application Settings if Both values are not same and Settings should be Available
		if (settingHideCurrencyInClaimApplication.equalsIgnoreCase("yes")) {
			if (!(afterHideCurrencyInClaimApplication == beforeHideCurrencyInClaimApplication)) {
				ds.xClick("//label[@for='chk_Hide Currency in Claim Application']//span[@class='onoffswitch-switch']");
			}
		}


		// Change the Enable Month End Date Selection in Claim Settings if Both values are not same and Settings should be Available
		if (settingEnableMonthEndDateSelectionInClaim.equalsIgnoreCase("yes")) {
			if (!(afterEnableMonthEndDateSelectionInClaim == beforeEnableMonthEndDateSelectionInClaim)) {
				ds.xClick(
						"//label[@for='chk_Enable Month End Date Selection in Claim']//span[@class='onoffswitch-switch']");
			}
		}


		// Change the Enable CItywise Claim Application Selection in Claim if Both values are not same and Settings should be Available
		if (settingEnableCItywiseClaimApplicationSelectionInClaim.equalsIgnoreCase("yes")) {
			if (!(afterEnableCItywiseClaimApplicationSelectionInClaim == beforeEnableCItywiseClaimApplicationSelectionInClaim)) {
				ds.xClick(
						"//label[@for='chk_Enable CItywise Claim Application Selection in Claim']//span[@class='onoffswitch-switch']");
			}
		}


		// Change the Single Claim Type allow in single Claim Application Settings if Both values are not same and Settings should be Available
		if (settingSingleClaimTypeAllowInSingleClaimApplication.equalsIgnoreCase("yes")) {
			if (!(afterSingleClaimTypeAllowInSingleClaimApplication == beforeSingleClaimTypeAllowInSingleClaimApplication)) {
				ds.xClick(
						"//label[@for='chk_Single Claim Type allow in single Claim Application']//span[@class='onoffswitch-switch']");
			}
		}


		////////////// Saving the Changes for Claim admin settings /////////////
		ds.idClick("ctl00_ContentPlaceHolder2_tcGusetCaption_TabPanel3_btnAdd_General");
		boolean updated=ds.xDisplayed("//button[normalize-space()='OK']");
		Assert.assertTrue(updated); // //
		ds.xClick("//button[normalize-space()='OK']");

		ex.ClaimAdminFileWrite();



	}

	@Test(dependsOnMethods = "Claim_Admin_Settings_Collection")
	public static void Claim_Application_Schemes_Master_Creation() throws Exception {
		DriverSetup ds= new DriverSetup();
		ClaimExcelFIleHandler ex= new ClaimExcelFIleHandler();
		ex.ClaimAdminFileOpen();
		Sheet Claim_Scheme_Creation=ex.ClaimAdminGetSheet("Claim Scheme Creation");

		ds.ImpWait(10);

		// Getting Scheme Names from Excel File

		int Total_Claims=(int)Claim_Scheme_Creation.getRow(0).getCell(1).getNumericCellValue();
		for(int j=1;j<=Total_Claims*2;j+=2) {
			String Claim_Name=Claim_Scheme_Creation.getRow(1).getCell(j).getStringCellValue();
			Schemes_List_From_Excel.add(Claim_Name);
		}

		ds.xClick("//span[normalize-space()='Control Panel']");
		ds.xClick("//span[normalize-space()='Scheme']");
		ds.xClick("//span[normalize-space()='Scheme Master']");

		try {
			ds.idClick("ctl00_ContentPlaceHolder2_Btn_ShowAll");
			Thread.sleep(5000);
		} catch (Exception e) {		}

		int total_Scemes=driver.findElements(By.xpath("//table[@id='tblrp']/tbody/tr")).size()-1;

		// Storing the Claim details from the claim master table list
		for(int i=1;i<=total_Scemes;i++) {
			String ClaimType=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+(i+1)+"]/td[3]");
			if(ClaimType.equalsIgnoreCase("Claim")) {
				String SchemeName=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+(i+1)+"]/td[2]");
				Existing_Schemes.add(SchemeName);
			}
		}

		Collections.sort(Existing_Schemes);
		Collections.sort(Schemes_List_From_Excel);

		List<String> Creating_Claims_List = Schemes_List_From_Excel.stream().filter(Data -> !Existing_Schemes.contains(Data))
				.collect(Collectors.toList());

		System.out.println("Existing Claims In Claim Master : "+ Existing_Schemes);
		System.out.println("Claims List from Excel File   : "+ Schemes_List_From_Excel);
		System.out.println("Creating Claims From Master:"+Creating_Claims_List);

		// Claims Creating from the claim master
		int claimsCount= Creating_Claims_List.size();

		for(int i=1; i<=claimsCount; i++) {
			ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");
			ds.idSendkeys("ctl00_ContentPlaceHolder2_Txt_Scheme_Name", Creating_Claims_List.get(i-1));
			ds.idDropDownSelect("ctl00_ContentPlaceHolder2_Ddl_Scheme_Type", "Claim");
			ds.idClick("ctl00_ContentPlaceHolder2_btnAdd");

			String mes= ds.idGetText("swal2-title");
			if(mes.equalsIgnoreCase("Records Saved Successfully.")) {
				ds.xClick("//button[normalize-space()='OK']");
			}
		}



	}


	@Test(dependsOnMethods = "Claim_Application_Schemes_Master_Creation")
	public static void Claim_Existing_Schemes_Data_collection() throws Exception {
		DriverSetup ds= new DriverSetup();
		ClaimExcelFIleHandler ex= new ClaimExcelFIleHandler();
		ex.ClaimAdminFileOpen();

		ds.ImpWait(10);

		// Creating the Claim Details Scheme

		ds.xClick("//span[normalize-space()='Control Panel']");
		ds.xClick("//span[normalize-space()='Scheme']");
		ds.xClick("//span[normalize-space()='Scheme Detail']");

		ds.idDropDownSelect("ctl00_ContentPlaceHolder2_DdlSchemeDetails", "Claim");
		ds.idClick("ctl00_ContentPlaceHolder2_btnsearch_Loan");
		Thread.sleep(1000);

		int Total_Claim_Details_List = ds.xTotalRecords("//table[@id='tblrp']/tbody/tr")-1;
		//	ArrayList<String> Claim_Details_Existing_Schemes_List = new ArrayList<>();

		for(int i=1;i<=Total_Claim_Details_List;i++) {
			Existing_Schemes.add(ds.XpGetText("//table[@id='tblrp']/tbody/tr["+(i+1)+"]/td[2]"));
		}
		System.out.println("Total Schemes in Claim Details Page: "+Existing_Schemes);



		//		Existing_Schemes
		//		Schemes_List_From_Excel
		//		Claim_Details_Existing_Schemes_List

		Collections.sort(Existing_Schemes);
		Collections.sort(Schemes_List_From_Excel);

		List<String> RollBackClaims = Schemes_List_From_Excel.stream().filter(Data -> Existing_Schemes.contains(Data))
				.collect(Collectors.toList());

		List<String> CreateNewClaimScheme = Schemes_List_From_Excel.stream().filter(Data -> !Existing_Schemes.contains(Data))
				.collect(Collectors.toList());

		System.out.println("Roll Back Schemes List: "+RollBackClaims);
		System.out.println("Create New Claim Schemes List: "+CreateNewClaimScheme);


		//>>>>>>>>>>>>>>>> Code For Existing Schemes <<<<<<<<<<<<<<<<<<<<<//
		Sheet Claim_Scheme_Roll_Back=ex.ClaimAdminGetSheet("Scheme Roll Back");
		int totalApprovalLevels=1;
		int RollBackClaimsCount= RollBackClaims.size();
		for(int i=1; i<=RollBackClaimsCount;i++) {
			String SchemeName=RollBackClaims.get(i-1);
			for(int j=1;j<=Total_Claim_Details_List;j++) {
				Claim_Scheme_Roll_Back.getRow(8).createCell(0).setCellValue(i);

				String SchemeInDetails=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+(j+1)+"]/td[2]");

				if(SchemeName.equalsIgnoreCase(SchemeInDetails)) {

					ds.xClick("//table[@id='tblrp']/tbody/tr["+(j+1)+"]/td[2]/a");
					Claim_Scheme_Roll_Back.getRow(0).createCell(i).setCellValue(SchemeName);
					int totalclaimsintable=driver.findElements(By.xpath("//table[@id='Table6']/tbody/tr")).size();

					//Storing the selected Claim details in the Roll Back Sheet
					ArrayList<String> totalClaims= new ArrayList<>();
					for(int k=2;k<=totalclaimsintable;k++) {
						boolean checked = ds.xpSelected("//table[@id='Table6']/tbody/tr["+k+"]/td[1]/input");
						if(checked) {
							String cName=ds.XpGetText("//table[@id='Table6']/tbody/tr["+k+"]/td[2]/span");
							totalClaims.add(cName);

						}
					}
					Claim_Scheme_Roll_Back.getRow(7).createCell(i).setCellValue(totalClaims.size());
					for(int k =0;k<totalClaims.size();k++) {
						int row=8+k;
						Claim_Scheme_Roll_Back.getRow(row).createCell(i).setCellValue(totalClaims.get(k));
					}

					boolean reportingManagerChecked= ds.idSelected("ctl00_ContentPlaceHolder2_Chk_RM");

					if(reportingManagerChecked) {
						Claim_Scheme_Roll_Back.getRow(2).createCell(i).setCellValue("Reporting Manager");
						totalApprovalLevels=1;
					}else {
						String userName=ds.idDisDrp("ctl00_ContentPlaceHolder2_Ddl_RM_1");
						if(!userName.equalsIgnoreCase("--Select Employee--")) {
							Claim_Scheme_Roll_Back.getRow(2).createCell(i).setCellValue(userName);
							totalApprovalLevels=1;
						}
					}


					boolean ReToReManagerChecked= ds.idSelected("ctl00_ContentPlaceHolder2_Chk_Is_RMToRM");
					boolean BranchManagerChecked= ds.idSelected("ctl00_ContentPlaceHolder2_Chk_BM_1");

					if(ReToReManagerChecked) {
						Claim_Scheme_Roll_Back.getRow(3).createCell(i).setCellValue("Reporting To Reporting Manager");
						totalApprovalLevels=2;
					}else if(BranchManagerChecked) {
						Claim_Scheme_Roll_Back.getRow(3).createCell(i).setCellValue("Branch Manager");
						totalApprovalLevels=2;
					}else {
						String userName=(ds.idDisDrp("ctl00_ContentPlaceHolder2_Ddl_RM_2"));
						if(!userName.equalsIgnoreCase("--Select Employee--")) {
							Claim_Scheme_Roll_Back.getRow(3).createCell(i).setCellValue(userName);
							totalApprovalLevels=2;
						}
					}

					{
						String userName=(ds.idDisDrp("ctl00_ContentPlaceHolder2_Ddl_RM_3"));
						if(!userName.equalsIgnoreCase("--Select Employee--")) {
							Claim_Scheme_Roll_Back.getRow(4).createCell(i).setCellValue(userName);
							totalApprovalLevels=3;
						}
					}

					{
						String userName=(ds.idDisDrp("ctl00_ContentPlaceHolder2_Ddl_RM_4"));
						if(!userName.equalsIgnoreCase("--Select Employee--")) {
							Claim_Scheme_Roll_Back.getRow(5).createCell(i).setCellValue(userName);
							totalApprovalLevels=4;
						}
					}

					{
						String userName=(ds.idDisDrp("ctl00_ContentPlaceHolder2_Ddl_RM_5"));
						if(!userName.equalsIgnoreCase("--Select Employee--")) {
							Claim_Scheme_Roll_Back.getRow(6).createCell(i).setCellValue(userName);
							totalApprovalLevels=5;
						}
					}

					Claim_Scheme_Roll_Back.getRow(1).createCell(i).setCellValue(totalApprovalLevels);
					ds.idClick("ctl00_ContentPlaceHolder2_lnkback");
					Thread.sleep(1000);
					ds.idDropDownSelect("ctl00_ContentPlaceHolder2_DdlSchemeDetails", "Claim");
					ds.idClick("ctl00_ContentPlaceHolder2_btnsearch_Loan");
					Thread.sleep(1000);
					break;
				}
			}
		}
		ex.ClaimAdminFileWrite();

	}


	@Test(dependsOnMethods = "Claim_Existing_Schemes_Data_collection", priority = 6)
	public static void Claim_Existing_Schemes_Updation() throws Exception {
		DriverSetup ds= new DriverSetup();
		ClaimExcelFIleHandler ex= new ClaimExcelFIleHandler();
		ex.ClaimAdminFileOpen();
		Sheet Claim_Scheme_Creation=ex.ClaimAdminGetSheet("Claim Scheme Creation");

		ds.ImpWait(10);



		List<String> RollBackSchemes = Schemes_List_From_Excel.stream().filter(Data -> Existing_Schemes.contains(Data))
				.collect(Collectors.toList());
		System.out.println("Roll Back Schemes List: "+RollBackSchemes);


		if(!ds.idDisDrp("ctl00_ContentPlaceHolder2_DdlSchemeDetails").equalsIgnoreCase("Claim")) {
			ds.idDropDownSelect("ctl00_ContentPlaceHolder2_DdlSchemeDetails", "Claim");
			ds.idClick("ctl00_ContentPlaceHolder2_btnsearch_Loan");
			Thread.sleep(1000);
		}


		int Total_Claim_Details_List = driver.findElements(By.xpath("//table[@id='tblrp']/tbody/tr")).size()-1;

		for(int i=0;i<RollBackSchemes.size();i++) {
			String RollBackSchemeName=RollBackSchemes.get(i);
			int Excel_Scheme_Name_Column=1;
			int Total_Claims=(int)Claim_Scheme_Creation.getRow(0).getCell(1).getNumericCellValue();

			for(int k=1;k<=Total_Claims*2;k+=2) {
				String SchemeNameInExcel=Claim_Scheme_Creation.getRow(1).getCell(k).getStringCellValue();
				if(SchemeNameInExcel.equalsIgnoreCase(RollBackSchemeName)) {
					Excel_Scheme_Name_Column=k;
					break;
				}
			}

			// Getting the Allocated claims details from the Excel file

			int totalGivenCount=(int)Claim_Scheme_Creation.getRow(8).getCell(Excel_Scheme_Name_Column).getNumericCellValue();
			int totalrowsinexcell=Claim_Scheme_Creation.getLastRowNum();
			int presentCount=0;
			List<String> Excel_Claims= new ArrayList<>();

			for(int m=1;m<=totalrowsinexcell;m++) {
				int row=m+9;

				try {
					boolean status= Claim_Scheme_Creation.getRow(row).getCell(Excel_Scheme_Name_Column).getBooleanCellValue();
					if(status) {
						String ClName= Claim_Scheme_Creation.getRow(row).getCell(Excel_Scheme_Name_Column-1).getStringCellValue();
						if (ClName.length() > 50) {
							ClName = ClName.substring(0, 50);
						}
						if (ClName.endsWith(" ")) {
							ClName = ClName.substring(0, ClName.length() - 1);
						}
						Excel_Claims.add(ClName);
						presentCount++;
						if(presentCount==totalGivenCount) {
							break;
						}
					}
				} catch (Exception e) {
					break;
				}
			}



			for(int j=1;j<=Total_Claim_Details_List;j++) {
				String ExistingClaim=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+(j+1)+"]/td[2]/a");

				if(ExistingClaim.equalsIgnoreCase(RollBackSchemeName)) {
					ds.xClick("//table[@id='tblrp']/tbody/tr["+(j+1)+"]/td[2]/a");

					// Select and un-select the select all button
					ds.xClick("//table[@id='Table6']/tbody/tr[1]/td[1]/input");
					ds.xClick("//table[@id='Table6']/tbody/tr[1]/td[1]/input");

					// Un-Selecting the 1st Level Approver
					try {
						ds.idClick("ctl00_ContentPlaceHolder2_Chk_RM");
						Thread.sleep(1000);
					} catch (Exception e) {
						ds.idDropDownSelect("ctl00_ContentPlaceHolder2_Ddl_RM_1", "--Select Employee--");
						Thread.sleep(1000);
					}

					int totalTableRowCount= driver.findElements(By.xpath("//table[@id='Table6']/tbody/tr")).size()-1;

					// Selects the Eligible claims only in the list
					int totalSelectedClaims=0;
					for(int n=1;n<=totalTableRowCount;n++) {
						String claimNameIntable=ds.XpGetText("//table[@id='Table6']/tbody/tr["+(n+1)+"]/td[2]/span");
						if(Excel_Claims.contains(claimNameIntable)) {
							ds.xClick("//table[@id='Table6']/tbody/tr["+(n+1)+"]/td[1]/input");
							totalSelectedClaims++;
							if(totalSelectedClaims==Excel_Claims.size()) {
								break;
							}
						}
					}

					System.out.println("Total Selected Claims: "+ totalSelectedClaims);

					int TotalApprovalLevels=(int)Claim_Scheme_Creation.getRow(2).getCell(Excel_Scheme_Name_Column).getNumericCellValue();

					System.out.println("Total Levels Of Approvers for Scheme :"+RollBackSchemeName+" Is :"+TotalApprovalLevels);

					for(int n=1;n<=TotalApprovalLevels;n++) {
						String Approver=Claim_Scheme_Creation.getRow(2+n).getCell(Excel_Scheme_Name_Column).getStringCellValue();

						// 1st Level Approver Selection
						if(n==1 && Approver.equalsIgnoreCase("Reporting Manager")) {
							System.out.println(n+" Level Approver for Scheme :"+RollBackSchemeName+" Is :"+Approver);
							ds.idClick("ctl00_ContentPlaceHolder2_Chk_RM");
						}else if(n==1){
							System.out.println(n+" Level Approver for Scheme :"+RollBackSchemeName+" Is :"+Approver);
							ds.idDropDownSelect("ctl00_ContentPlaceHolder2_Ddl_RM_1", Approver);
						}



						// 2nd Level Approver Selection

						if(n==2 && Approver.equalsIgnoreCase("Branch Manager")) {
							Thread.sleep(1000);
							System.out.println(n+" Level Approver for Scheme :"+RollBackSchemeName+" Is :"+Approver);
							ds.idClick("ctl00_ContentPlaceHolder2_Chk_BM_1");
						}else if(n==2 && Approver.equalsIgnoreCase("Reporting To Reporting Manager")) {
							Thread.sleep(1000);
							System.out.println(n+" Level Approver for Scheme :"+RollBackSchemeName+" Is :"+Approver);
							ds.idClick("ctl00_ContentPlaceHolder2_Chk_Is_RMToRM");
						}else if(n==2){
							Thread.sleep(1000);
							System.out.println(n+" Level Approver for Scheme :"+RollBackSchemeName+" Is :"+Approver);
							ds.idDropDownSelect("ctl00_ContentPlaceHolder2_Ddl_RM_2", Approver);
						}

						// 3nd Level Approver Selection

						if(n==3) {
							Thread.sleep(1000);
							System.out.println(n+" Level Approver for Scheme :"+RollBackSchemeName+" Is :"+Approver);
							ds.idDropDownSelect("ctl00_ContentPlaceHolder2_Ddl_RM_3", Approver);
						}

						// 4th Level Approver Selection

						if(n==4) {
							Thread.sleep(1000);
							System.out.println(n+" Level Approver for Scheme :"+RollBackSchemeName+" Is :"+Approver);
							ds.idDropDownSelect("ctl00_ContentPlaceHolder2_Ddl_RM_4", Approver);
						}

						// 5th Level Approver Selection

						if(n==5) {
							Thread.sleep(1000);
							System.out.println(n+" Level Approver for Scheme :"+RollBackSchemeName+" Is :"+Approver);
							ds.idDropDownSelect("ctl00_ContentPlaceHolder2_Ddl_RM_5", Approver);
						}



					}

					Thread.sleep(2000);
					ds.idClick("ctl00_ContentPlaceHolder2_btnAdd");
					String mess=ds.idGetText("swal2-title");
					if(mess.contains("Successfully")) {
						ds.xClick("//button[normalize-space()='OK']");
					}

					ds.idDropDownSelect("ctl00_ContentPlaceHolder2_DdlSchemeDetails", "Claim");
					ds.idClick("ctl00_ContentPlaceHolder2_btnsearch_Loan");
					Thread.sleep(1000);

					break;

				}
			}

		}
	}


	@Test(dependsOnMethods = "Claim_Existing_Schemes_Updation", priority = 7)
	public static void Creating_the_New_Claim_Details_Scheme() throws Exception {
		DriverSetup ds= new DriverSetup();
		ClaimExcelFIleHandler ex= new ClaimExcelFIleHandler();
		ex.ClaimAdminFileOpen();
		Sheet Claim_Scheme_Creation=ex.ClaimAdminGetSheet("Claim Scheme Creation");

		ds.ImpWait(10);

		if(!ds.idDisDrp("ctl00_ContentPlaceHolder2_DdlSchemeDetails").equalsIgnoreCase("Claim")) {
			ds.idDropDownSelect("ctl00_ContentPlaceHolder2_DdlSchemeDetails", "Claim");
			ds.idClick("ctl00_ContentPlaceHolder2_btnsearch_Loan");
			Thread.sleep(1000);
		}

		int Total_Claim_Details_List = driver.findElements(By.xpath("//table[@id='tblrp']/tbody/tr")).size()-1;
		ArrayList<String> Claim_Details_Existing_Schemes_List = new ArrayList<>();

		for(int i=1;i<=Total_Claim_Details_List;i++) {
			Claim_Details_Existing_Schemes_List.add(ds.XpGetText("//table[@id='tblrp']/tbody/tr["+(i+1)+"]/td[2]"));
		}
		System.out.println("Total Schemes in Claim Details Page: "+Claim_Details_Existing_Schemes_List);



		//		Existing_Schemes
		//		Schemes_List_From_Excel
		//		Claim_Details_Existing_Schemes_List

		Collections.sort(Existing_Schemes);
		Collections.sort(Schemes_List_From_Excel);


		List<String> CreateNewClaimScheme = Schemes_List_From_Excel.stream().filter(Data -> !Claim_Details_Existing_Schemes_List.contains(Data))
				.collect(Collectors.toList());
		System.out.println("Create New Claim Schemes List: "+CreateNewClaimScheme);

		//>>>>>>>>>>>>>>>>>>>>>>> Code for Creating New Claim Schemes <<<<<<<<<<<<<<<<<<<<<<<//
		int Total_Claims=(int)Claim_Scheme_Creation.getRow(0).getCell(1).getNumericCellValue();
		int CreateNewClaimSchemeCount =  CreateNewClaimScheme.size();
		for(int j=0; j<CreateNewClaimSchemeCount;j++) {
			String ScName=CreateNewClaimScheme.get(j);
			Claim_Scheme_Creation= ex.ClaimAdminGetSheet("Claim Scheme Creation");

			for(int k=1;k<=Total_Claims*2;k+=2) {
				String ScNameInExcel=Claim_Scheme_Creation.getRow(1).getCell(k).getStringCellValue();

				if(ScName.equalsIgnoreCase(ScNameInExcel)) {
					System.err.println("Creating Scheme :"+ScName);
					ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");
					ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlSchemetype", "Claim");
					Thread.sleep(2000);
					ds.idDropDownSelect("ctl00_ContentPlaceHolder2_Ddl_Leave_Scheme", ScName);

					//Code for Storing the Allocated Claim details from Excel
					int totalGivenCount=(int)Claim_Scheme_Creation.getRow(8).getCell(k).getNumericCellValue();
					int totalrowsinexcell=Claim_Scheme_Creation.getLastRowNum();
					int presentCount=0;
					List<String> ClaimsList= new ArrayList<>();

					for(int m=1;m<=totalrowsinexcell;m++) {
						int row=m+9;

						try {
							boolean status= Claim_Scheme_Creation.getRow(row).getCell(k).getBooleanCellValue();
							if(status) {
								String ClName= Claim_Scheme_Creation.getRow(row).getCell(k-1).getStringCellValue();
								if (ClName.length() > 50) {
									ClName = ClName.substring(0, 50);
								}
								if (ClName.endsWith(" ")) {
									ClName = ClName.substring(0, ClName.length() - 1);
								}
								ClaimsList.add(ClName);
								presentCount++;
								if(presentCount==totalGivenCount) {
									break;
								}
							}
						} catch (Exception e) {
							break;
						}
					}
					System.out.println("Total Claims List from Excel Sheet :"+ClaimsList + " And Count is: "+ClaimsList.size());
					System.out.println("Total Claims Count is: "+ClaimsList.size());
					// Selecting the Claims in Scheme details
					int totalClaimsCountInTable=driver.findElements(By.xpath("//table[@id='Table6']/tbody/tr")).size()-1;
					int totalSelectedClaims=0;
					for(int l=1;l<totalClaimsCountInTable;l++) {

						String cNameInTable=ds.XpGetText("//table[@id='Table6']/tbody/tr["+(l+1)+"]/td[2]");

						if(ClaimsList.contains(cNameInTable)) {
							ds.xClick("//table[@id='Table6']/tbody/tr["+(l+1)+"]/td[1]/input");
							totalSelectedClaims++;
							if(totalSelectedClaims==ClaimsList.size()) {
								break;
							}
						}

					}
					System.out.println("Total Selected Claims: "+ totalSelectedClaims);

					int TotalApprovalLevels=(int)Claim_Scheme_Creation.getRow(2).getCell(k).getNumericCellValue();

					System.out.println("Total Levels Of Approvers for Scheme :"+ScName+" Is :"+TotalApprovalLevels);

					for(int n=1;n<=TotalApprovalLevels;n++) {
						String Approver=Claim_Scheme_Creation.getRow(2+n).getCell(k).getStringCellValue();

						// 1st Level Approver Selection
						if(n==1 && Approver.equalsIgnoreCase("Reporting Manager")) {
							System.out.println(n+" Level Approver for Scheme :"+ScName+" Is :"+Approver);
							ds.idClick("ctl00_ContentPlaceHolder2_Chk_RM");
						}else if(n==1){
							System.out.println(n+" Level Approver for Scheme :"+ScName+" Is :"+Approver);
							ds.idDropDownSelect("ctl00_ContentPlaceHolder2_Ddl_RM_1", Approver);
						}



						// 2nd Level Approver Selection

						if(n==2 && Approver.equalsIgnoreCase("Branch Manager")) {
							Thread.sleep(2500);
							System.out.println(n+" Level Approver for Scheme :"+ScName+" Is :"+Approver);
							ds.idClick("ctl00_ContentPlaceHolder2_Chk_BM_1");
						}else if(n==2 && Approver.equalsIgnoreCase("Reporting To Reporting Manager")) {
							Thread.sleep(2500);
							System.out.println(n+" Level Approver for Scheme :"+ScName+" Is :"+Approver);
							ds.idClick("ctl00_ContentPlaceHolder2_Chk_Is_RMToRM");
						}else if(n==2){
							Thread.sleep(2500);
							System.out.println(n+" Level Approver for Scheme :"+ScName+" Is :"+Approver);
							ds.idDropDownSelect("ctl00_ContentPlaceHolder2_Ddl_RM_2", Approver);
						}

						// 3nd Level Approver Selection

						if(n==3) {
							Thread.sleep(2500);
							System.out.println(n+" Level Approver for Scheme :"+ScName+" Is :"+Approver);
							ds.idDropDownSelect("ctl00_ContentPlaceHolder2_Ddl_RM_3", Approver);
						}

						// 4th Level Approver Selection

						if(n==4) {
							Thread.sleep(2500);
							System.out.println(n+" Level Approver for Scheme :"+ScName+" Is :"+Approver);
							ds.idDropDownSelect("ctl00_ContentPlaceHolder2_Ddl_RM_4", Approver);
						}

						// 5th Level Approver Selection

						if(n==5) {
							Thread.sleep(2500);
							System.out.println(n+" Level Approver for Scheme :"+ScName+" Is :"+Approver);
							ds.idDropDownSelect("ctl00_ContentPlaceHolder2_Ddl_RM_5", Approver);
						}



					}

					Thread.sleep(2000);
					ds.idClick("ctl00_ContentPlaceHolder2_btnAdd");
					String mess=ds.idGetText("swal2-title");
					if(mess.contains("Successfully")) {
						ds.xClick("//button[normalize-space()='OK']");
					}




					break;
				}



			}


		}
		ex.ClaimAdminFileWrite();

	}


	@Test(dependsOnMethods = "Claim_Admin_Login")
	public static void Claim_Applicant_User_Details() throws Exception {
		DriverSetup ds= new DriverSetup();
		ClaimExcelFIleHandler ex= new ClaimExcelFIleHandler();
		ex.ClaimApplicationFileOpen();
		Sheet Application_User_Details=ex.ClaimApplicationGetSheet("Application_User_Details");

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

		for(int i=1;i<=driver.findElements(By.xpath("//table[@id='tblrp']/tbody/tr")).size()-1;i++) {

			String tableEmpId=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+(i+1)+"]/td[3]");
			if(tableEmpId.equalsIgnoreCase(empID)) {
				ds.xClick("//table[@id='tblrp']/tbody/tr["+(i+1)+"]/td[3]/a");
				userFound=true;
				if(userFound) {

					String Initial = ds.idDisDrp("ctl00_ContentPlaceHolder2_ddlinitial");

					String FirstName="";
					String MiddleName="";
					String ThirdName="";

					FirstName=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtF_Name","Value");
					MiddleName=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtS_Name","Value");
					ThirdName=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtT_Name","Value");
					if(MiddleName==(null)) {MiddleName="";}
					if(ThirdName==(null)) {ThirdName="";}

					String UserName=(Initial+" "+FirstName+" "+MiddleName+" "+ThirdName).trim();
					String BranchName= ds.idDisDrp("ctl00_ContentPlaceHolder2_ddlBranch");
					String Grade= ds.idDisDrp("ctl00_ContentPlaceHolder2_ddlGrade");
					String DateOfJoining= ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_wucdatejoining","Value");
					String Band= ds.idDisDrp("ctl00_ContentPlaceHolder2_ddlBand");
					String Shift= ds.idDisDrp("ctl00_ContentPlaceHolder2_ddlshift");
					String Department= ds.idDisDrp("ctl00_ContentPlaceHolder2_ddlJdept");
					String Designation= ds.idDisDrp("ctl00_ContentPlaceHolder2_ddlJDesig");
					String EmpType= ds.idDisDrp("ctl00_ContentPlaceHolder2_ddlJtype");
					String Category= ds.idDisDrp("ctl00_ContentPlaceHolder2_ddlCategory");
					String ReportingManager= ds.idDisDrp("ctl00_ContentPlaceHolder2_ddlEmp");
					String CTC= ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtCTC","Value");
					String GrossSalary= ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtgross","Value");
					String BasicSalary= ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtBsalary","Value");
					String SubBranch= ds.idDisDrp("ctl00_ContentPlaceHolder2_ddlsubBranch");
					String DateOfBirth= ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtdob","Value");
					String Gender = ds.idDisDrp("ctl00_ContentPlaceHolder2_ddlPer_Gender");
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
					ex.ClaimApplicationFileWrite();
					ds.idClick("ctl00_LinkButton1");
					i=driver.findElements(By.xpath("//table[@id='tblrp']/tbody/tr")).size()+12;
					break;
				}
			}
		}




	}


	//@Test(dependsOnMethods = "Claim_Applicant_User_Details")
	@Test(dependsOnMethods = "Creating_the_New_Claim_Details_Scheme",priority = 1)
	public static void Claim_Schemes_Assign_To_User() throws Exception {
		DriverSetup ds= new DriverSetup();
		ClaimExcelFIleHandler ex= new ClaimExcelFIleHandler();
		ex.ClaimApplicationFileOpen();
		Sheet Application_User_Details=ex.ClaimApplicationGetSheet("Application_User_Details");

		ex.ClaimAdminFileOpen();
		Sheet Claim_Scheme_Creation=ex.ClaimAdminGetSheet("Claim Scheme Creation");
		ds.ImpWait(10);

		ds.xClick("//span[normalize-space()='Employee']");
		ds.xClick("//span[normalize-space()='Privileges/Scheme Assign']");
		ds.xClick("//span[normalize-space()='Employee Schemes']");

		///////////////// Collecting Already Existing Claim Schemes For Roll Back Later /////////
		{
			ds.idClickable(5,"ctl00_ContentPlaceHolder2_btn_head_add");
			ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddltype_search", "Claim");
			ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlEmpMain", Application_User_Details.getRow(1).getCell(1).getStringCellValue().split("@")[0]);
			ds.idClick("ctl00_ContentPlaceHolder2_btn_go");

			Thread.sleep(3000);
			int totalRecords=driver.findElements(By.xpath("//table[@id='tblrp']/tbody/tr")).size()-2;
			for(int i=1;i<=totalRecords;i++) {

				String SchemeName=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+(i+1)+"]/td[4]");
				String EffDate=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+(i+1)+"]/td[5]");
				Existing_Allocated_Employee_Claim_Schemes_WithDates.put(SchemeName,EffDate);
			}
			Application_User_Details.getRow(8).createCell(1).setCellValue(Existing_Allocated_Employee_Claim_Schemes_WithDates.toString().replace("{", "").replace("}", ""));

			System.out.println("Old Existing Claims ;"+Existing_Allocated_Employee_Claim_Schemes_WithDates);

			try {

				ds.idClick("ctl00_ContentPlaceHolder2_rpEmpPrivilege_ctl00_chkselectall");
				ds.idClick("ctl00_ContentPlaceHolder2_btn_delete");
				try {
					ds.acceptAlert();
				} catch (Exception e) {
				}
				ds.xClick("//button[normalize-space()='OK']");
			} catch (Exception e) {
			}
		}
		///////////// Allocating new Schemes with New Effective date //////////////////////
		Date EffecDateForSchemes= Application_User_Details.getRow(6).getCell(1).getDateCellValue();
		String EffectiveDateForSchemes=ds.DateToString(EffecDateForSchemes);

		int Total_Claims=(int)Claim_Scheme_Creation.getRow(0).getCell(1).getNumericCellValue();
		for(int j=1;j<=Total_Claims*2;j+=2) {
			String Claim_Name=Claim_Scheme_Creation.getRow(1).getCell(j).getStringCellValue();
			Schemes_List_From_Excel.add(Claim_Name);
		}

		for (String element : Schemes_List_From_Excel) {
			ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");

			driver.findElement(By.id("ctl00_ContentPlaceHolder2_WucFromDate")).clear();
			Thread.sleep(1000);
			driver.findElement(By.id("ctl00_ContentPlaceHolder2_WucFromDate")).sendKeys(Keys.ARROW_UP,EffectiveDateForSchemes.replace("/", ""));



			//ds.idSendkeys("ctl00_ContentPlaceHolder2_WucFromDate",EffectiveDateForSchemes);

			ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlType", "Claim");
			Thread.sleep(800);
			ds.idClickable(5, "ctl00_ContentPlaceHolder2_ddlScheme");
			ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlScheme", element);
			ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlEmp", Application_User_Details.getRow(1).getCell(1).getStringCellValue().split("@")[0]);
			ds.idClick("ctl00_ContentPlaceHolder2_btnAdd_Search");
			ds.idClick("ctl00_ContentPlaceHolder2_chkSelectAll1");
			ds.idClick("ctl00_ContentPlaceHolder2_btnAdd");

			if(ds.XpGetText("//h2[@id='swal2-title']").equalsIgnoreCase("Records Saved Successfully.")) {
				ds.xClick("//button[normalize-space()='OK']");
				ds.idClickable(5,"ctl00_ContentPlaceHolder2_btn_head_add");
			}


		}
		String EmpID=Application_User_Details.getRow(1).getCell(1).getStringCellValue().split("@")[0];
		ds.idClickable(5,"ctl00_ContentPlaceHolder2_btn_head_add");
		ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddltype_search", "Claim");
		ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlEmpMain", EmpID);
		ds.idClick("ctl00_ContentPlaceHolder2_btn_go");

		List<String> SchemesList= new ArrayList<>();
		Thread.sleep(2000);
		int totalRecords=driver.findElements(By.xpath("//table[@id='tblrp']/tbody/tr")).size()-2;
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
						Application_User_Details.getRow(7).createCell(1).setCellValue(Schemes_List_From_Excel.toString().replace("[", "").replace("]", ""));
						Assert.assertTrue(true);
						break;
					}
				}
			}else {
				ds.makeRed("xpath", ("//table[@id='tblrp']/tbody/tr["+(i+1)+"]/td[2]"));
				filterPic=true;
			}
		}
		ex.ClaimApplicationFileWrite();
		if(filterPic) {
			ds.TakeScreenshotOnImage("Employee Scheme Search Filter is not Working ");
		}

	}


	@Test(dependsOnMethods = "Claim_Schemes_Assign_To_User")
	public static void Claim_Currency_Exchage_Rates() throws Exception {
		DriverSetup ds= new DriverSetup();
		ClaimExcelFIleHandler ex= new ClaimExcelFIleHandler();
		ex.ClaimAdminFileOpen();
		ex.ClaimApplicationFileOpen();
		Sheet Admin_User_Details=ex.ClaimAdminGetSheet("User_Details");
		Sheet Currency_and_Conversion_Rate=ex.ClaimApplicationGetSheet("Currency_and_Conversion_Rate");
		ds.ImpWait(10);
		//	ds.idClick("ctl00_LinkButton1");

		ds.xClick("//span[normalize-space()='Masters']");
		ds.xClick("//span[normalize-space()='Company Structure']");
		ds.xClick("//span[normalize-space()='Currency Master']");

		int CurrencyNameCell=0;
		int SubNameCell=1;
		int RateCell=2;
		int MajorCell=3;
		int SymbolCell=4;

		List <String> CurrencyNames= new ArrayList<>();
		List <String> NonMajorCurrency= new ArrayList<>();

		List <String> SubName=new ArrayList<>();
		List <String> Rate=new ArrayList<>();
		List <String> Major=new ArrayList<>();
		List <String> Symbol=new ArrayList<>();

		int totalCurencyMasterRecords=(int)Admin_User_Details.getRow(5).getCell(1).getNumericCellValue();

		for(int i=1;i<=totalCurencyMasterRecords;i++) {
			try {
				CurrencyNames.add(Admin_User_Details.getRow(6+i).getCell(CurrencyNameCell).getStringCellValue());
				SubName.add(Admin_User_Details.getRow(6+i).getCell(SubNameCell).getStringCellValue());
				Rate.add(String.valueOf(Admin_User_Details.getRow(6+i).getCell(RateCell).getNumericCellValue()));
				Major.add(Admin_User_Details.getRow(6+i).getCell(MajorCell).getStringCellValue());
				Symbol.add(Admin_User_Details.getRow(6+i).getCell(SymbolCell).getStringCellValue());

			} catch (Exception e) {
				break;
			}
		}

		List <String> CurrencyNamesInTable= new ArrayList<>();
		int totalRecordsInCurrencyMasterTable=driver.findElements(By.xpath("//table[@id='tblrp']/tbody/tr")).size()-1;
		for(int i=1;i<=totalRecordsInCurrencyMasterTable;i++) {
			CurrencyNamesInTable.add(ds.XpGetText("//table[@id='tblrp']/tbody/tr["+i+"]/td[2]/a"));
		}

		List<String> CreatingCurrency = CurrencyNames.stream().filter(Data -> !CurrencyNamesInTable.contains(Data))
				.collect(Collectors.toList());

		if(CreatingCurrency.size()>0) {
			for(int i=0;i<CreatingCurrency.size();i++) {
				ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");

				ds.idSendFile("ctl00_ContentPlaceHolder2_txtCurrName", CurrencyNames.get(i));
				ds.idSendFile("ctl00_ContentPlaceHolder2_txtCurrsubname", SubName.get(i));
				ds.idSendFile("ctl00_ContentPlaceHolder2_txtCurrRate", Rate.get(i));
				ds.idSendFile("ctl00_ContentPlaceHolder2_txtCurrSymbol", Symbol.get(i));
				if(Major.get(i).contains("y") || Major.get(i).contains("Y")) {
					ds.idClick("ctl00_ContentPlaceHolder2_chkIsmajor");

				}else {
					NonMajorCurrency.add(CurrencyNames.get(i));
				}

				ds.idClick("ctl00_ContentPlaceHolder2_lnkback");

				ds.idClickable(5, "ctl00_ContentPlaceHolder2_btn_head_add");

			}
		}

		ds.xClick("//span[normalize-space()='Masters']");
		ds.xClick("//span[normalize-space()='Company Structure']");
		ds.xClick("//span[normalize-space()='Currency Conversion']");


		int CurrencyNameConversionCell=8;
		int ForDateCell=9;
		int RateConversionCell=10;
		int SymbolConversionCell=11;

		List <String> CurrencyNamesConversion= new ArrayList<>();
		List <Date> ForDateConversion=new ArrayList<>();
		List <String> RateConversion=new ArrayList<>();
		List <String> SymbolConversion=new ArrayList<>();

		int totalCurencyConversionMasterRecords=(int)Admin_User_Details.getRow(5).getCell(9).getNumericCellValue();

		for(int i=1;i<=totalCurencyConversionMasterRecords;i++) {
			try {
				CurrencyNamesConversion.add(Admin_User_Details.getRow(6+i).getCell(CurrencyNameConversionCell).getStringCellValue());
				ForDateConversion.add(Admin_User_Details.getRow(6+i).getCell(ForDateCell).getDateCellValue());
				RateConversion.add(String.valueOf(Admin_User_Details.getRow(6+i).getCell(RateConversionCell).getNumericCellValue()));
				SymbolConversion.add(Admin_User_Details.getRow(6+i).getCell(SymbolConversionCell).getStringCellValue());

			} catch (Exception e) {
				break;
			}
		}

		// Removing Major as Yes Currencies in the list



		List <String> CurrencyConversionNamesInTable= new ArrayList<>();
		int totalRecordsInCurrencyConversionMasterTable=driver.findElements(By.xpath("//table[@id='tblrp']/tbody/tr")).size()-1;
		for(int i=1;i<=totalRecordsInCurrencyConversionMasterTable;i++) {
			CurrencyConversionNamesInTable.add(ds.XpGetText("//table[@id='tblrp']/tbody/tr["+i+"]/td[2]/a"));
		}



		List<String> CreatingCurrencyConversion = CurrencyNamesConversion.stream().filter(Data -> !CurrencyConversionNamesInTable.contains(Data))
				.collect(Collectors.toList());

		if(NonMajorCurrency.size()>0) {
			for(int i=0;i<CreatingCurrencyConversion.size();i++) {

				// Creating only non major Currency masters
				if(NonMajorCurrency.contains(CreatingCurrencyConversion.get(i))) {
					ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");

					ds.idSelectDate("ctl00_ContentPlaceHolder2_WucToDate", ForDateConversion.get(i));
					ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlcurrname", CreatingCurrencyConversion.get(i));
					ds.idSendkeys("ctl00_ContentPlaceHolder2_txtCurrRate", RateConversion.get(i));


					ds.idClick("ctl00_ContentPlaceHolder2_btnAdd");
					ds.xClick("//button[normalize-space()='OK']");

					ds.idClickable(5, "ctl00_ContentPlaceHolder2_btn_head_add");

				}

			}
		}

		totalRecordsInCurrencyConversionMasterTable=driver.findElements(By.xpath("//table[@id='tblrp']/tbody/tr")).size()-1;
		for(int i=1;i<=totalRecordsInCurrencyConversionMasterTable;i++) {
			String curencyname=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+i+"]/td[5]");
			String rate=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+i+"]/td[4]");

			Currency_and_Conversion_Rate.getRow(i+1).createCell(0).setCellValue(curencyname);
			Currency_and_Conversion_Rate.getRow(i+1).createCell(1).setCellValue(rate);

		}


		ex.ClaimApplicationFileWrite();
		ex.ClaimAdminFileWrite();





	}


	@Test(dependsOnMethods = "Claim_Currency_Exchage_Rates")
	public static void Admin_Logout() {
		DriverSetup ds = new DriverSetup();

		ds.AdminLogOut();
	}


}
