package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ReceivablesObj {
    WebDriver driver;
    public ReceivablesObj(WebDriver driver){
        this.driver=driver;
    }

    By receivablesBtn= By.xpath("//a[contains(text(),' Receivables ')]");
    By loanSearchField = By.cssSelector("input.search-input.ng-pristine.ng-valid.ng-touched");
    By moreEMIDetailsBtn =By.cssSelector("button.btn.btn-link.more-details-btn");
    By paymentMethod=By.cssSelector("select#paymentMode");
    By receiveAmount=By.cssSelector("input#amountPaid");
    By taxNo=By.cssSelector("input#transactionId");
    By reciptDate=By.cssSelector("input#receiptDate");
    By chargesTypes=By.cssSelector("select#otherChargesType");
    By otherCharges=By.cssSelector("input#otherCharges");
    By discription=By.cssSelector("textarea#description");
    By submitBtn=By.xpath("//button[text()=' Submit ']");


    //login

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
// actual code
    
    public void getReceivablesBtn(){
        WebElement receive= driver.findElement(receivablesBtn);
        receive.click();
    }
    public void getLoanSearchField(String loanNumber) {
        WebElement sf=driver.findElement(loanSearchField);
        sf.sendKeys(loanNumber);

    }
    public void getMoreEMIDetailsBtn(){
       WebElement emidet=driver.findElement(moreEMIDetailsBtn);
       emidet.click();
    }
    public WebElement getPaymentMethod(){
        WebElement pm=driver.findElement(paymentMethod);

        return pm;
    }
    public void getReceiveAmount(String amount){
       WebElement rec=driver.findElement(receiveAmount);
       rec.sendKeys(amount);
    }
    public void getTaxNo(String tax){
        WebElement tn=driver.findElement(taxNo);
        tn.sendKeys(tax);
    }

    public void getReciptDate(String year,String month,String day){
        WebElement date=driver.findElement(reciptDate);
        date.click();
        date.sendKeys(year,month,day);
    }
    public void getChargesTypes(String arg){
        WebElement ct=driver.findElement(chargesTypes);
        ct.sendKeys(arg);

    }
    public void getOtherCharges(String arg){
        WebElement oc=driver.findElement(otherCharges);
        oc.sendKeys(arg);
    }
    public void getDiscription(String arg){
        WebElement disc=driver.findElement(discription);
        disc.sendKeys(arg);
    }
    public void clickSubmitBtn(){
        driver.findElement(submitBtn).click();
    }

}
