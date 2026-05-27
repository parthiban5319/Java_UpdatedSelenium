package org.data;

import java.io.*;
import java.util.Date;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.cedarsoftware.util.SafeSimpleDateFormat;

public class DataDriven {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		// location path
		File f = new File("C:\\Users\\parth\\OneDrive\\Documents\\Selenium-Workspace\\MavenStructure\\excelsheets\\Books.xlsx");
		
		//read the file
		FileInputStream fileInput = new FileInputStream(f);
		
		//workbook instantiation
		//get the number of rows present in workbook
		Workbook book = new XSSFWorkbook(fileInput);
		
		//to get particular cells from the rows
		Sheet sh = book.getSheet("sheet1");
		
		
		for (int i = 0; i < sh.getPhysicalNumberOfRows(); i++) {
				Row r = sh.getRow(i);
				
				for (int j = 0; j < r.getPhysicalNumberOfCells(); j++) {
						Cell c = r.getCell(j);
						
					//	System.out.println(c);
						
						
						int cellType = c.getCellType();
						String value ="";
						if(cellType==1) {
							 value = c.getStringCellValue();
						} 
						 
						else if(DateUtil.isCellDateFormatted(c)) {
							Date d = c.getDateCellValue();
							SafeSimpleDateFormat sim = new SafeSimpleDateFormat("DD/MM/yyyy");
							 value = sim.format(d);
							
						} 
						else {
							double d = c.getNumericCellValue();
							
						//	double size - 8, long size - 8 , so we need to do downcasting here.
					   // NewDatatype newVariable = (NewDatatype)oldDatatype reference
							long l = (long)d;
							System.out.println(l);

							 value = String.valueOf(l);
						}
						
						
						System.out.println(value);
						
				}
		}
		
		
		
		
		
		
		

	}

}
