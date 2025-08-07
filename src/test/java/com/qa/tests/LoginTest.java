package com.qa.tests;

import com.qa.pages.LoginPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest extends BaseTest {


    /**
     * Test Case: Validate Login Button State When Input Fields Are Empty
     *
     * Expected: The login button should be disabled to prevent form submission
     * with empty credentials.
     *
     * Actual: Currently, the login button is enabled even when the fields are empty.
     * This is a bug and should be reported to be fixed.
     */
    @Test
    public void testLoginButtonDisabledWhenFieldsEmpty() {
        LoginPage lp = new LoginPage(driver);

        lp.userId.clear();
        lp.password.clear();
        Assert.assertFalse(lp.isLoginButtonEnabled(), "Login button should be disabled");
    }

    /***
     * Test Case: Validating invalid login details
     */
    @Test
    public void testInvalidLoginShowErrorMsg() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.enterUsername("arjun123@email.com");
        loginPage.enterPassword("arjun123");

        loginPage.clickLogin();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement errorMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//p[contains(text(),'Invalid Credentials')]")));

        Assert.assertTrue(errorMsg.isDisplayed(), "Invalid Credentials error not displayed");
    }


    /***
     * Test Case: Checking password toggle visibility
     */
    @Test
    public void testTogglePasswordVisibility() {
        LoginPage lp = new LoginPage(driver);

        lp.enterPassword("arjun123");

        lp.togglePasswordVisibility();
        String fieldType = lp.getPasswordFieldType();
        Assert.assertEquals(fieldType, "text", "Password should be visible after toggle");
    }

    /***
     * Test Case: Validating password masking/unmasking toggle
     */
    @Test
    public void testPasswordMaskedButton() {
        LoginPage lp = new LoginPage(driver);
        lp.enterPassword("arjun123");

        String typeBefore = lp.getPasswordFieldType();
        Assert.assertEquals(typeBefore, "password", "Password should be masked initially");
        lp.clickEyeIcon();

        String typeAfter = lp.getPasswordFieldType();
        Assert.assertEquals(typeAfter, "text", "Password should be visible after toggle");
    }

    /***
     * Test Case: Checking UI Behavior when Login details are empty
     */
    @Test
    public void testLoginWithEmptyFields_UIBehavior() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.userId.clear();
        loginPage.password.clear();

        loginPage.clickLogin();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement errorMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//p[contains(text(),'Invalid Credentials')]")));

        Assert.assertTrue(errorMsg.isDisplayed(), "Error message should be shown for empty login");

    }

    /***
     * Test Case: Validating the Page Elements presence in login page
     */
    @Test
    public void testLoginPageElementsPresence() {
        LoginPage loginPage = new LoginPage(driver);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        wait.until(ExpectedConditions.visibilityOf(loginPage.loginBtn));

        Assert.assertTrue(loginPage.logo.isDisplayed(), "Janitri logo/title not visible");
        Assert.assertTrue(loginPage.subtitle.isDisplayed(), "Subtitle not visible");
        Assert.assertTrue(loginPage.userId.isDisplayed(), "User ID input field not visible");
        Assert.assertTrue(loginPage.password.isDisplayed(), "Password field not visible");
        Assert.assertTrue(loginPage.eyeIcon.isDisplayed(), "Password eye icon not visible");
        Assert.assertTrue(loginPage.loginBtn.isDisplayed(), "Login button not visible");
    }
}
