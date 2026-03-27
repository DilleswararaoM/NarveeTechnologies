package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddChequeObj {
    private WebDriver driver;
    private WebDriverWait wait;
    public AddChequeObj(WebDriver driver){
        this.driver=driver;
    }

    By chequeDeposit= By.xpath("//a[contains(text(),'Cheque deposit')]");
    By addBtn=By.cssSelector("span.add-icon");
    By searchBox=By.cssSelector("input.search-input");
    By selectLoan=By.cssSelector("div.dropdown-wrapper");
    By chequeNumber=By.cssSelector("input#chequeNumber");
    By postingDate=By.cssSelector("input#postingDate");
    By Amount=By.cssSelector("input#amount");
    By remarks =By.cssSelector("input#remarks");
    By cancelBtn=By.cssSelector("button.btn.btn-cancel");
    By submitBtn=By.cssSelector("button.custom-btn.btn-submit");

    public void getChequeDeposit(){
        driver.findElement(chequeDeposit).click();
    }
    public void getAddBtn(){
        driver.findElement(addBtn).click();
     }
     public void getSearchBox(){
        driver.findElement(searchBox).click();
     }
     public void getSelectLoan(String loanNumber){
        WebElement sln=driver.findElement(selectLoan);
        sln.sendKeys(loanNumber);
     }
     public void getChequeNumber(String cNumber){
        WebElement cn=driver.findElement(chequeNumber);
        cn.sendKeys(cNumber);
     }
     public void getPostingDate(String year,String month,String day){
        WebElement d=driver.findElement(postingDate);
        d.sendKeys(year,month,day);
     }
     public void getAmount(String amount){
        WebElement a=driver.findElement(Amount);
        a.sendKeys(amount);
     }
     public void getRemarks(String rmk){
        WebElement r=driver.findElement(remarks);
        r.sendKeys(rmk);
     }
     public void clickCancelBtn(){
        WebElement cnls=driver.findElement(cancelBtn);
        cnls.click();
     }
     public void clickSubmitBtn(){
       WebElement sub=driver.findElement(submitBtn);
       sub.click();
     }
}
