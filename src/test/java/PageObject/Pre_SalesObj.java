package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Pre_SalesObj {

	WebDriver driver;
	public Pre_SalesObj(WebDriver driver) {
		this.driver=driver;
	}

	////a[@xpath='1']/i
	///html[1]/body[1]/app-root[1]/app-top-navbar[1]/nav[1]/div[1]/div[1]/ul[1]/li[4]/a[1]
    By Pre_sale=By.xpath("/html[1]/body[1]/app-root[1]/app-top-navbar[1]/nav[1]/div[1]/div[1]/ul[1]/li[4]/a[1]");
	By Add=By.cssSelector("i.fas.fa-plus");
    By Search=By.cssSelector("input.search-input");

    //Elements in add pre sale
	By FirstName=By.cssSelector("input#firstname");
    By LastName=By.cssSelector("input#lastname");
    By Email=By.cssSelector("input#email");
    By Mobile=By.cssSelector("input#mobile");
    By Location=By.cssSelector("input#location");
    By LoanRequired=By.cssSelector("input#loanRequired");
    By Occupation=By.cssSelector("input#occupation");
    By Cancel =By.xpath("//button[text()='Cancel']");
    By Submit=By.xpath("//button[text()='Submit']");
    By Close=By.cssSelector("button.btn-close");
    By result=By.cssSelector("td.clickable-cell");

//

//login
    By id=By.cssSelector("input#email");
    By LoginButton=By.cssSelector("button.btn.btn-primary");
    By verifyOtp=By.xpath("//button[contains(text(),'Verify OTP')]");



    public void pre_sale(){
        driver.findElement(Pre_sale).click();
    }
    public void addButton(){
        driver.findElement(Add).click();
    }
    public void searchBox(String text){
        driver.findElement(Search).sendKeys(text);
    }
    public void firstName(String firstname){
        driver.findElement(FirstName).sendKeys(firstname);
    }
    public void lastName(String lastname){
        driver.findElement(LastName).sendKeys(lastname);
    }
    public void email(String mail){

        driver.findElement(Email).sendKeys(mail);
    }
    public void mobile(String Phone){
        driver.findElement(Mobile).sendKeys(Phone);
    }
    public void location(String address){
        driver.findElement(Location).sendKeys(address);
    }
    public void loanRequired(String amount){
        driver.findElement(LoanRequired).sendKeys(amount+"");
    }
    public void occupation(String job){
        driver.findElement(Occupation).sendKeys(job);
    }
    public void cancel(){
        driver.findElement(Cancel).click();
    }
    public WebElement submit(){
    	
        WebElement sub = driver.findElement(Submit);

        return sub;
    }
    public void close(){
        driver.findElement(Close).click();
    }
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
