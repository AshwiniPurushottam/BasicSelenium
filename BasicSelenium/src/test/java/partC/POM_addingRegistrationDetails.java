package partC;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class POM_addingRegistrationDetails {

	public static void main(String[] args) {
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		d.get("https://demowebshop.tricentis.com/");
		POM_Home hp = new POM_Home(d);
		hp.getRegister().click();
		POM_register reg = new POM_register(d);
		reg.serachEle();
		

	}

}
