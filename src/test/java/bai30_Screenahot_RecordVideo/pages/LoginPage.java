package bai30_Screenahot_RecordVideo.pages;

import com.drivers.DriverManager;
import com.helpers.CaptureHelper;
import com.helpers.PropertiesHelper;
import com.keywors.WebUI;
import common.BasePage;
import org.openqa.selenium.By;
import org.testng.Assert;

public class LoginPage extends BasePage {



    private String url = "https://crm.anhtester.com/admin/authentication";

    private By headerLoginPage = By.xpath("//h1[normalize-space()='Login']");
    private By inputEmail = By.xpath("//input[@id='email']");
    private By inputPassword = By.xpath("//input[@id='password']");
    private By buttonLogin = By.xpath("//button[normalize-space()='Login']");
    private By checkboxRememberMe = By.xpath("//input[@id='remember']");
    private By linkForgotPassword = By.xpath("//a[normalize-space()='Forgot Password?']");
    private By errorMessageInvalidEmailOrPassword = By.xpath("//div[@id='alerts']/div[normalize-space()='Invalid email or password']");
    private By errorMessageEmailRequired = By.xpath("//div[text()='The Email Address field is required.' and contains(@class,'alert-danger')]");
    private By errorMessagePasswordRequired = By.xpath("//div[text()='The Password field is required.' and contains(@class,'alert-danger')]");

    public void navigateToCRM() {
        WebUI.openUrl(PropertiesHelper.getValue("url"));
        CaptureHelper.taskSreenShot("Navigate_to_CRM_1" );
    }

    public void verifyHeaderLogin() {
        Assert.assertTrue(WebUI.checkExistsElement(headerLoginPage), "The header Login is not display.");
    }

    public void enterEmail(String email) {
        WebUI.setTextElement(inputEmail, email);
        CaptureHelper.taskSreenShot("enterEmail2" );
    }

    public void enterPassword(String password) {
        WebUI.setTextElement(inputPassword, password);
        CaptureHelper.taskSreenShot("enterPass3" );
    }

    public void clickButtonLogin() {
        WebUI.clickElement(buttonLogin);
    }

    public void loginCRM(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickButtonLogin();
    }

    public DashboardPage loginCRM() throws InterruptedException {
        navigateToCRM();
        verifyHeaderLogin();
        enterEmail(PropertiesHelper.getValue("email"));
        enterPassword(PropertiesHelper.getValue("password"));
        clickButtonLogin();
        verifyLoginSuccess();
        return new DashboardPage();
    }

    public void verifyLoginSuccess() throws InterruptedException {
        CaptureHelper.taskSreenShot("verifyLoginSuccess_4" );
      WebUI.sleep(1);
        String actualCurrentURL = WebUI.getCurrentURL(DriverManager.getDriver());
        String expectedURL = "https://crm.anhtester.com/admin/";

        Assert.assertTrue((WebUI.checkExistsElement(menuDashboard) && actualCurrentURL.equals(expectedURL)),
                "Login failed!");
    }

    public void verifyLoginFailedWithEmailRequired() throws InterruptedException {
      WebUI.sleep(1);
        Assert.assertTrue(WebUI.checkExistsElement(errorMessageEmailRequired),
                "The email required error message is not displayed");
    }

    public void verifyLoginFailedWithPasswordRequired() throws InterruptedException {
      WebUI.sleep(1);
        Assert.assertTrue(WebUI.checkExistsElement(errorMessagePasswordRequired),
                "The password required error message is not displayed.");
    }

    public void verifyLoginFailedWithEmailInvalid() throws InterruptedException {
      WebUI.sleep(1);
        Assert.assertTrue(WebUI.checkExistsElement(errorMessageInvalidEmailOrPassword),
                "The invalid email error message is not displayed.");
    }

    public void verifyLoginFailedWithPasswordInvalid() throws InterruptedException {
      WebUI.sleep(1);
        Assert.assertTrue(WebUI.checkExistsElement(errorMessageInvalidEmailOrPassword),
                "The invalid password error message is not displayed.");
    }


}
