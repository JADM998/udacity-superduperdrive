package com.udacity.jwdnd.course1.cloudstorage.pages;

import java.util.Objects;
import java.util.Optional;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.udacity.jwdnd.course1.cloudstorage.utils.PageGenerationUtils;
import com.udacity.jwdnd.course1.cloudstorage.utils.WebElementUtils;

public class LoginPage{

    @FindBy(id = "inputUsername")
    private WebElement usernameField;

    @FindBy(id = "inputPassword")
    private WebElement passwordField;

    @FindBy(id = "login-button")
    private WebElement loginButton;

    @FindBy(id = "signup-link")
    private WebElement signupAnchor;

    @FindBy(id = "success-msg")
    private WebElement successMessage;
    @FindBy(id = "invalid-username-alert")
    private WebElement invalidUsernameAlert;
    @FindBy(id = "logout-alert")
    private WebElement logoutAlert;

    private final WebDriver webDriver;

    public LoginPage(WebDriver webDriver){
        super();
        PageFactory.initElements(webDriver, this);
        this.webDriver = webDriver;
    }

    public Optional<HomePage> login(String username, String password){
        this.usernameField.sendKeys(username);
        this.passwordField.sendKeys(password);
        this.loginButton.click();

        var homePageBody = PageGenerationUtils.waitForPageElement(webDriver, "home-body");

        return homePageBody.isEmpty()
            ? Optional.empty()
            : Optional.of(new HomePage(webDriver));
    }

    public Optional<SignupPage> goToSignup(){
        signupAnchor.click();
        var signupBody = PageGenerationUtils.waitForPageElement(webDriver, "signup-body");

        return signupBody.isEmpty()
            ? Optional.empty()
            : Optional.of(new SignupPage(webDriver));
    }

    public boolean isSuccessfulSignup(){
        return WebElementUtils.isPresent(successMessage);
    }
    public boolean isInvalidUsername(){
        return WebElementUtils.isPresent(invalidUsernameAlert);
    }
    public boolean hasBeenLoggedOut(){
        return WebElementUtils.isPresent(logoutAlert);
    }


}
