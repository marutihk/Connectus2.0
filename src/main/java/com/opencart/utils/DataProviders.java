package com.opencart.utils;

import org.testng.annotations.DataProvider;

public class DataProviders {

	@DataProvider(name = "loginData")
	public Object[][] getLoginData() {

		String path = System.getProperty("user.dir") + "/src/test/resources/testdata/LoginData.xlsx";

		return ExcelUtils.getTestData(path, "TestData");
	}
}
