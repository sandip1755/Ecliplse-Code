package CommonClasses;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import BaseSetup.DriverSetup;

public class Test_Results_Writing {
	private static String ApplicationFile=System.getProperty("user.dir")+("\\Travel_Files\\Excel_Files\\Travel_Application_Approval_Data.xlsx");


	public static void ESS_Travel_Creation_Test_Cases(int row,String TestCaseName, boolean TestResult) throws Exception {
		DriverSetup ds = new DriverSetup();

		File conf= new File(ApplicationFile);
		FileInputStream confis = new FileInputStream(conf);
		Workbook conWB= WorkbookFactory.create(confis);
		Sheet Test_Cases= conWB.getSheet("Test_Cases");

		Test_Cases.getRow(row).createCell(0).setCellValue(TestCaseName);
		Test_Cases.getRow(row).createCell(1).setCellValue(TestResult);
		Test_Cases.getRow(row).createCell(2).setCellValue(ds.getCurrentURL());


		FileOutputStream fos= new FileOutputStream(conf);
		conWB.write(fos);
		conWB.close();
		}


	public static void Admin_Travel_Creation_Test_Cases(int row,String TestCaseName, boolean TestResult) throws Exception {
		DriverSetup ds = new DriverSetup();

		File conf= new File(ApplicationFile);
		FileInputStream confis = new FileInputStream(conf);
		Workbook conWB= WorkbookFactory.create(confis);
		Sheet Test_Cases= conWB.getSheet("Test_Cases");

		Test_Cases.getRow(row).createCell(4).setCellValue(TestCaseName);
		Test_Cases.getRow(row).createCell(5).setCellValue(TestResult);
		Test_Cases.getRow(row).createCell(6).setCellValue(ds.getCurrentURL());


		FileOutputStream fos= new FileOutputStream(conf);
		conWB.write(fos);
		conWB.close();
		}

}
