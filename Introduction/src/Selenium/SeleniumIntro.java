
package Selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class SeleniumIntro 
{

	public static void main(String[] args) {
		  System.out.println("Jai Ganesha");
	        try {
	            System.setProperty("webdriver.chrome.driver", "C:\\Program Files\\Java\\chrome-win64\\chromedriver.exe");
	            System.out.println(System.getProperty("webdriver.chrome.driver"));
	            ChromeOptions chromeOptions = new ChromeOptions();
	            chromeOptions.addArguments("no-sandbox");
	            chromeOptions.addArguments("--test-type");
	            chromeOptions.addArguments("disable-extensions");
	            chromeOptions.addArguments("--start-maximized");
	            WebDriver driver = new ChromeDriver(chromeOptions);
	            driver.get("https://www.google.com");
	            System.out.println("Google is selected");
	        } catch (Exception e) {
	            System.err.println(e);
	        }
	}
}

	
	
	
	
	
