package com.example.test;

import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.content.ContextCompat;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class AccountActivity extends AppCompatActivity {

    private SharedPreferences sharedPreferences;
    private View.OnClickListener loginClickListener;
    private Button darkThemeButton, lightThemeButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_account);

        sharedPreferences = getSharedPreferences("tech_shop_prefs", MODE_PRIVATE);

        // Find Views
        darkThemeButton = findViewById(R.id.dark_theme_button);
        lightThemeButton = findViewById(R.id.light_theme_button);

        // Listeners
        loginClickListener = v -> startActivity(new Intent(AccountActivity.this, LoginActivity.class));
        findViewById(R.id.top_login_button).setOnClickListener(loginClickListener);
        findViewById(R.id.bottom_login_button).setOnClickListener(loginClickListener);

        darkThemeButton.setOnClickListener(v -> saveAndApplyTheme(AppCompatDelegate.MODE_NIGHT_YES));
        lightThemeButton.setOnClickListener(v -> saveAndApplyTheme(AppCompatDelegate.MODE_NIGHT_NO));

        findViewById(R.id.my_orders_button).setOnClickListener(v -> {
            Intent intent = new Intent(this, CartActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
            startActivity(intent);
        });

        setupNavigation();
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateUI();
        updateThemeButtons();
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);
        bottomNavigationView.setSelectedItemId(R.id.nav_account);
    }

    private void saveAndApplyTheme(int themeMode) {
        if (AppCompatDelegate.getDefaultNightMode() != themeMode) {
            AppCompatDelegate.setDefaultNightMode(themeMode);
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putInt("theme_mode", themeMode);
            editor.apply();
            recreate();
        }
    }

    private void updateThemeButtons() {
        int currentNightMode = getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
        if (currentNightMode == Configuration.UI_MODE_NIGHT_YES) {
            darkThemeButton.setBackgroundColor(Color.BLACK);
            darkThemeButton.setTextColor(Color.WHITE);
            lightThemeButton.setBackgroundColor(ContextCompat.getColor(this, R.color.button_dark_unselected));
            lightThemeButton.setTextColor(Color.WHITE);
        } else {
            lightThemeButton.setBackgroundColor(Color.WHITE);
            lightThemeButton.setTextColor(Color.BLACK);
            darkThemeButton.setBackgroundColor(Color.parseColor("#D3D3D3"));
            darkThemeButton.setTextColor(Color.BLACK);
        }
    }

    private void updateUI() {
        boolean isLoggedIn = sharedPreferences.getBoolean("isLoggedIn", false);
        String userName = sharedPreferences.getString("userName", "");

        TextView accountStatusText = findViewById(R.id.account_status_text);
        Button profileActionButton = findViewById(R.id.profile_action_button);
        Button bottomLoginButton = findViewById(R.id.bottom_login_button);
        TextView topLoginButton = findViewById(R.id.top_login_button);

        if (isLoggedIn) {
            accountStatusText.setText("Bem-vindo, " + userName + "!");
            profileActionButton.setText("Ver Perfil");
            profileActionButton.setOnClickListener(null);

            bottomLoginButton.setVisibility(View.GONE);
            topLoginButton.setText("Sair"); // CORRIGIDO
            topLoginButton.setOnClickListener(v -> {
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.remove("isLoggedIn");
                editor.apply();
                updateUI();
            });
        } else {
            accountStatusText.setText("Sem conta adicionada!");
            profileActionButton.setText("Criar Conta");
            profileActionButton.setOnClickListener(v -> startActivity(new Intent(this, RegisterActivity.class)));

            bottomLoginButton.setVisibility(View.VISIBLE);
            topLoginButton.setText("Entrar");
            topLoginButton.setOnClickListener(loginClickListener);
        }
    }

    private void setupNavigation() {
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);
        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_account) {
                return true;
            }
            Intent intent = null;
            if (itemId == R.id.nav_home) {
                intent = new Intent(this, MainActivity.class);
            } else if (itemId == R.id.nav_categories) {
                intent = new Intent(this, CategoryActivity.class);
            } else if (itemId == R.id.nav_cart) {
                intent = new Intent(this, CartActivity.class);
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
