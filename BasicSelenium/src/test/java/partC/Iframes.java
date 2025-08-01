package partC;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Iframes {

	public static void main(String[] args) throws Throwable {
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		d.get("https://demo.automationtesting.in/Frames.html ");
	
		
		//frame by index
		//d.switchTo().frame(0);
		 //WebElement input = d.findElement(By.xpath("//input[@type='text']"));
		//input.sendKeys("9898989");
		//-------------------------------------------------------------------------
		//frame by name
		//d.switchTo().frame("SingleFrame");
	    //WebElement input = d.findElement(By.xpath("//input[@type='text']"));
		//input.sendKeys("9898989");
		//-------------------------------------------------------
		WebElement iframe = d.findElement(By.xpath("//iframe[@id='singleframe']"));
		d.switchTo().frame(iframe); // by using webelement
		WebElement input = d.findElement(By.xpath("//input[@type='text']"));
		input.sendKeys("9898989");
		//---------------------------------------------------------
//		d.switchTo().parentFrame();
//		WebElement homebtn = d.findElement(By.xpath("//a[text()='Home']"));
//		homebtn.click();
//		Thread.sleep(5000);
//		d.quit();
//	
//
//	
		
		
	}

}
