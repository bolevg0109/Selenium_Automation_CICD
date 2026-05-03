package TestPresteps;
import PageObjectMadel.LandingPage;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.*;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Driver;

import org.testng.annotations.Test;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

public class BASE_TC {

//    public WebDriver Driver;
   public LandingPage landingpage;
    public static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();
    public static ThreadLocal<LandingPage> tlLandingPage = new ThreadLocal<>();
    public WebDriver initliazeBrowser() throws IOException {
        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream("src/main/resources/PropertyValue.properties");
        prop.load(fis);

        String Browser= System.getProperty("Browser")!=null ? System.getProperty("Browser"):prop.getProperty("Browser");
                //prop.getProperty("Browser");
        if(Browser.contains("Chrome")){
            WebDriverManager.chromedriver().setup();
            ChromeOptions CO = new ChromeOptions();
            if(Browser.contains("headless")) {
                CO.addArguments("--headless=new","--window-size=1920,1080","--disable-dev-shm-usage");
                tlDriver.set(new ChromeDriver(CO));
                tlDriver.get().manage().window().setSize(new Dimension(1440,990));
            }
            else {
                tlDriver.set(new ChromeDriver(CO));
            }

        }
        else if(Browser.contains("Edge")){
            WebDriverManager.edgedriver().setup();
            tlDriver.set(new EdgeDriver());
        }
       // Driver=new ChromeDriver();
        getDriver().manage().window().maximize();
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        return getDriver();
    }
    public static WebDriver getDriver()
    {
        return tlDriver.get();
    }
//   @BeforeMethod
//    public LandingPage landApplication() throws IOException {
//       initliazeBrowser();
//         landingpage= new LandingPage(getDriver());
//        landingpage.goTo();
//        return landingpage;
//    }


    @BeforeMethod(alwaysRun = true)
    public void landApplication() throws IOException {
        initliazeBrowser();
        tlLandingPage.set(new LandingPage(getDriver()));
        getLandingPage().goTo();
    }

    public LandingPage getLandingPage() {
        return tlLandingPage.get();
    }
    @AfterMethod

    public void ClosingOFBrowser(){
        getDriver().quit();
        tlDriver.remove();
    }
    public List<HashMap<String, String>> getPurchasedTestData(String FilePath) throws IOException {
    String GetJsonToString= FileUtils.readFileToString
            (new File(FilePath),"UTF-8");

   // FileUtils.writeStringToFile(new File("src/main/resources/Text.text"),"Hi Vaishnavi","UTF-8");
        ObjectMapper mapper= new ObjectMapper();
        List<HashMap<String, String>>testdata=mapper.readValue(GetJsonToString, new TypeReference<List<HashMap<String, String>>>() {
        });
        return testdata;
    }




}
