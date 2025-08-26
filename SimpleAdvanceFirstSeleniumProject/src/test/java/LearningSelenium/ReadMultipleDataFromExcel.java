package LearningSelenium;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadMultipleDataFromExcel {

	public static void main(String[] args) throws Throwable {

		FileInputStream fis = new FileInputStream("./TestScriptData/ExcelTestData.xlsx");
		Workbook book = WorkbookFactory.create(fis);
		Sheet sheet = book.getSheet("Sheet2");
		int rowNum = sheet.getLastRowNum();

		for (int i = 0; i <=rowNum; i++) {
			try {
				Row row = sheet.getRow(i);
				int celNum = row.getLastCellNum();

				for (int j = 0; j <= celNum; j++) {
					try {
						Cell cell = row.getCell(j);
						String link = cell.getStringCellValue();
						System.out.print(link);
						System.out.print("\t");	
						/*
						 * DataFormatter format = new DataFormatter(); String link =
						 * format.formatCellValue(cell); System.out.println(link);
						 */
				} catch (Exception e) {

				}
				}

					System.out.println("\t");

				}
				catch (Exception e) {

			}
			}
		}
	}
			

		
