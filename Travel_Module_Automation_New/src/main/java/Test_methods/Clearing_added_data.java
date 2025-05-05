package Test_methods;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Clearing_added_data {


	public static void deleteShseetRowsData(String FileLocation,String SheetName, int FromRow) throws Exception {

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

	}




}
