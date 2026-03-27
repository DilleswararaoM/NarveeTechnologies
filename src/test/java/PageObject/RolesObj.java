package PageObject;

    import org.openqa.selenium.By;
    import org.openqa.selenium.WebDriver;

public class RolesObj {
    WebDriver driver;
    public RolesObj(WebDriver driver) {
        this.driver = driver;
    }
    By role= By.xpath("//a[contains(text(),'Roles')]");
    By add= By.cssSelector("span.add-icon");
    By search= By.cssSelector("input.search-input");
    By rolename=By.xpath("//input[@formcontrolname='rolename']");
    By description=By.xpath("//textarea[@formcontrolname='description']");
    By cancel=By.xpath("//button[contains(text(),'Cancel')]");
    By createbtn=By.xpath("//span[contains(text(),'Create')]");
    By clickableRole=By.cssSelector("tr td.clickable-cell");
    By editbtn=By.xpath("//h6[text()='Edit']");
    By updatebtn=By.xpath("//span[contains(text(),'Update')]");
    By deletebtn=By.xpath("//h6[contains(text(),'Delete')]");

//Login page
    By id=By.cssSelector("input#email");
    By LoginButton=By.cssSelector("button.btn.btn-primary");
    By verifyOtp=By.xpath("//button[contains(text(),'Verify OTP')]");

    By resultName=By.xpath("tr td.clickable-cell");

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

    public void getRole() {
         driver.findElement(role).click();
    }
    public void getAdd() {
        driver.findElement(add).click();
    }
    public void getSearch(String name) {
        driver.findElement(search).sendKeys(name);
    }

    public void getRolename(String Rolename) {
        driver.findElement(rolename).sendKeys(Rolename);
    }
    public void getDescription(String Description) {
        driver.findElement(description).sendKeys(Description);
    }
    public void getCancel() {
        driver.findElement(cancel).click();
    }
    public void getCreate() {
        driver.findElement(createbtn).click();
    }
    public void getClickableRole() {
        driver.findElement(clickableRole).click();
    }
    public void getEdit() {
        driver.findElement(editbtn).click();
    }
    public void getUpdate() {
        driver.findElement(updatebtn).click();
    }
    public void getDeletebtn() { driver.findElement(deletebtn).click();}
    public void getResultName() {
        driver.findElement(resultName).click();
    }

}
