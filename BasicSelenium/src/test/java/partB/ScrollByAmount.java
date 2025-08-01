package partB;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ScrollByAmount {

	public static void main(String[] args) throws Throwable {
		WebDriver d = new ChromeDriver();
		d.get("https://demowebshop.tricentis.com/");
		d.manage().window().maximize();
		Actions act = new Actions(d);
		//vertical scrolling down
		act.scrollByAmount(0,300).perform();
		Thread.sleep(2000);
		//vertical scrolling down
		act.scrollByAmount(0,-300).perform();
		

	}

}
