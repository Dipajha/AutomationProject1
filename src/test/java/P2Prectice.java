import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class P2Prectice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.findElement(By.id("name")).sendKeys("dipa");
		driver.findElement(By.id("email")).sendKeys("dipa@1823");
		driver.findElement(By.id("phone")).sendKeys("88*****");
		driver.findElement(By.id("textarea")).sendKeys("noida");
		driver.findElement(By.id("female")).click();
		driver.findElement(By.id("sunday")).click();
	}

}
