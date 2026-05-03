package ResuuaableComponent;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReport {
    public static ExtentReports getExtentReportObject(){
        String path= System.getProperty("user.dir")+"/src/test/java/TESTREPORT/index.html";
        ExtentSparkReporter reporter= new ExtentSparkReporter(path);
        reporter.config().setReportName("First Automation Report");
        reporter.config().setDocumentTitle("ADFT Automation cases");
        ExtentReports extent =new ExtentReports();
        extent.attachReporter(reporter);
        return extent;

    }

}
