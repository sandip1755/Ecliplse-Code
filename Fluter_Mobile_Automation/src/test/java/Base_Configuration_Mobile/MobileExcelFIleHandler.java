package Base_Configuration_Mobile;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class MobileExcelFIleHandler {

	private static String MobileAdminFile=System.getProperty("user.dir")+("\\Testing Required Data\\Excel Data\\Mobile_Admin_File.xlsx");
	private static String MobileUserApplicationFile=System.getProperty("user.dir")+("\\Testing Required Data\\Excel Data\\Mobile_Application_User_File.xlsx");

	private static Workbook MobileAdminWorkBook;

	@BeforeMethod
	public void MobileAdminFileOpen() throws Exception {
		FileInputStream fis = new FileInputStream(MobileAdminFile);
		MobileAdminWorkBook = new XSSFWorkbook(fis);
	}

	public Sheet MobileAdminGetSheet(String SheetName) {
		Sheet AdminSheet =MobileAdminWorkBook.getSheet(SheetName);
		return AdminSheet;
	}

	public void MobileAdminFileWrite() throws Exception {
		FileOutputStream fos= new FileOutputStream(MobileAdminFile);
		MobileAdminWorkBook.write(fos);
	}

	@AfterMethod
	public void MobileAdminFileClose() throws Exception {
		if(!(MobileAdminWorkBook==null)) {
			MobileAdminWorkBook.close();
		}
	}


	//////////////////// Mobile Application File Excel Configuration


	private static Workbook MobileApplicationUserWorkBook;


	@BeforeMethod
	public void MobileApplicationFileOpen() throws Exception {
		FileInputStream fis = new FileInputStream(MobileUserApplicationFile);
		MobileApplicationUserWorkBook = new XSSFWorkbook(fis);
	}

	public Sheet MobileApplicationGetSheet(String SheetName) {
		Sheet ApplicationSheet =MobileApplicationUserWorkBook.getSheet(SheetName);
		return ApplicationSheet;
	}

	public void MobileApplicationFileWrite() throws Exception {
		FileOutputStream fos= new FileOutputStream(MobileUserApplicationFile);
		MobileApplicationUserWorkBook.write(fos);
	}

	@AfterMethod
	public void MobileApplicationFileClose() throws Exception {
		if(!(MobileApplicationUserWorkBook==null)) {
			MobileApplicationUserWorkBook.close();
		}
	}



}
