package framework;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertTest {
	@Test
	public void m1()
	{
		System.out.println("step: 1");
		System.out.println("step: 2");
		SoftAssert sf = new SoftAssert();
		sf.assertEquals(false, true);
		sf.assertEquals("A", "A", "Asset Failed");
		System.out.println("Asset passed");
		System.out.println("step: 3");
		System.out.println("step: 4");
		System.out.println("step: 5");
		System.out.println("step: 6");
		sf.assertAll();
	}

}
