package com.udacity.jwdnd.course1.cloudstorage;

import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import com.udacity.jwdnd.course1.cloudstorage.pages.LoginPage;
import com.udacity.jwdnd.course1.cloudstorage.utils.NameGenerator;
import com.udacity.jwdnd.course1.cloudstorage.utils.TestPageControlUtils;
import com.udacity.jwdnd.course1.cloudstorage.utils.PageGenerationUtils;

import io.github.bonigarcia.wdm.WebDriverManager;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class ApplicationLoginLogoutFlowTests {

    @LocalServerPort
    private int port;
    private static WebDriver driver;

    @BeforeAll
    public static void beforeAll() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
    }

    @AfterAll
    public static void afterAll() {
        driver.quit();
    }

    @BeforeEach
    public void beforeEach() {
        TestPageControlUtils.ensureLoginPage(driver, port);
    }

    @Test
    @Timeout(value = 10, unit = TimeUnit.SECONDS)
    public void testHomePageNotAccesibleForUnloggedUser(){

        this.visitPage("/home");
        var homeBody = PageGenerationUtils.waitForPageElement(
            driver, "home-body");
        var loginBody = PageGenerationUtils.waitForPageElement(
            driver, "login-body");
        Assertions.assertTrue(homeBody.isEmpty());
        Assertions.assertTrue(loginBody.isPresent());

    }

    @Test
    @Timeout(value = 15, unit = TimeUnit.SECONDS)
    public void testSignupLoginWorkflow(){

        //Sign up a new user
        var loginPage = new LoginPage(driver);
        var signupPageOpt = loginPage.goToSignup();
        Assertions.assertTrue(signupPageOpt.isPresent());
        
        var signupPage = signupPageOpt.get();
        var username = NameGenerator.generateName("SLW-");
        var password = "123456";
        var loginPage2Opt = signupPage.signup(
            "slw-firstname", "slw-lastname", username, password);
        Assertions.assertTrue(loginPage2Opt.isPresent());
        
        var loginPage2 = loginPage2Opt.get();
        Assertions.assertTrue(loginPage2.isSuccessfulSignup());

        //logging in the user
        var homePageOpt = loginPage2.login(username, password);
        Assertions.assertTrue(homePageOpt.isPresent());

        //logging out the user
        var homePage = homePageOpt.get();
        var loginPage3Opt = homePage.logout();
        Assertions.assertTrue(loginPage3Opt.isPresent());

        //Cannot access home page anymore.
        var homeBodyOpt = PageGenerationUtils.waitForPageElement(
            driver, "home-body");
        var loginBodyOpt = PageGenerationUtils.waitForPageElement(
            driver, "login-body");
        Assertions.assertTrue(homeBodyOpt.isEmpty());
        Assertions.assertTrue(loginBodyOpt.isPresent());

    }

    private void visitPage(String path){
        driver.get("http://localhost:"+ port + path);
    }
}
