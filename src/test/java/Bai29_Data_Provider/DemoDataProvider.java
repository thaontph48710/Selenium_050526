package Bai29_Data_Provider;

import common.BaseTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;
import pages.TaskPage;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DemoDataProvider extends BaseTest {


    @Test(dataProvider = "loginData", dataProviderClass = DataProviderFactory.class)
    public void testLogin(String email, int password) {
        System.out.println("Email: " + email + ", Password: " + password);
    }


    @Test(dataProvider = "loginData1", dataProviderClass = DataProviderFactory.class)
    public void testLogin1(String email, int password) {
        System.out.println("Email: " + email + ", Password: " + password);
        LoginPage loginPage = new LoginPage();
        loginPage.navigateToCRM();
        loginPage.verifyHeaderLogin();
        loginPage.loginCRM(email, String.valueOf(password));
//        loginPage.verifyLoginSuccess();
    }

    @Test (dataProvider = "AndNewTaskData", dataProviderClass = DataProviderFactory.class)
    public void testAddTaskAndCheckNewTask( String taskName, String hourlyRate, String startDate, String dueDate, String priority, String repeatEvery,
                                            String relatedTo, String typeRelatedTo, String assignee, String follower, String description, String tag, int flag) throws InterruptedException {
        LoginPage loginPage;
        DashboardPage dashboardPage;
        TaskPage taskPage;
        loginPage = new LoginPage();
        dashboardPage = loginPage.loginCRM();
        taskPage = dashboardPage.clickMenuTask();

//        subject = "HaNgocThao" + new SimpleDateFormat("_ddMMyyyy_HHmmss").format(new Date());

        taskPage.clickButtonNewTask();
        taskPage.addNewTask(taskName, hourlyRate, startDate, dueDate, priority, repeatEvery, relatedTo, typeRelatedTo, assignee, follower, description, tag, flag);
        taskPage.clickSave();
        taskPage.clickCloseProffile();
        taskPage.searchTaskNewAdd(taskName);
        taskPage.clickEditButton(taskName);
        taskPage.verifyNewTask(taskName, hourlyRate, startDate, dueDate, priority, repeatEvery, relatedTo, typeRelatedTo, assignee, follower, tag, flag);
    }
}