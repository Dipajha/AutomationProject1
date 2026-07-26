import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class RadioButton {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// TODO Auto-generated method stub
				WebDriverManager.chromedriver().setup();
				WebDriver driver = new ChromeDriver();
				driver.manage().window().maximize();
				driver.get("https://demo.guru99.com/test/radio.html");
				driver.findElement(By.id("vfb-7-1")).click();
				driver.findElement(By.id("vfb-7-2")).click();
				driver.findElement(By.id("vfb-7-3")).click();
				
				
	}

}
