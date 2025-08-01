package partC;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BusinessLogicMain {
//comit1
	public static void main(String[] args) {
	WebDriver d = new ChromeDriver();
	d.manage().window().maximize();
	d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	d.get("https://www.flipkart.com");
	BussinessLogicofPom bl = new BussinessLogicofPom(d);
	bl.searchElement("puma");
	

	}

}
