package day40;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

//Excel file-->workbook-->sheets-->rows-->cells
public class WritingDynamicDataIntoExcel {

	public static void main(String[] args) throws Exception {
		
		FileOutputStream file = new FileOutputStream(System.getProperty("user.dir")+"\\testdata\\myfile_dynamics.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = 	workbook.createSheet("DynamicData");
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter number of rows");
		int rows = sc.nextInt();
		System.out.println("Enter number of cells");
		int cell = sc.nextInt();
		
		
		for(int r=0; r<=rows; r++) {
			XSSFRow currentRow = sheet.createRow(r);
			for(int c =0; c<cell; c++) {
				XSSFCell currentCell = currentRow.createCell(c);
				currentCell.setCellValue(sc.next());
			}
		}
		workbook.write(file);// attach workbook to file
		workbook.close();
		file.close();
		System.out.println("File is created");
		}
}
