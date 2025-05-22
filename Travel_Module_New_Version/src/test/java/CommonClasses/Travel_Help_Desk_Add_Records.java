package CommonClasses;

import java.time.LocalDateTime;
import java.util.Date;

import org.apache.poi.ss.usermodel.Sheet;

public class Travel_Help_Desk_Add_Records {

	static TravelExcelFIleHandler ex = new TravelExcelFIleHandler();
	static Sheet Travel_Help_Desk_Add_New_Recs = ex.TravelApplicationGetSheet("Travel_Help_Desk_Add_New_Recs");



	////////////////////Booking Details 

	private final static int Travel_SNo_MapCell = 0;
	private final static int ModeCell = 1;
	private final static int Outer_DescriptionCell = 2;
	private final static int Booking_Details_AvailabilityCell = 3;
	private final static int FromPlace_HotelCityCell = 4;
	private final static int ToPlace_HotelNameCell = 5;
	private final static int BookingDate_DepartureDate_HotelCheckInDateCell = 6;
	private final static int HotelCheckOutDateCell = 7;
	private final static int PickUpAddress_BusName_TrainName_AirlineName_BillNoCell = 8;
	private final static int DropAddress_BusNo_TrainNo_DescriptionCell = 9;
	private final static int NoOfpersonCell = 10;
	private final static int BookingRemarksCell = 11;
	private final static int HotelEarlyCheckInCell = 12;
	private final static int HotelEarlyCheckInTimeCell = 13;
	private final static int HotelEarlyCheckOutCell = 14;
	private final static int HotelEarlyCheckOutTimeCell = 15;
	private final static int Travel_Help_desk_Approval_Amount_Cell = 16;
	private final static int Travel_Help_desk_Self_Book_Cell = 17;
	private final static int Travel_Help_desk_Vendor_Name_Cell = 18;
	private final static int Travel_Help_desk_No_Attachment_Cell = 19;
	
	
	


	public static int get_Total_Travel_Booking_Records() throws Exception {
		int Travel_Application_Period = 0;
		Travel_Application_Period = (int)Travel_Help_Desk_Add_New_Recs.getRow(2).getCell(1).getNumericCellValue(); // Column 13
		return Travel_Application_Period;
	}
	
	public static int get_Current_Travel_Booking_Record(int row) throws Exception {
		int Current_Travel_Booking_Record = 0;
		Current_Travel_Booking_Record = (int)Travel_Help_Desk_Add_New_Recs.getRow( 3 + row).getCell(0).getNumericCellValue(); // Column 13
		return Current_Travel_Booking_Record;
	}

	public static int get_Travel_Booking_SNo_Map(int row) throws Exception {
		int Travel_Booking_SNo_Map = 1;
		Travel_Booking_SNo_Map = (int)Travel_Help_Desk_Add_New_Recs.getRow( 3 + row).getCell(Travel_SNo_MapCell).getNumericCellValue();
		return Travel_Booking_SNo_Map;
	}

	public static String get_Travel_Booking_Mode(int row) throws Exception {
		String Travel_Booking_Mode = null;
		Travel_Booking_Mode = Travel_Help_Desk_Add_New_Recs.getRow( 3 + row).getCell(ModeCell).getStringCellValue();
		return Travel_Booking_Mode;
	}

	public static String get_Travel_Booking_Outer_Description(int row) throws Exception {
		String Travel_Booking_Outer_Description = null;
		Travel_Booking_Outer_Description = Travel_Help_Desk_Add_New_Recs.getRow( 3 + row).getCell(Outer_DescriptionCell).getStringCellValue();
		return Travel_Booking_Outer_Description;
	}

	public static boolean get_Travel_Booking_Availability(int row) throws Exception {
		boolean Travel_Booking_Availability = false;
		Travel_Booking_Availability = Travel_Help_Desk_Add_New_Recs.getRow( 3 + row).getCell(Booking_Details_AvailabilityCell).getBooleanCellValue();
		return Travel_Booking_Availability;
	}

	public static String get_Travel_Booking_From_Place_Hotel_City (int row) throws Exception {
		String Travel_Booking_From_Place = null;
		Travel_Booking_From_Place = Travel_Help_Desk_Add_New_Recs.getRow( 3 + row).getCell(FromPlace_HotelCityCell).getStringCellValue();
		return Travel_Booking_From_Place;
	}

	public static String get_Travel_Booking_To_Place_Hotel_Name(int row) throws Exception {
		String Travel_Booking_To_Place = null;
		Travel_Booking_To_Place = Travel_Help_Desk_Add_New_Recs.getRow( 3 + row).getCell(ToPlace_HotelNameCell).getStringCellValue();
		return Travel_Booking_To_Place;
	}

	public static Date get_Travel_Booking_BookingDate_DepartureDate_HotelCheckInDate(int row) throws Exception {
		Date Travel_Booking_Booking_Date = null;
		Travel_Booking_Booking_Date = Travel_Help_Desk_Add_New_Recs.getRow( 3 + row).getCell(BookingDate_DepartureDate_HotelCheckInDateCell).getDateCellValue();
		return Travel_Booking_Booking_Date;
	}

	public static Date get_Travel_Booking_Hotel_Checkout_Date(int row) throws Exception {
		Date Travel_Booking_Checkout_Date = null;
		Travel_Booking_Checkout_Date = Travel_Help_Desk_Add_New_Recs.getRow( 3 + row).getCell(HotelCheckOutDateCell).getDateCellValue();
		return Travel_Booking_Checkout_Date;
	}

	public static String get_Travel_Booking_PickUpAddress_BusName_TrainName_AirlineName_BillNo(int row) throws Exception {
		String Travel_Booking_PickUp_Address = null;
		Travel_Booking_PickUp_Address = Travel_Help_Desk_Add_New_Recs.getRow( 3 + row).getCell(PickUpAddress_BusName_TrainName_AirlineName_BillNoCell).getStringCellValue();
		return Travel_Booking_PickUp_Address;
	}

	public static String get_Travel_Booking_DropAddress_BusNo_TrainNo_Description(int row) throws Exception {
		String Travel_Booking_Drop_Address = null;
		Travel_Booking_Drop_Address = Travel_Help_Desk_Add_New_Recs.getRow( 3 + row).getCell(DropAddress_BusNo_TrainNo_DescriptionCell).getStringCellValue();
		return Travel_Booking_Drop_Address;
	}

	public static int get_Travel_Booking_No_Of_Person(int row) throws Exception {
		int Travel_Booking_No_Of_Person = 0;
		Travel_Booking_No_Of_Person = (int) Travel_Help_Desk_Add_New_Recs.getRow( 3 + row).getCell(NoOfpersonCell).getNumericCellValue();
		return Travel_Booking_No_Of_Person;
	}

	public static String get_Travel_Booking_Remarks(int row) throws Exception {
		String Travel_Booking_Remarks = null;
		Travel_Booking_Remarks = Travel_Help_Desk_Add_New_Recs.getRow( 3 + row).getCell(BookingRemarksCell).getStringCellValue();
		return Travel_Booking_Remarks;
	}

	public static boolean get_Travel_Booking_HotelEarly_CheckIn(int row) throws Exception {
		boolean Travel_Booking_HotelEarly_CheckIn = false;
		Travel_Booking_HotelEarly_CheckIn = Travel_Help_Desk_Add_New_Recs.getRow( 3 + row).getCell(HotelEarlyCheckInCell).getBooleanCellValue();
		return Travel_Booking_HotelEarly_CheckIn;
	}

	public static LocalDateTime get_Travel_Booking_HotelEarly_CheckIn_Time(int row) throws Exception {
		LocalDateTime Travel_Booking_HotelEarly_CheckIn_Time = null;
		Travel_Booking_HotelEarly_CheckIn_Time = Travel_Help_Desk_Add_New_Recs.getRow( 3 + row).getCell(HotelEarlyCheckInTimeCell).getLocalDateTimeCellValue();
		return Travel_Booking_HotelEarly_CheckIn_Time;
	}

	public static boolean get_Travel_Booking_HotelEarly_CheckOut(int row) throws Exception {
		boolean Travel_Booking_HotelEarly_CheckOut = false;
		Travel_Booking_HotelEarly_CheckOut = Travel_Help_Desk_Add_New_Recs.getRow( 3 + row).getCell(HotelEarlyCheckOutCell).getBooleanCellValue();
		return Travel_Booking_HotelEarly_CheckOut;
	}

	public static LocalDateTime get_Travel_Booking_HotelEarly_CheckOut_Time(int row) throws Exception {
		LocalDateTime Travel_Booking_HotelEarly_CheckOut_Time = null;
		Travel_Booking_HotelEarly_CheckOut_Time = Travel_Help_Desk_Add_New_Recs.getRow( 3 + row).getCell(HotelEarlyCheckOutTimeCell).getLocalDateTimeCellValue();
		return Travel_Booking_HotelEarly_CheckOut_Time;
	}

	public static double get_Travel_Help_desk_Booking_Approval_Amount(int row) throws Exception {
		double Travel_Help_desk_Approval_Amount = 0;
		Travel_Help_desk_Approval_Amount = Travel_Help_Desk_Add_New_Recs.getRow( 3 + row).getCell(Travel_Help_desk_Approval_Amount_Cell).getNumericCellValue();
		return Travel_Help_desk_Approval_Amount;
	}

	public static boolean get_Travel_Help_desk_Self_Book(int row) throws Exception {
		boolean Travel_Help_desk_Self_Book = false;
		Travel_Help_desk_Self_Book = Travel_Help_Desk_Add_New_Recs.getRow( 3 + row).getCell(Travel_Help_desk_Self_Book_Cell).getBooleanCellValue();
		return Travel_Help_desk_Self_Book;
	}

	public static String get_Travel_Help_desk_Vendor_Name(int row) throws Exception {
		String Travel_Help_desk_Vendor_Name = null;
		Travel_Help_desk_Vendor_Name = Travel_Help_Desk_Add_New_Recs.getRow(3 + row).getCell(Travel_Help_desk_Vendor_Name_Cell).getStringCellValue();
		return Travel_Help_desk_Vendor_Name;
	}

	public static boolean get_Travel_Help_desk_No_Attachment(int row) throws Exception {
		boolean No_Attachment = false;
		No_Attachment = Travel_Help_Desk_Add_New_Recs.getRow( 3 + row).getCell(Travel_Help_desk_No_Attachment_Cell).getBooleanCellValue();
		return No_Attachment;
	}










}
