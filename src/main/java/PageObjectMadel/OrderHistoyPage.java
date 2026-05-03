package PageObjectMadel;

import ResuuaableComponent.ReUSABLEComponents;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class OrderHistoyPage extends ReUSABLEComponents {
    public WebDriver Driver;
    public OrderHistoyPage(WebDriver driver){
        super(driver);
        this.Driver= driver;
        PageFactory.initElements(driver,this);
    }
    /// /webelement

    @FindBy(xpath="//tr/td[2]")
    List<WebElement>OrderItem;
//actions method

public Boolean OrderValidation(String Product){
    Boolean result =OrderItem.stream().anyMatch(s->s.getText().equalsIgnoreCase(Product));
    OrderItem.stream().map(s->s.findElement(By.xpath("following-sibling::td[1]"))).
            limit(1).forEach(s->System.out.println(s.getText()));
    return result;
}



}
