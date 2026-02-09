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

public class RegisterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        EditText nameInput = findViewById(R.id.name_input);
        EditText emailInput = findViewById(R.id.email_input);
        EditText passwordInput = findViewById(R.id.password_input);
        Button createAccountButton = findViewById(R.id.create_account_button);
        TextView loginTextButton = findViewById(R.id.login_text_button);

        createAccountButton.setOnClickListener(v -> {
            String name = nameInput.getText().toString();
            String email = emailInput.getText().toString();
            String password = passwordInput.getText().toString();

            if (TextUtils.isEmpty(name) || TextUtils.isEmpty(email) || TextUtils.isEmpty(password)) {
                Toast.makeText(this, "Por favor, preencha todos os campos", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!email.endsWith("@gmail.com") && !email.endsWith("@us.edu.cv")) {
                Toast.makeText(this, "Por favor, use um e-mail com a extensão @gmail.com ou @us.edu.cv", Toast.LENGTH_SHORT).show();
                return;
            }

            // Lógica de RESET: Limpa os dados antigos e salva os novos
            SharedPreferences sharedPreferences = getSharedPreferences("tech_shop_prefs", MODE_PRIVATE);
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.clear(); // Limpa completamente os dados antigos e corrompidos
            editor.putString("userName", name);
            editor.putString("userEmail", email);
            editor.putString("userPassword", password); // Em um app real, use criptografia!
            editor.putBoolean("isLoggedIn", true);
            editor.apply();

            Toast.makeText(this, "Conta criada com sucesso!", Toast.LENGTH_SHORT).show();

            // Navega para a tela principal, limpando o histórico
            Intent intent = new Intent(this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });

        loginTextButton.setOnClickListener(v -> {
            finish(); // Volta para a tela de login
        });
    }
}
