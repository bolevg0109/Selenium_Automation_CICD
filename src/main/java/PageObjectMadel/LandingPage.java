package PageObjectMadel;

import ResuuaableComponent.ReUSABLEComponents;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import static java.sql.DriverManager.getDriver;
import TestPresteps.BASE_TC;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LandingPage extends ReUSABLEComponents {
    public WebDriver Driver;
    public LandingPage(WebDriver driver){
        super(driver);
        this.Driver= driver;
        PageFactory.initElements(driver,this);
    }
    /// /webelement
    @FindBy(xpath="//input[@placeholder='email@example.com']")
    WebElement UserEmails;
    @FindBy(xpath="//input[@id='userPassword']")
    WebElement Password;
    @FindBy(xpath="//input[@id='login']")
    WebElement SubmitButton;
    @FindBy(css="div[aria-label*='Incorrect']")
    WebElement ErrorElement;
//actions method
    public ProductCateloguePage loginApplication(String UserID, String PASSWORDValue) throws InterruptedException {
        WaitTillElementappear(UserEmails);
        UserEmails.sendKeys(UserID);
        Password.sendKeys(PASSWORDValue);
        WaitTillElementappear(Password);
        WaitTillElementappear(SubmitButton);
        SubmitButton.click();
        ProductCateloguePage productCateloguePage= new ProductCateloguePage(Driver);

       return productCateloguePage;
        //create object for next page
    }
    public void goTo() {
        Driver.get("https://rahulshettyacademy.com/client");
    }
    public String CheckError(String Email, String wPassword) throws InterruptedException {
        System.out.printf("UserEmails"+UserEmails+"pass"+wPassword);
        WaitTillElementappear(UserEmails);
        UserEmails.sendKeys(Email);
        WaitTillElementappear(Password);
        Password.sendKeys(wPassword);
        WaitTillElementappear(SubmitButton);
        SubmitButton.click();
        WaitTillElementappear(ErrorElement);
        return ErrorElement.getText();
    }

}
