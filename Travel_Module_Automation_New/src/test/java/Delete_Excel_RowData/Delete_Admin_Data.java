package Delete_Excel_RowData;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Delete_Admin_Data {

	public static void deleteAdminData() throws Exception {
		//String file = "C:\\Users\\Heli\\Desktop\\Selenium ScreenShots\\excel fies\\Travel\\Travel_Admin_Settings.xlsx";
		String file=System.getProperty("user.dir")+("\\Travel_Data_Files\\excel fies\\Travel_Admin_Settings.xlsx");
		Delete_Admin_Data.deleteSheetRowsData(file, "Travel_Mode_Name", 1);
		Delete_Admin_Data.deleteSheetRowsData(file, "Desingnation_Travel_Modes", 1);
		Delete_Admin_Data.deleteSheetRowsData(file, "Expense Type Master", 1);
		Delete_Admin_Data.deleteSheetRowsData(file, "Grade Wise KM Rate", 1);
		Delete_Admin_Data.deleteSheetRowsData(file, "Designation Wise KM Rate", 1);
		Delete_Admin_Data.deleteSheetRowsData(file, "Desig City Wise Price Limit", 1);
		Delete_Admin_Data.deleteSheetRowsData(file, "Grade City Wise Price Limit", 1);
		Delete_Admin_Data.deleteSheetRowsData(file, "Grade Wise Country rates", 1);
		Delete_Admin_Data.deleteSheetRowsData(file, "Designation Wise Country rates", 1);
		Delete_Admin_Data.deleteSheetRowsData(file, "Grade Wise Country rates-City", 1);
		//Delete_Excel_Row_Data.deleteSheetRowsData(file, "", 1);


	}



	public static void deleteSheetRowsData(String FileLocation,String SheetName, int FromRow) throws Exception {

		File conf = new File(FileLocation);
		FileInputStream confInputStream = new FileInputStream(conf);
		Workbook confWorkBook = WorkbookFactory.create(confInputStream);
		Sheet ud = confWorkBook.getSheet(SheetName);


		int totalrecords=ud.getLastRowNum();
		for(FromRow=1;FromRow<=totalrecords;FromRow++) {
			 Row rowToDelete = ud.getRow(FromRow);
			 if(!(rowToDelete==null)) {
			ud.removeRow(rowToDelete);
			 }
		}

		FileOutputStream fos = new FileOutputStream(conf);
		confWorkBook.write(fos);
		confWorkBook.close();
		System.out.println("Row data deleted for the sheet of : "+SheetName);

	}



}
