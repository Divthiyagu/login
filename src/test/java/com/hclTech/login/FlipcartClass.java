package com.hclTech.login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class FlipcartClass {
	public WebDriver driver;
	//@BeforeSuite
	@BeforeMethod
	//@BeforeClass
	public void LaunchFlipkart() {
		System.setProperty("webdriver.edge.driver", "C:\\Users\\divyasri.t\\Downloads\\edgedriver_win64\\msedgedriver.exe");
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
        
		
	}
	//Invalid username and password
	@Test
	public void Testcase1() {
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("admin");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("qwerty");
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
	}
	//invalid username
	@Test
	public void Testcase2() {
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("stan_user");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
	}
	@Test(groups = {"smoke"})
	public void Testcase3() {
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard_user");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secet_sauce");
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
	}
	@Test(groups = {"regression"})
	public void Testcase4() {
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard_user");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
	}
	@Test(groups = {"sanity"})
	public void Testcase5() {
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard_user");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
	}
	
	
	//@AfterSuite
	@AfterMethod
	public void ClosureFlipkart() {
		
		
	}

}
