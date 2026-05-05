package bai30_Screenahot_RecordVideo;

import com.drivers.DriverManager;
import com.helpers.CaptureHelper;
import com.keywors.WebUI;
import common.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

import java.lang.reflect.Method;

public class DemoVideoReord extends BaseTest {
    @Test
    public void testVideoRecord(Method method) throws InterruptedException {
        CaptureHelper.startRecord(method.getName());
        LoginPage loginPage = new LoginPage();
        loginPage.navigateToCRM();
        loginPage.verifyHeaderLogin();
        loginPage.loginCRM("admin@example.com", "123456");
        loginPage.verifyLoginSuccess();
    }



}
