package partB;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Svg {

	public static void main(String[] args) {
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.highcharts.com/demo");
		WebElement svgele = d.findElement(By.xpath("//*[name()='svg' and @id ='logo-highcharts']"));
		svgele.click();
	}

}
