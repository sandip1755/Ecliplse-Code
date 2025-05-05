package Rough_Work;

import org.apache.poi.ss.usermodel.DataValidation;
import org.apache.poi.ss.usermodel.DataValidationConstraint;
import org.apache.poi.ss.usermodel.DataValidationHelper;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.util.CellRangeAddressList;

public class Practice {
static String file="C:\\Users\\Heli\\Desktop\\Testing the Excel.xlsx";

    public static void Options_Adding_In_Sheet_Row(Sheet sheet,String[] options,int fromRow, int ToRow, int ColumnNo) throws Exception {

        int firstCol = ColumnNo;
        int lastCol = ColumnNo;


        for(int a =fromRow; a<=ToRow;a++) {
        	sheet.getRow(a).createCell(ColumnNo);
        }

        CellRangeAddressList addressList = new CellRangeAddressList(fromRow, ToRow, firstCol, lastCol);

        // Create the dropdown
        DataValidationHelper validationHelper = sheet.getDataValidationHelper();
        DataValidationConstraint constraint = validationHelper.createExplicitListConstraint(options);
        DataValidation dataValidation = validationHelper.createValidation(constraint, addressList);

        // Add the validation to the sheet
        sheet.addValidationData(dataValidation);


        }

}
