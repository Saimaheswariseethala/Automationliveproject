package tutorialsninjasregister;

import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_RF_006 {

@Test
public void verifyregisteringaccountbysayNOtonewsletter() {
	WebDriver driver= new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	driver.get("https://tutorialsninja.com/demo/");
	driver.findElement(By.xpath("//span[text()='My Account']")).click();
	driver.findElement(By.linkText("Register")).click();
	driver.findElement(By.id("input-firstname")).sendKeys("sai");
	driver.findElement(By.id("input-lastname")).sendKeys("maheswari");
	driver.findElement(By.id("input-email")).sendKeys(generateemail());
	driver.findElement(By.id("input-telephone")).sendKeys("5638593573");
	driver.findElement(By.id("input-password")).sendKeys("sai566mahi");
	driver.findElement(By.id("input-confirm")).sendKeys("sai566mahi");
	driver.findElement(By.xpath("//input[@name='newsletter'][@value='0']")).click();
	driver.findElement(By.xpath("//input[@name='agree'][@value='1']")).click();
	driver.findElement(By.cssSelector("input[value='Continue']")).click();
	driver.findElement(By.linkText("Continue")).click();
	driver.findElement(By.linkText("Subscribe / unsubscribe to newsletter")).click();
	
	Assert.assertTrue(driver.findElement(By.xpath("//ul[@class='breadcrumb']//a[text()='Newsletter']")).isDisplayed());
Assert.assertTrue(driver.findElement(By.xpath("//input[@name='newsletter'][@value='0']")).isSelected());
driver.quit();
}
public String generateemail() {
	return new Date().toString().replaceAll("\\s","").replaceAll("\\:", "")+"@gmail.com";
}

}
