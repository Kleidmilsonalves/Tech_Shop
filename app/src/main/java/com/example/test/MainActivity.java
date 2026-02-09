package com.example.test;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ProductAdapter adapter;
    private List<Product> allProducts;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        sharedPreferences = getSharedPreferences("tech_shop_prefs", MODE_PRIVATE);

        setupSearch();
        loadProducts();
        setupNavigation();
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateTopBar();
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);
        bottomNavigationView.setSelectedItemId(R.id.nav_home);
    }

    private void updateTopBar() {
        boolean isLoggedIn = sharedPreferences.getBoolean("isLoggedIn", false);
        TextView topLoginButton = findViewById(R.id.top_login_button);

        if (isLoggedIn) {
            topLoginButton.setText("Sair"); // CORRIGIDO
            topLoginButton.setOnClickListener(v -> {
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.remove("isLoggedIn");
                editor.apply();
                updateTopBar();
            });
        } else {
            topLoginButton.setText("Entrar");
            topLoginButton.setOnClickListener(v -> startActivity(new Intent(this, LoginActivity.class)));
        }
    }

    private void setupSearch() {
        EditText searchBar = findViewById(R.id.search_bar);
        searchBar.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (allProducts != null) {
                    filter(s.toString());
                }
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void filter(String text) {
        List<Product> filteredList = new ArrayList<>();
        for (Product item : allProducts) {
            if (item.getName().toLowerCase().contains(text.toLowerCase())) {
                filteredList.add(item);
            }
        }
        if (adapter != null) {
            adapter.filterList(filteredList);
        }
    }

    private void loadProducts() {
        ProgressBar progressBar = findViewById(R.id.progress_bar);
        RecyclerView productList = findViewById(R.id.product_list);
        progressBar.setVisibility(View.VISIBLE);
        productList.setVisibility(View.GONE);

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            allProducts = ProductRepository.getInstance().getAllProducts();
            adapter = new ProductAdapter(allProducts, true);
            productList.setLayoutManager(new LinearLayoutManager(this));
            productList.setAdapter(adapter);

            progressBar.setVisibility(View.GONE);
            productList.setVisibility(View.VISIBLE);
        }, 1000);
    }

    private void setupNavigation() {
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);
        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                return true;
            }
            Intent intent = null;
            if (itemId == R.id.nav_categories) {
                intent = new Intent(this, CategoryActivity.class);
            } else if (itemId == R.id.nav_cart) {
                intent = new Intent(this, CartActivity.class);
            } else if (itemId == R.id.nav_account) {
                intent = new Intent(this, AccountActivity.class);
            }

            if (intent != null) {
                intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
                startActivity(intent);
                return true;
            }
            return false;
        });
    }
}
