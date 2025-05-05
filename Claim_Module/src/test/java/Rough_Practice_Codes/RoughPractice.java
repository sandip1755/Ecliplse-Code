package Rough_Practice_Codes;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.poi.ss.usermodel.Sheet;

import CommonClasses.ClaimExcelFIleHandler;

public class RoughPractice {

	public static void main(String[] args) throws Exception {
		/*ClaimExcelFIleHandler ex= new ClaimExcelFIleHandler();
		ex.ClaimApplicationFileOpen();
		Sheet Application_User_Details = ex.ClaimApplicationGetSheet("Application_User_Details");
		Sheet Admin_Claim_Approval = ex.ClaimApplicationGetSheet("Admin_Claim_Approval");

		String EffectOnNoSalaryClaim=Application_User_Details.getRow(16).getCell(1).getStringCellValue();
		List<String>Approved_Claims=new ArrayList<>();
		List<String>Eft_No_sal_Claims=new ArrayList<>(Arrays.asList(EffectOnNoSalaryClaim.split(",")));

		// Storing the Approved Claim Names
		int Total_Approved_Claims=(int)Admin_Claim_Approval.getRow(1).getCell(12).getNumericCellValue();
		for(int a=1; a<=Total_Approved_Claims;a++) {
			String ClaimName=Admin_Claim_Approval.getRow(a).getCell(1).getStringCellValue();
			Approved_Claims.add(ClaimName);
		}



		List<String>Effect_On_No_Salary_Claims = Eft_No_sal_Claims.stream().filter(Data -> Approved_Claims.contains(Data)).collect(Collectors.toList());

		System.out.println(Approved_Claims);
		System.out.println(Eft_No_sal_Claims);
		System.out.println(Effect_On_No_Salary_Claims);

	
	
	*/
	
		int[] RecordsWiseBookingDetailsAdded= {0,0,0,0,0,0,0,0,0,0};
		
		RecordsWiseBookingDetailsAdded[0]=RecordsWiseBookingDetailsAdded[0]+1;
		RecordsWiseBookingDetailsAdded[0]=RecordsWiseBookingDetailsAdded[0]+1;
		
		System.out.println(RecordsWiseBookingDetailsAdded[0]);
	}

}











