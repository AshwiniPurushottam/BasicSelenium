package classpractice;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class NavigateMethods {

	public static void main(String[] args) throws Throwable {
		WebDriver d = new ChromeDriver();
		d.navigate().to("https://www.amazon.in");
		Thread.sleep(2000);
		d.navigate().back();
		Thread.sleep(2000);
		d.navigate().forward();
		Thread.sleep(2000);
		d.navigate().refresh();
		
		

	}

}
