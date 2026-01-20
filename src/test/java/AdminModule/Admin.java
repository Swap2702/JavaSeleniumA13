package AdminModule;

import static org.testng.Assert.assertTrue;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.crm.BaseClass.HomePageBase;
import com.crm.FileUtility.ReadFromExcel;
import com.crm.JavaUtility.GenerateDynamicData;
import com.crm.pom.AdminPom;
import com.crm.pom.HomePagePom;

public class Admin extends HomePageBase{
	
	@Test
	public void tc_001() throws EncryptedDocumentException, IOException, InterruptedException {
		HomePagePom home = new HomePagePom(driver);
		home.admin().click();
		AdminPom admin = new AdminPom(driver);
		admin.addPlus().click();
		Actions act = new Actions(driver);
		act.click(admin.userRole()).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		act.click(admin.status()).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		String password = ReadFromExcel.single("Sheet1", 1, 2);
		admin.password().sendKeys(password);
		String empName = ReadFromExcel.single("Sheet1", 1, 3);
		admin.employeeName().sendKeys(empName);
		Thread.sleep(2000);
		act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		String username = GenerateDynamicData.dynamicName(ReadFromExcel.single("Sheet1", 1, 4));
		System.out.println(username);
		admin.username().sendKeys(username);
		admin.confirmPassword().sendKeys(password);
		admin.save().click();
		List<WebElement> adminUser = driver.findElements(By.xpath("//div[text()='"+ username +"']"));
		assertTrue(adminUser.size()>0,"Admin is not created");
		Reporter.log("Admin is created successfully...",true);
		
		
		
	}
	
//	@Test
//	public void tc_002_createAdminWithValidData() throws InterruptedException {
//
//	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
//	    Actions act = new Actions(driver);
//
//	    HomePagePom home = new HomePagePom(driver);
//	    AdminPom admin = new AdminPom(driver);
//
//	    home.admin().click();
//	    wait.until(ExpectedConditions.elementToBeClickable(admin.addPlus())).click();
//
//	    act.click(admin.userRole()).sendKeys(Keys.ARROW_DOWN, Keys.ENTER).perform();
//	    act.click(admin.status()).sendKeys(Keys.ARROW_DOWN, Keys.ENTER).perform();
//
//	    admin.employeeName().sendKeys("Thomas");
//	    wait.until(ExpectedConditions.visibilityOfElementLocated(
//	            By.xpath("//div[@role='listbox']")));
//	    act.sendKeys(Keys.ARROW_DOWN, Keys.ENTER).perform();
//
//	    String username = GenerateDynamicData.dynamicName("AdminUser");
//
//	    admin.username().sendKeys(username);
//
//	    // ✅ Valid password policy
//	    admin.password().sendKeys("Admin@123");
//	    admin.confirmPassword().sendKeys("Admin@123");
//
//	    // wait for loader before save
//	    wait.until(ExpectedConditions.invisibilityOfElementLocated(
//	            By.className("oxd-form-loader")));
//
//	    wait.until(ExpectedConditions.elementToBeClickable(admin.save()));
//	    admin.save().click();
//
//	    // wait for success toast
//	    By successToast = By.xpath("//p[contains(text(),'Successfully Saved')]");
//	    wait.until(ExpectedConditions.visibilityOfElementLocated(successToast));
//
//	    Assert.assertTrue(driver.findElement(successToast).isDisplayed(),
//	            "Admin user not created");
//	}
	@Test
	public void tc_003_passwordMismatch() {

	    HomePagePom home = new HomePagePom(driver);
	    AdminPom admin = new AdminPom(driver);
	    Actions act = new Actions(driver);

	    home.admin().click();
	    admin.addPlus().click();

	    act.click(admin.userRole()).sendKeys(Keys.ARROW_DOWN, Keys.ENTER).perform();
	    act.click(admin.status()).sendKeys(Keys.ARROW_DOWN, Keys.ENTER).perform();

	    admin.employeeName().sendKeys("Paul Collings");
	    act.sendKeys(Keys.ARROW_DOWN, Keys.ENTER).perform();

	    admin.username().sendKeys("Admin");
	    admin.password().sendKeys("admin123");
	    admin.confirmPassword().sendKeys("admin1234");
	    admin.save().click();

	    Assert.assertTrue(driver.getPageSource().contains("Passwords do not match"));
	}
	
	
	@Test
    public void tc_004_verifyCancelButton() {

        HomePagePom home = new HomePagePom(driver);
        AdminPom admin = new AdminPom(driver);

        home.admin().click();
        admin.addPlus().click();
        admin.cancel().click();

        Assert.assertTrue(admin.addPlus().isDisplayed(),"User not navigated back to Admin list page");
    }

	@Test
	public void tc_005_editAdminUser() {

	    HomePagePom home = new HomePagePom(driver);
	    AdminPom admin = new AdminPom(driver);
	    Actions act = new Actions(driver);
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

	    home.admin().click();
	    admin.editIcon().click();

	    // wait for edit form to load
	    wait.until(ExpectedConditions.invisibilityOfElementLocated(
	            By.className("oxd-form-loader")));

	    act.click(admin.status())
	       .sendKeys(Keys.ARROW_DOWN, Keys.ENTER)
	       .perform();

	    // wait again after dropdown change
	    wait.until(ExpectedConditions.invisibilityOfElementLocated(
	            By.className("oxd-form-loader")));

	    wait.until(ExpectedConditions.elementToBeClickable(admin.save()));
	    admin.save().click();

	    wait.until(ExpectedConditions.visibilityOf(admin.successToast()));

	    Assert.assertTrue(admin.successToast().isDisplayed(),
	            "Admin user not updated");
	}

	    @Test
	    public void tc_006_verifyPageRefresh() {

	        HomePagePom home = new HomePagePom(driver);
	        AdminPom admin = new AdminPom(driver);

	        home.admin().click();
	        driver.navigate().refresh();

	        Assert.assertTrue(admin.addPlus().isDisplayed());
	                System.out.println("Admin list not displayed after refresh");
	    }
	@Test
	public void tc_007_filterByUserRole() {

	    HomePagePom home = new HomePagePom(driver);
	    AdminPom admin = new AdminPom(driver);
	    Actions act = new Actions(driver);
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    home.admin().click();

	    act.click(admin.userRole())
	       .sendKeys(Keys.ARROW_DOWN, Keys.ENTER)
	       .perform();

	    wait.until(ExpectedConditions.elementToBeClickable(admin.searchButton()));
	    admin.searchButton().click();

	    wait.until(ExpectedConditions.visibilityOf(admin.searchResult()));

	    Assert.assertTrue(admin.searchResult().isDisplayed(),
	            "Filtered results not displayed");
	}
	
	@Test
	public void tc_008_verifyNoRecordsFound() {

	    HomePagePom home = new HomePagePom(driver);
	    AdminPom admin = new AdminPom(driver);
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    home.admin().click();

	    admin.username().sendKeys("NoUser123");
	    admin.searchButton().click();

	    // wait for loader to disappear if present
	    wait.until(ExpectedConditions.invisibilityOfElementLocated(
	            By.className("oxd-form-loader")));

	    // wait for "No Records Found" message
	    wait.until(ExpectedConditions.visibilityOf(
	            admin.noRecordsFoundMessage()));

	    Assert.assertTrue(admin.noRecordsFoundMessage().isDisplayed(),
	            "No records found message not displayed");
}
	
	 @Test
	    public void tc_009_verifyResetButton() {

	        HomePagePom home = new HomePagePom(driver);
	        AdminPom admin = new AdminPom(driver);

	        home.admin().click();

	        admin.username().sendKeys("Admin");
        admin.resetButton().click();
	        Assert.assertEquals(admin.username().getAttribute("value"), "",
	                "Reset button did not clear the field");
	    }
	@Test
	public void tc_010_verifyAdminPageLoads() {

	    HomePagePom home = new HomePagePom(driver);
	    AdminPom admin = new AdminPom(driver);

	    home.admin().click();

	    Assert.assertTrue(admin.addPlus().isDisplayed(),
	            "Admin page did not load properly");
	}
	
	@Test
	public void tc_011_verifyAddUserFormUI() {

	    HomePagePom home = new HomePagePom(driver);
	    AdminPom admin = new AdminPom(driver);

	    home.admin().click();
	    admin.addPlus().click();

	    Assert.assertTrue(admin.userRole().isDisplayed());
	    Assert.assertTrue(admin.employeeName().isDisplayed());
	    Assert.assertTrue(admin.username().isDisplayed());
	    Assert.assertTrue(admin.password().isDisplayed());
	    Assert.assertTrue(admin.confirmPassword().isDisplayed());
	}
	
	@Test
	public void tc_012_verifyUsernameNoSpaces() {

	    HomePagePom home = new HomePagePom(driver);
	    AdminPom admin = new AdminPom(driver);

	    home.admin().click();
	    admin.addPlus().click();

	    admin.username().sendKeys("Admin User");

	    String value = admin.username().getAttribute("value");

	    Assert.assertFalse(value.contains(" "),
	            "Username field accepts spaces");
	}
	
	@Test
	public void tc_013_verifyPasswordMismatchValidation() {

	    HomePagePom home = new HomePagePom(driver);
	    AdminPom admin = new AdminPom(driver);

	    home.admin().click();
	    admin.addPlus().click();

	    admin.password().sendKeys("admin123");
	    admin.confirmPassword().sendKeys("admin456");

	    Assert.assertTrue(driver.getPageSource().contains("Passwords do not match"),
	            "Password mismatch validation not displayed");
	}
	
	@Test
	public void tc_014_verifyAdminTableHasRecords() {

	    HomePagePom home = new HomePagePom(driver);
	    AdminPom admin = new AdminPom(driver);

	    home.admin().click();

	    Assert.assertTrue(admin.searchResult().isDisplayed(),
	            "Admin records table not displayed");
	}
	
	






	




}
