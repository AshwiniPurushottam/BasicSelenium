package classpractice;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Options;
import org.openqa.selenium.WebDriver.Window;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WebDriverMethods {
	public static void main(String[] args) throws Exception {
		WebDriver driver  = new ChromeDriver();
		driver.get("https://www.flipkart.com");
		String title = driver.getTitle();
		System.out.println(title);;
		String url = driver.getCurrentUrl();
		System.out.println(url);
		String src = driver.getPageSource();
		//System.out.println(src);
		/*Options opt = driver.manage();
		Window win = opt.window();
		win.maximize();*/
		//driver.manage().window().maximize();
		//driver.manage().window().minimize();
		//driver.manage().window().fullscreen();
		//Dimension size = driver.manage().window().getSize();
		//.out.println(size.getHeight());
		//System.out.println(size.getWidth());
		Dimension dimension = new Dimension(500,600);
		driver.manage().window().setSize(dimension);
		Point position = driver.manage().window().getPosition();
		System.out.println(position.getX());
		System.out.println(position.getY());
		Thread.sleep(3000);
		Point newpoint = new Point(500,600);
		driver.manage().window().setPosition(newpoint);
	}


}
