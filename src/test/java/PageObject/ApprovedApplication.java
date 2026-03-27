package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ApprovedApplication {

    WebDriver driver;
    public ApprovedApplication(WebDriver driver) {
        this.driver = driver;
    }

    By approvedModule= By.xpath("//a[contains(text(),'Approved')]");
    By search=By.xpath("//input[@class='search-input']");
    By loanSanctionBtn=By.xpath("//tbody/tr[1]//i[@class='fas fa-pen-fancy']");
    By loanACNo=By.xpath("//input[@formcontrolname='loanAccountNumber']");
    By amountSanctioned=By.xpath("//input[@formcontrolname='amountSanctioned']");
    By docCharges=By.xpath("//input[@formcontrolname='documentCharge']");
    By interestType =By.xpath("//select[@formcontrolname='interestType']");
    By rateOfInterest=By.xpath("//input[@formcontrolname='rateOfInterest']");
    By numberOfEMIs=By.xpath("//input[@formcontrolname='numberOfEmis']");
    By startDate=By.xpath("//input[@formcontrolname='emiStartDate']");
    By processingCharges=By.xpath("//input[@formcontrolname='processingCharge']");
    By repayment=By.xpath("//select[@formcontrolname='repaymentMode']");
    By cancelBtn=By.xpath("//button[@class='btn btn-secondary custom-btn me-2']");
    By submitBtn=By.xpath("//button[@class='btn btn-primary custom-btn']");

}
