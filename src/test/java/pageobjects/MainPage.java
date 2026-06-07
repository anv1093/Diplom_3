package pageobjects;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {
    private WebDriver driver;

    private String mainPageUrl = "https://stellarburgers.education-services.ru/";

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    // Личный кабинет (в правом верхнем углу)
    private final By accountButton = By.xpath("//p[text()='Личный Кабинет']");

    // Кнопка Войти в аккаунт
    private final By signInButton = By.xpath("//button[text()='Войти в аккаунт']");

    private final By constructorText = By.xpath("//h1[text()='Соберите бургер']");

    private final By bunTab = By.cssSelector(".tab_tab__1SPyG:nth-child(1)");

    private final By sauceTab = By.cssSelector(".tab_tab__1SPyG:nth-child(2)");

    private final By fillingTab = By.cssSelector(".tab_tab__1SPyG:nth-child(3)");


    @Step("Нажать кнопку Личный кабинет")
        public void clickAccount() {
        WebElement element = driver.findElement(accountButton);
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", element);
        driver.findElement(accountButton).click();
    }

    @Step("Нажать кнопку Войти в аккаунт")
        public void clickSignInButton() {
        WebElement element = driver.findElement(signInButton);
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", element);
        driver.findElement(signInButton).click();
    }

    @Step("Открыть вкладку Булки")
    public void clickBunTab() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(bunTab));
        driver.findElement(bunTab).click();

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.attributeContains(bunTab, "class", "current"));

    }

    @Step("Открыть вкладку Соусы")
    public void clickSauceTab() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(sauceTab));
        driver.findElement(sauceTab).click();

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.attributeContains(sauceTab, "class", "current"));

    }

    @Step("Открыть вкладку Начинки")
    public void clickFillingTab() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(fillingTab));
        driver.findElement(fillingTab).click();

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.attributeContains(fillingTab, "class", "current"));

    }

    @Step("Проверить открытие страницы по url")
    public boolean checkMainPageOpened() {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlToBe(mainPageUrl));
    }
    @Step("Дождаться загрузки содержимого страницы")
    public boolean waitconstructorText() {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(constructorText)).isDisplayed();
    }

    @Step("Открыть основную страницу")
    public void openMainPage() {
        driver.get(mainPageUrl);
    }
}

