package com.PM.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignUpPage {
    WebDriver driver;

    public SignUpPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    private By nameField = By.name("name");
    private By emailField = By.name("email");
    private By organisationField = By.name("organisationName");
    private By passwordField = By.name("password");
    private By createAccountButton = By.xpath("//button[text()='Create Account']");

    // Actions
    public void enterName(String name) { driver.findElement(nameField).sendKeys(name); }
    public void enterEmail(String email) { driver.findElement(emailField).sendKeys(email); }
    public void enterOrganisation(String org) { driver.findElement(organisationField).sendKeys(org); }
    public void enterPassword(String password) { driver.findElement(passwordField).sendKeys(password); }
    public void clickCreateAccount() { driver.findElement(createAccountButton).click(); }
	public String getAppTitle() {
		return driver.getTitle();
		}
	
	public String getAppUrl() {
		return driver.getCurrentUrl();
	}
	 public String getFieldError(String fieldName) {
	        String errorMsg = "";
	        switch (fieldName.toLowerCase()) {
	            case "email":
	                errorMsg = driver.findElement(By.name("email")).getAttribute("Invalid email address");
	                break;
	            case "password":
	                errorMsg = driver.findElement(By.name("password")).getAttribute("Password must be at least 6 characters long");
	                break;
	        }
	        return errorMsg;
	    }
	
}

