import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pageobjects.*;
import user.User;
import user.UserApi;
import static org.junit.jupiter.api.Assertions.*;

public class LoginTest {

    private static final Logger log = LoggerFactory.getLogger(RegisterTest.class);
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

    @DisplayName("Вход по кнопке Войти в аккаунт на главной")
    @Test
    void testSignInAccountMainPage() throws InterruptedException {

        WebDriver driver = ext.getDriver();

        LoginPage loginPage = new LoginPage(driver);
        MainPage mainPage = new MainPage(driver);

        mainPage.openMainPage();
        mainPage.clickSignInButton();

        assertTrue(loginPage.checkLoginPageOpened());

        loginPage.fillEmailField(user.getEmail());
        loginPage.fillPasswordField(user.getPassword());

        loginPage.clickSignInButton();
        Thread.sleep(1000);

        assertTrue(mainPage.checkMainPageOpened());

    }

    @DisplayName("Вход через кнопку Личный кабинет")
    @Test
    void testSignInAccountButtonMainPage() throws InterruptedException {

        WebDriver driver = ext.getDriver();

        LoginPage loginPage = new LoginPage(driver);
        MainPage mainPage = new MainPage(driver);

        mainPage.openMainPage();
        mainPage.clickAccount();

        assertTrue(loginPage.checkLoginPageOpened());

        loginPage.fillEmailField(user.getEmail());
        loginPage.fillPasswordField(user.getPassword());

        loginPage.clickSignInButton();
        Thread.sleep(1000);

        assertTrue(mainPage.checkMainPageOpened());

    }

    @DisplayName("Вход через кнопку в форме регистрации")
    @Test
    void testSignInRegistrationForm() throws InterruptedException {

        WebDriver driver = ext.getDriver();

        RegisterPage registerPage = new RegisterPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        MainPage mainPage = new MainPage(driver);

        registerPage.openRegisterPage();

        assertTrue(registerPage.checkRegisterPageOpened());
        registerPage.waitFormLoaded();
        registerPage.clickSignInButton();

        assertTrue(loginPage.checkLoginPageOpened());

        loginPage.fillEmailField(user.getEmail());
        loginPage.fillPasswordField(user.getPassword());

        loginPage.clickSignInButton();
        Thread.sleep(1000);

        assertTrue(mainPage.checkMainPageOpened());

    }

    @DisplayName("Вход через кнопку в форме восстановления пароля")
    @Test
    void testSignInForgotPasswordForm() throws InterruptedException {

        WebDriver driver = ext.getDriver();

        RegisterPage registerPage = new RegisterPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        MainPage mainPage = new MainPage(driver);
        ForgotPasswordPage forgotPasswordPage = new ForgotPasswordPage(driver);

        forgotPasswordPage.openForgotPasswordPage();

        assertTrue(forgotPasswordPage.checkForgotPageOpened());

        forgotPasswordPage.waitFormLoaded();
        forgotPasswordPage.clickSignInButton();

        assertTrue(loginPage.checkLoginPageOpened());

        loginPage.fillEmailField(user.getEmail());
        loginPage.fillPasswordField(user.getPassword());

        loginPage.clickSignInButton();
        Thread.sleep(1000);

        assertTrue(mainPage.checkMainPageOpened());

    }

    @DisplayName("Ввыход по кнопке «Выйти» в личном кабинете")
    @Test
    void testSignOutFromProfilePage() throws InterruptedException {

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
        assertTrue(mainPage.checkMainPageOpened());

        mainPage.clickAccount();
//        profilePage.checkProfilePageOpened();
        profilePage.waitFormLoaded();
        profilePage.clickExitButton();

        loginPage.checkLoginPageOpened();
    }


    @AfterEach
    public void dropUser(){
        if(token != null) {
            client.delete(token);
        }
    }
}
