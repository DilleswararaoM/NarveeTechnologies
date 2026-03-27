package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class AddressClassObj {

    WebDriver driver;
    public AddressClassObj(WebDriver driver) {
        this.driver = driver;
    }

    By  address1 = By.xpath("//h6[contains(text(),'Address Information Update')]");
    By currentAddress = By.xpath("//input[@formcontrolname='tempaddress']");
    By  city = By.xpath("//input[@formcontrolname='tempcity']");
    By state=By.cssSelector("input#tempstate");
    By location=By.xpath("//input[@formcontrolname='templocation']");
    By landmark=By.xpath("//input[@formcontrolname='templandmark']");
    By year=By.xpath("//input[@formcontrolname='tempyear']");
    By pin=By.xpath("//input[@formcontrolname='temppin']");
    By checkbox=By.xpath("//input[@formcontrolname='tempcheckbox']");

    By permaddress = By.xpath("//input[@formcontrolname='permanentAddress']");
    By permcity = By.xpath("//input[@formcontrolname='permanentCity']");
    By permstate=By.cssSelector("input#permanentState");
    By permlocation=By.xpath("//input[@formcontrolname='permanentLocation']");
    By permlandmark=By.xpath("//input[@formcontrolname='permanentLandmark']");
    By permyear=By.xpath("//input[@formcontrolname='permanentStayedOfYears']");
    By permpin=By.xpath("//input[@formcontrolname='permanentPincode']");

    public void getAddress(){
        driver.findElement(address1).click();
    }
    public void getCurrentAddress(String Address){
        driver.findElement(currentAddress).sendKeys(Address);
    }
    public void getCity(String City){
        driver.findElement(city).sendKeys(City);
    }
    public void getState(String State){

        WebElement element = driver.findElement(state);
        Select select=new Select(element);
        select.selectByVisibleText(State);

    }
    public void getLocation(String Location){
        driver.findElement(location).sendKeys(Location);
    }
    public void getLandmark(String Landmark){
        driver.findElement(landmark).sendKeys(Landmark);
    }
    public void getYear(int Year){
        //driver.findElement(year).sendKeys(Year);
    }
    public void getPin(double pincode){
        driver.findElement(pin).sendKeys(String.valueOf(pincode));
    }
    public void getCheckbox(){
        driver.findElement(checkbox).click();
    }
    public void getPermAddress(){
        driver.findElement(permaddress).click();
    }
    public void getPermcity(){
        driver.findElement(permcity).click();
    }
    public void getPermState(){
        driver.findElement(permstate).click();
    }
    public void getPermLocation(String Location){
        driver.findElement(permlocation).sendKeys(Location);
    }
    public void getPermlandmark(){
        driver.findElement(permlandmark).click();
    }
    public void getPermyear(){
        driver.findElement(permyear).click();
    }
    public void getPermpin(String pin){
        driver.findElement(permpin).sendKeys(pin);
    }

}
