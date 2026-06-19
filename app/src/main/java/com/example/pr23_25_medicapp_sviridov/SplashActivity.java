package com.example.pr23_25_medicapp_sviridov;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Никакого setContentView! Фон берётся из темы.
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }
}