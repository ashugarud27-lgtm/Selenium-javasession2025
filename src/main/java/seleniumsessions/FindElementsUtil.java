package seleniumsessions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElementsUtil {
	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

		By links = By.tagName("a");
		By images = By.tagName("img");
		int totalLinkList = getElementscount(images);
		int totalImagesList = getElementscount(links);

		System.out.println("totallinks is:" + totalLinkList);
		System.out.println("total images is" + totalImagesList);

		List<String> actualLinkTextList = getElementTextList(links);
		System.out.println(actualLinkTextList);
		for (String e : actualLinkTextList) {
			System.out.println(e);
		}
		if (actualLinkTextList.contains("Login")) {
			System.out.println("login is present and Test case is pass");

		}
		
		if (actualLinkTextList.contains("Order History")) {
			System.out.println("login is present and Test case is pass");

		}
		List<String> expectedList=Arrays.asList("Desktops","Components","Phones & PDAs","Contact Us","Brands");
		
		if(actualLinkTextList.containsAll(expectedList)) {
			System.out.println("all importants links are avaialble");
			
		}
	}

	public static List<String> getElementTextList(By locator) {
		List<WebElement> eleList = getElements(locator);
		List<String> eleTextList = new ArrayList<String>();//pc=0,vc=10
		for (WebElement e : eleList) {
			String text = e.getText();
			if (text.length() != 0) {
				eleTextList.add(text);
			}

		}
		return eleTextList;
	}

	public static int getElementscount(By locator) {
		return getElements(locator).size();

	}

	public static List<WebElement> getElements(By locator) {
		return driver.findElements(locator);
	}
}
