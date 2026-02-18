package automationproject.automationdemo1;

import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class Assertstestng {
	public static void main(String[] args) {
		String s1="Hello";
		String s2="hello";
		
		//Assert.assertEquals(s1, s2);
		Assert.assertNotEquals(s1, s2);
		System.out.println("Hello");
		
		SoftAssert soft=new SoftAssert();
		soft.assertNotEquals(s1,s2);
		System.out.println("Not equal");
		soft.assertAll();
        
		
	}
	
	
	

}
