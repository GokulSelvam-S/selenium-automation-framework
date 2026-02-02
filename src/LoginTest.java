
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.LoginPage;
import utils.DBUtil;

public class LoginTest {
	WebDriver driver;
	
	LoginPage lp;
	
	@BeforeMethod
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com");
		lp = new LoginPage(driver);
	}
	
	@Test
	public void validateTest() {
		lp.enterUsername("Admin");
		lp.enterPassword("admin123");
		lp.clickLogin();
		
		String dashboardText = driver.findElement(By.xpath("//h6[text() = 'Dashboard']")).getText();
		Assert.assertEquals(dashboardText, "Dashboard");
		
		boolean result = DBUtil.checkUserExists("Admin");
		Assert.assertTrue(result);
	}
	
	@Test
	public void invalidLoginTest() {

	    lp.enterUsername("Admin");
	    lp.enterPassword("wrong123");
	    lp.clickLogin();

	    String error =
	    lp.geterrorMessage();

	    Assert.assertTrue(error.contains("Invalid credentials"));
	}

	
	@AfterMethod
	public void tearDown() {
		driver.quit();
	}
}
