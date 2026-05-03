package PageObjectMadel;

import ResuuaableComponent.ReUSABLEComponents;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.io.IOException;

public class OrderConfirmation extends ReUSABLEComponents {
    public WebDriver Driver;
    public OrderConfirmation(WebDriver driver){
        super(driver);
        this.Driver= driver;
        PageFactory.initElements(driver,this);
    }
    /// /webelement
    @FindBy(xpath="//h1")
    WebElement OrderMessage;
    public String GetOrderConfirmation() throws IOException {
        getPOT();
        return OrderMessage.getText().toLowerCase();
    }


}
