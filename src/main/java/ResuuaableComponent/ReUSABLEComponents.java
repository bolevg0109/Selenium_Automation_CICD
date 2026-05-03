package ResuuaableComponent;

import PageObjectMadel.OrderHistoyPage;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.JavascriptExecutor;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class ReUSABLEComponents {
    WebDriver Driver;
    public ReUSABLEComponents(WebDriver driver){

        this.Driver=driver;
        PageFactory.initElements(driver, this);
    }
    ///WebElement
    @FindBy(xpath="//button[@routerlink='/dashboard/cart']")
    WebElement CartHeaderElement;
    @FindBy(xpath="//button[contains(@routerlink,'myorders')]")
    WebElement orderButton;
/// WaitMethods
   public void WaitTillAllProductLoaded(By ByLocator){
       WebDriverWait w= new WebDriverWait(Driver, Duration.ofSeconds(10));
       w.until(ExpectedConditions.visibilityOfElementLocated(ByLocator));
   }
   public void WaitTillproductGotDissappear(By ByLocator) throws InterruptedException {

        WebDriverWait w= new WebDriverWait(Driver, Duration.ofSeconds(10));
        w.until(ExpectedConditions.invisibilityOfElementLocated(ByLocator));
   }
    public void WaitTillElementappear(WebElement element) throws InterruptedException {

        WebDriverWait w= new WebDriverWait(Driver, Duration.ofSeconds(10));
        w.until(ExpectedConditions.visibilityOf(element));
    }
   public void WaitTillElementisClickable(WebElement Element){
       WebDriverWait w= new WebDriverWait(Driver, Duration.ofSeconds(10));
       w.until(ExpectedConditions.elementToBeClickable(Element));
   };
   ////Header Methods
    public void CartHeader() {
        CartHeaderElement.click();
    }
 public void ScrollDown(){
     Driver.findElement(By.tagName("body")).sendKeys(Keys.PAGE_DOWN);
 }
    public OrderHistoyPage HeaderOrder(){
        orderButton.click();
        OrderHistoyPage orderHistoyPage= new OrderHistoyPage(Driver);
        return orderHistoyPage;
    }
    public void getPOT() throws IOException {
        TakesScreenshot ts= (TakesScreenshot)Driver;
       File src= ts.getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(src,new File("src/main/resources/TVD/POT.png"));
    }


}
