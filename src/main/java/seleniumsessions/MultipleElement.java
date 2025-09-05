package seleniumsessions;

import java.util.LinkedList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleElement {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://www.amazon.in/s?k=amazon+login");

	
				// interview Q:fetch total number of links on the page
		// links -- htmltag: <a>
		List<WebElement> linksList = driver.findElements(By.tagName("a"));

		int totalLinkList = linksList.size();
		System.out.println("total linklist is:" + totalLinkList);

		System.out.println("=============0=========================");

		// interview Q:print the text of each link on the console, make sure blank text is not printed

		// 1.using index loop
		for (int i = 0; i < totalLinkList; i++) {
			String text = linksList.get(i).getText();
			if (text.length() != 0) {
				System.out.println(text);
			}
		}
		System.out.println("=============1=========================");
		// OR 2. using for each loop
		for (WebElement e : linksList) {
			String text = e.getText();
			if (text.length() != 0) {
				System.out.println(text);
			}
		}

		System.out.println("=============2=========================");

		// interview Q:fetch total number of images on the page
//img--html tag-- <img>
		List<WebElement> imgLists = driver.findElements(By.tagName("img"));
		int totalimglists = imgLists.size();
		System.out.println("total no of image list is:" + totalimglists);

		

		}

	
}
