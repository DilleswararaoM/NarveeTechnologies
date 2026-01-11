package Utils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.cucumber.java.en.When;

public class Demo {

public static void main(String[] args) throws InterruptedException {
	
		System.setProperty("WebDriver.chrome.driver", "E:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("http://10.10.0.200/lms/#/employer-login");
	
	
		WebElement search = driver.findElement(By.id("email"));
		Thread.sleep(2000);
		search.click();
		search.sendKeys("dilleswararao");
		driver.findElement(By.cssSelector("button.btn.btn-primary")).click();
}

}
