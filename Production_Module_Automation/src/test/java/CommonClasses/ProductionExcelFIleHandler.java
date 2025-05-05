<<<<<<< HEAD
package CommonClasses;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class ProductionExcelFIleHandler {

	private static String AdminFile=System.getProperty("user.dir")+("\\Production_Module_Files\\Excel_Files\\Production Config File\\Production_Admin_File.xlsx");
	private static String SanctionApplicationFile=System.getProperty("user.dir")+("\\Production_Module_Files\\Excel_Files\\Sanction Application and Approval\\Sanction_Application_Approval.xlsx");
	




	private static Workbook adminWorkBook;

	@BeforeMethod
	public void ProductionAdminFileOpen() throws Exception {
		FileInputStream fis = new FileInputStream(AdminFile);
		adminWorkBook = new XSSFWorkbook(fis);

	}

	public Sheet ProductionAdminGetSheet(String SheetName) {
		try {
			if((adminWorkBook==null)) {
				ProductionAdminFileOpen();
			}
		} catch (Exception e) {		}
		Sheet AdminSheet =adminWorkBook.getSheet(SheetName);
		return AdminSheet;

	}

	public void ProductionAdminFileWrite() throws Exception {
		try {
			if((adminWorkBook==null)) {
				ProductionAdminFileOpen();
			}
		} catch (Exception e) {		}
		FileOutputStream fos= new FileOutputStream(AdminFile);
		adminWorkBook.write(fos);
	}

	@AfterMethod
	public void ProductionAdminFileClose() throws Exception {
		if(!(adminWorkBook==null)) {
			adminWorkBook.close();
		}
	}


	//////////////////// Travel Application File Excel Configuration


	private static Workbook SanctionApplicationWorkBook;


	
	public void SanctionApplicationFileOpen() throws Exception {
		FileInputStream fis = new FileInputStream(SanctionApplicationFile);
		SanctionApplicationWorkBook = new XSSFWorkbook(fis);

	}

	public Sheet SanctionApplicationGetSheet(String SheetName) {
		try {
			if((SanctionApplicationWorkBook==null)) {
				SanctionApplicationFileOpen();
			}
		} catch (Exception e) {		}
		Sheet ApplicationSheet =SanctionApplicationWorkBook.getSheet(SheetName);
		return ApplicationSheet;

	}

	public void SanctionApplicationFileWrite() throws Exception {
		try {
			if((SanctionApplicationWorkBook==null)) {
				SanctionApplicationFileOpen();
			}
		} catch (Exception e) {		}
		FileOutputStream fos= new FileOutputStream(SanctionApplicationFile);
		SanctionApplicationWorkBook.write(fos);
	}

	@AfterMethod
	public void SanctionApplicationFileClose() throws Exception {
		if(!(SanctionApplicationWorkBook==null)) {
			SanctionApplicationWorkBook.close();
		}
	}





}
=======
package CommonClasses;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class ProductionExcelFIleHandler {

	private static String AdminFile=System.getProperty("user.dir")+("\\Production_Module_Files\\Excel_Files\\Production Config File\\Production_Admin_File.xlsx");
	private static String SanctionApplicationFile=System.getProperty("user.dir")+("\\Production_Module_Files\\Excel_Files\\Sanction Application and Approval\\Sanction_Application_Approval.xlsx");
	




	private static Workbook adminWorkBook;

	@BeforeMethod
	public void ProductionAdminFileOpen() throws Exception {
		FileInputStream fis = new FileInputStream(AdminFile);
		adminWorkBook = new XSSFWorkbook(fis);

	}

	public Sheet ProductionAdminGetSheet(String SheetName) {
		try {
			if((adminWorkBook==null)) {
				ProductionAdminFileOpen();
			}
		} catch (Exception e) {		}
		Sheet AdminSheet =adminWorkBook.getSheet(SheetName);
		return AdminSheet;

	}

	public void ProductionAdminFileWrite() throws Exception {
		try {
			if((adminWorkBook==null)) {
				ProductionAdminFileOpen();
			}
		} catch (Exception e) {		}
		FileOutputStream fos= new FileOutputStream(AdminFile);
		adminWorkBook.write(fos);
	}

	@AfterMethod
	public void ProductionAdminFileClose() throws Exception {
		if(!(adminWorkBook==null)) {
			adminWorkBook.close();
		}
	}


	//////////////////// Travel Application File Excel Configuration


	private static Workbook SanctionApplicationWorkBook;


	
	public void SanctionApplicationFileOpen() throws Exception {
		FileInputStream fis = new FileInputStream(SanctionApplicationFile);
		SanctionApplicationWorkBook = new XSSFWorkbook(fis);

	}

	public Sheet SanctionApplicationGetSheet(String SheetName) {
		try {
			if((SanctionApplicationWorkBook==null)) {
				SanctionApplicationFileOpen();
			}
		} catch (Exception e) {		}
		Sheet ApplicationSheet =SanctionApplicationWorkBook.getSheet(SheetName);
		return ApplicationSheet;

	}

	public void SanctionApplicationFileWrite() throws Exception {
		try {
			if((SanctionApplicationWorkBook==null)) {
				SanctionApplicationFileOpen();
			}
		} catch (Exception e) {		}
		FileOutputStream fos= new FileOutputStream(SanctionApplicationFile);
		SanctionApplicationWorkBook.write(fos);
	}

	@AfterMethod
	public void SanctionApplicationFileClose() throws Exception {
		if(!(SanctionApplicationWorkBook==null)) {
			SanctionApplicationWorkBook.close();
		}
	}





}
>>>>>>> e4eb1eb381f1529a4ae80be7f394e2c4f5a73425
