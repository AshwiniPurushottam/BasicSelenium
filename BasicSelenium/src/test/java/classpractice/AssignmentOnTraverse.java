package classpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AssignmentOnTraverse {

	public static void main(String[] args) {
		WebDriver d = new ChromeDriver();
		d.get("https://www.prokabaddi.com/standings");
		d.manage().window().maximize();
		System.out.println("Haryana Details");
		WebElement won = d.findElement(By.xpath("//p[text()='Haryana Steelers']/../../../..//div[@class='table-data matches-won']"));
		System.out.println("matches won - "+won.getText());
		WebElement lost = d.findElement(By.xpath("//p[text()='Haryana Steelers']/../../../..//div[@class='table-data matches-lost']"));
		System.out.println("matches lost - "+lost.getText());
		WebElement scoreDiff = d.findElement(By.xpath("//p[text()='Haryana Steelers']/../../../..//div[@class='table-data score-diff']"));
		System.out.println("Score Difference of Haryana "+scoreDiff.getText());
		WebElement pointsOfHaryana = d.findElement(By.xpath("//p[text()='Haryana Steelers']/../../../..//div[@class='table-data points']"));
		System.out.println("points of haryana "+pointsOfHaryana.getText());
		System.out.println("-----------------------------------------------");
		System.out.println("Patna Details");
		WebElement won1 = d.findElement(By.xpath("//p[text()='Haryana Steelers']/../../../../../../..//p[text()='Patna Pirates']/../../../..//div[@class='table-data matches-won']"));
		System.out.println("Matches won by patna"+won1.getText());
		WebElement lost1 = d.findElement(By.xpath("//p[text()='Haryana Steelers']/../../../../../../..//p[text()='Patna Pirates']/../../../..//div[@class='table-data matches-lost']"));
		System.out.println("Matches lost by patna - "+lost1.getText());
		WebElement scorediff1 = d.findElement(By.xpath("//p[text()='Haryana Steelers']/../../../../../../..//p[text()='Patna Pirates']/../../../..//div[@class='table-data score-diff']"));
		System.out.println("score difference of patna - "+scorediff1.getText());
		WebElement points1 = d.findElement(By.xpath("//p[text()='Haryana Steelers']/../../../../../../..//p[text()='Patna Pirates']/../../../..//div[@class='table-data points']"));
		System.out.println("points of patna - "+points1.getText());
	}
	

}
