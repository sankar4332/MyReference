package org.Selenium;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AlertDemo {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://letcode.in/alert");
		driver.manage().window().maximize();
	  driver.findElement(By.id("accept")).click();
	
		//driver.findElement(By.id("prompt")).click();
	    Alert att =driver.switchTo().alert();
		
        	Thread.sleep(3000);
	      //   att.sendKeys("Sankar");
	          att.accept();
	   driver.quit();
	}
}
