package LearningSelenium;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.time.Duration;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WriteMultipleDataIntoExcel {

			public static void main(String[] args) throws Throwable {
				
		FileInputStream fis = new FileInputStream("./TestScriptData/ExcelTestData.xlsx");
		Workbook book = WorkbookFactory.create(fis);
		Sheet sheet = book.getSheet("Sheet1");
			
		    WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			driver.get("https://www.amazon.in");
			Thread.sleep(10000);
			List<WebElement> allLinks = driver.findElements(By.xpath("//a"));
			
			for(int i=0;i<allLinks.size();i++)
			{
				Row row = sheet.createRow(i);
				Cell cell = row.createCell(0);
				cell.setCellValue(allLinks.get(i).getAttribute("href"));
			}
			FileOutputStream fos = new FileOutputStream("./TestScriptData/ExcelTestData.xlsx");
			book.write(fos);
			book.close();
			driver.quit();
			}
			


	}



