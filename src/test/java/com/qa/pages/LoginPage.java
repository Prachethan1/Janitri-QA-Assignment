package com.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
    WebDriver driver;

    @FindBy(xpath = "//input[@id='formEmail']")
    public WebElement userId;

    @FindBy(xpath = "//input[@id='formPassword']")
    public WebElement password;

    @FindBy(xpath = "//button[@type='submit' and contains(@class, 'login-button')]")
    public WebElement loginBtn;

    @FindBy(xpath = "//img[@class='passowrd-visible']")
    public WebElement eyeIcon;

    @FindBy(xpath = "//img[@alt='Janitri Logo']")
    public WebElement logo;

    @FindBy(xpath = "//p[contains(@class,'sub-title')]")
    public WebElement subtitle;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }


    public boolean isLoginButtonEnabled() {
        return loginBtn.isEnabled();
    }

    public void enterUsername(String username) {
        userId.sendKeys(username);
    }

    public void enterPassword(String pwd) {
        password.sendKeys(pwd);
    }

    public void clickLogin() {
        loginBtn.click();
    }

    public void togglePasswordVisibility() {
        eyeIcon.click();
    }

    public String getPasswordFieldType() {
        return password.getAttribute("type");
    }

    public void clickEyeIcon() {
        eyeIcon.click();
    }
}