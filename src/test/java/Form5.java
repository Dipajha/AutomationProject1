import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Form5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.tutorialspoint.com/selenium/practice/text-box.php");
		driver.findElement(By.id("fullname")).sendKeys("dipa");
		driver.findElement(By.id("email")).sendKeys("dipa@1823");
		driver.findElement(By.id("address")).sendKeys("noida");
		driver.findElement(By.id("password")).sendKeys("dipa@");



	}

}
