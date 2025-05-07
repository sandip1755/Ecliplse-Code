package CommonClasses;



import java.time.LocalDateTime;
import java.util.Date;

import org.apache.poi.ss.usermodel.Sheet;

import BaseSetup.DriverSetup;

public class Travel_Application_Data {

	static TravelExcelFIleHandler ex = new TravelExcelFIleHandler();
	static Sheet Travel_Application_Details = ex.TravelApplicationGetSheet("Travel_Application");
	static DriverSetup ds = new DriverSetup();

////////////////////Application Details
	
	public static int get_Total_Travel_Application_Records() throws Exception {
	    int Travel_Application_Period = 0;
	    Travel_Application_Period = (int)Travel_Application_Details.getRow(1).getCell(1).getNumericCellValue(); // Column 13
	    return Travel_Application_Period;
	}
	
	public static String get_Travel_Application_Country(int row) throws Exception {
	    String Travel_Application_Country = null;
	    Travel_Application_Country = Travel_Application_Details.getRow(2 + row).getCell(1).getStringCellValue(); // Column 2
	    return Travel_Application_Country;
	}

	public static String get_Travel_Application_SO_No__FromToPlace(int row) throws Exception {
	    String Travel_Application_SO_No = null;
	    Travel_Application_SO_No = Travel_Application_Details.getRow(2 + row).getCell(2).getStringCellValue(); // Column 3
	    return Travel_Application_SO_No;
	}

	public static String get_Travel_Application_From_State(int row) throws Exception {
	    String Travel_Application_From_State = null;
	    Travel_Application_From_State = Travel_Application_Details.getRow(2 + row).getCell(3).getStringCellValue(); // Column 4
	    return Travel_Application_From_State;
	}

	public static String get_Travel_Application_From_City(int row) throws Exception {
	    String Travel_Application_From_City = null;
	    Travel_Application_From_City = Travel_Application_Details.getRow(2 + row).getCell(4).getStringCellValue(); // Column 5
	    return Travel_Application_From_City;
	}

	public static String get_Travel_Application_To_State(int row) throws Exception {
	    String Travel_Application_To_State = null;
	    Travel_Application_To_State = Travel_Application_Details.getRow(2 + row).getCell(5).getStringCellValue(); // Column 6
	    return Travel_Application_To_State;
	}

	public static String get_Travel_Application_To_City(int row) throws Exception {
	    String Travel_Application_To_City = null;
	    Travel_Application_To_City = Travel_Application_Details.getRow(2 + row).getCell(6).getStringCellValue(); // Column 7
	    return Travel_Application_To_City;
	}

	public static String get_Travel_Application_Reason(int row) throws Exception {
	    String Travel_Application_Reason = null;
	    Travel_Application_Reason = Travel_Application_Details.getRow(2 + row).getCell(7).getStringCellValue(); // Column 8
	    return Travel_Application_Reason;
	}

	public static String get_Travel_Application_Project(int row) throws Exception {
	    String Travel_Application_Project = null;
	    Travel_Application_Project = Travel_Application_Details.getRow(2 + row).getCell(8).getStringCellValue(); // Column 9
	    return Travel_Application_Project;
	}

	public static String get_Travel_Application_Purpose(int row) throws Exception {
	    String Travel_Application_Purpose = null;
	    Travel_Application_Purpose = Travel_Application_Details.getRow(2 + row).getCell(9).getStringCellValue(); // Column 10
	    return Travel_Application_Purpose;
	}

	public static String get_Travel_Application_Instruct_By(int row) throws Exception {
	    String Travel_Application_Instruct_By = null;
	    Travel_Application_Instruct_By = Travel_Application_Details.getRow(2 + row).getCell(10).getStringCellValue(); // Column 11
	    return Travel_Application_Instruct_By;
	}

	public static Date get_Travel_Application_From_Departure_Date(int row) throws Exception {
		Date Travel_Application_Departure_Date = null;
	    Travel_Application_Departure_Date = Travel_Application_Details.getRow(2 + row).getCell(11).getDateCellValue(); // Column 12
	    return Travel_Application_Departure_Date;
	}

	public static double get_Travel_Application_Period(int row) throws Exception {
	    double Travel_Application_Period = 0;
	    Travel_Application_Period = Travel_Application_Details.getRow(2 + row).getCell(12).getNumericCellValue(); // Column 13
	    return Travel_Application_Period;
	}

	public static String get_Travel_Application_Remarks(int row) throws Exception {
	    String Travel_Application_Remarks = null;
	    Travel_Application_Remarks = Travel_Application_Details.getRow(2 + row).getCell(13).getStringCellValue(); // Column 14
	    return Travel_Application_Remarks;
	}

	public static Date get_Travel_Application_To_Date(int row) throws Exception {
		Date Travel_Application_To_Date = null;
	    Travel_Application_To_Date = Travel_Application_Details.getRow(2 + row).getCell(14).getDateCellValue(); // Column 15
	    return Travel_Application_To_Date;
	}

	////////////////////Expense Details 


	public static int get_Total_Travel_Expense_Records() throws Exception {
	    int Travel_Application_Period = 0;
	    Travel_Application_Period = (int)Travel_Application_Details.getRow(1).getCell(18).getNumericCellValue(); // Column 13
	    return Travel_Application_Period;
	}
	
	public static String get_Travel_Expenses_Type(int row) throws Exception {
	    String Travel_Expenses_Type = null;
	    Travel_Expenses_Type = Travel_Application_Details.getRow(2 + row).getCell(17).getStringCellValue(); // Column 12
	    return Travel_Expenses_Type;
	}

	public static double get_Travel_Expenses_Amount(int row) throws Exception {
	    double Travel_Expenses_Amount = 0;
	    Travel_Expenses_Amount = Travel_Application_Details.getRow(2 + row).getCell(18).getNumericCellValue(); // Column 13
	    return Travel_Expenses_Amount;
	}

	public static String get_Travel_Expenses_Description(int row) throws Exception {
	    String Travel_Application_Remarks = null;
	    Travel_Application_Remarks = Travel_Application_Details.getRow(2 + row).getCell(19).getStringCellValue(); // Column 14
	    return Travel_Application_Remarks;
	}

	//////////////////// Booking Details 
	
	public static int get_Total_Travel_Booking_Records() throws Exception {
	    int Travel_Application_Period = 0;
	    Travel_Application_Period = (int)Travel_Application_Details.getRow(14).getCell(1).getNumericCellValue(); // Column 13
	    return Travel_Application_Period;
	}
		
	public static int get_Travel_Booking_SNo_Map(int row) throws Exception {
	    int Travel_Booking_SNo_Map = 1;
	    Travel_Booking_SNo_Map = (int)Travel_Application_Details.getRow(15 + row).getCell(0).getNumericCellValue();
	    return Travel_Booking_SNo_Map;
	}

	public static String get_Travel_Booking_Mode(int row) throws Exception {
	    String Travel_Booking_Mode = null;
	    Travel_Booking_Mode = Travel_Application_Details.getRow(15 + row).getCell(1).getStringCellValue();
	    return Travel_Booking_Mode;
	}

	public static String get_Travel_Booking_Outer_Description(int row) throws Exception {
	    String Travel_Booking_Outer_Description = null;
	    Travel_Booking_Outer_Description = Travel_Application_Details.getRow(15 + row).getCell(2).getStringCellValue();
	    return Travel_Booking_Outer_Description;
	}

	public static boolean get_Travel_Booking_Availability(int row) throws Exception {
	    boolean Travel_Booking_Availability = false;
	    Travel_Booking_Availability = Travel_Application_Details.getRow(15 + row).getCell(3).getBooleanCellValue();
	    return Travel_Booking_Availability;
	}

	public static String get_Travel_Booking_From_Place_Hotel_City (int row) throws Exception {
	    String Travel_Booking_From_Place = null;
	    Travel_Booking_From_Place = Travel_Application_Details.getRow(15 + row).getCell(4).getStringCellValue();
	    return Travel_Booking_From_Place;
	}

	public static String get_Travel_Booking_To_Place_Hotel_Name(int row) throws Exception {
	    String Travel_Booking_To_Place = null;
	    Travel_Booking_To_Place = Travel_Application_Details.getRow(15 + row).getCell(5).getStringCellValue();
	    return Travel_Booking_To_Place;
	}

	public static Date get_Travel_Booking_BookingDate_DepartureDate_HotelCheckInDate(int row) throws Exception {
		Date Travel_Booking_Booking_Date = null;
	    Travel_Booking_Booking_Date = Travel_Application_Details.getRow(15 + row).getCell(6).getDateCellValue();
	    return Travel_Booking_Booking_Date;
	}

	public static Date get_Travel_Booking_Hotel_Checkout_Date(int row) throws Exception {
	    Date Travel_Booking_Checkout_Date = null;
	    Travel_Booking_Checkout_Date = Travel_Application_Details.getRow(15 + row).getCell(7).getDateCellValue();
	    return Travel_Booking_Checkout_Date;
	}

	public static String get_Travel_Booking_PickUpAddress_BusName_TrainName_AirlineName_BillNo(int row) throws Exception {
	    String Travel_Booking_PickUp_Address = null;
	    Travel_Booking_PickUp_Address = Travel_Application_Details.getRow(15 + row).getCell(8).getStringCellValue();
	    return Travel_Booking_PickUp_Address;
	}

	public static String get_Travel_Booking_DropAddress_BusNo_TrainNo_Description(int row) throws Exception {
	    String Travel_Booking_Drop_Address = null;
	    Travel_Booking_Drop_Address = Travel_Application_Details.getRow(15 + row).getCell(9).getStringCellValue();
	    return Travel_Booking_Drop_Address;
	}

	public static int get_Travel_Booking_No_Of_Person(int row) throws Exception {
	    int Travel_Booking_No_Of_Person = 0;
	    Travel_Booking_No_Of_Person = (int) Travel_Application_Details.getRow(15 + row).getCell(10).getNumericCellValue();
	    return Travel_Booking_No_Of_Person;
	}

	public static String get_Travel_Booking_Remarks(int row) throws Exception {
	    String Travel_Booking_Remarks = null;
	    Travel_Booking_Remarks = Travel_Application_Details.getRow(15 + row).getCell(11).getStringCellValue();
	    return Travel_Booking_Remarks;
	}

	public static boolean get_Travel_Booking_HotelEarly_CheckIn(int row) throws Exception {
	    boolean Travel_Booking_HotelEarly_CheckIn = false;
	    Travel_Booking_HotelEarly_CheckIn = Travel_Application_Details.getRow(15 + row).getCell(12).getBooleanCellValue();
	    return Travel_Booking_HotelEarly_CheckIn;
	}

	public static LocalDateTime get_Travel_Booking_HotelEarly_CheckIn_Time(int row) throws Exception {
		LocalDateTime Travel_Booking_HotelEarly_CheckIn_Time = null;
	    Travel_Booking_HotelEarly_CheckIn_Time = Travel_Application_Details.getRow(15 + row).getCell(13).getLocalDateTimeCellValue();
	    return Travel_Booking_HotelEarly_CheckIn_Time;
	}

	public static boolean get_Travel_Booking_HotelEarly_CheckOut(int row) throws Exception {
	    boolean Travel_Booking_HotelEarly_CheckOut = false;
	    Travel_Booking_HotelEarly_CheckOut = Travel_Application_Details.getRow(15 + row).getCell(14).getBooleanCellValue();
	    return Travel_Booking_HotelEarly_CheckOut;
	}

	public static LocalDateTime get_Travel_Booking_HotelEarly_CheckOut_Time(int row) throws Exception {
		LocalDateTime Travel_Booking_HotelEarly_CheckOut_Time = null;
	    Travel_Booking_HotelEarly_CheckOut_Time = Travel_Application_Details.getRow(15 + row).getCell(15).getLocalDateTimeCellValue();
	    return Travel_Booking_HotelEarly_CheckOut_Time;
	}

	public static double get_Travel_Help_desk_Approval_Amount(int row) throws Exception {
		double Travel_Booking_HotelEarly_CheckOut = 0;
	    Travel_Booking_HotelEarly_CheckOut = Travel_Application_Details.getRow(15 + row).getCell(16).getNumericCellValue();
	    return Travel_Booking_HotelEarly_CheckOut;
	}

	public static boolean get_Travel_Help_desk_Self_Book(int row) throws Exception {
		boolean Travel_Booking_HotelEarly_CheckOut_Time = false;
	    Travel_Booking_HotelEarly_CheckOut_Time = Travel_Application_Details.getRow(15 + row).getCell(17).getBooleanCellValue();
	    return Travel_Booking_HotelEarly_CheckOut_Time;
	}

	////////////////////Agenda Details
	
	public static boolean get_Agenda_Details_Add() throws Exception {
		boolean Travel_Booking_HotelEarly_CheckOut_Time = false;
	    Travel_Booking_HotelEarly_CheckOut_Time = Travel_Application_Details.getRow(7).getCell(18).getBooleanCellValue();
	    return Travel_Booking_HotelEarly_CheckOut_Time;
	}

	public static String get_Tour_Agenda_Planned() throws Exception {
	    String Travel_Booking_HotelEarly_CheckOut_Time = null;
	    Travel_Booking_HotelEarly_CheckOut_Time = Travel_Application_Details.getRow(9).getCell(17).getStringCellValue();
	    return Travel_Booking_HotelEarly_CheckOut_Time;
	}

	
	public static String get_Business_Appointment_Planned() throws Exception {
	    String Travel_Booking_HotelEarly_CheckOut_Time = null;
	    Travel_Booking_HotelEarly_CheckOut_Time = Travel_Application_Details.getRow(9).getCell(18).getStringCellValue();
	    return Travel_Booking_HotelEarly_CheckOut_Time;
	}

	
	public static String get_Tour_Appointment_Planned() throws Exception {
	    String Travel_Booking_HotelEarly_CheckOut_Time = null;
	    Travel_Booking_HotelEarly_CheckOut_Time = Travel_Application_Details.getRow(9).getCell(19).getStringCellValue();
	    return Travel_Booking_HotelEarly_CheckOut_Time;
	}
	
		
	
	

	
	

}
