package testCases;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.RegisterPage;

 

public class RegisterTest {
	WebDriver driver;
	
	@BeforeMethod
	public void setup() {
		 driver = new ChromeDriver();
		 driver.manage().window().maximize();        
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 driver.get("https://logicnextgen.com/projects/logiccart/upload/index.php?route=account/register&language=en-gb");
	}
	@Test
    public void registerUser() throws InterruptedException{
		RegisterPage rp = new RegisterPage(driver);
		Thread.sleep(2000);
        rp.enterFirstName("Keshav");
        Thread.sleep(2000);
        rp.enterLastName("Kapoor");
        Thread.sleep(9000);
        rp.enterLastName("kundan@gmail.com");
        Thread.sleep(9000);
}
	@AfterMethod
    public void tearDown() {
		

        driver.quit();

    }
}
