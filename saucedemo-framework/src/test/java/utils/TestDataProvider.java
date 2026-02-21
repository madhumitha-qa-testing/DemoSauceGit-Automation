package utils;

import org.testng.annotations.DataProvider;

public class TestDataProvider {

	@DataProvider(name = "logindata")
	public static Object[][] getLoginData() {
		
		return ExcelReader.getExcelData(
		        "testdata/LoginData.xlsx",
		        "login");
		
	}
}
