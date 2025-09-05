package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OpenCartLoginPageTest {
	

	public static void main(String[] args) {

BrowserUtil brUtil= new BrowserUtil();
WebDriver driver=brUtil.initDriver("chrome");
brUtil.launchBrowser("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
 String title=brUtil.getPagetitle();
 verificationUtil.verifyEquals(title, "Account Login");
 
 By email=By.id("input-email");
 By password=By.id("input-password");
 ElementUtil eleUtil= new ElementUtil(driver);
 eleUtil.doSendKeys(email, "ashu@gmail.com");
 eleUtil.doSendKeys(password, "ashu21235");
 
//brUtil.quitBrowser();
		
	}

}
