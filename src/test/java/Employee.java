import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Employee {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://logicnextgen.com/projects/AutomationTestingPractice/register.php");
		driver.findElement(By.id("firstName")).sendKeys("Dipa");
		driver.findElement(By.id("lastName")).sendKeys("Jha");
		driver.findElement(By.id("username")).sendKeys("Dipa");
		driver.findElement(By.id("email")).sendKeys("dipa1@gmail.com");
		driver.findElement(By.id("address")).sendKeys("noida");
		driver.findElement(By.id("address2")).sendKeys("noida");
		
		Select select = new Select(driver.findElement(By.id("country")));
		Thread.sleep(5000);
        select.selectByVisibleText("INDIA");
        Thread.sleep(5000);
        select.selectByVisibleText("BHUTAN");
        Thread.sleep(5000);
        select.selectByVisibleText("ITALY");
        Thread.sleep(5000);
        select.selectByVisibleText("JAPAN");
        Thread.sleep(5000);
        select.selectByVisibleText("IRAN");
		
        Select select1 = new Select(driver.findElement(By.id("state")));
		Thread.sleep(5000);
        select1.selectByVisibleText("Manipur");
        Thread.sleep(5000);
        select1.selectByVisibleText("Goa");
        Thread.sleep(5000);
        select1.selectByVisibleText("Bihar");
        Thread.sleep(5000);
        select1.selectByVisibleText("Gujarat");
        Thread.sleep(5000);
        select1.selectByVisibleText("Assam");
        
        
		driver.findElement(By.id("zip")).sendKeys("201301");
		driver.findElement(By.id("ShippingAddressKapoor1")).click();
		driver.findElement(By.id("Creditcard1")).click();
		driver.findElement(By.id("cc-name")).sendKeys("Dipa jha");
		driver.findElement(By.id("cc-number")).sendKeys("1823");
		driver.findElement(By.id("cc-expiration")).sendKeys("01-08-28");
		driver.findElement(By.id("cc-cvv")).sendKeys("1823");
		Thread.sleep(5000);
		driver.findElement(By.id("Creditcard1")).click();
		
	}

}
