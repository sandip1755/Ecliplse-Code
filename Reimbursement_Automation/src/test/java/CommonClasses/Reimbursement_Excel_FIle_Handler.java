package CommonClasses;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.DataValidation;
import org.apache.poi.ss.usermodel.DataValidationConstraint;
import org.apache.poi.ss.usermodel.DataValidationHelper;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddressList;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class Reimbursement_Excel_FIle_Handler {

	private static String AdminFile=System.getProperty("user.dir")+("\\Reimbursement_Files\\Reimbursement_Config_Excel_Files\\Reimbursement_Admin_Configuration.xlsx");
	private static String ApplicationFile=System.getProperty("user.dir")+("\\Reimbursement_Files\\Reimbursement_Config_Excel_Files\\Reimbursement_Application_Approval_Data.xlsx");

	private static Workbook adminWorkBook;

	@BeforeMethod
	public void Reimbursement_AdminFileOpen() throws Exception {
		FileInputStream fis = new FileInputStream(AdminFile);
		adminWorkBook = new XSSFWorkbook(fis);

	}

	public Sheet Reimbursement_AdminGetSheet(String SheetName) {
		Sheet AdminSheet =adminWorkBook.getSheet(SheetName);
		return AdminSheet;

	}


	public void Reimbursement_AdminFileWrite() throws Exception {

		FileOutputStream fos= new FileOutputStream(AdminFile);
		adminWorkBook.write(fos);
	}

	@AfterMethod
	public void Reimbursement_AdminFileClose() throws Exception {
		if(!(adminWorkBook==null)) {
			adminWorkBook.close();
		}
	}


	//////////////////// Reimbursement_ Application File Excel Configuration


	private static Workbook ApplicationWorkBook;


	@BeforeMethod
	public void Reimbursement_ApplicationFileOpen() throws Exception {
		FileInputStream fis = new FileInputStream(ApplicationFile);
		ApplicationWorkBook = new XSSFWorkbook(fis);

	}

	public Sheet Reimbursement_ApplicationGetSheet(String SheetName) {
		Sheet ApplicationSheet =ApplicationWorkBook.getSheet(SheetName);
		return ApplicationSheet;

	}


	public void Reimbursement_ApplicationFileWrite() throws Exception {

		FileOutputStream fos= new FileOutputStream(ApplicationFile);
		ApplicationWorkBook.write(fos);
	}

	@AfterMethod
	public void Reimbursement_ApplicationFileClose() throws Exception {
		if(!(ApplicationWorkBook==null)) {
			ApplicationWorkBook.close();
		}
	}



	public void Options_Adding_In_Sheet_Row(Sheet sheet,String[] options,int fromRow, int ToRow, int ColumnNo) throws Exception {

		int firstCol = ColumnNo;
		int lastCol = ColumnNo;





//        for(int i=fromRow;i<=ToRow;i++) {
//        	 Row row = sheet.getRow(fromRow);
//        	 if (row != null) {
//                 Cell cell = row.getCell(ColumnNo);
//                 if (cell != null) {
//                     // Remove the cell
//                     row.removeCell(cell);
//                 }
//        	 }
//        }



		CellRangeAddressList addressList = new CellRangeAddressList(fromRow, ToRow, firstCol, lastCol);

		// Create the drop down
		DataValidationHelper validationHelper = sheet.getDataValidationHelper();
		DataValidationConstraint constraint = validationHelper.createExplicitListConstraint(options);
		DataValidation dataValidation = validationHelper.createValidation(constraint, addressList);

		// Add the validation to the sheet
		sheet.addValidationData(dataValidation);

	}








}
