package com.hclTech.login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class PriorityTestClass {
	public WebDriver driver;
	@BeforeSuite
	public void LaunchPriority() {
		System.setProperty("webdriver.edge.driver", "C:\\Users\\divyasri.t\\Downloads\\edgedriver_win64\\msedgedriver.exe");
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
	}
	@Test(priority=1)
	public void testCase1() {
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard_user");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
	}
	@Test(priority=2)
	public void testCase2() {
		driver.findElement(By.xpath("//*[@id=\"add-to-cart-sauce-labs-bike-light\"]")).click();
	}
	@Test(priority=3)
	public void testCase3() {
		driver.findElement(By.xpath("//*[@id=\"shopping_cart_container\"]/a")).click();
	}

}
