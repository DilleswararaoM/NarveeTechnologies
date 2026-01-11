package PageObject;

import org.openqa.selenium.*;

public class Customer_callLogsObj {
    WebDriver driver;
    public Customer_callLogsObj(WebDriver driver) {
        this.driver = driver;
    }
    By addCalls= By.cssSelector("span.add-icon");
    By CClogs =By.xpath("//a[contains(text(),'Customer Call Log')]");
    By customerName=By.cssSelector("input#customerName");
    By agentName=By.xpath("//select[@formcontrolname='agentName']");
    By loanACNum=By.cssSelector("input#loanAccountNumber");
    By date=By.cssSelector("input#postingDate");
    By status=By.xpath("//select[@formcontrolname='status']");
    By feedback=By.cssSelector("textarea#feedBack");
    By cancel =By.xpath("//button[text()='Cancel']");
    By submitbtn=By.xpath("//button[text()=' Submit ']");

    public void getCustomerCallLogs(){
        driver.findElement(CClogs).click();
    }
    public void getAddCalls(){
        driver.findElement(addCalls).click();
    }
    public void setCustomerName(String CustomerName){
        driver.findElement(customerName).sendKeys(CustomerName);
    }
    public WebElement getAgentName(){
        return driver.findElement(agentName);
    }
    public void setLoanACNum(String LoanACNum){
        driver.findElement(loanACNum).sendKeys(LoanACNum);
    }
    public WebElement setStatus(){
        return driver.findElement(status);
    }
    public void setCancel(){
        driver.findElement(cancel).click();
    }
    public void setSubmit(){
        driver.findElement(submitbtn).click();
    }
    public void setDate(String Date){
        WebElement dd= driver.findElement(date);
        JavascriptExecutor js=(JavascriptExecutor)driver;
        js.executeScript(
                "arguments[0].value='2025-12-31'; arguments[0].dispatchEvent(new Event('change'));",
                dd, Date
        );
//        dd.click();
//        dd.clear();
//        dd.sendKeys(Date);
        dd.sendKeys(Keys.ENTER);
    }
    public void getFeedback(String feed){
        driver.findElement(feedback).sendKeys(feed);
    }
}
