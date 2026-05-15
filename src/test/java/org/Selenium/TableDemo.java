package org.Selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TableDemo {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
// WEB TABLE		
		
		driver.get("https://letcode.in/table");
		driver.manage().window().maximize();
	
		// To get header
		
	/*	List<WebElement> header = driver.findElements(By.xpath("//*[@id=\"shopping\"]/thead/tr"));
		
		for (WebElement H:header) {
			System.out.println(H.getText());
			
		}
		// To get Body
		List<WebElement> Row = driver.findElements(By.xpath("//*[@id=\"shopping\"]/tbody"));
		
		for (WebElement R:Row) {
			System.out.println(R.getText());
			
		}
		// To get Line by Line of Body Content
		List<WebElement> col = driver.findElements(By.tagName("td"));
		
		for (WebElement C:col) {
			System.out.println(C.getText());	
		}
		
		// To get a Last Value
		List<WebElement> foot = driver.findElements(By.xpath("//*[@id=\"shopping\"]/tfoot"));
		for (WebElement F:foot) {
			System.out.println(F.getText());
			
		}*/
		
		List<WebElement> Head = driver.findElements(By.xpath("//*[@id=\"simpletable\"]/thead"));
		
		for(WebElement H: Head) {
			System.out.println(H.getText());
			
		}
		
		List<WebElement> Both = driver.findElements(By.xpath("//*[@id=\"simpletable\"]/tbody"));
		for(WebElement B: Both) {
			System.out.println(B.getText());
			
		}
		List<WebElement> row = driver.findElements(By.xpath("//*[@id=\"simpletable\"]/tbody/tr[1]"));
		
		for(WebElement R: row) {
			System.out.println(R.getText());
			
		}
		
		List<WebElement> col = driver.findElements(By.xpath("//*[@id=\"simpletable\"]/tbody/tr[1]/td[1]"));
		for(WebElement C: col) {
			System.out.println(C.getText());
			
		}
		List<WebElement> Lastvalue = driver.findElements(By.xpath("//*[@id=\"simpletable\"]/tbody/tr[3]/td[3]"));
		for(WebElement lv: Lastvalue) {
			System.out.println(lv.getText());
			
		}
		
	
		driver.quit();

	}
}
