package mouseAction;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHoverAction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://demoqa.com/menu/?utm_source=chatgpt.com");
		driver.manage().window().maximize();
		System.out.println("Title : "+driver.getTitle());
		
		WebElement main = driver.findElement(By.xpath("//a[normalize-space()='Main Item 2']"));
		
		WebElement SubList = driver.findElement(By.xpath("/html[1]/body[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]/ul[1]/li[2]/ul[1]/li[3]/a[1]"));
		
		Actions act = new Actions(driver); 
		act.moveToElement(main).moveToElement(SubList).build().perform();
		
	}

}
