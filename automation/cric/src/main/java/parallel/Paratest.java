package parallel;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Paratest {
	@Test
	public void opengoogle()
	{
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/amp/s/www.interviewbit.com/manual-testing-interview-questions/amp/");
	}
	@Test
	public void openfirefox()
	{
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.firefox.com/en-US/?utm_campaign=SET_DEFAULT_BROWSER");
		}

}
