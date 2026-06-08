package pageobjects;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ForgotPasswordPage {

    private WebDriver driver;

    private String forgotPageUrl = "https://stellarburgers.education-services.ru/forgot-password";


    public ForgotPasswordPage(WebDriver driver) {
        this.driver = driver;
    }

    // Поле email
    private final By emailField = By.xpath("//div[label[text()='Email']]/input");

    // Поле Восстановить
    private final By recoverButton = By.xpath("//button[text()='Восстановить']");

    // Поле Войти
    private final By signInButton = By.xpath("//a[text()='Войти']");

    private final By formHeader = By.xpath("//h2[text()='Восстановление пароля']");



    @Step("Заполнить поле email")
    public void clickEmailField() {
        driver.findElement(emailField).click();
    }

    @Step("Нажать кнопку Восстановить")
    public void clickRecoverButton() {
        driver.findElement(recoverButton).click();
    }

    @Step("Нажать кнопку Войти")
    public void clickSignInButton() {
        WebElement element = driver.findElement(signInButton);
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", element);
        driver.findElement(signInButton).click();
    }

    @Step("Дождаться загрузки страницы Восстановить пароль по url")
    public boolean checkForgotPageOpened() {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlToBe(forgotPageUrl));
    }

    @Step("Открыть и дождаться загрузки страницы Восстановить пароль")
    public boolean waitFormLoaded() {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(formHeader)).isDisplayed();
    }

    @Step("Открыть страницу Восстановить пароль")
    public void openForgotPasswordPage() {
        driver.get(forgotPageUrl);
    }



}
