package CommonClasses;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;

import BaseSetup.DriverSetup;

public class Booking_Details_Creation_and_Validation {

	static DriverSetup ds = new DriverSetup();
	private static String test_File = System.getProperty("user.dir")+("\\Travel_Files\\Travel_Issues_Pictures\\Testing Upload Files\\Test Upload File.PNG");
	static ArrayList<Integer> Records = new ArrayList<Integer>();
	static ArrayList<Integer> TravelHelpDeskRecords = new ArrayList<Integer>();

	public static void Travel_Booking_Details_Validation(String UptoBookingTableXpath,int Travel_Record, String FolderName) throws Exception {
		int i =Travel_Record;



		// getting the total Booking details in the Applicant Excel File
		int totalBokingDetailsInExcelFile = (int) Travel_Application_Data.get_Total_Travel_Booking_Records();
		boolean Booking_Details_Found = false;
		String Issues = "";
		boolean pic = false;

		for (int a = 1; a <= totalBokingDetailsInExcelFile; a++) {
			int TravelMap = (int) Travel_Application_Data.get_Travel_Booking_SNo_Map(a);

			if (TravelMap == i) {

				Issues = "";
				pic = false;

				String Expected_Mode = Travel_Application_Data.get_Travel_Booking_Mode(a);
				String Expected_OuterDescription = Travel_Application_Data.get_Travel_Booking_Outer_Description(a);
				boolean Booking_Details_Availability = Travel_Application_Data.get_Travel_Booking_Availability(a);
				double Help_Desk_Amount = 0;
				try {
					Help_Desk_Amount = Travel_Application_Data.get_Travel_Help_desk_Booking_Approval_Amount(a);
				} catch (Exception e) {}

				boolean Self_Book = false;
				try {
					Self_Book = Travel_Application_Data.get_Travel_Help_desk_Self_Book(a);
				} catch (Exception e) {}
				boolean No_Attachment = false;
				try {
					No_Attachment = Travel_Application_Data.get_Travel_Help_desk_No_Attachment(a);
				} catch (Exception e) {}

				String Vendor_Name = null;
				try {
					Vendor_Name = Travel_Application_Data.get_Travel_Help_desk_Vendor_Name(a);
				} catch (Exception e) {}

				String Xpath_Of_The_Record = "";
				String Xpath_Of_The_Booking_Details = null;

				String Actual_Mode = "";
				String Actual_OuterDescription = "";
				//boolean Upload_File=false;
				String Booked_Status="";
				String Booked_by="";
				String Booking_Date="";
				String Current_Date= Travel_User_Details.get_Applicant_Today_Date();

				// Booking details Columns
				int ModeColumn =0;
				int DescriptionOuterColumn=0;
				int HelpDesk_Amount_Column=0;
				int Self_Book_Column=0;
				int Upload_File_Column=0;
				int Status_Column=0;
				int Booked_by_Column=0;
				int Booking_Date_Column=0;
				int Vendor_name_Column=0;
				int No_Attachment_Column_No = 0;
				boolean HelpDesk_Amount_Column_Visible=false,
						No_Attachment_Column_Visible=false;

				for (int header = 1; header <= ds.xTotalRecords(UptoBookingTableXpath+"/tbody//th"); header++) {
					String Header = ds.XpGetText(UptoBookingTableXpath+"/tbody//th["+header+"]");

					if(Header.contains("Mode")) { ModeColumn = header;}
					else if(Header.contains("Description")) { DescriptionOuterColumn = header; }
					else if (Header.contains("HelpDesk Amount")) { HelpDesk_Amount_Column = header; HelpDesk_Amount_Column_Visible =true; }
					else if (Header.contains("Self Book")) { Self_Book_Column = header; }
					else if (Header.contains("Upload File")) { Upload_File_Column = header; }
					else if	(Header.contains("Attachment")) { No_Attachment_Column_No = header; No_Attachment_Column_Visible = true; }					
					else if (Header.contains("Status")) { Status_Column = header; }
					else if (Header.contains("Booked by")) { Booked_by_Column = header; }
					else if (Header.contains("Booking Date")) { Booking_Date_Column = header; }
					else if (Header.contains("Vendor Name")) { Vendor_name_Column = header; }

				}

				String RecordsTableXpath = UptoBookingTableXpath+"/tbody/tr";
				int totalRecordsInTable = ds.xTotalRecords(RecordsTableXpath);

				if(Travel_Record==1) {
					for(int recc =2;recc<=totalRecordsInTable;recc++) {
						Records.add(recc);
					}
				}

				// list.remove(Integer.valueOf(valueToRemove));

				// Finding the Xpath with matching details
				for (int xfind = Records.get(0); xfind <= totalRecordsInTable; xfind++) {
					ds.ImpWait(0);
					try {
						Xpath_Of_The_Record = RecordsTableXpath + "[" + (xfind) + "]";
						Xpath_Of_The_Booking_Details = RecordsTableXpath + "[" + (xfind + 1) + "]";
						Actual_Mode = ds.XpGetText(Xpath_Of_The_Record + "/td["+ModeColumn+"]");
						Actual_OuterDescription = ds.XpGetText(Xpath_Of_The_Record + "/td["+DescriptionOuterColumn+"]");
					} catch (Exception e) {
					}

					if (Actual_Mode.equalsIgnoreCase(Expected_Mode)&& Actual_OuterDescription.contains(Expected_OuterDescription)) {
						Booking_Details_Found = true;
						ds.makeGreen("x", Xpath_Of_The_Record + "/td["+ModeColumn+"]");
						ds.makeGreen("x", Xpath_Of_The_Record + "/td["+DescriptionOuterColumn+"]");

						for(int c=0;c<Records.size();c++) {
							int k= Records.get(0);
							if(k<=xfind) {
								Records.remove(0);
							}else {
								break;
							}
						}


						// For Help desk approval
						if(HelpDesk_Amount_Column_Visible ==true) {
							ds.xSendkeys( Xpath_Of_The_Record+"/td["+HelpDesk_Amount_Column+"]//input[1]", String.valueOf(Help_Desk_Amount));

							ds.xSendkeys( Xpath_Of_The_Record+"/td["+Vendor_name_Column+"]//input[1]", String.valueOf(Vendor_Name));


							// Booking attachment adding and validation the details 
							if(Self_Book==true) {
								ds.xClick(Xpath_Of_The_Record+"/td["+Self_Book_Column+"]//input[1]");
							}else {
								if(No_Attachment==true) {
									ds.xClick(Xpath_Of_The_Record+"/td["+No_Attachment_Column_No+"]//input[1]");
								}else {
								ds.xSendFile( Xpath_Of_The_Record+"/td["+Upload_File_Column+"]/label//input[1]", test_File);
								}
								Thread.sleep(1500);
								Booked_Status = ds.XpGetText( Xpath_Of_The_Record+"/td["+Status_Column+"]//span[1]");
								if(Booked_Status.equalsIgnoreCase("Booked")) {
									ds.makeGreen("x", Xpath_Of_The_Record+"/td["+Status_Column+"]//span[1]");
									//Upload_File = true;
									Booked_by = ds.XpGetText( Xpath_Of_The_Record+"/td["+Booked_by_Column+"]//span[1]");

									// Booking Date Validation after adding the attachment
									Booking_Date = ds.XpGetText( Xpath_Of_The_Record+"/td["+Booking_Date_Column+"]//span[1]");
									if(Booking_Date.equalsIgnoreCase(Current_Date)) {
										ds.makeGreen("x", Xpath_Of_The_Record+"/td["+Booking_Date_Column+"]//span[1]");
									}else{
										ds.makeRed("x", Xpath_Of_The_Record+"/td["+Booking_Date_Column+"]//span[1]");
										Issues =("Expected Booking Deatils: "+Current_Date+ " Actual Date: "+Booking_Date+" In "+i+" booking details  "+Actual_Mode+" Mode ");
										ds.TakeScreenshotOnImage("In Travel Help Desk after adding the booking attachment not showing the Booking date with Present date In "+i+" booking details  "+Actual_Mode+" Mode ",Issues, FolderName);
										Issues="";
										pic=false;
									}

								}else{
									ds.makeRed("x", Xpath_Of_The_Record+"/td["+Status_Column+"]//span[1]");
									Issues =("In Travel Help Desk after adding the booking attachment not showing the status as Booked In "+i+" booking details  "+Actual_Mode+" Mode ");
									ds.TakeScreenshotOnImage(Issues,"",FolderName);
									Issues="";
									pic=false;
								}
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
						boolean bookingDetailsOff = ds.xDisplayed((Xpath_Of_The_Booking_Details + "//tr[1]/td[" + 5 + "]/span[2]"));
						if (bookingDetailsOff == true) {
							ds.makeRed("x", Xpath_Of_The_Booking_Details);
							BookingDetailsValidation = false;
							Issues = Issues + "\n " + ("Not added the booking details in " + i
									+ " travel record for " + Actual_Mode
									+ " Travel Mode Details, but still showing the booking details In the Application ");
							pic =true;
						} 
					}

					if (Booking_Details_Availability == true) {
						boolean bookingDetailsOff = ds
								.xDisplayed((Xpath_Of_The_Booking_Details + "//tr[1]/td[" + 5 + "]/span[2]"));
						if (bookingDetailsOff == true) {
							ds.makeGreen("x", Xpath_Of_The_Booking_Details);
							BookingDetailsValidation = true;

						} else {
							ds.makeRed("x", Xpath_Of_The_Record);
							Issues = Issues + "\n " + ("added the booking details in " + i + " travel record for "
									+ Actual_Mode
									+ " Travel Mode Details, but Not showing the booking details in the Application ");
							pic =true;
						}
					}

					if(pic ==true) {
						ds.TakeScreenshotOnImage("In " + i + " Travel records the booking details Visiblity is Wrong for the "+ Actual_Mode +" ", Issues, FolderName);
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

						String Expected_ToPlace_HotelName = null, Expected_FromPlace_HotelCity = null,Expected_BookingDate_DepartureDate_HotelCheckInDate = null,
								Expected_HotelCheckOutDate = null,Expected_Remarks = null,Expected_HotelEarlyCheckInTime = null,
								Expected_HotelEarlyCheckOutTime = null,
								Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo = null,
								Expected_DropAddress_BusNo_TrainNo_Description = null;
						int Expected_NoOfperson = 0;
						boolean Expected_HotelEarlyCheckIn = false, Expected_HotelEarlyCheckOut = false;

						try {
							Expected_ToPlace_HotelName = Travel_Application_Data.get_Travel_Booking_To_Place_Hotel_Name(a);
						}catch (Exception e) {}

						try {
							Expected_FromPlace_HotelCity = Travel_Application_Data.get_Travel_Booking_From_Place_Hotel_City(a);
						}
						catch (Exception e) {}

						try {
							Expected_BookingDate_DepartureDate_HotelCheckInDate = ds.DateToString(Travel_Application_Data.get_Travel_Booking_BookingDate_DepartureDate_HotelCheckInDate(a));
						}
						catch (Exception e) {}

						try {
							Expected_HotelCheckOutDate = ds.DateToString(Travel_Application_Data.get_Travel_Booking_Hotel_Checkout_Date(a));
						}
						catch (Exception e) {}

						try {
							Expected_NoOfperson = (int) Travel_Application_Data.get_Travel_Booking_No_Of_Person(a);
						}
						catch (Exception e) {}

						try {
							Expected_Remarks = Travel_Application_Data.get_Travel_Booking_Remarks(a);
						}
						catch (Exception e) {}

						try {
							Expected_HotelEarlyCheckIn = Travel_Application_Data.get_Travel_Booking_HotelEarly_CheckIn(a);
						}
						catch (Exception e) {}

						try {
							Expected_HotelEarlyCheckOut = Travel_Application_Data.get_Travel_Booking_HotelEarly_CheckOut(a);
						}
						catch (Exception e) {}

						try {
							Expected_HotelEarlyCheckInTime = ds.TimeToString12HrFormat(Travel_Application_Data.get_Travel_Booking_HotelEarly_CheckIn_Time(a));
						}
						catch (Exception e) {}
						try {
							Expected_HotelEarlyCheckOutTime = ds.TimeToString12HrFormat( Travel_Application_Data.get_Travel_Booking_HotelEarly_CheckOut_Time(a));
						}
						catch (Exception e) {}

						try {
							Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo = Travel_Application_Data.get_Travel_Booking_PickUpAddress_BusName_TrainName_AirlineName_BillNo(a);
						}
						catch (Exception e) {}

						try {
							Expected_DropAddress_BusNo_TrainNo_Description = Travel_Application_Data.get_Travel_Booking_DropAddress_BusNo_TrainNo_Description(a);
						}catch (Exception e) {}


						// All Actual Values
						String Actual_ToPlace_HotelName = "",
								Actual_FromPlace_HotelCity = "",
								Actual_BookingDate_DepartureDate_HotelCheckInDate = "",
								Actual_HotelCheckOutDate = "",
								Actual_Remarks = "",
								Actual_HotelEarlyCheckIn = "",
								Actual_HotelEarlyCheckOut = "",
								Actual_HotelEarlyCheckInTime = "",
								Actual_HotelEarlyCheckOutTime = "",
								Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo = "",
								Actual_DropAddress_BusNo_TrainNo_Description = "";
						int Actual_NoOfperson = 0;

						int FromPlace_HotelCityColumn = 0,
								ToPlace_HotelNameColumn = 0,
								BookingDate_DepartureDate_HotelCheckInDateColumn = 0,
								PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn = 0,
								DropAddress_BusNo_TrainNo_DescriptionColumn = 0,
								NoOfpersonColumn = 0,
								RemarksColumn = 0,
								HotelEarlyCheckInTimeColumn = 0,
								HotelCheckOutDateColumn = 0,
								HotelEarlyCheckOutTimeColumn = 0,
								HotelEarlyCheckInColumn = 0,
								HotelEarlyCheckOutColumn = 0,
								DropAddress_BusNo_TrainNo_AutoNo_DescriptionColumn = 0;

						boolean ToPlace_HotelName_Visible = false,
								FromPlace_HotelCity_Visible = false,
								BookingDate_DepartureDate_HotelCheckInDate_Visible = false,
								NoOfperson_Visible = false,
								Remarks_Visible = false,
								PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible = false,
								DropAddress_BusNo_TrainNo_Description_Visible = false,
								HotelEarlyCheckInTime_Visible = false,
								HotelCheckOutDate_Visible = false,
								HotelEarlyCheckOutTime_Visible = false,
								HotelEarlyCheckIn_Visible = false,
								HotelEarlyCheckOut_Visible = false,
								DropAddress_BusNo_TrainNo_AutoNo_Description_Visible = false;

						switch (bookingMode) {



						//// TODO Validation Of Cab Details
						case ("Cab"): {


							int total_detailsTabs = ds.xTotalRecords(Xpath_Of_The_Booking_Details+ "//tr[1]/td");
							for(int TabDetail=2;TabDetail<=total_detailsTabs;TabDetail++) {

								String TabName=ds.XpGetText(Xpath_Of_The_Booking_Details+ "//tr[1]/td["+TabDetail+"]//span[1]");

								if(TabName.contains("From") || TabName.contains("From Place")) { FromPlace_HotelCityColumn = TabDetail; FromPlace_HotelCity_Visible = true; }
								if(TabName.contains("To") || TabName.contains("To Place")) { ToPlace_HotelNameColumn = TabDetail; ToPlace_HotelName_Visible = true; }
								if(TabName.contains("Booking Date")) { BookingDate_DepartureDate_HotelCheckInDateColumn = TabDetail; BookingDate_DepartureDate_HotelCheckInDate_Visible = true; }
								if(TabName.contains("Pick Up Address")) { PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn = TabDetail; PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible = true; }
								if(TabName.contains("Drop Address")) { DropAddress_BusNo_TrainNo_DescriptionColumn = TabDetail; DropAddress_BusNo_TrainNo_Description_Visible = true; }
								if(TabName.contains("Adult") || TabName.contains("No of person")) { NoOfpersonColumn = TabDetail; NoOfperson_Visible = true; }
								if(TabName.contains("Remarks")) { RemarksColumn = TabDetail; Remarks_Visible = true; }

							}

							if( ToPlace_HotelName_Visible == false||  FromPlace_HotelCity_Visible == false||  BookingDate_DepartureDate_HotelCheckInDate_Visible == false||  NoOfperson_Visible == false|| Remarks_Visible == false||  PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible == false||DropAddress_BusNo_TrainNo_Description_Visible == false) {
								ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[1]");ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td//span[1]");
								Issues = Issues+"\n "+"Not showing Related tab details for "+bookingMode+" Travel MOde in "+i+" Travel Record"; 
								pic =true;
							}


							if(FromPlace_HotelCity_Visible ==true ){
								Actual_FromPlace_HotelCity = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + FromPlace_HotelCityColumn + "]/span[2]");

								if (Actual_FromPlace_HotelCity.contains(Expected_FromPlace_HotelCity)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ FromPlace_HotelCityColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ FromPlace_HotelCityColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_FromPlace_HotelCity + ", Actual "
											+ Actual_FromPlace_HotelCity);
									pic = true;
								}
							}

							if(ToPlace_HotelName_Visible ==true ){
								Actual_ToPlace_HotelName = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + ToPlace_HotelNameColumn + "]/span[2]");

								if (Actual_ToPlace_HotelName.contains(Expected_ToPlace_HotelName)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ ToPlace_HotelNameColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ ToPlace_HotelNameColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_ToPlace_HotelName + ", Actual "
											+ Actual_ToPlace_HotelName);
									pic = true;
								}
							}

							if(BookingDate_DepartureDate_HotelCheckInDate_Visible ==true ){

								Actual_BookingDate_DepartureDate_HotelCheckInDate = ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
								if (Actual_BookingDate_DepartureDate_HotelCheckInDate
										.contains(Expected_BookingDate_DepartureDate_HotelCheckInDate)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_BookingDate_DepartureDate_HotelCheckInDate
											+ ", Actual " + Actual_BookingDate_DepartureDate_HotelCheckInDate);
									pic = true;
								}
							}

							if(PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible ==true ){

								Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo = ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");

								if (Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo
										.contains(Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected "
											+ Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo + ", Actual "
											+ Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo);
									pic = true;
								}
							}

							if(DropAddress_BusNo_TrainNo_Description_Visible ==true ){
								Actual_DropAddress_BusNo_TrainNo_Description = ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");

								if (Actual_DropAddress_BusNo_TrainNo_Description
										.contains(Expected_DropAddress_BusNo_TrainNo_Description)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_DropAddress_BusNo_TrainNo_Description
											+ ", Actual " + Actual_DropAddress_BusNo_TrainNo_Description);
									pic = true;
								}
							}


							if(NoOfperson_Visible ==true ){
								Actual_NoOfperson = Integer.valueOf(ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn + "]/span[2]"));

								if (Actual_NoOfperson == (Expected_NoOfperson)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
											+ "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
											+ "]/span[2]");
									Issues = Issues+"\n "+(
											"Expected " + Expected_NoOfperson + ", Actual " + Actual_NoOfperson);
									pic = true;
								}
							}

							if(Remarks_Visible ==true ){
								Actual_Remarks = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");

								if (Actual_Remarks.contains(Expected_Remarks)) {
									ds.makeGreen("x",
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
								} else {
									ds.makeRed("x",
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_Remarks + ", Actual " + Actual_Remarks);
									pic = true;
								}
							}


							if (pic == true) {
								Issues = Issues + "\n " + ("In " + i + " Travel records the booking details for "+ bookingMode + " was not showing Properly");
							}

							break;
						}

						//// TODO Validation Of Bus Details
						case ("Bus"): {


							int total_detailsTabs = ds.xTotalRecords(Xpath_Of_The_Booking_Details+ "//tr[1]/td");
							for(int TabDetail=2;TabDetail<=total_detailsTabs;TabDetail++) {

								String TabName=ds.XpGetText(Xpath_Of_The_Booking_Details+ "//tr[1]/td["+TabDetail+"]//span[1]");
								if(TabName.contains("From") || TabName.contains("From Place")) { FromPlace_HotelCityColumn = TabDetail; FromPlace_HotelCity_Visible = true; }
								if(TabName.contains("To") || TabName.contains("To Place")) { ToPlace_HotelNameColumn = TabDetail; ToPlace_HotelName_Visible = true; }
								if(TabName.contains("Booking") || TabName.contains("Departure")) { BookingDate_DepartureDate_HotelCheckInDateColumn = TabDetail; BookingDate_DepartureDate_HotelCheckInDate_Visible = true; }
								if(TabName.contains("Name")) { PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn = TabDetail; PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible = true; }
								if(TabName.contains("No")) { DropAddress_BusNo_TrainNo_DescriptionColumn = TabDetail; DropAddress_BusNo_TrainNo_Description_Visible = true; }
								if(TabName.contains("Adult") || TabName.contains("No of person")) { NoOfpersonColumn = TabDetail; NoOfperson_Visible = true; }
								if(TabName.contains("Remarks")) { RemarksColumn = TabDetail; Remarks_Visible = true; }

							}

							if( ToPlace_HotelName_Visible == false||  FromPlace_HotelCity_Visible == false||  BookingDate_DepartureDate_HotelCheckInDate_Visible == false||  NoOfperson_Visible == false|| Remarks_Visible == false||  PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible == false||DropAddress_BusNo_TrainNo_Description_Visible == false) {
								ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[1]");ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td//span[1]");
								Issues = Issues+"\n "+"Not showing Related tab details for "+bookingMode+" Travel MOde in "+i+" Travel Record"; 
								pic =true;
							}



							if(FromPlace_HotelCity_Visible == true){
								Actual_FromPlace_HotelCity = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + FromPlace_HotelCityColumn + "]/span[2]");

								if (Actual_FromPlace_HotelCity.contains(Expected_FromPlace_HotelCity)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ FromPlace_HotelCityColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ FromPlace_HotelCityColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_FromPlace_HotelCity + ", Actual "
											+ Actual_FromPlace_HotelCity);
									pic = true;
								}
							}


							if(ToPlace_HotelName_Visible == true){
								Actual_ToPlace_HotelName = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + ToPlace_HotelNameColumn + "]/span[2]");

								if (Actual_ToPlace_HotelName.contains(Expected_ToPlace_HotelName)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ ToPlace_HotelNameColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ ToPlace_HotelNameColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_ToPlace_HotelName + ", Actual "
											+ Actual_ToPlace_HotelName);
									pic = true;
								}
							}


							if(PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible == true){
								Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo = ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");

								if (Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo
										.contains(Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected "
											+ Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo + ", Actual "
											+ Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo);
									pic = true;
								}
							}


							if(DropAddress_BusNo_TrainNo_Description_Visible == true){
								Actual_DropAddress_BusNo_TrainNo_Description = ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");


								if (Actual_DropAddress_BusNo_TrainNo_Description
										.contains(Expected_DropAddress_BusNo_TrainNo_Description)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_DropAddress_BusNo_TrainNo_Description
											+ ", Actual " + Actual_DropAddress_BusNo_TrainNo_Description);
									pic = true;
								}
							}


							if(BookingDate_DepartureDate_HotelCheckInDate_Visible == true){
								Actual_BookingDate_DepartureDate_HotelCheckInDate = ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");


								if (Actual_BookingDate_DepartureDate_HotelCheckInDate
										.contains(Expected_BookingDate_DepartureDate_HotelCheckInDate)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_BookingDate_DepartureDate_HotelCheckInDate
											+ ", Actual " + Actual_BookingDate_DepartureDate_HotelCheckInDate);
									pic = true;
								}
							}


							if(NoOfperson_Visible == true){
								Actual_NoOfperson = Integer.valueOf(ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn + "]/span[2]"));

								if (Actual_NoOfperson == (Expected_NoOfperson)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
											+ "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
											+ "]/span[2]");
									Issues = Issues+"\n "+(
											"Expected " + Expected_NoOfperson + ", Actual " + Actual_NoOfperson);
									pic = true;
								}
							}

							if(Remarks_Visible == true){
								Actual_Remarks = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");

								if (Actual_Remarks.contains(Expected_Remarks)) {
									ds.makeGreen("x",
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
								} else {
									ds.makeRed("x",
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_Remarks + ", Actual " + Actual_Remarks);
									pic = true;
								}
							}


							// Booking details validations


							if (pic == true) {
								Issues = Issues + "\n " + ("In " + i + " Travel records the booking details for "+ bookingMode + " was showing Wrong in Settlement Application Approval ");
							}

							break;
						}

						//// TODO Validation Of Train Details
						case ("Train"): {


							int total_detailsTabs = ds.xTotalRecords(Xpath_Of_The_Booking_Details+ "//tr[1]/td");
							for(int TabDetail=2;TabDetail<=total_detailsTabs;TabDetail++) {

								String TabName=ds.XpGetText(Xpath_Of_The_Booking_Details+ "//tr[1]/td["+TabDetail+"]//span[1]");

								if(TabName.contains("From") || TabName.contains("From Place")) { FromPlace_HotelCityColumn = TabDetail; FromPlace_HotelCity_Visible = true; }
								if(TabName.contains("To") || TabName.contains("To Place")) { ToPlace_HotelNameColumn = TabDetail; ToPlace_HotelName_Visible = true; }
								if(TabName.contains("Booking") || TabName.contains("Departure")) { BookingDate_DepartureDate_HotelCheckInDateColumn = TabDetail; BookingDate_DepartureDate_HotelCheckInDate_Visible = true; }
								if(TabName.contains("Name")) { PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn = TabDetail; PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible = true; }
								if(TabName.contains("No")) { DropAddress_BusNo_TrainNo_DescriptionColumn = TabDetail; DropAddress_BusNo_TrainNo_Description_Visible = true; }
								if(TabName.contains("Adult") || TabName.contains("No of person")) { NoOfpersonColumn = TabDetail; NoOfperson_Visible = true; }
								if(TabName.contains("Remarks")) { RemarksColumn = TabDetail; Remarks_Visible = true; }

							}

							if( ToPlace_HotelName_Visible == false||  FromPlace_HotelCity_Visible == false||  BookingDate_DepartureDate_HotelCheckInDate_Visible == false||  NoOfperson_Visible == false|| Remarks_Visible == false||  PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible == false||DropAddress_BusNo_TrainNo_Description_Visible == false) {
								ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[1]");ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td//span[1]");
								Issues = Issues+"\n "+"Not showing Related tab details for "+bookingMode+" Travel MOde in "+i+" Travel Record"; 
								pic =true;
							}


							if(FromPlace_HotelCity_Visible == true){
								Actual_FromPlace_HotelCity = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + FromPlace_HotelCityColumn + "]/span[2]");

								if (Actual_FromPlace_HotelCity.contains(Expected_FromPlace_HotelCity)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ FromPlace_HotelCityColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ FromPlace_HotelCityColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_FromPlace_HotelCity + ", Actual "
											+ Actual_FromPlace_HotelCity);
									pic = true;
								}
							}

							if(ToPlace_HotelName_Visible == true){
								Actual_ToPlace_HotelName = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + ToPlace_HotelNameColumn + "]/span[2]");

								if (Actual_ToPlace_HotelName.contains(Expected_ToPlace_HotelName)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ ToPlace_HotelNameColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ ToPlace_HotelNameColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_ToPlace_HotelName + ", Actual "
											+ Actual_ToPlace_HotelName);
									pic = true;
								}
							}

							if(PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible == true){

								Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo = ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");

								if (Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo
										.contains(Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected "
											+ Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo + ", Actual "
											+ Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo);
									pic = true;
								}
							}

							if(DropAddress_BusNo_TrainNo_Description_Visible == true){
								Actual_DropAddress_BusNo_TrainNo_Description = ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");


								if (Actual_DropAddress_BusNo_TrainNo_Description
										.contains(Expected_DropAddress_BusNo_TrainNo_Description)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_DropAddress_BusNo_TrainNo_Description
											+ ", Actual " + Actual_DropAddress_BusNo_TrainNo_Description);
									pic = true;
								}
							}

							if(BookingDate_DepartureDate_HotelCheckInDate_Visible == true){
								Actual_BookingDate_DepartureDate_HotelCheckInDate = ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");


								if (Actual_BookingDate_DepartureDate_HotelCheckInDate
										.contains(Expected_BookingDate_DepartureDate_HotelCheckInDate)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_BookingDate_DepartureDate_HotelCheckInDate
											+ ", Actual " + Actual_BookingDate_DepartureDate_HotelCheckInDate);
									pic = true;
								}
							}

							if(NoOfperson_Visible == true){

								Actual_NoOfperson = Integer.valueOf(ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn + "]/span[2]"));

								if (Actual_NoOfperson == (Expected_NoOfperson)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
											+ "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
											+ "]/span[2]");
									Issues = Issues+"\n "+(
											"Expected " + Expected_NoOfperson + ", Actual " + Actual_NoOfperson);
									pic = true;
								}
							}

							if(Remarks_Visible == true){
								Actual_Remarks = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");

								if (Actual_Remarks.contains(Expected_Remarks)) {
									ds.makeGreen("x",
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
								} else {
									ds.makeRed("x",
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_Remarks + ", Actual " + Actual_Remarks);
									pic = true;
								}
							}




							if (pic == true) {
								Issues = Issues + "\n " + ("In " + i + " Travel records the booking details for "
										+ bookingMode + " was showing Wrong in Settlement Application Approval ");
							}

							break;
						}

						//// TODO Validation Of Flight Details
						case ("Flight"): {

							int total_detailsTabs = ds.xTotalRecords(Xpath_Of_The_Booking_Details+ "//tr[1]/td");
							for(int TabDetail=2;TabDetail<=total_detailsTabs;TabDetail++) {

								String TabName=ds.XpGetText(Xpath_Of_The_Booking_Details+ "//tr[1]/td["+TabDetail+"]//span[1]");
								if(TabName.contains("From") || TabName.contains("From Place")) { FromPlace_HotelCityColumn = TabDetail; FromPlace_HotelCity_Visible = true; }
								if(TabName.contains("To") || TabName.contains("To Place")) { ToPlace_HotelNameColumn = TabDetail; ToPlace_HotelName_Visible = true; }
								if(TabName.contains("Booking") || TabName.contains("Departure")) { BookingDate_DepartureDate_HotelCheckInDateColumn = TabDetail; BookingDate_DepartureDate_HotelCheckInDate_Visible = true; }
								if(TabName.contains("Name")) { PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn = TabDetail; PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible = true; }
								if(TabName.contains("Adult") || TabName.contains("No of person")) { NoOfpersonColumn = TabDetail; NoOfperson_Visible = true; }
								if(TabName.contains("Remarks")) { RemarksColumn = TabDetail; Remarks_Visible = true; }

							}

							if( ToPlace_HotelName_Visible == false||  FromPlace_HotelCity_Visible == false||  BookingDate_DepartureDate_HotelCheckInDate_Visible == false||  NoOfperson_Visible == false|| Remarks_Visible == false||  PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible == false) {
								ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[1]");ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td//span[1]");
								Issues = Issues+"\n "+"Not showing Related tab details for "+bookingMode+" Travel MOde in "+i+" Travel Record"; pic =true;
							}

							if(FromPlace_HotelCity_Visible == true){
								Actual_FromPlace_HotelCity = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + FromPlace_HotelCityColumn + "]/span[2]");

								if (Actual_FromPlace_HotelCity.contains(Expected_FromPlace_HotelCity)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ FromPlace_HotelCityColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ FromPlace_HotelCityColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_FromPlace_HotelCity + ", Actual "
											+ Actual_FromPlace_HotelCity);
									pic = true;
								}
							}

							if(ToPlace_HotelName_Visible == true){
								Actual_ToPlace_HotelName = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + ToPlace_HotelNameColumn + "]/span[2]");

								if (Actual_ToPlace_HotelName.contains(Expected_ToPlace_HotelName)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ ToPlace_HotelNameColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ ToPlace_HotelNameColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_ToPlace_HotelName + ", Actual "
											+ Actual_ToPlace_HotelName);
									pic = true;
								}
							}

							if(PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible == true){
								Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo = ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");

								if (Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo
										.contains(Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected "
											+ Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo + ", Actual "
											+ Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo);
									pic = true;
								}
							}


							if(BookingDate_DepartureDate_HotelCheckInDate_Visible == true){
								Actual_BookingDate_DepartureDate_HotelCheckInDate = ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");


								if (Actual_BookingDate_DepartureDate_HotelCheckInDate
										.contains(Expected_BookingDate_DepartureDate_HotelCheckInDate)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_BookingDate_DepartureDate_HotelCheckInDate
											+ ", Actual " + Actual_BookingDate_DepartureDate_HotelCheckInDate);
									pic = true;
								}
							}


							if(NoOfperson_Visible == true){
								Actual_NoOfperson = Integer.valueOf(ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn + "]/span[2]"));

								if (Actual_NoOfperson == (Expected_NoOfperson)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
											+ "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
											+ "]/span[2]");
									Issues = Issues+"\n "+(
											"Expected " + Expected_NoOfperson + ", Actual " + Actual_NoOfperson);
									pic = true;
								}
							}


							if(Remarks_Visible == true){
								Actual_Remarks = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");

								if (Actual_Remarks.contains(Expected_Remarks)) {
									ds.makeGreen("x",
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
								} else {
									ds.makeRed("x",
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_Remarks + ", Actual " + Actual_Remarks);
									pic = true;
								}
							}


							if (pic == true) {
								Issues = Issues + "\n " + ("In " + i + " Travel records the booking details for "
										+ bookingMode + " was showing Wrong in Settlement Application Approval ");
							}

							break;
						}

						//// TODO Validation Of Other Details
						case ("Other"): {


							int total_detailsTabs = ds.xTotalRecords(Xpath_Of_The_Booking_Details+ "//tr[1]/td");
							for(int TabDetail=2;TabDetail<=total_detailsTabs;TabDetail++) {

								String TabName=ds.XpGetText(Xpath_Of_The_Booking_Details+ "//tr[1]/td["+TabDetail+"]//span[1]");

								if(TabName.contains("Bill No")) { PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn = TabDetail; PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible = true; }
								if(TabName.contains("Description")) { DropAddress_BusNo_TrainNo_DescriptionColumn = TabDetail; DropAddress_BusNo_TrainNo_Description_Visible = true; }
								if(TabName.contains("Adult") || TabName.contains("No of person")) { NoOfpersonColumn = TabDetail; NoOfperson_Visible = true; }
								if(TabName.contains("Remarks")) { RemarksColumn = TabDetail; Remarks_Visible = true; }

							}

							if(PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible == false||  DropAddress_BusNo_TrainNo_Description_Visible == false||  NoOfperson_Visible == false|| Remarks_Visible == false) {
								ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[1]");ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td//span[1]");
								Issues = Issues+"\n "+"Not showing Related tab details for "+bookingMode+" Travel MOde in "+i+" Travel Record"; 
								pic =true;
							}


							if( PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible == true) {
								// PickUp Address / Bus Name / Train Name / Airline Name / Bill No
								Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo = ds
										.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");

								if (Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo
										.contains(Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected "
											+ Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo + ", Actual "
											+ Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo);
									pic = true;
								}
							}

							if( DropAddress_BusNo_TrainNo_Description_Visible == true) {
								// Drop Address / Bus No / Train No / Description
								Actual_DropAddress_BusNo_TrainNo_Description = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" 
										+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");

								if (Actual_DropAddress_BusNo_TrainNo_Description
										.contains(Expected_DropAddress_BusNo_TrainNo_Description)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_DropAddress_BusNo_TrainNo_Description
											+ ", Actual " + Actual_DropAddress_BusNo_TrainNo_Description);
									pic = true;
								}
							}

							if( NoOfperson_Visible== true) {
								// Number of Persons
								Actual_NoOfperson = Integer.valueOf(ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn + "]/span[2]"));

								if (Actual_NoOfperson == (Expected_NoOfperson)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
											+ "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
											+ "]/span[2]");
									Issues = Issues+"\n "+(
											"Expected " + Expected_NoOfperson + ", Actual " + Actual_NoOfperson);
									pic = true;
								}

							}


							if( Remarks_Visible == true) {
								// Remarks
								Actual_Remarks = ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");

								if (Actual_Remarks.contains(Expected_Remarks)) {
									ds.makeGreen("x",
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
								} else {
									ds.makeRed("x",
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_Remarks + ", Actual " + Actual_Remarks);
									pic = true;
								}
							}


							if (pic == true) {
								Issues = Issues + "\n " + ("In " + i + " Travel records the booking details for "
										+ bookingMode + " was showing Wrong in Settlement Application Approval ");
							}

							break;
						}

						//// TODO Validation Of Hotel Details
						case ("Hotel"): {

							int total_detailsTabs = ds.xTotalRecords(Xpath_Of_The_Booking_Details+ "//tr[1]/td");
							for(int TabDetail=2;TabDetail<=total_detailsTabs;TabDetail++) {

								String TabName=ds.XpGetText(Xpath_Of_The_Booking_Details+ "//tr[1]/td["+TabDetail+"]//span[1]");
								if(TabName.contains("City")) { FromPlace_HotelCityColumn = TabDetail; FromPlace_HotelCity_Visible = true; }
								if(TabName.contains("Hotel Name")) { ToPlace_HotelNameColumn = TabDetail; ToPlace_HotelName_Visible = true; }
								if(TabName.contains("Check In Date")) { BookingDate_DepartureDate_HotelCheckInDateColumn = TabDetail; BookingDate_DepartureDate_HotelCheckInDate_Visible = true; }
								if(TabName.contains("Check In Time")) { HotelEarlyCheckInTimeColumn = TabDetail; HotelEarlyCheckInTime_Visible = true; }
								if(TabName.contains("Check Out Date")) { HotelCheckOutDateColumn = TabDetail; HotelCheckOutDate_Visible = true; }
								if(TabName.contains("Check Out Time")) { HotelEarlyCheckOutTimeColumn = TabDetail; HotelEarlyCheckOutTime_Visible = true; }
								if(TabName.contains("EarlyIn")) { HotelEarlyCheckInColumn = TabDetail; HotelEarlyCheckIn_Visible = true; }
								if(TabName.contains("LateOut")) { HotelEarlyCheckOutColumn = TabDetail; HotelEarlyCheckOut_Visible = true; }
								if(TabName.contains("Adult") || TabName.contains("No of person")) { NoOfpersonColumn = TabDetail; NoOfperson_Visible = true; }
								if(TabName.contains("Remarks")) { RemarksColumn = TabDetail; Remarks_Visible = true; }

							}

							if(FromPlace_HotelCity_Visible  == false||ToPlace_HotelName_Visible  == false|| BookingDate_DepartureDate_HotelCheckInDate_Visible  == false||HotelEarlyCheckInTime_Visible == false|| HotelCheckOutDate_Visible == false||  HotelEarlyCheckOutTime_Visible == false||  HotelEarlyCheckIn_Visible == false|| HotelEarlyCheckOut_Visible  == false|| NoOfperson_Visible == false|| Remarks_Visible  == false) {
								ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[1]");ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td//span[1]");
								Issues = Issues+"\n "+"Not showing Related tab details for "+bookingMode+" Travel MOde in "+i+" Travel Record"; 
								pic =true;
							}


							if( ToPlace_HotelName_Visible == true){
								// To Place / Hotel Name
								Actual_ToPlace_HotelName = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
										+ ToPlace_HotelNameColumn + "]/span[2]");

								if ((Actual_ToPlace_HotelName.replace(" ", ""))
										.contains(Expected_ToPlace_HotelName.replace(" ", ""))) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ ToPlace_HotelNameColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ ToPlace_HotelNameColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_ToPlace_HotelName + ", Actual "
											+ Actual_ToPlace_HotelName);
									pic = true;
								}
							}

							if( FromPlace_HotelCity_Visible == true){

								// From Place / Hotel City
								Actual_FromPlace_HotelCity = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
										+ FromPlace_HotelCityColumn + "]/span[2]");

								if (Actual_FromPlace_HotelCity.replace(" ", "")
										.contains(Expected_FromPlace_HotelCity.replace(" ", ""))) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ FromPlace_HotelCityColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ FromPlace_HotelCityColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_FromPlace_HotelCity + ", Actual "
											+ Actual_FromPlace_HotelCity);
									pic = true;
								}
							}


							if( BookingDate_DepartureDate_HotelCheckInDate_Visible == true){
								// Booking Date / Departure Date / Hotel Check-in Date
								Actual_BookingDate_DepartureDate_HotelCheckInDate = ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");


								if (Actual_BookingDate_DepartureDate_HotelCheckInDate
										.contains(Expected_BookingDate_DepartureDate_HotelCheckInDate)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_BookingDate_DepartureDate_HotelCheckInDate
											+ ", Actual " + Actual_BookingDate_DepartureDate_HotelCheckInDate);
									pic = true;
								}
							}


							if( NoOfperson_Visible == true){
								// Number of Persons
								Actual_NoOfperson = Integer.valueOf(ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn + "]/span[2]"));

								if (Actual_NoOfperson == (Expected_NoOfperson)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
											+ "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
											+ "]/span[2]");
									Issues = Issues+"\n "+(
											"Expected " + Expected_NoOfperson + ", Actual " + Actual_NoOfperson);
									pic = true;
								}

							}


							if( Remarks_Visible == true){
								// Remarks
								Actual_Remarks = ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");

								if (Actual_Remarks.contains(Expected_Remarks)) {
									ds.makeGreen("x",
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
								} else {
									ds.makeRed("x",
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_Remarks + ", Actual " + Actual_Remarks);
									pic = true;
								}

							}


							if( HotelCheckOutDate_Visible == true){
								// Hotel Check-out Date
								Actual_HotelCheckOutDate = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
										+ HotelCheckOutDateColumn + "]/span[2]");

								if (Actual_HotelCheckOutDate.contains(Expected_HotelCheckOutDate)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ HotelCheckOutDateColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ HotelCheckOutDateColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_HotelCheckOutDate + ", Actual "
											+ Actual_HotelCheckOutDate);
									pic = true;
								}
							}


							if( HotelEarlyCheckInTime_Visible == true && HotelEarlyCheckIn_Visible == true){
								// Hotel Early Check-in
								Actual_HotelEarlyCheckIn = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
										+ HotelEarlyCheckInColumn + "]/span[2]");

								// Hotel Early Check-in Time
								if (Expected_HotelEarlyCheckIn) {

								}
								Actual_HotelEarlyCheckInTime = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
										+ HotelEarlyCheckInTimeColumn + "]/span[2]");

								if (Actual_HotelEarlyCheckIn.equalsIgnoreCase("no")
										&& Expected_HotelEarlyCheckIn == false) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ HotelEarlyCheckInColumn + "]/span[2]");
									if (Actual_HotelEarlyCheckInTime.isEmpty()) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ HotelEarlyCheckInTimeColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ HotelEarlyCheckInTimeColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_HotelEarlyCheckInTime + ", Actual "
												+ Actual_HotelEarlyCheckInTime);
										pic = true;
									}
								}
							}


							if( HotelEarlyCheckOutTime_Visible == true && HotelEarlyCheckOut_Visible == true){
								// Hotel Early Check-out
								Actual_HotelEarlyCheckOut = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
										+ HotelEarlyCheckOutColumn + "]/span[2]");


								// Hotel Early Check-out Time

								if (Expected_HotelEarlyCheckOut) {

								}
								Actual_HotelEarlyCheckOutTime = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
										+ HotelEarlyCheckOutTimeColumn + "]/span[2]");

								// Check Out Date and Time Validation
								if (Actual_HotelEarlyCheckOut.equalsIgnoreCase("yes")
										&& Expected_HotelEarlyCheckOut == true) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ HotelEarlyCheckOutColumn + "]/span[2]");
									if (Expected_HotelEarlyCheckOutTime.contains(Actual_HotelEarlyCheckOutTime)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ HotelEarlyCheckOutTimeColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ HotelEarlyCheckOutTimeColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_HotelEarlyCheckOutTime + ", Actual "+ Actual_HotelEarlyCheckOutTime);
										pic = true;
									}
								} else if ((Actual_HotelEarlyCheckOut.equalsIgnoreCase("no")
										&& Expected_HotelEarlyCheckOut == true)
										|| (Actual_HotelEarlyCheckOut.equalsIgnoreCase("yes")
												&& Expected_HotelEarlyCheckOut == false)) {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ HotelEarlyCheckOutColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_HotelEarlyCheckOut + ", Actual "
											+ Actual_HotelEarlyCheckOut);
									pic = true;
								}

								if (Actual_HotelEarlyCheckOut.equalsIgnoreCase("no")
										&& Expected_HotelEarlyCheckOut == false) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ HotelEarlyCheckOutColumn + "]/span[2]");
									if (Actual_HotelEarlyCheckOutTime.isEmpty()) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ HotelEarlyCheckOutTimeColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ HotelEarlyCheckOutTimeColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_HotelEarlyCheckOutTime + ", Actual "
												+ Actual_HotelEarlyCheckOutTime);
										pic = true;
									}
								}
							}


							// Booking details validations



							if (pic == true) {
								Issues = Issues + "\n " + ("In " + i + " Travel records the booking details for "
										+ bookingMode + " was showing Wrong in Settlement Application Approval ");
							}

							break;
						}

						//// TODO Validation Of Auto Details
						case ("Auto"): {




							int total_detailsTabs = ds.xTotalRecords(Xpath_Of_The_Booking_Details+ "//tr[1]/td");
							for(int TabDetail=2;TabDetail<=total_detailsTabs;TabDetail++) {

								String TabName=ds.XpGetText(Xpath_Of_The_Booking_Details+ "//tr[1]/td["+TabDetail+"]//span[1]");
								if(TabName.contains("From") || TabName.contains("From Place")) { FromPlace_HotelCityColumn = TabDetail; FromPlace_HotelCity_Visible = true; }
								if(TabName.contains("To") || TabName.contains("To Place")) { ToPlace_HotelNameColumn = TabDetail; ToPlace_HotelName_Visible = true; }
								if(TabName.contains("Booking Date") || TabName.contains("Departure")) { BookingDate_DepartureDate_HotelCheckInDateColumn = TabDetail; BookingDate_DepartureDate_HotelCheckInDate_Visible = true; }
								if(TabName.contains("Auto No")) { DropAddress_BusNo_TrainNo_AutoNo_DescriptionColumn = TabDetail; DropAddress_BusNo_TrainNo_AutoNo_Description_Visible = true; }
								if(TabName.contains("Description")) { DropAddress_BusNo_TrainNo_DescriptionColumn = TabDetail; DropAddress_BusNo_TrainNo_Description_Visible = true; }
								if(TabName.contains("Adult") || TabName.contains("No of person")) { NoOfpersonColumn = TabDetail; NoOfperson_Visible = true; }
								if(TabName.contains("Remarks")) { RemarksColumn = TabDetail; Remarks_Visible = true; }

							}

							if(FromPlace_HotelCity_Visible  == false||ToPlace_HotelName_Visible  == false|| BookingDate_DepartureDate_HotelCheckInDate_Visible  == false|| NoOfperson_Visible == false|| Remarks_Visible  == false || DropAddress_BusNo_TrainNo_Description_Visible==false) {
								ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[1]");ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td//span[1]");
								Issues = Issues+"\n "+"Not showing Related tab details for "+bookingMode+" Travel MOde in "+i+" Travel Record"; 
								pic =true;
							}

							if( FromPlace_HotelCity_Visible== true) {
								// From Place / Hotel City
								Actual_FromPlace_HotelCity = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
										+ FromPlace_HotelCityColumn + "]/span[2]");

								if (Actual_FromPlace_HotelCity.contains(Expected_FromPlace_HotelCity)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ FromPlace_HotelCityColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ FromPlace_HotelCityColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_FromPlace_HotelCity + ", Actual "
											+ Actual_FromPlace_HotelCity);
									pic = true;
								}

							}


							if( ToPlace_HotelName_Visible== true) {
								// To Place / Hotel Name
								Actual_ToPlace_HotelName = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
										+ ToPlace_HotelNameColumn + "]/span[2]");

								if (Actual_ToPlace_HotelName.contains(Expected_ToPlace_HotelName)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ ToPlace_HotelNameColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ ToPlace_HotelNameColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_ToPlace_HotelName + ", Actual "
											+ Actual_ToPlace_HotelName);
									pic = true;
								}
							}

							if( DropAddress_BusNo_TrainNo_AutoNo_Description_Visible== true) {
								// Drop Address / Bus No / Train No / Description
								Actual_DropAddress_BusNo_TrainNo_Description = ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + DropAddress_BusNo_TrainNo_AutoNo_DescriptionColumn + "]/span[2]");


								if (Actual_DropAddress_BusNo_TrainNo_Description
										.contains(Expected_DropAddress_BusNo_TrainNo_Description)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ DropAddress_BusNo_TrainNo_AutoNo_DescriptionColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ DropAddress_BusNo_TrainNo_AutoNo_DescriptionColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_DropAddress_BusNo_TrainNo_Description
											+ ", Actual " + Actual_DropAddress_BusNo_TrainNo_Description);
									pic = true;
								}
							}



							if( DropAddress_BusNo_TrainNo_Description_Visible== true) {
								// Drop Address / Bus No / Train No / Description
								Actual_DropAddress_BusNo_TrainNo_Description = ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");


								if (Actual_DropAddress_BusNo_TrainNo_Description
										.contains(Expected_DropAddress_BusNo_TrainNo_Description)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_DropAddress_BusNo_TrainNo_Description
											+ ", Actual " + Actual_DropAddress_BusNo_TrainNo_Description);
									pic = true;
								}
							}


							if( BookingDate_DepartureDate_HotelCheckInDate_Visible== true) {
								// Booking Date / Departure Date / Hotel Check-in Date
								Actual_BookingDate_DepartureDate_HotelCheckInDate = ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");


								if (Actual_BookingDate_DepartureDate_HotelCheckInDate
										.contains(Expected_BookingDate_DepartureDate_HotelCheckInDate)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_BookingDate_DepartureDate_HotelCheckInDate
											+ ", Actual " + Actual_BookingDate_DepartureDate_HotelCheckInDate);
									pic = true;
								}
							}


							if( NoOfperson_Visible== true) {
								// Number of Persons
								Actual_NoOfperson = Integer.valueOf(ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn + "]/span[2]"));

								if (Actual_NoOfperson == (Expected_NoOfperson)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
											+ "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
											+ "]/span[2]");
									Issues = Issues+"\n "+(
											"Expected " + Expected_NoOfperson + ", Actual " + Actual_NoOfperson);
									pic = true;
								}
							}


							if( Remarks_Visible== true) {
								// Remarks
								Actual_Remarks = ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");

								if (Actual_Remarks.contains(Expected_Remarks)) {
									ds.makeGreen("x",
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
								} else {
									ds.makeRed("x",
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_Remarks + ", Actual " + Actual_Remarks);
									pic = true;
								}
							}


							if(pic==true) {
								Issues =("In "+i+" Travel records the booking details for "+bookingMode+" was not showing Properly")+"\n "+Issues;
							}

							break;
						}

						}
						if (pic == true) {
							ds.TakeScreenshotOnImage("In " + i + " Travel records the booking details was showing Wrong for the "+ BookingMode +" ",Issues, FolderName);
							pic = false;
						}
					}
				}
			}
		}
	}


	public static void Travel_Help_Desk_Records_Adding() throws Exception {

		String BaseXpathForBookingDetails = "//table[@id='ctl00_ContentPlaceHolder3_Grv_Other']//tr[@align='center']";
		String BaseXpathForTravelRecords="//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail']//tr[@class='middle_table']";



		// Closing the Booking panel if Open
		try {
			ds.xClick("//span[@class='ui-button-icon ui-icon ui-icon-closethick']");
		} catch (Exception e) {}

		ds.ImpWait(5);
		//clicking On the Booking details Panel From Travel Records
		int Booking_Details_Column_No =0;

		{
			int totalTravelRecordsHeaders = ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail']//th");
			for(int i=1;i<=totalTravelRecordsHeaders;i++) {
				String HeaderName = ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail']//th["+i+"]");
				if(HeaderName.equalsIgnoreCase("Booking Details")) {
					Booking_Details_Column_No=i;
					break;
				}
			}
		}


		int Mode_Column_No =0,Description_Column_No =0,HelpDesk_Amount_Column_No =0,Self_Book_Column_No =0,Upload_File_Column_No =0,
				Status_Column_No =0,Booked_by_Column_No =0,Booking_Date_Column_No =0,Vendor_Name_Column_No =0,Add_Column_No =0,No_Attachment_Column_No =0;
		boolean Mode_Column_Visible = false,Description_Column_Visible = false,HelpDesk_Amount_Column_Visible = false,Self_Book_Column_Visible = false,Upload_File_Column_Visible = false,No_Attachment_Column_Visible = false,
				Status_Column_Visible = false,Booked_by_Column_Visible = false,Booking_Date_Column_Visible = false,Vendor_Name_Column_Visible = false,Add_Column_Visible = false;

		// Collecting the Headers Details
		{
			ds.xClick(BaseXpathForTravelRecords+"//td["+Booking_Details_Column_No+"]//img");
			int TotalHeaders = ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder3_Grv_Other']//th");

			for(int i =1;i<=TotalHeaders;i++) {
				String HeaderName = ds.XpGetText("//table[@id='ctl00_ContentPlaceHolder3_Grv_Other']//th["+i+"]");

				if(HeaderName.equalsIgnoreCase("Mode")) { Mode_Column_No = i; Mode_Column_Visible = true; }
				else if(HeaderName.equalsIgnoreCase("Description")) { Description_Column_No = i; Description_Column_Visible = true; }
				else if(HeaderName.equalsIgnoreCase("HelpDesk Amount")) { HelpDesk_Amount_Column_No = i; HelpDesk_Amount_Column_Visible = true; }
				else if(HeaderName.equalsIgnoreCase("Self Book")) { Self_Book_Column_No = i; Self_Book_Column_Visible = true; }
				else if(HeaderName.equalsIgnoreCase("Upload File")) { Upload_File_Column_No = i; Upload_File_Column_Visible = true; }
				else if(HeaderName.equalsIgnoreCase("No Attachment")) { No_Attachment_Column_No = i; No_Attachment_Column_Visible = true; }
				else if(HeaderName.equalsIgnoreCase("Status")) { Status_Column_No = i; Status_Column_Visible = true; }
				else if(HeaderName.equalsIgnoreCase("Booked by")) { Booked_by_Column_No = i; Booked_by_Column_Visible = true; }
				else if(HeaderName.equalsIgnoreCase("Booking Date")) { Booking_Date_Column_No = i; Booking_Date_Column_Visible = true; }
				else if(HeaderName.equalsIgnoreCase("Vendor Name")) { Vendor_Name_Column_No = i; Vendor_Name_Column_Visible = true; }
				else if(HeaderName.equalsIgnoreCase("Add")) { Add_Column_No = i; Add_Column_Visible = true; }

			}
		}

		
		
		int totalNewHelpDeskBookingRecords = Travel_Help_Desk_Add_Records.get_Total_Travel_Booking_Records();

		for(int i=1;i<=totalNewHelpDeskBookingRecords;i++) {

			// All Filling data Gathering 
			String Mode= Travel_Help_Desk_Add_Records.get_Travel_Booking_Mode(i),
					Description= Travel_Help_Desk_Add_Records.get_Travel_Booking_Outer_Description(i),
					Vendor_Name= Travel_Help_Desk_Add_Records.get_Travel_Help_desk_Vendor_Name(i);
			int HelpDesk_Amount= (int)Travel_Help_Desk_Add_Records.get_Travel_Help_desk_Booking_Approval_Amount(i);
			boolean Self_Book= Travel_Help_Desk_Add_Records.get_Travel_Help_desk_Self_Book(i),
					No_Attachment = Travel_Help_Desk_Add_Records.get_Travel_Help_desk_No_Attachment(i);
			
			int TravelRecord = Travel_Help_Desk_Add_Records.get_Travel_Booking_SNo_Map(i);

			// Closing the Booking panel if Open
			try {
				ds.xClick("//span[@class='ui-button-icon ui-icon ui-icon-closethick']");
			} catch (Exception e) {}


			//clicking On the Booking details Panel From Travel Records
			ds.xClick(BaseXpathForTravelRecords+"["+TravelRecord+"]//td["+Booking_Details_Column_No+"]//img");

			int RecordNo =ds.xTotalRecords(BaseXpathForBookingDetails);

			// Filling the Data in the Booking Details
			boolean BookingAdd=Travel_Help_Desk_Add_Records.get_Travel_Booking_Availability(i);

			ds.xDropDownSelect(BaseXpathForBookingDetails+"["+RecordNo+"]//td["+Mode_Column_No+"]//select",Mode);

			if(BookingAdd==true) {
				ds.xSendkeys(BaseXpathForBookingDetails+"["+RecordNo+"]//td["+Description_Column_No+"]//textarea",Description+" Booking details Added");
			}
			if(BookingAdd==false){
				ds.xSendkeys(BaseXpathForBookingDetails+"["+RecordNo+"]//td["+Description_Column_No+"]//textarea",Description+" Booking details Not Added");
			}

			ds.xSendkeys(BaseXpathForBookingDetails+"["+RecordNo+"]//td["+HelpDesk_Amount_Column_No+"]//input",HelpDesk_Amount);

			ds.xSendkeys(BaseXpathForBookingDetails+"["+RecordNo+"]//td["+Vendor_Name_Column_No+"]//input",Vendor_Name);

//			if(Self_Book==true) {
//				ds.xClick(BaseXpathForBookingDetails+"["+RecordNo+"]//td["+Self_Book_Column_No+"]//input");
//			}else {
//				if(No_Attachment==true) {
//					ds.xClick(BaseXpathForBookingDetails+"["+RecordNo+"]//td["+No_Attachment_Column_No+"]//input");
//				}else {
//			
//				ds.xSendFile(BaseXpathForBookingDetails+"["+RecordNo+"]//td["+Upload_File_Column_No+"]/label//input",test_File);
//				}
//			}
			

			String ModeType="";
			if(BookingAdd==true) {

				ds.xClick(BaseXpathForBookingDetails+"["+RecordNo+"]//td["+Mode_Column_No+"]//img");

				// Getting Travel Mode Type
				{
					int totalTravelModes=Travel_Application_Data.get_totalTravelModes();

					for(int aa=1;aa<=totalTravelModes;aa++) {
						String travelMode=Travel_Application_Data.get_TravelMode(aa);

						//System.out.println("Expected Travel Mode: "+Mode);
						//System.out.println("Actual Travel Mode: "+travelMode+ " At row "+aa);

						if(travelMode.equalsIgnoreCase(Mode)) {
							ModeType=Travel_Application_Data.get_TravelModeType(aa);
							break;
						}
					}
				}


				String FromPlace_HotelCity = "";
				String ToPlace_HotelName = "";
				Date BookingDate_DepartureDate_HotelCheckInDate = null ;
				Date HotelCheckOutDate = null ;
				String PickUpAddress_BusName_TrainName_AirlineName_BillNo = "";
				String DropAddress_BusNo_TrainNo_Description = "";
				int NoOfperson = 0;
				String Remarks = "";
				boolean HotelEarlyCheckIn = false;
				boolean HotelEarlyCheckOut = false;
				LocalDateTime HotelEarlyCheckInTime = null ;
				LocalDateTime HotelEarlyCheckOutTime = null ;


				try {
					FromPlace_HotelCity = Travel_Help_Desk_Add_Records.get_Travel_Booking_From_Place_Hotel_City(i);
				} catch (Exception e) {}

				try {
					ToPlace_HotelName = Travel_Help_Desk_Add_Records.get_Travel_Booking_To_Place_Hotel_Name(i);
				} catch (Exception e) {}

				try {
					BookingDate_DepartureDate_HotelCheckInDate = Travel_Help_Desk_Add_Records.get_Travel_Booking_BookingDate_DepartureDate_HotelCheckInDate(i);
				} catch (Exception e) {}

				try {
					PickUpAddress_BusName_TrainName_AirlineName_BillNo = Travel_Help_Desk_Add_Records.get_Travel_Booking_PickUpAddress_BusName_TrainName_AirlineName_BillNo(i);
				} catch (Exception e) {}

				try {
					HotelCheckOutDate = Travel_Help_Desk_Add_Records.get_Travel_Booking_Hotel_Checkout_Date(i);
				} catch (Exception e) {}

				try {
					DropAddress_BusNo_TrainNo_Description = Travel_Help_Desk_Add_Records.get_Travel_Booking_DropAddress_BusNo_TrainNo_Description(i);
				} catch (Exception e) { }

				try {
					NoOfperson = (int) Travel_Help_Desk_Add_Records.get_Travel_Booking_No_Of_Person(i);
				} catch (Exception e) {}

				try {
					Remarks = Travel_Help_Desk_Add_Records.get_Travel_Booking_Remarks(i);
				} catch (Exception e) {}

				try {
					HotelEarlyCheckIn = Travel_Help_Desk_Add_Records.get_Travel_Booking_HotelEarly_CheckIn(i);
				} catch (Exception e) {}

				try {
					HotelEarlyCheckOut = Travel_Help_Desk_Add_Records.get_Travel_Booking_HotelEarly_CheckOut(i);
				} catch (Exception e) {}

				try {
					HotelEarlyCheckInTime = Travel_Help_Desk_Add_Records.get_Travel_Booking_HotelEarly_CheckIn_Time(i);
				} catch (Exception e) {}

				try {
					HotelEarlyCheckOutTime = Travel_Help_Desk_Add_Records.get_Travel_Booking_HotelEarly_CheckOut_Time(i);
				} catch (Exception e) {}


				switch (ModeType) {

				case ("Train"):{

					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherFromPlace",FromPlace_HotelCity );
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherToPlace", ToPlace_HotelName);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherAirLineName", PickUpAddress_BusName_TrainName_AirlineName_BillNo);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherFlightNo", DropAddress_BusNo_TrainNo_Description);
					ds.idSelectDate("ctl00_ContentPlaceHolder3_txtHotelChkInDate", BookingDate_DepartureDate_HotelCheckInDate);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtAdultsCommanForAllMode", NoOfperson);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtRemarksCommanForAllMode",Remarks );


					ds.idClick("ctl00_ContentPlaceHolder3_lbtn_save");
					break;
				}
				case ("OTHER"):
				case ("Other"):{
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtBillNo", PickUpAddress_BusName_TrainName_AirlineName_BillNo);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtDescription", DropAddress_BusNo_TrainNo_Description);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtAdultsCommanForAllMode",NoOfperson );
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtRemarksCommanForAllMode", Remarks);
					ds.idClick("ctl00_ContentPlaceHolder3_lbtn_save");
					break;
				}
				case ("Hotel"):{
					if(HotelEarlyCheckIn==true) {
						ds.idClick("ctl00_ContentPlaceHolder3_rblEarlyCheckInLateCheckOut_0");
						ds.idSendkeysTime("ctl00_ContentPlaceHolder3_txtcheckinTime", HotelEarlyCheckInTime);
					}

					if(HotelEarlyCheckOut==true) {
						ds.idClick("ctl00_ContentPlaceHolder3_rblEarlyCheckInLateCheckOut_1");
						ds.idSendkeysTime("ctl00_ContentPlaceHolder3_txtCheckouttime", HotelEarlyCheckOutTime);
					}

					ds.idSelectDate("ctl00_ContentPlaceHolder3_txtHotelChkInDate", BookingDate_DepartureDate_HotelCheckInDate);
					ds.idSelectDate("ctl00_ContentPlaceHolder3_txtChkOutDate", HotelCheckOutDate);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtHotelCity", FromPlace_HotelCity);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherAirLineName", ToPlace_HotelName);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtAdultsCommanForAllMode", NoOfperson);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtRemarksCommanForAllMode", Remarks);

					ds.idClick("ctl00_ContentPlaceHolder3_lbtn_save");
					break;
				}
				case ("Flight"):{


					ds.idSelectDate("ctl00_ContentPlaceHolder3_txtHotelChkInDate", BookingDate_DepartureDate_HotelCheckInDate);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherFromPlace",FromPlace_HotelCity );
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherToPlace", ToPlace_HotelName);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherAirLineName", PickUpAddress_BusName_TrainName_AirlineName_BillNo);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtAdultsCommanForAllMode", NoOfperson);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtRemarksCommanForAllMode",Remarks );

					ds.idClick("ctl00_ContentPlaceHolder3_lbtn_save");
					break;
				}
				case ("Bus"):{


					ds.idSelectDate("ctl00_ContentPlaceHolder3_txtHotelChkInDate", BookingDate_DepartureDate_HotelCheckInDate);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherFromPlace",FromPlace_HotelCity );
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherToPlace", ToPlace_HotelName);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherAirLineName", PickUpAddress_BusName_TrainName_AirlineName_BillNo);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherFlightNo", DropAddress_BusNo_TrainNo_Description);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtAdultsCommanForAllMode", NoOfperson);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtRemarksCommanForAllMode",Remarks );
					ds.idClick("ctl00_ContentPlaceHolder3_lbtn_save");
					break;
				}
				case ("Auto"):{

					ds.idSelectDate("ctl00_ContentPlaceHolder3_txtHotelChkInDate", BookingDate_DepartureDate_HotelCheckInDate);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherFromPlace",FromPlace_HotelCity );
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherToPlace", ToPlace_HotelName);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherFlightNo", DropAddress_BusNo_TrainNo_Description);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtDescription", DropAddress_BusNo_TrainNo_Description+" Description");
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtAdultsCommanForAllMode", NoOfperson);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtRemarksCommanForAllMode",Remarks );

					ds.idClick("ctl00_ContentPlaceHolder3_lbtn_save");
					break;
				}
				// Filling the Cab Details
				case ("Car/Cab"):{
					ds.idSelectDate("ctl00_ContentPlaceHolder3_txtHotelChkInDate", BookingDate_DepartureDate_HotelCheckInDate);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherFromPlace", FromPlace_HotelCity);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherToPlace", ToPlace_HotelName);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtCabPickAddress", PickUpAddress_BusName_TrainName_AirlineName_BillNo);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtCabDropAddress", DropAddress_BusNo_TrainNo_Description);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtAdultsCommanForAllMode", NoOfperson);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtRemarksCommanForAllMode", Remarks);

					ds.idClick("ctl00_ContentPlaceHolder3_lbtn_save");
					break;
				}
				}
			}

			ds.xClick(BaseXpathForBookingDetails+"["+RecordNo+"]//td["+Add_Column_No+"]//a");
			ds.ImpWait(1);
			// Closing the Booking panel if Open
			try {
				ds.xClick("//span[@class='ui-button-icon ui-icon ui-icon-closethick']");
			} catch (Exception e) {}
		}


	}



	public static void Travel_Booking_Details_Validation_For_HelpDeskAdded_Records(String UptoBookingTableXpath,int Travel_Record, String FolderName) throws Exception {
		int i =Travel_Record;



		// getting the total Booking details in the Applicant Excel File
		int totalBokingDetailsInExcelFile = (int) Travel_Help_Desk_Add_Records.get_Total_Travel_Booking_Records();
		boolean Booking_Details_Found = false;
		String Issues = "";
		boolean pic = false;

		for (int a = 1; a <= totalBokingDetailsInExcelFile; a++) {
			int TravelMap = (int) Travel_Help_Desk_Add_Records.get_Travel_Booking_SNo_Map(a);

			if (TravelMap == i) {

				Issues = "";
				pic = false;

				String Expected_Mode = Travel_Help_Desk_Add_Records.get_Travel_Booking_Mode(a);
				String Expected_OuterDescription = Travel_Help_Desk_Add_Records.get_Travel_Booking_Outer_Description(a);
				boolean Booking_Details_Availability = Travel_Help_Desk_Add_Records.get_Travel_Booking_Availability(a);
				double Help_Desk_Amount = 0;
				try {
					Help_Desk_Amount = Travel_Help_Desk_Add_Records.get_Travel_Help_desk_Booking_Approval_Amount(a);
				} catch (Exception e) {}

				boolean Self_Book = false;
				try {
					Self_Book = Travel_Help_Desk_Add_Records.get_Travel_Help_desk_Self_Book(a);
				} catch (Exception e) {}

				boolean No_Attachment = false;
				try {
					No_Attachment = Travel_Application_Data.get_Travel_Help_desk_No_Attachment(a);
				} catch (Exception e) {}

				String Vendor_Name = null;
				try {
					Vendor_Name = Travel_Help_Desk_Add_Records.get_Travel_Help_desk_Vendor_Name(a);
				} catch (Exception e) {}



				String Xpath_Of_The_Record = "";
				String Xpath_Of_The_Booking_Details = null;

				String Actual_Mode = "";
				String Actual_OuterDescription = "";
				//boolean Upload_File=false;
				String Booked_Status="";
				String Booked_by="";
				String Booking_Date="";
				String Current_Date= Travel_User_Details.get_Applicant_Today_Date();

				// Booking details Columns
				int ModeColumn =0;
				int DescriptionOuterColumn=0;
				int HelpDesk_Amount_Column=0;
				int Self_Book_Column=0;
				int Upload_File_Column=0;
				int Status_Column=0;
				int Booked_by_Column=0;
				int Booking_Date_Column=0;
				int Vendor_name_Column=0;
				int No_Attachment_Column_No = 0;
				boolean HelpDesk_Amount_Column_Visible=false,No_Attachment_Column_Visible=false;


				for (int header = 1; header <= ds.xTotalRecords(UptoBookingTableXpath+"/tbody//th"); header++) {
					String Header = ds.XpGetText(UptoBookingTableXpath+"/tbody//th["+header+"]");

					if(Header.contains("Mode")) { ModeColumn = header;}
					else if(Header.contains("Description")) { DescriptionOuterColumn = header; }
					else if (Header.contains("HelpDesk Amount")) { HelpDesk_Amount_Column = header; HelpDesk_Amount_Column_Visible =true; }
					else if (Header.contains("Self Book")) { Self_Book_Column = header; }
					else if (Header.contains("Upload File")) { Upload_File_Column = header; }
					else if	(Header.equalsIgnoreCase("No Attachment")) { No_Attachment_Column_No = i; No_Attachment_Column_Visible = true; }					
					else if (Header.contains("Status")) { Status_Column = header; }
					else if (Header.contains("Booked by")) { Booked_by_Column = header; }
					else if (Header.contains("Booking Date")) { Booking_Date_Column = header; }
					else if (Header.contains("Vendor Name")) { Vendor_name_Column = header; }

				}

				String RecordsTableXpath = UptoBookingTableXpath+"/tbody/tr";
				int totalRecordsInTable = ds.xTotalRecords(RecordsTableXpath);
				int TotalRecordsBeforeAddingTheHelpDeskRecords = Travel_Application_Data.get_Total_Travel_Booking_Records()*2;
				

				if(Travel_Record==1) {
					for(int recc =TotalRecordsBeforeAddingTheHelpDeskRecords;recc<=totalRecordsInTable;recc++) {
						TravelHelpDeskRecords.add(recc);
					}
				}

				// list.remove(Integer.valueOf(valueToRemove));

				// Finding the Xpath with matching details
				for (int xfind = TravelHelpDeskRecords.get(0); xfind <= totalRecordsInTable; xfind++) {
					ds.ImpWait(0);
					try {
						Xpath_Of_The_Record = RecordsTableXpath + "[" + (xfind) + "]";
						Xpath_Of_The_Booking_Details = RecordsTableXpath + "[" + (xfind + 1) + "]";
						Actual_Mode = ds.XpGetText(Xpath_Of_The_Record + "/td["+ModeColumn+"]");
						Actual_OuterDescription = ds.XpGetText(Xpath_Of_The_Record + "/td["+DescriptionOuterColumn+"]");
					} catch (Exception e) {
					}

					if (Actual_Mode.equalsIgnoreCase(Expected_Mode)&& Actual_OuterDescription.contains(Expected_OuterDescription)) {
						Booking_Details_Found = true;
						ds.makeGreen("x", Xpath_Of_The_Record + "/td["+ModeColumn+"]");
						ds.makeGreen("x", Xpath_Of_The_Record + "/td["+DescriptionOuterColumn+"]");

						for(int c=0;c<TravelHelpDeskRecords.size();c++) {
							int k= TravelHelpDeskRecords.get(0);
							if(k<=xfind) {
								TravelHelpDeskRecords.remove(0);
							}else {
								break;
							}
						}


						// For Help desk approval
						if(HelpDesk_Amount_Column_Visible ==true) {
							ds.xSendkeys( Xpath_Of_The_Record+"/td["+HelpDesk_Amount_Column+"]//input[1]", String.valueOf(Help_Desk_Amount));

							ds.xSendkeys( Xpath_Of_The_Record+"/td["+Vendor_name_Column+"]//input[1]", String.valueOf(Vendor_Name));


							// Booking attachment adding and validation the details 
							if(Self_Book==true) {
								ds.xClick(Xpath_Of_The_Record+"/td["+Self_Book_Column+"]//input[1]");
							}else {
								if(No_Attachment==true) {
									ds.xClick(Xpath_Of_The_Record+"/td["+No_Attachment_Column_No+"]//input[1]");
								}else {
								ds.xSendFile( Xpath_Of_The_Record+"/td["+Upload_File_Column+"]/label//input[1]", test_File);
								}
//								Thread.sleep(1500);
								Booked_Status = ds.XpGetText( Xpath_Of_The_Record+"/td["+Status_Column+"]//span[1]");
								if(Booked_Status.equalsIgnoreCase("Booked")) {
									ds.makeGreen("x", Xpath_Of_The_Record+"/td["+Status_Column+"]//span[1]");
									//Upload_File = true;
									Booked_by = ds.XpGetText( Xpath_Of_The_Record+"/td["+Booked_by_Column+"]//span[1]");

									// Booking Date Validation after adding the attachment
									Booking_Date = ds.XpGetText( Xpath_Of_The_Record+"/td["+Booking_Date_Column+"]//span[1]");
									if(Booking_Date.equalsIgnoreCase(Current_Date)) {
										ds.makeGreen("x", Xpath_Of_The_Record+"/td["+Booking_Date_Column+"]//span[1]");
									}else{
										ds.makeRed("x", Xpath_Of_The_Record+"/td["+Booking_Date_Column+"]//span[1]");
										Issues =("Expected Booking Deatils: "+Current_Date+ " Actual Date: "+Booking_Date+" In "+i+" booking details  "+Actual_Mode+" Mode ");
										ds.TakeScreenshotOnImage("In Travel Help Desk after adding the booking attachment not showing the Booking date with Present date In "+i+" booking details  "+Actual_Mode+" Mode ",Issues, FolderName);
										Issues="";
										pic=false;
									}

								}else{
									ds.makeRed("x", Xpath_Of_The_Record+"/td["+Status_Column+"]//span[1]");
									Issues =("In Travel Help Desk after adding the booking attachment not showing the status as Booked In "+i+" booking details  "+Actual_Mode+" Mode ");
									ds.TakeScreenshotOnImage(Issues,"",FolderName);
									Issues="";
									pic=false;
								}
							}
						}

						break;
					} else {
						for(int c=0;c<TravelHelpDeskRecords.size();c++) {
							int k= TravelHelpDeskRecords.get(0);
							if(k<=xfind) {
								TravelHelpDeskRecords.remove(0);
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
						boolean bookingDetailsOff = ds.xDisplayed((Xpath_Of_The_Booking_Details + "//tr[1]/td[" + 5 + "]/span[2]"));
						if (bookingDetailsOff == true) {
							ds.makeRed("x", Xpath_Of_The_Booking_Details);
							BookingDetailsValidation = false;
							Issues = Issues + "\n " + ("Not added the booking details in " + i
									+ " travel record for " + Actual_Mode
									+ " Travel Mode Details, but still showing the booking details In the Application ");
							pic =true;
						} 
					}

					if (Booking_Details_Availability == true) {
						boolean bookingDetailsOff = ds
								.xDisplayed((Xpath_Of_The_Booking_Details + "//tr[1]/td[" + 5 + "]/span[2]"));
						if (bookingDetailsOff == true) {
							ds.makeGreen("x", Xpath_Of_The_Booking_Details);
							BookingDetailsValidation = true;

						} else {
							ds.makeRed("x", Xpath_Of_The_Record);
							Issues = Issues + "\n " + ("added the booking details in " + i + " travel record for "
									+ Actual_Mode
									+ " Travel Mode Details, but Not showing the booking details in the Application ");
							pic =true;
						}
					}

					if(pic ==true) {
						ds.TakeScreenshotOnImage("In " + i + " Travel records the booking details Visiblity is Wrong for the "+ Actual_Mode +" ", Issues, FolderName);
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

						String Expected_ToPlace_HotelName = null, Expected_FromPlace_HotelCity = null,Expected_BookingDate_DepartureDate_HotelCheckInDate = null,
								Expected_HotelCheckOutDate = null,Expected_Remarks = null,Expected_HotelEarlyCheckInTime = null,
								Expected_HotelEarlyCheckOutTime = null,
								Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo = null,
								Expected_DropAddress_BusNo_TrainNo_Description = null;
						int Expected_NoOfperson = 0;
						boolean Expected_HotelEarlyCheckIn = false, Expected_HotelEarlyCheckOut = false;

						try {
							Expected_ToPlace_HotelName = Travel_Help_Desk_Add_Records.get_Travel_Booking_To_Place_Hotel_Name(a);
						}catch (Exception e) {}

						try {
							Expected_FromPlace_HotelCity = Travel_Help_Desk_Add_Records.get_Travel_Booking_From_Place_Hotel_City(a);
						}
						catch (Exception e) {}

						try {
							Expected_BookingDate_DepartureDate_HotelCheckInDate = ds.DateToString(Travel_Help_Desk_Add_Records.get_Travel_Booking_BookingDate_DepartureDate_HotelCheckInDate(a));
						}
						catch (Exception e) {}

						try {
							Expected_HotelCheckOutDate = ds.DateToString(Travel_Help_Desk_Add_Records.get_Travel_Booking_Hotel_Checkout_Date(a));
						}
						catch (Exception e) {}

						try {
							Expected_NoOfperson = (int) Travel_Help_Desk_Add_Records.get_Travel_Booking_No_Of_Person(a);
						}
						catch (Exception e) {}

						try {
							Expected_Remarks = Travel_Help_Desk_Add_Records.get_Travel_Booking_Remarks(a);
						}
						catch (Exception e) {}

						try {
							Expected_HotelEarlyCheckIn = Travel_Help_Desk_Add_Records.get_Travel_Booking_HotelEarly_CheckIn(a);
						}
						catch (Exception e) {}

						try {
							Expected_HotelEarlyCheckOut = Travel_Help_Desk_Add_Records.get_Travel_Booking_HotelEarly_CheckOut(a);
						}
						catch (Exception e) {}

						try {
							Expected_HotelEarlyCheckInTime = ds.TimeToString12HrFormat(Travel_Help_Desk_Add_Records.get_Travel_Booking_HotelEarly_CheckIn_Time(a));
						}
						catch (Exception e) {}
						try {
							Expected_HotelEarlyCheckOutTime = ds.TimeToString12HrFormat( Travel_Help_Desk_Add_Records.get_Travel_Booking_HotelEarly_CheckOut_Time(a));
						}
						catch (Exception e) {}

						try {
							Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo = Travel_Help_Desk_Add_Records.get_Travel_Booking_PickUpAddress_BusName_TrainName_AirlineName_BillNo(a);
						}
						catch (Exception e) {}

						try {
							Expected_DropAddress_BusNo_TrainNo_Description = Travel_Help_Desk_Add_Records.get_Travel_Booking_DropAddress_BusNo_TrainNo_Description(a);
						}catch (Exception e) {}


						// All Actual Values
						String Actual_ToPlace_HotelName = "",
								Actual_FromPlace_HotelCity = "",
								Actual_BookingDate_DepartureDate_HotelCheckInDate = "",
								Actual_HotelCheckOutDate = "",
								Actual_Remarks = "",
								Actual_HotelEarlyCheckIn = "",
								Actual_HotelEarlyCheckOut = "",
								Actual_HotelEarlyCheckInTime = "",
								Actual_HotelEarlyCheckOutTime = "",
								Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo = "",
								Actual_DropAddress_BusNo_TrainNo_Description = "";
						int Actual_NoOfperson = 0;

						int FromPlace_HotelCityColumn = 0,
								ToPlace_HotelNameColumn = 0,
								BookingDate_DepartureDate_HotelCheckInDateColumn = 0,
								PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn = 0,
								DropAddress_BusNo_TrainNo_DescriptionColumn = 0,
								NoOfpersonColumn = 0,
								RemarksColumn = 0,
								HotelEarlyCheckInTimeColumn = 0,
								HotelCheckOutDateColumn = 0,
								HotelEarlyCheckOutTimeColumn = 0,
								HotelEarlyCheckInColumn = 0,
								HotelEarlyCheckOutColumn = 0,
								DropAddress_BusNo_TrainNo_AutoNo_DescriptionColumn = 0;

						boolean ToPlace_HotelName_Visible = false,
								FromPlace_HotelCity_Visible = false,
								BookingDate_DepartureDate_HotelCheckInDate_Visible = false,
								NoOfperson_Visible = false,
								Remarks_Visible = false,
								PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible = false,
								DropAddress_BusNo_TrainNo_Description_Visible = false,
								HotelEarlyCheckInTime_Visible = false,
								HotelCheckOutDate_Visible = false,
								HotelEarlyCheckOutTime_Visible = false,
								HotelEarlyCheckIn_Visible = false,
								HotelEarlyCheckOut_Visible = false,
								DropAddress_BusNo_TrainNo_AutoNo_Description_Visible = false;
						
						switch (bookingMode) {
						
						//// TODO Validation Of Cab Details
						case ("Cab"): {

							int total_detailsTabs = ds.xTotalRecords(Xpath_Of_The_Booking_Details+ "//tr[1]/td");
							for(int TabDetail=2;TabDetail<=total_detailsTabs;TabDetail++) {

								String TabName=ds.XpGetText(Xpath_Of_The_Booking_Details+ "//tr[1]/td["+TabDetail+"]//span[1]");

								if(TabName.contains("From") || TabName.contains("From Place")) { FromPlace_HotelCityColumn = TabDetail; FromPlace_HotelCity_Visible = true; }
								if(TabName.contains("To") || TabName.contains("To Place")) { ToPlace_HotelNameColumn = TabDetail; ToPlace_HotelName_Visible = true; }
								if(TabName.contains("Booking Date")) { BookingDate_DepartureDate_HotelCheckInDateColumn = TabDetail; BookingDate_DepartureDate_HotelCheckInDate_Visible = true; }
								if(TabName.contains("Pick Up Address")) { PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn = TabDetail; PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible = true; }
								if(TabName.contains("Drop Address")) { DropAddress_BusNo_TrainNo_DescriptionColumn = TabDetail; DropAddress_BusNo_TrainNo_Description_Visible = true; }
								if(TabName.contains("Adult") || TabName.contains("No of person")) { NoOfpersonColumn = TabDetail; NoOfperson_Visible = true; }
								if(TabName.contains("Remarks")) { RemarksColumn = TabDetail; Remarks_Visible = true; }

							}

							if( ToPlace_HotelName_Visible == false||  FromPlace_HotelCity_Visible == false||  BookingDate_DepartureDate_HotelCheckInDate_Visible == false||  NoOfperson_Visible == false|| Remarks_Visible == false||  PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible == false||DropAddress_BusNo_TrainNo_Description_Visible == false) {
								ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[1]");ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td//span[1]");
								Issues = Issues+"\n "+"Not showing Related tab details for "+bookingMode+" Travel MOde in "+i+" Travel Record"; 
								pic =true;
							}


							if(FromPlace_HotelCity_Visible ==true ){
								Actual_FromPlace_HotelCity = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + FromPlace_HotelCityColumn + "]/span[2]");

								if (Actual_FromPlace_HotelCity.contains(Expected_FromPlace_HotelCity)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ FromPlace_HotelCityColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ FromPlace_HotelCityColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_FromPlace_HotelCity + ", Actual " + Actual_FromPlace_HotelCity);
									pic = true;
								}
							}

							if(ToPlace_HotelName_Visible ==true ){
								Actual_ToPlace_HotelName = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + ToPlace_HotelNameColumn + "]/span[2]");

								if (Actual_ToPlace_HotelName.contains(Expected_ToPlace_HotelName)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ ToPlace_HotelNameColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ ToPlace_HotelNameColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_ToPlace_HotelName + ", Actual "
											+ Actual_ToPlace_HotelName);
									pic = true;
								}
							}

							if(BookingDate_DepartureDate_HotelCheckInDate_Visible ==true ){

								Actual_BookingDate_DepartureDate_HotelCheckInDate = ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
								if (Actual_BookingDate_DepartureDate_HotelCheckInDate
										.contains(Expected_BookingDate_DepartureDate_HotelCheckInDate)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_BookingDate_DepartureDate_HotelCheckInDate
											+ ", Actual " + Actual_BookingDate_DepartureDate_HotelCheckInDate);
									pic = true;
								}
							}

							if(PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible ==true ){

								Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo = ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");

								if (Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo
										.contains(Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected "
											+ Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo + ", Actual "
											+ Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo);
									pic = true;
								}
							}

							if(DropAddress_BusNo_TrainNo_Description_Visible ==true ){
								Actual_DropAddress_BusNo_TrainNo_Description = ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");

								if (Actual_DropAddress_BusNo_TrainNo_Description
										.contains(Expected_DropAddress_BusNo_TrainNo_Description)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_DropAddress_BusNo_TrainNo_Description
											+ ", Actual " + Actual_DropAddress_BusNo_TrainNo_Description);
									pic = true;
								}
							}


							if(NoOfperson_Visible ==true ){
								Actual_NoOfperson = Integer.valueOf(ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn + "]/span[2]"));

								if (Actual_NoOfperson == (Expected_NoOfperson)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
											+ "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
											+ "]/span[2]");
									Issues = Issues+"\n "+(
											"Expected " + Expected_NoOfperson + ", Actual " + Actual_NoOfperson);
									pic = true;
								}
							}

							if(Remarks_Visible ==true ){
								Actual_Remarks = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");

								if (Actual_Remarks.contains(Expected_Remarks)) {
									ds.makeGreen("x",
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
								} else {
									ds.makeRed("x",
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_Remarks + ", Actual " + Actual_Remarks);
									pic = true;
								}
							}


							if (pic == true) {
								Issues = Issues + "\n " + ("In " + i + " Travel records the booking details for "+ bookingMode + " was not showing Properly");
							}

							break;
						}

						//// TODO Validation Of Bus Details
						case ("Bus"): {


							int total_detailsTabs = ds.xTotalRecords(Xpath_Of_The_Booking_Details+ "//tr[1]/td");
							for(int TabDetail=2;TabDetail<=total_detailsTabs;TabDetail++) {

								String TabName=ds.XpGetText(Xpath_Of_The_Booking_Details+ "//tr[1]/td["+TabDetail+"]//span[1]");

								if(TabName.contains("From") || TabName.contains("From Place")) { FromPlace_HotelCityColumn = TabDetail; FromPlace_HotelCity_Visible = true; }
								if(TabName.contains("To") || TabName.contains("To Place")) { ToPlace_HotelNameColumn = TabDetail; ToPlace_HotelName_Visible = true; }
								if(TabName.contains("Booking") || TabName.contains("Departure")) { BookingDate_DepartureDate_HotelCheckInDateColumn = TabDetail; BookingDate_DepartureDate_HotelCheckInDate_Visible = true; }
								if(TabName.contains("Name")) { PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn = TabDetail; PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible = true; }
								if(TabName.contains("No")) { DropAddress_BusNo_TrainNo_DescriptionColumn = TabDetail; DropAddress_BusNo_TrainNo_Description_Visible = true; }
								if(TabName.contains("Adult") || TabName.contains("No of person")) { NoOfpersonColumn = TabDetail; NoOfperson_Visible = true; }
								if(TabName.contains("Remarks")) { RemarksColumn = TabDetail; Remarks_Visible = true; }

							}

							if( ToPlace_HotelName_Visible == false||  FromPlace_HotelCity_Visible == false||  BookingDate_DepartureDate_HotelCheckInDate_Visible == false||  NoOfperson_Visible == false|| Remarks_Visible == false||  PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible == false||DropAddress_BusNo_TrainNo_Description_Visible == false) {
								ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[1]");ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td//span[1]");
								Issues = Issues+"\n "+"Not showing Related tab details for "+bookingMode+" Travel MOde in "+i+" Travel Record"; 
								pic =true;
							}



							if(FromPlace_HotelCity_Visible == true){
								Actual_FromPlace_HotelCity = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + FromPlace_HotelCityColumn + "]/span[2]");

								if (Actual_FromPlace_HotelCity.contains(Expected_FromPlace_HotelCity)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ FromPlace_HotelCityColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ FromPlace_HotelCityColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_FromPlace_HotelCity + ", Actual "
											+ Actual_FromPlace_HotelCity);
									pic = true;
								}
							}


							if(ToPlace_HotelName_Visible == true){
								Actual_ToPlace_HotelName = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + ToPlace_HotelNameColumn + "]/span[2]");

								if (Actual_ToPlace_HotelName.contains(Expected_ToPlace_HotelName)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ ToPlace_HotelNameColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ ToPlace_HotelNameColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_ToPlace_HotelName + ", Actual "
											+ Actual_ToPlace_HotelName);
									pic = true;
								}
							}


							if(PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible == true){
								Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo = ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");

								if (Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo
										.contains(Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected "
											+ Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo + ", Actual "
											+ Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo);
									pic = true;
								}
							}


							if(DropAddress_BusNo_TrainNo_Description_Visible == true){
								Actual_DropAddress_BusNo_TrainNo_Description = ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");


								if (Actual_DropAddress_BusNo_TrainNo_Description
										.contains(Expected_DropAddress_BusNo_TrainNo_Description)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_DropAddress_BusNo_TrainNo_Description
											+ ", Actual " + Actual_DropAddress_BusNo_TrainNo_Description);
									pic = true;
								}
							}


							if(BookingDate_DepartureDate_HotelCheckInDate_Visible == true){
								Actual_BookingDate_DepartureDate_HotelCheckInDate = ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");


								if (Actual_BookingDate_DepartureDate_HotelCheckInDate
										.contains(Expected_BookingDate_DepartureDate_HotelCheckInDate)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_BookingDate_DepartureDate_HotelCheckInDate
											+ ", Actual " + Actual_BookingDate_DepartureDate_HotelCheckInDate);
									pic = true;
								}
							}


							if(NoOfperson_Visible == true){
								Actual_NoOfperson = Integer.valueOf(ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn + "]/span[2]"));

								if (Actual_NoOfperson == (Expected_NoOfperson)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
											+ "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
											+ "]/span[2]");
									Issues = Issues+"\n "+(
											"Expected " + Expected_NoOfperson + ", Actual " + Actual_NoOfperson);
									pic = true;
								}
							}

							if(Remarks_Visible == true){
								Actual_Remarks = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");

								if (Actual_Remarks.contains(Expected_Remarks)) {
									ds.makeGreen("x",
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
								} else {
									ds.makeRed("x",
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_Remarks + ", Actual " + Actual_Remarks);
									pic = true;
								}
							}


							// Booking details validations


							if (pic == true) {
								Issues = Issues + "\n " + ("In " + i + " Travel records the booking details for "+ bookingMode + " was showing Wrong in Settlement Application Approval ");
							}

							break;
						}

						//// TODO Validation Of Train Details
						case ("Train"): {


							int total_detailsTabs = ds.xTotalRecords(Xpath_Of_The_Booking_Details+ "//tr[1]/td");
							for(int TabDetail=2;TabDetail<=total_detailsTabs;TabDetail++) {

								String TabName=ds.XpGetText(Xpath_Of_The_Booking_Details+ "//tr[1]/td["+TabDetail+"]//span[1]");

								if(TabName.contains("From") || TabName.contains("From Place")) { FromPlace_HotelCityColumn = TabDetail; FromPlace_HotelCity_Visible = true; }
								if(TabName.contains("To") || TabName.contains("To Place")) { ToPlace_HotelNameColumn = TabDetail; ToPlace_HotelName_Visible = true; }
								if(TabName.contains("Booking") || TabName.contains("Departure")) { BookingDate_DepartureDate_HotelCheckInDateColumn = TabDetail; BookingDate_DepartureDate_HotelCheckInDate_Visible = true; }
								if(TabName.contains("Name")) { PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn = TabDetail; PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible = true; }
								if(TabName.contains("No")) { DropAddress_BusNo_TrainNo_DescriptionColumn = TabDetail; DropAddress_BusNo_TrainNo_Description_Visible = true; }
								if(TabName.contains("Adult") || TabName.contains("No of person")) { NoOfpersonColumn = TabDetail; NoOfperson_Visible = true; }
								if(TabName.contains("Remarks")) { RemarksColumn = TabDetail; Remarks_Visible = true; }

							}

							if( ToPlace_HotelName_Visible == false||  FromPlace_HotelCity_Visible == false||  BookingDate_DepartureDate_HotelCheckInDate_Visible == false||  NoOfperson_Visible == false|| Remarks_Visible == false||  PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible == false||DropAddress_BusNo_TrainNo_Description_Visible == false) {
								ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[1]");ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td//span[1]");
								Issues = Issues+"\n "+"Not showing Related tab details for "+bookingMode+" Travel MOde in "+i+" Travel Record"; 
								pic =true;
							}


							if(FromPlace_HotelCity_Visible == true){
								Actual_FromPlace_HotelCity = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + FromPlace_HotelCityColumn + "]/span[2]");

								if (Actual_FromPlace_HotelCity.contains(Expected_FromPlace_HotelCity)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ FromPlace_HotelCityColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ FromPlace_HotelCityColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_FromPlace_HotelCity + ", Actual "
											+ Actual_FromPlace_HotelCity);
									pic = true;
								}
							}

							if(ToPlace_HotelName_Visible == true){
								Actual_ToPlace_HotelName = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + ToPlace_HotelNameColumn + "]/span[2]");

								if (Actual_ToPlace_HotelName.contains(Expected_ToPlace_HotelName)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ ToPlace_HotelNameColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ ToPlace_HotelNameColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_ToPlace_HotelName + ", Actual "
											+ Actual_ToPlace_HotelName);
									pic = true;
								}
							}

							if(PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible == true){

								Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo = ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");

								if (Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo
										.contains(Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected "
											+ Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo + ", Actual "
											+ Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo);
									pic = true;
								}
							}

							if(DropAddress_BusNo_TrainNo_Description_Visible == true){
								Actual_DropAddress_BusNo_TrainNo_Description = ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");


								if (Actual_DropAddress_BusNo_TrainNo_Description
										.contains(Expected_DropAddress_BusNo_TrainNo_Description)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_DropAddress_BusNo_TrainNo_Description
											+ ", Actual " + Actual_DropAddress_BusNo_TrainNo_Description);
									pic = true;
								}
							}

							if(BookingDate_DepartureDate_HotelCheckInDate_Visible == true){
								Actual_BookingDate_DepartureDate_HotelCheckInDate = ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");


								if (Actual_BookingDate_DepartureDate_HotelCheckInDate
										.contains(Expected_BookingDate_DepartureDate_HotelCheckInDate)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_BookingDate_DepartureDate_HotelCheckInDate
											+ ", Actual " + Actual_BookingDate_DepartureDate_HotelCheckInDate);
									pic = true;
								}
							}

							if(NoOfperson_Visible == true){

								Actual_NoOfperson = Integer.valueOf(ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn + "]/span[2]"));

								if (Actual_NoOfperson == (Expected_NoOfperson)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
											+ "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
											+ "]/span[2]");
									Issues = Issues+"\n "+(
											"Expected " + Expected_NoOfperson + ", Actual " + Actual_NoOfperson);
									pic = true;
								}
							}

							if(Remarks_Visible == true){
								Actual_Remarks = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");

								if (Actual_Remarks.contains(Expected_Remarks)) {
									ds.makeGreen("x",
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
								} else {
									ds.makeRed("x",
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_Remarks + ", Actual " + Actual_Remarks);
									pic = true;
								}
							}




							if (pic == true) {
								Issues = Issues + "\n " + ("In " + i + " Travel records the booking details for "
										+ bookingMode + " was showing Wrong in Settlement Application Approval ");
							}

							break;
						}

						//// TODO Validation Of Flight Details
						case ("Flight"): {


							int total_detailsTabs = ds.xTotalRecords(Xpath_Of_The_Booking_Details+ "//tr[1]/td");
							for(int TabDetail=2;TabDetail<=total_detailsTabs;TabDetail++) {

								String TabName=ds.XpGetText(Xpath_Of_The_Booking_Details+ "//tr[1]/td["+TabDetail+"]//span[1]");
								if(TabName.contains("From") || TabName.contains("From Place")) { FromPlace_HotelCityColumn = TabDetail; FromPlace_HotelCity_Visible = true; }
								if(TabName.contains("To") || TabName.contains("To Place")) { ToPlace_HotelNameColumn = TabDetail; ToPlace_HotelName_Visible = true; }
								if(TabName.contains("Booking") || TabName.contains("Departure")) { BookingDate_DepartureDate_HotelCheckInDateColumn = TabDetail; BookingDate_DepartureDate_HotelCheckInDate_Visible = true; }
								if(TabName.contains("Name")) { PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn = TabDetail; PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible = true; }
								if(TabName.contains("Adult") || TabName.contains("No of person")) { NoOfpersonColumn = TabDetail; NoOfperson_Visible = true; }
								if(TabName.contains("Remarks")) { RemarksColumn = TabDetail; Remarks_Visible = true; }

							}

							if( ToPlace_HotelName_Visible == false||  FromPlace_HotelCity_Visible == false||  BookingDate_DepartureDate_HotelCheckInDate_Visible == false||  NoOfperson_Visible == false|| Remarks_Visible == false||  PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible == false) {
								ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[1]");ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td//span[1]");
								Issues = Issues+"\n "+"Not showing Related tab details for "+bookingMode+" Travel MOde in "+i+" Travel Record"; pic =true;
							}

							if(FromPlace_HotelCity_Visible == true){
								Actual_FromPlace_HotelCity = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + FromPlace_HotelCityColumn + "]/span[2]");

								if (Actual_FromPlace_HotelCity.contains(Expected_FromPlace_HotelCity)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ FromPlace_HotelCityColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ FromPlace_HotelCityColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_FromPlace_HotelCity + ", Actual "+ Actual_FromPlace_HotelCity);
									pic = true;
								}
							}

							if(ToPlace_HotelName_Visible == true){
								Actual_ToPlace_HotelName = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + ToPlace_HotelNameColumn + "]/span[2]");

								if (Actual_ToPlace_HotelName.contains(Expected_ToPlace_HotelName)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ ToPlace_HotelNameColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ ToPlace_HotelNameColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_ToPlace_HotelName + ", Actual "+ Actual_ToPlace_HotelName);
									pic = true;
								}
							}

							if(PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible == true){
								Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo = ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");

								if (Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo
										.contains(Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected "
											+ Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo + ", Actual "+ Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo);
									pic = true;
								}
							}


							if(BookingDate_DepartureDate_HotelCheckInDate_Visible == true){
								Actual_BookingDate_DepartureDate_HotelCheckInDate = ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");


								if (Actual_BookingDate_DepartureDate_HotelCheckInDate
										.contains(Expected_BookingDate_DepartureDate_HotelCheckInDate)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_BookingDate_DepartureDate_HotelCheckInDate+ ", Actual " + Actual_BookingDate_DepartureDate_HotelCheckInDate);
									pic = true;
								}
							}


							if(NoOfperson_Visible == true){
								Actual_NoOfperson = Integer.valueOf(ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn + "]/span[2]"));

								if (Actual_NoOfperson == (Expected_NoOfperson)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn+ "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn+ "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_NoOfperson + ", Actual " + Actual_NoOfperson);
									pic = true;
								}
							}


							if(Remarks_Visible == true){
								Actual_Remarks = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");

								if (Actual_Remarks.contains(Expected_Remarks)) {
									ds.makeGreen("x",
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
								} else {
									ds.makeRed("x",Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_Remarks + ", Actual " + Actual_Remarks);
									pic = true;
								}
							}


							if (pic == true) {
								Issues = Issues + "\n " + ("In " + i + " Travel records the booking details for "+ bookingMode + " was showing Wrong in Settlement Application Approval ");
							}

							break;
						}

						//// TODO Validation Of Other Details
						case ("Other"): {


							int total_detailsTabs = ds.xTotalRecords(Xpath_Of_The_Booking_Details+ "//tr[1]/td");
							for(int TabDetail=2;TabDetail<=total_detailsTabs;TabDetail++) {

								String TabName=ds.XpGetText(Xpath_Of_The_Booking_Details+ "//tr[1]/td["+TabDetail+"]//span[1]");

								if(TabName.contains("Bill No")) { PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn = TabDetail; PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible = true; }
								if(TabName.contains("Description")) { DropAddress_BusNo_TrainNo_DescriptionColumn = TabDetail; DropAddress_BusNo_TrainNo_Description_Visible = true; }
								if(TabName.contains("Adult") || TabName.contains("No of person")) { NoOfpersonColumn = TabDetail; NoOfperson_Visible = true; }
								if(TabName.contains("Remarks")) { RemarksColumn = TabDetail; Remarks_Visible = true; }

							}

							if(PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible == false||  DropAddress_BusNo_TrainNo_Description_Visible == false||  NoOfperson_Visible == false|| Remarks_Visible == false) {
								ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[1]");ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td//span[1]");
								Issues = Issues+"\n "+"Not showing Related tab details for "+bookingMode+" Travel MOde in "+i+" Travel Record"; 
								pic =true;
							}


							if( PickUpAddress_BusName_TrainName_AirlineName_BillNo_Visible == true) {
								// PickUp Address / Bus Name / Train Name / Airline Name / Bill No
								Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
										+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");

								if (Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo
										.contains(Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ PickUpAddress_BusName_TrainName_AirlineName_BillNoColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected "
											+ Expected_PickUpAddress_BusName_TrainName_AirlineName_BillNo + ", Actual "+ Actual_PickUpAddress_BusName_TrainName_AirlineName_BillNo);
									pic = true;
								}
							}

							if( DropAddress_BusNo_TrainNo_Description_Visible == true) {
								// Drop Address / Bus No / Train No / Description
								Actual_DropAddress_BusNo_TrainNo_Description = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");

								if (Actual_DropAddress_BusNo_TrainNo_Description
										.contains(Expected_DropAddress_BusNo_TrainNo_Description)) {ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_DropAddress_BusNo_TrainNo_Description	+ ", Actual " + Actual_DropAddress_BusNo_TrainNo_Description);
									pic = true;
								}
							}

							if( NoOfperson_Visible== true) {
								// Number of Persons
								Actual_NoOfperson = Integer.valueOf(ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn + "]/span[2]"));

								if (Actual_NoOfperson == (Expected_NoOfperson)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn+ "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn+ "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_NoOfperson + ", Actual " + Actual_NoOfperson);
									pic = true;
								}

							}


							if( Remarks_Visible == true) {
								// Remarks
								Actual_Remarks = ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");

								if (Actual_Remarks.contains(Expected_Remarks)) {
									ds.makeGreen("x",
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
								} else {
									ds.makeRed("x",
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_Remarks + ", Actual " + Actual_Remarks);
									pic = true;
								}
							}


							if (pic == true) {
								Issues = Issues + "\n " + ("In " + i + " Travel records the booking details for "
										+ bookingMode + " was showing Wrong in Settlement Application Approval ");
							}

							break;
						}

						//// TODO Validation Of Hotel Details
						case ("Hotel"): {


							int total_detailsTabs = ds.xTotalRecords(Xpath_Of_The_Booking_Details+ "//tr[1]/td");
							for(int TabDetail=2;TabDetail<=total_detailsTabs;TabDetail++) {

								String TabName=ds.XpGetText(Xpath_Of_The_Booking_Details+ "//tr[1]/td["+TabDetail+"]//span[1]");
								if(TabName.contains("City")) { FromPlace_HotelCityColumn = TabDetail; FromPlace_HotelCity_Visible = true; }
								if(TabName.contains("Hotel Name")) { ToPlace_HotelNameColumn = TabDetail; ToPlace_HotelName_Visible = true; }
								if(TabName.contains("Check In Date")) { BookingDate_DepartureDate_HotelCheckInDateColumn = TabDetail; BookingDate_DepartureDate_HotelCheckInDate_Visible = true; }
								if(TabName.contains("Check In Time")) { HotelEarlyCheckInTimeColumn = TabDetail; HotelEarlyCheckInTime_Visible = true; }
								if(TabName.contains("Check Out Date")) { HotelCheckOutDateColumn = TabDetail; HotelCheckOutDate_Visible = true; }
								if(TabName.contains("Check Out Time")) { HotelEarlyCheckOutTimeColumn = TabDetail; HotelEarlyCheckOutTime_Visible = true; }
								if(TabName.contains("EarlyIn")) { HotelEarlyCheckInColumn = TabDetail; HotelEarlyCheckIn_Visible = true; }
								if(TabName.contains("LateOut")) { HotelEarlyCheckOutColumn = TabDetail; HotelEarlyCheckOut_Visible = true; }
								if(TabName.contains("Adult") || TabName.contains("No of person")) { NoOfpersonColumn = TabDetail; NoOfperson_Visible = true; }
								if(TabName.contains("Remarks")) { RemarksColumn = TabDetail; Remarks_Visible = true; }

							}

							if(FromPlace_HotelCity_Visible  == false||ToPlace_HotelName_Visible  == false|| BookingDate_DepartureDate_HotelCheckInDate_Visible  == false||HotelEarlyCheckInTime_Visible == false|| HotelCheckOutDate_Visible == false||  HotelEarlyCheckOutTime_Visible == false||  HotelEarlyCheckIn_Visible == false|| HotelEarlyCheckOut_Visible  == false|| NoOfperson_Visible == false|| Remarks_Visible  == false) {
								ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[1]");ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td//span[1]");
								Issues = Issues+"\n "+"Not showing Related tab details for "+bookingMode+" Travel MOde in "+i+" Travel Record"; 
								pic =true;
							}


							if( ToPlace_HotelName_Visible == true){
								// To Place / Hotel Name
								Actual_ToPlace_HotelName = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
										+ ToPlace_HotelNameColumn + "]/span[2]");

								if ((Actual_ToPlace_HotelName.replace(" ", ""))
										.contains(Expected_ToPlace_HotelName.replace(" ", ""))) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ ToPlace_HotelNameColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ ToPlace_HotelNameColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_ToPlace_HotelName + ", Actual "
											+ Actual_ToPlace_HotelName);
									pic = true;
								}
							}

							if( FromPlace_HotelCity_Visible == true){

								// From Place / Hotel City
								Actual_FromPlace_HotelCity = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
										+ FromPlace_HotelCityColumn + "]/span[2]");

								if (Actual_FromPlace_HotelCity.replace(" ", "")
										.contains(Expected_FromPlace_HotelCity.replace(" ", ""))) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ FromPlace_HotelCityColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ FromPlace_HotelCityColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_FromPlace_HotelCity + ", Actual "
											+ Actual_FromPlace_HotelCity);
									pic = true;
								}
							}


							if( BookingDate_DepartureDate_HotelCheckInDate_Visible == true){
								// Booking Date / Departure Date / Hotel Check-in Date
								Actual_BookingDate_DepartureDate_HotelCheckInDate = ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");


								if (Actual_BookingDate_DepartureDate_HotelCheckInDate
										.contains(Expected_BookingDate_DepartureDate_HotelCheckInDate)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_BookingDate_DepartureDate_HotelCheckInDate
											+ ", Actual " + Actual_BookingDate_DepartureDate_HotelCheckInDate);
									pic = true;
								}
							}


							if( NoOfperson_Visible == true){
								// Number of Persons
								Actual_NoOfperson = Integer.valueOf(ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn + "]/span[2]"));

								if (Actual_NoOfperson == (Expected_NoOfperson)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
											+ "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
											+ "]/span[2]");
									Issues = Issues+"\n "+(
											"Expected " + Expected_NoOfperson + ", Actual " + Actual_NoOfperson);
									pic = true;
								}

							}


							if( Remarks_Visible == true){
								// Remarks
								Actual_Remarks = ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");

								if (Actual_Remarks.contains(Expected_Remarks)) {
									ds.makeGreen("x",
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
								} else {
									ds.makeRed("x",
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_Remarks + ", Actual " + Actual_Remarks);
									pic = true;
								}

							}


							if( HotelCheckOutDate_Visible == true){
								// Hotel Check-out Date
								Actual_HotelCheckOutDate = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
										+ HotelCheckOutDateColumn + "]/span[2]");

								if (Actual_HotelCheckOutDate.contains(Expected_HotelCheckOutDate)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ HotelCheckOutDateColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ HotelCheckOutDateColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_HotelCheckOutDate + ", Actual "
											+ Actual_HotelCheckOutDate);
									pic = true;
								}
							}


							if( HotelEarlyCheckInTime_Visible == true && HotelEarlyCheckIn_Visible == true){
								// Hotel Early Check-in
								Actual_HotelEarlyCheckIn = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
										+ HotelEarlyCheckInColumn + "]/span[2]");

								// Hotel Early Check-in Time
								if (Expected_HotelEarlyCheckIn) {

								}
								Actual_HotelEarlyCheckInTime = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
										+ HotelEarlyCheckInTimeColumn + "]/span[2]");

								if (Actual_HotelEarlyCheckIn.equalsIgnoreCase("no")
										&& Expected_HotelEarlyCheckIn == false) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ HotelEarlyCheckInColumn + "]/span[2]");
									if (Actual_HotelEarlyCheckInTime.isEmpty()) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ HotelEarlyCheckInTimeColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ HotelEarlyCheckInTimeColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_HotelEarlyCheckInTime + ", Actual "
												+ Actual_HotelEarlyCheckInTime);
										pic = true;
									}
								}
							}


							if( HotelEarlyCheckOutTime_Visible == true && HotelEarlyCheckOut_Visible == true){
								// Hotel Early Check-out
								Actual_HotelEarlyCheckOut = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
										+ HotelEarlyCheckOutColumn + "]/span[2]");


								// Hotel Early Check-out Time

								if (Expected_HotelEarlyCheckOut) {

								}
								Actual_HotelEarlyCheckOutTime = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
										+ HotelEarlyCheckOutTimeColumn + "]/span[2]");

								// Check Out Date and Time Validation
								if (Actual_HotelEarlyCheckOut.equalsIgnoreCase("yes")
										&& Expected_HotelEarlyCheckOut == true) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ HotelEarlyCheckOutColumn + "]/span[2]");
									if (Expected_HotelEarlyCheckOutTime.contains(Actual_HotelEarlyCheckOutTime)) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ HotelEarlyCheckOutTimeColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ HotelEarlyCheckOutTimeColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_HotelEarlyCheckOutTime + ", Actual "
												+ Actual_HotelEarlyCheckOutTime);
										pic = true;
									}
								} else if ((Actual_HotelEarlyCheckOut.equalsIgnoreCase("no")
										&& Expected_HotelEarlyCheckOut == true)
										|| (Actual_HotelEarlyCheckOut.equalsIgnoreCase("yes")
												&& Expected_HotelEarlyCheckOut == false)) {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ HotelEarlyCheckOutColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_HotelEarlyCheckOut + ", Actual "
											+ Actual_HotelEarlyCheckOut);
									pic = true;
								}

								if (Actual_HotelEarlyCheckOut.equalsIgnoreCase("no")
										&& Expected_HotelEarlyCheckOut == false) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ HotelEarlyCheckOutColumn + "]/span[2]");
									if (Actual_HotelEarlyCheckOutTime.isEmpty()) {
										ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ HotelEarlyCheckOutTimeColumn + "]/span[2]");
									} else {
										ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
												+ HotelEarlyCheckOutTimeColumn + "]/span[2]");
										Issues = Issues+"\n "+("Expected " + Expected_HotelEarlyCheckOutTime + ", Actual "
												+ Actual_HotelEarlyCheckOutTime);
										pic = true;
									}
								}
							}


							// Booking details validations



							if (pic == true) {
								Issues = Issues + "\n " + ("In " + i + " Travel records the booking details for "+ bookingMode + " was showing Wrong in Settlement Application Approval ");
							}

							break;
						}

						//// TODO Validation Of Auto Details
						case ("Auto"): {

							int total_detailsTabs = ds.xTotalRecords(Xpath_Of_The_Booking_Details+ "//tr[1]/td");
							for(int TabDetail=2;TabDetail<=total_detailsTabs;TabDetail++) {

								String TabName=ds.XpGetText(Xpath_Of_The_Booking_Details+ "//tr[1]/td["+TabDetail+"]//span[1]");
								if(TabName.contains("From") || TabName.contains("From Place")) { FromPlace_HotelCityColumn = TabDetail; FromPlace_HotelCity_Visible = true; }
								if(TabName.contains("To") || TabName.contains("To Place")) { ToPlace_HotelNameColumn = TabDetail; ToPlace_HotelName_Visible = true; }
								if(TabName.contains("Booking Date") || TabName.contains("Departure")) { BookingDate_DepartureDate_HotelCheckInDateColumn = TabDetail; BookingDate_DepartureDate_HotelCheckInDate_Visible = true; }
								if(TabName.contains("Auto No")) { DropAddress_BusNo_TrainNo_AutoNo_DescriptionColumn = TabDetail; DropAddress_BusNo_TrainNo_AutoNo_Description_Visible = true; }
								if(TabName.contains("Description")) { DropAddress_BusNo_TrainNo_DescriptionColumn = TabDetail; DropAddress_BusNo_TrainNo_Description_Visible = true; }
								if(TabName.contains("Adult") || TabName.contains("No of person")) { NoOfpersonColumn = TabDetail; NoOfperson_Visible = true; }
								if(TabName.contains("Remarks")) { RemarksColumn = TabDetail; Remarks_Visible = true; }

							}

							if(FromPlace_HotelCity_Visible  == false||ToPlace_HotelName_Visible  == false|| BookingDate_DepartureDate_HotelCheckInDate_Visible  == false|| NoOfperson_Visible == false|| Remarks_Visible  == false || DropAddress_BusNo_TrainNo_Description_Visible==false) {
								ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[1]");ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td//span[1]");
								Issues = Issues+"\n "+"Not showing Related tab details for "+bookingMode+" Travel MOde in "+i+" Travel Record"; 
								pic =true;
							}

							if( FromPlace_HotelCity_Visible== true) {
								// From Place / Hotel City
								Actual_FromPlace_HotelCity = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
										+ FromPlace_HotelCityColumn + "]/span[2]");

								if (Actual_FromPlace_HotelCity.contains(Expected_FromPlace_HotelCity)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ FromPlace_HotelCityColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ FromPlace_HotelCityColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_FromPlace_HotelCity + ", Actual "
											+ Actual_FromPlace_HotelCity);
									pic = true;
								}

							}


							if( ToPlace_HotelName_Visible== true) {
								// To Place / Hotel Name
								Actual_ToPlace_HotelName = ds.XpGetText(Xpath_Of_The_Booking_Details + "//tr[1]/td["
										+ ToPlace_HotelNameColumn + "]/span[2]");

								if (Actual_ToPlace_HotelName.contains(Expected_ToPlace_HotelName)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ ToPlace_HotelNameColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ ToPlace_HotelNameColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_ToPlace_HotelName + ", Actual "
											+ Actual_ToPlace_HotelName);
									pic = true;
								}
							}

							if( DropAddress_BusNo_TrainNo_AutoNo_Description_Visible== true) {
								// Drop Address / Bus No / Train No / Description
								Actual_DropAddress_BusNo_TrainNo_Description = ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + DropAddress_BusNo_TrainNo_AutoNo_DescriptionColumn + "]/span[2]");


								if (Actual_DropAddress_BusNo_TrainNo_Description
										.contains(Expected_DropAddress_BusNo_TrainNo_Description)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ DropAddress_BusNo_TrainNo_AutoNo_DescriptionColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ DropAddress_BusNo_TrainNo_AutoNo_DescriptionColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_DropAddress_BusNo_TrainNo_Description
											+ ", Actual " + Actual_DropAddress_BusNo_TrainNo_Description);
									pic = true;
								}
							}



							if( DropAddress_BusNo_TrainNo_Description_Visible== true) {
								// Drop Address / Bus No / Train No / Description
								Actual_DropAddress_BusNo_TrainNo_Description = ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");


								if (Actual_DropAddress_BusNo_TrainNo_Description
										.contains(Expected_DropAddress_BusNo_TrainNo_Description)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ DropAddress_BusNo_TrainNo_DescriptionColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_DropAddress_BusNo_TrainNo_Description
											+ ", Actual " + Actual_DropAddress_BusNo_TrainNo_Description);
									pic = true;
								}
							}


							if( BookingDate_DepartureDate_HotelCheckInDate_Visible== true) {
								// Booking Date / Departure Date / Hotel Check-in Date
								Actual_BookingDate_DepartureDate_HotelCheckInDate = ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");


								if (Actual_BookingDate_DepartureDate_HotelCheckInDate
										.contains(Expected_BookingDate_DepartureDate_HotelCheckInDate)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td["
											+ BookingDate_DepartureDate_HotelCheckInDateColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_BookingDate_DepartureDate_HotelCheckInDate
											+ ", Actual " + Actual_BookingDate_DepartureDate_HotelCheckInDate);
									pic = true;
								}
							}


							if( NoOfperson_Visible== true) {
								// Number of Persons
								Actual_NoOfperson = Integer.valueOf(ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn + "]/span[2]"));

								if (Actual_NoOfperson == (Expected_NoOfperson)) {
									ds.makeGreen("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
											+ "]/span[2]");
								} else {
									ds.makeRed("x", Xpath_Of_The_Booking_Details + "//tr[1]/td[" + NoOfpersonColumn
											+ "]/span[2]");
									Issues = Issues+"\n "+(
											"Expected " + Expected_NoOfperson + ", Actual " + Actual_NoOfperson);
									pic = true;
								}
							}


							if( Remarks_Visible== true) {
								// Remarks
								Actual_Remarks = ds.XpGetText(
										Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");

								if (Actual_Remarks.contains(Expected_Remarks)) {
									ds.makeGreen("x",
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
								} else {
									ds.makeRed("x",
											Xpath_Of_The_Booking_Details + "//tr[1]/td[" + RemarksColumn + "]/span[2]");
									Issues = Issues+"\n "+("Expected " + Expected_Remarks + ", Actual " + Actual_Remarks);
									pic = true;
								}

							}


							if(pic==true) {
								Issues =("In "+i+" Travel records the booking details for "+bookingMode+" was not showing Properly")+"\n "+Issues;
							}

							break;
						}

						}
						if (pic == true) {
							ds.TakeScreenshotOnImage("In " + i + " Travel records the booking details was showing Wrong for the "+ BookingMode +" ",Issues, FolderName);
							pic = false;
						}
					}
				}

			}

		}



	}



}

