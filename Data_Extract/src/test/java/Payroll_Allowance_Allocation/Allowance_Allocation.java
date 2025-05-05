package Payroll_Allowance_Allocation;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

import BaseSetup.DriverSetup;

public class Allowance_Allocation {

	static String FileLocation ="C:\\Users\\Heli\\Desktop\\Allowance_Master Branch List.xls";


	@Test
	public static void DataExpract() throws Exception {

		DriverSetup ds = new DriverSetup();
		ds.ImpWait(15);

		File conf= new File(FileLocation);
		FileInputStream confis = new FileInputStream(conf);
		Workbook conWB= WorkbookFactory.create(confis);
		Sheet sheet= conWB.getSheet("Allowance_Master (4)");



		String URL="http://139.5.188.244:8585/Login_Comm1.aspx?cid=1";
		//String URL="http://192.168.1.200:312/";
		ds.getURL(URL);

		ds.idSendkeys("txtusename", "admin@rtm.com");
		ds.idSendkeys("txtpassword", "ultimatixh4m5#");
		ds.idClick("btnlogin");

		ds.xClick("//span[normalize-space()='Employee']");
		ds.xClick("//a[@href='javascript:;']//span[contains(text(),'Employee Increment')]");
		ds.xClick("//span[normalize-space()='Gradewise Allowance']");

		//int TotalAllowances=sheet.getPhysicalNumberOfRows();

		for(int i=1;i<=60;i++) {

			String Allowance_Status = null;

			try {
				Allowance_Status = sheet.getRow(i).getCell(3).getStringCellValue();
			} catch (Exception e) {			}

			if(Allowance_Status==null) {

				String allowanceName=sheet.getRow(i).getCell(0).getStringCellValue();

				ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlallowances", allowanceName);
				//ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlallowances", "Bond Return");
				ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddlEmptype", "Active");

				System.out.println("Allocating "+allowanceName+ " at Excel row no "+i);

				if(ds.idSeleced("ctl00_ContentPlaceHolder2_chkexists")) {
					ds.idClick("ctl00_ContentPlaceHolder2_chkexists");
				}

				ds.idClick("ctl00_ContentPlaceHolder2_btn_go");

				ds.IDWaitVisible(1500, "ctl00_ContentPlaceHolder2_rpGrdallo_ctl00_Checkbox7");

				ds.idClick("ctl00_ContentPlaceHolder2_rpGrdallo_ctl00_Checkbox7");

				Thread.sleep(5000);

				ds.idClick("ctl00_ContentPlaceHolder2_btn_add");

				ds.XpWaitVisible(3000, "//button[normalize-space()='OK']");
				ds.xClick("//button[normalize-space()='OK']");

				System.out.println("Allocation is done for "+allowanceName+ " at Excel row no "+i);

				sheet.getRow(i).createCell(3).setCellValue("DONE Through Automation");



			}


			FileOutputStream fos= new FileOutputStream(conf);
			conWB.write(fos);


		}
	}

}
