package org.Selenium;

import java.time.Duration;


import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ActionsSliders {

	public static void main(String[] args) throws InterruptedException  {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		 driver.get("https://jqueryui.com/slider/");
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		WebElement slid = driver.findElement(By.xpath("//*[@id=\"slider\"]"));	
		Thread.sleep(2000);
		 Actions ac = new Actions(driver);
		 ac.clickAndHold(slid).moveByOffset(20, 0).release().perform();
		 
		 driver.quit();
	}

}
