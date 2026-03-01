package com.example.filmcatalog;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import java.util.List;

public class FilmAdapter extends ArrayAdapter<Film> {

    private Context context;
    private List<Film> films;

    public FilmAdapter(Context context, List<Film> films) {
        super(context, R.layout.item_film, films);
        this.context = context;
        this.films = films;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_film, parent, false);
        }

        Film film = films.get(position);

        TextView titleView = convertView.findViewById(R.id.textViewTitle);
        TextView genreRatingView = convertView.findViewById(R.id.textViewGenreRating);

        titleView.setText(film.getTitle());
        genreRatingView.setText(film.getGenre() + " | Оценка: " + film.getRating());

        return convertView;
    }
}
