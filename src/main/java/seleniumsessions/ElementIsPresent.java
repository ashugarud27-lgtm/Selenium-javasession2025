package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class ElementIsPresent {

	static WebDriver driver;

	public static void main(String[] args) {
		driver = new EdgeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

		By emailid = By.id("input-email");
		By forgotPwd = By.linkText("Forgotten Password");

//		List<WebElement> eleList = driver.findElements(emailid);
//		System.out.println(eleList.size());
//
//		if (eleList.size() == 1) {
//			System.out.println("Element is present on page");
//
//		} else {
//			System.out.println("Element is not present on page");
//		}

		if(isElementExist(emailid)) {
			System.out.println("PASS");
		}
		
		else {
			System.out.println("FAIL");
		}
		
		if(isElementExist(forgotPwd, 2)) {
			System.out.println("PASS");
		}
		else {
			System.out.println("FAIL");
		}
		
		
		

	}

	

	public static boolean isElementExist(By locator) {
		if (driver.findElements(locator).size() == 1) {
			System.out.println("Element is present on page");
			return true;
		} else {
			System.out.println("Element is not present on page");
			return false;
		}
	}
	
	public static boolean isElementExist(By locator, int expectedvalue) {
		if(driver.findElements(locator).size()== expectedvalue) {
			System.out.println("Element is present on page");
			return true;
			
		}
		else {
			System.out.println("Element is not present on page");
			return false;
		}
	}

}
