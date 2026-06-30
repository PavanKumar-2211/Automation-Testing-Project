package com.adactin_hotel.test;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Browser_methods {

	public static void main(String[] args) {
		// Browser methods

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");

		driver.manage().window().maximize();

		String name = driver.getTitle();
		System.out.println(name);        //Current browser title

		String pageurl = driver.getCurrentUrl();
		System.out.println(pageurl);      //Current browser page url

		//String source = driver.getPageSource();
		//System.out.println(source);       //current page html code

		String winndow = driver.getWindowHandle();
		System.out.println(winndow);      // current browser window unique ID

		Set<String> window = driver.getWindowHandles();
		System.out.println(window);      //current browsers windows unique id's

		driver.navigate().to("https://www.amazon.in");

		driver.navigate().back();

		driver.navigate().forward();

		driver.navigate().refresh();

		//driver.close();



	}

}
