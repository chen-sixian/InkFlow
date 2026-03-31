package com.sixian.inkflow.model;

public final class AudioBook extends MediaItem {

    private final int durationMinutes;
    private final String narrator;

    public AudioBook(String title, String author, Double rating, int durationMinutes, String narrator) {
        super(title, author, rating);
        if (durationMinutes <= 0) {
            throw new IllegalArgumentException("Duration must be positive, got: " + durationMinutes);
        }
        if (narrator == null || narrator.isBlank()) {
            throw new IllegalArgumentException("Narrator must not be null or blank");
        }
        this.durationMinutes = durationMinutes;
        this.narrator = narrator;
    }

    public int getDurationMinutes() { return durationMinutes; }

    /** Formats duration as "Xh Ym" for readability. */
    public String getFormattedDuration() {
        int hours = durationMinutes / 60;
        int mins = durationMinutes % 60;
        return hours > 0
                ? String.format("%dh %dm", hours, mins)
                : String.format("%dm", mins);
    }

    @Override
    public String getMediaType() { return "AudioBook"; }

    @Override
    public String getSummary() {
        String ratingStr = getRating()
                .map(r -> String.format("★ %.1f", r))
                .orElse("unrated");
        return String.format("[AudioBook] %s by %s | Narrator: %s | %s | %s",
                getTitle(), getAuthor(), narrator, ratingStr, getFormattedDuration());
    }
}
