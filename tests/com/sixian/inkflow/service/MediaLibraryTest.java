package com.sixian.inkflow.service;

import com.sixian.inkflow.model.Novel;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MediaLibraryTest {

    @Test
    public void testAddItem_Success() {
        // 准备 (Arrange)
        MediaLibrary library = new MediaLibrary();
        Novel novel = new Novel("The Love Hypothesis", "Ali Hazelwood", 4.8, 352, "Romance");

        // 执行 (Act)
        boolean isAdded = library.addItem(novel);

        // 断言验证 (Assert) - Note: JUnit 5 order is (expected/condition, message)
        assertTrue(isAdded, "The item should be added successfully");
        assertEquals(1, library.size(), "Library size should be 1");
    }

    @Test
    public void testAddItem_DuplicateRejected() {
        // 准备 (Arrange)
        MediaLibrary library = new MediaLibrary();
        Novel novel1 = new Novel("Circe", "Madeline Miller", 4.9, 393, "Fantasy");
        Novel novel2 = new Novel("Circe", "Madeline Miller", 4.0, 393, "Fantasy"); // 模拟重复

        // 执行 (Act)
        library.addItem(novel1);
        boolean isAdded = library.addItem(novel2);

        // 断言验证 (Assert)
        assertFalse(isAdded, "Duplicate item should be rejected");
        assertEquals(1, library.size(), "Library size should remain 1");
    }
}