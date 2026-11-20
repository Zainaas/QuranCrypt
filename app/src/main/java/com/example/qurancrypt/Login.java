package com.example.qurancrypt;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Login extends AppCompatActivity {

    EditText usernameInput, passwordInput;
    Button loginButton, skipButton;
    TextView loginMessage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        usernameInput = findViewById(R.id.usernameInput);
        passwordInput = findViewById(R.id.passwordInput);
        loginButton = findViewById(R.id.loginButton);
        skipButton = findViewById(R.id.skipButton);
        loginMessage = findViewById(R.id.loginMessage);

        loginButton.setOnClickListener(v -> {
            String username = usernameInput.getText().toString();
            String password = passwordInput.getText().toString();

            //check if username and password are correct
            if (username.equals("admin") && password.equals("1234")) {
                startActivity(new Intent(this, MainActivity.class));
                finish(); //close login so user cannot return using back button
            } else {
                //display error message if username/password incorrect
                loginMessage.setText("Invalid Username or Password");
            }
        });

        //when skip button is pressed, open mainactivity without login
        skipButton.setOnClickListener(v -> {
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });
    }
}