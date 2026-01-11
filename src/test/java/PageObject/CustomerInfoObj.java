package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CustomerInfoObj {

	WebDriver driver;
	public CustomerInfoObj(WebDriver driver) {
		this.driver=driver;
	}
	
	By customerbutton=By.xpath("//a[contains(text(),'Customer Info')]");
	
	
	
	public WebElement customerButton() {
		WebElement button=driver.findElement(customerbutton);
		return button;
		
	}
}
