package partB;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandlingDropdowns {

	public static void main(String[] args) throws Throwable {
		WebDriver d = new ChromeDriver();
		d.get("https://www.facebook.com/");
		d.manage().window().maximize();
		d.findElement(By.xpath("//a[@class='_42ft _4jy0 _6lti _4jy6 _4jy2 selected _51sy']")).click();
		//-----------using keys class
		/*WebElement day = d.findElement(By.xpath("//select[@aria-label='Day']"));
		day.click();
		day.sendKeys(Keys.ARROW_DOWN);
		WebElement month = d.findElement(By.xpath("//select[@aria-label='Month']"));
		month.click();
		month.sendKeys(Keys.ARROW_UP);
		month.sendKeys(Keys.ARROW_UP);
		WebElement year = d.findElement(By.xpath("//select[@aria-label='Year']"));
		year.click();
		year.sendKeys(Keys.ARROW_DOWN);*/
		//-------------using Robo class------------
		WebElement day = d.findElement(By.xpath("//select[@aria-label='Day']"));
		day.click();
		/*Robot r = new Robot();
		r.keyPress(KeyEvent.VK_UP);
		r.keyRelease(KeyEvent.VK_UP);
		r.keyPress(KeyEvent.VK_UP);
		r.keyRelease(KeyEvent.VK_UP);
		r.keyPress(KeyEvent.VK_UP);
		r.keyRelease(KeyEvent.VK_UP);
		r.keyPress(KeyEvent.VK_UP);
		r.keyRelease(KeyEvent.VK_UP);*/
		//-----------using select class-----------------------
		//for date 10/10/2020
		/*Select date=  new Select(day);
		date.selectByIndex(9);
		WebElement month = d.findElement(By.xpath("//select[@aria-label='Month']"));
		month.click();
		Select mon=  new Select(month);
		mon.selectByIndex(9);
		WebElement year = d.findElement(By.xpath("//select[@aria-label='Year']"));
		year.click();
		Select yea=  new Select(year);
		yea.selectByIndex(5);*/
	//===================for date 25/jan/1996
		/*Select date=  new Select(day);
		date.selectByIndex(24);
		WebElement month = d.findElement(By.xpath("//select[@aria-label='Month']"));
		month.click();
		Select mon=  new Select(month);
		mon.selectByIndex(0);
		WebElement year = d.findElement(By.xpath("//select[@aria-label='Year']"));
		year.click();
		Select yea=  new Select(year);
		yea.selectByIndex(29);*/
		//============select by value================
		/*Select date=  new Select(day);
		date.selectByValue("4");
		
		WebElement month = d.findElement(By.xpath("//select[@aria-label='Month']"));
		month.click();
		Select mon=  new Select(month);
		mon.selectByValue("12");
		WebElement year = d.findElement(By.xpath("//select[@aria-label='Year']"));
		year.click();
		Select yea=  new Select(year);
		yea.selectByValue("1995");*/
		//===============select by visible text--------------------
		/*Select date=  new Select(day);
		date.selectByVisibleText("4");
		WebElement month = d.findElement(By.xpath("//select[@aria-label='Month']"));
		month.click();
		Select mon=  new Select(month);
		mon.selectByVisibleText("Dec");
		WebElement year = d.findElement(By.xpath("//select[@aria-label='Year']"));
		year.click();
		Select yea=  new Select(year);
		yea.selectByVisibleText("1995");*/
		//==============displaying all drop down list=================
		Select date=  new Select(day);
		List<WebElement> datelist = date.getOptions();
		for(WebElement dl : datelist)
		{
			System.out.println("date is "+dl.getText());
		}
		WebElement month = d.findElement(By.xpath("//select[@aria-label='Month']"));
		month.click();
		 Select mon= new Select(month);
		 List<WebElement> monlist = mon.getOptions();
		 for(WebElement ml : monlist)
			{
				System.out.println("month is "+ml.getText());
			}
		 WebElement year = d.findElement(By.xpath("//select[@aria-label='Year']"));
			year.click();
			Select y = new Select(year);
			List<WebElement> ylist = y.getOptions();
					for(WebElement yl : ylist)
					{
						System.out.println("year is "+yl.getText());
					}
					
	}

}
