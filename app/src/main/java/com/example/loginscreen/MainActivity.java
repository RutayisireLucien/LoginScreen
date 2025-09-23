package com.example.loginscreen;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    // Simple User model
    static class User {
        String email;
        String password;
        User(String email, String password) {
            this.email = email;
            this.password = password;
        }
    }

    private EditText emailEditText, passwordEditText;
    private Button loginButton;
    private List<User> users;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        emailEditText = findViewById(R.id.emailEditText);
        passwordEditText = findViewById(R.id.passwordEditText);
        loginButton = findViewById(R.id.loginButton);

        // Mock users
        users = new ArrayList<>();
        users.add(new User("luc@example.com", "lucien123"));
        users.add(new User("luci@example.com", "lucien123"));
        users.add(new User("lucie@example.com", "lucien123"));

        loginButton.setOnClickListener(v -> handleLogin());
    }

    private void handleLogin() {
        String email = emailEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString();

        if (TextUtils.isEmpty(email) || TextUtils.isEmpty(password)) {
            showToast("Please fill in all fields");
            return;
        }

        User foundUser = null;
        for (User u : users) {
            if (u.email.equalsIgnoreCase(email)) {
                foundUser = u;
                break;
            }
        }

        if (foundUser == null) {
            showToast("Email not found");
        } else if (!foundUser.password.equals(password)) {
            showToast("Incorrect password");
        } else {
            showToast("Login successful");
        }
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
