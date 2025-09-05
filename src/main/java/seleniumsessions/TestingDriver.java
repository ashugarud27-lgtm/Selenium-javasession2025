package seleniumsessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class TestingDriver {
//IMP-interview question
	public static void main(String[] args) {
	//Q1.how many browser is open
//		WebDriver driver= new ChromeDriver();
//		driver= new ChromeDriver();
//		driver=new ChromeDriver();
//	
		
		System.out.println("-------1-----------");
		//Q2. which browser  url is open
		//ans-last browser url is open
//		WebDriver driver1= new ChromeDriver();
//		driver1= new ChromeDriver();
//		driver1=new ChromeDriver();
//		driver1.get("https://www.google.co.in/");
		
		System.out.println("-------2-----------");
		
		//Q3. how many browse is close
		//Ans- 1 (last browser is close)
		
//		WebDriver driver= new ChromeDriver();
//		driver= new ChromeDriver();
//		driver=new ChromeDriver();
//		driver.get("https://www.google.co.in/");
//		driver.quit();
		
		System.out.println("-------3-----------");
		//Q4. which browser is url is open and close
//		ans- edge browser get url and close
//		WebDriver driver= new ChromeDriver();
//		driver= new ChromeDriver();
//		driver=new EdgeDriver();
//		driver.get("https://www.google.co.in/");
//		driver.quit();
		
		System.out.println("-------4-----------");
		
		//Q5.  which browser is url is open and close
		//Ans -3rd chrome browser url open and close.
//		WebDriver driver= new ChromeDriver();
//		driver= new ChromeDriver();
//		driver= new ChromeDriver();
//		WebDriver driver1=new EdgeDriver();
//		driver.get("https://www.google.co.in/");
//		driver.quit();
		
		System.out.println("-------5-----------");
		//Q6.  which browser is url is open and close
		//ans- 3rd chrome browser and 1st edge browser are open and close
		WebDriver driver= new ChromeDriver();
		driver= new ChromeDriver();
		driver= new ChromeDriver();
		WebDriver driver1=new EdgeDriver();
		driver.get("https://www.google.co.in/");
		driver1.get("https://www.hdfcbank.com/");
		driver.quit();
		driver1.quit();
		
		
		
		
		
		
	}

}
