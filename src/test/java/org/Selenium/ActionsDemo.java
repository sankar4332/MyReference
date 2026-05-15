package org.Selenium;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ActionsDemo {
	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://jqueryui.com/droppable/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.switchTo().frame(0); //doubt
	    WebElement source = driver.findElement(By.id("draggable"));
	    
	    //  return type of find elements = webelement 
	   // return type of findelements = List<(webelement)>,
	 //   List<WebElement> elements = driver.findElements(By.id("draggable"));
	    
	    WebElement dest = driver.findElement(By.id("droppable"));
		
	    Actions ac = new Actions (driver);  //  Syntax for  Actions
	    
	    ac.dragAndDrop(source, dest).perform();
	  // ac.clickAndHold(source).moveToElement(dest).release().perform(); // in  method perform is must in Actions
	   driver.quit();
	}

}
