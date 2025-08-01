package partB;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;


public class NotifucationPopup {

	public static void main(String[] args) {
	ChromeOptions options = new ChromeOptions();
	options.addArguments("--disable-Notifications");	
	WebDriver d = new ChromeDriver(options);
	d.manage().window().maximize();
	d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	d.get("https://www.easemytrip.com/");
	

	}

}
