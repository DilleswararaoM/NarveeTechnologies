package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class EditNBFCObj {

    WebDriver driver;
    public EditNBFCObj(WebDriver driver){
        this.driver=driver;
    }

    By Edit=By.xpath("//td/i[1]");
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


    //Delete company
    By deleteBtn=By.xpath("//td/i[2]");
    By noBtn=By.xpath("//button[contains(text(),'No')]");
    By yesBtn=By.xpath("//button[contains(text(),'Yes')]");
    public void getDelete(){
        driver.findElement(deleteBtn).click();
    }
    public void getNo(){
        driver.findElement(noBtn).click();
    }
    public void getYes(){
        driver.findElement(yesBtn).click();
    }

    By createdName=By.xpath("//tr[1]/td[2]");
    public WebElement name(){
        return driver.findElement(createdName);
    }

    public void searchNBFC(String searchText){
        driver.findElement(searchBox).sendKeys(searchText);

    }


    public void getEdit(){
        driver.findElement(Edit).click();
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
    public void clickCancle(){
        driver.findElement(cancelBtn).click();
    }
    public void clickSubmit(){
        driver.findElement(submitBtn).click();
    }
    
    public boolean isCompanyDeleted(){
        try {
            driver.findElement(createdName);
            return true; // Company still exists
        } catch (org.openqa.selenium.NoSuchElementException e) {
            return false; // Company not found - successfully deleted
        }
    }
}
