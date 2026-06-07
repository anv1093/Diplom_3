//Переход в личный кабинет
//        Проверь переход по клику на «Личный кабинет».
//Переход из личного кабинета в конструктор
//        Проверь переход по клику на «Конструктор» и на логотип Stellar Burgers.

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pageobjects.AccountProfilePage;
import pageobjects.LoginPage;
import pageobjects.MainPage;
import user.User;
import user.UserApi;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class NavigationTest {

    @RegisterExtension
    private DriverExtension ext = new DriverExtension();

    User user;
    UserApi client;
    private String token;


    @BeforeEach
    public void createUserAndGetToken() {
        user = User.random();
        client = new UserApi();
        token = client.create(user);
    }

    @DisplayName("Проверь переход по клику на «Личный кабинет»")
    @Test
    void testNavigationAccountFromMain() throws InterruptedException {

        WebDriver driver = ext.getDriver();

        LoginPage loginPage = new LoginPage(driver);
        MainPage mainPage = new MainPage(driver);
        AccountProfilePage profilePage = new AccountProfilePage(driver);

        mainPage.openMainPage();
        mainPage.clickSignInButton();

        assertTrue(loginPage.checkLoginPageOpened());

        loginPage.fillEmailField(user.getEmail());
        loginPage.fillPasswordField(user.getPassword());

        loginPage.clickSignInButton();
        Thread.sleep(500);


        mainPage.openMainPage();
        mainPage.waitconstructorText();

        Thread.sleep(1000);

        mainPage.clickAccount();
//        assertTrue(profilePage.checkProfilePageOpened());
        assertTrue(profilePage.checkProfileButtonIsVisible(), "Profile button is visible");

    }

    @DisplayName("Проверь переход по клику на «Конструктор»")
    @Test
    void testNavigationConstructorFromAccount() throws InterruptedException {

        WebDriver driver = ext.getDriver();

        LoginPage loginPage = new LoginPage(driver);
        MainPage mainPage = new MainPage(driver);
        AccountProfilePage profilePage = new AccountProfilePage(driver);

        mainPage.openMainPage();
        mainPage.waitconstructorText();
        mainPage.clickSignInButton();

        assertTrue(loginPage.checkLoginPageOpened());

        loginPage.fillEmailField(user.getEmail());
        loginPage.fillPasswordField(user.getPassword());

        loginPage.clickSignInButton();
        Thread.sleep(1000);
        mainPage.clickAccount();


        profilePage.waitFormLoaded();
        profilePage.clickConstructButton();

        mainPage.checkMainPageOpened();
        mainPage.waitconstructorText();
    }

    @DisplayName("Проверь переход по клику на логотип Stellar Burgers")
    @Test
    void testNavigationLogoFromAccount() throws InterruptedException {

        WebDriver driver = ext.getDriver();

        LoginPage loginPage = new LoginPage(driver);
        MainPage mainPage = new MainPage(driver);
        AccountProfilePage profilePage = new AccountProfilePage(driver);

        mainPage.openMainPage();
        mainPage.clickSignInButton();

        assertTrue(loginPage.checkLoginPageOpened());

        loginPage.fillEmailField(user.getEmail());
        loginPage.fillPasswordField(user.getPassword());

        loginPage.clickSignInButton();
        Thread.sleep(1000);
        mainPage.clickAccount();
        profilePage.waitFormLoaded();
        Thread.sleep(1000);
        profilePage.clickLogoBurger();

        mainPage.checkMainPageOpened();
        mainPage.waitconstructorText();
    }

    @AfterEach
    public void dropUser(){
        if(token != null) {
            client.delete(token);
        }
    }

}
