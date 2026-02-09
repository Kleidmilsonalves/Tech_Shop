package com.example.test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Cart {
    private static Cart instance;
    private Map<Product, Integer> productQuantities;

    private Cart() {
        productQuantities = new HashMap<>();
    }

    public static synchronized Cart getInstance() {
        if (instance == null) {
            instance = new Cart();
        }
        return instance;
    }

    public void addProduct(Product product) {
        if (productQuantities.containsKey(product)) {
            productQuantities.put(product, productQuantities.get(product) + 1);
        } else {
            productQuantities.put(product, 1);
        }
    }

    public void removeProduct(Product product) {
        if (productQuantities.containsKey(product)) {
            if (productQuantities.get(product) > 1) {
                productQuantities.put(product, productQuantities.get(product) - 1);
            } else {
                productQuantities.remove(product);
            }
        }
    }

    public void removeProductCompletely(Product product) {
        productQuantities.remove(product);
    }

    public List<Map.Entry<Product, Integer>> getCartItems() {
        return new ArrayList<>(productQuantities.entrySet());
    }

    public void clearCart() {
        productQuantities.clear();
    }
}
