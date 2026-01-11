package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Utils.TestSetup;

public class Loginpage {
	WebDriver driver;
	public TestSetup testSetup;
	public Loginpage(WebDriver driver) {
		this.driver=driver;
	}

	

	By id=By.cssSelector("input#email");
	By LoginButton=By.cssSelector("button.btn.btn-primary");
	By verifyOtp=By.xpath("//button[contains(text(),'Verify OTP')]");
	
	public void username(String email) {
		driver.findElement(id).sendKeys(email);
	}
	public void LoginButton() {
		driver.findElement(LoginButton).click();
	}
	public void verifyOtp() throws InterruptedException {
		Thread.sleep(20000);
		driver.findElement(verifyOtp).click();
	}
}
