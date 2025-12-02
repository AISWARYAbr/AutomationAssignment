package com.PM.TestCases;

import org.testng.annotations.*;
import com.PM.Base.BaseClass;
import com.PM.pages.SignUpPage;
import org.testng.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class SignUpTest extends BaseClass {
    SignUpPage signup;
    WebDriverWait wait;

    @BeforeMethod
    public void setup() {
        initializeDriver();
        openURL("https://architect-testing.projectsmate.com/signup");
        signup = new SignUpPage(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
    }

    @Test(priority = 1)
    public void validSignUpTest() {
    	String uniqueEmail = "aiswarya" + System.currentTimeMillis() + "@example.com";

        signup.enterName("Aiswarya");
        signup.enterEmail(uniqueEmail);
        signup.enterOrganisation("MyOrg");
        signup.enterPassword("ValidPass123");
        signup.clickCreateAccount();
        wait.until(ExpectedConditions.urlContains("/subscription-plan"));
        String actUrl = signup.getAppUrl();
        String expUrl = "https://architect-testing.projectsmate.com/subscription-plan";
        Assert.assertEquals(actUrl, expUrl);
        System.out.println("Valid Sign Up executed with email: " + uniqueEmail + " | URL matched: " + actUrl);
    }

    @Test(priority = 2)
    public void invalidSignUpTest() {
        openURL("https://architect-testing.projectsmate.com/signup");
        signup.enterName(""); 
        signup.enterEmail("invalidemail");
        signup.enterOrganisation("");
        signup.enterPassword("123");
        signup.clickCreateAccount();
        String actUrl = signup.getAppUrl();
        String expUrl = "https://architect-testing.projectsmate.com/signup";
        Assert.assertEquals(actUrl, expUrl);
        System.out.println("Invalid Sign Up executed. User unable to sign in - Pass");
    }
    
    @Test(priority = 3)
    public void invalidEmailValidationTest() {
        openURL("https://architect-testing.projectsmate.com/signup");

        signup.enterName("Aiswarya");
        signup.enterEmail("abcd");
        signup.enterOrganisation("TestOrg");
        signup.enterPassword("ValidPass123");
        signup.clickCreateAccount();
        String errorText = driver.findElement(By.id("undefined-form-item-message")).getText();
        Assert.assertEquals(errorText, "Invalid email address");
        System.out.println("Invalid Email Validation: " + errorText);
    }
    

    @Test(priority = 4)
    public void shortPasswordValidationTest() {
        openURL("https://architect-testing.projectsmate.com/signup");

        signup.enterName("Aiswarya");
        signup.enterEmail("validemail@test.com");
        signup.enterOrganisation("TestOrg");
        signup.enterPassword("123");
        signup.clickCreateAccount();
        String errorText = driver.findElement(By.id("undefined-form-item-message")).getText();
        Assert.assertTrue(errorText.contains("Password must be at least 6 characters long"),"Password validation message not shown!");
        System.out.println("Password Validation: " + errorText);
    }


    @AfterMethod
    public void tearDown() {
        quitDriver();
    }
}
