package TemplateModule;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.time.Duration;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import BaseSetup.DriverSetup;
import dev.failsafe.internal.util.Assert;


public class Template_Module_Testing {

	public static WebDriver driver=DriverSetup.driver;
	public static String TemplateFile="C:\\Users\\Heli\\Desktop\\Krishna\\AutomationData\\AutoExcelFiles\\Template\\Template_Creation.xlsx";
	public static boolean MobileAllocation=false;
	public static boolean userMobilePrivilege=false;

	@Test(priority = 1)
	public static void MobileModuleAllocation() throws Exception {
		DriverSetup ds= new DriverSetup();
		DriverSetup.ImpWait(15);

		File conf= new File(TemplateFile);
		FileInputStream confis = new FileInputStream(conf);
		Workbook conWB= WorkbookFactory.create(confis);
		Sheet ud= conWB.getSheet("AdminData");


		String URL= ud.getRow(0).getCell(1).getStringCellValue();
		String userName= ud.getRow(1).getCell(1).getStringCellValue();



		//driver.get(URL);


		String st=userName;
		String Domain="";
		String CompanyName="";
		int CompID = 0;


		// Getting the Domain name from the user login
		char[] st1= st.toCharArray();
		for(int a=0; a<st1.length;a++) {
			char text=st1[a];
			if(text=='@') {
				for(int b=a;b<st1.length; b++) {
					Domain=Domain+st1[b];
				}
				break;
			}
		}

		System.out.println("Domain is: "+Domain);


		// Creating the CID link to find the company name and ID
		String cidURL="";
		if(!(URL.contains("?cid=1"))) {
			if(URL.endsWith("/"))
			{	cidURL=URL+"?cid=1";	}
			else{	cidURL=URL+"/?cid=1";	}
		}else {cidURL=URL;}

		driver.get(cidURL);


		ds.idClick("lnkCompanyList");

		int totalComp=Integer.parseInt(ds.idGetText("lbltotalcmp"));

		for(int com=1;com<=totalComp;com++) {

			String loginDomain= ds.XpGetText("//table[@id='tblrp']//tbody["+com+"]//tr[1]/td[3]");
			if(loginDomain.contains(Domain)) {

				CompanyName= ds.XpGetText("//table[@id='tblrp']//tbody["+com+"]//tr[1]/td[2]");
				CompID=Integer.parseInt( ds.XpGetText("//table[@id='tblrp']//tbody["+com+"]//tr[1]/td[1]"));

				ud.getRow(6).createCell(1).setCellValue(Domain);
				ud.getRow(7).createCell(1).setCellValue(CompanyName);
				ud.getRow(8).createCell(1).setCellValue(CompID);


				FileOutputStream fos= new FileOutputStream(conf);
				conWB.write(fos);
				break;
			}
		}


		// Going to SQL to make the changes in the table
		String sqlURL=cidURL.replace("?cid=1", "sql.aspx");

		driver.get(sqlURL);

		ds.idSendkeys("txtsql", "webpayr0111");
		ds.idClick("btnLog");

		ds.idSendkeys("txtQuery", "update T0011_Module_Detail set module_status=1 where module_name='MOBILE' and Cmp_id="+Integer.toString(CompID)+" ");

		ds.idClick("btnRun");
		driver.findElement(By.id("txtQuery")).clear();
		ds.idSendkeys("txtQuery", "select * from T0011_Module_Detail where Cmp_id="+CompID+" and module_name='MOBILE'");
		ds.idClick("btnRun");

		String ModuleName=ds.XpGetText("//table[@class='sql-result']//tbody[1]/tr[1]//td[2]");
		String ModuleRes=ds.XpGetText("//table[@class='sql-result']//tbody[1]/tr[1]//td[4]");

		if((ModuleName.equalsIgnoreCase("MOBILE"))&&ModuleRes.equalsIgnoreCase("1")){
			System.out.println("For "+ CompanyName+ " Mobile Module is Assigned");
			MobileAllocation=true;
		}else {
			System.out.println("For "+ CompanyName+ " Mobile Module is Not Assigned");
		}
		conWB.close();
	}


	@Test(priority = 1, dependsOnMethods = "MobileModuleAllocation")
	public static void admin_login() throws Exception {

		DriverSetup.ImpWait(15);

		File conf= new File(TemplateFile);
		FileInputStream confis = new FileInputStream(conf);
		Workbook conWB= WorkbookFactory.create(confis);
		Sheet ud= conWB.getSheet("AdminData");


		String URL= ud.getRow(0).getCell(1).getStringCellValue();
		String userName= ud.getRow(1).getCell(1).getStringCellValue();
		String Password= ud.getRow(2).getCell(1).getStringCellValue();



		driver.get(URL);


		driver.findElement(By.id("txtusename")).sendKeys(userName);
		driver.findElement(By.id("txtpassword")).sendKeys(Password);
		driver.findElement(By.id("btnlogin")).click();
		try {
			String loginAlert = driver.switchTo().alert().getText();
			System.err.print("######### Alert Fount : " + loginAlert);
			driver.switchTo().alert().accept();
		}
		catch (Exception e) {
			System.err.println("No Alert Found");
		}
		boolean login = false;
		if(driver.findElement(By.id("ctl00_LinkButton1")).isDisplayed()) {
			System.out.println("################   Admin Login Successful ##########");
			login= true;
		}

		Assert.isTrue(login,  "Login failed: Unable to login");

		conWB.close();

	}


	@Test(dependsOnMethods ="admin_login", priority = 1)
	public static void EmployeeValidation() throws Exception {


		DriverSetup ds= new DriverSetup();
		DriverSetup.ImpWait(15);


		ds.xClick("//span[normalize-space()='Employee']");
		ds.xClick("//span[normalize-space()='Employee Master']");

		String LoginId = null;
		String empcode="";
		boolean EmpExists=false;


		try {
			EmpExists=ds.idDisplayed("ctl00_ContentPlaceHolder2_rpEmpoyee_ctl01_lbtnempcode");
			EmpExists=true;
			empcode=ds.idGetText("ctl00_ContentPlaceHolder2_rpEmpoyee_ctl01_lbtnempcode")
					; ds.idClick("ctl00_ContentPlaceHolder2_rpEmpoyee_ctl01_lbtnempcode");

					WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));
					wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("ctl00_ContentPlaceHolder2_txtLoginAlias")));
					Thread.sleep(3000);
					LoginId=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtLoginAlias","value");
					EmpExists=true;
					ds.xClick("//a[@id='ctl00_LinkButton1']");
		}
		catch (Exception e) {	 }



		if(!EmpExists) {

			ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");
			ds.idSendkeys("ctl00_ContentPlaceHolder2_txtF_Name", "TemplateUser");
			Select a = new Select(driver.findElement(By.id("ctl00_ContentPlaceHolder2_ddlBranch")));
			a.selectByIndex(1);

			empcode= ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtCode", "value");
			ds.idSendkeys("ctl00_ContentPlaceHolder2_wucdatejoining", "10/10/2022");

			Select b = new Select(driver.findElement(By.id("ctl00_ContentPlaceHolder2_ddldesig")));
			b.selectByIndex(1);

			ds.idSendkeys("ctl00_ContentPlaceHolder2_txtCTC", "100000");
			ds.idSendkeys("ctl00_ContentPlaceHolder2_txtgross", "15000");
			ds.idSendkeys("ctl00_ContentPlaceHolder2_txtBsalary", "5000");

			ds.idClick("ctl00_ContentPlaceHolder2_btn_add");

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("ctl00_ContentPlaceHolder2_txtLoginAlias")));

			Thread.sleep(3000);
			LoginId=driver.findElement(By.id("ctl00_ContentPlaceHolder2_txtLoginAlias")).getAttribute("value");

			System.out.println("Login id is: "+LoginId);

			ds.xClick("//a[@id='ctl00_LinkButton1']");

		}
		File conf= new File(TemplateFile);
		FileInputStream confis = new FileInputStream(conf);
		Workbook conWB= WorkbookFactory.create(confis);
		Sheet ud= conWB.getSheet("AdminData");

		ud.getRow(4).createCell(1).setCellValue(empcode);
		ud.getRow(5).createCell(1).setCellValue(LoginId);

		FileOutputStream fos= new FileOutputStream(conf);
		conWB.write(fos);
		conWB.close();


	}


	@Test(dependsOnMethods = "admin_login", priority = 2 )
	public static void Template_Creation() throws Exception{

		DriverSetup ds= new DriverSetup();
		DriverSetup.ImpWait(15);

		File conf= new File(TemplateFile);
		FileInputStream confis = new FileInputStream(conf);
		Workbook conWB= WorkbookFactory.create(confis);
		Sheet ud= conWB.getSheet("AdminData");

		boolean tdis=ds.idDisplayed("ctl00_ContentPlaceHolder2_lbl_Template");
		if(tdis){
			ds.idClick("ctl00_ContentPlaceHolder2_lbl_Template");  //In Home page IF template option is visible then it will click on it
		}

		int totalTemplates= (int)ud.getRow(3).getCell(1).getNumericCellValue();

		for(int i=1; i<=totalTemplates;i++) {

			Sheet temp= conWB.getSheet("Template1");

			if(i==2) {temp= conWB.getSheet("Template2");}
			if(i==3) {temp= conWB.getSheet("Template3");}
			if(i==4) {temp= conWB.getSheet("Template4");}
			if(i==5) {temp= conWB.getSheet("Template5");}


			String TempName=temp.getRow(0).getCell(1).getStringCellValue();
			String TempInst=temp.getRow(1).getCell(1).getStringCellValue();
			int filterBy=(int)temp.getRow(2).getCell(1).getNumericCellValue();
			String BDdropdown=temp.getRow(3).getCell(1).getStringCellValue();
			int userSpecific=(int)temp.getRow(4).getCell(1).getNumericCellValue();
			int isActive=(int)temp.getRow(5).getCell(1).getNumericCellValue();

			String EmpId=ud.getRow(4).getCell(1).getStringCellValue();


			ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add"); // inside the template it will click on the add button

			ds.idSendkeys("ctl00_ContentPlaceHolder2_Txt_TemplateTitle", TempName); // pass the template name
			ds.idSendkeys("ctl00_ContentPlaceHolder2_Txt_Instruction", TempInst);

			if(filterBy==1) {										//selecting  the Branch/Designation from excel file based on 0 and 1
				try { 												//1 for selecting the Designation
					ds.idClick("ctl00_ContentPlaceHolder2_rbtoption_1");
				} catch (Exception e) {
					ds.xClick("//label[normalize-space()='Designation']");
				}
				if(!(BDdropdown.equalsIgnoreCase("all"))) {
					ds.idDropDown("ctl00_ContentPlaceHolder2_ddcmultidesg_sl", BDdropdown);
				}

			}else if(filterBy==0) {									//0 for selecting the Branch
				try {
					ds.idClick("ctl00_ContentPlaceHolder2_rbtoption_0");
				} catch (Exception e) {
					ds.xClick("//label[normalize-space()='Branch']");
				}
				if(!(BDdropdown.equalsIgnoreCase("all"))) {
					ds.idDropDown("ctl00_ContentPlaceHolder2_DDl_Branch", BDdropdown);
				}
			}


			if(userSpecific==1) {							// selecting the is user specific check box if in excel file user specific value is 1
				boolean us=ds.idSelected("ctl00_ContentPlaceHolder2_Chk_UserSpecific");
				if(!us) {
					ds.idClick("ctl00_ContentPlaceHolder2_Chk_UserSpecific");

					//from the message of total users, we extracting the employee count

					Thread.sleep(3000);
					ds.idVisible(15, "ctl00_ContentPlaceHolder2_lblmsgEmp");
					int TotalUsers = 0;
					String totalusers=ds.idGetText("ctl00_ContentPlaceHolder2_lblmsgEmp");
					String[] T=totalusers.split(" ");

					for(int w=0;w<=T.length;w++) {
						try {
							TotalUsers=Integer.parseInt(T[w]);
							break;
						} catch (Exception e) {		}
					}

					//based on total users we select the created or 1st employee data we will select from emp list

					for(int l=1; l<=TotalUsers;l++) {

						String username=ds.XpGetText("//div[@id='dv_Employee']//tbody[1]//tr["+l+"]//td[3]");
						if(username.contains(EmpId)) {

							ds.xClick("//div[@id='dv_Employee']//tbody[1]//tr["+l+"]//td[2]//input[@type='checkbox']");
							break;
						}

					}

					//					ds.idClick("chk_All_Selected");        //selecting the all users check box after 3 seconds dead wait
				}
			}


			if(isActive==1) {							// selecting the is active check box if in excel file is active value is 1
				ds.idClick("ctl00_ContentPlaceHolder2_Chk_IsActive");
			}

			ds.idClick("ctl00_ContentPlaceHolder2_btn_Save");     //saving the template after filling all details

			// click on ok pop up message when it contains  Records Saved Successfully
			if((ds.XpGetText("//h2[@id='swal2-title']").contains("Success"))){
				ds.xClick("//button[normalize-space()='OK']");
			}


			ds.idClick("ctl00_ContentPlaceHolder2_Btn_ShowAll");		//clicking on show all button


			boolean tFound=false;

			for(int k=1;k<=20;k++) {				//finding the template name in the table and selecting it
				String tNameInTable="";
				try {
					tNameInTable=ds.idGetText("ctl00_ContentPlaceHolder2_Rpt_Template_ctl0"+k+"_Lnk_title");
				} catch (Exception e) {
					tNameInTable=ds.idGetText("ctl00_ContentPlaceHolder2_Rpt_Template_ctl"+k+"_Lnk_title");
				}


				if(tNameInTable.equals(TempName)) {

					try {
						ds.idClick("ctl00_ContentPlaceHolder2_Rpt_Template_ctl0"+k+"_Lnk_Fields");
						tFound=true;
						break;
					} catch (Exception e) {
						ds.idClick("ctl00_ContentPlaceHolder2_Rpt_Template_ctl"+k+"_Lnk_Fields");
						tFound=true;
						break;
					}
				}
			}
			///// After Found the newly creating template, adding the questions in it
			if(tFound) {

				int totalRecords=(int)temp.getRow(10).getCell(1).getNumericCellValue();

				int j=1;
				for(j=1;j<=totalRecords;j++) {

					String fieldName=temp.getRow(11+j).getCell(0).getStringCellValue();
					String fieldType=temp.getRow(11+j).getCell(1).getStringCellValue();
					int sortno=(int)temp.getRow(11+j).getCell(2).getNumericCellValue();
					String sortNo=Integer.toString(sortno);

					int isRequired=(int)temp.getRow(11+j).getCell(4).getNumericCellValue();
					int isEnabled=(int)temp.getRow(11+j).getCell(5).getNumericCellValue();
					int isNumber=(int)temp.getRow(11+j).getCell(6).getNumericCellValue();



					ds.idSendkeys("ctl00_ContentPlaceHolder2_Txt_FieldName", fieldName);
					ds.idDropDown("ctl00_ContentPlaceHolder2_Ddl_FieldType", fieldType);
					ds.idSendkeys("ctl00_ContentPlaceHolder2_txt_Sort", sortNo);

					// if field type was check box, radio button and drop down then it will add the options
					if((fieldType.equalsIgnoreCase("CheckBoxList"))||(fieldType.equalsIgnoreCase("DropdownList"))||(fieldType.equalsIgnoreCase("Radiobutton List"))){


						String options=temp.getRow(11+j).getCell(3).getStringCellValue();
						String[] arrOfStr = options.split(",");
						for (String a : arrOfStr) {

							driver.findElement(By.xpath("//input[@class='tagging_new_input']")).sendKeys(a, Keys.ENTER);
							Thread.sleep(1000);
						}
					}


					if(isRequired==1) {
						ds.idClick("ctl00_ContentPlaceHolder2_chkIsRequired");
					}
					if(isEnabled==1) {
						ds.idClick("ctl00_ContentPlaceHolder2_chkIsEnable");
					}
					if(isNumber==1) {
						ds.idClick("ctl00_ContentPlaceHolder2_chkIsNumeric");
					}


					ds.idClick("ctl00_ContentPlaceHolder2_Btn_Save");

					if(ds.XpGetText("//h2[@id='swal2-title']").contains("Success")) {
						ds.xClick("//button[normalize-space()='OK']");
					}else {
						System.err.println("unabel to save the question in "+TempName+" Template");
						ds.TakeScreenshot("unabel to save the question in "+TempName+" Template");
					}

				}

				ds.idClick("ctl00_ContentPlaceHolder2_Btn_Email_template"); // click on the email generation template
				if(ds.XpGetText("//h2[@id='swal2-title']").contains("Success")) {
					ds.xClick("//button[normalize-space()='OK']");}

				//scrolling completely down to click on back button
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("window.scrollBy(0,350)", "");

				ds.idClick("ctl00_ContentPlaceHolder2_lnkback");

				//finding the template name in the table and selecting it to active

				tFound=false;
				int k=1;
				for(k=1;k<=20;k++) {
					String tNameInTable="";
					if(k<10) {
						tNameInTable=ds.idGetText("ctl00_ContentPlaceHolder2_Rpt_Template_ctl0"+k+"_Lnk_title");
					}
					else {
						tNameInTable=ds.idGetText("ctl00_ContentPlaceHolder2_Rpt_Template_ctl"+k+"_Lnk_title");
					}


					if(tNameInTable.equals(TempName)) {

						if(k<10) {
							ds.idClick("ctl00_ContentPlaceHolder2_Rpt_Template_ctl0"+k+"_Lnk_title");
							if(isActive==1) {							// selecting the is active check box if in excel file is active value is 1
								if(!ds.idSelected("ctl00_ContentPlaceHolder2_Chk_IsActive")) {
									ds.idClick("ctl00_ContentPlaceHolder2_Chk_IsActive");
								}
							}
							ds.idClick("ctl00_ContentPlaceHolder2_btn_Save");     //saving the template after click on active button

							// click on ok pop up message when it contains  Records Saved Successfully
							if((ds.XpGetText("//h2[@id='swal2-title']").contains("Success"))){
								ds.xClick("//button[normalize-space()='OK']");
								System.out.println("Template created for: "+TempName );
							}
							break;
						}
						else{
							ds.idClick("ctl00_ContentPlaceHolder2_Rpt_Template_ctl"+k+"_Lnk_title");
							if(isActive==1) {							// selecting the is active check box if in excel file is active value is 1
								if(!ds.idSelected("ctl00_ContentPlaceHolder2_Chk_IsActive")) {
									ds.idClick("ctl00_ContentPlaceHolder2_Chk_IsActive");
								}
							}
							ds.idClick("ctl00_ContentPlaceHolder2_btn_Save");     //saving the template after click on active button

							// click on ok pop up message when it contains  Records Saved Successfully
							if((ds.XpGetText("//h2[@id='swal2-title']").contains("Success"))){
								ds.xClick("//button[normalize-space()='OK']");
								System.out.println("Template created for: "+TempName );
							}

							break;
						}
					}
				}

			}
		}
		conWB.close();
	}


	@Test(dependsOnMethods = "Template_Creation")
	public static void EmailTemplateValidation() throws Exception {

		DriverSetup ds=new DriverSetup();
		DriverSetup.ImpWait(15);


		File conf= new File(TemplateFile);
		FileInputStream confis = new FileInputStream(conf);
		Workbook conWB= WorkbookFactory.create(confis);
		Sheet ud= conWB.getSheet("AdminData");


		ds.xClick("//span[normalize-space()='Control Panel']");
		ds.xClick("//span[normalize-space()='Admin Settings']");
		ds.xClick("//span[normalize-space()='Admin Setting']");
		ds.idClick("ctl00_ContentPlaceHolder2_tcGusetCaption_TabPanel6_tab");


		int TotalRecords = 0;
		String tr=ds.XpGetText("//div[@id='ctl00_ContentPlaceHolder2_tcGusetCaption_TabPanel6_pnlSearchEMail']//tr[3]");
		String[] T=tr.split(" ");

		for(int w=0;w<=T.length;w++) {
			try {
				TotalRecords=Integer.parseInt(T[w]);
				break;
			} catch (Exception e) {		}
		}

		int totalTemplates= (int)ud.getRow(3).getCell(1).getNumericCellValue();

		for(int i=1; i<=totalTemplates;i++) {

			if(i>1) {
				ds.xClick("//span[normalize-space()='Control Panel']");
				ds.xClick("//span[normalize-space()='Admin Settings']");
				ds.xClick("//span[normalize-space()='Admin Setting']");
				ds.idClick("ctl00_ContentPlaceHolder2_tcGusetCaption_TabPanel6_tab");
			}

			Sheet temp= conWB.getSheet("Template1");

			if(i==2) {temp= conWB.getSheet("Template2");}
			if(i==3) {temp= conWB.getSheet("Template3");}
			if(i==4) {temp= conWB.getSheet("Template4");}
			if(i==5) {temp= conWB.getSheet("Template5");}

			String templateName=temp.getRow(0).getCell(1).getStringCellValue();

			for(int k=1;k<=TotalRecords;k++) {

				String tempName="";

				if(k<10) {
					tempName=ds.idGetText("ctl00_ContentPlaceHolder2_tcGusetCaption_TabPanel6_rpEmailSettting_ctl0"+k+"_lnbProject");
				}
				else {
					tempName=ds.idGetText("ctl00_ContentPlaceHolder2_tcGusetCaption_TabPanel6_rpEmailSettting_ctl"+k+"_lnbProject");
				}
				//System.out.println(k+ " Record Name: "+tempName);


				if(templateName.equalsIgnoreCase(tempName)) {

					System.out.println("Expected Name: "+templateName);
					System.out.println("Actual Name: "+tempName);
					ds.idClick("lbtn_New_Format");
					ds.idDropDown("ctl00_ContentPlaceHolder2_drp_EmailType", templateName);
					System.out.println("In Email template form "+templateName+" is Visible");

					break;
				}


			}



		}
		ds.idClick("ctl00_LinkButton1");
		conWB.close();

	}


	@Test(priority = 1, dependsOnMethods="admin_login")
	public static void AssigningMobileAccessToUser() throws Exception {

		DriverSetup ds= new DriverSetup();
		DriverSetup.ImpWait(15);

		File conf= new File(TemplateFile);
		FileInputStream confis = new FileInputStream(conf);
		Workbook conWB= WorkbookFactory.create(confis);
		Sheet ud= conWB.getSheet("AdminData");



		String UserID= ud.getRow(4).getCell(1).getStringCellValue();

		ds.idClick("ctl00_LinkButton1");  // Clicking on Home Button
		ds.xClick("//a[normalize-space()='Active/InActive Mobile Users']");  // Clicking on Active/InActive Mobile Users
		ds.idClick("ctl00_ContentPlaceHolder2_rbt_Status_0");		  // Clicking on Inactive Users radio button
		ds.idDropDown("ctl00_ContentPlaceHolder2_ddl_Search", "Emp Code");  // selecting the filter drop down
		ds.idSendkeys("ctl00_ContentPlaceHolder2_txt_Search", UserID);		// filling the user id to get user data
		ds.idClick("ctl00_ContentPlaceHolder2_btn_Search");			// Click on Search Button

		boolean InActivevisible=false;
		try {
			ds.idVisible(5, "ctl00_ContentPlaceHolder2_rpt_Employee_ctl01_lblCode");
			InActivevisible=true;

		} catch (Exception e) {

		}


		// InActivevisible= driver.findElement(By.id("ctl00_ContentPlaceHolder2_rpt_Employee_ctl01_lblCode")).isDisplayed();

		if(InActivevisible) {
			ds.idClick("ctl00_ContentPlaceHolder2_rpt_Employee_ctl01_chkgvselect");
			ds.idClick("ctl00_ContentPlaceHolder2_btn_Save");
			userMobilePrivilege=true;
			if(ds.XpGetText("//h2[@id='swal2-title']").equalsIgnoreCase("Records Updated Successfully.")) {
				ds.xClick("//button[normalize-space()='OK']");
			}else {
				DriverSetup.makeRed("xpath", "//div[@class='swal2-header']");
				ds.TakeScreenshot("Unabel to assign the mobile access to user");
				ds.xClick("//button[normalize-space()='OK']");
			}
		}
		else {
			ds.idClick("ctl00_ContentPlaceHolder2_rbt_Status_1");
			ds.idDropDown("ctl00_ContentPlaceHolder2_ddl_Search", "Emp Code");  // selecting the filter drop down
			ds.idSendkeys("ctl00_ContentPlaceHolder2_txt_Search", UserID);		// filling the user id to get user data
			ds.idClick("ctl00_ContentPlaceHolder2_btn_Search");			// Click on Search Button

			boolean Activevisible= driver.findElement(By.id("ctl00_ContentPlaceHolder2_rpt_Employee_ctl01_lblCode")).isDisplayed();

			if(Activevisible) {
				userMobilePrivilege=true;
			}
		}


		conWB.close();

	}

	@SuppressWarnings("unused")
	@Test(priority = 2, dependsOnMethods="admin_login")
	public static void UserPrivilegeValidation() throws Exception {

		DriverSetup ds= new DriverSetup();
		DriverSetup.ImpWait(15);

		File conf= new File(TemplateFile);
		FileInputStream confis = new FileInputStream(conf);
		Workbook conWB= WorkbookFactory.create(confis);
		Sheet ud= conWB.getSheet("AdminData");

		boolean privilegeAssigned=false;
		String userPrivilege="";
		String userPrivilegeType="";

		String UserID= ud.getRow(4).getCell(1).getStringCellValue();

		ds.idClick("ctl00_LinkButton1");  // Clicking on Home Button

		ds.xClick("//span[normalize-space()='Employee']");
		ds.xClick("//span[normalize-space()='Privileges/Scheme Assign']");
		ds.xClick("//span[normalize-space()='Employee Privileges']");

		ds.idClick("ctl00_ContentPlaceHolder2_rblCurrentAllEntry_0");
		ds.idClick("ctl00_ContentPlaceHolder2_btn_go");
		//	ds.idClick("ctl00_ContentPlaceHolder2_Button1");

		String totalRec= ds.XpGetText("//span[@class='selected-item-counter']");
		int TotalRecords=0;

		String[] tr=totalRec.split(" ");
		for (String element : tr) {
			try {
				TotalRecords=Integer.parseInt(element);
				break;
			} catch (Exception e) {

			}
		}

		//scrolling completely down to click on back button
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,350)", "");

		int i=1;
		for(i=1;i<=TotalRecords;i++) {

			String userid=ds.XpGetText("//table[@id='tblrp']/tbody[1]//tr["+i+"]//td[2]");
			if(userid.equalsIgnoreCase(UserID)) {
				userPrivilege=ds.XpGetText("//table[@id='tblrp']/tbody[1]//tr["+i+"]//td[4]");
				userPrivilegeType=ds.XpGetText("//table[@id='tblrp']/tbody[1]//tr["+i+"]//td[6]");
				privilegeAssigned=true;
				break;
			}
		}


		ds.xClick("//span[normalize-space()='Control Panel']");
		ds.xClick("//span[normalize-space()='Privilege Setting']");
		ds.xClick("//span[normalize-space()='Privilege Master']");


		if(privilegeAssigned) {

			ds.idSendkeys("ctl00_ContentPlaceHolder2_txtsearch_Loc", userPrivilege);
			ds.idClick("ctl00_ContentPlaceHolder2_btnsearch_Loc");

			String prRec= ds.XpGetText("//span[@class='selected-item-counter']");
			int TotalPrRecords=0;

			String[] tpr=prRec.split(" ");
			for(int t=0; t<tpr.length;t++) {
				try {
					TotalPrRecords=Integer.parseInt(tr[t]);
					break;
				} catch (Exception e) {		}
			}

			for(int k=1;k<TotalPrRecords;k++) {
				String prName=ds.idGetText("ctl00_ContentPlaceHolder2_rpLocation_ctl0"+k+"_LinkButton3");

				if(prName.equals(userPrivilege)) {
					ds.idClick("ctl00_ContentPlaceHolder2_rpLocation_ctl0"+k+"_LinkButton3");

					for(int j=1;j<500;j++) {
						String ModuleName="";

						System.out.println("Privilege Column no: "+j);

						if(j<10) {
							ModuleName=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_gvFormList']//tr["+j+"]//td[2]//span[1]");
							//ModuleName=ds.idGetText("ctl00_ContentPlaceHolder2_gvFormList_ctl0"+j+"_lblName");
						}
						else 	 {
							ModuleName=ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder2_gvFormList']//tr["+j+"]//td[2]//span[1]");
							//ModuleName=ds.idGetText("ctl00_ContentPlaceHolder2_gvFormList_ctl"+j+"_lblName");
						}

						if(ModuleName.contains("Mobile Application")) {
							if(j<10){

								driver.findElement(By.xpath("//table[@id='ctl00_ContentPlaceHolder2_gvFormList']//tr["+j+"]//td[1]//span[1]")).click();
								boolean selected=ds.idSelected("ctl00_ContentPlaceHolder2_gvFormList_ctl0"+j+"_chkMain");

								if(!selected) {
									ds.idClick("ctl00_ContentPlaceHolder2_gvFormList_ctl0"+j+"_chkMain");
								}
							}
							else{
								boolean selected=ds.idSelected("ctl00_ContentPlaceHolder2_gvFormList_ctl"+j+"_chkMain");
								if(!selected) {
									ds.idClick("ctl00_ContentPlaceHolder2_gvFormList_ctl"+j+"_chkMain");
								}
							}

							break;
						}
					}


					ds.idClick("ctl00_ContentPlaceHolder2_btnAdd");

					ds.idVisible(45, "swal2-title");
					if(ds.idGetText("swal2-title").contains("Records Updated Success")) {
						System.out.println("privilege Assigned Successfully");
						ds.xClick("//button[normalize-space()='OK']");
					}

					break;
				}
			}

		}

		if(!privilegeAssigned) {




		}






		conWB.close();




	}


	public static void MobileLogin() {

	}


	public static void CRM_Application_submission() {

	}


	public static void ReportSideCRM_dataValidation() {

	}


	public static void RollBackFromMobie() {

	}


	public static void RollBackFromWeb() {

	}


	public static void CheckTemplatesDeleteConformation() {

	}




}




