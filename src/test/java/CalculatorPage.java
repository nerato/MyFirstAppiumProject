import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.NoSuchElementException;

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
    private final By noFormula = AppiumBy.id("com.google.android.calculator:id/formula");
    //Допустим, у нашего калькулятора есть pop-up с кнопкой "Got it"
    private final By gotItButton = AppiumBy.id("com.google.android.calculator:id/got_it_button");

    // 3. Конструктор, который принимает драйвер от теста
    public CalculatorPage(AndroidDriver driver) {
        this.driver = driver;
        // Инициализируем ожидание здесь же
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Закрываем приветственное окно, если оно есть")
    public void closeWelcomePopupIfPresent() {
        try {
            System.out.println("Ищем приветственное окно...");
            //Этот код вызовет NoSuchElementException, если кнопки нет
            driver.findElement(gotItButton).click();
            System.out.println("Окно найдено и закрыто.");
        } catch (NoSuchElementException e) {
            //Если мы попали сюда, значит, элемента нет. Это нормально.
            // Мы просто "проглатываем исключение и продолжаем"
            System.out.println("Приветственное окно не найдено, продолжаем тест");
        }
    }

    @Step("Нажимаем на цифру {digit}") // В {digit} подставится значение параметра
    // Новый универсальный метод для нажатия на цифру
    public void pressDigit(String digit) {
        // Мы создаем локатор динамически, используя переданное значение
        driver.findElement(AppiumBy.accessibilityId(digit)).click();
    }

    @Step("Нажимаем на кнопку 'очистить'")
    public void pressClear() {
        try {
            System.out.println("Ищем и нажимаем кнопку 'Очистить' по локатору 'all clear'");
            driver.findElement(AppiumBy.accessibilityId("all clear")).click();
        } catch (NoSuchElementException e) {
            System.out.println("Ищем и нажимаем кнопку 'Очистить' по локатору 'clear'");
            driver.findElement(AppiumBy.accessibilityId("clear")).click();
        }
    }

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
        try {
            WebElement resultElement = wait.until(ExpectedConditions.visibilityOfElementLocated(resultField));
            return resultElement.getText();
        } catch (TimeoutException e){
            WebElement resultElement = wait.until(ExpectedConditions.visibilityOfElementLocated(noFormula));
            return resultElement.getText();
        }
    }
}