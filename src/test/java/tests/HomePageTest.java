package tests;

import base.TestBase;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class HomePageTest extends TestBase {

	@BeforeMethod
	public void setup() {
		OpenBrowser();
	}

	@Test
	public void HomePageTest() throws InterruptedException {
		Actions actions = new Actions(driver);
		actions.moveToElement(driver.findElement(By.linkText("Pages"))).perform();
		driver.findElement(By.linkText("Contact")).click();
		Assert.assertTrue(driver.getCurrentUrl().contains("contact"), "Failed to navigate to contact page");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

		try {
			wait.until(ExpectedConditions.alertIsPresent());
			driver.switchTo().alert().accept();
			System.out.println("Alert handled successfully");
		} catch (Exception e) {
			System.out.println("No alert appeared");
		}
	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}
}
