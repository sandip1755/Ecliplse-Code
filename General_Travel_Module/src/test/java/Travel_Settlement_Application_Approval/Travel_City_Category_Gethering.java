package Travel_Settlement_Application_Approval;

import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Sheet;
import org.testng.annotations.Test;

import All_Travel_Module_Creation_Data_Classes.Travel_Application_Data;
import BaseSetup.DriverSetup;
import CommonClasses.TravelExcelFIleHandler;

public class Travel_City_Category_Gethering {

	static TravelExcelFIleHandler ex = new TravelExcelFIleHandler();
	static DriverSetup ds = new DriverSetup();

	@Test(dependsOnMethods = "Travel_Admin_Login", priority = 6)
	public static void City_Details_Data_Collection(List<String> CityDetails ) throws Exception {
		ds.ImpWait(3);
		String URL = Travel_Application_Data.get_Travel_Application_URL();
		String AdminLoginID = Travel_Application_Data.get_Travel_Admin_LoginID();

		ds.getURL(URL);
		ds.idSendkeys("txtusename", AdminLoginID);
		ds.idSendkeys("txtpassword", "ultimatixh4m5#");
		ds.idClick("btnlogin");

		ds.idDropDownSelect("ctl00_ContentPlaceHolder1_left_Emp_Search", "Employee Code");

		ds.xClick("//span[normalize-space()='Masters']");
		ds.xClick("//span[normalize-space()='Job Master']");
		ds.xClick("//span[normalize-space()='State/City Master']");

		Sheet Total_City_LIst = ex.TravelAdminGetSheet("Total_City_LIst");

		ds.idClick("__tab_ctl00_ContentPlaceHolder2_Tabbind_TabCitySearch");

		ds.idClick("ctl00_ContentPlaceHolder2_Tabbind_TabCitySearch_BtnShowAllCity");

		Thread.sleep(3000);
		
		

		int totalCities = CityDetails.size();
		Total_City_LIst.getRow(0).createCell(1).setCellValue(totalCities);
		
		for(int Rotation = 0;Rotation<totalCities;Rotation++) {
			ds.idDropDownSelectWithText("ctl00_ContentPlaceHolder2_ddl_Search", "City Name");
			ds.idSendkeys("ctl00_ContentPlaceHolder2_txtsearch_Loc", CityDetails.get(Rotation));
			ds.idClick("ctl00_ContentPlaceHolder2_btnsearch_Loc");
			ds.idClick("ctl00_ContentPlaceHolder2_btnsearch_Loc");			

			ds.LoadingPageWait();
			String recondsCount = ds.XpGetText("//div[@id='ctl00_ContentPlaceHolder2_Tabbind_TabCitySearch']//span[@class='selected-item-counter']");

			int TotalRecords =Integer.valueOf(recondsCount.split(" ")[0]);			

			for(int i=1;i<=TotalRecords;i++) {
				int row = i+1;

				String City_Name = ds.XpGetText("//table[@id='tblcityrp']//tr["+row+"]/td[2]/a");

				if(City_Name.equalsIgnoreCase(CityDetails.get(Rotation))) {
					String State_Name 	= ds.XpGetText("//table[@id='tblcityrp']//tr["+row+"]/td[3]/span");
					String Country_Name = ds.XpGetText("//table[@id='tblcityrp']//tr["+row+"]/td[4]/span");
					String City_Category= ds.XpGetText("//table[@id='tblcityrp']//tr["+row+"]/td[5]/span");
					 row = Total_City_LIst.getLastRowNum();
					Total_City_LIst.createRow(Rotation+2);
					Total_City_LIst.getRow(Rotation+2).createCell(0).setCellValue(City_Name);
					Total_City_LIst.getRow(Rotation+2).createCell(1).setCellValue(State_Name);
					Total_City_LIst.getRow(Rotation+2).createCell(2).setCellValue(Country_Name);
					Total_City_LIst.getRow(Rotation+2).createCell(3).setCellValue(City_Category);
					ex.TravelAdminFileWrite();
					break;
				}
			}
		}
		
		ds.xClick("//span[normalize-space()='Masters']");
		ds.xClick("//span[normalize-space()='Other Master']");
		ds.xClick("//span[normalize-space()='Country Master']");
		
		ArrayList<String> CountryList = new ArrayList<String>();
		int totalCountriesInExcel = (int)Total_City_LIst.getRow(0).getCell(1).getNumericCellValue();
		
		for(int i =1;i<=totalCountriesInExcel;i++) {
			String Country = Total_City_LIst.getRow(i+1).getCell(2).getStringCellValue();
			if(!CountryList.contains(Country)) {
				CountryList.add(Country);
			}
		}
		
		int totalUniqueContries = CountryList.size();
		for(int Countrys =0;Countrys<totalUniqueContries;Countrys++) {
			String Country = CountryList.get(Countrys);
			ds.idSendkeys("ctl00_ContentPlaceHolder2_txtsearch_Loc", Country);			
			ds.idClick("ctl00_ContentPlaceHolder2_btnsearch_Loc");
			ds.idClick("ctl00_ContentPlaceHolder2_btnsearch_Loc");
			
			Thread.sleep(6000);
			String recondsCount = ds.XpGetText("//div[@id='ctl00_ContentPlaceHolder2_pnlSearch']//span[@class='selected-item-counter']");
			int TotalRecords =Integer.valueOf(recondsCount.split(" ")[0]);
			for(int i=1;i<=TotalRecords;i++) {
				String Country_Name = ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td[2]/a");
				if(Country_Name.equalsIgnoreCase(CountryList.get(Countrys))) {
					String Country_Category= ds.XpGetText("//table[@id='tblrp']//tr["+i+"]/td[3]/span");
					
					for(int k=1;k<=totalCountriesInExcel;k++) {
						String ExcelCountry = Total_City_LIst.getRow(k+1).getCell(2).getStringCellValue();
						if(ExcelCountry.equalsIgnoreCase(Country_Name)) {
							Total_City_LIst.getRow(k+1).createCell(4).setCellValue(Country_Category);
						}
					}

					ex.TravelAdminFileWrite();
					break;
				}
			}
			
		}

	}








}
