import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CheckBox1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.tutorialspoint.com/selenium/practice/check-box.php");
		driver.findElement(By.name("c_io_1")).click();
		driver.findElement(By.name("c_io_5")).click();
		driver.findElement(By.name("c_io_9")).click();
		driver.findElement(By.name("c_io_13")).click();

	}

}
