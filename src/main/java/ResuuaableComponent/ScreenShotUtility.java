package ResuuaableComponent;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.sql.Driver;


public class ScreenShotUtility  {

    public static String takeSS(WebDriver Driver,String TCNAME) throws IOException {
        String path=System.getProperty("user.dir")+"/src/test/java/TestResult/TCNAME.png";
        TakesScreenshot TS= (TakesScreenshot)Driver;
        File SRC=TS.getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(SRC,new File(path));
        return path;
    }
}
