package com.example.pr23_25_medicapp_sviridov;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.List;

public class ScrollActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private MyAdapter adapter;
    private List<TestItem> allItems = new ArrayList<>();
    private TextView tvPopular, tvCovid, tvComplex;
    private EditText searchInput;

    // Текущая категория
    private String currentCategory = "popular";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scroll);

        // 1. Находим элементы
        recyclerView = findViewById(R.id.recyclerView);
        searchInput = findViewById(R.id.etSearch);
        tvPopular = findViewById(R.id.tvPopular);
        tvCovid = findViewById(R.id.tvCovid);
        tvComplex = findViewById(R.id.tvComplex);

        // 2. Заполняем тестовыми данными
        allItems.add(new TestItem("ПЦР-тест на определение РНК коронавируса стандартный", "2 дня", "1800 ₽", "popular"));
        allItems.add(new TestItem("Клинический анализ крови с лейкоцитарной формулировкой", "1 день", "690 ₽", "popular"));
        allItems.add(new TestItem("Биохимический анализ крови, базовый", "1 день", "2440 ₽", "popular"));
        allItems.add(new TestItem("СОЭ (венозная кровь)", "1 день", "350 ₽", "complex"));
        allItems.add(new TestItem("Тест на антитела к COVID-19 IgM", "1 день", "1200 ₽", "covid"));
        allItems.add(new TestItem("Экспресс-тест на антиген COVID-19", "15 минут", "1500 ₽", "covid"));

        // 3. Настраиваем RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new MyAdapter();  // Создаем без аргументов
        adapter.updateList(getFilteredList());  // Загружаем список // Показываем сразу популярные
        recyclerView.setAdapter(adapter);

        // 4. Обработка нажатий на вкладки
        tvPopular.setOnClickListener(v -> { currentCategory = "popular"; updateTabs(); });
        tvCovid.setOnClickListener(v -> { currentCategory = "covid"; updateTabs(); });
        tvComplex.setOnClickListener(v -> { currentCategory = "complex"; updateTabs(); });

        // 5. Обработка поиска
        searchInput.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                adapter.updateList(getFilteredList(s.toString())); // Фильтруем при вводе
            }
            @Override public void afterTextChanged(Editable s) {}
        });

        updateTabs(); // Применяем стили вкладок первый раз
    }

    // Метод для применения фильтра
    private List<TestItem> getFilteredList() {
        return getFilteredList("");
    }

    private List<TestItem> getFilteredList(String query) {
        List<TestItem> filtered = new ArrayList<>();
        for (TestItem item : allItems) {
            // Фильтр по категории и поиску (регистронезависимо)
            if (item.category.equals(currentCategory) &&
                    item.title.toLowerCase().contains(query.toLowerCase())) {
                filtered.add(item);
            }
        }
        return filtered;
    }

    // Метод для переключения вкладок
    private void updateTabs() {
        // Сброс стилей вкладок
        resetTabs();

        if ("popular".equals(currentCategory)) {
            tvPopular.setBackgroundResource(R.drawable.bg_tab_active);
            tvPopular.setTextColor(getColor(android.R.color.white));
        } else if ("covid".equals(currentCategory)) {
            tvCovid.setBackgroundResource(R.drawable.bg_tab_active);
            tvCovid.setTextColor(getColor(android.R.color.white));
        } else if ("complex".equals(currentCategory)) {
            tvComplex.setBackgroundResource(R.drawable.bg_tab_active);
            tvComplex.setTextColor(getColor(android.R.color.white));
        }

        // Обновляем список
        adapter.updateList(getFilteredList());
    }

    private void resetTabs() {
        tvPopular.setBackgroundResource(R.drawable.bg_tab_inactive);
        tvPopular.setTextColor(getColor(android.R.color.darker_gray));
        tvCovid.setBackgroundResource(R.drawable.bg_tab_inactive);
        tvCovid.setTextColor(getColor(android.R.color.darker_gray));
        tvComplex.setBackgroundResource(R.drawable.bg_tab_inactive);
        tvComplex.setTextColor(getColor(android.R.color.darker_gray));
    }

    // ------ ВСПОМОГАТЕЛЬНЫЕ КЛАССЫ (ВНУТРИ ОСНОВНОГО) ------

    // Модель данных
    static class TestItem {
        String title, days, price, category;
        public TestItem(String title, String days, String price, String category) {
            this.title = title; this.days = days; this.price = price; this.category = category;
        }
    }

    // Адаптер
    static class MyAdapter extends RecyclerView.Adapter<MyAdapter.ViewHolder> {
        List<TestItem> items = new ArrayList<>();

        public void updateList(List<TestItem> newList) {
            this.items = newList;
            notifyDataSetChanged();
        }

        @NonNull @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_test, parent, false);
            return new ViewHolder(v);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            TestItem item = items.get(position);
            holder.title.setText(item.title);
            holder.days.setText(item.days);
            holder.price.setText(item.price);
        }

        @Override
        public int getItemCount() { return items.size(); }

        static class ViewHolder extends RecyclerView.ViewHolder {
            TextView title, days, price;
            MaterialButton btnAdd;
            public ViewHolder(@NonNull View v) {
                super(v);
                title = v.findViewById(R.id.tv_title);
                days = v.findViewById(R.id.tv_days);
                price = v.findViewById(R.id.tv_price);
                btnAdd = v.findViewById(R.id.btn_add);
            }
        }
    }
}