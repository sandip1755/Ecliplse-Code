package CommonClasses;



import java.time.LocalDateTime;
import java.util.Date;

import org.apache.poi.ss.usermodel.Sheet;

import BaseSetup.DriverSetup;

public class Travel_Application_Data {

	static TravelExcelFIleHandler ex = new TravelExcelFIleHandler();
	static Sheet Travel_Application_Details = ex.TravelApplicationGetSheet("Travel_Application");
	static Sheet Application_User_Details = ex.TravelApplicationGetSheet("Application_User_Details");
	static Sheet Admin_Settings_Data = ex.TravelAdminGetSheet("Admin_Settings_Data");
	static Sheet Travel_Mode_Name = ex.TravelAdminGetSheet("Travel_Mode_Name");
	static DriverSetup ds = new DriverSetup();


	////////////////////Approvals Details
	public static String get_Travel_Advance_Approver_Login_ID() throws Exception {
		String Travel_Expenses_Amount = null;
		Travel_Expenses_Amount = Application_User_Details.getRow(7).getCell(6).getStringCellValue(); 
		return Travel_Expenses_Amount;
	}

	public static String get_Travel_Help_Desk_Approver_Login_ID() throws Exception {
		String Travel_Help_Desk_Approval = null;
		Travel_Help_Desk_Approval = Application_User_Details.getRow(7).getCell(8).getStringCellValue(); 
		return Travel_Help_Desk_Approval;
	}

	public static String get_Travel_Advance_Approval() throws Exception {
		String Travel_Expenses_Amount = null;
		Travel_Expenses_Amount = Application_User_Details.getRow(8).getCell(6).getStringCellValue(); 
		return Travel_Expenses_Amount;
	}

	public static String get_Travel_Help_Desk_Approval() throws Exception {
		String Travel_Help_Desk_Approval = null;
		Travel_Help_Desk_Approval = Application_User_Details.getRow(8).getCell(8).getStringCellValue(); 
		return Travel_Help_Desk_Approval;
	}

	public static String get_Admin_Travel_Application_Approval() throws Exception {
		String Travel_Help_Desk_Approval = null;
		Travel_Help_Desk_Approval = Application_User_Details.getRow(4).getCell(4).getStringCellValue(); 
		return Travel_Help_Desk_Approval;
	}
	
	public static String get_ESS_Travel_Application_Approval(int Approver_Level) throws Exception {
		String Travel_Help_Desk_Approval = null;
		Travel_Help_Desk_Approval = Application_User_Details.getRow(8 + Approver_Level).getCell(4).getStringCellValue(); 
		return Travel_Help_Desk_Approval;
	}



	////////////////////General Application Details
	public static String get_Travel_Application_URL() throws Exception {
		String Travel_Application_URL = null;
		Travel_Application_URL = Admin_Settings_Data.getRow(0).getCell(1).getStringCellValue(); // Column 0
		return Travel_Application_URL;
	}

	public static String get_Travel_Applicant_LoginID() throws Exception {
		String Travel_Applicant_LoginID = null;
		Travel_Applicant_LoginID = Application_User_Details.getRow(1).getCell(1).getStringCellValue(); // Column 1
		return Travel_Applicant_LoginID;
	}

	public static String get_Travel_Admin_LoginID() throws Exception {
		String Travel_Admin_LoginID = null;
		Travel_Admin_LoginID = Admin_Settings_Data.getRow(1).getCell(1).getStringCellValue(); // Column 1
		return Travel_Admin_LoginID;
	}

	public static boolean get_Masters_Data_Applicant_Data() throws Exception {
		boolean get_Masters_Data_Applicant_Data = false;
		get_Masters_Data_Applicant_Data = Application_User_Details.getRow(0).getCell(1).getBooleanCellValue(); // Column 0
		return get_Masters_Data_Applicant_Data;
	}

	public static String get_Travel_Approver_Login_ID(int ApproverLevel) throws Exception {
		String Travel_Approver_Login_ID =null;
		Travel_Approver_Login_ID = Application_User_Details.getRow(8+ApproverLevel).getCell(1).getStringCellValue();
		return Travel_Approver_Login_ID;
	}

	public static String get_Travel_Application_ID() throws Exception {
		String Travel_Application_ID =null;
		Travel_Application_ID = Application_User_Details.getRow(6).getCell(1).getStringCellValue();
		return Travel_Application_ID;
	}

	public static String get_Travel_Approval_Leave_Type(int ApproverLevel) throws Exception {
		String Travel_Approval_Leave_Type =null;
		Travel_Approval_Leave_Type = Application_User_Details.getRow(8+ApproverLevel).getCell(3).getStringCellValue();
		return Travel_Approval_Leave_Type;
	}

	public static Date get_Today_Date() throws Exception {
		Date Travel_Approval_Leave_Type =null;
		Travel_Approval_Leave_Type = Application_User_Details.getRow(2).getCell(1).getDateCellValue();
		return Travel_Approval_Leave_Type;
	}

	public static Date get_Last_Travel_Date() throws Exception {
		int total_Records = get_Total_Travel_Application_Records();
		Date Last_Travel_Date =null;
		Last_Travel_Date = Travel_Application_Details.getRow(2+total_Records).getCell(14).getDateCellValue();
		return Last_Travel_Date;
	}
	
	public static String get_Docuement_Recived_Status() throws Exception {
		String Docuement_Recived_Status = null;
		Docuement_Recived_Status = Application_User_Details.getRow(7).getCell(1).getStringCellValue();
		return Docuement_Recived_Status;
	}

	public static int get_Total_Travel_Approvers_count() throws Exception {
		int TotalApprovers =0;
		TotalApprovers =(int) Application_User_Details.getRow(8).getCell(2).getNumericCellValue();
		return TotalApprovers;
	}


	///////////////////writing Application Details 

	public static void put_Travel_Application_ID(String TravelApplicationID) throws Exception {
		Application_User_Details.getRow(6).createCell(1).setCellValue(TravelApplicationID);
		ex.TravelApplicationFileWrite();
	}

	public static void put_Total_Approvers_Count(int totalApprovers) throws Exception {
		Application_User_Details.getRow(8).createCell(2).setCellValue(totalApprovers);
		ex.TravelApplicationFileWrite();
	}

	public static void put_Approver_ID(int ApproverLevel,String ApproverID) throws Exception {
		Application_User_Details.getRow(8+ApproverLevel).createCell(1).setCellValue(ApproverID);
		ex.TravelApplicationFileWrite();
	}

	public static void put_Docuement_Recived_Status(String Status) throws Exception {
		Application_User_Details.getRow(7).createCell(1).setCellValue(Status);
		ex.TravelApplicationFileWrite();
	}



	// Getting Application Details and Expense Details	

	////////////////////Application Details


	private final static int Country_Cell = 1;
	private final static int From_To_Place_Cell = 2;
	private final static int From_State_Cell = 3;
	private final static int From_City_Cell = 4;
	private final static int To_State_Cell = 5;
	private final static int To_City_Cell = 6;
	private final static int Reason_Cell = 7;
	private final static int Project_Cell = 8;		
	private final static int Purpose_Cell = 9;
	private final static int Instruct_By_Cell=10;
	private final static int From_Departure_Date_Cell = 11;
	private final static int Period_Cell = 12;
	private final static int Remarks_Cell = 13;
	private final static int To_Date_Cell = 14;

	public static int get_Total_Travel_Application_Records() throws Exception {
		int Travel_Application_Period = 0;
		Travel_Application_Period = (int)Travel_Application_Details.getRow(1).getCell(1).getNumericCellValue(); // Column 13
		return Travel_Application_Period;
	}

	public static String get_Travel_Application_Country(int row) throws Exception {
		String Travel_Application_Country = null;
		Travel_Application_Country = Travel_Application_Details.getRow(2 + row).getCell(Country_Cell).getStringCellValue(); // Column 2
		return Travel_Application_Country;
	}

	public static String get_Travel_Application_SO_No__FromToPlace(int row) throws Exception {
		String Travel_Application_SO_No = null;
		Travel_Application_SO_No = Travel_Application_Details.getRow(2 + row).getCell(From_To_Place_Cell).getStringCellValue(); // Column 3
		return Travel_Application_SO_No;
	}

	public static String get_Travel_Application_From_State(int row) throws Exception {
		String Travel_Application_From_State = null;
		Travel_Application_From_State = Travel_Application_Details.getRow(2 + row).getCell(From_State_Cell).getStringCellValue(); // Column 4
		return Travel_Application_From_State;
	}

	public static String get_Travel_Application_From_City(int row) throws Exception {
		String Travel_Application_From_City = null;
		Travel_Application_From_City = Travel_Application_Details.getRow(2 + row).getCell(From_City_Cell).getStringCellValue(); // Column 5
		return Travel_Application_From_City;
	}

	public static String get_Travel_Application_To_State(int row) throws Exception {
		String Travel_Application_To_State = null;
		Travel_Application_To_State = Travel_Application_Details.getRow(2 + row).getCell(To_State_Cell).getStringCellValue(); // Column 6
		return Travel_Application_To_State;
	}

	public static String get_Travel_Application_To_City(int row) throws Exception {
		String Travel_Application_To_City = null;
		Travel_Application_To_City = Travel_Application_Details.getRow(2 + row).getCell(To_City_Cell).getStringCellValue(); // Column 7
		return Travel_Application_To_City;
	}

	public static String get_Travel_Application_Reason(int row) throws Exception {
		String Travel_Application_Reason = null;
		Travel_Application_Reason = Travel_Application_Details.getRow(2 + row).getCell(Reason_Cell).getStringCellValue(); // Column 8
		return Travel_Application_Reason;
	}

	public static String get_Travel_Application_Project(int row) throws Exception {
		String Travel_Application_Project = null;
		Travel_Application_Project = Travel_Application_Details.getRow(2 + row).getCell(Project_Cell).getStringCellValue(); // Column 9
		return Travel_Application_Project;
	}

	public static String get_Travel_Application_Purpose_Company(int row) throws Exception {
		String Travel_Application_Purpose = null;
		Travel_Application_Purpose = Travel_Application_Details.getRow(2 + row).getCell(Purpose_Cell).getStringCellValue(); // Column 10
		return Travel_Application_Purpose;
	}

	public static String get_Travel_Application_Instruct_By(int row) throws Exception {
		String Travel_Application_Instruct_By = null;
		Travel_Application_Instruct_By = Travel_Application_Details.getRow(2 + row).getCell(Instruct_By_Cell).getStringCellValue(); // Column 11
		return Travel_Application_Instruct_By;
	}

	public static Date get_Travel_Application_From_Departure_Date(int row) throws Exception {
		Date Travel_Application_Departure_Date = null;
		Travel_Application_Departure_Date = Travel_Application_Details.getRow(2 + row).getCell(From_Departure_Date_Cell).getDateCellValue(); // Column 12
		return Travel_Application_Departure_Date;
	}

	public static double get_Travel_Application_Period(int row) throws Exception {
		double Travel_Application_Period = 0;
		Travel_Application_Period = Travel_Application_Details.getRow(2 + row).getCell(Period_Cell).getNumericCellValue(); // Column 13
		return Travel_Application_Period;
	}

	public static String get_Travel_Application_Remarks(int row) throws Exception {
		String Travel_Application_Remarks = null;
		Travel_Application_Remarks = Travel_Application_Details.getRow(2 + row).getCell(Remarks_Cell).getStringCellValue(); // Column 14
		return Travel_Application_Remarks;
	}

	public static Date get_Travel_Application_To_Date(int row) throws Exception {
		Date Travel_Application_To_Date = null;
		Travel_Application_To_Date = Travel_Application_Details.getRow(2 + row).getCell(To_Date_Cell).getDateCellValue(); // Column 15
		return Travel_Application_To_Date;
	}

	////////////////////Advance Details  


	public static int get_Total_Travel_Advance_Records() throws Exception {
		int Travel_Application_Period = 0;
		Travel_Application_Period = (int)Travel_Application_Details.getRow(1).getCell(18).getNumericCellValue(); // Column 13
		return Travel_Application_Period;
	}

	public static String get_Travel_Advance_Type(int row) throws Exception {
		String Travel_Expenses_Type = null;
		Travel_Expenses_Type = Travel_Application_Details.getRow(2 + row).getCell(17).getStringCellValue(); // Column 12
		return Travel_Expenses_Type;
	}

	public static int get_Travel_Advance_Amount(int row) throws Exception {
		int Travel_Expenses_Amount = 0;
		Travel_Expenses_Amount = (int)Travel_Application_Details.getRow(2 + row).getCell(18).getNumericCellValue(); // Column 13
		return Travel_Expenses_Amount;
	}

	public static String get_Travel_Advance_Description(int row) throws Exception {
		String Travel_Application_Remarks = null;
		Travel_Application_Remarks = Travel_Application_Details.getRow(2 + row).getCell(19).getStringCellValue(); // Column 14
		return Travel_Application_Remarks;
	}

	public static double get_Travel_Advance_Approval_Amount(int row) throws Exception {
		double Travel_Expenses_Amount = 0;
		Travel_Expenses_Amount = Travel_Application_Details.getRow(2 + row).getCell(20).getNumericCellValue(); 
		return Travel_Expenses_Amount;
	}



	//////////////////// Booking Details 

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
	
	
	

	public static int get_Current_Travel_Booking_Record(int row) throws Exception {
		int Current_Travel_Booking_Record = 0;
		Current_Travel_Booking_Record = (int)Travel_Application_Details.getRow(15 + row).getCell(0).getNumericCellValue(); // Column 13
		return Current_Travel_Booking_Record;
	}

	public static int get_Total_Travel_Booking_Records() throws Exception {
		int Travel_Application_Period = 0;
		Travel_Application_Period = (int)Travel_Application_Details.getRow(14).getCell(1).getNumericCellValue(); // Column 13
		return Travel_Application_Period;
	}

	public static int get_Travel_Booking_SNo_Map(int row) throws Exception {
		int Travel_Booking_SNo_Map = 1;
		Travel_Booking_SNo_Map = (int)Travel_Application_Details.getRow(15 + row).getCell(Travel_SNo_MapCell).getNumericCellValue();
		return Travel_Booking_SNo_Map;
	}

	public static String get_Travel_Booking_Mode(int row) throws Exception {
		String Travel_Booking_Mode = null;
		Travel_Booking_Mode = Travel_Application_Details.getRow(15 + row).getCell(ModeCell).getStringCellValue();
		return Travel_Booking_Mode;
	}

	public static String get_Travel_Booking_Outer_Description(int row) throws Exception {
		String Travel_Booking_Outer_Description = null;
		Travel_Booking_Outer_Description = Travel_Application_Details.getRow(15 + row).getCell(Outer_DescriptionCell).getStringCellValue();
		return Travel_Booking_Outer_Description;
	}

	public static boolean get_Travel_Booking_Availability(int row) throws Exception {
		boolean Travel_Booking_Availability = false;
		Travel_Booking_Availability = Travel_Application_Details.getRow(15 + row).getCell(Booking_Details_AvailabilityCell).getBooleanCellValue();
		return Travel_Booking_Availability;
	}

	public static String get_Travel_Booking_From_Place_Hotel_City (int row) throws Exception {
		String Travel_Booking_From_Place = null;
		Travel_Booking_From_Place = Travel_Application_Details.getRow(15 + row).getCell(FromPlace_HotelCityCell).getStringCellValue();
		return Travel_Booking_From_Place;
	}

	public static String get_Travel_Booking_To_Place_Hotel_Name(int row) throws Exception {
		String Travel_Booking_To_Place = null;
		Travel_Booking_To_Place = Travel_Application_Details.getRow(15 + row).getCell(ToPlace_HotelNameCell).getStringCellValue();
		return Travel_Booking_To_Place;
	}

	public static Date get_Travel_Booking_BookingDate_DepartureDate_HotelCheckInDate(int row) throws Exception {
		Date Travel_Booking_Booking_Date = null;
		Travel_Booking_Booking_Date = Travel_Application_Details.getRow(15 + row).getCell(BookingDate_DepartureDate_HotelCheckInDateCell).getDateCellValue();
		return Travel_Booking_Booking_Date;
	}

	public static Date get_Travel_Booking_Hotel_Checkout_Date(int row) throws Exception {
		Date Travel_Booking_Checkout_Date = null;
		Travel_Booking_Checkout_Date = Travel_Application_Details.getRow(15 + row).getCell(HotelCheckOutDateCell).getDateCellValue();
		return Travel_Booking_Checkout_Date;
	}

	public static String get_Travel_Booking_PickUpAddress_BusName_TrainName_AirlineName_BillNo(int row) throws Exception {
		String Travel_Booking_PickUp_Address = null;
		Travel_Booking_PickUp_Address = Travel_Application_Details.getRow(15 + row).getCell(PickUpAddress_BusName_TrainName_AirlineName_BillNoCell).getStringCellValue();
		return Travel_Booking_PickUp_Address;
	}

	public static String get_Travel_Booking_DropAddress_BusNo_TrainNo_Description(int row) throws Exception {
		String Travel_Booking_Drop_Address = null;
		Travel_Booking_Drop_Address = Travel_Application_Details.getRow(15 + row).getCell(DropAddress_BusNo_TrainNo_DescriptionCell).getStringCellValue();
		return Travel_Booking_Drop_Address;
	}

	public static int get_Travel_Booking_No_Of_Person(int row) throws Exception {
		int Travel_Booking_No_Of_Person = 0;
		Travel_Booking_No_Of_Person = (int) Travel_Application_Details.getRow(15 + row).getCell(NoOfpersonCell).getNumericCellValue();
		return Travel_Booking_No_Of_Person;
	}

	public static String get_Travel_Booking_Remarks(int row) throws Exception {
		String Travel_Booking_Remarks = null;
		Travel_Booking_Remarks = Travel_Application_Details.getRow(15 + row).getCell(BookingRemarksCell).getStringCellValue();
		return Travel_Booking_Remarks;
	}

	public static boolean get_Travel_Booking_HotelEarly_CheckIn(int row) throws Exception {
		boolean Travel_Booking_HotelEarly_CheckIn = false;
		Travel_Booking_HotelEarly_CheckIn = Travel_Application_Details.getRow(15 + row).getCell(HotelEarlyCheckInCell).getBooleanCellValue();
		return Travel_Booking_HotelEarly_CheckIn;
	}

	public static LocalDateTime get_Travel_Booking_HotelEarly_CheckIn_Time(int row) throws Exception {
		LocalDateTime Travel_Booking_HotelEarly_CheckIn_Time = null;
		Travel_Booking_HotelEarly_CheckIn_Time = Travel_Application_Details.getRow(15 + row).getCell(HotelEarlyCheckInTimeCell).getLocalDateTimeCellValue();
		return Travel_Booking_HotelEarly_CheckIn_Time;
	}

	public static boolean get_Travel_Booking_HotelEarly_CheckOut(int row) throws Exception {
		boolean Travel_Booking_HotelEarly_CheckOut = false;
		Travel_Booking_HotelEarly_CheckOut = Travel_Application_Details.getRow(15 + row).getCell(HotelEarlyCheckOutCell).getBooleanCellValue();
		return Travel_Booking_HotelEarly_CheckOut;
	}

	public static LocalDateTime get_Travel_Booking_HotelEarly_CheckOut_Time(int row) throws Exception {
		LocalDateTime Travel_Booking_HotelEarly_CheckOut_Time = null;
		Travel_Booking_HotelEarly_CheckOut_Time = Travel_Application_Details.getRow(15 + row).getCell(HotelEarlyCheckOutTimeCell).getLocalDateTimeCellValue();
		return Travel_Booking_HotelEarly_CheckOut_Time;
	}

	public static double get_Travel_Help_desk_Booking_Approval_Amount(int row) throws Exception {
		double Travel_Help_desk_Approval_Amount = 0;
		Travel_Help_desk_Approval_Amount = Travel_Application_Details.getRow(15 + row).getCell(Travel_Help_desk_Approval_Amount_Cell).getNumericCellValue();
		return Travel_Help_desk_Approval_Amount;
	}

	public static boolean get_Travel_Help_desk_Self_Book(int row) throws Exception {
		boolean Travel_Help_desk_Self_Book = false;
		Travel_Help_desk_Self_Book = Travel_Application_Details.getRow(15 + row).getCell(Travel_Help_desk_Self_Book_Cell).getBooleanCellValue();
		return Travel_Help_desk_Self_Book;
	}

	public static String get_Travel_Help_desk_Vendor_Name(int row) throws Exception {
		String Travel_Help_desk_Vendor_Name = null;
		Travel_Help_desk_Vendor_Name = Travel_Application_Details.getRow(15 + row).getCell(Travel_Help_desk_Vendor_Name_Cell).getStringCellValue();
		return Travel_Help_desk_Vendor_Name;
	}

	public static boolean get_Travel_Help_desk_No_Attachment(int row) throws Exception {
		boolean No_Attachment = false;
		No_Attachment = Travel_Application_Details.getRow( 15 + row).getCell(Travel_Help_desk_No_Attachment_Cell).getBooleanCellValue();
		return No_Attachment;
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


	public static String get_Business_Appointment_Agenda_Planned() throws Exception {
		String Travel_Booking_HotelEarly_CheckOut_Time = null;
		Travel_Booking_HotelEarly_CheckOut_Time = Travel_Application_Details.getRow(9).getCell(18).getStringCellValue();
		return Travel_Booking_HotelEarly_CheckOut_Time;
	}


	public static String get_Tour_Appointment_Agenda_Planned() throws Exception {
		String Travel_Booking_HotelEarly_CheckOut_Time = null;
		Travel_Booking_HotelEarly_CheckOut_Time = Travel_Application_Details.getRow(9).getCell(19).getStringCellValue();
		return Travel_Booking_HotelEarly_CheckOut_Time;
	}

	////////////////////Travel Modes Details

	public static int get_totalTravelModes() throws Exception {
		int totalTravelModes = 0;
		totalTravelModes = Travel_Mode_Name.getLastRowNum();
		return totalTravelModes;
	}

	public static String get_TravelMode(int row) throws Exception {
		String TravelMode = null;
		TravelMode = Travel_Mode_Name.getRow(row).getCell(0).getStringCellValue();	
		return TravelMode;
	}

	public static String get_TravelModeType(int row) throws Exception {
		String TravelMode = null;
		TravelMode = Travel_Mode_Name.getRow(row).getCell(2).getStringCellValue();	
		return TravelMode;
	}





}
