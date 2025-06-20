package Travel_Payment_Process;

import org.apache.poi.ss.usermodel.Sheet;

import CommonClasses.TravelExcelFIleHandler;

public class Payment_Process_Data {

	static TravelExcelFIleHandler ex = new TravelExcelFIleHandler();
	static Sheet Payment_Processes = ex.TravelApplicationGetSheet("Payment_Processes");
	
	
	
	public static String get_Advance_Payment_UserID() throws Exception {
		String Advance_Payment_User = null;
		Advance_Payment_User = Payment_Processes.getRow(1).getCell(1).getStringCellValue();
		return Advance_Payment_User;
	}
	
	public static String get_Advance_Payment_Approval_Status() throws Exception {
		String Advance_Payment_User_Approval_Status = null;
		Advance_Payment_User_Approval_Status = Payment_Processes.getRow(2).getCell(1).getStringCellValue();
		return Advance_Payment_User_Approval_Status;
	}
	
	public static int get_Advance_Payment_Approval_Amount() throws Exception {
		int Advance_Payment_Approval_Amount = 0;
		Advance_Payment_Approval_Amount =(int) Payment_Processes.getRow(3).getCell(1).getNumericCellValue();
		return Advance_Payment_Approval_Amount;
	}
	
	public static String get_Advance_Payment_Approval_Status_Selection() throws Exception {
		String Travel_Amount_Payment_Approval_Status_Selection = null;
		Travel_Amount_Payment_Approval_Status_Selection = Payment_Processes.getRow(4).getCell(1).getStringCellValue();
		return Travel_Amount_Payment_Approval_Status_Selection;
	}
	
	public static String get_Advance_Payment_Approval_Cheque_No() throws Exception {
		String Travel_Amount_Payment_Approval_Cheque_No = null;
		Travel_Amount_Payment_Approval_Cheque_No = Payment_Processes.getRow(5).getCell(1).getStringCellValue();
		return Travel_Amount_Payment_Approval_Cheque_No;
	}

	
	
	
	public static String get_Travel_Amount_Payment_UserID() throws Exception {
		String Travel_Amount_Payment_User = null;
		Travel_Amount_Payment_User = Payment_Processes.getRow(1).getCell(3).getStringCellValue();
		return Travel_Amount_Payment_User;
	}

	public static String get_Travel_Amount_Payment_Approval_Status() throws Exception {
		String Travel_Amount_Payment_User_Approval_Status = null;
		Travel_Amount_Payment_User_Approval_Status = Payment_Processes.getRow(2).getCell(3).getStringCellValue();
		return Travel_Amount_Payment_User_Approval_Status;
	}
	
	public static int get_Travel_Amount_Payment_Approval_Amount() throws Exception {
		int Travel_Amount_Payment_Approval_Amount = 0;
		Travel_Amount_Payment_Approval_Amount =(int) Payment_Processes.getRow(3).getCell(3).getNumericCellValue();
		return Travel_Amount_Payment_Approval_Amount;
	}

	public static String get_Travel_Amount_Payment_Approval_Status_Selection() throws Exception {
		String Travel_Amount_Payment_Approval_Status_Selection = null;
		Travel_Amount_Payment_Approval_Status_Selection = Payment_Processes.getRow(4).getCell(3).getStringCellValue();
		return Travel_Amount_Payment_Approval_Status_Selection;
	}
	
	public static String get_Travel_Amount_Payment_Approval_Cheque_No() throws Exception {
		String Travel_Amount_Payment_Approval_Cheque_No = null;
		Travel_Amount_Payment_Approval_Cheque_No = Payment_Processes.getRow(5).getCell(3).getStringCellValue();
		return Travel_Amount_Payment_Approval_Cheque_No;
	}

	
	
	
	
	
	
	
}
