package PageObjectMadel;

import ResuuaableComponent.ReUSABLEComponents;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import TestPresteps.BASE_TC;

public class PaymentAndDelivery extends ReUSABLEComponents {
    public WebDriver Driver;
    public PaymentAndDelivery(WebDriver driver){
        super(driver);
        this.Driver= driver;
        PageFactory.initElements(driver,this);
    }
    /// /webelement
    @FindBy(xpath="//input[@placeholder='Select Country']")
    WebElement Addressbox;
    @FindBy(xpath="(//span[@class='ng-star-inserted'])[2]")
    WebElement actualAddress;
    @FindBy(xpath="//a[contains(text(),'Place Order ')]")
    WebElement PlaceOrderButton;
    //actions method
public void SelectAdrees(String Addresss){
    Addressbox.sendKeys(Addresss);
    WaitTillElementisClickable(actualAddress);
    actualAddress.click();
}
public OrderConfirmation SubmitOrder(){
    PlaceOrderButton.click();
   OrderConfirmation orderConfirmation=new OrderConfirmation(Driver);
   return orderConfirmation;
}

}
