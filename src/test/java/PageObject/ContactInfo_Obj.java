package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//pre sale module
public class ContactInfo_Obj {
    WebDriver driver;
    public ContactInfo_Obj(WebDriver driver){
        this.driver=driver;
    }

    By contactInfoBtn= By.xpath("//h6[contains(text(),'Contact Information Update')]");
    By phoneNumber=By.cssSelector("input#mobileNumber");
    By email=By.cssSelector("input.form-control.ng-untouched.ng-pristine.ng-valid");
    By cancel=By.cssSelector("//button[contains(text(),'Cancel')]");
    By save=By.xpath("//button[contains(text(),' Submit ')]");


}
