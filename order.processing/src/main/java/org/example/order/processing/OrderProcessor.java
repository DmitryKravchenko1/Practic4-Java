package org.example.order.processing;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class OrderProcessor<T extends Product> {
    private final T product;

    public void process() {
        System.out.println("Processing order for product: " + product.getName());
        if (product instanceof Electronics electronics) {
            System.out.println("Electronics brand: " + electronics.getBrand());
        } else if (product instanceof Clothing clothing) {
            System.out.println("Clothing material: " + clothing.getMaterial());
        } else {
            throw new UnknownProductTypeException("Unsupported product type: " + product.getClass());
        }
    }
}