package CommonClasses;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class TravelExcelFIleHandler {

	private static String AdminFile=System.getProperty("user.dir")+("\\Travel_Files\\Excel_Files\\Travel_Admin_FIle.xlsx");
	private static String ApplicationFile=System.getProperty("user.dir")+("\\Travel_Files\\Excel_Files\\Travel_Application_Approval_Data.xlsx");
	private static String SettlementFile=System.getProperty("user.dir")+("\\Travel_Files\\Excel_Files\\Travel Settlement\\Travel_Settlemet_Application.xlsx");
	private static String TravelAdvanceFile=System.getProperty("user.dir")+("\\Travel_Files\\Excel_Files\\Travel_Advance\\Travel_Advance.xlsx");
	private static String TravelHelpDeskFile=System.getProperty("user.dir")+("\\Travel_Files\\Excel_Files\\Travel_Help_Desk\\Travel_Help_Desk.xlsx");




	private static Workbook adminWorkBook;

	@BeforeMethod
	public void TravelAdminFileOpen() throws Exception {
		FileInputStream fis = new FileInputStream(AdminFile);
		adminWorkBook = new XSSFWorkbook(fis);

	}

	public Sheet TravelAdminGetSheet(String SheetName) {
		try {
			if((adminWorkBook==null)) {
				TravelAdminFileOpen();
			}
		} catch (Exception e) {		}
		Sheet AdminSheet =adminWorkBook.getSheet(SheetName);
		return AdminSheet;

	}

	public void TravelAdminFileWrite() throws Exception {
		try {
			if((adminWorkBook==null)) {
				TravelAdminFileOpen();
			}
		} catch (Exception e) {		}
		FileOutputStream fos= new FileOutputStream(AdminFile);
		adminWorkBook.write(fos);
	}

	@AfterMethod
	public void TravelAdminFileClose() throws Exception {
		if(!(adminWorkBook==null)) {
			adminWorkBook.close();
		}
	}


	//////////////////// Travel Application File Excel Configuration


	private static Workbook ApplicationWorkBook;


	
	public void TravelApplicationFileOpen() throws Exception {
		FileInputStream fis = new FileInputStream(ApplicationFile);
		ApplicationWorkBook = new XSSFWorkbook(fis);

	}

	public Sheet TravelApplicationGetSheet(String SheetName) {
		try {
			if((ApplicationWorkBook==null)) {
				TravelApplicationFileOpen();
			}
		} catch (Exception e) {		}
		Sheet ApplicationSheet =ApplicationWorkBook.getSheet(SheetName);
		return ApplicationSheet;

	}

	public void TravelApplicationFileWrite() throws Exception {
		try {
			if((ApplicationWorkBook==null)) {
				TravelApplicationFileOpen();
			}
		} catch (Exception e) {		}
		FileOutputStream fos= new FileOutputStream(ApplicationFile);
		ApplicationWorkBook.write(fos);
	}

	@AfterMethod
	public void TravelApplicationFileClose() throws Exception {
		if(!(ApplicationWorkBook==null)) {
			ApplicationWorkBook.close();
		}
	}





	////////////////////Travel Settlement Application File Excel Configuration


	private static Workbook SettlementWorkBook;


	@BeforeMethod
	public void TravelSettlementFileOpen() throws Exception {
		FileInputStream fis = new FileInputStream(SettlementFile);
		SettlementWorkBook = new XSSFWorkbook(fis);

	}

	public Sheet TravelSettlementGetSheet(String SheetName) {
		try {
			if((SettlementWorkBook==null)) {
				TravelSettlementFileOpen();
			}
		} catch (Exception e) {		}
		Sheet ApplicationSheet =SettlementWorkBook.getSheet(SheetName);
		return ApplicationSheet;
	}

	public void TravelSettlementFileWrite() throws Exception {
		try {
			if((SettlementWorkBook==null)) {
				TravelSettlementFileOpen();
			}
		} catch (Exception e) {		}
		
		FileOutputStream fos= new FileOutputStream(SettlementFile);
		SettlementWorkBook.write(fos);
	}
	
	public void TravelSettlementFileClose() throws Exception {
		if(!(SettlementWorkBook==null)) {
			SettlementWorkBook.close();
		}
	}





	////////////////////Travel Advance File Excel Configuration


	private static Workbook TravelAdvanceWorkBook;


	@BeforeMethod
	public void TravelAdvanceFileOpen() throws Exception {
		FileInputStream fis = new FileInputStream(TravelAdvanceFile);
		TravelAdvanceWorkBook = new XSSFWorkbook(fis);

	}

	public Sheet TravelAdvanceGetSheet(String SheetName) {
		try {
			if((TravelAdvanceWorkBook==null)) {
				TravelAdvanceFileOpen();
			}
		} catch (Exception e) {		}
		Sheet ApplicationSheet =TravelAdvanceWorkBook.getSheet(SheetName);
		return ApplicationSheet;
	}

	public void TravelAdvanceFileWrite() throws Exception {
		try {
			if((TravelAdvanceWorkBook==null)) {
				TravelAdvanceFileOpen();
			}
		} catch (Exception e) {		}
		FileOutputStream fos= new FileOutputStream(TravelAdvanceFile);
		TravelAdvanceWorkBook.write(fos);
	}

	@AfterMethod
	public void TravelAdvanceFileClose() throws Exception {
		if(!(TravelAdvanceWorkBook==null)) {
			TravelAdvanceWorkBook.close();
		}
	}



	////////////////////Travel Help Desk File Excel Configuration


	private static Workbook TravelHelpDeskWorkBook;



	public void TravelHelpDeskFileOpen() throws Exception {
		FileInputStream fis = new FileInputStream(TravelHelpDeskFile);
		TravelHelpDeskWorkBook = new XSSFWorkbook(fis);
	}

	public Sheet TravelHelpDeskGetSheet(String SheetName) {
		try {
			if((TravelHelpDeskWorkBook==null)) {
				TravelHelpDeskFileOpen();
			}
		} catch (Exception e) {		}
		Sheet ApplicationSheet =TravelHelpDeskWorkBook.getSheet(SheetName);
		return ApplicationSheet;

	}

	public void TravelHelpDeskFileWrite() throws Exception {
		try {
			if((TravelHelpDeskWorkBook==null)) {
				TravelHelpDeskFileOpen();
			}
		} catch (Exception e) {		}
		
		FileOutputStream fos= new FileOutputStream(TravelHelpDeskFile);
		TravelHelpDeskWorkBook.write(fos);
	}

	@AfterMethod
	public void TravelHelpDeskFileClose() throws Exception {
		if(!(TravelHelpDeskWorkBook==null)) {
			TravelHelpDeskWorkBook.close();
		}
	}







}
