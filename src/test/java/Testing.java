import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Testing {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://logicnextgen.com/projects/AutomationTestingPractice/index.php");
		driver.findElement(By.id("name")).sendKeys("Dipa");
		driver.findElement(By.id("email")).sendKeys("dipa1@gmail.com");
		driver.findElement(By.id("Female")).click();
		driver.findElement(By.id("mobile")).sendKeys("88******");
		driver.findElement(By.id("subjects")).sendKeys("java");
		driver.findElement(By.id("Music")).click();
		driver.findElement(By.id("address1")).sendKeys("noida");
		Select select = new Select(driver.findElement(By.id("state")));
		Thread.sleep(5000);
        select.selectByVisibleText("Delhi");
        Select select1 = new Select(driver.findElement(By.id("City")));
		Thread.sleep(5000);
        select1.selectByVisibleText("Agra");
		
		
		driver.findElement(By.id("buttonkapoor1")).click();
		
	}

}
