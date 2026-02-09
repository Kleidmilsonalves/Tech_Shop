package com.example.test;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ProductListActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_list);

        int categoryId = getIntent().getIntExtra("categoryId", -1);

        RecyclerView productList = findViewById(R.id.product_list);
        productList.setLayoutManager(new LinearLayoutManager(this));

        List<Product> products = ProductRepository.getInstance().getProductsByCategoryId(categoryId);

        ProductAdapter adapter = new ProductAdapter(products, true); // Navegar para o carrinho
        productList.setAdapter(adapter);
    }
}
