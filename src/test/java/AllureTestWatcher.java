import io.qameta.allure.Allure;
import io.qameta.allure.Attachment;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.ByteArrayInputStream;

import static io.qameta.allure.Allure.*;

public class AllureTestWatcher implements TestWatcher {

    // Этот метод будет вызываться, если тест упал
    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {
        // Получаем драйвер из контекста теста
        Object testInstance = context.getRequiredTestInstance();
        if (testInstance instanceof BaseTest) {
            TakesScreenshot ts = ((BaseTest) testInstance).driver;
            byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);
            // Прикрепляем скриншот к отчету Allure
            addAttachment("Screenshot on failure", new ByteArrayInputStream(screenshot));
        }
    }
}