package ESS_Reimbursement;

import java.util.Date;
import java.util.HashMap;

import org.apache.poi.ss.usermodel.Sheet;
import org.testng.annotations.Test;

import Admin_Reimbursement_Module.Reimbursement_Admin_Configuration;
import BaseSetup.DriverSetup;
import CommonClasses.Reimbursement_Excel_FIle_Handler;

public class ESS_Reimbursement_Application {

	static String Test_Upload_File=System.getProperty("user.dir")+("\\Reimbursement_Files\\Test Upload Files\\Test Image.png");
	static	HashMap<String, Double> Reimbursement_Opening_Allocated_Amounts=new HashMap<>();
	static boolean Application_Created=false;

	@Test(priority = 1)
	public static void Reimbursement_Pre_Conditions() throws Exception {

		Reimbursement_Admin_Configuration.Admin_Login();
		Reimbursement_Admin_Configuration.LTA_Leave_Allocation();
		Reimbursement_Admin_Configuration.Admin_Logout();	
	}

	@Test(priority = 2)
	public static void Ess_User_Login() throws Exception {
		DriverSetup ds = new DriverSetup();
		Reimbursement_Excel_FIle_Handler rex= new Reimbursement_Excel_FIle_Handler();
		rex.Reimbursement_ApplicationFileOpen();
		Sheet Application_User_Details = rex.Reimbursement_ApplicationGetSheet("Application_User_Details");
		ds.ImpWait(4);

		String URL = Application_User_Details.getRow(0).getCell(1).getStringCellValue();
		String ApplicantLoginID = Application_User_Details.getRow(1).getCell(1).getStringCellValue();


		ds.getURL(URL);
		ds.idSendkeys("txtusename", ApplicantLoginID);
		ds.idSendkeys("txtpassword", "ultimatixh4m5#");
		ds.idClick("btnlogin");

		try {
			ds.idClick("ctl00_lbtnEss");
		} catch (Exception e) {		}
	}

	@Test(priority = 3)
	public static void Ess_Reimbursement_Application_Selection() throws Exception {
		DriverSetup ds = new DriverSetup();
		ds.ImpWait(4);


		ds.xClick("//a[@role='button']");
		ds.xClick("//span[normalize-space()='Claim']");
		ds.xClick("//span[normalize-space()='Reimbursement']");
		ds.xClick("//span[normalize-space()='Reimbursement Application']");
	}

	//@SuppressWarnings("unused")
	@Test(priority = 4)
	public static void Ess_Reimbursement_Application_Creation() throws Exception {
		DriverSetup ds = new DriverSetup();
		Reimbursement_Excel_FIle_Handler rex= new Reimbursement_Excel_FIle_Handler();
		rex.Reimbursement_ApplicationFileOpen();
		rex.Reimbursement_AdminFileOpen();
	//	Sheet Application_User_Details = rex.Reimbursement_ApplicationGetSheet("Application_User_Details");
		Sheet Reimbursement_Creation = rex.Reimbursement_AdminGetSheet("Reimbursement_Creation");
		Sheet Admin_Side_Details = rex.Reimbursement_AdminGetSheet("Admin_Side_Details");
		Sheet Reimbursement_Application = rex.Reimbursement_ApplicationGetSheet("Reimbursement_Application");
		Sheet Medical_General_Filling_Details= rex.Reimbursement_ApplicationGetSheet("Medical_General_Filling_Details");
		Sheet Application_User_Details= rex.Reimbursement_ApplicationGetSheet("Application_User_Details");
		ds.ImpWait(4);

		boolean pic=false;

		ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");
		// Application date Disabled validation
		boolean Application_Date_Enabled= ds.idEnabled("ctl00_ContentPlaceHolder2_lblApplicationDate");
		if(Application_Date_Enabled) {
			ds.makeRed("id", "ctl00_ContentPlaceHolder2_lblApplicationDate");
			ds.TakeScreenshotOnImage("Application date is showing in enable state, should be in Disable state in Reimbursement Application ESS ");
		}

		// Getting Allocated the Amounts to the users or not
		boolean Reimbursement_Opening_Allocate=Admin_Side_Details.getRow(14).getCell(1).getBooleanCellValue();
		if(Reimbursement_Opening_Allocate) {
			int totalAllocated=(int)Admin_Side_Details.getRow(15).getCell(1).getNumericCellValue();
			for(int a =1;a<=totalAllocated;a++) {
				String ReimNameInSheet=Admin_Side_Details.getRow(16+a).getCell(1).getStringCellValue();
				double Amount=Admin_Side_Details.getRow(16+a).getCell(2).getNumericCellValue();
				Reimbursement_Opening_Allocated_Amounts.put(ReimNameInSheet, Amount);
			}
		}



		// Getting all data for the application from the excel File
		String Reimbursement_Name=Reimbursement_Application.getRow(1).getCell(0).getStringCellValue().trim();
		boolean Tax_Free=Reimbursement_Application.getRow(1).getCell(1).getBooleanCellValue();
		int Taxable_Amount=(int)Reimbursement_Application.getRow(1).getCell(2).getNumericCellValue();
		//String Regime=Reimbursement_Application.getRow(1).getCell(3).getStringCellValue();  // Regime Not using
		String Application_Comment=Reimbursement_Application.getRow(1).getCell(4).getStringCellValue();
		String DefID="";
		boolean Display_Balance=false;
		boolean Allow_Negative_Balance=false;
		boolean AttachmentMandatory=false;
		boolean Hide_Age_Column=false;
		String ReimbursementGuidLines=null;

		{
			int Hide_Age_ColumnNum=(int) Admin_Side_Details.getRow(8).getCell(4).getNumericCellValue();
			if(Hide_Age_ColumnNum==1) {
				Hide_Age_Column=true;
			}
		}

		ds.idDropDownSelect("ctl00_ContentPlaceHolder2_ddl_type", Reimbursement_Name);
		if(Tax_Free) {
			ds.idClick("ctl00_ContentPlaceHolder2_chkTaxException");
		}
		Thread.sleep(1000);
		ds.idSendkeys("ctl00_ContentPlaceHolder2_TxtTaxable_Amount", Taxable_Amount);
		ds.idSendkeys("ctl00_ContentPlaceHolder2_txtReason", Application_Comment);

		String ActualGuidLines=ds.idGetText("ctl00_ContentPlaceHolder2_txtReimGuideline");


		ds.idClick("ctl00_ContentPlaceHolder2_ChkIs_Agree");

		// Getting the Reimbursement Settings Data
		int totalReims=(int)Reimbursement_Creation.getRow(0).getCell(1).getNumericCellValue();
		for(int a=1;a<=totalReims;a++) {
			String ReimName=Reimbursement_Creation.getRow(1).getCell(a).getStringCellValue();
			if(ReimName.equalsIgnoreCase(Reimbursement_Name)) {
				DefID=Reimbursement_Creation.getRow(6).getCell(a).getStringCellValue();
				Display_Balance=Reimbursement_Creation.getRow(17).getCell(a).getBooleanCellValue();
				AttachmentMandatory=Reimbursement_Creation.getRow(18).getCell(a).getBooleanCellValue();
				Allow_Negative_Balance=Reimbursement_Creation.getRow(19).getCell(a).getBooleanCellValue();
				ReimbursementGuidLines=Reimbursement_Creation.getRow(14).getCell(a).getStringCellValue();
				break;
			}
		}

		Reimbursement_Application.getRow(1).createCell(5).setCellValue(DefID);
		Reimbursement_Application.getRow(1).createCell(6).setCellValue(Display_Balance);
		Reimbursement_Application.getRow(1).createCell(7).setCellValue(AttachmentMandatory);
		Reimbursement_Application.getRow(1).createCell(8).setCellValue(Hide_Age_Column);
		Reimbursement_Application.getRow(1).createCell(9).setCellValue(ReimbursementGuidLines);


		if(ActualGuidLines.equalsIgnoreCase(ReimbursementGuidLines)) {
			ds.makeGreen("id", "ctl00_ContentPlaceHolder2_txtReimGuideline");
		}else{
			ds.makeRed("id", "ctl00_ContentPlaceHolder2_txtReimGuideline");
			System.out.println("Expected_GuidLines :"+ReimbursementGuidLines);
			System.out.println("ActualGuidLines :"+ActualGuidLines);
			ds.TakeScreenshotOnImage("Guidlines for "+Reimbursement_Name+" Was showing Wring ");
		}

		// Uploading the File
		try {
			ds.idSendFile("ctl00_ContentPlaceHolder2_file_up", Test_Upload_File);
			ds.idClick("ctl00_ContentPlaceHolder2_btnUpload1");
		} catch (Exception e) {		}


		// Display Balance validation
		if(Display_Balance) {

			String BalanceMessage=ds.XpGetText("//span[@id='ctl00_ContentPlaceHolder2_lbl_title']/ancestor::tbody[1]/tr[2]/td[1]");
			if(BalanceMessage.isBlank()) {

				int Reim_Type_ColumnNo=0;
				int Opening_ColumnNo=0;
				int Credit_ColumnNo=0;
				int Debit_ColumnNo=0;
				int Closing_ColumnNo=0;

				int TotalHeaders=ds.xTotalRecords("//table[@id='tblrp']/thead/tr/td");
				for(int a =1;a<=TotalHeaders;a++) {
					String HeaderName=ds.XpGetText("//table[@id='tblrp']/thead/tr/td["+a+"]");

					if(HeaderName.equalsIgnoreCase("Reim Type")) {
						Reim_Type_ColumnNo=a;
					}
					if(HeaderName.equalsIgnoreCase("Opening")) {
						Opening_ColumnNo=a;
					}
					if(HeaderName.equalsIgnoreCase("Credit")) {
						Credit_ColumnNo=a;
					}
					if(HeaderName.equalsIgnoreCase("Debit")) {
						Debit_ColumnNo=a;
					}
					if(HeaderName.equalsIgnoreCase("Closing")) {
						Closing_ColumnNo=a;
					}
				}

				// Storing the Details
				String Reim_Type=ds.XpGetText("//table[@id='tblrp']/tbody/tr[1]/td["+Reim_Type_ColumnNo+"]").trim();
				double Opening=Double.valueOf(ds.XpGetText("//table[@id='tblrp']/tbody/tr[1]/td["+Opening_ColumnNo+"]"));
				double Credit=Double.valueOf(ds.XpGetText("//table[@id='tblrp']/tbody/tr[1]/td["+Credit_ColumnNo+"]"));
				double Debit=Double.valueOf(ds.XpGetText("//table[@id='tblrp']/tbody/tr[1]/td["+Debit_ColumnNo+"]"));
				double Closing=Double.valueOf(ds.XpGetText("//table[@id='tblrp']/tbody/tr[1]/td["+Closing_ColumnNo+"]"));


				if(Reim_Type.equalsIgnoreCase(Reimbursement_Name)) {
					ds.makeGreen("xpath", ("//table[@id='tblrp']/tbody/tr[1]/td["+Reim_Type_ColumnNo+"]"));
					try {
						if(Reimbursement_Opening_Allocate) {
							double openingValue=Reimbursement_Opening_Allocated_Amounts.get(Reim_Type);
							if(openingValue==Opening) {
								ds.makeGreen("xpath", ("//table[@id='tblrp']/tbody/tr[1]/td["+Opening_ColumnNo+"]"));
							}else{
								ds.makeRed("xpath", ("//table[@id='tblrp']/tbody/tr[1]/td["+Opening_ColumnNo+"]"));
								pic=true;
							}
						}
					} catch (Exception e) {				}

				}else{
					ds.makeRed("xpath", ("//table[@id='tblrp']/tbody/tr[1]/td["+Reim_Type_ColumnNo+"]"));
					pic=true;
				}

				if(pic) {
					ds.TakeScreenshotOnImage("In ESS Allocation Amount was showing wrong for "+Reimbursement_Name +" IN Reimbursement Application");
					pic=false;
				}

				Reimbursement_Application.createRow(5);
				Reimbursement_Application.getRow(5).createCell(0).setCellValue(Reim_Type);
				Reimbursement_Application.getRow(5).createCell(1).setCellValue(Opening);
				Reimbursement_Application.getRow(5).createCell(2).setCellValue(Credit);
				Reimbursement_Application.getRow(5).createCell(3).setCellValue(Debit);
				Reimbursement_Application.getRow(5).createCell(4).setCellValue(Closing);
				rex.Reimbursement_ApplicationFileWrite();

			}
		}


		// Tax Free Selection application process

		if(Tax_Free) {

			if(DefID.equalsIgnoreCase("LTA")) {

				//				String[] validationMessages=ds.XpGetTexts("//div[@id='ctl00_ContentPlaceHolder2_pnlView']//table[@id='Table3']//td//span[@class='validator1']");
				//				System.out.println("Validation Messages are: "+validationMessages.toString());

				// travel modes data adding
				//String TableXpath="//div[@id='ctl00_ContentPlaceHolder2_pnlView']//table[@id='Table3']";
				String TableXpath="(//table[@id='Table3'])[1]";

				int TotalTravelTableHeaders=ds.xTotalRecords(TableXpath+"/thead/tr/td");

				int Travel_Date_ColumnNo=0;
				int From_Date_ColumnNo=0;
				int To_Date_ColumnNo=0;
				int From_Place_ColumnNo=0;
				int To_Place_ColumnNo=0;
				int Mode_ColumnNo=0;
				int Fare_ColumnNo=0;
				int Bill_Ticket_No_ColumnNo=0;
				int Bill_Ticket_Date_ColumnNo=0;
				int File_ColumnNo=0;
				int View_Leaves_ColumnNo=0;

				for(int a =1;a<=TotalTravelTableHeaders;a++) {
					String HeaderName=ds.XpGetText(TableXpath+"/thead/tr/td["+a+"]");

					if(HeaderName.equalsIgnoreCase("Travel Date")) {
						Travel_Date_ColumnNo=a;
					}
					if(HeaderName.equalsIgnoreCase("From Date")) {
						From_Date_ColumnNo=a;
					}
					if(HeaderName.equalsIgnoreCase("To Date")) {
						To_Date_ColumnNo=a;
					}
					if(HeaderName.equalsIgnoreCase("From Place")) {
						From_Place_ColumnNo=a;
					}
					if(HeaderName.equalsIgnoreCase("To Place")) {
						To_Place_ColumnNo=a;
					}
					if(HeaderName.equalsIgnoreCase("Mode")) {
						Mode_ColumnNo=a;
					}
					if(HeaderName.equalsIgnoreCase("Fare")) {
						Fare_ColumnNo=a;
					}
					if(HeaderName.equalsIgnoreCase("Bill/Ticket No.")) {
						Bill_Ticket_No_ColumnNo=a;
					}
					if(HeaderName.equalsIgnoreCase("Bill/Ticket Date")) {
						Bill_Ticket_Date_ColumnNo=a;
					}
					if(HeaderName.equalsIgnoreCase("File")) {
						File_ColumnNo=a;
					}
					if(HeaderName.equalsIgnoreCase("View")) {
						View_Leaves_ColumnNo=a;
					}

				}
				
				
				// validating the LTA Leave data was showing or not
				{
					String ExpleaveName=Admin_Side_Details.getRow(25).getCell(1).getStringCellValue();
					String ExpFromDate=ds.DateToString(Admin_Side_Details.getRow(26).getCell(1).getDateCellValue()).replace("/", "");
					String ExpToDate=ds.DateToString(Admin_Side_Details.getRow(27).getCell(1).getDateCellValue()).replace("/", "");
					boolean ExpLeaveStatus=Admin_Side_Details.getRow(29).getCell(1).getBooleanCellValue();
					
					Date ExpFromDatee=(Admin_Side_Details.getRow(26).getCell(1).getDateCellValue());
					Date ExpToDatee=(Admin_Side_Details.getRow(27).getCell(1).getDateCellValue());
					
					boolean LeaveFoundInTable=false;
					
					ds.xSendDate("(//table[@id='Table3'])[1]/tbody/tr[1]/td["+Travel_Date_ColumnNo+"]/input", ExpFromDatee);
					try {
						ds.acceptAlert();
					} catch (Exception e) {				}
					ds.xSendDate("(//table[@id='Table3'])[1]/tbody/tr[1]/td["+From_Date_ColumnNo+"]/input", ExpFromDatee);
					try {
						ds.acceptAlert();
					} catch (Exception e) {				}
					ds.xSendDate("(//table[@id='Table3'])[1]/tbody/tr[1]/td["+To_Date_ColumnNo+"]/input", ExpToDatee);
					try {
						ds.acceptAlert();
					} catch (Exception e) {				}
					
					ds.xClick("(//table[@id='Table3'])[1]/tbody/tr[1]/td["+View_Leaves_ColumnNo+"]//input");
					
					int total_Leaves=ds.xTotalRecords("(//table[@id='tblrp'])[2]/tbody/tr");
					Thread.sleep(1000);
					for(int z=1;z<=total_Leaves; z++) {
						
						String LeaveName=ds.XpGetText("(//table[@id='tblrp'])[2]/tbody/tr["+z+"]/td[1]");
						
						if(LeaveName.equalsIgnoreCase(ExpleaveName)) {
							LeaveFoundInTable=true;
							ds.makeGreen("x", "(//table[@id='tblrp'])[2]/tbody/tr["+z+"]/td[1]");
							
							String ActualFromDate=	ds.XpGetText("(//table[@id='tblrp'])[2]/tbody/tr["+z+"]/td[2]").replace("/", "");
							String ActualToDate=	ds.XpGetText("(//table[@id='tblrp'])[2]/tbody/tr["+z+"]/td[3]").replace("/", "");
							String ActualLeaveStatus=			ds.XpGetText("(//table[@id='tblrp'])[2]/tbody/tr["+z+"]/td[4]");
						
							// From Date validation
							if(ActualFromDate.equalsIgnoreCase(ExpFromDate)) {
								ds.makeGreen("x", ("(//table[@id='tblrp'])[2]/tbody/tr["+z+"]/td[2]"));
							}else{
								ds.makeRed("x", ("(//table[@id='tblrp'])[2]/tbody/tr["+z+"]/td[2]"));
							}
							
							// To Date validation
							if(ActualToDate.equalsIgnoreCase(ExpToDate)) {
								ds.makeGreen("x", ("(//table[@id='tblrp'])[2]/tbody/tr["+z+"]/td[3]"));
							}else{
								ds.makeRed("x", ("(//table[@id='tblrp'])[2]/tbody/tr["+z+"]/td[3]"));
							}
							
							// Leave Status validation
							if(ActualLeaveStatus.equalsIgnoreCase("A") && ExpLeaveStatus==true) {
								ds.makeGreen("x", ("(//table[@id='tblrp'])[2]/tbody/tr["+z+"]/td[4]"));
							}else{
								ds.makeRed("x", ("(//table[@id='tblrp'])[2]/tbody/tr["+z+"]/td[4]"));
							}						
						
						break;						
						}						
					}
					if(ExpLeaveStatus==true && LeaveFoundInTable==false) {
						ds.TakeScreenshotOnImage("LTA Leave Details was not Found ");
					}						
					ds.idClick("ctl00_ContentPlaceHolder2_btnClose");
				}
				
				
				

				// Mandatory fields Validation in Travel details table
				// Need to Write the code



				// Adding Travel Mode Details
				int Total_Travel_Recs=(int)Reimbursement_Application.getRow(7).getCell(1).getNumericCellValue();
				if(Total_Travel_Recs>10) {
					Total_Travel_Recs=10;
				}

				for(int i=1;i<=Total_Travel_Recs;i++) {

					int j=8+i;

					// Click on add record button if i>=2
					if(i>1) {
						ds.idClick("ctl00_ContentPlaceHolder2_btnAdd_Journey");
					}


					Date Travel_Date=Reimbursement_Application.getRow(j).getCell(0).getDateCellValue();
					Date From_Date=Reimbursement_Application.getRow(j).getCell(1).getDateCellValue();
					Date To_Date=Reimbursement_Application.getRow(j).getCell(2).getDateCellValue();
					String From_Place=Reimbursement_Application.getRow(j).getCell(3).getStringCellValue();
					String To_Place=Reimbursement_Application.getRow(j).getCell(4).getStringCellValue();
					String Mode=Reimbursement_Application.getRow(j).getCell(5).getStringCellValue();
					int Fare=(int)Reimbursement_Application.getRow(j).getCell(6).getNumericCellValue();
					String Bill_Ticket_No=Reimbursement_Application.getRow(j).getCell(7).getStringCellValue();
					Date Bill_Ticket_Date=Reimbursement_Application.getRow(j).getCell(8).getDateCellValue();

					Thread.sleep(500);
					ds.xSendDate(TableXpath+"/tbody/tr["+i+"]/td["+From_Date_ColumnNo+"]/input", From_Date);

					ds.xSendDate(TableXpath+"/tbody/tr["+i+"]/td["+To_Date_ColumnNo+"]/input", To_Date);
					try {
						String message=ds.GetAlertText();
						ds.acceptAlert();
						ds.makeRed("xpath", (TableXpath+"/tbody/tr["+i+"]/td["+To_Date_ColumnNo+"]/input"));
						if(i==1) {
							ds.TakeScreenshotOnImage("Showing the Alert After Filling the Todate, Message was '"+message+"' ");
							Thread.sleep(200);
						}

					} catch (Exception e) {	}
					ds.xSendDate(TableXpath+"/tbody/tr["+i+"]/td["+Travel_Date_ColumnNo+"]/input", Travel_Date);
					try {
						String message=ds.GetAlertText();
						ds.acceptAlert();
						ds.makeRed("xpath", (TableXpath+"/tbody/tr["+i+"]/td["+Travel_Date_ColumnNo+"]/input"));
						if(i==1) {
							ds.TakeScreenshotOnImage("Showing the Alert After Filling the Travel Date, Message was '"+message+"' From date is "+ds.DateToString(From_Date).replace("/", "")+"Todate is "+ds.DateToString(To_Date).replace("/", "")+" Travel Date is "+ds.DateToString(Travel_Date).replace("/", ""));
							//ds.TakeScreenshotOnImage("Showing the Alert After Filling the Travel Date, Message was '"+message+"' From date is "+ds.DateToString(From_Date)+" Todate is "+ds.DateToString(To_Date)+" Travel Date is "+ds.DateToString(Travel_Date));
							Thread.sleep(200);
						}
					}catch (Exception e) {

					}
					ds.xSendkeys(TableXpath+"/tbody/tr["+i+"]/td["+From_Place_ColumnNo+"]/input",From_Place );
					ds.xSendkeys(TableXpath+"/tbody/tr["+i+"]/td["+To_Place_ColumnNo+"]/input", To_Place);
					ds.xDropDownSelect(TableXpath+"/tbody/tr["+i+"]/td["+Mode_ColumnNo+"]/select", Mode);
					ds.xSendkeys(TableXpath+"/tbody/tr["+i+"]/td["+Fare_ColumnNo+"]/input[2]",Fare );
					ds.xSendkeys(TableXpath+"/tbody/tr["+i+"]/td["+Bill_Ticket_No_ColumnNo+"]/input",Bill_Ticket_No );
					ds.xSendDate(TableXpath+"/tbody/tr["+i+"]/td["+Bill_Ticket_Date_ColumnNo+"]/input",Bill_Ticket_Date );

					if(AttachmentMandatory) {
						ds.xSendFile(TableXpath+"/tbody/tr["+i+"]/td["+File_ColumnNo+"]//input[1]",Test_Upload_File );
						ds.xClick(TableXpath+"/tbody/tr["+i+"]/td["+File_ColumnNo+"]//input[3]");
					}

					boolean selection=ds.xpSelected(TableXpath+"/tbody/tr["+i+"]/td[1]/input[1]");
					if(!selection) {
						ds.xClick(TableXpath+"/tbody/tr["+i+"]/td[1]/input[1]");
					}

					if(i==Total_Travel_Recs) {
						ds.idSendkeys("ctl00_ContentPlaceHolder2_TxtTaxable_Amount", Taxable_Amount);
					}
				}

				// Validating the Member details
				boolean DependentDetailsAvailableInExcel=Application_User_Details.getRow(14).getCell(4).getBooleanCellValue();
				if(DependentDetailsAvailableInExcel) {
					ds.xClick("//input[@value='View']");
					String Emp_Name=Application_User_Details.getRow(4).getCell(0).getStringCellValue();
					int totalDeps=(int)Application_User_Details.getRow(14).getCell(3).getNumericCellValue();
					int totalDependentDetails=ds.xTotalRecords("//table[@id='ctl00_ContentPlaceHolder2_Table5']//table/tbody/tr");
					String xpathofDep="//table[@id='ctl00_ContentPlaceHolder2_Table5']//table";
					for(int depList=1;depList<=totalDependentDetails;depList++) {

						String DepenName=ds.XpGetText(xpathofDep+"/tbody/tr["+depList+"]/td[1]");
						String DepenRelation=ds.XpGetText(xpathofDep+"/tbody/tr["+depList+"]/td[2]");
						double DepenAge=Double.valueOf(ds.XpGetText(xpathofDep+"/tbody/tr["+depList+"]/td[3]"));

						if(depList==1 && DepenName.equalsIgnoreCase(Emp_Name) && DepenRelation.equalsIgnoreCase("Self")) {
							ds.makeGreen("xpath", (xpathofDep+"/tbody/tr["+depList+"]"));
						}

						// Validating Excel data Dependents
						for(int z=1;z<=totalDeps;z++) {
							String DepenNameEx=Application_User_Details.getRow(15+z).getCell(2).getStringCellValue();
							String DepenRelationEx=Application_User_Details.getRow(15+z).getCell(3).getStringCellValue();
							double DepenAgeEx=Application_User_Details.getRow(15+z).getCell(4).getNumericCellValue();

							if(DepenName.equalsIgnoreCase(DepenNameEx)) {
								ds.makeGreen("xpath", (xpathofDep+"/tbody/tr["+depList+"]/td[1]"));
								if(DepenRelationEx.equalsIgnoreCase(DepenRelation)) {
									ds.makeGreen("xpath",(xpathofDep+"/tbody/tr["+depList+"]/td[2]"));
									if(DepenAgeEx==DepenAge) {
										ds.makeGreen("xpath",(xpathofDep+"/tbody/tr["+depList+"]/td[3]"));
										break;
									}else{
										ds.makeRed("xpath",(xpathofDep+"/tbody/tr["+depList+"]/td[3]"));
										break;
									}
								}
							}
						}

					}
					ds.idClick("ctl00_ContentPlaceHolder2_ImageButton4");
				}



				// Adding the Travel Members Details

				//String DependentsTableXpath="//tr[@id='ctl00_ContentPlaceHolder2_TrDependent']//table[@id='Table3']";
				String DependentsTableXpath="(//table[@id='Table3'])[2]";

				int TotalDependentsTravelTableHeaders=ds.xTotalRecords(DependentsTableXpath+"/thead/tr[1]/td");

				int Name_ColumnNo=0;
				int Relationship_ColumnNo=0;
				int Age_ColumnNo=0;
				int Comment_ColumnNo=0;

				int b =0;
				for(b =1;b<=TotalDependentsTravelTableHeaders;b++) {

					String	HeaderName	=ds.XpGetText(DependentsTableXpath+"/thead/tr/td["+b+"]");

					if(HeaderName.equalsIgnoreCase("Name")) {
						Name_ColumnNo=b;
					}
					if(HeaderName.equalsIgnoreCase("Relationship")) {
						Relationship_ColumnNo=b;
					}
					if(HeaderName.equalsIgnoreCase("Age")) {
						Age_ColumnNo=b;
					}
					if(HeaderName.equalsIgnoreCase("Comment")) {
						Comment_ColumnNo=b;
					}

				}

				// Adding Travel Mode Details
				int Total_Travel_Persons_Recs=(int)Reimbursement_Application.getRow(21).getCell(1).getNumericCellValue();
				if(Total_Travel_Recs>10) {
					Total_Travel_Recs=10;
				}

				for(int i=1;i<=Total_Travel_Persons_Recs;i++) {

					int j=22+i;

					// Click on add record button if i>=2
					if(i>1) {
						ds.idClick("ctl00_ContentPlaceHolder2_btnAdd_Dep");
					}

					//Getting Travel Dependent Details
					String Name=Reimbursement_Application.getRow(j).getCell(0).getStringCellValue();
					String Relationship=Reimbursement_Application.getRow(j).getCell(1).getStringCellValue();
					int Age=(int)Reimbursement_Application.getRow(j).getCell(2).getNumericCellValue();
					String Comment=Reimbursement_Application.getRow(j).getCell(3).getStringCellValue();


					//adding in Web
					ds.xSendkeys(DependentsTableXpath+"/tbody/tr["+i+"]/td["+Name_ColumnNo+"]/input",Name );
					ds.xSendkeys(DependentsTableXpath+"/tbody/tr["+i+"]/td["+Relationship_ColumnNo+"]/input", Relationship);

					if(!Hide_Age_Column) {
						ds.xSendkeys(DependentsTableXpath+"/tbody/tr["+i+"]/td["+Age_ColumnNo+"]/input",Age );
					}
					ds.xSendkeys(DependentsTableXpath+"/tbody/tr["+i+"]/td["+Comment_ColumnNo+"]/input", Comment);

					boolean selection=ds.xpSelected(DependentsTableXpath+"/tbody/tr["+i+"]/td[1]/input[1]");
					if(!selection) {
						ds.xClick(DependentsTableXpath+"/tbody/tr["+i+"]/td[1]/input[1]");
					}

					if(i==Total_Travel_Persons_Recs) {
						ds.idSendkeys("ctl00_ContentPlaceHolder2_TxtTaxable_Amount", Taxable_Amount);
					}

				}

				ds.idClick("ctl00_ContentPlaceHolder2_btn_add");
			}


			//Medical Type Applications
			else if(DefID.equalsIgnoreCase("Medical")){

				// Adding the Medical Details
				String MedicalTableXpath="//tr[@id='ctl00_ContentPlaceHolder2_TrDependent']//table[@id='Table3']";

				int TotalMedicalTableHeaders=ds.xTotalRecords(MedicalTableXpath+"/thead/tr[1]/td");

				int Name_ColumnNo=0;
				int Relationship_ColumnNo=0;
				int Age_ColumnNo=0;
				int Bill_No_ColumnNo=0;
				int Bill_Date_ColumnNo=0;
				int Amount_ColumnNo=0;
				int Comment_ColumnNo=0;


				for(int b =1;b<=TotalMedicalTableHeaders;b++) {

					String	HeaderName	=ds.XpGetText(MedicalTableXpath+"/thead/tr/td["+b+"]");

					if(HeaderName.equalsIgnoreCase("Name")) {
						Name_ColumnNo=b;
					}
					if(HeaderName.equalsIgnoreCase("Relationship")) {
						Relationship_ColumnNo=b;
					}
					if(HeaderName.equalsIgnoreCase("Age")) {
						Age_ColumnNo=b;
					}
					if(HeaderName.equalsIgnoreCase("Bill No")) {
						Bill_No_ColumnNo=b;
					}
					if(HeaderName.equalsIgnoreCase("Bill Date")) {
						Bill_Date_ColumnNo=b;
					}
					if(HeaderName.equalsIgnoreCase("Amount")) {
						Amount_ColumnNo=b;
					}
					if(HeaderName.equalsIgnoreCase("Comment")) {
						Comment_ColumnNo=b;
					}

				}

				// Adding Travel Mode Details
				int Total_Medical_Persons_Recs=(int)Medical_General_Filling_Details.getRow(14).getCell(1).getNumericCellValue();
				if(Total_Medical_Persons_Recs>10) {
					Total_Medical_Persons_Recs=10;
				}

				for(int i=1;i<=Total_Medical_Persons_Recs;i++) {

					int j=15+i;

					// Click on add record button if i>=2
					if(i>1) {
						ds.idClick("ctl00_ContentPlaceHolder2_btnAdd_Dep");
					}

					//Getting Travel Dependent Details
					String Name=Medical_General_Filling_Details.getRow(j).getCell(0).getStringCellValue();
					String Relationship=Medical_General_Filling_Details.getRow(j).getCell(1).getStringCellValue();
					int Age=(int)Medical_General_Filling_Details.getRow(j).getCell(2).getNumericCellValue();
					String Bill_No=Medical_General_Filling_Details.getRow(j).getCell(3).getStringCellValue();
					Date Bill_Date=Medical_General_Filling_Details.getRow(j).getCell(4).getDateCellValue();
					int Amount=(int)Medical_General_Filling_Details.getRow(j).getCell(5).getNumericCellValue();
					String Comment=Medical_General_Filling_Details.getRow(j).getCell(6).getStringCellValue();


					//adding in Web
					ds.xSendkeys(MedicalTableXpath+"/tbody/tr["+i+"]/td["+Name_ColumnNo+"]/input",Name );
					ds.xSendkeys(MedicalTableXpath+"/tbody/tr["+i+"]/td["+Relationship_ColumnNo+"]/input", Relationship);
					if(!Hide_Age_Column) {
						ds.xSendkeys(MedicalTableXpath+"/tbody/tr["+i+"]/td["+Age_ColumnNo+"]/input",Age );
					}
					ds.xSendkeys(MedicalTableXpath+"/tbody/tr["+i+"]/td["+Bill_No_ColumnNo+"]/input", Bill_No);

					ds.xSendDate(MedicalTableXpath+"/tbody/tr["+i+"]/td["+Bill_Date_ColumnNo+"]/input", Bill_Date);
					ds.xSendkeys(MedicalTableXpath+"/tbody/tr["+i+"]/td["+Amount_ColumnNo+"]/input", Amount);
					Thread.sleep(500);
					ds.xSendkeys(MedicalTableXpath+"/tbody/tr["+i+"]/td["+Comment_ColumnNo+"]/input", Comment);

					boolean selection=ds.xpSelected(MedicalTableXpath+"/tbody/tr["+i+"]/td[1]/input[1]");
					if(!selection) {
						ds.xClick(MedicalTableXpath+"/tbody/tr["+i+"]/td[1]/input[1]");
					}

					if(i==Total_Medical_Persons_Recs) {
						ds.idSendkeys("ctl00_ContentPlaceHolder2_TxtTaxable_Amount", Taxable_Amount);
					}
				}
				ds.idClick("ctl00_ContentPlaceHolder2_btn_add");
			}
			// Normal Reimbursement Application
			else {


				// Adding the normal reimbursement Details
				String NonTableXpath="//tr[@id='ctl00_ContentPlaceHolder2_TrOther']//table[@id='Table3']";

				int TotalGeneralTableHeaders=ds.xTotalRecords(NonTableXpath+"/thead/tr[1]/td");

				int Date_ColumnNo=0;
				int Bill_No_ColumnNo=0;
				int Description_ColumnNo=0;
				int Remarks_ColumnNo=0;
				int Amount_ColumnNo=0;


				for(int b =1;b<=TotalGeneralTableHeaders;b++) {

					String	HeaderName	=ds.XpGetText(NonTableXpath+"/thead/tr/td["+b+"]");

					if(HeaderName.equalsIgnoreCase("Date")) {
						Date_ColumnNo=b;
					}
					if(HeaderName.equalsIgnoreCase("Bill No")) {
						Bill_No_ColumnNo=b;
					}
					if(HeaderName.equalsIgnoreCase("Description")) {
						Description_ColumnNo=b;
					}
					if(HeaderName.equalsIgnoreCase("Remarks")) {
						Remarks_ColumnNo=b;
					}
					if(HeaderName.equalsIgnoreCase("Amount")) {
						Amount_ColumnNo=b;
					}


				}

				// Adding Details
				int Total_Filling_Recs=(int)Medical_General_Filling_Details.getRow(0).getCell(1).getNumericCellValue();
				if(Total_Filling_Recs>10) {
					Total_Filling_Recs=10;
				}

				for(int i=1;i<=Total_Filling_Recs;i++) {
					int j=1+i;
					// Click on add record button if i>=2
					if(i>1) {
						ds.idClick("ctl00_ContentPlaceHolder2_btnAdd_Row");
					}

					//Getting Travel Dependent Details
					Date date=Medical_General_Filling_Details.getRow(j).getCell(0).getDateCellValue();
					String Bill_No=Medical_General_Filling_Details.getRow(j).getCell(1).getStringCellValue();
					String Description=Medical_General_Filling_Details.getRow(j).getCell(2).getStringCellValue();
					String Remarks=Medical_General_Filling_Details.getRow(j).getCell(3).getStringCellValue();
					int Amount=(int)Medical_General_Filling_Details.getRow(j).getCell(4).getNumericCellValue();

					//adding in Web
					ds.xSendDate(NonTableXpath+"/tbody/tr["+i+"]/td["+Date_ColumnNo+"]/input",date );
					ds.xSendkeys(NonTableXpath+"/tbody/tr["+i+"]/td["+Bill_No_ColumnNo+"]/input", Bill_No);
					ds.xSendkeys(NonTableXpath+"/tbody/tr["+i+"]/td["+Description_ColumnNo+"]/input", Description);
					ds.xSendkeys(NonTableXpath+"/tbody/tr["+i+"]/td["+Remarks_ColumnNo+"]/input",Remarks );
					ds.xSendkeys(NonTableXpath+"/tbody/tr["+i+"]/td["+Amount_ColumnNo+"]/input", Amount);


					boolean selection=ds.xpSelected(NonTableXpath+"/tbody/tr["+i+"]/td[1]/input[1]");
					if(!selection) {
						ds.xClick(NonTableXpath+"/tbody/tr["+i+"]/td[1]/input[1]");
					}

					if(i==Total_Filling_Recs) {
						ds.idClick("ctl00_ContentPlaceHolder2_rpOtherClaim_ctl00_chkselectall");
						ds.idSendkeys("ctl00_ContentPlaceHolder2_TxtTaxable_Amount", Taxable_Amount);
					}
				}
				ds.idClick("ctl00_ContentPlaceHolder2_btn_add");
			}
		}

		String Message=ds.XpGetText("//h2[@id='swal2-title']");
		if(Message.contains("successfully")){
			ds.xClick("//button[normalize-space()='OK']");
			Application_Created=true;
		}

	}

	@Test(priority =5)
	public static void Ess_Created_Reimbursement_Application_Validation_And_Saving() throws Exception {
		DriverSetup ds = new DriverSetup();
		Reimbursement_Excel_FIle_Handler rex= new Reimbursement_Excel_FIle_Handler();
		rex.Reimbursement_ApplicationFileOpen();
		rex.Reimbursement_AdminFileOpen();

		Sheet Admin_Side_Details = rex.Reimbursement_AdminGetSheet("Admin_Side_Details");
		Sheet Reimbursement_Creation = rex.Reimbursement_AdminGetSheet("Reimbursement_Creation");
		Sheet Application_User_Details = rex.Reimbursement_ApplicationGetSheet("Application_User_Details");
		Sheet Reimbursement_Application = rex.Reimbursement_ApplicationGetSheet("Reimbursement_Application");
		Sheet Medical_General_Filling_Details= rex.Reimbursement_ApplicationGetSheet("Medical_General_Filling_Details");
		Sheet Saved_Reimbursement_Application= rex.Reimbursement_ApplicationGetSheet("Saved_Reimbursement_Application");

		ds.ImpWait(4);
		boolean pic=false;


		if(Application_Created) {

			String ReimbursementName= Reimbursement_Application.getRow(1).getCell(0).getStringCellValue().trim();
			String ApplicationDate=ds.DateToString(Application_User_Details.getRow(2).getCell(1).getDateCellValue());

			int TotalTableRows=ds.xTotalRecords("//table[@id='tblrp1']/tbody/tr");
			int TotalHeaders=ds.xTotalRecords("//table[@id='tblrp1']/thead/tr[1]/td");

			int Employee_Name_ColumnNo= 0;
			int Reim_Claim_Name_ColumnNo= 0;
			int Application_Date_ColumnNo= 0;


			for(int a =1;a<=TotalHeaders;a++) {
				String HeaderName=ds.XpGetText("//table[@id='tblrp1']/thead/tr/td["+a+"]");

				if(HeaderName.equalsIgnoreCase("Employee Name")) {
					Employee_Name_ColumnNo=a;
				}
				if(HeaderName.equalsIgnoreCase("Reim-Claim Name")) {
					Reim_Claim_Name_ColumnNo=a;
				}
				if(HeaderName.equalsIgnoreCase("Application Date")) {
					Application_Date_ColumnNo=a;
				}

			}



			for(int a =1;a<=TotalTableRows;a++) {
				String ReimNameinTable=ds.XpGetText("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Reim_Claim_Name_ColumnNo+"]");
				if(ReimNameinTable.equalsIgnoreCase(ReimbursementName)) {
					String dateInTable=ds.XpGetText("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Application_Date_ColumnNo+"]");
					if(dateInTable.equalsIgnoreCase(ApplicationDate)) {
						ds.xClick("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Employee_Name_ColumnNo+"]/a");
						break;
					}
				}
			}

			// Verification of the Application
			String Actual_Claim_Type=ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddl_type");
			boolean Actual_Tax_Free=ds.idSeleced("ctl00_ContentPlaceHolder2_chkTaxException");
			int Actual_Tax_Free_Amount=0;
			int Actual_Remain_Tax_Free_Amount=0;
			if(Actual_Tax_Free) {
				Actual_Tax_Free_Amount= Integer.valueOf(ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txt_amount","value"));
				Actual_Remain_Tax_Free_Amount= Integer.valueOf(ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txt_total","value"));
			}
			int Actual_Taxable_Amount= Integer.valueOf(ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_TxtTaxable_Amount","value"));
			int Actual_Total_Amount= Integer.valueOf(ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_TxtTotalAmount","value"));
			String Actual_Financial_Year=ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlFY");
			String Actual_Comment = ds.idGetText("ctl00_ContentPlaceHolder2_txtReason");

			//Storing The Actual
			Saved_Reimbursement_Application.createRow(1);
			Saved_Reimbursement_Application.getRow(1).createCell(0).setCellValue(Actual_Claim_Type);
			Saved_Reimbursement_Application.getRow(1).createCell(1).setCellValue(Actual_Tax_Free);
			Saved_Reimbursement_Application.getRow(1).createCell(2).setCellValue(Actual_Tax_Free_Amount);
			Saved_Reimbursement_Application.getRow(1).createCell(3).setCellValue(Actual_Remain_Tax_Free_Amount);
			Saved_Reimbursement_Application.getRow(1).createCell(4).setCellValue(Actual_Taxable_Amount);
			Saved_Reimbursement_Application.getRow(1).createCell(5).setCellValue(Actual_Total_Amount);
			Saved_Reimbursement_Application.getRow(1).createCell(6).setCellValue(Actual_Financial_Year);
			Saved_Reimbursement_Application.getRow(1).createCell(7).setCellValue(Actual_Comment);



			//Data in Excel For Comparison
			String Expected_Claim_Type=Reimbursement_Application.getRow(1).getCell(0).getStringCellValue();
			boolean Expected_Tax_Free=Reimbursement_Application.getRow(1).getCell(1).getBooleanCellValue();

			String Expected_Comment =Reimbursement_Application.getRow(1).getCell(4).getStringCellValue();

			// Comparison
			if(Expected_Claim_Type.equalsIgnoreCase(Actual_Claim_Type)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder2_ddl_type");
			}
			else{
				ds.makeRed("id", "ctl00_ContentPlaceHolder2_ddl_type");
				pic=true;
			}


			if(Expected_Tax_Free==Actual_Tax_Free) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder2_chkTaxException");
			}
			else{
				ds.makeRed("id", "ctl00_ContentPlaceHolder2_chkTaxException");
				pic=true;
			}

//			int Expected_Total_Amount= (int)Reimbursement_Application.getRow(1).getCell(2).getNumericCellValue();
//			if(Expected_Total_Amount==Actual_Total_Amount) {
//				ds.makeGreen("id", "ctl00_ContentPlaceHolder2_TxtTotalAmount");
//			}
//			else{
//				ds.makeRed("id", "ctl00_ContentPlaceHolder2_TxtTotalAmount");
//				pic=true;
//			}


			if(Expected_Comment.equalsIgnoreCase(Actual_Comment)) {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder2_txtReason");
			}
			else{
				ds.makeRed("id", "ctl00_ContentPlaceHolder2_txtReason");
				pic=true;
			}

			if(pic) {
				ds.TakeScreenshotOnImage("Reimbursement details was not matching with Expected Values ");
				pic=false;
			}

			// Getting Application Configurations details
			String DefID="";
			boolean Display_Balance=false;
			boolean AttachmentMandatory=false;
			boolean Hide_Age_Column=false;

			int totalReims=(int)Reimbursement_Creation.getRow(0).getCell(1).getNumericCellValue();
			for(int a=1;a<=totalReims;a++) {
				String ReimName=Reimbursement_Creation.getRow(1).getCell(a).getStringCellValue();
				if(ReimName.equalsIgnoreCase(Actual_Claim_Type)) {
					DefID=Reimbursement_Creation.getRow(6).getCell(a).getStringCellValue();
					Display_Balance=Reimbursement_Creation.getRow(17).getCell(a).getBooleanCellValue();
					AttachmentMandatory=Reimbursement_Creation.getRow(18).getCell(a).getBooleanCellValue();
					break;
				}
			}


			// Display Balance validation
			if(Display_Balance) {
				boolean Reimbursement_Opening_Allocate=Admin_Side_Details.getRow(14).getCell(1).getBooleanCellValue();
				String BalanceMessage=ds.XpGetText("//span[@id='ctl00_ContentPlaceHolder2_lbl_title']/ancestor::tbody[1]/tr[2]/td[1]");
				if(BalanceMessage.isBlank()) {

					int Reim_Type_ColumnNo=0;
					int Opening_ColumnNo=0;
					int Credit_ColumnNo=0;
					int Debit_ColumnNo=0;
					int Closing_ColumnNo=0;

					int TotalHeadersOfDisplayBalance=ds.xTotalRecords("//table[@id='tblrp']/thead/tr/td");
					for(int a =1;a<=TotalHeadersOfDisplayBalance;a++) {
						String HeaderName=null;

						try {
							HeaderName=ds.XpGetText("//table[@id='tblrp']/thead/tr/td["+a+"]");
						} catch (Exception e) {
							break;
						}


						if(HeaderName.equalsIgnoreCase("Reim Type")) {
							Reim_Type_ColumnNo=a;
						}
						if(HeaderName.equalsIgnoreCase("Opening")) {
							Opening_ColumnNo=a;
						}
						if(HeaderName.equalsIgnoreCase("Credit")) {
							Credit_ColumnNo=a;
						}
						if(HeaderName.equalsIgnoreCase("Debit")) {
							Debit_ColumnNo=a;
						}
						if(HeaderName.equalsIgnoreCase("Closing")) {
							Closing_ColumnNo=a;
						}
					}

					// Storing the Details
					String Actual_Reim_Type=ds.XpGetText("//table[@id='tblrp']/tbody/tr[1]/td["+Reim_Type_ColumnNo+"]").trim();
					double Actual_Opening=Double.valueOf(ds.XpGetText("//table[@id='tblrp']/tbody/tr[1]/td["+Opening_ColumnNo+"]"));
					double Actual_Credit=Double.valueOf(ds.XpGetText("//table[@id='tblrp']/tbody/tr[1]/td["+Credit_ColumnNo+"]"));
					double Actual_Debit=Double.valueOf(ds.XpGetText("//table[@id='tblrp']/tbody/tr[1]/td["+Debit_ColumnNo+"]"));
					double Actual_Closing=Double.valueOf(ds.XpGetText("//table[@id='tblrp']/tbody/tr[1]/td["+Closing_ColumnNo+"]"));


					if(Actual_Reim_Type.equalsIgnoreCase(ReimbursementName)) {
						ds.makeGreen("xpath", ("//table[@id='tblrp']/tbody/tr[1]/td["+Reim_Type_ColumnNo+"]"));

						if(Reimbursement_Opening_Allocate) {
							double Expected_Opening=Reimbursement_Application.getRow(5).getCell(1).getNumericCellValue();
							double Expected_Credit=Reimbursement_Application.getRow(5).getCell(2).getNumericCellValue();
							double Expected_Debit=Reimbursement_Application.getRow(5).getCell(3).getNumericCellValue();
							double Expected_Closing=Reimbursement_Application.getRow(5).getCell(4).getNumericCellValue();



							// Opening balance Validation
							if(Expected_Opening==Actual_Opening) {
								ds.makeGreen("xpath", ("//table[@id='tblrp']/tbody/tr[1]/td["+Opening_ColumnNo+"]"));
							}else{
								ds.makeRed("xpath", ("//table[@id='tblrp']/tbody/tr[1]/td["+Opening_ColumnNo+"]"));
								pic=true;
							}

							// Credit balance Validation
							if(Expected_Credit==Actual_Credit) {
								ds.makeGreen("xpath", ("//table[@id='tblrp']/tbody/tr[1]/td["+Credit_ColumnNo+"]"));
							}else{
								ds.makeRed("xpath", ("//table[@id='tblrp']/tbody/tr[1]/td["+Credit_ColumnNo+"]"));
								pic=true;
							}

							// Debt balance Validation
							if(Expected_Debit==Actual_Debit) {
								ds.makeGreen("xpath", ("//table[@id='tblrp']/tbody/tr[1]/td["+Debit_ColumnNo+"]"));
							}else{
								ds.makeRed("xpath", ("//table[@id='tblrp']/tbody/tr[1]/td["+Debit_ColumnNo+"]"));
								pic=true;
							}
							// Closing balance Validation
							if(Expected_Closing==Actual_Closing) {
								ds.makeGreen("xpath", ("//table[@id='tblrp']/tbody/tr[1]/td["+Closing_ColumnNo+"]"));
							}else{
								ds.makeRed("xpath", ("//table[@id='tblrp']/tbody/tr[1]/td["+Closing_ColumnNo+"]"));
								pic=true;
							}
						}
					}else{
						ds.makeRed("xpath", ("//table[@id='tblrp']/tbody/tr[1]/td["+Reim_Type_ColumnNo+"]"));
						pic=true;
					}

					if(pic) {
						ds.TakeScreenshotOnImage("After saving the application the display Amount was showing wrong for "+ReimbursementName +" IN Reimbursement Application");
						pic=false;
					}

					Saved_Reimbursement_Application.createRow(5);
					Saved_Reimbursement_Application.getRow(5).createCell(0).setCellValue(Actual_Reim_Type);
					Saved_Reimbursement_Application.getRow(5).createCell(1).setCellValue(Actual_Opening);
					Saved_Reimbursement_Application.getRow(5).createCell(2).setCellValue(Actual_Credit);
					Saved_Reimbursement_Application.getRow(5).createCell(3).setCellValue(Actual_Debit);
					Saved_Reimbursement_Application.getRow(5).createCell(4).setCellValue(Actual_Closing);
					rex.Reimbursement_ApplicationFileWrite();

				}
			}


			///Getting the User filled data If it is tax free option is selected
			if(Actual_Tax_Free) {


				if(DefID.equalsIgnoreCase("LTA")) {

					{
						String TravelTableXpath="//div[@id='ctl00_ContentPlaceHolder2_pnlView']//table[@id='Table3']";

						int TotalTravelTableHeaders=ds.xTotalRecords(TravelTableXpath+"/thead/tr/td");

						int Travel_Date_ColumnNo=0;
						int From_Date_ColumnNo=0;
						int To_Date_ColumnNo=0;
						int From_Place_ColumnNo=0;
						int To_Place_ColumnNo=0;
						int Mode_ColumnNo=0;
						int Fare_ColumnNo=0;
						int Bill_Ticket_No_ColumnNo=0;
						int Bill_Ticket_Date_ColumnNo=0;
						int File_ColumnNo=0;

						for(int a =1;a<=TotalTravelTableHeaders;a++) {
							String HeaderName=ds.XpGetText(TravelTableXpath+"/thead/tr/td["+a+"]");

							if(HeaderName.equalsIgnoreCase("Travel Date")) {
								Travel_Date_ColumnNo=a;
							}
							if(HeaderName.equalsIgnoreCase("From Date")) {
								From_Date_ColumnNo=a;
							}
							if(HeaderName.equalsIgnoreCase("To Date")) {
								To_Date_ColumnNo=a;
							}
							if(HeaderName.equalsIgnoreCase("From Place")) {
								From_Place_ColumnNo=a;
							}
							if(HeaderName.equalsIgnoreCase("To Place")) {
								To_Place_ColumnNo=a;
							}
							if(HeaderName.equalsIgnoreCase("Mode")) {
								Mode_ColumnNo=a;
							}
							if(HeaderName.equalsIgnoreCase("Fare")) {
								Fare_ColumnNo=a;
							}
							if(HeaderName.equalsIgnoreCase("Bill/Ticket No.")) {
								Bill_Ticket_No_ColumnNo=a;
							}
							if(HeaderName.equalsIgnoreCase("Bill/Ticket Date")) {
								Bill_Ticket_Date_ColumnNo=a;
							}
							if(HeaderName.equalsIgnoreCase("File")) {
								File_ColumnNo=a;
							}

						}

						// Adding Travel Mode Details
						int Total_Travel_Recs=ds.xTotalRecords(TravelTableXpath+"/tbody/tr");
						if(Total_Travel_Recs>10) {
							Total_Travel_Recs=10;
						}
						pic=false;
						for(int i=1;i<=Total_Travel_Recs;i++) {
							int j=8+i;

							// Expected values
							String Expected_Travel_Date=ds.DateToString(Reimbursement_Application.getRow(j).getCell(0).getDateCellValue());
							String Expected_From_Date=ds.DateToString(Reimbursement_Application.getRow(j).getCell(1).getDateCellValue());
							String Expected_To_Date=ds.DateToString(Reimbursement_Application.getRow(j).getCell(2).getDateCellValue());
							String Expected_From_Place=Reimbursement_Application.getRow(j).getCell(3).getStringCellValue();
							String Expected_To_Place=Reimbursement_Application.getRow(j).getCell(4).getStringCellValue();
							String Expected_Mode=Reimbursement_Application.getRow(j).getCell(5).getStringCellValue();
							int Expected_Fare=(int)Reimbursement_Application.getRow(j).getCell(6).getNumericCellValue();
							String Expected_Bill_Ticket_No=Reimbursement_Application.getRow(j).getCell(7).getStringCellValue();
							String Expected_Bill_Ticket_Date=ds.DateToString(Reimbursement_Application.getRow(j).getCell(8).getDateCellValue());

							Thread.sleep(500);

							// Actual values
							String Actual_Travel_Date=ds.XpGetAttriVal((TravelTableXpath+"/tbody/tr["+i+"]/td["+Travel_Date_ColumnNo+"]/input")	,"value");
							String Actual_From_Date=ds.XpGetAttriVal((TravelTableXpath+"/tbody/tr["+i+"]/td["+From_Date_ColumnNo+"]/input"),"value");
							String Actual_To_Date=ds.XpGetAttriVal((TravelTableXpath+"/tbody/tr["+i+"]/td["+To_Date_ColumnNo+"]/input"),"value");
							String Actual_From_Place=ds.XpGetAttriVal((TravelTableXpath+"/tbody/tr["+i+"]/td["+From_Place_ColumnNo+"]/input"),"value");
							String Actual_To_Place=ds.XpGetAttriVal((TravelTableXpath+"/tbody/tr["+i+"]/td["+To_Place_ColumnNo+"]/input"),"value");
							String Actual_Mode=ds.xGetDrpSelectedOption(TravelTableXpath+"/tbody/tr["+i+"]/td["+Mode_ColumnNo+"]/select");
							double Actual_Fare=Double.valueOf(ds.XpGetAttriVal((TravelTableXpath+"/tbody/tr["+i+"]/td["+Fare_ColumnNo+"]/input[2]"),"value"));
							String Actual_Bill_Ticket_No=ds.XpGetAttriVal((TravelTableXpath+"/tbody/tr["+i+"]/td["+Bill_Ticket_No_ColumnNo+"]/input"),"value");
							String Actual_Bill_Ticket_Date=ds.XpGetAttriVal((TravelTableXpath+"/tbody/tr["+i+"]/td["+Bill_Ticket_Date_ColumnNo+"]/input"),"value");


							// Storing the data
							Saved_Reimbursement_Application.getRow(7).createCell(1).setCellValue(i);
							Saved_Reimbursement_Application.createRow(j);
							Saved_Reimbursement_Application.getRow(j).createCell(0).setCellValue(Actual_Travel_Date);
							Saved_Reimbursement_Application.getRow(j).createCell(1).setCellValue(Actual_From_Date);
							Saved_Reimbursement_Application.getRow(j).createCell(2).setCellValue(Actual_To_Date);
							Saved_Reimbursement_Application.getRow(j).createCell(3).setCellValue(Actual_From_Place);
							Saved_Reimbursement_Application.getRow(j).createCell(4).setCellValue(Actual_To_Place);
							Saved_Reimbursement_Application.getRow(j).createCell(5).setCellValue(Actual_Mode);
							Saved_Reimbursement_Application.getRow(j).createCell(6).setCellValue(Actual_Fare);
							Saved_Reimbursement_Application.getRow(j).createCell(7).setCellValue(Actual_Bill_Ticket_No);
							Saved_Reimbursement_Application.getRow(j).createCell(8).setCellValue(Actual_Bill_Ticket_Date);



							// Comparison of travel table data

							if(Expected_Travel_Date.equalsIgnoreCase(Actual_Travel_Date)) {
								ds.makeGreen("xpath",(TravelTableXpath+"/tbody/tr["+i+"]/td["+Travel_Date_ColumnNo+"]/input") );
							}else{
								ds.makeRed("xpath", (TravelTableXpath+"/tbody/tr["+i+"]/td["+Travel_Date_ColumnNo+"]/input"));
								pic=true;
							}


							if(Expected_From_Date.equalsIgnoreCase(Actual_From_Date)) {
								ds.makeGreen("xpath",(TravelTableXpath+"/tbody/tr["+i+"]/td["+From_Date_ColumnNo+"]/input") );
							}else{
								ds.makeRed("xpath",(TravelTableXpath+"/tbody/tr["+i+"]/td["+From_Date_ColumnNo+"]/input") );
								pic=true;
							}


							if(Expected_To_Date.equalsIgnoreCase(Actual_To_Date)) {
								ds.makeGreen("xpath", (TravelTableXpath+"/tbody/tr["+i+"]/td["+To_Date_ColumnNo+"]/input"));
							}else{
								ds.makeRed("xpath", (TravelTableXpath+"/tbody/tr["+i+"]/td["+To_Date_ColumnNo+"]/input"));
								pic=true;
							}


							if(Expected_From_Place.equalsIgnoreCase(Actual_From_Place)) {
								ds.makeGreen("xpath",(TravelTableXpath+"/tbody/tr["+i+"]/td["+From_Place_ColumnNo+"]/input") );
							}else{
								ds.makeRed("xpath",(TravelTableXpath+"/tbody/tr["+i+"]/td["+From_Place_ColumnNo+"]/input") );
								pic=true;
							}


							if(Expected_To_Place.equalsIgnoreCase(Actual_To_Place)) {
								ds.makeGreen("xpath", (TravelTableXpath+"/tbody/tr["+i+"]/td["+To_Place_ColumnNo+"]/input"));
							}else{
								ds.makeRed("xpath", (TravelTableXpath+"/tbody/tr["+i+"]/td["+To_Place_ColumnNo+"]/input"));
								pic=true;
							}


							if(Expected_Mode.equalsIgnoreCase(Actual_Mode)) {
								ds.makeGreen("xpath", (TravelTableXpath+"/tbody/tr["+i+"]/td["+Mode_ColumnNo+"]/select"));
							}else{
								ds.makeRed("xpath", (TravelTableXpath+"/tbody/tr["+i+"]/td["+Mode_ColumnNo+"]/select"));
								pic=true;
							}


							if(Expected_Fare==(Actual_Fare)) {
								ds.makeGreen("xpath",(TravelTableXpath+"/tbody/tr["+i+"]/td["+Fare_ColumnNo+"]/input[2]") );
							}else{
								ds.makeRed("xpath", (TravelTableXpath+"/tbody/tr["+i+"]/td["+Fare_ColumnNo+"]/input[2]"));
								pic=true;
							}


							if(Expected_Bill_Ticket_No.equalsIgnoreCase(Actual_Bill_Ticket_No)) {
								ds.makeGreen("xpath", (TravelTableXpath+"/tbody/tr["+i+"]/td["+Bill_Ticket_No_ColumnNo+"]/input"));
							}else{
								ds.makeRed("xpath", (TravelTableXpath+"/tbody/tr["+i+"]/td["+Bill_Ticket_No_ColumnNo+"]/input"));
								pic=true;
							}


							if(Expected_Bill_Ticket_Date.equalsIgnoreCase(Actual_Bill_Ticket_Date)) {
								ds.makeGreen("xpath", (TravelTableXpath+"/tbody/tr["+i+"]/td["+Bill_Ticket_Date_ColumnNo+"]/input"));
							}else{
								ds.makeRed("xpath", (TravelTableXpath+"/tbody/tr["+i+"]/td["+Bill_Ticket_Date_ColumnNo+"]/input"));
								pic=true;
							}


							if(AttachmentMandatory) {
								ds.makeGreen("xpath", (TravelTableXpath+"/tbody/tr["+i+"]/td["+File_ColumnNo+"]"));
							}

							if(pic) {
								ds.TakeScreenshotOnImage("Reimbursement travel details was not matching with Expected Values ");
								pic=false;
							}
						}
					}

					// Persons Details data
					{

						String DependentsTableXpath="//tr[@id='ctl00_ContentPlaceHolder2_TrDependent']//table[@id='Table3']";

						int TotalDependentsTravelTableHeaders=ds.xTotalRecords(DependentsTableXpath+"/thead/tr[1]/td");

						int Name_ColumnNo=0;
						int Relationship_ColumnNo=0;
						int Age_ColumnNo=0;
						int CommentInDep_ColumnNo=0;

						int b =0;
						for(b =1;b<=TotalDependentsTravelTableHeaders;b++) {
							//					String HeaderName=null;
							//					try {
							//						HeaderName	=ds.XpGetText(DependentsTableXpath+"/thead/tr/td["+b+"]");
							//					} catch (Exception e) {
							//						break;
							//					}
							String	HeaderName	=ds.XpGetText(DependentsTableXpath+"/thead/tr/td["+b+"]");

							if(HeaderName.equalsIgnoreCase("Name")) {
								Name_ColumnNo=b;
							}
							if(HeaderName.equalsIgnoreCase("Relationship")) {
								Relationship_ColumnNo=b;
							}
							if(HeaderName.equalsIgnoreCase("Age")) {
								Age_ColumnNo=b;
							}
							if(HeaderName.equalsIgnoreCase("Comment")) {
								CommentInDep_ColumnNo=b;
							}

						}


						// Adding Travel Mode Details
						int Total_Dependent_Recs=ds.xTotalRecords(DependentsTableXpath+"/tbody/tr");
						if(Total_Dependent_Recs>10) {
							Total_Dependent_Recs=10;
						}
						pic=false;
						for(int i=1;i<=Total_Dependent_Recs;i++) {
							int j=22+i;

							// Expected values
							String Expected_Name=Reimbursement_Application.getRow(j).getCell(0).getStringCellValue();
							String Expected_Relationship=Reimbursement_Application.getRow(j).getCell(1).getStringCellValue();

							String Expected_CommentInDep=Reimbursement_Application.getRow(j).getCell(3).getStringCellValue();

							Thread.sleep(500);

							// Actual values
							String Actual_Name=ds.XpGetAttriVal((DependentsTableXpath+"/tbody/tr["+i+"]/td["+Name_ColumnNo+"]/input")	,"value");
							String Actual_Relationship=ds.XpGetAttriVal((DependentsTableXpath+"/tbody/tr["+i+"]/td["+Relationship_ColumnNo+"]/input"),"value");
							String Actual_CommentInDep=ds.XpGetAttriVal((DependentsTableXpath+"/tbody/tr["+i+"]/td["+CommentInDep_ColumnNo+"]/input"),"value");


							// Storing the data
							Saved_Reimbursement_Application.getRow(21).createCell(1).setCellValue(i);
							Saved_Reimbursement_Application.createRow(j);
							Saved_Reimbursement_Application.getRow(j).createCell(0).setCellValue(Actual_Name);
							Saved_Reimbursement_Application.getRow(j).createCell(1).setCellValue(Actual_Relationship);
							Saved_Reimbursement_Application.getRow(j).createCell(3).setCellValue(Actual_CommentInDep);



							// Comparison of travel table data

							if(Expected_Name.equalsIgnoreCase(Actual_Name)) {
								ds.makeGreen("xpath",(DependentsTableXpath+"/tbody/tr["+i+"]/td["+Name_ColumnNo+"]/input") );
							}else{
								ds.makeRed("xpath", (DependentsTableXpath+"/tbody/tr["+i+"]/td["+Name_ColumnNo+"]/input"));
								pic=true;
							}


							if(Expected_Relationship.equalsIgnoreCase(Actual_Relationship)) {
								ds.makeGreen("xpath",(DependentsTableXpath+"/tbody/tr["+i+"]/td["+Relationship_ColumnNo+"]/input") );
							}else{
								ds.makeRed("xpath",(DependentsTableXpath+"/tbody/tr["+i+"]/td["+Relationship_ColumnNo+"]/input") );
								pic=true;
							}

							if(!Hide_Age_Column) {
								int Expected_Age=(int)(Reimbursement_Application.getRow(j).getCell(2).getNumericCellValue());
								int Actual_Age=Integer.valueOf(ds.XpGetAttriVal((DependentsTableXpath+"/tbody/tr["+i+"]/td["+Age_ColumnNo+"]/input"),"value"));
								Saved_Reimbursement_Application.getRow(j).createCell(2).setCellValue(Actual_Age);
								if(Expected_Age==(Actual_Age)) {
									ds.makeGreen("xpath", (DependentsTableXpath+"/tbody/tr["+i+"]/td["+Age_ColumnNo+"]/input"));
								}else{
									ds.makeRed("xpath", (DependentsTableXpath+"/tbody/tr["+i+"]/td["+Age_ColumnNo+"]/input"));
									pic=true;
								}
							}


							if(Expected_CommentInDep.equalsIgnoreCase(Actual_CommentInDep)) {
								ds.makeGreen("xpath",(DependentsTableXpath+"/tbody/tr["+i+"]/td["+CommentInDep_ColumnNo+"]/input") );
							}else{
								ds.makeRed("xpath",(DependentsTableXpath+"/tbody/tr["+i+"]/td["+CommentInDep_ColumnNo+"]/input") );
								pic=true;
							}

							if(pic) {
								ds.TakeScreenshotOnImage("Reimbursement travel dependent details was not matching with Expected Values ");
								pic=false;
							}


						}

					}

				}else
					if(DefID.equalsIgnoreCase("Medical")) {
						// Adding the Medical Details
						String MedicalTableXpath="//tr[@id='ctl00_ContentPlaceHolder2_TrDependent']//table[@id='Table3']";

						int TotalMedicalTableHeaders=ds.xTotalRecords(MedicalTableXpath+"/thead/tr[1]/td");

						int Name_ColumnNo=2;
						int Relationship_ColumnNo=3;
						int Age_ColumnNo=4;
						int Bill_No_ColumnNo=5;
						int Bill_Date_ColumnNo=6;
						int Amount_ColumnNo=7;
						int CommentInMed_ColumnNo=8;


						for(int b =1;b<=TotalMedicalTableHeaders;b++) {

							String	HeaderName	=ds.XpGetText(MedicalTableXpath+"/thead/tr/td["+b+"]");

							if(HeaderName.equalsIgnoreCase("Name")) {
								Name_ColumnNo=b;
							}
							if(HeaderName.equalsIgnoreCase("Relationship")) {
								Relationship_ColumnNo=b;
							}
							if(HeaderName.equalsIgnoreCase("Age")) {
								Age_ColumnNo=b;
							}
							if(HeaderName.equalsIgnoreCase("Bill No")) {
								Bill_No_ColumnNo=b;
							}
							if(HeaderName.equalsIgnoreCase("Bill Date")) {
								Bill_Date_ColumnNo=b;
							}
							if(HeaderName.equalsIgnoreCase("Amount")) {
								Amount_ColumnNo=b;
							}
							if(HeaderName.equalsIgnoreCase("Comment")) {
								CommentInMed_ColumnNo=b;
							}

						}


						// Adding Travel Mode Details
						int Total_Dependent_Recs=ds.xTotalRecords(MedicalTableXpath+"/tbody/tr");
						if(Total_Dependent_Recs>10) {
							Total_Dependent_Recs=10;
						}
						pic=false;
						for(int i=1;i<=Total_Dependent_Recs;i++) {
							int j=15+i;

							// Expected values
							//Getting Travel Dependent Details
							String Expected_Name=Medical_General_Filling_Details.getRow(j).getCell(0).getStringCellValue();
							String Expected_Relationship=Medical_General_Filling_Details.getRow(j).getCell(1).getStringCellValue();
							int Expected_Age=(int)Medical_General_Filling_Details.getRow(j).getCell(2).getNumericCellValue();
							String Expected_Bill_No=Medical_General_Filling_Details.getRow(j).getCell(3).getStringCellValue();
							String Expected_Bill_Date=ds.DateToString(Medical_General_Filling_Details.getRow(j).getCell(4).getDateCellValue());
							int Expected_Amount=(int)Medical_General_Filling_Details.getRow(j).getCell(5).getNumericCellValue();
							String Expected_CommentInMed=Medical_General_Filling_Details.getRow(j).getCell(6).getStringCellValue();

							Thread.sleep(500);

							try {
								if(i==1) {
									ds.XpGetAttriVal((MedicalTableXpath+"/tbody/tr["+i+"]/td["+Name_ColumnNo+"]/input")	,"value");
									ds.XpGetAttriVal((MedicalTableXpath+"/tbody/tr["+i+"]/td["+Relationship_ColumnNo+"]/input"),"value");
									Integer.valueOf(ds.XpGetAttriVal((MedicalTableXpath+"/tbody/tr["+i+"]/td["+Age_ColumnNo+"]/input"),"value"));
									ds.XpGetAttriVal((MedicalTableXpath+"/tbody/tr["+i+"]/td["+Bill_No_ColumnNo+"]/input")	,"value");
									ds.XpGetAttriVal((MedicalTableXpath+"/tbody/tr["+i+"]/td["+Bill_Date_ColumnNo+"]/input"),"value");
									Integer.valueOf(ds.XpGetAttriVal((MedicalTableXpath+"/tbody/tr["+i+"]/td["+Amount_ColumnNo+"]/input"),"value"));
									ds.XpGetAttriVal((MedicalTableXpath+"/tbody/tr["+i+"]/td["+CommentInMed_ColumnNo+"]/input"),"value");
								}
							} catch (Exception e) {
								ds.makeRed("xpath", MedicalTableXpath+"/tbody/tr/td");
								ds.TakeScreenshotOnImage("Not showing the Table data After saving the Application for Medical DefID type ");
								break;
							}

							// Actual values
							String Actual_Name=ds.XpGetAttriVal((MedicalTableXpath+"/tbody/tr["+i+"]/td["+Name_ColumnNo+"]/input")	,"value");
							String Actual_Relationship=ds.XpGetAttriVal((MedicalTableXpath+"/tbody/tr["+i+"]/td["+Relationship_ColumnNo+"]/input"),"value");
							int Actual_Age=Integer.valueOf(ds.XpGetAttriVal((MedicalTableXpath+"/tbody/tr["+i+"]/td["+Age_ColumnNo+"]/input"),"value"));
							String Actual_Bill_No=ds.XpGetAttriVal((MedicalTableXpath+"/tbody/tr["+i+"]/td["+Bill_No_ColumnNo+"]/input")	,"value");
							String Actual_Bill_Date=ds.XpGetAttriVal((MedicalTableXpath+"/tbody/tr["+i+"]/td["+Bill_Date_ColumnNo+"]/input"),"value");
							int Actual_Amount=Integer.valueOf(ds.XpGetAttriVal((MedicalTableXpath+"/tbody/tr["+i+"]/td["+Amount_ColumnNo+"]/input"),"value"));
							String Actual_CommentInMed=ds.XpGetAttriVal((MedicalTableXpath+"/tbody/tr["+i+"]/td["+CommentInMed_ColumnNo+"]/input"),"value");


							// Storing the data
							int k=i+49;
							Saved_Reimbursement_Application.getRow(48).createCell(1).setCellValue(i);
							Saved_Reimbursement_Application.createRow(k);
							Saved_Reimbursement_Application.getRow(k).createCell(0).setCellValue(Actual_Name);
							Saved_Reimbursement_Application.getRow(k).createCell(1).setCellValue(Actual_Relationship);
							Saved_Reimbursement_Application.getRow(k).createCell(2).setCellValue(Actual_Age);
							Saved_Reimbursement_Application.getRow(k).createCell(3).setCellValue(Actual_Bill_No);
							Saved_Reimbursement_Application.getRow(k).createCell(4).setCellValue(Actual_Bill_Date);
							Saved_Reimbursement_Application.getRow(k).createCell(5).setCellValue(Actual_Amount);
							Saved_Reimbursement_Application.getRow(k).createCell(6).setCellValue(Actual_CommentInMed);



							// Comparison of travel table data

							if(Expected_Name.equalsIgnoreCase(Actual_Name)) {
								ds.makeGreen("xpath",(MedicalTableXpath+"/tbody/tr["+i+"]/td["+Name_ColumnNo+"]/input") );
							}else{
								ds.makeRed("xpath", (MedicalTableXpath+"/tbody/tr["+i+"]/td["+Name_ColumnNo+"]/input"));
								pic=true;
							}


							if(Expected_Relationship.equalsIgnoreCase(Actual_Relationship)) {
								ds.makeGreen("xpath",(MedicalTableXpath+"/tbody/tr["+i+"]/td["+Relationship_ColumnNo+"]/input") );
							}else{
								ds.makeRed("xpath",(MedicalTableXpath+"/tbody/tr["+i+"]/td["+Relationship_ColumnNo+"]/input") );
								pic=true;
							}

							if(Expected_Age==(Actual_Age)) {
								ds.makeGreen("xpath", (MedicalTableXpath+"/tbody/tr["+i+"]/td["+Age_ColumnNo+"]/input"));
							}else{
								ds.makeRed("xpath", (MedicalTableXpath+"/tbody/tr["+i+"]/td["+Age_ColumnNo+"]/input"));
								pic=true;
							}

							if(Expected_Bill_No.equalsIgnoreCase(Actual_Bill_No)) {
								ds.makeGreen("xpath", (MedicalTableXpath+"/tbody/tr["+i+"]/td["+Bill_No_ColumnNo+"]/input"));
							}else{
								ds.makeRed("xpath", (MedicalTableXpath+"/tbody/tr["+i+"]/td["+Bill_No_ColumnNo+"]/input"));
								pic=true;
							}


							if(Expected_Bill_Date.equalsIgnoreCase(Actual_Bill_Date)) {
								ds.makeGreen("xpath", (MedicalTableXpath+"/tbody/tr["+i+"]/td["+Bill_Date_ColumnNo+"]/input"));
							}else{
								ds.makeRed("xpath", (MedicalTableXpath+"/tbody/tr["+i+"]/td["+Bill_Date_ColumnNo+"]/input"));
								pic=true;
							}


							if(Expected_Amount==(Actual_Amount)) {
								ds.makeGreen("xpath", (MedicalTableXpath+"/tbody/tr["+i+"]/td["+Amount_ColumnNo+"]/input"));
							}else{
								ds.makeRed("xpath", (MedicalTableXpath+"/tbody/tr["+i+"]/td["+Amount_ColumnNo+"]/input"));
								pic=true;
							}


							if(Expected_CommentInMed.equalsIgnoreCase(Actual_CommentInMed)) {
								ds.makeGreen("xpath",(MedicalTableXpath+"/tbody/tr["+i+"]/td["+CommentInMed_ColumnNo+"]/input") );
							}else{
								ds.makeRed("xpath",(MedicalTableXpath+"/tbody/tr["+i+"]/td["+CommentInMed_ColumnNo+"]/input") );
								pic=true;
							}

							if(pic) {
								ds.TakeScreenshotOnImage("Reimbursement Medical details was not matching with Expected Values ");
								pic=false;
							}

						}

					}

				if(DefID.equalsIgnoreCase("None")) {

					String NonTableXpath="//tr[@id='ctl00_ContentPlaceHolder2_TrOther']//table[@id='Table3']";

					int TotalMedicalTableHeaders=ds.xTotalRecords(NonTableXpath+"/thead/tr[1]/td");

					int Date_ColumnNo=2;
					int Bill_No_ColumnNo=3;
					int Description_ColumnNo=4;
					int Remarks_ColumnNo=5;
					int Amount_ColumnNo=6;


					for(int b =1;b<=TotalMedicalTableHeaders;b++) {

						String	HeaderName	=ds.XpGetText(NonTableXpath+"/thead/tr/td["+b+"]");

						if(HeaderName.equalsIgnoreCase("Date")) {
							Date_ColumnNo=b;
						}
						if(HeaderName.equalsIgnoreCase("Bill No")) {
							Bill_No_ColumnNo=b;
						}
						if(HeaderName.equalsIgnoreCase("Description")) {
							Description_ColumnNo=b;
						}
						if(HeaderName.equalsIgnoreCase("Remarks")) {
							Remarks_ColumnNo=b;
						}
						if(HeaderName.equalsIgnoreCase("Amount")) {
							Amount_ColumnNo=b;
						}


					}


					// Adding Details
					int Total_None_Tab_Recs=ds.xTotalRecords(NonTableXpath+"/tbody/tr");
					if(Total_None_Tab_Recs>10) {
						Total_None_Tab_Recs=10;
					}

					for(int i=1;i<=Total_None_Tab_Recs;i++) {
						int j=1+i;


						//Getting Expected Details
						String Expected_date=ds.DateToString(Medical_General_Filling_Details.getRow(j).getCell(0).getDateCellValue());
						String Expected_Bill_No=Medical_General_Filling_Details.getRow(j).getCell(1).getStringCellValue();
						String Expected_Description=Medical_General_Filling_Details.getRow(j).getCell(2).getStringCellValue();
						String Expected_Remarks=Medical_General_Filling_Details.getRow(j).getCell(3).getStringCellValue();
						int Expected_Amount=(int)Medical_General_Filling_Details.getRow(j).getCell(4).getNumericCellValue();

						// Actual values
						String Actual_date=ds.XpGetAttriVal((NonTableXpath+"/tbody/tr["+i+"]/td["+Date_ColumnNo+"]/input")	,"value");
						String Actual_Bill_No=ds.XpGetAttriVal((NonTableXpath+"/tbody/tr["+i+"]/td["+Bill_No_ColumnNo+"]/input"),"value");
						String Actual_Description=ds.XpGetAttriVal((NonTableXpath+"/tbody/tr["+i+"]/td["+Description_ColumnNo+"]/input"),"value");
						String Actual_Remarks=ds.XpGetAttriVal((NonTableXpath+"/tbody/tr["+i+"]/td["+Remarks_ColumnNo+"]/input"),"value");
						double Actual_Amount=Double.valueOf(ds.XpGetAttriVal((NonTableXpath+"/tbody/tr["+i+"]/td["+Amount_ColumnNo+"]/input"),"value"));

						// Storing the data
						Saved_Reimbursement_Application.getRow(34).createCell(1).setCellValue(i);
						int k=i+35;
						Saved_Reimbursement_Application.createRow(k);
						Saved_Reimbursement_Application.getRow(k).createCell(0).setCellValue(Actual_date);
						Saved_Reimbursement_Application.getRow(k).createCell(1).setCellValue(Actual_Bill_No);
						Saved_Reimbursement_Application.getRow(k).createCell(2).setCellValue(Actual_Description);
						Saved_Reimbursement_Application.getRow(k).createCell(3).setCellValue(Actual_Remarks);
						Saved_Reimbursement_Application.getRow(k).createCell(4).setCellValue(Actual_Amount);

						// Comparison of travel table data

						if(Expected_date.equalsIgnoreCase(Actual_date)) {
							ds.makeGreen("xpath",(NonTableXpath+"/tbody/tr["+i+"]/td["+Date_ColumnNo+"]/input") );
						}else{
							ds.makeRed("xpath", (NonTableXpath+"/tbody/tr["+i+"]/td["+Date_ColumnNo+"]/input"));
							pic=true;
						}


						if(Expected_Bill_No.equalsIgnoreCase(Actual_Bill_No)) {
							ds.makeGreen("xpath",(NonTableXpath+"/tbody/tr["+i+"]/td["+Bill_No_ColumnNo+"]/input") );
						}else{
							ds.makeRed("xpath",(NonTableXpath+"/tbody/tr["+i+"]/td["+Bill_No_ColumnNo+"]/input") );
							pic=true;
						}

						if(Expected_Description.equalsIgnoreCase(Actual_Description)) {
							ds.makeGreen("xpath", (NonTableXpath+"/tbody/tr["+i+"]/td["+Description_ColumnNo+"]/input"));
						}else{
							ds.makeRed("xpath", (NonTableXpath+"/tbody/tr["+i+"]/td["+Description_ColumnNo+"]/input"));
							pic=true;
							System.out.println("Expected_Description :"+Expected_Description);
							System.out.println("Actual_Description :"+Actual_Description);
						}

						if(Expected_Remarks.equalsIgnoreCase(Actual_Remarks)) {
							ds.makeGreen("xpath", (NonTableXpath+"/tbody/tr["+i+"]/td["+Remarks_ColumnNo+"]/input"));
						}else{
							ds.makeRed("xpath", (NonTableXpath+"/tbody/tr["+i+"]/td["+Remarks_ColumnNo+"]/input"));
							pic=true;
						}


						if(Expected_Amount==(Actual_Amount)) {
							ds.makeGreen("xpath", (NonTableXpath+"/tbody/tr["+i+"]/td["+Amount_ColumnNo+"]/input"));
						}else{
							ds.makeRed("xpath", (NonTableXpath+"/tbody/tr["+i+"]/td["+Amount_ColumnNo+"]/input"));
							pic=true;
						}

						if(pic) {
							ds.TakeScreenshotOnImage("Reimbursement Medical details was not matching with Expected Values ");
							pic=false;
						}


					}
				}
			}
			rex.Reimbursement_ApplicationFileWrite();
			ds.idClick("ctl00_ContentPlaceHolder2_lnkback");
		}
	}

	@Test(priority =6 )
	public static void Ess_Reimbursement_Approvers_Info_Gethering() throws Exception {
		DriverSetup ds = new DriverSetup();
		Reimbursement_Excel_FIle_Handler rex= new Reimbursement_Excel_FIle_Handler();
		rex.Reimbursement_ApplicationFileOpen();
		rex.Reimbursement_AdminFileOpen();
		Sheet Application_User_Details = rex.Reimbursement_ApplicationGetSheet("Application_User_Details");
		Sheet Reimbursement_Application = rex.Reimbursement_ApplicationGetSheet("Reimbursement_Application");
		Sheet Saved_Reimbursement_Application = rex.Reimbursement_ApplicationGetSheet("Saved_Reimbursement_Application");


		ds.ImpWait(4);

		if(Application_Created) {

			String ReimbursementName= Reimbursement_Application.getRow(1).getCell(0).getStringCellValue().trim();
			String ApplicationDate=ds.DateToString(Application_User_Details.getRow(2).getCell(1).getDateCellValue());

			int TotalTableRows=ds.xTotalRecords("//table[@id='tblrp1']/tbody/tr");
			int TotalHeaders=ds.xTotalRecords("//table[@id='tblrp1']/thead/tr[1]/td");

			int Employee_Name_ColumnNo= 0;
			int Reim_Claim_Name_ColumnNo= 0;
			int Application_Date_ColumnNo= 0;
			int Tax_Free_Amount_ColumnNo= 0;
			int Taxable_Amount_ColumnNo= 0;
			int App_Status_ColumnNo= 0;
			int Status_ColumnNo= 0;
			int View_ColumnNo= 0;

			for(int a =1;a<=TotalHeaders;a++) {
				String HeaderName=ds.XpGetText("//table[@id='tblrp1']/thead/tr/td["+a+"]");

				if(HeaderName.equalsIgnoreCase("Employee Name")) {
					Employee_Name_ColumnNo=a;
				}
				if(HeaderName.equalsIgnoreCase("Reim-Claim Name")) {
					Reim_Claim_Name_ColumnNo=a;
				}
				if(HeaderName.equalsIgnoreCase("Application Date")) {
					Application_Date_ColumnNo=a;
				}
				if(HeaderName.equalsIgnoreCase("Tax Free Amount")) {
					Tax_Free_Amount_ColumnNo=a;
				}
				if(HeaderName.equalsIgnoreCase("Taxable Amount")) {
					Taxable_Amount_ColumnNo=a;
				}
				if(HeaderName.equalsIgnoreCase("App Status")) {
					App_Status_ColumnNo=a;
				}
				if(HeaderName.equalsIgnoreCase("Status")) {
					Status_ColumnNo=a;
				}
				if(HeaderName.equalsIgnoreCase("View")) {
					View_ColumnNo=a;
				}
			}

			boolean pic = false;

			for(int a =1;a<=TotalTableRows;a++) {
				String ReimNameinTable=ds.XpGetText("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Reim_Claim_Name_ColumnNo+"]");
				if(ReimNameinTable.equalsIgnoreCase(ReimbursementName)) {
					String dateInTable=ds.XpGetText("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Application_Date_ColumnNo+"]");
					if(dateInTable.equalsIgnoreCase(ApplicationDate)) {

						ds.makeGreen("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Reim_Claim_Name_ColumnNo+"]"));
						ds.makeGreen("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Application_Date_ColumnNo+"]"));

						String Employee_Name=ds.XpGetText("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Employee_Name_ColumnNo+"]");
						double TaxFreeAmountinTable=Double.valueOf(ds.XpGetText("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Tax_Free_Amount_ColumnNo+"]"));
						double Taxable_Amount=Double.valueOf(ds.XpGetText("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Taxable_Amount_ColumnNo+"]"));
						String App_Status=ds.XpGetText("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+App_Status_ColumnNo+"]");
						String Status=ds.XpGetText("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Status_ColumnNo+"]");


						String Expected_Employee_Name=Application_User_Details.getRow(4).getCell(0).getStringCellValue();
						double Expected_Tax_Free_Amount=Saved_Reimbursement_Application.getRow(1).getCell(2).getNumericCellValue();
						double Expected_Taxable_Amount=Saved_Reimbursement_Application.getRow(1).getCell(4).getNumericCellValue();

						if(Employee_Name.equalsIgnoreCase(Expected_Employee_Name)) {
							ds.makeGreen("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Employee_Name_ColumnNo+"]"));
						}else{
							pic=true;
							ds.makeRed("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Employee_Name_ColumnNo+"]"));
						}

						if(TaxFreeAmountinTable==(Expected_Tax_Free_Amount)) {
							ds.makeGreen("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Tax_Free_Amount_ColumnNo+"]"));
						}else{
							pic=true;
							ds.makeRed("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Tax_Free_Amount_ColumnNo+"]"));
						}

						if(Taxable_Amount==(Expected_Taxable_Amount)) {
							ds.makeGreen("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Taxable_Amount_ColumnNo+"]"));
						}else{
							pic=true;
							ds.makeRed("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Taxable_Amount_ColumnNo+"]"));
						}

						if(App_Status.equalsIgnoreCase("Pending")) {
							ds.makeGreen("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+App_Status_ColumnNo+"]"));
						}else{
							pic=true;
							ds.makeRed("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+App_Status_ColumnNo+"]"));
						}

						if(Status.equalsIgnoreCase("Submitted")) {
							ds.makeGreen("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Status_ColumnNo+"]"));
						}else{
							pic=true;
							ds.makeRed("xpath", ("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+Status_ColumnNo+"]"));
						}
						
						if(pic==true) {
							ds.TakeScreenshotOnImage("Reimbursement Application Data was Not Showing Properly ");
						}

						ds.xClick("//table[@id='tblrp1']/tbody/tr["+a+"]/td["+View_ColumnNo+"]/a");
						for(int b=1;b<=8;b++) {
							String ApproverID=ds.XpGetText("//tr[@id='ctl00_ContentPlaceHolder2_trTrack']//tr[2]/td["+(b+1)+"]/div");
							if(!(ApproverID.isBlank()||ApproverID.isEmpty())) {
								ApproverID=ApproverID.split("Manager")[1].split(":")[1].split("-")[0].replace(" ", "");
								System.out.println("Approver ID="+ApproverID);
								Application_User_Details.getRow(26).createCell(1).setCellValue(b);
								Application_User_Details.getRow(b+26).createCell(1).setCellValue(ApproverID);
							}else {
								break;
							}
						}
						break;
					}
				}
			}
		}
	}

	@Test(priority =7)
	public static void ESS_Logout() {
		DriverSetup ds = new DriverSetup();
		ds.ESSLogOut();
	}

}
