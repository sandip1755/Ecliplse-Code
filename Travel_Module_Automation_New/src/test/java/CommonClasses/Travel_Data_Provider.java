package CommonClasses;

import org.apache.poi.ss.usermodel.Sheet;
import org.testng.annotations.DataProvider;



public class Travel_Data_Provider {


	@DataProvider(name = "Travel_Approvers_login_Data")
	public Object[][] provideLoginData() throws Exception {

		ExcelFIleHandler ex = new ExcelFIleHandler();
	    ex.TravelApplicationFileOpen();
	    Sheet conf = ex.TravelApplicationGetSheet("User_Details");

	    int totalApprovalLevels = (int) conf.getRow(13).getCell(1).getNumericCellValue();
	    totalApprovalLevels = Math.min(totalApprovalLevels, 5);

	    Object[][] data = new Object[totalApprovalLevels][2];
	    for (int i = 0; i < totalApprovalLevels; i++) {
	        String approver = conf.getRow(14 + i).getCell(1).getStringCellValue();
	        data[i][0] = approver;
	        data[i][1] = i + 1;
	    }
		return data;



	}


//	@Test(dataProvider = "loginData", dataProviderClass = Travel_Application.Travel_Data_Provider.class)
//	public static void Travel_Approval(String ApproverID, int cycle) throws Exception {
//
//		System.out.println(cycle +" Level Approver User Name: " + ApproverID);
//
//	}
//
}
