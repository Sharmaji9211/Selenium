package mouseAction;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragDrop {

	public static void main(String[] args) {

				WebDriver driver = new ChromeDriver();

				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				
				driver.get("https://testdojo.dev/elements/interactions?utm_source=chatgpt.com");
				driver.manage().window().maximize();
				System.out.println("Title : "+driver.getTitle());
				
				WebElement drag = driver.findElement(By.xpath("//div[@id='interact-drag-item']"));
				WebElement drop = driver.findElement(By.xpath("//div[@id='interact-drop-zone']"));
				
				
				Actions act = new Actions(driver); 	 
				act.dragAndDrop(drag, drop).build().perform();
				

		
		
	}

}
