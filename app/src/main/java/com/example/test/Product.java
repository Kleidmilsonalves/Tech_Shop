package com.example.test;

public class Product {
    private String name;
    private String price;
    private int imageResource;
    private int categoryId;

    public Product(String name, String price, int imageResource, int categoryId) {
        this.name = name;
        this.price = price;
        this.imageResource = imageResource;
        this.categoryId = categoryId;
    }

    public String getName() {
        return name;
    }

    public String getPrice() {
        return price;
    }

    public int getImageResource() {
        return imageResource;
    }

    public int getCategoryId() {
        return categoryId;
    }
}
