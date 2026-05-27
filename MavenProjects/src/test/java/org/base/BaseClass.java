package org.base;
import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Date;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;

import com.cedarsoftware.util.SafeSimpleDateFormat;


public class BaseClass {
	
	public static WebDriver driver;
	public static Actions a;
	public static Robot r;
	public static Alert al;
	public static TakesScreenshot ts;
	public static JavascriptExecutor js;
	
	public static void launchBrowser() {
		 driver = new ChromeDriver();
	}
	
	public static void loadUrl(String url) {
		driver.get(url);
	}
	
	public static void toMaximize() {
		driver.manage().window().maximize();
	}
	
	public static void toCurrentUrl() {
		String currentUrl = driver.getCurrentUrl();
		System.out.println(currentUrl);
	}
	
	public static void toTitle() {
		String title = driver.getTitle();
		System.out.println(title);
	}
	
	public static void fill(WebElement element, String userText) {
		element.sendKeys(userText);
	}
	
	public static void toClick(WebElement element) {
		element.click();
	}
	
	
	public static void toQuit() {
			driver.quit();
	}
	
	 public static void forgetPassword(WebElement element){
	      element.click(); 
	  }
	 
	 
	 
	 
	 
	 
	public static void toAttribute(WebElement element) {
		String attribute = element.getAttribute("value");
		System.out.println(attribute);
	}
	
	public static void toText(WebElement element) {
		String text = element.getText();
		System.out.println("text");
	}
	
	public static void toMoveToElement(WebElement element) {
		 a = new Actions(driver);
		 a.moveToElement(element).perform();
	}
	
	public static void toDragAndDrop(WebElement src, WebElement dest) {
		a = new Actions(driver);
		a.dragAndDrop(src, dest).perform();
	}
	
	public static void doubleClick(WebElement element)  {
		 a = new Actions(driver);
		 a.doubleClick(element).perform();
	}

	
	
	public static void contextClick(WebElement element) {
		a = new Actions(driver);
		a.contextClick(element).perform();
	}
	
	
	
	public static void toEnter() throws AWTException {
		r = new Robot();
		r.keyPress(KeyEvent.VK_ENTER);
	}
	
	
	public static void toKeyUp() throws AWTException { 
		  r= new Robot();	
		  r.keyPress(KeyEvent.VK_UP);
		  r.keyRelease(KeyEvent.VK_UP); 						
	   }
	
	public static void toKeyDown() throws AWTException { 
		  r= new Robot();	
		  r.keyPress(KeyEvent.VK_DOWN);
		  r.keyRelease(KeyEvent.VK_DOWN); 
	   }
	
	
	public static void toCopy() throws AWTException {
		r = new Robot();
		r.keyPress(KeyEvent.VK_C);
		r.keyRelease(KeyEvent.VK_C);
	}
	
	public static void toPaste() throws AWTException {
		r = new Robot();
		r.keyPress(KeyEvent.VK_V);
		r.keyRelease(KeyEvent.VK_V);
	}
	
	public static void toTab() throws AWTException {
		r = new Robot();
		r.keyPress(KeyEvent.VK_TAB);
		r.keyRelease(KeyEvent.VK_TAB);
	}
	
	
	public static void alertAccept() {
		 al = driver.switchTo().alert();
		 al.accept();
	}
	
	public static void alertDismiss() {
		al = driver.switchTo().alert();
		al.dismiss();
	}
	
	public static void promptAlert(WebElement  element, String values) {
		al = driver.switchTo().alert();
		al.sendKeys(values);
		al.accept();
	}
		
	public static void alertGetText() {
		al = driver.switchTo().alert();
		String a = al.getText();
		System.out.println(a);
	}
	
	public static void takeScreenShot(String url) throws IOException {
		ts=(TakesScreenshot)driver;
		File source =ts.getScreenshotAs(OutputType.FILE);
		File dest = new File(url);
		FileUtils.copyFile(source, dest);
		
	}
	
	
	public static void fillJs(WebElement element, String userText) {
			js =(JavascriptExecutor)driver;
			js.executeScript("arguments[0].setAttribute('value', 'userText')", element);
			
			Object executeScriptValue = js.executeScript("return arguments[0].getAttribute('value')",element);
			
			String s = (String)executeScriptValue;
			System.out.println(s);
	}	
	
	
	
	public static void toClickJs(WebElement element) {
			js =(JavascriptExecutor)driver;
			js.executeScript("arguments[0].click()", element);
		}
	
	
	
	// Excel read
		public static String excelRead(String sheetName, int rowNo, int cellNo) throws IOException {
			// location path
			File f = new File("C:\\Users\\parth\\OneDrive\\Documents\\Selenium-Workspace\\MavenStructure\\excelsheets\\Books.xlsx");
			
			//read the file
			FileInputStream fileInput = new FileInputStream(f);
			
			//workbook instantiation
			//get the number of rows present in workbook
			Workbook book = new XSSFWorkbook(fileInput);
			
			//to get particular cells from the rows
			Sheet sh = book.getSheet(sheetName);
			
			
					Row r = sh.getRow(rowNo);
					
					Cell c = r.getCell(cellNo);
							
						//	System.out.println(c);
							
							
							int cellType = c.getCellType();
							String value ="";
							if(cellType==1) {
								 value = c.getStringCellValue();
							} 
							 
							else if(DateUtil.isCellDateFormatted(c)) {
								Date d = c.getDateCellValue();
								SafeSimpleDateFormat sim = new SafeSimpleDateFormat("dd-MM-yyyy");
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
							
					
					
					
					return value;
		}
	
		
		
		// Select by Value
		public static void selectByValue(WebElement element, String userText) {
			Select s = new Select(element);
			s.selectByValue(userText);
		}
	
		//Select by visibleText
		public static void selectByVisibleText(WebElement element, String userText) {
			Select s = new Select(element);
			s.selectByVisibleText(userText);
			
		}
		
		
		//select by index
		public static void selectByIndex(WebElement element, int no) {
			Select s = new Select(element);
			s.selectByIndex(no);
			
		}
		
		
		//select by index
		public static void selectByIndex(WebElement element) {
			Select s = new Select(element);
			List<WebElement> allSelectedOptions =  s.getAllSelectedOptions();
			System.out.println(allSelectedOptions);
					
			}
		
		
		//get first selected option
		public static String getFirstSelectedOptions(WebElement element) {
			Select s = new Select(element);
			String text = s.getFirstSelectedOption().getText();
			return text;
			
		}
		
		
		
		// Get all dropdown options
		public static void selectByOptions(WebElement element) {
			Select s = new Select(element);
			List<WebElement> getAllOptions =  s.getOptions();
				for (WebElement option : getAllOptions) {
						String text = option.getText();
					

						System.out.println(text);
				}
					
			}
		
		// Check Multiple Dropdown
		public static boolean isMultiple(WebElement element) {

			Select s = new Select(element);

			boolean multiple = s.isMultiple();

			return multiple;

		}
		
		
		// Fluent wait
		// Reusable Fluent Wait Method
		public static WebElement fluentWait(String xpath) {

			FluentWait<WebDriver> f = new FluentWait<WebDriver>(driver)

					.withTimeout(Duration.ofSeconds(30))

					.pollingEvery(Duration.ofSeconds(1))

					.ignoring(Throwable.class);

			return f.until(
					ExpectedConditions.elementToBeClickable(By.xpath(xpath)));

		}

	}
		

	

	
	
	
