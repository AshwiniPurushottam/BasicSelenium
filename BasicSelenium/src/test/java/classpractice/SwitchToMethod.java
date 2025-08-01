package classpractice;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class SwitchToMethod {

	public static void main(String[] args) throws InterruptedException {
	WebDriver d= new ChromeDriver();
	d.get("https://the-internet.herokuapp.com/javascript_alerts");
	d.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
	Thread.sleep(2000);
	d.switchTo().alert().accept();

	}

}
