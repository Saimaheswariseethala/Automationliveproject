package tutorialsninjasregister;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_RF_004 {
@Test
	public void verifyregisterpagewithoutfillfilelds() {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://tutorialsninja.com/demo/");
		driver.findElement(By.xpath("//span[text()='My Account']")).click();
		driver.findElement(By.linkText("Register")).click();
        driver.findElement(By.cssSelector("input[value='Continue']")).click();
        String expectedFirstnamewarning= "First Name must be between 1 and 32 characters!";
        String expectedLastnamewarning= "Last Name must be between 1 and 32 characters!";
        String expectedEmailwarning= "E-Mail Address does not appear to be valid!";
        String expectedTelephonewarning="Telephone must be between 3 and 32 characters!";
        String expectedPasswordwarning="Password must be between 4 and 20 characters!";
        String expectedprivacypolicywarning="Warning: You must agree to the Privacy Policy!";
        
        Assert.assertEquals(driver.findElement(By.xpath("//input[@id='input-firstname']/following-sibling::div")).getText(), expectedFirstnamewarning);
        Assert.assertEquals(driver.findElement(By.xpath("//input[@id='input-lastname']/following-sibling::div")).getText(), expectedLastnamewarning);
        Assert.assertEquals(driver.findElement(By.xpath("//input[@id='input-email']/following-sibling::div")).getText(),expectedEmailwarning);
        Assert.assertEquals(driver.findElement(By.xpath("//input[@id='input-telephone']/following-sibling::div")).getText(), expectedTelephonewarning);
        Assert.assertEquals(driver.findElement(By.xpath("//input[@id='input-password']/following-sibling::div")).getText(),expectedPasswordwarning);
      Assert.assertEquals(driver.findElement(By.xpath("//div[class='alert alert-danger alert-dismissible']")).getText(),expectedprivacypolicywarning);  
driver.quit();
}
}