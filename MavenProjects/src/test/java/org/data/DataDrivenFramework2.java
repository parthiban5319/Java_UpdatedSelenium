package org.data;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class DataDrivenFramework2 {

	public static void main(String[] args) throws IOException   {
		// TODO Auto-generated method stub
		
		//File path
		File f = new File("C:\\Users\\parth\\OneDrive\\Documents\\Selenium-Workspace\\MavenStructure\\excelsheets\\Books.xlsx");
		
		//file reading
		FileInputStream fileInput = new FileInputStream(f);
		
		//Workbook Instantiation
		Workbook book = new XSSFWorkbook(fileInput);
		
		//to get particular sheet from workbook
		Sheet sh = book.getSheet("sheet1");
		
		
		for (int i = 0; i < sh.getPhysicalNumberOfRows(); i++) {
			
			Row row = sh.getRow(i);
			
			for (int j = 0; j < row.getPhysicalNumberOfCells(); j++) {
				
					  Cell cell = row.getCell(j);
					System.out.println(cell);
				}
			}
			
		}
		
		
		
	}

