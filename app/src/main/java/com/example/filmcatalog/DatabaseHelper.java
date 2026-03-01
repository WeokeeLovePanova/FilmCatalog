package com.example.filmcatalog;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "film_catalog.db";
    private static final int DATABASE_VERSION = 1;

    // Имя таблицы и колонки
    public static final String TABLE_FILMS = "films";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_TITLE = "title";
    public static final String COLUMN_GENRE = "genre";
    public static final String COLUMN_RATING = "rating";
    public static final String COLUMN_NOTES = "notes";

    // SQL запрос для создания таблицы
    private static final String CREATE_TABLE_FILMS = "CREATE TABLE " + TABLE_FILMS + "("
            + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + COLUMN_TITLE + " TEXT,"
            + COLUMN_GENRE + " TEXT,"
            + COLUMN_RATING + " REAL,"
            + COLUMN_NOTES + " TEXT" + ")";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_FILMS);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_FILMS);
        onCreate(db);
    }

    // --- МЕТОДЫ ДЛЯ РАБОТЫ С ДАННЫМИ (3 действия) ---

    // 1. ДОБАВЛЕНИЕ
    public void addFilm(Film film) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TITLE, film.getTitle());
        values.put(COLUMN_GENRE, film.getGenre());
        values.put(COLUMN_RATING, film.getRating());
        values.put(COLUMN_NOTES, film.getNotes());
        db.insert(TABLE_FILMS, null, values);
        db.close();
    }

    // 2. ПОЛУЧЕНИЕ ВСЕХ (для списка)
    public List<Film> getAllFilms() {
        List<Film> filmList = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_FILMS;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                Film film = new Film();
                film.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)));
                film.setTitle(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TITLE)));
                film.setGenre(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_GENRE)));
                film.setRating(cursor.getFloat(cursor.getColumnIndexOrThrow(COLUMN_RATING)));
                film.setNotes(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NOTES)));
                filmList.add(film);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return filmList;
    }

    // 3. ПОЛУЧЕНИЕ ОДНОГО (для редактирования)
    public Film getFilm(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_FILMS, new String[]{COLUMN_ID, COLUMN_TITLE, COLUMN_GENRE, COLUMN_RATING, COLUMN_NOTES},
                COLUMN_ID + "=?", new String[]{String.valueOf(id)}, null, null, null, null);

        Film film = null;
        if (cursor != null && cursor.moveToFirst()) {
            film = new Film();
            film.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)));
            film.setTitle(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TITLE)));
            film.setGenre(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_GENRE)));
            film.setRating(cursor.getFloat(cursor.getColumnIndexOrThrow(COLUMN_RATING)));
            film.setNotes(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NOTES)));
            cursor.close();
        }
        db.close();
        return film;
    }

    // 4. ОБНОВЛЕНИЕ
    public int updateFilm(Film film) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TITLE, film.getTitle());
        values.put(COLUMN_GENRE, film.getGenre());
        values.put(COLUMN_RATING, film.getRating());
        values.put(COLUMN_NOTES, film.getNotes());
        return db.update(TABLE_FILMS, values, COLUMN_ID + " = ?",
                new String[]{String.valueOf(film.getId())});
    }

    // 5. УДАЛЕНИЕ
    public void deleteFilm(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_FILMS, COLUMN_ID + " = ?",
                new String[]{String.valueOf(id)});
        db.close();
    }
}