package Day16;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {
    @Override
    public void onTestStart(ITestResult result) {
        System.out.println(">>> Test Started: " + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println(">>> Test PASSED: " + result.getName());
        // Thêm code chụp screenshot hoặc attach log vào Allure
//        gọi request để mark test case là pass
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println(">>> Test FAILED: " + result.getName());
        // Thêm code chụp screenshot hoặc attach log vào Allure
//        gọi request để mark test case là fail
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println(">>> Test SKIPPED: " + result.getName());

//        gọi request để mark test case là skip
    }

    @Override
    public void onStart(ITestContext context) {
        System.out.println(">>> Suite Started");
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println(">>> Suite Finished");
    }
}
