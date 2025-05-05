package Data_JustDail;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

import BaseSetup.DriverSetup;

public class JustDail {

	static String FileLocation ="C:\\Users\\Heli\\Desktop\\Just Dail Data.xlsx";


	@Test
	public static void DataExpract() throws Exception {

		File conf= new File(FileLocation);
		FileInputStream confis = new FileInputStream(conf);
		Workbook conWB= WorkbookFactory.create(confis);
		Sheet sheet= conWB.getSheet("JustDail Data");


		DriverSetup ds= new DriverSetup();
		String URL="https://www.justdial.com/Ahmedabad/Pharma-Manufacturers/nct-10361199";
		ds.getURL(URL);


		for(int i =15;i<=60;i=i+15) {
			ds.ImpWait(5);
			try {
				ds.XpScroll("//main[@id='mainContent']/div["+i+"]");
			}catch (Exception e) {
				ds.PageRefresh();
			}
		}

		int page=1;

		for(int i =1;i<=12;i++) {

			ds.ImpWait(5);
			ds.XpScroll("//div[@id='tab-5']//li["+i+"]");
			String CompanyName=ds.XpGetAttriVal("//div[@id='tab-5']//li["+i+"]//h2/span/a","title");

			String[] a=CompanyName.split(" in ");

			CompanyName=a[0];
			try {

				String CompanyAddress=a[1];
				String CompanyPhoneNumber="Not Avaiable";

				try {
					String mobileNumberVisible=ds.XpGetText("//div[@id='tab-5']//li["+i+"]//p//span[@class='shownum']");
					//System.out.println("mobileNumberVisible: "+mobileNumberVisible);
					if(mobileNumberVisible.contains("Show")) {
						ds.xClick("//div[@id='tab-5']//li["+i+"]//p//span[@class='shownum']");
						Thread.sleep(500);
						CompanyPhoneNumber=ds.XpGetText("//div[@id='tab-5']//li["+i+"]//p[@class='contact-info ']/span");
					}
				}
				catch (Exception e) {					}

				String url=ds.getCurrentURL();
				int row=sheet.getPhysicalNumberOfRows();

				sheet.createRow(row);

				sheet.getRow(row).createCell(0).setCellValue(CompanyName);
				sheet.getRow(row).createCell(1).setCellValue(CompanyAddress);
				sheet.getRow(row).createCell(2).setCellValue(CompanyPhoneNumber);
				sheet.getRow(row).createCell(3).setCellValue(url);


				System.out.println("CompanyName = "+CompanyName);
				System.out.println("CompanyAddress = "+CompanyAddress);
				System.out.println("CompanyPhoneNumber = "+CompanyPhoneNumber);


			} catch (Exception e) {	}

			if(i>=10) {
				page=page+1;
				i=0;

				Thread.sleep(1000);

//				for(int ab=1;ab<=5;ab--) {
//					String newURL=ds.getCurrentURL();
//					if(!URL.equalsIgnoreCase(newURL)) {
//						ds.getURL(URL);
//					}
//					else {
//						ds.xClick("//a[normalize-space()='"+(page)+"']");
//						break;
//					}
//				}

				try {

					FileOutputStream fos= new FileOutputStream(conf);
					conWB.write(fos);
					ds.getURL(URL+"/page-"+page+"");
					//ds.xClick("//a[normalize-space()='"+(page)+"']");


				} catch (Exception e) {

					conWB.close();
					ds.getURL(URL+"/page-"+page+"");
					//ds.xClick("//a[normalize-space()='"+(page)+"']");
				}
				Thread.sleep(3);
			}
		}
	}



}
