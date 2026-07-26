import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC004 {


@Test(priority = 1)
public void Register()
{
	
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://logicnextgen.com/projects/logiccart/upload/index.php?route=account/register&language=en-gb\r\n"
			);
	
}
@Test(priority = 2)
public void Login ()
{
	
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://logicnextgen.com/projects/logiccart/upload/index.php?route=account/login&language=en-gb"
			);
	
}
}