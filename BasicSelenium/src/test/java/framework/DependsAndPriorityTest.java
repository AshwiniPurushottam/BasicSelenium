package framework;

import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

public class DependsAndPriorityTest {
	@Test(priority=1)
	public void m1()
	{
		System.out.println("Method created");
	}
	@Test(dependsOnMethods ="m1",priority=0)
	public void m2()
	{
		System.out.println("Method del");
	}
	@Test(dependsOnMethods ="m1",priority=-1 )
	public void m3()
	{
		System.out.println("Method deleted");
	}
	@Test(enabled = false)
	public void m4()
	{
		System.out.println("skipping the method exection using enable=false");
	}
	 @Ignore
	@Test
	public void m5()
	{
		System.out.println("Skipping the method execution using ignore");
	}
	 //executing method multipletimes
	 @Test(invocationCount=2,priority=-2,dependsOnMethods = "m1")
	 public void repeat()
	 {
		 System.out.println("repeated exec");
	 }

}
