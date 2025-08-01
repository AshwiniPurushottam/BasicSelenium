package partC;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class PomforAddingRegistrationAndSearching {

	public static void main(String[] args) throws Throwable {
		FileInputStream fis = new FileInputStream("D:\\Ashwini\\Propertiesfilefolder\\Demowebshopdata.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		String URL = wb.getSheet("Sheet1").getRow(1).getCell(0).getStringCellValue();
		String BROWSER = wb.getSheet("Sheet1").getRow(1).getCell(1).getStringCellValue();
		String SEARCH = wb.getSheet("Sheet1").getRow(1).getCell(2).getStringCellValue();
		wb.close();
		WebDriver d = null;
		if(BROWSER.equals("chrome"))
		{
			d= new ChromeDriver();
		}
		d.get(URL);
		//creating object for Homepage
		POM_Home home = new POM_Home(d);
		home.getRegister().click();
		Thread.sleep(2000);
		//=============================================
		//creating object for Ading details for Registration
		POMForAddingDetails addDet = new POMForAddingDetails(d);
		addDet.register();
		TakesScreenshot shot = (TakesScreenshot)d;
		File screenshot1 = shot.getScreenshotAs(OutputType.FILE);
		File location = new File("./ScreenshotFolder/demowebshopregistration.png");
		FileHandler.copy(screenshot1, location);
		//====================================================
		//creating object for search
		POM_register search = new POM_register(d);
		search.serachEle();
		TakesScreenshot ts = (TakesScreenshot)d;
		File screenshot = ts.getScreenshotAs(OutputType.FILE);
		File loc = new File("./ScreenshotFolder/demowebshopprod.png");
		FileHandler.copy(screenshot, loc);
		d.quit();
	
	}

}
