package framework;

import org.testng.annotations.Test;


public class PriorirtyTest {
	@Test(priority=-10)
	public void m1()
	{
		System.out.println("M1 created");
	}
	@Test(priority=-16)
	public void m2()
	{
		System.out.println("M2 created");
	}
	@Test(priority=0)
	public void m3()
	{
		System.out.println("M3");
	}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
