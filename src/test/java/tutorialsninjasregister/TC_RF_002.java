package tutorialsninjasregister;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_RF_002 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver= new ChromeDriver();
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
driver.get("https://www.amazon.in/");
driver.findElement(By.xpath("//span[text()='Hello, sign in']")).click();
driver.findElement(By.id("ap_email_login")).sendKeys("sai566mahi@gmail.com");
driver.findElement(By.className("a-button-input")).click();
driver.findElement(By.id("auth-fpp-link-bottom")).click();
String email= "sai566mahi@gmail.com";
String passcode="owjk ovya eixz uixu";
driver.findElement(By.id("ap_email_login")).sendKeys("sai566mahi@gmail.com");
driver.findElement(By.className("a-button-input")).click();

	}

}
