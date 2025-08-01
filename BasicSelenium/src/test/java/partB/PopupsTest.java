package partB;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class PopupsTest {
	@Test
	public void popups() throws Throwable {
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//----------------simple pop up  which has only ok button
		d.get("https://demowebshop.tricentis.com/");
		WebElement search = d.findElement(By.xpath("//input[@type='submit']"));
		search.click();
		Alert popup = d.switchTo().alert();
		popup.accept();
		//d.quit();
		//------------------confirmation pop up --which has both OK and cancel
		/*d.get("https://demo.guru99.com/test/delete_customer.php");
		WebElement cust = d.findElement(By.xpath("//input[@name='cusid']"));
		cust.sendKeys("999999");
		WebElement submit = d.findElement(By.xpath("//input[@name='submit']"));
		submit.click();
		Alert confPopup = d.switchTo().alert();
		Thread.sleep(2000);
		//confPopup.accept();
		confPopup.dismiss();*/
		//----------------prompt pop up 
		/*d.get("https://www.tutorialspoint.com/selenium/practice/alerts.php");
		WebElement clickMe = d.findElement(By.xpath("//button[@onclick='myPromp()']"));
		clickMe.click();
		Alert promptPopup = d.switchTo().alert();
		//promptPopup.sendKeys("ashwini");
		promptPopup.accept();*/
		//-------------------notification pop ups------
		
		

	}

}
