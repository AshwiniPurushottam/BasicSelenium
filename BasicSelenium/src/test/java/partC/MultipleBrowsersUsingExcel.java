package partC;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.RichTextString;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class MultipleBrowsersUsingExcel {

	public static void main(String[] args) throws Throwable {
		FileInputStream fis = new FileInputStream("./src/test/resources/fbdata.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		String BROWSER = wb.getSheet("Sheet1").getRow(1).getCell(1).getStringCellValue();
		String URL = wb.getSheet("Sheet1").getRow(1).getCell(2).getStringCellValue();
		String USERNAME = wb.getSheet("Sheet1").getRow(1).getCell(2).getStringCellValue();
		String PASSWORD = wb.getSheet("Sheet1").getRow(1).getCell(2).getStringCellValue(); 
		wb.close();
		WebDriver d = null;
		if(BROWSER.equals("chrome"))
		{
			d = new ChromeDriver();
		}
		else if(BROWSER.equals("firefox"))
		{
			d= new FirefoxDriver();
		}
		else
		{
			d = new EdgeDriver();
		}
		d.manage().window().maximize();
		d.get("URL");
		WebElement Uid = d.findElement(By.xpath("//input[@id='email']"));
		Uid.sendKeys(USERNAME);
		Thread.sleep(2000);
		WebElement Pwd = d.findElement(By.xpath("//input[@id='pass']"));
		Pwd.sendKeys(PASSWORD);
		d.findElement(By.xpath("//button[@name='login']")).click();
	}
	
	
	

}
