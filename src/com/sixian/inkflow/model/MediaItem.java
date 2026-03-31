package com.sixian.inkflow.model;

import java.util.Objects;
import java.util.Optional;

/**
 * Abstract base class for all media types in ZenRead.
 *
 * <p>Uses {@code sealed} (Java 17) to restrict the class hierarchy,
 * ensuring only known subtypes exist — enabling exhaustive pattern matching
 * in future Java versions.</p>
 */
public abstract sealed class MediaItem permits Novel, AudioBook {

    private final String title;
    private final String author;
    private final Double rating; // nullable — use Optional accessor

    /**
     * @param title  non-null title of the media
     * @param author non-null author name
     * @param rating nullable rating in range [1.0, 5.0], or null if unrated
     * @throws IllegalArgumentException if title/author is blank or rating is out of range
     */
    protected MediaItem(String title, String author, Double rating) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title must not be null or blank");
        }
        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("Author must not be null or blank");
        }
        if (rating != null && (rating < 1.0 || rating > 5.0)) {
            throw new IllegalArgumentException(
                    String.format("Rating must be between 1.0 and 5.0, got: %.1f", rating));
        }

        this.title = title;
        this.author = author;
        this.rating = rating;
    }

    public String getTitle() { return title; }

    public String getAuthor() { return author; }

    /**
     * Returns the rating wrapped in an Optional.
     * Callers must handle the absent case explicitly — no more NPE surprises.
     */
    public Optional<Double> getRating() {
        return Optional.ofNullable(rating);
    }

    /** Human-readable one-line summary for display. */
    public abstract String getSummary();

    /** Returns the media type tag, e.g. "Novel", "AudioBook". */
    public abstract String getMediaType();

    // --- Object contract ---

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MediaItem that)) return false;
        return title.equalsIgnoreCase(that.title)
                && author.equalsIgnoreCase(that.author);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title.toLowerCase(), author.toLowerCase());
    }

    @Override
    public String toString() {
        String ratingStr = getRating()
                .map(r -> String.format("%.1f", r))
                .orElse("unrated");
        return String.format("%s{title='%s', author='%s', rating=%s}",
                getMediaType(), title, author, ratingStr);
    }
}
