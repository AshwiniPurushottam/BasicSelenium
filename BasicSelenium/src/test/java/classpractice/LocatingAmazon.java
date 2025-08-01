package classpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatingAmazon {
	public static void main(String[] args) {
		WebDriver d = new ChromeDriver();
		d.get("https://www.amazon.in/");
		d.manage().window().maximize();
		//syntax4 using input tag and #
		d.findElement(By.cssSelector("input#twotabsearchtextbox")).sendKeys("Fashion");
		//syntax2 of css selector
		//d.findElement(By.cssSelector("[data-csa-c-content-id='nav_cs_mobiles']")).click();
		//locating element using cssSelector
		//d.findElement(By.cssSelector("[placeholder='Search Amazon.in']")).sendKeys("bluetooth");
		//d.findElement(By.cssSelector("input[id='nav-search-submit-button']")).click();
		//------------------------------------------------------------------
		// locating the element using id
		//d.findElement(By.id("twotabsearchtextbox")).sendKeys("Puma");
		//d.findElement(By.id("nav-search-submit-button")).click();
		

	}

}
