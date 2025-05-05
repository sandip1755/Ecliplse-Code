package CommonClasses;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class Side_Allowance_ExcelFIleHandler {

	private static String AdminFile=System.getProperty("user.dir")+("\\Side_Allowance_Files\\Excel_Config_File\\Side allowance Master.xlsx");



	private static Workbook adminWorkBook;

	@BeforeMethod
	public void Side_Allowance_AdminFileOpen() throws Exception {
		FileInputStream fis = new FileInputStream(AdminFile);
		adminWorkBook = new XSSFWorkbook(fis);

	}

	public Sheet Side_Allowance_AdminGetSheet(String SheetName) {
		try {
			if((adminWorkBook==null)) {
				Side_Allowance_AdminFileOpen();
			}
		} catch (Exception e) {		}
		Sheet AdminSheet =adminWorkBook.getSheet(SheetName);
		return AdminSheet;

	}

	public void Side_Allowance_AdminFileWrite() throws Exception {
		try {
			if((adminWorkBook==null)) {
				Side_Allowance_AdminFileOpen();
			}
		} catch (Exception e) {		}
		FileOutputStream fos= new FileOutputStream(AdminFile);
		adminWorkBook.write(fos);
	}

	@AfterMethod
	public void Side_Allowance_AdminFileClose() throws Exception {
		if(!(adminWorkBook==null)) {
			adminWorkBook.close();
		}
	}


	

}
