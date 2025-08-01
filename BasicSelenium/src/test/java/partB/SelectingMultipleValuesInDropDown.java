package partB;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectingMultipleValuesInDropDown {

	public static void main(String[] args) throws Throwable {
		WebDriver d = new ChromeDriver();
		d.get("https://selenium08.blogspot.com/2019/11/dropdown.html ");
		d.manage().window().maximize();
		WebElement MonthNames = d.findElement(By.xpath("//select[@name='Month']"));
		Select mn = new Select(MonthNames);
		mn.selectByIndex(1);
		Thread.sleep(1000);
		mn.selectByValue("Aug");
		Thread.sleep(1000);
		mn.selectByVisibleText("November");

	}

}
