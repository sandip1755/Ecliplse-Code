package CommonClasses;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class ExcelFIleHandler {

	// Admin Side Travel Configuration

	private static String AdminFile=System.getProperty("user.dir")+("\\Travel_Data_Files\\excel fies\\Travel_Admin_Settings.xlsx");

	private static Workbook adminWorkBook;


	@BeforeMethod
	public void AdminFileOpen() throws Exception {
		FileInputStream fis = new FileInputStream(AdminFile);
		adminWorkBook = new XSSFWorkbook(fis);

	}

	public Sheet AdminGetSheet(String SheetName) {
		Sheet AdminSheet =adminWorkBook.getSheet(SheetName);
		return AdminSheet;

	}

	public void AdminFileWrite() throws Exception {

		FileOutputStream fos= new FileOutputStream(AdminFile);
		adminWorkBook.write(fos);
	}

	@AfterMethod
	public void AdminFileClose() throws Exception {
		if(!(adminWorkBook==null)) {
			adminWorkBook.close();
		}
	}




	// Travel Application Excel Configuration


	private static String TravelApplicationFile=System.getProperty("user.dir")+("\\Travel_Data_Files\\excel fies\\Travel_Application.xlsx");
	private static Workbook TravelApplicationWorkBook;


	@BeforeMethod
	public void TravelApplicationFileOpen() throws Exception {
		FileInputStream fis = new FileInputStream(TravelApplicationFile);
		TravelApplicationWorkBook = new XSSFWorkbook(fis);

	}

	public Sheet TravelApplicationGetSheet(String SheetName) {
		Sheet TravelApplicationSheet =TravelApplicationWorkBook.getSheet(SheetName);
		return TravelApplicationSheet;

	}

	public void TravelApplicationFileWrite() throws Exception {

		FileOutputStream fos= new FileOutputStream(TravelApplicationFile);
		TravelApplicationWorkBook.write(fos);
	}

	@AfterMethod
	public void TravelApplicationFileClose() throws Exception {
		if(!(TravelApplicationWorkBook==null)) {
			TravelApplicationWorkBook.close();
		}
	}




	// Travel Settlement Application Excel Configuration




	private static String TravelSettlementApplicationFile=System.getProperty("user.dir")+("\\Travel_Data_Files\\excel fies\\Travel_Settlement_Application.xlsx");
	private static Workbook TravelSettlementApplicationWorkBook;


	@BeforeMethod
	public void TravelSettlementApplicationFileOpen() throws Exception {
		FileInputStream fis = new FileInputStream(TravelSettlementApplicationFile);
		TravelSettlementApplicationWorkBook = new XSSFWorkbook(fis);

	}

	public Sheet TravelSettlementApplicationGetSheet(String SheetName) {
		Sheet TravelSettlementApplicationSheet =TravelSettlementApplicationWorkBook.getSheet(SheetName);
		return TravelSettlementApplicationSheet;

	}

	public void TravelSettlementApplicationFileWrite() throws Exception {

		FileOutputStream fos= new FileOutputStream(TravelSettlementApplicationFile);
		TravelSettlementApplicationWorkBook.write(fos);
	}

	@AfterMethod
	public void TravelSettlementApplicationFileClose() throws Exception {
		if(!(TravelSettlementApplicationWorkBook==null)) {
			TravelSettlementApplicationWorkBook.close();
		}
	}












	public static void main(String[] args) throws Exception {

		ExcelFIleHandler ef = new ExcelFIleHandler();
		ef.AdminFileOpen();

		Sheet a=ef.AdminGetSheet("test");

		Sheet aa=ef.AdminGetSheet("test1");


		aa.createRow(0);
		aa.getRow(0).createCell(0).setCellValue(true);
		a.createRow(0);
		a.getRow(0).createCell(0).setCellValue(false);

		ef.AdminFileWrite();
		ef.AdminFileClose();

		System.out.println("done");



	}



}
