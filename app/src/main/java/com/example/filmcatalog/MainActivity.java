package com.example.filmcatalog;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ListView listViewFilms;
    private Button btnAdd;
    private DatabaseHelper dbHelper;
    private FilmAdapter adapter;
    private List<Film> filmList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DatabaseHelper(this);
        listViewFilms = findViewById(R.id.listViewFilms);
        btnAdd = findViewById(R.id.btnAdd);

        // Загрузка данных из БД
        loadFilms();

        // Клик на кнопку "Добавить"
        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, FilmFormActivity.class);
                startActivity(intent);
            }
        });

        // Клик на элемент списка (для просмотра/редактирования)
        listViewFilms.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Film selectedFilm = filmList.get(position);
                Intent intent = new Intent(MainActivity.this, FilmFormActivity.class);
                intent.putExtra("film_id", selectedFilm.getId()); // Передаем ID фильма
                startActivity(intent);
            }
        });
    }

    private void loadFilms() {
        filmList = dbHelper.getAllFilms();
        adapter = new FilmAdapter(this, filmList);
        listViewFilms.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Обновляем список, когда возвращаемся на этот экран
        loadFilms();
    }
}