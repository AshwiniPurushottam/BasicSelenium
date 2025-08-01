package partB;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JSEscrollMethods {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		WebDriver d = new ChromeDriver();
		
		d.get("https://doodles.google/");
		d.manage().window().maximize();
		//typecasting to JavascriptExecutor
		   JavascriptExecutor jse = (JavascriptExecutor)d;
		   //case 1: scrollBy() method
		   //go to console of inspect elements and type window.scrollBy(0,500)
		  // jse.executeScript("window.scrollBy(0,500)");
		   //case 2 scrollto()
		   //jse.executeScript("window.scrollTo(0,document.body.scrollHeight)");
		   Thread.sleep(2000);
		  //jse.executeScript("window.scrollTo(0,-document.body.scrollHeight)");
		   //casse 3 scrollIntoView(boolean)
		  WebElement wb = d.findElement(By.linkText("https://doodles.google/search/?form_tags=interactive%20game"));
		   
		   jse.executeScript("arguments[0].scrollIntoView(true)", wb);
		   
	}

}
