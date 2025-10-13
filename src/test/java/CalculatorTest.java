import org.junit.jupiter.api.BeforeEach;
import io.qameta.allure.Description;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatorTest extends BaseTest{

    private CalculatorPage calculatorPage;

    // 2. УДАЛЯЕМ методы setUp() и tearDown() отсюда!

    // 3. Создаем новый метод для инициализации PageObject
    @BeforeEach
    public void initPage() {
        // Мы используем 'driver', который был создан в родительском BaseTest
        calculatorPage = new CalculatorPage(driver);
    }

    @ParameterizedTest(name = "Сложение {0} + {1} должно давать {2}")
    @DisplayName("Проверка сложения двух чисел на калькуляторе")
    @Description("Этот тест проверяет базовую операцию сложения для нескольких наборов данных.")
    @CsvSource({
        "2, 5, 7",
        "9, 6, 15",
        "0, 8, 8",
        "1, 1, 2"
    })

    void addNumbersTest(String num1, String num2, String expectedResult) {
        // Логика теста теперь использует параметры

        // num1.chars().forEach(c -> calculatorPage.pressDigit(String.valueOf((char) c)));
        // Для простоты пока без отрицательных чисел и двузначных, нажимаем посимвольно
        calculatorPage.pressClear();
        calculatorPage.pressDigit(num1);
        calculatorPage.pressPlus();
        calculatorPage.pressDigit(num2);
        calculatorPage.pressEquals();

        String actualResult = calculatorPage.getResult();

        assertEquals(expectedResult, actualResult,
                "Результат сложения " + num1 + " и " + num2 + " некорректен");
    }

    @ParameterizedTest(name = "Умножение {0} * {1} должно давать {2}")
    @DisplayName("Проверка умножения двух чисел на калькуляторе")
    @Description("Этот тест проверяет базовую операцию умножения для нескольких наборов данных.")
    @CsvSource({
            "2, 3, 6",
            "3, 6, 18",
            "4, 2, 8",
            "5, 0, 0"
    })

    void multiplyNumbersTest(String num1, String num2, String expectedResult) {
        calculatorPage.pressClear();
        calculatorPage.pressDigit(num1);
        calculatorPage.pressMultiply();
        calculatorPage.pressDigit(num2);
        calculatorPage.pressEquals();

        String actualResult = calculatorPage.getResult();

        assertEquals(expectedResult, actualResult, "Результат умножения " + num1 + " и " + num2 + " некорректен");
    }

    @Test
    void clearTest() {
        String expectedResult = "";
        calculatorPage.pressDigit("9");
        calculatorPage.pressClear();

        String actualResult = calculatorPage.getResult();

        assertEquals(expectedResult, actualResult, "Некорректный результат очистки");
    }
}