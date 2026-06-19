package com.example.pr23_25_medicapp_sviridov;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class CodeActivity extends AppCompatActivity {

    private EditText et1, et2, et3, et4;
    private TextView tvTimer;
    private Button btnResend;
    private CountDownTimer countDownTimer;
    private String correctCode = "1234"; // Начальный код

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_code);

        ImageButton btnBack = findViewById(R.id.btnBack);
        et1 = findViewById(R.id.et1);
        et2 = findViewById(R.id.et2);
        et3 = findViewById(R.id.et3);
        et4 = findViewById(R.id.et4);
        tvTimer = findViewById(R.id.tvTimer);
        btnResend = findViewById(R.id.btnResend);
        btnResend.setVisibility(View.GONE);
        btnResend.setOnClickListener(v -> {
            int newCode = (int)(Math.random() * 9000) + 1000;
            correctCode = String.valueOf(newCode);

            // ЗАМЕНА: Показываем окно с новым кодом вместо Toast
            showCodeDialog(correctCode);

            btnResend.setVisibility(View.GONE);
            startTimer();
            clearFields();
        });

        btnBack.setOnClickListener(v -> finish());

        // Запускаем таймер
        startTimer();

        // Показываем окно с кодом при запуске (имитация письма)
        showCodeDialog(correctCode);

        // Настраиваем перемещение фокуса
        setupTextWatchers();
    }

    private void startTimer() {
        if (countDownTimer != null) countDownTimer.cancel();

        countDownTimer = new CountDownTimer(59000, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                long seconds = millisUntilFinished / 1000;
                tvTimer.setText("Отправить код повторно можно\nбудет через " + seconds + " секунд");
            }

            @Override
            public void onFinish() {
                tvTimer.setText("Код не пришёл?");
                btnResend.setVisibility(View.VISIBLE);
            }
        }.start();
    }

    private void clearFields() {
        et1.setText("");
        et2.setText("");
        et3.setText("");
        et4.setText("");
        et1.requestFocus();
    }

    private void setupTextWatchers() {
        TextWatcher watcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (s.length() == 1) {
                    if (et1.getText().length() == 1 && et1.hasFocus()) {
                        et2.requestFocus();
                    } else if (et2.getText().length() == 1 && et2.hasFocus()) {
                        et3.requestFocus();
                    } else if (et3.getText().length() == 1 && et3.hasFocus()) {
                        et4.requestFocus();
                    } else if (et4.getText().length() == 1 && et4.hasFocus()) {
                        checkCode();
                    }
                }
            }

            @Override
            public void afterTextChanged(Editable s) {}
        };

        et1.addTextChangedListener(watcher);
        et2.addTextChangedListener(watcher);
        et3.addTextChangedListener(watcher);
        et4.addTextChangedListener(watcher);
    }

    private void showCodeDialog(String code) {
        new AlertDialog.Builder(this)
                .setTitle("Код подтверждения")
                .setMessage("Ваш код: " + code)
                .setPositiveButton("OK", null)
                .setCancelable(false)
                .show();
    }

    private void checkCode() {
        String enteredCode = et1.getText().toString() +
                et2.getText().toString() +
                et3.getText().toString() +
                et4.getText().toString();

        if (enteredCode.equals(correctCode)) {
            Toast.makeText(this, "Код верный! Переход...", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(CodeActivity.this, CreatePassword.class);
            intent.putExtra("generated_password", correctCode);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(this, "Неверный код. Попробуйте снова.", Toast.LENGTH_SHORT).show();
            clearFields();
        }
    }
}