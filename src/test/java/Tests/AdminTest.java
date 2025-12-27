package Tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.AdminPage;
import junit.framework.Assert;

public class AdminTest extends BaseTest {
	
	@Test(priority=1)
	public void Verify_Admin_button() throws InterruptedException {
		AdminPage ap = new AdminPage(driver);
		
		ap.Click_Admin_btn();
		Thread.sleep(1000);
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()=\"Admin\"]")));
		
		String page = driver.getPageSource();
		Assert.assertTrue("The page does not contains Admin.", page.contains("Admin"));
	}
	
	@Test(priority=2)
	public void Verify_HeaderOptions_Visible_and_Clickable() throws InterruptedException {
		AdminPage ap = new AdminPage(driver);
				
		WebElement user_management = driver.findElement(By.xpath("//span[text()=\"User Management \"]"));
		Assert.assertTrue("", user_management.isDisplayed());	
		WebDriverWait user_ManagementWait = new WebDriverWait(driver,Duration.ofSeconds(5));
		user_ManagementWait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()=\"User Management \"]")));
		
			
		WebElement job = driver.findElement(By.xpath("//span[text()=\"Job \"]"));
		Assert.assertTrue("The Job option is not displayed.", job.isDisplayed());	
		WebDriverWait job_wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		job_wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()=\"Job \"]")));

	
		WebElement organization = driver.findElement(By.xpath("//span[text()=\"Organization \"]"));
		Assert.assertTrue("The organization option is not displayed.", organization.isDisplayed());	
		WebDriverWait organizationWait = new WebDriverWait(driver,Duration.ofSeconds(5));
		organizationWait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()=\"Organization \"]")));
		
		
		WebElement Qualification = driver.findElement(By.xpath("//span[text()=\"Qualifications \"]"));
		Assert.assertTrue("The Qualification option is not displayed.", Qualification.isDisplayed());	
		WebDriverWait QualificationWait  = new WebDriverWait(driver,Duration.ofSeconds(5));
		QualificationWait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()=\"Qualifications \"]")));
		

		
		ap.Click_More_btn();
		Thread.sleep(1000);
	
		
		WebDriverWait NationalitiesWait = new WebDriverWait(driver,Duration.ofSeconds(10));
		NationalitiesWait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Nationalities']")));
		WebElement nationalities = driver.findElement(By.xpath("//a[normalize-space()='Nationalities']"));
		Assert.assertTrue("The nationalities option is not displayed.", nationalities.isDisplayed());

		

		
		WebElement Corporate_Branding = driver.findElement(By.xpath("//a[normalize-space()='Corporate Branding']"));
		Assert.assertTrue("The Corporate Branding option is not displayed.", Corporate_Branding.isDisplayed());
		WebDriverWait corporate_branding_wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		corporate_branding_wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Corporate Branding']")));
		

		
		WebElement Configuration = driver.findElement(By.xpath("//span[normalize-space()='Configuration']"));
		Assert.assertTrue("The Configuration option is not displayed.", Configuration.isDisplayed());
		WebDriverWait configuration_wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		configuration_wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[normalize-space()='Configuration']")));
		

		
		WebElement help = driver.findElement(By.xpath("(//button[@class=\"oxd-icon-button\"])[1]"));
		Assert.assertTrue("", help.isDisplayed());
		WebDriverWait help_wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		help_wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//button[@class=\"oxd-icon-button\"])[1]")));		

		
		
	}
	
	@Test(priority=3)
	public void Verify_System_Users() {
		
		WebElement system_users = driver.findElement(By.xpath("//h5[text()=\"System Users\"]"));
		Assert.assertTrue("", system_users.isDisplayed());
		
	}
	
	@Test(priority=4)
	public void Verify_DropDown_Btn_System_Users() throws InterruptedException {
		AdminPage ap = new AdminPage(driver);
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		WebElement dropdown = driver.findElement(By.xpath("(//div[@class=\"--toggle\"])[2]"));
		Assert.assertTrue(dropdown.isDisplayed());
		ap.Click_Dropdown_btn_in_systemUsers();
		Thread.sleep(1000);
		dropdown.click();
			
	}
	
	@Test(priority=5)
	public void Verify_Options_in_SystemUsers() {
		
		//Username
		WebElement username = driver.findElement(By.xpath("//label[text()=\"Username\"]"));
		Assert.assertTrue("The username option is not displayed.", username.isDisplayed());
		WebDriverWait user_name = new WebDriverWait(driver,Duration.ofSeconds(5));
		user_name.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text()=\"Username\"]")));	
		
		//User Role
		WebElement User_Role = driver.findElement(By.xpath("//label[text()=\"User Role\"]"));
		Assert.assertTrue("The User Role option is not displayed", User_Role.isDisplayed());
		WebDriverWait user_role = new WebDriverWait(driver,Duration.ofSeconds(5));
		user_role.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text()=\"User Role\"]")));	
		
		//Employee Name
		WebElement employee_name = driver.findElement(By.xpath("//label[text()=\"Employee Name\"]"));
		Assert.assertTrue("The Employee  option is dot displayed", employee_name.isDisplayed());
		WebDriverWait emp_name = new WebDriverWait(driver,Duration.ofSeconds(5));
		emp_name.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text()=\"Employee Name\"]")));	
		
		//Status
		WebElement status = driver.findElement(By.xpath("//label[text()=\"Status\"]"));
		Assert.assertTrue("The Status option is not displayed;", status.isDisplayed());
		WebDriverWait sts = new WebDriverWait(driver,Duration.ofSeconds(5));
		sts.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text()=\"Status\"]")));	
		
	}
	
	@Test(priority=6)
	public void Verify_Reset_btn() throws InterruptedException {
		WebElement reset_btn = driver.findElement(By.xpath("//button[text()=\" Reset \"]"));
		Assert.assertTrue("The Reset button is not displayed.", reset_btn.isDisplayed());
		reset_btn.click();
		Thread.sleep(1000);
	}
	
	@Test(priority=7)
	public void Verify_Search_btn() throws InterruptedException {
		WebElement search_btn = driver.findElement(By.xpath("//button[text()=\" Search \"]"));
		Assert.assertTrue("The Reset button is not displayed.", search_btn.isDisplayed());
		search_btn.click();
		Thread.sleep(1000);
	}
	
	@Test(priority=8)
	public void Verify_Add_btn_is_visible() {
		WebElement add_btn = driver.findElement(By.xpath("//button[text()=\" Add \"]"));
		Assert.assertTrue("The Add button is not displayed.", add_btn.isDisplayed());
		
	}
	
	
	@Test(priority=9)
	public void Verify_Add_button() throws InterruptedException {
		AdminPage ap = new AdminPage(driver);
		
		ap.Click_Add_Button();
		WebDriverWait add_user_wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		add_user_wait.until(ExpectedConditions.urlContains("saveSystemUser"));
		String url = driver.getCurrentUrl();
		Assert.assertTrue("The URL does not contains saveSystemUser", url.contains("saveSystemUser"));
		Thread.sleep(1000);
		
	}
	
	@Test(priority=10)
	public void Verify_Add_User_fields_are_Visible() {
		
		WebElement user_role = driver.findElement(By.xpath("//label[text()=\"User Role\"]"));
		Assert.assertTrue("The user Role is not Displayed in the Add User page.", user_role.isDisplayed());
		
		WebElement emp_name = driver.findElement(By.xpath("//label[text()=\"Employee Name\"]"));
		Assert.assertTrue("The Employee Name is not Displayed in the Add User page.", emp_name.isDisplayed());
		
		WebElement status = driver.findElement(By.xpath("//label[text()=\"Status\"]"));
		Assert.assertTrue("The Status is not Displayed in the Add User page.", status.isDisplayed());
		
		WebElement username = driver.findElement(By.xpath("//label[text()=\"Username\"]"));
		Assert.assertTrue("The username is not Displayed in the Add User page.", username.isDisplayed());
		
		WebElement password = driver.findElement(By.xpath("//label[text()=\"Password\"]"));
		Assert.assertTrue("The Password is not Displayed in the Add User page.", password.isDisplayed());
		
		WebElement conf_password = driver.findElement(By.xpath("//label[text()=\"Confirm Password\"]"));
		Assert.assertTrue("The Confirm Password is not Displayed in the Add User page.", conf_password.isDisplayed()); 
		
		WebElement password_inf_txt = driver.findElement(By.xpath("//p[@class=\"oxd-text oxd-text--p user-password-hint\"]"));
		Assert.assertTrue("The password information message  is not Displayed in the Add User page.", password_inf_txt.isDisplayed());
		String password_info_txt = password_inf_txt.getText();
		System.out.println(password_info_txt);
		System.out.println();
		
		WebElement cancel_btn = driver.findElement(By.xpath("//button[text()=\" Cancel \"]"));
		Assert.assertTrue("The Cancel button is not Displayed in the Add User page.", cancel_btn.isDisplayed());
		
		WebElement save_btn = driver.findElement(By.xpath("//button[text()=\" Save \"]"));
		Assert.assertTrue("The Save button is not Displayed in the Add User page.", save_btn.isDisplayed());
		
		WebElement OrangeHRM_link = driver.findElement(By.xpath("//a[text()=\"OrangeHRM, Inc\"]"));
		Assert.assertTrue("The OrangeHRM,Inc link is not Displayed in the Add User page.", OrangeHRM_link.isDisplayed());
		
		
	}
	
	@Test(priority=11)
	public void Verify_Add_Users_Functionality_with_ValidCredentials() throws InterruptedException {
		
		AdminPage ap = new AdminPage(driver);
		
		//Clicking User Role
		WebElement click_user_role_dropdoen = driver.findElement(By.xpath("(//i[@class=\"oxd-icon bi-caret-down-fill oxd-select-text--arrow\"])[1]"));
		Assert.assertTrue("", click_user_role_dropdoen.isDisplayed());
		click_user_role_dropdoen.click();
		

		//Select ESS
		WebDriverWait click_ess = new WebDriverWait(driver, Duration.ofSeconds(10));

		try {
			click_ess.until(ExpectedConditions.elementToBeClickable(
					By.xpath("//div[@role='option']//span[text()='ESS']"))); 
			WebElement ess = driver.findElement(By.xpath("//div[@role='option']//span[text()='ESS']"));
			Assert.assertEquals("ESS", ess.getText());
			ap.Select_Ess();

		} catch (TimeoutException e) {
			Assert.fail("The User Role does not have ESS option.");
		}
		Thread.sleep(1000);


		//To Enter and Choose the Employee Name
		WebDriverWait empName = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement empInput = empName.until(
				ExpectedConditions.elementToBeClickable(
						By.xpath("//input[@placeholder='Type for hints...']")
						)
				);
		Assert.assertTrue("", empInput.isDisplayed());

		//To enter half name to check whether the name is visible or not
		empInput.sendKeys("James Butl");

		Thread.sleep(3000);

		By suggestions = By.xpath("//div[@role='listbox']//div");

		// Wait until suggestions are visible
		WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(suggestions));

		//  Click first suggestion
		driver.findElements(suggestions).get(0).click();

		Thread.sleep(1000);

		//To Click the Status arrow icon in Add User Page
		ap.Click_StatusArrow_in_AddUserPage();
		Thread.sleep(1000);

		//Select Enabled
		WebDriverWait select_enabled = new WebDriverWait(driver, Duration.ofSeconds(10));

		try {
			select_enabled.until(ExpectedConditions.elementToBeClickable(
					By.xpath("(//div[@role='option']//span[text()='Enabled'])[1]"))); 
			
			WebElement enabled = driver.findElement(By.xpath("(//div[@role='option']//span[text()='Enabled'])[1]"));
			Assert.assertTrue("The Status does not have Enabled option.", enabled.isDisplayed());


			ap.Click_Enabled_in_Status_Dropdown();

		} catch (TimeoutException e) {
			
		}
		Thread.sleep(1000);

		//Enter USer name in Add USer
		ap.Click_userName_In_AddUser("james123");
		Thread.sleep(1000);

		//Enter password  in Add USer
		ap.Click_pwd_In_AddUser("james123");
		Thread.sleep(3000);

		//Enter conf password  in Add USer
		ap.Click_Conf_pwd_In_AddUser("james123");
		Thread.sleep(3000);

		ap.Click_Save_btn();
		Thread.sleep(4000);

		// To get the Admin text in the Admin page
		WebDriverWait Admin_wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		Admin_wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()=\"Admin\"]")));
	}
	
	@Test(priority=12)
	public void Verify_Check_Added_User() {
		
		
		WebElement user_check = driver.findElement(By.xpath("//div[text()=\"james123\"]"));
		
		WebDriverWait user_check_wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		user_check_wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()=\"james123\"]")));
		
		Actions a = new Actions(driver);
		a.scrollToElement(user_check);
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		
		Assert.assertTrue("The created user is not displayed.", user_check.isDisplayed());
	}

	

}
