package partB;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ImplictAndExplicitWait {

	public static void main(String[] args) {
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		d.get("https://shoppersstack.com");
		WebElement clickImg = d.findElement(By.xpath("//img[@alt='Girls Casual Polyester Ruffled Top ']"));
		Actions act = new Actions(d);
		act.scrollToElement(clickImg).perform();
		clickImg.click();
		WebElement pin = d.findElement(By.xpath("//input[@name='Check Delivery']"));
		pin.sendKeys("517644");
		WebElement check = d.findElement(By.xpath("//button[@id='Check']"));
		WebDriverWait wait = new WebDriverWait(d,Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(check));
		check.click();

	}

}
