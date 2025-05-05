package Test_methods;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.time.ZoneId;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class datePicker {

	static String TravelApplicationFile = "C:\\Users\\Heli\\Desktop\\Selenium ScreenShots\\excel fies\\Travel\\Travel_Application.xlsx";
	public static void main(String[] args) throws Exception, IOException {


		File travelApp = new File(TravelApplicationFile);
		FileInputStream travelAppInputStream = new FileInputStream(travelApp);
		Workbook travelAppWorkBook = WorkbookFactory.create(travelAppInputStream);
		Sheet ta = travelAppWorkBook.getSheet("Travel_Application");
		 java.util.Date DepartureDate = ta.getRow(2).getCell(10).getDateCellValue();

         // Convert Date to LocalDate
         LocalDate localDate = DepartureDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

         // Extract year, month, and day
         int year = localDate.getYear();
         int month = localDate.getMonthValue();
         int day = localDate.getDayOfMonth();

         // Print the extracted values
         System.out.println("Year: " + year);
         System.out.println("Month: " + month);
         System.out.println("Day: " + day);

	}
}
