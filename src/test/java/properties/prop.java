package properties;

import java.io.File;
import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class prop 
{
	@Test
	public void p1() throws Exception
	{
		String path="./ExternalResourcesFiles/Commondataorange.properties";
		FileInputStream fis=new FileInputStream(new File(path));
		Properties pro=new Properties(); 
		pro.load(fis);
		WebDriver driver;
		String URL=pro.getProperty("url");
		String BROWSER=pro.getProperty("browser");
		String USERNAME=pro.getProperty("username");
		String PASSWORD=pro.getProperty("password");
		if(BROWSER.equals("Chrome"))
		{
			driver=new ChromeDriver();
		}
		else if(BROWSER.equals("Firefox"))
		{
			driver=new FirefoxDriver();
		}
		else if(BROWSER.equals("Edge"))
		{
			driver=new EdgeDriver();
		}
		else
		{
			driver=new ChromeDriver();
		}
		driver.get(URL);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.name("username")).sendKeys(USERNAME);
		driver.findElement(By.name("password")).sendKeys(PASSWORD);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		driver.quit();
	}
}
