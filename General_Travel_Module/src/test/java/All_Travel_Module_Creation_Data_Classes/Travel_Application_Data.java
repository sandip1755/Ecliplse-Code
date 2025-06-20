package All_Travel_Module_Creation_Data_Classes;



import java.time.LocalDateTime;
import java.util.Date;

import org.apache.poi.ss.usermodel.Sheet;

import BaseSetup.DriverSetup;
import CommonClasses.TravelExcelFIleHandler;

public class Travel_Application_Data {

	static TravelExcelFIleHandler ex = new TravelExcelFIleHandler();
	static Sheet Travel_Application_Details = ex.TravelApplicationGetSheet("Travel_Application");
	static Sheet Application_User_Details = ex.TravelApplicationGetSheet("Application_User_Details");
	static Sheet Admin_Settings_Data = ex.TravelAdminGetSheet("Admin_Settings_Data");
	static Sheet Travel_Mode_Name = ex.TravelAdminGetSheet("Travel_Mode_Name");
	static Sheet Travel_Help_Desk_Add_New_Recs = ex.TravelApplicationGetSheet("Travel_Help_Desk_Add_New_Recs");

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
		String Travel_Approval = null;
		Travel_Approval = Application_User_Details.getRow(9).getCell(4).getStringCellValue(); 
		return Travel_Approval;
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
		int total_Records = TravelApplicationDetails.get_Total_Travel_Application_Records();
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
	public static class TravelApplicationDetails{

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
			String Travel_Application_Project = "";
			try {
				Travel_Application_Project = Travel_Application_Details.getRow(2 + row).getCell(Project_Cell).getStringCellValue(); // Column 9
			} catch (Exception e) {			}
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

	}

	////////////////////Advance Details  
	public static class TravelAdvanceDetails{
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
	}


	//////////////////// Booking Details 
	public static class TravelBookingDetails{


		private static int Travel_SNo_Cell = 0;
		private static int Mode_Cell = 1;
		private static int From_Date_Cell = 2;
		private static int To_Date_Cell = 3;
		private static int From_Time_Cell = 4;
		private static int To_Time_Cell = 5;
		private static int Outer_Description_Cell = 6;
		private static int Amount_Cell = 7;
		private static int Self_Pay_Cell = 8;
		private static int Booking_Details_Add_Cell = 9;
		private static int From_Place__Hotel_City_Cell = 10;
		private static int To_Place__Hotel_Name_Cell = 11;
		private static int Booking_Date__Hotel_Date_Cell = 12;
		private static int PickUp_Time_Cell = 13;
		private static int Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Cell = 14;
		private static int Bus_No__Train_No____Description___Flight_No__Auto_No_Cell = 15;
		private static int No_of_person_Cell = 16;
		private static int Description_Cell = 17;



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

		public static int get_Travel_Booking_SNo(int row) throws Exception {
			int Travel_Booking_SNo_Map = 1;
			Travel_Booking_SNo_Map = (int)Travel_Application_Details.getRow(15 + row).getCell(Travel_SNo_Cell).getNumericCellValue();
			return Travel_Booking_SNo_Map;
		}

		public static String get_Travel_Booking_Mode(int row) throws Exception {
			String Travel_Booking_Mode = null;
			Travel_Booking_Mode = Travel_Application_Details.getRow(15 + row).getCell(Mode_Cell).getStringCellValue();
			return Travel_Booking_Mode;
		}

		public static String get_Travel_Booking_From_Date(int row) throws Exception {
			String data = null;
			data = Travel_Application_Details.getRow(15 + row).getCell(From_Date_Cell).getStringCellValue();
			return data;
		}

		public static String get_Travel_Booking_To_Date(int row) throws Exception {
			String data = null;
			data = Travel_Application_Details.getRow(15 + row).getCell(To_Date_Cell).getStringCellValue();
			return data;
		}

		public static LocalDateTime get_Travel_Booking_From_Time(int row) throws Exception {
			LocalDateTime data = null;
			data = Travel_Application_Details.getRow(15 + row).getCell(From_Time_Cell).getLocalDateTimeCellValue();
			return data;
		}

		public static LocalDateTime get_Travel_Booking_To_Time(int row) throws Exception {
			LocalDateTime data = null;
			data = Travel_Application_Details.getRow(15 + row).getCell(To_Time_Cell).getLocalDateTimeCellValue();
			return data;
		}

		public static String get_Travel_Booking_Outer_Description(int row) throws Exception {
			String data = null;
			data = Travel_Application_Details.getRow(15 + row).getCell(Outer_Description_Cell).getStringCellValue();
			return data;
		}

		public static double get_Travel_Booking_Amount(int row) throws Exception {
			double data = 0;
			data = Travel_Application_Details.getRow(15 + row).getCell(Amount_Cell).getNumericCellValue();
			return data;
		}

		public static boolean get_Travel_Booking_Self_Pay(int row) throws Exception {
			boolean data = false;
			data = Travel_Application_Details.getRow(15 + row).getCell(Self_Pay_Cell).getBooleanCellValue();
			return data;
		}	

		public static boolean get_Travel_Booking_Booking_Details_Add(int row) throws Exception {
			boolean data = false;
			data = Travel_Application_Details.getRow(15 + row).getCell(Booking_Details_Add_Cell).getBooleanCellValue();
			return data;
		}	

		public static String get_Travel_Booking_From_Place__Hotel_City(int row) throws Exception {
			String data = null;
			data = Travel_Application_Details.getRow(15 + row).getCell(From_Place__Hotel_City_Cell).getStringCellValue();
			return data;
		}	

		public static String get_Travel_Booking_To_Place__Hotel_Name(int row) throws Exception {
			String data = null;
			data = Travel_Application_Details.getRow(15 + row).getCell(To_Place__Hotel_Name_Cell).getStringCellValue();
			return data;
		}	

		public static Date get_Travel_Booking_Booking_Date__Hotel_Date(int row) throws Exception {
			Date data = null;
			data = Travel_Application_Details.getRow(15 + row).getCell(Booking_Date__Hotel_Date_Cell).getDateCellValue();
			return data;
		}	

		public static LocalDateTime get_Travel_Booking_PickUp_Time(int row) throws Exception {
			LocalDateTime data = null;
			data = Travel_Application_Details.getRow(15 + row).getCell(PickUp_Time_Cell).getLocalDateTimeCellValue();
			return data;
		}

		public static String get_Travel_Booking_Bus_Route_Name__Train_Name__Airline_Name__Bill_No(int row) throws Exception {
			String data = null;
			data = Travel_Application_Details.getRow(15 + row).getCell(Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Cell).getStringCellValue();
			return data;
		}

		public static String get_Travel_Booking_Bus_No__Train_No__Flight_No__Auto_No(int row) throws Exception {
			String data = null;
			data = Travel_Application_Details.getRow(15 + row).getCell(Bus_No__Train_No____Description___Flight_No__Auto_No_Cell).getStringCellValue();
			return data;
		}

		public static int get_Travel_Booking_No_of_person(int row) throws Exception {
			int data = 0;
			data = (int)Travel_Application_Details.getRow(15 + row).getCell(No_of_person_Cell).getNumericCellValue();
			return data;
		}

		public static String get_Travel_Booking_Description(int row) throws Exception {
			String data = null;
			data = Travel_Application_Details.getRow(15 + row).getCell(Description_Cell).getStringCellValue();
			return data;
		}	


	}


	////////////////////Agenda Details
	public static class TravelAgendaDetails{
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

	}

	//////////////////// Help Desk Uploading Booking Details 
	public static class Travel_Help_Desk_Add_Records {
		private final static int UploadFileCell = 0;
		private final static int DescriptionCell = 1;

		
		public static int get_Total_Travel_Booking_Records() throws Exception {
			int get_Total_Travel_Booking_Records = 0;
			get_Total_Travel_Booking_Records =(int) Travel_Help_Desk_Add_New_Recs.getRow(2).getCell(1).getNumericCellValue();
			return get_Total_Travel_Booking_Records;
		}

		
		public static boolean get_Travel_Help_desk_Upload_File(int row) throws Exception {
			boolean get_Travel_Help_desk_Upload_File = false;
			get_Travel_Help_desk_Upload_File = Travel_Help_Desk_Add_New_Recs.getRow( 3 + row).getCell(UploadFileCell).getBooleanCellValue();
			return get_Travel_Help_desk_Upload_File;
		}

		public static String get_Travel_Help_desk_File_Description(int row) throws Exception {
			String get_Travel_Help_desk_File_Description = null;
			get_Travel_Help_desk_File_Description = Travel_Help_Desk_Add_New_Recs.getRow(3 + row).getCell(DescriptionCell).getStringCellValue();
			return get_Travel_Help_desk_File_Description;
		}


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
