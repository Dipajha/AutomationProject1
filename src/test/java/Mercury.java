import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Mercury {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/test/newtours/register.php");
		driver.findElement(By.name("firstName")).sendKeys("dipa");
		driver.findElement(By.name("lastName")).sendKeys("jha");
		driver.findElement(By.name("phone")).sendKeys("88****");
		driver.findElement(By.name("userName")).sendKeys("dipa@1823");
		driver.findElement(By.name("address1")).sendKeys("noida");
		driver.findElement(By.name("city")).sendKeys("noida");
		driver.findElement(By.name("state")).sendKeys("up");
		driver.findElement(By.name("postalCode")).sendKeys("1823");
		driver.findElement(By.name("country")).click();
		driver.findElement(By.name("email")).sendKeys("dipa");
		driver.findElement(By.name("password")).sendKeys("dipa18");
		driver.findElement(By.name("confirmPassword")).sendKeys("dipa18");




	}

}
