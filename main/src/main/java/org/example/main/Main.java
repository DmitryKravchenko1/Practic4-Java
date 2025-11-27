package org.example.main;

import com.github.javafaker.Faker;
import org.example.order.processing.*;
import org.example.order.storage.OrderStorage;
import org.example.order.threads.ThreadManager;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        OrderStorage storage = initStorage();
        List<Runnable> tasks = createTasks(storage);

        ThreadManager.runInParallel(tasks);
    }

    public static OrderStorage initStorage() {
        Faker faker = new Faker();
        OrderStorage storage = new OrderStorage();

        Clothing firstItem = Clothing.builder()
                .name(faker.commerce().productName())
                .material(faker.commerce().material())
                .build();

        Electronics secondItem = Electronics.builder()
                .name(faker.commerce().productName())
                .brand(faker.company().name())
                .build();

        storage.addProduct(firstItem);
        storage.addProduct(secondItem);

        return storage;
    }

    public static List<Runnable> createTasks(OrderStorage storage) {
        List<Runnable> tasks = new ArrayList<>();
        storage.getProducts().forEach(product -> {
            OrderProcessor<?> processor = new OrderProcessor<>(product);
            tasks.add(processor::process);
        });
        return tasks;
    }
}