package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Add_NBFCObj {
    WebDriver driver;
    public Add_NBFCObj(WebDriver driver){
        this.driver=driver;
    }
    By NBFCBtn= By.xpath(" //a[contains(text(),'NBFC')] ");

    By addNBFCBtn= By.cssSelector("span.add-icon");
    By searchBox= By.cssSelector("input.search-input");
    By companyName= By.xpath("//input[@formcontrolname='nbfcName']");
    By regOffice=By.xpath("//input[@formcontrolname='regionalOffice']");
    By classification =By.xpath("//input[@formcontrolname='classification']");
    By corporateID=By.xpath("//input[@formcontrolname='corporateIdentificationNo']");
    By address=By.xpath("//textarea[@formcontrolname='address']");
    By email=By.xpath("//input[@formcontrolname='email']");
    By products=By.xpath("//input[@formcontrolname='products']");
    By partners =By.xpath("//input[@formcontrolname='partners']");
    By typeOfOrganization =By.xpath("//input[@formcontrolname='typeOfOrganization']");
    By layer=By.xpath("//select[@formcontrolname='layer']");
    By cancelBtn=By.xpath("//button[contains(text(),'Cancel')]");
    By submitBtn=By.xpath("//button[contains(text(),'Submit')]");

    By createdName=By.xpath("//tr[1]/td[2]");
    public WebElement name(){
        return driver.findElement(createdName);
    }

    public void getNBFCBtn(){
        driver.findElement(NBFCBtn).click();
    }
    public void searchNBFC(String searchText){
        driver.findElement(searchBox).sendKeys(searchText);

    }
    public void getAddNBFCBtn(){
        driver.findElement(addNBFCBtn).click();
    }
    public void getCompanyName(String Company){
        driver.findElement(companyName).sendKeys(Company);
    }
    public void getRegOffice(String RegOff){
        driver.findElement(regOffice).sendKeys(RegOff);
    }
    public void getClassification(String clf){
        driver.findElement(classification).sendKeys(clf);
    }
    public void getCorporateID(String ID){
        driver.findElement(corporateID).sendKeys(ID);
    }
    public void getAddress(String adrs){
        driver.findElement(address).sendKeys(adrs);
    }
    public void getEmail(String Email){
        driver.findElement(email).sendKeys(Email);
    }
    public void getProducts(String Products){
        driver.findElement(products).sendKeys(Products);
    }
    public void getPartners(String Partners){
        driver.findElement(partners).sendKeys(Partners);
    }
    public void getTypeOfOrganization(String TypeOfOrganization){
        driver.findElement(typeOfOrganization).sendKeys(TypeOfOrganization);
    }
    public WebElement getLayer(){
        return driver.findElement(layer);

    }
    public void getCancle(){
        driver.findElement(cancelBtn).click();
    }
    public void clickSubmit(){
        driver.findElement(submitBtn).click();
    }

//Login page elements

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
