import com.google.common.collect.ImmutableList;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.Collections;

public class SwipeHelper {
    public static void swipeUp(AndroidDriver driver) {
        // Получаем размеры экрана
        Dimension size = driver.manage().window().getSize();

        // Определяем начальную и конечную точки для свайпа
        Point start = new Point(size.getWidth() / 2, (int) (size.getHeight() * 0.8));
        Point end = new Point(size.getWidth() / 2, (int) (size.getHeight() * 0.2));

        // Создаем "виртуальный палец"
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

        // Создаем последовательность действий
        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), start.x, start.y));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(new Pause(finger, Duration.ofMillis(200))); // Небольшая пауза
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(1000), PointerInput.Origin.viewport(), end.x, end.y));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        // Выполняем последовательность действий
        driver.perform(Collections.singletonList(swipe));
    }
}
