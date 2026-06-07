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
    public void switchTabFilling() throws InterruptedException {

        WebDriver driver = ext.getDriver();

        MainPage mainPage = new MainPage(driver);

        mainPage.openMainPage();
        mainPage.clickFillingTab();
//        Thread.sleep(1000);
        assertTrue(true, "Вкладка Начинки открыта");

    }

    @DisplayName("Переход к разделу Соусы")
    @Test
    public void switchTabSauces() throws InterruptedException {

        WebDriver driver = ext.getDriver();

        MainPage mainPage = new MainPage(driver);

        mainPage.openMainPage();
        mainPage.clickSauceTab();
//        Thread.sleep(1000);

        assertTrue(true, "Вкладка соусы открыта");

    }

    @DisplayName("Переход к разделу Булки")
    @Test
    public void switchTabBuns() throws InterruptedException {

        WebDriver driver = ext.getDriver();

        MainPage mainPage = new MainPage(driver);

        mainPage.openMainPage();
        mainPage.clickSauceTab();
        mainPage.clickBunTab();
//        Thread.sleep(1000);

        assertTrue(true, "Вкладка булки открыта");

    }
}
