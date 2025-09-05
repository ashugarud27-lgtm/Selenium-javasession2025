package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ElementCustomMultipleSendkeys {

	static WebDriver driver;

	public static void main(String[] args) {
		driver= new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");

		
		
	By firstName=	By.id("input-firstname");
	ElementUtil eleUtil= new ElementUtil(driver);
	eleUtil.doMultipleSendKeys(firstName, "ashwini"," ","Harish"," ", null);

	}

}
