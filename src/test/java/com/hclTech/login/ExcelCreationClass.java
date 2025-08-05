
package com.hclTech.login;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class ExcelCreationClass {
	WebDriver driver;
	 
    @BeforeClass
    public void setup() {
 
    	System.setProperty("webdriver.edge.driver", "C:\\Users\\divyasri.t\\Downloads\\edgedriver_win64\\msedgedriver.exe");
        driver = new EdgeDriver();
 
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }
 
//    @Test
//    public void runLoginTestsFromExcel() throws IOException {
//        String excelFilePath = "C:\\Users\\divyasri.t\\Downloads\\Book 3.xlsx";
//        FileInputStream fis = new FileInputStream(excelFilePath);
// 
//        try (Workbook workbook = new XSSFWorkbook(fis)) {
//            Sheet sheet = workbook.getSheetAt(0);
// 
//           
//        }
//    }

//	@Test
//	public void openExcelInEdgeBrowser() {
//	    String excelFilePath = "C:\\Users\\divyasri.t\\Downloads\\Book 3.xlsx";
//	    
//	    // Convert file path to URL format
//	    String fileUrl = "file:///" + excelFilePath.replace("\\", "/");
//	    
//	    // Open the Excel file in Edge browser
//	    driver.get(fileUrl);
//	    
//	
//	//driver.get("https://onedrive.live.com/view.aspx?resid=YOUR_FILE_ID");
//	
//	}

@Test
public void loginUsingExcelData() throws IOException {
    String excelFilePath = "C:\\Users\\divyasri.t\\Downloads\\Book 7 (1).xlsx";
    FileInputStream fis = new FileInputStream(excelFilePath);

    try (Workbook workbook = new XSSFWorkbook(fis)) {
        Sheet sheet = workbook.getSheetAt(0);
        Row row = sheet.getRow(0); // Assuming data is in the first row

        String username = row.getCell(0).getStringCellValue();
        String password = row.getCell(1).getStringCellValue();

        // Navigate to the login page
        driver.get("https://www.saucedemo.com/");

        // Enter username and password
        driver.findElement(By.id("user-name")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);

        // Click login
        driver.findElement(By.id("login-button")).click();
    }
}


 
    
    @AfterClass
    public void tearDown() {
    }


}
