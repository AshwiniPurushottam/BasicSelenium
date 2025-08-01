package partC;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class MultiplebrowserLaunchingUsingPropertiesFile {

	public static void main(String[] args) throws Throwable {
		FileInputStream fis = new FileInputStream("./src/test/resources/file1.properties");
		Properties prop = new Properties();
		prop.load(fis);
		String BROWSER = prop.getProperty("browser");
		String URL = prop.getProperty("url");
		String USERNAME = prop.getProperty("username");
		String PASSWORD = prop.getProperty("password");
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
		d.get("https://www.facebook.com");
		WebElement Uid = d.findElement(By.xpath("//input[@id='email']"));
		Uid.sendKeys(USERNAME);
		Thread.sleep(2000);
		WebElement Pwd = d.findElement(By.xpath("//input[@id='pass']"));
		Pwd.sendKeys(PASSWORD);
		d.findElement(By.xpath("//button[@name='login']")).click();
	}

}
