package classpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AssignmentOnSiblingTraverse {

	public static void main(String[] args) {
		WebDriver d = new ChromeDriver();
		d.get("https://www.prokabaddi.com/standings");
		d.manage().window().maximize();
		WebElement haryanawon = d.findElement(By.xpath("//p[text()='Haryana Steelers']/../../../following-sibling::div[@class='table-data matches-won']"));
		System.out.println("matches won by Haryana - "+haryanawon.getText());
		WebElement haryanalost = d.findElement(By.xpath("//p[text()='Haryana Steelers']/../../../following-sibling::div[@class='table-data matches-lost']"));
		System.out.println("Matches lost by Haryana- "+haryanalost.getText());
		WebElement haryanascorediff = d.findElement(By.xpath("//p[text()='Haryana Steelers']/../../../following-sibling::div[@class='table-data score-diff']"));
		System.out.println("Haryana score difference- "+haryanascorediff.getText());
		WebElement haryanapoints = d.findElement(By.xpath("//p[text()='Haryana Steelers']/../../../following-sibling::div[@class='table-data points']"));
		System.out.println("Points secured by Haryana - "+haryanapoints.getText());
		System.out.println("Using preceding sibling");
		WebElement scorediff = d.findElement(By.xpath("//p[text()='Haryana Steelers']/../../../following-sibling::div[@class='table-data points']/preceding-sibling::div[@class='table-data score-diff']"));
		WebElement lost = d.findElement(By.xpath("//p[text()='Haryana Steelers']/../../../following-sibling::div[@class='table-data points']/preceding-sibling::div[@class='table-data matches-lost']"));
		WebElement won = d.findElement(By.xpath("//p[text()='Haryana Steelers']/../../../following-sibling::div[@class='table-data points']/preceding-sibling::div[@class='table-data matches-won']"));
		System.out.println("score diff of haryana-"+scorediff.getText());
		System.out.println("Matches won- "+won.getText());
		System.out.println("Matches lost - "+lost.getText());
	}
	

}
