package classpractice;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.github.bonigarcia.wdm.webdriver.WebDriverBrowser;
public class Demo1 {

	public static void main(String[] args) {
		//case 1: version 3.141.59 launching chromebrowser
		   
		/*String key = "webdriver.chrome.driver";
		String value = "./src/main/resources/chromedriver.exe";
		//String value = "C:\\Users\\purus\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe";
		System.setProperty(key,value);
		WebDriver driver = new ChromeDriver();*/
		
		//case :2 Launching chromebrowser with version 3.141.59 and Maven 6.1
		//WebDriverManager.chromedriver().setup();
		//WebDriver driver = new ChromeDriver();
		//driver.get("https://www.amazon.in");
		//Launching firefoxbrowser
		//WebDriverManager.firefoxdriver().setup();
		//WebDriver drive = new FirefoxDriver();
		//Launching edge browser
		//WebDriverManager.edgedriver().setup();
		//WebDriver d = new EdgeDriver();
		
		//case 3: verion 4.33.0 maven 6.1.0
		//WebDriverManager.chromedriver().setup();
		//WebDriver driver = new ChromeDriver();
		
		//case 4: SeleniumWebDriver : 4.33.0
		WebDriver driver = new EdgeDriver();

	}

}
