package PageObjectMadel;

import ResuuaableComponent.ReUSABLEComponents;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;
import TestPresteps.BASE_TC;

public class ProductCateloguePage extends ReUSABLEComponents {
    public WebDriver Driver;

    public ProductCateloguePage(WebDriver driver) {
        super(driver);
        this.Driver = driver;
        PageFactory.initElements(driver, this);
    }
    /// /webelement
    By ByLocator=By.cssSelector(".mb-3");
    By ToastLocator=By.cssSelector("#toast-container");
    By Spinner=By.cssSelector("ngx-spinner");
    @FindBy(css = ".mb-3")
    List<WebElement> productList;

    /// Actions
    public List<WebElement> GetProductList(){
        WaitTillAllProductLoaded(ByLocator);
        return productList;
    }
    public WebElement SelectProductByName(String Product){
        WebElement product=GetProductList().stream().filter(s->s.findElement
                (By.xpath(".//div/div/h5")).getText().equals(Product))
                .findFirst().orElse(null);
        return product;
    }

    public CheckOutPage AddProductTocart(String ProductName) throws InterruptedException {
        WebElement button = SelectProductByName(ProductName).findElement(By.xpath(".//button[contains(text(),'Add To Cart')]"));
        Actions A = new Actions(Driver);
        A.moveToElement(button).click().build().perform();


        WaitTillproductGotDissappear(Spinner);
        WaitTillAllProductLoaded(ToastLocator);
        CheckOutPage checkOutPage= new CheckOutPage(Driver);
        return checkOutPage;


    }

}