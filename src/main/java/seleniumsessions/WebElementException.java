package seleniumsessions;

import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementException {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

		try {
			driver.findElement(By.id("input-email11")).sendKeys("ashu@gmail.com");
		} catch (NoSuchElementException e) {
			System.out.println("Element is not found on the Page....!");
			e.printStackTrace();

		}

		// NoSuchElementException: no such element
		System.out.println(driver.getTitle());

	}

}
