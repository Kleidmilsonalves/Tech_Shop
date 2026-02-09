package com.example.test;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        EditText emailInput = findViewById(R.id.email_input);
        EditText passwordInput = findViewById(R.id.password_input);
        Button loginButton = findViewById(R.id.login_button);
        TextView createAccountButton = findViewById(R.id.create_account_button);

        loginButton.setOnClickListener(v -> {
            SharedPreferences sharedPreferences = getSharedPreferences("tech_shop_prefs", MODE_PRIVATE);
            String savedEmail = sharedPreferences.getString("userEmail", null);
            String savedPassword = sharedPreferences.getString("userPassword", null);

            String enteredEmail = emailInput.getText().toString();
            String enteredPassword = passwordInput.getText().toString();

            if (savedEmail == null) {
                Toast.makeText(this, "Nenhuma conta encontrada. Por favor, crie uma.", Toast.LENGTH_LONG).show();
                return;
            }

            if (TextUtils.isEmpty(enteredEmail) || TextUtils.isEmpty(enteredPassword)) {
                Toast.makeText(this, "Por favor, preencha todos os campos", Toast.LENGTH_SHORT).show();
                return;
            }

            if (enteredEmail.equals(savedEmail) && enteredPassword.equals(savedPassword)) {
                // Credenciais corretas
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putBoolean("isLoggedIn", true);
                editor.apply();
                Toast.makeText(this, "Login bem-sucedido!", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                // Credenciais incorretas
                Toast.makeText(this, "E-mail ou senha inválidos", Toast.LENGTH_SHORT).show();
            }
        });

        createAccountButton.setOnClickListener(v -> {
            startActivity(new Intent(LoginActivity.this, RegisterActivity.class));
        });
    }
}
