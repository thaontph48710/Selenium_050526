package bai30_Screenahot_RecordVideo.testcase;

import bai30_Screenahot_RecordVideo.pages.DashboardPage;
import bai30_Screenahot_RecordVideo.pages.LoginPage;
import bai30_Screenahot_RecordVideo.pages.TaskPage;
import common.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LeadsPage;

public class DashboardTest extends BaseTest {
    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    private LeadsPage leadPage;
    private TaskPage taskPage;

    @Test
    public void testConvertedLeads() throws InterruptedException {
        loginPage = new LoginPage();
        dashboardPage = loginPage.loginCRM();
        dashboardPage.verifyDashboardPageDisplayed();

        String totalCustomerLeadOnDashboard = dashboardPage.getTotalConvertedLeads();

        leadPage = dashboardPage.clickMenuLead();

        leadPage.clickButtonLeadsSummary();

        Assert.assertEquals(totalCustomerLeadOnDashboard, leadPage.getTotalStatusCustomer() + " / " + leadPage.getTotalStatusLeads(),
                "Sai gia tri cua Converted Leads tren Dashboard va trong Leads Summary");
    }
}
