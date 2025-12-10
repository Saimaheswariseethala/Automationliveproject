package tutorialsninjasregister;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_RF_009{
@Test
public void verifyregisteraccountwithalreadyusedemail() {
	WebDriver driver= new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	driver.get("https://tutorialsninja.com/demo/");
	driver.findElement(By.xpath("//span[text()='My Account']")).click();
	driver.findElement(By.linkText("Register")).click();
	driver.findElement(By.id("input-firstname")).sendKeys("sai");
	driver.findElement(By.id("input-lastname")).sendKeys("maheswari");
	driver.findElement(By.id("input-email")).sendKeys("sai566mahi@gmail.com");
	driver.findElement(By.id("input-password")).sendKeys("sai566mahi");
	driver.findElement(By.id("input-confirm")).sendKeys("sai566mahi");
	driver.findElement(By.id("input-telephone")).sendKeys("5639865890");
	driver.findElement(By.xpath("//input[@name='newsletter'][@value='1']")).click();
	driver.findElement(By.xpath("//input[@name='agree'][@value='1']")).click();
	driver.findElement(By.cssSelector("input[value='Continue']")).click();
	String expectedemailwarningmessage= "Warning: E-Mail Address is already registered!";
	Assert.assertEquals(driver.findElement(By.xpath("//div[@class='alert alert-danger alert-dismissible']")).getText(),expectedemailwarningmessage );
	driver.quit();
	
}
}
