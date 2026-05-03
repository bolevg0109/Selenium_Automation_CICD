package TestPresteps;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryLogic implements IRetryAnalyzer {
    int maxretry=1;
    int count=0;
    @Override
    public boolean retry(ITestResult iTestResult) {
        if(count<maxretry){
            count++;
            return true;
        }

        return false;
    }
}
