package Travel_Settlement_Application_Approval;

import org.apache.poi.ss.usermodel.Sheet;

import All_Travel_Module_Creation_Data_Classes.Travel_Settlement_Application_Data;
import All_Travel_Module_Creation_Data_Classes.Travel_Settlement_Application_Data.GetTravel_Settlement_Details;
import CommonClasses.TravelExcelFIleHandler;

public class Get_User_Expense_Limits_for_Travel_Settlemetns {
	
	
	public static double Get_User_Expense_Limits(String ExpenseName,String SheetName) throws Exception {

		TravelExcelFIleHandler ex= new TravelExcelFIleHandler();
		
		String ApplicantGrade = ex.TravelSettlementGetSheet("SettlementApplication_User_Data").getRow(4).getCell(2).getStringCellValue();
		String ApplicantDesignation = ex.TravelSettlementGetSheet("SettlementApplication_User_Data").getRow(4).getCell(6).getStringCellValue();

		int ExpenseTypeCell=0;
		int ActiveCell=0;
		int Grade_DesignationCell=0;
		int AmountCell=0;

		double RatePerKM=0;
		double MaxKmLimit=0;
		double MaxAmountLimit=0;


		Sheet expenseDetails=ex.TravelAdminGetSheet(SheetName);
		int lastRow= expenseDetails.getLastRowNum();

		switch(SheetName) {
 
		// Validating where the Expense is active and assigned to the applicant's Grade/Designation
		case("Grade Wise KM Rate"): {
			ExpenseTypeCell=0;
			ActiveCell=1;
			Grade_DesignationCell=2;

			for(int k=1; k<=lastRow;k++) {
				String expenseName=expenseDetails.getRow(k).getCell(ExpenseTypeCell).getStringCellValue(); 
				if(expenseName.equalsIgnoreCase(ExpenseName)) { // comparing the expense name
					String Grade= expenseDetails.getRow(k).getCell(Grade_DesignationCell).getStringCellValue();
					if(Grade.equalsIgnoreCase(ApplicantGrade)) {
						boolean ExpenseStatus=expenseDetails.getRow(k).getCell(ActiveCell).getBooleanCellValue();
						if(ExpenseStatus) {
							RatePerKM=expenseDetails.getRow(k).getCell(3).getNumericCellValue();
							MaxKmLimit=expenseDetails.getRow(k).getCell(4).getNumericCellValue();
							MaxAmountLimit=RatePerKM*MaxKmLimit;
							break;								
						}
					}
				}
			}
			break;
		}
		case("Designation Wise KM Rate"): {
			ExpenseTypeCell=0;
			ActiveCell=1;
			Grade_DesignationCell=2;

			for(int k=1; k<=lastRow;k++) {
				String expenseName=expenseDetails.getRow(k).getCell(ExpenseTypeCell).getStringCellValue(); 
				if(expenseName.equalsIgnoreCase(ExpenseName)) { // comparing the expense name
					String Designation= expenseDetails.getRow(k).getCell(Grade_DesignationCell).getStringCellValue();
					if(Designation.equalsIgnoreCase(ApplicantDesignation)) {
						boolean ExpenseStatus=expenseDetails.getRow(k).getCell(ActiveCell).getBooleanCellValue();
						if(ExpenseStatus) {
							RatePerKM=expenseDetails.getRow(k).getCell(3).getNumericCellValue();
							MaxKmLimit=expenseDetails.getRow(k).getCell(4).getNumericCellValue();
							MaxAmountLimit=RatePerKM*MaxKmLimit;
							break;								
						}
					}
				}
			}
			break;
		}
		case("Desig City Wise Price Limit"): {
			ExpenseTypeCell=2;
			ActiveCell=1;
			Grade_DesignationCell=3;
			AmountCell=4;

			for(int k=1; k<=lastRow;k++) {
				String expenseName=expenseDetails.getRow(k).getCell(ExpenseTypeCell).getStringCellValue();
				String Designation= expenseDetails.getRow(k).getCell(Grade_DesignationCell).getStringCellValue();
				boolean ExpenseStatus=expenseDetails.getRow(k).getCell(ActiveCell).getBooleanCellValue();
				if(expenseName.equalsIgnoreCase(ExpenseName) && Designation.equalsIgnoreCase(ApplicantDesignation) &&  ExpenseStatus ==true) {				
					MaxAmountLimit=expenseDetails.getRow(k).getCell(AmountCell).getNumericCellValue();
					break;								
				}
			}
			break;
		}
		case("Grade City Wise Price Limit"): {
			ExpenseTypeCell=2;
			ActiveCell=1;
			Grade_DesignationCell=3;
			AmountCell=4;

			for(int k=1; k<=lastRow;k++) {
				String expenseName=expenseDetails.getRow(k).getCell(ExpenseTypeCell).getStringCellValue(); 
				if(expenseName.equalsIgnoreCase(ExpenseName)) { // comparing the expense name
					String Grade= expenseDetails.getRow(k).getCell(Grade_DesignationCell).getStringCellValue();
					if(Grade.equalsIgnoreCase(ApplicantGrade)) {
						boolean ExpenseStatus=expenseDetails.getRow(k).getCell(ActiveCell).getBooleanCellValue();
						if(ExpenseStatus) {
							MaxAmountLimit=expenseDetails.getRow(k).getCell(AmountCell).getNumericCellValue();
							break;								
						}
					}
				}
			}
			break;
		}
		case("Grade Wise Country rates"): {
			ExpenseTypeCell=2;
			ActiveCell=1;
			Grade_DesignationCell=3;
			AmountCell=4;

			for(int k=1; k<=lastRow;k++) {
				String expenseName=expenseDetails.getRow(k).getCell(ExpenseTypeCell).getStringCellValue(); 
				if(expenseName.equalsIgnoreCase(ExpenseName)) { // comparing the expense name
					String Grade= expenseDetails.getRow(k).getCell(Grade_DesignationCell).getStringCellValue();
					if(Grade.equalsIgnoreCase(ApplicantGrade)) {
						boolean ExpenseStatus=expenseDetails.getRow(k).getCell(ActiveCell).getBooleanCellValue();
						if(ExpenseStatus) {
							MaxAmountLimit=expenseDetails.getRow(k).getCell(AmountCell).getNumericCellValue();
							break;								
						}
					}
				}
			}
			break;
		}
		case("Designation Wise Country rates"): {
			ExpenseTypeCell=2;
			ActiveCell=1;
			Grade_DesignationCell=3;
			AmountCell=4;

			for(int k=1; k<=lastRow;k++) {
				String expenseName=expenseDetails.getRow(k).getCell(ExpenseTypeCell).getStringCellValue(); 
				if(expenseName.equalsIgnoreCase(ExpenseName)) { // comparing the expense name
					String Designation= expenseDetails.getRow(k).getCell(Grade_DesignationCell).getStringCellValue();
					if(Designation.equalsIgnoreCase(ApplicantDesignation)) {
						boolean ExpenseStatus=expenseDetails.getRow(k).getCell(ActiveCell).getBooleanCellValue();
						if(ExpenseStatus) {
							MaxAmountLimit=expenseDetails.getRow(k).getCell(AmountCell).getNumericCellValue();
							break;
						}
					}
				}
			}
			break;
		}
		case("Grade Wise Country rates-City"): {
			ExpenseTypeCell=0;
			ActiveCell=1;
			Grade_DesignationCell=2;
			AmountCell=3;

			for(int k=1; k<=lastRow;k++) {
				String expenseName=expenseDetails.getRow(k).getCell(ExpenseTypeCell).getStringCellValue(); 
				if(expenseName.equalsIgnoreCase(ExpenseName)) { // comparing the expense name
					String Grade= expenseDetails.getRow(k).getCell(Grade_DesignationCell).getStringCellValue();
					if(Grade.equalsIgnoreCase(ApplicantGrade)) {
						boolean ExpenseStatus=expenseDetails.getRow(k).getCell(ActiveCell).getBooleanCellValue();
						if(ExpenseStatus) {
							MaxAmountLimit=expenseDetails.getRow(k).getCell(AmountCell).getNumericCellValue();
							break;
						}
					}
				}
			}
			break;
		}

		}
		return MaxAmountLimit;

	}


	public static double Get_User_Rate_Per_KM(String ExpenseName,String SheetName) throws Exception {

		TravelExcelFIleHandler ex= new TravelExcelFIleHandler();
		
		String ApplicantGrade = ex.TravelSettlementGetSheet("SettlementApplication_User_Data").getRow(4).getCell(2).getStringCellValue();
		String ApplicantDesignation = ex.TravelSettlementGetSheet("SettlementApplication_User_Data").getRow(4).getCell(6).getStringCellValue();

		int ExpenseTypeCell=0;
		int ActiveCell=0;
		int Grade_DesignationCell=0;
		
		double RatePerKM=0;
		double MaxKmLimit=0;


		Sheet expenseDetails=ex.TravelAdminGetSheet(SheetName);
		int lastRow= expenseDetails.getLastRowNum();

		switch(SheetName) {
 
		// Validating where the Expense is active and assigned to the applicant's Grade/Designation
		case("Grade Wise KM Rate"): {
			ExpenseTypeCell=0;
			ActiveCell=1;
			Grade_DesignationCell=2;

			for(int k=1; k<=lastRow;k++) {
				String expenseName=expenseDetails.getRow(k).getCell(ExpenseTypeCell).getStringCellValue(); 
				if(expenseName.equalsIgnoreCase(ExpenseName)) { // comparing the expense name
					String Grade= expenseDetails.getRow(k).getCell(Grade_DesignationCell).getStringCellValue();
					if(Grade.equalsIgnoreCase(ApplicantGrade)) {
						boolean ExpenseStatus=expenseDetails.getRow(k).getCell(ActiveCell).getBooleanCellValue();
						if(ExpenseStatus) {
							RatePerKM=expenseDetails.getRow(k).getCell(3).getNumericCellValue();
							MaxKmLimit=expenseDetails.getRow(k).getCell(4).getNumericCellValue();
							break;								
						}
					}
				}
			}
			break;
		}
		case("Designation Wise KM Rate"): {
			ExpenseTypeCell=0;
			ActiveCell=1;
			Grade_DesignationCell=2;

			for(int k=1; k<=lastRow;k++) {
				String expenseName=expenseDetails.getRow(k).getCell(ExpenseTypeCell).getStringCellValue(); 
				if(expenseName.equalsIgnoreCase(ExpenseName)) { // comparing the expense name
					String Designation= expenseDetails.getRow(k).getCell(Grade_DesignationCell).getStringCellValue();
					if(Designation.equalsIgnoreCase(ApplicantDesignation)) {
						boolean ExpenseStatus=expenseDetails.getRow(k).getCell(ActiveCell).getBooleanCellValue();
						if(ExpenseStatus) {
							RatePerKM=expenseDetails.getRow(k).getCell(3).getNumericCellValue();
							MaxKmLimit=expenseDetails.getRow(k).getCell(4).getNumericCellValue();
							break;								
						}
					}
				}
			}
			break;
		}
					
		

		}
		return RatePerKM;

	}


	public static double Get_User_Max_KM_Limit(String ExpenseName,String SheetName) throws Exception {

		TravelExcelFIleHandler ex= new TravelExcelFIleHandler();
		
		String ApplicantGrade = ex.TravelSettlementGetSheet("SettlementApplication_User_Data").getRow(4).getCell(2).getStringCellValue();
		String ApplicantDesignation = ex.TravelSettlementGetSheet("SettlementApplication_User_Data").getRow(4).getCell(6).getStringCellValue();

		int ExpenseTypeCell=0;
		int ActiveCell=0;
		int Grade_DesignationCell=0;
		
		double MaxKmLimit=0;


		Sheet expenseDetails=ex.TravelAdminGetSheet(SheetName);
		int lastRow= expenseDetails.getLastRowNum();

		switch(SheetName) {
 
		// Validating where the Expense is active and assigned to the applicant's Grade/Designation
		case("Grade Wise KM Rate"): {
			ExpenseTypeCell=0;
			ActiveCell=1;
			Grade_DesignationCell=2;

			for(int k=1; k<=lastRow;k++) {
				String expenseName=expenseDetails.getRow(k).getCell(ExpenseTypeCell).getStringCellValue(); 
				if(expenseName.equalsIgnoreCase(ExpenseName)) { // comparing the expense name
					String Grade= expenseDetails.getRow(k).getCell(Grade_DesignationCell).getStringCellValue();
					if(Grade.equalsIgnoreCase(ApplicantGrade)) {
						boolean ExpenseStatus=expenseDetails.getRow(k).getCell(ActiveCell).getBooleanCellValue();
						if(ExpenseStatus) {
							MaxKmLimit=expenseDetails.getRow(k).getCell(4).getNumericCellValue();
							break;								
						}
					}
				}
			}
			break;
		}
		case("Designation Wise KM Rate"): {
			ExpenseTypeCell=0;
			ActiveCell=1;
			Grade_DesignationCell=2;

			for(int k=1; k<=lastRow;k++) {
				String expenseName=expenseDetails.getRow(k).getCell(ExpenseTypeCell).getStringCellValue(); 
				if(expenseName.equalsIgnoreCase(ExpenseName)) { // comparing the expense name
					String Designation= expenseDetails.getRow(k).getCell(Grade_DesignationCell).getStringCellValue();
					if(Designation.equalsIgnoreCase(ApplicantDesignation)) {
						boolean ExpenseStatus=expenseDetails.getRow(k).getCell(ActiveCell).getBooleanCellValue();
						if(ExpenseStatus) {
							MaxKmLimit=expenseDetails.getRow(k).getCell(4).getNumericCellValue();
							break;								
						}
					}
				}
			}
			break;
		}
					
		

		}
		return MaxKmLimit;

	}

	public static double Get_User_Expense_Limits_With_Category(String ExpenseName,String SheetName, String CityName) throws Exception {

		TravelExcelFIleHandler ex= new TravelExcelFIleHandler();
		
		String ApplicantGrade = ex.TravelSettlementGetSheet("SettlementApplication_User_Data").getRow(4).getCell(2).getStringCellValue();
		String ApplicantDesignation = ex.TravelSettlementGetSheet("SettlementApplication_User_Data").getRow(4).getCell(6).getStringCellValue();

		int ExpenseTypeCell=0;
		int ActiveCell=0;
		int Grade_DesignationCell=0;
		int AmountCell=0;

		double RatePerKM=0;
		double MaxKmLimit=0;
		double MaxAmountLimit=0;

		String CItyCategory = GetTravel_Settlement_Details.Get_Settlement_Application_City_Categoty(CityName);
		String CountryCategory = GetTravel_Settlement_Details.Get_Settlement_Application_City_Country_Categoty(CityName);			
		
		Sheet expenseDetails=ex.TravelAdminGetSheet(SheetName);
		int lastRow= expenseDetails.getLastRowNum();

		switch(SheetName) {
 
		// Validating where the Expense is active and assigned to the applicant's Grade/Designation
		case("Grade Wise KM Rate"): {
			ExpenseTypeCell=0;
			ActiveCell=1;
			Grade_DesignationCell=2;
					
			for(int k=1; k<=lastRow;k++) {
				String expenseName=expenseDetails.getRow(k).getCell(ExpenseTypeCell).getStringCellValue(); 
				if(expenseName.equalsIgnoreCase(ExpenseName)) { // comparing the expense name
					String Grade= expenseDetails.getRow(k).getCell(Grade_DesignationCell).getStringCellValue();
					if(Grade.equalsIgnoreCase(ApplicantGrade)) {
						boolean ExpenseStatus=expenseDetails.getRow(k).getCell(ActiveCell).getBooleanCellValue();
						if(ExpenseStatus) {
							RatePerKM=expenseDetails.getRow(k).getCell(3).getNumericCellValue();
							MaxKmLimit=expenseDetails.getRow(k).getCell(4).getNumericCellValue();
							MaxAmountLimit=RatePerKM*MaxKmLimit;
							break;								
						}
					}
				}
			}
			break;
		}
		case("Designation Wise KM Rate"): {
			ExpenseTypeCell=0;
			ActiveCell=1;
			Grade_DesignationCell=2;
			
			for(int k=1; k<=lastRow;k++) {
				String expenseName=expenseDetails.getRow(k).getCell(ExpenseTypeCell).getStringCellValue(); 
				if(expenseName.equalsIgnoreCase(ExpenseName)) { // comparing the expense name
					String Designation= expenseDetails.getRow(k).getCell(Grade_DesignationCell).getStringCellValue();
					if(Designation.equalsIgnoreCase(ApplicantDesignation)) {
						boolean ExpenseStatus=expenseDetails.getRow(k).getCell(ActiveCell).getBooleanCellValue();
						if(ExpenseStatus) {
							RatePerKM=expenseDetails.getRow(k).getCell(3).getNumericCellValue();
							MaxKmLimit=expenseDetails.getRow(k).getCell(4).getNumericCellValue();
							MaxAmountLimit=RatePerKM*MaxKmLimit;
							break;								
						}
					}
				}
			}
			break;
		}
		case("Desig City Wise Price Limit"): {
			ExpenseTypeCell=2;
			ActiveCell=1;
			Grade_DesignationCell=3;
			AmountCell=4;
			
			for(int rotation = 0;rotation<=12;rotation++) {
				String Actual_Category_Name=expenseDetails.getRow(0).getCell(rotation).getStringCellValue();				
				if(Actual_Category_Name.startsWith(CItyCategory)) {
					AmountCell = rotation;
					break;
				}
			}
			

			for(int k=1; k<=lastRow;k++) {
				String expenseName=expenseDetails.getRow(k).getCell(ExpenseTypeCell).getStringCellValue();
				String Designation= expenseDetails.getRow(k).getCell(Grade_DesignationCell).getStringCellValue();
				boolean ExpenseStatus=expenseDetails.getRow(k).getCell(ActiveCell).getBooleanCellValue();
				if(expenseName.equalsIgnoreCase(ExpenseName) && Designation.equalsIgnoreCase(ApplicantDesignation) &&  ExpenseStatus ==true) {				
					MaxAmountLimit=expenseDetails.getRow(k).getCell(AmountCell).getNumericCellValue();
					break;								
				}
			}
			break;
		}
		case("Grade City Wise Price Limit"): {
			ExpenseTypeCell=2;
			ActiveCell=1;
			Grade_DesignationCell=3;
			AmountCell=4;
			
			for(int rotation = 0;rotation<=12;rotation++) {
				String Actual_Category_Name=expenseDetails.getRow(0).getCell(rotation).getStringCellValue();				
				if(Actual_Category_Name.startsWith(CItyCategory)) {
					AmountCell = rotation;
					break;
				}
			}
			

			for(int k=1; k<=lastRow;k++) {
				String expenseName=expenseDetails.getRow(k).getCell(ExpenseTypeCell).getStringCellValue(); 
				if(expenseName.equalsIgnoreCase(ExpenseName)) { // comparing the expense name
					String Grade= expenseDetails.getRow(k).getCell(Grade_DesignationCell).getStringCellValue();
					if(Grade.equalsIgnoreCase(ApplicantGrade)) {
						boolean ExpenseStatus=expenseDetails.getRow(k).getCell(ActiveCell).getBooleanCellValue();
						if(ExpenseStatus) {
							MaxAmountLimit=expenseDetails.getRow(k).getCell(AmountCell).getNumericCellValue();
							break;								
						}
					}
				}
			}
			break;
		}
		case("Grade Wise Country rates"): {
			ExpenseTypeCell=2;
			ActiveCell=1;
			Grade_DesignationCell=3;
			AmountCell=4;
			
			for(int rotation = 0;rotation<=12;rotation++) {
				String Actual_Category_Name=expenseDetails.getRow(0).getCell(rotation).getStringCellValue();				
				if(Actual_Category_Name.startsWith(CountryCategory)) {
					AmountCell = rotation;
					break;
				}
			}
			

			for(int k=1; k<=lastRow;k++) {
				String expenseName=expenseDetails.getRow(k).getCell(ExpenseTypeCell).getStringCellValue(); 
				if(expenseName.equalsIgnoreCase(ExpenseName)) { // comparing the expense name
					String Grade= expenseDetails.getRow(k).getCell(Grade_DesignationCell).getStringCellValue();
					if(Grade.equalsIgnoreCase(ApplicantGrade)) {
						boolean ExpenseStatus=expenseDetails.getRow(k).getCell(ActiveCell).getBooleanCellValue();
						if(ExpenseStatus) {
							MaxAmountLimit=expenseDetails.getRow(k).getCell(AmountCell).getNumericCellValue();
							break;								
						}
					}
				}
			}
			break;
		}
		case("Designation Wise Country rates"): {
			ExpenseTypeCell=2;
			ActiveCell=1;
			Grade_DesignationCell=3;
			AmountCell=4;
			
			
			for(int rotation = 0;rotation<=12;rotation++) {
				String Actual_Category_Name=expenseDetails.getRow(0).getCell(rotation).getStringCellValue();				
				if(Actual_Category_Name.startsWith(CountryCategory)) {
					AmountCell = rotation;
					break;
				}
			}
			

			for(int k=1; k<=lastRow;k++) {
				String expenseName=expenseDetails.getRow(k).getCell(ExpenseTypeCell).getStringCellValue(); 
				if(expenseName.equalsIgnoreCase(ExpenseName)) { // comparing the expense name
					String Designation= expenseDetails.getRow(k).getCell(Grade_DesignationCell).getStringCellValue();
					if(Designation.equalsIgnoreCase(ApplicantDesignation)) {
						boolean ExpenseStatus=expenseDetails.getRow(k).getCell(ActiveCell).getBooleanCellValue();
						if(ExpenseStatus) {
							MaxAmountLimit=expenseDetails.getRow(k).getCell(AmountCell).getNumericCellValue();
							break;
						}
					}
				}
			}
			break;
		}
		case("Grade Wise Country rates-City"): {
			ExpenseTypeCell=0;
			ActiveCell=1;
			Grade_DesignationCell=2;
			AmountCell=3;
			
//			for(int rotation = 0;rotation<=12;rotation++) {
//				String Actual_Category_Name=expenseDetails.getRow(0).getCell(0).getStringCellValue();				
//				if(Actual_Category_Name.startsWith(Category)) {
//					CategoryCell = rotation;
//					break;
//				}
//			}
			

			for(int k=1; k<=lastRow;k++) {
				String expenseName=expenseDetails.getRow(k).getCell(ExpenseTypeCell).getStringCellValue(); 
				if(expenseName.equalsIgnoreCase(ExpenseName)) { // comparing the expense name
					String Grade= expenseDetails.getRow(k).getCell(Grade_DesignationCell).getStringCellValue();
					if(Grade.equalsIgnoreCase(ApplicantGrade)) {
						boolean ExpenseStatus=expenseDetails.getRow(k).getCell(ActiveCell).getBooleanCellValue();
						if(ExpenseStatus) {
							MaxAmountLimit=expenseDetails.getRow(k).getCell(AmountCell).getNumericCellValue();
							break;
						}
					}
				}
			}
			break;
		}

		}
		return MaxAmountLimit;

	}



}
