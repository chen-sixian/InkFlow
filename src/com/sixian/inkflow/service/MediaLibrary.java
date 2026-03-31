package com.sixian.inkflow.service;

import com.sixian.inkflow.exception.MediaNotFoundException;
import com.sixian.inkflow.model.AudioBook;
import com.sixian.inkflow.model.MediaItem;
import com.sixian.inkflow.model.Novel;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Central repository and query engine for media items.
 *
 * <p>Demonstrates declarative data processing with the Stream API,
 * defensive use of Optional, and clean error propagation.</p>
 */
public class MediaLibrary {

    private final List<MediaItem> items = new ArrayList<>();

    /** Adds an item. Rejects duplicates (by title + author). */
    public boolean addItem(MediaItem item) {
        Objects.requireNonNull(item, "MediaItem must not be null");
        if (items.contains(item)) { // uses our equals() override
            return false;
        }
        return items.add(item);
    }

    /** Returns the total number of items in the library. */
    public int size() {
        return items.size();
    }

    // ───────────────────────────────────────────────
    //  Filtering & Searching
    // ───────────────────────────────────────────────

    /**
     * Returns items with rating >= minRating, sorted descending.
     * Items without a rating are excluded (not treated as 0).
     */
    public List<MediaItem> filterByMinRating(double minRating) {
        return items.stream()
                .filter(item -> item.getRating().isPresent())
                .filter(item -> item.getRating().orElse(0.0) >= minRating)
                .sorted(Comparator.comparingDouble(
                        (MediaItem item) -> item.getRating().orElse(0.0)).reversed())
                .toList(); // Java 16+ immutable list — cleaner than Collectors.toList()
    }

    /**
     * Finds a single item by exact title match (case-insensitive).
     *
     * @throws MediaNotFoundException if no match is found
     */
    public void findByTitle(String title) throws MediaNotFoundException {
        items.stream()
                .filter(item -> item.getTitle().equalsIgnoreCase(title))
                .findFirst()
                .orElseThrow(() -> new MediaNotFoundException(
                        "No media found with title: \"" + title + "\""));
    }

    /**
     * Searches items whose title contains the query (case-insensitive).
     * More user-friendly than exact match for fuzzy lookups.
     */
    public List<MediaItem> searchByTitle(String query) {
        String lowerQuery = query.toLowerCase();
        return items.stream()
                .filter(item -> item.getTitle().toLowerCase().contains(lowerQuery))
                .toList();
    }

    /**
     * Filters items by media type using pattern matching (Java 17 preview).
     * Example: {@code filterByType(Novel.class)} returns only novels.
     */
    public <T extends MediaItem> List<T> filterByType(Class<T> type) {
        return items.stream()
                .filter(type::isInstance)
                .map(type::cast)
                .toList();
    }

    // ───────────────────────────────────────────────
    //  Aggregation & Statistics
    // ───────────────────────────────────────────────

    /** Groups items by author → count. */
    public Map<String, Long> getAuthorStats() {
        return items.stream()
                .collect(Collectors.groupingBy(MediaItem::getAuthor, Collectors.counting()));
    }

    /**
     * Groups items by media type → list.
     * Demonstrates {@code Collectors.groupingBy} with a custom classifier.
     */
    public Map<String, List<MediaItem>> groupByMediaType() {
        return items.stream()
                .collect(Collectors.groupingBy(MediaItem::getMediaType));
    }

    /**
     * Calculates average rating across all <em>rated</em> items only.
     * Unrated items are excluded — they should not drag the average to zero.
     *
     * @return the average, or OptionalDouble.empty() if nothing is rated
     */
    public OptionalDouble calculateAverageRating() {
        return items.stream()
                .map(MediaItem::getRating)
                .filter(Optional::isPresent)
                .mapToDouble(Optional::get)
                .average();
    }

    /** Returns the single highest-rated item, if any. */
    public Optional<MediaItem> getTopRated() {
        return items.stream()
                .filter(item -> item.getRating().isPresent())
                .max(Comparator.comparingDouble(item -> item.getRating().orElse(0.0)));
    }

    /**
     * Total reading/listening time across all items.
     * Novels: estimated at 1.5 min/page. AudioBooks: actual duration.
     */
    public int estimateTotalMinutes() {
        return items.stream()
                .mapToInt(item -> {
                    if (item instanceof Novel n) return (int) (n.getPageCount() * 1.5);
                    if (item instanceof AudioBook a) return a.getDurationMinutes();
                    return 0;
                })
                .sum();
    }
}