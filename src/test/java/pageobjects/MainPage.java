package pageobjects;

import io.qameta.allure.Step;
import org.openqa.selenium.*;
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
    }

    @Step("Открыть вкладку Соусы")
    public void clickSauceTab() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(sauceTab));
        driver.findElement(sauceTab).click();
    }

    @Step("Открыть вкладку Начинки")
    public void clickFillingTab() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(fillingTab));
        driver.findElement(fillingTab).click();
    }

    @Step("Проверить, что вкладка Начинки активна")
    public boolean isFillingTabSelected() {
        return checkTabIsOpened(fillingTab);
    }

    @Step("Проверить, что вкладка Соусы активна")
    public boolean isSaucesTabSelected() {
        return checkTabIsOpened(sauceTab);
    }

    @Step("Проверить, что вкладка Булки активна")
    public boolean isBunsTabSelected() {
        return checkTabIsOpened(bunTab);
    }

    @Step("Проверить, что вкладка активна")
    public boolean checkTabIsOpened(By tabLocator) {
        try {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.attributeContains(tabLocator, "class", "current"));

        } catch (TimeoutException e) {
            return false;
        }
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

