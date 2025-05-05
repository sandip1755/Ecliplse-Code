package Web_Modules;

import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Sheet;
import org.testng.annotations.Test;

import Base_Configuration_Mobile.MobileExcelFIleHandler;
import Base_Setup_Web.DriverSetup;

public class Mobile_User_Data_Storing {



	@Test(priority = 1)
	public void Admin_Login() throws Exception {
		Base_Setup_Web.DriverSetup ds= new DriverSetup();
		MobileExcelFIleHandler rex= new MobileExcelFIleHandler();
		rex.MobileAdminFileOpen();
		Sheet Admin_Details = rex.MobileAdminGetSheet("Admin_Details");
		ds.ImpWait(4);

		String URL = Admin_Details.getRow(0).getCell(1).getStringCellValue();
		String AdminLoginID = Admin_Details.getRow(1).getCell(1).getStringCellValue();


		ds.getURL(URL);
		ds.idSendkeys("txtusename", AdminLoginID);
		ds.idSendkeys("txtpassword", "ultimatixh4m5#");
		ds.idClick("btnlogin");
		ds.idDropDownSelect("ctl00_ContentPlaceHolder1_left_Emp_Search", "Employee Code");
	}

	@Test(dependsOnMethods = "Admin_Login")
	public void Mobile_Applicant_User_Details() throws Exception {
		DriverSetup ds= new DriverSetup();
		MobileExcelFIleHandler ex= new MobileExcelFIleHandler();
		ex.MobileApplicationFileOpen();
		Sheet Mobile_User_Details=ex.MobileApplicationGetSheet("Mobile_User_Details");

		ds.ImpWait(3);

		ds.idClick("ctl00_LinkButton1");
		ds.xClick("//span[normalize-space()='Employee']");
		ds.xClick("//span[normalize-space()='Employee Master']");

		String empID=Mobile_User_Details.getRow(1).getCell(1).getStringCellValue().split("@")[0];

		ds.idSendkeys("ctl00_ContentPlaceHolder2_txtEmpCodeName", empID);
		ds.idClick("ctl00_ContentPlaceHolder2_btsearch1");

		try {
			ds.idClick("ctl00_ContentPlaceHolder2_btnShowAll");
		} catch (Exception e) {		}

		boolean userFound=false;

		for(int i=1;i<=ds.xTotalRecords("//table[@id='tblrp']/tbody/tr")-1;i++) {

			String tableEmpId=ds.XpGetText("//table[@id='tblrp']/tbody/tr["+(i+1)+"]/td[3]");
			if(tableEmpId.equalsIgnoreCase(empID)) {
				ds.xClick("//table[@id='tblrp']/tbody/tr["+(i+1)+"]/td[3]/a");
				userFound=true;
				if(userFound) {
					Thread.sleep(2000);

					try {
						ds.acceptAlert();
					} catch (Exception e) {				}

					String Initial = ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlinitial");

					String FirstName="";
					String MiddleName="";
					String ThirdName="";

					FirstName=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtF_Name","Value");
					MiddleName=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtS_Name","Value");
					ThirdName=ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtT_Name","Value");
					if(MiddleName==(null)) {MiddleName="";}
					if(ThirdName==(null)) {ThirdName="";}

					String UserName=(Initial+" "+FirstName+" "+MiddleName+" "+ThirdName).trim();
					String BranchName= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlBranch");
					String Grade= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlGrade");
					String DateOfJoining= ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_wucdatejoining","Value");
					String Band= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlBand");
					String Shift= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlshift");
					String Department= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlJdept");
					String Designation= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlJDesig");
					String EmpType= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlJtype");
					String Category= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlCategory");
					String ReportingManager= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlEmp");
					String CTC= ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtCTC","Value");
					String GrossSalary= ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtgross","Value");
					String BasicSalary= ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtBsalary","Value");
					String SubBranch= ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlsubBranch");
					String DateOfBirth= ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtdob","Value");
					String Gender = ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlPer_Gender");
					ds.idClick("ctl00_ContentPlaceHolder2_btnContact");
					String MobileNumber = ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtMobNo", "value");
					String Email=ds.idGetText("ctl00_ContentPlaceHolder2_txtWemail");


					int row=4;
					Mobile_User_Details.createRow(row);
					Mobile_User_Details.getRow(row).createCell(0).setCellValue(UserName);
					Mobile_User_Details.getRow(row).createCell(1).setCellValue(BranchName);
					Mobile_User_Details.getRow(row).createCell(2).setCellValue(Grade);
					Mobile_User_Details.getRow(row).createCell(3).setCellValue(Band);
					Mobile_User_Details.getRow(row).createCell(4).setCellValue(DateOfJoining);
					Mobile_User_Details.getRow(row).createCell(5).setCellValue(Shift);
					Mobile_User_Details.getRow(row).createCell(6).setCellValue(Designation);
					Mobile_User_Details.getRow(row).createCell(7).setCellValue(CTC);
					Mobile_User_Details.getRow(row).createCell(8).setCellValue(BasicSalary);
					Mobile_User_Details.getRow(row).createCell(9).setCellValue(GrossSalary);
					Mobile_User_Details.getRow(row).createCell(10).setCellValue(Department);
					Mobile_User_Details.getRow(row).createCell(11).setCellValue(EmpType);
					Mobile_User_Details.getRow(row).createCell(12).setCellValue(Category);
					Mobile_User_Details.getRow(row).createCell(13).setCellValue(SubBranch);
					Mobile_User_Details.getRow(row).createCell(14).setCellValue(Gender);
					Mobile_User_Details.getRow(row).createCell(15).setCellValue(ReportingManager);
					Mobile_User_Details.getRow(row).createCell(16).setCellValue(DateOfBirth);
					Mobile_User_Details.getRow(row).createCell(17).setCellValue(MobileNumber);
					Mobile_User_Details.getRow(row).createCell(18).setCellValue(Email);

					ds.idClick("ctl00_ContentPlaceHolder2_btnPersonal");

					String Date_Of_Joining = ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_wucdatejoining", "value");
					String Blood_Group = ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlblood");
					String UAN_No = ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtUAN_No", "value");
					String Aadhar_No = ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtAadharCardNo", "value");
					String Pan_No = ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtPan", "value");
					String Personal_Email = ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtEmialId", "value");



					String Favourite_Sport = ds.XpGetText("//div[@id='ctl00_ContentPlaceHolder2_ddcbFavSport_sl']/div[1]");

					String Hobby = ds.XpGetText("//div[@id='ctl00_ContentPlaceHolder2_ddcbHobby_sl']/div[1]");


					String Favourite_Food = ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtFavFood", "value");
					String Favourite_Restaurant = ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtFavRestro", "value");
					String Favourite_Travel_Destination = ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtFavTrvlDesti", "value");
					String Favourite_Festival = ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtFavFestival", "value");
					String Favourite_Sports_Person = ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtFavSportPerson", "value");
					String Favourite_Singer = ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtFavSinger", "value");

					ds.idClick("ctl00_ContentPlaceHolder2_btnContact");

					String Contact_No = ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtMobNo", "value");
					String Address = ds.idGetText("ctl00_ContentPlaceHolder2_txtWAddress");

					ds.idClick("ctl00_ContentPlaceHolder2_btnSalary");

					String Bank_Name = ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlbank");
					String Bank_Branch_Name = ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtBankBranchName", "value");
					String Account_No = ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtaccNo", "value");
					String IFSC_No = ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtifscCode", "value");

					Mobile_User_Details.getRow(7).createCell(1).setCellValue(Date_Of_Joining);
					Mobile_User_Details.getRow(8).createCell(1).setCellValue(Blood_Group);
					Mobile_User_Details.getRow(9).createCell(1).setCellValue(UAN_No);
					Mobile_User_Details.getRow(10).createCell(1).setCellValue(Aadhar_No);
					Mobile_User_Details.getRow(11).createCell(1).setCellValue(Pan_No);
					Mobile_User_Details.getRow(12).createCell(1).setCellValue(Contact_No);
					Mobile_User_Details.getRow(13).createCell(1).setCellValue(Personal_Email);
					Mobile_User_Details.getRow(14).createCell(1).setCellValue(Address);

					Mobile_User_Details.getRow(7).createCell(4).setCellValue(Bank_Name);
					Mobile_User_Details.getRow(8).createCell(4).setCellValue(Bank_Branch_Name);
					Mobile_User_Details.getRow(9).createCell(4).setCellValue(Account_No);
					Mobile_User_Details.getRow(10).createCell(4).setCellValue(IFSC_No);


					Mobile_User_Details.getRow(7).createCell(7).setCellValue(Favourite_Sport.toString());
					Mobile_User_Details.getRow(8).createCell(7).setCellValue(Hobby.toString());
					Mobile_User_Details.getRow(9).createCell(7).setCellValue(Favourite_Food);
					Mobile_User_Details.getRow(10).createCell(7).setCellValue(Favourite_Restaurant);
					Mobile_User_Details.getRow(11).createCell(7).setCellValue(Favourite_Travel_Destination);
					Mobile_User_Details.getRow(12).createCell(7).setCellValue(Favourite_Festival);
					Mobile_User_Details.getRow(13).createCell(7).setCellValue(Favourite_Sports_Person);
					Mobile_User_Details.getRow(14).createCell(7).setCellValue(Favourite_Singer);

					ds.idClick("ctl00_ContentPlaceHolder2_btnDependents");

					{
						Mobile_User_Details.getRow(24).createCell(1).setCellValue(0);
						int totalDeps=ds.xTotalRecords("//a[@id='ctl00_ContentPlaceHolder2_rpchildren_ctl00_lbtchildname']/ancestor::tbody[1]/tr")-1;

						for(int a=1; a<=totalDeps;a++) {
							String DepName		= ds.XpGetText("//a[@id='ctl00_ContentPlaceHolder2_rpchildren_ctl00_lbtchildname']/ancestor::tbody[1]/tr["+(a+1)+"]/td[2]/a");
							String DepRelation	= ds.XpGetText("//a[@id='ctl00_ContentPlaceHolder2_rpchildren_ctl00_lbtchildname']/ancestor::tbody[1]/tr["+(a+1)+"]/td[3]");
							String Depgender	= ds.XpGetText("//a[@id='ctl00_ContentPlaceHolder2_rpchildren_ctl00_lbtchildname']/ancestor::tbody[1]/tr["+(a+1)+"]/td[4]");
							String DepAge		= ds.XpGetText("//a[@id='ctl00_ContentPlaceHolder2_rpchildren_ctl00_lbtchildname']/ancestor::tbody[1]/tr["+(a+1)+"]/td[5]");
							String DepDate_Of_Birth	= ds.XpGetText("//a[@id='ctl00_ContentPlaceHolder2_rpchildren_ctl00_lbtchildname']/ancestor::tbody[1]/tr["+(a+1)+"]/td[6]");
							String DepResiding_with_you= ds.XpGetText("//a[@id='ctl00_ContentPlaceHolder2_rpchildren_ctl00_lbtchildname']/ancestor::tbody[1]/tr["+(a+1)+"]/td[7]");
							String DepDependant= ds.XpGetText("//a[@id='ctl00_ContentPlaceHolder2_rpchildren_ctl00_lbtchildname']/ancestor::tbody[1]/tr["+(a+1)+"]/td[8]");

							ds.xClick("//a[@id='ctl00_ContentPlaceHolder2_rpchildren_ctl00_lbtchildname']/ancestor::tbody[1]/tr["+(a+1)+"]/td[2]/a");

							Thread.sleep(1000);

							String DepOccupation =ds.idGetSelectedDropdownValue("ctl00_ContentPlaceHolder2_ddlOccupation");
							List<String> DepHobbies= new ArrayList<>();
							{
								ds.xClick("//div[@id='ctl00_ContentPlaceHolder2_ddcbHobbyDep_sl']//div[@id='caption']");

								int totalHobs=ds.xTotalRecords("//span[@id='ctl00_ContentPlaceHolder2_ddcbHobbyDep']/span");
								for(int b=1;b<=totalHobs;b++) {
									boolean selected=ds.xpSelected("//span[@id='ctl00_ContentPlaceHolder2_ddcbHobbyDep']/span["+b+"]/input");
									if(selected) {
										String hob=ds.XpGetText("//span[@id='ctl00_ContentPlaceHolder2_ddcbHobbyDep']/span["+b+"]/label");
										DepHobbies.add(hob);
									}
								}
							}

							String DepPANcard = ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtPanCardNoFamily", "value");
							String DepAadharCard = ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtAadharCardNoFamily", "value");
							String DepHeight  = ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtChildHeight", "value");
							String DepWeight  = ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_txtChildWeight", "value");

							Mobile_User_Details.getRow(24).createCell(1).setCellValue(a);

							int DepRow=a+25;
							Mobile_User_Details.createRow(DepRow);
							Mobile_User_Details.getRow(DepRow).createCell(0).setCellValue(DepName);
							Mobile_User_Details.getRow(DepRow).createCell(1).setCellValue(DepRelation);
							Mobile_User_Details.getRow(DepRow).createCell(2).setCellValue(Depgender);
							Mobile_User_Details.getRow(DepRow).createCell(3).setCellValue(DepAge);
							Mobile_User_Details.getRow(DepRow).createCell(4).setCellValue(DepDate_Of_Birth);
							Mobile_User_Details.getRow(DepRow).createCell(5).setCellValue(DepResiding_with_you);
							Mobile_User_Details.getRow(DepRow).createCell(6).setCellValue(DepDependant);
							Mobile_User_Details.getRow(DepRow).createCell(7).setCellValue(DepOccupation);
							Mobile_User_Details.getRow(DepRow).createCell(8).setCellValue(DepHobbies.toString().replace("[", "").replace("]", ""));
							Mobile_User_Details.getRow(DepRow).createCell(9).setCellValue(DepPANcard);
							Mobile_User_Details.getRow(DepRow).createCell(10).setCellValue(DepAadharCard);
							Mobile_User_Details.getRow(DepRow).createCell(11).setCellValue(DepHeight);
							Mobile_User_Details.getRow(DepRow).createCell(12).setCellValue(DepWeight);

						}
					}

					ex.MobileApplicationFileWrite();
					ds.idClick("ctl00_LinkButton1");
					i=ds.xTotalRecords("//table[@id='tblrp']/tbody/tr")+12;
					break;
				}
			}
		}
	}

	@Test(dependsOnMethods = "Mobile_Applicant_User_Details")
	public void CloseBrowser() {
		DriverSetup ds= new DriverSetup();
		ds.CloseBrowser();
	}




}
