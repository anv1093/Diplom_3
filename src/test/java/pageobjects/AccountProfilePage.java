package pageobjects;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AccountProfilePage {

    private WebDriver driver;

    private String profilePageUrl = "https://stellarburgers.education-services.ru/account/profile";

    public AccountProfilePage(WebDriver driver) {
        this.driver = driver;
    }

    // Логотип Stellar Burgers
    private final By logoBurger = By.xpath("//div/header/nav/div[contains(@class,'AppHeader')]");

    // Кнопка Конструктор
    private final By constructButton = By.xpath("//p[text()='Конструктор']");

    // Кнопка Выход
    private final By exitButton = By.xpath("//button[text()='Выход']");

    private final By profileButton = By.xpath("//a[text()='Профиль']");

    @Step("Нажать Логотип")
    public void clickLogoBurger() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(logoBurger)).click();
    }
    @Step("Нажать Конструктор")
    public void clickConstructButton() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(constructButton)).click();
    }

    @Step("Нажать Выход")
    public void clickExitButton() {
        WebElement element = driver.findElement(exitButton);
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", element);
        driver.findElement(exitButton).click();
    }

    @Step("Дождаться появления кнопки Личный кабинет")
    public boolean checkProfileButtonIsVisible() {
        return new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(profileButton)).isDisplayed();
    }

    @Step("Открыть страницу профиля")
    public void checkProfilePageOpened() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlToBe(profilePageUrl));
    }

    @Step("Открыть и дождаться загрузки страницы профиля")
    public void waitFormLoaded() {
        checkProfilePageOpened();
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(profileButton)).isDisplayed();
    }

    @Step("Перейти на страницу Профиля")
    public void openAccountProfilePage() {
        driver.get(profilePageUrl);
    }
}
