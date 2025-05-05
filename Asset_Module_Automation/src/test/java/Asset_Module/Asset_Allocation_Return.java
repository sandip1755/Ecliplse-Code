package Asset_Module;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseSetup.DriverSetup;

public class Asset_Allocation_Return {

	static WebDriver driver = DriverSetup.driver;
	static String ConfigFile	 ="C:\\Users\\Heli\\Desktop\\Selenium ScreenShots\\excel fies\\Asset Module\\Asset_Allocation_Return\\Config_File.xlsx";
	static String ApplicationFile="C:\\Users\\Heli\\Desktop\\Selenium ScreenShots\\excel fies\\Asset Module\\Asset_Allocation_Return\\Application and Approval Details.xlsx";

	static String userid="";
	static String date="";
	static String AllocationApprovalID="";
	static String ReturnApprovalID="";
	static String URL ="";
	static String ReturnAsset="";
	static int NoOfAssets;
	static String AppCode="";
	static String returnAppCode="";
	static int NoOfReturnAssets;
	static String allocationTo="";
	static String Allocation_For="";
	static String Type="Allocation";
	static String rType="Return";
	static boolean saved=false;
	static boolean allocation=false;
	static boolean returnSaveApplication=false;




	@Test(priority = 1)
	public static void UserLogin() throws Exception {
		DriverSetup ds= new DriverSetup();
		DriverSetup.ImpWait(15);

		File conf= new File(ConfigFile);
		FileInputStream confis = new FileInputStream(conf);
		Workbook conWB= WorkbookFactory.create(confis);
		Sheet ud= conWB.getSheet("User Details");

		URL= ud.getRow(2).getCell(1).getStringCellValue();
		String userID=  ud.getRow(3).getCell(1).getStringCellValue();
		String password=  ud.getRow(4).getCell(1).getStringCellValue();



		driver.get(URL);
		System.out.println(userID);
		System.out.println(password);
		driver.findElement(By.id("txtusename")).sendKeys(userID);
		driver.findElement(By.id("txtpassword")).sendKeys(password);
		driver.findElement(By.id("btnlogin")).click();


		try {
			Thread.sleep(3000);
			driver.switchTo().alert().accept();
			driver.switchTo().alert().accept();
			driver.switchTo().alert().accept();
			driver.switchTo().alert().accept();
			driver.switchTo().alert().accept();
			driver.switchTo().alert().accept();
		}
		catch (Exception e) {	Thread.sleep(1000);	}

		try {ds.xClick("//div[@id='exampleModalCenter']//span[@class='spanclosemodal'][normalize-space()='×']");}
		catch (Exception e) {	}


		ds.XVisible(20, "//a[@role='button']");  /// Explicitly wait- it will wait untill the given xpath visibility

		boolean login= driver.findElement(By.xpath("//a[@role='button']")).isDisplayed();


		if (login) {
			System.out.println("################ Login Successful ##########");
		} else {System.err.println("################ Login Faild ##########");}

		//
		conWB.close();


	}


	@Test(priority = 2)
	public static void AssetApplicationCreation() throws Exception {


		DriverSetup ds = new DriverSetup();
		DriverSetup.ImpWait(20);

		File conf= new File(ConfigFile);
		FileInputStream confis = new FileInputStream(conf);
		Workbook conWB= WorkbookFactory.create(confis);
		///Sheet ud= conWB.getSheet("User Details");
		Sheet apd= conWB.getSheet("Application details");


		File application= new File(ApplicationFile);
		FileInputStream applicationfis = new FileInputStream(application);
		Workbook applicationWB= WorkbookFactory.create(applicationfis);
		Sheet app= applicationWB.getSheet("Application details");

		app.createRow(2);

		ds.xClick("//a[@class='sidebar-toggle']");

		ds.ltClick("Claim");
		Thread.sleep(500);
		ds.ltClick("Asset");
		Thread.sleep(500);
		ds.ltClick("Asset Application");

		ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");

		date=ds.idGetText("ctl00_ContentPlaceHolder2_lblApplicationDate");
		Allocation_For=apd.getRow(2).getCell(0).getStringCellValue();
		allocationTo=apd.getRow(2).getCell(1).getStringCellValue();
		app.getRow(2).createCell(0).setCellValue(Allocation_For);


		app.getRow(2).createCell(2).setCellValue("No");


		if(Allocation_For.equalsIgnoreCase("Employee")){

			ds.xClick("//label[@for='ctl00_ContentPlaceHolder2_rbtAllocation_0']");
			app.getRow(2).createCell(1).setCellValue(ds.idGetText("ctl00_ContentPlaceHolder2_lblemp"));

		}
		else if(Allocation_For.equalsIgnoreCase("Branch")) {

			ds.xClick("//label[@for='ctl00_ContentPlaceHolder2_rbtAllocation_1']");
			Select n = new Select(driver.findElement(By.id("ctl00_ContentPlaceHolder2_ddlbranch")));
			n.selectByVisibleText(allocationTo);
			app.getRow(2).createCell(1).setCellValue(allocationTo);
		}
		else if(Allocation_For.equalsIgnoreCase("Department")) {

			ds.xClick("//label[@for='ctl00_ContentPlaceHolder2_rbtAllocation_2']");
			Select n = new Select(driver.findElement(By.id("ctl00_ContentPlaceHolder2_ddldept")));
			n.selectByVisibleText(allocationTo);
			app.getRow(2).createCell(1).setCellValue(allocationTo);

		}
		String allAssets="No";

		allAssets= apd.getRow(2).getCell(3).getStringCellValue();

		if(allAssets.equalsIgnoreCase("Yes"))
		{	ds.idClick("ctl00_ContentPlaceHolder2_ChckboxVertical");
		app.getRow(2).createCell(3).setCellValue("Yes");

		}

		else {
			app.getRow(2).createCell(3).setCellValue("No");
			NoOfAssets=(int)apd.getRow(2).getCell(4).getNumericCellValue();

			for(int i=1;i<=NoOfAssets;i++) {

				String Asset=apd.getRow(1+i).getCell(5).getStringCellValue();

				for(int k=1;k<=100;k++) {
					Thread.sleep(200);
					String AN= ds.XpGetText("//table[@id='Table6']/tbody[1]/tr["+k+"]/td[2]");
					System.out.println("Expected: "+Asset);
					System.out.println("Actual: "+AN);
					if(Asset.equalsIgnoreCase(AN)) {

						try {
							boolean selected= driver.findElement(By.id("ctl00_ContentPlaceHolder2_RptAsset_ctl0"+k+"_chkasset")).isSelected();
							if(!selected) { ds.idClick("ctl00_ContentPlaceHolder2_RptAsset_ctl0"+k+"_chkasset"); }

						} catch (Exception e) {
							boolean selected= driver.findElement(By.id("ctl00_ContentPlaceHolder2_RptAsset_ctl"+k+"_chkasset")).isSelected();
							if(!selected) { ds.idClick("ctl00_ContentPlaceHolder2_RptAsset_ctl"+k+"_chkasset"); }
						}
						app.getRow(2).createCell(4).setCellValue(i);


						if(i==1) {
							app.getRow(2).createCell(5).setCellValue(AN);
						}
						else {
							app.createRow(1+i);
							app.getRow(i+1).createCell(5).setCellValue(AN);
						}
						break;

					}
				}
			}
		}
		String remark=apd.getRow(2).getCell(6).getStringCellValue();
		ds.idSendkeys("ctl00_ContentPlaceHolder2_txtRemarks", remark);
		app.getRow(2).createCell(6).setCellValue(remark);
		app.getRow(2).createCell(8).setCellValue(date);

		ds.idClick("ctl00_ContentPlaceHolder2_btnAdd");

		boolean saved=false;
		String Message = ds.idGetText("swal2-title");
		if(Message.equalsIgnoreCase("Records Saved Successfully.")) {
			ds.xClick("//button[normalize-space()='OK']");
			saved=true;
		}
		else {ds.TakeScreenshot("Unable to save the Asset application ");}

		if(saved) {
			int ap1 = 0;
			int ap2 = 0;
			try {
				ds.idClick("ctl00_ContentPlaceHolder2_rptapplication_ctl00_lbtnlocId");
				Thread.sleep(1000);
				ap1=Integer.parseInt(ds.idGetText("ctl00_ContentPlaceHolder2_rptapplication_ctl01_lbtnBranchName"));
				ap2=Integer.parseInt(ds.idGetText("ctl00_ContentPlaceHolder2_rptapplication_ctl02_lbtnBranchName"));
				if(ap1>ap2) {AppCode=String.valueOf(ap1);}
				else {
					ds.idClick("ctl00_ContentPlaceHolder2_rptapplication_ctl00_lbtnlocId");
					Thread.sleep(1000);
					ap1=Integer.parseInt(ds.idGetText("ctl00_ContentPlaceHolder2_rptapplication_ctl01_lbtnBranchName"));
					AppCode=String.valueOf(ap1);
				}

			}catch (Exception e) {
				ap1=Integer.parseInt(ds.idGetText("ctl00_ContentPlaceHolder2_rptapplication_ctl01_lbtnBranchName"));
				AppCode=String.valueOf(ap1);
			}
			System.out.println(AppCode);
			app.getRow(2).createCell(7).setCellValue(AppCode);

			userid=ds.XpGetText("//table[@id='tblAsset']/tbody[1]/tr[1]/td[4]");
			String type = ds.XpGetText("//table[@id='tblAsset']/tbody[1]/tr[1]/td[10]");
			if(!type.contains("All")) {
				DriverSetup.makeRed("xpath", "//table[@id='tblAsset']/tbody[1]/tr[1]/td[10]");
				ds.TakeScreenshot("Allocation Type showing Wrong");
			}

			FileOutputStream fos= new FileOutputStream(application);
			applicationWB.write(fos);
			applicationWB.close();
			ds.LogOut();
			Thread.sleep(5000);


		}



	}

	@Test(priority = 3,dependsOnMethods = "AssetApplicationCreation")
	public static void assetApproval() throws Exception {


		File conf= new File(ConfigFile);
		FileInputStream confis = new FileInputStream(conf);
		Workbook conWB= WorkbookFactory.create(confis);
		Sheet ud= conWB.getSheet("User Details");


		File application= new File(ApplicationFile);
		FileInputStream applicationfis = new FileInputStream(application);
		Workbook applicationWB= WorkbookFactory.create(applicationfis);
		Sheet app= applicationWB.getSheet("Application details");
		Sheet apr= applicationWB.getSheet("Approver Response");


		String userID=  ud.getRow(7).getCell(1).getStringCellValue();
		String password=  ud.getRow(7).getCell(2).getStringCellValue();

		System.out.println(userID);
		System.out.println(password);
		DriverSetup ds = new DriverSetup();
		DriverSetup.ImpWait(20);


		try {
			driver.findElement(By.id("txtusename")).sendKeys(userID);
			driver.findElement(By.id("txtpassword")).sendKeys(password);
			driver.findElement(By.id("btnlogin")).click();
		}
		catch (Exception e) {

			ds.xSendkeys("//input[@id='txtusename']", userID);
			ds.xSendkeys("//input[@id='txtpassword']", password);
			ds.xClick("//input[@id='btnlogin']");
		}
		Thread.sleep(3000);

		try {

			for(int i=1;i<=10;i++) {
				ds.acceptAlert();
				Thread.sleep(2000);
			}
		}
		catch (Exception e) {	}

		Thread.sleep(3000);



		boolean pic= false;

		ds.xClick("//span[normalize-space()='Loan/Claim']");
		ds.xClick("//span[normalize-space()='Asset']");
		ds.xClick("//span[normalize-space()='Asset Approval']");
		{
			Select id=new Select(driver.findElement(By.id("ctl00_ContentPlaceHolder2_ddlsearch_asset")));
			id.selectByVisibleText("Employee Code");
			ds.idSendkeys("ctl00_ContentPlaceHolder2_txtsearchasset", Asset_Allocation_Return.userid);
			ds.idClick("ctl00_ContentPlaceHolder2_btnsearch_Loan");
		}

		try {
			for(int i=1;i<=15;i++) {

				String id="";
				try {
					id=ds.idGetText("ctl00_ContentPlaceHolder2_rptapplication_ctl0"+i+"_lbtnBranchName");
				}catch (Exception e) {
					id = ds.idGetText("ctl00_ContentPlaceHolder2_rptapplication_ctl"+i+"_lbtnBranchName");
				}

				if(id.equalsIgnoreCase(Asset_Allocation_Return.AppCode)) {
					try {
						ds.idClick("ctl00_ContentPlaceHolder2_rptapplication_ctl0"+i+"_lbtnBranchName");
					}catch (Exception e) {
						ds.idClick("ctl00_ContentPlaceHolder2_rptapplication_ctl"+i+"_lbtnBranchName");
					}
					break;
				}
			}
		}catch (Exception e) {
			ds.TakeScreenshot("Unabel to Find the Asset application ID ");
		}
		apr.createRow(2);

		String allocationType=app.getRow(2).getCell(0).getStringCellValue();

		if(allocationType.equalsIgnoreCase("Employee")) {

			boolean s= driver.findElement(By.id("ctl00_ContentPlaceHolder2_rblallocation_0")).isSelected();
			String value=ds.idDisDrp("ctl00_ContentPlaceHolder2_ddlEmp");
			apr.getRow(2).createCell(4).setCellValue(value);

			if(s) {
				apr.getRow(2).createCell(3).setCellValue("Employee");
			}
			else {
				DriverSetup.makeRed("xpath", "//label[normalize-space()='Employee']");
				apr.getRow(2).createCell(3).setCellValue(allocationType);
				pic=true;
			}
		}


		else if(allocationType.equalsIgnoreCase("Branch")) {
			boolean s= driver.findElement(By.id("ctl00_ContentPlaceHolder2_rblallocation_1")).isSelected();
			String value=ds.idDisDrp("ctl00_ContentPlaceHolder2_ddlbranch");
			apr.getRow(2).createCell(4).setCellValue(value);
			if(!value.equalsIgnoreCase(Asset_Allocation_Return.allocationTo)) {
				DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_ddlbranch");
				pic=true;
			}else {DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_ddlbranch");}

			if(s) {
				apr.getRow(2).createCell(3).setCellValue("Branch");
			}
			else {
				DriverSetup.makeRed("xpath", "//label[normalize-space()='Branch']");
				apr.getRow(2).createCell(3).setCellValue(allocationType);
				pic=true;
			}
		}


		else if(allocationType.equalsIgnoreCase("Department")) {

			boolean s= driver.findElement(By.id("ctl00_ContentPlaceHolder2_rblallocation_2")).isSelected();
			String value=ds.idDisDrp("ctl00_ContentPlaceHolder2_ddldept");
			apr.getRow(2).createCell(4).setCellValue(value);

			if(!value.equalsIgnoreCase(Asset_Allocation_Return.allocationTo)) {
				DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_ddldept");
				pic=true;
			}else {DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_ddldept");}

			if(s) {
				apr.getRow(2).createCell(3).setCellValue("Department");
			}
			else {
				DriverSetup.makeRed("xpath", "//label[normalize-space()='Department']");
				apr.getRow(2).createCell(3).setCellValue(allocationType);
				pic=true;
			}
		}





		String Comments="Approved By Automation Software";
		ds.idSendkeys("ctl00_ContentPlaceHolder2_txtcomments", Comments);

		String appcode= ds.idGetText("ctl00_ContentPlaceHolder2_lblApplicationCode");
		String type= ds.idGetText("ctl00_ContentPlaceHolder2_lbltype");
		String date= ds.idGetText("ctl00_ContentPlaceHolder2_lblappldate");
		String appliedBy= ds.idGetText("ctl00_ContentPlaceHolder2_lblappliedby");
		String ApprovedBy= ds.idGetText("ctl00_ContentPlaceHolder2_lblemp");


		apr.getRow(2).createCell(0).setCellValue(appcode);
		apr.getRow(2).createCell(1).setCellValue(type);
		apr.getRow(2).createCell(2).setCellValue(date);
		apr.getRow(2).createCell(5).setCellValue(appliedBy);
		apr.getRow(2).createCell(6).setCellValue(ApprovedBy);
		apr.getRow(2).createCell(7).setCellValue(Comments);

		if(!appcode.equalsIgnoreCase(Asset_Allocation_Return.AppCode)) {
			DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_lblApplicationCode");
			pic=true;
		}else {DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_lblApplicationCode");}

		if(!type.equalsIgnoreCase("Allocation")) {
			DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_lbltype");
			pic=true;
		}else {DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_lbltype");}

		if(!date.equalsIgnoreCase(Asset_Allocation_Return.date)) {
			DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_lblappldate");
			pic=true;
		}else {DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_lblappldate");}

		if(!appliedBy.contains(Asset_Allocation_Return.userid)) {
			DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_lblappliedby");
			pic=true;
		}else {DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_lblappliedby");}

		ds.TakeScreenshot("Asset approval profile details validation ");

		for(int i =1; i<=Asset_Allocation_Return.NoOfAssets;i++) {
			int r=i+6;
			apr.createRow(r);

			String a1 = ds.idGetText("ctl00_ContentPlaceHolder2_rptasset_ctl0"+i+"_lnkAsset_Name");

			for(int k =1; k<=Asset_Allocation_Return.NoOfAssets;k++) {

				String a2= app.getRow(k+1).getCell(5).getStringCellValue();

				if(a1.equalsIgnoreCase(a2)) {
					DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_rptasset_ctl0"+i+"_lnkAsset_Name");
					apr.getRow(r).createCell(0).setCellValue(a2);

					try {
						Select brand = new Select(driver.findElement(By.id("ctl00_ContentPlaceHolder2_rptasset_ctl0"+i+"_ddlbrand")));
						brand.selectByIndex(1);
						Thread.sleep(2000);
						String b=ds.idDisDrp("ctl00_ContentPlaceHolder2_rptasset_ctl0"+i+"_ddlbrand");
						apr.getRow(r).createCell(1).setCellValue(b);

						try {
							Thread.sleep(2000);
							Select AC = new Select(driver.findElement(By.id("ctl00_ContentPlaceHolder2_rptasset_ctl0"+i+"_ddlassetcode")));
							AC.selectByIndex(1);
							Thread.sleep(1000);
							String ac=ds.idDisDrp("ctl00_ContentPlaceHolder2_rptasset_ctl0"+i+"_ddlassetcode");
							apr.getRow(r).createCell(2).setCellValue(ac);

							try {
								Thread.sleep(1000);
								String Sno= ds.idGetText("ctl00_ContentPlaceHolder2_rptasset_ctl0"+i+"_lblserialno");
								String MNo=ds.idGetText("ctl00_ContentPlaceHolder2_rptasset_ctl0"+i+"_lblModel");
								String AqDate=ds.idGetText("ctl00_ContentPlaceHolder2_rptasset_ctl0"+i+"_lblpurdate");
								String adate= ds.idGetText("ctl00_ContentPlaceHolder2_lblapproveDate");
								String Adate=adate.replace("/", "");
								driver.findElement(By.id("ctl00_ContentPlaceHolder2_rptasset_ctl0"+i+"_calFromDate")).sendKeys(Keys.ARROW_UP,Adate);



								apr.getRow(r).createCell(3).setCellValue(Sno);
								apr.getRow(r).createCell(4).setCellValue(MNo);
								apr.getRow(r).createCell(5).setCellValue(AqDate);
								apr.getRow(r).createCell(6).setCellValue(adate);
								apr.getRow(r).createCell(7).setCellValue("Approved");
								apr.getRow(7).createCell(8).setCellValue(i);

								boolean check = driver.findElement(By.id("ctl00_ContentPlaceHolder2_rptasset_ctl0"+i+"_chkselect")).isSelected();
								if(!check) {
									ds.idClick("ctl00_ContentPlaceHolder2_rptasset_ctl0"+i+"_chkselect");
								}
							}
							catch (Exception e) {

							}

						} catch (Exception e) {
							DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_rptasset_ctl0"+i+"_ddlassetcode");
							pic=true;
							System.err.println("Asset Code Not Available for record "+i);
							apr.getRow(r).createCell(2).setCellValue("Asset Code Not Available ");
							apr.getRow(r).createCell(7).setCellValue("Rejected");
							Select status=new Select (driver.findElement(By.id("ctl00_ContentPlaceHolder2_rptasset_ctl0"+i+"_ddlstatus")));
							status.selectByIndex(1);
							ds.idClick("ctl00_ContentPlaceHolder2_rptasset_ctl0"+i+"_chkselect");
							break;
						}

					}
					catch (Exception e) {
						DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_rptasset_ctl0"+i+"_ddlbrand");
						pic=true;
						System.err.println("Brand Not Available for record "+i);
						apr.getRow(r).createCell(1).setCellValue("Brand Not Available");
						apr.getRow(r).createCell(7).setCellValue("Rejected");
						Select status=new Select (driver.findElement(By.id("ctl00_ContentPlaceHolder2_rptasset_ctl0"+i+"_ddlstatus")));
						status.selectByIndex(1);
						ds.idClick("ctl00_ContentPlaceHolder2_rptasset_ctl0"+i+"_chkselect");
						break;
					}
				}
			}
		}

		if(pic) {
			ds.TakeScreenshot("data Missmatch in asset approval");
		}else {ds.TakeScreenshot("data in asset approval ");}


		ds.idClick("ctl00_ContentPlaceHolder2_btnAdd");
		try {
			Thread.sleep(3000);
			ds.idClick("ctl00_ContentPlaceHolder2_btnAdd");
		} catch (Exception e) {	}


		try {
			ds.xClick("//button[normalize-space()='OK']");
			saved=true;
		} catch (Exception e) {
			ds.TakeScreenshot("Unabel to save the Asset approve ");
			System.err.println("Unabel to save the Asset approve ");
		}


		FileOutputStream fos= new FileOutputStream(application);
		applicationWB.write(fos);

	}

	@Test(priority = 4, dependsOnMethods = "assetApproval")
	public static void AdminAssetApproval() throws Exception {
		DriverSetup ds= new DriverSetup();
		boolean pic=false;


		File application= new File(ApplicationFile);
		FileInputStream applicationfis = new FileInputStream(application);
		Workbook applicationWB= WorkbookFactory.create(applicationfis);
		Sheet app= applicationWB.getSheet("Application details");
		Sheet apr= applicationWB.getSheet("Approver Response");

		if(saved) {

			String allocationType=app.getRow(2).getCell(0).getStringCellValue();

			ds.xClick("//span[normalize-space()='Loan/Claim']");
			ds.xClick("//span[normalize-space()='Asset']");
			ds.xClick("//span[normalize-space()='Admin Asset Approval']");


			Select drp = new Select(driver.findElement(By.id("ctl00_ContentPlaceHolder2_ddlsearch_asset")));

			if(allocationType.equalsIgnoreCase("Employee")) {
				drp.selectByVisibleText("Employee Code");
				ds.idSendkeys("ctl00_ContentPlaceHolder2_txtsearchasset", Asset_Allocation_Return.userid);
				ds.idClick("ctl00_ContentPlaceHolder2_btnsearch_Loan");
			}

			else if(allocationType.equalsIgnoreCase("Branch")) {
				drp.selectByVisibleText("Branch");
				ds.idSendkeys("ctl00_ContentPlaceHolder2_txtsearchasset", Asset_Allocation_Return.allocationTo);
				ds.idClick("ctl00_ContentPlaceHolder2_btnsearch_Loan");
			}

			else if(allocationType.equalsIgnoreCase("Department")) {
				drp.selectByVisibleText("Department");
				ds.idSendkeys("ctl00_ContentPlaceHolder2_txtsearchasset", Asset_Allocation_Return.allocationTo);
				ds.idClick("ctl00_ContentPlaceHolder2_btnsearch_Loan");
			}

			///////////// Searching the application details in the Admin asset approval page
			{
				ds.idClick("ctl00_ContentPlaceHolder2_rptapplication_ctl00_lbtnlocId");
				boolean a=false;
				try {
					a=driver.findElement(By.id("ctl00_ContentPlaceHolder2_rptapplication_ctl02_chkgvselect")).isDisplayed();
				} catch (Exception e) {
					a=false;
				}

				if(a) {
					int a1=Integer.parseInt(ds.idGetText("ctl00_ContentPlaceHolder2_rptapplication_ctl01_lnkAsset_Approval_ID"));
					int a2=Integer.parseInt(ds.idGetText("ctl00_ContentPlaceHolder2_rptapplication_ctl02_lnkAsset_Approval_ID"));

					if(!(a1>a2)) {
						ds.idClick("ctl00_ContentPlaceHolder2_rptapplication_ctl00_lbtnlocId");
					}
				}

				///// Going inside the application if user id is showing in the record

				AllocationApprovalID=ds.idGetText("ctl00_ContentPlaceHolder2_rptapplication_ctl01_lnkAsset_Approval_ID");

				String b=ds.XpGetText("//table[@id='tblAssetApproval']/tbody[1]/tr[2]/td[10]");
				if(b.contains(Asset_Allocation_Return.userid)) {
					ds.idClick("ctl00_ContentPlaceHolder2_rptapplication_ctl01_btnShow");

					int limit = (int)apr.getRow(7).getCell(8).getNumericCellValue();

					for(int j=1;j<=limit;j++) {
						String an = ds.XpGetText("//table[@id='tblrp1']/tbody[1]/tr["+(j+1)+"]/td[1]");
						String ac = ds.XpGetText("//table[@id='tblrp1']/tbody[1]/tr["+(j+1)+"]/td[2]");
						String br = ds.XpGetText("//table[@id='tblrp1']/tbody[1]/tr["+(j+1)+"]/td[3]");
						String md = ds.XpGetText("//table[@id='tblrp1']/tbody[1]/tr["+(j+1)+"]/td[4]");
						String sno = ds.XpGetText("//table[@id='tblrp1']/tbody[1]/tr["+(j+1)+"]/td[5]");

						String aqd ="";
						try{aqd = ds.XpGetText("//table[@id='tblrp1']/tbody[1]/tr["+(j+1)+"]/td[7]");}
						catch (Exception e) {	}

						String ald = ds.XpGetText("//table[@id='tblrp1']/tbody[1]/tr["+(j+1)+"]/td[10]");

						String AN=	apr.getRow(j+6).getCell(0).getStringCellValue();
						String BR=	apr.getRow(j+6).getCell(1).getStringCellValue();
						String AC=	apr.getRow(j+6).getCell(2).getStringCellValue();
						String Sno=	apr.getRow(j+6).getCell(3).getStringCellValue();
						String MD=	apr.getRow(j+6).getCell(4).getStringCellValue();
						String AQD="";
						try{AQD=	apr.getRow(j+6).getCell(5).getStringCellValue();}
						catch (Exception e) {	}
						String ALD=	apr.getRow(j+6).getCell(6).getStringCellValue();

						pic=false;

						if(!an.equalsIgnoreCase(AN)) {
							DriverSetup.makeRed("xpath", "//table[@id='tblrp1']/tbody[1]/tr["+(j+1)+"]/td[1]");
							pic=true;
						}else{
							DriverSetup.makeGreen("xpath", "//table[@id='tblrp1']/tbody[1]/tr["+(j+1)+"]/td[1]");
							pic=true;
						}

						if(!ac.equalsIgnoreCase(AC)) {
							DriverSetup.makeRed("xpath", "//table[@id='tblrp1']/tbody[1]/tr["+(j+1)+"]/td[2]");
							pic=true;
						}else{
							DriverSetup.makeGreen("xpath", "//table[@id='tblrp1']/tbody[1]/tr["+(j+1)+"]/td[2]");
							pic=true;
						}

						if(!br.equalsIgnoreCase(BR)) {
							DriverSetup.makeRed("xpath", "//table[@id='tblrp1']/tbody[1]/tr["+(j+1)+"]/td[3]");
							pic=true;
						}else{
							DriverSetup.makeGreen("xpath", "//table[@id='tblrp1']/tbody[1]/tr["+(j+1)+"]/td[3]");
							pic=true;
						}

						if(!sno.equalsIgnoreCase(Sno)) {
							DriverSetup.makeRed("xpath", "//table[@id='tblrp1']/tbody[1]/tr["+(j+1)+"]/td[5]");
							pic=true;
						}else{
							DriverSetup.makeGreen("xpath", "//table[@id='tblrp1']/tbody[1]/tr["+(j+1)+"]/td[5]");
							pic=true;
						}

						if(!md.equalsIgnoreCase(MD)) {
							DriverSetup.makeRed("xpath", "//table[@id='tblrp1']/tbody[1]/tr["+(j+1)+"]/td[4]");
							pic=true;
						}else{
							DriverSetup.makeGreen("xpath", "//table[@id='tblrp1']/tbody[1]/tr["+(j+1)+"]/td[4]");
							pic=true;
						}

						if(!aqd.equalsIgnoreCase(AQD)) {
							DriverSetup.makeRed("xpath", "//table[@id='tblrp1']/tbody[1]/tr["+(j+1)+"]/td[7]");
							pic=true;
						}else{
							DriverSetup.makeGreen("xpath", "//table[@id='tblrp1']/tbody[1]/tr["+(j+1)+"]/td[7]");
							pic=true;
						}

						if(!ald.equalsIgnoreCase(ALD)) {
							DriverSetup.makeRed("xpath", "//table[@id='tblrp1']/tbody[1]/tr["+(j+1)+"]/td[10]");
							pic=true;
						}else{
							DriverSetup.makeGreen("xpath", "//table[@id='tblrp1']/tbody[1]/tr["+(j+1)+"]/td[10]");
							pic=true;
						}

					}
					if(pic) {
						ds.TakeScreenshot("Approved data in Admin asset approval ");
					}

					ds.xClick("//img[@title='Close']");

					try {
						ds.idClick("ctl00_ContentPlaceHolder2_rptapplication_ctl01_lnkAsset_Approval_ID");

						String appCode=ds.idGetText("ctl00_ContentPlaceHolder2_lblApplicationCode");
						String apptype=ds.idDisDrp("ctl00_ContentPlaceHolder2_ddlType");
						String apldate=ds.idGetText("ctl00_ContentPlaceHolder2_lblappldate");
						String apBy=ds.idGetText("ctl00_ContentPlaceHolder2_lblappliedby");
						String arBy=ds.idGetText("ctl00_ContentPlaceHolder2_lblemp");
						String Comm=ds.idGetText("ctl00_ContentPlaceHolder2_txtcomments");

						String AppCode= apr.getRow(2).getCell(0).getStringCellValue();
						String Apptype= apr.getRow(2).getCell(1).getStringCellValue();
						String Apldate= apr.getRow(2).getCell(2).getStringCellValue();
						String AlFor=   apr.getRow(2).getCell(3).getStringCellValue();
						String AsTo=    apr.getRow(2).getCell(4).getStringCellValue();
						String ArBy=    apr.getRow(2).getCell(6).getStringCellValue();
						String Commn=   apr.getRow(2).getCell(7).getStringCellValue();

						String alFor="";
						String asTo="";
						{
							pic = false;

							if(driver.findElement(By.id("ctl00_ContentPlaceHolder2_rblallocation_0")).isSelected())
							{
								alFor=ds.XpGetText("//label[@for='ctl00_ContentPlaceHolder2_rblallocation_0']");
								asTo=ds.idDisDrp("ctl00_ContentPlaceHolder2_ddlEmp");
								if(!alFor.equalsIgnoreCase(AlFor)) {
									DriverSetup.makeRed("xpath", "//label[@for='ctl00_ContentPlaceHolder2_rblallocation_0']");
									pic=true;
								}else {DriverSetup.makeGreen("xpath", "//label[@for='ctl00_ContentPlaceHolder2_rblallocation_0']");}

								if(!asTo.equalsIgnoreCase(AsTo)) {
									DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_ddlEmp");
									pic=true;
								}else {DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_ddlEmp");}
							}

							else if(driver.findElement(By.id("ctl00_ContentPlaceHolder2_rblallocation_1")).isSelected())
							{
								alFor=ds.XpGetText("//label[@for='ctl00_ContentPlaceHolder2_rblallocation_1']");
								asTo=ds.idDisDrp("ctl00_ContentPlaceHolder2_ddlbranch");
								if(!alFor.equalsIgnoreCase(AlFor)) {
									DriverSetup.makeRed("xpath", "//label[@for='ctl00_ContentPlaceHolder2_rblallocation_1']");
									pic=true;
								}else {DriverSetup.makeGreen("xpath", "//label[@for='ctl00_ContentPlaceHolder2_rblallocation_1']");}

								if(!asTo.equalsIgnoreCase(AsTo)) {
									DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_ddlbranch");
									pic=true;
								}else {DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_ddlbranch");}
							}

							else if(driver.findElement(By.id("ctl00_ContentPlaceHolder2_rblallocation_2")).isSelected())
							{
								alFor=ds.XpGetText("//label[@for='ctl00_ContentPlaceHolder2_rblallocation_2']");
								asTo=ds.idDisDrp("ctl00_ContentPlaceHolder2_ddldept");
								if(!alFor.equalsIgnoreCase(AlFor)) {
									DriverSetup.makeRed("xpath", "//label[@for='ctl00_ContentPlaceHolder2_rblallocation_2']");
									pic=true;
								}else {DriverSetup.makeGreen("xpath", "//label[@for='ctl00_ContentPlaceHolder2_rblallocation_2']");}

								if(!asTo.equalsIgnoreCase(AsTo)) {
									DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_ddldept");
									pic=true;
								}else {DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_ddldept");}
							}
						}



						if(!appCode.equalsIgnoreCase(AppCode)) {
							DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_lblApplicationCode");
							pic=true;
						}else {DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_lblApplicationCode");}

						if(!apptype.equalsIgnoreCase(Apptype)) {
							DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_ddlType");
							pic=true;
						}else {DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_ddlType");}

						if(!apldate.equalsIgnoreCase(Apldate)) {
							DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_lblappldate");
							pic=true;
						}else {DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_lblappldate");}

						if(!apBy.contains(userid)) {
							DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_lblappliedby");
							pic=true;
						}else {DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_lblappliedby");}

						if(!arBy.equalsIgnoreCase(ArBy)) {
							DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_lblemp");
							pic=true;
						}else {DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_lblemp");}

						if(!Comm.equalsIgnoreCase(Commn)) {
							DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_txtcomments");
							pic=true;
						}else {DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_txtcomments");}

						if(pic) {
							ds.TakeScreenshot("data Missmatch in Admin aproval details ");
						}

						int recs=(int)app.getRow(2).getCell(4).getNumericCellValue();
						pic=false;
						for(int i=1;i<=recs;i++) {

							int r=i+6;
							String status=apr.getRow(r).getCell(7).getStringCellValue();

							System.out.println("Record "+i+" Status is: "+status);

							if(status.equalsIgnoreCase("Approved")) {
								String asset=		apr.getRow(r).getCell(0).getStringCellValue();
								String brand=		apr.getRow(r).getCell(1).getStringCellValue();
								String assetCode=	apr.getRow(r).getCell(2).getStringCellValue();
								String Sno=			apr.getRow(r).getCell(3).getStringCellValue();
								String model=		apr.getRow(r).getCell(4).getStringCellValue();
								String aqDate="";
								try {
									aqDate=	apr.getRow(r).getCell(5).getStringCellValue();
								} catch (Exception e) {		}

								String alDate=		apr.getRow(r).getCell(6).getStringCellValue();

								for(int k=1;k<=recs;i++) {

									String assetName=ds.idGetText("ctl00_ContentPlaceHolder2_gv_AssetDetails_ctl0"+(k+1)+"_lblAssetName");

									if(asset.equalsIgnoreCase(assetName)) {

										String Brand=	 ds.idGetText("ctl00_ContentPlaceHolder2_gv_AssetDetails_ctl0"+(k+1)+"_lblBrandName");
										String AssetCode=ds.idGetText("ctl00_ContentPlaceHolder2_gv_AssetDetails_ctl0"+(k+1)+"_lblAssetCode");
										String SNo=		 ds.idGetText("ctl00_ContentPlaceHolder2_gv_AssetDetails_ctl0"+(k+1)+"_lblSerialNo");
										String Model=	 ds.idGetText("ctl00_ContentPlaceHolder2_gv_AssetDetails_ctl0"+(k+1)+"_lblModel");
										String AqDate=	 ds.idGetText("ctl00_ContentPlaceHolder2_gv_AssetDetails_ctl0"+(k+1)+"_lblPurchaseDate");
										String AlDate=	 ds.idGetText("ctl00_ContentPlaceHolder2_gv_AssetDetails_ctl0"+(k+1)+"_lblAllocationDate");


										DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_gv_AssetDetails_ctl0"+(k+1)+"_lblAssetName");

										if(!Brand.equalsIgnoreCase(brand)) {
											DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_gv_AssetDetails_ctl0"+(k+1)+"_lblBrandName");
											pic=true;
										}else {DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_gv_AssetDetails_ctl0"+(k+1)+"_lblBrandName");}

										if(!AssetCode.equalsIgnoreCase(assetCode)) {
											DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_gv_AssetDetails_ctl0"+(k+1)+"_lblAssetCode");
											pic=true;
										}else {DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_gv_AssetDetails_ctl0"+(k+1)+"_lblAssetCode");}

										if(!SNo.equalsIgnoreCase(Sno)) {
											DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_gv_AssetDetails_ctl0"+(k+1)+"_lblSerialNo");
											pic=true;
										}else {DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_gv_AssetDetails_ctl0"+(k+1)+"_lblSerialNo");}

										if(!Model.equalsIgnoreCase(model)) {
											DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_gv_AssetDetails_ctl0"+(k+1)+"_lblModel");
											pic=true;
										}else {DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_gv_AssetDetails_ctl0"+(k+1)+"_lblModel");}

										if(!AqDate.equalsIgnoreCase(aqDate)) {
											DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_gv_AssetDetails_ctl0"+(k+1)+"_lblPurchaseDate");
											pic=true;
										}else {DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_gv_AssetDetails_ctl0"+(k+1)+"_lblPurchaseDate");}

										if(!AlDate.equalsIgnoreCase(alDate)) {
											DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_gv_AssetDetails_ctl0"+(k+1)+"_lblAllocationDate");
											pic=true;
										}else {DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_gv_AssetDetails_ctl0"+(k+1)+"_lblAllocationDate");}


										break;
									}
								}
							}
							if(!status.equalsIgnoreCase("Approved")) {

								for(int j=1;j<=recs;j++) {

									String asset=apr.getRow(r).getCell(0).getStringCellValue();
									String assetName=ds.idGetText("ctl00_ContentPlaceHolder2_gv_AssetDetails_ctl0"+(j+1)+"_lblAssetName");
									if(asset.equalsIgnoreCase(assetName)) {
										DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_gv_AssetDetails_ctl0"+(j+1)+"_lblAssetName");
										break;
									}
								}
							}
							if(pic) {
								ds.TakeScreenshot("Asset details showing Wrong ");
							}else {ds.TakeScreenshot("Admin Approval Asset details ");}
						}

					} catch (Exception e) {
						System.err.println("Unable to perform the admin approved application details");
					}
				}
				else {
					System.out.println("Application not found in the Admin Asset approval ");
					DriverSetup.makeRed("xpath", "//table[@id='tblAssetApproval']/tbody[1]");
					ds.TakeScreenshot("Application not found in the Admin Asset approval ");

				}

			}

		}
		else {System.err.println("Asset Application Not Saved/Approved");}

	}

	@Test(priority = 5,dependsOnMethods = "AdminAssetApproval")
	public static void AssetReport() throws Exception {
		DriverSetup ds= new DriverSetup();
		DriverSetup.ImpWait(20);

		File application= new File(ApplicationFile);
		FileInputStream applicationfis = new FileInputStream(application);
		Workbook applicationWB= WorkbookFactory.create(applicationfis);
		Sheet app= applicationWB.getSheet("Application details");
		Sheet apr= applicationWB.getSheet("Approver Response");

		String allocationType=app.getRow(2).getCell(0).getStringCellValue();
		String allocationTo=app.getRow(2).getCell(1).getStringCellValue();

		ds.xClick("//span[normalize-space()='Reports']");
		ds.xClick("//span[contains(text(),'Loan/Claim/Asset Reports')]");
		ds.xClick("//a[normalize-space()='Asset Allocation Report']");
		Thread.sleep(2000);


		if(allocationType.equalsIgnoreCase("Employee")) {
			ds.idDropDown("ctl00_ContentPlaceHolder1_ddlalloc", "Employee Asset");
		}
		else if(allocationType.equalsIgnoreCase("Branch")) {
			ds.idDropDown("ctl00_ContentPlaceHolder1_ddlalloc", "Branch Asset");
			ds.idDropDown("ctl00_ContentPlaceHolder1_ddlBranch", allocationTo);
		}
		else if(allocationType.equalsIgnoreCase("Department")) {
			ds.idDropDown("ctl00_ContentPlaceHolder1_ddlalloc", "Department Asset");
			ds.idDropDown("ctl00_ContentPlaceHolder1_ddlDepartment", allocationTo);
		}


		String fromdate=apr.getRow(2).getCell(2).getStringCellValue().replace("/", "");
		String todate=apr.getRow(7).getCell(6).getStringCellValue().replace("/", "");

		ds.idSendkeys("ctl00_ContentPlaceHolder1_WucFromDate", fromdate);
		ds.idSendkeys("ctl00_ContentPlaceHolder1_WucToDate", todate);


		ds.idDropDown("ctl00_ContentPlaceHolder1_ddl_Allowance", "Allocation");
		ds.idDropDown("ctl00_ContentPlaceHolder1_ddlExport", "EXCELRECORD");
		Thread.sleep(1000);
		ds.idClick("ctl00_ContentPlaceHolder1_btnview");


		Thread.sleep(15000);

		String downloadedFile=ds.LatestDownloadedFile();

		File downfile= new File(downloadedFile);
		FileInputStream downfis = new FileInputStream(downfile);
		Workbook downWB= WorkbookFactory.create(downfis);
		Sheet data= downWB.getSheet("Sheet1");

		int recs=(int)apr.getRow(7).getCell(8).getNumericCellValue();

		for(int i=1;i<=recs;i++) {
			int r=i+6;


			int nr=i+14;

			String status=apr.getRow(r).getCell(7).getStringCellValue();
			if(status.equalsIgnoreCase("Approved")) {

				for(int a=1;a<=200;a++) {

					int d=a+1;
					if(!((d % 2)==0)) {
						d=d+1;
					}

					String acode=apr.getRow(r).getCell(2).getStringCellValue();
					String acode1=data.getRow(d).getCell(1).getStringCellValue();

					if(acode.equalsIgnoreCase(acode1))	{
						String aname=apr.getRow(r).getCell(0).getStringCellValue();
						String brand=apr.getRow(r).getCell(1).getStringCellValue();
						String sNo=  apr.getRow(r).getCell(3).getStringCellValue();
						String model=apr.getRow(r).getCell(4).getStringCellValue();
						String date= apr.getRow(r).getCell(6).getStringCellValue();


						String aname1=data.getRow(d).getCell(2).getStringCellValue();
						String brand1=data.getRow(d).getCell(4).getStringCellValue();
						String sNo1=  data.getRow(d).getCell(6).getStringCellValue();
						String model1=data.getRow(d).getCell(5).getStringCellValue();
						String date1= data.getRow(d).getCell(10).getStringCellValue();
						String type=  data.getRow(d).getCell(12).getStringCellValue();

						apr.createRow(nr);
						apr.getRow(nr).createCell(0).setCellValue(aname1);
						apr.getRow(nr).createCell(1).setCellValue(brand1);
						apr.getRow(nr).createCell(2).setCellValue(acode1);
						apr.getRow(nr).createCell(3).setCellValue(sNo1);
						apr.getRow(nr).createCell(4).setCellValue(model1);
						apr.getRow(nr).createCell(6).setCellValue(date1);



						if(aname.equalsIgnoreCase(aname1)) {


							if(brand.equalsIgnoreCase(brand1)) {
								System.out.println("brand name Matched in record :"+i);

								if(acode.equalsIgnoreCase(acode1)) {
									System.out.println("Asset Code Matched in record :"+i);

									if(sNo.equalsIgnoreCase(sNo1)) {
										System.out.println("sNo Matched in record :"+i);

										if(model.equalsIgnoreCase(model1)) {
											System.out.println("model name Matched in record :"+i);

											if(date.equalsIgnoreCase(date1)) {
												System.out.println("Allocation date Matched in record :"+i);

												if(type.equalsIgnoreCase("Allocation")) {
													System.out.println("type Matched in record :"+i);

													break;


												}else {
													System.err.println("type not matched in record :"+i);
													System.out.println("Expected: Allocation");
													System.out.println("Actual: "+type);
												}
											}else {
												System.err.println("Allocation date not matched in record :"+i);
												System.out.println("Expected: "+date);
												System.out.println("Actual: "+date1);
											}
											Thread.sleep(500);

										}else {
											System.err.println("model name not matched in record :"+i);
											System.out.println("Expected: "+model);
											System.out.println("Actual: "+model1);
										}
										Thread.sleep(500);
									}else {
										System.err.println("sNo not matched in record :"+i);
										System.out.println("Expected: "+sNo);
										System.out.println("Actual: "+sNo1);
									}
									Thread.sleep(500);
								}else {
									System.err.println("Asset Code not matched in record :"+i);
									System.out.println("Expected: "+acode);
									System.out.println("Actual: "+acode1);
								}
								Thread.sleep(500);
							}else {
								System.err.println("brand name not matched in record :"+i);
								System.out.println("Expected: "+brand);
								System.out.println("Actual: "+brand1);
							}
							Thread.sleep(500);
						}else {

							System.out.println("Asset name Matched in record :"+i);
							System.out.println("Expected: "+aname);
							System.out.println("Actual: "+aname1);
						}
						Thread.sleep(500);

					}
				}
			}

		}

		FileOutputStream fos= new FileOutputStream(application);
		applicationWB.write(fos);
		System.out.println("Downloaded File Verified Successfully");

		ds.AdminLogOut();

	}

	@Test(priority = 6,dependsOnMethods = "AssetReport")
	public static void userAppValidation() throws Exception {


		DriverSetup ds= new DriverSetup();
		DriverSetup.ImpWait(20);

		File application= new File(ApplicationFile);
		FileInputStream applicationfis = new FileInputStream(application);
		Workbook applicationWB= WorkbookFactory.create(applicationfis);
		Sheet app= applicationWB.getSheet("Application details");
		Sheet apr= applicationWB.getSheet("Approver Response");


		File conf= new File(ConfigFile);
		FileInputStream confis = new FileInputStream(conf);
		Workbook conWB= WorkbookFactory.create(confis);
		Sheet ud= conWB.getSheet("User Details");


		String userID=  ud.getRow(3).getCell(1).getStringCellValue();
		String password=  ud.getRow(4).getCell(1).getStringCellValue();

		System.out.println(userID);
		System.out.println(password);
		driver.findElement(By.id("txtusename")).sendKeys(userID);
		driver.findElement(By.id("txtpassword")).sendKeys(password);
		driver.findElement(By.id("btnlogin")).click();

		for(int i=1;i<=15;i++) {
			try {Thread.sleep(3000);
			driver.switchTo().alert().accept();
			Thread.sleep(1000);}
			catch (Exception e) {
				Thread.sleep(1000);
				break;}
		}



		try {ds.xClick("//div[@id='exampleModalCenter']//span[@class='spanclosemodal'][normalize-space()='×']");}
		catch (Exception e) {	}


		ds.XVisible(20, "//a[@role='button']");  /// Explicitly wait- it will wait untill the given xpath visibility

		boolean login= driver.findElement(By.xpath("//a[@role='button']")).isDisplayed();


		if (login) {
			System.out.println("################ Login Successful ##########");
		} else {System.err.println("################ Login Faild ##########");}

		ds.xClick("//a[@class='sidebar-toggle']");

		ds.ltClick("Claim");
		Thread.sleep(500);
		ds.ltClick("Asset");
		Thread.sleep(500);
		ds.ltClick("Asset Status");

		boolean validation=false;

		for(int i=1;i<=15;i++) {

			String appID=ds.XpGetText("//table[@id='tblrp']/tbody[2]/tr["+i+"]/td[1]").replace(" ", "");

			if(appID.equalsIgnoreCase(Asset_Allocation_Return.AppCode)) {

				allocation=true;

				int limit=(int)app.getRow(2).getCell(4).getNumericCellValue();

				for(int j=1;j<=limit;j++) {
					int d=j+6;

					String assetData=ds.XpGetText("//table[@id='tblrp']/tbody[2]/tr["+i+"]/td[7]");
					String Status=ds.XpGetText("//table[@id='tblrp']/tbody[2]/tr["+i+"]/td[8]");
					String type=ds.XpGetText("//table[@id='tblrp']/tbody[2]/tr["+i+"]/td[9]");


					String sta=apr.getRow(d).getCell(7).getStringCellValue();
					String asset=apr.getRow(d).getCell(0).getStringCellValue();

					if(sta.equalsIgnoreCase("Approved")) {

						if(Status.equalsIgnoreCase("Approved")) {
							DriverSetup.makeGreen("xpath", "//table[@id='tblrp']/tbody[2]/tr["+i+"]/td[8]");
						}else {
							DriverSetup.makeRed("xpath", "//table[@id='tblrp']/tbody[2]/tr["+i+"]/td[8]");
							validation=false;
						}

						if(type.equalsIgnoreCase(Asset_Allocation_Return.Type)) {
							DriverSetup.makeGreen("xpath", "//table[@id='tblrp']/tbody[2]/tr["+i+"]/td[9]");
							validation=true;}
						else {
							DriverSetup.makeRed("xpath", "//table[@id='tblrp']/tbody[2]/tr["+i+"]/td[9]");
							validation=false;
						}

						if(assetData.contains(asset)){
							DriverSetup.makeGreen("xpath", "//table[@id='tblrp']/tbody[2]/tr["+i+"]/td[7]");
							validation=true;
						}else{
							DriverSetup.makeRed("xpath", "//table[@id='tblrp']/tbody[2]/tr["+i+"]/td[7]");
							validation=false;
						}

						if(validation) {
							ds.TakeScreenshot("Status showing Properly ");
							break;
						}
					}
				}
				if(!validation){
					ds.TakeScreenshot("Status Not showing Properly ");
				}
				break;
			}else {Assert.fail();}
		}
		System.out.println(allocation);
	}

	@Test(dependsOnMethods ="userAppValidation" )
	public static void Return_Application() throws Exception {

		DriverSetup ds = new DriverSetup();
		DriverSetup.ImpWait(20);

		File application= new File(ApplicationFile);
		FileInputStream applicationfis = new FileInputStream(application);
		Workbook applicationWB= WorkbookFactory.create(applicationfis);
		Sheet app= applicationWB.getSheet("Application details");
		Sheet ret= applicationWB.getSheet("Return Application");
		Sheet apr= applicationWB.getSheet("Approver Response");


		Thread.sleep(2000);
		ds.xClick("//a[@class='sidebar-toggle']");

		ds.ltClick("Claim");
		Thread.sleep(500);
		ds.ltClick("Asset");
		Thread.sleep(500);
		ds.ltClick("Asset Application");

		ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");

		if(allocation) {

			Allocation_For=app.getRow(2).getCell(0).getStringCellValue();
			allocationTo=app.getRow(2).getCell(1).getStringCellValue();
			ret.createRow(2);

			String applicationDate=ds.idGetText("ctl00_ContentPlaceHolder2_lblApplicationDate");
			ret.getRow(2).createCell(7).setCellValue(applicationDate);

			ret.getRow(2).createCell(0).setCellValue(Allocation_For);
			if(Allocation_For.equalsIgnoreCase("Employee")){

				ds.xClick("//label[@for='ctl00_ContentPlaceHolder2_rbtAllocation_0']");
				ret.getRow(2).createCell(1).setCellValue(ds.idGetText("ctl00_ContentPlaceHolder2_lblemp"));

			}
			else if(Allocation_For.equalsIgnoreCase("Branch")) {

				ds.xClick("//label[@for='ctl00_ContentPlaceHolder2_rbtAllocation_1']");
				Select n = new Select(driver.findElement(By.id("ctl00_ContentPlaceHolder2_ddlbranch")));
				n.selectByVisibleText(allocationTo);
				ret.getRow(2).createCell(1).setCellValue(allocationTo);
			}
			else if(Allocation_For.equalsIgnoreCase("Department")) {

				ds.xClick("//label[@for='ctl00_ContentPlaceHolder2_rbtAllocation_2']");
				Select n = new Select(driver.findElement(By.id("ctl00_ContentPlaceHolder2_ddldept")));
				n.selectByVisibleText(allocationTo);
				ret.getRow(2).createCell(1).setCellValue(allocationTo);
			}

			ret.getRow(2).createCell(2).setCellValue("Yes");

			ds.idClick("ctl00_ContentPlaceHolder2_chkReturn");

			boolean tableDis=ds.idDisplayed("Table6");

			if(tableDis) {

				int ReturnCount =(int)apr.getRow(7).getCell(8).getNumericCellValue();
				ret.getRow(2).createCell(3).setCellValue(ReturnCount);
				NoOfReturnAssets=ReturnCount;

				int tableRows=driver.findElement(By.xpath("//table[@id='Table6']/tbody[1]")).findElements(By.tagName("tr")).size();
				System.out.println("Total table rows: "+tableRows);

				for(int i=1;i<=ReturnCount;i++) {
					int r= i+14;

					String asset=apr.getRow(r).getCell(0).getStringCellValue();

					for(int k=1;k<=tableRows;k++) {

						String tAsset=ds.XpGetText("//table[@id='Table6']/tbody[1]/tr["+k+"]/td[2]");

						if(tAsset.equalsIgnoreCase(asset)) {


							String tCode= ds.XpGetText("//table[@id='Table6']/tbody[1]/tr["+k+"]/td[3]");
							String tBrand=ds.XpGetText("//table[@id='Table6']/tbody[1]/tr["+k+"]/td[4]");
							String tModel=ds.XpGetText("//table[@id='Table6']/tbody[1]/tr["+k+"]/td[5]");
							String tSno=  ds.XpGetText("//table[@id='Table6']/tbody[1]/tr["+k+"]/td[6]");

							String Code= apr.getRow(r).getCell(2).getStringCellValue();
							String Brand=apr.getRow(r).getCell(1).getStringCellValue();
							String Model=apr.getRow(r).getCell(4).getStringCellValue();
							String Sno=  apr.getRow(r).getCell(3).getStringCellValue();

							ret.createRow(r);
							ret.getRow(r).createCell(0).setCellValue(tAsset);
							ret.getRow(r).createCell(1).setCellValue(tCode);
							ret.getRow(r).createCell(2).setCellValue(tBrand);
							ret.getRow(r).createCell(3).setCellValue(tModel);
							ret.getRow(r).createCell(4).setCellValue(tSno);

							DriverSetup.makeGreen("xpath", "//table[@id='Table6']/tbody[1]/tr["+k+"]/td[2]");

							if(tCode.equalsIgnoreCase(Code)) {
								DriverSetup.makeGreen("xpath", "//table[@id='Table6']/tbody[1]/tr["+k+"]/td[3]");
								if(tBrand.equalsIgnoreCase(Brand)) {
									DriverSetup.makeGreen("xpath", "//table[@id='Table6']/tbody[1]/tr["+k+"]/td[4]");
									if(tModel.equalsIgnoreCase(Model)) {
										DriverSetup.makeGreen("xpath", "//table[@id='Table6']/tbody[1]/tr["+k+"]/td[5]");
										if(tSno.equalsIgnoreCase(Sno)) {
											DriverSetup.makeGreen("xpath", "//table[@id='Table6']/tbody[1]/tr["+k+"]/td[6]");
											ds.idClick("ctl00_ContentPlaceHolder2_RptReturnAsset_ctl0"+k+"_chkasset");

											if(k==1) {
												ret.getRow(2).createCell(4).setCellValue(asset);
											}
											else {
												ret.createRow(i+2);
												ret.getRow(2).createCell(4).setCellValue(asset);
											}

											break;

										}else {DriverSetup.makeRed("xpath", "//table[@id='Table6']/tbody[1]/tr["+k+"]/td[6]");}

									}else {DriverSetup.makeRed("xpath", "//table[@id='Table6']/tbody[1]/tr["+k+"]/td[5]");}

								}else {DriverSetup.makeRed("xpath", "//table[@id='Table6']/tbody[1]/tr["+k+"]/td[4]");}

							}else {DriverSetup.makeRed("xpath", "//table[@id='Table6']/tbody[1]/tr["+k+"]/td[3]");}


						}else {DriverSetup.makeRed("xpath", "//table[@id='Table6']/tbody[1]/tr["+k+"]/td[2]");}

					}

				}


				String comment="Auto Return application";

				ds.idSendkeys("ctl00_ContentPlaceHolder2_txtRemarks", comment);
				ret.getRow(2).createCell(5).setCellValue(comment);

				ds.TakeScreenshot("Return application data ");

				ds.idClick("ctl00_ContentPlaceHolder2_btnAdd");

				String res=ds.idGetText("swal2-title");
				if(res.contains("Saved Successfully")) {
					ds.xClick("//button[normalize-space()='OK']");
					returnSaveApplication=true;
				}else {
					ds.TakeScreenshot("Unable to save the Return application ");
					System.out.println("Unable to save the Return application ");
					returnSaveApplication=false;
				}
				if(returnSaveApplication) {

					int ap1 = 0;
					int ap2 = 0;
					try {
						ds.idClick("ctl00_ContentPlaceHolder2_rptapplication_ctl00_lbtnlocId");
						Thread.sleep(1000);
						ap1=Integer.parseInt(ds.idGetText("ctl00_ContentPlaceHolder2_rptapplication_ctl01_lbtnBranchName"));
						ap2=Integer.parseInt(ds.idGetText("ctl00_ContentPlaceHolder2_rptapplication_ctl02_lbtnBranchName"));
						if(ap1>ap2) {returnAppCode=String.valueOf(ap1);}
						else {
							ds.idClick("ctl00_ContentPlaceHolder2_rptapplication_ctl00_lbtnlocId");
							Thread.sleep(1000);
							ap1=Integer.parseInt(ds.idGetText("ctl00_ContentPlaceHolder2_rptapplication_ctl01_lbtnBranchName"));
							returnAppCode=String.valueOf(ap1);
						}

					}catch (Exception e) {
						ap1=Integer.parseInt(ds.idGetText("ctl00_ContentPlaceHolder2_rptapplication_ctl01_lbtnBranchName"));
						returnAppCode=String.valueOf(ap1);
					}
					System.out.println("returnAppCode is: "+returnAppCode);
					ret.getRow(2).createCell(6).setCellValue(returnAppCode);

					userid=ds.XpGetText("//table[@id='tblAsset']/tbody[1]/tr[1]/td[4]");
					String type = ds.XpGetText("//table[@id='tblAsset']/tbody[1]/tr[1]/td[10]");
					if(!type.contains("Return")) {
						DriverSetup.makeRed("xpath", "//table[@id='tblAsset']/tbody[1]/tr[1]/td[10]");
						ds.TakeScreenshot("Allocation Type showing Wrong ");
						System.err.println("Allocation Type showing Wrong ");
						System.out.println("Expected: Return");
						System.out.println("Actual: "+type);
					}

					FileOutputStream fos= new FileOutputStream(application);
					applicationWB.write(fos);
					applicationWB.close();
					ds.LogOut();
					Thread.sleep(1000);

				}

			}
			else {
				System.err.println("Return table not showing in the applicaiton page, Unable to create Return application ");
				ds.TakeScreenshot("Return table not showing ");
				Assert.fail();
			}

		}


	}

	@Test(dependsOnMethods = "Return_Application")
	public static void return_Approval() throws Exception {

		File conf= new File(ConfigFile);
		FileInputStream confis = new FileInputStream(conf);
		Workbook conWB= WorkbookFactory.create(confis);
		Sheet ud= conWB.getSheet("User Details");


		File application= new File(ApplicationFile);
		FileInputStream applicationfis = new FileInputStream(application);
		Workbook applicationWB= WorkbookFactory.create(applicationfis);
		Sheet app= applicationWB.getSheet("Application details");
		Sheet apr= applicationWB.getSheet("Approver Response");
		Sheet ret= applicationWB.getSheet("Return Application");

		String userID=  ud.getRow(7).getCell(1).getStringCellValue();
		String password=  ud.getRow(7).getCell(2).getStringCellValue();

		System.out.println(userID);
		System.out.println(password);
		DriverSetup ds = new DriverSetup();
		DriverSetup.ImpWait(20);
		//ds.idVisible(15, "txtusename");

		try {
			driver.findElement(By.id("txtusename")).sendKeys(userID);
			driver.findElement(By.id("txtpassword")).sendKeys(password);
			driver.findElement(By.id("btnlogin")).click();
		}
		catch (Exception e) {

			ds.xSendkeys("//input[@id='txtusename']", userID);
			ds.xSendkeys("//input[@id='txtpassword']", password);
			ds.xClick("//input[@id='btnlogin']");
		}
		Thread.sleep(3000);

		try {

			for(int i=1;i<=10;i++) {
				ds.acceptAlert();
				Thread.sleep(2000);
			}
		}
		catch (Exception e) {	}

		Thread.sleep(3000);



		boolean pic= false;

		ds.xClick("//span[normalize-space()='Loan/Claim']");
		ds.xClick("//span[normalize-space()='Asset']");
		ds.xClick("//span[normalize-space()='Asset Approval']");
		{
			Select id=new Select(driver.findElement(By.id("ctl00_ContentPlaceHolder2_ddlsearch_asset")));
			id.selectByVisibleText("Employee Code");
			ds.idSendkeys("ctl00_ContentPlaceHolder2_txtsearchasset", Asset_Allocation_Return.userid);
			ds.idClick("ctl00_ContentPlaceHolder2_btnsearch_Loan");
		}

		try {
			for(int i=1;i<=15;i++) {

				String id="";
				try {
					id=ds.idGetText("ctl00_ContentPlaceHolder2_rptapplication_ctl0"+i+"_lbtnBranchName");
				}catch (Exception e) {
					id = ds.idGetText("ctl00_ContentPlaceHolder2_rptapplication_ctl"+i+"_lbtnBranchName");
				}

				if(id.equalsIgnoreCase(Asset_Allocation_Return.returnAppCode)) {
					try {
						ds.idClick("ctl00_ContentPlaceHolder2_rptapplication_ctl0"+i+"_lbtnBranchName");
					}catch (Exception e) {
						ds.idClick("ctl00_ContentPlaceHolder2_rptapplication_ctl"+i+"_lbtnBranchName");
					}
					break;
				}
			}
		}catch (Exception e) {
			ds.TakeScreenshot("Unabel to Find the returnAppCode ID ");
			System.err.println("Unable to find the returnAppCode ID ");
		}

		////////////////////////////// Going Inside The Application ////////////////////////


		int row=25;
		ret.createRow(row);


		//		if(Emp) {
		//			if(allocationType.equalsIgnoreCase("Employee")) {
		//				DriverSetup.makeGreen("xpath", "//label[normalize-space()='Employee']");
		//				ret.getRow(row).createCell(3).setCellValue("Employee");
		//
		//				String value=ds.idDisDrp("ctl00_ContentPlaceHolder2_ddlEmp");
		//				ret.getRow(row).createCell(4).setCellValue(value);
		//
		//			}else {
		//				DriverSetup.makeRed("xpath", "//label[normalize-space()='Employee']");
		//				System.err.println("Allocation For wrongly Selected ");
		//				System.out.println("Expected: Branch");
		//				System.err.println("Actual :"+allocationType);
		//				pic=true;
		//			}
		//		}
		//
		//
		//		else if(Branch) {
		//			if(allocationType.equalsIgnoreCase("Branch")) {
		//				DriverSetup.makeGreen("xpath", "//label[normalize-space()='Branch']");
		//				ret.getRow(row).createCell(3).setCellValue("Branch");
		//
		//				String value=ds.idDisDrp("ctl00_ContentPlaceHolder2_ddlbranch");
		//				ret.getRow(row).createCell(4).setCellValue(value);
		//
		//			}else {
		//				DriverSetup.makeRed("xpath", "//label[normalize-space()='Branch']");
		//				System.err.println("Allocation For wrongly Selected ");
		//				System.out.println("Expected: Branch");
		//				System.err.println("Actual :"+allocationType);
		//				pic=true;
		//			}
		//		}
		//
		//
		//		else if(Dep) {
		//			if(allocationType.equalsIgnoreCase("Department")) {
		//				DriverSetup.makeGreen("xpath", "//label[normalize-space()='Department']");
		//				ret.getRow(row).createCell(3).setCellValue("Department");
		//
		//				String value=ds.idDisDrp("ctl00_ContentPlaceHolder2_ddldept");
		//				ret.getRow(row).createCell(4).setCellValue(value);
		//
		//			}else {
		//				DriverSetup.makeRed("xpath", "//label[normalize-space()='Department']");
		//				System.err.println("Allocation For wrongly Selected ");
		//				System.out.println("Expected: Branch");
		//				System.err.println("Actual :"+allocationType);
		//				pic=true;
		//			}
		//		}
		//


		String allocationType=app.getRow(2).getCell(0).getStringCellValue();

		if(allocationType.equalsIgnoreCase("Employee")) {

			boolean s= driver.findElement(By.id("ctl00_ContentPlaceHolder2_rblallocation_0")).isSelected();
			String value=ds.idDisDrp("ctl00_ContentPlaceHolder2_ddlEmp");
			ret.getRow(row).createCell(4).setCellValue(value);

			if(!value.equalsIgnoreCase(Asset_Allocation_Return.allocationTo)) {
				DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_ddlEmp");
				pic=true;
			}else {DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_ddlEmp");}

			if(s) {
				ret.getRow(row).createCell(3).setCellValue("Employee");
			}
			else {
				DriverSetup.makeRed("xpath", "//label[normalize-space()='Employee']");
				ret.getRow(row).createCell(3).setCellValue(allocationType);
				pic=true;
			}
		}


		else if(allocationType.equalsIgnoreCase("Branch")) {

			boolean s= driver.findElement(By.id("ctl00_ContentPlaceHolder2_rblallocation_1")).isSelected();
			String value=ds.idDisDrp("ctl00_ContentPlaceHolder2_ddlbranch");
			ret.getRow(row).createCell(4).setCellValue(value);
			if(!value.equalsIgnoreCase(Asset_Allocation_Return.allocationTo)) {
				DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_ddlbranch");
				pic=true;
			}else {DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_ddlbranch");}

			if(s) {
				ret.getRow(row).createCell(3).setCellValue("Branch");
			}
			else {
				DriverSetup.makeRed("xpath", "//label[normalize-space()='Branch']");
				ret.getRow(row).createCell(3).setCellValue(allocationType);
				pic=true;
			}
		}


		else if(allocationType.equalsIgnoreCase("Department")) {

			boolean s= driver.findElement(By.id("ctl00_ContentPlaceHolder2_rblallocation_2")).isSelected();
			String value=ds.idDisDrp("ctl00_ContentPlaceHolder2_ddldept");
			ret.getRow(row).createCell(4).setCellValue(value);

			if(!value.equalsIgnoreCase(Asset_Allocation_Return.allocationTo)) {
				DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_ddldept");
				pic=true;
			}else {DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_ddldept");}

			if(s) {
				ret.getRow(row).createCell(3).setCellValue("Department");
			}
			else {
				DriverSetup.makeRed("xpath", "//label[normalize-space()='Department']");
				ret.getRow(row).createCell(3).setCellValue(allocationType);
				pic=true;
			}
		}



		String Comments="Approved By Automation Software";
		ds.idSendkeys("ctl00_ContentPlaceHolder2_txtcomments", Comments);

		String appcode= ds.idGetText("ctl00_ContentPlaceHolder2_lblApplicationCode");
		String type= ds.idGetText("ctl00_ContentPlaceHolder2_lbltype");
		String date= ds.idGetText("ctl00_ContentPlaceHolder2_lblappldate");
		String appliedBy= ds.idGetText("ctl00_ContentPlaceHolder2_lblappliedby");
		String ApprovedBy= ds.idGetText("ctl00_ContentPlaceHolder2_lblemp");


		ret.getRow(row).createCell(0).setCellValue(appcode);
		ret.getRow(row).createCell(1).setCellValue(type);
		ret.getRow(row).createCell(2).setCellValue(date);
		ret.getRow(row).createCell(5).setCellValue(appliedBy);
		ret.getRow(row).createCell(6).setCellValue(ApprovedBy);
		ret.getRow(row).createCell(7).setCellValue(Comments);

		if(!appcode.equalsIgnoreCase(Asset_Allocation_Return.returnAppCode)) {
			DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_lblApplicationCode");
		}else {DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_lblApplicationCode");}


		if(!type.equalsIgnoreCase("Return")) {
			DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_lbltype");
		}else {DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_lbltype");}


		if(!date.equalsIgnoreCase(Asset_Allocation_Return.date)) {
			DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_lblappldate");
		}else {DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_lblappldate");}


		if(!appliedBy.contains(Asset_Allocation_Return.userid)) {
			DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_lblappliedby");
		}else {DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_lblappliedby");}

		ds.TakeScreenshot("Asset approval profile details validation ");



		int rotations=(int)app.getRow(2).getCell(4).getNumericCellValue();

		WebElement o=driver.findElement(By.xpath("//table[@id='tblrp']/tbody[1]"));
		int rows=o.findElements(By.tagName("tr")).size()-1;

		if(!(rows==rotations)) {
			DriverSetup.makeRed("id", "tblrp");
			System.out.println("No of return assets :"+rotations);
			System.err.println("No of table rows: "+(rows-1));
		}

		pic=false;

		for(int i=1;i<=rotations;i++) {
			int r=i+6;

			String status= apr.getRow(7).getCell(7).getStringCellValue();

			if(status.equalsIgnoreCase("Approved")) {


				for(int j=1;j<=rows;j++) {

					String AssetName=apr.getRow(r).getCell(0).getStringCellValue();
					String AssetName1="";

					try {
						AssetName1=ds.idGetText("ctl00_ContentPlaceHolder2_Repeater1_ctl0"+j+"_lnkAsset_Name");
					} catch (Exception e) {

						break;

					}



					if(AssetName.equalsIgnoreCase(AssetName1)) {


						String Brand=		apr.getRow(r).getCell(1).getStringCellValue();
						String AssetCode=	apr.getRow(r).getCell(2).getStringCellValue();
						String Sno=		apr.getRow(r).getCell(3).getStringCellValue();
						String Model=		apr.getRow(r).getCell(4).getStringCellValue();
						String AqDate="";
						try { AqDate=		apr.getRow(r).getCell(5).getStringCellValue();
						} catch (Exception e) { AqDate="";}
						String AlDate=		apr.getRow(r).getCell(6).getStringCellValue();



						String Brand1=		ds.idGetText("ctl00_ContentPlaceHolder2_Repeater1_ctl0"+j+"_lblbrand");
						String AssetCode1=	ds.idGetText("ctl00_ContentPlaceHolder2_Repeater1_ctl0"+j+"_lblassetcode");
						String Sno1=		ds.idGetText("ctl00_ContentPlaceHolder2_Repeater1_ctl0"+j+"_lblsrno");
						String Model1=		ds.idGetText("ctl00_ContentPlaceHolder2_Repeater1_ctl0"+j+"_lblmodel");
						String AqDate1=ds.idGetText("ctl00_ContentPlaceHolder2_Repeater1_ctl0"+j+"_lblpurdate");
						String AlDate1=	ds.idGetText("ctl00_ContentPlaceHolder2_Repeater1_ctl0"+j+"_lblallocdate");

						String returnApprovalDate=ds.idGetText("ctl00_ContentPlaceHolder2_lblapproveDate");
						String a =returnApprovalDate.replace("/", "");

						int rn=i+29;

						ret.createRow(rn);

						ret.getRow(rn).createCell(0).setCellValue(AssetName1);
						ret.getRow(rn).createCell(1).setCellValue(Brand1);
						ret.getRow(rn).createCell(2).setCellValue(AssetCode1);
						ret.getRow(rn).createCell(3).setCellValue(Sno1);
						ret.getRow(rn).createCell(4).setCellValue(Model1);
						ret.getRow(rn).createCell(5).setCellValue(AqDate1);
						ret.getRow(rn).createCell(6).setCellValue(AlDate1);
						ret.getRow(rn).createCell(8).setCellValue(returnApprovalDate);



						DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_Repeater1_ctl0"+j+"_lnkAsset_Name");

						if(Brand.equalsIgnoreCase(Brand1)) {
							DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_Repeater1_ctl0"+j+"_lblbrand");
						}else {
							DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_Repeater1_ctl0"+j+"_lblbrand");

							break;
						}

						if(AssetCode.equalsIgnoreCase(AssetCode1)) {
							DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_Repeater1_ctl0"+j+"_lblassetcode");
						}else {
							DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_Repeater1_ctl0"+j+"_lblassetcode");
							pic=true;
						}

						if(Sno.equalsIgnoreCase(Sno1)) {
							DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_Repeater1_ctl0"+j+"_lblsrno");
						}else {
							DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_Repeater1_ctl0"+j+"_lblsrno");
							pic=true;
						}

						if(Model.equalsIgnoreCase(Model1)) {
							DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_Repeater1_ctl0"+j+"_lblmodel");
						}else {
							DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_Repeater1_ctl0"+j+"_lblmodel");
							pic=true;
						}

						if(AqDate.equalsIgnoreCase(AqDate1)) {
							DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_Repeater1_ctl0"+j+"_lblpurdate");
						}else {
							DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_Repeater1_ctl0"+j+"_lblpurdate");
							pic=true;
						}

						if(AlDate.equalsIgnoreCase(AlDate1)) {
							DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_Repeater1_ctl0"+j+"_lblallocdate");
							ds.idDropDown("ctl00_ContentPlaceHolder2_Repeater1_ctl0"+j+"_ddlstatus1", "Approve");
							ret.getRow(rn).createCell(7).setCellValue("Approved");
							ret.getRow(rn).createCell(9).setCellValue("Working");
							DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_Repeater1_ctl0"+j+"_ddlstatus1");
						}else {
							DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_Repeater1_ctl0"+j+"_lblallocdate");
							ds.idDropDown("ctl00_ContentPlaceHolder2_Repeater1_ctl0"+j+"_ddlstatus1", "Reject");
							ret.getRow(rn).createCell(7).setCellValue("Rejected");
							ret.getRow(rn).createCell(9).setCellValue("Duplicate Record");
							DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_Repeater1_ctl0"+j+"_ddlstatus1");
							pic=true;
						}

						ds.idSendkeys("ctl00_ContentPlaceHolder2_Repeater1_ctl0"+j+"_calFromDate", a);

						ds.idClick("ctl00_ContentPlaceHolder2_Repeater1_ctl0"+j+"_chkselect");
						ds.idDropDown("ctl00_ContentPlaceHolder2_Repeater1_ctl0"+j+"_ddlstatus", "Working");

						try {
							for(int q=j;q<=rows;q++) {

								String AssetCode2=	ds.idGetText("ctl00_ContentPlaceHolder2_Repeater1_ctl0"+(q+1)+"_lblassetcode");
								if(AssetCode2.equalsIgnoreCase(AssetCode1)) {
									DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_Repeater1_ctl0"+(q+1)+"_lblassetcode");
									pic=true;
								}
							}
						} catch (Exception e) {

						}

					}

					//					else {
					//						ds.idDropDown("ctl00_ContentPlaceHolder2_Repeater1_ctl0"+j+"_ddlstatus1","Reject");
					//						ds.idClick("ctl00_ContentPlaceHolder2_Repeater1_ctl0"+j+"_chkselect");
					//						DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_Repeater1_ctl0"+j+"_ddlstatus1");
					//					}

				}

			}

		}

		if(pic) {
			ds.TakeScreenshot("data Missmatch in Return approval");
		}else {ds.TakeScreenshot("data in Return approval ");}


		ds.idClick("ctl00_ContentPlaceHolder2_btnAdd");

		try {
			ds.xClick("//button[normalize-space()='OK']");
			saved=true;
		} catch (Exception e) {
			ds.TakeScreenshot("Unabel to save the Return approve ");
			System.err.println("Unabel to save the Return approve ");
		}


		FileOutputStream fos= new FileOutputStream(application);
		applicationWB.write(fos);


	}

	@Test(priority = 1, dependsOnMethods = "return_Approval")
	public static void AdminAssetReturnApproval() throws Exception {

		DriverSetup ds= new DriverSetup();
		boolean pic=false;


		File application= new File(ApplicationFile);
		FileInputStream applicationfis = new FileInputStream(application);
		Workbook applicationWB= WorkbookFactory.create(applicationfis);
		Sheet app= applicationWB.getSheet("Application details");
		Sheet apr= applicationWB.getSheet("Approver Response");
		Sheet ret= applicationWB.getSheet("Return Application");


		if(saved) {

			String allocationType=app.getRow(2).getCell(0).getStringCellValue();

			ds.xClick("//span[normalize-space()='Loan/Claim']");
			ds.xClick("//span[normalize-space()='Asset']");
			ds.xClick("//span[normalize-space()='Admin Asset Approval']");


			Select drp = new Select(driver.findElement(By.id("ctl00_ContentPlaceHolder2_ddlsearch_asset")));

			if(allocationType.equalsIgnoreCase("Employee")) {
				drp.selectByVisibleText("Employee Code");
				ds.idSendkeys("ctl00_ContentPlaceHolder2_txtsearchasset", Asset_Allocation_Return.userid);
				ds.idClick("ctl00_ContentPlaceHolder2_btnsearch_Loan");
			}

			else if(allocationType.equalsIgnoreCase("Branch")) {
				drp.selectByVisibleText("Branch");
				ds.idSendkeys("ctl00_ContentPlaceHolder2_txtsearchasset", Asset_Allocation_Return.allocationTo);
				ds.idClick("ctl00_ContentPlaceHolder2_btnsearch_Loan");
			}

			else if(allocationType.equalsIgnoreCase("Department")) {
				drp.selectByVisibleText("Department");
				ds.idSendkeys("ctl00_ContentPlaceHolder2_txtsearchasset", Asset_Allocation_Return.allocationTo);
				ds.idClick("ctl00_ContentPlaceHolder2_btnsearch_Loan");
			}

			///////////// Searching the application details in the Admin asset approval page
			{
				ds.idClick("ctl00_ContentPlaceHolder2_rptapplication_ctl00_lbtnlocId");
				boolean a=false;
				try {
					a=driver.findElement(By.id("ctl00_ContentPlaceHolder2_rptapplication_ctl02_chkgvselect")).isDisplayed();
				} catch (Exception e) {
					a=false;
				}

				if(a) {
					int a1=Integer.parseInt(ds.idGetText("ctl00_ContentPlaceHolder2_rptapplication_ctl01_lnkAsset_Approval_ID"));
					int a2=Integer.parseInt(ds.idGetText("ctl00_ContentPlaceHolder2_rptapplication_ctl02_lnkAsset_Approval_ID"));

					if(!(a1>a2)) {
						ds.idClick("ctl00_ContentPlaceHolder2_rptapplication_ctl00_lbtnlocId");
					}
				}

				///// Going inside the application if user id is showing in the record

				ReturnApprovalID=ds.idGetText("ctl00_ContentPlaceHolder2_rptapplication_ctl01_lnkAsset_Approval_ID");

				String b=ds.XpGetText("//table[@id='tblAssetApproval']/tbody[1]/tr[2]/td[10]");
				if(b.contains(Asset_Allocation_Return.userid)) {
					ds.idClick("ctl00_ContentPlaceHolder2_rptapplication_ctl01_btnShow");

					int limit = (int)apr.getRow(7).getCell(8).getNumericCellValue();
					int limit2 = driver.findElement(By.xpath("//table[@id='tblrp1']/tbody[1]")).findElements(By.tagName("tr")).size()-1;

					for(int t=1;t<=limit;t++) {

						for(int j=1;j<=limit2;j++) {
							String an = ds.XpGetText("//table[@id='tblrp1']/tbody[1]/tr["+(j+1)+"]/td[1]");
							String ac = ds.XpGetText("//table[@id='tblrp1']/tbody[1]/tr["+(j+1)+"]/td[2]");
							String br = ds.XpGetText("//table[@id='tblrp1']/tbody[1]/tr["+(j+1)+"]/td[3]");
							String md = ds.XpGetText("//table[@id='tblrp1']/tbody[1]/tr["+(j+1)+"]/td[4]");
							String sno = ds.XpGetText("//table[@id='tblrp1']/tbody[1]/tr["+(j+1)+"]/td[5]");

							String aqd ="";
							try{aqd = ds.XpGetText("//table[@id='tblrp1']/tbody[1]/tr["+(j+1)+"]/td[7]");}
							catch (Exception e) {	}

							String ald = ds.XpGetText("//table[@id='tblrp1']/tbody[1]/tr["+(j+1)+"]/td[10]");

							String AN=	ret.getRow(t+29).getCell(0).getStringCellValue();
							String BR=	ret.getRow(t+29).getCell(1).getStringCellValue();
							String AC=	ret.getRow(t+29).getCell(2).getStringCellValue();
							String Sno=	ret.getRow(t+29).getCell(3).getStringCellValue();
							String MD=	ret.getRow(t+29).getCell(4).getStringCellValue();
							String AQD="";
							try{AQD=	ret.getRow(t+29).getCell(5).getStringCellValue();}
							catch (Exception e) {	}
							String ALD=	ret.getRow(t+29).getCell(6).getStringCellValue();

							pic=false;

							if(an.equalsIgnoreCase(AN)) {
								DriverSetup.makeGreen("xpath", "//table[@id='tblrp1']/tbody[1]/tr["+(j+1)+"]/td[1]");

								if(ac.equalsIgnoreCase(AC)) {
									DriverSetup.makeGreen("xpath", "//table[@id='tblrp1']/tbody[1]/tr["+(j+1)+"]/td[2]");

									if(br.equalsIgnoreCase(BR)) {
										DriverSetup.makeGreen("xpath", "//table[@id='tblrp1']/tbody[1]/tr["+(j+1)+"]/td[3]");

										if(sno.equalsIgnoreCase(Sno)) {
											DriverSetup.makeGreen("xpath", "//table[@id='tblrp1']/tbody[1]/tr["+(j+1)+"]/td[5]");

											if(md.equalsIgnoreCase(MD)) {
												DriverSetup.makeGreen("xpath", "//table[@id='tblrp1']/tbody[1]/tr["+(j+1)+"]/td[4]");

												if(aqd.equalsIgnoreCase(AQD)) {
													DriverSetup.makeGreen("xpath", "//table[@id='tblrp1']/tbody[1]/tr["+(j+1)+"]/td[7]");

													if(ald.equalsIgnoreCase(ALD)) {
														DriverSetup.makeGreen("xpath", "//table[@id='tblrp1']/tbody[1]/tr["+(j+1)+"]/td[10]");

														break;

													}else{
														DriverSetup.makeRed("xpath", "//table[@id='tblrp1']/tbody[1]/tr["+(j+1)+"]/td[10]");
													}
												}else{
													DriverSetup.makeRed("xpath", "//table[@id='tblrp1']/tbody[1]/tr["+(j+1)+"]/td[7]");
												}
											}else{
												DriverSetup.makeRed("xpath", "//table[@id='tblrp1']/tbody[1]/tr["+(j+1)+"]/td[4]");
											}
										}else{
											DriverSetup.makeRed("xpath", "//table[@id='tblrp1']/tbody[1]/tr["+(j+1)+"]/td[5]");
										}
									}else{
										DriverSetup.makeRed("xpath", "//table[@id='tblrp1']/tbody[1]/tr["+(j+1)+"]/td[3]");
									}
								}else{
									DriverSetup.makeRed("xpath", "//table[@id='tblrp1']/tbody[1]/tr["+(j+1)+"]/td[2]");
								}
							}else{
								DriverSetup.makeRed("xpath", "//table[@id='tblrp1']/tbody[1]/tr["+(j+1)+"]/td[1]");

							}

						}
					}

					ds.TakeScreenshot("Approved data in Admin asset approval ");


					ds.xClick("//img[@title='Close']");

					//					try {
					ds.idClick("ctl00_ContentPlaceHolder2_rptapplication_ctl01_lnkAsset_Approval_ID");

					String appCode=ds.idGetText("ctl00_ContentPlaceHolder2_lblApplicationCode");
					String apptype=ds.idDisDrp("ctl00_ContentPlaceHolder2_ddlType");
					String apldate=ds.idGetText("ctl00_ContentPlaceHolder2_lblappldate");
					String apBy=ds.idGetText("ctl00_ContentPlaceHolder2_lblappliedby");
					String arBy=ds.idGetText("ctl00_ContentPlaceHolder2_lblemp");
					String Comm=ds.idGetText("ctl00_ContentPlaceHolder2_txtcomments");

					String AppCode= ret.getRow(25).getCell(0).getStringCellValue();
					String Apptype= ret.getRow(25).getCell(1).getStringCellValue();
					String Apldate= ret.getRow(25).getCell(2).getStringCellValue();
					String AlFor=   ret.getRow(25).getCell(3).getStringCellValue();
					String AsTo=    ret.getRow(25).getCell(4).getStringCellValue();
					String ArBy=    ret.getRow(25).getCell(6).getStringCellValue();
					String Commn=   ret.getRow(25).getCell(7).getStringCellValue();

					String alFor="";
					String asTo="";
					{
						pic = false;

						if(driver.findElement(By.id("ctl00_ContentPlaceHolder2_rblallocation_0")).isSelected())
						{
							alFor=ds.XpGetText("//label[@for='ctl00_ContentPlaceHolder2_rblallocation_0']");
							asTo=ds.idDisDrp("ctl00_ContentPlaceHolder2_ddlEmp");
							if(!alFor.equalsIgnoreCase(AlFor)) {
								DriverSetup.makeRed("xpath", "//label[@for='ctl00_ContentPlaceHolder2_rblallocation_0']");
								pic=true;
							}else {DriverSetup.makeGreen("xpath", "//label[@for='ctl00_ContentPlaceHolder2_rblallocation_0']");}

							if(!asTo.equalsIgnoreCase(AsTo)) {
								DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_ddlEmp");
								pic=true;
							}else {DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_ddlEmp");}
						}

						else if(driver.findElement(By.id("ctl00_ContentPlaceHolder2_rblallocation_1")).isSelected())
						{
							alFor=ds.XpGetText("//label[@for='ctl00_ContentPlaceHolder2_rblallocation_1']");
							asTo=ds.idDisDrp("ctl00_ContentPlaceHolder2_ddlbranch");
							if(!alFor.equalsIgnoreCase(AlFor)) {
								DriverSetup.makeRed("xpath", "//label[@for='ctl00_ContentPlaceHolder2_rblallocation_1']");
								pic=true;
							}else {DriverSetup.makeGreen("xpath", "//label[@for='ctl00_ContentPlaceHolder2_rblallocation_1']");}

							if(!asTo.equalsIgnoreCase(AsTo)) {
								DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_ddlbranch");
								pic=true;
							}else {DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_ddlbranch");}
						}

						else if(driver.findElement(By.id("ctl00_ContentPlaceHolder2_rblallocation_2")).isSelected())
						{
							alFor=ds.XpGetText("//label[@for='ctl00_ContentPlaceHolder2_rblallocation_2']");
							asTo=ds.idDisDrp("ctl00_ContentPlaceHolder2_ddldept");
							if(!alFor.equalsIgnoreCase(AlFor)) {
								DriverSetup.makeRed("xpath", "//label[@for='ctl00_ContentPlaceHolder2_rblallocation_2']");
								pic=true;
							}else {DriverSetup.makeGreen("xpath", "//label[@for='ctl00_ContentPlaceHolder2_rblallocation_2']");}

							if(!asTo.equalsIgnoreCase(AsTo)) {
								DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_ddldept");
								pic=true;
							}else {DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_ddldept");}
						}
					}



					if(!appCode.equalsIgnoreCase(AppCode)) {
						DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_lblApplicationCode");
						pic=true;
					}else {DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_lblApplicationCode");}

					if(!apptype.equalsIgnoreCase(Apptype)) {
						DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_ddlType");
						pic=true;
					}else {DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_ddlType");}

					if(!apldate.equalsIgnoreCase(Apldate)) {
						DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_lblappldate");
						pic=true;
					}else {DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_lblappldate");}

					if(!apBy.contains(userid)) {
						DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_lblappliedby");
						pic=true;
					}else {DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_lblappliedby");}

					if(!arBy.equalsIgnoreCase(ArBy)) {
						DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_lblemp");
						pic=true;
					}else {DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_lblemp");}

					if(!Comm.equalsIgnoreCase(Commn)) {
						DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_txtcomments");
						pic=true;
					}else {DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_txtcomments");}

					if(pic) {
						ds.TakeScreenshot("data Missmatch in Admin aproval details ");
					}
					pic=false;

					int recs=(int)apr.getRow(7).getCell(8).getNumericCellValue();
					int trows=driver.findElement(By.xpath("//table[@id='tblrp']/tbody[1]")).findElements(By.tagName("tr")).size()-2;
					System.out.println("Return approval table rows are: "+trows);


					for(int i=1;i<=recs;i++) {
						int r=i+29;
						String status=ret.getRow(r).getCell(7).getStringCellValue();
						System.out.println("Record "+i+" Status is: "+status);

						if(status.equalsIgnoreCase("Approved")) {

							for(int k=1;k<=trows;k++) {

								String asset=		ret.getRow(r).getCell(0).getStringCellValue();
								String assetName=ds.idGetText("ctl00_ContentPlaceHolder2_Repeater1_ctl0"+k+"_lnkAsset_Name");

								if(asset.equalsIgnoreCase(assetName)) {

									String brand=		ret.getRow(r).getCell(1).getStringCellValue();
									String assetCode=	ret.getRow(r).getCell(2).getStringCellValue();
									String Sno=			ret.getRow(r).getCell(3).getStringCellValue();
									String model=		ret.getRow(r).getCell(4).getStringCellValue();
									String aqDate="";
									try {aqDate=	ret.getRow(r).getCell(5).getStringCellValue();}
									catch (Exception e) {}
									String alDate=		ret.getRow(r).getCell(6).getStringCellValue();

									String Brand=	 ds.idGetText("ctl00_ContentPlaceHolder2_Repeater1_ctl0"+k+"_lblbrand");
									String AssetCode=ds.idGetText("ctl00_ContentPlaceHolder2_Repeater1_ctl0"+k+"_lblassetcode");
									String SNo=		 ds.idGetText("ctl00_ContentPlaceHolder2_Repeater1_ctl0"+k+"_lblsrno");
									String Model=	 ds.idGetText("ctl00_ContentPlaceHolder2_Repeater1_ctl0"+k+"_lblmodel");
									String AqDate=	 ds.idGetText("ctl00_ContentPlaceHolder2_Repeater1_ctl0"+k+"_lblpurdate");
									String AlDate=	 ds.idGetText("ctl00_ContentPlaceHolder2_Repeater1_ctl0"+k+"_lblallocdate");

									DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_Repeater1_ctl0"+k+"_lnkAsset_Name");

									if(Brand.equalsIgnoreCase(brand)) {
										DriverSetup.makeGreen("id","ctl00_ContentPlaceHolder2_Repeater1_ctl0"+k+"_lblbrand" );
										if(AssetCode.equalsIgnoreCase(assetCode)) {
											DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_Repeater1_ctl0"+k+"_lblassetcode");
											if(SNo.equalsIgnoreCase(Sno)) {
												DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_Repeater1_ctl0"+k+"_lblsrno");
												if(Model.equalsIgnoreCase(model)) {
													DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_Repeater1_ctl0"+k+"_lblmodel");
													if(AqDate.equalsIgnoreCase(aqDate)) {
														DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_Repeater1_ctl0"+k+"_lblpurdate");
														if(AlDate.equalsIgnoreCase(alDate)) {
															DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_Repeater1_ctl0"+k+"_lblallocdate");
															DriverSetup.ImpWait(2);

															break;

														}else {DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_Repeater1_ctl0"+k+"_lblallocdate");
														pic=true;
														}
													}else {DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_Repeater1_ctl0"+k+"_lblpurdate");
													pic=true;
													}
												}else {DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_Repeater1_ctl0"+k+"_lblmodel");
												pic=true;
												}
											}else {DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_Repeater1_ctl0"+k+"_lblsrno");
											pic=true;
											}
										}else {DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_Repeater1_ctl0"+k+"_lblassetcode");
										pic=true;
										}
									}else {DriverSetup.makeRed("id", "ctl00_ContentPlaceHolder2_Repeater1_ctl0"+k+"_lblbrand");
									pic=true;
									}

								}
							}
						}
						if(!status.equalsIgnoreCase("Approved")) {

							for(int j=1;j<=recs;j++) {
								String asset=ret.getRow(r).getCell(0).getStringCellValue();
								String assetName=ds.idGetText("ctl00_ContentPlaceHolder2_Repeater1_ctl0"+(j)+"_lnkAsset_Name");
								if(asset.equalsIgnoreCase(assetName)) {
									DriverSetup.makeGreen("id", "ctl00_ContentPlaceHolder2_Repeater1_ctl0"+(j)+"_lnkAsset_Name");
									break;
								}
							}
						}
						if(pic) {
							ds.TakeScreenshot("Asset Return details showing Wrong ");
						}else {ds.TakeScreenshot("Admin Approval Asset Return details ");}
					}

					//					} catch (Exception e) {
					//						System.err.println("Unable to perform the admin approved application details");
					//					}
				}
				else {
					System.out.println("Application not found in the Admin Asset Retun approval ");
					DriverSetup.makeRed("xpath", "//table[@id='tblAssetApproval']/tbody[1]");
					ds.TakeScreenshot("Application not found in the Admin Asset return approval ");
				}
			}
		}
		else {System.err.println("Asset Return Application Not Saved/Approved");}

		ds.idClick("ctl00_LinkButton1");
	}

	@Test(priority = 1, dependsOnMethods = "AdminAssetReturnApproval")
	public static void AssetReturnReport() throws Exception {
		DriverSetup ds= new DriverSetup();
		DriverSetup.ImpWait(20);

		File application= new File(ApplicationFile);
		FileInputStream applicationfis = new FileInputStream(application);
		Workbook applicationWB= WorkbookFactory.create(applicationfis);
		Sheet app= applicationWB.getSheet("Application details");
		Sheet apr= applicationWB.getSheet("Approver Response");
		Sheet ret= applicationWB.getSheet("Return Application");


		String allocationType=app.getRow(2).getCell(0).getStringCellValue();
		String allocationTo=app.getRow(2).getCell(1).getStringCellValue();

		ds.xClick("//span[normalize-space()='Reports']");
		ds.xClick("//span[contains(text(),'Loan/Claim/Asset Reports')]");
		ds.xClick("//a[normalize-space()='Asset Allocation Report']");
		Thread.sleep(2000);


		if(allocationType.equalsIgnoreCase("Employee")) {
			ds.idDropDown("ctl00_ContentPlaceHolder1_ddlalloc", "Employee Asset");
		}
		else if(allocationType.equalsIgnoreCase("Branch")) {
			ds.idDropDown("ctl00_ContentPlaceHolder1_ddlalloc", "Branch Asset");
			ds.idDropDown("ctl00_ContentPlaceHolder1_ddlBranch", allocationTo);
		}
		else if(allocationType.equalsIgnoreCase("Department")) {
			ds.idDropDown("ctl00_ContentPlaceHolder1_ddlalloc", "Department Asset");
			ds.idDropDown("ctl00_ContentPlaceHolder1_ddlDepartment", allocationTo);
		}


		String fromdate=apr.getRow(2).getCell(2).getStringCellValue().replace("/", "");
		String todate=apr.getRow(7).getCell(6).getStringCellValue().replace("/", "");

		ds.idSendkeys("ctl00_ContentPlaceHolder1_WucFromDate", fromdate);
		ds.idSendkeys("ctl00_ContentPlaceHolder1_WucToDate", todate);


		ds.idDropDown("ctl00_ContentPlaceHolder1_ddl_Allowance", "Allocation");
		ds.idDropDown("ctl00_ContentPlaceHolder1_ddlExport", "EXCELRECORD");
		Thread.sleep(1000);
		ds.idClick("ctl00_ContentPlaceHolder1_btnview");


		Thread.sleep(15000);

		String downloadedFile=ds.LatestDownloadedFile();

		File downfile= new File(downloadedFile);
		FileInputStream downfis = new FileInputStream(downfile);
		Workbook downWB= WorkbookFactory.create(downfis);
		Sheet data= downWB.getSheet("Sheet1");

		int recs=(int)apr.getRow(7).getCell(8).getNumericCellValue();

		for(int i=1;i<=recs;i++) {
			int nr=i+45;


			int r=i+29;

			String status=ret.getRow(r).getCell(7).getStringCellValue();
			if(status.equalsIgnoreCase("Approved")) {

				for(int a=1;a<=200;a++) {

					int d=a+1;
					if(!((d % 2)==0)) {
						d=d+1;
					}

					String acode=ret.getRow(r).getCell(2).getStringCellValue();
					String acode1=data.getRow(d).getCell(1).getStringCellValue();
					String type=  data.getRow(d).getCell(12).getStringCellValue();

					if(type.equalsIgnoreCase("Return")) {

						if(acode.equalsIgnoreCase(acode1))	{
							String aname=ret.getRow(r).getCell(0).getStringCellValue();
							String brand=ret.getRow(r).getCell(1).getStringCellValue();
							String sNo=  ret.getRow(r).getCell(3).getStringCellValue();
							String model=ret.getRow(r).getCell(4).getStringCellValue();
							String aldate= ret.getRow(r).getCell(6).getStringCellValue();
							String redate= ret.getRow(r).getCell(8).getStringCellValue();


							String aname1=data.getRow(d).getCell(2).getStringCellValue();
							String brand1=data.getRow(d).getCell(4).getStringCellValue();
							String sNo1=  data.getRow(d).getCell(6).getStringCellValue();
							String model1=data.getRow(d).getCell(5).getStringCellValue();
							String aldate1= data.getRow(d).getCell(10).getStringCellValue();
							String redate1= data.getRow(d).getCell(11).getStringCellValue();





							if(aname.equalsIgnoreCase(aname1)) {

								if(brand.equalsIgnoreCase(brand1)) {

									if(acode.equalsIgnoreCase(acode1)) {

										if(sNo.equalsIgnoreCase(sNo1)) {

											if(model.equalsIgnoreCase(model1)) {

												if(aldate.equalsIgnoreCase(aldate1)) {

													if(redate.equalsIgnoreCase(redate1)) {

														System.out.println("Asset name Matched in record :"+i);
														Thread.sleep(100);
														System.out.println("brand name Matched in record :"+i);
														Thread.sleep(100);
														System.out.println("Asset Code Matched in record :"+i);
														Thread.sleep(100);
														System.out.println("sNo Matched in record :"+i);
														Thread.sleep(100);
														System.out.println("model name Matched in record :"+i);
														Thread.sleep(100);
														System.out.println("Allocation date Matched in record :"+i);
														Thread.sleep(100);
														System.out.println("Return date Matched in record :"+i);
														Thread.sleep(100);


														ret.createRow(nr);
														ret.getRow(nr).createCell(0).setCellValue(aname1);
														ret.getRow(nr).createCell(1).setCellValue(brand1);
														ret.getRow(nr).createCell(2).setCellValue(acode1);
														ret.getRow(nr).createCell(3).setCellValue(sNo1);
														ret.getRow(nr).createCell(4).setCellValue(model1);
														ret.getRow(nr).createCell(6).setCellValue(aldate1);
														ret.getRow(nr).createCell(7).setCellValue(redate1);

														break;


													}else {
														System.err.println("Return not matched in record :"+i);
														System.out.println("Expected: "+redate);
														System.out.println("Actual: "+redate1);
													}
												}else {
													System.err.println("Allocation date not matched in record :"+i);
													System.out.println("Expected: "+aldate);
													System.out.println("Actual: "+aldate1);
												}
											}else {
												System.err.println("model name not matched in record :"+i);
												System.out.println("Expected: "+model);
												System.out.println("Actual: "+model1);
											}
										}else {
											System.err.println("sNo not matched in record :"+i);
											System.out.println("Expected: "+sNo);
											System.out.println("Actual: "+sNo1);
										}
									}else {
										System.err.println("Asset Code not matched in record :"+i);
										System.out.println("Expected: "+acode);
										System.out.println("Actual: "+acode1);
									}
								}else {
									System.err.println("brand name not matched in record :"+i);
									System.out.println("Expected: "+brand);
									System.out.println("Actual: "+brand1);
								}
							}else {

								System.out.println("Asset name Matched in record :"+i);
								System.out.println("Expected: "+aname);
								System.out.println("Actual: "+aname1);
							}
							Thread.sleep(500);

						}
					}
				}
			}
		}

		FileOutputStream fos= new FileOutputStream(application);
		applicationWB.write(fos);
		System.out.println("Downloaded File Verified Successfully");

	//	ds.AdminLogOut();

	}



}