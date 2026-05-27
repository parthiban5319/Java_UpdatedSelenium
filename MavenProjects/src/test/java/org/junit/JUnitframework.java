package org.junit;

public class JUnitframework {
	
	
		@BeforeClass
		public static void beforeClass() {
			System.out.println("before class - mention start date and start time");
		}
		
		
		@Before
		public void before() {
			System.out.println("pre condition for each test methods");

		}
		
		@Test
		public void test3() {
			System.out.println("bussiness logic 3");

		}
		
		@Test
		public void test2() {
			System.out.println("bussiness logic 2");

		}
		
		
		@Test
		public void test1() {
			System.out.println("bussiness logic 1");

		}
		
		
		@After
		public void after() {
			System.out.println("post condition for each test methods");

		}
		
		
		@AfterClass
		public static void afterClass() {
			System.out.println("After class - mention end date and end time");

		}
		
		

}
