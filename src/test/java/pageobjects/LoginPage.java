package pageobjects;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    private WebDriver driver;

    private String loginPageUrl = "https://stellarburgers.education-services.ru/login";

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Поле email
    private final By emailField = By.xpath("//div[label[text()='Email']]/input");

    // Поле Пароль
    private final By passwordField = By.xpath("//div[label[text()='Пароль']]/input");

    // Кнопка Войти
    private final By signInButton = By.xpath("//button[text()='Войти']");

    // Кнопка Зарегистрироваться
    private final By registerButton = By.xpath("//a[text()='Зарегистрироваться']");

    // Кнопка Восстановить пароль
    private final By recoverButton = By.xpath("//a[text()='Восстановить пароль']");

    private final By formHeader = By.xpath("//h2[text()='Вход']");


    @Step("Заполнить поле email")
    public void fillEmailField(String input) {
        driver.findElement(emailField).sendKeys(input);
    }

    @Step("Заполнить поле Пароль")
    public void fillPasswordField(String input) {
        driver.findElement(passwordField).sendKeys(input);
    }

    @Step("Нажать кнопку Войти в аккаунт")
    public void clickSignInButton() {
        WebElement element = driver.findElement(signInButton);
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", element);
        driver.findElement(signInButton).click();
    }

    @Step("Нажать кнопку Зарегистрироваться")
    public void clickRegisterButton() {
        driver.findElement(registerButton).click();
    }

    @Step("Нажать кнопку Восcтановить пароль")
    public void clickRecoverButton() {
        driver.findElement(recoverButton).click();
    }

    @Step("Дождаться загрузки страницы по url")
    public boolean checkLoginPageOpened() {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlToBe(loginPageUrl));
    }

    @Step("Дождаться загрузки содержимого страницы")
    public boolean waitFormLoaded() {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(formHeader)).isDisplayed();
    }

    @Step("Открыть страницу Регистрации")
    public void openRegisterPage() {
        driver.get(loginPageUrl);
    }
}
