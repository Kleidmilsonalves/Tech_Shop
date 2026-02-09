package com.example.test;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class CartActivity extends AppCompatActivity {

    private CartAdapter adapter;
    private RecyclerView cartList;
    private Button checkoutButton;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        sharedPreferences = getSharedPreferences("tech_shop_prefs", MODE_PRIVATE);

        cartList = findViewById(R.id.cart_list);
        cartList.setLayoutManager(new LinearLayoutManager(this));

        checkoutButton = findViewById(R.id.checkout_button);
        checkoutButton.setOnClickListener(v -> {
            if (sharedPreferences.getBoolean("isLoggedIn", false)) {
                Cart.getInstance().clearCart();
                updateCartUI();
                Toast.makeText(CartActivity.this, "Compra finalizada com sucesso!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Por favor, faça login para finalizar a compra", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(this, LoginActivity.class));
            }
        });

        setupSearch();
        setupNavigation();
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateCartUI();
        updateTopBar();
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);
        bottomNavigationView.setSelectedItemId(R.id.nav_cart);
    }

    private void updateTopBar() {
        boolean isLoggedIn = sharedPreferences.getBoolean("isLoggedIn", false);
        TextView topLoginButton = findViewById(R.id.top_login_button);

        if (isLoggedIn) {
            topLoginButton.setText("Sair");
            topLoginButton.setOnClickListener(v -> {
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.remove("isLoggedIn");
                editor.apply();
                updateCartUI();
                updateTopBar();
            });
        } else {
            topLoginButton.setText("Entrar");
            topLoginButton.setOnClickListener(v -> startActivity(new Intent(this, LoginActivity.class)));
        }
    }

    private void updateCartUI() {
        boolean isLoggedIn = sharedPreferences.getBoolean("isLoggedIn", false);

        if (isLoggedIn) {
            checkoutButton.setEnabled(true);
            checkoutButton.setAlpha(1.0f);
        } else {
            checkoutButton.setEnabled(false);
            checkoutButton.setAlpha(0.5f);
        }

        adapter = new CartAdapter(Cart.getInstance().getCartItems(), isLoggedIn);
        cartList.setAdapter(adapter);
    }

    private void setupSearch() {
        EditText searchBar = findViewById(R.id.search_bar);
        searchBar.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filter(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void filter(String text) {
        boolean isLoggedIn = sharedPreferences.getBoolean("isLoggedIn", false);
        List<Map.Entry<Product, Integer>> fullList = Cart.getInstance().getCartItems();
        List<Map.Entry<Product, Integer>> filteredList = new ArrayList<>();
        for (Map.Entry<Product, Integer> entry : fullList) {
            if (entry.getKey().getName().toLowerCase().contains(text.toLowerCase())) {
                filteredList.add(entry);
            }
        }
        adapter = new CartAdapter(filteredList, isLoggedIn);
        cartList.setAdapter(adapter);
    }

    private void setupNavigation() {
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);
        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_cart) {
                return true;
            }
            Intent intent = null;
            if (itemId == R.id.nav_home) {
                intent = new Intent(this, MainActivity.class);
            } else if (itemId == R.id.nav_categories) {
                intent = new Intent(this, CategoryActivity.class);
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
