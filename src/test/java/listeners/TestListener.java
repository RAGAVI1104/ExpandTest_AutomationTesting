package listeners;

import base.BaseTest;
import com.aventstack.extentreports.*;
import org.testng.*;
import utilities.ExtentManager;
import utilities.ScreenshotUtils;

public class TestListener implements ITestListener {

    private ExtentReports extent = ExtentManager.getReportInstance();
    private ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest extentTest = extent.createTest(result.getMethod().getMethodName());
        test.set(extentTest);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.get().pass("Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        test.get().fail(result.getThrowable());

        try {
            BaseTest baseTest = (BaseTest) result.getInstance();
            String screenshotPath = ScreenshotUtils.takeScreenshot(
                    baseTest.driver,
                    result.getMethod().getMethodName()
            );

            test.get().addScreenCaptureFromPath(screenshotPath);

        } catch (Exception e) {
            test.get().warning("Screenshot not attached: " + e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        test.get().skip("Test Skipped");
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }
}