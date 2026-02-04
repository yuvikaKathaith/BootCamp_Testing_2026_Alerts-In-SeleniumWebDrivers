package com.coforge.SeleniumWebDriversAlters;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class JavaScriptAlters {
	@Test
	public void TestPopups() {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://the-internet.herokuapp.com/javascript_alerts");
		driver.findElement(By.xpath("//button[@onclick='jsAlert()']")).click();
		
		Alert alert = driver.switchTo().alert();
		alert.accept();
		String result = driver.findElement(By.cssSelector("#result")).getText();
		System.out.println(result);
		Assert.assertEquals("You successfully clicked an alert", result);
		
		
		driver.findElement(By.xpath("//button[@onclick='jsConfirm()']")).click();
		Alert alert1 = driver.switchTo().alert();
		alert1.accept();
		String result1 = driver.findElement(By.cssSelector("#result")).getText();
		System.out.println(result1);
		Assert.assertEquals("You clicked: Ok", result1);
		
		driver.findElement(By.xpath("//button[@onclick='jsConfirm()']")).click();
		Alert alert2 = driver.switchTo().alert();
		alert2.dismiss();
		String result2 = driver.findElement(By.cssSelector("#result")).getText();
		System.out.println(result2);
		Assert.assertEquals("You clicked: Cancel", result2);
		
		driver.findElement(By.xpath("//button[@onclick='jsPrompt()']")).click();
		driver.switchTo().alert().sendKeys("Hello, Good afternoon");
		driver.switchTo().alert().accept();
		String result3 = driver.findElement(By.cssSelector("#result")).getText();
		System.out.println(result3);
		Assert.assertEquals("You entered: Hello, Good afternoon", result3);
		
		driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
		String results = driver
				.findElement(By.xpath("//p[contains(text(),'Congratulations! You must have the proper credenti')]"))
				.getText();
		System.out.println(results);
		Assert.assertEquals("Congratulations! You must have the proper credentials.", results);
		
		
		driver.quit();
		
	}
	
}
