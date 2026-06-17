package org.Selenium;

import java.time.Duration;


import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DoubleClickandContextClick {
	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver =  new ChromeDriver();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	//	WebElement doubleclick = driver.findElement(By.xpath("//button[@ondblclick='myFunction()']"));
	//	Actions ac =new Actions (driver);
	//	ac.doubleClick(doubleclick).perform();
	//	Alert at =driver.switchTo().alert();
	//	at.accept();
		
		WebElement Rightclick = driver.findElement(By.xpath("//span[@class='context-menu-one btn btn-neutral']"));
		Actions ac= new Actions (driver);
		ac.contextClick(Rightclick).perform();
		ac.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ARROW_DOWN).keyUp(Keys.ARROW_DOWN).perform();
		ac.keyDown(Keys.ENTER).keyUp(Keys.ENTER).perform();
		system.out.println("Button clicked");
		Alert at = driver.switchTo().alert();
		at.accept();
		
		
	
	}
}
