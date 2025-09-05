package seleniumsessions;

import java.sql.Driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class BrowserUtil {

	WebDriver driver;

	// open browser
	public WebDriver initDriver(String browserName) {
		System.out.println("browser name" + browserName);
		switch (browserName.toLowerCase().trim()) {
		case "chrome":
			driver = new ChromeDriver();
			break;
		case "firefox":
			driver = new FirefoxDriver();
			break;
		case "edge":
			driver = new EdgeDriver();
			break;
		case "safari":
			driver = new SafariDriver();
			break;

		default:
			System.out.println("pls pass the right browser");
			throw new MyBrowserException("Invalid browser name");

		}
		return driver;

		// get url

	}

	public void launchBrowser(String url) {
		System.out.println("application Url" + url);
		if (url == null) {
			throw new MyBrowserException("Invalid application url......url can not be null");
		}

		if (url.indexOf("http") != 0) {
			throw new MyBrowserException("Invalid application url......http(s) is missing");

		}

		driver.get(url);

	}

	public String getPagetitle() {
		return driver.getTitle();

	}
	
	public String getPageUrl() {
		 return driver.getCurrentUrl();
	}
	
	public void closeBrowser() {
		driver.close();
	}
	
	public void quitBrowser() {
		driver.quit();
	}

}
