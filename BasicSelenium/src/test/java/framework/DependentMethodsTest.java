package framework;

import org.testng.annotations.Test;


public class DependentMethodsTest {
	@Test
	public void create()
	{
		System.out.println("Created");
	}
	@Test(dependsOnMethods = "create")
	public void Modify()
	{
		System.out.println("Modified");
	}
	@Test(dependsOnMethods = "create")
	public void Delete()
	{
		System.out.println("Deleted");
	}

}
