package partC;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class POMtoClickRegister {

	public static void main(String[] args) {
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		d.get("https://demowebshop.tricentis.com/");
		//creating object for the class POM_Home to acess non static webElemnet  like register
		POM_Home hp = new POM_Home(d);
		hp.getRegister().click();

	}

}
