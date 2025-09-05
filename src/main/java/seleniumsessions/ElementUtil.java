
package seleniumsessions;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ElementUtil {

	private WebDriver driver;

	public ElementUtil(WebDriver driver) {
		this.driver = driver;
	}
	

	
	
	public String doElementGetText(By locator) {
		return getElement(locator).getText();
	}
	
	

	public void doSendKeys(By locator, String value) {
		if (value==null) {
			throw new ElementException("value can not be null");
		}
		getElement(locator).sendKeys(value);
	}
	
	
	public void doMultipleSendKeys(By locator, CharSequence... value) {	
		getElement(locator).sendKeys(value);
	}
	
	
	

	public void doClick(By locator) {
		getElement(locator).click();
	}
	
	

	public boolean isElementDisplayed(By locator) {
		try {
			return getElement(locator).isDisplayed();
		} catch (NoSuchElementException e) {
			System.out.println("Element is not displayed on  the page" + locator);
			return false;
		}
	}
	
	public boolean isElementEnabled(By locator) {
		try {
			return getElement(locator).isEnabled();
		} catch (NoSuchElementException e) {
			System.out.println("Element is not displayed on  the page" + locator);
			return false;
		}
	}
	
	
	
	
	public  String getElementDOMAttributeValue(By locator, String attrName) {
		return getElement(locator).getDomAttribute(attrName);
	}
	
	
	
	public  String getElementDOMPropertyValue(By locator, String propName) {
		return getElement(locator).getDomProperty(propName);
	}
	
	
	
	
	

	public WebElement getElement(By locator) {
		return driver.findElement(locator);
	}
	
	
	public  int getElementscount(By locator) {
		return getElements(locator).size();

	}

	public  List<WebElement> getElements(By locator) {
		return driver.findElements(locator);
	}
	
	public  List<String> getElementTextList(By locator) {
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
	
	public  boolean isElementExist(By locator) {
		if (driver.findElements(locator).size() == 1) {
			System.out.println("Element is present on page");
			return true;
		} else {
			System.out.println("Element is not present on page");
			return false;
		}
	}
	
	public  boolean isElementExist(By locator, int expectedvalue) {
		if(driver.findElements(locator).size()== expectedvalue) {
			System.out.println("Element is present on page");
			return true;
			
		}
		else {
			System.out.println("Element is not present on page");
			return false;
		}
	}
	
	
	public  void clickelement(By locator, String eleText) {
		List<WebElement> footerlinks = getElements(locator);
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
	public   void doSearch(By serachLocator, String searchKey,By suggestLocator,String suggestvalue) throws InterruptedException {
		doSendKeys(serachLocator, searchKey);
		Thread.sleep(4000);
		List<WebElement> suggList=getElements(suggestLocator);
		System.out.println("total No.of suggestions:"+suggList.size());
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
