package Utils;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.common.base.Function;

public class UtilClass {

	WebDriver driver;
	public UtilClass(WebDriver driver) {
		this.driver=driver;
	}
	
	public void takeScreenShot(String name) throws IOException {
		//take screenshot every time and store it with different names
		//hear we are using the date format to different ss
		String date=new SimpleDateFormat("dd-MM-yyyy_HH.mm.ss").format(new Date());
		String filename=name+"_"+date+".png";
		String folderPath="";
		String filePath=folderPath+filename;
		File folder=new File(folderPath);
		
		
		if(!folder.exists()) {
			folder.mkdir();
		}
		
		
		TakesScreenshot ts=(TakesScreenshot)driver;
		File screenshot = ts.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(screenshot, new File(filePath));
	}
    public void screenshotsOfFullPage(){

    }
	public void ScreenShotForFails(io.cucumber.java.Scenario scenario) throws IOException, ClassCastException {
		String scenarioName =scenario.getName().replaceAll("\\s","_");
		//String timestamp=String.valueOf(System.currentTimeMillis());

        String timestamp=new SimpleDateFormat("dd-MM-yyyy_HH.mm.ss").format(new Date());
		String filename= scenarioName +"_"+timestamp+".png";
		String filepath="./target/screenshots/"+filename;

		TakesScreenshot ts=(TakesScreenshot)driver;
		
		File source = ts.getScreenshotAs(OutputType.FILE);
		File destination=new File(filepath);
		FileHandler.copy(source, destination);
		//FileUtils.copyFile(filename, new File(filepath));
	}
	public void alerts() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 3);
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            alert.accept();
        } catch (TimeoutException e) {
            throw new RuntimeException(e);
        }
    }



	public WebElement waitforelement(By locator, int timeout, int polling) {
		FluentWait<WebDriver> wait = new FluentWait<>(driver)
				.withTimeout(timeout, TimeUnit.SECONDS)
				.pollingEvery(polling, TimeUnit.MILLISECONDS)
				.ignoring(NoSuchElementException.class);

		return wait.until(new Function<WebDriver, WebElement>() {
			public WebElement apply(WebDriver driver) {
				WebElement element = driver.findElement(locator);
				if (element.isDisplayed()) {
					return element;
				}
				return null;
			}
		});
	}
	
	public void elementvisibility(WebElement webelement) {
		WebDriverWait wait = new WebDriverWait(driver, 5);
		wait.until(ExpectedConditions.visibilityOf(webelement));
	}
	public void scrolltoElement(WebElement element) {
		Actions ac=new Actions(driver);
		ac.moveToElement(element);
	}
	
	//use this method to write drop down code
	public void dropdown(WebElement element, String visibleText) {
		Select select=new Select(element);
        select.selectByVisibleText(visibleText);

	}

    public void actionClass(){
        Actions action=new Actions(driver);

        action.sendKeys(Keys.ENTER).perform();
    }

    public void jse(){
        JavascriptExecutor js=(JavascriptExecutor)driver;
        js.executeScript("window.scrollBy(0,250)");
    }
    public void jsFullPage(){
        JavascriptExecutor js=(JavascriptExecutor)driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }



    public void scrollIntoView(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", element);
    }

    public void jsClick(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);
    }

    public void scrollAndClick(WebElement element) {
        scrollIntoView(element);
        element.click();
    }

    public void pagenation(){

    }
}
