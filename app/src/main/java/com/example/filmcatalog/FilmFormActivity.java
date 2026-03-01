package com.example.filmcatalog;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class FilmFormActivity extends AppCompatActivity {

    private EditText editTitle, editGenre, editRating, editNotes;
    private Button btnSave, btnDelete;
    private DatabaseHelper dbHelper;
    private int filmId = -1; // -1 означает, что мы добавляем новый фильм

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_film_form);

        dbHelper = new DatabaseHelper(this);

        editTitle = findViewById(R.id.editTextTitle);
        editGenre = findViewById(R.id.editTextGenre);
        editRating = findViewById(R.id.editTextRating);
        editNotes = findViewById(R.id.editTextNotes);
        btnSave = findViewById(R.id.btnSave);
        btnDelete = findViewById(R.id.btnDelete);

        // Проверяем, был ли передан ID фильма (режим редактирования)
        Bundle extras = getIntent().getExtras();
        if (extras != null && extras.containsKey("film_id")) {
            filmId = extras.getInt("film_id");
            setTitle("Редактировать");
            loadFilmData(); // Загружаем данные фильма для редактирования
            btnDelete.setVisibility(View.VISIBLE); // Показываем кнопку удалить
        } else {
            setTitle("Новый фильм");
            btnDelete.setVisibility(View.GONE); // Прячем кнопку удалить
        }

        // Обработка сохранения
        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveFilm();
            }
        });

        // Обработка удаления
        btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                deleteFilm();
            }
        });
    }

    // Загрузка данных фильма в поля формы
    private void loadFilmData() {
        Film film = dbHelper.getFilm(filmId);
        if (film != null) {
            editTitle.setText(film.getTitle());
            editGenre.setText(film.getGenre());
            editRating.setText(String.valueOf(film.getRating()));
            editNotes.setText(film.getNotes());
        }
    }

    // Сохранение (добавление или обновление)
    private void saveFilm() {
        String title = editTitle.getText().toString().trim();
        String genre = editGenre.getText().toString().trim();
        String ratingStr = editRating.getText().toString().trim();
        String notes = editNotes.getText().toString().trim();

        // Простейшая валидация
        if (title.isEmpty() || genre.isEmpty() || ratingStr.isEmpty()) {
            Toast.makeText(this, "Заполните название, жанр и оценку", Toast.LENGTH_SHORT).show();
            return;
        }

        float rating;
        try {
            rating = Float.parseFloat(ratingStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Оценка должна быть числом", Toast.LENGTH_SHORT).show();
            return;
        }

        Film film = new Film(title, genre, rating, notes);

        if (filmId == -1) {
            // Добавляем новый
            dbHelper.addFilm(film);
            Toast.makeText(this, "Фильм добавлен", Toast.LENGTH_SHORT).show();
        } else {
            // Обновляем существующий
            film.setId(filmId);
            dbHelper.updateFilm(film);
            Toast.makeText(this, "Фильм обновлен", Toast.LENGTH_SHORT).show();
        }

        finish(); // Закрываем форму и возвращаемся к списку
    }

    // Удаление фильма
    private void deleteFilm() {
        if (filmId != -1) {
            dbHelper.deleteFilm(filmId);
            Toast.makeText(this, "Фильм удален", Toast.LENGTH_SHORT).show();
            finish();
        }
    }
}