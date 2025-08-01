package framework;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderExTest {
	
	@Test(dataProvider = "getData")
	public void bookTickets(String src , String dest)
	{
		System.out.println("Book tickets from "+src+"to "+dest);
	}
	@DataProvider
	public Object[][] getData()
	{
		Object[][] objarray = new Object[3][2];
		objarray[0][0]="Banglore";
		objarray[0][1]="SKHT";
		
		objarray[1][0]="Banglore";
		objarray[1][1]="TPT";
		
		objarray[2][0]="Banglore";
		objarray[2][1]="NLR";
		
		return objarray;
		
	}

}
