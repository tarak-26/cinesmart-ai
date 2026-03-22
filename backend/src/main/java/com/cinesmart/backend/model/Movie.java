package com.cinesmart.backend.model;

public class Movie {

    private int id;
    private String title;
    private String genre;
    private String language;
    private int year;
    private double rating;
    private String director;
    private String description;
    private String posterUrl;

    // Constructor without poster
    public Movie(int id, String title, String genre, String language, int year,
                 double rating, String director, String description) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.language = language;
        this.year = year;
        this.rating = rating;
        this.director = director;
        this.description = description;
        this.posterUrl = "";
    }

    // Constructor with posterUrl
    public Movie(int id, String title, String genre, String language, int year,
                 double rating, String director, String description, String posterUrl) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.language = language;
        this.year = year;
        this.rating = rating;
        this.director = director;
        this.description = description;
        this.posterUrl = posterUrl;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getGenre() { return genre; }
    public String getLanguage() { return language; }
    public int getYear() { return year; }
    public double getRating() { return rating; }
    public String getDirector() { return director; }
    public String getDescription() { return description; }
    public String getPosterUrl() { return posterUrl; }

    public void setPosterUrl(String posterUrl) {
        this.posterUrl = posterUrl;
    }

    // AI/ML Features - Combined text for similarity calculation
    public String getFeatures() {
        return genre + " " + language + " " + director + " " + description;
    }

    // Get all genres as array for ML
    public String[] getGenreArray() {
        return genre.split(",");
    }
}