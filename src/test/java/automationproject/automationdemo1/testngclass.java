package automationproject.automationdemo1;

import org.testng.Assert;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(listenersclass.class)
public class testngclass 
{
	@Test
	public void test1()
	{
		System.out.println("Test Passed");
		Assert.assertTrue(true);
	}
	
	@Test
	public void test2()
	{
		System.out.println("Test failed");
		Assert.assertTrue(true);
	}

}
