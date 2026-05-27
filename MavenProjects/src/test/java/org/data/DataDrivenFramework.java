package org.data;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class DataDrivenFramework {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		//File Location path
		File f = new File("C:\\Users\\parth\\OneDrive\\Documents\\Selenium-Workspace\\MavenStructure\\excelsheets\\Books.xlsx");
		
		//File Reading
		FileInputStream fileInput = new FileInputStream(f);
		
		//Workbook instantiation
		Workbook book = new XSSFWorkbook(fileInput);
		
		//to get particular sheet from workbook
		Sheet sh = book.getSheet("sheet1");
				
	   //to get particular row from sheet1
		Row row = sh.getRow(0);	
		
		//to get particular cell from row
		Cell cell =row.getCell(3);
		
		System.out.println(cell);
	
	
	}


}