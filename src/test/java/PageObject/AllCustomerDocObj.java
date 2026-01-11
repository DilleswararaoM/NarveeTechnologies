package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AllCustomerDocObj {
//pre sale
    WebDriver driver;
    public AllCustomerDocObj(WebDriver driver) {
        this.driver = driver;
    }
    By allcustomer= By.xpath("//h6[text()='all Customer Documents']");

    public void getAllCustomer(){
        driver.findElement(allcustomer).click();
    }
}
