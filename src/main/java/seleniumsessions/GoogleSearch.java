package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleSearch {
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");

//		driver.findElement(By.name("q")).sendKeys("automation interview");
//		Thread.sleep(4000);
//
//		List<WebElement> suggList = driver.findElements(By.xpath("//ul[@class='G43f7e']//div[@class='wM6W7d']/span"));
//		System.out.println("total no suggestlist is" + suggList.size());
//		for (WebElement e : suggList) {
//			String text = e.getText();
//			System.out.println(text);
//			if (text.contains("questions for freshers")) {
//				e.click();
//				break;
//			}
//		}
		
		
		By searchLocator=By.name("q");
		By suggestLocator=By.xpath("//ul[@class='G43f7e']//div[@class='wM6W7d']/span");
		doSearch(searchLocator, "automation interview", suggestLocator, "questions for freshers");

	}
	
	public  static void doSearch(By serachLocator, String searchKey,By suggestLocator,String suggestvalue) throws InterruptedException {
		driver.findElement(serachLocator).sendKeys(searchKey);
		Thread.sleep(4000);
		List<WebElement> suggList=driver.findElements(suggestLocator);
		System.out.println(suggList.size());
		for(WebElement e: suggList) {
			String text=e.getText();
			System.out.println(text);
			if(text.contains(suggestvalue)) {
				e.click();
				break;
			}
		}
		
	}

}
