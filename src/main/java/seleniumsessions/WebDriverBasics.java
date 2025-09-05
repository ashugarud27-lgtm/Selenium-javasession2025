package seleniumsessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverBasics {

	public static void main(String[] args) {
		//1. open chrome browser
		WebDriver driver= new ChromeDriver();
		//2. get url
		driver.get("https://www.google.co.in/");
//3. get  the page title
	String title=	driver.getTitle();
	System.out.println("Page title:"+title);
	
	//Automation Steps + Validation(Assertions) --> Automation Testing
	
	//4. validation, checkpoint: act vs exp result
	if(title.equals("Google")) {
		System.out.println( "title page is correct-pass");
	}
	else {
		System.out.println("title page incorrect-Fail");
	}
	
		
		

	}

}
