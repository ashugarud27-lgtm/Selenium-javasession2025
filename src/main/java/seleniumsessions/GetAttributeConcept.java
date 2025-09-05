package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetAttributeConcept {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

		String placeholderemail = driver.findElement(By.id("input-email")).getDomAttribute("placeholder");
		System.out.println(placeholderemail);

		String passwordidval = driver.findElement(By.name("password")).getDomAttribute("id");
		System.out.println(passwordidval);

		String loginattival = driver.findElement(By.xpath("//*[@id=\"content\"]/div/div[2]/div/form/input"))
				.getDomProperty("className");
		System.out.println(loginattival);
		
		String downattrival=driver.findElement(By.linkText("Downloads")).getDomProperty("outerHTML");
		System.out.println(downattrival);

	}

}
