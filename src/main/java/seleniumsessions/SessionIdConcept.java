package seleniumsessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SessionIdConcept {

	public static void main(String[] args) {
//		A.Quit()
		
		//Case1:
//			//1. open browser:chrome
		//WebDriver driver=new ChromeDriver();//sid=123
//		//2. enter url
//	driver.get("https://www.google.co.in/");//sid=123
//	//3. get page title
//	String title= driver.getTitle();//sid=123
//	System.out.println("page title is:"+ title);
//	//4. get current pagel url
//	String currenturl= driver.getCurrentUrl();////sid=123
//	System.out.println("Currentpageurl is:"+currenturl);
//	
//5. quit browser//sid=123
	//driver.quit();
	
	
	
	System.out.println("----1------");
	
	
	//Case2:
	//1. open browser:chrome
// WebDriver driver=new ChromeDriver();//sid=123
////2. enter url
//driver.get("https://www.google.co.in/");//sid=123
////3. get page title
//String title= driver.getTitle();//sid=123
//System.out.println("page title is:"+ title);
////4. get current pagel url
//String currenturl= driver.getCurrentUrl();//sid=123
//System.out.println("Currentpageurl is:"+currenturl);
//
////5. quit browser
//driver.quit();//sid=123
	//after execute f6 in debug mode then sid is null
//driver.get("s");//sid=null


	

System.out.println("----2------");


//Case3:
////1. open browser:chrome
// WebDriver driver=new ChromeDriver();//sid=123
////2. enter url
//driver.get("https://www.google.co.in/");//sid=123
////3. get page title
//String title= driver.getTitle();//sid=123
//System.out.println("page title is:"+ title);
////4. get current pagel url
//String currenturl= driver.getCurrentUrl();//sid=123
//System.out.println("Currentpageurl is:"+currenturl);
////5. quit browser
//driver.quit();//sid=123
////again open url
//driver=new ChromeDriver();//sid=456
////get url
//driver.get("https://www.google.co.in/");//sid=456

	
	
	//B.Close()
//case 1
////1. open browser:chrome
WebDriver driver=new ChromeDriver();//sid=123
//2. enter url
driver.get("https://www.google.co.in/");//sid=123
//3. get page title
String title= driver.getTitle();//sid=123
System.out.println("page title is:"+ title);
//4. get current pagel url
String currenturl= driver.getCurrentUrl();//sid=123
System.out.println("Currentpageurl is:"+currenturl);
//5. quit browser
driver.close();//sid=123
 driver.getTitle();
 
//browser is closed, sid=123: invalid session id, expired
		//NoSuchSessionException: invalid session id
 
 
//quit: NoSuchSessionException: Session ID is null. Using WebDriver after calling quit()?
		//close: NoSuchSessionException: invalid session id
 

	
	}

}
