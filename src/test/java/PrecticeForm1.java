import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class PrecticeForm1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.findElement(By.id("validationCustom01")).clear();
		driver.get("https://logicnextgen.com/projects/AutomationTestingPractice/practice-form-1.php");
		driver.findElement(By.id("validationCustom01")).sendKeys("dipa");
		driver.findElement(By.id("validationCustom02")).sendKeys("jha");
		driver.findElement(By.id("validationCustomUsername")).sendKeys("dipa@");
		driver.findElement(By.id("validationCustom03")).sendKeys("noida");
		driver.findElement(By.id("")).sendKeys("");
	}

}
