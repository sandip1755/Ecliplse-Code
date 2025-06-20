package Travel_Settlement_Application_Approval;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;

import CommonClasses.TravelExcelFIleHandler;

public class Dates_City_Details_adding_in_Settlement_Application {
	
	static TravelExcelFIleHandler ex = new TravelExcelFIleHandler();
	

	public static void Dates_City_Details_adding_in_Settlement_Application_File() throws Exception {
		ex.TravelSettlementFileOpen();
		ex.TravelApplicationFileOpen();
		Sheet Travel_Application = ex.TravelApplicationGetSheet("Travel_Application");
		Sheet SettlementApplication_User_Data = ex.TravelSettlementGetSheet("SettlementApplication_User_Data");		

		int total_applications=(int)Travel_Application.getRow(1).getCell(1).getNumericCellValue();

		List<String> Citys= new ArrayList<String>();
		List<String> Dates= new ArrayList<String>();
 
		// City and dates extracting from the travel application excel file		
		for(int a =1; a<=total_applications;a++) {
			String city=Travel_Application.getRow(2+a).getCell(4).getStringCellValue();
			Citys.add(city);
			city=Travel_Application.getRow(2+a).getCell(6).getStringCellValue();
			Citys.add(city);

			Date date=Travel_Application.getRow(2+a).getCell(11).getDateCellValue();
			int period=(int) Travel_Application.getRow(2+a).getCell(12).getNumericCellValue();

			for(int b=0;b<=period;b++) {
				LocalDate Date = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
				Date = Date.plusDays(b);

				int day=Date.getDayOfMonth();
				int month=Date.getMonthValue();
				int year=Date.getYear();


				String Day="";
				String Month="";

				if(day<10) {
					Day="0"+String.valueOf(day);
				}else {
					Day=String.valueOf(day);
				}

				if(month<10) {
					Month="0"+String.valueOf(month);
				}else {
					Month=String.valueOf(month);
				}

				String StringDate= Day+"/"+Month+"/"+year;
				Dates.add(StringDate);
			}

		}

		Citys = Citys.stream().distinct().collect(Collectors.toList());
		Dates = Dates.stream().distinct().collect(Collectors.toList());

		int CityRow=9;
		int DateRow=9;

		for(int a=CityRow;a<=100;a++){	
			Row row=SettlementApplication_User_Data.getRow(a);
			if (row != null) {
				Cell cell = row.getCell(2);

				if (cell != null) {
					row.removeCell(cell); // This effectively removes the cell
				}			
			}
		}

		for(int a=DateRow;a<=100;a++){
			Row row=SettlementApplication_User_Data.getRow(a);
			if (row != null) {
				Cell cell = row.getCell(3);

				if (cell != null) {
					row.removeCell(cell); // This effectively removes the cell
				}			
			}
		}



		for(int a =0; a<Citys.size();a++) {
			SettlementApplication_User_Data.getRow(a+9).createCell(2).setCellValue(Citys.get(a).toString());		
		}

		// Adding the dates in the SettlementApplication_User_Data excel sheet in settlement application file
		for(int a =0; a<Dates.size();a++) {
			SettlementApplication_User_Data.getRow(a+9).createCell(3).setCellValue(Dates.get(a).toString());		
		}
		ex.TravelApplicationFileWrite();
		ex.TravelSettlementFileWrite();		
	}

	
}
