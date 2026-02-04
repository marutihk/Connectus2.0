package com.opencart.pages;

import com.opencart.factory.DriverFactory;
import com.opencart.utils.WaitUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	private WebDriver driver;
	Actions ac;
	Actions ac2;
	

	public LoginPage() {
		this.driver = DriverFactory.getDriver();
		PageFactory.initElements(driver, this);
	}

	// Locators
	@FindBy(id = "email_id")
	private WebElement emailInput;

	@FindBy(id = "password")
	private WebElement passwordInput;

	@FindBy(xpath = "//button[@atl='signin']")
	private WebElement loginButton;

	@FindBy(xpath = "//a[@id='react-aria5903037560-:r0:']/child::img")
	private WebElement btn_view;

	@FindBy(xpath = "//a[@id='react-aria5903037560-:r0:']/child::img")
	private WebElement btn_logout;

	// Actions
	public void enterEmail(String email) {
		WaitUtils.sendKeys(emailInput, email);
	}

	public void enterPassword(String password) {
		WaitUtils.sendKeys(passwordInput, password);
	}

	public void clickLogin() {
		WaitUtils.click(loginButton);
	}

	public void viewBtn() {
		Actions ac = new Actions(driver);
		ac.moveToElement(btn_view).click();

	}

	public void btn_logout() {
		 ac2 = new Actions(driver);
		ac2.moveToElement(btn_logout).click();
	}

}
