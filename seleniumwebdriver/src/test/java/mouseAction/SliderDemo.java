package mouseAction;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SliderDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://assertqa.com/practice/sliders?utm_source=chatgpt.com");
		driver.manage().window().maximize();
		System.out.println("Title : "+driver.getTitle());
		
		WebElement min_Slider = driver.findElement(By.xpath("/html[1]/body[1]/div[3]/main[1]/div[1]/div[2]/div[1]/div[2]/div[2]/input[1]"));
		WebElement max_Slider = driver.findElement(By.xpath("/html[1]/body[1]/div[3]/main[1]/div[1]/div[2]/div[1]/div[2]/div[2]/input[2]"));
		
		System.out.println("Min Location :"+min_Slider.getLocation());
		System.out.println("Max Location : "+max_Slider.getLocation());
		
		Actions act = new Actions(driver);
		act.dragAndDropBy(min_Slider, 350, 974).build().perform();
		System.out.println("Min Location :"+min_Slider.getLocation());
	}

}
