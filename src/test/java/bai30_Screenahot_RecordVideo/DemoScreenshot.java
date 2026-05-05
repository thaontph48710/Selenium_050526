package bai30_Screenahot_RecordVideo;

import com.drivers.DriverManager;
import com.helpers.CaptureHelper;
import com.helpers.SystemHelper;
import com.keywors.WebUI;
import common.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;

public class DemoScreenshot extends BaseTest {
    @Test
    public void testTakeScreenshot(Method method) {
        WebUI.openUrl("https://anhtester.com");
        Assert.assertEquals(DriverManager.getDriver().getTitle(), "Anh Tester Automation Testing");
        WebUI.clickElement(By.xpath("//33a[@id = 'btn-login']"));

//        CaptureHelper.taskSreenShot(method.getName() + "_" + SystemHelper.getDateTimeNow());

    }
//    @AfterMethod
//    public void takeScreenshot(ITestResult result) {
//        if (ITestResult.FAILURE == result.getStatus()) {
//            CaptureHelper.taskSreenShot(result.getName()+ "_" + SystemHelper.getDateTimeNow());
//        }
//    }

}
