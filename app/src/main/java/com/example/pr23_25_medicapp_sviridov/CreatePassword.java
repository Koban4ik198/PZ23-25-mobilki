package com.example.pr23_25_medicapp_sviridov;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class CreatePassword extends AppCompatActivity {

    private View[] indicators = new View[4];
    private StringBuilder password = new StringBuilder();
    private final int MAX_LENGTH = 4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_password);

        indicators[0] = findViewById(R.id.indicator1);
        indicators[1] = findViewById(R.id.indicator2);
        indicators[2] = findViewById(R.id.indicator3);
        indicators[3] = findViewById(R.id.indicator4);

        TextView tvSkip = findViewById(R.id.tvSkip);
        // ✅ ИЗМЕНЕНИЕ: теперь "Пропустить" ведёт сразу на CreatePatient
        tvSkip.setOnClickListener(v -> {
            startActivity(new Intent(this, CreatePatient.class));
            finish();
        });

        findViewById(R.id.btn1).setOnClickListener(v -> addDigit("1"));
        findViewById(R.id.btn2).setOnClickListener(v -> addDigit("2"));
        findViewById(R.id.btn3).setOnClickListener(v -> addDigit("3"));
        findViewById(R.id.btn4).setOnClickListener(v -> addDigit("4"));
        findViewById(R.id.btn5).setOnClickListener(v -> addDigit("5"));
        findViewById(R.id.btn6).setOnClickListener(v -> addDigit("6"));
        findViewById(R.id.btn7).setOnClickListener(v -> addDigit("7"));
        findViewById(R.id.btn8).setOnClickListener(v -> addDigit("8"));
        findViewById(R.id.btn9).setOnClickListener(v -> addDigit("9"));
        findViewById(R.id.btn0).setOnClickListener(v -> addDigit("0"));

        findViewById(R.id.btnDelete).setOnClickListener(v -> deleteLastDigit());
    }

    private void addDigit(String digit) {
        if (password.length() < MAX_LENGTH) {
            password.append(digit);
            updateIndicators();

            if (password.length() == MAX_LENGTH) {
                Intent intent = new Intent(this, CreatePatient.class);
                intent.putExtra("password", password.toString());
                startActivity(intent);
                finish();
            }
        }
    }

    private void deleteLastDigit() {
        if (password.length() > 0) {
            password.deleteCharAt(password.length() - 1);
            updateIndicators();
        }
    }

    private void updateIndicators() {
        int blueColor = Color.parseColor("#2196F3");
        int strokeWidthPx = 3;

        for (int i = 0; i < MAX_LENGTH; i++) {
            GradientDrawable drawable = (GradientDrawable) indicators[i].getBackground();
            if (drawable == null) {
                drawable = new GradientDrawable();
                drawable.setShape(GradientDrawable.OVAL);
                indicators[i].setBackground(drawable);
            }

            if (i < password.length()) {
                drawable.setColor(blueColor);
                drawable.setStroke(strokeWidthPx, Color.TRANSPARENT);
            } else {
                drawable.setColor(Color.WHITE);
                drawable.setStroke(strokeWidthPx, blueColor);
            }
        }
    }
}