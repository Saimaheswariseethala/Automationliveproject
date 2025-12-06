package tutorialsninjasregister;

import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_RF_0001 {
@Test
	public void verifyregisterwithmanditoryfields() {
		WebDriver driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.get("https://tutorialsninja.com/demo/");
		driver.findElement(By.xpath("//span[text()='My Account']")).click();
		driver.findElement(By.xpath("//a[text()='Register']")).click();
		driver.findElement(By.id("input-firstname")).sendKeys("sai maheswari");
		driver.findElement(By.id("input-lastname")).sendKeys("maheswari");
		driver.findElement(By.id("input-email")).sendKeys(generatenewemail());
		driver.findElement(By.id("input-telephone")).sendKeys("97498687648");
		driver.findElement(By.name("password")).sendKeys("sai566mahi");
		driver.findElement(By.name("confirm")).sendKeys("sai566mahi");
		driver.findElement(By.name("newsletter")).click();
		driver.findElement(By.name("agree")).click();
		driver.findElement(By.cssSelector("input[value='Continue']")).click();
//VERIFICATIONS........................................................................................		
		Assert.assertTrue(driver.findElement(By.linkText("Logout")).isDisplayed());
		String expectedresult="Your Account Has Been Created!";
		Assert.assertEquals(driver.findElement(By.xpath("//div[@id='common-success']//h1")).getText(), expectedresult);
		
		String actualproperdetailsone= "Congratulations! Your new account has been successfully created!";
		String actualproperdetailstwo="You can now take advantage of member privileges to enhance your online shopping experience with us.";
		String actualproperdetailsthree="If you have ANY questions about the operation of this online shop, please e-mail the store owner.";
		String actualproperdetailsfour="A confirmation has been sent to the provided e-mail address. If you have not received it within the hour, please";
		String actualproperdetailsfive="contact us";
		
		String expectedproperdetails = driver.findElement(By.id("content")).getText();
		
		Assert.assertTrue(expectedproperdetails.contains(actualproperdetailsone))	;
		Assert.assertTrue(expectedproperdetails.contains(actualproperdetailstwo))	;
		Assert.assertTrue(expectedproperdetails.contains(actualproperdetailsthree))	;
		Assert.assertTrue(expectedproperdetails.contains(actualproperdetailsfour))	;
		Assert.assertTrue(expectedproperdetails.contains(actualproperdetailsfive))	;
		
		driver.findElement(By.xpath("//a[text()='Continue']")).click();
		Assert.assertTrue(driver.findElement(By.linkText("Edit your account information")).isDisplayed());
		
	    driver.quit();
		
		
			
		
	}
	public static String generatenewemail() {
		return new Date().toString().replaceAll("\\s","").replaceAll("\\:","")+"@gmail.com";
		
		
		
		

	}

}
