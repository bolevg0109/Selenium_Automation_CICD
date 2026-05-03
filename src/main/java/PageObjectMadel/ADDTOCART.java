package PageObjectMadel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ADDTOCART {

    public static void main(String arg[]) {
        WebDriver driver= new ChromeDriver();
        WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
        List<WebElement> productlist1=wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//div[@class='product']"))));

        driver.navigate().refresh();

        for(WebElement w:productlist1){
//            wait.until(ExpectedConditions.invisibilityOf(w));
            if(w.findElement(By.xpath(".//h4")).getText().contains("Tomato")){

                w.findElement(By.xpath(".//div[@class='product-action']")).click();
            }
        }

    }
}
