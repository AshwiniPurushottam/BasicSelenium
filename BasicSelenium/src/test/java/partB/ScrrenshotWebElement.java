package partB;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ScrrenshotWebElement {

	public static void main(String[] args) throws Throwable {
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		d.get("https://demowebshop.tricentis.com/");
		WebElement wb = d.findElement(By.xpath("//img[@alt ='Tricentis Demo Web Shop']"));
		File wbScreenshot = wb.getScreenshotAs(OutputType.FILE);
		File loc = new File("./ScreenshotFolder/webelement.png");
		FileHandler.copy(wbScreenshot, loc); 
	}

}
