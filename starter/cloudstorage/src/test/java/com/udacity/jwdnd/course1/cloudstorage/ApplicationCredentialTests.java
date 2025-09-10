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

import com.udacity.jwdnd.course1.cloudstorage.data.home.CredentialData;
import com.udacity.jwdnd.course1.cloudstorage.utils.NameGenerator;
import com.udacity.jwdnd.course1.cloudstorage.utils.TestPageControlUtils;

import io.github.bonigarcia.wdm.WebDriverManager;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class ApplicationCredentialTests {

    @LocalServerPort
    private int port;
    private static WebDriver driver;
    private String username;
    private String password;
    private boolean isUserCreated = false;
    private CredentialData credential;

    @BeforeAll
    private static void beforeAll(){
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
    }

    @AfterAll
    private static void afterAll(){
        driver.quit();
    }

    @BeforeEach
    private void beforeEach(){
        if(!isUserCreated){
            username = NameGenerator.generateName("CF-");
            password = "123456";
            TestPageControlUtils.createUser(driver, port, username, password);
            isUserCreated = true;
        }

        TestPageControlUtils.ensureLoginPage(driver, port);
        credential = new CredentialData(
            "localhost:8080", 
            NameGenerator.generateName(16), 
            "123456");
    }

    @Test
    @Timeout(value = 15, unit = TimeUnit.SECONDS)
    public void testCredentialCreation(){
        var homePage = TestPageControlUtils.loginUser(driver, username, password);

        homePage.goToCredentialTab();
        Assertions.assertTrue(homePage.createCredential(
            credential.getUrl(), 
            credential.getUsername(), 
            credential.getPassword()));
        var credentialDataOpt = homePage.searchForCredential(credential.getUrl(), credential.getUsername());
        Assertions.assertTrue(credentialDataOpt.isPresent());
        var credentialData = credentialDataOpt.get();
        Assertions.assertTrue(credentialData.getUrl().equals(credential.getUrl()));
        Assertions.assertTrue(credentialData.getUsername().equals(credential.getUsername()));
        Assertions.assertTrue(!credentialData.getPassword().isEmpty());
    }

    @Test
    @Timeout(value = 15, unit = TimeUnit.SECONDS)
    public void testCredentialEditing(){
        var homePage = TestPageControlUtils.loginUser(driver, username, password);

        homePage.goToCredentialTab();
        Assertions.assertTrue(homePage.createCredential(
            credential.getUrl(), 
            credential.getUsername(), 
            credential.getPassword()));
        
        CredentialData newCredential = new CredentialData(
            credential.getUrl(), 
            NameGenerator.generateName(16), 
            "StrongPassword!");
        
        Assertions.assertTrue(homePage.editCredential(credential, newCredential));
        Assertions.assertTrue(homePage.searchForCredential(
            credential.getUrl(), credential.getUsername()).isEmpty());
        Assertions.assertTrue(homePage.searchForCredential(
            newCredential.getUrl(), newCredential.getUsername()).isPresent());
    }

    @Test
    @Timeout(value = 15, unit = TimeUnit.SECONDS)
    public void testCredentialDeletion(){
        var homePage = TestPageControlUtils.loginUser(driver, username, password);

        homePage.goToCredentialTab();
        Assertions.assertTrue(homePage.createCredential(
            credential.getUrl(), credential.getUsername(), credential.getPassword()));
        Assertions.assertTrue(homePage.searchForCredential(
            credential.getUrl(), credential.getUsername()).isPresent());
        Assertions.assertTrue(homePage.deleteCredential(credential));
        Assertions.assertTrue(homePage.searchForCredential(
            credential.getUrl(), credential.getUsername()).isEmpty());
        
    }
}
