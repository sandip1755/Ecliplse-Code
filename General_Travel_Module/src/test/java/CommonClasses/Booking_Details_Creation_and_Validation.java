package CommonClasses;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;

import All_Travel_Module_Creation_Data_Classes.Travel_Application_Data.TravelBookingDetails;
import All_Travel_Module_Creation_Data_Classes.Travel_User_Details;
import BaseSetup.DriverSetup;

public class Booking_Details_Creation_and_Validation {

	static DriverSetup ds = new DriverSetup();
	static ArrayList<Integer> Records = new ArrayList<Integer>();
	static ArrayList<Integer> TravelHelpDeskRecords = new ArrayList<Integer>();


	public static void Travel_Booking_Details_Validation(String UptoBookingTableXpath, String FolderName) throws Exception {

		//table[@id='ctl00_ContentPlaceHolder3_Grv_Other']/tbody/tr

		// getting the total Booking details in the Applicant Excel File
		int totalBokingDetailsInExcelFile = (int) TravelBookingDetails.get_Total_Travel_Booking_Records();
		boolean Booking_Details_Found = false;
		boolean NullBookingValues = false;
		String Issues = "";
		boolean pic = false;
		int record = 0;
		
		int Total_Booking_Details_Matched = 0;
		int totalRecordsInTablePage = 0;

		String RecordsTableXpath = UptoBookingTableXpath+"/tbody//tr[@class='middle_table']";
		totalRecordsInTablePage = ds.xTotalRecords(RecordsTableXpath);
		int totalRecordsInTable = ds.xTotalRecords(RecordsTableXpath)*2;
		
		
		
		// Booking details Columns
		int Mode_Column=0,From_Date_Column=0,To_Date_Column=0, From_Time_Column=0, To_Time_Column=0, Description_Column=0, Amount_Column=0, Self_Pay_Column=0, Add_Column=0,Delete_Column=0;		
		boolean Mode_Column_Visible=false,From_Date_Column_Visible=false,To_Date_Column_Visible=false, From_Time_Column_Visible=false, 
				To_Time_Column_Visible=false, Description_Column_Visible=false, Amount_Column_Visible=false, Self_Pay_Column_Visible=false, Add_Column_Visible=false,Delete_Column_Visible=false;

		for (int i = 1; i <= totalRecordsInTablePage; i++) {

			Issues = "";
			pic = false;

			int ExcelRow=0;


			String Actual_Mode = "";
			String Actual_OuterDescription = "";
			String Actual_From_Date =  "";
			String Actual_To_Date  =  "";
			String Actual_From_Time  =  "";
			String Actual_To_Time  = "";
			double Actual_Amount  = 0;
			String Actual_Self_Pay  = "";
			//boolean Upload_File=false;
			String Booked_Status="";
			String Booked_by="";
			String Booking_Date="";
			String Current_Date= Travel_User_Details.get_Applicant_Today_Date();

			String Xpath_Of_The_Record = "";
			String Xpath_Of_The_Booking_Details = "";

			
			if(i==1) {
				for (int header = 1; header <= ds.xTotalRecords(UptoBookingTableXpath+"/tbody//th"); header++) {
					String HeaderName = ds.XpGetText(UptoBookingTableXpath+"/tbody//th["+header+"]");
					boolean visisble = ds.xDisplayed(UptoBookingTableXpath+"/tbody//th["+header+"]");

					if(HeaderName.contains("Mode")) {Mode_Column=header;	Mode_Column_Visible=visisble;}
					else if(HeaderName.contains("From Date")) {From_Date_Column=header;From_Date_Column_Visible=visisble;}
					else if(HeaderName.contains("To Date")) {To_Date_Column=header;	To_Date_Column_Visible=visisble;}
					else if(HeaderName.contains("From Time")) {From_Time_Column=header; From_Time_Column_Visible=visisble;}
					else if(HeaderName.contains("To Time")) {To_Time_Column=header;To_Time_Column_Visible=visisble;}
					else if(HeaderName.contains("Description")) {Description_Column=header; Description_Column_Visible=visisble;}
					else if(HeaderName.contains("Amount")) {Amount_Column=header;Amount_Column_Visible=visisble;}
					else if(HeaderName.contains("Self Pay")) {Self_Pay_Column=header; Self_Pay_Column_Visible=visisble;}
					else if(HeaderName.contains("Add")) {Add_Column=header;	Add_Column_Visible=visisble;}
					else if(HeaderName.contains("Delete")) {Delete_Column=header;Delete_Column_Visible=visisble;}

				}	


				for(int recc =1;recc<=totalRecordsInTable;recc++) {
					Records.add(recc);
				}
			}

			// Actual Data
			ds.ImpWait(0);
			try {
				Xpath_Of_The_Record = RecordsTableXpath + "[" + (i) + "]";
				Xpath_Of_The_Booking_Details =Xpath_Of_The_Record+ "/following-sibling::tr[1]";

				Actual_Mode = ds.XpGetText(Xpath_Of_The_Record + "/td["+Mode_Column+"]");
				Actual_OuterDescription = ds.XpGetText(Xpath_Of_The_Record + "/td["+Description_Column+"]");
				Actual_From_Date = ds.XpGetText(Xpath_Of_The_Record + "/td["+From_Date_Column+"]");
				
				try {
					Actual_To_Date  = ds.XpGetText(Xpath_Of_The_Record + "/td["+To_Date_Column+"]");						
				} catch (Exception e) {	}
				try {
					Actual_From_Time  = ds.XpGetText(Xpath_Of_The_Record + "/td["+From_Time_Column+"]");
				} catch (Exception e) {	}
				try {
					Actual_To_Time  = ds.XpGetText(Xpath_Of_The_Record + "/td["+To_Time_Column+"]");
				} catch (Exception e) {	}
				try {
					Actual_Amount  =Double.valueOf(ds.XpGetText(Xpath_Of_The_Record + "/td["+Amount_Column+"]"));
				} catch (Exception e) {	}
				try {
					Actual_Self_Pay  = ds.XpGetText(Xpath_Of_The_Record + "/td["+Self_Pay_Column+"]");
				} catch (Exception e) {	}
			} catch (Exception e) {				}

			// Expected data
			String Mode = "";
			String From_Date = "";
			String To_Date  = "";
			String From_Time  ="";
			String To_Time  = "";
			String Outer_Description  = "";
			double Amount  = 0;
			boolean Self_Pay  = false;
			boolean Booking_Details_Availability = false;

			// Finding the Xpath with matching details
			for (int xfind = 1; xfind <=totalBokingDetailsInExcelFile ; xfind++) {
					Mode = TravelBookingDetails.get_Travel_Booking_Mode(xfind);
					From_Date = TravelBookingDetails.get_Travel_Booking_From_Date(xfind);
					To_Date  = TravelBookingDetails.get_Travel_Booking_To_Date(xfind);
					From_Time  = ds.TimeToString(TravelBookingDetails.get_Travel_Booking_From_Time(xfind));
					To_Time  = ds.TimeToString(TravelBookingDetails.get_Travel_Booking_To_Time(xfind));
					Outer_Description  = TravelBookingDetails.get_Travel_Booking_Outer_Description(xfind);
					Amount  = TravelBookingDetails.get_Travel_Booking_Amount(xfind);
					Self_Pay  = TravelBookingDetails.get_Travel_Booking_Self_Pay(xfind);
					Booking_Details_Availability = TravelBookingDetails.get_Travel_Booking_Booking_Details_Add(xfind);

				//System.out.println(Actual_Mode+"\n"+(Mode)+"\n" +Actual_OuterDescription+"\n"+(Outer_Description)+"\n"+Actual_From_Date+"\n"+(From_Date)+"\n"+ Actual_Amount+"\n"+Amount);
				
				if (Actual_Mode.equalsIgnoreCase(Mode)&& (Actual_OuterDescription.contains(Outer_Description) && Actual_OuterDescription.contains(Mode))&&Actual_From_Date.equalsIgnoreCase(From_Date)&& Actual_Amount==Amount ) {
					Booking_Details_Found = true;

					record =i;
					
					ExcelRow=xfind;

					ds.makeGreen("x", Xpath_Of_The_Record + "/td["+Mode_Column+"]");
					ds.makeGreen("x", Xpath_Of_The_Record + "/td["+Description_Column+"]");
					ds.makeGreen("x", Xpath_Of_The_Record + "/td["+From_Date_Column+"]");
					ds.makeGreen("x", Xpath_Of_The_Record + "/td["+Amount_Column+"]");
					
					pic =false;
					Issues ="";
					
					if(To_Date_Column_Visible) {
						if(Actual_To_Date.equalsIgnoreCase(To_Date)) {
							ds.makeGreen("x", Xpath_Of_The_Record + "/td["+To_Date_Column+"]");
						}else {
							ds.makeRed("x", Xpath_Of_The_Record + "/td["+To_Date_Column+"]");
							Issues = Issues + "\n Actual_To_Date :"+Actual_To_Date+" \n Exected To Date :"+To_Date;
							pic = true;
						}
					}
					if(From_Time_Column_Visible) {
						if(Actual_From_Time.equalsIgnoreCase((From_Time))) {
							ds.makeGreen("x", Xpath_Of_The_Record + "/td["+From_Time_Column+"]");
						}else {
							ds.makeRed("x", Xpath_Of_The_Record + "/td["+From_Time_Column+"]");
							Issues = Issues + "\n Actual_From_Time :"+Actual_From_Time+" \n Exected From_Time :"+From_Time;
							pic = true;
						}
					} 
					if(To_Time_Column_Visible) {
						if(Actual_To_Time.equalsIgnoreCase((To_Time))) {
							ds.makeGreen("x", Xpath_Of_The_Record + "/td["+To_Time_Column+"]");
						}else {
							ds.makeRed("x", Xpath_Of_The_Record + "/td["+To_Time_Column+"]");
							Issues = Issues + "\n Actual_To_Time :"+Actual_To_Time+" \n Exected To_Time :"+To_Time;
							pic = true;
						}
					} 
					if(Self_Pay_Column_Visible) {
						if((Actual_Self_Pay.equalsIgnoreCase("Yes")&&Self_Pay==true) ||(Actual_Self_Pay.equalsIgnoreCase("No")&&Self_Pay==false)) {
							ds.makeGreen("x", Xpath_Of_The_Record + "/td["+Self_Pay_Column+"]");
						}else {
							ds.makeRed("x", Xpath_Of_The_Record + "/td["+Self_Pay_Column+"]");
							Issues = Issues + "\n Actual_Self_Pay :"+Actual_Self_Pay+" \n Exected Self_Pay :"+Self_Pay;
							pic = true;
						}
					}

					if(pic == true) {
						ds.TakeScreenshotOnImage("In Travel Booking Record "+record+" Data Showing Wrong",Issues,FolderName);
						pic =false;
						Issues ="";
					}
					
					Total_Booking_Details_Matched++;					

					for(int c=0;c<Records.size();c++) {
						int k= Records.get(c);
						if(k==xfind) {
							Records.remove(c);
							break;
						}
					}				
					break;
				}
			}

			// Started Comparing the data if Booking details was Found
			
			if (Booking_Details_Found == true) {
				ds.ImpWait(3);
				boolean BookingDetailsValidation = false;

				//// Booking details validations if false
				if (Booking_Details_Availability == false) {
					boolean bookingDetailsOff = ds.xDisplayed((Xpath_Of_The_Booking_Details + "//tr[1]/td[" + 3 + "]/span[2]"));
					if (bookingDetailsOff == true) {
						//ds.makeRed("x", Xpath_Of_The_Booking_Details);
						
						//Making true to check Null values was showing or not 
						BookingDetailsValidation = true;
						NullBookingValues = true;
//						Issues = Issues + "\n " + ("Not added the booking details in " + record
//								+ " travel record for " + Actual_Mode
//								+ " Travel Mode Details, but still showing the booking details In the Application ");
//						pic =true;
					} 
				}

				if (Booking_Details_Availability == true) {
					boolean bookingDetailsOff = ds.xDisplayed((Xpath_Of_The_Booking_Details + "//tr[1]/td[" + 3 + "]/span[2]"));
					if (bookingDetailsOff == true) {
						ds.makeGreen("x", Xpath_Of_The_Booking_Details);
						BookingDetailsValidation = true;
						NullBookingValues = false;

					} else {
						ds.makeRed("x", Xpath_Of_The_Record);
						Issues = Issues + "\n " + ("added the booking details in " + record + " travel record for "
								+ Actual_Mode
								+ " Travel Mode Details, but Not showing the booking details in the Application ");
						pic =true;
					}
				}

				if(pic ==true) {
					ds.TakeScreenshotOnImage("In " + record + " Travel records the booking details Visiblity is Wrong for the "+ Actual_Mode +" ", Issues, FolderName);
					pic = false;
					Issues ="";
				}



				// If validation is true then it will validate the booking details
				if (BookingDetailsValidation == true) {

					// Booking Details Validation
					String BookingMode = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr/td[1]");

					String bookingMode = "";
					if (BookingMode.contains("Cab")) {
						bookingMode = "Cab";
					} else if (BookingMode.contains("Auto")) {
						bookingMode = "Auto";
					} else if (BookingMode.contains("Bus")) {
						bookingMode = "Bus";
					} else if (BookingMode.contains("Train")) {
						bookingMode = "Train";
					} else if (BookingMode.contains("Hotel")) {
						bookingMode = "Hotel";
					} else if (BookingMode.contains("Flight")) {
						bookingMode = "Flight";
					} else if (BookingMode.contains("Other")) {
						bookingMode = "Other";
					}


					// All Expected Values

					String Expected_From_Place__Hotel_City = null,Expected_To_Place__Hotel_Name = null,Expected_Booking_Date__Hotel_Date = null,Expected_PickUp_Time = null,Expected_Bus_Route_Name__Train_Name__Airline_Name__Bill_No = null,Expected_Bus_No__Train_No__Flight_No__Auto_No = null,Expected_Inner_Description = null;						
					int Expected_No_of_person = 0;
					
					if(NullBookingValues == false) {
						try {
							Expected_From_Place__Hotel_City = TravelBookingDetails.get_Travel_Booking_From_Place__Hotel_City(ExcelRow).trim();
						}catch (Exception e) {}

						try {
							Expected_To_Place__Hotel_Name= TravelBookingDetails.get_Travel_Booking_To_Place__Hotel_Name(ExcelRow).trim();
						}
						catch (Exception e) {}

						try {
							Expected_Booking_Date__Hotel_Date = ds.DateToString(TravelBookingDetails.get_Travel_Booking_Booking_Date__Hotel_Date(ExcelRow)).trim();
						}
						catch (Exception e) {}

						try {
							Expected_PickUp_Time = ds.TimeToString(TravelBookingDetails.get_Travel_Booking_PickUp_Time(ExcelRow)).trim();
						}
						catch (Exception e) {}

						try {
							Expected_Bus_Route_Name__Train_Name__Airline_Name__Bill_No =  TravelBookingDetails.get_Travel_Booking_Bus_Route_Name__Train_Name__Airline_Name__Bill_No(ExcelRow).trim();
						}
						catch (Exception e) {}

						try {
							Expected_Bus_No__Train_No__Flight_No__Auto_No = TravelBookingDetails.get_Travel_Booking_Bus_No__Train_No__Flight_No__Auto_No(ExcelRow).trim();
						}
						catch (Exception e) {}

						try {
							Expected_Inner_Description = TravelBookingDetails.get_Travel_Booking_Description(ExcelRow).trim();
						}
						catch (Exception e) {}
						try {
							Expected_No_of_person = TravelBookingDetails.get_Travel_Booking_No_of_person(ExcelRow);
						}
						catch (Exception e) {}

					}else {
						Expected_From_Place__Hotel_City = "";
						Expected_To_Place__Hotel_Name = "";
						Expected_Booking_Date__Hotel_Date = "";
						Expected_PickUp_Time = "";
						Expected_Bus_Route_Name__Train_Name__Airline_Name__Bill_No = "";
						Expected_Bus_No__Train_No__Flight_No__Auto_No = "";
						Expected_Inner_Description = "";						
						Expected_No_of_person = 0;
					}

					// All Actual Values
					String Actual_From_Place__Hotel_City = null,Actual_To_Place__Hotel_Name = null,Actual_Booking_Date__Hotel_Date = null,
							Actual_PickUp_Time = null,Actual_Bus_Route_Name__Train_Name__Airline_Name__Bill_No = null,
							Actual_Bus_No__Train_No__Flight_No__Auto_No = null,Actual_Inner_Description = null;						
					int Actual_No_of_person = 0;

					int From_Place__Hotel_City_Column = 0,To_Place__Hotel_Name_Column = 0,Booking_Date__Hotel_Date_Column = 0,
							PickUp_Time_Column = 0,Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Column = 0,Bus_No__Train_No__Flight_No__Auto_No_Column = 0,
							InnerDescription_Column = 0,No_of_person_Column = 0;

					boolean From_Place__Hotel_City_Visible = false,To_Place__Hotel_Name_Visible = false,Booking_Date__Hotel_Date_Visible = false,
							PickUp_Time_Visible = false,Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Visible = false,Bus_No__Train_No__Flight_No__Auto_No_Visible = false,
							InnerDescription_Visible = false,No_of_person_Visible = false;

					switch (bookingMode) {



					//// TODO Validation Of Cab Details
					case ("Cab"): {


						int total_detailsTabs = ds.xTotalRecords(Xpath_Of_The_Booking_Details+ "//tr[1]/td");
						for(int TabDetail=2;TabDetail<=total_detailsTabs;TabDetail++) {

							String TabName=ds.XpGetText(Xpath_Of_The_Booking_Details+ "//tr[1]/td["+TabDetail+"]//span[1]");

							if(TabName.contains("No Of Pessengers") || TabName.contains("No of person")) { No_of_person_Column = TabDetail; No_of_person_Visible = true; }
							if(TabName.contains("Booking Date")) { Booking_Date__Hotel_Date_Column = TabDetail; Booking_Date__Hotel_Date_Visible = true; }
							if(TabName.contains("Pick Up Address")) { From_Place__Hotel_City_Column = TabDetail; From_Place__Hotel_City_Visible = true; }							
							if(TabName.contains("Pick Up Time")) { PickUp_Time_Column = TabDetail; PickUp_Time_Visible = true; }
							if(TabName.contains("Drop Address")) { To_Place__Hotel_Name_Column = TabDetail; To_Place__Hotel_Name_Visible = true; }

						}

						if( No_of_person_Visible == false||  Booking_Date__Hotel_Date_Visible == false||  From_Place__Hotel_City_Visible == false||  PickUp_Time_Visible == false|| To_Place__Hotel_Name_Visible == false) {
							ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[1]");
							ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td//span[1]");
							Issues = Issues+"\n "+"Not showing Related tab details for "+bookingMode+" Travel MOde in "+i+" Travel Record"; 
							pic =true;
						}


						if(No_of_person_Visible ==true ){
							Actual_No_of_person = Integer.valueOf(ds.XpGetText(	Xpath_Of_The_Booking_Details + "//tr[1]/td[" + No_of_person_Column + "]/span[2]"));

							if (Actual_No_of_person == (Expected_No_of_person)) {
								ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + No_of_person_Column+ "]/span[2]");
							} else {
								ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + No_of_person_Column+ "]/span[2]");
								Issues = Issues+"\n "+(
										"Expected :" + Expected_No_of_person + "\n Actual    :" + Actual_No_of_person);
								pic = true;
							}
						}
						
						if(Booking_Date__Hotel_Date_Visible ==true ){

							Actual_Booking_Date__Hotel_Date = ds.XpGetText(
									Xpath_Of_The_Booking_Details + "//tr[1]/td[" + Booking_Date__Hotel_Date_Column + "]/span[2]");
							if (Actual_Booking_Date__Hotel_Date
									.equalsIgnoreCase(Expected_Booking_Date__Hotel_Date)) {
								ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
										+ Booking_Date__Hotel_Date_Column + "]/span[2]");
							} else {
								ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ Booking_Date__Hotel_Date_Column + "]/span[2]");
								Issues = Issues+"\n "+("Expected :" + Expected_Booking_Date__Hotel_Date
										+ "\n Actual    :" + Actual_Booking_Date__Hotel_Date);
								pic = true;
							}
						}

						
						if(From_Place__Hotel_City_Visible ==true ){
							Actual_From_Place__Hotel_City = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + From_Place__Hotel_City_Column + "]/span[2]");

							if (Actual_From_Place__Hotel_City.equalsIgnoreCase(Expected_From_Place__Hotel_City)) {
								ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ From_Place__Hotel_City_Column + "]/span[2]");
							} else {
								ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ From_Place__Hotel_City_Column + "]/span[2]");
								Issues = Issues+"\n "+("Expected :" + Expected_From_Place__Hotel_City + "\n Actual    :"+ Actual_From_Place__Hotel_City);
								pic = true;
							}
						}


						if(PickUp_Time_Visible ==true ){
							Actual_PickUp_Time = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + PickUp_Time_Column + "]/span[2]");

							if (Actual_PickUp_Time.equalsIgnoreCase(Expected_PickUp_Time)) {
								ds.makeGreen("x",Xpath_Of_The_Booking_Details + "//tr[1]/td[" + PickUp_Time_Column + "]/span[2]");
							} else {
								ds.makeRed("x",	Xpath_Of_The_Booking_Details + "//tr[1]/td[" + PickUp_Time_Column + "]/span[2]");
								Issues = Issues+"\n "+("Expected :" + Expected_PickUp_Time + "\n Actual    :" + Actual_PickUp_Time);
								pic = true;
							}
						}

						if(To_Place__Hotel_Name_Visible ==true ){
							Actual_To_Place__Hotel_Name = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + To_Place__Hotel_Name_Column + "]/span[2]");

							if (Actual_To_Place__Hotel_Name.equalsIgnoreCase(Expected_To_Place__Hotel_Name)) {
								ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
										+ To_Place__Hotel_Name_Column + "]/span[2]");
							} else {
								ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ To_Place__Hotel_Name_Column + "]/span[2]");
								Issues = Issues+"\n "+("Expected :" + Expected_To_Place__Hotel_Name + "\n Actual    :"+ Actual_To_Place__Hotel_Name);
								pic = true;
							}
						}


						if (pic == true) {
							Issues = Issues + "\n " + ("In " + record + " Travel records the booking details for "+ bookingMode + " was not showing Properly");
						}

						break;
					}

					//// TODO Validation Of Bus ,Train, FlightDetails
					case ("Bus"):
					case ("Train"):
					case ("Flight"): {


						int total_detailsTabs = ds.xTotalRecords(Xpath_Of_The_Booking_Details+ "//tr[1]/td");
						for(int TabDetail=2;TabDetail<=total_detailsTabs;TabDetail++) {

							String TabName=ds.XpGetText(Xpath_Of_The_Booking_Details+ "//tr[1]/td["+TabDetail+"]//span[1]");
							if(TabName.contains("From") || TabName.contains("From Place")) { From_Place__Hotel_City_Column = TabDetail; From_Place__Hotel_City_Visible = true; }
							if(TabName.contains("To") || TabName.contains("To Place")) { To_Place__Hotel_Name_Column = TabDetail; To_Place__Hotel_Name_Visible = true; }
							if(TabName.contains("Name")) { Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Column = TabDetail; Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Visible = true; }
							if(TabName.contains("No")) { Bus_No__Train_No__Flight_No__Auto_No_Column = TabDetail; Bus_No__Train_No__Flight_No__Auto_No_Visible = true; }
							
						}

						if( From_Place__Hotel_City_Visible == false||  To_Place__Hotel_Name_Visible == false||  Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Visible == false||  Bus_No__Train_No__Flight_No__Auto_No_Visible == false) {
							ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[1]");
							ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td//span[1]");
							Issues = Issues+"\n "+"Not showing Related tab details for "+bookingMode+" Travel MOde in "+i+" Travel Record"; 
							pic =true;
						}


						if(From_Place__Hotel_City_Visible == true){
							Actual_From_Place__Hotel_City = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + From_Place__Hotel_City_Column + "]/span[2]");

							if (Actual_From_Place__Hotel_City.equalsIgnoreCase(Expected_From_Place__Hotel_City)) {
								ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ From_Place__Hotel_City_Column + "]/span[2]");
							} else {
								ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ From_Place__Hotel_City_Column + "]/span[2]");
								Issues = Issues+"\n "+("Expected :" + Expected_From_Place__Hotel_City + "\n Actual    :"+ Actual_From_Place__Hotel_City);
								pic = true;
							}
						}


						if(To_Place__Hotel_Name_Visible == true){
							Actual_To_Place__Hotel_Name = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + To_Place__Hotel_Name_Column + "]/span[2]");

							if (Actual_To_Place__Hotel_Name.equalsIgnoreCase(Expected_To_Place__Hotel_Name)) {
								ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ To_Place__Hotel_Name_Column + "]/span[2]");
							} else {
								ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ To_Place__Hotel_Name_Column + "]/span[2]");
								Issues = Issues+"\n "+("Expected :" + Expected_To_Place__Hotel_Name + "\n Actual    :"+ Actual_To_Place__Hotel_Name);
								pic = true;
							}
						}



						if(Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Visible == true){
							Actual_Bus_Route_Name__Train_Name__Airline_Name__Bill_No = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Column + "]/span[2]");

							if (Actual_Bus_Route_Name__Train_Name__Airline_Name__Bill_No.equalsIgnoreCase(Expected_Bus_Route_Name__Train_Name__Airline_Name__Bill_No)) {
								ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Column + "]/span[2]");
							} else {
								ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Column + "]/span[2]");
								Issues = Issues+"\n "+("Expected :" + Expected_Bus_Route_Name__Train_Name__Airline_Name__Bill_No	+ "\n Actual    :" + Actual_Bus_Route_Name__Train_Name__Airline_Name__Bill_No);
								pic = true;
							}
						}
						

						if(Bus_No__Train_No__Flight_No__Auto_No_Visible == true){
							Actual_Bus_No__Train_No__Flight_No__Auto_No = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + Bus_No__Train_No__Flight_No__Auto_No_Column + "]/span[2]");

							if (Actual_Bus_No__Train_No__Flight_No__Auto_No.equalsIgnoreCase(Expected_Bus_No__Train_No__Flight_No__Auto_No)) {
								ds.makeGreen("x",
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + Bus_No__Train_No__Flight_No__Auto_No_Column + "]/span[2]");
							} else {
								ds.makeRed("x",
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + Bus_No__Train_No__Flight_No__Auto_No_Column + "]/span[2]");
								Issues = Issues+"\n "+("Expected :" + Expected_Bus_No__Train_No__Flight_No__Auto_No + "\n Actual    :" + Actual_Bus_No__Train_No__Flight_No__Auto_No);
								pic = true;
							}
						}


						// Booking details validations


						if (pic == true) {
							Issues = Issues + "\n " + ("In " + record + " Travel records the booking details for "+ bookingMode + " was showing Wrong ");
						}

						break;
					}

					
					//// TODO Validation Of Other Details
					case ("Other"):
					case ("OTHER"):{


						int total_detailsTabs = ds.xTotalRecords(Xpath_Of_The_Booking_Details+ "//tr[1]/td");
						for(int TabDetail=2;TabDetail<=total_detailsTabs;TabDetail++) {

							String TabName=ds.XpGetText(Xpath_Of_The_Booking_Details+ "//tr[1]/td["+TabDetail+"]//span[1]");

							if(TabName.contains("Bill No")) { Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Column = TabDetail; Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Visible = true; }
							if(TabName.contains("Description")) { InnerDescription_Column = TabDetail; InnerDescription_Visible = true; }
							
						}

						if(Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Visible == false||  InnerDescription_Visible == false) {
							ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[1]");
							ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td//span[1]");
							Issues = Issues+"\n "+"Not showing Related tab details for "+bookingMode+" Travel MOde in "+record+" Travel Record"; 
							pic =true;
						}


						if( Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Visible == true) {
							Actual_Bus_Route_Name__Train_Name__Airline_Name__Bill_No = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["+Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Column + "]/span[2]");

							if (Actual_Bus_Route_Name__Train_Name__Airline_Name__Bill_No.equalsIgnoreCase(Expected_Bus_Route_Name__Train_Name__Airline_Name__Bill_No)) {
								ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Column + "]/span[2]");
							} else {
								ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Column + "]/span[2]");
								Issues = Issues+"\n "+("Expected :"+ Expected_Bus_Route_Name__Train_Name__Airline_Name__Bill_No + "\n Actual    :"+ Actual_Bus_Route_Name__Train_Name__Airline_Name__Bill_No);
								pic = true;
							}
						}

						
						if( InnerDescription_Visible == true) {
							Actual_Inner_Description = ds.XpGetText(
									Xpath_Of_The_Booking_Details + "//tr[1]/td[" + InnerDescription_Column + "]/span[2]");

							if (Actual_Inner_Description.equalsIgnoreCase(Expected_Inner_Description)) {
								ds.makeGreen("x",Xpath_Of_The_Booking_Details + "//tr[1]/td[" + InnerDescription_Column + "]/span[2]");
							} else {
								ds.makeRed("x",Xpath_Of_The_Booking_Details + "//tr[1]/td[" + InnerDescription_Column + "]/span[2]");
								Issues = Issues+"\n "+("Expected :" + Expected_Inner_Description + "\n Actual    :" + Actual_Inner_Description);
								pic = true;
							}
						}


						if (pic == true) {
							Issues = Issues + "\n " + ("In " + record + " Travel records the booking details for "+ bookingMode + " was showing Wrong ");
						}

						break;
					}

					//// TODO Validation Of Hotel Details
					case ("Hotel"): {

						int total_detailsTabs = ds.xTotalRecords(Xpath_Of_The_Booking_Details+ "//tr[1]/td");
						for(int TabDetail=2;TabDetail<=total_detailsTabs;TabDetail++) {

							String TabName=ds.XpGetText(Xpath_Of_The_Booking_Details+ "//tr[1]/td["+TabDetail+"]//span[1]");

							if(TabName.contains("Hotel Name")) { To_Place__Hotel_Name_Column = TabDetail; To_Place__Hotel_Name_Visible = true; }
							if(TabName.contains("City")) { From_Place__Hotel_City_Column = TabDetail; From_Place__Hotel_City_Visible = true; }
							if(TabName.contains("Check Out Date")) { Booking_Date__Hotel_Date_Column = TabDetail; Booking_Date__Hotel_Date_Visible = true; }
							if(TabName.contains("Bill No")) { Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Column = TabDetail; Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Visible = true; }

						}

						if(To_Place__Hotel_Name_Visible  == false||From_Place__Hotel_City_Visible  == false|| Booking_Date__Hotel_Date_Visible  == false||Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Visible == false) 						{
							ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[1]");
							ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td//span[1]");
							Issues = Issues+"\n "+"Not showing Related tab details for "+bookingMode+" Travel MOde in "+record+" Travel Record"; 
							pic =true;
						}


						if( To_Place__Hotel_Name_Visible == true){
							Actual_To_Place__Hotel_Name = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
									+ To_Place__Hotel_Name_Column + "]/span[2]");

							if ((Actual_To_Place__Hotel_Name.replace(" ", "")).equalsIgnoreCase(Expected_To_Place__Hotel_Name.replace(" ", ""))) {
								ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ To_Place__Hotel_Name_Column + "]/span[2]");
							} else {
								ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ To_Place__Hotel_Name_Column + "]/span[2]");
								Issues = Issues+"\n "+("Expected :" + Expected_To_Place__Hotel_Name + "\n Actual    :"+ Actual_To_Place__Hotel_Name);
								pic = true;
							}
						}

						if( From_Place__Hotel_City_Visible == true){
							Actual_From_Place__Hotel_City = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
									+ From_Place__Hotel_City_Column + "]/span[2]");

							if (Actual_From_Place__Hotel_City.replace(" ", "")
									.equalsIgnoreCase(Expected_From_Place__Hotel_City.replace(" ", ""))) {
								ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ From_Place__Hotel_City_Column + "]/span[2]");
							} else {
								ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ From_Place__Hotel_City_Column + "]/span[2]");
								Issues = Issues+"\n "+("Expected :" + Expected_From_Place__Hotel_City + "\n Actual    :"+ Actual_From_Place__Hotel_City);
								pic = true;
							}
						}


						if( Booking_Date__Hotel_Date_Visible == true){
							Actual_Booking_Date__Hotel_Date = ds.XpGetText(
									Xpath_Of_The_Booking_Details + "//tr[1]/td[" + Booking_Date__Hotel_Date_Column + "]/span[2]");


							if (Actual_Booking_Date__Hotel_Date.equalsIgnoreCase(Expected_Booking_Date__Hotel_Date)) {
								ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ Booking_Date__Hotel_Date_Column + "]/span[2]");
							} else {
								ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ Booking_Date__Hotel_Date_Column + "]/span[2]");
								Issues = Issues+"\n "+("Expected :" + Expected_Booking_Date__Hotel_Date+ "\n Actual    :" + Actual_Booking_Date__Hotel_Date);
								pic = true;
							}
						}


						


						if( Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Visible == true){
							// Remarks
							Actual_Bus_Route_Name__Train_Name__Airline_Name__Bill_No = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Column + "]/span[2]");

							if (Expected_Bus_Route_Name__Train_Name__Airline_Name__Bill_No.equalsIgnoreCase(Actual_Bus_Route_Name__Train_Name__Airline_Name__Bill_No)) {
								ds.makeGreen("x",Xpath_Of_The_Booking_Details + "//tr[1]/td[" + Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Column + "]/span[2]");
							} else {
								ds.makeRed("x",Xpath_Of_The_Booking_Details + "//tr[1]/td[" + Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Column + "]/span[2]");
								Issues = Issues+"\n "+("Expected :" + Expected_Bus_Route_Name__Train_Name__Airline_Name__Bill_No + "\n Actual    :" + Actual_Bus_Route_Name__Train_Name__Airline_Name__Bill_No);
								pic = true;
							}

						}



						// Booking details validations



						if (pic == true) {
							Issues = Issues + "\n " + ("In " + record + " Travel records the booking details for "+ bookingMode + " was showing Wrong ");
						}

						break;
					}

					//// TODO Validation Of Auto Details
					case ("Auto"): {


						int total_detailsTabs = ds.xTotalRecords(Xpath_Of_The_Booking_Details+ "//tr[1]/td");
						for(int TabDetail=2;TabDetail<=total_detailsTabs;TabDetail++) {

							String TabName=ds.XpGetText(Xpath_Of_The_Booking_Details+ "//tr[1]/td["+TabDetail+"]//span[1]");
							if(TabName.contains("From") || TabName.contains("From Place")) { From_Place__Hotel_City_Column = TabDetail; From_Place__Hotel_City_Visible = true; }
							if(TabName.contains("To") || TabName.contains("To Place")) { To_Place__Hotel_Name_Column = TabDetail; To_Place__Hotel_Name_Visible = true; }
							if(TabName.contains("Description")) { InnerDescription_Column = TabDetail; InnerDescription_Visible = true; }
							if(TabName.contains("Auto No")) { Bus_No__Train_No__Flight_No__Auto_No_Column = TabDetail; Bus_No__Train_No__Flight_No__Auto_No_Visible = true; }
							
						}

						if( From_Place__Hotel_City_Visible == false||  To_Place__Hotel_Name_Visible == false||  InnerDescription_Visible == false||  Bus_No__Train_No__Flight_No__Auto_No_Visible == false) {
							ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[1]");
							ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td//span[1]");
							Issues = Issues+"\n "+"Not showing Related tab details for "+bookingMode+" Travel MOde in "+i+" Travel Record"; 
							pic =true;
						}


						if(From_Place__Hotel_City_Visible == true){
							Actual_From_Place__Hotel_City = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + From_Place__Hotel_City_Column + "]/span[2]");

							if (Actual_From_Place__Hotel_City.contains(Expected_From_Place__Hotel_City)) {
								ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ From_Place__Hotel_City_Column + "]/span[2]");
							} else {
								ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ From_Place__Hotel_City_Column + "]/span[2]");
								Issues = Issues+"\n "+("Expected :" + Expected_From_Place__Hotel_City + "\n Actual    :"+ Actual_From_Place__Hotel_City);
								pic = true;
							}
						}


						if(To_Place__Hotel_Name_Visible == true){
							Actual_To_Place__Hotel_Name = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + To_Place__Hotel_Name_Column + "]/span[2]");

							if (Actual_To_Place__Hotel_Name.contains(Expected_To_Place__Hotel_Name)) {
								ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ To_Place__Hotel_Name_Column + "]/span[2]");
							} else {
								ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ To_Place__Hotel_Name_Column + "]/span[2]");
								Issues = Issues+"\n "+("Expected :" + Expected_To_Place__Hotel_Name + "\n Actual    :"+ Actual_To_Place__Hotel_Name);
								pic = true;
							}
						}



						if(InnerDescription_Visible == true){
							Actual_Inner_Description = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + InnerDescription_Column + "]/span[2]");

							if (Actual_Inner_Description.contains(Expected_Inner_Description)) {
								ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ InnerDescription_Column + "]/span[2]");
							} else {
								ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ InnerDescription_Column + "]/span[2]");
								Issues = Issues+"\n "+("Expected :" + Expected_Inner_Description	+ "\n Actual    :" + Actual_Inner_Description);
								pic = true;
							}
						}
						

						if(Bus_No__Train_No__Flight_No__Auto_No_Visible == true){
							Actual_Bus_No__Train_No__Flight_No__Auto_No = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + Bus_No__Train_No__Flight_No__Auto_No_Column + "]/span[2]");

							if (Actual_Bus_No__Train_No__Flight_No__Auto_No.contains(Expected_Bus_No__Train_No__Flight_No__Auto_No)) {
								ds.makeGreen("x",
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + Bus_No__Train_No__Flight_No__Auto_No_Column + "]/span[2]");
							} else {
								ds.makeRed("x",
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + Bus_No__Train_No__Flight_No__Auto_No_Column + "]/span[2]");
								Issues = Issues+"\n "+("Expected :" + Expected_Bus_No__Train_No__Flight_No__Auto_No + "\n Actual    :" + Actual_Bus_No__Train_No__Flight_No__Auto_No);
								pic = true;
							}
						}


						// Booking details validations


						if (pic == true) {
							Issues = Issues + "\n " + ("In " + record + " Travel records the booking details for "+ bookingMode + " was showing Wrong ");
						}

						break;
					}

					}
					if (pic == true) {
						ds.TakeScreenshotOnImage("In " + record + " Travel records the booking details was showing Wrong for the "+ BookingMode +" ",Issues, FolderName);
						pic = false;
					}
				}
			}
		}
		
		
		if(!(totalBokingDetailsInExcelFile==Total_Booking_Details_Matched)) {
			ds.TakeScreenshotOnImage("Booking details not matched with Expected Booking details ",
					"Total Booking details added in the application was "+totalBokingDetailsInExcelFile+
					"\n Total Booking Details showing in the application side was "+totalRecordsInTablePage+
					"\n but total Mtached booking details was "+Total_Booking_Details_Matched,
					FolderName);
		}
		
	}


	public static void Travel_Booking_Details_Validation_Old_Logic(String UptoBookingTableXpath, String FolderName ) throws Exception {

		
		// getting the total Booking details in the Applicant Excel File
		int totalBokingDetailsInExcelFile = (int) TravelBookingDetails.get_Total_Travel_Booking_Records();
		boolean Booking_Details_Found = false;
		boolean NullBookingValues = false;
		String Issues = "";
		boolean pic = false;
		int record = 0;
		
		int Total_Booking_Details_Matched = 0;
		int totalRecordsInTablePage = 0;

		for (int i = 1; i <= totalBokingDetailsInExcelFile; i++) {

			Issues = "";
			pic = false;

			String Mode = TravelBookingDetails.get_Travel_Booking_Mode(i);
			String From_Date = TravelBookingDetails.get_Travel_Booking_From_Date(i);
			String To_Date  = TravelBookingDetails.get_Travel_Booking_To_Date(i);
			String From_Time  = ds.TimeToString(TravelBookingDetails.get_Travel_Booking_From_Time(i));
			String To_Time  = ds.TimeToString(TravelBookingDetails.get_Travel_Booking_To_Time(i));
			String Outer_Description  = TravelBookingDetails.get_Travel_Booking_Outer_Description(i);
			double Amount  = TravelBookingDetails.get_Travel_Booking_Amount(i);
			boolean Self_Pay  = TravelBookingDetails.get_Travel_Booking_Self_Pay(i);
			boolean Booking_Details_Availability = TravelBookingDetails.get_Travel_Booking_Booking_Details_Add(i);



			String Actual_Mode = "";
			String Actual_OuterDescription = "";
			String Actual_From_Date =  "";
			String Actual_To_Date  =  "";
			String Actual_From_Time  =  "";
			String Actual_To_Time  = "";
			double Actual_Amount  = 0;
			String Actual_Self_Pay  = "";
			//boolean Upload_File=false;
			String Booked_Status="";
			String Booked_by="";
			String Booking_Date="";
			String Current_Date= Travel_User_Details.get_Applicant_Today_Date();

			String Xpath_Of_The_Record = "";
			String Xpath_Of_The_Booking_Details = "";

			// Booking details Columns
			int 	Mode_Column=0,From_Date_Column=0,To_Date_Column=0, From_Time_Column=0, To_Time_Column=0, Description_Column=0, Amount_Column=0, Self_Pay_Column=0, Add_Column=0,Delete_Column=0;		
			boolean Mode_Column_Visible=false,From_Date_Column_Visible=false,To_Date_Column_Visible=false, From_Time_Column_Visible=false, 
					To_Time_Column_Visible=false, Description_Column_Visible=false, Amount_Column_Visible=false, Self_Pay_Column_Visible=false, Add_Column_Visible=false,Delete_Column_Visible=false;
			boolean HelpDesk_Amount_Column_Visible=false,
					No_Attachment_Column_Visible=false;

			for (int header = 1; header <= ds.xTotalRecords(UptoBookingTableXpath+"/tbody//th"); header++) {
				String HeaderName = ds.XpGetText(UptoBookingTableXpath+"/tbody//th["+header+"]");
				boolean visisble = ds.xDisplayed(UptoBookingTableXpath+"/tbody//th["+header+"]");

				if(HeaderName.contains("Mode")) {Mode_Column=header;	Mode_Column_Visible=visisble;}
				else if(HeaderName.contains("From Date")) {From_Date_Column=header;From_Date_Column_Visible=visisble;}
				else if(HeaderName.contains("To Date")) {To_Date_Column=header;	To_Date_Column_Visible=visisble;}
				else if(HeaderName.contains("From Time")) {From_Time_Column=header; From_Time_Column_Visible=visisble;}
				else if(HeaderName.contains("To Time")) {To_Time_Column=header;To_Time_Column_Visible=visisble;}
				else if(HeaderName.contains("Description")) {Description_Column=header; Description_Column_Visible=visisble;}
				else if(HeaderName.contains("Amount")) {Amount_Column=header;Amount_Column_Visible=visisble;}
				else if(HeaderName.contains("Self Pay")) {Self_Pay_Column=header; Self_Pay_Column_Visible=visisble;}
				else if(HeaderName.contains("Add")) {Add_Column=header;	Add_Column_Visible=visisble;}
				else if(HeaderName.contains("Delete")) {Delete_Column=header;Delete_Column_Visible=visisble;}

			}

			String RecordsTableXpath = UptoBookingTableXpath+"/tbody//tr[@class='middle_table']";
			totalRecordsInTablePage = ds.xTotalRecords(RecordsTableXpath);
			int totalRecordsInTable = ds.xTotalRecords(RecordsTableXpath)*2;
//			if(i==1) {
//				for(int recc =1;recc<=totalRecordsInTable;recc++) {
//					Records.add(recc);
//				}
//			}			
			
			for(int recc =1;recc<=totalRecordsInTable;recc++) {
				Records.add(recc);
			}


			// list.remove(Integer.valueOf(valueToRemove));

			// Finding the Xpath with matching details
			for (int xfind = Records.get(0); xfind < totalRecordsInTable; xfind++) {
				ds.ImpWait(0);
				try {
					Xpath_Of_The_Record = RecordsTableXpath + "[" + (xfind) + "]";
					Xpath_Of_The_Booking_Details =Xpath_Of_The_Record+ "/following-sibling::tr[1]";

					Actual_Mode = ds.XpGetText(Xpath_Of_The_Record + "/td["+Mode_Column+"]");
					Actual_OuterDescription = ds.XpGetText(Xpath_Of_The_Record + "/td["+Description_Column+"]");
					Actual_From_Date = ds.XpGetText(Xpath_Of_The_Record + "/td["+From_Date_Column+"]");
					
					try {
						Actual_To_Date  = ds.XpGetText(Xpath_Of_The_Record + "/td["+To_Date_Column+"]");						
					} catch (Exception e) {	}
					try {
						Actual_From_Time  = ds.XpGetText(Xpath_Of_The_Record + "/td["+From_Time_Column+"]");
					} catch (Exception e) {	}
					try {
						Actual_To_Time  = ds.XpGetText(Xpath_Of_The_Record + "/td["+To_Time_Column+"]");
					} catch (Exception e) {	}
					try {
						Actual_Amount  =Double.valueOf(ds.XpGetText(Xpath_Of_The_Record + "/td["+Amount_Column+"]"));
					} catch (Exception e) {	}
					try {
						Actual_Self_Pay  = ds.XpGetText(Xpath_Of_The_Record + "/td["+Self_Pay_Column+"]");
					} catch (Exception e) {	}

					
					
					
					
					
				} catch (Exception e) {				}

				//System.out.println(Actual_Mode+"\n"+(Mode)+"\n" +Actual_OuterDescription+"\n"+(Outer_Description)+"\n"+Actual_From_Date+"\n"+(From_Date)+"\n"+ Actual_Amount+"\n"+Amount);
				
				if (Actual_Mode.equalsIgnoreCase(Mode)&& (Actual_OuterDescription.contains(Outer_Description) && Actual_OuterDescription.contains(Mode))&&Actual_From_Date.equalsIgnoreCase(From_Date)&& Actual_Amount==Amount ) {
					Booking_Details_Found = true;

					record =xfind;

					ds.makeGreen("x", Xpath_Of_The_Record + "/td["+Mode_Column+"]");
					ds.makeGreen("x", Xpath_Of_The_Record + "/td["+Description_Column+"]");
					ds.makeGreen("x", Xpath_Of_The_Record + "/td["+From_Date_Column+"]");
					ds.makeGreen("x", Xpath_Of_The_Record + "/td["+Amount_Column+"]");
					
					pic =false;
					Issues ="";
					
					if(To_Date_Column_Visible) {
						if(Actual_To_Date.equalsIgnoreCase(To_Date)) {
							ds.makeGreen("x", Xpath_Of_The_Record + "/td["+To_Date_Column+"]");
						}else {
							ds.makeRed("x", Xpath_Of_The_Record + "/td["+To_Date_Column+"]");
							Issues = Issues + "\n Actual_To_Date :"+Actual_To_Date+" \n Exected To Date :"+To_Date;
							pic = true;
						}
					}
					if(From_Time_Column_Visible) {
						if(Actual_From_Time.equalsIgnoreCase((From_Time))) {
							ds.makeGreen("x", Xpath_Of_The_Record + "/td["+From_Time_Column+"]");
						}else {
							ds.makeRed("x", Xpath_Of_The_Record + "/td["+From_Time_Column+"]");
							Issues = Issues + "\n Actual_From_Time :"+Actual_From_Time+" \n Exected From_Time :"+From_Time;
							pic = true;
						}
					} 
					if(To_Time_Column_Visible) {
						if(Actual_To_Time.equalsIgnoreCase((To_Time))) {
							ds.makeGreen("x", Xpath_Of_The_Record + "/td["+To_Time_Column+"]");
						}else {
							ds.makeRed("x", Xpath_Of_The_Record + "/td["+To_Time_Column+"]");
							Issues = Issues + "\n Actual_To_Time :"+Actual_To_Time+" \n Exected To_Time :"+To_Time;
							pic = true;
						}
					} 
					if(Self_Pay_Column_Visible) {
						if((Actual_Self_Pay.equalsIgnoreCase("Yes")&&Self_Pay==true) ||(Actual_Self_Pay.equalsIgnoreCase("No")&&Self_Pay==false)) {
							ds.makeGreen("x", Xpath_Of_The_Record + "/td["+Self_Pay_Column+"]");
						}else {
							ds.makeRed("x", Xpath_Of_The_Record + "/td["+Self_Pay_Column+"]");
							Issues = Issues + "\n Actual_Self_Pay :"+Actual_Self_Pay+" \n Exected Self_Pay :"+Self_Pay;
							pic = true;
						}
					}

					if(pic == true) {
						ds.TakeScreenshotOnImage("In Travel Booking Record "+record+" Data Showing Wrong",Issues,FolderName);
						pic =false;
						Issues ="";
					}
					
					Total_Booking_Details_Matched++;					

					for(int c=0;c<Records.size();c++) {
						int k= Records.get(0);
						if(k<=xfind) {
							Records.remove(0);
						}else {
							break;
						}
					}				
					break;
				} else {
					for(int c=0;c<Records.size();c++) {
						int k= Records.get(0);
						if(k<=xfind) {
							Records.remove(0);
						}else {
							break;
						}
					}
					Booking_Details_Found = false;
				}
			}

			// Started Comparing the data if Booking details was Found
			
			if (Booking_Details_Found == true) {
				ds.ImpWait(3);
				boolean BookingDetailsValidation = false;

				//// Booking details validations if false
				if (Booking_Details_Availability == false) {
					boolean bookingDetailsOff = ds.xDisplayed((Xpath_Of_The_Booking_Details + "//tr[1]/td[" + 3 + "]/span[2]"));
					if (bookingDetailsOff == true) {
						ds.makeRed("x", Xpath_Of_The_Booking_Details);
						
						//Making true to check Null values was showing or not 
						BookingDetailsValidation = true;
						NullBookingValues = true;
						Issues = Issues + "\n " + ("Not added the booking details in " + record
								+ " travel record for " + Actual_Mode
								+ " Travel Mode Details, but still showing the booking details In the Application ");
						pic =true;
					} 
				}

				if (Booking_Details_Availability == true) {
					boolean bookingDetailsOff = ds.xDisplayed((Xpath_Of_The_Booking_Details + "//tr[1]/td[" + 3 + "]/span[2]"));
					if (bookingDetailsOff == true) {
						ds.makeGreen("x", Xpath_Of_The_Booking_Details);
						BookingDetailsValidation = true;
						NullBookingValues = false;

					} else {
						ds.makeRed("x", Xpath_Of_The_Record);
						Issues = Issues + "\n " + ("added the booking details in " + record + " travel record for "
								+ Actual_Mode
								+ " Travel Mode Details, but Not showing the booking details in the Application ");
						pic =true;
					}
				}

				if(pic ==true) {
					ds.TakeScreenshotOnImage("In " + record + " Travel records the booking details Visiblity is Wrong for the "+ Actual_Mode +" ", Issues, FolderName);
					pic = false;
					Issues ="";
				}



				// If validation is true then it will validate the booking details
				if (BookingDetailsValidation == true) {

					// Booking Details Validation
					String BookingMode = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr/td[1]");

					String bookingMode = "";
					if (BookingMode.contains("Cab")) {
						bookingMode = "Cab";
					} else if (BookingMode.contains("Auto")) {
						bookingMode = "Auto";
					} else if (BookingMode.contains("Bus")) {
						bookingMode = "Bus";
					} else if (BookingMode.contains("Train")) {
						bookingMode = "Train";
					} else if (BookingMode.contains("Hotel")) {
						bookingMode = "Hotel";
					} else if (BookingMode.contains("Flight")) {
						bookingMode = "Flight";
					} else if (BookingMode.contains("Other")) {
						bookingMode = "Other";
					}


					// All Expected Values

					String Expected_From_Place__Hotel_City = null,Expected_To_Place__Hotel_Name = null,Expected_Booking_Date__Hotel_Date = null,Expected_PickUp_Time = null,Expected_Bus_Route_Name__Train_Name__Airline_Name__Bill_No = null,Expected_Bus_No__Train_No__Flight_No__Auto_No = null,Expected_Inner_Description = null;						
					int Expected_No_of_person = 0;
					
					if(NullBookingValues == false) {
						try {
							Expected_From_Place__Hotel_City = TravelBookingDetails.get_Travel_Booking_From_Place__Hotel_City(i).trim();
						}catch (Exception e) {}

						try {
							Expected_To_Place__Hotel_Name= TravelBookingDetails.get_Travel_Booking_To_Place__Hotel_Name(i).trim();
						}
						catch (Exception e) {}

						try {
							Expected_Booking_Date__Hotel_Date = ds.DateToString(TravelBookingDetails.get_Travel_Booking_Booking_Date__Hotel_Date(i)).trim();
						}
						catch (Exception e) {}

						try {
							Expected_PickUp_Time = ds.TimeToString(TravelBookingDetails.get_Travel_Booking_PickUp_Time(i)).trim();
						}
						catch (Exception e) {}

						try {
							Expected_Bus_Route_Name__Train_Name__Airline_Name__Bill_No =  TravelBookingDetails.get_Travel_Booking_Bus_Route_Name__Train_Name__Airline_Name__Bill_No(i).trim();
						}
						catch (Exception e) {}

						try {
							Expected_Bus_No__Train_No__Flight_No__Auto_No = TravelBookingDetails.get_Travel_Booking_Bus_No__Train_No__Flight_No__Auto_No(i).trim();
						}
						catch (Exception e) {}

						try {
							Expected_Inner_Description = TravelBookingDetails.get_Travel_Booking_Description(i).trim();
						}
						catch (Exception e) {}
						try {
							Expected_No_of_person = TravelBookingDetails.get_Travel_Booking_No_of_person(i);
						}
						catch (Exception e) {}

					}else {
						Expected_From_Place__Hotel_City = "";
						Expected_To_Place__Hotel_Name = "";
						Expected_Booking_Date__Hotel_Date = "";
						Expected_PickUp_Time = "";
						Expected_Bus_Route_Name__Train_Name__Airline_Name__Bill_No = "";
						Expected_Bus_No__Train_No__Flight_No__Auto_No = "";
						Expected_Inner_Description = "";						
						Expected_No_of_person = 0;
					}

					// All Actual Values
					String Actual_From_Place__Hotel_City = null,Actual_To_Place__Hotel_Name = null,Actual_Booking_Date__Hotel_Date = null,
							Actual_PickUp_Time = null,Actual_Bus_Route_Name__Train_Name__Airline_Name__Bill_No = null,
							Actual_Bus_No__Train_No__Flight_No__Auto_No = null,Actual_Inner_Description = null;						
					int Actual_No_of_person = 0;

					int From_Place__Hotel_City_Column = 0,To_Place__Hotel_Name_Column = 0,Booking_Date__Hotel_Date_Column = 0,
							PickUp_Time_Column = 0,Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Column = 0,Bus_No__Train_No__Flight_No__Auto_No_Column = 0,
							InnerDescription_Column = 0,No_of_person_Column = 0;

					boolean From_Place__Hotel_City_Visible = false,To_Place__Hotel_Name_Visible = false,Booking_Date__Hotel_Date_Visible = false,
							PickUp_Time_Visible = false,Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Visible = false,Bus_No__Train_No__Flight_No__Auto_No_Visible = false,
							InnerDescription_Visible = false,No_of_person_Visible = false;

					switch (bookingMode) {



					//// TODO Validation Of Cab Details
					case ("Cab"): {


						int total_detailsTabs = ds.xTotalRecords(Xpath_Of_The_Booking_Details+ "//tr[1]/td");
						for(int TabDetail=2;TabDetail<=total_detailsTabs;TabDetail++) {

							String TabName=ds.XpGetText(Xpath_Of_The_Booking_Details+ "//tr[1]/td["+TabDetail+"]//span[1]");

							if(TabName.contains("No Of Pessengers") || TabName.contains("No of person")) { No_of_person_Column = TabDetail; No_of_person_Visible = true; }
							if(TabName.contains("Booking Date")) { Booking_Date__Hotel_Date_Column = TabDetail; Booking_Date__Hotel_Date_Visible = true; }
							if(TabName.contains("Pick Up Address")) { From_Place__Hotel_City_Column = TabDetail; From_Place__Hotel_City_Visible = true; }							
							if(TabName.contains("Pick Up Time")) { PickUp_Time_Column = TabDetail; PickUp_Time_Visible = true; }
							if(TabName.contains("Drop Address")) { To_Place__Hotel_Name_Column = TabDetail; To_Place__Hotel_Name_Visible = true; }

						}

						if( No_of_person_Visible == false||  Booking_Date__Hotel_Date_Visible == false||  From_Place__Hotel_City_Visible == false||  PickUp_Time_Visible == false|| To_Place__Hotel_Name_Visible == false) {
							ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[1]");
							ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td//span[1]");
							Issues = Issues+"\n "+"Not showing Related tab details for "+bookingMode+" Travel MOde in "+i+" Travel Record"; 
							pic =true;
						}


						if(No_of_person_Visible ==true ){
							Actual_No_of_person = Integer.valueOf(ds.XpGetText(	Xpath_Of_The_Booking_Details + "//tr[1]/td[" + No_of_person_Column + "]/span[2]"));

							if (Actual_No_of_person == (Expected_No_of_person)) {
								ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + No_of_person_Column+ "]/span[2]");
							} else {
								ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + No_of_person_Column+ "]/span[2]");
								Issues = Issues+"\n "+(
										"Expected :" + Expected_No_of_person + "\n Actual    :" + Actual_No_of_person);
								pic = true;
							}
						}
						
						if(Booking_Date__Hotel_Date_Visible ==true ){

							Actual_Booking_Date__Hotel_Date = ds.XpGetText(
									Xpath_Of_The_Booking_Details + "//tr[1]/td[" + Booking_Date__Hotel_Date_Column + "]/span[2]");
							if (Actual_Booking_Date__Hotel_Date
									.equalsIgnoreCase(Expected_Booking_Date__Hotel_Date)) {
								ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
										+ Booking_Date__Hotel_Date_Column + "]/span[2]");
							} else {
								ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ Booking_Date__Hotel_Date_Column + "]/span[2]");
								Issues = Issues+"\n "+("Expected :" + Expected_Booking_Date__Hotel_Date
										+ "\n Actual    :" + Actual_Booking_Date__Hotel_Date);
								pic = true;
							}
						}

						
						if(From_Place__Hotel_City_Visible ==true ){
							Actual_From_Place__Hotel_City = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + From_Place__Hotel_City_Column + "]/span[2]");

							if (Actual_From_Place__Hotel_City.equalsIgnoreCase(Expected_From_Place__Hotel_City)) {
								ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ From_Place__Hotel_City_Column + "]/span[2]");
							} else {
								ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ From_Place__Hotel_City_Column + "]/span[2]");
								Issues = Issues+"\n "+("Expected :" + Expected_From_Place__Hotel_City + "\n Actual    :"+ Actual_From_Place__Hotel_City);
								pic = true;
							}
						}


						if(PickUp_Time_Visible ==true ){
							Actual_PickUp_Time = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + PickUp_Time_Column + "]/span[2]");

							if (Actual_PickUp_Time.equalsIgnoreCase(Expected_PickUp_Time)) {
								ds.makeGreen("x",Xpath_Of_The_Booking_Details + "//tr[1]/td[" + PickUp_Time_Column + "]/span[2]");
							} else {
								ds.makeRed("x",	Xpath_Of_The_Booking_Details + "//tr[1]/td[" + PickUp_Time_Column + "]/span[2]");
								Issues = Issues+"\n "+("Expected :" + Expected_PickUp_Time + "\n Actual    :" + Actual_PickUp_Time);
								pic = true;
							}
						}

						if(To_Place__Hotel_Name_Visible ==true ){
							Actual_To_Place__Hotel_Name = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + To_Place__Hotel_Name_Column + "]/span[2]");

							if (Actual_To_Place__Hotel_Name.equalsIgnoreCase(Expected_To_Place__Hotel_Name)) {
								ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
										+ To_Place__Hotel_Name_Column + "]/span[2]");
							} else {
								ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ To_Place__Hotel_Name_Column + "]/span[2]");
								Issues = Issues+"\n "+("Expected :" + Expected_To_Place__Hotel_Name + "\n Actual    :"+ Actual_To_Place__Hotel_Name);
								pic = true;
							}
						}


						if (pic == true) {
							Issues = Issues + "\n " + ("In " + record + " Travel records the booking details for "+ bookingMode + " was not showing Properly");
						}

						break;
					}

					//// TODO Validation Of Bus ,Train, FlightDetails
					case ("Bus"):
					case ("Train"):
					case ("Flight"): {


						int total_detailsTabs = ds.xTotalRecords(Xpath_Of_The_Booking_Details+ "//tr[1]/td");
						for(int TabDetail=2;TabDetail<=total_detailsTabs;TabDetail++) {

							String TabName=ds.XpGetText(Xpath_Of_The_Booking_Details+ "//tr[1]/td["+TabDetail+"]//span[1]");
							if(TabName.contains("From") || TabName.contains("From Place")) { From_Place__Hotel_City_Column = TabDetail; From_Place__Hotel_City_Visible = true; }
							if(TabName.contains("To") || TabName.contains("To Place")) { To_Place__Hotel_Name_Column = TabDetail; To_Place__Hotel_Name_Visible = true; }
							if(TabName.contains("Name")) { Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Column = TabDetail; Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Visible = true; }
							if(TabName.contains("No")) { Bus_No__Train_No__Flight_No__Auto_No_Column = TabDetail; Bus_No__Train_No__Flight_No__Auto_No_Visible = true; }
							
						}

						if( From_Place__Hotel_City_Visible == false||  To_Place__Hotel_Name_Visible == false||  Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Visible == false||  Bus_No__Train_No__Flight_No__Auto_No_Visible == false) {
							ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[1]");
							ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td//span[1]");
							Issues = Issues+"\n "+"Not showing Related tab details for "+bookingMode+" Travel MOde in "+i+" Travel Record"; 
							pic =true;
						}


						if(From_Place__Hotel_City_Visible == true){
							Actual_From_Place__Hotel_City = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + From_Place__Hotel_City_Column + "]/span[2]");

							if (Actual_From_Place__Hotel_City.equalsIgnoreCase(Expected_From_Place__Hotel_City)) {
								ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ From_Place__Hotel_City_Column + "]/span[2]");
							} else {
								ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ From_Place__Hotel_City_Column + "]/span[2]");
								Issues = Issues+"\n "+("Expected :" + Expected_From_Place__Hotel_City + "\n Actual    :"+ Actual_From_Place__Hotel_City);
								pic = true;
							}
						}


						if(To_Place__Hotel_Name_Visible == true){
							Actual_To_Place__Hotel_Name = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + To_Place__Hotel_Name_Column + "]/span[2]");

							if (Actual_To_Place__Hotel_Name.equalsIgnoreCase(Expected_To_Place__Hotel_Name)) {
								ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ To_Place__Hotel_Name_Column + "]/span[2]");
							} else {
								ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ To_Place__Hotel_Name_Column + "]/span[2]");
								Issues = Issues+"\n "+("Expected :" + Expected_To_Place__Hotel_Name + "\n Actual    :"+ Actual_To_Place__Hotel_Name);
								pic = true;
							}
						}



						if(Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Visible == true){
							Actual_Bus_Route_Name__Train_Name__Airline_Name__Bill_No = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Column + "]/span[2]");

							if (Actual_Bus_Route_Name__Train_Name__Airline_Name__Bill_No.equalsIgnoreCase(Expected_Bus_Route_Name__Train_Name__Airline_Name__Bill_No)) {
								ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Column + "]/span[2]");
							} else {
								ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Column + "]/span[2]");
								Issues = Issues+"\n "+("Expected :" + Expected_Bus_Route_Name__Train_Name__Airline_Name__Bill_No	+ "\n Actual    :" + Actual_Bus_Route_Name__Train_Name__Airline_Name__Bill_No);
								pic = true;
							}
						}
						

						if(Bus_No__Train_No__Flight_No__Auto_No_Visible == true){
							Actual_Bus_No__Train_No__Flight_No__Auto_No = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + Bus_No__Train_No__Flight_No__Auto_No_Column + "]/span[2]");

							if (Actual_Bus_No__Train_No__Flight_No__Auto_No.equalsIgnoreCase(Expected_Bus_No__Train_No__Flight_No__Auto_No)) {
								ds.makeGreen("x",
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + Bus_No__Train_No__Flight_No__Auto_No_Column + "]/span[2]");
							} else {
								ds.makeRed("x",
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + Bus_No__Train_No__Flight_No__Auto_No_Column + "]/span[2]");
								Issues = Issues+"\n "+("Expected :" + Expected_Bus_No__Train_No__Flight_No__Auto_No + "\n Actual    :" + Actual_Bus_No__Train_No__Flight_No__Auto_No);
								pic = true;
							}
						}


						// Booking details validations


						if (pic == true) {
							Issues = Issues + "\n " + ("In " + record + " Travel records the booking details for "+ bookingMode + " was showing Wrong ");
						}

						break;
					}

					
					//// TODO Validation Of Other Details
					case ("Other"):
					case ("OTHER"):{


						int total_detailsTabs = ds.xTotalRecords(Xpath_Of_The_Booking_Details+ "//tr[1]/td");
						for(int TabDetail=2;TabDetail<=total_detailsTabs;TabDetail++) {

							String TabName=ds.XpGetText(Xpath_Of_The_Booking_Details+ "//tr[1]/td["+TabDetail+"]//span[1]");

							if(TabName.contains("Bill No")) { Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Column = TabDetail; Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Visible = true; }
							if(TabName.contains("Description")) { InnerDescription_Column = TabDetail; InnerDescription_Visible = true; }
							
						}

						if(Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Visible == false||  InnerDescription_Visible == false) {
							ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[1]");
							ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td//span[1]");
							Issues = Issues+"\n "+"Not showing Related tab details for "+bookingMode+" Travel MOde in "+record+" Travel Record"; 
							pic =true;
						}


						if( Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Visible == true) {
							Actual_Bus_Route_Name__Train_Name__Airline_Name__Bill_No = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["+Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Column + "]/span[2]");

							if (Actual_Bus_Route_Name__Train_Name__Airline_Name__Bill_No.equalsIgnoreCase(Expected_Bus_Route_Name__Train_Name__Airline_Name__Bill_No)) {
								ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Column + "]/span[2]");
							} else {
								ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Column + "]/span[2]");
								Issues = Issues+"\n "+("Expected :"+ Expected_Bus_Route_Name__Train_Name__Airline_Name__Bill_No + "\n Actual    :"+ Actual_Bus_Route_Name__Train_Name__Airline_Name__Bill_No);
								pic = true;
							}
						}

						
						if( InnerDescription_Visible == true) {
							Actual_Inner_Description = ds.XpGetText(
									Xpath_Of_The_Booking_Details + "//tr[1]/td[" + InnerDescription_Column + "]/span[2]");

							if (Actual_Inner_Description.equalsIgnoreCase(Expected_Inner_Description)) {
								ds.makeGreen("x",Xpath_Of_The_Booking_Details + "//tr[1]/td[" + InnerDescription_Column + "]/span[2]");
							} else {
								ds.makeRed("x",Xpath_Of_The_Booking_Details + "//tr[1]/td[" + InnerDescription_Column + "]/span[2]");
								Issues = Issues+"\n "+("Expected :" + Expected_Inner_Description + "\n Actual    :" + Actual_Inner_Description);
								pic = true;
							}
						}


						if (pic == true) {
							Issues = Issues + "\n " + ("In " + record + " Travel records the booking details for "+ bookingMode + " was showing Wrong ");
						}

						break;
					}

					//// TODO Validation Of Hotel Details
					case ("Hotel"): {

						int total_detailsTabs = ds.xTotalRecords(Xpath_Of_The_Booking_Details+ "//tr[1]/td");
						for(int TabDetail=2;TabDetail<=total_detailsTabs;TabDetail++) {

							String TabName=ds.XpGetText(Xpath_Of_The_Booking_Details+ "//tr[1]/td["+TabDetail+"]//span[1]");

							if(TabName.contains("Hotel Name")) { To_Place__Hotel_Name_Column = TabDetail; To_Place__Hotel_Name_Visible = true; }
							if(TabName.contains("City")) { From_Place__Hotel_City_Column = TabDetail; From_Place__Hotel_City_Visible = true; }
							if(TabName.contains("Check Out Date")) { Booking_Date__Hotel_Date_Column = TabDetail; Booking_Date__Hotel_Date_Visible = true; }
							if(TabName.contains("Bill No")) { Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Column = TabDetail; Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Visible = true; }

						}

						if(To_Place__Hotel_Name_Visible  == false||From_Place__Hotel_City_Visible  == false|| Booking_Date__Hotel_Date_Visible  == false||Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Visible == false) 						{
							ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[1]");
							ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td//span[1]");
							Issues = Issues+"\n "+"Not showing Related tab details for "+bookingMode+" Travel MOde in "+record+" Travel Record"; 
							pic =true;
						}


						if( To_Place__Hotel_Name_Visible == true){
							Actual_To_Place__Hotel_Name = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
									+ To_Place__Hotel_Name_Column + "]/span[2]");

							if ((Actual_To_Place__Hotel_Name.replace(" ", "")).equalsIgnoreCase(Expected_To_Place__Hotel_Name.replace(" ", ""))) {
								ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ To_Place__Hotel_Name_Column + "]/span[2]");
							} else {
								ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ To_Place__Hotel_Name_Column + "]/span[2]");
								Issues = Issues+"\n "+("Expected :" + Expected_To_Place__Hotel_Name + "\n Actual    :"+ Actual_To_Place__Hotel_Name);
								pic = true;
							}
						}

						if( From_Place__Hotel_City_Visible == true){
							Actual_From_Place__Hotel_City = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
									+ From_Place__Hotel_City_Column + "]/span[2]");

							if (Actual_From_Place__Hotel_City.replace(" ", "")
									.equalsIgnoreCase(Expected_From_Place__Hotel_City.replace(" ", ""))) {
								ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ From_Place__Hotel_City_Column + "]/span[2]");
							} else {
								ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ From_Place__Hotel_City_Column + "]/span[2]");
								Issues = Issues+"\n "+("Expected :" + Expected_From_Place__Hotel_City + "\n Actual    :"+ Actual_From_Place__Hotel_City);
								pic = true;
							}
						}


						if( Booking_Date__Hotel_Date_Visible == true){
							Actual_Booking_Date__Hotel_Date = ds.XpGetText(
									Xpath_Of_The_Booking_Details + "//tr[1]/td[" + Booking_Date__Hotel_Date_Column + "]/span[2]");


							if (Actual_Booking_Date__Hotel_Date.equalsIgnoreCase(Expected_Booking_Date__Hotel_Date)) {
								ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ Booking_Date__Hotel_Date_Column + "]/span[2]");
							} else {
								ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ Booking_Date__Hotel_Date_Column + "]/span[2]");
								Issues = Issues+"\n "+("Expected :" + Expected_Booking_Date__Hotel_Date+ "\n Actual    :" + Actual_Booking_Date__Hotel_Date);
								pic = true;
							}
						}


						


						if( Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Visible == true){
							// Remarks
							Actual_Bus_Route_Name__Train_Name__Airline_Name__Bill_No = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Column + "]/span[2]");

							if (Expected_Bus_Route_Name__Train_Name__Airline_Name__Bill_No.equalsIgnoreCase(Actual_Bus_Route_Name__Train_Name__Airline_Name__Bill_No)) {
								ds.makeGreen("x",Xpath_Of_The_Booking_Details + "//tr[1]/td[" + Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Column + "]/span[2]");
							} else {
								ds.makeRed("x",Xpath_Of_The_Booking_Details + "//tr[1]/td[" + Bus_Route_Name__Train_Name__Airline_Name__Bill_No_Column + "]/span[2]");
								Issues = Issues+"\n "+("Expected :" + Expected_Bus_Route_Name__Train_Name__Airline_Name__Bill_No + "\n Actual    :" + Actual_Bus_Route_Name__Train_Name__Airline_Name__Bill_No);
								pic = true;
							}

						}



						// Booking details validations



						if (pic == true) {
							Issues = Issues + "\n " + ("In " + record + " Travel records the booking details for "+ bookingMode + " was showing Wrong ");
						}

						break;
					}

					//// TODO Validation Of Auto Details
					case ("Auto"): {


						int total_detailsTabs = ds.xTotalRecords(Xpath_Of_The_Booking_Details+ "//tr[1]/td");
						for(int TabDetail=2;TabDetail<=total_detailsTabs;TabDetail++) {

							String TabName=ds.XpGetText(Xpath_Of_The_Booking_Details+ "//tr[1]/td["+TabDetail+"]//span[1]");
							if(TabName.contains("From") || TabName.contains("From Place")) { From_Place__Hotel_City_Column = TabDetail; From_Place__Hotel_City_Visible = true; }
							if(TabName.contains("To") || TabName.contains("To Place")) { To_Place__Hotel_Name_Column = TabDetail; To_Place__Hotel_Name_Visible = true; }
							if(TabName.contains("Description")) { InnerDescription_Column = TabDetail; InnerDescription_Visible = true; }
							if(TabName.contains("Auto No")) { Bus_No__Train_No__Flight_No__Auto_No_Column = TabDetail; Bus_No__Train_No__Flight_No__Auto_No_Visible = true; }
							
						}

						if( From_Place__Hotel_City_Visible == false||  To_Place__Hotel_Name_Visible == false||  InnerDescription_Visible == false||  Bus_No__Train_No__Flight_No__Auto_No_Visible == false) {
							ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[1]");
							ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td//span[1]");
							Issues = Issues+"\n "+"Not showing Related tab details for "+bookingMode+" Travel MOde in "+i+" Travel Record"; 
							pic =true;
						}


						if(From_Place__Hotel_City_Visible == true){
							Actual_From_Place__Hotel_City = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + From_Place__Hotel_City_Column + "]/span[2]");

							if (Actual_From_Place__Hotel_City.contains(Expected_From_Place__Hotel_City)) {
								ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ From_Place__Hotel_City_Column + "]/span[2]");
							} else {
								ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ From_Place__Hotel_City_Column + "]/span[2]");
								Issues = Issues+"\n "+("Expected :" + Expected_From_Place__Hotel_City + "\n Actual    :"+ Actual_From_Place__Hotel_City);
								pic = true;
							}
						}


						if(To_Place__Hotel_Name_Visible == true){
							Actual_To_Place__Hotel_Name = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + To_Place__Hotel_Name_Column + "]/span[2]");

							if (Actual_To_Place__Hotel_Name.contains(Expected_To_Place__Hotel_Name)) {
								ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ To_Place__Hotel_Name_Column + "]/span[2]");
							} else {
								ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ To_Place__Hotel_Name_Column + "]/span[2]");
								Issues = Issues+"\n "+("Expected :" + Expected_To_Place__Hotel_Name + "\n Actual    :"+ Actual_To_Place__Hotel_Name);
								pic = true;
							}
						}



						if(InnerDescription_Visible == true){
							Actual_Inner_Description = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + InnerDescription_Column + "]/span[2]");

							if (Actual_Inner_Description.contains(Expected_Inner_Description)) {
								ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ InnerDescription_Column + "]/span[2]");
							} else {
								ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ InnerDescription_Column + "]/span[2]");
								Issues = Issues+"\n "+("Expected :" + Expected_Inner_Description	+ "\n Actual    :" + Actual_Inner_Description);
								pic = true;
							}
						}
						

						if(Bus_No__Train_No__Flight_No__Auto_No_Visible == true){
							Actual_Bus_No__Train_No__Flight_No__Auto_No = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + Bus_No__Train_No__Flight_No__Auto_No_Column + "]/span[2]");

							if (Actual_Bus_No__Train_No__Flight_No__Auto_No.contains(Expected_Bus_No__Train_No__Flight_No__Auto_No)) {
								ds.makeGreen("x",
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + Bus_No__Train_No__Flight_No__Auto_No_Column + "]/span[2]");
							} else {
								ds.makeRed("x",
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + Bus_No__Train_No__Flight_No__Auto_No_Column + "]/span[2]");
								Issues = Issues+"\n "+("Expected :" + Expected_Bus_No__Train_No__Flight_No__Auto_No + "\n Actual    :" + Actual_Bus_No__Train_No__Flight_No__Auto_No);
								pic = true;
							}
						}


						// Booking details validations


						if (pic == true) {
							Issues = Issues + "\n " + ("In " + record + " Travel records the booking details for "+ bookingMode + " was showing Wrong ");
						}

						break;
					}

					}
					if (pic == true) {
						ds.TakeScreenshotOnImage("In " + record + " Travel records the booking details was showing Wrong for the "+ BookingMode +" ",Issues, FolderName);
						pic = false;
					}
				}
			}
		}
		
		
		if(!(Total_Booking_Details_Matched==totalRecordsInTablePage)) {
			ds.TakeScreenshotOnImage("Booking details not matched with Expected Booking details ",
					"Total Booking details added in the application was "+totalBokingDetailsInExcelFile+
					"\n Total Booking Details showing in the application side was "+totalRecordsInTablePage+
					"\n but total Mtached booking details was "+Total_Booking_Details_Matched,
					FolderName);
		}
		
	}

	//Travel_Booking_Details_Validation_Old_Logic was not using because taking huge time to validate the booking details

}

