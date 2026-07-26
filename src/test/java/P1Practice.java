import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class P1Practice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/automation-practice-form");
		driver.findElement(By.id("firstName")).sendKeys("dipa");
		driver.findElement(By.id("lastName")).sendKeys("jha");
		driver.findElement(By.id("userEmail")).sendKeys("dipa@1823");
		driver.findElement(By.id("gender-radio-2")).click();
		
		driver.findElement(By.id("hobbies-checkbox-3")).click();
	}

}
