package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleLangLinks {

	public static void main(String[] args) {


		WebDriver driver= new ChromeDriver();
		
		driver.get("https://www.google.com/");
		
		By langxpath=By.xpath("//div[@id=\"SIvCob\"]/a");
		
//	List<WebElement> googlelang =driver.findElements(langxpath);
//	System.out.println(googlelang.size());
//	
//	for(WebElement e: googlelang) {
//		String text=e.getText();
//		System.out.println(text);
//		
//	}
	
	
	//UTILITY
	ElementUtil eleUtil= new ElementUtil(driver);
	int googlelangcount=eleUtil.getElementscount(langxpath);
	System.out.println(googlelangcount);
	
	if(googlelangcount==9) {
		System.out.println("Google langs count are correct--------PASS");
	}
	else {
		System.out.println("Google langs count are  not correct--------FAIL");
	}
	
	
	List<String> googleLangText=eleUtil.getElementTextList(langxpath);
	System.out.println(googleLangText);
		
	}

}
