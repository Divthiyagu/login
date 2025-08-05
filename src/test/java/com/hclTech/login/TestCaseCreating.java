package com.hclTech.login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestCaseCreating {
	public WebDriver driver;
	@BeforeMethod
	public void LaunchFlipkart() {
		System.setProperty("webdriver.edge.driver", "C:\\Users\\divyasri.t\\Downloads\\edgedriver_win64\\msedgedriver.exe");
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.tutorialspoint.com/selenium/practice/text-box.php");
		
	}
	@Test(dependsOnMethods = {"Testcase2"})
	public void Testcase1() throws InterruptedException {
		Thread.sleep(5000);
		driver.findElement(By.xpath("//*[@id=\"fullname\"]")).sendKeys("admin");
		driver.findElement(By.xpath("//*[@id=\"email\"]")).sendKeys("qwerty");
		driver.findElement(By.xpath("//*[@id=\"address\"]")).sendKeys("qwerty");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("wertyui");
		System.out.println("1");
		}
	
	@Test(dependsOnMethods = {"Testcase3"})
	public void Testcase2() throws InterruptedException {
		driver.findElement(By.xpath("//*[@id=\\\"email\\\"]")).sendKeys("qwerty");
		driver.findElement(By.xpath("//*[@id=\"TextForm\"]/div[5]/input")).click();
		Thread.sleep(5000);
		System.out.println("2");
		//32514
		}
	@Test(dependsOnMethods = {"Testcase4"})
	public void Testcase3() throws InterruptedException {
		driver.findElement(By.xpath("//*[@id=\\\"email\\\"]")).sendKeys("qwerty");
		driver.findElement(By.xpath("//*[@id=\"fullname\"]")).sendKeys("admin");
		driver.findElement(By.xpath("//*[@id=\\\"TextForm\\\"]/div[5]/input")).click();
		Thread.sleep(5000);
		System.out.println("3");
		}
	@Test(dependsOnMethods = {"Testcase5"})
	public void Testcase4() throws InterruptedException {
		driver.findElement(By.xpath("//*[@id=\"fullname\"]")).sendKeys("admin");
		driver.findElement(By.xpath("//*[@id=\\\"email\\\"]")).sendKeys("qwerty");
		driver.findElement(By.xpath("//*[@id=\\\"address\\\"]")).sendKeys("qwerty");
		driver.findElement(By.xpath("//*[@id=\\\\\\\"TextForm\\\\\\\"]/div[5]/input")).sendKeys("wertyui");
		Thread.sleep(5000);
		System.out.println("4");
		}
	@Test
	public void Testcase5() throws InterruptedException {
		driver.findElement(By.xpath("//*[@id=\"fullname\"]")).sendKeys("admin");
		driver.findElement(By.xpath("//*[@id=\\\"email\\\"]")).sendKeys("qwerty");
		driver.findElement(By.xpath("//*[@id=\\\"address\\\"]")).sendKeys("qwerty");
		driver.findElement(By.xpath("//*[@id=\\\\\\\"TextForm\\\\\\\"]/div[5]/input")).sendKeys("wertyui");
		
		Thread.sleep(5000);
		System.out.println("5");
		}
	@AfterMethod
	public void closure() throws InterruptedException {
		Thread.sleep(5000);
		driver.quit();
	}
	

}
