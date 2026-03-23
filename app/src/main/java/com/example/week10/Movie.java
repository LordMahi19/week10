package com.example.week10;

public class Movie {
    private String title;
    private Integer year;
    private String genre;
    private String posterResource;

    public Movie(String title, Integer year, String genre, String posterResource) {
        setTitle(title);
        setYear(year);
        setGenre(genre);
        setPosterResource(posterResource);
    }

    // Getters
    public String getTitle() { return title; }
    public Integer getYear() { return year; }
    public String getGenre() { return genre; }
    public String getPosterResource() { return posterResource; }

    // Setters with validation
    public void setTitle(String title) {
        this.title = (title != null && !title.trim().isEmpty()) ? title : "Unknown Title";
    }

    public void setYear(Integer year) {
        // Validation: Ensure year makes logical sense
        if (year != null && year >= 1888 && year <= 2100) { // First film was 1888
            this.year = year;
        } else {
            this.year = null; // Mark as unknown if invalid
        }
    }

    public void setGenre(String genre) {
        this.genre = (genre != null && !genre.trim().isEmpty()) ? genre : "Unknown Genre";
    }

    public void setPosterResource(String posterResource) {
        // String ID can be null or empty, handled by adapter placeholders
        this.posterResource = (posterResource != null && !posterResource.trim().isEmpty()) ? posterResource : null;
    }
}