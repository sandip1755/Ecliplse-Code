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
import org.testng.annotations.Test;

import BaseSetup.DriverSetup;

public class Reim_Application {

	public static String ConfigFile="C:\\Users\\Administrator\\Desktop\\Selenium ScreenShots\\excel fies\\Reimbursement\\Config_File.xlsx";
	public static String ESS_ApproverStoreFile="C:\\Users\\Administrator\\Desktop\\Selenium ScreenShots\\excel fies\\Reimbursement\\Ess_Reimbursement_Application.xlsx";
	public static String Admin_StoreFile="C:\\Users\\Administrator\\Desktop\\Selenium ScreenShots\\excel fies\\Reimbursement\\Admin_Approval.xlsx";

	static String URL="";
	static String userID="";
	static String userName="";
	static String ApplicationDate="";
	static String ClaimName="";
	static boolean TaxFree;
	static boolean DisplayBalance;
	static int TaxableAmount;
	static int TaxFreeAmount=0;
	static int TotalAmount;
	static String Comments="";
	static String FinancialYear="";
	static String Regime="";
	static String BlockPeriod="";
	static String ApComment="";
	static int NoOfTravelRec;
	static int NoOfUserRec;



	static WebDriver driver = DriverSetup.driver;

	@Test(priority = 1)
	public static void UserLogin() throws Exception {


		DriverSetup ds = new DriverSetup();
		ds.ImpWait(20);

		File conf= new File(ConfigFile);
		FileInputStream confis = new FileInputStream(conf);
		Workbook conWB= WorkbookFactory.create(confis);
		Sheet ud= conWB.getSheet("User Details");

		URL= ud.getRow(2).getCell(1).getStringCellValue();
		String userid= ud.getRow(3).getCell(1).getStringCellValue();
		String password= ud.getRow(4).getCell(1).getStringCellValue();


		for(int s=0;s<userid.length();s++) {

			char a=userid.charAt(s);
			userID=userID+a;
			if(userID.contains("@")) {
				userID=userID.replace("@", "");
				break;
			}

		}




		driver.manage().window().maximize();
		driver.get(URL);
		System.out.println(userid);
		System.out.println(password);
		driver.findElement(By.id("txtusename")).sendKeys(userid);
		driver.findElement(By.id("txtpassword")).sendKeys(password);
		driver.findElement(By.id("btnlogin")).click();


		try {
			Thread.sleep(500);
			driver.switchTo().alert().accept();
			driver.switchTo().alert().accept();
			driver.switchTo().alert().accept();
			driver.switchTo().alert().accept();
			driver.switchTo().alert().accept();
			driver.switchTo().alert().accept();
		}
		catch (Exception e) {	Thread.sleep(500);	}

		try {ds.xClick("//div[@id='exampleModalCenter']//span[@class='spanclosemodal'][normalize-space()='×']");}
		catch (Exception e) {	}


		ds.XpWaitVisible(20, "//a[@role='button']");  /// Explicitly wait- it will wait untill the given xpath visibility

		boolean login= driver.findElement(By.xpath("//a[@role='button']")).isDisplayed();


		if (login) {
			System.out.println("################ Login Successful ##########");
		} else {System.err.println("################ Login Faild ##########");}

		//
		conWB.close();


	}


	@Test(priority = 2,dependsOnMethods = "UserLogin")
	public static void ReimCreation() throws Exception {

		File conf= new File(ConfigFile);
		FileInputStream confis = new FileInputStream(conf);
		Workbook conWB= WorkbookFactory.create(confis);
		Sheet ad= conWB.getSheet("Application details");
		Sheet con= conWB.getSheet("Configuration");

		File ESSconf= new File(ESS_ApproverStoreFile);
		FileInputStream ESSconfis = new FileInputStream(ESSconf);
		Workbook ESSconWB= WorkbookFactory.create(ESSconfis);
		Sheet Eap= ESSconWB.getSheet("Application");

		File Adconf= new File(Admin_StoreFile);
		FileInputStream Adconfis = new FileInputStream(Adconf);
		Workbook AdconWB= WorkbookFactory.create(Adconfis);
		Sheet Aap= AdconWB.getSheet("Application");


		DriverSetup ds = new DriverSetup();

		ds.ImpWait(20);

		ds.xClick("//a[@class='sidebar-toggle']");

		ds.ltClick("Claim");
		ds.ltClick("Reimbursement");
		ds.ltClick("Reimbursement Application");

		ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");

		ApplicationDate=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_lblApplicationDate", "value");
		ClaimName= ad.getRow(2).getCell(0).getStringCellValue();


		ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddl_type", ClaimName);

		String taxfree=ad.getRow(2).getCell(1).getStringCellValue();

		String DisBal=con.getRow(8).getCell(1).getStringCellValue();

		if(DisBal.equalsIgnoreCase("Yes")) {DisplayBalance=true;}
		else {DisplayBalance=false;}


		if(taxfree.equalsIgnoreCase("Yes")) {TaxFree=true;}
		else {TaxFree=false;}


		if(TaxFree)	{

			ds.idClick("ctl00_ContentPlaceHolder2_chkTaxException");

			TaxableAmount=(int)(ad.getRow(2).getCell(2).getNumericCellValue());
			Comments= ad.getRow(2).getCell(3).getStringCellValue();
			String TA=String.valueOf(TaxableAmount);
			ds.idSendkeys("ctl00_ContentPlaceHolder2_TxtTaxable_Amount", TA);
			ds.idSendkeys("ctl00_ContentPlaceHolder2_txtReason", Comments);
			ds.idClick("ctl00_ContentPlaceHolder2_ChkIs_Agree");


			NoOfTravelRec= (int) ad.getRow(5).getCell(1).getNumericCellValue();
			NoOfUserRec= (int) ad.getRow(14).getCell(1).getNumericCellValue();

			for(int i=1;i<=NoOfTravelRec;i++){
				boolean ts;
				int r=6+i;
				try {
					ts= driver.findElement(By.id("ctl00_ContentPlaceHolder2_rp_journey_ctl0"+i+"_chkchild")).isSelected();
				} catch (Exception e) {
					ts= driver.findElement(By.id("ctl00_ContentPlaceHolder2_rp_journey_ctl"+i+"_chkchild")).isSelected();
				}

				if(!ts) {
					try {
						ds.idClick("ctl00_ContentPlaceHolder2_rp_journey_ctl0"+i+"_chkchild");
					} catch (Exception e) {
						ds.idClick("ctl00_ContentPlaceHolder2_rp_journey_ctl"+i+"_chkchild");
					}
				}

				SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");


				String TravelDate=df.format(ad.getRow(r).getCell(0).getDateCellValue());
				String FromDate=df.format(ad.getRow(r).getCell(1).getDateCellValue());
				String ToDate=df.format(ad.getRow(r).getCell(2).getDateCellValue());
				String BillDate=df.format(ad.getRow(r).getCell(8).getDateCellValue());
				String fromPlace=ad.getRow(r).getCell(3).getStringCellValue();
				String toPlace=ad.getRow(r).getCell(4).getStringCellValue();
				String Mode=ad.getRow(r).getCell(5).getStringCellValue();
				String fare=String.valueOf(ad.getRow(r).getCell(6).getNumericCellValue());
				String BillNo;
				try {
					BillNo=String.valueOf(ad.getRow(r).getCell(7).getNumericCellValue());
				} catch (Exception e) {
					BillNo=ad.getRow(r).getCell(7).getStringCellValue();
				}


				ds.idSendkeys("ctl00_ContentPlaceHolder2_rp_journey_ctl0"+i+"_calFromDate1", TravelDate);
				ds.idSendkeys("ctl00_ContentPlaceHolder2_rp_journey_ctl0"+i+"_TxFromDate", FromDate);
				ds.idSendkeys("ctl00_ContentPlaceHolder2_rp_journey_ctl0"+i+"_TxtTo", ToDate);
				ds.idSendkeys("ctl00_ContentPlaceHolder2_rp_journey_ctl0"+i+"_Txt_BillDate", BillDate);
				ds.idSendkeys("ctl00_ContentPlaceHolder2_rp_journey_ctl0"+i+"_txt_from", fromPlace);
				ds.idSendkeys("ctl00_ContentPlaceHolder2_rp_journey_ctl0"+i+"_txt_to", toPlace);
				ds.idDropDownSelect("ctl00_ContentPlaceHolder2_rp_journey_ctl0"+i+"_ddl_mode", Mode);
				ds.idSendkeys("ctl00_ContentPlaceHolder2_rp_journey_ctl0"+i+"_txt_fair", fare);
				ds.idSendkeys("ctl00_ContentPlaceHolder2_rp_journey_ctl0"+i+"_Txt_BillNo", BillNo);


				ds.idClick("ctl00_ContentPlaceHolder2_btnAdd_Journey");


				Eap.createRow(r);
				Aap.createRow(r);

				Eap.getRow(r).createCell(0).setCellValue(TravelDate);
				Eap.getRow(r).createCell(1).setCellValue(FromDate);
				Eap.getRow(r).createCell(2).setCellValue(ToDate);
				Eap.getRow(r).createCell(3).setCellValue(fromPlace);
				Eap.getRow(r).createCell(4).setCellValue(toPlace);
				Eap.getRow(r).createCell(5).setCellValue(Mode);
				Eap.getRow(r).createCell(6).setCellValue(fare);
				Eap.getRow(r).createCell(7).setCellValue(BillNo);
				Eap.getRow(r).createCell(8).setCellValue(BillDate);



				Aap.getRow(r).createCell(0).setCellValue(TravelDate);
				Aap.getRow(r).createCell(1).setCellValue(FromDate);
				Aap.getRow(r).createCell(2).setCellValue(ToDate);
				Aap.getRow(r).createCell(3).setCellValue(fromPlace);
				Aap.getRow(r).createCell(4).setCellValue(toPlace);
				Aap.getRow(r).createCell(5).setCellValue(Mode);
				Aap.getRow(r).createCell(6).setCellValue(fare);
				Aap.getRow(r).createCell(7).setCellValue(BillNo);
				Aap.getRow(r).createCell(8).setCellValue(BillDate);


			}


			for(int i=1; i<=NoOfUserRec;i++) {

				int r =17+i;
				boolean ts;

				ts=driver.findElement(By.id("ctl00_ContentPlaceHolder2_rp_depend_ctl0"+i+"_chkchild1")).isSelected();
				if(!ts){
					ds.idClick("ctl00_ContentPlaceHolder2_rp_depend_ctl0"+i+"_chkchild1");
				}

				String name			=ad.getRow(r).getCell(0).getStringCellValue();
				String relationship =ad.getRow(r).getCell(1).getStringCellValue();
				String age			=String.valueOf(ad.getRow(r).getCell(2).getNumericCellValue());
				String comment		=ad.getRow(r).getCell(3).getStringCellValue();


				ds.idSendkeys("ctl00_ContentPlaceHolder2_rp_depend_ctl0"+i+"_txtD_Name", name);
				ds.idSendkeys("ctl00_ContentPlaceHolder2_rp_depend_ctl0"+i+"_txtD_Relation", relationship);
				ds.idSendkeys("ctl00_ContentPlaceHolder2_rp_depend_ctl0"+i+"_txtD_Age", age);
				ds.idSendkeys("ctl00_ContentPlaceHolder2_rp_depend_ctl0"+i+"_txtPrescribedBy", comment);

				ds.idClick("ctl00_ContentPlaceHolder2_btnAdd_Dep");


				Aap.createRow(r);
				Aap.getRow(r).createCell(0).setCellValue(name);
				Aap.getRow(r).createCell(1).setCellValue(relationship);
				Aap.getRow(r).createCell(2).setCellValue(age);
				Aap.getRow(r).createCell(3).setCellValue(comment);

				Eap.createRow(r);
				Eap.getRow(r).createCell(0).setCellValue(name);
				Eap.getRow(r).createCell(1).setCellValue(relationship);
				Eap.getRow(r).createCell(2).setCellValue(age);
				Eap.getRow(r).createCell(3).setCellValue(comment);

			}
		}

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

			Aap.createRow(27);
			Eap.createRow(27);

			Aap.getRow(27).createCell(0).setCellValue(ReimType);
			Aap.getRow(27).createCell(1).setCellValue(Opening);
			Aap.getRow(27).createCell(2).setCellValue(Credit);
			Aap.getRow(27).createCell(3).setCellValue(Debit);
			Aap.getRow(27).createCell(4).setCellValue(Closing);

			Eap.getRow(27).createCell(0).setCellValue(ReimType);
			Eap.getRow(27).createCell(1).setCellValue(Opening);
			Eap.getRow(27).createCell(2).setCellValue(Credit);
			Eap.getRow(27).createCell(3).setCellValue(Debit);
			Eap.getRow(27).createCell(4).setCellValue(Closing);


		}



		Aap.createRow(3);
		Eap.createRow(3);

		String ApplicationDate=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_lblApplicationDate","value");
		String ClaimType=ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddl_type");
		String taxFree;
		if(TaxFree) {
			taxFree="Yes";
			TaxFreeAmount=(int) Double.parseDouble( ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txt_amount", "value"));
			int RemainTaxFreeAmount= (int) Double.parseDouble(ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txt_total", "value"));
			Eap.getRow(3).createCell(3).setCellValue(TaxFreeAmount);
			Eap.getRow(3).createCell(4).setCellValue(RemainTaxFreeAmount);

			Aap.getRow(3).createCell(3).setCellValue(TaxFreeAmount);
			Aap.getRow(3).createCell(4).setCellValue(RemainTaxFreeAmount);
		}
		else {
			taxFree="No";
			Eap.getRow(3).createCell(3).setCellValue(TaxFreeAmount);
			Aap.getRow(3).createCell(3).setCellValue(TaxFreeAmount);
		}
		int taxAmount=(int) Double.parseDouble(String.valueOf(ad.getRow(2).getCell(2).getNumericCellValue()));
		ds.idSendkeys("ctl00_ContentPlaceHolder2_TxtTaxable_Amount", String.valueOf(taxAmount));
		TaxableAmount=(int) Double.parseDouble(ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_TxtTaxable_Amount","value"));
		TotalAmount	=(int) Double.parseDouble(ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_TxtTotalAmount","value"));
		FinancialYear=ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlFY");
		Regime=ds.idGetText("ctl00_ContentPlaceHolder2_lblRegime");
		BlockPeriod=ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlBlock_Period");
		String c =ad.getRow(2).getCell(3).getStringCellValue();
		ds.idSendkeys("ctl00_ContentPlaceHolder2_txtReason", c);
		ApComment=c;

		try{
			ds.idClick("ctl00_ContentPlaceHolder2_btn_add");

			ds.XpWaitVisible(20, "//button[normalize-space()='OK']");
			ds.xClick("//button[normalize-space()='OK']");
		}
		catch (Exception e) {ds.TakeScreenshot("Unable to save the Reim application");}

		boolean saved= driver.findElement(By.id("ctl00_ContentPlaceHolder2_btn_head_add")).isDisplayed();
		if(saved) {
			userName=ds.idGetText("ctl00_ContentPlaceHolder2_rptLeave_ctl01_lnkEmployee");

			Eap.getRow(3).createCell(0).setCellValue(ApplicationDate);
			Eap.getRow(3).createCell(1).setCellValue(ClaimType);
			Eap.getRow(3).createCell(2).setCellValue(taxFree);
			Eap.getRow(3).createCell(5).setCellValue(TaxableAmount);
			Eap.getRow(3).createCell(6).setCellValue(TotalAmount);
			Eap.getRow(3).createCell(7).setCellValue(FinancialYear);
			Eap.getRow(3).createCell(8).setCellValue(Regime);
			Eap.getRow(3).createCell(9).setCellValue(BlockPeriod);
			Eap.getRow(3).createCell(10).setCellValue(ApComment);



			Aap.getRow(3).createCell(0).setCellValue(ApplicationDate);
			Aap.getRow(3).createCell(1).setCellValue(ClaimType);
			Aap.getRow(3).createCell(2).setCellValue(taxFree);
			Aap.getRow(3).createCell(5).setCellValue(TaxableAmount);
			Aap.getRow(3).createCell(6).setCellValue(TotalAmount);
			Aap.getRow(3).createCell(7).setCellValue(FinancialYear);
			Aap.getRow(3).createCell(8).setCellValue(Regime);
			Aap.getRow(3).createCell(9).setCellValue(BlockPeriod);
			Aap.getRow(3).createCell(10).setCellValue(ApComment);


			FileOutputStream Adfoi = new FileOutputStream(Adconf);
			FileOutputStream Essfoi = new FileOutputStream(ESSconf);

			AdconWB.write(Adfoi);
			ESSconWB.write(Essfoi);

			AdconWB.close();
			ESSconWB.close();

			ds.ESSLogOut();
			//driver.quit();

		}


	}



}

