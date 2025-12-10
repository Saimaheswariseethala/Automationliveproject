package tutorialsninjasregister;

import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_RF_008 {
@Test
public void verifypassword() {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	driver.get("https://tutorialsninja.com/demo/");
	driver.findElement(By.xpath("//span[text()='My Account']")).click();
	driver.findElement(By.linkText("Register")).click();
	driver.findElement(By.id("input-firstname")).sendKeys("sai maheswari");
	driver.findElement(By.id("input-lastname")).sendKeys("maheswari");
	driver.findElement(By.id("input-email")).sendKeys(generatenewemail());
	driver.findElement(By.id("input-telephone")).sendKeys("97498687648");
	driver.findElement(By.name("password")).sendKeys("sai566mahi");
	driver.findElement(By.name("confirm")).sendKeys("hfjljfkd");
	driver.findElement(By.name("newsletter")).click();
	driver.findElement(By.name("agree")).click();
	driver.findElement(By.cssSelector("input[value='Continue']")).click();
	
	//Assert.assertTrue(driver.findElement(By.xpath("//div[@class='col-sm-10']//div[text()='Password confirmation does not match password!']")).isDisplayed());
		String expectedwarningmessage="Password confirmation does not match password!";
		Assert.assertEquals(driver.findElement(By.xpath("//input[@id='input-confirm']/following-sibling::div")).getText(), expectedwarningmessage);
}
public String generatenewemail() {
	return new Date().toString().replaceAll("\\s","").replaceAll("\\:","")+"@gmail.com";
}
}
