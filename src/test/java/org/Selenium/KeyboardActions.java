package org.Selenium;


import org.openqa.selenium.By;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class KeyboardActions {
	public static void main(String[] args) throws InterruptedException  {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://text-compare.com/");
		driver.manage().window().maximize();
		
		
		WebElement src = driver.findElement(By.xpath("//textarea[@id='inputText1']"));
		WebElement des = driver.findElement(By.id("inputText2"));
			
		src.sendKeys("Good Day");
	
		Actions ac = new Actions(driver);
		ac.keyDown(Keys.CONTROL).sendKeys("a").keyDown(Keys.CONTROL).sendKeys("x").keyUp(Keys.CONTROL).perform();
		des.click();
		ac.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();
		
	}

}
