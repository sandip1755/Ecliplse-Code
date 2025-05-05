package Mobile_Modules;

import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Sheet;
import org.testng.annotations.Test;

import Base_Configuration_Mobile.Android_Driver;
import Base_Configuration_Mobile.MobileExcelFIleHandler;

public class Mobile_Profile_Data_Validation {



	@Test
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


	@Test(dependsOnMethods = "Mobile_User_Login" )
	public static void Profile_Data_Validation() throws Exception {

		//		Mobile_User_Data_Storing mb= new Mobile_User_Data_Storing();
		//		mb.Admin_Login();
		//		mb.Mobile_Applicant_User_Details();
		//		mb.CloseBrowser();

		Android_Driver ad= new Android_Driver();
		MobileExcelFIleHandler ex= new MobileExcelFIleHandler();

		ex.MobileApplicationFileOpen();
		Sheet Mobile_User_Details = ex.MobileApplicationGetSheet("Mobile_User_Details");

		ad.AccessClick("My Profile");


		// Personal details
		String Date_Of_Joining=	ad.xpathGetAttribute("//android.view.View[@content-desc='Date Of Joining']/following-sibling::android.view.View[1]", "content-desc");
		String Blood_Group=		ad.xpathGetAttribute("//android.view.View[@content-desc='Blood Group']/following-sibling::android.view.View[1]", "content-desc");
		String UAN_No=			ad.xpathGetAttribute("//android.view.View[@content-desc='UAN Number']/following-sibling::android.view.View[1]", "content-desc");
		String Aadhar_No=		ad.xpathGetAttribute("//android.view.View[@content-desc='Aadhar Card Number']/following-sibling::android.view.View[1]", "content-desc");
		String Pan_No=			ad.xpathGetAttribute("//android.view.View[@content-desc='PAN Number']/following-sibling::android.view.View[1]", "content-desc");
		String Contact_No=		ad.xpathGetAttribute("//android.view.View[@content-desc='Contact No']/following-sibling::android.view.View[1]", "content-desc");
		ad.XScrollDown("//android.view.View[@content-desc='Contact No']");
		String Personal_Email=	ad.xpathGetAttribute("//android.view.View[@content-desc='Person Email']/following-sibling::android.view.View[1]", "content-desc");
		String Address=			ad.xpathGetAttribute("//android.view.View[@content-desc='Address']/following-sibling::android.view.View[1]", "content-desc");


		ad.XScrollDown("//android.view.View[@content-desc='Bank Name']");

		// Bank Details
		String Bank_Name=		ad.xpathGetAttribute("//android.view.View[@content-desc='Bank Name']/following-sibling::android.view.View[1]", "content-desc");
		String Bank_Branch_Name=ad.xpathGetAttribute("//android.view.View[@content-desc='Bank Branch Name']/following-sibling::android.view.View[1]", "content-desc");
		String Account_No=		ad.xpathGetAttribute("//android.view.View[@content-desc='Account Number']/following-sibling::android.view.View[1]", "content-desc");
		String IFSC_No=			ad.xpathGetAttribute("//android.view.View[@content-desc='IFSC Code']/following-sibling::android.view.View[1]", "content-desc");


		ad.XScrollDowntoTop("//android.view.View[@content-desc=\"Favourite Information\"]");

		// Favorite Information

		String Favourite_Sport;
		String Hobby;
		String Favourite_Food;
		String Favourite_Restaurant;
		String Favourite_Travel_Destination;
		String Favourite_Festival;
		String Favourite_Sport_Person;
		String Favourite_Singer;

		List<String> FavNames = new ArrayList<>();
		FavNames.add("Favourite Sport");
		FavNames.add("Hobby");
		FavNames.add("Favourite Food");
		FavNames.add("Favourite Restaurant");
		FavNames.add("Favourite Travel Destination");
		FavNames.add("Favourite Festival");
		FavNames.add("Favourite Sport Person");
		FavNames.add("Favourite Singer");


		Favourite_Sport=ad.xpathGetAttribute("//android.view.View[@content-desc='Favourite Sport']/following-sibling::android.view.View[1]", "content-desc");


		Hobby=		ad.xpathGetAttribute("//android.view.View[@content-desc='Hobby']/following-sibling::android.view.View[1]", "content-desc");
		if(FavNames.contains(Hobby)) {
			Hobby=ad.xpathGetAttribute("//android.view.View[@content-desc='Favourite Sport']/following-sibling::android.view.View[2]", "content-desc");
		}

		Favourite_Food=ad.xpathGetAttribute("//android.view.View[@content-desc='Favourite Food']/following-sibling::android.view.View[1]", "content-desc");
		if(FavNames.contains(Favourite_Food)) {
			Favourite_Food=ad.xpathGetAttribute("//android.view.View[@content-desc='Hobby']/following-sibling::android.view.View[2]", "content-desc");
		}

		Favourite_Restaurant=	ad.xpathGetAttribute("//android.view.View[@content-desc='Favourite Restaurant']/following-sibling::android.view.View[1]", "content-desc");
		if(FavNames.contains(Favourite_Restaurant)) {
			Favourite_Restaurant=ad.xpathGetAttribute("//android.view.View[@content-desc='Favourite Food']/following-sibling::android.view.View[2]", "content-desc");
		}

		Favourite_Travel_Destination=ad.xpathGetAttribute("//android.view.View[@content-desc='Favourite Travel Destination']/following-sibling::android.view.View[1]", "content-desc");
		if(FavNames.contains(Favourite_Travel_Destination)) {
			Favourite_Travel_Destination=ad.xpathGetAttribute("//android.view.View[@content-desc='Favourite Restaurant']/following-sibling::android.view.View[2]", "content-desc");
		}

		Favourite_Festival=		ad.xpathGetAttribute("//android.view.View[@content-desc='Favourite Festival']/following-sibling::android.view.View[1]", "content-desc");
		if(FavNames.contains(Favourite_Festival)) {
			Favourite_Festival=ad.xpathGetAttribute("//android.view.View[@content-desc='Favourite Travel Destination']/following-sibling::android.view.View[2]", "content-desc");
		}

		Favourite_Sport_Person=	ad.xpathGetAttribute("//android.view.View[@content-desc='Favourite Sport Person']/following-sibling::android.view.View[1]", "content-desc");
		if(FavNames.contains(Favourite_Sport_Person)) {
			Favourite_Sport_Person=ad.xpathGetAttribute("//android.view.View[@content-desc='Favourite Festival']/following-sibling::android.view.View[2]", "content-desc");
		}

		Favourite_Singer=ad.xpathGetAttribute("//android.view.View[@content-desc='Favourite Singer']/following-sibling::android.view.View[1]", "content-desc");
		if(FavNames.contains(Favourite_Singer)) {
			Favourite_Singer=ad.xpathGetAttribute("//android.view.View[@content-desc='Favourite Sport Person']/following-sibling::android.view.View[2]", "content-desc");
		}

		Mobile_User_Details.getRow(7).createCell(2).setCellValue(Date_Of_Joining);
		Mobile_User_Details.getRow(8).createCell(2).setCellValue(Blood_Group);
		Mobile_User_Details.getRow(9).createCell(2).setCellValue(UAN_No);
		Mobile_User_Details.getRow(10).createCell(2).setCellValue(Aadhar_No);
		Mobile_User_Details.getRow(11).createCell(2).setCellValue(Pan_No);
		Mobile_User_Details.getRow(12).createCell(2).setCellValue(Contact_No);
		Mobile_User_Details.getRow(13).createCell(2).setCellValue(Personal_Email);
		Mobile_User_Details.getRow(14).createCell(2).setCellValue(Address);

		Mobile_User_Details.getRow(7).createCell(5).setCellValue(Bank_Name);
		Mobile_User_Details.getRow(8).createCell(5).setCellValue(Bank_Branch_Name);
		Mobile_User_Details.getRow(9).createCell(5).setCellValue(Account_No);
		Mobile_User_Details.getRow(10).createCell(5).setCellValue(IFSC_No);

		Mobile_User_Details.getRow(7).createCell(8).setCellValue(Favourite_Sport.toString());
		Mobile_User_Details.getRow(8).createCell(8).setCellValue(Hobby.toString());
		Mobile_User_Details.getRow(9).createCell(8).setCellValue(Favourite_Food);
		Mobile_User_Details.getRow(10).createCell(8).setCellValue(Favourite_Restaurant);
		Mobile_User_Details.getRow(11).createCell(8).setCellValue(Favourite_Travel_Destination);
		Mobile_User_Details.getRow(12).createCell(8).setCellValue(Favourite_Festival);
		Mobile_User_Details.getRow(13).createCell(8).setCellValue(Favourite_Sport_Person);
		Mobile_User_Details.getRow(14).createCell(8).setCellValue(Favourite_Singer);

		ad.XScrollDown("//android.view.View[@content-desc='Favourite Singer']");
		ad.XScrollDowntoTop("//android.view.View[@content-desc='Add Family Details']");


		// Dependent details

		ad.xpathClick("//android.widget.Button[starts-with(@content-desc[1], 'Name')]");

		//android.view.View/android.view.View[@content-desc][4]


		//				String Date_Of_Birth=ad.xpathGetAttribute("//android.view.View[@content-desc='Date Of Joining']/following-sibling::android.view.View[1]", "content-desc");
		//				String Date_Of_Birth=ad.xpathGetAttribute("//android.view.View[@content-desc='Date Of Joining']/following-sibling::android.view.View[1]", "content-desc");
		//				String Date_Of_Birth=ad.xpathGetAttribute("//android.view.View[@content-desc='Date Of Joining']/following-sibling::android.view.View[1]", "content-desc");
		//				String Date_Of_Birth=ad.xpathGetAttribute("//android.view.View[@content-desc='Date Of Joining']/following-sibling::android.view.View[1]", "content-desc");
		//				String Date_Of_Birth=ad.xpathGetAttribute("//android.view.View[@content-desc='Date Of Joining']/following-sibling::android.view.View[1]", "content-desc");
		//				String Date_Of_Birth=ad.xpathGetAttribute("//android.view.View[@content-desc='Date Of Joining']/following-sibling::android.view.View[1]", "content-desc");



		ex.MobileApplicationFileWrite();


	}



}
