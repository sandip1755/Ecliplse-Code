package CommonClasses;

import org.apache.poi.ss.usermodel.Sheet;
import org.testng.annotations.DataProvider;

public class Reimbursement_Data_Providers {

	@DataProvider(name = "Reimbursement_Approver_LoginData_Provider")
	public Object[][] Reimbursement_Approver_LoginData() throws Exception {

		Reimbursement_Excel_FIle_Handler ex = new Reimbursement_Excel_FIle_Handler();
	    ex.Reimbursement_ApplicationFileOpen();
	    Sheet Application_User_Details = ex.Reimbursement_ApplicationGetSheet("Application_User_Details");

	    int totalApprovalLevels = (int) Application_User_Details.getRow(26).getCell(1).getNumericCellValue();
	   // totalApprovalLevels = Math.min(totalApprovalLevels, 5);

	    Object[][] data = new Object[totalApprovalLevels][2];
	    for (int i =0; i < totalApprovalLevels; i++) {
	        String ID = Application_User_Details.getRow(i+27).getCell(1).getStringCellValue();
	        String Domain = Application_User_Details.getRow(i+27).getCell(2).getStringCellValue();
	        String approver=ID+Domain;
	        System.out.println("Approvers Data is "+approver);
	        data[i][0] = approver;
	        data[i][1] = i+1;
	    }

		return data;
	}


//	@DataProvider(name = "Claim_Appication_Total_Claims_List")
//	public static Object[] Application_Claims_List() throws Exception {
//
//		ClaimExcelFIleHandler ex = new ClaimExcelFIleHandler();
//	    ex.ClaimApplicationFileOpen();
//	    Sheet Claim_Application_Creation = ex.ClaimApplicationGetSheet("Claim_Application_Creation");
//
//	    int Total_Claims = (int) Claim_Application_Creation.getRow(2).getCell(1).getNumericCellValue();
//	   // totalApprovalLevels = Math.min(totalApprovalLevels, 5);
//
//	    Object[] data =new Object[Total_Claims];
//	    for (int i =0; i < Total_Claims; i++) {
//	        String Claim_Name = Claim_Application_Creation.getRow(i+4).getCell(0).getStringCellValue();
//	        //System.out.println("Application Claims are "+Claim_Name);
//	        data[i] = Claim_Name;
//	    }
//
//		return data;
//	}
//
////	public static void main(String[] args) throws Exception {
////		 Object dataObject = Application_Claims_List();
////		 ArrayList<String> dataList = (ArrayList<String>) dataObject;
////		 System.out.println(dataList.get(0));
////
////
////
////	}

}
