package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementConcept {
	static WebDriver driver;//default value of webDriver is null

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

// create WebElement+perform action(sendkeys,click,isdisplayed,geText)
		// 1st approch:

//	driver.findElement(By.id("input-email")).sendKeys("ashugarud27@gmail.com");
//	driver.findElement(By.id("input-password")).sendKeys("ashu@123");

		// 2nd approch:

//	 WebElement emailEle=driver.findElement(By.id("input-email"));
//	 WebElement pwdEle=driver.findElement(By.id("input-password"));
//	 emailEle.sendKeys("ashugarud27@gmail.com");
//	 pwdEle.sendKeys("ashu@123");
//	 

		// 3rd approch: By Locator(object repository)
//		
//		By email =By.id("input-email");
//		By password=By.id("input-password");
//		WebElement emailEle= driver.findElement(email);
//		WebElement pwdEle= driver.findElement(password);
//		emailEle.sendKeys("ashugamail.com");
//		pwdEle.sendKeys("ashu@123");

		// 4th aproch:By Locator+generic util(method)-getElement
//		By email = By.id("input-email");
//		By password = By.id("input-password");
//		getElement(email).sendKeys("ashu@gmail.com");
//		getElement(password).sendKeys("ashu@123");
		
		
		//5th approch: By Locator+generic util(method)-getElement,dosendkeys()
		
//		By email=By.id("input-email");
//		By password=By.id("input-password");
//		doSendKeys(email, "ashu@gmail.com");
//		doSendKeys(password, "ashu@123");
//		
		//6th approch: By Locator+generic util(method)-getElement,dosendkeys()in ElementUtil class
		
		By email= By.id("input-email");
		By password=By.id("input-password");
		ElementUtil eleUtil= new ElementUtil(driver);
		eleUtil.doSendKeys(email, "Ashu@gmail.com");
		eleUtil.doSendKeys(password, "ashu@123");

	}

	public static WebElement getElement(By locator) {
		return driver.findElement(locator);

	}
	
	public static void doSendKeys(By locator ,String value) {
		getElement(locator).sendKeys(value);
		
	}

}
