package com.adactin_hotel.test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Movetoelement1 {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://practicetestautomation.com/");

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.alertIsPresent());


		Actions a = new Actions(driver);

		WebElement element = driver.findElement(By.xpath("//input[@type='submit']"));
		a.moveToElement(element).perform();

		//a.click(element).perform();

		WebElement element1 = driver.findElement(By.xpath("(//span[contains(text(),Get)])[2]"));
		a.doubleClick(element1).perform();

		a.contextClick(element1).perform();

		WebElement element3 = driver.findElement(By.xpath("source"));
		WebElement element4 = driver.findElement(By.xpath("target"));
		a.dragAndDrop(element3, element4).perform();







	}

}
