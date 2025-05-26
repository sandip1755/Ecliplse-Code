package CommonClasses;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class Colony_ModuleExcelFIleHandler {

	private static String AdminFile=System.getProperty("user.dir")+("\\Colony_Module_Files\\Excel_Files\\Colony Module Files\\Colony_Module_Admin_File.xlsx");
	
			
	private static Workbook adminWorkBook;

	@BeforeMethod
	public void ColonyModuleAdminFileOpen() throws Exception {
		FileInputStream fis = new FileInputStream(AdminFile);
		adminWorkBook = new XSSFWorkbook(fis);

	}

	public Sheet ColonyModuleAdminGetSheet(String SheetName)  {
			if((adminWorkBook==null)) {
				try {
					ColonyModuleAdminFileOpen();
				} catch (Exception e) {
				}
				Sheet AdminSheet =adminWorkBook.getSheet(SheetName);
				return AdminSheet;
			}else {
				Sheet AdminSheet =adminWorkBook.getSheet(SheetName);
				return AdminSheet;
			}
	}

	public void ColonyModuleAdminFileWrite() throws Exception {
		try {
			if(!(adminWorkBook==null)) {
				FileOutputStream fos= new FileOutputStream(AdminFile);
				adminWorkBook.write(fos);
			}
		} catch (Exception e) {		}
		
	}

	@AfterMethod
	public void ColonyModuleAdminFileClose() throws Exception {
		if(!(adminWorkBook==null)) {
			adminWorkBook.close();
		}
	}


	



}
