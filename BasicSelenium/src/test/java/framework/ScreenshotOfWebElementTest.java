package framework;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ScreenshotOfWebElementTest {
	@Test
	public void ScreenShot() throws Throwable
	{
	WebDriver d = new ChromeDriver();
	d.get("https://www.flipkart.com");
	d.manage().window().maximize();
	WebElement e =d.findElement(By.xpath("//img[@title='Flipkart']"));
	TakesScreenshot ts = (TakesScreenshot)e;
	File src = ts.getScreenshotAs(OutputType.FILE);
	File dest = new File("./FailedWebElement.png");
	FileUtils.copyFile(src, dest);
	

}
}
