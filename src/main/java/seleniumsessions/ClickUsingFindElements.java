package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickUsingFindElements {

	static WebDriver driver;

	public static void main(String[] args) {
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

//		List<WebElement> footerlinks = driver.findElements(By.xpath("//footer//a"));
//		System.out.println(footerlinks.size());
//
//		for (WebElement e : footerlinks) {
//			String text = e.getText();
//			System.out.println(text);
//			if(text.contains("Contact Us")) {
//				e.click();
//				break;
//			}
//		}

		By footerlinks = By.xpath("//footer//a");
	clickelement(footerlinks, "Contact Us");

	}

	public static void clickelement(By locator, String eleText) {
		List<WebElement> footerlinks = driver.findElements(locator);
		System.out.println(footerlinks.size());
		for (WebElement e : footerlinks) {
			String text = e.getText();
			System.out.println(text);
			if(text.contains(eleText)) {
			e.click();
			break;
			}
		}
	}

}
