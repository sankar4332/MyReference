package org.Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;


public class DropDown {


	public static void main(String[] args) {
		
			WebDriverManager.chromedriver().setup();
			WebDriver driver = new ChromeDriver();
			driver.get("https://letcode.in/dropdowns");
			driver.manage().window().maximize();
		//	WebElement Countries = driver.findElement(By.id("country"));
			
			//List<WebElement> Ctry = S.getOptions();
			
			//for (WebElement T:Ctry) {
				//System.out.println(T.getText());
			//}
			
			WebElement F = driver.findElement(By.id("fruits"));
			Select S= new Select(F);
			S.selectByVisibleText("Apple");
			//S.selectByIndex(5);
			S.selectByVisibleText("Banana");
			System.out.println(S.isMultiple());
			WebElement firstSelectedOption = S.getFirstSelectedOption();
			String Fr =	firstSelectedOption.getText();
			System.out.println(Fr);
			WebElement heros = driver.findElement(By.id("superheros"));
			Select S1= new Select(heros);
			boolean mul = S1.isMultiple();
			System.out.println("Is multiple "+mul);
			S1.selectByIndex(2);
			S1.selectByValue("bp");
		
			S1.deselectByValue("bp");
			
			  
			  

		}


	}


