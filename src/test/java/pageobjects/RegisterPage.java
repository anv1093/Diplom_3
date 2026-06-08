package pageobjects;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class RegisterPage {
    private WebDriver driver;

    private String registerPageUrl = "https://stellarburgers.education-services.ru/register";


    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    // Поле Имя
    private final By nameField = By.xpath("//div[label[text()='Имя']]/input");

    // Поле email
    private final By emailField = By.xpath("//div[label[text()='Email']]/input");

    // Поле Пароль
    private final By passwordField = By.xpath("//div[label[text()='Пароль']]/input");

    // Кнопка Зарегистрироваться
    private final By registerButton = By.xpath("//button[text()='Зарегистрироваться']");

    // Кнопка Войти
    private final By signInButton = By.xpath("//a[text()='Войти']");

    // Ошибка Некорректный пароль
    private final By incorrectPassword = By.xpath("//p[text()='Некорректный пароль']");

    private final By formHeader = By.xpath("//h2[text()='Регистрация']");


    @Step("Заполнить поле Имя")
    public void fillNameField(String input) {
        driver.findElement(nameField).sendKeys(input);
    }

    //
    @Step("Заполнить поле email")
    public void fillEmailField(String input) {
        driver.findElement(emailField).sendKeys(input);
    }

    @Step("Заполнить поле Пароль")//
    public void fillPasswordField(String input) {
        driver.findElement(passwordField).sendKeys(input);
    }

    @Step("Нажать кнопку Зарегистрироваться")// Нажать кнопку Зарегистрироваться
    public void clickRegisterButton() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(registerButton)).click();
    }

    @Step("Нажать кнопку Войти")//
    public void clickSignInButton() {
        WebElement element = driver.findElement(signInButton);
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", element);
        new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.elementToBeClickable(signInButton)).click();
    }

    @Step("Дождаться появления текста Некорректный пароль")
    public WebElement waitIncorrectPassMsg() {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(incorrectPassword));
    }

    @Step("Проверить открытие страницы по url")
    public boolean checkRegisterPageOpened() {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlToBe(registerPageUrl));
    }
    @Step("Дождаться загрузки содержимого страницы")
    public boolean waitFormLoaded() {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(formHeader)).isDisplayed();
    }
    @Step("Открыть страницу Регистрации")
    public void openRegisterPage() {
        driver.get(registerPageUrl);
    }
}
