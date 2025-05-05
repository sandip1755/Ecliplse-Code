package CommonClasses;

import org.apache.poi.ss.usermodel.Sheet;
import org.testng.annotations.DataProvider;

public class Travel_Data_Providers {

	@DataProvider(name = "Travel_Approver_LoginData_Provider")
	public Object[][] Travel_Approver_LoginData() throws Exception {

		TravelExcelFIleHandler ex = new TravelExcelFIleHandler();
	    ex.TravelApplicationFileOpen();
	    Sheet Application_User_Details = ex.TravelApplicationGetSheet("Application_User_Details");

	    int totalApprovalLevels = (int) Application_User_Details.getRow(17).getCell(1).getNumericCellValue();
	   // totalApprovalLevels = Math.min(totalApprovalLevels, 5);

	    Object[][] data = new Object[totalApprovalLevels][2];
	    for (int i =0; i < totalApprovalLevels; i++) {
	        String ID = Application_User_Details.getRow(i+18).getCell(1).getStringCellValue();
	        String Domain = Application_User_Details.getRow(i+18).getCell(2).getStringCellValue();
	        String approver=ID+Domain;
	        System.out.println("Approvers Data is "+approver);
	        data[i][0] = approver;
	        data[i][1] = i+1;
	    }

		return data;
	}




}
