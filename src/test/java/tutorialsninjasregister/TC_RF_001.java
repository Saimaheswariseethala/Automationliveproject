package tutorialsninjasregister;

import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_RF_001 {

	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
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
		
		
	}
	public static String generatenewemail() {
		return new Date().toString().replaceAll("\\s","").replaceAll("\\:","")+"@gmail.com";
		
		
		
		

	}

}
