package Data_JustDail;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class recruitment_application_Creation {

	 private WebDriver driver;
	  @SuppressWarnings("unused")
	private Map<String, Object> vars;
	  JavascriptExecutor js;
	  @BeforeClass
	  public void setUp() {
	    driver = new ChromeDriver();
	    js = (JavascriptExecutor) driver;
	    vars = new HashMap<>();
	  }

	  @Test
	  public void jrQAEngineerApplicationCreation() {
	    driver.get("http://182.73.128.201:85/View_Current_Open.aspx?Rec_Post_ID=cL2WxFhrVCk=&id=5AVMHjmGqWQ=&dom=LInviuY/XDRf+RzNL514nQ==&src=linkedln");
	    driver.manage().window().maximize();

	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

	    for(int i=1; i<=15;i++) {

	    	String Applicant="Applicant "+1;

	    	 driver.findElement(By.cssSelector("#gv_Current_Opening_ctl04_btnCsubmit > .fa")).click();
	 	    driver.findElement(By.id("Tab_1_Tab_Personal_txtM_Name")).click();
	 	    driver.findElement(By.id("Tab_1_Tab_Personal_txtM_Name")).sendKeys("middle name");
	 	    driver.findElement(By.id("Tab_1_Tab_Personal_txtF_Name")).click();
	 	    driver.findElement(By.id("Tab_1_Tab_Personal_txtF_Name")).sendKeys("Krishna");
	 	    driver.findElement(By.id("Tab_1_Tab_Personal_txtL_Name")).click();
	 	    driver.findElement(By.id("Tab_1_Tab_Personal_txtL_Name")).sendKeys(Applicant);
	 	    driver.findElement(By.id("Tab_1_Tab_Personal_txtDOB")).click();
	 	    driver.findElement(By.id("Tab_1_Tab_Personal_txtDOB")).click();
	 	    driver.findElement(By.cssSelector("#Tab_1_Tab_Personal tr:nth-child(4) > td:nth-child(3)")).click();
	 	    driver.findElement(By.id("Tab_1_Tab_Personal_txtPrimaryEmail")).click();
	 	    driver.findElement(By.id("Tab_1_Tab_Personal_txtPrimaryEmail")).sendKeys("qa2@orangewebtech.com");
	 	    driver.findElement(By.id("Tab_1_Tab_Personal_txtReligion")).click();
	 	    driver.findElement(By.id("Tab_1_Tab_Personal_txtReligion")).sendKeys("Religion"+i);
	 	    driver.findElement(By.id("Tab_1_Tab_Personal_ddlCaste")).click();
	 	    {
	 	      WebElement dropdown = driver.findElement(By.id("Tab_1_Tab_Personal_ddlCaste"));
	 	      dropdown.findElement(By.xpath("//option[. = 'Other']")).click();
	 	    }
	 	    driver.findElement(By.id("Tab_1_Tab_Personal_ddlMaritial")).click();
	 	    driver.findElement(By.id("Tab_1_Tab_Personal_txtMobileNumber")).click();
	 	    driver.findElement(By.id("Tab_1_Tab_Personal_txtMobileNumber")).sendKeys("9876543210");
	 	    driver.findElement(By.id("Tab_1_Tab_Personal_txtPlaceofBirth")).click();
	 	    driver.findElement(By.id("Tab_1_Tab_Personal_txtPlaceofBirth")).sendKeys("Place of birth"+i);
	 	    driver.findElement(By.id("Tab_1_Tab_Personal_txtOtherEmail")).click();
	 	    driver.findElement(By.id("Tab_1_Tab_Personal_txtOtherEmail")).sendKeys("secEmail@gmai.com");
	 	    driver.findElement(By.id("Tab_1_Tab_Personal_txtCaste")).click();
	 	    driver.findElement(By.id("Tab_1_Tab_Personal_txtCaste")).click();
	 	    driver.findElement(By.id("Tab_1_Tab_Personal_txtCaste")).sendKeys("Caste"+i);
	 	    driver.findElement(By.id("Tab_1_Tab_Personal_txtMotherTongue")).click();
	 	    driver.findElement(By.id("Tab_1_Tab_Personal_txtMotherTongue")).sendKeys("Telugu"+i);
	 	    driver.findElement(By.id("Btn_Save_0")).click();
	 	    driver.findElement(By.cssSelector(".frontbox-btn")).click();
	 	    driver.findElement(By.id("Tab_1_Tab_Contact_txtPresentAddress")).click();
	 	    driver.findElement(By.id("Tab_1_Tab_Contact_txtPresentAddress")).sendKeys("Present Address"+i);
	 	    driver.findElement(By.id("Tab_1_Tab_Contact_TxtPresentCity")).click();
	 	    driver.findElement(By.id("Tab_1_Tab_Contact_TxtPresentCity")).sendKeys("PresentCity"+i);
	 	    driver.findElement(By.id("Tab_1_Tab_Contact_txtPresentState")).click();
	 	    driver.findElement(By.id("Tab_1_Tab_Contact_txtPresentState")).sendKeys("Presentstate"+i);
	 	    driver.findElement(By.id("Tab_1_Tab_Contact_txtPresentPincode")).click();
	 	    driver.findElement(By.id("Tab_1_Tab_Contact_txtPresentPincode")).sendKeys("380051");
	 	    driver.findElement(By.id("Tab_1_Tab_Contact_txtPhoneNumber")).click();
	 	    driver.findElement(By.id("Tab_1_Tab_Contact_txtPhoneNumber")).sendKeys("789456126300");
	 	    driver.findElement(By.id("Tab_1_Tab_Contact_txtPermanentAddress")).click();
	 	    driver.findElement(By.id("Tab_1_Tab_Contact_txtPermanentAddress")).sendKeys("permanent address"+i);
	 	    driver.findElement(By.id("Tab_1_Tab_Contact_txtPermanentCity")).click();
	 	    driver.findElement(By.id("Tab_1_Tab_Contact_txtPermanentCity")).sendKeys("percity"+i);
	 	    driver.findElement(By.id("Tab_1_Tab_Contact_txtPermanentState")).click();
	 	    driver.findElement(By.id("Tab_1_Tab_Contact_txtPermanentState")).sendKeys("perState"+i);
	 	    driver.findElement(By.id("Tab_1_Tab_Contact_txtPermanentPinCode")).click();
	 	    driver.findElement(By.id("Tab_1_Tab_Contact_txtPermanentPinCode")).sendKeys("380051");
	 	    driver.findElement(By.id("Tab_1_Tab_Contact_txtnationality")).click();
	 	    driver.findElement(By.id("__tab_Tab_1_Tab_Other")).click();
	 	    driver.findElement(By.id("Tab_1_Tab_Contact_txtnationality")).sendKeys("indian"+i);
	 	    driver.findElement(By.id("Tab_1_Tab_Other_Txt_PancardNo")).click();

	 	    driver.findElement(By.id("Tab_1_Tab_Other_Txt_PancardNo")).sendKeys("CAYPN1234G");
	 	    driver.findElement(By.id("Tab_1_Tab_Other_txtAdharCard")).click();
	 	    driver.findElement(By.id("Tab_1_Tab_Other_txtAdharCard")).sendKeys("112233445566");
	 	    driver.findElement(By.id("Tab_1_Tab_Other_ddl_gp")).click();
	 	    {
	 	      WebElement dropdown = driver.findElement(By.id("Tab_1_Tab_Other_ddl_gp"));
	 	      dropdown.findElement(By.xpath("//option[. = 'A-']")).click();
	 	    }
	 	    driver.findElement(By.id("Tab_1_Tab_Other_ddlStateDomicile")).click();
	 	    {
	 	      WebElement dropdown = driver.findElement(By.id("Tab_1_Tab_Other_ddlStateDomicile"));
	 	      dropdown.findElement(By.xpath("//option[. = 'Andhra Pradesh']")).click();
	 	    }
	 	    driver.findElement(By.id("Tab_1_Tab_Other_txt_weight")).click();
	 	    driver.findElement(By.id("Tab_1_Tab_Other_txt_weight")).click();
	 	    {
	 	      WebElement element = driver.findElement(By.id("Tab_1_Tab_Other_txt_weight"));
	 	      Actions builder = new Actions(driver);
	 	      builder.doubleClick(element).perform();
	 	    }
	 	    driver.findElement(By.id("Tab_1_Tab_Other_txt_weight")).sendKeys("89");
	 	    driver.findElement(By.id("Tab_1_Tab_Other_txtShirtSize")).click();
	 	    driver.findElement(By.id("Tab_1_Tab_Other_txtShirtSize")).sendKeys("40");
	 	    driver.findElement(By.id("Tab_1_Tab_Other_txtShoeSize")).click();
	 	    driver.findElement(By.id("Tab_1_Tab_Other_txtShoeSize")).sendKeys("10");
	 	    driver.findElement(By.id("Tab_1_Tab_Other_txt_height")).click();
	 	    driver.findElement(By.id("Tab_1_Tab_Other_txt_height")).click();
	 	    {
	 	      WebElement element = driver.findElement(By.id("Tab_1_Tab_Other_txt_height"));
	 	      Actions builder = new Actions(driver);
	 	      builder.doubleClick(element).perform();
	 	    }
	 	    driver.findElement(By.id("Tab_1_Tab_Other_txt_height")).sendKeys("5.70");
	 	    driver.findElement(By.id("Tab_1_Tab_Other_txtPentSize")).click();
	 	    driver.findElement(By.id("__tab_Tab_1_Tab_Bank")).click();
	 	    driver.findElement(By.id("Tab_1_Tab_Other_txtPentSize")).sendKeys("34");
	 	    driver.findElement(By.id("Tab_1_Tab_Bank_ddlBank")).click();
	 	    {
	 	      WebElement dropdown = driver.findElement(By.id("Tab_1_Tab_Bank_ddlBank"));
	 	      dropdown.findElement(By.xpath("//option[. = 'State Bank Of India']")).click();
	 	    }
	 	    driver.findElement(By.id("Tab_1_Tab_Bank_txtAccount_No")).click();
	 	    driver.findElement(By.id("Tab_1_Tab_Bank_txtAccount_No")).sendKeys("12345678910");
	 	    driver.findElement(By.id("Tab_1_Tab_Bank_txtIfsc_code")).click();
	 	    driver.findElement(By.id("Tab_1_Tab_Bank_txtIfsc_code")).sendKeys("SBIN00000");
	 	    driver.findElement(By.id("Tab_1_Tab_Bank_txtBranch_Name")).click();
	 	    driver.findElement(By.id("Tab_1_Tab_Bank_txtBranch_Name")).sendKeys("NDD Branch SBI");
	 	    driver.findElement(By.id("Btn_Save_0")).click();
	 	    driver.findElement(By.id("btn_add_edu")).click();
	 	    driver.findElement(By.id("ddlEducation")).click();
	 	    {
	 	      WebElement dropdown = driver.findElement(By.id("ddlEducation"));
	 	      dropdown.findElement(By.xpath("//option[. = 'B.A']")).click();
	 	    }
	 	    driver.findElement(By.id("txtEduYear")).click();
	 	    driver.findElement(By.id("txtEduYear")).sendKeys("2019");
	 	    driver.findElement(By.id("WucCalenderEdu1")).click();
	 	    driver.findElement(By.id("WucCalenderEdu1")).click();
	 	    driver.findElement(By.cssSelector("#pnl_Education tr:nth-child(7) > td")).click();
	 	    driver.findElement(By.id("txtEduComments")).click();
	 	    driver.findElement(By.id("txtEduComments")).sendKeys("Comments");
	 	    driver.findElement(By.id("txtEduSpecialize")).click();
	 	    driver.findElement(By.id("txtEduSpecialize")).sendKeys("Institute Name");
	 	    driver.findElement(By.id("txtEduScore")).click();
	 	    driver.findElement(By.id("txtEduScore")).sendKeys("9.5");
	 	    driver.findElement(By.id("WucCalenderEdu2")).click();
	 	    driver.findElement(By.cssSelector("#pnl_Education tr:nth-child(6) > .Text_2:nth-child(4)")).click();
	 	    driver.findElement(By.id("uploadDocEdu_button")).click();
	 	    driver.findElement(By.cssSelector(".frontbox-btn")).click();
	 	    driver.findElement(By.id("txtTrainingSeminars")).click();
	 	    driver.findElement(By.id("txtTrainingSeminars")).sendKeys("NO");
	 	    driver.findElement(By.cssSelector("#Tr_3 > td:nth-child(1)")).click();
	 	    driver.findElement(By.id("btn_add_exp")).click();
	 	    js.executeScript("window.scrollTo(0,0)");
	 	    driver.findElement(By.id("txtExpEmpName")).click();
	 	    driver.findElement(By.id("txtExpEmpName")).sendKeys("Employer Name");
	 	    driver.findElement(By.id("txtExpDesig")).click();
	 	    driver.findElement(By.id("txtExpDesig")).sendKeys("Applicant designation");
	 	    driver.findElement(By.id("WucdateStart")).click();
	 	    driver.findElement(By.id("WucdateEnd")).click();
	 	    driver.findElement(By.id("txtCTC")).click();
	 	    driver.findElement(By.id("txtCTC")).click();
	 	    {
	 	      WebElement element = driver.findElement(By.id("txtCTC"));
	 	      Actions builder = new Actions(driver);
	 	      builder.doubleClick(element).perform();
	 	    }
	 	    driver.findElement(By.id("txtCTC")).sendKeys("55000");
	 	    driver.findElement(By.id("txtGrossSalary")).click();
	 	    driver.findElement(By.id("txtGrossSalary")).click();
	 	    {
	 	      WebElement element = driver.findElement(By.id("txtGrossSalary"));
	 	      Actions builder = new Actions(driver);
	 	      builder.doubleClick(element).perform();
	 	    }
	 	    driver.findElement(By.id("txtGrossSalary")).sendKeys("650000");
	 	    driver.findElement(By.id("txtManagerName")).click();
	 	    driver.findElement(By.id("txtManagerName")).sendKeys("Applicant Manager Name");
	 	    driver.findElement(By.id("txtManagerNO")).click();
	 	    driver.findElement(By.id("txtManagerNO")).sendKeys("1234567890");
	 	    driver.findElement(By.id("txtReasonForLeaving")).click();
	 	    driver.findElement(By.id("txtReasonForLeaving")).sendKeys("Applicant Reason for leaving");
	 	    driver.findElement(By.id("uploadDocExp_button")).click();
	 	    driver.findElement(By.cssSelector(".frontbox-btn")).click();
	 	    driver.findElement(By.id("txtjobProfile")).click();
	 	    driver.findElement(By.id("txtjobProfile")).sendKeys("very hard wotking");
	 	    driver.findElement(By.id("Img_Expand_6")).click();
	 	    driver.findElement(By.id("A1")).click();
	 	    js.executeScript("window.scrollTo(0,0)");
	 	    driver.findElement(By.cssSelector(".jsgrid-insert-row select")).click();
	 	    {
	 	      WebElement dropdown = driver.findElement(By.cssSelector(".jsgrid-insert-row select"));
	 	      dropdown.findElement(By.xpath("//option[. = 'ACHIVEMENT CERTIFICATE']")).click();
	 	    }
	 	    driver.findElement(By.id("fileUpload_Rnd_09727123460074176_button")).click();
	 	    driver.findElement(By.cssSelector("#Tr_8 > .Text_2")).click();
	 	    driver.findElement(By.id("A2")).click();
	 	    js.executeScript("window.scrollTo(0,0)");
	 	    driver.findElement(By.id("Txt_FamilyName")).sendKeys("Applicant Member Name");
	 	    driver.findElement(By.id("txt_FamilyDOB")).click();
	 	    driver.findElement(By.id("ddlRelationship")).click();
	 	    {
	 	      WebElement dropdown = driver.findElement(By.id("ddlRelationship"));
	 	      dropdown.findElement(By.xpath("//option[. = 'Mother']")).click();
	 	    }
	 	    driver.findElement(By.id("Txt_Occupation")).click();
	 	    driver.findElement(By.id("Txt_Occupation")).sendKeys("House Wife");
	 	    driver.findElement(By.id("Txt_NComments")).click();
	 	    driver.findElement(By.id("Txt_NComments")).sendKeys("Mother ");
	 	    driver.findElement(By.id("btnFamilySave")).click();
	 	    driver.findElement(By.cssSelector(".frontbox-btn")).click();
	 	    driver.findElement(By.cssSelector("#Tr_7 > .Text_2")).click();
	 	    driver.findElement(By.id("txtExp")).click();
	 	    driver.findElement(By.id("txtExp")).click();
	 	    {
	 	      WebElement element = driver.findElement(By.id("txtExp"));
	 	      Actions builder = new Actions(driver);
	 	      builder.doubleClick(element).perform();
	 	    }
	 	    driver.findElement(By.id("txtSkillNonTech")).click();
	 	    driver.findElement(By.id("txtSkillNonTech")).sendKeys("Communication ");
	 	    driver.findElement(By.id("txtCurrentCtc")).click();
	 	    driver.findElement(By.id("txtCurrentCtc")).click();
	 	    {
	 	      WebElement element = driver.findElement(By.id("txtCurrentCtc"));
	 	      Actions builder = new Actions(driver);
	 	      builder.doubleClick(element).perform();
	 	    }
	 	    driver.findElement(By.id("txtCurrentCtc")).sendKeys("55000");
	 	    driver.findElement(By.id("txtExpectedCtc")).click();
	 	    driver.findElement(By.id("txtExpectedCtc")).click();
	 	    {
	 	      WebElement element = driver.findElement(By.id("txtExpectedCtc"));
	 	      Actions builder = new Actions(driver);
	 	      builder.doubleClick(element).perform();
	 	    }
	 	    driver.findElement(By.id("txtExpectedCtc")).sendKeys("75000");
	 	    driver.findElement(By.id("txtResumeName")).click();
	 	    driver.findElement(By.id("txtResumeName")).sendKeys("Applicant Resume");
	 	    driver.findElement(By.id("fluResumne")).click();
	 	    driver.findElement(By.id("fluResumne")).sendKeys("C:\\fakepath\\rpt_Feedback-1.pdf");
	 	    driver.findElement(By.id("rptLanguage_ctl01_chkRead")).click();
	 	    driver.findElement(By.id("rptLanguage_ctl02_chkRead")).click();
	 	    driver.findElement(By.id("rptLanguage_ctl03_chkRead")).click();
	 	    driver.findElement(By.id("rptLanguage_ctl01_chkWrite")).click();
	 	    driver.findElement(By.id("rptLanguage_ctl02_chkWrite")).click();
	 	    driver.findElement(By.id("rptLanguage_ctl03_chkWrite")).click();
	 	    driver.findElement(By.id("rptLanguage_ctl01_chkSpeak")).click();
	 	    driver.findElement(By.id("rptLanguage_ctl02_chkSpeak")).click();
	 	    driver.findElement(By.id("rptLanguage_ctl03_chkSpeak")).click();
	 	    driver.findElement(By.id("txtcaptcha")).click();

	 	    Scanner scanner = new Scanner(System.in);

	 	    // Take input as a string
	 	    System.out.print("Enter Captcha: ");
	 	    String Captcha = scanner.nextLine();

	 	   scanner.close();
	 	    driver.findElement(By.id("txtcaptcha")).sendKeys(Captcha);
	 	    driver.findElement(By.id("Btn_Save_7")).click();
	 	    driver.findElement(By.id("btnFinal")).click();
	 	    driver.findElement(By.id("lnk_goback")).click();
	 	    driver.findElement(By.cssSelector("tr:nth-child(3) > .validator1")).click();
	 	    driver.findElement(By.cssSelector("body")).click();
	 	    driver.findElement(By.cssSelector(".middletableborder > tbody > tr:nth-child(2) > td")).click();

	    }


	  }



}
