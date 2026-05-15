package org.Selenium;

import java.time.Duration;



import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class JSExecutor {

	public static void main(String[] args) throws Throwable  {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
	    driver.get("https://www.amazon.in/");
	    driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	  
	    
	    WebElement srchbox = driver.findElement(By.id("twotabsearchtextbox"));
	    
	    JavascriptExecutor js = (JavascriptExecutor) driver;   
	    
	    js.executeScript("arguments[0].value='MobilePhones';", srchbox);
	    
	    WebElement Btn = driver.findElement(By.id("nav-search-submit-button"));
	    
	    js.executeScript("arguments[0].click();", Btn);
	
	    js.executeScript("window.scrollTo(0,document.body.scrollHeight);" );
	      
	  //  js.executeScript("arguments[0].scrollIntoView(true)");

	    js.executeScript("window.scrollTo(0,0);");
	    
	    Thread.sleep(2000);
	  
	    WebElement Trendnow = driver.findElement(By.id("loom-desktop-inline-slot_featuredasins-heading"));
	    js.executeScript("arguments[0].scrollIntoView(true)", Trendnow);
	    
	    js.executeScript("arguments[0].style.border='5px solid red';", Trendnow);
	    
	    js.executeScript("alert ('Tst');" );
	    
	    Thread.sleep(2000);
	   
	    Alert at = driver.switchTo().alert();
        at.accept();          
	}

}
