package org.Selenium;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TakesScreenshotClass {

	public static void main(String[] args) throws IOException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
// TakeScreenshot		
		driver.get("https://opensource-demo.orangehrmlive.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		WebElement user = driver.findElement(By.name("username"));
		WebElement psswrd = driver.findElement(By.name("password"));
		WebElement btn = driver.findElement(By.xpath("//button[@type='submit']"));
		user.sendKeys("Admin");
		psswrd.sendKeys("admin123");
		btn.click();
		
		TakesScreenshot TS= (TakesScreenshot) driver;
		File src = TS.getScreenshotAs(OutputType.FILE);
		File dst = new File("D:\\add\\OHRMS "+System.currentTimeMillis()+".png");
	    FileHandler.copy(src, dst);	
	//	FileUtils.copyDirectory(src, dst);

	}

}
