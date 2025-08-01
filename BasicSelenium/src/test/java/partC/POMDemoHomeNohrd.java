package partC;

import java.io.FileInputStream;
import java.time.Duration;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class POMDemoHomeNohrd {
	public static void main(String[] args) throws Throwable {
		WebDriver d = null;
		FileInputStream fis = new FileInputStream("./src/test/resources/Demowebshopdata.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		String URL = wb.getSheet("Sheet1").getRow(1).getCell(0).getStringCellValue();
		String BROWSER = wb.getSheet("Sheet1").getRow(1).getCell(1).getStringCellValue();
		String SERACH = wb.getSheet("Sheet1").getRow(1).getCell(2).getStringCellValue();
		wb.close();
		System.out.println(URL+""+BROWSER+""+SERACH);
		if(BROWSER.equals("edge"))
		{
			d= new EdgeDriver();
		}
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		d.get(URL);
		POM_Home hp = new POM_Home(d);
		hp.getRegister().click();
		POM_register reg = new POM_register(d);
		//reg.getSearch().sendKeys(SERACH);
		//reg.getSearchClick().click();
	}
	
	
}
