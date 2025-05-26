package CommonClasses;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;

public class Delete_Excel_Data {

	public static void Delete_Particular_Cell_Data(Sheet sheet, int FromRow,int CellNo) {
		Row row = sheet.getRow(FromRow); // Get row 1 (second row, index starts from 0)

        if (row != null) {
            Cell cell = row.getCell(CellNo); // Get cell C2 (column index 2)

            if (cell != null) {
                row.removeCell(cell); 
            }
        }
	}
	
	
	
}
