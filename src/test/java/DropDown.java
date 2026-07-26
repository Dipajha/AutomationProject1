import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DropDown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/test/newtours/register.php");
		Select select = new Select(driver.findElement(By.name("country")));
		Thread.sleep(5000);
        select.selectByVisibleText("INDIA");
        Thread.sleep(5000);
        select.selectByVisibleText("JAPAN");
        
        Thread.sleep(5000);
        select.selectByVisibleText("BHUTAN");
        Thread.sleep(5000);
        select.selectByVisibleText("CANADA");
        
	}

}
