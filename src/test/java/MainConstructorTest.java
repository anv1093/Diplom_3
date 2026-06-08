import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.openqa.selenium.WebDriver;
import pageobjects.MainPage;

import static org.junit.jupiter.api.Assertions.assertTrue;


public class MainConstructorTest {

    @RegisterExtension
    private DriverExtension ext = new DriverExtension();


    @DisplayName("Переход к разделу Начинки")
    @Test
    public void switchTabFilling() {

        WebDriver driver = ext.getDriver();

        MainPage mainPage = new MainPage(driver);

        mainPage.openMainPage();
        mainPage.checkMainPageOpened();
        mainPage.clickFillingTab();
        assertTrue(mainPage.isFillingTabSelected(), "Вкладка Начинки не открыта");
    }

    @DisplayName("Переход к разделу Соусы")
    @Test
    public void switchTabSauces() {

        WebDriver driver = ext.getDriver();

        MainPage mainPage = new MainPage(driver);

        mainPage.openMainPage();
        mainPage.checkMainPageOpened();
        mainPage.clickSauceTab();
        assertTrue(mainPage.isSaucesTabSelected(), "Вкладка Соусы не открыта");

    }

    @DisplayName("Переход к разделу Булки")
    @Test
    public void switchTabBuns() {

        WebDriver driver = ext.getDriver();

        MainPage mainPage = new MainPage(driver);

        mainPage.openMainPage();
        mainPage.checkMainPageOpened();
        mainPage.clickSauceTab();
        assertTrue(mainPage.isSaucesTabSelected(), "Вкладка Соусы не открыта");
        mainPage.clickBunTab();
        assertTrue(mainPage.isBunsTabSelected(), "Вкладка Булки не открыта");

    }
}
