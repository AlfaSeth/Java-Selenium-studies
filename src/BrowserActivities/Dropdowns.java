package BrowserActivities;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Dropdowns {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		//SeleniumManager
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.findElement(By.id("divpaxinfo")).click();
		Thread.sleep(2000L);
		/*int i=1;
	while(i<5)
	{
		driver.findElement(By.id("divAdult")).click();
		i++;
	}*/
for(int i=1;i<5;i++)
{
	driver.findElement(By.id("divAdult")).click();
}
	
		driver.findElement(By.id("btnclosepaxoption")).click();
		
		
	}


}