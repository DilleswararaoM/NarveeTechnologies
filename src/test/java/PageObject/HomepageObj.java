package PageObject;

import java.io.FileNotFoundException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import Utils.TestSetup;

public class HomepageObj {
	
	WebDriver driver;
	public HomepageObj(WebDriver driver) {
		this.driver=driver;
		
	
	}
	
	
	By hrmelemen=By.xpath("//li[@class='nav-item']/a[contains(text(),'HRM')]");
	By Search_Name=By.cssSelector("input.search-input");
	By add=By.cssSelector("span.add-icon");
	By Name=By.cssSelector("input#name");
	By Email=By.cssSelector("input#email");
	By Mobile=By.cssSelector("input#mobileNumber");
	By Password=By.xpath("//input[@type='password']");
	By Role=By.cssSelector("select[id='role']");
	By DropDown=By.cssSelector("div.position-relative select");
	By Submit=By.xpath("//span[contains(text(),'Submit')]");
	

	
	
	public void hrmElement() throws InterruptedException {
		Thread.sleep(5000);
		driver.findElement(hrmelemen).click();
	}
	
	
	public void Add() {
		driver.findElement(add).click();
	}
	public void Search_Name(String name) {
		 WebElement search = driver.findElement(Search_Name);
		 search.click();
		 search.sendKeys(name);
	}
	public void enterName(String name) {
		//String newname=testSetup.pom.Myname;
		driver.findElement(Name).sendKeys(name);
	}
	public void enterEmail(String e) throws FileNotFoundException {
		//String newEmail=testSetup.pom.mail;
		driver.findElement(Email).sendKeys(e);
		 
		
		
	}
	public void enterMobile(String phone) {
		//String newMobile=testSetup.pom.no;
		driver.findElement(Mobile).sendKeys(phone);
		
	}
	public void enterPassword(String p) {
		//String newPassword=testSetup.pom.pass;
		driver.findElement(Password).sendKeys(p);
	}
	
	
	public void selectRole() {
		WebElement dd = driver.findElement(DropDown);
		Select select=new Select(dd);
		select.selectByVisibleText(" Testing_role ");
	}
	public void ok() {
		driver.findElement(Submit).click();
	}

	
	
}
