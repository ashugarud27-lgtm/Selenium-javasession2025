package seleniumsessions;

public class LoginPageTest {

	public static void main(String[] args) {
	BrowserUtil brUtil= new BrowserUtil();
	brUtil.initDriver("chrome");
	
brUtil.launchBrowser("https://account.box.com/login");

String title=brUtil.getPagetitle();
verificationUtil.verifyEquals(title, "Box | Login");

String pageurl=brUtil.getPageUrl();
verificationUtil.verfiyContains(pageurl, "com/login");
	brUtil.quitBrowser();
	


	}

}
