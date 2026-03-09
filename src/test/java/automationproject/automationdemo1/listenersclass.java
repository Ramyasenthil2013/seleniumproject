package automationproject.automationdemo1;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class listenersclass implements ITestListener
{
  public void OnTestStart(ITestResult result)
  {
	  System.out.println("Started: "+result);
  }
  
  public void OnTestPassed(ITestResult result)
  {
	  System.out.println("Passed: "+result);
  }
  
  public void OnTestFailure(ITestResult result)
  {
	  System.out.println("Failure: "+result);
  }
  
  public void OnFinish(org.testng.ITestContext context)
  {
	  System.out.println("Finished");
  }
}
