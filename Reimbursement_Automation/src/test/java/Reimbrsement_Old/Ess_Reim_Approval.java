package Reimbrsement_Old;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import BaseSetup.DriverSetup;

public class Ess_Reim_Approval extends Reim_Application{
	static WebDriver driver = DriverSetup.driver;
	static String FullName="";
	static String EffectOnSalary="";

	@Test(priority = 3)
	public static void Reim_Approval() throws Exception {

		File conf= new File(ConfigFile);
		FileInputStream confis = new FileInputStream(conf);
		Workbook conWB= WorkbookFactory.create(confis);
		Sheet ud= conWB.getSheet("User Details");

		int NoOFApprovals=(int) ud.getRow(6).getCell(1).getNumericCellValue();


		for(int i=1; i<=NoOFApprovals;i++) {

			Ess_Reim_Approval.ApproverLogin(i);
			Ess_Reim_Approval.Reim_Approval(i);

		}
		Ess_Reim_Approval.AdminVerification();
		Ess_Reim_Approval.Reim_Reversal();


	}



	public static void ApproverLogin(int i) throws Exception {


		DriverSetup ds= new DriverSetup();
		ds.ImpWait(15);
		File conf= new File(ConfigFile);
		FileInputStream confis = new FileInputStream(conf);
		Workbook conWB= WorkbookFactory.create(confis);
		Sheet ud= conWB.getSheet("User Details");
		Sheet con= conWB.getSheet("Configuration");

		String UserID=ud.getRow(i+9).getCell(1).getStringCellValue();
		String Password=ud.getRow(i+9).getCell(2).getStringCellValue();
		URL= ud.getRow(2).getCell(1).getStringCellValue();
		EffectOnSalary =con.getRow(15).getCell(1).getStringCellValue();

		System.out.println(UserID);
		System.out.println(Password);
		driver.manage().window().maximize();
		driver.get(URL);

		try {
			ds.xSendkeys("//input[@id='txtusename']", UserID);
			ds.xSendkeys("//input[@id='txtpassword']", Password);
			ds.xClick("//input[@id='btnlogin']");}
		catch (Exception e) {
			driver.findElement(By.id("txtusename")).sendKeys(UserID);
			driver.findElement(By.id("txtpassword")).sendKeys(Password);
			driver.findElement(By.id("btnlogin")).click();
		}


		Thread.sleep(3000);

		try {
			ds.acceptAlert();
			ds.acceptAlert();
			ds.acceptAlert();
			ds.acceptAlert();
		}
		catch (Exception e) {	}



		ds.XpWaitVisible(10, "//a[@role='button']");  /// Explicitly wait- it will wait untill the given xpath visibility

		boolean login= driver.findElement(By.xpath("//a[@role='button']")).isDisplayed();


		if (login)
		{System.out.println("################ Login Successful ##########");

		}
		else {System.err.println("################ Login Faild ##########");}



	}


	public static void Reim_Approval(int Approver) throws Exception {

		DriverSetup ds=new DriverSetup();
		ds.ImpWait(20);

		File ApproverFile= new File(ESS_ApproverStoreFile);
		FileInputStream aprfis = new FileInputStream(ApproverFile);
		Workbook aprWB= WorkbookFactory.create(aprfis);
		Sheet apr = null;
		Sheet app=aprWB.getSheet("Application");

		if(Approver==1) {apr= aprWB.getSheet("Approver 1");}
		if(Approver==2) {apr= aprWB.getSheet("Approver 2");}
		if(Approver==3) {apr= aprWB.getSheet("Approver 3");}
		if(Approver==4) {apr= aprWB.getSheet("Approver 4");}
		if(Approver==5) {apr= aprWB.getSheet("Approver 5");}

		ds.xClick("//a[@class='sidebar-toggle']");
		ds.ltClick("Claim");
		ds.ltClick("Reimbursement");
		ds.ltClick("Reimbursement Approval");

		String Name = "";


		for(int i=1;i<=15;i++) {

			String userID=ds.XpGetText("//table[@id='tblrp1']//tbody[1]//tr["+i+"]//td[2]");

			Name=ds.XpGetText("//table[@id='tblrp1']//tbody[1]//tr["+i+"]//td[3]");

			String claimName=ds.XpGetText("//table[@id='tblrp1']//tbody[1]//tr["+i+"]//td[4]");

			String date1=ds.XpGetText("//table[@id='tblrp1']//tbody[1]//tr["+i+"]//td[5]");

			int TaxFreeAmount=(int)Double.parseDouble(ds.XpGetText("//table[@id='tblrp1']//tbody[1]//tr["+i+"]//td[6]"));

			int TaxAmount=(int)Double.parseDouble(ds.XpGetText("//table[@id='tblrp1']//tbody[1]//tr["+i+"]//td[8]"));

			String FY=ds.XpGetText("//table[@id='tblrp1']//tbody[1]//tr["+i+"]//td[10]");
			String date2=app.getRow(3).getCell(0).getStringCellValue();


			String claimname=app.getRow(3).getCell(1).getStringCellValue();
			int taxfreeamount=(int)app.getRow(3).getCell(3).getNumericCellValue();
			int TaxableAmount=(int)app.getRow(3).getCell(5).getNumericCellValue();
			String fy=app.getRow(3).getCell(7).getStringCellValue();

			Reim_Application.userID=Reim_Application.userID.replace("null", "");
			System.out.println(userID);
			System.out.println(Reim_Application.userID);

			if(userID.equalsIgnoreCase(Reim_Application.userID.toUpperCase())) {

				if(date1.equalsIgnoreCase(date2)) {

					if(claimName.equalsIgnoreCase(claimname)) {

						boolean pic=false;
						if(!(TaxFreeAmount==taxfreeamount)) {
							ds.makeRed("xpath", "//table[@id='tblrp1']//tbody[1]//tr["+i+"]//td[6]");
							pic=true;
						}

						if(!(TaxAmount==TaxableAmount)) {
							ds.makeRed("xpath", "//table[@id='tblrp1']//tbody[1]//tr["+i+"]//td[8]");
							pic = true;
						}

						if(!(FY.equalsIgnoreCase(fy))) {
							ds.makeRed("xpath", "//table[@id='tblrp1']//tbody[1]//tr["+i+"]//td[10]");
							pic = true;}

						if(pic) {
							ds.TakeScreenshot("Amount not matched in table level ");
						}


						ds.idClick("ctl00_ContentPlaceHolder2_rptLeave_ctl0"+i+"_lnkEmployee");

						break;


					}
				}
			}
		}

		boolean pic=false;
		String name=ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddl_emp");
		FullName=name;
		String claim=ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddl_type");
		boolean taxfree=driver.findElement(By.id("ctl00_ContentPlaceHolder2_chkTaxException")).isSelected();
		String TF;
		if(taxfree){TF="Yes";}
		else {TF="No";}

		if(!name.contains(Name)) {ds.makeRed("id", "ctl00_ContentPlaceHolder2_ddl_emp");
		pic =true;
		}

		if(!claim.equalsIgnoreCase(Reim_Application.ClaimName)) {ds.makeRed("id", "ctl00_ContentPlaceHolder2_ddl_type");
		pic =true;
		}


		if(taxfree) {

			int TaxFreeAmount=(int)Double.parseDouble(ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txt_amount", "value"));
			apr.createRow(3);
			apr.getRow(3).createCell(4).setCellValue(TaxFreeAmount);

			if(NoOfTravelRec>0) {
				for(int i=1;i<=NoOfTravelRec;i++) {

					String TravelDate=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_rp_journey_ctl0"+i+"_calFromDate1", "value");
					String FromDate=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_rp_journey_ctl0"+i+"_TxFromDate", "value");
					String ToDate=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_rp_journey_ctl0"+i+"_TxtTo", "value");
					String FromPlace=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_rp_journey_ctl0"+i+"_txt_from", "value");
					String ToPlace=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_rp_journey_ctl0"+i+"_txt_to", "value");
					String Mode=ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_rp_journey_ctl0"+i+"");
					int Fare=(int)Double.parseDouble(ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_rp_journey_ctl0"+i+"_txt_fair", "value"));
					String TicketNo=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_rp_journey_ctl0"+i+"_Txt_BillNo", "value");
					String TicketDate=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_rp_journey_ctl0"+i+"_Txt_BillDate", "value");

					int r=6+i;

					apr.createRow(r);

					apr.getRow(r).createCell(0).setCellValue(TravelDate);
					apr.getRow(r).createCell(1).setCellValue(FromDate);
					apr.getRow(r).createCell(2).setCellValue(ToDate);
					apr.getRow(r).createCell(3).setCellValue(FromPlace);
					apr.getRow(r).createCell(4).setCellValue(ToPlace);
					apr.getRow(r).createCell(5).setCellValue(Mode);
					apr.getRow(r).createCell(6).setCellValue(Fare);
					apr.getRow(r).createCell(7).setCellValue(TicketNo);
					apr.getRow(r).createCell(8).setCellValue(TicketDate);


					SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");


					String travelDate=df.format(app.getRow(r).getCell(0).getDateCellValue());
					String fromDate=df.format(app.getRow(r).getCell(1).getDateCellValue());
					String toDate=df.format(app.getRow(r).getCell(2).getDateCellValue());
					String fromPlace=app.getRow(r).getCell(3).getStringCellValue();
					String toPlace=app.getRow(r).getCell(4).getStringCellValue();
					String mode=app.getRow(r).getCell(5).getStringCellValue();
					int fare=(int)(app.getRow(r).getCell(6).getNumericCellValue());

					String ticketNo;
					try {
						ticketNo=String.valueOf(app.getRow(r).getCell(7).getNumericCellValue());
					}
					catch(Exception e) {
						ticketNo=String.valueOf(app.getRow(r).getCell(7).getStringCellValue());
					}

					String ticketDate=df.format(app.getRow(r).getCell(8).getDateCellValue());


					if(!travelDate.equalsIgnoreCase(TravelDate)) {
						ds.makeRed("id", "ctl00_ContentPlaceHolder2_rp_journey_ctl0"+i+"_calFromDate1");
						pic=true;
					}

					if(!fromDate.equalsIgnoreCase(FromDate)) {
						ds.makeRed("id", "ctl00_ContentPlaceHolder2_rp_journey_ctl0"+i+"_TxFromDate");
						pic=true;
					}

					if(!toDate.equalsIgnoreCase(ToDate)) {
						ds.makeRed("id", "ctl00_ContentPlaceHolder2_rp_journey_ctl0"+i+"_TxtTo");
						pic=true;
					}

					if(!FromPlace.equalsIgnoreCase(fromPlace)) {
						ds.makeRed("id", "ctl00_ContentPlaceHolder2_rp_journey_ctl0"+i+"_txt_from");
						pic=true;
					}


					if(!toPlace.equalsIgnoreCase(ToPlace)) {
						ds.makeRed("id", "ctl00_ContentPlaceHolder2_rp_journey_ctl0"+i+"_txt_to");
						pic=true;
					}

					if(!Mode.equalsIgnoreCase(mode)) {
						ds.makeRed("id", "ctl00_ContentPlaceHolder2_rp_journey_ctl0"+i+"_ddl_mode");
						pic=true;
					}

					if(!(fare==(Fare))) {
						ds.makeRed("id", "ctl00_ContentPlaceHolder2_rp_journey_ctl0"+i+"_txt_fair");
						pic=true;
					}

					if(!TicketNo.equalsIgnoreCase(ticketNo)) {
						ds.makeRed("id", "ctl00_ContentPlaceHolder2_rp_journey_ctl0"+i+"_Txt_BillNo");
						pic=true;
					}

					if(!TicketDate.equalsIgnoreCase(ticketDate)) {
						ds.makeRed("id", "ctl00_ContentPlaceHolder2_rp_journey_ctl0"+i+"_Txt_BillDate");
						pic=true;
					}


				}
				if(pic) {
					ds.TakeScreenshot("Issue in the Travel details");
					pic=false;
				}
			}

			if(NoOfUserRec>0) {
				for(int s=1;s<=NoOfUserRec;s++) {


					String ApName=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_rp_depend_ctl0"+s+"_txtD_Name","value");
					String RelationShip=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_rp_depend_ctl0"+s+"_txtD_Relation","value");
					int Age=Integer.valueOf(ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_rp_depend_ctl0"+s+"_txtD_Age","value"));
					String Comments=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_rp_depend_ctl0"+s+"_txtPrescribedBy","value");
					int r=17+s;

					apr.createRow(r);

					apr.createRow(r).createCell(0).setCellValue(ApName);
					apr.createRow(r).createCell(1).setCellValue(RelationShip);
					apr.createRow(r).createCell(2).setCellValue(Age);
					apr.createRow(r).createCell(3).setCellValue(Comments);


					String apName=app.getRow(r).getCell(0).getStringCellValue();
					String relationShip=app.getRow(r).getCell(0).getStringCellValue();
					int age=(int)app.getRow(r).getCell(0).getNumericCellValue();
					String comments=app.getRow(r).getCell(0).getStringCellValue();


					if(!apName.equalsIgnoreCase(ApName)) {
						ds.makeRed("id", "ctl00_ContentPlaceHolder2_rp_depend_ctl0"+s+"_txtD_Name");
						pic=true;
					}

					if(!RelationShip.equalsIgnoreCase(relationShip)) {
						ds.makeRed("id", "ctl00_ContentPlaceHolder2_rp_depend_ctl0"+s+"_txtD_Relation");
						pic=true;
					}

					if(!(Age==(age))) {
						ds.makeRed("id", "ctl00_ContentPlaceHolder2_rp_depend_ctl0"+s+"_txtD_Age");
						pic=true;
					}

					if(!comments.equalsIgnoreCase(Comments)) {
						ds.makeRed("id", "ctl00_ContentPlaceHolder2_rp_depend_ctl0"+s+"_txtPrescribedBy");
						pic=true;
					}
				}
				if(pic) {
					ds.TakeScreenshot("Issue in the Travel details");
					pic=false;
				}
			}


		}




		int totalAmount=(int) Double.parseDouble(ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_TxtTotalAmount", "value"));
		if(!(totalAmount==Reim_Application.TotalAmount)) {
			ds.makeRed("id", "ctl00_ContentPlaceHolder2_TxtTotalAmount");
			pic=true;
		}

		int TaxableAmount=(int) Double.parseDouble(ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtTax_Exemption_Amount", "value"));
		if(!(TaxableAmount==Reim_Application.TaxableAmount)) {
			ds.makeRed("id", "ctl00_ContentPlaceHolder2_txtTax_Exemption_Amount");
			pic=true;
		}

		String FY=ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlFY");
		if(!FY.equalsIgnoreCase(Reim_Application.FinancialYear)) {
			ds.makeRed("id", "ctl00_ContentPlaceHolder2_ddlFY");
			pic=true;
		}

		String regime=ds.idGetText("ctl00_ContentPlaceHolder2_lblRegime");
		if(!regime.equalsIgnoreCase(Reim_Application.Regime)) {
			ds.makeRed("id", "ctl00_ContentPlaceHolder2_lblRegime");
			pic=true;
		}

		String bp=ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlBlock_Period");
		if(!bp.equalsIgnoreCase(Reim_Application.BlockPeriod)) {
			ds.makeRed("id", "ctl00_ContentPlaceHolder2_ddlBlock_Period");
			pic=true;
		}

		String paymentDate=ds.idGetText("ctl00_ContentPlaceHolder2_txtPayment");

		if(EffectOnSalary.equalsIgnoreCase("yes")){
			ds.xClick("//label[normalize-space()='Yes']");
			}
		else {	ds.xClick("//label[normalize-space()='No']");}

		String comments=ds.idGetText("ctl00_ContentPlaceHolder2_txtReason");
		if(!comments.equalsIgnoreCase(Reim_Application.ApComment)) {
			ds.makeRed("id", "ctl00_ContentPlaceHolder2_txtReason");
			pic=true;
		}


		if(pic) {
			ds.TakeScreenshot("details not matched in approver"+Approver+" ");
			pic=false;
		}


		int row=3;
		apr.createRow(row);
		apr.getRow(row).createCell(0).setCellValue(name);
		apr.getRow(row).createCell(1).setCellValue(claim);
		apr.getRow(row).createCell(2).setCellValue(TF);
		apr.getRow(row).createCell(3).setCellValue(totalAmount);

		if(!TaxFree) {apr.getRow(row).createCell(4).setCellValue(0);}


		apr.getRow(row).createCell(5).setCellValue(TaxableAmount);
		apr.getRow(row).createCell(6).setCellValue(FY);
		apr.getRow(row).createCell(7).setCellValue(regime);
		apr.getRow(row).createCell(8).setCellValue(bp);
		apr.getRow(row).createCell(9).setCellValue(paymentDate);
		apr.getRow(row).createCell(10).setCellValue(comments);


		boolean disbal;
		try {
			disbal=driver.findElement(By.id("ctl00_ContentPlaceHolder2_TrBalance")).isDisplayed();
		} catch (Exception e) {
			disbal=false;
		}


		if(disbal && DisplayBalance) {

			String ReimType= ds.XpGetText("//table[@id='tblrp']//tbody[1]//td[1]");
			int Opening=(int)Double.parseDouble(ds.XpGetText("//table[@id='tblrp']//tbody[1]//td[2]"));
			int Credit=(int)Double.parseDouble( ds.XpGetText("//table[@id='tblrp']//tbody[1]//td[3]"));
			int Debit=(int)Double.parseDouble( ds.XpGetText("//table[@id='tblrp']//tbody[1]//td[4]"));
			int Closing=(int)Double.parseDouble( ds.XpGetText("//table[@id='tblrp']//tbody[1]//td[5	]"));

			apr.createRow(27);

			apr.getRow(27).createCell(0).setCellValue(ReimType);
			apr.getRow(27).createCell(1).setCellValue(Opening);
			apr.getRow(27).createCell(2).setCellValue(Credit);
			apr.getRow(27).createCell(3).setCellValue(Debit);
			apr.getRow(27).createCell(4).setCellValue(Closing);

		}
		if(!disbal && DisplayBalance) {
			apr.createRow(25);
			apr.getRow(25).createCell(1).setCellValue("Failed, Not Showing the Claim Balance as per admin settings");
		}
		if(disbal && !DisplayBalance) {
			apr.createRow(25);
			apr.getRow(25).createCell(1).setCellValue("Failed, should not show the Claim balance as per admin settings");
			ds.TakeScreenshot("Showing reimbursment balance_should not be show");
		}
		Thread.sleep(3000);
		ds.idClick("ctl00_ContentPlaceHolder2_btn_add");
		String a=ds.idGetText("swal2-title");
		try {
			if(!a.equalsIgnoreCase("Records Updated Successfully.")) {
				ds.TakeScreenshot("Unable to Save the application In the Appover :"+Approver);
			}
			else {ds.xClick("//button[normalize-space()='OK']");}}
		catch (Exception e) {
			ds.TakeScreenshot("Unable to Save the application In the Appover :"+Approver);
		}

		FileOutputStream Adfoi = new FileOutputStream(ESS_ApproverStoreFile);
		aprWB.write(Adfoi);
		aprWB.close();




	}


	public static void AdminVerification() throws Exception {

		DriverSetup ds= new DriverSetup();
		ds.ImpWait(15);
		File conf= new File(ConfigFile);
		FileInputStream confis = new FileInputStream(conf);
		Workbook conWB= WorkbookFactory.create(confis);
		Sheet ud= conWB.getSheet("User Details");


		String UserID=ud.getRow(17).getCell(1).getStringCellValue();
		String Password=ud.getRow(17).getCell(2).getStringCellValue();
		URL= ud.getRow(2).getCell(1).getStringCellValue();

		System.out.println(UserID);
		System.out.println(Password);
		driver.manage().window().maximize();
		driver.get(URL);
		String Month=ud.getRow(5).getCell(1).getStringCellValue();

		try {
			ds.xSendkeys("//input[@id='txtusename']", UserID);
			ds.xSendkeys("//input[@id='txtpassword']", Password);
			ds.xClick("//input[@id='btnlogin']");}
		catch (Exception e) {
			driver.findElement(By.id("txtusename")).sendKeys(UserID);
			driver.findElement(By.id("txtpassword")).sendKeys(Password);
			driver.findElement(By.id("btnlogin")).click();

			{
				Select d = new Select(driver.findElement(By.id("ctl00_ContentPlaceHolder1_left_Emp_Search")));
				d.selectByVisibleText("Default");
			}

		}

		ds.xClick("//span[normalize-space()='Salary Details']");
		ds.xClick("//span[normalize-space()='Salary']");
		ds.xClick("//span[normalize-space()='Monthly Salary']");

		Select mn= new Select(driver.findElement(By.id("ctl00_ContentPlaceHolder2_ddl_search_month")));
		mn.selectByVisibleText(Month);
		ds.idSendkeys("ctl00_ContentPlaceHolder2_txtCode", Reim_Application.userID);
		ds.idClick("ctl00_ContentPlaceHolder2_btnsearch_pf");

		try {
			ds.idClick("ctl00_ContentPlaceHolder2_btnShowAll");
		} catch (Exception e) {

		}
		try {
			for(int i=2;i<1000;i++) {
				System.out.println("Tral "+i);
				String code=ds.XpGetText("//table[@id='tblrp']//tbody[1]//tr["+i+"]//td[2]");
				System.out.println(code);
				System.out.println(Reim_Application.userID);
				if(code.equalsIgnoreCase(Reim_Application.userID)) {
					try {
						ds.idClick("ctl00_ContentPlaceHolder2_rpEmpAdvance_ctl0"+(i-1)+"_chkgvselect");}
					catch (Exception e) {
						ds.idClick("ctl00_ContentPlaceHolder2_rpEmpAdvance_ctl"+(i-1)+"_chkgvselect");
					}
					ds.idClick("ctl00_ContentPlaceHolder2_btnDeleteALL");
					ds.acceptAlert();
					ds.idClick("ctl00_ContentPlaceHolder2_lnkclose2");
				}
			}
		}
		catch (Exception e) {

		}
		ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");
		Select MN=new Select(driver.findElement(By.id("ctl00_ContentPlaceHolder2_ddlmonth")));
		MN.selectByVisibleText(Month);

		Select Nn=new Select(driver.findElement(By.id("ctl00_ContentPlaceHolder2_ddlEmp")));
		Nn.selectByVisibleText(FullName);


		ds.idClick("ctl00_ContentPlaceHolder2_btn_go");

		String b=ds.XpGetText("//tr[@id='ctl00_ContentPlaceHolder2_rpEmp_ctl01_tr_rptEmp']//td[2]");
		System.out.println(b);
		System.out.println(Reim_Application.userID);
		ds.idClick("ctl00_ContentPlaceHolder2_rpEmp_ctl01_chkselect");
		ds.idClick("ctl00_ContentPlaceHolder2_btn_add");
		Thread.sleep(15000);
		ds.xClick("//button[normalize-space()='OK']");

		if(EffectOnSalary.equalsIgnoreCase("yes")) {
			//Select mn= new Select(driver.findElement(By.id("ctl00_ContentPlaceHolder2_ddl_search_month")));
			mn.selectByVisibleText(Month);


			ds.idSendkeys("ctl00_ContentPlaceHolder2_txtCode", Reim_Application.userID);
			ds.idClick("ctl00_ContentPlaceHolder2_btnsearch_pf");

			try {
				ds.idClick("ctl00_ContentPlaceHolder2_btnShowAll");
			} catch (Exception e) {		}
			try {
				ds.idClick("ctl00_ContentPlaceHolder2_rpEmpAdvance_ctl01_lnkbtn_View");
			}
			catch (Exception e) {
				ds.xClick("//table[@id='tblrp']//tbody[1]//tr[2]//td[10]");
			}

			try {
				for(int k=1;k<15;k++) {
					String an=ds.idGetText("Earn_Component_"+k+"");
					ds.makeRed("id", "Earn_Component_"+k+"");

					System.out.println("Actual: "+an);
					System.out.println("Expected: "+Reim_Application.ClaimName);


					if(an.equalsIgnoreCase(Reim_Application.ClaimName)) {
						ds.makeGreen("id", "Earn_Component_"+k+"");
						int ae=(int)Double.parseDouble(ds.idGetText("Earn_Total_"+k+""));
						if(ae==Reim_Application.TotalAmount) {
							ds.makeGreen("id", "Earn_Total_"+k+"");
							ds.TakeScreenshot("claim showing Properly");
							break;
						}
						else{
							ds.makeRed("id", "Earn_Total_"+k+"");
							ds.makeRed("id", "Earn_Component_"+k+"");


						}
					}
				}
			}
			catch (Exception e) {
				ds.makeRed("id", "tbl_SalStruct");
				ds.makeRed("id","ctl00_ContentPlaceHolder2_pnl_salaryslip");
				ds.TakeScreenshot("Reimbursment Not Found");
			}

			ds.xClick("//div[@class='modal-content']//button[@type='button'][normalize-space()='×']");

		}
	}


	public static void Reim_Reversal() throws Exception {

		DriverSetup ds=new DriverSetup();
		ds.ImpWait(20);


		try {
			ds.idClick("ctl00_LinkButton1");
		}
		catch (Exception e) {		}

		File conf= new File(ConfigFile);
		FileInputStream confis = new FileInputStream(conf);
		Workbook conWB= WorkbookFactory.create(confis);
		Sheet ud= conWB.getSheet("User Details");


		File ApproverFile= new File(ESS_ApproverStoreFile);
		FileInputStream aprfis = new FileInputStream(ApproverFile);
		Workbook aprWB= WorkbookFactory.create(aprfis);
		Sheet app=aprWB.getSheet("Application");

		String Month=ud.getRow(5).getCell(1).getStringCellValue();
		Select d = new Select(driver.findElement(By.id("ctl00_ContentPlaceHolder1_left_Emp_Search")));
		d.selectByVisibleText("Default");

		ds.xClick("//span[normalize-space()='Salary Details']");
		ds.xClick("//span[normalize-space()='Salary']");
		ds.xClick("//span[normalize-space()='Monthly Salary']");

		Select mn= new Select(driver.findElement(By.id("ctl00_ContentPlaceHolder2_ddl_search_month")));
		mn.selectByVisibleText(Month);
		ds.idSendkeys("ctl00_ContentPlaceHolder2_txtCode", Reim_Application.userID);
		ds.idClick("ctl00_ContentPlaceHolder2_btnsearch_pf");

		try {
			ds.idClick("ctl00_ContentPlaceHolder2_btnShowAll");
		} catch (Exception e) {

		}
		try {
			for(int i=2;i<1000;i++) {
				System.out.println("Tral "+i);
				String code=ds.XpGetText("//table[@id='tblrp']//tbody[1]//tr["+i+"]//td[2]");
				System.out.println(code);
				System.out.println(Reim_Application.userID);
				if(code.equalsIgnoreCase(Reim_Application.userID)) {

					ds.idClick("ctl00_ContentPlaceHolder2_rpEmpAdvance_ctl01_chkgvselect");

					ds.idClick("ctl00_ContentPlaceHolder2_btnDeleteALL");
					Thread.sleep(1000);
					ds.acceptAlert();
					Thread.sleep(1000);
					ds.xClick("//a[@id='ctl00_ContentPlaceHolder2_lnkclose2']//img[@title='Close']");
					break;
				}
			}
		}
		catch (Exception e) {		}


		ds.xClick("//span[normalize-space()='Loan/Claim']");
		ds.xClick("//span[normalize-space()='Reimbursement']");
		ds.xClick("//span[normalize-space()='Reimbursement Approval']");
		ds.xClick("//label[normalize-space()='Approved']");
		ds.idSendkeys("ctl00_ContentPlaceHolder2_txtsearch", Reim_Application.userID);
		ds.idClick("ctl00_ContentPlaceHolder2_btnsearch_Emp");


		try {
			for(int i=2;i<=15;i++) {

				String userID=ds.XpGetText("//table[@id='tblrp1']//tbody[1]//tr["+i+"]//td[2]");



				String claimName=ds.XpGetText("//table[@id='tblrp1']//tbody[1]//tr["+i+"]//td[4]");

				String date1=ds.XpGetText("//table[@id='tblrp1']//tbody[1]//tr["+i+"]//td[5]");

				int TaxFreeAmount=(int)Double.parseDouble(ds.XpGetText("//table[@id='tblrp1']//tbody[1]//tr["+i+"]//td[6]"));

				int TaxAmount=(int)Double.parseDouble(ds.XpGetText("//table[@id='tblrp1']//tbody[1]//tr["+i+"]//td[8]"));

				String FY=ds.XpGetText("//table[@id='tblrp1']//tbody[1]//tr["+i+"]//td[10]");
				String date2=app.getRow(3).getCell(0).getStringCellValue();


				String claimname=app.getRow(3).getCell(1).getStringCellValue();
				int taxfreeamount=(int)app.getRow(3).getCell(3).getNumericCellValue();
				int TaxableAmount=(int)app.getRow(3).getCell(5).getNumericCellValue();
				String fy=app.getRow(3).getCell(7).getStringCellValue();

				Reim_Application.userID=Reim_Application.userID.replace("null", "");
				System.out.println(userID);
				System.out.println(Reim_Application.userID);

				if(userID.equalsIgnoreCase(Reim_Application.userID.toUpperCase())) {

					if(date1.equalsIgnoreCase(date2)) {

						if(claimName.equalsIgnoreCase(claimname)) {

							boolean pic=false;
							if(!(TaxFreeAmount==taxfreeamount)) {
								ds.makeRed("xpath", "//table[@id='tblrp1']//tbody[1]//tr["+i+"]//td[6]");
								pic=true;
							}

							if(!(TaxAmount==TaxableAmount)) {
								ds.makeRed("xpath", "//table[@id='tblrp1']//tbody[1]//tr["+i+"]//td[8]");
								pic = true;
							}

							if(!(FY.equalsIgnoreCase(fy))) {
								ds.makeRed("xpath", "//table[@id='tblrp1']//tbody[1]//tr["+i+"]//td[10]");
								pic = true;}

							if(pic) {
								ds.TakeScreenshot("Amount not matched in table level ");
							}

							try{ds.idClick("ctl00_ContentPlaceHolder2_rptLeave_ctl0"+(i-1)+"_chkgvselect");}
							catch (Exception e) {
								ds.idClick("ctl00_ContentPlaceHolder2_rptLeave_ctl"+(i-1)+"_chkgvselect");
							}

							ds.idClick("ctl00_ContentPlaceHolder2_btn_delete");
							ds.acceptAlert();
							ds.xClick("//button[normalize-space()='OK']");

							break;
						}
					}
				}
			}
		}catch (Exception e) {
			ds.TakeScreenshot("unable to delete Approved Reim Application ");
		}



		try {
			for(int i=2;i<=15;i++) {

				try {
					ds.idClick("//label[normalize-space()='Pending']");}
				catch (Exception e) {				}

				ds.idSendkeys("ctl00_ContentPlaceHolder2_txtsearch", Reim_Application.userID);
				ds.idClick("ctl00_ContentPlaceHolder2_btnsearch_Emp");

				String userID=ds.XpGetText("//table[@id='tblrp1']//tbody[1]//tr["+i+"]//td[2]");

				String claimName=ds.XpGetText("//table[@id='tblrp1']//tbody[1]//tr["+i+"]//td[4]");

				String date1=ds.XpGetText("//table[@id='tblrp1']//tbody[1]//tr["+i+"]//td[5]");

				int TaxFreeAmount=(int)Double.parseDouble(ds.XpGetText("//table[@id='tblrp1']//tbody[1]//tr["+i+"]//td[6]"));

				int TaxAmount=(int)Double.parseDouble(ds.XpGetText("//table[@id='tblrp1']//tbody[1]//tr["+i+"]//td[8]"));

				String FY=ds.XpGetText("//table[@id='tblrp1']//tbody[1]//tr["+i+"]//td[10]");
				String date2=app.getRow(3).getCell(0).getStringCellValue();


				String claimname=app.getRow(3).getCell(1).getStringCellValue();
				int taxfreeamount=(int)app.getRow(3).getCell(3).getNumericCellValue();
				int TaxableAmount=(int)app.getRow(3).getCell(5).getNumericCellValue();
				String fy=app.getRow(3).getCell(7).getStringCellValue();

				Reim_Application.userID=Reim_Application.userID.replace("null", "");
				System.out.println(userID);
				System.out.println(Reim_Application.userID);

				if(userID.equalsIgnoreCase(Reim_Application.userID.toUpperCase())) {

					if(date1.equalsIgnoreCase(date2)) {

						if(claimName.equalsIgnoreCase(claimname)) {

							boolean pic=false;
							if(!(TaxFreeAmount==taxfreeamount)) {
								ds.makeRed("xpath", "//table[@id='tblrp1']//tbody[1]//tr["+i+"]//td[6]");
								pic=true;
							}

							if(!(TaxAmount==TaxableAmount)) {
								ds.makeRed("xpath", "//table[@id='tblrp1']//tbody[1]//tr["+i+"]//td[8]");
								pic = true;
							}

							if(!(FY.equalsIgnoreCase(fy))) {
								ds.makeRed("xpath", "//table[@id='tblrp1']//tbody[1]//tr["+i+"]//td[10]");
								pic = true;}

							if(pic) {
								ds.TakeScreenshot("Amount not matched in table level ");
							}
							try{ds.idClick("ctl00_ContentPlaceHolder2_rptLeave_ctl0"+(i-1)+"_chkgvselect");}
							catch (Exception e) {
								ds.idClick("ctl00_ContentPlaceHolder2_rptLeave_ctl"+(i-1)+"_chkgvselect");
							}
							ds.idClick("ctl00_ContentPlaceHolder2_btn_delete");
							ds.acceptAlert();
							ds.xClick("//button[normalize-space()='OK']");

							break;
						}
					}
				}
			}
		}catch (Exception e) {
			ds.TakeScreenshot("unable to delete pending Reim Application ");
		}





	}
}