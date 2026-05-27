package org.junit;

import java.io.IOException;
import java.util.Date;

import org.base.BaseClass;
import org.pojo.LoginPojo;

public class JunitframeworkBussinessLogic extends BaseClass{
	
	
	
			@BeforeClass
			public static void beforeClass() {
				
				Date startDate = new Date();
				System.out.println(startDate);
			}
			
			
			@Before
			public void before() {
				launchBrowser();
				loadUrl("https://www.omrbranch.com/");
				toMaximize();
			}
			
			
			@Test
			public void test3() throws IOException{
				LoginPojo l = new LoginPojo();
				fill(l.getEmail(), excelRead("sheet2", 1, 5));
				fill(l.getPassword(), excelRead("sheet2", 0, 7));
				toClick(l.getBtnLogin());
				toQuit();
				
			}
		
				
			
			@Test
			public void test2() {
				LoginPojo l = new LoginPojo();
				fill(l.getEmail(), "suresh@gmail.com");
				fill(l.getPassword(), "suresh@1997");
				toClick(l.getBtnLogin());
				toQuit();
			}
			
			
			@Test
			public void test1() {
				LoginPojo l = new LoginPojo();
				
				fill(l.getEmail(), "parmesh@gmail.com"); 
				fill(l.getPassword(), "paramesh@1997");
				toClick(l.getBtnLogin());
				toQuit();
			
			}
			
			
			
			@After
			public void after() {
				System.out.println("post condition for each test methods");

			}
			
			
			@AfterClass
			public static void afterClass() {
				
				Date endDate = new Date();
				System.out.println(endDate);

			}
			
			

	}



