package Bai29_Data_Provider;

import common.BaseTest;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;
import pages.TaskPage;

public class DemoDataProviderFromExcel extends BaseTest {


    @Test(dataProvider = "data_provider_login_excel", dataProviderClass = DataProviderFactory.class)
    public void testLoginCRM_FromExcel(String email, String password) {
        System.out.println("Email: " + email + ", Password: " + password);
        LoginPage loginPage = new LoginPage();
        loginPage.navigateToCRM();
        loginPage.verifyHeaderLogin();
        loginPage.loginCRM(email, String.valueOf(password));
    }


}