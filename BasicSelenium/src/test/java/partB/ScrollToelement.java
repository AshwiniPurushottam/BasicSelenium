package partB;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ScrollToelement {

	public static void main(String[] args) {
		WebDriver d = new ChromeDriver();
		d.get("https://demowebshop.tricentis.com/");
		d.manage().window().maximize();
		Actions act = new Actions(d);
		WebElement scrolltoelement = d.findElement(By.xpath("//div[@class='footer-disclaimer']"));
		act.scrollToElement(scrolltoelement).perform();
	}

}
