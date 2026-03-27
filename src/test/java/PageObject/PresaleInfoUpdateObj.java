package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class PresaleInfoUpdateObj{
    WebDriver driver;
    public PresaleInfoUpdateObj(WebDriver driver){
        this.driver=driver;
    }


    By Search=By.cssSelector("input.search-input");
    By personaInfoButton= By.xpath("//h6[contains(text(),'Personal Information Update')]");
    By account=By.cssSelector("td.clickable-cell");
    By firstName=By.cssSelector("input#firstname");
    By lastName=By.xpath("//input[@formcontrolname='lastname']");
    By male=By.xpath("//input[@value=\"Male\"]");
    By female=By.xpath("//input[@value=\"Female\"]");
    By dob=By.cssSelector("input#dob");
    By relationship=By.cssSelector("input#fathersOrSpousesName");
    By qualification=By.cssSelector("select#highestQualification");
    By aadhaarnumber =By.cssSelector("input#adhaarNumber");
    By cancelBtn=By.xpath("//button[contains(text(),'Cancel')]");
    By submit=  By.xpath("//button[contains(text(),'Submit')]");

    public void getSearch(String username){
       // driver.findElement(Search).clear();
        driver.findElement(Search).sendKeys(username);
    }
    public void getPersonaInfoButton(){
        driver.findElement(personaInfoButton).click();
    }
    public void getAccount(){
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        driver.findElement(account).click();
    }
    public void setFirstName(String name){

        WebElement fn=driver.findElement(firstName);
        fn.clear();
        fn.sendKeys(name);
    }
    public void setLastName(String surname){

        WebElement ln=driver.findElement(lastName);
        ln.clear();
        ln.sendKeys(surname);
    }
    public void setMale(){
        driver.findElement(male).click();
    }
    public void setFemale(){
        driver.findElement(female).click();
    }
    public void setDob(String DOB){
        driver.findElement(dob).sendKeys(DOB);
    }
    public void setRelationship(String relation){
        WebElement rel=driver.findElement(relationship);
        rel.clear();
        rel.sendKeys(relation);
    }
    public void setAadhaarNumber(String aadhaarNumber){
        WebElement ad=driver.findElement(aadhaarnumber);
        ad.clear();
        ad.sendKeys(aadhaarNumber);
    }
    public void clickCancelBtn(){
        driver.findElement(cancelBtn).click();
    }
    public WebElement clickSubmitBtn(){
       return driver.findElement(submit);

    }
    public WebElement getQualification(){

        return driver.findElement(qualification);
    }

}
