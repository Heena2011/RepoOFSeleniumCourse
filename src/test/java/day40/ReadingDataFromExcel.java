package day40;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

//Excel file-->workbook-->sheets-->rows-->cells
public class ReadingDataFromExcel {

	public static void main(String[] args) throws IOException {
		
		FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"\\testdata\\data.xlsx");//open excel file
		XSSFWorkbook workbook = new XSSFWorkbook(file);
		XSSFSheet sheet = workbook.getSheet("Sheet1");
		int totalRows = sheet.getLastRowNum();
		int totalCell = sheet.getRow(0).getLastCellNum();
		
		System.out.println("Number of rows: " + totalRows);//5
		System.out.println("Number of cells: " + totalCell);//4
		
		for(int r=0; r<=totalRows;r++) {
			XSSFRow currentRow = sheet.getRow(r);
			for(int c=0; c<totalCell; c++) {
				XSSFCell cell = currentRow.getCell(c);
				System.out.print(cell.toString()+"\t");
			}
			System.out.println();
		}
		workbook.close();
		file.close();
		
	}
}
