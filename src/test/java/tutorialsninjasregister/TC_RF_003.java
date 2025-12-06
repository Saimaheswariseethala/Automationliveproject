package tutorialsninjasregister;

import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_RF_003 {
@Test
	public void verifyallfieldswithvaliddetails()  {
		
WebDriver driver= new ChromeDriver();
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
driver.get("https://tutorialsninja.com/demo/");
driver.findElement(By.xpath("//span[text()='My Account']")).click();
driver.findElement(By.linkText("Register")).click();
driver.findElement(By.id("input-firstname")).sendKeys("sai maheswari");
driver.findElement(By.id("input-lastname")).sendKeys("seethala");
driver.findElement(By.id("input-email")).sendKeys(generatenewemail());
driver.findElement(By.id("input-telephone")).sendKeys("9490833301");
driver.findElement(By.id("input-password")).sendKeys("sai566mahi");
driver.findElement(By.id("input-confirm")).sendKeys("sai566mahi");
driver.findElement(By.cssSelector("input[name='newsletter'][value='1']")).click();
driver.findElement(By.name("agree")).click();
driver.findElement(By.cssSelector("input[value='Continue']")).click();
//validations.............................

Assert.assertTrue(driver.findElement(By.linkText("Logout")).isDisplayed());
Assert.assertTrue(driver.findElement(By.linkText("Success")).isDisplayed());


String actualproperdetailsone="Your Account Has Been Created!";
String actualproperdetailstwo="Congratulations! Your new account has been successfully created!";
String actualproperdetailsthree="You can now take advantage of member privileges to enhance your online shopping experience with us.";
String actualproperdetailsfour="If you have ANY questions about the operation of this online shop, please e-mail the store owner.";
String actualproperdetailsfive="A confirmation has been sent to the provided e-mail address. If you have not received it within the hour, please";
String actualproperdetailssix="contact us.";

String expectedproperdetails= driver.findElement(By.id("content")).getText();

Assert.assertTrue(expectedproperdetails.contains(actualproperdetailsone));
Assert.assertTrue(expectedproperdetails.contains(actualproperdetailstwo));
Assert.assertTrue(expectedproperdetails.contains(actualproperdetailsthree));
Assert.assertTrue(expectedproperdetails.contains(actualproperdetailsfour));
Assert.assertTrue(expectedproperdetails.contains(actualproperdetailsfive));
Assert.assertTrue(expectedproperdetails.contains(actualproperdetailssix));

driver.findElement(By.linkText("Continue")).click();

Assert.assertTrue(driver.findElement(By.linkText("Edit your account information")).isDisplayed());

driver.quit();
	}
	public String generatenewemail() {
		return new Date().toString().replaceAll("\\s","").replaceAll("\\:","")+"@gmail.com";
	}
	

}
	




	


