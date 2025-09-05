package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SendkyesMethod {
	static WebDriver driver;

	public static void main(String[] args) {
		driver= new ChromeDriver();
//		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
//		
//		String emailid="ashu@gmail.com";
//		StringBuffer emailidBuffer= new StringBuffer("test");
//		StringBuilder emailidBuilder= new StringBuilder("garud@gmail.com");
//		driver.findElement(By.id("input-email")).sendKeys(emailid,emailidBuffer,emailidBuilder);
		
		
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
//		String firstName="Ashwini";
//		String middleName="Harish";
//		String LastName="Garud";
//		driver.findElement(By.id("input-firstname")).sendKeys(firstName," ", middleName," ",LastName);
		
		
		//null is not allowed
				//driver.findElement(By.id("input-lastname")).sendKeys(null);
		
		By firstName1=By.id("input-firstname");
		ElementUtil eleUtil =new ElementUtil(driver);
		eleUtil.doSendKeys(firstName1, "ash@gmail.com");
		
		
		//sendKeys:
			//single value - allowed
			//multiple values -- allowed
			//String, SB, SBF --- allowed
			//null -- not allowed
			
		
		
		
		
		

		
		
		
		
	}

}
