package LoginModule;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.crm.BaseClass.HomePageBase;
import com.crm.pom.LoginPom;

public class Login extends HomePageBase {
	
	@Test
	public void tc_001_loginWithValidCredentials() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    LoginPom login = new LoginPom(driver);

	    login.username().sendKeys("Admin");
	    login.password().sendKeys("Admin@123");
	    login.loginButton().click();

	    wait.until(ExpectedConditions.titleContains("OrangeHRM"));

	    Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"),
	            "Login failed with valid credentials");
	}
	
	



}
