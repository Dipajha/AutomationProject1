import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.openqa.selenium.WebDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Register_log1 {
	
	public Logger logger; // Used for Log4j2

	@Test
	public void Register() throws InterruptedException {
		
		logger = LogManager.getLogger(this.getClass());// Log4j2
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://logicnextgen.com/projects/logiccart/upload/index.php?route=account/login&language=en-gb");
		logger.info("URL lunch done");

		
		driver.findElement(By.id("input-email")).sendKeys("kapoor" + System.currentTimeMillis() + "@test.com");
		logger.info("email entered successfully");
		
		driver.findElement(By.id("input-password")).sendKeys("Test@123");
		logger.info("Password entered successfully");
		
		Thread.sleep(5000);
		logger = LogManager.getLogger(this.getClass());// Log4j2
		
		
	}

}

