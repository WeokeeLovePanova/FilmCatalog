package com.example.filmcatalog;

public class Film {
    private int id;
    private String title;
    private String genre;
    private float rating;
    private String notes;

    // Конструкторы
    public Film() {}

    public Film(String title, String genre, float rating, String notes) {
        this.title = title;
        this.genre = genre;
        this.rating = rating;
        this.notes = notes;
    }

    // Геттеры и Сеттеры
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public float getRating() { return rating; }
    public void setRating(float rating) { this.rating = rating; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}