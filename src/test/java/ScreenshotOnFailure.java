import io.qameta.allure.Allure;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestExecutionExceptionHandler;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.ByteArrayInputStream;

public class ScreenshotOnFailure implements TestExecutionExceptionHandler {

    // Этот метод вызывается В МОМЕНТ, когда в тесте происходит ошибка
    @Override
    public void handleTestExecutionException(ExtensionContext context, Throwable throwable) throws Throwable {

        // Получаем экземпляр нашего тестового класса (который должен быть наследником BaseTest)
        Object testInstance = context.getRequiredTestInstance();
        if (testInstance instanceof BaseTest) {
            // Получаем драйвер из нашего BaseTest
            // Важно: проверяем, что драйвер вообще успел создаться и не равен null
            if (((BaseTest) testInstance).driver != null) {
                TakesScreenshot ts = ((BaseTest) testInstance).driver;
                byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);
                // Прикрепляем скриншот к Allure-отчету
                Allure.addAttachment("Screenshot on failure", new ByteArrayInputStream(screenshot));
            }
        }

        // ВАЖНО: Мы должны "пробросить" оригинальную ошибку дальше,
        // чтобы тест все равно был помечен как упавший.
        throw throwable;
    }
}