package automationproject.automationdemo1;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class testngdataprovider {

	@DataProvider(name="login")
	public Object[][] getdata()
	{
		return new Object[][]
				{
			{"ramya","pass123"},
			{"renu","pass234"}
				};
	}		
				@Test(dataProvider="login")
				public void testdata(String username,String password)
				{
					System.out.println(username);
					System.out.println(password);
				}
	}
	
	

