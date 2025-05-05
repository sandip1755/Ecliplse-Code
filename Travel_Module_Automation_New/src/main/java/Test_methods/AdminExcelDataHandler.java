package Test_methods;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class AdminExcelDataHandler {
    private Workbook workbook;
    private String AdminFilePath="C:\\Users\\Heli\\Desktop\\Selenium ScreenShots\\test.xlsx";



    // Method to read data from a specific cell
    public Sheet GetSheet(String SheetName) throws Exception {
    	InputStream inputStream = new FileInputStream(AdminFilePath);
        workbook = new XSSFWorkbook(inputStream);
        Sheet sheet = workbook.getSheet(SheetName);

        try (OutputStream outputStream = new FileOutputStream(AdminFilePath)) {
            workbook.write(outputStream);}
        return sheet;
    }


    //@Test(dependsOnMethods = "GetSheet")
    public synchronized void Write() throws IOException {
        try (OutputStream outputStream = new FileOutputStream(AdminFilePath)) {
            workbook.write(outputStream);
        } catch(Exception e) { }
    }

    public void Close() throws Exception {
    	workbook.close();
    }




}
