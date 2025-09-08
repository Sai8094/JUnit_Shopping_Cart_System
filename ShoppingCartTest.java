package com.shopping;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ShoppingCartTest {

    private ShoppingCart cart;
    private Item item1;
    private Item item2;
    private Item item3;

    @BeforeEach
    void setup() {
        cart = new ShoppingCart();
        item1 = new Item(1, "Laptop", 55000.0);
        item2 = new Item(2, "Phone", 20000.0);
        item3 = new Item(3, "Mouse", 1000.0);
    }

    //Positive cases

    @Test
    void testAddMultipleItems() {
        cart.addItem(item1);
        cart.addItem(item2);
        cart.addItem(item3);
        assertEquals(3, cart.getSize());
    }

    @Test
    void testAddDuplicateItem() {
        cart.addItem(item1);
        cart.addItem(item1); 
        assertEquals(2, cart.getSize());
    }

    @Test
    void testRemoveExistingItem() {
        cart.addItem(item1);
        cart.removeItem(item1);
        assertEquals(0, cart.getSize());
    }

    @Test
    void testCalculateTotalPrice() {
        cart.addItem(new Item(1, "A", 100));
        cart.addItem(new Item(2, "B", 200));
        cart.addItem(new Item(3, "C", 50));
        assertEquals(350.0, cart.calculateTotalPrice());
    }

    @Test
    void testViewItemsNonEmpty() {
        cart.addItem(item1);
        List<Item> items = cart.getItems();
        assertFalse(items.isEmpty());
        assertEquals("Laptop", items.get(0).getName());
    }

    //Negative cases

    @Test
    void testRemoveItemNotInCart() {
        cart.addItem(item1);
        cart.removeItem(item2); 
        assertEquals(1, cart.getSize()); 
    }

    @Test
    void testCalculateTotalWhenEmpty() {
        assertEquals(0.0, cart.calculateTotalPrice());
    }

    @Test
    void testAddNullItem() {
        assertThrows(NullPointerException.class, () -> cart.addItem(null));
    }

    @Test
    void testViewItemsWhenEmpty() {
        assertTrue(cart.getItems().isEmpty());
    }

    @Test
    void testAddItemWithInvalidPrice() {
        Item badItem = new Item(10, "Invalid", -5000);
        cart.addItem(badItem);
        assertTrue(cart.getItems().contains(badItem));
        
    }

    //Edge cases

    @Test
    void testLargeNumberOfItems() {
        for (int i = 0; i < 10000; i++) {
            cart.addItem(new Item(i, "Item" + i, 1.0));
        }
        assertEquals(10000, cart.getSize());
        assertEquals(10000.0, cart.calculateTotalPrice());
    }

    @Test
    void testVeryHighPriceValues() {
        cart.addItem(new Item(1, "Expensive", Double.MAX_VALUE));
        assertEquals(Double.MAX_VALUE, cart.calculateTotalPrice());
    }

    @Test
    void testRemoveFromEmptyCart() {
        cart.removeItem(item1); 
        assertEquals(0, cart.getSize()); 
    }
}
