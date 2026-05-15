package org.Selenium;

import java.util.Set;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WindowsHandling {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		 driver.get("https://demo.automationtesting.in/Windows.html");
		 driver.manage().window().maximize();
		 String parent = driver.getWindowHandle();
		 System.out.println(parent);
		 driver.findElement(By.xpath("//*[@id=\"Tabbed\"]/a/button")).click();
		 driver.findElement(By.xpath("//a[@target='_blank']")).click();
		 Set<String> mutliwindow = driver.getWindowHandles();
		 System.out.println(mutliwindow);
		 
		 for(String window: mutliwindow) {
			 if(!window.equals(parent)) {
				 driver.switchTo().window(window);
				 System.out.println(driver.getTitle());
				 System.out.println(driver.getCurrentUrl());
	 
			 }
		 }
			 driver.switchTo().window(parent);
			 System.out.println(driver.getTitle());
			 System.out.println(driver.getCurrentUrl());
		
		 driver.quit();
		 
		
		 

	}

}
