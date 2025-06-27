package All_Travel_Module_Creation_Data_Classes;



import java.time.LocalDateTime;
import java.util.Date;

import org.apache.poi.ss.usermodel.Sheet;

import BaseSetup.DriverSetup;
import CommonClasses.TravelExcelFIleHandler;

public class Travel_Settlement_Application_Data {

	static TravelExcelFIleHandler ex = new TravelExcelFIleHandler();
	static Sheet Travel_Settlement_Application_Details = ex.TravelSettlementGetSheet("Travel_Settlement_Application");
	static Sheet SettlementApplication_User_Data = ex.TravelSettlementGetSheet("SettlementApplication_User_Data");
	static Sheet Expense_Type_Master = ex.TravelAdminGetSheet("Expense Type Master");
	static Sheet Travel_Settlement_Booking_Data = ex.TravelSettlementGetSheet("Travel_Settlement_Booking_Data");
	static Sheet Total_City_LIst = ex.TravelAdminGetSheet("Total_City_LIst");
	
	
	static DriverSetup ds = new DriverSetup();


	// Writing Application Details and Expense Details	

	public static void put_Settlement_Total_Self_Paid_Amount(double amount) throws Exception {
		Travel_Settlement_Application_Details.getRow(0).createCell(1).setCellValue(amount);
		ex.TravelSettlementFileWrite();
	}

	public static void put_Settlement_Company_Paid_Amount(double amount) throws Exception {
		Travel_Settlement_Application_Details.getRow(1).getCell(1).setCellValue(amount);
		ex.TravelSettlementFileWrite();
	}

	public static void put_Settlement_TRC_Voucher_No(String voucherNo) throws Exception {
		Travel_Settlement_Application_Details.getRow(2).getCell(1).setCellValue(voucherNo);
		ex.TravelSettlementFileWrite();
	}

	public static void put_Travel_Application_ID(String TravelApplicationID) throws Exception {
		Travel_Settlement_Application_Details.getRow(3).createCell(1).setCellValue(TravelApplicationID);
		ex.TravelSettlementFileWrite();
	}

	public static void put_Approved_Travel_Advance_Expense_Amount (double approverd_Advance_Amount) throws Exception {
		SettlementApplication_User_Data.getRow(6).createCell(1).setCellValue(approverd_Advance_Amount);
		ex.TravelSettlementFileWrite();

	}

	public static void put_Total_Travel_Settlement_Approvers_Count(int totalApprovers) throws Exception {
		SettlementApplication_User_Data.getRow(7).createCell(4).setCellValue(totalApprovers);
		ex.TravelSettlementFileWrite();
	}

	public static void put_Travel_Settlement_Approver_ID(int ApproverLevel,String ApproverID) throws Exception {
		SettlementApplication_User_Data.getRow(8+ApproverLevel).createCell(4).setCellValue(ApproverID);
		ex.TravelSettlementFileWrite();
	}

	public static void put_Travel_approverd_SelfPay_Yes_Amount (double approverd_SelfPay_Yes_Amount) throws Exception {
		Travel_Settlement_Application_Details.getRow(0).createCell(3).setCellValue(approverd_SelfPay_Yes_Amount);
		ex.TravelSettlementFileWrite();

	}

	public static void put_Travel_approverd_SelfPay_No_Amount (double approverd_SelfPay_No_Amount) throws Exception {
		Travel_Settlement_Application_Details.getRow(1).createCell(3).setCellValue(approverd_SelfPay_No_Amount);
		ex.TravelSettlementFileWrite();

	}

	public static void put_Travel_Settlement_Final_Level_Approval_Status(String Approval_Status) throws Exception {
		SettlementApplication_User_Data.getRow(0).createCell(3).setCellValue(Approval_Status);
		ex.TravelSettlementFileWrite();

	}

	public static void put_Travel_Settlement_Approval_Code(String Approval_Code) throws Exception {
		SettlementApplication_User_Data.getRow(1).createCell(3).setCellValue(Approval_Code);
		ex.TravelSettlementFileWrite();

	}

	public static void put_Travel_Approval_Code(String Approval_Code) throws Exception {
		SettlementApplication_User_Data.getRow(2).createCell(3).setCellValue(Approval_Code);
		ex.TravelSettlementFileWrite();

	}


	// Getting Application Details and Expense Details	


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

	public static double get_Approved_Travel_Advance_Expense_Amount () throws Exception {
		double Travel_Advance_Amount = 0;
		Travel_Advance_Amount = SettlementApplication_User_Data.getRow(6).getCell(1).getNumericCellValue();
		return Travel_Advance_Amount;
	}

	public static String get_Travel_Settlement_Application_Approval(int row) throws Exception {
		String Travel_Settlement_Application_Approval = null;
		Travel_Settlement_Application_Approval = SettlementApplication_User_Data.getRow(row + 8).getCell(5).getStringCellValue();
		return Travel_Settlement_Application_Approval;
	}

	public static boolean get_Settlement_Approve_As_Effect_In_Salary() throws Exception {
		boolean Approve_As_Effect_In_Salary = false;
		Approve_As_Effect_In_Salary = SettlementApplication_User_Data.getRow(0).getCell(1).getBooleanCellValue();
		return Approve_As_Effect_In_Salary;
	}

	public static boolean get_Settlement_Approve_As_Per_Limit() throws Exception {
		boolean Approve_As_Per_Limit = false;
		Approve_As_Per_Limit = SettlementApplication_User_Data.getRow(1).getCell(1).getBooleanCellValue();
		return Approve_As_Per_Limit;
	}

	public static int get_Total_Travel_Settlement_Approvers_Count() throws Exception {
		int TotalApprovers = 0;
		TotalApprovers =(int)SettlementApplication_User_Data.getRow(7).getCell(4).getNumericCellValue();
		return TotalApprovers;
	}

	public static String get_Travel_Settlement_Approval_Code() throws Exception {
		String Travel_Settlement_Approval_Code = null;
		Travel_Settlement_Approval_Code = SettlementApplication_User_Data.getRow(1).getCell(3).getStringCellValue();
		return Travel_Settlement_Approval_Code;

	}

	public static String get_Travel_Approval_Code() throws Exception {
		String Travel_Approval_Code = null;
		Travel_Approval_Code = SettlementApplication_User_Data.getRow(2).getCell(3).getStringCellValue();
		return Travel_Approval_Code;

	}

	public static double get_Travel_approverd_SelfPay_Yes_Amount () throws Exception {
		double Travel_approverd_SelfPay_Yes_Amount = 0;
		Travel_approverd_SelfPay_Yes_Amount = Travel_Settlement_Application_Details.getRow(0).getCell(3).getNumericCellValue();
		return Travel_approverd_SelfPay_Yes_Amount;
	}

	public static double get_Travel_approverd_SelfPay_No_Amount () throws Exception {
		double Travel_approverd_SelfPay_No_Amount = 0;
		Travel_approverd_SelfPay_No_Amount = Travel_Settlement_Application_Details.getRow(1).getCell(3).getNumericCellValue();
		return Travel_approverd_SelfPay_No_Amount;

	}


	///////////// Travel Settlement Expense Details
	///

	private final static int Expense_Type_ID_Cell = 0;
	private final static int Expense_Type_Cell = 1;
	private final static int City_Cell = 2;
	private final static int Travel_Mode_Avaialble_Cell = 3;
	private final static int For_Date_Cell = 4;
	private final static int From_Time_Cell = 5;
	private final static int To_Time_Cell = 6;
	private final static int Duration_Cell = 7;
	private final static int No_of_Days_Cell = 8;
	private final static int Expense_KM_Cell = 9;
	private final static int Expense_Amount_Cell = 10;
	private final static int Diff_Amount_Cell = 11;
	private final static int Self_Pay_Cell = 12;
	private final static int Comments_Cell = 13;
	private final static int Receipt_Missing_Cell = 14;
	private final static int Guest_Name_Available_Cell = 15;
	private final static int Other_Employee_Available_Cell = 16;
	private final static int Expense_Approval_Amount_Percentage_Cell = 17;
	private final static int GST_Add_Cell = 18;
	private final static int GST_No_Cell = 19;
	private final static int SGST_Amount_Cell = 20;
	private final static int CGST_Amount_Cell = 21;
	private final static int IGST_Amount_Cell = 22;
	private final static int Guest_Name_Cell = 23;
	private final static int Other_Employee_Cell = 24;
	private final static int Limit_Amount_Cell = 25;

	public static class GetTravel_Settlement_Details{

		public static int get_Settlement_Total_Expenses_Records() throws Exception {
			int Settlement_Total_Expense_Records = 0;
			Settlement_Total_Expense_Records = (int) Travel_Settlement_Application_Details.getRow(4).getCell(1).getNumericCellValue();
			return Settlement_Total_Expense_Records;
		}

		public static int get_Settlement_Expense_Type_ID(int row) throws Exception {
			int value = 0;
			value = (int)Travel_Settlement_Application_Details.getRow(5 + row).getCell(Expense_Type_ID_Cell).getNumericCellValue();
			return value;
		}

		public static String get_Settlement_Expense_Type(int row) throws Exception {
			String value = null;
			value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(Expense_Type_Cell).getStringCellValue();
			return value;
		}

		public static String get_Settlement_Expense_City(int row) throws Exception {
			String value = null;
			value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(City_Cell).getStringCellValue();
			return value;
		}

		public static boolean get_Settlement_Expense_Travel_Mode_Fill_Up(int row) throws Exception {
			boolean value = false;
			value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(Travel_Mode_Avaialble_Cell).getBooleanCellValue();
			return value;
		}

		public static String get_Settlement_Expense_For_Date(int row) throws Exception {
			String value = null;
			value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(For_Date_Cell).getStringCellValue();
			return value;
		}

		public static LocalDateTime get_Settlement_Expense_From_Time(int row) throws Exception {
			LocalDateTime value = null;
			value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(From_Time_Cell).getLocalDateTimeCellValue();
			return value;
		}

		public static LocalDateTime get_Settlement_Expense_To_Time(int row) throws Exception {
			LocalDateTime value = null;
			value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(To_Time_Cell).getLocalDateTimeCellValue();
			return value;
		}

		public static LocalDateTime get_Settlement_Expense_Duration(int row) throws Exception {
			LocalDateTime value = null;
			value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(Duration_Cell).getLocalDateTimeCellValue();
			return value;
		}

		public static double get_Settlement_Expense_No_of_Days(int row) throws Exception {
			double value = 0;
			value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(No_of_Days_Cell).getNumericCellValue();
			return value;
		}

		public static double get_Settlement_Expense_Expense_KM(int row) throws Exception {
			double value = 0;
			value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(Expense_KM_Cell).getNumericCellValue();
			return value;
		}

		public static double get_Settlement_Expense_Expense_Amount(int row) throws Exception {
			double value = 0;
			value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(Expense_Amount_Cell).getNumericCellValue();
			return value;
		}

		public static boolean get_Settlement_Expense_Self_Pay(int row) throws Exception {
			boolean value = false;
			value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(Self_Pay_Cell).getBooleanCellValue();
			return value;
		}

		public static String get_Settlement_Expense_Comments(int row) throws Exception {
			String value = null;
			value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(Comments_Cell).getStringCellValue();
			return value;
		}

		public static boolean get_Settlement_Expense_Receipt_Missing(int row) throws Exception {
			boolean value = false;
			value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(Receipt_Missing_Cell).getBooleanCellValue();
			return value;
		}

		public static boolean get_Settlement_Expense_Guest_Name_Available(int row) throws Exception {
			boolean value = false;
			value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(Guest_Name_Available_Cell).getBooleanCellValue();
			return value;
		}

		public static boolean get_Settlement_Expense_Other_Employee_Available(int row) throws Exception {
			boolean value = false;
			value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(Other_Employee_Available_Cell).getBooleanCellValue();
			return value;
		}

		public static double get_Settlement_Expense_Approval_Amount_Percentage(int row) throws Exception {
			double value = 0;
			value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(Expense_Approval_Amount_Percentage_Cell).getNumericCellValue();
			return value;
		}

		public static boolean get_Settlement_Expense_GST_Add(int row) throws Exception {
			boolean value = false;
			value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(GST_Add_Cell).getBooleanCellValue();
			return value;
		}

		public static String get_Settlement_Expense_GST_No(int row) throws Exception {
			String value = null;
			value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(GST_No_Cell).getStringCellValue();
			return value;
		}

		public static double get_Settlement_Expense_SGST_Amount(int row) throws Exception {
			double value = 0;
			value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(SGST_Amount_Cell).getNumericCellValue();
			return value;
		}

		public static double get_Settlement_Expense_CGST_Amount(int row) throws Exception {
			double value = 0;
			value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(CGST_Amount_Cell).getNumericCellValue();
			return value;
		}

		public static double get_Settlement_Expense_IGST_Amount(int row) throws Exception {
			double value = 0;
			value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(IGST_Amount_Cell).getNumericCellValue();
			return value;
		}

		public static String get_Settlement_Expense_Guest_Name(int row) throws Exception {
			String value = null;
			value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(Guest_Name_Cell).getStringCellValue();
			return value;
		}

		public static String get_Settlement_Expense_Other_Employee(int row) throws Exception {
			String value = null;
			value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(Other_Employee_Cell).getStringCellValue();
			return value;
		}

		public static double get_Settlement_Expense_Limit_Amount(int row) throws Exception {
			double value = 0;
			value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(Limit_Amount_Cell).getNumericCellValue();
			return value;
		}

		public static double get_Settlement_Expense_Diff_Amount(int row) throws Exception {
			double value = 0;
			value = Travel_Settlement_Application_Details.getRow(5 + row).getCell(Diff_Amount_Cell).getNumericCellValue();
			return value;
		}
		
		public static String Get_Settlement_Application_City_State(String City) {
			String City_State = null;
			int total_Cities = (int) Total_City_LIst.getRow(0).getCell(1).getNumericCellValue();
			
			for(int i=1;i<=total_Cities;i++) {
				String Actual_City = Total_City_LIst.getRow(i+1).getCell(0).getStringCellValue();
				if(Actual_City.equalsIgnoreCase(City)) {					
					City_State = Total_City_LIst.getRow(i+1).getCell(1).getStringCellValue();
					break;
				}			
			}
			return City_State;
		}
		
		public static String Get_Settlement_Application_City_Country(String City) {
			String City_Country = null;
			int total_Cities = (int) Total_City_LIst.getRow(0).getCell(1).getNumericCellValue();
			
			for(int i=1;i<=total_Cities;i++) {
				String Actual_City = Total_City_LIst.getRow(i+1).getCell(0).getStringCellValue();
				if(Actual_City.equalsIgnoreCase(City)) {					
					City_Country = Total_City_LIst.getRow(i+1).getCell(2).getStringCellValue();
					break;
				}			
			}
			return City_Country;
		}
		
		public static String Get_Settlement_Application_City_Categoty(String City) {
			String City_Categoty = null;
			int total_Cities = (int) Total_City_LIst.getRow(0).getCell(1).getNumericCellValue();
			
			for(int i=1;i<=total_Cities;i++) {
				String Actual_City = Total_City_LIst.getRow(i+1).getCell(0).getStringCellValue();
				if(Actual_City.equalsIgnoreCase(City)) {					
					City_Categoty = Total_City_LIst.getRow(i+1).getCell(3).getStringCellValue();
					break;
				}			
			}
			return City_Categoty;
		}
		
		public static String Get_Settlement_Application_City_Country_Categoty(String City) {
			String City_Country_Categoty = null;
			int total_Cities = (int) Total_City_LIst.getRow(0).getCell(1).getNumericCellValue();
			
			for(int i=1;i<=total_Cities;i++) {
				String Actual_City = Total_City_LIst.getRow(i+1).getCell(0).getStringCellValue();
				if(Actual_City.equalsIgnoreCase(City)) {					
					City_Country_Categoty = Total_City_LIst.getRow(i+1).getCell(4).getStringCellValue();
					break;
				}			
			}
			return City_Country_Categoty;
		}
		
		
		
		
	}

	//////////////////// Putting The Data
	public static class Write_Travel_Settlement_Details{

		public static void put_Settlement_Total_Expenses_Records(int value) throws Exception {
			Travel_Settlement_Application_Details.getRow(4).createCell(1).setCellValue(value);
			ex.TravelSettlementFileWrite();
		}

		public static void put_Settlement_Expense_Type_ID(int row, int value) throws Exception {
			Travel_Settlement_Application_Details.getRow(5 + row).createCell(Expense_Type_ID_Cell).setCellValue(value);
			ex.TravelSettlementFileWrite();
		}

		public static void put_Settlement_Expense_Type(int row, String value) throws Exception {
			Travel_Settlement_Application_Details.getRow(5 + row).createCell(Expense_Type_Cell).setCellValue(value);
			ex.TravelSettlementFileWrite();
		}

		public static void put_Settlement_Expense_City(int row, String value) throws Exception {
			Travel_Settlement_Application_Details.getRow(5 + row).createCell(City_Cell).setCellValue(value);
			ex.TravelSettlementFileWrite(); 
		}

		public static void put_Settlement_Expense_Travel_Mode_Fill_Up(int row, boolean value) throws Exception {
			Travel_Settlement_Application_Details.getRow(5 + row).createCell(Travel_Mode_Avaialble_Cell).setCellValue(value);
			ex.TravelSettlementFileWrite(); 
		}

		public static void put_Settlement_Expense_For_Date(int row, String value) throws Exception {
			Travel_Settlement_Application_Details.getRow(5 + row).createCell(For_Date_Cell).setCellValue(value);
			ex.TravelSettlementFileWrite();
		}

		public static void put_Settlement_Expense_From_Time(int row, LocalDateTime value) throws Exception {
			Travel_Settlement_Application_Details.getRow(5 + row).createCell(From_Time_Cell).setCellValue(value);
			ex.TravelSettlementFileWrite();
		}

		public static void put_Settlement_Expense_To_Time(int row, LocalDateTime value) throws Exception {
			Travel_Settlement_Application_Details.getRow(5 + row).createCell(To_Time_Cell).setCellValue(value);
			ex.TravelSettlementFileWrite(); 
		}

		public static void put_Settlement_Expense_Duration(int row, LocalDateTime value) throws Exception {
			Travel_Settlement_Application_Details.getRow(5 + row).createCell(Duration_Cell).setCellValue(value);
			ex.TravelSettlementFileWrite(); 
		}

		public static void put_Settlement_Expense_No_of_Days(int row, double value) throws Exception {
			Travel_Settlement_Application_Details.getRow(5 + row).createCell(No_of_Days_Cell).setCellValue(value);
			ex.TravelSettlementFileWrite(); 
		}

		public static void put_Settlement_Expense_Expense_KM(int row, double value) throws Exception {
			Travel_Settlement_Application_Details.getRow(5 + row).createCell(Expense_KM_Cell).setCellValue(value);
			ex.TravelSettlementFileWrite(); 
		}

		public static void put_Settlement_Expense_Expense_Amount(int row, double value) throws Exception {
			Travel_Settlement_Application_Details.getRow(5 + row).createCell(Expense_Amount_Cell).setCellValue(value);
			ex.TravelSettlementFileWrite(); 
		}

		public static void put_Settlement_Expense_Self_Pay(int row, boolean value) throws Exception {
			Travel_Settlement_Application_Details.getRow(5 + row).createCell(Self_Pay_Cell).setCellValue(value);
			ex.TravelSettlementFileWrite(); 
		}

		public static void put_Settlement_Expense_Comments(int row, String value) throws Exception {
			Travel_Settlement_Application_Details.getRow(5 + row).createCell(Comments_Cell).setCellValue(value);
			ex.TravelSettlementFileWrite(); 
		}

		public static void put_Settlement_Expense_Receipt_Missing(int row, boolean value) throws Exception {
			Travel_Settlement_Application_Details.getRow(5 + row).createCell(Receipt_Missing_Cell).setCellValue(value);
			ex.TravelSettlementFileWrite(); 
		}

		public static void put_Settlement_Expense_Guest_Name_Available(int row, boolean value) throws Exception {
			Travel_Settlement_Application_Details.getRow(5 + row).createCell(Guest_Name_Available_Cell).setCellValue(value);
			ex.TravelSettlementFileWrite(); 
		}

		public static void put_Settlement_Expense_Other_Employee_Available(int row, boolean value) throws Exception {
			Travel_Settlement_Application_Details.getRow(5 + row).createCell(Other_Employee_Available_Cell).setCellValue(value);
			ex.TravelSettlementFileWrite();
		}

		public static void put_Settlement_Expense_Approval_Amount_Percentage(int row, double value) throws Exception {
			Travel_Settlement_Application_Details.getRow(5 + row).createCell(Expense_Approval_Amount_Percentage_Cell).setCellValue(value);
			ex.TravelSettlementFileWrite(); 
		}

		public static void put_Settlement_Expense_GST_Add(int row, boolean value) throws Exception {
			Travel_Settlement_Application_Details.getRow(5 + row).createCell(GST_Add_Cell).setCellValue(value);
			ex.TravelSettlementFileWrite(); 
		}

		public static void put_Settlement_Expense_GST_No(int row, String value) throws Exception {
			Travel_Settlement_Application_Details.getRow(5 + row).createCell(GST_No_Cell).setCellValue(value);
			ex.TravelSettlementFileWrite();
		}

		public static void put_Settlement_Expense_SGST_Amount(int row, double value) throws Exception {
			Travel_Settlement_Application_Details.getRow(5 + row).createCell(SGST_Amount_Cell).setCellValue(value);
			ex.TravelSettlementFileWrite();
		}

		public static void put_Settlement_Expense_CGST_Amount(int row, double value) throws Exception {
			Travel_Settlement_Application_Details.getRow(5 + row).createCell(CGST_Amount_Cell).setCellValue(value);
			ex.TravelSettlementFileWrite();
		}

		public static void put_Settlement_Expense_IGST_Amount(int row, double value) throws Exception {
			Travel_Settlement_Application_Details.getRow(5 + row).createCell(IGST_Amount_Cell).setCellValue(value);
			ex.TravelSettlementFileWrite();
		}

		public static void put_Settlement_Expense_Guest_Name(int row, String value) throws Exception {
			Travel_Settlement_Application_Details.getRow(5 + row).createCell(Guest_Name_Cell).setCellValue(value);
			ex.TravelSettlementFileWrite();
		}

		public static void put_Settlement_Expense_Other_Employee(int row, String value) throws Exception {
			Travel_Settlement_Application_Details.getRow(5 + row).createCell(Other_Employee_Cell).setCellValue(value);
			ex.TravelSettlementFileWrite();
		}

		public static void put_Settlement_Expense_Limit_Amount(int row,double ExpMaxLimitExpenseAmount) throws Exception {
			Travel_Settlement_Application_Details.getRow(5 + row).createCell(Limit_Amount_Cell).setCellValue(ExpMaxLimitExpenseAmount);
			ex.TravelSettlementFileWrite();
		}

		public static void put_Settlement_Expense_Diff_Amount(int row, double Diff_Amount) throws Exception {
			Travel_Settlement_Application_Details.getRow(5 + row).createCell(Diff_Amount_Cell).setCellValue(Diff_Amount);
			ex.TravelSettlementFileWrite();
		}


	}

	//////////////////// Settlement Agenda Details
	public static class Settlement_Agenda_Details{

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


	////////////////////Expense Master Details
	public static class Expense_Master_Settings{

		public static int get_Expense_Master_Total_Expense_In_Excel() {
			int value =0;
			value = Expense_Type_Master.getPhysicalNumberOfRows();
			return value;
		}
		public static String get_Expense_Master_Expense_Type_Name(int MasterRowNo) {
			String value = null;
			value = Expense_Type_Master.getRow(MasterRowNo).getCell(0).getStringCellValue();
			return value;
		}



		public static boolean get_Expense_Master_Show_From_Time_Setting(int MasterRowNo) {
			boolean value = false;
			value = Expense_Type_Master.getRow(MasterRowNo).getCell(1).getBooleanCellValue();
			return value;
		}

		public static boolean get_Expense_Master_City_Category_Wise_Setting(int MasterRowNo) {
			boolean value = false;
			value = Expense_Type_Master.getRow(MasterRowNo).getCell(2).getBooleanCellValue();
			return value;
		}

		public static boolean get_Expense_Master_Expense_Amount_Grade_Setting(int MasterRowNo) {
			boolean value = false;
			value = Expense_Type_Master.getRow(MasterRowNo).getCell(3).getBooleanCellValue();
			return value;
		}

		public static boolean get_Expense_Master_Expense_Amount_Designation_Setting(int MasterRowNo) {
			boolean value = false;
			value = Expense_Type_Master.getRow(MasterRowNo).getCell(4).getBooleanCellValue();
			return value;
		}

		public static boolean get_Expense_Master_Add_to_Overlimit_Setting(int MasterRowNo) {
			boolean value = false;
			value = Expense_Type_Master.getRow(MasterRowNo).getCell(5).getBooleanCellValue();
			return value;
		}

		public static boolean get_Expense_Master_Pre_Post_Date_disable_Setting(int MasterRowNo) {
			boolean value = false;
			value = Expense_Type_Master.getRow(MasterRowNo).getCell(6).getBooleanCellValue();
			return value;
		}

		public static boolean get_Expense_Master_Fuel_Rate_Setting(int MasterRowNo) {
			boolean value = false;
			value = Expense_Type_Master.getRow(MasterRowNo).getCell(7).getBooleanCellValue();
			return value;
		}

		public static boolean get_Expense_Master_Paid_Percentage_When_Receipt_Missing_Setting(int MasterRowNo) {
			boolean value = false;
			value = Expense_Type_Master.getRow(MasterRowNo).getCell(8).getBooleanCellValue();
			return value;
		}

		public static boolean get_Expense_Master_Display_Travel_Mode_Setting(int MasterRowNo) {
			boolean value = false;
			value = Expense_Type_Master.getRow(MasterRowNo).getCell(9).getBooleanCellValue();
			return value;
		}

		public static boolean get_Expense_Master_GST_Applicable_Setting(int MasterRowNo) {
			boolean value = false;
			value = Expense_Type_Master.getRow(MasterRowNo).getCell(10).getBooleanCellValue();
			return value;
		}

		public static boolean get_Expense_Master_No_of_Days_Setting(int MasterRowNo) {
			boolean value = false;
			value = Expense_Type_Master.getRow(MasterRowNo).getCell(11).getBooleanCellValue();
			return value;
		}

		public static boolean get_Expense_Master_Guest_Name_Setting(int MasterRowNo) {
			boolean value = false;
			value = Expense_Type_Master.getRow(MasterRowNo).getCell(12).getBooleanCellValue();
			return value;
		}

		public static String get_Expense_Master_Effective_date_Setting(int MasterRowNo) {
			String value = null;
			value = Expense_Type_Master.getRow(MasterRowNo).getCell(13).getStringCellValue();
			return value;
		}

		public static String get_Expense_Master_Expense_Limits_For_CIty_Sheet_Name(int MasterRowNo) {
			String value = null;
			try {
				value = Expense_Type_Master.getRow(MasterRowNo).getCell(14).getStringCellValue();
			} catch (Exception e) {	
				value = Expense_Type_Master.getRow(MasterRowNo).getCell(15).getStringCellValue();
			}
			
			return value;
		}

		public static String get_Expense_Master_Expense_Limits_For_Country_Sheet_Name(int MasterRowNo) {
			String value = null;
			try {
				value = Expense_Type_Master.getRow(MasterRowNo).getCell(15).getStringCellValue();
			} catch (Exception e) {
				value = Expense_Type_Master.getRow(MasterRowNo).getCell(14).getStringCellValue();
			}
			
			return value;
		}

		
		public static double get_Expense_Master_Paid_Percentage_Value(int MasterRowNo) {
			double value = 0;
			value = Expense_Type_Master.getRow(MasterRowNo).getCell(16).getNumericCellValue();
			return value;
		}


		public static double get_Total_Expense_Amount_Applied() throws Exception {
			double value = 0;
			for(int i=1;i<=GetTravel_Settlement_Details.get_Settlement_Total_Expenses_Records();i++) {

				double Ampunt =  Travel_Settlement_Application_Details.getRow(5+i).getCell(10).getNumericCellValue();
				value = value+Ampunt;

			}
			return value;
		}


	}


	/////////////////// Settlement Travel Mode Booking Details data
	public static class Travel_Settlement_Booking_Data{
		
		private static int Travel_SNo_Map_Cell = 0;
		private static int Mode_Cell = 1;
		private static int Booking_Details_Availability_Cell = 2;
		private static int From_Place__Hotel_City_Cell = 3;
		private static int To_Place__Hotel_Name_Cell = 4;
		private static int Booking_Date__Hotel_Date_Cell = 5;
		private static int PickUp_Time_Cell = 6;
		private static int Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Cell = 7;
		private static int Bus_No__Train_No__Description__Flight_No__Auto_No_Cell = 8;
		private static int No_of_person_Cell = 9;
		private static int Description_Cell = 10;




		public static int get_Travel_Booking_SNo(int row) throws Exception {
			int Travel_Booking_SNo_Map = 1;
			Travel_Booking_SNo_Map = (int)Travel_Settlement_Booking_Data.getRow(15 + row).getCell(Travel_SNo_Map_Cell).getNumericCellValue();
			return Travel_Booking_SNo_Map;
		}

		public static String get_Travel_Booking_Mode(int row) throws Exception {
			String Travel_Booking_Mode = null;
			Travel_Booking_Mode = Travel_Settlement_Booking_Data.getRow(15 + row).getCell(Mode_Cell).getStringCellValue();
			return Travel_Booking_Mode;
		}


		public static boolean get_Travel_Booking_Booking_Details_Add(int row) throws Exception {
			boolean data = false;
			data = Travel_Settlement_Booking_Data.getRow(15 + row).getCell(Booking_Details_Availability_Cell).getBooleanCellValue();
			return data;
		}	

		public static String get_Travel_Booking_From_Place__Hotel_City(int row) throws Exception {
			String data = null;
			data = Travel_Settlement_Booking_Data.getRow(15 + row).getCell(From_Place__Hotel_City_Cell).getStringCellValue();
			return data;
		}	

		public static String get_Travel_Booking_To_Place__Hotel_Name(int row) throws Exception {
			String data = null;
			data = Travel_Settlement_Booking_Data.getRow(15 + row).getCell(To_Place__Hotel_Name_Cell).getStringCellValue();
			return data;
		}	

		public static Date get_Travel_Booking_Booking_Date__Hotel_Date(int row) throws Exception {
			Date data = null;
			data = Travel_Settlement_Booking_Data.getRow(15 + row).getCell(Booking_Date__Hotel_Date_Cell).getDateCellValue();
			return data;
		}	

		public static LocalDateTime get_Travel_Booking_PickUp_Time(int row) throws Exception {
			LocalDateTime data = null;
			data = Travel_Settlement_Booking_Data.getRow(15 + row).getCell(PickUp_Time_Cell).getLocalDateTimeCellValue();
			return data;
		}

		public static String get_Travel_Booking_Bus_Route_Name__Train_Name__Airline_Name__Bill_No(int row) throws Exception {
			String data = null;
			data = Travel_Settlement_Booking_Data.getRow(15 + row).getCell(Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Cell).getStringCellValue();
			return data;
		}

		public static String get_Travel_Booking_Bus_No__Train_No__Description__Flight_No__Auto_No(int row) throws Exception {
			String data = null;
			data = Travel_Settlement_Booking_Data.getRow(15 + row).getCell(Bus_No__Train_No__Description__Flight_No__Auto_No_Cell).getStringCellValue();
			return data;
		}

		public static int get_Travel_Booking_No_of_person(int row) throws Exception {
			int data = 0;
			data = (int)Travel_Settlement_Booking_Data.getRow(15 + row).getCell(No_of_person_Cell).getNumericCellValue();
			return data;
		}

		public static String get_Travel_Booking_Description(int row) throws Exception {
			String data = null;
			data = Travel_Settlement_Booking_Data.getRow(15 + row).getCell(Description_Cell).getStringCellValue();
			return data;
		}	


	}


}
