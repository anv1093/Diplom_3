import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.openqa.selenium.WebDriver;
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

    @DisplayName("Переход по клику на «Личный кабинет»")
    @Test
    void testNavigationAccountFromMain() {

        WebDriver driver = ext.getDriver();

        LoginPage loginPage = new LoginPage(driver);
        MainPage mainPage = new MainPage(driver);
        AccountProfilePage profilePage = new AccountProfilePage(driver);

        mainPage.openMainPage();
        mainPage.checkMainPageOpened();
        mainPage.clickSignInButton();

        assertTrue(loginPage.checkLoginPageOpened());

        loginPage.fillEmailField(user.getEmail());
        loginPage.fillPasswordField(user.getPassword());

        loginPage.clickSignInButton();
        mainPage.checkMainPageOpened();
        mainPage.waitconstructorText();
        mainPage.clickAccount();
        assertTrue(profilePage.checkProfileButtonIsVisible(), "Profile button is visible");

    }

    @DisplayName("Переход по клику на «Конструктор»")
    @Test
    void testNavigationConstructorFromAccount() {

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
        mainPage.checkMainPageOpened();
        mainPage.clickAccount();


        profilePage.waitFormLoaded();
        profilePage.clickConstructButton();

        mainPage.checkMainPageOpened();
        mainPage.waitconstructorText();
    }

    @DisplayName("Переход по клику на логотип Stellar Burgers")
    @Test
    void testNavigationLogoFromAccount() {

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
        mainPage.checkMainPageOpened();
        mainPage.clickAccount();
        profilePage.waitFormLoaded();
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
