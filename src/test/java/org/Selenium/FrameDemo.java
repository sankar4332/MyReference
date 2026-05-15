package org.Selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FrameDemo {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://letcode.in/frame");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	//	WebElement frme = driver.findElement(By.id("firstFr"));
		driver.switchTo().frame(0);// index based ARGUMENT passed
		WebElement Firstname = driver.findElement(By.name("fname"));
		WebElement Lastname = driver.findElement(By.name("lname"));
		Firstname.sendKeys("Nainar");
		Lastname.sendKeys("Sankar");
		
		WebElement inerprtframw = driver.findElement(By.xpath("//iframe[@src='innerframe']"));
		driver.switchTo().frame(inerprtframw);// this is one of the step , calling with refname

		
		WebElement email = driver.findElement(By.xpath("//input[@type='text'][1]"));
		email.sendKeys("snkar98@gmail.com"); 
		driver.switchTo().parentFrame();
		Firstname.clear();
		driver.switchTo().defaultContent();
		driver.quit();
		
			
	}

}
