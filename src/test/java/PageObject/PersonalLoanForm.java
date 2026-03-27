package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class PersonalLoanForm {
    WebDriver driver;

    public PersonalLoanForm(WebDriver driver) {
        this.driver = driver;
    }
    By personalLoanBtn=By.xpath("//div[@class='main-content']//div[@class='row'][2]//div[1]//div[1]//div/a");
    public void getPersonalLoanBtn(){
        driver.findElement(personalLoanBtn).click();
    }

    By employType = By.cssSelector("select#empemploymentType");
    By employSalary =By.cssSelector("input#empsalary");
    By yearsOfEmployment =By.cssSelector("input#empyearsinEmployment");
    By companyName=By.cssSelector("input#empcompanyName");
    By address=By.cssSelector("textarea#empcompanyAdrees");
    By pinCode =By.cssSelector("input#emppincode");
    By documentNumber=By.cssSelector("input#applicantAddressNumberProof");
    By issueDate =By.cssSelector("input#applicantAddressIssueDateProof");
    By bankStatement=By.cssSelector("input#bankStatement");

    By Aadhaar =By.cssSelector("input#aadharCard");
    By PANCard=By.cssSelector("input#panCard");
    By paySlip=By.cssSelector("input#payslip");
    By others=By.cssSelector("input#otherDocuments");
    By save=By.cssSelector("button.next-btn");

    public WebElement setEmployType(){
        return driver.findElement(employType);
    }
    public void setSalary(String salary){
        driver.findElement(employSalary).sendKeys(salary);
    }
    public void setYearsOfEmployment(String years){
        driver.findElement(yearsOfEmployment).sendKeys(years);
    }
    public void setCompanyName(String name){
        driver.findElement(companyName).sendKeys(name);
    }
    public void setAddress(String Address){
        driver.findElement(address).sendKeys(Address);
    }
    public void setPinCode(String pin){
        driver.findElement(pinCode).sendKeys(pin);
    }
    public void setDocumentNumber(String number){
        driver.findElement(documentNumber).sendKeys(number);
    }
    public void setIssueDate(String date){
        driver.findElement(issueDate).sendKeys(date);
    }
    
   
    public void setBankStatement(String statement){

       WebElement st= driver.findElement(bankStatement);


            JavascriptExecutor js = (JavascriptExecutor) driver;
            //js.executeScript("arguments[0].click();",st);
            js.executeScript("arguments[0].style.display='block';", st);
            st.sendKeys(statement);

    }
    public void setAadhaar(String aadhaar){
        WebElement st=driver.findElement(Aadhaar);
        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("arguments[0].style.display='block';", st);
        st.sendKeys(aadhaar);
    }
    public void setPANCard(String number){
        WebElement st= driver.findElement(PANCard);
        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("arguments[0].style.display='block';", st);

        st.sendKeys(number);
    }
    public void setPaySlip(String slips){
        WebElement st= driver.findElement(paySlip);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].style.display='block';", st);

        st.sendKeys(slips);
    }

    public void setOthers(String Doc) {
        WebElement st=driver.findElement(others);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].style.display='block';", st);
        st.sendKeys(Doc);
    }
    public WebElement getSaveAndContinue(){

        return driver.findElement(save);
    }

    //References module element locators
    By ReqLoanAmount=By.cssSelector("input#DloanAmount");
    By tenure=By.cssSelector("input#loanTenure");
    By repayableMode=By.cssSelector("select#repaymentMode");
    By fullName=By.cssSelector("input#fullName-0");
    By knownYears=By.cssSelector("input#knownForYears-0");
    By relation=By.cssSelector("select#relation-0");
    By mobileNo=By.cssSelector("input#mobile-0");
    By referralAddress1 =By.cssSelector("textarea#address1");
    By referralAddress2=By.cssSelector("textarea#address2");
    By previous=By.cssSelector("button.previous-btn");
    By submitBtn=By.cssSelector("button.btn.btn-success.submit-btn");


    public void setRequestLoanAmount(String amount){
        driver.findElement(ReqLoanAmount).sendKeys(amount);
    }
    public void setTenure(String year){
        driver.findElement(tenure).sendKeys(year);
    }
    public void setRepayableMode(String mode){
        driver.findElement(repayableMode).sendKeys(mode);
    }
    public void setFullName(String name){
        driver.findElement(fullName).sendKeys(name);
    }
    public void setKnownYears(String years){
        driver.findElement(knownYears).sendKeys(years);
    }
    public WebElement setRelation(){
        return driver.findElement(relation);
    }
    public void  setMobileNo(String number){
        driver.findElement(mobileNo).sendKeys(number);
    }
    public void setReferralAddress1(String address){
        driver.findElement(referralAddress1).sendKeys(address);
    }
    public void setReferralAddress2(String address){
        driver.findElement(referralAddress2).sendKeys(address);
    }
    public void clickPreviousButton(){
        driver.findElement(previous).click();
    }
    public void clickSubmitButton(){
        driver.findElement(submitBtn).click();
    }


// element of Your Application Reference ID to get the loan number
    By ReferenceID=By.tagName("strong");
    By goBack=By.cssSelector("a.go-back-link");
    public String getReferenceID(){
        return driver.findElement(ReferenceID).getText();
    }
    public void getGoBackButton(){
        driver.findElement(goBack).click();
    }

    By profileBtn=By.cssSelector("i.fas.fa-user.user-icon");
    By updateProfile=By.xpath("//ul[@aria-labelledby='userDropdown']/li/button[contains(text(),' Update Profile ')]");
    By logOut=By.xpath("//ul[@aria-labelledby='userDropdown']/li/button[contains(text(),' Logout ')]");

    public void profileButton(){
        driver.findElement(profileBtn).click();
    }
    public void  getUpdateProfileButton(){
        driver.findElement(updateProfile).click();
    }
    public void getLogOutButton(){
        driver.findElement(logOut).click();
    }

    //      //div[@class='section']//div[@class='row']//div[1]//div[1]//div[1]
    //      form-control d-flex align-items-center justify-content-between px-2

    By employerLogin=By.xpath("//a[contains(text(),'Login here')]");
    public void getEmployerLogin(){
        driver.findElement(employerLogin).click();
    }

    By loans=By.xpath("//a[contains(text(),'Loans')]");
    By loanAppNum=By.xpath("//tbody/tr[1]/td[2]");
    By errorMessage=By.cssSelector("[role='alert']");
    
    public WebElement getLoanAppNum(){
       return driver.findElement(loanAppNum);
    }
    public void getLoans(){
        driver.findElement(loans).click();
    }
    public String getErrorMessage(){
        return driver.findElement(errorMessage).getText();
    }
}
