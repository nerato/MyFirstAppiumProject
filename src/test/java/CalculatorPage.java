import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CalculatorPage {

    // 1. Приватное поле для хранения драйвера
    private final AndroidDriver driver;
    private final WebDriverWait wait;

    // 2. Локаторы для всех элементов страницы
    private final By buttonPlus = AppiumBy.accessibilityId("plus");
    private final By buttonMultiply = AppiumBy.accessibilityId("multiply");
    private final By buttonEquals = AppiumBy.accessibilityId("equals");
    private final By buttonClear = AppiumBy.accessibilityId("clear");
    private final By resultField = AppiumBy.id("com.google.android.calculator:id/result_final");

    // 3. Конструктор, который принимает драйвер от теста
    public CalculatorPage(AndroidDriver driver) {
        this.driver = driver;
        // Инициализируем ожидание здесь же
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Нажимаем на цифру {digit}") // В {digit} подставится значение параметра
    // Новый универсальный метод для нажатия на цифру
    public void pressDigit(String digit) {
        // Мы создаем локатор динамически, используя переданное значение
        driver.findElement(AppiumBy.accessibilityId(digit)).click();
    }

    @Step("Нажимаем на кнопку 'очистить'")
    public void pressClear() { driver.findElement(buttonClear).click(); }

    @Step("Нажимаем на кнопку 'плюс'")
    public void pressPlus() {
        driver.findElement(buttonPlus).click();
    }

    @Step("Нажимаем на кнопку 'умножить'")
    public void pressMultiply() {
        driver.findElement(buttonMultiply).click();
    }

    @Step("Нажимаем на кнопку 'равно'")
    public void pressEquals() {
        driver.findElement(buttonEquals).click();
    }

    @Step("Получаем результат с экрана")
    public String getResult() {
        // Используем явное ожидание перед получением текста
        WebElement resultElement = wait.until(ExpectedConditions.visibilityOfElementLocated(resultField));
        return resultElement.getText();
    }
}