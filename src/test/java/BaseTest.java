import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.aeonbits.owner.ConfigFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;

@ExtendWith(ScreenshotOnFailure.class)
public class BaseTest {
    // Важно: поле driver должно быть доступно.
    // Оставь его 'public' или 'protected', чтобы наш хендлер мог до него "достучаться".
    public AndroidDriver driver;
    // Создаем статическое поле для хранения нашей конфигурации
    private static final TestConfig config = ConfigFactory.create(TestConfig.class, System.getProperties());

    @BeforeEach
    public void setUp() throws MalformedURLException {
        // Теперь все значения берутся из config объекта!
        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName(config.platformName())
                .setAutomationName(config.automationName())
                .setDeviceName(config.deviceName()) // Укажи имя своего эмулятора
                .setAppPackage(config.appPackage())
                .setAppActivity(config.appActivity())
                .setNoReset(true); // Не сбрасывать состояние приложения между сессиями

        // Указываем URL Appium Server
        // Используем современный способ создания URL
        //Было
        //URL appiumServerUrl = new URL(config.appiumUrl());
        //Стало
        URL appiumServerUrl = URI.create(config.appiumUrl()).toURL();

        // Создаем сессию драйвера
        driver = new AndroidDriver(appiumServerUrl, options);
    }

    @AfterEach
    public void tearDown() {
        // Закрываем сессию после теста
        if (driver != null) {
            driver.quit();
        }
    }
}
