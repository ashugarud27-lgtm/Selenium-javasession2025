package seleniumsessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class CrossBrowserTest {
	static WebDriver driver;

	public static void main(String[] args) {

		String browser = "chrome";

		switch (browser.toLowerCase().trim()) {
		case "chrome":
			driver = new ChromeDriver();
			break;
		case "firefox":
			driver = new FirefoxDriver();
			break;
		case "safari":
			driver = new SafariDriver();
			break;
		case "edge":
			driver = new EdgeDriver();
			break;

		default:
			System.out.println("pls pass the ri8 browser:" + browser);
			break;
		}
		
		driver.get("https://accounts.google.com/v3/signin/identifier?continue=https%3A%2F%2Fmail.google.com%2Fmail%2Fu%2F0%2F&emr=1&followup=https%3A%2F%2Fmail.google.com%2Fmail%2Fu%2F0%2F&ifkv=AdBytiOIt1I-Y_wZOEqEWe-Foo88fVL0nH6GQjGLnzFrvanlyqNO0MiyPNprelT4sQyRn8rdtOcYCw&osid=1&passive=1209600&service=mail&flowName=GlifWebSignIn&flowEntry=ServiceLogin&dsh=S-1170901650%3A1749836129935133");

		
		String title=driver.getTitle();
System.out.println("Page Title:"+title);
if(title.equals("Gmail")) {
	System.out.println("Page title is correct-PASS");
	}
else {
	System.out.println("Page title is incorrect-FAIL");
}


String pageurl=driver.getCurrentUrl();
System.out.println("current page url:"+pageurl);
if(pageurl.contains("accounts.google.com")) {
	System.out.println("Page Url is correct-PASS");
}
else {
	System.out.println("Page Url is incorrect-FAIL");
}

driver.quit();


		
		
	}

}
