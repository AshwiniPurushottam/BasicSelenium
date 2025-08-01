package partC;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IframeAssignment {

	public static void main(String[] args) {
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		d.get("https://demo.automationtesting.in/Frames.html");
		WebElement ele = d.findElement(By.xpath("//a[text()='Iframe with in an Iframe']"));
		ele.click();
		//d.switchTo().frame(0);
		d.switchTo().frame("SingleFrame");
		WebElement input = d.findElement(By.xpath("//input[@type='text'][1]"));
		input.sendKeys("768768");
	}

}
