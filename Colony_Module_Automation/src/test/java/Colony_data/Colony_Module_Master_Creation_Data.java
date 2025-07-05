package Colony_data;


import java.util.Date;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;

import BaseSetup.DriverSetup;
import CommonClasses.Colony_ModuleExcelFIleHandler;

public class Colony_Module_Master_Creation_Data {

	static Colony_ModuleExcelFIleHandler ex= new Colony_ModuleExcelFIleHandler();
	static DriverSetup ds = new DriverSetup();



	public static class Login_Data{

		static Sheet Admin_Details = ex.ColonyModuleAdminGetSheet("Admin_Details");

		////TODO Login User data 

		public static String get_URL() {
			String URL =null;
			URL = Admin_Details.getRow(0).getCell(1).getStringCellValue();
			return URL;
		}

		public static String get_Admin_Login_ID() {
			String URL =null;
			URL = Admin_Details.getRow(1).getCell(1).getStringCellValue();
			return URL;
		}

	}

	public static class Colony_master{
		static Sheet Colony_Master = ex.ColonyModuleAdminGetSheet("Colony_Master");

		//// TODO Colony_Master data 

		private static int getColony_Name_Column = 0;
		private static int getColony_Code_Column = 1;

		private static int putColony_Name_Column = 4;
		private static int putColony_Code_Column = 5;
		private static int putColony_ID_Column = 6;
		private static int putCreated_Date_Column = 7;


		// Getters

		public static int  get_Colony_Master_Creating_Records() {
			int total =0;
			total = (int)Colony_Master.getRow(1).getCell(1).getNumericCellValue();
			return total;
		}

		public static int  get_Colony_Master_Existing_Records() {
			int total =0;
			total = (int)Colony_Master.getRow(1).getCell(5).getNumericCellValue();
			return total;
		}

		public static String get_Colony_Master_Name(int i) {
			String value =null;
			value = Colony_Master.getRow(2 + i).getCell(getColony_Name_Column).getStringCellValue();
			return value;		
		}

		public static String get_Colony_Master_Code(int i) {
			String value =null;
			value = Colony_Master.getRow(2 + i).getCell(getColony_Code_Column).getStringCellValue();
			return value;		
		}


		// Putters
		public static void  put_Colony_Master_Existing_Records(int totalrecords) throws Exception {		
			Colony_Master.getRow(1).createCell(5).setCellValue(totalrecords);

		}

		public static void put_Colony_Master_Name(int i, String Name) throws Exception {			
			try{
				Colony_Master.getRow(2+i).createCell(putColony_Name_Column).setCellValue(Name);				
			}catch(Exception e){
				Colony_Master.createRow(2+i);
				Colony_Master.getRow(2+i).createCell(putColony_Name_Column).setCellValue(Name);

			}
			ex.ColonyModuleAdminFileWrite(); 
		}

		public static void put_Colony_Master_Code(int i, String Code) throws Exception {
			try {
				Colony_Master.getRow(2 + i).createCell(putColony_Code_Column).setCellValue(Code);
			} catch (Exception e) {
				Colony_Master.createRow(2 + i);
				Colony_Master.getRow(2 + i).createCell(putColony_Code_Column).setCellValue(Code);

			}
			ex.ColonyModuleAdminFileWrite(); 
		}

		public static void put_Colony_Master_ID(int i, String ID) throws Exception {
			try {
				Colony_Master.getRow(2 + i).createCell(putColony_ID_Column).setCellValue(ID);
			} catch (Exception e) {
				Colony_Master.createRow(2 + i);
				Colony_Master.getRow(2 + i).createCell(putColony_ID_Column).setCellValue(ID);

			}
			ex.ColonyModuleAdminFileWrite(); 
		}

		public static void put_Colony_Master_Creation_date(int i, String Date) throws Exception {
			try {
				Colony_Master.getRow(2 + i).createCell(putCreated_Date_Column).setCellValue(Date);
			} catch (Exception e) {
				Colony_Master.createRow(2 + i);
				Colony_Master.getRow(2 + i).createCell(putCreated_Date_Column).setCellValue(Date);

			}
			ex.ColonyModuleAdminFileWrite(); 
		}

		public static void put_Colony_Master_Creation_Status(int i, String OldOrNew) throws Exception {
			try {
				Colony_Master.getRow(2 + i).createCell(putCreated_Date_Column + 1).setCellValue(OldOrNew);
			} catch (Exception e) {
				Colony_Master.createRow(2 + i);
				Colony_Master.getRow(2 + i).createCell(putCreated_Date_Column + 1).setCellValue(OldOrNew);

			}
			ex.ColonyModuleAdminFileWrite(); 
		}



	}

	public static class Colony_Block_Master{
		static Sheet Colony_Block_Master = ex.ColonyModuleAdminGetSheet("Colony_Block_Master");


		////TODO Colony_Block_Master data 
		private static int get_Colony_Block_Master_Colony_Name_Column = 0;
		private static int get_Colony_Block_Master_Block_Name_Column = 1;
		private static int get_Colony_Block_Master_Block_Code_Column = 2;

		// Getters

		public static int get_Colony_Block_Master_Creating_Records() {
			int total =0;
			total = (int)Colony_Block_Master.getRow(1).getCell(1).getNumericCellValue();
			return total;
		}

		public static int get_Colony_Block_Master_Existing_Records() throws Exception {		
			int value =0;
			value = (int)Colony_Block_Master.getRow(1).getCell(6).getNumericCellValue();
			return value;
		}

		public static String get_Colony_Block_Master_Colony_Name(int i) {
			String value =null;
			value = Colony_Block_Master.getRow(2 + i).getCell(get_Colony_Block_Master_Colony_Name_Column).getStringCellValue();
			return value;		
		}

		public static String get_Colony_Block_Master_Block_Name(int i) {
			String value =null;
			value = Colony_Block_Master.getRow(2 + i).getCell(get_Colony_Block_Master_Block_Name_Column).getStringCellValue();
			return value;		
		}

		public static String get_Colony_Block_Master_Block_Code(int i) {
			String value =null;
			value = Colony_Block_Master.getRow(2 + i).getCell(get_Colony_Block_Master_Block_Code_Column).getStringCellValue();
			return value;		
		}


		// Putters
		private static int put_Colony_Block_Master_Colony_Name_Column = 5;
		private static int put_Colony_Block_Master_Block_Name_Column = 6;
		private static int put_Colony_Block_Master_Block_Code_Column = 7;
		private static int put_Colony_Block_Master_Block_ID_Column = 8;
		private static int put_Colony_Block_Master_Block_Created_Date_Column = 9;


		public static void put_Colony_Block_Master_Existing_Records(int totalrecords) throws Exception {		
			Colony_Block_Master.getRow(1).createCell(6).setCellValue(totalrecords);

		}

		public static void put_Colony_Block_Master_Colony_Name(int i, String Name) throws Exception {			
			try{
				Colony_Block_Master.getRow(2+i).createCell(put_Colony_Block_Master_Colony_Name_Column).setCellValue(Name);
			}catch(Exception e){ 
				Colony_Block_Master.createRow(2+i);
				Colony_Block_Master.getRow(2+i).createCell(put_Colony_Block_Master_Colony_Name_Column).setCellValue(Name);

			}
			ex.ColonyModuleAdminFileWrite(); 
		}

		public static void put_Colony_Block_Master_Block_Name(int i, String Name) throws Exception {
			try {
				Colony_Block_Master.getRow(2 + i).createCell(put_Colony_Block_Master_Block_Name_Column).setCellValue(Name);
			} catch (Exception e) {
				Colony_Block_Master.createRow(2 + i);
				Colony_Block_Master.getRow(2 + i).createCell(put_Colony_Block_Master_Block_Name_Column).setCellValue(Name);

			}
			ex.ColonyModuleAdminFileWrite(); 
		}

		public static void put_Colony_Block_Master_Block_Code(int i, String Code) throws Exception {
			try {
				Colony_Block_Master.getRow(2 + i).createCell(put_Colony_Block_Master_Block_Code_Column).setCellValue(Code);
			} catch (Exception e) {
				Colony_Block_Master.createRow(2 + i);
				Colony_Block_Master.getRow(2 + i).createCell(put_Colony_Block_Master_Block_Code_Column).setCellValue(Code);

			}
			ex.ColonyModuleAdminFileWrite(); 
		}

		public static void put_Colony_Block_Master_Block_ID(int i, String ID) throws Exception {
			try {
				Colony_Block_Master.getRow(2 + i).createCell(put_Colony_Block_Master_Block_ID_Column).setCellValue(ID);
			} catch (Exception e) {
				Colony_Block_Master.createRow(2 + i);
				Colony_Block_Master.getRow(2 + i).createCell(put_Colony_Block_Master_Block_ID_Column).setCellValue(ID);

			}
			ex.ColonyModuleAdminFileWrite(); 
		}

		public static void put_Colony_Block_Master_Creation_date(int i, String Date) throws Exception {
			try {
				Colony_Block_Master.getRow(2 + i).createCell(put_Colony_Block_Master_Block_Created_Date_Column).setCellValue(Date);
			} catch (Exception e) {
				Colony_Block_Master.createRow(2 + i);
				Colony_Block_Master.getRow(2 + i).createCell(put_Colony_Block_Master_Block_Created_Date_Column).setCellValue(Date);

			}
			ex.ColonyModuleAdminFileWrite(); 
		}

		public static void put_Colony_Block_Master_Creation_Status(int i, String Status) throws Exception {
			try {
				Colony_Block_Master.getRow(2 + i).createCell(put_Colony_Block_Master_Block_Created_Date_Column + 1).setCellValue(Status);
			} catch (Exception e) {
				Colony_Block_Master.createRow(2 + i);
				Colony_Block_Master.getRow(2 + i).createCell(put_Colony_Block_Master_Block_Created_Date_Column + 1).setCellValue(Status);

			}
			ex.ColonyModuleAdminFileWrite(); 
		}



	}	

	public static class Block_Room_Master{

		static Sheet Block_Room_Master = ex.ColonyModuleAdminGetSheet("Block_Room_Master");

		////TODO Block_Room_Master data 

		// Getters
		private static int get_Block_Room_Master_Room_Number_Column = 0;
		private static int get_Block_Room_Master_Room_Capacity_Column = 1;
		private static int get_Block_Room_Master_Room_Rent_Per_Head_Column = 2;
		private static int get_Block_Room_Master_Total_Room_Rent_Column = 3;
		private static int get_Block_Room_Master_Colony_Name_Column = 4;
		private static int get_Block_Room_Master_Block_Name_Column = 5;
		private static int get_Block_Room_Master_Effective_Date_Column = 6;
		private static int get_Block_Room_Master_Free_Units_Column = 7;

		public static int  get_Block_Room_Master_Creating_Records() {
			int total =0;
			total = (int)Block_Room_Master.getRow(1).getCell(1).getNumericCellValue();
			return total;
		}	

		public static int get_Block_Room_Master_Existing_Records() {
			int total =0;
			total = (int)Block_Room_Master.getRow(1).getCell(10).getNumericCellValue();
			return total;
		}	

		public static String get_Block_Room_Master_Room_Number (int i) {
			String value =null;
			value = Block_Room_Master.getRow(2 + i).getCell(get_Block_Room_Master_Room_Number_Column).getStringCellValue();
			return value;
		}

		public static int get_Block_Room_Master_Room_Capacity (int i) {
			int value =0;
			value = (int)Block_Room_Master.getRow(2 + i).getCell(get_Block_Room_Master_Room_Capacity_Column).getNumericCellValue();
			return value;

		}

		public static int get_Block_Room_Master_Room_Rent_Per_Head (int i) {
			int value =0;
			value = (int)Block_Room_Master.getRow(2 + i).getCell(get_Block_Room_Master_Room_Rent_Per_Head_Column).getNumericCellValue();
			return value;
		}

		public static int get_Block_Room_Master_Total_Room_Rent (int i) {
			int value =0;
			value = (int)Block_Room_Master.getRow(2 + i).getCell(get_Block_Room_Master_Total_Room_Rent_Column).getNumericCellValue();
			return value;
		}

		public static String get_Block_Room_Master_Colony_Name (int i) {
			String value =null;
			value = Block_Room_Master.getRow(2 + i).getCell(get_Block_Room_Master_Colony_Name_Column).getStringCellValue();
			return value;
		}

		public static String get_Block_Room_Master_Block_Name (int i) {
			String value =null;
			value = Block_Room_Master.getRow(2 + i).getCell(get_Block_Room_Master_Block_Name_Column).getStringCellValue();
			return value;
		}

		public static Date get_Block_Room_Master_Effective_Date (int i) {
			Date value =null;
			value = Block_Room_Master.getRow(2 + i).getCell(get_Block_Room_Master_Effective_Date_Column).getDateCellValue();
			return value;
		}
		
		public static double get_Block_Room_Master_Free_Units (int i) {
			double value =0;
			value = Block_Room_Master.getRow(2 + i).getCell(get_Block_Room_Master_Free_Units_Column).getNumericCellValue();
			return value;
		}



		//putters
		private static int put_Block_Room_Master_Room_Number_Column = 9;
		private static int put_Block_Room_Master_Room_Capacity_Column = 10;
		private static int put_Block_Room_Master_Room_Rent_Per_Head_Column = 11;
		private static int put_Block_Room_Master_Total_Room_Rent_Column = 12;
		private static int put_Block_Room_Master_Colony_Name_Column = 13;
		private static int put_Block_Room_Master_Block_Name_Column = 14;
		private static int put_Block_Room_Master_Effective_Date_Column = 15;
		private static int put_Block_Room_Master_Free_Units_Column = 16;

		public static void put_Block_Room_Master_Existing_Records(int records) throws Exception {
			Block_Room_Master.getRow(1).createCell(10).setCellValue(records);
			ex.ColonyModuleAdminFileWrite(); 
		}


		public static void put_Block_Room_Master_Room_Number(int i, String Room_Number) throws Exception {
			try {
				Block_Room_Master.getRow(2 + i).createCell(put_Block_Room_Master_Room_Number_Column).setCellValue(Room_Number);
			} catch (Exception e) {
				Block_Room_Master.createRow(2 + i);
				Block_Room_Master.getRow(2 + i).createCell(put_Block_Room_Master_Room_Number_Column).setCellValue(Room_Number);

			}
			ex.ColonyModuleAdminFileWrite(); 
		}

		public static void put_Block_Room_Master_Room_Capacity(int i, int Room_Capacity) throws Exception {
			try {
				Block_Room_Master.getRow(2 + i).createCell(put_Block_Room_Master_Room_Capacity_Column).setCellValue(Room_Capacity);
			} catch (Exception e) {
				Block_Room_Master.createRow(2 + i);
				Block_Room_Master.getRow(2 + i).createCell(put_Block_Room_Master_Room_Capacity_Column).setCellValue(Room_Capacity);

			}
			ex.ColonyModuleAdminFileWrite(); 
		}

		public static void put_Block_Room_Master_Room_Rent_Per_Head(int i, int Room_Rent_Per_Head) throws Exception {
			try {
				Block_Room_Master.getRow(2 + i).createCell(put_Block_Room_Master_Room_Rent_Per_Head_Column).setCellValue(Room_Rent_Per_Head);
			} catch (Exception e) {
				Block_Room_Master.createRow(2 + i);
				Block_Room_Master.getRow(2 + i).createCell(put_Block_Room_Master_Room_Rent_Per_Head_Column).setCellValue(Room_Rent_Per_Head);

			}
			ex.ColonyModuleAdminFileWrite(); 
		}

		public static void put_Block_Room_Master_Total_Room_Rent(int i, int Total_Room_Rent) throws Exception {
			try {
				Block_Room_Master.getRow(2 + i).createCell(put_Block_Room_Master_Total_Room_Rent_Column).setCellValue(Total_Room_Rent);
			} catch (Exception e) {
				Block_Room_Master.createRow(2 + i);
				Block_Room_Master.getRow(2 + i).createCell(put_Block_Room_Master_Total_Room_Rent_Column).setCellValue(Total_Room_Rent);

			}
			ex.ColonyModuleAdminFileWrite(); 
		}

		public static void put_Block_Room_Master_Colony_Name(int i, String Colony_Name) throws Exception {
			try {
				Block_Room_Master.getRow(2 + i).createCell(put_Block_Room_Master_Colony_Name_Column).setCellValue(Colony_Name);
			} catch (Exception e) {
				Block_Room_Master.createRow(2 + i);
				Block_Room_Master.getRow(2 + i).createCell(put_Block_Room_Master_Colony_Name_Column).setCellValue(Colony_Name);

			}
			ex.ColonyModuleAdminFileWrite(); 
		}

		public static void put_Block_Room_Master_Block_Name(int i, String Block_Name) throws Exception {
			try {
				Block_Room_Master.getRow(2 + i).createCell(put_Block_Room_Master_Block_Name_Column).setCellValue(Block_Name);
			} catch (Exception e) {
				Block_Room_Master.createRow(2 + i);
				Block_Room_Master.getRow(2 + i).createCell(put_Block_Room_Master_Block_Name_Column).setCellValue(Block_Name);

			}
			ex.ColonyModuleAdminFileWrite(); 
		}

		public static void put_Block_Room_Master_Effective_Date(int i, String Effective_Date) throws Exception {
			try {
				Block_Room_Master.getRow(2 + i).createCell(put_Block_Room_Master_Effective_Date_Column).setCellValue(Effective_Date);
			} catch (Exception e) {
				Block_Room_Master.createRow(2 + i);
				Block_Room_Master.getRow(2 + i).createCell(put_Block_Room_Master_Effective_Date_Column).setCellValue(Effective_Date);

			}
			ex.ColonyModuleAdminFileWrite(); 
		}

		public static void put_Block_Room_Master_Free_Units(int i, int FreeUnits) throws Exception {
			try {
				Block_Room_Master.getRow(2 + i).createCell(put_Block_Room_Master_Free_Units_Column).setCellValue(FreeUnits);
			} catch (Exception e) {
				Block_Room_Master.createRow(2 + i);
				Block_Room_Master.getRow(2 + i).createCell(put_Block_Room_Master_Free_Units_Column).setCellValue(FreeUnits);

			}
			ex.ColonyModuleAdminFileWrite(); 
		}


	}

	public static class Add_Block_Room_Master{
		static Sheet Add_Block_Room = ex.ColonyModuleAdminGetSheet("Add_Block_Room");


		////TODO Add_Block_Room_Master data 

		// Getters
		private static int get_Add_Block_Room_Employee_Column = 0;
		private static int get_Add_Block_Room_Colony_Column = 1;
		private static int get_Add_Block_Room_Block_Column = 2;
		private static int get_Add_Block_Room_Room_Name_Column = 3;
		private static int get_Add_Block_Room_Effective_Date_Column = 4;


		public static int get_Add_Block_Room_Master_Creating_Records() {
			int total =0;
			total = (int)Add_Block_Room.getRow(1).getCell(1).getNumericCellValue();
			return total;
		}	

		public static int get_Add_Block_Room_Master_Existing_Records() {
			int total =0;
			total = (int)Add_Block_Room.getRow(1).getCell(8).getNumericCellValue();
			return total;
		}	

		public static String get_Add_Block_Room_Employee(int i){
			String total =null;
			total = Add_Block_Room.getRow(2 + i).getCell(get_Add_Block_Room_Employee_Column).getStringCellValue();
			return total;
		}

		public static String get_Add_Block_Room_Colony(int i){
			String total =null;
			total = Add_Block_Room.getRow(2 + i).getCell(get_Add_Block_Room_Colony_Column).getStringCellValue();
			return total;
		}

		public static String get_Add_Block_Room_Block(int i){
			String total =null;
			total = Add_Block_Room.getRow(2 + i).getCell(get_Add_Block_Room_Block_Column).getStringCellValue();
			return total;
		}

		public static String get_Add_Block_Room_Room_Name(int i){
			String total =null;
			total = Add_Block_Room.getRow(2 + i).getCell(get_Add_Block_Room_Room_Name_Column).getStringCellValue();
			return total;
		}

		public static String get_Add_Block_Room_Effective_Date(int i){
			String total =null;
			total = Add_Block_Room.getRow(2 + i).getCell(get_Add_Block_Room_Effective_Date_Column).getStringCellValue();
			return total;
		}


		private static int put_Add_Block_Room_Employee_Column = 7;
		private static int put_Add_Block_Room_Colony_Column = 8;
		private static int put_Add_Block_Room_Block_Column = 9;
		private static int put_Add_Block_Room_Room_Name_Column = 10;
		private static int put_Add_Block_Room_Effective_Date_Column = 11;

		public static void put_Add_Block_Room_Master_Existing_Records(int count) throws Exception {
			Add_Block_Room.getRow(1).createCell(8).setCellValue(count);
			ex.ColonyModuleAdminFileWrite(); 
		}

		public static void put_Add_Block_Room_Employee(int i, String Employee) throws Exception{
			try{
				Add_Block_Room.getRow(2 + i).createCell(put_Add_Block_Room_Employee_Column).setCellValue(Employee);				
			}catch(Exception e){ 
				Add_Block_Room.createRow(2+i);
				Add_Block_Room.getRow(2 + i).createCell(put_Add_Block_Room_Employee_Column).setCellValue(Employee);	

			}
			ex.ColonyModuleAdminFileWrite(); 
		}

		public static void put_Add_Block_Room_Colony(int i, String Colony) throws Exception {
			try {
				Add_Block_Room.getRow(2 + i).createCell(put_Add_Block_Room_Colony_Column).setCellValue(Colony);
			} catch (Exception e) {
				Add_Block_Room.createRow(2 + i);
				Add_Block_Room.getRow(2 + i).createCell(put_Add_Block_Room_Colony_Column).setCellValue(Colony);

			}
			ex.ColonyModuleAdminFileWrite(); 
		}

		public static void put_Add_Block_Room_Block(int i, String Block) throws Exception {
			try {
				Add_Block_Room.getRow(2 + i).createCell(put_Add_Block_Room_Block_Column).setCellValue(Block);
			} catch (Exception e) {
				Add_Block_Room.createRow(2 + i);
				Add_Block_Room.getRow(2 + i).createCell(put_Add_Block_Room_Block_Column).setCellValue(Block);

			}
			ex.ColonyModuleAdminFileWrite(); 
		}

		public static void put_Add_Block_Room_Room_Name(int i, String Room_Name) throws Exception {
			try {
				Add_Block_Room.getRow(2 + i).createCell(put_Add_Block_Room_Room_Name_Column).setCellValue(Room_Name);
			} catch (Exception e) {
				Add_Block_Room.createRow(2 + i);
				Add_Block_Room.getRow(2 + i).createCell(put_Add_Block_Room_Room_Name_Column).setCellValue(Room_Name);

			}
			ex.ColonyModuleAdminFileWrite(); 
		}

		public static void put_Add_Block_Room_Effective_Date(int i, Date Effective_Date) throws Exception {
			try {
				Add_Block_Room.getRow(2 + i).createCell(put_Add_Block_Room_Effective_Date_Column).setCellValue(Effective_Date);
			} catch (Exception e) {
				Add_Block_Room.createRow(2 + i);
				Add_Block_Room.getRow(2 + i).createCell(put_Add_Block_Room_Effective_Date_Column).setCellValue(Effective_Date);

			}
			ex.ColonyModuleAdminFileWrite(); 
		}

	}

	public static class All_Employee_Details{
		static Sheet All_Employee_Details = ex.ColonyModuleAdminGetSheet("All_Employee_Details");
		////TODO All_Employee_Details

		public static int get_Total_Emp_Count() throws Exception{
			int value=0;
			value =(int)All_Employee_Details.getRow(1).getCell(1).getNumericCellValue();
			return value;
		}

		public static void put_Total_Emp_Count(int i) throws Exception{
			All_Employee_Details.getRow(1).createCell(1).setCellValue(i);
			ex.ColonyModuleAdminFileWrite(); 
		}

		public static void put_Emp_Id(int i, String Emp_ID) throws Exception{
			All_Employee_Details.createRow(2+i);
			All_Employee_Details.getRow(2 + i).createCell(0).setCellValue(Emp_ID);
			ex.ColonyModuleAdminFileWrite(); 
		}

		public static void put_Emp_Name(int i, String Emp_Name) throws Exception{
			All_Employee_Details.getRow(2 + i).createCell(1).setCellValue(Emp_Name);
			ex.ColonyModuleAdminFileWrite(); 
		}

		public static void Delete_Emp_Details() throws Exception {
			for(int i =1;i<=All_Employee_Details.getLastRowNum();i++ ) {
				Row row = All_Employee_Details.getRow(i+2); 
				if (row != null) {
					All_Employee_Details.removeRow(row);				
				}
			}
			ex.ColonyModuleAdminFileWrite(); 
		}


	}


	// Getting Created Data 

	public static class Exsiting_Colony_Block_Master_Records{
		static Sheet Colony_Block_Master = ex.ColonyModuleAdminGetSheet("Colony_Block_Master");


		////TODO Colony_Block_Master data 
		private static int get_Colony_Block_Master_Colony_Name_Column = 5;
		private static int get_Colony_Block_Master_Block_Name_Column = 6;
		private static int get_Colony_Block_Master_Block_Code_Column = 7;

		// Getters

		public static int get_Colony_Block_Master_Existing_Records() throws Exception {		
			int value =0;
			value = (int)Colony_Block_Master.getRow(1).getCell(6).getNumericCellValue();
			return value;
		}

		public static String get_Colony_Block_Master_Colony_Name(int i) {
			String value =null;
			value = Colony_Block_Master.getRow(2 + i).getCell(get_Colony_Block_Master_Colony_Name_Column).getStringCellValue();
			return value;		
		}

		public static String get_Colony_Block_Master_Block_Name(int i) {
			String value =null;
			value = Colony_Block_Master.getRow(2 + i).getCell(get_Colony_Block_Master_Block_Name_Column).getStringCellValue();
			return value;		
		}

		public static String get_Colony_Block_Master_Block_Code(int i) {
			String value =null;
			value = Colony_Block_Master.getRow(2 + i).getCell(get_Colony_Block_Master_Block_Code_Column).getStringCellValue();
			return value;		
		}





	}	

	public static class Electricity_Unit_Rate_Master{
		
		static Sheet Electricity_Unit_Rate_Master = ex.ColonyModuleAdminGetSheet("Electricity_Unit_Rate_Master");

		//// TODO Colony_Master data 

		private static int Branch_Name_Column = 0;
		private static int Active_Status_Column = 1;

		public static void get_Total_Branches_Count(int records) throws Exception {
			Electricity_Unit_Rate_Master.getRow(1).createCell(1).setCellValue(records);
			ex.ColonyModuleAdminFileWrite(); 
		}
		
		public static void put_Branch_Name(int i, String BranchName) throws Exception {			
			try {
				Electricity_Unit_Rate_Master.getRow(i+2).createCell(Branch_Name_Column).setCellValue(BranchName);
			} catch (Exception e) {
				Electricity_Unit_Rate_Master.createRow(i+2);
				Electricity_Unit_Rate_Master.getRow(i+2).createCell(Branch_Name_Column).setCellValue(BranchName);
			}			
			ex.ColonyModuleAdminFileWrite(); 
		}
		
		public static void put_Branch_Status(int i, boolean BranchStatus) throws Exception {			
			try {
				Electricity_Unit_Rate_Master.getRow(i+2).createCell(Active_Status_Column).setCellValue(BranchStatus);
			} catch (Exception e) {
				Electricity_Unit_Rate_Master.createRow(i+2);
				Electricity_Unit_Rate_Master.getRow(i+2).createCell(Active_Status_Column).setCellValue(BranchStatus);
			}			
			ex.ColonyModuleAdminFileWrite(); 
		}

		
		


		
		
		
		
	}
	
	
}
