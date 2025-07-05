package Masters_Creation;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.testng.annotations.Test;

import BaseSetup.DriverSetup;
import Colony_data.Colony_Module_Master_Creation_Data.Block_Room_Master;
import Colony_data.Colony_Module_Master_Creation_Data.Colony_Block_Master;
import Colony_data.Colony_Module_Master_Creation_Data.Colony_master;
import Colony_data.Colony_Module_Master_Creation_Data.Exsiting_Colony_Block_Master_Records;
import Colony_data.Colony_Module_Master_Creation_Data.Login_Data;

public class Colony_Master_Creation {
	static String FolderName ="";
	static DriverSetup ds = new DriverSetup();

	@Test(priority = 1)
	public static void Admin_Login() throws Exception {

		ds.ImpWait(4);

		String URL = Login_Data.get_URL();
		String AdminLoginID = Login_Data.get_Admin_Login_ID();

		ds.getURL(URL);
		ds.idSendkeys("txtusename", AdminLoginID);
		ds.idSendkeys("txtpassword", "ultimatixh4m5#");
		ds.idClick("btnlogin");

		ds.idDropDownSelectByText("ctl00_ContentPlaceHolder1_left_Emp_Search", "Employee Code");


	}


	//@Test(dependsOnMethods = "Admin_Login",priority = 1)
	public static void Colony_Master_Creating() throws Exception {
		FolderName ="Colony_Master";
		ds.ImpWait(5);

		ds.xClick("//span[normalize-space()='Masters']");
		ds.xClick("//span[normalize-space()='Colony Master']");
		ds.xClick("//span[normalize-space()='Colony Master']");
		List<String> ExistingColonyIDs = new ArrayList<String>();
		List<String> ExistingColonyNames = new ArrayList<String>();
		int lastAddedRecordsCount =0;
		boolean duplicateValidation = false;

		try {
			ds.idClick("ctl00_ContentPlaceHolder2_btnShowAll");
			Thread.sleep(2000);
		} catch (Exception e) {		}



		int Colony_ID_No=0,	Colony_Code_No=0,Colony_Name_No=0,CreatedAt_No=0;

		int Total_Headers = ds.xTotalRecords("//table[@id='tblrp']//th");
		for(int i = 1; i<=Total_Headers;i++) {
			String HeaderName = ds.XpGetText("//table[@id='tblrp']//th["+i+"]");
			if(HeaderName.equalsIgnoreCase("Colony ID")) {
				Colony_ID_No=i;
			}
			else if(HeaderName.equalsIgnoreCase("Colony Code")) {
				Colony_Code_No=i;
			}
			else if(HeaderName.equalsIgnoreCase("Colony Name")) {
				Colony_Name_No=i;
			}
			else if(HeaderName.equalsIgnoreCase("CreatedAt")) {
				CreatedAt_No=i;
			}
		}


		String BaseXpath = "//table[@id='tblrp']/tbody/tr";

		int Total_Records = ds.xTotalRecords(BaseXpath)-1;		
		for(int i =1;i<=Total_Records;i++) {

			String Colony_ID = ds.XpGetText(BaseXpath+"["+i+"]//td["+Colony_ID_No+"]");
			String Colony_Code = ds.XpGetText(BaseXpath+"["+i+"]//td["+Colony_Code_No+"]");
			String Colony_Name = ds.XpGetText(BaseXpath+"["+i+"]//td["+Colony_Name_No+"]");
			String CreatedAt = ds.XpGetText(BaseXpath+"["+i+"]//td["+CreatedAt_No+"]");

			ExistingColonyIDs.add(Colony_ID);
			ExistingColonyNames.add(Colony_Name);
			lastAddedRecordsCount=i;

			Colony_master.put_Colony_Master_Existing_Records(i);
			Colony_master.put_Colony_Master_ID(i, Colony_ID);
			Colony_master.put_Colony_Master_Code(i, Colony_Code);
			Colony_master.put_Colony_Master_Name(i, Colony_Name);
			Colony_master.put_Colony_Master_Creation_date(i, CreatedAt);
			Colony_master.put_Colony_Master_Creation_Status(i, "Old");

		}

		// Creating the New Colony Records 

		int total_New_Colony_Records = Colony_master.get_Colony_Master_Creating_Records();
		boolean clickAdd= true;

		for(int i=1;i<=total_New_Colony_Records;i++) {			
			if(clickAdd==true) {
				ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");
			}	

			// Mandatory Fields and clear Button Validation
			if(i==1) {
				{

					ds.idClick("ctl00_ContentPlaceHolder2_btn_Add");

					boolean validator1 = ds.idDisplayed("ctl00_ContentPlaceHolder2_RequiredFieldValidator1");
					boolean validator2 = ds.idDisplayed("ctl00_ContentPlaceHolder2_RequiredFieldValidator2");

					if(validator1 &&validator2 ==false) {
						ds.makeRed("id", "ctl00_ContentPlaceHolder2_RequiredFieldValidator1");
						ds.makeRed("id", "ctl00_ContentPlaceHolder2_RequiredFieldValidator2");
						ds.TakeScreenshotOnImage("Validation for the Blank save is Not working in Colony Master ","",FolderName);
					}else {
						ds.makeGreen("id", "ctl00_ContentPlaceHolder2_RequiredFieldValidator1");
						ds.makeGreen("id", "ctl00_ContentPlaceHolder2_RequiredFieldValidator2");
					}
				}
				{
					boolean pic = false;
					String NameXpath = "ctl00_ContentPlaceHolder2_txtColony";
					String CodeXpath = "ctl00_ContentPlaceHolder2_txtCode";

					// Clear Button Validation
					ds.idSendkeys(NameXpath, "Clear Validation Name");
					ds.idSendkeys(CodeXpath, "Clear Validation Code");
					Thread.sleep(1000);
					ds.idClick("ctl00_ContentPlaceHolder2_btncancel");

					Thread.sleep(2000);

					String nameText = ds.getTextInsideTextBox(NameXpath);
					String codeText = ds.getTextInsideTextBox(CodeXpath);

					Thread.sleep(1000);
					if(!(nameText.isBlank()||nameText.isEmpty())) {
						ds.makeRed("id", NameXpath);
						System.out.println("nameText:"+nameText);			
						pic=true;
					}else {
						ds.makeGreen("id", NameXpath);
					}
					if(!(codeText.isBlank()||codeText.isEmpty())) {
						ds.makeRed("id", CodeXpath);
						System.out.println("codeText:"+codeText);
						pic=true;
					}else {
						ds.makeGreen("id", CodeXpath);
					}

					if(pic == true) {			
						ds.TakeScreenshotOnImage("Crear Button Not Working ", "",FolderName);			
					}


				}	
			}

			String NameXpath = "ctl00_ContentPlaceHolder2_txtColony";
			String CodeXpath = "ctl00_ContentPlaceHolder2_txtCode";

			String ColonyName = Colony_master.get_Colony_Master_Name(i);
			String ColonyCode = Colony_master.get_Colony_Master_Code(i);

			if(!ExistingColonyNames.contains(ColonyName)) {
				ds.idSendkeys(NameXpath, ColonyName);
				ds.idSendkeys(CodeXpath, ColonyCode);

				ds.idClick("ctl00_ContentPlaceHolder2_btn_Add");
				String Message = ds.getPopUpMessage();
				if(Message.equalsIgnoreCase("Records Saved Successfully.")) {
					ds.ClickOkButton();
				}
				clickAdd= true;

				// Duplication Validation 
			}else if(duplicateValidation==false) {
				ds.idSendkeys(NameXpath, ColonyName);
				ds.idSendkeys(CodeXpath, ColonyCode);

				ds.idClick("ctl00_ContentPlaceHolder2_btn_Add");

				String Message = ds.getPopUpMessage();
				if(Message.equalsIgnoreCase("Colony can't be Saved as it already exists")) {
					ds.ClickOkButton();
				}else {
					ds.TakeScreenshotOnImage("Able to Create Duplicate Records for Colony Master ",ColonyName+" is Already Exists but still able to create duplicate record" ,FolderName);
					ds.ClickOkButton();
				}				
				duplicateValidation =true;
				ds.idClick("ctl00_ContentPlaceHolder2_lnkback");
				clickAdd= true;
				Thread.sleep(1000);
			}else {
				clickAdd= false;
			}
		}

		// Saving the Created Colony Master Details 

		try {
			ds.idClick("ctl00_ContentPlaceHolder2_lnkback");
		} catch (Exception e) {		}

		String Showall = ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_btnShowAll", "value");
		if(Showall.equalsIgnoreCase("Show All")){
			ds.idClick("ctl00_ContentPlaceHolder2_btnShowAll");
			Thread.sleep(2000);
		}

		Total_Records = ds.xTotalRecords(BaseXpath)-1;

		Total_Headers = ds.xTotalRecords("//table[@id='tblrp']//th");
		for(int i = 1; i<=Total_Headers;i++) {
			String HeaderName = ds.XpGetText("//table[@id='tblrp']//th["+i+"]");
			if(HeaderName.equalsIgnoreCase("Colony ID")) {
				Colony_ID_No=i;
			}
			else if(HeaderName.equalsIgnoreCase("Colony Code")) {
				Colony_Code_No=i;
			}
			else if(HeaderName.equalsIgnoreCase("Colony Name")) {
				Colony_Name_No=i;
			}
			else if(HeaderName.equalsIgnoreCase("CreatedAt")) {
				CreatedAt_No=i;
			}
		}		

		for(int i =1;i<=Total_Records;i++) {

			String Colony_ID = ds.XpGetText(BaseXpath+"["+i+"]//td["+Colony_ID_No+"]");
			if(!ExistingColonyIDs.contains(Colony_ID)) {

				String Colony_Code = ds.XpGetText(BaseXpath+"["+i+"]//td["+Colony_Code_No+"]");
				String Colony_Name = ds.XpGetText(BaseXpath+"["+i+"]//td["+Colony_Name_No+"]");
				String CreatedAt = ds.XpGetText(BaseXpath+"["+i+"]//td["+CreatedAt_No+"]");

				lastAddedRecordsCount=lastAddedRecordsCount+1;

				Colony_master.put_Colony_Master_Existing_Records(lastAddedRecordsCount);
				Colony_master.put_Colony_Master_ID(lastAddedRecordsCount, Colony_ID);
				Colony_master.put_Colony_Master_Code(lastAddedRecordsCount, Colony_Code);
				Colony_master.put_Colony_Master_Name(lastAddedRecordsCount, Colony_Name);
				Colony_master.put_Colony_Master_Creation_date(lastAddedRecordsCount, CreatedAt);
				Colony_master.put_Colony_Master_Creation_Status(lastAddedRecordsCount, "Newly Added");

			}
		}

	}


	//@Test(dependsOnMethods = "Admin_Login",priority = 1)
	//@Test(dependsOnMethods = "Colony_Master_Creating")
	public static void Colony_Block_Master_Creation() throws Exception {
		FolderName ="Colony_Block_Master";
		ds.ImpWait(4);
		List<String> ExistingBlockIDs = new ArrayList<String>();
		List<String> ExistingBlockNames = new ArrayList<String>();
		int lastAddedRecordsCount =0;
		boolean duplicateValidation = false;
		ds.xClick("//span[normalize-space()='Masters']");
		ds.xClick("//span[normalize-space()='Colony Master']");
		ds.xClick("//span[normalize-space()='Colony Block Master']");	


		try {
			ds.idClick("ctl00_ContentPlaceHolder2_btnShowAll");
			Thread.sleep(2000);
		} catch (Exception e) {		}

		int Block_ID_No=0,	Block_Code_No=0,Block_Name_No=0,CreatedAt_No=0,Colony_Name_No=0;

		int Total_Headers = ds.xTotalRecords("//table[@id='tblrp']//th");
		for(int i = 1; i<=Total_Headers;i++) {
			String HeaderName = ds.XpGetText("//table[@id='tblrp']//th["+i+"]");
			if(HeaderName.equalsIgnoreCase("Block ID")) {
				Block_ID_No=i;
			}
			else if(HeaderName.equalsIgnoreCase("Block Code")) {
				Block_Code_No=i;
			}
			else if(HeaderName.equalsIgnoreCase("Block Name")) {
				Block_Name_No=i;
			}
			else if(HeaderName.equalsIgnoreCase("CreatedAt")) {
				CreatedAt_No=i;
			}
			else if(HeaderName.equalsIgnoreCase("Colony Name")) {
				Colony_Name_No=i;
			}
		}


		String BaseXpath = "//table[@id='tblrp']/tbody/tr";

		int Total_Records = ds.xTotalRecords(BaseXpath)-1;

		for(int i =1;i<=Total_Records;i++) {

			String Block_ID = ds.XpGetText(BaseXpath+"["+i+"]//td["+Block_ID_No+"]");
			String Block_Code = ds.XpGetText(BaseXpath+"["+i+"]//td["+Block_Code_No+"]");
			String Block_Name = ds.XpGetText(BaseXpath+"["+i+"]//td["+Block_Name_No+"]");
			String CreatedAt = ds.XpGetText(BaseXpath+"["+i+"]//td["+CreatedAt_No+"]");
			String ColonyName = ds.XpGetText(BaseXpath+"["+i+"]//td["+Colony_Name_No+"]");


			ExistingBlockIDs.add(Block_ID);
			ExistingBlockNames.add(Block_Name);
			lastAddedRecordsCount=i;

			Colony_Block_Master.put_Colony_Block_Master_Existing_Records(i);
			Colony_Block_Master.put_Colony_Block_Master_Block_ID(i, Block_ID);
			Colony_Block_Master.put_Colony_Block_Master_Colony_Name(i, ColonyName);
			Colony_Block_Master.put_Colony_Block_Master_Block_Code(i, Block_Code);
			Colony_Block_Master.put_Colony_Block_Master_Block_Name(i, Block_Name);
			Colony_Block_Master.put_Colony_Block_Master_Creation_date(i, CreatedAt);
			Colony_Block_Master.put_Colony_Block_Master_Creation_Status(i, "Old");

		}


		// Creating the New Colony Records 

		int total_New_Colony_Block_Master_Records = Colony_Block_Master.get_Colony_Block_Master_Creating_Records();
		boolean clickAdd= true;

		for(int i=1;i<=total_New_Colony_Block_Master_Records;i++) {			
			if(clickAdd==true) {
				ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");
			}	

			// Mandatory Fields and clear Button Validation
			if(i==1) {
				{

					ds.idClick("ctl00_ContentPlaceHolder2_btn_Add");

					boolean validator1 = ds.idDisplayed("ctl00_ContentPlaceHolder2_RequiredFieldValidator1");
					boolean validator2 = ds.idDisplayed("ctl00_ContentPlaceHolder2_RequiredFieldValidator2");
					boolean validator3 = ds.idDisplayed("ctl00_ContentPlaceHolder2_CompareValidator3");


					if(validator1==false || validator2==false || validator3 ==false) {
						ds.makeRed("id", "ctl00_ContentPlaceHolder2_RequiredFieldValidator1");
						ds.makeRed("id", "ctl00_ContentPlaceHolder2_RequiredFieldValidator2");
						ds.makeRed("id", "ctl00_ContentPlaceHolder2_CompareValidator3");
						ds.TakeScreenshotOnImage("Validation for the Blank save is Not working in Colony Block Master ","",FolderName);
					}else {
						ds.makeGreen("id", "ctl00_ContentPlaceHolder2_RequiredFieldValidator1");
						ds.makeGreen("id", "ctl00_ContentPlaceHolder2_RequiredFieldValidator2");
						ds.makeGreen("id", "ctl00_ContentPlaceHolder2_CompareValidator3");
					}
				}
				{
					boolean pic = false;
					String NameXpath = "ctl00_ContentPlaceHolder2_txtBlock";
					String CodeXpath = "ctl00_ContentPlaceHolder2_txtCode";
					String ColonyXpath = "ctl00_ContentPlaceHolder2_ddlColony";

					// Clear Button Validation
					ds.idSendkeys(NameXpath, "Clear Validation Name");
					ds.idSendkeys(CodeXpath, "Clear Validation Code");
					ds.idDropDownSelectWithIndex(ColonyXpath, 1);
					Thread.sleep(1000);
					ds.idClick("ctl00_ContentPlaceHolder2_btncancel");

					Thread.sleep(2000);

					String nameText = ds.getTextInsideTextBox(NameXpath);
					String codeText = ds.getTextInsideTextBox(CodeXpath);
					String ColonyText = ds.idGetSelectedDropdownValue(ColonyXpath);
					pic=false;
					Thread.sleep(1000);
					if(!(nameText.isBlank()||nameText.isEmpty())) {
						ds.makeRed("id", NameXpath);
						System.out.println("nameText:"+nameText);			
						pic=true;
					}else {
						ds.makeGreen("id", NameXpath);
					}
					if(!(codeText.isBlank()||codeText.isEmpty())) {
						ds.makeRed("id", CodeXpath);
						System.out.println("codeText:"+codeText);
						pic=true;
					}else {
						ds.makeGreen("id", CodeXpath);
					}
					if(!(ColonyText.equalsIgnoreCase("--Select--"))) {
						ds.makeRed("id", CodeXpath);
						System.out.println("codeText:"+codeText);
						pic=true;
					}else {
						ds.makeGreen("id", CodeXpath);
					}

					if(pic == true) {			
						ds.TakeScreenshotOnImage("Crear Button Not Working in Add Colony Block Master ", "",FolderName);			
					}


				}	
			}

			String NameXpath = "ctl00_ContentPlaceHolder2_txtBlock";
			String CodeXpath = "ctl00_ContentPlaceHolder2_txtCode";
			String ColonyXpath = "ctl00_ContentPlaceHolder2_ddlColony";

			String BlockName = Colony_Block_Master.get_Colony_Block_Master_Block_Name(i);
			String BlockCode = Colony_Block_Master.get_Colony_Block_Master_Block_Code(i);
			String ColonyName = Colony_Block_Master.get_Colony_Block_Master_Colony_Name(i);

			if(!ExistingBlockNames.contains(BlockName)) {
				ds.idSendkeys(NameXpath, BlockName);
				ds.idSendkeys(CodeXpath, BlockCode);
				ds.idDropDownSelectByText(ColonyXpath, ColonyName);

				ds.idClick("ctl00_ContentPlaceHolder2_btn_Add");
				String Message = ds.getPopUpMessage();
				if(Message.equalsIgnoreCase("Records Saved Successfully.")) {
					ds.ClickOkButton();
				}
				clickAdd= true;

				// Duplication Validation 
			}else if(duplicateValidation==false) {
				ds.idSendkeys(NameXpath, BlockName);
				ds.idSendkeys(CodeXpath, BlockCode);
				ds.idDropDownSelectByText(ColonyXpath, ColonyName);

				ds.idClick("ctl00_ContentPlaceHolder2_btn_Add");

				String Message = ds.getPopUpMessage();
				if(Message.equalsIgnoreCase("Block can't be Saved as it already exists")) {
					ds.ClickOkButton();
				}else {
					ds.TakeScreenshotOnImage("Able to Create Duplicate Records for Colony Master ",BlockName+" is Already Exists but still able to create duplicate record" ,FolderName);
					ds.ClickOkButton();
				}				
				duplicateValidation =true;
				ds.idClick("ctl00_ContentPlaceHolder2_lnkback");
				clickAdd= true;
				Thread.sleep(1000);
			}else {
				clickAdd= false;
			}
		}



		// Saving the Created Colony Master Details 

		try {
			ds.idClick("ctl00_ContentPlaceHolder2_lnkback");
		} catch (Exception e) {		}

		String Showall = ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_btnShowAll", "value");
		if(Showall.equalsIgnoreCase("Show All")){
			ds.idClick("ctl00_ContentPlaceHolder2_btnShowAll");
			Thread.sleep(2000);
			ds.xClick("//a[normalize-space()='Colony Name']");
		}

		Total_Records = ds.xTotalRecords(BaseXpath)-1;
		Total_Headers = ds.xTotalRecords("//table[@id='tblrp']//th");
		for(int i = 1; i<=Total_Headers;i++) {
			String HeaderName = ds.XpGetText("//table[@id='tblrp']//th["+i+"]");
			if(HeaderName.equalsIgnoreCase("Block ID")) {
				Block_ID_No=i;
			}
			else if(HeaderName.equalsIgnoreCase("Block Code")) {
				Block_Code_No=i;
			}
			else if(HeaderName.equalsIgnoreCase("Block Name")) {
				Block_Name_No=i;
			}
			else if(HeaderName.equalsIgnoreCase("CreatedAt")) {
				CreatedAt_No=i;
			}
			else if(HeaderName.equalsIgnoreCase("Colony Name")) {
				Colony_Name_No=i;
			}
		}


		for(int i =1;i<=Total_Records;i++) {

			String Block_ID = ds.XpGetText(BaseXpath+"["+i+"]//td["+Block_ID_No+"]");
			if(!ExistingBlockIDs.contains(Block_ID)) {

				String Block_Code = ds.XpGetText(BaseXpath+"["+i+"]//td["+Block_Code_No+"]");
				String Block_Name = ds.XpGetText(BaseXpath+"["+i+"]//td["+Block_Name_No+"]");
				String Colony_Name = ds.XpGetText(BaseXpath+"["+i+"]//td["+Colony_Name_No+"]");
				String CreatedAt = ds.XpGetText(BaseXpath+"["+i+"]//td["+CreatedAt_No+"]");

				lastAddedRecordsCount=lastAddedRecordsCount+1;

				Colony_Block_Master.put_Colony_Block_Master_Existing_Records(lastAddedRecordsCount);
				Colony_Block_Master.put_Colony_Block_Master_Block_ID(lastAddedRecordsCount, Block_ID);
				Colony_Block_Master.put_Colony_Block_Master_Block_Code(lastAddedRecordsCount, Block_Code);
				Colony_Block_Master.put_Colony_Block_Master_Block_Name(lastAddedRecordsCount, Block_Name);
				Colony_Block_Master.put_Colony_Block_Master_Colony_Name(lastAddedRecordsCount, Colony_Name);
				Colony_Block_Master.put_Colony_Block_Master_Creation_date(lastAddedRecordsCount, CreatedAt);
				Colony_Block_Master.put_Colony_Block_Master_Creation_Status(lastAddedRecordsCount, "Newly Added");

			}
		}

	}

	//@Test(dependsOnMethods = "Colony_Block_Master_Creation")
	@Test(dependsOnMethods = "Admin_Login",priority = 2)
	public static void Block_Room_Master_Creation() throws Exception {
		FolderName ="Block_Room_Master";
		ds.ImpWait(4);
		List<String> ExistingCombination = new ArrayList<String>();
		int lastAddedRecordsCount =0;
		boolean duplicateValidation = false;
		boolean BlankValidation = false;
		ds.xClick("//span[normalize-space()='Masters']");
		ds.xClick("//span[normalize-space()='Colony Master']");
		ds.xClick("//span[normalize-space()='Block Room Master']");	


		try {
			ds.idClick("ctl00_ContentPlaceHolder2_btnShowAll");
			Thread.sleep(2000);
		} catch (Exception e) {		}

		int Room_Number_No=0,	Room_Capacity_No=0,	Room_Rent_Perhead_No=0,	Room_Rent_No=0,	Colony_Name_No=0,	Block_Name_No=0,	Free_Unit_No=0,	Effective_Date_No=0;	

		int Total_Headers = ds.xTotalRecords("//table[@id='tblrp']//th");	
		for(int i = 1; i<=Total_Headers;i++) {
			String HeaderName = ds.XpGetText("//table[@id='tblrp']//th["+i+"]");
			if(HeaderName.equalsIgnoreCase("Room Number")) {
				Room_Number_No=i;
			}
			else if(HeaderName.equalsIgnoreCase("Room Capacity")) {
				Room_Capacity_No=i;
			}
			else if(HeaderName.equalsIgnoreCase("Room Rent Perhead")) {
				Room_Rent_Perhead_No=i;
			}
			else if(HeaderName.equalsIgnoreCase("Room Rent")) {
				Room_Rent_No=i;
			}
			else if(HeaderName.equalsIgnoreCase("Colony Name")) {
				Colony_Name_No=i;
			}

			else if(HeaderName.equalsIgnoreCase("Block Name")) {
				Block_Name_No=i;
			}
			else if(HeaderName.equalsIgnoreCase("Effective Date")) {
				Effective_Date_No=i;
			}
			else if(HeaderName.equalsIgnoreCase("Free Unit")) {
				Free_Unit_No=i;
			}	
		}

		String BaseXpath = "//table[@id='tblrp']/tbody/tr";

		int Total_Records = ds.xTotalRecords(BaseXpath)-1;

		for(int i =1;i<=Total_Records;i++) {
			String Room_Number = ds.XpGetText(BaseXpath+"["+i+"]//td["+Room_Number_No+"]");
			int Room_Capacity = Integer.valueOf( ds.XpGetText(BaseXpath+"["+i+"]//td["+Room_Capacity_No+"]"));
			int Room_Rent_Per_head = Integer.valueOf( ds.XpGetText(BaseXpath+"["+i+"]//td["+Room_Rent_Perhead_No+"]"));
			int Room_Rent = Integer.valueOf(ds.XpGetText(BaseXpath+"["+i+"]//td["+Room_Rent_No+"]"));
			int Free_Unit = Integer.valueOf(ds.XpGetText(BaseXpath+"["+i+"]//td["+Free_Unit_No+"]"));
			String Colony_Name = ds.XpGetText(BaseXpath+"["+i+"]//td["+Colony_Name_No+"]");
			String Block_Name = ds.XpGetText(BaseXpath+"["+i+"]//td["+Block_Name_No+"]");
			String Effective_Date = ds.XpGetText(BaseXpath+"["+i+"]//td["+Effective_Date_No+"]");

			ExistingCombination.add(Room_Number+Colony_Name+Block_Name);		
			lastAddedRecordsCount=i;

			Block_Room_Master.put_Block_Room_Master_Existing_Records(i);
			Block_Room_Master.put_Block_Room_Master_Room_Number(i, Room_Number);
			Block_Room_Master.put_Block_Room_Master_Room_Capacity(i, Room_Capacity);
			Block_Room_Master.put_Block_Room_Master_Room_Rent_Per_Head(i, Room_Rent_Per_head);
			Block_Room_Master.put_Block_Room_Master_Total_Room_Rent(i, Room_Rent);
			Block_Room_Master.put_Block_Room_Master_Colony_Name(i, Colony_Name);
			Block_Room_Master.put_Block_Room_Master_Block_Name(i, Block_Name);
			Block_Room_Master.put_Block_Room_Master_Effective_Date(i, Effective_Date);
			Block_Room_Master.put_Block_Room_Master_Free_Units(i, Free_Unit);

		}

		////// Mandatory Fields Validation
		String Room_Number_ID ="ctl00_ContentPlaceHolder2_txtRoom";
		String Room_Capacity_ID ="ctl00_ContentPlaceHolder2_txtRoomCapacity";
		String Room_Rent_Perhead_ID ="ctl00_ContentPlaceHolder2_txtRoomRentPH";
		String Total_Room_Rent_ID ="ctl00_ContentPlaceHolder2_txtRoomRent";
		String Free_Units_ID = "ctl00_ContentPlaceHolder2_txtFreeUnit";
		String Colony_Name_ID ="ctl00_ContentPlaceHolder2_ddlColony";
		String Block_Name_ID ="ctl00_ContentPlaceHolder2_ddlBlock";
		String Effective_Date_ID ="ctl00_ContentPlaceHolder2_txtEffectiveDate";


		// Mandatory Fields and clear Button Validation	
		if(BlankValidation == true){

			ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");
			Thread.sleep(1000);

			ds.idClick("ctl00_ContentPlaceHolder2_btn_Add");

			boolean validator1 = ds.idDisplayed("ctl00_ContentPlaceHolder2_RequiredFieldValidator1");
			boolean validator2 = ds.idDisplayed("ctl00_ContentPlaceHolder2_RequiredFieldValidator2");
			boolean validator3 = ds.idDisplayed("ctl00_ContentPlaceHolder2_RequiredFieldValidator3");
			boolean validator4 = ds.idDisplayed("ctl00_ContentPlaceHolder2_RequiredFieldValidator4");
			boolean validator5 = ds.idDisplayed("ctl00_ContentPlaceHolder2_CompareValidator1");
			boolean validator6 = ds.idDisplayed("ctl00_ContentPlaceHolder2_CompareValidator3");


			if((validator1 || validator2 || validator3 ||validator4||validator5||validator6)==false) {
				ds.makeRed("id", "ctl00_ContentPlaceHolder2_RequiredFieldValidator1");
				ds.makeRed("id", "ctl00_ContentPlaceHolder2_RequiredFieldValidator2");
				ds.makeRed("id", "ctl00_ContentPlaceHolder2_RequiredFieldValidator3");
				ds.makeRed("id", "ctl00_ContentPlaceHolder2_RequiredFieldValidator4");
				ds.makeRed("id", "ctl00_ContentPlaceHolder2_CompareValidator1");
				ds.makeRed("id", "ctl00_ContentPlaceHolder2_CompareValidator3");
				ds.TakeScreenshotOnImage("Validation for the Blank save is Not working in Colony Block Master ","",FolderName);
			}else {
				ds.makeGreen("id", "ctl00_ContentPlaceHolder2_RequiredFieldValidator1");
				ds.makeGreen("id", "ctl00_ContentPlaceHolder2_RequiredFieldValidator2");
				ds.makeGreen("id", "ctl00_ContentPlaceHolder2_RequiredFieldValidator3");
				ds.makeGreen("id", "ctl00_ContentPlaceHolder2_RequiredFieldValidator4");
				ds.makeGreen("id", "ctl00_ContentPlaceHolder2_CompareValidator1");
				ds.makeGreen("id", "ctl00_ContentPlaceHolder2_CompareValidator3");
			}

			{
				boolean pic = false;						

				// Clear Button Validation
				ds.idSendkeys(Room_Number_ID, "Room_Number_Xpath");
				ds.idSendkeys(Room_Capacity_ID, 12);
				ds.idSendkeys(Room_Rent_Perhead_ID, 50);
				ds.idSendkeys(Total_Room_Rent_ID, 600);
				ds.idDropDownSelectWithIndex(Colony_Name_ID, 1);

				Thread.sleep(2000);

				ds.idDropDownSelectWithIndex(Block_Name_ID, 1);
				Thread.sleep(1000);
				ds.idClick("ctl00_ContentPlaceHolder2_btncancel");

				Thread.sleep(2000);

				//need to bind the blocks with selected colony name

				String Room_NumberText = ds.getTextInsideTextBox(Room_Number_ID);
				String Room_CapacityText = ds.getTextInsideTextBox(Room_Capacity_ID);
				String Room_Rent_PerheadText = ds.getTextInsideTextBox(Room_Rent_Perhead_ID);
				String Total_Room_RentText = ds.getTextInsideTextBox(Total_Room_Rent_ID);
				String ColonyText = ds.idGetSelectedDropdownValue(Colony_Name_ID);
				String BlockText = ds.idGetSelectedDropdownValue(Block_Name_ID);
				pic=false;
				Thread.sleep(1000);
				String Issues = "";

				//Room_NumberText
				if(!(Room_NumberText.isBlank()||Room_NumberText.isEmpty())) {
					ds.makeRed("id", Room_Number_ID);
					Issues = Issues +"\n Room_Number  Was Not Cleared after click on Clear Button";			
					pic=true;
				}else {
					ds.makeGreen("id", Room_Number_ID);
				}
				//Room_CapacityText
				if(!(Room_CapacityText.isBlank()||Room_CapacityText.isEmpty())) {
					ds.makeRed("id", Room_Capacity_ID);
					Issues = Issues +"\n  Room_Capacity Was Not Cleared after click on Clear Button";
					pic=true;
				}else {
					ds.makeGreen("id", Room_Capacity_ID);
				}
				//Room_Rent_PerheadText
				if(!(Room_Rent_PerheadText.isBlank()||Room_Rent_PerheadText.isEmpty())) {
					ds.makeRed("id", Room_Rent_Perhead_ID);
					Issues = Issues +"\n Room_Rent_Perhead  Was Not Cleared after click on Clear Button";			
					pic=true;
				}else {
					ds.makeGreen("id", Room_Rent_Perhead_ID);
				}
				//Total_Room_RentText
				if(!(Total_Room_RentText.isBlank()||Total_Room_RentText.isEmpty())) {
					ds.makeRed("id", Total_Room_Rent_ID);
					Issues = Issues +"\n Total_Room_Rent  Was Not Cleared after click on Clear Button";
					pic=true;
				}else {
					ds.makeGreen("id", Total_Room_Rent_ID);
				}
				//ColonyText						
				if(!(ColonyText.equalsIgnoreCase("--Select--"))) {
					ds.makeRed("id", Colony_Name_ID);
					Issues = Issues +"\n Colony_Name  Was Not Cleared after click on Clear Button";
					pic=true;
				}else {
					ds.makeGreen("id", Colony_Name_ID);
				}
				//BlockText
				if(!(BlockText.equalsIgnoreCase("--Select--"))) {
					ds.makeRed("id", Block_Name_ID);
					Issues = Issues +"\n Block_Name  Was Not Cleared after click on Clear Button";
					pic=true;
				}else {
					ds.makeGreen("id", Block_Name_ID);
				}

				if(pic == true) {			
					ds.TakeScreenshotOnImage("Crear Button Not Working in Add Block Room Master ", "",FolderName);			
				}

				ds.idClick("ctl00_ContentPlaceHolder2_lnkback");
			}
		}



		// Gathering The Colony and its Blocks Data
		int total_Colony_Blocks_Records = Exsiting_Colony_Block_Master_Records.get_Colony_Block_Master_Existing_Records();

		Map<String, List<String>> colonyBlockMap = new HashMap<>();		
		for(int row=1;row<=total_Colony_Blocks_Records;row++) {			
			String ColonyName = Exsiting_Colony_Block_Master_Records.get_Colony_Block_Master_Colony_Name(row);
			String BlockName = Exsiting_Colony_Block_Master_Records.get_Colony_Block_Master_Block_Name(row);			
			colonyBlockMap.computeIfAbsent(ColonyName, k -> new ArrayList<>()).add(BlockName);
		}



		// Creating the New Colony Records 

		int total_New_Block_Room_Master_Records = Block_Room_Master.get_Block_Room_Master_Creating_Records();
		boolean clickAdd= true;
		for(int Creation=1;Creation<=total_New_Block_Room_Master_Records;Creation++) {
			boolean recordCreated = false;
			boolean CreationRecordValidation = false;

			if(clickAdd==true) {
				ds.ImpWait(0);
				if(ds.idDisplayed("ctl00_ContentPlaceHolder2_btn_head_add")==true) {
					ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");
					Thread.sleep(1000);
				}else if(ds.xDisplayed(Room_Capacity_ID)==true) {
					ds.idClick("ctl00_ContentPlaceHolder2_lnkback");
					Thread.sleep(1000);
					ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");
					Thread.sleep(1000);
				}
			}			

			ds.ImpWait(3);

			String Room_Number = Block_Room_Master.get_Block_Room_Master_Room_Number(Creation);
			String Room_Capacity = String.valueOf(Block_Room_Master.get_Block_Room_Master_Room_Capacity(Creation)).trim();
			String Room_Rent_Perhead = String.valueOf(Block_Room_Master.get_Block_Room_Master_Room_Rent_Per_Head(Creation)).trim();
			String Total_Room_Rent =  String.valueOf(Block_Room_Master.get_Block_Room_Master_Total_Room_Rent(Creation)).trim();
			String Colony_Name = Block_Room_Master.get_Block_Room_Master_Colony_Name(Creation);
			String Block_Name = Block_Room_Master.get_Block_Room_Master_Block_Name(Creation);
			Date Effective_Date = Block_Room_Master.get_Block_Room_Master_Effective_Date(Creation);
			String Free_Units = String.valueOf(Block_Room_Master.get_Block_Room_Master_Free_Units(Creation)).trim();
			

			String Combination = (Room_Number+Colony_Name+Block_Name);

			if(!ExistingCombination.contains(Combination)) {

				try {
					ds.idSendkeys(Room_Number_ID, Room_Number);
				} catch (Exception e) {
					Thread.sleep(1500);
					ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");
					Thread.sleep(1500);
					ds.idSendkeys(Room_Number_ID, Room_Number);
				}


				if (colonyBlockMap.containsKey(Colony_Name) && colonyBlockMap.get(Colony_Name).contains(Block_Name)) {
					try {
						ds.ImpWait(0);
						ds.idClick("ctl00_ContentPlaceHolder2_btn_head_add");
						ds.ImpWait(3);
					} catch (Exception e) {			}

					ds.idSendkeys(Room_Capacity_ID, Room_Capacity);				
					ds.idSendkeys(Room_Rent_Perhead_ID, Room_Rent_Perhead);
					ds.idSendkeys(Total_Room_Rent_ID, Total_Room_Rent);
					ds.idSendkeys(Free_Units_ID, Free_Units);
					Thread.sleep(1100);
					ds.idDropDownSelectByText(Colony_Name_ID, Colony_Name);
					Thread.sleep(1100);

					List <String> ActDropdownValues = ds.IdGetAllDropDownValues(Block_Name_ID);
					List <String> ExpDropdownValues =colonyBlockMap.get(Colony_Name);

					ActDropdownValues.remove("--Select--");					
					Collections.sort(ActDropdownValues);
					Collections.sort(ExpDropdownValues);

					if(!ActDropdownValues.equals(ExpDropdownValues)) {

						ds.TakeScreenshotOnImage("Blocks Options Showing Wrong for the Colony Name "+Colony_Name,"\n Expected Block Options: "+ExpDropdownValues+"\n Actual Blocks Options :"+ActDropdownValues, FolderName);						
					}
					ds.ImpWait(3);

					ds.idDropDownSelectByText(Block_Name_ID, Block_Name);
					ds.idSendDate(Effective_Date_ID, Effective_Date);
					Thread.sleep(500);
					ds.idClick("ctl00_ContentPlaceHolder2_btn_Add");
					Thread.sleep(500);
					String Message = ds.getPopUpMessage();
					if(Message.equalsIgnoreCase("Records Saved Successfully.")) {
						ds.ClickOkButton();
						recordCreated = true;
					}
					clickAdd= true;



					// Duplication Validation 
				}else if(duplicateValidation==false) {
					ds.idSendkeys(Room_Number_ID, Room_Number);
					ds.idSendkeys(Room_Capacity_ID, Room_Capacity);					
					ds.idSendkeys(Room_Rent_Perhead_ID, Room_Rent_Perhead);
					ds.idSendkeys(Total_Room_Rent_ID, Total_Room_Rent);
					ds.idSendkeys(Free_Units_ID, Free_Units);
					ds.idDropDownSelectByText(Colony_Name_ID, Colony_Name);
					Thread.sleep(1000);
					ds.idDropDownSelectByText(Block_Name_ID, Block_Name);
					ds.idSendDate(Effective_Date_ID, Effective_Date);

					Thread.sleep(500);
					ds.idClick("ctl00_ContentPlaceHolder2_btn_Add");
					ds.ImpWait(3);
					String Message = ds.getPopUpMessage();
					Thread.sleep(500);
					if(Message.contains("already exists")) {
						ds.ClickOkButton();
					}else {
						ds.TakeScreenshotOnImage("Able to Create Duplicate Records for Add Block Room Master ",Room_Number+" "+Colony_Name+" "+Block_Name+" Combination is Already Exists but still able to create duplicate record" ,FolderName);
						ds.ClickOkButton();
					}				
					duplicateValidation =true;
					ds.idClick("ctl00_ContentPlaceHolder2_lnkback");
					clickAdd= true;
					Thread.sleep(1000);
				}else {
					clickAdd= false;
				}

				if(recordCreated == true && CreationRecordValidation==true) {

					ds.idDropDownSelectByText("ctl00_ContentPlaceHolder2_ddlsearch_Room", "Room");
					ds.idSendkeys("ctl00_ContentPlaceHolder2_txtsearch_Room", Room_Number);
					Thread.sleep(500);
					ds.idClick("ctl00_ContentPlaceHolder2_btn_go");
					Thread.sleep(500);
					ds.idClick("ctl00_ContentPlaceHolder2_btn_go");

					Thread.sleep(2000);

					Total_Headers = ds.xTotalRecords("//table[@id='tblrp']//th");	
					for(int j = 1; j<=Total_Headers;j++) {
						String HeaderName = ds.XpGetText("//table[@id='tblrp']//th["+j+"]");
						if(HeaderName.equalsIgnoreCase("Room Number")) {
							Room_Number_No=j;
						}
						else if(HeaderName.equalsIgnoreCase("Room Capacity")) {
							Room_Capacity_No=j;
						}
						else if(HeaderName.equalsIgnoreCase("Room Rent Perhead")) {
							Room_Rent_Perhead_No=j;
						}
						else if(HeaderName.equalsIgnoreCase("Room Rent")) {
							Room_Rent_No=j;
						}
						else if(HeaderName.equalsIgnoreCase("Colony Name")) {
							Colony_Name_No=j;
						}
						else if(HeaderName.equalsIgnoreCase("Free Unit")) {
							Free_Unit_No=j;
						}
						else if(HeaderName.equalsIgnoreCase("Block Name")) {
							Block_Name_No=j;
						}
						else if(HeaderName.equalsIgnoreCase("Effective Date")) {
							Effective_Date_No=j;
						}
					}

					int newTotal_Records = ds.xTotalRecords(BaseXpath)-1;
					for(int k =1;k<=newTotal_Records;k++) {

						String Act_Room_Number = ds.XpGetText(BaseXpath+"["+k+"]//td["+Room_Number_No+"]");
						String Act_Colony_Name = ds.XpGetText(BaseXpath+"["+k+"]//td["+Colony_Name_No+"]");
						String Act_Block_Name = ds.XpGetText(BaseXpath+"["+k+"]//td["+Block_Name_No+"]");
						String Act_Effective_Date = ds.XpGetText(BaseXpath+"["+k+"]//td["+Effective_Date_No+"]");
						String Act_Room_Capacity = ds.XpGetText(BaseXpath+"["+k+"]//td["+Room_Capacity_No+"]").trim();
						String Act_Room_Rent_Per_head = ds.XpGetText(BaseXpath+"["+k+"]//td["+Room_Rent_Perhead_No+"]").trim();
						String Act_Room_Rent = ds.XpGetText(BaseXpath+"["+k+"]//td["+Room_Rent_No+"]").trim();
						String Act_Free_Units = ds.XpGetText(BaseXpath+"["+k+"]//td["+Free_Unit_No+"]").trim();

						String newEffective_Date=ds.DateToString(Block_Room_Master.get_Block_Room_Master_Effective_Date(Creation));

						String Act_Combination = (Act_Room_Number+" "+Act_Colony_Name+" "+Act_Block_Name+" "+Act_Effective_Date+" "+Act_Room_Capacity+" "+Act_Room_Rent_Per_head+" "+Act_Room_Rent+" "+Act_Free_Units);
						String Exp_Combination = (Room_Number+" "+Colony_Name+" "+Block_Name+" "+newEffective_Date+" "+Room_Capacity+" "+Room_Rent_Perhead+" "+Total_Room_Rent+" "+Free_Units);

						//					System.out.println("Act_Combination: "+Act_Combination);
						//					System.out.println("Exp_Combination: "+Exp_Combination);

						if(Act_Combination.equalsIgnoreCase(Exp_Combination)) {
							ds.makeGreen("x", BaseXpath+"["+k+"]");

							ds.makeGreen("x", BaseXpath+"["+k+"]//td["+Room_Number_No+"]");
							ds.makeGreen("x", BaseXpath+"["+k+"]//td["+Colony_Name_No+"]");
							ds.makeGreen("x", BaseXpath+"["+k+"]//td["+Block_Name_No+"]");
							ds.makeGreen("x", BaseXpath+"["+k+"]//td["+Effective_Date_No+"]");
							ds.makeGreen("x", BaseXpath+"["+k+"]//td["+Room_Capacity_No+"]");
							ds.makeGreen("x", BaseXpath+"["+k+"]//td["+Room_Rent_Perhead_No+"]"); 
							ds.makeGreen("x", BaseXpath+"["+k+"]//td["+Room_Rent_No+"]");
							ds.makeGreen("x", BaseXpath+"["+k+"]//td["+Free_Unit_No+"]");
							break;
						}

						else if(k==newTotal_Records && !Act_Combination.equalsIgnoreCase(Exp_Combination)) {
							ds.TakeScreenshotOnImage("Created Record "+Creation +" was not showing in the Records Table ",
									"Room_Number : "+Room_Number+", Colony_Name : "+Colony_Name+", Block_Name : "+Block_Name+", Effective_Date : "+newEffective_Date+", Room_Capacity : "+Room_Capacity+", Room_Rent_Perhead : "+Room_Rent_Perhead+", Total_Room_Rent : "+Total_Room_Rent+", Free Units : "+Free_Units,FolderName);
						}			
					}				
				}			
			}
		}



		// Saving the Created Colony Master Details 

		try {
			ds.idClick("ctl00_ContentPlaceHolder2_lnkback");
		} catch (Exception e) {		}

		String Showall = ds.IDGetAttriVal("ctl00_ContentPlaceHolder2_btnShowAll", "value");
		if(Showall.equalsIgnoreCase("Show All")){
			ds.idClick("ctl00_ContentPlaceHolder2_btnShowAll");
			Thread.sleep(2000);
		}


		Total_Headers = ds.xTotalRecords("//table[@id='tblrp']//th");	
		for(int j = 1; j<=Total_Headers;j++) {
			String HeaderName = ds.XpGetText("//table[@id='tblrp']//th["+j+"]");
			if(HeaderName.equalsIgnoreCase("Room Number")) {
				Room_Number_No=j;
			}
			else if(HeaderName.equalsIgnoreCase("Room Capacity")) {
				Room_Capacity_No=j;
			}
			else if(HeaderName.equalsIgnoreCase("Room Rent Perhead")) {
				Room_Rent_Perhead_No=j;
			}
			else if(HeaderName.equalsIgnoreCase("Room Rent")) {
				Room_Rent_No=j;
			}
			else if(HeaderName.equalsIgnoreCase("Colony Name")) {
				Colony_Name_No=j;
			}
			else if(HeaderName.equalsIgnoreCase("Free Unit")) {
				Free_Unit_No=j;
			}

			else if(HeaderName.equalsIgnoreCase("Block Name")) {
				Block_Name_No=j;
			}
			else if(HeaderName.equalsIgnoreCase("Effective Date")) {
				Effective_Date_No=j;
			}
		}


		Total_Records = ds.xTotalRecords(BaseXpath)-1;
		for(int i =1;i<=Total_Records;i++) {

			String Room_Number = ds.XpGetText(BaseXpath+"["+i+"]//td["+Room_Number_No+"]");
			String Colony_Name = ds.XpGetText(BaseXpath+"["+i+"]//td["+Colony_Name_No+"]");
			String Block_Name = ds.XpGetText(BaseXpath+"["+i+"]//td["+Block_Name_No+"]");
			String Effective_Date = ds.XpGetText(BaseXpath+"["+i+"]//td["+Effective_Date_No+"]");

			String Combination = (Room_Number+Colony_Name+Block_Name);	

			if(!ExistingCombination.contains(Combination)) {

				int Room_Capacity = Integer.valueOf( ds.XpGetText(BaseXpath+"["+i+"]//td["+Room_Capacity_No+"]"));
				int Room_Rent_Per_head = Integer.valueOf( ds.XpGetText(BaseXpath+"["+i+"]//td["+Room_Rent_Perhead_No+"]"));
				int Room_Rent = Integer.valueOf(ds.XpGetText(BaseXpath+"["+i+"]//td["+Room_Rent_No+"]"));
				int Free_Units = Integer.valueOf(ds.XpGetText(BaseXpath+"["+i+"]//td["+Free_Unit_No+"]"));

				lastAddedRecordsCount=lastAddedRecordsCount+1;

				Block_Room_Master.put_Block_Room_Master_Existing_Records(i);
				Block_Room_Master.put_Block_Room_Master_Room_Number(lastAddedRecordsCount, Room_Number);
				Block_Room_Master.put_Block_Room_Master_Room_Capacity(lastAddedRecordsCount, Room_Capacity);
				Block_Room_Master.put_Block_Room_Master_Room_Rent_Per_Head(lastAddedRecordsCount, Room_Rent_Per_head);
				Block_Room_Master.put_Block_Room_Master_Total_Room_Rent(lastAddedRecordsCount, Room_Rent);
				Block_Room_Master.put_Block_Room_Master_Colony_Name(lastAddedRecordsCount, Colony_Name);
				Block_Room_Master.put_Block_Room_Master_Block_Name(lastAddedRecordsCount, Block_Name);
				Block_Room_Master.put_Block_Room_Master_Effective_Date(lastAddedRecordsCount, Effective_Date);
				Block_Room_Master.put_Block_Room_Master_Free_Units(lastAddedRecordsCount, Free_Units);

			}

		}
	}


	public static void Assign_Block_Room() {

	}

	
	public static void Electricity_Unit_Rate_Master_Creation() throws Exception {
		ds.xClick("//span[normalize-space()='Masters']");
		ds.xClick("//span[normalize-space()='Colony Master']");
		ds.xClick("//span[normalize-space()='Unit Rate Master']");	
		
		
		
		
		
		
		
		
		
		
		
		
	}






}
