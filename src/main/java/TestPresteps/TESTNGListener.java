package TestPresteps;

import ResuuaableComponent.ExtentReport;
import ResuuaableComponent.ScreenShotUtility;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.IOException;

public class TESTNGListener extends BASE_TC implements ITestListener  {
    ExtentReports extent=ExtentReport.getExtentReportObject();
    ExtentTest test;
   ThreadLocal<ExtentTest> gettest=new ThreadLocal<>();
    WebDriver Driver;
    String SSPATH;
    @Override
    public void onTestStart(ITestResult result) {
         test=extent.createTest(result.getMethod().getMethodName());
        gettest.set(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ITestListener.super.onTestSuccess(result);
        gettest.get().log(Status.PASS, "Test case passed"+result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ITestListener.super.onTestFailure(result);
        gettest.get().fail(result.getThrowable());
        String TCNAME = result.getMethod().getMethodName();
        try {
//            Driver = (WebDriver)result.getTestClass().getRealClass().
//                    getField("driver").get(result.getInstance());
            Driver=BASE_TC.getDriver();
            SSPATH = ScreenShotUtility.takeSS(Driver, TCNAME);
        } catch (Exception e) {
           // e.printStackTrace();// ✅ DO NOT STOP EXECUTION
            System.out.println(e);
        }

        test.addScreenCaptureFromPath(SSPATH);
    }
    @Override
    public void onTestSkipped(ITestResult result) {
        ITestListener.super.onTestSkipped(result);
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
    }

    @Override
    public void onTestFailedWithTimeout(ITestResult result) {
        ITestListener.super.onTestFailedWithTimeout(result);
    }

    @Override
    public void onStart(ITestContext context) {
        ITestListener.super.onStart(context);
    }

    @Override
    public void onFinish(ITestContext context) {
        ITestListener.super.onFinish(context);
        extent.flush();
    }
}
