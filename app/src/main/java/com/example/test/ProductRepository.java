package com.example.test;

import java.util.ArrayList;
import java.util.List;

public class ProductRepository {
    private static ProductRepository instance;
    private List<Product> productList;

    private ProductRepository() {
        productList = new ArrayList<>();
        // Lista de produtos únicos e funcionais
        productList.add(new Product("Notebook GamerX-Pro", "50.000$00", R.drawable.pc_sem_fundo, 1));
        productList.add(new Product("Tablet Android", "40.000$00", R.drawable.tabletee, 2));
        productList.add(new Product("iPhone 15 Pro", "150.000$00", R.drawable.mv17, 3));
        productList.add(new Product("Monitor 4kUltraX-Pro", "15.000$00", R.drawable.monitorr, 4));
        productList.add(new Product("Auscultadores Pro", "8.000$00", R.drawable.escutador, 5));
        productList.add(new Product("Keyboard RGB", "10.000$00", R.drawable.teclado, 6));
        productList.add(new Product("SSD NVMe 1TB", "9.000$00", R.drawable.ssdd, 7));
        productList.add(new Product("Placa de Video RTX 4060", "245.000$00", R.drawable.img, 7));
    }

    public static synchronized ProductRepository getInstance() {
        if (instance == null) {
            instance = new ProductRepository();
        }
        return instance;
    }

    public List<Product> getAllProducts() {
        return productList;
    }

    public List<Product> getProductsByCategoryId(int categoryId) {
        List<Product> filteredList = new ArrayList<>();
        for (Product product : productList) {
            if (product.getCategoryId() == categoryId) {
                filteredList.add(product);
            }
        }
        return filteredList;
    }
}
