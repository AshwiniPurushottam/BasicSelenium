package partB;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Screenshot {

	public static void main(String[] args) throws Throwable {
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		d.get("https://doodles.google/");
		//step 1 - Typecasting
		TakesScreenshot ts = (TakesScreenshot)d;
		//step: 2 taking screnshot using reference var
		File shot = ts.getScreenshotAs(OutputType.FILE);
		//step 3creating loaction  to store screenshots
		 File loc = new File("./ScreenshotFolder/Homepage.png");
		 //step 4 - moving screenshot to loc
		 FileHandler.copy(shot, loc);
		 d.quit();

	}

}
