package com.shopping;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ItemTest {

    //Positive Cases

    @Test
    void testCreateItemWithValidDetails() {
        Item item = new Item(1, "Laptop", 55000.0);
        assertEquals(1, item.getId());
        assertEquals("Laptop", item.getName());
        assertEquals(55000.0, item.getPrice());
    }

    @Test
    void testUpdateItemValuesIfSettersExist() {
        Item item = new Item(1, "Laptop", 55000.0);
        // Currently no setters → only getters can be tested.
        assertEquals("Laptop", item.getName());
    }

    // Negative Cases

    @Test
    void testCreateItemWithNegativePrice() {
        Item item = new Item(2, "Phone", -5000.0);
        assertTrue(item.getPrice() < 0); 
        // ❗ Ideally, this should throw an exception instead of allowing invalid price
    }

    @Test
    void testCreateItemWithEmptyName() {
        Item item = new Item(3, "", 1000.0);
        assertEquals("", item.getName());
        // ❗ Should ideally reject empty name
    }

    @Test
    void testCreateItemWithNullName() {
        Item item = new Item(4, null, 2000.0);
        assertNull(item.getName());
        // ❗ Should ideally reject null name
    }

    @Test
    void testCreateItemWithInvalidId() {
        Item item = new Item(0, "Invalid", 1000.0);
        assertEquals(0, item.getId());
    }

    //Edge Cases

    @Test
    void testVeryHighPriceValue() {
        Item item = new Item(5, "SuperComputer", Double.MAX_VALUE);
        assertEquals(Double.MAX_VALUE, item.getPrice());
    }

    @Test
    void testLargeIdValue() {
        Item item = new Item(Integer.MAX_VALUE, "BigIdItem", 9999.0);
        assertEquals(Integer.MAX_VALUE, item.getId());
    }
}
