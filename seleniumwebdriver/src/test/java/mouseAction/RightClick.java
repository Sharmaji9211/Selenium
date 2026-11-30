package mouseAction;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClick {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://demoqa.com/buttons?utm_source=chatgpt.com");
		driver.manage().window().maximize();
		System.out.println("Title : "+driver.getTitle());
		
		WebElement right = driver.findElement(By.xpath("//button[@id='rightClickBtn']"));
		Actions act = new Actions(driver); 	
		act.contextClick(right).build().perform();
	}

}
