import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Registration2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://logicnextgen.com/projects/logiccart/upload/index.php?route=account/register&language=en-gb");
		driver.findElement(By.id("input-firstname")).sendKeys("dipa");
		driver.findElement(By.id("input-lastname")).sendKeys("jha");
		driver.findElement(By.id("input-email")).sendKeys("dipa1@gmail.com");
		driver.findElement(By.id("input-telephone")).sendKeys("823456798");
		driver.findElement(By.id("input-password")).sendKeys("123456");
		Thread.sleep(5000);
		driver.findElement(By.id("newsletter-yes")).click();
		Thread.sleep(5000);
		driver.findElement(By.id("k_kapoor_check_box")).click();
		Thread.sleep(5000);
		driver.findElement(By.id("k_kapoor_developer_button")).click();
		driver.get("https://logicnextgen.com/projects/logiccart/upload/index.php?route=account/login&language=en-gb");
		driver.findElement(By.id("input-email")).sendKeys("dipa1@gmail.com");
		driver.findElement(By.id("input-password")).sendKeys("123456");
		Thread.sleep(5000);
		driver.findElement(By.id("login_button_kapoor1")).click();

	}

}
