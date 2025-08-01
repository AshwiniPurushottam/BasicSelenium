package framework;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertTest {
	@Test
	public void m1()
	{
		System.out.println("step1");
		System.out.println("step2");
		Assert.assertEquals("A", "A", "Assert is Failed");
		System.out.println("Assert is passed");
		System.out.println("step3");
		System.out.println("step4");
		System.out.println("step5");
	}
	@Test
	public void m()
	{
		System.out.println("step1");
		System.out.println("step2");
		Assert.assertEquals("A", "jh", "Assert is Failed");
		System.out.println("Asset is passed");
		System.out.println("step3");
		System.out.println("step4");
		System.out.println("step5");
	}
	@Test
	public void m2()
	{
		int expData = 30;
		int actData = 30;
		Assert.assertEquals(actData, expData);
	}

}
