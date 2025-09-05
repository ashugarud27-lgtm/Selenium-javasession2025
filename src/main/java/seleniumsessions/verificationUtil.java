package seleniumsessions;

public class verificationUtil {

	public static void verifyEquals(String actualvalue, String expectedvalue) {
		if (actualvalue.equals(expectedvalue)) {
			System.out.println("Actual Value is :" + actualvalue + "is equal to " + expectedvalue);
		} else {
			System.out.println("Actual Value is :" + actualvalue + "is  not equal to " + expectedvalue);
		}

	}

	public static void verifyEquals(int actualvalue,int exepctedvalue) {
		if (actualvalue==exepctedvalue) {
			System.out.println("Actual Value is :" + actualvalue + "is equal to " + exepctedvalue);
		} else {
			System.out.println("Actual Value is :" + actualvalue + "is  not equal to " + exepctedvalue);
		}
	}
	
	public static boolean verfiyContains(String actualValue, String fractionValue) {
		
		if(actualValue.contains(fractionValue)) {
			System.out.println("Actual Value is :" + actualValue + "is equal to " + fractionValue);
			return true;
		} else {
			System.out.println("Actual Value is :" + actualValue + "is  not equal to " + fractionValue);
			return false;
		}
		
	}
		
	}
	
	
	


