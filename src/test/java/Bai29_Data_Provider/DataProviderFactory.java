package Bai29_Data_Provider;

import com.helpers.ExcelHelper;
import com.helpers.SystemHelper;
import org.testng.annotations.DataProvider;

public class DataProviderFactory {
    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        return new Object[][]{
                {"admin@gmail.com", 3445},
                {"thuthao@gmail.com", 2223445}
        };
    }
    @DataProvider(name = "loginData1", parallel = true)
    public Object[][] getLoginData1() {
        return new Object[][]{
                {"admin@gmail.com", 3445},
                {"thuthao@gmail.com", 2223445}
        };
    }
    @DataProvider (name = "AndNewTaskData", parallel = true)
    public Object[][] getTaskData() {
        return new Object[][]{
                {"Task 1", "50", "2024-07-01", "2024-07-05", "High", "Week", "Lead", "Giang Chan", "Admin Anh Tester", "Admin Example", "Description for Task 1", "test", 1},
                {"Task 2", "60", "2024-07-01", "2024-07-05", "High", "Week", "Lead", "Giang Chan", "Admin Anh Tester", "Admin Example", "Description for Task 2", "test", 1},
                {"Task 3", "70", "2024-07-01", "2024-07-05", "High", "Week", "Lead", "Giang Chan", "Admin Anh Tester", "Admin Example", "Description for Task 3", "test", 1}

        };
    }
    @DataProvider(name = "data_provider_login_excel")
    public Object[][] data_provider_login_excel() {
        ExcelHelper excelHelper = new ExcelHelper();
        Object[][] data = excelHelper.getExcelData(SystemHelper.getCurrentDir() + "src/test/resources/testdata/DataLogin.xlsx", "Login_DataProvider");
        System.out.println("Login Data from Excel: " + data);
        return data;
    }
}
