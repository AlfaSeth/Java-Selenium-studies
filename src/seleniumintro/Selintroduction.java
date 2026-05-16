package seleniumintro;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Selintroduction {

    public static void main(String[] args) {
    	//Invoking browser
    	//Chrom - ChromeDriver ->Methods close get
    	//WebDriver close get
    	//WebDriver methods + class methods
    	//chromedrive.exe ->Chrome browser
    	//step to invoke chrome browser //

    	//Chrome
    	System.setProperty("webdriver.chrome.driver", "/Users/maart/OneDrive/Documents/chromedriver.exe");
    	WebDriver driver = new ChromeDriver();
    	
    	//Firefox
    	System.setProperty("webdriver.gecko.driver", "/Users/maart/OneDrive/Document.s/geckodriver.exe");
    	WebDriver driver1 = new FirefoxDriver();
    	
    	//Microsoft edge
    	System.setProperty("webdriver.edge.driver", "/Users/maart/OneDrive/Documents/geckodriver.exe");
    	WebDriver driver2 = new EdgeDriver();
    	
    	
    	
        driver.get("https://rahulshettyacademy.com/");
        System.out.println(driver.getTitle());
        System.out.println(driver.getCurrentUrl());
        driver.close();
        
        ////////////////////////
     
        import org.openqa.selenium.WebDriver;

        import org.openqa.selenium.chrome.ChromeDriver;

        import org.openqa.selenium.edge.EdgeDriver;

        import org.openqa.selenium.firefox.FirefoxDriver;



        public class SelIntroduction {



        public static void main(String[] args) {



        //Invoking Browser

        //Chrome - ChromeDriver exten->Methods close get

        //Firefox- FirefoxDriver ->methods close get

        // WebDriver  close  get

        //WebDriver methods + class methods


        // Chrome

                 ChromeOptions options = new ChromeOptions();

                 options.addArguments("--remote-allow-origins=*");

        System.setProperty("webdriver.chrome.driver", "/Users/rahulshetty/Documents/chromedriver");

        WebDriver driver = new ChromeDriver(options);




        //Firefox

        System.setProperty("webdriver.gecko.driver", "/Users/rahulshetty/Documents/geckodriver");

        WebDriver driver1 = new FirefoxDriver();



        //Microsoft Edge

        System.setProperty("webdriver.edge.driver", "/Users/rahulshetty/Documents/msedgedriver");

        WebDriver driver2 = new EdgeDriver();






        driver.get("https://rahulshettyacademy.com");

        System.out.println(driver.getTitle());

        System.out.println(driver.getCurrentUrl());

        driver.close();

        //driver.quit();
        
        
        
        
    }
}