package partB;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class FileUploadPopup {

	public static void main(String[] args) throws Throwable {
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		d.get("https://www.naukri.com");
		WebElement registerbtn = d.findElement(By.xpath("//a[text()='Register']"));
		registerbtn.click();
		Actions act = new Actions(d);
		act.sendKeys(Keys.PAGE_DOWN).perform();
		Thread.sleep(2000);
		WebElement exp = d.findElement(By.xpath("//p[text()='  I have work experience (excluding internships)']"));
		exp.click();
		WebElement upload = d.findElement(By.id("resumeUpload"));
		upload.sendKeys("C:\\Users\\purus\\Downloads\\API Testing-1.pdf");
	}

}
