package Locators;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		//Implicit wait up to 5 sec timeout
		
		System.setProperty("webdriver.chrome.driver", "/Users/maart/OneDrive/Documents/chromedriver.exe");
    	WebDriver driver = new ChromeDriver();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
    	driver.get("https://rahulshettyacademy.com/locatorspractice/");
    	driver.findElement(By.id("inputUsername")).sendKeys("rahul");
    	driver.findElement(By.name("inputPassword")).sendKeys("Hallo123");
    	driver.findElement(By.className("signInBtn")).click();
    	System.out.println(driver.findElement(By.cssSelector("p.error")).getText());
    	driver.findElement(By.linkText("Forgot your password?")).click();
    	Thread.sleep(1000);
    	driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("John");
    	driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys("john@rsa.com");
    	driver.findElement(By.xpath("//input[@type='text'][2]")).clear();
    	driver.findElement(By.cssSelector("input[type='text']:nth-child(3)")).sendKeys("john@gmail.com");
    	driver.findElement(By.xpath("//form/input[3]")).sendKeys("34513466257");
    	driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
    	System.out.println(driver.findElement(By.cssSelector("form p")).getText());
    	driver.findElement(By.cssSelector(".go-to-login-btn")).click();
    	Thread.sleep(1000);
    	driver.findElement(By.id("inputUsername")).sendKeys("rahul");
    	driver.findElement(By.cssSelector("input[type*='pass']")).sendKeys("rahulshettyacademy");
    	driver.findElement(By.id("chkboxOne")).click();
    	driver.findElement(By.id("chkboxTwo")).click();
    	driver.findElement(By.cssSelector(".submit.signInBtn")).click();
    	
    	
    	
    	
	}

}
