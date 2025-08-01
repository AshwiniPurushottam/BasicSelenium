package classpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AncestorDescendant {

	public static void main(String[] args) {
		WebDriver d = new ChromeDriver();
		d.get("https://www.prokabaddi.com/standings");
		d.manage().window().maximize();
		String won = d.findElement(By.xpath("//p[text()='Haryana Steelers']/ancestor::div[@class='row-head']/descendant::div[@class='table-data matches-won']")).getText();
		System.out.println("Haryana matches won--"+won);
		String won1 = d.findElement(By.xpath("//p[text()='Dabang Delhi K.C.']/ancestor::div[@class='row-head']/descendant::div[@class='table-data matches-won']")).getText();
		System.out.println("Delhi matches won ----"+won1);
	}
	

}
