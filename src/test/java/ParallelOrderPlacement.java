import java.lang.reflect.Executable;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ParallelOrderPlacement {
    static class OrderPlacementTask implements Runnable {
        private String userName;
        private Random random = new Random();

        public OrderPlacementTask(String userName) {
            this.userName = userName;
        }

        @Override
        public void run() {
            System.out.println(userName + " начинает оформлять заказ.");
            try {
                simulateStep("выбирает товары", 100, 200);
                simulateStep("добавляет в корзину", 50, 100);
                simulateStep("переходит к оформлению", 80, 150);
                simulateStep("вводит данные для доставки", 120, 250);
                simulateStep("оплачивает заказ", 150, 300);

                System.out.println(userName + " успешно оформил заказ.\n");
            } catch (InterruptedException e) {
                System.out.println(userName + " был прерван во время оформления заказа.");
                Thread.currentThread().interrupt();
            }
        }
        /**
         * Вспомогательный метод для имитации шага теста с случайной задержкой.
         * @param stepName Название шага.
         * @param minDelay Минимальная задержка в мс.
         * @param maxDelay Максимальная задержка в мс.
         * @throws InterruptedException Если поток был прерван во время сна.
         */
        private void simulateStep(String stepName, int minDelay, int maxDelay) throws InterruptedException {
            int delay = random.nextInt(maxDelay - minDelay + 1) + minDelay;
            System.out.println(userName + " выполняет шаг: " + stepName + " (задержка: " + delay + " мс)");
            Thread.sleep(delay);
        }
    }

    public static void main(String[] args) {
        System.out.println("--- Запуск параллельных сценариев оформления заказа ---\n");

        ExecutorService executor = Executors.newFixedThreadPool(3);

        String[] users = {"Пользователь_1", "Пользователь_2", "Пользователь_3", "Пользователь_4", "Пользователь_5"};

        for (String user : users) {
            executor.submit(new OrderPlacementTask(user));
        }

        executor.shutdown();
        System.out.println("\nВсе задачи отправлены. Ожидание завершения...\n");

        try {
            if (!executor.awaitTermination(60, TimeUnit.SECONDS)) {
                System.err.println("Не все задачи завершились вовремя! Принудительное завершение.");
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            System.err.println("Ожидание завершения ExecutorService было прервано.");
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }

        System.out.println("--- Все сценарии оформления заказа завершены. ---");
    }
}
