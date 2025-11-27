package org.example.order.threads;

import java.util.List;

public class ThreadManager {
    public static void runInParallel(List<Runnable> tasks) {
        for (Runnable task : tasks) {
            Thread thread = new Thread(() -> {
                try {
                    task.run();
                } catch (Exception e) {
                    System.out.println("Помилка під час обробки: " + e.getMessage());
                }
            });
            thread.start();
        }
    }
}