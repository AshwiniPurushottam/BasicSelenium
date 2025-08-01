package classpractice;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
public class FlipkartTest
{
	@Test
	public  void flipkart() {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com");
		String title = driver.getTitle();
		System.out.println("title is "+title);
		System.out.println(driver.getCurrentUrl());
		driver.manage().window().maximize();
		driver.manage().window().minimize();
		Dimension size =driver.manage().window().getSize();
		System.out.println(size.getHeight());
		System.out.println(size.getWidth());
		Dimension newsize = new Dimension(500,500);
		driver.manage().window().setSize(newsize);
		Point position = driver.manage().window().getPosition();
		System.out.println(position.getX());
		System.out.println(position.getY());
		Point newpoint = new Point(300,500);
	    driver.manage().window().setPosition(newpoint);
		
	}

}
