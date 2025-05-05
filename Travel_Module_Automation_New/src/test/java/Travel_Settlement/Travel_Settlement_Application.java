package Travel_Settlement;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.apache.poi.ss.usermodel.Sheet;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import BaseSetup.DriverSetup;
import CommonClasses.ExcelFIleHandler;

public class Travel_Settlement_Application {

	static WebDriver driver = DriverSetup.driver;
	static String ApplicantGrade="";
	static String ApplicantDesignation="";
	static List<Integer> Travel_Settlement_IDs = new ArrayList<>();


	public static void Applicant_Login() throws Exception {
		DriverSetup ds = new DriverSetup();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		ExcelFIleHandler af = new ExcelFIleHandler();
		af.TravelApplicationFileOpen();
		Sheet ud = af.TravelApplicationGetSheet("User_Details");

		String userName = ud.getRow(0).getCell(1).getStringCellValue();
		String url = ud.getRow(1).getCell(1).getStringCellValue();

		driver.get(url);

		try {
			driver.findElement(By.id("txtusename")).sendKeys(userName);
			driver.findElement(By.id("txtpassword")).sendKeys("ultimatixh4m5#");
			driver.findElement(By.id("btnlogin")).click();
		} catch (Exception e) {
			driver.navigate().refresh();
			driver.findElement(By.id("txtusename")).sendKeys(userName);
			driver.findElement(By.id("txtpassword")).sendKeys("ultimatixh4m5#");
			driver.findElement(By.id("btnlogin")).click();
		}

		try {
			ds.idClick("ctl00_lbtnEss");
		} catch (Exception e) {
		}


	}


	public static void Travel_Settlement_Menu() throws Exception {
		DriverSetup ds = new DriverSetup();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		ds.xClick("//a[@role='button']");
		ds.xClick("//span[normalize-space()='Travel Details']");
		ds.xClick("//span[normalize-space()='Travel Settlement Application']");
	}


	public static void Travel_Application_ID_Selection() throws Exception {
		DriverSetup ds = new DriverSetup();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		ExcelFIleHandler af = new ExcelFIleHandler();
		af.TravelApplicationFileOpen();
		Sheet ud = af.TravelApplicationGetSheet("User_Details");



		List<WebElement> ExistingtravelApplications = driver
				.findElements(By.xpath("//table[@id='tblrp']/tbody/tr/td[2]"));
		for (WebElement e : ExistingtravelApplications) {

			int travelIDs = Integer.valueOf(e.getText());
			Travel_Settlement_IDs.add(travelIDs);
			Collections.sort(Travel_Settlement_IDs);
		}

		System.out.println("Old Travel List Application codes are : "+ Travel_Settlement_IDs);



		String Expected_Travel_Application_ID= ud.getRow(12).getCell(1).getStringCellValue();

		ds.xClick("//label[normalize-space()='Travel List']");
		try {
			ds.idClick("ctl00_ContentPlaceHolder3_btnshow_all");

		} catch (Exception e) {	}

		int totalTravelRecordsInTravelApproverSide = driver
				.findElements(By.xpath("//table[@id='tblrp']/tbody/tr/td[2]")).size();

		for (int i = 1; i <= totalTravelRecordsInTravelApproverSide; i++) {

			String applicationID = ds.XpGetText("//table[@id='tblrp']/tbody/tr[" + i + "]/td[2]");
			if (applicationID.equalsIgnoreCase(Expected_Travel_Application_ID)) {
				ds.idClick("//table[@id='tblrp']/tbody/tr[" + i + "]/td[2]/a");
				break;
			} else if (i == totalTravelRecordsInTravelApproverSide) {

				System.out.println("Travel Application " + Expected_Travel_Application_ID + " is not Found");
				Assert.assertTrue(false);

			}
		}


	}


	public static void Travel_Settlement_Application_User_Data_Validation() throws Exception {

		DriverSetup ds = new DriverSetup();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		SoftAssert softAssert = new SoftAssert();


		ExcelFIleHandler af = new ExcelFIleHandler();
		af.TravelApplicationFileOpen();
		af.TravelSettlementApplicationFileOpen();
		Sheet tr = af.TravelApplicationGetSheet("User_Details");
		Sheet tsud = af.TravelApplicationGetSheet("Settlement_User_Details");


		// Storing the user data
		String EmployeeName = ds.idGetText("ctl00_ContentPlaceHolder3_Txt_Emp_Name");
		String BranchName = ds.idGetText("ctl00_ContentPlaceHolder3_lblBranchName");
		String SubBranch = ds.idGetText("ctl00_ContentPlaceHolder3_lblSubBranchName");
		String Designation = ds.idGetText("ctl00_ContentPlaceHolder3_lblDesigName");
		String Department = ds.idGetText("ctl00_ContentPlaceHolder3_lblDeptName");
		String Grade = ds.idGetText("ctl00_ContentPlaceHolder3_lblGradeName");
		String EmpType = ds.idGetText("ctl00_ContentPlaceHolder3_lblTypeName");
		String BussSegment = ds.idGetText("ctl00_ContentPlaceHolder3_lblSegmentName");
		String VerticalName = ds.idGetText("ctl00_ContentPlaceHolder3_lblVerticalName");
		String SubVerticalName = ds.idGetText("ctl00_ContentPlaceHolder3_lblSubVerticalName");
		String Category = ds.idGetText("ctl00_ContentPlaceHolder3_lblCatName");
		String Band = ds.idGetText("ctl00_ContentPlaceHolder3_lblBandName");
		String Application_Approval_date = ds.idGetText("ctl00_ContentPlaceHolder3_txtdate");

		ApplicantDesignation =Designation;
		ApplicantGrade=Grade;

		int empRow = 4;

		String ExpectedEmployeeName = tr.getRow(empRow).getCell(0).getStringCellValue();
		String ExpectedBranch = tr.getRow(empRow).getCell(1).getStringCellValue();
		String ExpectedSubBranch = tr.getRow(empRow).getCell(2).getStringCellValue();
		String ExpectedDesignation = tr.getRow(empRow).getCell(3).getStringCellValue();
		String ExpectedDepartment = tr.getRow(empRow).getCell(4).getStringCellValue();
		String ExpectedGrade = tr.getRow(empRow).getCell(5).getStringCellValue();
		String ExpectedEmployeeType = tr.getRow(empRow).getCell(6).getStringCellValue();
		String ExpectedBusinessSegment = tr.getRow(empRow).getCell(7).getStringCellValue();
		String ExpectedVertical = tr.getRow(empRow).getCell(8).getStringCellValue();
		String ExpectedSubVertical = tr.getRow(empRow).getCell(9).getStringCellValue();
		String ExpectedCategory = tr.getRow(empRow).getCell(10).getStringCellValue();
		String ExpectedBand = tr.getRow(empRow).getCell(11).getStringCellValue();



		if(ExpectedEmployeeName.contains(EmployeeName)) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_Txt_Emp_Name");
		}else {
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_Txt_Emp_Name");
			softAssert.assertTrue(false);
		}


		if(ExpectedBranch.equalsIgnoreCase(BranchName)) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblBranchName");
		}else {
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblBranchName");
			softAssert.assertTrue(false);
		}


		if(ExpectedSubBranch.equalsIgnoreCase(SubBranch)) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblSubBranchName");
		}else {
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblSubBranchName");
			softAssert.assertTrue(false);
		}

		if(ExpectedDesignation.equalsIgnoreCase(Designation)) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblDesigName");
		}else {
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblDesigName");
			softAssert.assertTrue(false);
		}


		if(ExpectedDepartment.equalsIgnoreCase(Department)) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblDeptName");
		}else {
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblDeptName");
			softAssert.assertTrue(false);
		}


		if(ExpectedGrade.equalsIgnoreCase(Grade)) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblGradeName");
		}else {
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblGradeName");
			softAssert.assertTrue(false);
		}


		if(ExpectedEmployeeType.equalsIgnoreCase(EmpType)) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblTypeName");
		}else {
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblTypeName");
			softAssert.assertTrue(false);
		}


		if(ExpectedBusinessSegment.equalsIgnoreCase(BussSegment)) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblSegmentName");
		}else {
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblSegmentName");
			softAssert.assertTrue(false);
		}


		if(ExpectedVertical.equalsIgnoreCase(VerticalName)) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblVerticalName");
		}else {
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblVerticalName");
			softAssert.assertTrue(false);
		}



		if(ExpectedSubVertical.equalsIgnoreCase(SubVerticalName)) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblSubVerticalName");
		}else {
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblSubVerticalName");
			softAssert.assertTrue(false);
		}


		if(ExpectedCategory.equalsIgnoreCase(Category)) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblCatName");
		}else {
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblCatName");
			softAssert.assertTrue(false);
		}


		if(ExpectedBand.equalsIgnoreCase(Band)) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder3_lblBandName");
		}else {
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_lblBandName");
			softAssert.assertTrue(false);
		}


		tsud.createRow(empRow);

		tsud.getRow(empRow).createCell(0).setCellValue(EmployeeName);
		tsud.getRow(empRow).createCell(1).setCellValue(BranchName);
		tsud.getRow(empRow).createCell(2).setCellValue(SubBranch);
		tsud.getRow(empRow).createCell(3).setCellValue(Designation);
		tsud.getRow(empRow).createCell(4).setCellValue(Department);
		tsud.getRow(empRow).createCell(5).setCellValue(Grade);
		tsud.getRow(empRow).createCell(6).setCellValue(EmpType);
		tsud.getRow(empRow).createCell(7).setCellValue(BussSegment);
		tsud.getRow(empRow).createCell(8).setCellValue(VerticalName);
		tsud.getRow(empRow).createCell(9).setCellValue(SubVerticalName);
		tsud.getRow(empRow).createCell(10).setCellValue(Category);
		tsud.getRow(empRow).createCell(11).setCellValue(Band);
		tsud.getRow(empRow).createCell(13).setCellValue(Application_Approval_date);


		af.TravelApplicationFileWrite();
		af.TravelSettlementApplicationFileWrite();
		af.TravelSettlementApplicationFileClose();
		af.TravelApplicationFileClose();


	}


	public static void Travel_Settlement_Application_Expenses_Eligible_Validation() throws Exception {

		DriverSetup ds = new DriverSetup();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		SoftAssert softAssert = new SoftAssert();


		ExcelFIleHandler af = new ExcelFIleHandler();
		af.AdminFileOpen();
		Sheet ExpenseTypeMaster = af.AdminGetSheet("Expense Type Master");


		ds.idClick("ctl00_ContentPlaceHolder3_Grv_Other_ctl03_Drp_Expense_type"); // clicks on the Expense dropdown to get the expense details from dropdoqwn

		WebElement UserSideDisplayedExpenses=driver.findElement(By.id("ctl00_ContentPlaceHolder3_Grv_Other_ctl03_Drp_Expense_type"));
		Select drp= new Select(UserSideDisplayedExpenses);
		List<WebElement> expenseOptions=	drp.getOptions();

		int totalDisplayedExpenses=expenseOptions.size();
		int totalExpensesInAdmin=ExpenseTypeMaster.getLastRowNum()-1; // Getting total expenses from the admin side

		for(int i=1; i<=totalDisplayedExpenses;i++) {  // Loop stated for the user side expense details
			String ExpenseNameFromSettlementApplication = expenseOptions.get(i).toString();  // Extracting the 1 by 1 expenses

			for(int j=1; j<=totalExpensesInAdmin; j++) {  // loop for sheet side expense that match with user taken expense

				int ExpenseTypeCell=0;
				int ActiveCell=0;
				int Grade_DesignationCell=0;

				String ExpenseNameInAdminSheet= ExpenseTypeMaster.getRow(j).getCell(0).getStringCellValue();  // getting the expense one by one from the admin sheet
				if(ExpenseNameFromSettlementApplication.equalsIgnoreCase(ExpenseNameInAdminSheet)) {		// Going into the Matched Expense data sheet in the admin file

					String ExpenseDataSheetName = ExpenseTypeMaster.getRow(j).getCell(14).getStringCellValue();
					Sheet expenseDetails=af.AdminGetSheet(ExpenseDataSheetName);
					int lastRow= expenseDetails.getLastRowNum()-1;

					// Validating where the Expense is active and assigned to the applicant's Grade/Designation
					if(ExpenseDataSheetName.equalsIgnoreCase("Grade Wise KM Rate")) {
						ExpenseTypeCell=0;
						ActiveCell=1;
						Grade_DesignationCell=2;

						for(int k=1; k<=lastRow;k++) {

							String expenseName=expenseDetails.getRow(k).getCell(ExpenseTypeCell).getStringCellValue();  // storing the expense from the expense config sheet

							if(expenseName.equalsIgnoreCase(ExpenseNameFromSettlementApplication)) { // comparing the expense name
								boolean ExpenseStatus=expenseDetails.getRow(k).getCell(ActiveCell).getBooleanCellValue(); // Expense status validation (active or inactive)

								if(ExpenseStatus) {
									String Grade= expenseDetails.getRow(k).getCell(Grade_DesignationCell).getStringCellValue();   //  getting the grade if expense if active

									if(Grade.equalsIgnoreCase(ApplicantGrade)) {  // if Grades also matched then making the

										ds.makeGreen("x", "//select[@id='ctl00_ContentPlaceHolder3_Grv_Other_ctl03_Drp_Expense_type']/option["+(i+1)+"]");
										break;
									}else {
										ds.makeRed("x", "//select[@id='ctl00_ContentPlaceHolder3_Grv_Other_ctl03_Drp_Expense_type']/option["+(i+1)+"]");
										softAssert.assertTrue(false);
									}
								}
							}
						}

						break;

					}else if(ExpenseDataSheetName.equalsIgnoreCase("Designation Wise KM Rate")) {
						ExpenseTypeCell=0;
						ActiveCell=1;
						Grade_DesignationCell=2;


						for(int k=1; k<=lastRow;k++) {

							String expenseName=expenseDetails.getRow(k).getCell(ExpenseTypeCell).getStringCellValue();  // storing the expense from the expense config sheet

							if(expenseName.equalsIgnoreCase(ExpenseNameFromSettlementApplication)) { // comparing the expense name
								boolean ExpenseStatus=expenseDetails.getRow(k).getCell(ActiveCell).getBooleanCellValue(); // Expense status validation (active or inactive)

								if(ExpenseStatus) {
									String Grade= expenseDetails.getRow(k).getCell(Grade_DesignationCell).getStringCellValue();   //  getting the grade if expense if active

									if(Grade.equalsIgnoreCase(ApplicantGrade)) {  // if Grades also matched then making the

										ds.makeGreen("x", "//select[@id='ctl00_ContentPlaceHolder3_Grv_Other_ctl03_Drp_Expense_type']/option["+(i+1)+"]");
										break;
									}else {
										ds.makeRed("x", "//select[@id='ctl00_ContentPlaceHolder3_Grv_Other_ctl03_Drp_Expense_type']/option["+(i+1)+"]");
										softAssert.assertTrue(false);
									}
								}
							}
						}

						break;

					}else if(ExpenseDataSheetName.equalsIgnoreCase("Desig City Wise Price Limit")) {
						ExpenseTypeCell=2;
						ActiveCell=1;
						Grade_DesignationCell=3;


						for(int k=1; k<=lastRow;k++) {

							String expenseName=expenseDetails.getRow(k).getCell(ExpenseTypeCell).getStringCellValue();  // storing the expense from the expense config sheet

							if(expenseName.equalsIgnoreCase(ExpenseNameFromSettlementApplication)) { // comparing the expense name
								boolean ExpenseStatus=expenseDetails.getRow(k).getCell(ActiveCell).getBooleanCellValue(); // Expense status validation (active or inactive)

								if(ExpenseStatus) {
									String Grade= expenseDetails.getRow(k).getCell(Grade_DesignationCell).getStringCellValue();   //  getting the grade if expense if active

									if(Grade.equalsIgnoreCase(ApplicantGrade)) {  // if Grades also matched then making the

										ds.makeGreen("x", "//select[@id='ctl00_ContentPlaceHolder3_Grv_Other_ctl03_Drp_Expense_type']/option["+(i+1)+"]");
										break;
									}else {
										ds.makeRed("x", "//select[@id='ctl00_ContentPlaceHolder3_Grv_Other_ctl03_Drp_Expense_type']/option["+(i+1)+"]");
										softAssert.assertTrue(false);
									}
								}
							}
						}

						break;

					}else if(ExpenseDataSheetName.equalsIgnoreCase("Grade City Wise Price Limit")) {
						ExpenseTypeCell=2;
						ActiveCell=1;
						Grade_DesignationCell=3;


						for(int k=1; k<=lastRow;k++) {

							String expenseName=expenseDetails.getRow(k).getCell(ExpenseTypeCell).getStringCellValue();  // storing the expense from the expense config sheet

							if(expenseName.equalsIgnoreCase(ExpenseNameFromSettlementApplication)) { // comparing the expense name
								boolean ExpenseStatus=expenseDetails.getRow(k).getCell(ActiveCell).getBooleanCellValue(); // Expense status validation (active or inactive)

								if(ExpenseStatus) {
									String Grade= expenseDetails.getRow(k).getCell(Grade_DesignationCell).getStringCellValue();   //  getting the grade if expense if active

									if(Grade.equalsIgnoreCase(ApplicantGrade)) {  // if Grades also matched then making the

										ds.makeGreen("x", "//select[@id='ctl00_ContentPlaceHolder3_Grv_Other_ctl03_Drp_Expense_type']/option["+(i+1)+"]");
										break;
									}else {
										ds.makeRed("x", "//select[@id='ctl00_ContentPlaceHolder3_Grv_Other_ctl03_Drp_Expense_type']/option["+(i+1)+"]");
										softAssert.assertTrue(false);
									}
								}
							}
						}

						break;

					}else if(ExpenseDataSheetName.equalsIgnoreCase("Grade Wise Country rates")) {
						ExpenseTypeCell=2;
						ActiveCell=1;
						Grade_DesignationCell=3;


						for(int k=1; k<=lastRow;k++) {

							String expenseName=expenseDetails.getRow(k).getCell(ExpenseTypeCell).getStringCellValue();  // storing the expense from the expense config sheet

							if(expenseName.equalsIgnoreCase(ExpenseNameFromSettlementApplication)) { // comparing the expense name
								boolean ExpenseStatus=expenseDetails.getRow(k).getCell(ActiveCell).getBooleanCellValue(); // Expense status validation (active or inactive)

								if(ExpenseStatus) {
									String Grade= expenseDetails.getRow(k).getCell(Grade_DesignationCell).getStringCellValue();   //  getting the grade if expense if active

									if(Grade.equalsIgnoreCase(ApplicantGrade)) {  // if Grades also matched then making the

										ds.makeGreen("x", "//select[@id='ctl00_ContentPlaceHolder3_Grv_Other_ctl03_Drp_Expense_type']/option["+(i+1)+"]");
										break;
									}else {
										ds.makeRed("x", "//select[@id='ctl00_ContentPlaceHolder3_Grv_Other_ctl03_Drp_Expense_type']/option["+(i+1)+"]");
										softAssert.assertTrue(false);
									}
								}
							}
						}

						break;

					}else if(ExpenseDataSheetName.equalsIgnoreCase("Designation Wise Country rates")) {
						ExpenseTypeCell=2;
						ActiveCell=1;
						Grade_DesignationCell=3;


						for(int k=1; k<=lastRow;k++) {

							String expenseName=expenseDetails.getRow(k).getCell(ExpenseTypeCell).getStringCellValue();  // storing the expense from the expense config sheet

							if(expenseName.equalsIgnoreCase(ExpenseNameFromSettlementApplication)) { // comparing the expense name
								boolean ExpenseStatus=expenseDetails.getRow(k).getCell(ActiveCell).getBooleanCellValue(); // Expense status validation (active or inactive)

								if(ExpenseStatus) {
									String Grade= expenseDetails.getRow(k).getCell(Grade_DesignationCell).getStringCellValue();   //  getting the grade if expense if active

									if(Grade.equalsIgnoreCase(ApplicantGrade)) {  // if Grades also matched then making the

										ds.makeGreen("x", "//select[@id='ctl00_ContentPlaceHolder3_Grv_Other_ctl03_Drp_Expense_type']/option["+(i+1)+"]");
										break;
									}else {
										ds.makeRed("x", "//select[@id='ctl00_ContentPlaceHolder3_Grv_Other_ctl03_Drp_Expense_type']/option["+(i+1)+"]");
										softAssert.assertTrue(false);
									}
								}
							}
						}

						break;

					}else if(ExpenseDataSheetName.equalsIgnoreCase("Grade Wise Country rates-City")) {
						ExpenseTypeCell=0;
						ActiveCell=1;
						Grade_DesignationCell=2;


						for(int k=1; k<=lastRow;k++) {

							String expenseName=expenseDetails.getRow(k).getCell(ExpenseTypeCell).getStringCellValue();  // storing the expense from the expense config sheet

							if(expenseName.equalsIgnoreCase(ExpenseNameFromSettlementApplication)) { // comparing the expense name
								boolean ExpenseStatus=expenseDetails.getRow(k).getCell(ActiveCell).getBooleanCellValue(); // Expense status validation (active or inactive)

								if(ExpenseStatus) {
									String Grade= expenseDetails.getRow(k).getCell(Grade_DesignationCell).getStringCellValue();   //  getting the grade if expense if active

									if(Grade.equalsIgnoreCase(ApplicantGrade)) {  // if Grades also matched then making the

										ds.makeGreen("x", "//select[@id='ctl00_ContentPlaceHolder3_Grv_Other_ctl03_Drp_Expense_type']/option["+(i+1)+"]");
										break;
									}else {
										ds.makeRed("x", "//select[@id='ctl00_ContentPlaceHolder3_Grv_Other_ctl03_Drp_Expense_type']/option["+(i+1)+"]");
										softAssert.assertTrue(false);
									}
								}
							}
						}

						break;

					}

				}

			}

		}
	}


	@SuppressWarnings("unused")
	public static void Travel_Settlement_Application_Expense_Creation() throws Exception {

		DriverSetup ds = new DriverSetup();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		SoftAssert softAssert = new SoftAssert();


		ExcelFIleHandler af = new ExcelFIleHandler();
		af.AdminFileOpen();
		af.TravelSettlementApplicationFileOpen();
		Sheet Travel_Settlement_Application = af.TravelSettlementApplicationGetSheet("Travel_Settlement_Application");
		Sheet ExpenseTypeMaster = af.AdminGetSheet("Expense Type Master");


		boolean Show_From_Time	=false;
		boolean City_Category_Wise	=false;
		boolean Expense_Amount_Grade =false;
		boolean Expense_Amount_Designation =false;
		boolean Add_To_Overlimit =false;
		boolean Pre_Post_Date_disable	=false;
		boolean Fuel_Rate	=false;
		boolean Paid_Percentage =false;
		boolean Display_Travel_Mode	=false;
		boolean GST_Applicable	=false;
		boolean No_of_Days 	=false;
		boolean Guest_Name 	=false;
		String Effective_date = "";
		String SheetName="";




		ds.idClick("ctl00_ContentPlaceHolder3_Grv_Other_ctl03_Drp_Expense_type"); // clicks on the Expense drop down to get the expense details from dropdoqwn

		int Total_Travel_Settlement_Records= (int) Travel_Settlement_Application.getRow(0).getCell(1).getNumericCellValue();


		for(int i=1; i<=Total_Travel_Settlement_Records;i++) {
			String ActualExpenseName= Travel_Settlement_Application.getRow(i+1).getCell(0).getStringCellValue(); // Expense from travel settlement application

			ds.idDropDown("ctl00_ContentPlaceHolder3_Grv_Other_ctl0"+(i+2)+"_Drp_Expense_type",ActualExpenseName);

			int totalExpensesInAdmin = ExpenseTypeMaster.getLastRowNum()-1; // Getting total expenses from the admin side

			for(int j=1; j<totalExpensesInAdmin;j++) {
				String Expected_Expense= ExpenseTypeMaster.getRow(j).getCell(0).getStringCellValue();
				if(Expected_Expense.equalsIgnoreCase(ActualExpenseName)) {

					Show_From_Time	= Travel_Settlement_Application.getRow(j).getCell(1).getBooleanCellValue();
					City_Category_Wise	= Travel_Settlement_Application.getRow(j).getCell(2).getBooleanCellValue();
					Expense_Amount_Grade = Travel_Settlement_Application.getRow(j).getCell(3).getBooleanCellValue();
					Expense_Amount_Designation = Travel_Settlement_Application.getRow(j).getCell(4).getBooleanCellValue();
					Add_To_Overlimit = Travel_Settlement_Application.getRow(j).getCell(5).getBooleanCellValue();
					Pre_Post_Date_disable	= Travel_Settlement_Application.getRow(j).getCell(6).getBooleanCellValue();
					Fuel_Rate	= Travel_Settlement_Application.getRow(j).getCell(7).getBooleanCellValue();
					Paid_Percentage = Travel_Settlement_Application.getRow(j).getCell(8).getBooleanCellValue();
					Display_Travel_Mode	= Travel_Settlement_Application.getRow(j).getCell(9).getBooleanCellValue();
					GST_Applicable	= Travel_Settlement_Application.getRow(j).getCell(10).getBooleanCellValue();
					No_of_Days 	= Travel_Settlement_Application.getRow(j).getCell(11).getBooleanCellValue();
					Guest_Name 	= Travel_Settlement_Application.getRow(j).getCell(12).getBooleanCellValue();
					Effective_date = Travel_Settlement_Application.getRow(j).getCell(13).getStringCellValue();
					SheetName = Travel_Settlement_Application.getRow(j).getCell(14).getStringCellValue();

				}

			}


		}

	}


	public static void Travel_Settlement_Application_Travel_Data_Validation() {

	}

	public static void Travel_Settlement_Application_Other_Details_Data_Validation() {

	}


	public static void Travel_Settlement_Application_Agenda_Details_Validation() {

	}

	public static void Travel_Settlement_Application_Submission_Validation() {

	}


	public static void Travel_Settlement_Application_Entire_Data_Validation() {

	}

	public static void Travel_Settlement_Application_Approvers_Data_Collection() {

	}


	public static void Travel_Settlement_Application_User_Logout() {

	}






}
