import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pageobjects.LoginPage;
import pageobjects.RegisterPage;
import user.User;
import user.UserApi;

import java.time.Duration;

public class RegisterTest {

    private static final Logger log = LoggerFactory.getLogger(RegisterTest.class);
    @RegisterExtension
    private DriverExtension ext = new DriverExtension();

    User user;
    UserApi client;
    private String token;

    @DisplayName("Успешная регистрация")
    @Test
    void testRegistrationPositiveData() throws InterruptedException {

        WebDriver driver = ext.getDriver();
        user = User.random();
        client = new UserApi();


        RegisterPage registerPage = new RegisterPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        registerPage.openRegisterPage();
        registerPage.fillNameField(user.getName());
        registerPage.fillEmailField(user.getEmail());
        registerPage.fillPasswordField(user.getPassword());

        registerPage.clickRegisterButton();
        Thread.sleep(1000);

        loginPage.checkLoginPageOpened();

        token = client.login(user);
    }

    @DisplayName("Ошибка для некорректного пароля")
    @ParameterizedTest
    @ValueSource(strings = {"1", "123", "12345"})
    void testPasswordLessThanRequired(String password) throws InterruptedException {

        WebDriver driver = ext.getDriver();

        user = User.random();
        client = new UserApi();


        RegisterPage registerPage = new RegisterPage(driver);

        registerPage.openRegisterPage();
        registerPage.waitFormLoaded();

        registerPage.fillNameField(user.getName());
        registerPage.fillEmailField(user.getEmail());
        registerPage.fillPasswordField(password);

        registerPage.clickRegisterButton();
        registerPage.waitIncorrectPassMsg();
        Thread.sleep(1000);

        token = client.login(user);

    }

    @AfterEach
    public void dropUser(){
        if(token != null) {
            client.delete(token);
        }
    }
}
