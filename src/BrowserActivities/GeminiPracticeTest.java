package BrowserActivities;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class GeminiPracticeTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		//SeleniumManager
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.easyjet.com/en");
    	driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//button[@aria-label='Accept all cookies'])[1]")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement from = wait.until(ExpectedConditions.elementToBeClickable(By.id("from")));
		
		from.click();

		from.sendKeys(Keys.CONTROL + "a");
		from.sendKeys(Keys.BACK_SPACE);
		from.sendKeys("Luton");

		WebElement lutonOption = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//label[contains(@for,'LTN_from_option')]")
		));

		lutonOption.click();
		driver.findElement(By.id("to")).click();
		driver.findElement(By.id("to")).click();
		driver.findElement(By.id("to")).sendKeys("Pa");
		driver.findElements(By.xpath("//div[@data-testid='dropdown-container']"));
		driver.findElement(By.xpath("//label[@for='CDG_to_option']")).click();
		driver.findElement(By.xpath("//input[@id='who']")).click();
		driver.findElement(By.xpath("//div[@data-testid='adult-section'] //img[@data-testid='plus']")).click();
		driver.findElement(By.xpath("//div[@data-testid='child-section'] //img[@data-testid='plus']")).click();
		driver.findElement(By.xpath("//button[@data-testid='close-button']")).click();


	}
}
