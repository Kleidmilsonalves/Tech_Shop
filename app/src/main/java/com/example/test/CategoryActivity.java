package com.example.test;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

public class CategoryActivity extends AppCompatActivity {

    private SharedPreferences sharedPreferences;
    private CategoryAdapter adapter;
    private List<Category> allCategories;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category);

        sharedPreferences = getSharedPreferences("tech_shop_prefs", MODE_PRIVATE);

        setupCategories();
        setupSearch();
        setupNavigation();
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateTopBar();
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);
        bottomNavigationView.setSelectedItemId(R.id.nav_categories);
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
                updateTopBar();
            });
        } else {
            topLoginButton.setText("Entrar");
            topLoginButton.setOnClickListener(v -> startActivity(new Intent(this, LoginActivity.class)));
        }
    }

    private void setupCategories() {
        RecyclerView categoriesGrid = findViewById(R.id.categories_grid);
        categoriesGrid.setLayoutManager(new GridLayoutManager(this, 2));

        allCategories = new ArrayList<>();
        allCategories.add(new Category(1, "Notebook", R.drawable.pc_sem_fundo));
        allCategories.add(new Category(2, "Tablets", R.drawable.tabletee));
        allCategories.add(new Category(3, "Telemóveis", R.drawable.mv17));
        allCategories.add(new Category(4, "Monitores", R.drawable.monitorr));
        allCategories.add(new Category(5, "Auscultadores", R.drawable.escutador));
        allCategories.add(new Category(6, "Teclados", R.drawable.teclado));
        allCategories.add(new Category(7, "Componentes e Armazenamento", R.drawable.img));

        adapter = new CategoryAdapter(allCategories, category -> {
            Intent intent = new Intent(CategoryActivity.this, ProductListActivity.class);
            intent.putExtra("categoryId", category.getId());
            startActivity(intent);
        });
        categoriesGrid.setAdapter(adapter);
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
        List<Category> filteredList = new ArrayList<>();
        for (Category item : allCategories) {
            if (item.getName().toLowerCase().contains(text.toLowerCase())) {
                filteredList.add(item);
            }
        }
        if (adapter != null) {
            adapter.filterList(filteredList);
        }
    }

    private void setupNavigation() {
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);
        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_categories) {
                return true;
            }
            Intent intent = null;
            if (itemId == R.id.nav_home) {
                intent = new Intent(this, MainActivity.class);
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
