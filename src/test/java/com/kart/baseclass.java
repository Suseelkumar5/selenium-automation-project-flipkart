package com.kart;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;

public class baseclass {

   public static void main(String[] args) throws InterruptedException {
	   WebDriver driver = new ChromeDriver();
	   driver.get("https://www.flipkart.com/");
	   driver.manage().window().maximize();
	   Thread.sleep(30);
	   driver.findElement(By.xpath("/html/body/div[5]/div/span")).click();
	   WebElement search=driver.findElement(By.xpath("//*[@id=\"container\"]/div/div[1]/div/div/div/div/div/div/div/div/div/div[1]/div/div/div[2]/div/div/div/div/div/header/div[1]/div[1]/form/div/div/input"));
	   search.click();
	   search.sendKeys("iphone 15 promax");
	   search.submit();
	   String mainPage = driver.getWindowHandle();
	   System.out.println("Main page=" + mainPage);
	   
	   driver.findElement(By.xpath("//*[@id=\"container\"]/div/div[3]/div[1]/div[2]/div[2]/div/div/div/a/div[2]/div[1]/div[1]")).click();
	   Set<String> allPages = driver.getWindowHandles();

	   for(String page : allPages) {

	       if(!page.equals(mainPage)) {

	           driver.switchTo().window(page);

	           System.out.println("Switched to new page");
	           break;
	       }
	   }
	   System.out.println(driver.getCurrentUrl());
		driver.findElement(By.xpath("//html/body/div[1]/div/div[1]/div/div/div/div/div/div/div/div/div/div/div[1]/div[1]/div/header/div[3]/div[4]/div/a/span")).click();
		driver.quit();
   }
}

