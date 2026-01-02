package Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class JsExecutor 
{
	@Test
	public void js1()
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		JavascriptExecutor js=(JavascriptExecutor)driver;
		String pw=driver.getWindowHandle();
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		WebElement ele=driver.findElement(By.id("small-searchterms"));
		js.executeScript("arguments[0].value=arguments[1]",ele,"imac");
		WebElement ele1=driver.findElement(By.xpath("//input[@type='submit']"));
		js.executeScript("arguments[0].click()",ele1);
		driver.navigate().back();
		WebElement ele2=driver.findElement(By.xpath("//span[text()='1590.00']"));
		js.executeScript("arguments[0].scrollIntoView()",ele2);
		
		js.executeScript("window.location=arguments[0]", "https://www.amazon.com");
		//driver.switchTo().window(pw); ->It won't work as the applications are different
		js.executeScript("window.location=arguments[0]", "https://demowebshop.tricentis.com/");
		WebElement ele3=driver.findElement(By.xpath("//img[@title='Show details for $25 Virtual Gift Card']"));
		Point p=ele3.getLocation();
		int x=p.getX();
		int y=p.getY();
		System.out.println(x);
		System.out.println(y);
		js.executeScript("window.scrollBy("+x+","+y+")");
		js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
		driver.quit();
	}
	@Test
	public void js2()
	{
		WebDriver driver=new FirefoxDriver();
		driver.get("https://shop.polymer-project.org/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		/*
		 * SearchContext
		 * sc=driver.findElement(By.xpath("//body/shop-app")).getShadowRoot();
		 * SearchContext sc1=sc.findElement(By.xpath("//iron-pages")).getShadowRoot();
		 * SearchContext sc2=sc1.findElement(By.xpath("//shop-home")).getShadowRoot();
		 * sc2.findElement(By.
		 * xpath("//h2[text()='Men's Outerwear']/ancestor::div/descendant::a[text()='Shop Now']"
		 * )).click();*/
		
		SearchContext sc=driver.findElement(By.cssSelector("shop-app")).getShadowRoot();
		SearchContext sc1=sc.findElement(By.cssSelector("iron-pages")).getShadowRoot();
		SearchContext sc2=sc1.findElement(By.cssSelector("shop-home")).getShadowRoot();
		sc2.findElement(By.xpath("a[text()='Shop Now']")).click();
		
	}
}
