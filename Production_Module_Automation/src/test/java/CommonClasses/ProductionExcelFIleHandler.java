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

	public Sheet ProductionAdminGetSheet(String SheetName)  {
		
			if((adminWorkBook==null)) {
				try {
					ProductionAdminFileOpen();
				} catch (Exception e) {
				}
				Sheet AdminSheet =adminWorkBook.getSheet(SheetName);
				return AdminSheet;
			}else {
				Sheet AdminSheet =adminWorkBook.getSheet(SheetName);
				return AdminSheet;
			}
			
		

	}

	public void ProductionAdminFileWrite() throws Exception {
		try {
			if(!(adminWorkBook==null)) {
				FileOutputStream fos= new FileOutputStream(AdminFile);
				adminWorkBook.write(fos);
			}
		} catch (Exception e) {		}
		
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
		
			if((SanctionApplicationWorkBook==null)) {
				try {
					SanctionApplicationFileOpen();
				} catch (Exception e) {
				}
				Sheet ApplicationSheet =SanctionApplicationWorkBook.getSheet(SheetName);
				return ApplicationSheet;
			}else {	
		Sheet ApplicationSheet =SanctionApplicationWorkBook.getSheet(SheetName);
		return ApplicationSheet;
			}

	}

	public void SanctionApplicationFileWrite() throws Exception {
		try {
			if(!(SanctionApplicationWorkBook==null)) {
				FileOutputStream fos= new FileOutputStream(SanctionApplicationFile);
				SanctionApplicationWorkBook.write(fos);
			}
		} catch (Exception e) {		}
		
	}

	@AfterMethod
	public void SanctionApplicationFileClose() throws Exception {
		if(!(SanctionApplicationWorkBook==null)) {
			SanctionApplicationWorkBook.close();
		}
	}





}
