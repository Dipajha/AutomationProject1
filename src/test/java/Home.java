import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Home {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://practice-automation.com/form-fields/");
		driver.findElement(By.id("name-input")).sendKeys("dipa");
		driver.findElement(By.id("drink3")).click();
		Thread.sleep(5000);
		driver.findElement(By.id("color4")).click();

		
		Thread.sleep(5000);
		driver.findElement(By.id("email")).sendKeys("dipa@1823");
		Thread.sleep(5000);
		driver.findElement(By.id("message")).sendKeys("I like automation");
	}

}
