package com.example.mycakestore.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.WindowManager;

import com.example.mycakestore.R;
import com.example.mycakestore.activities.LearnigAPP.LearningHomeScreen;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class SplashActivity extends AppCompatActivity {

    private FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // transparent status bar
        getWindow().setFlags(
                WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
                WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS
        );

        // Initialize FirebaseAuth
        auth = FirebaseAuth.getInstance();

        // Thread to delay and check login
        new Thread(() -> {
            try {
                Thread.sleep(3000); // 3 seconds delay
            } catch (InterruptedException e) {
                e.printStackTrace();
            } finally {
                FirebaseUser currentUser = auth.getCurrentUser();

                Intent intent;
                if (currentUser != null) {
                    // User is signed in, go to home screen
                    intent = new Intent(SplashActivity.this, LearningHomeScreen.class);
                } else {
                    // User not signed in, go to registration
                    intent = new Intent(SplashActivity.this, RegistrationActivity.class);
                }

                startActivity(intent);
                finish(); // close splash activity
            }
        }).start();
    }
}