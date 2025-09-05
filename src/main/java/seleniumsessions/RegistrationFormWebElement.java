package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RegistrationFormWebElement {
	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		// create WebElement+perform action(sendkeys,click,isdisplayed,geText)
		// 1st approch
//		driver.findElement(By.id("input-firstname")).sendKeys("Ashwini");
//		driver.findElement(By.id("input-lastname")).sendKeys("Garud");
//		driver.findElement(By.id("input-email")).sendKeys("ashu@gmail.com");
//		driver.findElement(By.id("input-telephone")).sendKeys("876567654");
//		driver.findElement(By.id("input-password")).sendKeys("ashu#233");
//		driver.findElement(By.id("input-confirm")).sendKeys("ashu#233");

		// 2nd Approch

		WebElement firstName = driver.findElement(By.id("input-firstname"));
		WebElement lastName	=driver.findElement(By.id("input-lastname"));
		WebElement email	=driver.findElement(By.id("input-email"));
		WebElement telePhone	=driver.findElement(By.id("input-telephone"));
		WebElement password	=driver.findElement(By.id("input-password"));
		WebElement confmPwd	=driver.findElement(By.id("input-confirm"));
		firstName.sendKeys("ashu");
		lastName.sendKeys("Garud");
		email.sendKeys("ashwini@gmail.com");
		telePhone.sendKeys("85784854");
		password.sendKeys("ashwini$123");
		confmPwd.sendKeys("ashwini$123");
	}

}
