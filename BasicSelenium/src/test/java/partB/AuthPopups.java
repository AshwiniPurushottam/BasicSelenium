package partB;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AuthPopups {

	public static void main(String[] args) {
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//d.get("https://the-internet.herokuapp.com/basic_auth");
		//using the above url, we will get authpop up,to avoid that we have to provide
		//username and pwd in url as https://un:pwd@domainname
		d.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
		
	}

}
