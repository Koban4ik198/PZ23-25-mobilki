package com.example.pr23_25_medicapp_sviridov;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class CreatePatient extends AppCompatActivity {

    private Spinner spinnerGender;
    private EditText etFirstName, etMiddleName, etLastName, etBirthDate;
    private Button btnCreate;
    private TextView tvSkip;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_create_patient);

        // Инициализация View
        spinnerGender = findViewById(R.id.spinnerGender);
        etFirstName = findViewById(R.id.etFirstName);
        etMiddleName = findViewById(R.id.etMiddleName);
        etLastName = findViewById(R.id.etLastName);
        etBirthDate = findViewById(R.id.etBirthDate);
        btnCreate = findViewById(R.id.btnCreate);
        tvSkip = findViewById(R.id.tvSkip);

        // Настройка Spinner
        List<String> genderTypes = new ArrayList<>();
        genderTypes.add("Выберите расу"); // Пункт-заглушка
        genderTypes.add("Земной пони");
        genderTypes.add("Пегас");
        genderTypes.add("Единорог");
        genderTypes.add("Аликорн");

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, genderTypes);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerGender.setAdapter(adapter);

        // --- ЛОГИКА ВАЛИДАЦИИ В РЕАЛЬНОМ ВРЕМЕНИ ---

        // Создаем общий слушатель для проверки всех полей
        TextWatcher textWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                checkFieldsForEmptyValues();
            }
        };

        // Вешаем слушатель на все текстовые поля
        etFirstName.addTextChangedListener(textWatcher);
        etMiddleName.addTextChangedListener(textWatcher);
        etLastName.addTextChangedListener(textWatcher);
        etBirthDate.addTextChangedListener(textWatcher);

        // Для Spinner нужен отдельный слушатель
        spinnerGender.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                checkFieldsForEmptyValues();
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // Обработка кнопки "Пропустить"
        tvSkip.setOnClickListener(v -> navigateToNextScreen());

        // Обработка кнопки "Создать"
        btnCreate.setOnClickListener(v -> navigateToNextScreen());

        // Обработка системных отступов
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    // Метод проверки: активна кнопка или нет
    private void checkFieldsForEmptyValues() {
        String firstName = etFirstName.getText().toString().trim();
        String middleName = etMiddleName.getText().toString().trim();
        String lastName = etLastName.getText().toString().trim();
        String birthDate = etBirthDate.getText().toString().trim();
        String gender = spinnerGender.getSelectedItem().toString().trim();

        // Кнопка активна ТОЛЬКО если все поля не пустые И выбран не дефолтный пункт спиннера
        boolean isValid = !firstName.isEmpty() &&
                !middleName.isEmpty() &&
                !lastName.isEmpty() &&
                !birthDate.isEmpty() &&
                !gender.equals("Выберите расу");

        btnCreate.setEnabled(isValid);
    }

    private void navigateToNextScreen() {
        Intent intent = new Intent(CreatePatient.this, ScrollActivity.class);
        startActivity(intent);
    }
}