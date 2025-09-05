package seleniumsessions;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class FetchRightPanelLinks {
	static WebDriver driver;

	public static void main(String[] args) {
		driver = new EdgeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

		By rightPanelLinks = By.className("list-group-item");

//		List<WebElement> rightPanelList = driver.findElements(rightPanelLinks);
//
//		for (WebElement e : rightPanelList) {
//			String text = e.getText();
//			System.out.println(text);
//
//		}

		// utility

		ElementUtil eleUtil = new ElementUtil(driver);
		int rightPanelCount = eleUtil.getElementscount(rightPanelLinks);
		System.out.println(rightPanelCount);

		
		//checkpoint
		if (rightPanelCount == 13) {
			System.out.println("rightPanelcount is match");
		} else {
			System.out.println("rightPanelcount is  not match");
		}

		List<String> actTextList = eleUtil.getElementTextList(rightPanelLinks);
		System.out.println(actTextList);
		
		//checkpoint

		if (actTextList.containsAll(Arrays.asList("Login", "Forgotten Password", "Reward Points"))) {
			System.out.println("all important links is availble on page.....");
		}

	}

}
