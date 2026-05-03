package PageObjectMadel;

import ResuuaableComponent.ReUSABLEComponents;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

import static java.sql.DriverManager.getDriver;

//import static main.java.TestPresteps.BASE_TC.getDriver;

public class CheckOutPage extends ReUSABLEComponents {
    public WebDriver Driver;
    public CheckOutPage(WebDriver driver){
        super(driver);
        this.Driver= driver;
        PageFactory.initElements(driver,this);
    }
    /////webelement
    @FindBy(xpath="//button[contains(text(),'Checkout')]")
    WebElement CheckoutButton;

    @FindBy(css=".cart")
    List<WebElement> cartList;
    /////actions method
    public List<WebElement> getallProductAddedinCart(){
        return cartList;
    }
    public Boolean CheckIfProductsPresntinCart(List<WebElement> cartList, String Product){
        Boolean result=cartList.stream().anyMatch(s->s.findElement(By.tagName("h3")).getText().equalsIgnoreCase(Product));
        return result;
    }
    public PaymentAndDelivery CheckOUT(){
        ScrollDown();
        WaitTillElementisClickable(CheckoutButton);
        CheckoutButton.click();
        PaymentAndDelivery paymentAndDelivery=new PaymentAndDelivery(Driver);
        return paymentAndDelivery;

    }




}
