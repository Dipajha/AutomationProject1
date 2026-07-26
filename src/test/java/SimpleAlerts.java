import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SimpleAlerts {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://logicnextgen.com/projects/AutomationTestingPractice/alerts.php");
		Thread.sleep(9000);
		driver.findElement(By.id("SimpleAlerts1")).click();
		
		Alert alert1 = driver.switchTo().alert();
		Thread.sleep(9000);
		System.out.println(alert1.getText());
		alert1.accept();
		
		
	}

}
