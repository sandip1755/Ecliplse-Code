package Travel_Application;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.poi.ss.usermodel.Sheet;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseSetup.DriverSetup;
import CommonClasses.ExcelFIleHandler;

public class Travel_Application_Creation {
	static WebDriver driver = DriverSetup.driver;
	static List<Integer> TravelIDs = new ArrayList<>();

	@Test(priority = 1)
	public static void userDataCollection() throws Exception {

		DriverSetup ds = new DriverSetup();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		ExcelFIleHandler af = new ExcelFIleHandler();
		af.TravelApplicationFileOpen();
		Sheet ud = af.TravelApplicationGetSheet("User_Details");
		Sheet ta = af.TravelApplicationGetSheet("Travel_Application");

		String userName = ud.getRow(0).getCell(1).getStringCellValue();
		String url = ud.getRow(1).getCell(1).getStringCellValue();

		driver.get(url);

		try {
			driver.findElement(By.id("txtusename")).sendKeys(userName);
			driver.findElement(By.id("txtpassword")).sendKeys("ultimatixh4m5#");
			driver.findElement(By.id("btnlogin")).click();
		} catch (Exception e) {
			driver.navigate().refresh();
			driver.findElement(By.id("txtusename")).sendKeys(userName);
			driver.findElement(By.id("txtpassword")).sendKeys("ultimatixh4m5#");
			driver.findElement(By.id("btnlogin")).click();
		}

		try {
			ds.idClick("ctl00_lbtnEss");
		} catch (Exception e) {
		}

		ds.xClick("//a[@role='button']");
		ds.xClick("//span[normalize-space()='Travel Details']");
		ds.xClick("//span[normalize-space()='Travel Application']");

		List<WebElement> ExistingtravelApplications = driver
				.findElements(By.xpath("//table[@id='tblrp']/tbody/tr/td[2]"));
		for (WebElement e : ExistingtravelApplications) {

			int travelIDs = Integer.valueOf(e.getText());
			TravelIDs.add(travelIDs);
			Collections.sort(TravelIDs);
		}

		System.out.println("Old Travel Applications codes are : "+ TravelIDs);
		driver.findElement(By.id("ctl00_ContentPlaceHolder3_btn_head_add")).click();
		// ds.idClick("ctl00_ContentPlaceHolder3_btn_head_add");

		// Code for selecting the travel type
		boolean travelTypeSetting = false;

		{
			af.AdminFileOpen();
			Sheet aud = af.AdminGetSheet("Admin_Settings_Data");

			String travelTypeSettingAvailable = aud.getRow(15).getCell(1).getStringCellValue();

			if (travelTypeSettingAvailable.equalsIgnoreCase("Yes")) {
				int status = (int) aud.getRow(15).getCell(3).getNumericCellValue();
				if (status == 1) {
					travelTypeSetting = true;
				}
			}

		}

		try {
			if (travelTypeSetting) {
				String travelType = ta.getRow(0).getCell(3).getStringCellValue();
				ds.idDropDown("ctl00_ContentPlaceHolder3_ddlTravelType", travelType);
				ds.idClick("ctl00_ContentPlaceHolder3_btnSave");
			}
		} catch (Exception e) {
			ds.makeRed("id", "ctl00_ContentPlaceHolder3_ddlTravelType");
			ds.TakeScreenshot("Unable to select the travel type in travel application");
		}

		// Storing the user data
		String EmployeeName = ds.idGetText("ctl00_ContentPlaceHolder3_lblemp");
		String ReportingMangerName = ds.idGetText("ctl00_ContentPlaceHolder3_lblEmpSupervisor");
		String Band = ds.idGetText("ctl00_ContentPlaceHolder3_lblBandName");
		String BranchName = ds.idGetText("ctl00_ContentPlaceHolder3_lblBranchName");
		String Designation = ds.idGetText("ctl00_ContentPlaceHolder3_lblDesigName");
		String Department = ds.idGetText("ctl00_ContentPlaceHolder3_lblDeptName");
		String Grade = ds.idGetText("ctl00_ContentPlaceHolder3_lblGradeName");
		String EmpType = ds.idGetText("ctl00_ContentPlaceHolder3_lblTypeName");
		String BussSegment = ds.idGetText("ctl00_ContentPlaceHolder3_lblSegmentName");
		String VerticalName = ds.idGetText("ctl00_ContentPlaceHolder3_lblVerticalName");
		String SubVerticalName = ds.idGetText("ctl00_ContentPlaceHolder3_lblSubVerticalName");
		String Category = ds.idGetText("ctl00_ContentPlaceHolder3_lblCatName");
		String SubBranch = ds.idGetText("ctl00_ContentPlaceHolder3_lblSubBranchName");
		String ApplicationDate = ds.idGetText("ctl00_ContentPlaceHolder3_lblApplicationDate");

		int empRow = 4;
		ud.createRow(empRow);

		ud.getRow(empRow).createCell(0).setCellValue(EmployeeName);
		ud.getRow(empRow).createCell(1).setCellValue(BranchName);
		ud.getRow(empRow).createCell(2).setCellValue(SubBranch);
		ud.getRow(empRow).createCell(3).setCellValue(Designation);
		ud.getRow(empRow).createCell(4).setCellValue(Department);
		ud.getRow(empRow).createCell(5).setCellValue(Grade);
		ud.getRow(empRow).createCell(6).setCellValue(EmpType);
		ud.getRow(empRow).createCell(7).setCellValue(BussSegment);
		ud.getRow(empRow).createCell(8).setCellValue(VerticalName);
		ud.getRow(empRow).createCell(9).setCellValue(SubVerticalName);
		ud.getRow(empRow).createCell(10).setCellValue(Category);
		ud.getRow(empRow).createCell(11).setCellValue(Band);
		ud.getRow(empRow).createCell(12).setCellValue(ReportingMangerName);
		ud.getRow(empRow).createCell(13).setCellValue(ApplicationDate);


		af.TravelApplicationFileWrite();
		af.TravelApplicationFileClose();

	}

	@Test(dependsOnMethods = "userDataCollection", priority = 2)
	public static void travel_Details_Creation() throws Exception {

		DriverSetup ds = new DriverSetup();

		ExcelFIleHandler af = new ExcelFIleHandler();
		Sheet ta = af.TravelApplicationGetSheet("Travel_Application");

		af.AdminFileOpen();
		Sheet aud = af.AdminGetSheet("Admin_Settings_Data");

		boolean showProject = false;
		boolean showInstructByEmployee = false;
		boolean showInternationlTravel = false;
		boolean showSONo = false;
		boolean showReasonList = false;

		String projectAvailable = aud.getRow(7).getCell(1).getStringCellValue();
		if (projectAvailable.equalsIgnoreCase("Yes")) {
			int status = (int) aud.getRow(7).getCell(3).getNumericCellValue();
			if (status == 1) {
				showProject = true;
			}
		}

		String instructByEmployeeAvailable = aud.getRow(13).getCell(1).getStringCellValue();
		if (instructByEmployeeAvailable.equalsIgnoreCase("Yes")) {
			int status = (int) aud.getRow(13).getCell(3).getNumericCellValue();
			if (status == 1) {
				showInstructByEmployee = true;
			}
		}

		String internationlTravelAvailable = aud.getRow(14).getCell(1).getStringCellValue();
		if (internationlTravelAvailable.equalsIgnoreCase("Yes")) {
			int status = (int) aud.getRow(14).getCell(3).getNumericCellValue();
			if (status == 1) {
				showInternationlTravel = true;
			}
		}

		String showSONoAvailable = aud.getRow(16).getCell(1).getStringCellValue();
		if (showSONoAvailable.equalsIgnoreCase("Yes")) {
			int status = (int) aud.getRow(16).getCell(3).getNumericCellValue();
			if (status == 1) {
				showSONo = true;
			}
		}

		String showReasonListAvailable = aud.getRow(17).getCell(1).getStringCellValue();
		if (showReasonListAvailable.equalsIgnoreCase("Yes")) {
			int status = (int) aud.getRow(17).getCell(3).getNumericCellValue();
			if (status == 1) {
				showReasonList = true;
			}
		}

		// Getting total travel details to add
		int totalTravelDetaisRecords = (int) ta.getRow(0).getCell(1).getNumericCellValue();
		if (totalTravelDetaisRecords > 10) {
			totalTravelDetaisRecords = 10;
		}

		// Checking International Travel is enabled
		boolean InternationalTravel = false;
		if (((int) ta.getRow(0).getCell(5).getNumericCellValue()) == 1) {
			InternationalTravel = true;
			ds.idClick("ctl00_ContentPlaceHolder3_Chk_internationl");
		}
		if (showSONo) {
			String SoNo = ds.idGetText("ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl01_lblplcvisit");
			if (!SoNo.contains("SO. No.")) {
				ds.makeRed("id", "ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl01_lblplcvisit");
				ds.TakeScreenshot("SO No title Not Changed");
			}

		}

		// Storing the Cell details
		int CountryCell = 0;
		int SONoFromToPlaceCell = 1;
		int FromStateCell = 2;
		int FromCityCell = 3;
		int ToStateCell = 4;
		int ToCityCell = 5;
		int ReasonCell = 6;
		int ProjectCell = 7;
		int PurposeAndCompanyNameCell = 8;
		int InstructByCell = 9;
		int DepartureDateCell = 10;
		int PeriodCell = 11;
		int RemarksCell = 12;

		// Creating loop to store create the travel details records
		for (int i = 2; i <= totalTravelDetaisRecords + 1; i++) {

			boolean rowVisible = driver
					.findElement(
							By.xpath("//table[@id='ctl00_ContentPlaceHolder3_grv_TravelDetail']/tbody/tr[" + (i) + "]"))
					.isDisplayed();

			if (rowVisible) {

				int q = 0;
				if (i <= 3) {
					q = 3;
				} else {
					q = i;
				}

				String FromState = ta.getRow(i).getCell(FromStateCell).getStringCellValue();
				String FromCity = ta.getRow(i).getCell(FromCityCell).getStringCellValue();
				String ToState = ta.getRow(i).getCell(ToStateCell).getStringCellValue();
				String ToCity = ta.getRow(i).getCell(ToCityCell).getStringCellValue();
				String PurposeAndCompanyName = ta.getRow(i).getCell(PurposeAndCompanyNameCell).getStringCellValue();
				java.util.Date DepartureDate = ta.getRow(i).getCell(DepartureDateCell).getDateCellValue();
				String Period = Integer.toString((int) ta.getRow(i).getCell(PeriodCell).getNumericCellValue());
				String Remarks = ta.getRow(i).getCell(RemarksCell).getStringCellValue();

				// Selecting the Country if International travel was Enabled from Excel data
				if (InternationalTravel) {
					String Country = ta.getRow(i).getCell(CountryCell).getStringCellValue();
					ds.xDropDown("//td[@class='shwclm']/select[@title='Select Country']", Country);

				}

				// Filling the So No/From and To Place Data if international tour was disabled
				if (!showInternationlTravel) {
					String SONoFromToPlace = ta.getRow(i).getCell(SONoFromToPlaceCell).getStringCellValue();
					if (i < 10) {
						ds.idSendkeys(
								"ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_txtPlaceofVisit_Slab_Ftr",
								SONoFromToPlace);
					} else {
						ds.idSendkeys(
								"ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_txtPlaceofVisit_Slab_Ftr",
								SONoFromToPlace);
					}
				}

				// Selecting the from state and from city
				try {
					ds.xDropDown("//td[@class='shwclm']/select[@title='Select From State']", FromState);
					Thread.sleep(2000);
					ds.xDropDown("//td[@class='shwclm']/select[@title='Select From City']", FromCity);
				} catch (Exception e) {
					System.out.println("Application Doen't Have From State and From City");
				}

				// Selecting the to state and to city
				ds.xDropDown("//td[@class='shwclm']/select[@title='Select State']", ToState);
				Thread.sleep(2000);
				ds.xDropDown("//td[@class='shwclm']/select[@title='Select City']", ToCity);

				// Selecting The Reason from Drop if Reason is Enabled in Admin setting
				if (showReasonList) {
					String Reason = ta.getRow(i).getCell(ReasonCell).getStringCellValue();
					ds.xDropDown("//td[@class='shwclm']/select[@title='Select Reason']", Reason);
				}

				// Selecting The Project if Admin settings is enabled
				if (showProject) {
					String Project = ta.getRow(i).getCell(ProjectCell).getStringCellValue();
					ds.xDropDown("//td/select[@title='Select Project']", Project);
				}

				// Passing CompanyName/Purpose to the Text Box
				if (i < 10) {
					ds.idSendkeys("ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_txtPurpose_Slab_Ftr",
							PurposeAndCompanyName);
				} else {
					ds.idSendkeys("ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_txtPurpose_Slab_Ftr",
							PurposeAndCompanyName);
				}

				// Selecting the Instruct Employee if Admin Setting Enable
				if (showInstructByEmployee) {
					String InstructBy = ta.getRow(i).getCell(InstructByCell).getStringCellValue();
					ds.xDropDown("//td/select[@title='Select Instruct By Employee']", InstructBy);

				}
				LocalDate localDate = DepartureDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

				// Extract year, month, and day
				int year = localDate.getYear();
				int month = localDate.getMonthValue();
				int day = localDate.getDayOfMonth();

				ds.xClick("//td/input[@title='Enter Travel From Date']");

				Select yer = new Select(driver.findElement(By.xpath("//select[@class='ui-datepicker-year']")));
				yer.selectByVisibleText(Integer.toString(year));

				Select mnt = new Select(driver.findElement(By.xpath("//select[@class='ui-datepicker-month']")));
				mnt.selectByIndex(month - 1);

				driver.findElement(By.xpath("//a[normalize-space()='" + day + "']")).click();

				// Adding Period details in the travel details page

				if (i < 10) {
					ds.idSendkeys("ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_txtPeriod_Ftr", Period);

				} else {
					ds.idSendkeys("ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_txtPeriod_Ftr", Period);
				}

				// Adding remarks details in the travel details page

				if (i < 10) {
					ds.idSendkeys("ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_txtRemarks_ftr", Remarks);
				} else {
					ds.idSendkeys("ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_txtRemarks_ftr", Remarks);
				}

				// clicking on submit button
				if (i < 10) {
					ds.idClick("ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl0" + q + "_btnCsubmit");

				} else {
					ds.idClick("ctl00_ContentPlaceHolder3_grv_TravelDetail_ctl" + q + "_btnCsubmit");
				}

				boolean alert = false;
				try {
					driver.switchTo().alert();
					alert = true;
				} catch (Exception e) {
					alert = false;
				}

				if (alert) {
					System.out.println(((i - 1) + " Record data Not saved in travel details records"));
					ds.TakeScreenshot((i - 1) + " Record Not saved in the Travel Details Records");
					break;
				}

			} else {
				System.out.println(((i - 1) + " Record data Not saved in travel details records"));
				ds.TakeScreenshot((i - 1) + " Record Not saved in the Travel Details Records");
			}

		} // For loop ending

	}

	@Test(dependsOnMethods = "travel_Details_Creation", priority = 2)
	public static void travel_Other_Details_Creation() throws Exception {

		DriverSetup ds = new DriverSetup();

		ExcelFIleHandler af = new ExcelFIleHandler();
		af.TravelApplicationFileOpen();
		Sheet ta = af.TravelApplicationGetSheet("Travel_Application");

		af.AdminFileOpen();
		Sheet desigTrav = af.AdminGetSheet("Desingnation_Travel_Modes");
		Sheet adminSett= af.AdminGetSheet("Admin_Settings_Data");

		int travelOtherTotalRecords = (int) ta.getRow(17).getCell(1).getNumericCellValue();
		boolean EnableCheckOutDateOptionInTravelApplication=false;

		String EnableCheckOutDate = adminSett.getRow(12).getCell(1).getStringCellValue();
		if (EnableCheckOutDate.equalsIgnoreCase("Yes")) {
			int enableCheckOutDate = (int) adminSett.getRow(12).getCell(3).getNumericCellValue();
			if (enableCheckOutDate == 1) {
				EnableCheckOutDateOptionInTravelApplication = true;
			}
		}


		if (travelOtherTotalRecords > 10) {
			travelOtherTotalRecords = 10;
		}

		int ModeCell = 0;
		int FromDateCell = 1;
		int ToDateCell = 2;
		int FromTimeCell = 3;
		int ToTimeCell = 4;
		int DescriptionCell = 5;
		int AmountCell = 6;
		int SelfPayCell = 7;
		int AddBookingDetailsCell = 8;

		int FromPlaceORPickUpAddressCell = 10;
		int FromPlaceORDropAddressCell = 11;
		int RouteNameCell = 12;
		int VehicelNoCell = 13;
		int CarNoOfPessengersCell = 14;
		int CarBookingDateCell = 15;
		int CarPickUpTimeCell = 16;

		// validating the Modes was showing as per assigned or not

		String Designation = ds.idGetText("ctl00_ContentPlaceHolder3_lblDesigName").trim();
		List<String> AllocatedDesigModes = null;
		int totalDesigRecords = desigTrav.getLastRowNum();
		for (int q = 1; q <= totalDesigRecords; q++) {
			String d = desigTrav.getRow(q).getCell(0).getStringCellValue().trim();
			if (Designation.equalsIgnoreCase(d)) {
				if ((desigTrav.getRow(q).getCell(2).getStringCellValue()).equalsIgnoreCase("Active")) {
					AllocatedDesigModes = Arrays.asList(desigTrav.getRow(q).getCell(1).getStringCellValue().split(","));

				}

			}
		}

		Select modes = new Select(
				driver.findElement(By.xpath("//select[@onchange='GetTravel_ModeID();fun_travemode(this);']")));
		List<WebElement> WebOptions = modes.getOptions();
		List<String> ModesOptionsFromWeb = new ArrayList<>();
		for (WebElement option : WebOptions) {
			ModesOptionsFromWeb.add(option.getText());
		}

		Collections.sort(ModesOptionsFromWeb);
		Collections.sort(AllocatedDesigModes);

		if ((AllocatedDesigModes.equals(ModesOptionsFromWeb))) {
			ds.TakeScreenshot("Travel Modes was not Matched as Per Designation");

		}

		for (int i = 1; i <= travelOtherTotalRecords; i++) {
			Thread.sleep(1000);
			driver.findElement(By.id("ctl00_ContentPlaceHolder3_tr_Other_Lbl")).click();
			// ds.idClick("ctl00_ContentPlaceHolder3_tr_Other_Lbl");

			int RowNum = 18 + i;

			java.util.Date FromDate = ta.getRow(RowNum).getCell(FromDateCell).getDateCellValue();
			LocalDateTime fromTime = ta.getRow(RowNum).getCell(FromTimeCell).getLocalDateTimeCellValue();
			String Description = ta.getRow(RowNum).getCell(DescriptionCell).getStringCellValue();
			int Amount = (int) ta.getRow(RowNum).getCell(AmountCell).getNumericCellValue();
			int SelfPay = (int) ta.getRow(RowNum).getCell(SelfPayCell).getNumericCellValue();
			int AddBookingDetails = (int) ta.getRow(RowNum).getCell(AddBookingDetailsCell).getNumericCellValue();

			int FromHour = fromTime.getHour();
			int FromMinute = fromTime.getMinute();
			String FromTime = Integer.toString(FromHour) + ":" + Integer.toString(FromMinute);

			int day=ds.getDay(FromDate);
			String Fromday=null;
			if(day<10) {
				Fromday="0"+day;
			}else {Fromday = Integer.toString(ds.getDay(FromDate));}


			String Frommonth = Integer.toString(ds.getMonth(FromDate));
			String Fromyear = Integer.toString(ds.getYear(FromDate));

			String fromDate = Fromday + "/" + Frommonth + "/" + Fromyear;

			int q = 0;
			if (i < 3) {
				q = 3;
			} else {
				q = i + 1;
			}

			// Selecting the travel mode
			String Mode = ta.getRow(RowNum).getCell(ModeCell).getStringCellValue();
			ds.xDropDown("//select[@onchange='GetTravel_ModeID();fun_travemode(this);']", Mode);

			// Selecting the From date from dropdown
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
			if (q < 10) {
				Select dateDropdown = new Select(
						driver.findElement(By.id("ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_ddl_For_Date")));
				try {
					dateDropdown.selectByVisibleText(fromDate);
				} catch (Exception e) {
					String dat = Fromday + "/0" + Frommonth + "/" + Fromyear;
					dateDropdown.selectByVisibleText(dat);
				}

			} else {
				Select dateDropdown = new Select(
						driver.findElement(By.id("ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_ddl_For_Date")));
				try {
					dateDropdown.selectByVisibleText(fromDate);
				} catch (Exception e) {
					String dat = Fromday + "/0" + Frommonth + "/" + Fromyear;
					dateDropdown.selectByVisibleText(dat);
				}
			}

			if(EnableCheckOutDateOptionInTravelApplication) {

				java.util.Date To_Date = ta.getRow(RowNum).getCell(ToDateCell).getDateCellValue();
				LocalDateTime To_Time = ta.getRow(RowNum).getCell(ToTimeCell).getLocalDateTimeCellValue();

				int ToHour = To_Time.getHour();
				int ToMinute = To_Time.getMinute();
				String ToTime = Integer.toString(ToHour) + ":" + Integer.toString(ToMinute);

				String ToDay = Integer.toString(ds.getDay(To_Date));
				String ToMonth = Integer.toString(ds.getMonth(To_Date));
				String ToYear = Integer.toString(ds.getYear(To_Date));

				String ToDate = ToDay + "/" + ToMonth + "/" + ToYear;
				String ToDate2 = ToDay + "/0" + ToMonth + "/" + ToYear;

				// Selecting the To date To drop down
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
				if (q < 10) {
					Select dateDropdown = new Select(
							driver.findElement(By.id("ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_ddl_to_Date")));
					try {
						dateDropdown.selectByVisibleText(ToDate);
					} catch (Exception e) {
						dateDropdown.selectByVisibleText(ToDate2);
					}

				} else {
					Select dateDropdown = new Select(
							driver.findElement(By.id("ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_ddl_to_Date")));
					try {
						dateDropdown.selectByVisibleText(ToDate);
					} catch (Exception e) {
						dateDropdown.selectByVisibleText(ToDate2);
					}
				}

				// Adding the To Time
				if (q < 10) {
					ds.idSendkeys("ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_txtFooterToTime", ToTime);
				} else {
					ds.idSendkeys("ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_txtFooterToTime", ToTime);
				}


			}

			// Adding the From Time
			if (q < 10) {
				ds.idSendkeys("ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_txtFooterFromTime", FromTime);
			} else {
				ds.idSendkeys("ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_txtFooterFromTime", FromTime);
			}

			// Adding Description
			if (q < 10) {
				ds.idSendkeys("ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_txt_Desc_Ftr", Description);
			} else {
				ds.idSendkeys("ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_txt_Desc_Ftr", Description);
			}

			// Adding Amount
			if (q < 10) {
				ds.idSendkeys("ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_txtAmount_Ftr",
						Integer.toString(Amount));
			} else {
				ds.idSendkeys("ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_txtAmount_Ftr",
						Integer.toString(Amount));
			}

			// Selecting Self Pay
			if (SelfPay == 1) {
				if (q < 10) {
					ds.idClick("ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_chk_self_desc");
				} else {
					ds.idClick("ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_chk_self_desc");
				}
			}

			// Adding the travel Booking Details - Mode type
			Sheet Trd = af.AdminGetSheet("Travel_Mode_Name");

			String TravelType = "";

			if (AddBookingDetails == 1) {

				for (int j = 1; j <= Trd.getLastRowNum(); j++) {

					String ModeName = Trd.getRow(j).getCell(0).getStringCellValue();
					if (Mode.equalsIgnoreCase(ModeName)) {
						TravelType = Trd.getRow(j).getCell(2).getStringCellValue();
						break;
					}
				}

				String FromPlaceORPickUpAddress = null;
				try {
					FromPlaceORPickUpAddress = ta.getRow(RowNum).getCell(FromPlaceORPickUpAddressCell)
							.getStringCellValue();
				} catch (Exception e) {
				}

				String ToPlaceORDropAddress = null;
				try {
					ToPlaceORDropAddress = ta.getRow(RowNum).getCell(FromPlaceORDropAddressCell).getStringCellValue();
				} catch (Exception e) {
				}

				String RouteName = null;
				try {
					RouteName = ta.getRow(RowNum).getCell(RouteNameCell).getStringCellValue();
				} catch (Exception e) {
				}
				try {
					RouteName = Integer.toString((int) ta.getRow(RowNum).getCell(RouteNameCell).getNumericCellValue());
				} catch (Exception e) {
				}

				String VehicelNo;
				try {
					VehicelNo = ta.getRow(RowNum).getCell(VehicelNoCell).getStringCellValue();
				} catch (Exception e) {
					VehicelNo = Integer.toString((int) ta.getRow(RowNum).getCell(VehicelNoCell).getNumericCellValue());
				}

				ds.xClick("//img[@id='addDetails']");// Clicks on the Add details button

				switch (TravelType) {

				case ("Train"):

					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherFromPlace", FromPlaceORPickUpAddress);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherToPlace", ToPlaceORDropAddress);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherAirLineName", RouteName);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherFlightNo", VehicelNo);

					ds.idClick("ctl00_ContentPlaceHolder3_lbtn_save");
					break;

				case ("OTHER"):
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtBillNo", RouteName);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtDescription", RouteName);
					ds.idClick("ctl00_ContentPlaceHolder3_lbtn_save");
					break;

				case ("Hotel"):

					java.util.Date CheckOutDate = ta.getRow(RowNum).getCell(RouteNameCell).getDateCellValue();
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherAirLineName", FromPlaceORPickUpAddress);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtHotelCity", ToPlaceORDropAddress);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtBillNo", VehicelNo);
					ds.idSelectDate("ctl00_ContentPlaceHolder3_txtChkOutDate", CheckOutDate);
					ds.idClick("ctl00_ContentPlaceHolder3_lbtn_save");
					break;

				case ("Flight"):
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherFromPlace", FromPlaceORPickUpAddress);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherToPlace", ToPlaceORDropAddress);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherAirLineName", RouteName);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherFlightNo", VehicelNo);
					ds.idClick("ctl00_ContentPlaceHolder3_lbtn_save");
					break;

				case ("Bus"):

					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherFromPlace", FromPlaceORPickUpAddress);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherToPlace", ToPlaceORDropAddress);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherAirLineName", RouteName);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherFlightNo", VehicelNo);
					ds.idClick("ctl00_ContentPlaceHolder3_lbtn_save");
					break;

				case ("Auto"):
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherFromPlace", FromPlaceORPickUpAddress);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherToPlace", ToPlaceORDropAddress);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtDescription", RouteName);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtOtherFlightNo", VehicelNo);
					ds.idClick("ctl00_ContentPlaceHolder3_lbtn_save");
					break;

				case ("Car/Cab"):
					String CarNoOfPessengers = Integer
							.toString((int) ta.getRow(RowNum).getCell(CarNoOfPessengersCell).getNumericCellValue());

					java.util.Date CarBookingDate = ta.getRow(RowNum).getCell(CarBookingDateCell).getDateCellValue();
					LocalDateTime carPickUpTime = ta.getRow(RowNum).getCell(CarPickUpTimeCell)
							.getLocalDateTimeCellValue();

					String CarPickUpTime = null;

					String Htime = Integer.toString(carPickUpTime.getHour());
					String Mtime = Integer.toString(carPickUpTime.getMinute());
					CarPickUpTime = Htime + ":" + Mtime;

					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtCabPess", CarNoOfPessengers);
					ds.idSelectDate("ctl00_ContentPlaceHolder3_txtCabBookingDate", CarBookingDate);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtCabPickAddress", FromPlaceORPickUpAddress);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtCabPickTime", CarPickUpTime);
					ds.idSendkeys("ctl00_ContentPlaceHolder3_txtCabDropAddress", ToPlaceORDropAddress);

					ds.idClick("ctl00_ContentPlaceHolder3_lbtn_save");
					break;

				}

			} // Adding booking details End

			// Clicking On submit button
			if (q < 10) {
				ds.idClick("ctl00_ContentPlaceHolder3_Grv_Other_ctl0" + q + "_Image1");
			} else {
				ds.idClick("ctl00_ContentPlaceHolder3_Grv_Other_ctl" + q + "_Image1");
			}

		} // travel Details adding to table

	}

	@Test(dependsOnMethods = "travel_Details_Creation", priority = 3)
	public static void travel_Advance_Details_Creation() throws Exception {

		DriverSetup ds = new DriverSetup();
		ExcelFIleHandler af = new ExcelFIleHandler();

		af.AdminFileOpen();
		Sheet aud = af.AdminGetSheet("Admin_Settings_Data");

		af.TravelApplicationFileOpen();
		Sheet ta = af.TravelApplicationGetSheet("Travel_Application");

		boolean enableAdvance = false;
		int status = (int) aud.getRow(18).getCell(3).getNumericCellValue();
		String enabelAdvanceAvailable = aud.getRow(18).getCell(1).getStringCellValue();
		if (enabelAdvanceAvailable.equalsIgnoreCase("Yes")) {
			if (status == 1) {
				enableAdvance = true;
			}
		}

		boolean performAdvance = false;

		if (enableAdvance) {
			try {
				performAdvance = driver.findElement(By.id("ctl00_ContentPlaceHolder3_tr_advdetail_lbl")).isDisplayed();
			} catch (Exception e) {
				performAdvance = false;
				ds.TakeScreenshot("Advance Details was Not Showing in the Web Application");
			}
		}

		if (performAdvance) {

			int totalAdvanceRecords = (int) ta.getRow(32).getCell(1).getNumericCellValue();
			if (totalAdvanceRecords > 4) {
				totalAdvanceRecords = 4;
			}

			int AdvanceNameCell = 0;
			int AmountCell = 1;
			int AdvaneDescriptionCell = 2;
			int a = 2;
			for (int i = 1; i <= totalAdvanceRecords; i++) {
				int advanceRow = 33 + i;
				Thread.sleep(1000);
				int q = 0;
				if (i <= 2) {
					q = 3;
				} else {
					q = i + 1;
				}

				driver.findElement(By.id("ctl00_ContentPlaceHolder3_tr_advdetail_lbl")).click();
				// ds.idClick("ctl00_ContentPlaceHolder3_tr_advdetail_lbl");

				String advanceName = ta.getRow(advanceRow).getCell(AdvanceNameCell).getStringCellValue();
				String AdvanceAmount = Integer
						.toString((int) ta.getRow(advanceRow).getCell(AmountCell).getNumericCellValue());
				String AdvaneDescription = ta.getRow(advanceRow).getCell(AdvaneDescriptionCell).getStringCellValue();

				ds.idSendkeys("ctl00_ContentPlaceHolder3_grv_AdvanceDetail_ctl0" + (q) + "_txtAmount_Ftr",
						AdvanceAmount);
				ds.idSendkeys("ctl00_ContentPlaceHolder3_grv_AdvanceDetail_ctl0" + (q) + "_txt_Desc_Ftr",
						AdvaneDescription);
				ds.idDropDown("ctl00_ContentPlaceHolder3_grv_AdvanceDetail_ctl0" + (q) + "_ddl_ExpType_Ftr",
						advanceName);

				ds.idClick("ctl00_ContentPlaceHolder3_grv_AdvanceDetail_ctl0" + (q) + "_Image1");

				try {
					String alertText = driver.switchTo().alert().getText();
					ds.TakeScreenshot("Unable to save the Advance details Due to " + alertText);
					driver.switchTo().alert().accept();
					break;
				} catch (Exception e) {
				}

				try {
					String title = ds.XpGetText("//h2[@id='swal2-title']");
					if (title.contains("Already Exists")) {
						ds.xClick("//button[normalize-space()='OK']");
						a--;
						if (i == totalAdvanceRecords) {
							driver.findElement(By.id(
									"ctl00_ContentPlaceHolder3_grv_AdvanceDetail_ctl0" + (a + i) + "_ddl_ExpType_Ftr"))
									.clear();
							driver.findElement(By.id(
									"ctl00_ContentPlaceHolder3_grv_AdvanceDetail_ctl0" + (a + i) + "_txtAmount_Ftr"))
									.clear();
							ds.xDropDown(
									"ctl00_ContentPlaceHolder3_grv_AdvanceDetail_ctl0" + (a + i) + "_ddl_ExpType_Ftr",
									"Select");
						}
					}
				} catch (Exception e) {
				}

			} // for loop end

		}

	}

	@Test(dependsOnMethods = "travel_Details_Creation", priority = 4)
	public static void travel_Agenda_Details_Creation() throws Exception {

		DriverSetup ds = new DriverSetup();

		ExcelFIleHandler af = new ExcelFIleHandler();
		af.TravelApplicationFileOpen();
		Sheet ta = af.TravelApplicationGetSheet("Travel_Application");

		Thread.sleep(1000);
		ds.idGetText("ctl00_ContentPlaceHolder3_lblemp");
		driver.findElement(By.id("ctl00_ContentPlaceHolder3_tr_agenda_lbl")).click();


		String TourAgendaPlanned = ta.getRow(34).getCell(4).getStringCellValue();
		String BusinessAppointmentPlanned = ta.getRow(34).getCell(5).getStringCellValue();
		String TourAppointmentPlanned = ta.getRow(34).getCell(6).getStringCellValue();

		// ta.getRow(34).getCell(6).getLocalDateTimeCellValue();

		ds.idSendkeys("ctl00_ContentPlaceHolder3_txt_Tour_Agenda", TourAgendaPlanned);
		ds.idSendkeys("ctl00_ContentPlaceHolder3_Txt_bus_app", BusinessAppointmentPlanned);
		ds.idSendkeys("ctl00_ContentPlaceHolder3_txt_KRA", TourAppointmentPlanned);
		ds.idSendFile("ctl00_ContentPlaceHolder3_file_upload",
				System.getProperty("user.dir") + ("\\Travel_Data_Files\\Selenium Error Screenshots\\travel pic.jpeg"));

	}

	@Test(dependsOnMethods = "travel_Agenda_Details_Creation", priority = 5)
	public static void Save_Travel_Application() throws Exception {

		DriverSetup ds = new DriverSetup();
		ExcelFIleHandler ex= new ExcelFIleHandler();
		ds.ImpWait(5);
		Sheet emp= ex.TravelApplicationGetSheet("User_Details");

		ds.idClick("ctl00_ContentPlaceHolder3_btn_Add");
		Thread.sleep(2000);


		try {
			driver.switchTo().alert().getText();
			Assert.assertTrue(false);
		} catch (Exception e) {		}

		boolean clearVisible = false;
		boolean travelAppliationsPage = false;

		try {
			clearVisible = driver.findElement(By.id("ctl00_ContentPlaceHolder3_btnCancel")).isDisplayed();
		} catch (Exception e) {		}

		try {
			travelAppliationsPage = driver.findElement(By.id("ctl00_ContentPlaceHolder3_rptTravel_ctl00_lnkAppDate"))
					.isDisplayed();
		} catch (Exception e) {		}


		if (clearVisible) {

			ds.TakeScreenshot("Travel Application unable to save 1 ");

			ds.idClick("ctl00_ContentPlaceHolder3_tr_Other_Lbl");
			ds.TakeScreenshot("Travel Application unable to save 2 ");

			ds.idClick("ctl00_ContentPlaceHolder3_tr_advdetail_lbl");
			ds.TakeScreenshot("Travel Application unable to save 3 ");

		}

		if (travelAppliationsPage) {

			List<WebElement> ExistingtravelApplications = driver
					.findElements(By.xpath("//table[@id='tblrp']/tbody/tr/td[2]"));

			List<Integer> TravelIDsAfterCreation = new ArrayList<>();
			for (WebElement e : ExistingtravelApplications) {

				int travelIDs = Integer.valueOf(e.getText());
				TravelIDsAfterCreation.add(travelIDs);
				Collections.sort(TravelIDsAfterCreation);
			}

			if (TravelIDsAfterCreation == TravelIDs) {
				System.out.println("Travel Application not Created, Not showing the new Travel application record");
				Assert.assertTrue(false);
			} else {

				Set<Integer> set1 = TravelIDsAfterCreation.stream().collect(Collectors.toSet());
				Set<Integer> set2 = TravelIDs.stream().collect(Collectors.toSet());

				System.out.println(set1);
				System.out.println(set2);

				// Find elements in set1 that are not in set2 and vice versa
				List<Integer> newTravelCodes = set1.stream().filter(num -> !set2.contains(num))
						.collect(Collectors.toList());

				int NewTravelApplicationCode = newTravelCodes.get(0);
				System.out.println("Old applications: " + TravelIDs);
				System.out.println("new applications: " + TravelIDsAfterCreation);
				System.out.println("New Travel application is: " + NewTravelApplicationCode);

				emp.getRow(12).createCell(1).setCellValue(Integer.toString(NewTravelApplicationCode));
				ds.idClick("ctl00_user_image");
				ds.idClick("ctl00_btnSignOut");
				ex.TravelApplicationFileWrite();
				ex.TravelApplicationFileClose();

			}

		}

	}

}
