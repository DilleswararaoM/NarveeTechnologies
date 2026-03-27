package PageObject;

import org.openqa.selenium.*;

public class Physical_Verification {
    WebDriver driver;
    public Physical_Verification(WebDriver driver) {
        this.driver = driver;
    }
    By physicalVerificationBtn= By.xpath("//a[contains(text(),'Physical Verification')]");
    By searchBtn=By.xpath("//input[@placeholder='Search By Name Or Loan Number']");
    By dopdown =By.cssSelector("div.dropdown-item");

    By upLoadDocBtn=By.xpath("//button[contains(text(),' Upload Documents')]");

    By fileuplaod =By.cssSelector(("input#documentUpload"));
    By uploadBtn=By.cssSelector("button.btn.btn-custom-upload.mt-3");
    By acceptBtn=By.xpath("//label[normalize-space(text())='Accept']/..//input");
    By rejectBtn=By.xpath("//label[normalize-space(text())='Reject']/..//input\"");

    public void clickOnPhysicalVerificationBtn() {
        driver.findElement(physicalVerificationBtn).click();
    }
    public void clickOnSearchBtn(String id) {
        driver.findElement(searchBtn).sendKeys(id);
    }
    public void dropdownItem(String id) {
        driver.findElement(dopdown).click();
    }
    public void clickOnUploadBtn() {
        try {
            if(driver.findElement(upLoadDocBtn).isEnabled()) {
                driver.findElement(upLoadDocBtn).click();
            }
        } catch (ElementClickInterceptedException e) {
            System.out.println("Element not interactable: " + e.getMessage());
        }
    }
    public void uploadFile(String fileName) {
        driver.findElement(fileuplaod).sendKeys(fileName);
    }
    public void submitUpload(){
        driver.findElement(uploadBtn).click();
    }
    public void clickOnAcceptBtn() {
        driver.findElement(acceptBtn).click();
    }
    public void clickOnRejectBtn() {
        driver.findElement(rejectBtn).click();
    }
}
