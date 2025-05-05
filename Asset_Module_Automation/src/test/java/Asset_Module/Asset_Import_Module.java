package Asset_Module;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseSetup.DriverSetup;

public class Asset_Import_Module {

	static WebDriver driver = DriverSetup.driver;
	static String ConfigFile		="C:\\Users\\Heli\\Desktop\\Selenium ScreenShots\\excel fies\\Asset Module\\Asset_Import\\Config_File.xlsx";
	static String ApplicationDetails="C:\\Users\\Heli\\Desktop\\Selenium ScreenShots\\excel fies\\Asset Module\\Asset_Import\\Application and Approval Details.xlsx";


	static String URL="";
	static int TotalNoAssets;
	static int TotalNoApprovedAssets;
	static boolean Imported=false;
	static int TotalEmployees;
	static ArrayList<String> EmpList= new ArrayList<>();



	@Test(priority = 1)
	public static void Admin_Login() throws Exception {

		DriverSetup ds= new DriverSetup();


		File conf= new File(ConfigFile);
		FileInputStream confis = new FileInputStream(conf);
		Workbook conWB= WorkbookFactory.create(confis);
		Sheet ud= conWB.getSheet("User Details");

		URL= ud.getRow(2).getCell(1).getStringCellValue();
		String userID=  ud.getRow(3).getCell(1).getStringCellValue();
		String password=  ud.getRow(4).getCell(1).getStringCellValue();

		try {
			TotalNoAssets=(int) ud.getRow(7).getCell(1).getNumericCellValue();
		} catch (Exception e) {
			TotalNoAssets= Integer.valueOf(ud.getRow(7).getCell(1).getStringCellValue());
		}


		driver.get(URL);
		System.out.println(userID);
		System.out.println(password);
		driver.findElement(By.id("txtusename")).sendKeys(userID);
		driver.findElement(By.id("txtpassword")).sendKeys(password);
		driver.findElement(By.id("btnlogin")).click();


		try {
			Thread.sleep(2000);
			for(int i=1;i<=10;i++) {
				Thread.sleep(500);
				ds.acceptAlert();
			}
		}catch (Exception e) {Thread.sleep(1000);	}

		if(	driver.findElement(By.xpath("//span[normalize-space()='Control Panel']")).isDisplayed()) {
			System.out.println("Admin Login Successfull");
		}
		else {
			System.err.println("Admin Login Unsuccessfull");
		}

	}


	@Test(dependsOnMethods = "Admin_Login")
	public static void Import_Asset_and_Admin_Approval_Check() throws Exception {


		DriverSetup ds= new DriverSetup();
		DriverSetup.ImpWait(15);

		File conf= new File(ConfigFile);
		FileInputStream confis = new FileInputStream(conf);
		Workbook conWB= WorkbookFactory.create(confis);
		//Sheet ud= conWB.getSheet("User Details");
		Sheet aid= conWB.getSheet("Asset Import Details");
		Sheet emp= conWB.getSheet("Employees");


		File AppDet= new File(ApplicationDetails);
		FileInputStream AppDetfis = new FileInputStream(AppDet);
		Workbook AppDetWB= WorkbookFactory.create(AppDetfis);
		Sheet apd= AppDetWB.getSheet("Application details");
		Sheet rv= AppDetWB.getSheet("Report Validation");



		ds.xClick("//span[normalize-space()='Control Panel']");
		Thread.sleep(500);
		ds.xClick("//span[normalize-space()='Import Data']");
		ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");
		ds.idClick("liemp");
		ds.xClick("//label[normalize-space()='Asset Allocation']");
		Thread.sleep(1000);

		ds.idSendFile("ctl00_ContentPlaceHolder2_fileupload1", ConfigFile);

		ds.idSendkeys("ctl00_ContentPlaceHolder2_txtname", "Asset Import Details");
		int rowStartData=2;
		ds.idSendkeys("ctl00_ContentPlaceHolder2_ttxrow", Integer.toString(rowStartData));
		ds.idSendkeys("ctl00_ContentPlaceHolder2_txtrow2", Integer.toString(rowStartData+TotalNoAssets-1));
		ds.idClick("ctl00_ContentPlaceHolder2_btn_add");


		ds.XVisible(30, "//h2[@id='swal2-title']");

		String responseMsg= ds.XpGetText("//h2[@id='swal2-title']");

		if(responseMsg.contains("File Data Imported Successfully")) {
			ds.xClick("//button[normalize-space()='OK']");
			Imported=true;
			TotalNoApprovedAssets=TotalNoAssets;
		}
		if(!responseMsg.contains("File Data Imported Successfully")) {
			String message=responseMsg;
			DriverSetup.makeRed("xpath", "//div[@role='dialog']");
			ds.TakeScreenshot("All assets not Not Allocated ");

			Imported=false;
			Thread.sleep(500);
			System.out.println("The message was:"+message);
			char[] Message=message.toCharArray();

			String number="";

			for(int i=0;i<message.length();i++) {

				char a =Message[i];

				if(a==')') {break;}

				if(Character.isDigit(a)) {
					number=number+a;
				}
			}
			int recs=Integer.parseInt(number);

			System.err.println("Total Unallocated records are: "+recs);
			driver.navigate().refresh();
			driver.findElement(By.xpath("//button[normalize-space()='OK']")).click();
			ds.idClick("ctl00_ContentPlaceHolder2_TabMassage_TabPanel4_btn_showall");

			TotalNoApprovedAssets=TotalNoAssets-recs;
			ds.idClick("ctl00_ContentPlaceHolder2_TabMassage_TabPanel4_rptimportlog_ctl00_chkselectall");
			ds.idClick("ctl00_ContentPlaceHolder2_TabMassage_TabPanel4_btn_delete_Error");
			ds.xClick("//button[normalize-space()='OK']");

		}

		System.out.println("Total Number Of Approved assets are: "+TotalNoApprovedAssets);
		if(TotalNoApprovedAssets<=0) {
			System.err.println("Assets Not Allocated to Any Users");
			Assert.assertFalse(TotalNoApprovedAssets<=0, "Failed");
		}
		else {

			for(int a=1;a<=TotalNoAssets;a++) {

				String AssetCode		= aid.getRow(a).getCell(0).getStringCellValue();
				String AssetCategory	= aid.getRow(a).getCell(1).getStringCellValue();
				String Type				= aid.getRow(a).getCell(2).getStringCellValue();
				String AllocationFor	= aid.getRow(a).getCell(3).getStringCellValue();
				String AllocationDate	= aid.getRow(a).getCell(7).getStringCellValue();
				String AssetStatus		= aid.getRow(a).getCell(9).getStringCellValue();
				String Comments ="";
				String DeptBranch ="";

				try {
					Comments = aid.getRow(a).getCell(14).getStringCellValue();
				} catch (Exception e) {		}


				String EmpCode	="";
				String Branch	="";
				String Department="";


				apd.createRow(a+1);

				if(AllocationFor.equalsIgnoreCase("Employee")) {
					EmpCode	= aid.getRow(a).getCell(4).getStringCellValue();
					apd.getRow(a+1).createCell(4).setCellValue(EmpCode);
				}

				if(AllocationFor.equalsIgnoreCase("Branch")) {
					Branch	= aid.getRow(a).getCell(5).getStringCellValue();
					apd.getRow(a+1).createCell(5).setCellValue(Branch);
				}

				if(AllocationFor.equalsIgnoreCase("Department")) {
					Department	= aid.getRow(a).getCell(6).getStringCellValue();
					DeptBranch	= aid.getRow(a).getCell(13).getStringCellValue();
					apd.getRow(a+1).createCell(6).setCellValue(Department);
					apd.getRow(a+1).createCell(13).setCellValue(DeptBranch);
				}

				apd.getRow(a+1).createCell(0).setCellValue(AssetCode);
				apd.getRow(a+1).createCell(1).setCellValue(AssetCategory);
				apd.getRow(a+1).createCell(2).setCellValue(Type);
				apd.getRow(a+1).createCell(3).setCellValue(AllocationFor);
				apd.getRow(a+1).createCell(7).setCellValue(AllocationDate);
				apd.getRow(a+1).createCell(9).setCellValue(AssetStatus);

				try {
					apd.getRow(a+1).createCell(14).setCellValue(Comments);
				} catch (Exception e) {		}


			}



			ds.xClick("//span[normalize-space()='Loan/Claim']");
			ds.xClick("//span[normalize-space()='Asset']");
			ds.xClick("//span[normalize-space()='Admin Asset Approval']");


			for(int a=1;a<=TotalNoAssets;a++) {

				String AssetCategory=aid.getRow(a).getCell(1).getStringCellValue();
				String AssetCode = aid.getRow(a).getCell(0).getStringCellValue();

				for(int b=1;b<=TotalNoApprovedAssets;b++) {

					int tr=b+1;
					String tAssetCategory=ds.XpGetText("//table[@id='tblAssetApproval']/tbody[1]/tr["+tr+"]/td[3]");
					String AssetType=ds.XpGetText("//table[@id='tblAssetApproval']/tbody[1]/tr["+tr+"]/td[9]");

					if(tAssetCategory.equalsIgnoreCase(AssetCategory)) {

						Thread.sleep(3000);
						try {ds.idClick("ctl00_ContentPlaceHolder2_rptapplication_ctl0"+b+"_btnShow");}
						catch (Exception e) {ds.idClick("ctl00_ContentPlaceHolder2_rptapplication_ctl"+b+"_btnShow");}
						Thread.sleep(500);
						String tAssetCode = ds.XpGetText("//table[@id='tblrp1']/tbody[1]/tr[2]/td[2]");

						if(tAssetCode.equalsIgnoreCase(AssetCode)) {
							apd.getRow(a+1).createCell(15).setCellValue("Approved");

							String AsName=		ds.XpGetText("//table[@id='tblrp1']/tbody[1]/tr[2]/td[1]");
							String AsCode=		ds.XpGetText("//table[@id='tblrp1']/tbody[1]/tr[2]/td[2]");
							String AsBrand=		ds.XpGetText("//table[@id='tblrp1']/tbody[1]/tr[2]/td[3]");
							String AsModel=		ds.XpGetText("//table[@id='tblrp1']/tbody[1]/tr[2]/td[4]");
							String AssSno=		ds.XpGetText("//table[@id='tblrp1']/tbody[1]/tr[2]/td[5]");
							String AsVendor=	ds.XpGetText("//table[@id='tblrp1']/tbody[1]/tr[2]/td[6]");
							String AsAqDate=	ds.XpGetText("//table[@id='tblrp1']/tbody[1]/tr[2]/td[7]");
							String AsWarStarts= ds.XpGetText("//table[@id='tblrp1']/tbody[1]/tr[2]/td[8]");
							String AsWarEnds=	ds.XpGetText("//table[@id='tblrp1']/tbody[1]/tr[2]/td[9]");
							String AsAlDate=	ds.XpGetText("//table[@id='tblrp1']/tbody[1]/tr[2]/td[10]");

							int stRow=a+21;
							apd.createRow(stRow);

							apd.getRow(stRow).createCell(0).setCellValue(AsName);
							apd.getRow(stRow).createCell(1).setCellValue(AsCode);
							apd.getRow(stRow).createCell(2).setCellValue(AsBrand);
							apd.getRow(stRow).createCell(3).setCellValue(AsModel);
							apd.getRow(stRow).createCell(4).setCellValue(AssSno);
							apd.getRow(stRow).createCell(5).setCellValue(AsVendor);
							apd.getRow(stRow).createCell(6).setCellValue(AsAqDate);
							apd.getRow(stRow).createCell(7).setCellValue(AsWarStarts);
							apd.getRow(stRow).createCell(8).setCellValue(AsWarEnds);
							apd.getRow(stRow).createCell(9).setCellValue(AsAlDate);
							apd.getRow(stRow).createCell(10).setCellValue(AssetType);


							ds.xClick("//img[@title='Close']");
							break;
						}else {ds.xClick("//img[@title='Close']");
						apd.getRow(a+1).createCell(15).setCellValue("Not Allocated");
						}

					}

				}

			}

			for(int a=1;a<=TotalNoAssets;a++) {

				Cell cell=apd.getRow(a+1).getCell(15);

				if(cell ==null) {

					apd.getRow(a+1).createCell(15).setCellValue("Not Allocated");

				}

			}

			//Deleting the previously added Records in the Report validation Sheet

			for(int k=2;k<=100;k++) {
				//boolean dt=false;
				//for(int k1=0;k1<=16;k++) {

				try {
					if(k>100) {break;}
					if(!(rv.getRow(k)==null)) {
						rv.removeRow(rv.getRow(k));
						System.out.println("Removed row is:"+k);
						break;
					}
				} catch (Exception e) {	if(k>100) {break;}}

				//}
				if(k>100) {break;}

			}








			TotalEmployees=1;

			for(int a=1;a<=TotalNoAssets;a++) {
				boolean dup=false;
				if(!(aid.getRow(a).getCell(3)==null)) {
					String type=aid.getRow(a).getCell(3).getStringCellValue();
					if(type.equalsIgnoreCase("Employee")) {
						String id=aid.getRow(a).getCell(4).getStringCellValue();
						if(TotalEmployees==1) {
							emp.createRow(TotalEmployees);
							EmpList.add(id);
							emp.getRow(TotalEmployees).createCell(0).setCellValue(id);
							TotalEmployees++;
						}
						else {
							for(int b=1;b<TotalEmployees;b++) {
								String ID=emp.getRow(b).getCell(0).getStringCellValue();
								if(ID.equalsIgnoreCase(id)) {
									dup=true;
									break;
								}
								else {dup=false;}

							}
							if(!dup) {
								emp.createRow(TotalEmployees);
								System.out.println("Employee id: "+id);
								emp.getRow(TotalEmployees).createCell(0).setCellValue(id);
								EmpList.add(id);
								TotalEmployees++;
							}
						}


					}
				}

			}
			FileOutputStream fos= new FileOutputStream(AppDet);
			AppDetWB.write(fos);
			AppDetWB.close();

			FileOutputStream fos1= new FileOutputStream(conf);
			conWB.write(fos1);
			conWB.close();

		}
	}


	@Test(dependsOnMethods = "Import_Asset_and_Admin_Approval_Check")

	public static void Asset_Reports_Storing_Validating() throws Exception {

		boolean Employee=false;
		boolean Branch=false;
		boolean Department=false;

		DriverSetup ds= new DriverSetup();
		DriverSetup.ImpWait(15);

		File conf= new File(ConfigFile);
		FileInputStream confis = new FileInputStream(conf);
		Workbook conWB= WorkbookFactory.create(confis);
		//Sheet ud= conWB.getSheet("User Details");
		Sheet aid= conWB.getSheet("Asset Import Details");
		Sheet emp= conWB.getSheet("Employees");


		File AppDet= new File(ApplicationDetails);
		FileInputStream AppDetfis = new FileInputStream(AppDet);
		Workbook AppDetWB= WorkbookFactory.create(AppDetfis);
		Sheet apd= AppDetWB.getSheet("Application details");
		Sheet rv= AppDetWB.getSheet("Report Validation");

		ds.xClick("//span[normalize-space()='Reports']");
		ds.xClick("//span[contains(text(),'Loan/Claim/Asset Reports')]");
		ds.xClick("//a[normalize-space()='Asset Allocation Report']");
		Thread.sleep(2000);


		for(int i =1; i<=TotalNoAssets;i++) {

			String Type=aid.getRow(i).getCell(3).getStringCellValue();

			if(Type.equalsIgnoreCase("Employee")) {
				Employee=true;
			}
			if(Type.equalsIgnoreCase("Branch")) {
				Branch=true;
			}
			if(Type.equalsIgnoreCase("Department")) {
				Department=true;
			}

			for(int a=TotalNoAssets;a>=1;a--) {

				if(!(emp.getRow(a)==null)) {
					emp.removeRow(emp.getRow(a));
				}
			}

		}


		///////////////// Employee Allocated Assets Reports
		if(Employee) {

			String AlDate="";
			String EmpCode="";
			boolean us=false;

			for(int i =1; i<=TotalNoAssets;i++) {

				String Type=aid.getRow(i).getCell(3).getStringCellValue();

				if(Type.equalsIgnoreCase("Employee")) {
					AlDate=aid.getRow(i).getCell(7).getStringCellValue();
					break;
				}

			}

			ds.idSendkeys("ctl00_ContentPlaceHolder1_WucFromDate", AlDate);
			ds.idDropDown("ctl00_ContentPlaceHolder1_ddlalloc", "Employee Asset");
			ds.idDropDown("ctl00_ContentPlaceHolder1_ddlExport", "EXCELRECORD");


			ds.idClick("ctl00_ContentPlaceHolder1_btn_add");


			int limit= driver.findElement(By.xpath("//table[@id='tblrp']/tbody[1]")).findElements(By.tagName("tr")).size();
			System.out.println("Total rows count in the Employee data table is : "+limit);

			System.out.println("total Employees are: "+TotalEmployees);


			for(int k=1; k<=TotalEmployees-1;k++) {

				String Type=aid.getRow(k).getCell(3).getStringCellValue();

				System.out.println("The Type is :"+Type);
				//System.out.println("1st user is :"+emp.getRow(1).getCell(0).getStringCellValue());e

				for(int a=2;a<=limit;a++) {


					try {
						EmpCode=emp.getRow(k).getCell(0).getStringCellValue();
					}
					catch (Exception e) {
						EmpCode=EmpList.get(k-1);
					}

					String code=ds.XpGetText("//table[@id='tblrp']/tbody[1]/tr["+a+"]/td[2]");

					//						System.out.println("Expected: "+EmpCode);
					//						System.out.println("Actual: "+code);
					if(code.contains(EmpCode)) {

						System.out.println("Employee code at: "+a);
						boolean selected=false;

						if(a<=9) {
							selected=ds.idSelected("ctl00_ContentPlaceHolder1_rptleavereport_ctl0"+a+"_chkgvselect");
						}
						if(a>9) {
							selected=ds.idSelected("ctl00_ContentPlaceHolder1_rptleavereport_ctl"+a+"_chkgvselect");
						}

						if(!selected) {
							if(a<=9) {
								ds.idClick("ctl00_ContentPlaceHolder1_rptleavereport_ctl0"+a+"_chkgvselect");
								us=true;
							}
							if(a>9) {
								ds.idClick("ctl00_ContentPlaceHolder1_rptleavereport_ctl"+a+"_chkgvselect");
								us=true;
							}

						}
						break;
					}

				}

			}

			if(us) {
				ds.idClick("ctl00_ContentPlaceHolder1_btn_delete_down");

				Thread.sleep(5000);

				String downloadedFile=ds.LatestDownloadedFile();
				File downfile= new File(downloadedFile);
				FileInputStream downfis = new FileInputStream(downfile);
				Workbook downWB= WorkbookFactory.create(downfis);
				Sheet data= downWB.getSheet("Sheet1");


				for(int b=1;b<=data.getPhysicalNumberOfRows();b++) {
					System.out.println("data row: "+b);
					if((data.getRow(b)==null)) {

					}
					//if(!(data.getRow(b).getCell(0)==null)) {

					else{Cell cell= data.getRow(b).getCell(0);

					//if(cell.getCellType()==Cell.CELL_TYPE_STRING) { This code is modified to below code

					if(cell.getCellType()==CellType.STRING) {
						String id=cell.getStringCellValue();


						for(int d=1;d<=TotalNoAssets;d++) {

							String typ=apd.getRow(d+1).getCell(3).getStringCellValue();
							if(typ.equalsIgnoreCase("Employee")) {
								String userid=apd.getRow(d+1).getCell(4).getStringCellValue();

								if(id.contains(userid)) {

									for(int c=b;c<=2*data.getPhysicalNumberOfRows();c++) {

										if(!(data.getRow(c+1)==null)){

											Cell ctype=	data.getRow(c+1).getCell(0);
											//if(ctype.getCellType()==Cell.CELL_TYPE_NUMERIC) { this code was changed to below code
											if(ctype.getCellType()==CellType.NUMERIC) {
												String AccetCode=data.getRow(c+1).getCell(1).getStringCellValue();
												String acode=apd.getRow(d+1).getCell(0).getStringCellValue();
												String ast=apd.getRow(d+1).getCell(15).getStringCellValue();

												if(acode.equalsIgnoreCase(AccetCode) && ast.equalsIgnoreCase("Approved")) {

													int e=rv.getPhysicalNumberOfRows();


													rv.createRow(e);

													rv.getRow(e).createCell(0).setCellValue(userid);

													if(!(data.getRow(c+1).getCell(1)==null)  && !(data.getRow(c+1)==null)) {
														rv.getRow(e).createCell(1).setCellValue(data.getRow(c+1).getCell(1).getStringCellValue());
													}

													if(!(data.getRow(c+1).getCell(2)==null)  && !(data.getRow(c+1)==null)) {
														rv.getRow(e).createCell(2).setCellValue(data.getRow(c+1).getCell(2).getStringCellValue());
													}

													if(!(data.getRow(c+1).getCell(3)==null) && !(data.getRow(c+1)==null)) {
														rv.getRow(e).createCell(3).setCellValue(data.getRow(c+1).getCell(3).getStringCellValue());
													}

													if(!(data.getRow(c+1).getCell(4)==null) && !(data.getRow(c+1)==null)) {
														rv.getRow(e).createCell(4).setCellValue(data.getRow(c+1).getCell(4).getStringCellValue());
													}

													if(!(data.getRow(c+1).getCell(5)==null) && !(data.getRow(c+1)==null)) {
														rv.getRow(e).createCell(5).setCellValue(data.getRow(c+1).getCell(5).getStringCellValue());
													}

													if(!(data.getRow(c+1).getCell(6)==null) && !(data.getRow(c+1)==null)) { //try catch use
														try {
															rv.getRow(e).createCell(6).setCellValue(data.getRow(c+1).getCell(6).getStringCellValue());
														} catch (Exception e1) {
															rv.getRow(e).createCell(6).setCellValue(data.getRow(c+1).getCell(6).getNumericCellValue());
														}

													}

													if(!(data.getRow(c+1).getCell(7)==null) && !(data.getRow(c+1)==null)) {
														rv.getRow(e).createCell(7).setCellValue(data.getRow(c+1).getCell(7).getStringCellValue());
													}

													if(!(data.getRow(c+1).getCell(8)==null) && !(data.getRow(c+1)==null)) {
														rv.getRow(e).createCell(8).setCellValue(data.getRow(c+1).getCell(8).getStringCellValue());
													}

													if(!(data.getRow(c+1).getCell(9)==null) && !(data.getRow(c+1)==null)) {
														rv.getRow(e).createCell(9).setCellValue(data.getRow(c+1).getCell(9).getStringCellValue());
													}

													if(!(data.getRow(c+1).getCell(10)==null) && !(data.getRow(c+1)==null)) {
														rv.getRow(e).createCell(10).setCellValue(data.getRow(c+1).getCell(10).getStringCellValue());
													}

													if(!(data.getRow(c+1)==null) && !(data.getRow(c+1).getCell(11)==null)) {
														rv.getRow(e).createCell(11).setCellValue(data.getRow(c+1).getCell(11).getStringCellValue());
													}

													if(!(data.getRow(c+1).getCell(12)==null) && !(data.getRow(c+1)==null)) {
														rv.getRow(e).createCell(12).setCellValue(data.getRow(c+1).getCell(12).getStringCellValue());
													}

													if(!(data.getRow(c+1).getCell(13)==null) && !(data.getRow(c+1)==null)) {
														rv.getRow(e).createCell(13).setCellValue(data.getRow(c+1).getCell(13).getStringCellValue());
													}
													rv.getRow(e).createCell(14).setCellValue("Employee");

												}

												if(acode.equalsIgnoreCase(AccetCode) && !ast.equalsIgnoreCase("Approved")) {
													//int e=rv.getPhysicalNumberOfRows();
													int e=rv.getPhysicalNumberOfRows();
													rv.createRow(e);

													rv.getRow(e).createCell(0).setCellValue(userid);

													if(!(data.getRow(c+1).getCell(1)==null)  && !(data.getRow(c+1)==null)) {
														rv.getRow(e).createCell(1).setCellValue(data.getRow(c+1).getCell(1).getStringCellValue());
													}

													if(!(data.getRow(c+1).getCell(2)==null) && !(data.getRow(c+1)==null)) {
														rv.getRow(e).createCell(2).setCellValue(data.getRow(c+1).getCell(2).getStringCellValue());

													}

													if(!(data.getRow(c+1).getCell(3)==null) && !(data.getRow(c+1)==null)) {
														rv.getRow(e).createCell(3).setCellValue(data.getRow(c+1).getCell(3).getStringCellValue());
													}

													if(!(data.getRow(c+1).getCell(4)==null) && !(data.getRow(c+1)==null)) {
														rv.getRow(e).createCell(4).setCellValue(data.getRow(c+1).getCell(4).getStringCellValue());
													}

													if(!(data.getRow(c+1).getCell(5)==null) && !(data.getRow(c+1)==null)) {
														rv.getRow(e).createCell(5).setCellValue(data.getRow(c+1).getCell(5).getStringCellValue());
													}

													if(!(data.getRow(c+1).getCell(6)==null) && !(data.getRow(c+1)==null)) { //try catch use
														try {
															rv.getRow(e).createCell(6).setCellValue(data.getRow(c+1).getCell(6).getStringCellValue());
														} catch (Exception e1) {
															rv.getRow(e).createCell(6).setCellValue(data.getRow(c+1).getCell(6).getNumericCellValue());
														}

													}

													if(!(data.getRow(c+1).getCell(7)==null) && !(data.getRow(c+1)==null)) {
														rv.getRow(e).createCell(7).setCellValue(data.getRow(c+1).getCell(7).getStringCellValue());
													}

													if(!(data.getRow(c+1).getCell(8)==null) && !(data.getRow(c+1)==null)) {
														rv.getRow(e).createCell(8).setCellValue(data.getRow(c+1).getCell(8).getStringCellValue());
													}

													if(!(data.getRow(c+1).getCell(9)==null) && !(data.getRow(c+1)==null)) {
														rv.getRow(e).createCell(9).setCellValue(data.getRow(c+1).getCell(9).getStringCellValue());
													}

													if(!(data.getRow(c+1).getCell(10)==null) && !(data.getRow(c+1)==null)) {
														rv.getRow(e).createCell(10).setCellValue(data.getRow(c+1).getCell(10).getStringCellValue());
													}

													if(!(data.getRow(c+1).getCell(11)==null) && !(data.getRow(c+1)==null)) {
														rv.getRow(e).createCell(11).setCellValue(data.getRow(c+1).getCell(11).getStringCellValue());
													}

													if(!(data.getRow(c+1).getCell(12)==null) && !(data.getRow(c+1)==null)) {
														rv.getRow(e).createCell(12).setCellValue(data.getRow(c+1).getCell(12).getStringCellValue());
													}

													if(!(data.getRow(c+1).getCell(13)==null) && !(data.getRow(c+1)==null)) {
														rv.getRow(e).createCell(13).setCellValue(data.getRow(c+1).getCell(13).getStringCellValue());
													}
													rv.getRow(e).createCell(14).setCellValue("Not Allocated Asset");

												}
											}
										}
									}
								}
							}
						}
					}
					}
				}
			}
		}

		///////////////// Branch Allocated Assets Reports
		if(Branch) {

			String AlDate="";

			for(int i =1; i<=TotalNoAssets;i++) {

				String Type=aid.getRow(i).getCell(3).getStringCellValue();

				if(Type.equalsIgnoreCase("Branch")) {
					AlDate=aid.getRow(i).getCell(7).getStringCellValue();
					break;
				}

			}

			ds.idSendkeys("ctl00_ContentPlaceHolder1_WucFromDate", AlDate);
			ds.idDropDown("ctl00_ContentPlaceHolder1_ddlalloc", "Branch Asset");
			ds.idDropDown("ctl00_ContentPlaceHolder1_ddlExport", "EXCELRECORD");


			ds.idClick("ctl00_ContentPlaceHolder1_btnview");



			Thread.sleep(5000);

			String downloadedFile=ds.LatestDownloadedFile();
			File downfile= new File(downloadedFile);
			FileInputStream downfis = new FileInputStream(downfile);
			Workbook downWB= WorkbookFactory.create(downfis);
			Sheet data= downWB.getSheet("Sheet1");


			for(int b=1;b<=data.getPhysicalNumberOfRows();b++) {
				System.out.println("data row: "+b);
				if((data.getRow(b)==null)) {

				}
				//if(!(data.getRow(b).getCell(0)==null)) {

				else{Cell cell= data.getRow(b).getCell(0);

				if(cell.getCellType()==CellType.STRING) {
					String brabch=cell.getStringCellValue();


					for(int d=1;d<=TotalNoAssets;d++) {

						String typ=apd.getRow(d+1).getCell(3).getStringCellValue();
						if(typ.equalsIgnoreCase("Branch")) {
							String Branc=apd.getRow(d+1).getCell(5).getStringCellValue();

							if(brabch.contains(Branc)) {

								for(int c=b;c<=2*data.getPhysicalNumberOfRows();c++) {

									if(!(data.getRow(c+1)==null)){

										Cell ctype=	data.getRow(c+1).getCell(0);
										if(ctype.getCellType()==CellType.STRING) {
											String AccetCode=data.getRow(c+1).getCell(1).getStringCellValue();
											String acode=apd.getRow(d+1).getCell(0).getStringCellValue();
											String ast=apd.getRow(d+1).getCell(15).getStringCellValue();

											if(acode.equalsIgnoreCase(AccetCode) && ast.equalsIgnoreCase("Approved")) {

												int e=rv.getPhysicalNumberOfRows();


												rv.createRow(e);

												rv.getRow(e).createCell(0).setCellValue(Branc);

												if(!(data.getRow(c+1).getCell(1)==null)  && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(1).setCellValue(data.getRow(c+1).getCell(1).getStringCellValue());
												}

												if(!(data.getRow(c+1).getCell(2)==null)  && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(2).setCellValue(data.getRow(c+1).getCell(2).getStringCellValue());
												}

												if(!(data.getRow(c+1).getCell(3)==null) && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(3).setCellValue(data.getRow(c+1).getCell(3).getStringCellValue());
												}

												if(!(data.getRow(c+1).getCell(4)==null) && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(4).setCellValue(data.getRow(c+1).getCell(4).getStringCellValue());
												}

												if(!(data.getRow(c+1).getCell(5)==null) && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(5).setCellValue(data.getRow(c+1).getCell(5).getStringCellValue());
												}

												if(!(data.getRow(c+1).getCell(6)==null) && !(data.getRow(c+1)==null)) { //try catch use
													try {
														rv.getRow(e).createCell(6).setCellValue(data.getRow(c+1).getCell(6).getStringCellValue());
													} catch (Exception e1) {
														rv.getRow(e).createCell(6).setCellValue(data.getRow(c+1).getCell(6).getNumericCellValue());
													}

												}

												if(!(data.getRow(c+1).getCell(7)==null) && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(7).setCellValue(data.getRow(c+1).getCell(7).getStringCellValue());
												}

												if(!(data.getRow(c+1).getCell(8)==null) && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(8).setCellValue(data.getRow(c+1).getCell(8).getStringCellValue());
												}

												if(!(data.getRow(c+1).getCell(9)==null) && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(9).setCellValue(data.getRow(c+1).getCell(9).getStringCellValue());
												}

												if(!(data.getRow(c+1).getCell(10)==null) && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(10).setCellValue(data.getRow(c+1).getCell(10).getStringCellValue());
												}

												if(!(data.getRow(c+1)==null) && !(data.getRow(c+1).getCell(11)==null)) {
													rv.getRow(e).createCell(11).setCellValue(data.getRow(c+1).getCell(11).getStringCellValue());
												}

												if(!(data.getRow(c+1).getCell(12)==null) && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(12).setCellValue(data.getRow(c+1).getCell(12).getStringCellValue());
												}

												if(!(data.getRow(c+1).getCell(13)==null) && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(13).setCellValue(data.getRow(c+1).getCell(13).getStringCellValue());
												}
												rv.getRow(e).createCell(14).setCellValue("Branch");
											}

											if(acode.equalsIgnoreCase(AccetCode) && !ast.equalsIgnoreCase("Approved")) {
												//int e=rv.getPhysicalNumberOfRows();
												int e=rv.getPhysicalNumberOfRows();
												rv.createRow(e);

												rv.getRow(e).createCell(0).setCellValue(Branc);

												if(!(data.getRow(c+1).getCell(1)==null)  && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(1).setCellValue(data.getRow(c+1).getCell(1).getStringCellValue());
												}

												if(!(data.getRow(c+1).getCell(2)==null) && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(2).setCellValue(data.getRow(c+1).getCell(2).getStringCellValue());

												}

												if(!(data.getRow(c+1).getCell(3)==null) && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(3).setCellValue(data.getRow(c+1).getCell(3).getStringCellValue());
												}

												if(!(data.getRow(c+1).getCell(4)==null) && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(4).setCellValue(data.getRow(c+1).getCell(4).getStringCellValue());
												}

												if(!(data.getRow(c+1).getCell(5)==null) && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(5).setCellValue(data.getRow(c+1).getCell(5).getStringCellValue());
												}

												if(!(data.getRow(c+1).getCell(6)==null) && !(data.getRow(c+1)==null)) { //try catch use
													try {
														rv.getRow(e).createCell(6).setCellValue(data.getRow(c+1).getCell(6).getStringCellValue());
													} catch (Exception e1) {
														rv.getRow(e).createCell(6).setCellValue(data.getRow(c+1).getCell(6).getNumericCellValue());
													}

												}

												if(!(data.getRow(c+1).getCell(7)==null) && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(7).setCellValue(data.getRow(c+1).getCell(7).getStringCellValue());
												}

												if(!(data.getRow(c+1).getCell(8)==null) && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(8).setCellValue(data.getRow(c+1).getCell(8).getStringCellValue());
												}

												if(!(data.getRow(c+1).getCell(9)==null) && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(9).setCellValue(data.getRow(c+1).getCell(9).getStringCellValue());
												}

												if(!(data.getRow(c+1).getCell(10)==null) && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(10).setCellValue(data.getRow(c+1).getCell(10).getStringCellValue());
												}

												if(!(data.getRow(c+1).getCell(11)==null) && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(11).setCellValue(data.getRow(c+1).getCell(11).getStringCellValue());
												}

												if(!(data.getRow(c+1).getCell(12)==null) && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(12).setCellValue(data.getRow(c+1).getCell(12).getStringCellValue());
												}

												if(!(data.getRow(c+1).getCell(13)==null) && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(13).setCellValue(data.getRow(c+1).getCell(13).getStringCellValue());
												}
												rv.getRow(e).createCell(14).setCellValue("Not Allocated Asset");

											}
										}
									}
								}
							}
						}
					}
				}
				}
			}
		}



		///////////////// Department Allocated Assets Reports

		if(Department)  {

			String AlDate="";

			for(int i =1; i<=TotalNoAssets;i++) {

				String Type=aid.getRow(i).getCell(3).getStringCellValue();

				if(Type.equalsIgnoreCase("Department")) {
					AlDate=aid.getRow(i).getCell(7).getStringCellValue();
					break;
				}

			}

			ds.idSendkeys("ctl00_ContentPlaceHolder1_WucFromDate", AlDate);
			ds.idDropDown("ctl00_ContentPlaceHolder1_ddlalloc", "Department Asset");
			ds.idDropDown("ctl00_ContentPlaceHolder1_ddlExport", "EXCELRECORD");


			ds.idClick("ctl00_ContentPlaceHolder1_btnview");



			Thread.sleep(5000);

			String downloadedFile=ds.LatestDownloadedFile();
			File downfile= new File(downloadedFile);
			FileInputStream downfis = new FileInputStream(downfile);
			Workbook downWB= WorkbookFactory.create(downfis);
			Sheet data= downWB.getSheet("Sheet1");


			for(int b=1;b<=data.getPhysicalNumberOfRows();b++) {
				System.out.println("data row: "+b);
				if((data.getRow(b)==null)) {

				}
				//if(!(data.getRow(b).getCell(0)==null)) {

				else{Cell cell= data.getRow(b).getCell(0);

				if(cell.getCellType()==CellType.NUMERIC) {
					String dep=cell.getStringCellValue();


					for(int d=1;d<=TotalNoAssets;d++) {

						String typ=apd.getRow(d+1).getCell(3).getStringCellValue();
						if(typ.equalsIgnoreCase("Department")) {
							String Dep=apd.getRow(d+1).getCell(6).getStringCellValue();
							String DepBr=apd.getRow(d+1).getCell(13).getStringCellValue();

							if(dep.contains(Dep) && dep.contains(DepBr)) {

								for(int c=b;c<=2*data.getPhysicalNumberOfRows();c++) {

									if(!(data.getRow(c+1)==null)){

										Cell ctype=	data.getRow(c+1).getCell(0);
										if(ctype.getCellType()==CellType.NUMERIC) {
											String AccetCode=data.getRow(c+1).getCell(1).getStringCellValue();
											String acode=apd.getRow(d+1).getCell(0).getStringCellValue();
											String ast=apd.getRow(d+1).getCell(15).getStringCellValue();

											if(acode.equalsIgnoreCase(AccetCode) && ast.equalsIgnoreCase("Approved")) {

												int e=rv.getPhysicalNumberOfRows();


												rv.createRow(e);

												rv.getRow(e).createCell(0).setCellValue(Dep);

												if(!(data.getRow(c+1).getCell(1)==null)  && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(1).setCellValue(data.getRow(c+1).getCell(1).getStringCellValue());
												}

												if(!(data.getRow(c+1).getCell(2)==null)  && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(2).setCellValue(data.getRow(c+1).getCell(2).getStringCellValue());
												}

												if(!(data.getRow(c+1).getCell(3)==null) && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(3).setCellValue(data.getRow(c+1).getCell(3).getStringCellValue());
												}

												if(!(data.getRow(c+1).getCell(4)==null) && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(4).setCellValue(data.getRow(c+1).getCell(4).getStringCellValue());
												}

												if(!(data.getRow(c+1).getCell(5)==null) && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(5).setCellValue(data.getRow(c+1).getCell(5).getStringCellValue());
												}

												if(!(data.getRow(c+1).getCell(6)==null) && !(data.getRow(c+1)==null)) { //try catch use
													try {
														rv.getRow(e).createCell(6).setCellValue(data.getRow(c+1).getCell(6).getStringCellValue());
													} catch (Exception e1) {
														rv.getRow(e).createCell(6).setCellValue(data.getRow(c+1).getCell(6).getNumericCellValue());
													}

												}

												if(!(data.getRow(c+1).getCell(7)==null) && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(7).setCellValue(data.getRow(c+1).getCell(7).getStringCellValue());
												}

												if(!(data.getRow(c+1).getCell(8)==null) && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(8).setCellValue(data.getRow(c+1).getCell(8).getStringCellValue());
												}

												if(!(data.getRow(c+1).getCell(9)==null) && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(9).setCellValue(data.getRow(c+1).getCell(9).getStringCellValue());
												}

												if(!(data.getRow(c+1).getCell(10)==null) && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(10).setCellValue(data.getRow(c+1).getCell(10).getStringCellValue());
												}

												if(!(data.getRow(c+1)==null) && !(data.getRow(c+1).getCell(11)==null)) {
													rv.getRow(e).createCell(11).setCellValue(data.getRow(c+1).getCell(11).getStringCellValue());
												}

												if(!(data.getRow(c+1).getCell(12)==null) && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(12).setCellValue(data.getRow(c+1).getCell(12).getStringCellValue());
												}

												if(!(data.getRow(c+1).getCell(13)==null) && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(13).setCellValue(data.getRow(c+1).getCell(13).getStringCellValue());
												}
												rv.getRow(e).createCell(14).setCellValue("Department");
											}

											if(acode.equalsIgnoreCase(AccetCode) && !ast.equalsIgnoreCase("Approved")) {
												//int e=rv.getPhysicalNumberOfRows();
												int e=rv.getPhysicalNumberOfRows();
												rv.createRow(e);

												rv.getRow(e).createCell(0).setCellValue(Dep);

												if(!(data.getRow(c+1).getCell(1)==null)  && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(1).setCellValue(data.getRow(c+1).getCell(1).getStringCellValue());
												}

												if(!(data.getRow(c+1).getCell(2)==null) && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(2).setCellValue(data.getRow(c+1).getCell(2).getStringCellValue());

												}

												if(!(data.getRow(c+1).getCell(3)==null) && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(3).setCellValue(data.getRow(c+1).getCell(3).getStringCellValue());
												}

												if(!(data.getRow(c+1).getCell(4)==null) && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(4).setCellValue(data.getRow(c+1).getCell(4).getStringCellValue());
												}

												if(!(data.getRow(c+1).getCell(5)==null) && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(5).setCellValue(data.getRow(c+1).getCell(5).getStringCellValue());
												}

												if(!(data.getRow(c+1).getCell(6)==null) && !(data.getRow(c+1)==null)) { //try catch use
													try {
														rv.getRow(e).createCell(6).setCellValue(data.getRow(c+1).getCell(6).getStringCellValue());
													} catch (Exception e1) {
														rv.getRow(e).createCell(6).setCellValue(data.getRow(c+1).getCell(6).getNumericCellValue());
													}

												}

												if(!(data.getRow(c+1).getCell(7)==null) && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(7).setCellValue(data.getRow(c+1).getCell(7).getStringCellValue());
												}

												if(!(data.getRow(c+1).getCell(8)==null) && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(8).setCellValue(data.getRow(c+1).getCell(8).getStringCellValue());
												}

												if(!(data.getRow(c+1).getCell(9)==null) && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(9).setCellValue(data.getRow(c+1).getCell(9).getStringCellValue());
												}

												if(!(data.getRow(c+1).getCell(10)==null) && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(10).setCellValue(data.getRow(c+1).getCell(10).getStringCellValue());
												}

												if(!(data.getRow(c+1).getCell(11)==null) && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(11).setCellValue(data.getRow(c+1).getCell(11).getStringCellValue());
												}

												if(!(data.getRow(c+1).getCell(12)==null) && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(12).setCellValue(data.getRow(c+1).getCell(12).getStringCellValue());
												}

												if(!(data.getRow(c+1).getCell(13)==null) && !(data.getRow(c+1)==null)) {
													rv.getRow(e).createCell(13).setCellValue(data.getRow(c+1).getCell(13).getStringCellValue());
												}
												rv.getRow(e).createCell(14).setCellValue("Not Allocated Asset");

											}
										}
									}
								}
							}
						}
					}
				}
				}
			}
		}
		//		FileOutputStream fos= new FileOutputStream(AppDet);
		//		AppDetWB.write(fos);
		//
		try {

			for(int a=2;a<=TotalNoApprovedAssets+1;a++){

				String AssetAllocationTo=rv.getRow(a).getCell(0).getStringCellValue();
				String AssetCode=rv.getRow(a).getCell(1).getStringCellValue();
				String AssetCategory=rv.getRow(a).getCell(2).getStringCellValue();
				String AssetType=rv.getRow(a).getCell(12).getStringCellValue();
				String AssetAllocationFor=rv.getRow(a).getCell(14).getStringCellValue();



				for(int b=2;b<=TotalNoAssets+1;b++) {


					String assetCode=apd.getRow(b).getCell(0).getStringCellValue();
					String assetCategory=apd.getRow(b).getCell(1).getStringCellValue();
					String assetType=apd.getRow(b).getCell(2).getStringCellValue();
					String assetAllocationFor=apd.getRow(b).getCell(3).getStringCellValue();
					String assetAllocationTo="";
					String assetStatus=apd.getRow(b).getCell(15).getStringCellValue();

					if(assetAllocationFor.equalsIgnoreCase("Employee")) {
						assetAllocationTo=apd.getRow(b).getCell(4).getStringCellValue();
					}
					if(assetAllocationFor.equalsIgnoreCase("Branch")) {
						assetAllocationTo=apd.getRow(b).getCell(5).getStringCellValue();
					}
					if(assetAllocationFor.equalsIgnoreCase("Department")) {
						assetAllocationTo=apd.getRow(b).getCell(6).getStringCellValue();
					}

					if(assetStatus.equalsIgnoreCase("Approved")) {
						if(assetCode.equalsIgnoreCase(AssetCode)) {
							if(assetCategory.equalsIgnoreCase(AssetCategory)) {
								if(assetType.equalsIgnoreCase(AssetType)) {
									if(assetAllocationFor.equalsIgnoreCase(AssetAllocationFor)) {
										if(assetAllocationTo.equalsIgnoreCase(AssetAllocationTo)) {
											rv.getRow(a).createCell(15).setCellValue("Passed");
											break;
										}else {rv.getRow(a).createCell(15).setCellValue("MisMatch in assetAllocationTo");
										System.out.println("Expected: "+AssetAllocationTo);System.out.println("Actual: "+assetAllocationTo);
										break;}
									}else {rv.getRow(a).createCell(15).setCellValue("MisMatch in assetAllocationFor");
									System.out.println("Expected: "+AssetAllocationFor);System.out.println("Actual: "+assetAllocationFor);
									break;}
								}else {rv.getRow(a).createCell(15).setCellValue("MisMatch in assetType");
								System.out.println("Expected: "+AssetType);System.out.println("Actual: "+assetType);
								break;}
							}else {rv.getRow(a).createCell(15).setCellValue("MisMatch in assetCategory");
							System.out.println("Expected: "+AssetCategory);System.out.println("Actual: "+assetCategory);
							break;}
						}
					}
				}
			}

			FileOutputStream fos= new FileOutputStream(AppDet);
			AppDetWB.write(fos);
			ds.AdminLogOut();
		} catch (Exception e2) {
			FileOutputStream fos= new FileOutputStream(AppDet);
			AppDetWB.write(fos);
			ds.AdminLogOut();
		}


	}

	@Test(dependsOnMethods = "Asset_Reports_Storing_Validating")
	public static void Employee_Allocated_Assets_Checking_Validation() throws Exception {

		DriverSetup ds=new DriverSetup();

		File AppDet= new File(ApplicationDetails);
		FileInputStream AppDetfis = new FileInputStream(AppDet);
		Workbook AppDetWB= WorkbookFactory.create(AppDetfis);
		//Sheet apd= AppDetWB.getSheet("Application details");
		Sheet rv= AppDetWB.getSheet("Report Validation");


		File conf= new File(ConfigFile);
		FileInputStream confis = new FileInputStream(conf);
		Workbook conWB= WorkbookFactory.create(confis);
		Sheet ud= conWB.getSheet("User Details");

		String ID=  ud.getRow(3).getCell(1).getStringCellValue();
		String password=  ud.getRow(4).getCell(1).getStringCellValue();

		String Domain=ds.splitFromChar(ID, '@');


		for(int i=0;i<EmpList.size();i++) {

			String userID=EmpList.get(i)+Domain;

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

			ds.xClick("//a[@class='sidebar-toggle']");
			Thread.sleep(500);
			ds.ltClick("Employee");
			Thread.sleep(500);
			ds.ltClick("My Profile");
			Thread.sleep(1000);

			ds.idClick("ctl00_ContentPlaceHolder2_btnAsset");

			ArrayList<Integer> rownum= new ArrayList<>();

			int Count =0;
			for(int k=1;k<=TotalNoApprovedAssets;k++) {

				String UserID=EmpList.get(i);
				String id=rv.getRow(k+1).getCell(0).getStringCellValue();
				String status=rv.getRow(k+1).getCell(15).getStringCellValue();
				if(UserID.equalsIgnoreCase(id)) {
					if(status.equalsIgnoreCase("Passed")){
						rownum.add(k+1);
						Count++;
					}
				}
			}


			if(Count>0) {
				boolean pic=false;
				for (Integer k1 : rownum) {
					int tsize=driver.findElement(By.xpath("//table[@id='Table6']/tbody[1]")).findElements(By.tagName("tr")).size();
					if(tsize>0) {

						System.out.println("No of user side Assets: "+tsize);
						System.out.println("No of Assets Approved: "+rownum.size());

						for(int j=1;j<=tsize;j++) {
							String assetCode=ds.XpGetText("//table[@id='Table6']/tbody[1]/tr["+j+"]/td[1]");
							String assetName=ds.XpGetText("//table[@id='Table6']/tbody[1]/tr["+j+"]/td[2]");
							String assetSerialNo=ds.XpGetText("//table[@id='Table6']/tbody[1]/tr["+j+"]/td[4]");
							String assetBrand=ds.XpGetText("//table[@id='Table6']/tbody[1]/tr["+j+"]/td[5]");
							String assetAllocationDate=ds.XpGetText("//table[@id='Table6']/tbody[1]/tr["+j+"]/td[6]");
							String assetReturnDate=ds.XpGetText("//table[@id='Table6']/tbody[1]/tr["+j+"]/td[7]");

							String AssetCode=rv.getRow(k1).getCell(1).getStringCellValue();
							String AssetName=rv.getRow(k1).getCell(2).getStringCellValue();
							String AssetSerialNo=rv.getRow(k1).getCell(6).getStringCellValue();
							String AssetBrand=rv.getRow(k1).getCell(4).getStringCellValue();
							String AssetAllocationDate=rv.getRow(k1).getCell(10).getStringCellValue();
							String Assettype=rv.getRow(k1).getCell(12).getStringCellValue();
							String AssetReturnDate="";
							if(!Assettype.equalsIgnoreCase("Allocation")) {
								AssetReturnDate=rv.getRow(k1).getCell(11).getStringCellValue();
							}

							if(assetCode.equalsIgnoreCase(AssetCode)) {
								DriverSetup.makeGreen("xpath", "//table[@id='Table6']/tbody[1]/tr["+j+"]/td[1]");
								if(assetName.equalsIgnoreCase(AssetName)) {
									DriverSetup.makeGreen("xpath", "//table[@id='Table6']/tbody[1]/tr["+j+"]/td[2]");
									if(assetSerialNo.equalsIgnoreCase(AssetSerialNo)) {
										DriverSetup.makeGreen("xpath", "//table[@id='Table6']/tbody[1]/tr["+j+"]/td[4]");
										if(assetBrand.equalsIgnoreCase(AssetBrand)) {
											DriverSetup.makeGreen("xpath", "//table[@id='Table6']/tbody[1]/tr["+j+"]/td[5]");
											if(assetAllocationDate.equalsIgnoreCase(AssetAllocationDate)) {
												DriverSetup.makeGreen("xpath", "//table[@id='Table6']/tbody[1]/tr["+j+"]/td[6]");
												if(assetReturnDate.equalsIgnoreCase(AssetReturnDate)) {
													DriverSetup.makeGreen("xpath", "//table[@id='Table6']/tbody[1]/tr["+j+"]/td[7]");
													System.out.println("Asset Reflected in User "+userID);
													rv.getRow(k1).createCell(16).setCellValue("User Side Reflected");
													pic=true;
													break;
												}else {
													System.out.println("Return date Not Matched.   Expected:"+AssetReturnDate+"  Actual: "+assetReturnDate);
													DriverSetup.makeRed("xpath", "//table[@id='Table6']/tbody[1]/tr["+j+"]/td[7]");
													rv.getRow(k1).createCell(16).setCellValue("User Side Not Reflected due to AssetReturnDate issue");
													pic=true;break;
												}
											}else {
												System.out.println("Allocation date Not Matched.   Expected:"+AssetAllocationDate+"  Actual: "+assetAllocationDate);
												DriverSetup.makeRed("xpath", "//table[@id='Table6']/tbody[1]/tr["+j+"]/td[6]");
												rv.getRow(k1).createCell(16).setCellValue("User Side Not Reflected due to AssetAllocationDate issue");
												pic=true;break;
											}
										}else {
											System.out.println("AssetBrand Not Matched.   Expected:"+AssetBrand+"  Actual: "+assetBrand);
											DriverSetup.makeRed("xpath", "//table[@id='Table6']/tbody[1]/tr["+j+"]/td[5]");
											rv.getRow(k1).createCell(16).setCellValue("User Side Not Reflected due to AssetBrand issue");
											pic=true;break;
										}
									}else {
										System.out.println("AssetSerialNo Not Matched.   Expected:"+AssetSerialNo+"  Actual: "+assetSerialNo);
										DriverSetup.makeRed("xpath", "//table[@id='Table6']/tbody[1]/tr["+j+"]/td[4]");
										rv.getRow(k1).createCell(16).setCellValue("User Side Not Reflected due to AssetSerialNo issue");
										pic=true;break;
									}
								}else {
									System.out.println("AssetName Not Matched.   Expected:"+AssetName+"  Actual: "+assetName);
									DriverSetup.makeRed("xpath", "//table[@id='Table6']/tbody[1]/tr["+j+"]/td[2]");
									rv.getRow(k1).createCell(16).setCellValue("User Side Not Reflected due to AssetName issue");
									pic=true;break;
								}
							}
						}
					}
				}
				if(pic) {
					ds.TakeScreenshot("Asset Details MisMatch in User Side");
					pic=false;
				}
			}

			ds.LogOut();
		}
		FileOutputStream fos= new FileOutputStream(AppDet);
		AppDetWB.write(fos);
	}

@Test(dependsOnMethods = "Employee_Allocated_Assets_Checking_Validation")
	public static void Delete_Assets_From_Admin() throws Exception {
		Asset_Import_Module.Admin_Login();


		DriverSetup ds= new DriverSetup();
		DriverSetup.ImpWait(15);

		File conf= new File(ConfigFile);
		FileInputStream confis = new FileInputStream(conf);
		Workbook conWB= WorkbookFactory.create(confis);
		Sheet aid= conWB.getSheet("Asset Import Details");

		ds.xClick("//span[normalize-space()='Loan/Claim']");
		ds.xClick("//span[normalize-space()='Asset']");
		ds.xClick("//span[normalize-space()='Admin Asset Approval']");


		for(int a=1;a<=TotalNoAssets;a++) {

			String AssetCategory=aid.getRow(a).getCell(1).getStringCellValue();
			String AssetCode = aid.getRow(a).getCell(0).getStringCellValue();

			for(int b=1;b<=TotalNoApprovedAssets;b++) {

				int tr=b+1;
				String tAssetCategory=ds.XpGetText("//table[@id='tblAssetApproval']/tbody[1]/tr["+tr+"]/td[3]");

				if(tAssetCategory.equalsIgnoreCase(AssetCategory)) {

					Thread.sleep(3000);
					try {ds.idClick("ctl00_ContentPlaceHolder2_rptapplication_ctl0"+b+"_btnShow");}
					catch (Exception e) {ds.idClick("ctl00_ContentPlaceHolder2_rptapplication_ctl"+b+"_btnShow");}
					Thread.sleep(500);
					String tAssetCode = ds.XpGetText("//table[@id='tblrp1']/tbody[1]/tr[2]/td[2]");

					if(tAssetCode.equalsIgnoreCase(AssetCode)) {
						ds.xClick("//img[@title='Close']");
						try {ds.idClick("ctl00_ContentPlaceHolder2_rptapplication_ctl0"+b+"_chkgvselect");}
						catch (Exception e) {ds.idClick("ctl00_ContentPlaceHolder2_rptapplication_ctl"+b+"_chkgvselect");}

						ds.idClick("ctl00_ContentPlaceHolder2_btn_delete");
						ds.acceptAlert();
						ds.xClick("//button[normalize-space()='OK']");
						break;
					}else {ds.xClick("//img[@title='Close']");
					}

				}
			}
		}
		ds.AdminLogOut();
		driver.quit();
	}
}
