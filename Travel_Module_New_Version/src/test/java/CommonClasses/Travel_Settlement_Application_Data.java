package CommonClasses;



import java.time.LocalDateTime;

import org.apache.poi.ss.usermodel.Sheet;

import BaseSetup.DriverSetup;

public class Travel_Settlement_Application_Data {

	static TravelExcelFIleHandler ex = new TravelExcelFIleHandler();
	static Sheet Travel_Settlement_Application_Details = ex.TravelSettlementGetSheet("Travel_Settlement_Application");
	static DriverSetup ds = new DriverSetup();

	
		
	public static double get_Settlement_Total_Self_Paid_Amount() throws Exception {
	    double Settlement_Self_Paid_Amount = 0;
	    Settlement_Self_Paid_Amount = Travel_Settlement_Application_Details.getRow(0).getCell(1).getNumericCellValue();
	    return Settlement_Self_Paid_Amount;
	}

	public static double get_Settlement_Company_Paid_Amount() throws Exception {
	    double Settlement_Company_Paid_Amount = 0;
	    Settlement_Company_Paid_Amount = Travel_Settlement_Application_Details.getRow(1).getCell(1).getNumericCellValue();
	    return Settlement_Company_Paid_Amount;
	}

	public static String get_Settlement_TRC_Voucher_No() throws Exception {
	    String Settlement_TRC_Voucher_No = null;
	    Settlement_TRC_Voucher_No = Travel_Settlement_Application_Details.getRow(2).getCell(1).getStringCellValue();
	    return Settlement_TRC_Voucher_No;
	}

	public static String get_Travel_Application_ID() throws Exception {
		String Travel_Application_ID = null;
	    Travel_Application_ID = Travel_Settlement_Application_Details.getRow(3).getCell(1).getStringCellValue();
	    return Travel_Application_ID;
	}

	///////////// Travel Settlement Expense Details
	
	public static int get_Settlement_Total_Expenses_Records() throws Exception {
	    int Settlement_Total_Expense_Records = 0;
	    Settlement_Total_Expense_Records = (int) Travel_Settlement_Application_Details.getRow(4).getCell(1).getNumericCellValue();
	    return Settlement_Total_Expense_Records;
	}
	
	public static String get_Settlement_Expense_Type(int row) throws Exception {
		String value = null;
		value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(1).getStringCellValue();
		return value;
	}

	public static String get_Settlement_Expense_City(int row) throws Exception {
		String value = null;
		value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(2).getStringCellValue();
		return value;
	}

	public static boolean get_Settlement_Expense_Travel_Mode_Fill_Up(int row) throws Exception {
		boolean value = false;
		value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(3).getBooleanCellValue();
		return value;
	}

	public static String get_Settlement_Expense_For_Date(int row) throws Exception {
		String value = null;
		value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(4).getStringCellValue();
		return value;
	}

	public static LocalDateTime get_Settlement_Expense_From_Time(int row) throws Exception {
		LocalDateTime value = null;
		value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(5).getLocalDateTimeCellValue();
		return value;
	}

	public static LocalDateTime get_Settlement_Expense_To_Time(int row) throws Exception {
		LocalDateTime value = null;
		value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(6).getLocalDateTimeCellValue();
		return value;
	}

	public static LocalDateTime get_Settlement_Expense_Duration(int row) throws Exception {
		LocalDateTime value = null;
		value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(7).getLocalDateTimeCellValue();
		return value;
	}

	public static double get_Settlement_Expense_No_of_Days(int row) throws Exception {
		double value = 0;
		value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(8).getNumericCellValue();
		return value;
	}

	public static double get_Settlement_Expense_Expense_KM(int row) throws Exception {
		double value = 0;
		value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(9).getNumericCellValue();
		return value;
	}

	public static double get_Settlement_Expense_Expense_Amount(int row) throws Exception {
		double value = 0;
		value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(10).getNumericCellValue();
		return value;
	}

	public static double get_Settlement_Expense_Diff_Amount(int row) throws Exception {
		double value = 0;
		value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(11).getNumericCellValue();
		return value;
	}

	public static boolean get_Settlement_Expense_Self_Pay(int row) throws Exception {
		boolean value = false;
		value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(12).getBooleanCellValue();
		return value;
	}

	public static String get_Settlement_Expense_Comments(int row) throws Exception {
		String value = null;
		value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(13).getStringCellValue();
		return value;
	}

	public static boolean get_Settlement_Expense_Receipt_Missing(int row) throws Exception {
		boolean value = false;
		value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(14).getBooleanCellValue();
		return value;
	}

	public static boolean get_Settlement_Expense_Guest_Name_Available(int row) throws Exception {
		boolean value = false;
		value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(15).getBooleanCellValue();
		return value;
	}

	public static boolean get_Settlement_Expense_Other_Employee_Available(int row) throws Exception {
		boolean value = false;
		value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(16).getBooleanCellValue();
		return value;
	}

	public static double get_Settlement_Expense_Approval_Amount(int row) throws Exception {
		double value = 0;
		value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(17).getNumericCellValue();
		return value;
	}

	public static boolean get_Settlement_Expense_GST_Add(int row) throws Exception {
		boolean value = false;
		value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(18).getBooleanCellValue();
		return value;
	}

	public static String get_Settlement_Expense_GST_No(int row) throws Exception {
		String value = null;
		value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(19).getStringCellValue();
		return value;
	}

	public static double get_Settlement_Expense_SGST_Amount(int row) throws Exception {
		double value = 0;
		value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(20).getNumericCellValue();
		return value;
	}

	public static double get_Settlement_Expense_CGST_Amount(int row) throws Exception {
		double value = 0;
		value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(21).getNumericCellValue();
		return value;
	}

	public static double get_Settlement_Expense_IGST_Amount(int row) throws Exception {
		double value = 0;
		value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(22).getNumericCellValue();
		return value;
	}

	public static String get_Settlement_Expense_Guest_Name(int row) throws Exception {
		String value = null;
		value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(23).getStringCellValue();
		return value;
	}

	public static String get_Settlement_Expense_Other_Employee(int row) throws Exception {
		String value = null;
		value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(24).getStringCellValue();
		return value;
	}

	public static double get_Settlement_Expense_Limit_Amount(int row) throws Exception {
		double value = 0;
		value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(25).getNumericCellValue();
		return value;
	}


	////////////////////Agenda Details

	public static boolean get_Agenda_Details_Add() throws Exception {
		boolean Travel_Booking_HotelEarly_CheckOut_Time = false;
		Travel_Booking_HotelEarly_CheckOut_Time = Travel_Settlement_Application_Details.getRow(1).getCell(5).getBooleanCellValue();
		return Travel_Booking_HotelEarly_CheckOut_Time;
	}

	public static String get_Tour_Agenda_Actual() throws Exception {
		String Travel_Booking_HotelEarly_CheckOut_Time = null;
		Travel_Booking_HotelEarly_CheckOut_Time = Travel_Settlement_Application_Details.getRow(3).getCell(4).getStringCellValue();
		return Travel_Booking_HotelEarly_CheckOut_Time;
	}

	public static String get_Business_Appointment_Actual() throws Exception {
		String Travel_Booking_HotelEarly_CheckOut_Time = null;
		Travel_Booking_HotelEarly_CheckOut_Time = Travel_Settlement_Application_Details.getRow(3).getCell(5).getStringCellValue();
		return Travel_Booking_HotelEarly_CheckOut_Time;
	}

	public static String get_Tour_Appointment_Actual() throws Exception {
		String Travel_Booking_HotelEarly_CheckOut_Time = null;
		Travel_Booking_HotelEarly_CheckOut_Time = Travel_Settlement_Application_Details.getRow(3).getCell(6).getStringCellValue();
		return Travel_Booking_HotelEarly_CheckOut_Time;
	}


}
