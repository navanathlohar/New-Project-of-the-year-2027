import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Scope {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,500)");
		Thread.sleep(5000L);
		js.executeScript("querySelector('.tableFixHead').scrollTop=5000");
		
		System.out.println(driver.findElements(By.tagName("a")).size());
		
		WebElement footDriver=driver.findElement(By.id("gf-BIG"));
		System.out.println(footDriver.findElements(By.tagName("a")).size());
		
		WebElement columnDriver=driver.findElement(By.xpath("//table/tbody/tr/td[1]/ul"));
		System.out.println(columnDriver.findElements(By.tagName("a")).size());
		
		for(int i=0; i<columnDriver.findElements(By.tagName("a")).size();i++)
				{
			String clickOnTab=Keys.chord(Keys.CONTROL,Keys.ENTER);
			columnDriver.findElements(By.tagName("a")).get(i).sendKeys(clickOnTab);
			Thread.sleep(2000L);
				}
		
			Set<String>abc=driver.getWindowHandles();
			Iterator<String>it=abc.iterator();
				
		
			while(it.hasNext())
			{
				driver.switchTo().window(it.next());
				System.out.println(driver.getTitle());
				
			}
			
				
	}

}
