package PageObject;

import java.io.FileNotFoundException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import Utils.TestSetup;
import Utils.UtilClass;

public class HRMObj {
	WebDriver driver;
	UtilClass utilClass;
	TestSetup testSetup;
	public HRMObj(WebDriver driver) {
		this.driver=driver;
		
	}

	By hrmelemen=By.xpath("//li[@class='nav-item']/a[contains(text(),'HRM')]");
	By Search_Name=By.cssSelector("input.search-input");
	By add=By.cssSelector("span.add-icon");
	By Name=By.cssSelector("input#name");
	By Email=By.cssSelector("input#email");
    By location=By.cssSelector("input#location");
	By Mobile=By.cssSelector("input#mobileNumber");
	By Password=By.xpath("//input[@type='password']");
	By Role=By.cssSelector("select[id='role']");
	By DropDown=By.cssSelector("div.position-relative select");
	By Submit=By.xpath("//span[contains(text(),'Submit')]");
	
	By searchedname=By.xpath("//tr[1]/td[@class='clickable-cell']");
	public By editbutton=By.xpath("//div[@class='record-card']/h6[contains(text(),'Edit')]");
	By deletebutton=By.xpath("//div[@class='record-card']/h6[contains(text(),'Delete')]");
	By conformation=By.xpath("//button[text()='Yes']");
	By update=By.xpath("//button/span[text()='Update']");

    By delUser=By.xpath("//tr/td[2]");
    public List<WebElement> getDelUser(){
        return driver.findElements(delUser);
    }
	
	
	
	public void hrmElement() throws InterruptedException {
		Thread.sleep(5000);
		WebElement hrm=driver.findElement(hrmelemen);
        if(hrm.isDisplayed())
                hrm.click();
	}
	
	
	public void Add() {
		driver.findElement(add).click();
	}
	public void Search_Name(String name) throws InterruptedException {
		 WebElement search = driver.findElement(Search_Name);
		 Thread.sleep(3000);
		//utilClass.elementvisibility(search);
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
    public void getLocation(String loc){
        driver.findElement(location).sendKeys(loc);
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
    //Name after search to CRUD
	public WebElement getName() {
		WebElement existingname = driver.findElement(searchedname);
		//String name=existingname.getText();
		return existingname;
	}
	
	public WebElement editButton() {
		return driver.findElement(editbutton);

	}
	
	public void deleteButton() {
		driver.findElement(deletebutton).click();
	}
	public void confirm() {
		driver.findElement(conformation).click();
	}
	public void updatebutton() {
		driver.findElement(update).click();
	}

}
