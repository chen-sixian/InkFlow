package com.sixian.inkflow;

import com.sixian.inkflow.exception.MediaNotFoundException;
import com.sixian.inkflow.model.AudioBook;
import com.sixian.inkflow.model.Novel;
import com.sixian.inkflow.service.MediaLibrary;

public class Main {

    static void main() {
        MediaLibrary library = new MediaLibrary();

        // --- Seed data ---
        library.addItem(new Novel("The Love Hypothesis", "Ali Hazelwood", 4.8, 352, "Romance"));
        library.addItem(new Novel("The Song of Achilles", "Madeline Miller", 5.0, 378, "Historical Fiction"));
        library.addItem(new AudioBook("Book Lovers", "Emily Henry", 4.5, 620, "Julia Whelan"));
        library.addItem(new Novel("Circe", "Madeline Miller", 4.9, 393, "Fantasy"));
        library.addItem(new AudioBook("Atomic Habits", "James Clear", null, 330, "James Clear")); // unrated

        // Demonstrate duplicate rejection
        boolean added = library.addItem(
                new Novel("The Love Hypothesis", "Ali Hazelwood", 4.0, 352, "Romance"));
        System.out.println("Duplicate added? " + added); // false

        System.out.println("\n=== 📚 ZenRead: Media Intelligence Engine ===");
        System.out.printf("Library size: %d items%n", library.size());

        // 1. Filter by rating
        System.out.println("\n--- Top Rated (★ ≥ 4.7) ---");
        library.filterByMinRating(4.7)
                .forEach(item -> System.out.println("  " + item.getSummary()));

        // 2. Author statistics
        System.out.println("\n--- Author Statistics ---");
        library.getAuthorStats().forEach((author, count) ->
                System.out.printf("  %s: %d item(s)%n", author, count));

        // 3. Group by type
        System.out.println("\n--- By Media Type ---");
        library.groupByMediaType().forEach((type, items) -> {
            System.out.printf("  %s (%d):%n", type, items.size());
            items.forEach(item -> System.out.println("    • " + item.getTitle()));
        });

        // 4. Average rating (only rated items)
        library.calculateAverageRating().ifPresentOrElse(
                avg -> System.out.printf("%n--- Average Rating: ★ %.2f ---%n", avg),
                ()  -> System.out.println("\n--- No rated items ---"));

        // 5. Top rated
        library.getTopRated().ifPresent(top ->
                System.out.println("\n--- Top Pick: " + top.getSummary() + " ---"));

        // 6. Estimated total time
        System.out.printf("%n--- Estimated Total Time: %d minutes ---%n",
                library.estimateTotalMinutes());

        // 7. Fuzzy search
        System.out.println("\n--- Search 'love' ---");
        library.searchByTitle("love").forEach(item ->
                System.out.println("  " + item.getSummary()));

        // 8. Filter by type
        System.out.println("\n--- All Novels ---");
        library.filterByType(Novel.class).forEach(n ->
                System.out.printf("  %s (%s, %d pages)%n", n.getTitle(), n.getGenre(), n.getPageCount()));

        // 9. Exception handling
        try {
            System.out.println("\n--- Searching for 'Iron Flame'... ---");
            library.findByTitle("Iron Flame");
        } catch (MediaNotFoundException e) {
            System.out.println("  ⚠ " + e.getMessage());
        }
    }
}