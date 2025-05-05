package CommonClasses;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class ClaimExcelFIleHandler {

private static String AdminFile=System.getProperty("user.dir")+("\\Claim_Files\\Excel_Files\\Claim_Admin_FIle.xlsx");
private static String ApplicationFile=System.getProperty("user.dir")+("\\Claim_Files\\Excel_Files\\Claim_Application_Approval_Data.xlsx");

	private static Workbook adminWorkBook;

	@BeforeMethod
	public void ClaimAdminFileOpen() throws Exception {
		FileInputStream fis = new FileInputStream(AdminFile);
		adminWorkBook = new XSSFWorkbook(fis);

	}

	public Sheet ClaimAdminGetSheet(String SheetName) {
		Sheet AdminSheet =adminWorkBook.getSheet(SheetName);
		return AdminSheet;

	}


	public void ClaimAdminFileWrite() throws Exception {

		FileOutputStream fos= new FileOutputStream(AdminFile);
		adminWorkBook.write(fos);
	}

	@AfterMethod
	public void ClaimAdminFileClose() throws Exception {
		if(!(adminWorkBook==null)) {
			adminWorkBook.close();
		}
	}


	//////////////////// Claim Application File Excel Configuration


private static Workbook ApplicationWorkBook;


	@BeforeMethod
	public void ClaimApplicationFileOpen() throws Exception {
		FileInputStream fis = new FileInputStream(ApplicationFile);
		ApplicationWorkBook = new XSSFWorkbook(fis);

	}

	public Sheet ClaimApplicationGetSheet(String SheetName) {
		Sheet ApplicationSheet =ApplicationWorkBook.getSheet(SheetName);
		return ApplicationSheet;

	}


	public void ClaimApplicationFileWrite() throws Exception {

		FileOutputStream fos= new FileOutputStream(ApplicationFile);
		ApplicationWorkBook.write(fos);
	}

	@AfterMethod
	public void ClaimApplicationFileClose() throws Exception {
		if(!(ApplicationWorkBook==null)) {
			ApplicationWorkBook.close();
		}
	}








}
