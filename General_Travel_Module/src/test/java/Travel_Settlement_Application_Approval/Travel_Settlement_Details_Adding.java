package Travel_Settlement_Application_Approval;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;

import All_Travel_Module_Creation_Data_Classes.Travel_Settlement_Application_Data;
import All_Travel_Module_Creation_Data_Classes.Travel_Settlement_Application_Data.Expense_Master_Settings;
import All_Travel_Module_Creation_Data_Classes.Travel_Settlement_Application_Data.GetTravel_Settlement_Details;
import All_Travel_Module_Creation_Data_Classes.Travel_Settlement_Application_Data.Write_Travel_Settlement_Details;
import BaseSetup.DriverSetup;
import CommonClasses.TravelExcelFIleHandler;

public class Travel_Settlement_Details_Adding {


	public static String UploadImageFile = System.getProperty("user.dir")+ ("\\Travel_Files\\Travel_Issues_Pictures\\Testing Upload Files\\Test Upload File.png");

	static TravelExcelFIleHandler ex = new TravelExcelFIleHandler();
	static DriverSetup ds = new DriverSetup();
	//static List<Double> Limit_Amounts = new ArrayList<Double>();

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


	public static void Travel_Settlement_Applicant_Expense_Details_Adding(String ExpenseDetailsTableXpath,String FolderName) throws Exception {
		ds.ImpWait(5);

		double Self_Paid_Amount = 0;
		double Company_Paid_Amount = 0;


		// Expense Page Side Columns mapping
		int Expense_Type_Column = 0,City_Column = 0,Travel_Mode_Column = 0,For_Date_Column = 0,From_Time_Column = 0,To_Time_Column = 0,Duration_Column = 0,No_of_Days_Column = 0,Limit_Amount_Column = 0,
				Expense_KM_Column = 0,Expense_Amount_Column = 0,Diff_Amount_Column = 0,Self_Pay_Column = 0,Comments_Column = 0,Receipt_Missing_Column = 0,Guest_Name_Column = 0,Other_Employee_Column = 0,
				Upload_File_Column = 0,Add_Column = 0,Delete_Column = 0;

		// Expense Page Side Columns Visibility
		boolean Expense_Type_Column_Visibile = false,City_Column_Visibile = false,Travel_Mode_Column_Visibile = false,For_Date_Column_Visibile = false,From_Time_Column_Visibile = false,
				To_Time_Column_Visibile = false,Duration_Column_Visibile = false,No_of_Days_Column_Visibile = false,Limit_Amount_Column_Visibile = false,Expense_KM_Column_Visibile = false,
				Expense_Amount_Column_Visibile = false,Diff_Amount_Column_Visibile = false,Self_Pay_Column_Visibile = false,Comments_Column_Visibile = false,
				Receipt_Missing_Column_Visibile = false,Guest_Name_Column_Visibile = false,Other_Employee_Column_Visibile = false,Add_Column_Visibile = false,Delete_Column_Visibile = false;

		// Expense Page Side Columns Enabled
		boolean Travel_Mode_Column_Enabled = false,For_Date_Column_Enabled = false,From_Time_Column_Enabled = false,To_Time_Column_Enabled = false,Duration_Column_Enabled = false,
				No_of_Days_Column_Enabled = false,Limit_Amount_Column_Enabled = false,Expense_KM_Column_Enabled = false,Expense_Amount_Column_Enabled = false,Diff_Amount_Column_Enabled = false,
				Self_Pay_Column_Enabled = false,Comments_Column_Enabled = false,Receipt_Missing_Column_Enabled = false,Guest_Name_Column_Enabled = false,Other_Employee_Column_Enabled = false,
				Upload_File_Column_Enabled = false,Add_Column_Enabled = false,Delete_Column_Enabled = false;


		int Total_Expenses_Table_Headers = ds.xTotalRecords(ExpenseDetailsTableXpath+ "//tr[1]/th");
		// Column data allocation for loop end
		for (int i = 1; i <= Total_Expenses_Table_Headers; i++) {
			String HeaderName = ds.XpGetText(ExpenseDetailsTableXpath+ "//tr[1]/th[" + i + "]");
			boolean visible = ds.xDisplayed(ExpenseDetailsTableXpath+ "//tr[1]/th[" + i + "]");
			boolean enabled = ds.xEnabled(ExpenseDetailsTableXpath+ "//tr[1]/th[" + i + "]");


			if (HeaderName.contains("Expense Type")) { Expense_Type_Column = i; Expense_Type_Column_Visibile = visible;}
			else if (HeaderName.contains("City")) { City_Column = i; City_Column_Visibile = visible; }
			else if (HeaderName.contains("Travel Mode")) { Travel_Mode_Column = i; Travel_Mode_Column_Visibile = visible; Travel_Mode_Column_Enabled = enabled;}
			else if (HeaderName.contains("For Date")) { For_Date_Column = i; For_Date_Column_Visibile = visible; For_Date_Column_Enabled = enabled;}
			else if (HeaderName.contains("From Time")) { From_Time_Column = i; From_Time_Column_Visibile = visible; From_Time_Column_Enabled = enabled;}
			else if (HeaderName.contains("To Time")) { To_Time_Column = i; To_Time_Column_Visibile = visible; To_Time_Column_Enabled = enabled;}
			else if (HeaderName.contains("Duration")) { Duration_Column = i; Duration_Column_Visibile = visible; Duration_Column_Enabled = enabled;}
			else if (HeaderName.contains("No of Days")) { No_of_Days_Column = i; No_of_Days_Column_Visibile = visible; No_of_Days_Column_Enabled = enabled;}
			else if (HeaderName.contains("Limit Amount")) { Limit_Amount_Column = i; Limit_Amount_Column_Visibile = visible; Limit_Amount_Column_Enabled = enabled;}
			else if (HeaderName.contains("Expense KM")) { Expense_KM_Column = i; Expense_KM_Column_Visibile = visible; Expense_KM_Column_Enabled = enabled;}
			else if (HeaderName.contains("Expense Amount")) { Expense_Amount_Column = i; Expense_Amount_Column_Visibile = visible; Expense_Amount_Column_Enabled = enabled;}
			else if (HeaderName.contains("Diff Amount")) { Diff_Amount_Column = i; Diff_Amount_Column_Visibile = visible; Diff_Amount_Column_Enabled = enabled;}
			else if (HeaderName.contains("Self Pay")) { Self_Pay_Column = i; Self_Pay_Column_Visibile = visible; Self_Pay_Column_Enabled = enabled;}
			else if (HeaderName.contains("Comments") || HeaderName.contains("Description")) { Comments_Column = i; Comments_Column_Visibile = visible; Comments_Column_Enabled = enabled;}
			else if (HeaderName.contains("Receipt Missing")) { Receipt_Missing_Column = i; Receipt_Missing_Column_Visibile = visible; Receipt_Missing_Column_Enabled = enabled;}
			else if (HeaderName.contains("Guest Name")) { Guest_Name_Column = i; Guest_Name_Column_Visibile = visible; Guest_Name_Column_Enabled = enabled;}
			else if (HeaderName.contains("Other-Employee")) { Other_Employee_Column = i; Other_Employee_Column_Visibile = visible; Other_Employee_Column_Enabled = enabled;}
			else if (HeaderName.contains("Upload File")) { Upload_File_Column = i;}
			else if (HeaderName.contains("Add")) { Add_Column = i; Add_Column_Visibile = visible; Add_Column_Enabled = enabled;}
			else if (HeaderName.contains("Delete")) { Delete_Column = i; Delete_Column_Visibile = visible; Delete_Column_Enabled = enabled;}
		}

		int totalExpeses = GetTravel_Settlement_Details.get_Settlement_Total_Expenses_Records();
		for (int Creation = 1; Creation <= totalExpeses; Creation++) {

			int Expense_Details_ID = (int) GetTravel_Settlement_Details.get_Settlement_Expense_Type_ID(Creation);
			String Expense_Type = GetTravel_Settlement_Details.get_Settlement_Expense_Type(Creation);
			String City = GetTravel_Settlement_Details.get_Settlement_Expense_City(Creation);
			boolean Travel_Mode_Fillup = GetTravel_Settlement_Details.get_Settlement_Expense_Travel_Mode_Fill_Up(Creation);
			String For_Date = GetTravel_Settlement_Details.get_Settlement_Expense_For_Date(Creation);
			LocalDateTime From_Time = GetTravel_Settlement_Details.get_Settlement_Expense_From_Time(Creation);
			LocalDateTime To_Time = GetTravel_Settlement_Details.get_Settlement_Expense_To_Time(Creation);
			double Duration =ds.TimeToDecimalValue(GetTravel_Settlement_Details.get_Settlement_Expense_Duration(Creation));
			double No_of_Days = GetTravel_Settlement_Details.get_Settlement_Expense_No_of_Days(Creation);
			double Expense_KM = GetTravel_Settlement_Details.get_Settlement_Expense_Expense_KM(Creation);
			int Expense_Amount = (int)GetTravel_Settlement_Details.get_Settlement_Expense_Expense_Amount(Creation);
			boolean Self_Pay = GetTravel_Settlement_Details.get_Settlement_Expense_Self_Pay(Creation);
			String Comments = GetTravel_Settlement_Details.get_Settlement_Expense_Comments(Creation);
			boolean Receipt_Missing = GetTravel_Settlement_Details.get_Settlement_Expense_Receipt_Missing(Creation);
			boolean Guest_Name_Avaialble = GetTravel_Settlement_Details.get_Settlement_Expense_Guest_Name_Available(Creation);
			String Guest_Name = GetTravel_Settlement_Details.get_Settlement_Expense_Guest_Name(Creation);
			boolean Other_Employee_Avaialble = GetTravel_Settlement_Details.get_Settlement_Expense_Other_Employee_Available(Creation);
			String Other_Employee = GetTravel_Settlement_Details.get_Settlement_Expense_Other_Employee(Creation);
			boolean GST_Add = GetTravel_Settlement_Details.get_Settlement_Expense_GST_Add(Creation);
			String GST_No = GetTravel_Settlement_Details.get_Settlement_Expense_GST_No(Creation);
			double SGST_Amount = GetTravel_Settlement_Details.get_Settlement_Expense_SGST_Amount(Creation);
			double CGST_Amount = GetTravel_Settlement_Details.get_Settlement_Expense_CGST_Amount(Creation);
			double IGST_Amount = GetTravel_Settlement_Details.get_Settlement_Expense_IGST_Amount(Creation);

			// Getting the Given Expense Master data
			int MasterRowNo = 0;
			{
				int Total_Expenses_In_Master = Expense_Master_Settings.get_Expense_Master_Total_Expense_In_Excel();
				for (int find = 1; find <= Total_Expenses_In_Master; find++) {
					String ExpenseName = Expense_Master_Settings.get_Expense_Master_Expense_Type_Name(find);
					if (Expense_Type.equalsIgnoreCase(ExpenseName)) {
						MasterRowNo = find;
						break;
					}
				}
			}

			// Getting the Expense Master Settings Details

			boolean Show_From_Time_Setting = Expense_Master_Settings.get_Expense_Master_Show_From_Time_Setting(MasterRowNo);
			boolean City_Category_Wise_Setting = Expense_Master_Settings.get_Expense_Master_City_Category_Wise_Setting(MasterRowNo);
			boolean Expense_Amount_Grade_Setting = Expense_Master_Settings.get_Expense_Master_Expense_Amount_Grade_Setting(MasterRowNo);
			boolean Expense_Amount_Designation_Setting = Expense_Master_Settings.get_Expense_Master_Expense_Amount_Designation_Setting(MasterRowNo);
			boolean Add_to_Overlimit_Setting = Expense_Master_Settings.get_Expense_Master_Add_to_Overlimit_Setting(MasterRowNo);
			boolean Pre_Post_Date_disable_Setting = Expense_Master_Settings.get_Expense_Master_Pre_Post_Date_disable_Setting(MasterRowNo);
			boolean Fuel_Rate_Setting = Expense_Master_Settings.get_Expense_Master_Fuel_Rate_Setting(MasterRowNo);
			boolean Paid_Percentage_When_Receipt_Missing_Setting = Expense_Master_Settings.get_Expense_Master_Paid_Percentage_When_Receipt_Missing_Setting(MasterRowNo);
			boolean Display_Travel_Mode_Setting = Expense_Master_Settings.get_Expense_Master_Display_Travel_Mode_Setting(MasterRowNo);
			boolean GST_Applicable_Setting = Expense_Master_Settings.get_Expense_Master_GST_Applicable_Setting(MasterRowNo);
			boolean No_of_Days_Setting = Expense_Master_Settings.get_Expense_Master_No_of_Days_Setting(MasterRowNo);
			boolean Guest_Name_Setting = Expense_Master_Settings.get_Expense_Master_Guest_Name_Setting(MasterRowNo);
			String Effective_date_Setting = Expense_Master_Settings.get_Expense_Master_Effective_date_Setting(MasterRowNo);
			String Expense_Limits_Sheet_Name = Expense_Master_Settings.get_Expense_Master_Expense_Limits_For_CIty_Sheet_Name(MasterRowNo);
			double Paid_Percentage_Value = Expense_Master_Settings.get_Expense_Master_Paid_Percentage_Value(MasterRowNo);

			//// Filling the Travel settlement Application Expense details

			int CurrentFillingRow = 1 + Creation;
			String BaseXpath = ExpenseDetailsTableXpath+ "/tbody/tr[" + CurrentFillingRow + "]";

			// Selecting the Expense Type
			if (Expense_Type_Column_Visibile == true) {
				try {
					ds.xDropDownSelect(BaseXpath + "/td[" + Expense_Type_Column + "]/select", Expense_Type);
					ds.makeGreen("x", BaseXpath + "/td[" + Expense_Type_Column + "]/select");
				} catch (Exception e) {
					ds.makeRed("x", BaseXpath + "/td[" + Expense_Type_Column + "]/select");
					ds.TakeScreenshotOnImage("Unabel to select the Expense "+Expense_Type, "Unabel to select the Expense "+Expense_Type,FolderName);
					break;
				}

			}

			// Selecting the City
			if (City_Column_Visibile == true) {
				ds.xDropDownSelect(BaseXpath + "/td[" + City_Column + "]/select", City);
				ds.makeGreen("x", BaseXpath + "/td[" + City_Column + "]/select");
			}

			// Travel_Mode Enable Validation
			if (Travel_Mode_Column_Visibile == true) {
				if (Display_Travel_Mode_Setting == true) {
					Travel_Mode_Column_Enabled = ds.xEnabled(BaseXpath + "/td[" + Travel_Mode_Column + "]//select");
					if (Travel_Mode_Column_Enabled == true) {
						ds.makeGreen("x", BaseXpath + "/td[" + Travel_Mode_Column + "]//select");
					} else {
						ds.makeRed("x", BaseXpath + "/td[" + Travel_Mode_Column + "]//select");
					}
				}
				if (Display_Travel_Mode_Setting == false) {
					if (Travel_Mode_Column_Enabled == false) {
						ds.makeGreen("x", BaseXpath + "/td[" + Travel_Mode_Column + "]//select");
					} else {
						ds.makeRed("x", BaseXpath + "/td[" + Travel_Mode_Column + "]//select");
					}
				}
			}

			// Guest_Name_Setting
			if (Guest_Name_Column_Visibile == true && Guest_Name_Setting == true) {
				Guest_Name_Column_Enabled = ds.xEnabled(BaseXpath + "/td[" + Guest_Name_Column + "]//textarea");
				if (Guest_Name_Avaialble == true) {
					boolean guest_option_checked = ds.idSeleced("ctl00_ContentPlaceHolder3_chk_Guestname");
					if (guest_option_checked == false) {
						ds.idClick("ctl00_ContentPlaceHolder3_chk_Guestname");
						guest_option_checked = ds.idSeleced("ctl00_ContentPlaceHolder3_chk_Guestname");
					}
					Guest_Name_Column_Enabled = ds.xEnabled(BaseXpath + "/td[" + Guest_Name_Column + "]//textarea");
					if (guest_option_checked == true) {
						// column Validation
						if (Guest_Name_Column_Enabled == true) {
							ds.makeGreen("x", BaseXpath + "/td[" + Guest_Name_Column + "]//textarea");
							ds.xSendkeys(BaseXpath + "/td[" + Guest_Name_Column + "]//textarea", Guest_Name);
						} else {
							ds.makeRed("x", BaseXpath + "/td[" + Guest_Name_Column + "]//textarea");
						}
					}
				}
			}


			// Other_Employee_Avaialble
			if (Other_Employee_Column_Visibile == true && Other_Employee_Avaialble == true) {
				boolean Other_Employee_option_checked = ds.idSeleced("ctl00_ContentPlaceHolder3_chk_multi_emp");
				if (Other_Employee_option_checked == false) {
					ds.idClick("ctl00_ContentPlaceHolder3_chk_multi_emp");
					Other_Employee_option_checked = ds.idSeleced("ctl00_ContentPlaceHolder3_chk_multi_emp");
				}
				Other_Employee_Column_Enabled = ds.xEnabled(BaseXpath + "/td[" + Other_Employee_Column + "]//select");
				if (Other_Employee_option_checked == true) {
					// column Validation
					if (Other_Employee_Column_Enabled == true) {
						ds.makeGreen("x", BaseXpath + "/td[" + Other_Employee_Column + "]//select");
						ds.xSendkeys(BaseXpath + "/td[" + Other_Employee_Column + "]//select", Other_Employee);
					} else {
						ds.makeRed("x", BaseXpath + "/td[" + Other_Employee_Column + "]//select");
					}
				}
			}

			// Selecting From Date
			if (For_Date_Column_Visibile) {
				ds.xDropDownSelect(BaseXpath + "/td[" + For_Date_Column + "]/select", (For_Date));
				ds.makeGreen("x", BaseXpath + "/td[" + For_Date_Column + "]/select");
			}

			// Show_From_Time_Setting validation
			if (From_Time_Column_Visibile== true && To_Time_Column_Visibile== true) {
				String fromXpath = BaseXpath + "/td[" + From_Time_Column + "]/input";
				String toXpath = BaseXpath + "/td[" + To_Time_Column + "]/input";

				From_Time_Column_Enabled = ds.xEnabled(fromXpath);
				To_Time_Column_Enabled = ds.xEnabled(toXpath);

				if(From_Time_Column_Enabled && To_Time_Column_Enabled) {
					if (Show_From_Time_Setting) {
						ds.xSendkeysTime(fromXpath , From_Time);
						ds.xSendkeysTime(toXpath , To_Time);
						ds.makeGreen("x", fromXpath);
						ds.makeGreen("x", toXpath);
					} else {
						ds.makeRed("x", fromXpath);
						ds.makeRed("x", toXpath);
						ds.TakeScreenshotOnImage("From and To Time Validation showing Wrong for the "+Expense_Type,"showing Disabled for Enabled Settings ",FolderName);
					}
				} else if (!From_Time_Column_Enabled && !To_Time_Column_Enabled) {
					if (!Show_From_Time_Setting) {
						ds.makeGreen("x", fromXpath);
						ds.makeGreen("x", toXpath);
					} else {
						ds.makeRed("x", fromXpath);
						ds.makeRed("x", toXpath);
						ds.TakeScreenshotOnImage("From and To Time Validation showing Wrong for the "+Expense_Type,"showing Enabled for Disabled Settings ",FolderName);
					}
				}
			}

			// No_of_Days_Setting
			if (No_of_Days_Column_Visibile== true) {
				No_of_Days_Column_Enabled = ds.xEnabled(BaseXpath + "/td[" + No_of_Days_Column + "]/input[1]");
				if (No_of_Days_Setting == true) {
					if (No_of_Days_Column_Enabled == true) {
						ds.makeGreen("x", BaseXpath + "/td[" + No_of_Days_Column + "]/input[1]");
						ds.xSendkeys(BaseXpath + "/td[" + No_of_Days_Column + "]/input[1]", String.valueOf(No_of_Days));

					} else {
						ds.makeRed("x", BaseXpath + "/td[" + No_of_Days_Column + "]/input[1]");
						ds.TakeScreenshotOnImage("No_of_Days_Setting Validation showing Wrong for the "+Expense_Type,"showing Disabled for Enabled Settings ",FolderName);
					}
				}
				if (No_of_Days_Setting == false) {
					if (No_of_Days_Column_Enabled == false) {
						ds.makeGreen("x", BaseXpath + "/td[" + No_of_Days_Column + "]/input[1]");
					} else {
						ds.makeRed("x", BaseXpath + "/td[" + No_of_Days_Column + "]/input[1]");
						ds.TakeScreenshotOnImage("No_of_Days_Setting Validation showing Wrong for the "+Expense_Type,"showing Enabled for Disabled Settings ",FolderName);
					}
				}
			}

			// Limit Amounts
			double MaxLimitExpenseAmount = Double.valueOf(ds.XpGetAttriVal(BaseXpath + "/td[" + Limit_Amount_Column + "]/input[2]", "value"));
			double ExpMaxLimitExpenseAmount = (int) Get_User_Expense_Limits_for_Travel_Settlemetns.Get_User_Expense_Limits_With_Category(Expense_Type, Expense_Limits_Sheet_Name,City);
			double RatePerKM = Get_User_Expense_Limits_for_Travel_Settlemetns.Get_User_Rate_Per_KM(Expense_Type, Expense_Limits_Sheet_Name);
			Write_Travel_Settlement_Details.put_Settlement_Expense_Limit_Amount(Creation,ExpMaxLimitExpenseAmount);


			// Fuel_Rate_Setting
			if (Fuel_Rate_Setting == true) {

				if(Expense_KM_Column_Visibile==false || Expense_KM_Column_Enabled == false) {
					ds.makeRed("x", BaseXpath + "/td[" + Expense_KM_Column + "]/input");
					ds.TakeScreenshotOnImage("For Expense "+Expense_Type+" Fuel Type Column was Not Working","",FolderName);

				}else {
					ds.makeGreen("x", BaseXpath + "/td[" + Expense_KM_Column + "]/input");
				}
				ds.xSendkeys(BaseXpath + "/td[" + Expense_KM_Column + "]/input", String.valueOf(Expense_KM));
				ds.makeGreen("x", BaseXpath + "/td[" + Expense_KM_Column + "]/input");
				Thread.sleep(500);

				double ExpenseAmountForFuel = RatePerKM*Expense_KM;
				Write_Travel_Settlement_Details.put_Settlement_Expense_Expense_Amount(Creation, ExpenseAmountForFuel);
				Expense_Amount = (int)ExpenseAmountForFuel;
			}

			// Expense_Amount_Column_Visibile
			if (Fuel_Rate_Setting == false) {
				if( Expense_Amount_Column_Visibile = true && Expense_Amount_Column_Enabled ==true) {
					ds.xSendkeys(BaseXpath + "/td[" + Expense_Amount_Column + "]//input[1]",String.valueOf(Expense_Amount));
					ds.makeGreen("x", BaseXpath + "/td[" + Expense_Amount_Column + "]//input[1]");
				}
				else {
					ds.makeRed("x", BaseXpath + "/td[" + Expense_Amount_Column + "]//input[1]");
					ds.TakeScreenshotOnImage("For Expense "+Expense_Type+" Expense Column was Not Working","",FolderName);
				}
			}


			// Max Limit Validation 
			if ((int)MaxLimitExpenseAmount == (int)ExpMaxLimitExpenseAmount) {
				ds.makeGreen("x", BaseXpath + "/td[" + Limit_Amount_Column + "]//input[1]");
			}
			else {
				ds.makeRed("x", BaseXpath + "/td[" + Limit_Amount_Column + "]//input[1]");
				String Issue =("Showing Max Limit of Expense Amount :" + MaxLimitExpenseAmount);
				Issue=Issue+"\n "+("Expected Max Limit of Expense Amount :" + ExpMaxLimitExpenseAmount);
				ds.TakeScreenshotOnImage("Max Limit Amounts showing Wrong for the Travel Expense "+Expense_Type+" in the "+Creation+ " Record ", Issue, FolderName);
			}


			// Self option
			if (Self_Pay_Column_Visibile) {
				if (Self_Pay == true) {
					ds.xClick(BaseXpath + "/td[" + Self_Pay_Column + "]/input");
				}
			}

			// Adding the Comment
			if (Comments_Column_Visibile) {
				ds.xSendkeys(BaseXpath + "/td[" + Comments_Column + "]/textarea", Comments);
				ds.makeGreen("x",BaseXpath + "/td[" + Comments_Column + "]/textarea");
			}

			// Receipt Missing selection
			if (Receipt_Missing_Column_Visibile = true && Receipt_Missing == true) {
				ds.xClick(BaseXpath + "/td[" + Receipt_Missing_Column + "]/input");

				// Paid_Percentage_When_Receipt_Missing_Setting
				if (Paid_Percentage_When_Receipt_Missing_Setting == true && (Paid_Percentage_Value>0 &&Paid_Percentage_Value<100)) {
					String ExpectedPercentagee = "100";
					try {
						ExpectedPercentagee = ds.GetAlertText();
						ds.acceptAlert();
					} catch (Exception e) {
						ds.TakeScreenshotOnImage("Not showing the Deduction Percentage Alert Message for the Expense "+Expense_Type, "",FolderName);
					}
					int Percentage = ds.GetNumBeforeSpecialChar(ExpectedPercentagee);
					//Expense_Amount = (Expense_Amount / 100) * Percentage;
					ExpMaxLimitExpenseAmount = (ExpMaxLimitExpenseAmount / 100) * Percentage;
					if (!(Percentage == Paid_Percentage_Value)) {
						ds.TakeScreenshotOnImage("Deduction percentage for "+Expense_Type+" Was Showing Wrong", "Expected Percentage ="+Paid_Percentage_Value+" ,Actual Percentage ="+Percentage,FolderName);
					}
				}
			} else {
				ds.xSendFile(BaseXpath + "/td[" + Upload_File_Column + "]//input[1]", UploadImageFile);
			}




			// Pre_Post_Date_disable_Setting
			if (Pre_Post_Date_disable_Setting == true) {

			}

			// GST_Applicable_Setting
			if (GST_Applicable_Setting == true) {
				if (GST_Add == true) {

				}

			}
			//Limit_Amounts.add(ExpMaxLimitExpenseAmount);
			Write_Travel_Settlement_Details.put_Settlement_Expense_Limit_Amount(Creation,ExpMaxLimitExpenseAmount);
			ds.xClick(BaseXpath + "/td[" + Add_Column + "]//img");// Click on Add Button

			// Add_to_Overlimit_Setting
			if (Add_to_Overlimit_Setting == false) {

			}

			Thread.sleep(500);
			double Total_Amount = Double.valueOf(ds.XpGetText(BaseXpath + "/td[" + Expense_Amount_Column + "]//span[1]"));

			if (Self_Pay == true) {
				Self_Paid_Amount = Self_Paid_Amount + Total_Amount;
			} else {
				Company_Paid_Amount = Company_Paid_Amount + Total_Amount;
			}

			// Difference Amount Validation
			double Diff_Amount = Double.valueOf(ds.XpGetText(BaseXpath + "/td[" + Diff_Amount_Column + "]//span[1]"));
			Write_Travel_Settlement_Details.put_Settlement_Expense_Diff_Amount(Creation,Diff_Amount);

			int Exp_Diff_Ammount = 0;
			String Nolimit = ds.XpGetText(BaseXpath + "/td[" + Diff_Amount_Column + "]//span[1]");

			
			double Expected_Expense_Amount = (Double.valueOf(ds.XpGetText(BaseXpath + "/td[" + Expense_Amount_Column + "]//span[1]")));			
			if((int)Expected_Expense_Amount == Expense_Amount) {
				ds.makeGreen("x", (BaseXpath + "/td[" + Expense_Amount_Column + "]//span[1]"));
			}else {
				ds.makeRed("x", (BaseXpath + "/td[" + Expense_Amount_Column + "]//span[1]"));
				ds.TakeScreenshotOnImage("Expense Amount showing wrong For "+Expense_Type+" ", "Expected Expense Amount ="+Expense_Amount+" ,Actual Expense Amount ="+Expense_Amount,FolderName);
			}
			
			
			if((ExpMaxLimitExpenseAmount ==0) || Nolimit.equalsIgnoreCase("No Limit")) {
				Exp_Diff_Ammount = 0;
			}else {
				Exp_Diff_Ammount = (int) (ExpMaxLimitExpenseAmount - Total_Amount);
			}

			if ((int)Diff_Amount == Exp_Diff_Ammount) {
				ds.makeGreen("x", (BaseXpath + "/td[" + Diff_Amount_Column + "]//span[1]"));
			}
			else {
				ds.makeRed("x", (BaseXpath + "/td[" + Diff_Amount_Column + "]//span[1]"));
				String Issues="";

				Issues=Issues+"\n "+("Paid_Percentage_When_Receipt_Missing_Setting : "+ Paid_Percentage_When_Receipt_Missing_Setting);
				Issues=Issues+"\n "+("Paid_Percentage_Value : " + Paid_Percentage_Value);
				Issues=Issues+"\n "+("Expected Limit Amount : " + ExpMaxLimitExpenseAmount);
				Issues=Issues+"\n "+("Actual Limit Amount : " + MaxLimitExpenseAmount);
				Issues=Issues+"\n "+("Expected Difference Amount : " + Exp_Diff_Ammount);
				Issues=Issues+"\n "+("Actual Difference Amount : " + Diff_Amount);
				ds.TakeScreenshotOnImage("Limit and Difference Amounts showing wrong in "+Expense_Type+" Expense_Type ",Issues, FolderName);
			}

			// TODO Duration validation
			if (Duration_Column_Visibile && From_Time_Column_Enabled && To_Time_Column_Enabled) {

			}
		}

		Travel_Settlement_Application_Data.put_Settlement_Total_Self_Paid_Amount(Self_Paid_Amount);
		Travel_Settlement_Application_Data.put_Settlement_Company_Paid_Amount(Company_Paid_Amount);

		System.out.println("Self Paid Amount :" + Self_Paid_Amount);
		System.out.println("Company Paid Amount :" + Company_Paid_Amount);
		System.out.println("Total Expense Incurred Amount :" + (Self_Paid_Amount + Company_Paid_Amount));

	}


}
