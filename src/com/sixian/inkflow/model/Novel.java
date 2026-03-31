package com.sixian.inkflow.model;

public final class Novel extends MediaItem {

    private final int pageCount;
    private final String genre;

    public Novel(String title, String author, Double rating, int pageCount, String genre) {
        super(title, author, rating);
        if (pageCount <= 0) {
            throw new IllegalArgumentException("Page count must be positive, got: " + pageCount);
        }
        if (genre == null || genre.isBlank()) {
            throw new IllegalArgumentException("Genre must not be null or blank");
        }
        this.pageCount = pageCount;
        this.genre = genre;
    }

    public String getGenre() { return genre; }

    public int getPageCount() { return pageCount; }

    @Override
    public String getMediaType() { return "Novel"; }

    @Override
    public String getSummary() {
        String ratingStr = getRating()
                .map(r -> String.format("★ %.1f", r))
                .orElse("unrated");
        return String.format("[Novel] %s by %s | %s | %s | %d pages",
                getTitle(), getAuthor(), genre, ratingStr, pageCount);
    }
}
