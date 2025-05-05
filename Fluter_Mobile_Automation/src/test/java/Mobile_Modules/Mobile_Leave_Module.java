package Mobile_Modules;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.poi.ss.usermodel.Sheet;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Base_Configuration_Mobile.Android_Driver;
import Base_Configuration_Mobile.MobileExcelFIleHandler;

public class Mobile_Leave_Module {


	@Test(priority = 1)
	public void Mobile_User_Login() throws Exception {
		Android_Driver ad= new Android_Driver();
		MobileExcelFIleHandler ex= new MobileExcelFIleHandler();

		ex.MobileApplicationFileOpen();
		Sheet Mobile_User_Details = ex.MobileApplicationGetSheet("Mobile_User_Details");

		String Server=Mobile_User_Details.getRow(0).getCell(1).getStringCellValue();
		String LoginID=Mobile_User_Details.getRow(1).getCell(1).getStringCellValue();
		boolean rememberMe=Mobile_User_Details.getRow(2).getCell(1).getBooleanCellValue();
		ad.Mobile_User_Login(Server, LoginID, rememberMe);
	}

	//@Test(dependsOnMethods = "Mobile_User_Login")
	//@Test(priority = 2)
	public static void Mobile_User_Leave_Balance_Validation() throws Exception {
		Android_Driver ad= new Android_Driver();
		MobileExcelFIleHandler ex= new MobileExcelFIleHandler();
		ad.ImpWait(10);


		ex.MobileApplicationFileOpen();
		Sheet User_Leave_Balance = ex.MobileApplicationGetSheet("User_Leave_Balance");

		ad.xpathClick("//android.widget.ScrollView/following-sibling::android.widget.ImageView[1]");
		ad.AccessClick("Leaves");

		//android.widget.ImageView[@content-desc]//android.view.View[@content-desc][1]

		int totalLeaves=(int)User_Leave_Balance.getRow(0).getCell(1).getNumericCellValue();

		int row = 0;
		int TotalRotations=(totalLeaves/2)+1;

		for(int Rotation=1;Rotation<=TotalRotations;Rotation++) {
			if(Rotation>1) {
				try {
					for (int i = 6; i >= 3; i--) {
						String xpath = ("//android.widget.ImageView[@content-desc]//android.view.View[@content-desc]["+(i)+"]");
						if(ad.XScrollDown(xpath)) {
							break;
						}
					}
				} catch (Exception e) {		}
			}
			for(int CaptureLeave=1;CaptureLeave<=6;CaptureLeave++) {

				String TotalLeaveData="";

				try {
					TotalLeaveData=ad.xpathGetAttribute("//android.widget.ImageView[@content-desc]//android.view.View[@content-desc]["+CaptureLeave+"]", "content-desc");
				}catch (Exception e) {
					// if The x-path is not found then it will call off the process because absence of leave data
					break;
				}

				String LeaveName = TotalLeaveData.split("\n")[0];
				double LeaveOpening =Double.valueOf(TotalLeaveData.split("\n")[3]);
				//double LeaveCredit = Double.valueOf(TotalLeaveData.split("\n")[0]);
				double LeaveUsed = Double.valueOf(TotalLeaveData.split("\n")[5]);
				double LeaveBalance = Double.valueOf(TotalLeaveData.split("\n")[1].split(" ")[0]);

				System.out.println("LeaveName: "+LeaveName);

				for(int excel=3;excel<=totalLeaves+2;excel++) {
					String Exp_LeaveName = User_Leave_Balance.getRow(excel).getCell(0).getStringCellValue();

					if(LeaveName.equalsIgnoreCase(Exp_LeaveName)) {
						double Exp_LeaveOpening = User_Leave_Balance.getRow(excel).getCell(1).getNumericCellValue();
						//double Exp_LeaveCredit = User_Leave_Balance.getRow(excel).getCell(2).getNumericCellValue();
						double Exp_LeaveUsed = User_Leave_Balance.getRow(excel).getCell(3).getNumericCellValue();
						double Exp_LeaveBalance = User_Leave_Balance.getRow(excel).getCell(4).getNumericCellValue();

						if(!(LeaveOpening==Exp_LeaveOpening)||!(LeaveUsed==Exp_LeaveUsed)||!(LeaveBalance==Exp_LeaveBalance)) {
							ad.TakeScreenShotOnImage(LeaveName+" Leave data was not matched with Expected Data " );
						}

						row=excel;
						User_Leave_Balance.getRow(row).createCell(6).setCellValue(LeaveName);
						User_Leave_Balance.getRow(row).createCell(7).setCellValue(LeaveOpening);
						//User_Leave_Balance.getRow(row).createCell(8).setCellValue(LeaveCredit);
						User_Leave_Balance.getRow(row).createCell(9).setCellValue(LeaveUsed);
						User_Leave_Balance.getRow(row).createCell(10).setCellValue(LeaveBalance);
						ex.MobileApplicationFileWrite();
						break;
					}
				}
			}
		}
	}

	@Test(dependsOnMethods = "Mobile_User_Login")
	//@Test(dependsOnMethods = "Mobile_User_Leave_Balance_Validation")
	@SuppressWarnings("unused")
	//@Test(priority = 3)
	public static void Leave_Application_Testing() throws Exception {
		Android_Driver ad= new Android_Driver();
		MobileExcelFIleHandler ex= new MobileExcelFIleHandler();
		ad.ImpWait(10);
		boolean Leave_Apply=true;
		double Max_Leave_Apply_Balance=0;


		SoftAssert softAssert = new SoftAssert();
		ex.MobileApplicationFileOpen();
		ex.MobileAdminFileOpen();
		Sheet Leave_Master = ex.MobileAdminGetSheet("Leave_Master");
		Sheet Mobile_User_Details = ex.MobileApplicationGetSheet("Mobile_User_Details");
		Sheet Leave_Application = ex.MobileApplicationGetSheet("Leave_Application");
		Sheet User_Leave_Balance = ex.MobileApplicationGetSheet("User_Leave_Balance");


		int Total_Leave_Applications=(int)Leave_Application.getRow(0).getCell(4).getNumericCellValue();

		for(int LeaveApplication=1;LeaveApplication<=Total_Leave_Applications;LeaveApplication++) {

				if(ad.xVisible("//android.widget.ScrollView/following-sibling::android.widget.ImageView[1]")) {
					ad.xpathClick("//android.widget.ScrollView/following-sibling::android.widget.ImageView[1]");
					ad.AccessClick("Leaves");
					ad.xpathClick("//android.view.View[@content-desc='Leave']/following-sibling::android.widget.ImageView[1]");
				}else
					if(ad.xVisible("//android.view.View[@content-desc='Leave']/following-sibling::android.widget.ImageView[1]")) {
					ad.xpathClick("//android.view.View[@content-desc='Leave']/following-sibling::android.widget.ImageView[1]");
				}

			String LeaveName = Leave_Application.getRow(1).getCell(LeaveApplication).getStringCellValue();

			System.err.println("**************** Creating the Leave Application for "+LeaveName+" ****************");

			ad.xpathClick("//android.view.View[@content-desc='Leave Type']/following-sibling::android.widget.Button[1]");

			boolean Leave_Selection=false;
			ad.ImpWait(4);
			// Selecting The Leave In Mobile application
			try {
				for(int a=20;a>=1;a--) {
					if(ad.AccessVisible(LeaveName)) {
						ad.AccessClick(LeaveName);
						Leave_Selection=true;
						break;
					}else {
						try {
							for(int b=5;b>=1;b--) {
								String xpath="//android.widget.Button[@content-desc]["+b+"]";
								if(ad.XScrollDown(xpath)) {
									break;
								}
							}
						}catch (Exception e) {		}
					}
				}
			} catch (Exception e) {		}


			////// Selected Leave Settings
			boolean Is_Active ;
			String Leave_Code ;
			int After_Joining_Days ;
			int Sorting_No ;
			String Type ;
			boolean Club_With_Other_Leaves = false ;
			boolean Apply_In_Fraction = false ;
			boolean	WeekOff_as_Leave = false ;
			boolean	Holiday_as_Leave = false ;
			boolean	Display_Leave_Balance = false ;
			boolean	Leave_Negative_Allow = false ;
			double Leave_Negative_Max_Limit = 0;
			boolean	Attachment_Required = false ;
			double Attachment_Required_Days ;
			boolean	Apply_Hourly = false ;
			boolean	Atleast_one_punch_is_required_to_apply_leave = false ;
			boolean	Atleast_In_and_Out_Punch_is_required_to_apply_leave = false ;
			boolean	Restrict_to_apply_during_Exit_Notice_Period = false ;
			double Minimum_Leave_Days = 0 ;
			double Maximum_Leave_Days_Continuous = 0 ;
			double Maximum_Leave_Days_Monthly = 0 ;
			String Notice_Period_Type = null ;
			double Regular_Notice_Period = 0 ;
			boolean	Count_Weekoff_as_Notice_Period = false ;


			if(Leave_Selection ) {
				int total_leaves_in_Leave_master = (int)Leave_Master.getRow(0).getCell(1).getNumericCellValue();

				// Getting The Selected Leave Settings
				for(int i=1;i<=total_leaves_in_Leave_master;i++) {
					String Leave_Name_in_Leave_Master=Leave_Master.getRow(1).getCell(i).getStringCellValue();
					if(LeaveName.equalsIgnoreCase(Leave_Name_in_Leave_Master)) {

						Is_Active =	Leave_Master.getRow(2).getCell(i).getBooleanCellValue();
						Leave_Code =	Leave_Master.getRow(3).getCell(i).getStringCellValue();
						After_Joining_Days = (int)Leave_Master.getRow(4).getCell(i).getNumericCellValue();
						Sorting_No = (int)Leave_Master.getRow(5).getCell(i).getNumericCellValue();
						Type = Leave_Master.getRow(6).getCell(i).getStringCellValue();
						Club_With_Other_Leaves=	Leave_Master.getRow(7).getCell(i).getBooleanCellValue();
						Apply_In_Fraction =	Leave_Master.getRow(8).getCell(i).getBooleanCellValue();
						WeekOff_as_Leave = Leave_Master.getRow(9).getCell(i).getBooleanCellValue();
						Holiday_as_Leave = Leave_Master.getRow(10).getCell(i).getBooleanCellValue();
						Display_Leave_Balance =	Leave_Master.getRow(11).getCell(i).getBooleanCellValue();
						Leave_Negative_Allow = Leave_Master.getRow(12).getCell(i).getBooleanCellValue();
						Attachment_Required = Leave_Master.getRow(13).getCell(i).getBooleanCellValue();
						Attachment_Required_Days = Leave_Master.getRow(14).getCell(i).getNumericCellValue();
						Apply_Hourly = Leave_Master.getRow(15).getCell(i).getBooleanCellValue();
						Atleast_one_punch_is_required_to_apply_leave = Leave_Master.getRow(16).getCell(i).getBooleanCellValue();
						Atleast_In_and_Out_Punch_is_required_to_apply_leave = Leave_Master.getRow(17).getCell(i).getBooleanCellValue();
						Restrict_to_apply_during_Exit_Notice_Period = Leave_Master.getRow(18).getCell(i).getBooleanCellValue();
						Minimum_Leave_Days =	Leave_Master.getRow(19).getCell(i).getNumericCellValue();
						Maximum_Leave_Days_Continuous = Leave_Master.getRow(20).getCell(i).getNumericCellValue();
						Maximum_Leave_Days_Monthly =	Leave_Master.getRow(21).getCell(i).getNumericCellValue();
						Notice_Period_Type =	Leave_Master.getRow(22).getCell(i).getStringCellValue();
						Regular_Notice_Period = Leave_Master.getRow(23).getCell(i).getNumericCellValue();
						Count_Weekoff_as_Notice_Period = Leave_Master.getRow(24).getCell(i).getBooleanCellValue();
						Leave_Negative_Max_Limit = Leave_Master.getRow(25).getCell(i).getNumericCellValue();


						// Storing The Details
						/*
						Leave_Application.getRow(11).createCell(1).setCellValue(Is_Active);
						Leave_Application.getRow(12).createCell(1).setCellValue(Leave_Code);
						Leave_Application.getRow(13).createCell(1).setCellValue(After_Joining_Days);
						Leave_Application.getRow(14).createCell(1).setCellValue(Sorting_No);
						Leave_Application.getRow(15).createCell(1).setCellValue(Type);
						Leave_Application.getRow(16).createCell(1).setCellValue(Club_With_Other_Leaves);
						Leave_Application.getRow(17).createCell(1).setCellValue(Apply_In_Fraction);
						Leave_Application.getRow(18).createCell(1).setCellValue(WeekOff_as_Leave);
						Leave_Application.getRow(19).createCell(1).setCellValue(Holiday_as_Leave);
						Leave_Application.getRow(20).createCell(1).setCellValue(Display_Leave_Balance);
						Leave_Application.getRow(21).createCell(1).setCellValue(Leave_Negative_Allow);
						Leave_Application.getRow(22).createCell(1).setCellValue(Attachment_Required);
						Leave_Application.getRow(23).createCell(1).setCellValue(Attachment_Required_Days);
						Leave_Application.getRow(24).createCell(1).setCellValue(Apply_Hourly);
						Leave_Application.getRow(25).createCell(1).setCellValue(Atleast_one_punch_is_required_to_apply_leave);
						Leave_Application.getRow(26).createCell(1).setCellValue(Atleast_In_and_Out_Punch_is_required_to_apply_leave);
						Leave_Application.getRow(27).createCell(1).setCellValue(Restrict_to_apply_during_Exit_Notice_Period);
						Leave_Application.getRow(28).createCell(1).setCellValue(Minimum_Leave_Days);
						Leave_Application.getRow(29).createCell(1).setCellValue(Maximum_Leave_Days_Continuous);
						Leave_Application.getRow(30).createCell(1).setCellValue(Maximum_Leave_Days_Monthly);
						Leave_Application.getRow(31).createCell(1).setCellValue(Notice_Period_Type);
						Leave_Application.getRow(32).createCell(1).setCellValue(Regular_Notice_Period);
						Leave_Application.getRow(33).createCell(1).setCellValue(Count_Weekoff_as_Notice_Period);
						 */
						ex.MobileApplicationFileWrite();
						break;
					}
				}

				// Getting Leave Application Data
				double Leave_Period = Leave_Application.getRow(2).getCell(LeaveApplication).getNumericCellValue();
				java.util.Date Leave_From_Date =  Leave_Application.getRow(3).getCell(LeaveApplication).getDateCellValue();
				String Reason = Leave_Application.getRow(7).getCell(LeaveApplication).getStringCellValue();
				java.util.Date TodayDate=Mobile_User_Details.getRow(0).getCell(3).getDateCellValue();


				// Selecting The From Date
				ad.ImpWait(10);
				String day =String.valueOf(ad.getDay(Leave_From_Date));
				int month = ad.getMonth(Leave_From_Date);
				String year = String.valueOf(ad.getYear(Leave_From_Date));

				ad.xpathClick("//android.view.View[@content-desc='Form Date']//following-sibling::android.view.View[1]"); //Clicks On From Date
				ad.xpathClick("//android.widget.Button[@content-desc][1]"); //CLicks on Year Drop Down
				if(ad.AccessVisible(year)) {
					ad.AccessClick(year);
				}else {
					int CurrentYear=ad.getYear(TodayDate);
					String xpath="//android.widget.Button[@content-desc="+CurrentYear+"]";
					ad.XScrollDown(xpath);
					ad.AccessClick(year);
				}

				int CurrentMonth=ad.getMonth(TodayDate);

				System.out.println("CurrentMonth: "+CurrentMonth);
				System.out.println("Leave Month: "+month);

				if(CurrentMonth>month) {
					int clicks=CurrentMonth-month;
					for(int rot=1;rot<=clicks;rot++) {
						ad.xpathClick("//android.view.View[2]/android.widget.Button[1]");
						Thread.sleep(1000);
					}
					ad.xpathClick("//android.widget.Button[starts-with(@content-desc, '"+day+",')]");
				}
				else if((CurrentMonth<month)) {
					int clicks=month-CurrentMonth;
					for(int rot=1;rot<=clicks;rot++) {
						ad.xpathClick("//android.view.View[2]/android.widget.Button[2]");
						Thread.sleep(1000);
					}
					ad.xpathClick("//android.widget.Button[starts-with(@content-desc, '"+day+",')]");
				}
				else {
					ad.xpathClick("//android.widget.Button[starts-with(@content-desc, '"+day+",')]");
				}
				ad.AccessClick("OK");


				// Leave Negative Allow Check
				if(Leave_Negative_Allow) {
					int totalLeaves=(int)User_Leave_Balance.getRow(0).getCell(1).getNumericCellValue();
					double Leave_balance = 0;
					for(int neg=1;neg<=totalLeaves;neg++) {
						String leave=User_Leave_Balance.getRow(neg+2).getCell(0).getStringCellValue();
						if(leave.equalsIgnoreCase(LeaveName)) {
							Leave_balance=User_Leave_Balance.getRow(neg+2).getCell(4).getNumericCellValue();
							Max_Leave_Apply_Balance=Leave_balance;
							break;
						}
					}

					double applyLeave=Leave_balance+Leave_Negative_Max_Limit;	// user can apply maximum up this leaves
					if(applyLeave==0) { // If balance 0 and max limit also 0, (leave negative 0 means unlimited) then user has to apply at least 1 leave
						applyLeave=1;
					}

					if(applyLeave>=Minimum_Leave_Days || applyLeave<=Maximum_Leave_Days_Continuous) {

						ad.xpathSendKeys("//android.view.View[@content-desc='Period']/following-sibling::android.widget.EditText[1]",String.valueOf(applyLeave));
						ad.ImpWait(1);
						for(int toast=1;toast<=10;toast++) {
							try {
								String toastMessage=ad.xpathGetAttribute("//android.view.View[starts-with(@content-desc, 'No Enough')]", "content-desc");
								System.out.println(toastMessage);
								if(toastMessage.contains("No Enough Leave Balance")) {
									System.err.println("Leave Negative Allow validation is Failed For "+LeaveName);
									ad.TakeScreenShotOnImage("Leave Negative Allow validation Failed For "+LeaveName);
									Leave_Application.getRow(34).createCell(LeaveApplication).setCellValue("Fail");
									Leave_Apply=false;
									break;
								}
							} catch (Exception e2) {
								if(ad.AccessVisible("To Date")) {
									System.out.println("Leave Negative Allow validation is Working For "+LeaveName);
									ad.TakePassCaseScreenShot("Leave Negative Allow validation Working For "+LeaveName);
									Leave_Application.getRow(34).createCell(LeaveApplication).setCellValue("Pass");
									Leave_Apply=true;
									Max_Leave_Apply_Balance = Max_Leave_Apply_Balance+Leave_Negative_Max_Limit;
									break;
								}
							}
						}
					}else {
						System.out.println("Unable to Test the Leave Negative Allow case due to Min and Max Leaves Limits");
						Leave_Apply=true;
					}
				}


				// Minimum_Leave_Days validation
				if((!(Minimum_Leave_Days==0)  && Leave_Apply )){
					ad.xpathSendKeys("//android.view.View[@content-desc='Period']/following-sibling::android.widget.EditText[1]",String.valueOf(Minimum_Leave_Days-1));
					ad.ImpWait(1);
					Thread.sleep(1000);
					for(int toast=1;toast<=20;toast++) {
						try {
							String toastMessage=ad.xpathGetAttribute("//android.view.View[starts-with(@content-desc, 'You have to take Min')]", "content-desc");
							System.out.println(toastMessage);
							if(toastMessage.contains("You have to take Min "+String.valueOf(Minimum_Leave_Days))) {
								System.out.println("Minimum_Leave_Days validation is Working Fine For "+LeaveName);
								ad.TakePassCaseScreenShot("Minimum_Leave_Days validation is Working Fine For "+LeaveName);
								Leave_Application.getRow(28).createCell(LeaveApplication).setCellValue("Pass");
							}
							break;
						} catch (Exception e2) {	}
					}
				}

				// Maximum_Leave_Days_Continuous validation
				if((!(Maximum_Leave_Days_Continuous==0)  && Leave_Apply )){
					ad.xpathSendKeys("//android.view.View[@content-desc='Period']/following-sibling::android.widget.EditText[1]",String.valueOf(Maximum_Leave_Days_Continuous+1));
					ad.ImpWait(1);
					Thread.sleep(1000);
					for(int toast=1;toast<=20;toast++) {
						try {
							String toastMessage=ad.xpathGetAttribute("//android.view.View[starts-with(@content-desc, 'You have to take Max')]", "content-desc");
							System.out.println(toastMessage);
							if(toastMessage.contains("You have to take Max "+String.valueOf(Maximum_Leave_Days_Continuous))) {
								System.out.println("Maximum_Leave_Days_Continuous validation is Working Fine For "+LeaveName);
								ad.TakePassCaseScreenShot("Maximum_Leave_Days_Continuous validation is Working Fine For "+LeaveName);
								Leave_Application.getRow(29).createCell(LeaveApplication).setCellValue("Pass");
							}
							break;
						} catch (Exception e2) {	}
					}
				}

				if((Leave_Period>=Minimum_Leave_Days || Leave_Period<=Maximum_Leave_Days_Continuous) && Leave_Apply) {

					// Leave Period Selection
					Thread.sleep(1000);
					ad.xpathSendKeys("//android.view.View[@content-desc='Period']/following-sibling::android.widget.EditText[1]",String.valueOf(Leave_Period));

					try {
						// If leave is not Hour Type
						if(!Apply_Hourly) {

							if(!Apply_In_Fraction ) {
								ad.xpathSendKeys("//android.view.View[@content-desc='Period']/following-sibling::android.widget.EditText[1]","0.5");
								ad.ImpWait(1);
								for(int toast=1;toast<=20;toast++) {
									try {
										String toastMessage=ad.xpathGetAttribute("//android.view.View[starts-with(@content-desc, 'You')]", "content-desc");
										System.out.println(toastMessage);
										System.out.println("Fraction Leave validation is Working Fine For "+LeaveName);
										ad.TakePassCaseScreenShot("Fraction Leave validation is Working Fine For "+LeaveName);
										Leave_Application.getRow(17).createCell(LeaveApplication).setCellValue("Pass");
										ad.xpathSendKeys("//android.view.View[@content-desc='Period']/following-sibling::android.widget.EditText[1]",String.valueOf(Leave_Period));
										break;
									} catch (Exception e2) {	}

								}
							}

							if(Apply_In_Fraction && String.valueOf(Leave_Period).contains(".5")) {

								String 	Half_Day_Slot =  Leave_Application.getRow(5).getCell(LeaveApplication).getStringCellValue();
								java.util.Date	Half_Day_Date =  Leave_Application.getRow(6).getCell(LeaveApplication).getDateCellValue();

								ad.AccessClick("First Half");
								ad.AccessClick(Half_Day_Slot);

								ad.XScrollDown("//android.view.View[@content-desc='Leave Type Days']");
								ad.xpathClick("//android.view.View[@content-desc='Half Days Leave Type Date']/following-sibling::android.widget.Button[1]");

								String HalfDayDate=ad.DateToString(Half_Day_Date);
								ad.AccessClick(HalfDayDate);
								ad.xpathSendKeys("//android.view.View[@content-desc='Reason *']/following-sibling::android.widget.EditText[1]", Reason);
							}
						}

					}catch (Exception e) {
						System.out.println(e);
					}

					try {

						// If leave was Hourly Type
						if(Apply_Hourly) {
							LocalDateTime From_Hour=   Leave_Application.getRow(4).getCell(LeaveApplication).getLocalDateTimeCellValue();
							String Hour=String.valueOf(From_Hour.getHour());
							String Minute=String.valueOf(From_Hour.getMinute());

							ad.xpathClick("//android.view.View[@content-desc='From Hour']/following-sibling::android.view.View[1]");
							ad.xpathClick("//android.widget.Button[@content-desc='Cancel']/preceding-sibling::android.widget.Button[1]");

							ad.xpathSendKeys("//android.view.View[@content-desc='Enter time']/following-sibling::android.widget.EditText[1]", Hour);
							ad.xpathSendKeys("//android.view.View[@content-desc='Enter time']/following-sibling::android.widget.EditText[2]", Minute);
							ad.AccessClick("OK");

							ad.xpathSendKeys("//android.view.View[@content-desc='No.Of Hours']/following-sibling::android.widget.EditText[1]", String.valueOf(Leave_Period));
							ad.XScrollDown("//android.view.View[@content-desc='To Date']");
						}

					}catch (Exception e) {
						System.out.println(e);
					}

					try {
						// Adding The Leave Reason
						Thread.sleep(1500);

						// Leave Save Validation
						boolean ReasonButtonVisible=ad.xVisible("//android.view.View[@content-desc='Reason *']");

						if(!ReasonButtonVisible && (Leave_Period<Minimum_Leave_Days || Leave_Period>Maximum_Leave_Days_Continuous)) {
							ad.xpathSendKeys("//android.view.View[@content-desc='Period']/following-sibling::android.widget.EditText[1]",String.valueOf(Leave_Period));
							String issue=ad.xpathGetAttribute("(//android.view.View[@content-desc])[last()]", "content-desc");
							System.out.println("Reason Button is not visible Because : "+issue);
							ad.TakePassCaseScreenShot("Reason Button is not visible Because "+issue);
							ad.xpathClick("//android.widget.ImageView[1]");
							Leave_Application.getRow(29).createCell(LeaveApplication).setCellValue("Pass");
							Leave_Application.getRow(8).createCell(LeaveApplication).setCellValue(false);
							ex.MobileApplicationFileWrite();
						}

						ad.XScrollDown("//android.view.View[@content-desc='Reason *']");
						ad.xpathSendKeys("//android.view.View[@content-desc='Reason *']/following-sibling::android.widget.EditText[1]", Reason);


						// Attachment Selection
						if(Attachment_Required) {
							ad.xpathSendFiles("//android.view.View[@content-desc='Browse File *']/following-sibling::android.widget.ImageView[1]");
						}

						ad.ImpWait(1);

						// Notice Period Validation
						String[] Weekoff=Mobile_User_Details.getRow(1).getCell(3).getStringCellValue().split(",");
						List<String> WeekoffArray = new ArrayList<>(Arrays.asList(Weekoff));
						int GapDays=ad.DifferenceDaysExcludeWeekoff(TodayDate,Leave_From_Date,WeekoffArray);
						if(Count_Weekoff_as_Notice_Period) {
							GapDays=ad.DiffBetweenTwoDates(TodayDate,Leave_From_Date)-1;
						}

						System.out.println("notice Period days= "+GapDays);
						System.out.println("Expected notice Period days= "+Regular_Notice_Period);
						if(GapDays<Regular_Notice_Period) {
							ad.ImpWait(1);
							ad.AccessClick("Submit");
							for(int toast=1;toast<=20;toast++) {
								try {
									String ToastMsg=ad.xpathGetAttribute("//android.view.View[starts-with(@content-desc, '"+LeaveName+"')]", "content-desc");
									if(ToastMsg.contains("should be inform before "+String.valueOf((int)Regular_Notice_Period))) {
										System.out.println(ToastMsg);
										ad.TakePassCaseScreenShot("Leave Notice Period Case if Working Fine ");
										Leave_Application.getRow(32).createCell(LeaveApplication).setCellValue("Pass");
										ad.xpathClick("//android.widget.ImageView[1]");
										ex.MobileApplicationFileWrite();
										break;
									}

								} catch (Exception e) {	}
							}
						}else {

							Thread.sleep(1000);
							ad.ImpWait(3);
							ad.AccessClick("Submit");

							// Leave Save Validation
							boolean LeaveAddButtonVisible=ad.xVisible("//android.view.View[@content-desc='Leave']/following-sibling::android.widget.ImageView[1]");
							if(!LeaveAddButtonVisible) {
								Thread.sleep(1000);
								ad.ImpWait(1);
								ad.AccessClick("Submit");
								Thread.sleep(1500);
								String issue=ad.xpathGetAttribute("(//android.view.View[@content-desc])[last()]", "content-desc");
								System.out.println("Unabel To Apply The Leave "+LeaveName +" due to "+issue);
								ad.TakeScreenShotOnImage("Unabel To Apply The Leave "+LeaveName +" due to "+issue);
								Leave_Application.getRow(8).createCell(LeaveApplication).setCellValue(false);
								Thread.sleep(2000);
								ad.xpathClick("//android.widget.ImageView[1]");
								ex.MobileApplicationFileWrite();
							}else {
								Leave_Application.getRow(8).createCell(LeaveApplication).setCellValue(true);
							}
						}

					}catch (Exception e) {
						System.out.println(e);
					}

				}else {
					// Make Test Fail if Leave Period not satisfy the Min and Max Leave days Conditions and Leave Creation is False
					System.err.println("For Leave "+LeaveName+" Leave Period Not meet the min and Max Leave Conditions \n Applied Leave Period :"+ Leave_Period+"\n Min Leave To Apply :"+Minimum_Leave_Days+" \n Maximum Leaves to Apply :"+Maximum_Leave_Days_Continuous);
					ad.xpathClick("//android.widget.ImageView[1]");
					Leave_Application.getRow(8).createCell(LeaveApplication).setCellValue(false);
					softAssert.assertTrue(false);
					ex.MobileApplicationFileWrite();
				}
			}else {
				// Make Test Fail if Leave selection is failed
				System.out.println("Unable to Select The Leave "+LeaveName);
				softAssert.assertTrue(false);
			}

			ex.MobileApplicationFileWrite();

		}// Leave APplication Loop End Here


	}


}
